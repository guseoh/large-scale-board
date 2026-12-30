# 구현 현황

[요구사항](REQUIREMENTS.md) · [ERD](ERD.md) · [API 명세](API_SPEC.md) · [예외 처리](ERROR_SPEC.md)

2026-12-30 애플리케이션 기능 코드와 업무 테이블 DDL을 초기화했다. Spring Boot 실행 클래스, 개발 환경 및 의존성은 유지한다.

| 기능 | 현재 상태 |
| --- | --- |
| 개발 환경 | Java 21, Gradle, MySQL 연결 설정, Lombok, Actuator 유지 |
| 업무 테이블·엔티티 | 미작성 |
| 게시글 CRUD | 미구현 |
| 회원 가입 | 미구현 |
| 인증·인가 | 미구현 |
| 작성자 매핑 | 미구현 |
| 예외 처리 | 미구현 |
| 댓글 | 미구현 |
| 좋아요 | 미구현 |
| 조회수 | 미구현 |
| 인기글 | 미구현 |
| 검색 | 미구현 |
| 테스트 | 미작성 |

자동 SQL 초기화는 비활성화하고 Hibernate의 스키마 검증 설정을 유지한다. 기존 MySQL 데이터와 볼륨은 삭제하지 않았다. 이전 구현은 [초기화 이전 커밋](https://github.com/guseoh/large-scale-board/commit/c16a525fe0355d2a2c249a401525f71e98341f29)에 보존한다.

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
