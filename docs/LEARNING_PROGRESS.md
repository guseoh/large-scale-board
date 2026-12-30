# 구현 현황

[요구사항](REQUIREMENTS.md) · [ERD](ERD.md) · [API 명세](API_SPEC.md) · [예외 처리](ERROR_SPEC.md)

코드 확인 기준: [c16a525](https://github.com/guseoh/large-scale-board/commit/c16a525fe0355d2a2c249a401525f71e98341f29). 아래 상태는 정적 확인이며 실행 중인 DB나 최신 기능 테스트를 검증한 결과가 아니다.

| 기능 | 현재 상태 | 남은 작업 |
| --- | --- | --- |
| 개발 환경 | Java 21, Gradle, MySQL, Lombok 및 Actuator 설정 확인 | 현재 환경 실행 및 DB 검증 |
| 게시글 CRUD | 생성·상세·수정·삭제 및 목록 코드 존재 | 입력 정책, 작성자, 응답 확장, 실패 및 회귀 검증 |
| 회원 가입 | Entity, Repository, Service, BCrypt 사용 확인 | 가입 API, 입력 검증, 중복 예외 및 트랜잭션 |
| 인증·인가 | 미구현 | 세션 로그인·로그아웃, CSRF, 소유권 |
| 작성자 매핑 | 초기 DDL에 nullable FK 존재 | JPA 매핑, 기존 데이터 처리, 소유권 |
| 예외 처리 | 일부 HTTP 예외 및 Validation | 공통 오류 응답과 제약 위반 매핑 |
| 댓글 | 미구현 | 계층 모델, CRUD 및 삭제 정책 |
| 좋아요 | 미구현 | 중복·동시성 제어 |
| 조회수 | 미구현 | 카운터와 동시성 검증 |
| 인기글 | 미구현 | 집계 및 정렬 |
| 검색 | 미구현 | 검색 조건과 페이지 계약 |
| 테스트 | 테스트 소스 없음 | 직접 작성 및 실행, 정상·실패·경계·회귀 검증 |

사용자가 다음 구현 기능을 선택한다. 변경된 기능과 실제 검증 결과를 기록한다.

## 검증 기록

| 시점 | 확인 범위 | 근거 |
| --- | --- | --- |
| 2026-11-12 | 이전 환경의 기반 및 측정·장애 실험 | [PR #4](https://github.com/guseoh/large-scale-board/pull/4), [적재 #2](https://github.com/guseoh/large-scale-board/issues/2), [MySQL 중단 #3](https://github.com/guseoh/large-scale-board/issues/3) |
| 2026-11-19 | 이전 회원·트랜잭션 실험, 테스트 72개 통과 기록 | [PR #5](https://github.com/guseoh/large-scale-board/pull/5) |
| 2026-12-04 | 당시 앱·MySQL 상태 UP, 게시글 생성 201·상세 200·잘못된 입력 400·부재 404와 저장 행 확인 | [기준 커밋](https://github.com/guseoh/large-scale-board/commit/f566abebaf42d8786a2d52880cf067f9cb0d091c), [기존 검증 기록](https://github.com/guseoh/large-scale-board/blob/c16a525fe0355d2a2c249a401525f71e98341f29/docs/LEARNING_PROGRESS.md#검증-기록) |
| 기존 CI | 빌드 성공, 테스트 NO-SOURCE | [CI 실행](https://github.com/guseoh/large-scale-board/actions/runs/49991405976) |

과거 실험은 당시 환경의 근거이며 현재 버전의 성공을 보장하지 않는다.

이전 학습 지침 및 전체 실험 내용은 [기존 문서 이력](https://github.com/guseoh/large-scale-board/blob/c16a525fe0355d2a2c249a401525f71e98341f29/docs/ROADMAP.md)과 [기존 진행 기록](https://github.com/guseoh/large-scale-board/blob/c16a525fe0355d2a2c249a401525f71e98341f29/docs/LEARNING_PROGRESS.md)에 보존되어 있다.
