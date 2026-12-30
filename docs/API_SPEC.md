# API 명세

[기능 요구사항](REQUIREMENTS.md) · [ERD](ERD.md) · [예외 응답](ERROR_SPEC.md)

## 공통 계약

- Base URI: `/api/v1`
- 요청·성공 응답: `application/json` (본문이 있는 경우)
- 실패 응답: `application/problem+json`
- ID와 개수는 JSON 정수, 시각은 UTC ISO 8601 문자열이다.
- 인증: 세션 쿠키. 로그인·로그아웃은 세션 수명에 맞춰 CSRF 토큰을 다시 발급받는다.
- 변경 요청(POST, PUT, DELETE)은 세션에 연결된 CSRF 토큰을 `X-CSRF-TOKEN` 헤더로 전달한다.
- 인증된 사용자 정보는 서버의 세션에서 가져온다. 요청 본문에 authorId, memberId, 집계 값 또는 권한을 받지 않는다.
- 204 응답에는 본문이 없다. 아래는 목표 계약이며 현재 구현과 다른 부분은 문서 하단에 기록한다.

## API 목록

| Method | URI (Base URI 생략) | 인증·권한 | 요청 | 성공 응답 |
| --- | --- | --- | --- | --- |
| GET | /auth/csrf | 공개 | 없음 | 200 · CSRF 토큰 |
| POST | /members | 공개 | 회원 가입 | 201 · Member |
| POST | /auth/login | 공개 | 로그인 | 204 |
| POST | /auth/logout | 회원 | 없음 | 204 |
| GET | /members/me | 회원 | 없음 | 200 · Member |
| POST | /articles | 회원 | 게시글 작성 | 201 · Article |
| GET | /articles | 공개 | 페이지, 선택 검색어 | 200 · Page of ArticleItem |
| GET | /articles/{articleId} | 공개 | 경로 ID | 200 · Article |
| PUT | /articles/{articleId} | 작성자 | 게시글 수정 | 200 · Article |
| DELETE | /articles/{articleId} | 작성자 | 경로 ID | 204 |
| POST | /articles/{articleId}/comments | 회원 | 댓글 작성 | 201 · Comment |
| GET | /articles/{articleId}/comments | 공개 | 경로 ID, 페이지 | 200 · Page of Comment |
| GET | /articles/{articleId}/comments/{commentId} | 공개 | 경로 ID | 200 · Comment |
| PUT | /articles/{articleId}/comments/{commentId} | 작성자 | 댓글 수정 | 200 · Comment |
| DELETE | /articles/{articleId}/comments/{commentId} | 작성자 | 경로 ID | 204 |
| PUT | /articles/{articleId}/likes/me | 회원 | 경로 ID | 204 |
| DELETE | /articles/{articleId}/likes/me | 회원 | 경로 ID | 204 |
| GET | /articles/{articleId}/likes/me | 회원 | 경로 ID | 200 · 내 좋아요 상태 |
| POST | /articles/{articleId}/views | 공개 | 경로 ID | 204 |
| GET | /articles/popular | 공개 | 페이지 | 200 · Page of ArticleItem |

## 요청 구조

### 회원 가입 · 로그인

`POST /members`, `POST /auth/login`

```json
{
  "email": "member@example.com",
  "password": "example-password"
}
```

| 필드 | 타입 | 필수 | 검증 |
| --- | --- | --- | --- |
| email | string | O | 이메일 형식, 최대 254자, 앞뒤 공백 불허 |
| password | string | O | 최소 8자, UTF-8 최대 72바이트 |

가입은 Member 응답을 반환하며 자동 로그인하지 않는다. 공개 회원 상세 URI는 제공하지 않는다. 로그인은 세션을 생성·갱신하고 204, 로그아웃은 세션을 만료시키고 204를 반환한다. 쿠키는 HttpOnly로 설정하고 HTTPS 환경에서는 Secure를 적용한다. SameSite=Lax를 기본으로 한다.

### CSRF 토큰

`GET /auth/csrf`

요청 본문 없음. 응답에 Cache-Control: no-store를 적용한다.

```json
{
  "token": "sample-csrf-token",
  "headerName": "X-CSRF-TOKEN"
}
```

### 게시글 작성 · 수정

`POST /articles`, `PUT /articles/{articleId}`

```json
{
  "title": "게시글 제목",
  "content": "게시글 본문"
}
```

| 필드 | 타입 | 필수 | 검증 |
| --- | --- | --- | --- |
| title | string | O | 공백만 입력 불가, 최대 100자 |
| content | string | O | 공백만 입력 불가, 최대 10,000자 |

생성 응답: 201, `Location: /api/v1/articles/{articleId}`, Article.
수정 응답: 200, Article.

### 댓글 작성

`POST /articles/{articleId}/comments`

```json
{
  "content": "댓글 내용",
  "parentId": null
}
```

| 필드 | 타입 | 필수 | 검증 |
| --- | --- | --- | --- |
| content | string | O | 공백만 입력 불가, 최대 1,000자 |
| parentId | integer 또는 null | X | 양의 정수, 같은 게시글의 삭제되지 않은 부모 댓글 |

parentId가 없거나 null이면 루트 댓글이다.

생성 응답: 201, `Location: /api/v1/articles/{articleId}/comments/{commentId}`, Comment.

### 댓글 수정

`PUT /articles/{articleId}/comments/{commentId}`

```json
{
  "content": "수정한 댓글"
}
```

content는 작성과 같은 제약을 적용한다. parentId는 변경할 수 없다.

수정 응답: 200, Comment.

### 목록 조회

| 쿼리 파라미터 | 타입 | 기본값 | 검증 |
| --- | --- | --- | --- |
| page | integer | 0 | 0 이상 |
| size | integer | 20 | 1~100 |
| query | string | 없음 | 게시글 목록에서만 허용. 전달 시 앞뒤 공백 제거 후 1~100자 |

- `page * size`는 Integer.MAX_VALUE 이하여야 한다.
- `GET /articles?page=0&size=20`: ID 내림차순.
- `GET /articles?query=Spring&page=0&size=20`: 제목·본문에 검색어가 포함된 글을 ID 내림차순으로 조회한다. 기본 검색은 와일드카드를 리터럴로 처리한다.
- `GET /articles/{articleId}/comments?page=0&size=20`: ID 오름차순, 삭제 댓글 포함.
- `GET /articles/popular?page=0&size=20`: 좋아요 수, 조회수, ID 순서로 각각 내림차순.
- 범위를 벗어난 유효한 페이지는 200과 빈 items를 반환한다.

### 본문 없는 요청

| 요청 | 동작 |
| --- | --- |
| GET /members/me | 인증된 회원 정보 조회 |
| GET /articles/{articleId} | 게시글 조회, 조회수 변경 없음 |
| DELETE /articles/{articleId} | 게시글·소속 데이터 삭제 |
| GET /articles/{articleId}/comments/{commentId} | 해당 게시글 소속 댓글 조회 |
| DELETE /articles/{articleId}/comments/{commentId} | 논리 삭제, 작성자의 재삭제는 204 |
| PUT /articles/{articleId}/likes/me | 좋아요 등록, 이미 등록되어 있으면 204 |
| DELETE /articles/{articleId}/likes/me | 좋아요 취소, 등록되어 있지 않아도 204 |
| GET /articles/{articleId}/likes/me | 회원의 좋아요 등록 여부 조회 |
| POST /articles/{articleId}/views | 요청당 조회수 1 증가 |
| POST /auth/logout | 세션 만료 |

경로의 articleId와 commentId는 양의 정수여야 한다. 좋아요·조회수 요청은 없는 게시글에 대해 404를 반환한다.

## 응답 구조

### Member

```json
{
  "id": 1,
  "email": "member@example.com"
}
```

id는 integer, email은 string이다. 비밀번호와 해시는 반환하지 않는다.

### Article

```json
{
  "id": 10,
  "authorId": 1,
  "title": "게시글 제목",
  "content": "게시글 본문",
  "createdAt": "2026-12-30T08:00:00Z",
  "updatedAt": "2026-12-30T08:00:00Z",
  "commentCount": 2,
  "likeCount": 3,
  "viewCount": 12
}
```

id, authorId, 집계 값은 integer, title과 content는 string, 시각은 string이다. commentCount는 삭제되지 않은 댓글 개수다.

### ArticleItem

```json
{
  "id": 10,
  "authorId": 1,
  "title": "게시글 제목",
  "createdAt": "2026-12-30T08:00:00Z",
  "commentCount": 2,
  "likeCount": 3,
  "viewCount": 12
}
```

목록에서는 content와 updatedAt을 반환하지 않는다. 검색·인기글도 같은 응답 구조를 사용한다.

### Comment

```json
{
  "id": 21,
  "articleId": 10,
  "authorId": 1,
  "parentId": null,
  "content": "댓글 내용",
  "deleted": false,
  "createdAt": "2026-12-30T08:00:00Z",
  "updatedAt": "2026-12-30T08:00:00Z"
}
```

ID는 integer, parentId는 integer 또는 null, content는 string 또는 null, deleted는 boolean, 시각은 string이다. 논리 삭제된 댓글은 ID·부모 관계를 유지하고 deleted=true, content=null을 반환한다.

### Page

게시글 목록·인기글·검색은 items에 ArticleItem을, 댓글 목록은 Comment를 담는다.

```json
{
  "items": [
    {
      "id": 10,
      "authorId": 1,
      "title": "게시글 제목",
      "createdAt": "2026-12-30T08:00:00Z",
      "commentCount": 2,
      "likeCount": 3,
      "viewCount": 12
    }
  ],
  "page": 0,
  "size": 20,
  "totalElements": 1,
  "totalPages": 1
}
```

items는 array, 나머지 필드는 integer이다. totalElements는 검색·조회 조건을 만족한 전체 항목 수, totalPages는 해당 size 기준 전체 페이지 수다. 전체 항목이 없으면 두 값 모두 0이다.

### 내 좋아요 상태

```json
{
  "liked": true
}
```

liked는 boolean이다.

### 실패 응답

[예외 처리 명세](ERROR_SPEC.md)의 ProblemDetail 구조를 사용한다.

## 현재 코드와 목표 계약의 차이

현재 `ArticleController`의 생성·상세·수정·삭제·목록 경로와 성공 상태, 페이지 기본값·최대값·정렬은 유지한다.

- 현재 생성·상세·수정 응답: `{"id":10,"title":"게시글 제목","content":"게시글 본문"}`
- 현재 목록 items: `{"id":10,"title":"게시글 제목"}`; 페이지 메타데이터는 위 Page와 동일
- 현재 본문 길이 상한은 미적용, 작성자 연결 및 인증·인가 미구현
- 현재 회원 가입은 서비스 수준의 부분 구현이며 HTTP API가 없다.
- 댓글·좋아요·조회수·인기글·검색 및 공통 오류 응답은 미구현이다.

목표 필드와 추가 제약은 관련 기능 구현 시 적용한다. 이전 API와 호환성 및 기존 데이터 전환을 확인한다.
