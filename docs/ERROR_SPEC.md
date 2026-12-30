# 예외 처리 명세

[기능 요구사항](REQUIREMENTS.md) · [API 명세](API_SPEC.md)

목표 API 계약이며 공통 예외 처리 구현은 아직 없다.

## 오류 응답 구조

Content-Type: `application/problem+json` (ProblemDetail)

```json
{
  "type": "urn:large-scale-board:problem:duplicate-email",
  "title": "이메일 중복",
  "status": 409,
  "detail": "이미 가입된 이메일입니다.",
  "instance": "/api/v1/members"
}
```

| 필드 | 타입 | 의미 |
| --- | --- | --- |
| type | string | 안정적인 오류 유형 URI |
| title | string | 오류 유형 제목 |
| status | integer | 실제 HTTP 상태와 동일 |
| detail | string | 외부에 제공할 안전한 오류 설명 |
| instance | string | 요청 경로, 쿼리·민감 정보 제외 |
| errors | array | 필드 검증 오류가 있을 때만 반환 |

필드 검증 오류 예시:

```json
{
  "type": "urn:large-scale-board:problem:invalid-request",
  "title": "잘못된 요청",
  "status": 400,
  "detail": "요청 값을 확인해 주세요.",
  "instance": "/api/v1/articles",
  "errors": [
    {
      "field": "title",
      "message": "제목은 필수입니다."
    }
  ]
}
```

errors의 field와 message는 문자열이다. 입력 원문, 비밀번호, SQL 메시지는 포함하지 않는다. 별도의 숫자형 오류 코드 체계를 사용하지 않는다.

## 오류 매핑

type은 아래 유형 앞에 `urn:large-scale-board:problem:`을 붙인다.

| HTTP | 유형 | 발생 조건 |
| --- | --- | --- |
| 400 | invalid-request | 필수값·형식·길이 오류, JSON 파싱 실패, 잘못된 경로 ID |
| 400 | invalid-page | 페이지·크기 범위 또는 OFFSET 초과 |
| 401 | authentication-required | 유효한 인증 없이 보호된 기능에 접근 |
| 401 | invalid-credentials | 이메일 또는 비밀번호 일치 실패 |
| 403 | access-denied | 타인이 작성한 게시글·댓글 수정 또는 삭제 |
| 403 | invalid-csrf-token | CSRF 토큰 누락 또는 불일치 |
| 404 | resource-not-found | 정의되지 않은 API 경로 |
| 404 | article-not-found | 게시글이 존재하지 않음 |
| 404 | comment-not-found | 댓글 없음, 경로와 소속 게시글 불일치, 삭제된 댓글 수정, 존재하지 않거나 삭제된 부모 댓글 지정 |
| 405 | method-not-allowed | 지원하지 않는 HTTP 메서드 |
| 409 | duplicate-email | 이메일 UNIQUE 제약 위반 또는 사전 중복 확인 |
| 415 | unsupported-media-type | 지원하지 않는 요청 Content-Type |
| 500 | internal-error | 예상하지 못한 서버·DB 오류 |

좋아요 등록·취소의 재요청과 작성자의 댓글 재삭제는 오류가 아니라 204다. 프레임워크의 HTTP 오류 상태와 Allow 등 필요한 헤더를 보존한다.

## 처리 책임

| 영역 | 책임 |
| --- | --- |
| API | 입력 및 경로 검증, 전역 예외 처리, ProblemDetail과 HTTP 상태 매핑 |
| 애플리케이션 | 회원 중복, 게시글·댓글 부재, 작성자 권한 등 유스케이스 실패 |
| 도메인 | 객체 생성·상태 변경 시 불변식 검증 |
| 영속성 | 실제 DB 제약 위반 확인 후 대응되는 비즈니스 예외 변환, 원인 보존 |
| 인증·인가 | Security Filter Chain의 인증·인가·CSRF 실패를 동일 응답 계약으로 처리 |

- 비즈니스 예외는 HTTP 타입에 의존하지 않는다. 공통 비즈니스 예외와 오류 유형은 필요 범위로 제한한다.
- 이메일 사전 조회만으로 중복을 보장하지 않는다. uk_members_email 제약 위반이 확인된 경우에만 duplicate-email로 변환한다. 좋아요의 복합 PK 충돌은 중복 등록인지 확인한 뒤 멱등 계약을 유지한다.
- 데이터베이스의 flush 및 commit 실패 시점과 트랜잭션 롤백을 검증한다. 판별되지 않은 DB 실패는 임의의 비즈니스 오류로 바꾸지 않는다.
- 잘못된 자격 증명은 이메일 존재 여부와 관계없이 동일한 응답을 반환한다.
- 변경 요청의 CSRF 검사가 인증보다 먼저 실패하면 403이 반환될 수 있다. 유효한 CSRF 요청에서 인증이 없으면 401, 인증되었으나 작성자가 아니면 403이다.
- 500 응답은 내부 메시지를 노출하지 않는다. 서버 로그에 필요한 원인과 요청 추적 정보만 남긴다.

## 현재 개선 대상

- MemberService의 JDI DuplicateRequestException 교체
- ArticleController에 분산된 ResponseStatusException 및 페이지 범위 오류 통합
- Bean Validation·JSON 바인딩·인증·인가 실패의 오류 계약 통합
- 실제 UNIQUE 제약 경합, 예외 매핑, HTTP 상태 및 정보 비노출 검증
