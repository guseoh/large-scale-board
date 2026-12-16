# Large-Board

**하나의 게시판으로 배우는 Java/Spring 백엔드 실전 강의 및 시스템 설계 실험.**

단순한 CRUD 학습을 넘어, 게시판의 기능과 규모를 발전시키며 데이터베이스, 동시성, Redis, Kafka, 배치, 검색, 분산 아키텍처, 성능 분석과 장애 대응을 직접 경험합니다. 기술 스택의 개수가 아니라 **왜 필요한지, 어떻게 동작하는지, 어떤 한계가 있고 어떻게 검증하는지**를 학습합니다.

쿠케의 [스프링부트로 직접 만들면서 배우는 대규모 시스템 설계 - 게시판](https://www.inflearn.com/course/스프링부트로-대규모-시스템설계-게시판?cid=334365) 공개 커리큘럼과 기존 Phase 0~13을 참고하여 자체 강의 순서를 구성했습니다. 유료 강의 코드를 복제하지 않습니다.

## 학습 로드맵

| Part | Chapter | 학습 범위 |
| --- | --- | --- |
| 1. 실행 가능한 게시판 | C01~C05 | Spring Boot·Lombok·MySQL·REST API·인증/인가·대용량 SQL·계층형 댓글 |
| 2. 트래픽과 데이터 처리 | C06~C10 | 동시성·DB/Redis 락·조회수·Kafka·Outbox·인기글·CQRS·캐시 |
| 3. 백엔드 확장과 검증 | C11~C15 | Spring Batch·OpenSearch·Replica/샤딩·부하·프로파일링·통합 장애 대응 |
| 4. 분산 시스템과 운영 | C16~C18 | Modular Monolith·MSA·서비스 통신·분산 정합성·로드밸런싱·분산 추적·배포 |

전체 순서, 18개 Chapter와 Slice별 목표 및 검증 기준은 **[통합 강의 로드맵](docs/LEARNING_ROADMAP.md)**, 기존 실험의 상세 내용은 [Phase 0~13](docs/ROADMAP.md)을 참조하세요.

## 강의 방식

- AI는 한 Slice의 실행 가능한 권장 코드와 파일 경로를 먼저 제시하고, **코드 바로 아래**에 핵심 설명을 붙입니다. 사용자는 애플리케이션 코드를 직접 작성하고 질문·검증합니다.
- 실제 요구에 필요한 도메인 관계만 다룹니다. JPA 연관관계와 ERD 심화는 별도 학습하며, Lombok을 적용하고 record DTO 등 현대적인 Spring 코드를 사용합니다.
- 기능의 기준선 → 문제 재현 → 대안 비교·구현 → 동일 조건 재측정. 잘못된 예제는 실험 전용으로 격리합니다.
- 포트폴리오 가치가 있거나 더 알고 싶은 부분은 [기술 블로그](https://guseoh.github.io/)에서 선택적으로 심화합니다. 블로그 작성은 구현 진도 완료의 조건이 아닙니다.

**이어갈 수업:** C01-S01 · Lombok 전환과 현재 코드 확인. 기존 게시글 생성·조회 구현과 과거 실험 기록은 보존합니다. [학습 진행 체크리스트](docs/LEARNING_PROGRESS.md)에서 확인하세요.

## 현재 실행 환경

Windows PowerShell / IntelliJ · Java 21 · Gradle Wrapper 9.5.1 · Spring Boot 4.1.0 · Spring MVC · Spring Data JPA · Validation · Actuator · MySQL 8.4. Lombok 및 후속 기술은 해당 Slice에서 적용할 예정이며 현재 설치된 것으로 표시하지 않습니다.

앱 기본 포트 `8081`, 개발 MySQL 포트 `3311`. 실행 및 S01 검증 방법은 [진행표](docs/LEARNING_PROGRESS.md#s01-재현-방법)를 참조하세요.

## 문서

| 문서 | 역할 |
| --- | --- |
| [LEARNING_ROADMAP](docs/LEARNING_ROADMAP.md) | 현재 실행 순서·Chapter/Slice·검증 기준 |
| [PROJECT_HANDOFF](docs/PROJECT_HANDOFF.md) | 강의 진행 및 Slice 설명 형식 정본 |
| [CHATGPT_PROJECT_INSTRUCTIONS](docs/CHATGPT_PROJECT_INSTRUCTIONS.md) | 채팅 프로젝트 지침 참고본 |
| [LEARNING_PROGRESS](docs/LEARNING_PROGRESS.md) | 현재 진도·검증 근거·다음 작업 |
| [ROADMAP](docs/ROADMAP.md) | 기존 Phase 0~13 원래 실험 및 완료 조건 |
| [AGENTS](AGENTS.md) | AI와 구현 작업 범위 |
| [프로젝트 Wiki](https://github.com/guseoh/large-scale-board/wiki) | 설계·실험·이전 인수인계 |
| [중앙 AI Wiki](https://github.com/guseoh/cs/blob/main/Wiki/projects/backend-learning.md) | 공통 학습 결정 및 현재 방향 |

기존 대량 적재·장애 훈련, 회원 모델·트랜잭션 등 검증은 [이전 학습 기록](docs/LEARNING_PROGRESS.md#검증-기록)에서 커밋과 증거를 확인할 수 있습니다. 이전의 16단계 커뮤니티 확장안은 [개정 전 기록](https://github.com/guseoh/large-scale-board/blob/1e4352d91517c0edf8b6169bf9444b372c24a58d/docs/LEARNING_ROADMAP.md)에 보존합니다.
