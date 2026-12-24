# Large-scale Board

**하나의 게시판으로 배우는 Java/Spring 백엔드 실전 학습 프로젝트**

게시판을 점진적으로 발전시키며 대규모 데이터 처리, 동시성, 캐시, 메시징, 분산 시스템, 성능 분석과 장애 대응을 경험합니다. 단순히 기능을 완성하거나 기술 스택을 늘리는 것이 아니라, 기술의 필요성과 동작 원리를 코드와 실험으로 이해하는 것이 목표입니다.

[학습 로드맵](docs/LEARNING_ROADMAP.md) · [학습 진행표](docs/LEARNING_PROGRESS.md) · [프로젝트 Wiki](https://github.com/guseoh/large-scale-board/wiki) · [기술 블로그](https://guseoh.github.io/)

## 학습 로드맵

쿠케의 [스프링부트로 직접 만들면서 배우는 대규모 시스템 설계 - 게시판](https://www.inflearn.com/course/스프링부트로-대규모-시스템설계-게시판?cid=334365) 공개 커리큘럼과 기존 Phase 0–13을 기반으로 **18개 Chapter**를 구성했습니다. 기존 Slice의 모든 학습·실험 범위를 각 Chapter에 통합하고 공식 Slice 단위는 폐지했습니다.

| Part | Chapter | 주요 학습 내용 |
| --- | --- | --- |
| 실행 가능한 게시판 | C01–C05 | Spring Boot·Lombok·REST API·인증/인가·대용량 SQL·계층형 댓글 |
| 트래픽과 데이터 처리 | C06–C10 | 동시성·Redis·Kafka·Outbox·인기글·CQRS·캐시 |
| 백엔드 확장과 통합 검증 | C11–C15 | Spring Batch·OpenSearch·Replica/샤딩·성능 분석·장애 대응 |
| 분산 시스템과 운영 | C16–C18 | Modular Monolith·MSA·분산 정합성·수평 확장·분산 관측·배포 |

[Chapter 전체 목차](docs/LEARNING_ROADMAP.md)에서 구현 목표와 검증 기준을 확인할 수 있습니다. 기존 상세 실험 목표는 [Phase 0–13](docs/ROADMAP.md)에 보존합니다.

## 학습 방식

- **Chapter 중심 통합 학습:** 기능의 전체 흐름이나 해결할 문제를 중심으로 관련 코드를 연결합니다. 필요한 경우 여러 응답에 나누어 같은 Chapter에서 이어가며, 공식 하위 단계나 개별 승인 절차는 두지 않습니다.
- **완성 코드 중심:** 객체지향 설계·SOLID·Java/Spring 관례·계층/API/DTO·유지보수성·필요한 방어/예외/보안·트랜잭션·데이터 정합성/동시성 기준을 코드 제시 전 정적으로 검토하고, 파일별 권장 완성 코드를 직접 작성하며 각 코드의 목적, 책임, 핵심 동작, 설계 이유와 실패 경로를 자세히 이해합니다. 기능 범위는 점진적으로 확장하되 당시 요구의 구현 품질은 타협하지 않습니다. 현재는 구현 우선으로 테스트 작성·실행 및 기능 검증을 별도 단계로 진행합니다.
- **점진적 발전:** 기준선 구현 → 문제 재현 → 대안 비교 → 동일 조건에서 재측정 → 설계 판단.
- **선택적 심화:** JPA 연관관계와 ERD는 별도 학습으로 다루고, 관심 있는 기술·실험은 기술 블로그에서 심화합니다.

## 기술 스택

| 구분 | 학습 기술 |
| --- | --- |
| 기반 | Java 21, Spring Boot, Spring MVC, Spring Data JPA, MySQL, Gradle |
| 기능 확장 | Lombok, Spring Security, Querydsl, MyBatis, Redis, Kafka, Spring Batch, OpenSearch |
| 성능·운영 | Docker(후속), Testcontainers(후속), k6, Actuator, Micrometer, Prometheus, Grafana, OpenTelemetry, Loki, Tempo, GitHub Actions |

Flyway는 도입하지 않고 명시적 SQL DDL 및 필요한 변경 SQL로 스키마를 관리합니다. Docker 및 Docker 의존 신규 실습은 후속 단계에서 도입합니다. 기존 Compose 파일은 보존합니다. 기반 이후의 기술은 각 Chapter에서 필요할 때 도입하는 학습 예정 범위입니다. 실제 의존성과 구현·검증 상태는 현재 코드 및 [진행표](docs/LEARNING_PROGRESS.md)를 기준으로 확인합니다.

## 문서

| 문서 | 내용 |
| --- | --- |
| [학습 로드맵](docs/LEARNING_ROADMAP.md) | Chapter별 통합 학습 범위 및 완료 기준 |
| [학습 진행표](docs/LEARNING_PROGRESS.md) | 현재 진도, 검증 결과 및 다음 작업 |
| [강의 진행 지침](docs/PROJECT_HANDOFF.md) | Chapter 학습 방식 및 파일별 상세 코드 설명 형식 |
| [ChatGPT 프로젝트 지침](docs/CHATGPT_PROJECT_INSTRUCTIONS.md) | 채팅용 지침 참고본 |
| [Phase 0–13 상세 로드맵](docs/ROADMAP.md) | 기존 실험 목표 및 검증 조건 |
| [AGENTS.md](AGENTS.md) | AI와 사용자 역할 |
| [Wiki](https://github.com/guseoh/large-scale-board/wiki) | 설계 결정, 실험, 인수인계 및 이전 기록 |

과거 실험 및 검증 기록은 [진행표](docs/LEARNING_PROGRESS.md#검증-기록)와 [Wiki](https://github.com/guseoh/large-scale-board/wiki)에서 확인할 수 있습니다.
