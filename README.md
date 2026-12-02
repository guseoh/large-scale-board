# Large-Board

**Spring REST API 기본기 → 작은 게시판 CRUD → 실제 문제 측정 → 대용량·분산 시스템 실험**으로 발전시키는 Java/Spring 학습 저장소입니다.

이 저장소의 목적은 처음부터 큰 시스템을 완성하는 것이 아닙니다. 먼저 HTTP 요청을 받고, 검증하고, 데이터를 저장하고, 응답하는 **가장 기본적인 흐름을 직접 구현**합니다. 이후 실제 데이터·트래픽·장애 조건에서 문제가 드러날 때만 더 복잡한 설계를 비교·도입합니다. 포트폴리오·배포·문서량은 완료 조건이 아닙니다.

## 현재 최우선 원칙 (2026-11-21 확정)

1. **지금은 Spring REST API를 먼저 학습합니다.** Article CRUD, 요청/응답 DTO, Validation, JPA 기초, 트랜잭션, 페이징, 최소 예외 처리, 테스트를 완성하기 전에는 분산·고성능 설계를 추가하지 않습니다.
2. **단순한 기본 구현을 먼저 사용합니다.** 초반 Article ID는 일반적인 JPA ID 전략부터 경험하고, 공통 `BaseEntity`·Snowflake·복잡한 오류 계약을 자동 적용하지 않습니다. 기존 클래스는 삭제하지 않고 비교 실험 자산으로 유지합니다.
3. **보호해야 할 위험은 처음부터 보호합니다.** 입력 유효성, 인증·인가가 필요한 기능, DB 무결성 제약, 트랜잭션 경계, 비밀정보 노출 방지는 생략하지 않습니다. 다만 불필요한 사전 방어·범용 추상화·광범위 예외 분류를 만들지 않습니다.
4. **실험은 문제를 관찰한 뒤 시작합니다.** 기존 Snowflake, `datagen`, Prometheus/Grafana, 장애 훈련 및 이미 확인된 측정 결과는 보존합니다. 새 기능을 시작할 때 이들을 의무 선행 조건으로 만들지 않습니다.
5. **학습의 완료 기준은 실행 가능한 작은 기능입니다.** 실제 요청 → Controller → Service → Repository → DB → 응답 흐름과 실패 사례를 검증합니다. 전체 아키텍처·ERD·NFR을 초반에 완성하도록 요구하지 않습니다.

작업 시 구체적인 기준은 [루트 AGENTS.md](AGENTS.md), [학습 인수인계](docs/PROJECT_HANDOFF.md)를 따릅니다. 이 규칙은 **앞으로의 진행 순서**를 바꾸는 것이며, 기존 로드맵 Phase 0~13, 완료된 실험과 ADR의 이력을 삭제하거나 무효화하지 않습니다.

## 작업 전 Wiki 확인

새 학습 단계나 설계 변경을 시작할 때는 **README와 [AGENTS.md](AGENTS.md)의 현재 규칙을 먼저 확인**하고, 다음 Wiki에서 관련된 결정과 실험 근거를 찾아봅니다. Wiki 전체를 의무적으로 정독하거나 과거의 복잡한 설계를 현재 REST API에 그대로 적용하지 않습니다.

- **[Large-Board 프로젝트 Wiki](https://github.com/guseoh/large-scale-board/wiki):** 과거 단계별 설계, ADR, 실험 결과, 작업 인수인계의 상세 원본입니다. 현재 주제와 관련된 문서를 확인하고, 실제 구현·테스트·실험 상태는 최신 코드와 실행 결과로 검증합니다.
- **[중앙 AI Wiki — 백엔드 학습 현황](https://github.com/guseoh/cs/blob/main/Wiki/projects/backend-learning.md):** 프로젝트 간 공통 학습 방향과 진행 원칙을 확인합니다. 특히 [BLR-0017 — REST API 기본기 우선 결정](https://github.com/guseoh/cs/blob/main/Wiki/decisions/BLR-0017.md)에서 최신 학습 순서와 과잉 설계 방지 근거를 확인합니다.

**적용 원칙:** 현재 학습은 작은 Article REST API부터 시작합니다. Wiki의 Snowflake·대용량 처리·장애 실험 기록은 참고할 수 있지만, 새 기능의 필수 선행 조건은 아닙니다. 기록 간 차이가 있으면 작성 시점과 최신 코드·테스트를 대조하고, 과거 결정을 현재 요구사항으로 추정하지 않습니다.

## 3일 집중 구현·학습 스프린트 (2026-12-02 확정)

**목표는 하루 10시간 이상, 3일 동안 기존 대규모 게시판 프로젝트의 전체 로드맵을 완성하는 것입니다.** 단순 CRUD나 MVP만 완성하고 종료하는 계획이 아닙니다. REST API 기본기 S01~S08부터 기존 Phase 0~13의 대규모 단일 시스템 및 분산 시스템 실험까지 동일한 범위로 진행합니다. 3일은 집중 학습 목표이며, 이미 완료된 실험은 근거를 확인해 재사용하고 미완료·미검증 작업은 완료로 표시하지 않습니다.

기존 원칙을 축소하거나 폐기하지 않습니다. 기본 구현에서 출발하여 문제를 재현하고, 필요성을 확인한 뒤 설계·기술을 도입하고, 동일 조건에서 재측정합니다. [상세 로드맵](docs/ROADMAP.md)의 학습 범위, 관측·성능 검증, 장애 실험 및 완료 조건을 유지합니다. 일정 단축은 학습 밀도와 작업 진행 방식의 개선으로 달성하며, 필수 안전 요구사항이나 검증 기준을 완화하는 방식으로 달성하지 않습니다.

### 3일 진행 계획

아래는 전체 범위를 3일에 배치한 목표 일정입니다. 실제 선행 단계의 완료 조건을 충족해야 다음 단계로 진행합니다.

| 일차 | 구현·실험 목표 | 병행 학습 |
| --- | --- | --- |
| Day 1 (10시간 이상) | S01~S08, Phase 0~2: 환경 확인, Article CRUD, DTO/Validation, JPA·트랜잭션, 회원·필요한 인증/인가, 오류 처리와 테스트, 분산 ID·대량 데이터·인덱스·페이징·Replica/샤딩 실험, 계층형 댓글 | Java 객체·컬렉션·제네릭·예외, Spring Boot/MVC/DI, JPA, Spring Security, DB 인덱스·SQL |
| Day 2 (10시간 이상) | Phase 3~7: 좋아요와 동시성, 조회수·높은 쓰기 트래픽, Redis, 인기글·Kafka·Outbox, CQRS·캐시와 조회 최적화, 단일 시스템 통합 검증 | Java 동시성, 트랜잭션·락, Redis, 메시징, 캐시, 로그·메트릭·부하 테스트 |
| Day 3 (10시간 이상) | Phase 8~13: Modular Monolith, 서비스 분리, 서비스 간 통신과 장애 전파, 분산 데이터 일관성, Multi-instance/Load Balancing, 분산 관측·장애 실험, 전체 검증 | 모듈·서비스 경계, HTTP/네트워크, 분산 트랜잭션, 장애 복구, Metrics/Logs/Trace |

세부 실험은 위 표로 대체하지 않고 [ROADMAP.md](docs/ROADMAP.md)의 각 Phase를 기준으로 진행합니다. Phase 13 이후 추가 확장 후보는 기존과 같이 별도 선택 범위로 유지합니다.

### 빠르게 배우면서 직접 구현하는 방식

- **구현과 개념 학습을 병행합니다.** Java, Spring Boot, Spring MVC, JPA, Spring Security의 강의나 개념 학습이 모두 끝날 때까지 구현을 미루지 않습니다. 현재 기능에 필요한 개념을 짧게 확인하고 실제 코드에서 사용한 뒤 부족한 내용을 별도로 복습합니다.
- **구현 방법과 이유를 함께 학습합니다.** 각 기능에서 요구사항 → 변경 파일과 클래스의 역할 → 구현 순서 → 코드 작성 → 실행·디버깅 → 테스트 → 개선 이유 순으로 진행합니다. Controller/Service/Repository/Entity/DTO의 역할, 데이터 흐름, 선택한 설계의 근거를 이해합니다.
- **사용자가 애플리케이션 코드를 직접 작성합니다.** AI는 필요한 문법, 구현 순서, 메서드 구조, 요청된 예제 또는 완성 코드와 코드 블록별 핵심 설명을 제공합니다. 기존 규칙대로 명시적인 요청 없이 `src/main`을 수정하지 않습니다. 코드를 참고한 뒤 유사 기능을 더 적은 도움으로 구현하고 주요 흐름을 설명합니다.
- **AI 활용 역량도 함께 훈련합니다.** 목표·컨텍스트·제약·완료 기준을 포함한 프롬프트를 작성하고, 독립적인 문서 조사·코드 리뷰·테스트/측정 지원을 여러 에이전트에 병렬 위임합니다. 구현 의존성이 있는 작업은 순차적으로 진행하며, 에이전트 결과의 통합·검증과 설계 판단은 사용자가 담당합니다. 병렬화가 직접 구현을 대체하지 않도록 합니다.
- **학습 기록은 핵심에 집중합니다.** 긴 이론 문서보다 구현 중 발견한 문제, 해결 방법, 설계 이유, 실행 결과를 남깁니다. 기존 ADR·실험 자료는 보존하고 확인된 결과는 재사용합니다.

### 일차별 완료 및 최종 검증

- 기능 단위로 실제 실행·성공/실패 사례·데이터 상태를 확인하고, 구간 완료 시 관련 테스트를 검증합니다.
- 성능 및 장애 실험은 기존 기준선, 동일 조건 비교, SQL/실행 계획/로그/메트릭/Trace 등 해당 Phase의 근거를 남깁니다. 이미 검증된 기록과 새 실험 결과를 구분합니다.
- 다음 기능의 구현 순서와 핵심 클래스의 역할을 스스로 설명하고, 유사 기능을 직접 작성할 수 있는지를 확인합니다.
- 3일 종료 시 S01~S08과 Phase 0~13의 완료·부분 완료·미완료·미검증 상태를 구분하고, 미충족 항목은 원래 범위의 남은 작업으로 기록합니다. **3일 경과 자체, 에이전트의 구현 완료 보고, 코드량은 학습·실험 완료의 증거가 아닙니다.**

## 현행 학습 순서

```text
현재: Spring REST API 기초 S01~S08 (Article 최소 CRUD와 동작 확인)
→ 기본 게시판 완성 및 필요한 테스트
→ 필요할 때 Pure Java J01~J05 문법·객체 복습 / 작은 설계 보완
→ 기존 Phase 0~7의 대용량 단일 시스템 실험
→ 기존 Phase 8~13의 분산 시스템 실험
```

- **직접 구현:** 사용자가 `src/main`에 애플리케이션 코드를 작성하고, AI는 요청된 코드·짧은 설명을 제시하며 테스트·측정 도구를 지원합니다. 사용자 요청 없이 AI가 `src/main`을 바꾸지 않습니다.
- **학습 진행:** 긴 이론 글·자동 퀴즈·문서 제작을 필수로 하지 않습니다. 단순 구현 → 문제 재현 → 선택지 비교 → 개선 → 재검증의 순서를 지킵니다.
- **범위 제한:** Spring Security, JWT, Redis, Kafka, 샤딩, 분산 락, 복잡한 아키텍처 규칙과 관측 시스템을 기초 CRUD의 진입 조건으로 삼지 않습니다. 필요성·실험 목적이 있는 경우에만 개별적으로 다룹니다.

## REST API 기본 구현과 선택 복습

아래 S01~S08을 현재의 우선 진행 단위로 사용합니다. J01~J05는 Java 객체 문법이 막힐 때 **선택적으로 복습**하며, 선행 통과 조건으로 강제하지 않습니다.


| Slice | 구현할 내용 |
| --- | --- |
| J01 | Article 객체와 최소 비즈니스 규칙 |
| J02 | Map 기반 Article 저장소 |
| J03 | ArticleService와 CRUD |
| J04 | 예외 처리와 경계 조건 |
| J05 | 실행·JUnit·AssertJ 테스트 |
| S01 | 기존 Spring Boot·MySQL 환경 확인 |
| S02 | Controller·Service와 HTTP API |
| S03 | 요청·응답 DTO와 기본 Validation |
| S04 | JPA Entity·Repository·MySQL·트랜잭션 |
| S05 | CRUD·목록 조회·페이징 기초 |
| S06 | 필요한 시점에 Member·세션 기반 인증과 인가 |
| S07 | 전역 예외 처리와 오류 응답 |
| S08 | 기능 테스트·SQL·Actuator 검증 |

Pure Java 복습을 선택한 경우에만 이 저장소의 `io.github.guseoh.board.practice` 패키지를 사용합니다. **Article API 구현은 기존 `Member` 인증·Snowflake 설계와 독립적으로 시작**할 수 있습니다. 기존 Phase의 측정·실험 완료 기준은 변경하지 않으며, 이미 검증된 실험을 반복할 의무도 없습니다.

## 기존 Phase 0~13

**각 Phase의 세부 학습 범위·실험·완료 기준은 [docs/ROADMAP.md](docs/ROADMAP.md)를 따른다.** 기존 내용을 삭제하거나 단축하지 않고 별도 문서로 옮겼다.

| Part | Phase | 영역 |
| --- | --- | --- |
| 대규모 단일 시스템 | 0 | 시스템 기반과 개발 환경 |
| | 1 | 게시글과 분산 데이터베이스 |
| | 2 | 계층형 댓글 |
| | 3 | 좋아요와 동시성 |
| | 4 | 조회수와 높은 쓰기 트래픽 |
| | 5 | 인기글과 이벤트 기반 아키텍처 |
| | 6 | 게시글 조회 최적화 |
| | 7 | 전체 시스템 통합과 검증 |
| 분산 시스템 | 8 | Modular Monolith와 서비스 경계 |
| | 9 | Microservice 분리 |
| | 10 | 서비스 간 동기 통신과 장애 전파 |
| | 11 | 분산 데이터 일관성 |
| | 12 | Multi-instance와 Load Balancing |
| | 13 | Distributed Observability와 장애 실험 |

## 현재 실행 환경

Java 21 · Spring Boot 4.1.0 · Gradle 9.5.1 · Spring MVC · Spring Data JPA/Hibernate · MySQL 8.4 · Docker Compose · Validation · Actuator/Micrometer · JUnit/AssertJ/Testcontainers.

Windows PowerShell / IntelliJ를 기준으로 한다. 기존 포트는 Spring Boot `8081`, MySQL `3310`이다.

```powershell
docker compose up -d
.\gradlew.bat clean test
.\gradlew.bat bootRun
```

전체 테스트에는 Docker가 필요하다. Pure Java의 독립 JUnit 테스트는 MySQL 없이 실행할 수 있다. 현재 `spring.jpa.hibernate.ddl-auto=create`는 시작 시 스키마·데이터를 초기화할 수 있으므로 데이터 보존 실험 전에 검토한다.

## 현재 학습 상태 (원격 `main` 확인: 2026-11-21)

- **확인:** `main`에는 Spring Boot/MySQL 환경, `Member` 기본 모델, Snowflake/직접 할당 ID, 예외 처리, 요청 추적, `/ping`·`/ping/db`, 성능 실험·테스트 코드가 있습니다. 2026-11-19의 `main` CI는 성공했습니다.
- **별도 이력:** Phase 0의 DB 적재·장애 훈련과 Phase 1 일부(1-A 및 트랜잭션 실험)는 기록과 검증 근거가 있습니다. 이는 **REST API 기본기 완료**를 뜻하지 않습니다.
- **아직 완료라고 할 수 없음:** Article CRUD 및 Spring REST API S01~S08 전체. `phase/1b-signup` 등 진행 중인 브랜치는 `main`과 구분하고, 미병합 작업을 완료로 간주하지 않습니다.
- **다음 학습:** 기존 환경(S01)을 짧게 확인한 뒤 **S02 Article Controller → 기본 HTTP API**부터 진행합니다. 그다음 DTO/Validation → JPA 저장·조회 → 수정·삭제/트랜잭션 → 페이징 → 필요한 예외/테스트 순으로 확장합니다.

코드의 런타임·전체 테스트는 이번 문서 변경에서 다시 실행하지 않았습니다. 실제 진도는 해당 기능 구현과 테스트가 확인된 때에만 갱신합니다.

## 문서

- [상세 로드맵](docs/ROADMAP.md): 기존 Phase 0~13의 상세 범위·완료 기준
- [학습 인수인계](docs/PROJECT_HANDOFF.md): 코드 제공 방식·설계 학습·Git 운영
- [ChatGPT 프로젝트 지침 참고본](docs/CHATGPT_PROJECT_INSTRUCTIONS.md): 프로젝트 설정에 적용할 지침 텍스트
- [프로젝트 GitHub Wiki](https://github.com/guseoh/large-scale-board/wiki): 설계 ADR·실험 결과·과거 인수인계 원본
- [중앙 AI Wiki](https://github.com/guseoh/cs/tree/main/Wiki): 공통 학습 결정 및 현재 진행 방향 (특히 [BLR-0017](https://github.com/guseoh/cs/blob/main/Wiki/decisions/BLR-0017.md))
