# ERD 및 테이블 명세

[기능 요구사항](REQUIREMENTS.md) · [API 명세](API_SPEC.md)

## 현재 스키마

저장소의 [schema.sql](../src/main/resources/schema.sql)에 정의된 구조로, 실행 중인 DB를 직접 확인한 결과는 아니다.

```mermaid
erDiagram
    members o|--o{ articles : writes
    members {
        BIGINT id PK
        VARCHAR email UK
        VARCHAR password_hash
    }
    articles {
        BIGINT id PK
        VARCHAR title
        LONGTEXT content
        BIGINT author_id FK
    }
```

| 테이블 | 컬럼 | 타입 | 제약 |
| --- | --- | --- | --- |
| members | id | BIGINT | PK, AUTO_INCREMENT |
| members | email | VARCHAR(254) | NOT NULL, UNIQUE, utf8mb4_bin |
| members | password_hash | VARCHAR(255) | NOT NULL |
| articles | id | BIGINT | PK, AUTO_INCREMENT |
| articles | title | VARCHAR(100) | NOT NULL |
| articles | content | LONGTEXT | NOT NULL |
| articles | author_id | BIGINT | NULL 허용, FK → members.id, ON DELETE RESTRICT |

현재 Article 엔티티에는 author_id 매핑이 없다. 목표 구조와 실제 구현을 구분한다.

## 목표 ERD

```mermaid
erDiagram
    members ||--o{ articles : writes
    members ||--o{ comments : writes
    articles ||--o{ comments : contains
    comments o|--o{ comments : parent
    members ||--o{ article_likes : likes
    articles ||--o{ article_likes : receives
    articles ||--|| article_view_counts : counts
    members {
        BIGINT id PK
        VARCHAR email UK
        VARCHAR password_hash
    }
    articles {
        BIGINT id PK
        BIGINT author_id FK
        VARCHAR title
        LONGTEXT content
        DATETIME created_at
        DATETIME updated_at
    }
    comments {
        BIGINT id PK
        BIGINT article_id FK
        BIGINT author_id FK
        BIGINT parent_id FK
        VARCHAR content
        DATETIME created_at
        DATETIME updated_at
        DATETIME deleted_at
    }
    article_likes {
        BIGINT article_id PK,FK
        BIGINT member_id PK,FK
        DATETIME created_at
    }
    article_view_counts {
        BIGINT article_id PK,FK
        BIGINT view_count
    }
```

### members

| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT |
| email | VARCHAR(254) | NOT NULL, UNIQUE, utf8mb4_bin |
| password_hash | VARCHAR(255) | NOT NULL |

### articles

| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT |
| author_id | BIGINT | NOT NULL, FK → members.id, RESTRICT |
| title | VARCHAR(100) | NOT NULL |
| content | LONGTEXT | NOT NULL |
| created_at | DATETIME(6) | NOT NULL |
| updated_at | DATETIME(6) | NOT NULL |

### comments

| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT |
| article_id | BIGINT | NOT NULL, FK → articles.id, RESTRICT |
| author_id | BIGINT | NOT NULL, FK → members.id, RESTRICT |
| parent_id | BIGINT | NULL 허용, 동일 게시글의 부모 댓글 |
| content | VARCHAR(1000) | 활성 댓글 NOT NULL, 삭제 댓글 NULL |
| created_at | DATETIME(6) | NOT NULL |
| updated_at | DATETIME(6) | NOT NULL |
| deleted_at | DATETIME(6) | NULL 허용, 삭제 시각 |

- UNIQUE(article_id, id) 및 복합 FK(article_id, parent_id) → comments(article_id, id), ON DELETE RESTRICT
- 부모 댓글은 생성 시 연결하고 변경하지 않는다. 루트 댓글의 parent_id는 NULL이다.
- 논리 삭제 시 content를 NULL로 변경하고 deleted_at을 기록한다. 비즈니스 규칙과 DB CHECK 제약으로 활성·삭제 상태를 일치시킨다.

### article_likes

| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| article_id | BIGINT | 복합 PK, FK → articles.id, ON DELETE CASCADE |
| member_id | BIGINT | 복합 PK, FK → members.id, RESTRICT |
| created_at | DATETIME(6) | NOT NULL |

### article_view_counts

| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| article_id | BIGINT | PK, FK → articles.id, ON DELETE CASCADE |
| view_count | BIGINT | NOT NULL, DEFAULT 0, CHECK (view_count >= 0) |

게시글 생성 트랜잭션에서 카운터 행도 생성한다. 기존 게시글은 카운터 0으로 보완한다.

## 기본 인덱스

| 테이블 | 컬럼 | 목적 |
| --- | --- | --- |
| members | email (UNIQUE) | 이메일 조회 및 중복 방지 |
| articles | author_id | 작성자 참조 |
| comments | (article_id, id) (UNIQUE) | 게시글별 댓글 조회 및 부모 참조 |
| comments | (article_id, parent_id) | 답글 참조 |
| comments | author_id | 작성자 참조 |
| article_likes | (article_id, member_id) (PK) | 게시글별 좋아요 조회 및 중복 방지 |
| article_likes | member_id | 회원 참조 |
| article_view_counts | article_id (PK) | 게시글별 조회수 접근 |

## 데이터 유지 및 삭제

- 게시글 삭제 시 같은 트랜잭션에서 댓글을 자식부터 제거한 뒤 게시글을 삭제한다. 좋아요·조회수는 FK CASCADE로 제거한다.
- 회원 탈퇴 기능은 포함하지 않으며 관련 데이터가 존재하는 회원의 물리 삭제는 제한한다.
- 좋아요·활성 댓글 수는 초기에는 원본 행을 기준으로 집계한다. 인기글과 검색을 위해 별도 테이블을 미리 생성하지 않는다.
- 모든 시간은 UTC로 저장한다. API에서는 UTC ISO 8601로 반환한다.
- 기존 author_id가 NULL인 행은 실제 소유자 확인 또는 별도 데이터 정리 결정 후 NOT NULL로 전환한다. 임의의 회원에게 귀속시키지 않는다.
- 초기 CREATE TABLE과 기존 DB 변경 SQL을 구분한다. 목표 ERD의 추가 컬럼·테이블은 구현 범위에 맞춰 반영한다.
