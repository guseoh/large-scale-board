# 학습 진행 체크리스트

이 문서에서 완료한 범위와 다음 작업을 확인합니다. 기능의 실행 순서는 [학습 로드맵](LEARNING_ROADMAP.md), 기존 Phase별 실험·완료 조건은 [상세 로드맵](ROADMAP.md), 코드 작성과 협업 방식은 [인수인계](PROJECT_HANDOFF.md)를 따릅니다.

## 현재 상태와 바로 이어갈 작업 (2026-12-24 Chapter 중심 개편)

| 항목 | 현재 기록 |
| --- | --- |
| 새 실행 순서 | [C01~C18 강의 로드맵](LEARNING_ROADMAP.md) |
| 현재 Chapter | **C03 · 회원·인증·인가** — 기존 회원 코드와 작성자 소유권을 바탕으로 회원 가입·세션 인증·게시글 권한·실패 처리를 통합 구현. 이전 C03-S01 진행 범위는 그대로 이어감. 테스트·실행 검증 별도 보류 |
| 현재 코드 기준 | 최신 확인 `main` [`28a385a`](https://github.com/guseoh/large-scale-board/commit/28a385a059e737608d5e3ad2b9338c72f3dd730d)의 애플리케이션 코드 기준 [`1cace3c`](https://github.com/guseoh/large-scale-board/commit/1cace3c6824a19e9ae4e7a44423be7bea347a409): Lombok, Article 생성·상세·수정·삭제·목록, Member 기본 엔티티/저장·해시 구현, 초기 DDL에 nullable author_id FK 정의 확인. 작성자 엔티티 매핑과 회원 API는 미완료. |
| 검증 근거 | [CI #33](https://github.com/guseoh/large-scale-board/actions/runs/49991405976) 빌드 성공, compileTestJava/test NO-SOURCE. 현재 애플리케이션의 기능·DB 및 자동화 테스트 검증은 미확인. 과거 확인 근거는 아래 보존. |
| 현재 개선 범위 | [품질 게이트](PROJECT_HANDOFF.md#3-권장-코드-및-품질-게이트)에 따라 예외 및 API 계약·페이지 DTO·도메인 불변식·트랜잭션/정합성·DDL 적용·작성자 연결·테스트를 재검토. OOP·SOLID·Java·Spring·API/DTO·방어·예외·보안·DB/트랜잭션·동시성·유지보수성까지 모든 Chapter의 구현 범위에 동일한 품질 기준을 적용한다. 세부 개선은 예외 처리 등 각 범위별로 검토하며 구체 구조를 확정한다. |
| 검증 일정 | 현재는 구현 우선. 테스트 코드 작성·실행 및 기능/DB 검증은 별도 단계에서 진행 예정. 정적 품질 검토는 유지하고 보류 항목을 기록한다. |
| 기술 정책 | Flyway 미도입, 명시적 DDL 및 변경 SQL 관리. Docker·Testcontainers 등 신규 Docker 의존 실습은 후속 단계. 기존 Compose와 기록 보존. |
| 이어갈 작업 | 기존 가입 코드의 예외 책임과 중복 제약 등 품질을 검토하고 회원 API·작성자 매핑·세션 로그인/로그아웃·인증과 소유권에 따른 쓰기 제한 및 오류 응답을 하나의 C03 흐름으로 연결한다. 다음 Chapter는 C04. 검증은 별도 단계에 수행한다. |

### 새 Chapter 진도

아래는 신규 실행 순서의 진도다. 기존 검증 기록을 폐기하거나 처음부터 다시 작성할 필요는 없다. 기존 77개 공식 Slice ID 및 진도 단위는 폐지했다. Chapter별 실제 구현 범위와 남은 작업을 기록하며 설명 제공/사용자 구현/실행 검증을 구분한다. Chapter 전체 완료 조건을 충족한 경우에만 체크한다.

- [ ] **[C01 · 개발 환경과 현대적인 Spring Boot 기반](LEARNING_ROADMAP.md#c01)** — Lombok 적용 및 CI 빌드 확인; 현재 환경·테스트 DB 검증 등 완료 조건은 별도 확인.
- [ ] **[C02 · 게시글 API 완성](LEARNING_ROADMAP.md#c02)** — 생성·상세·수정·삭제·목록 코드 확인; 최신 기능/실패/회귀 테스트 미확인.
- [ ] **[C03 · 회원·인증·인가](LEARNING_ROADMAP.md#c03)** — 진행 중; 회원 기본 코드·DDL 확인, 회원 API/작성자 매핑·세션 인증·권한 및 실패 처리 미완료, 검증 보류
- [ ] **[C04 · 대용량 게시글 목록·ID·SQL](LEARNING_ROADMAP.md#c04)**
- [ ] **[C05 · 계층형 댓글](LEARNING_ROADMAP.md#c05)**
- [ ] **[C06 · 좋아요와 동시성](LEARNING_ROADMAP.md#c06)**
- [ ] **[C07 · 조회수·높은 쓰기 트래픽](LEARNING_ROADMAP.md#c07)**
- [ ] **[C08 · 이벤트 기반 아키텍처](LEARNING_ROADMAP.md#c08)**
- [ ] **[C09 · 인기글과 이벤트 집계](LEARNING_ROADMAP.md#c09)**
- [ ] **[C10 · 게시글 읽기 최적화·CQRS·캐시](LEARNING_ROADMAP.md#c10)**
- [ ] **[C11 · Spring Batch와 통계](LEARNING_ROADMAP.md#c11)**
- [ ] **[C12 · 게시글 검색](LEARNING_ROADMAP.md#c12)**
- [ ] **[C13 · 분산 데이터베이스](LEARNING_ROADMAP.md#c13)**
- [ ] **[C14 · 성능 분석과 튜닝](LEARNING_ROADMAP.md#c14)**
- [ ] **[C15 · 단일 시스템 통합 검증·장애 대응](LEARNING_ROADMAP.md#c15)**
- [ ] **[C16 · Modular Monolith에서 Microservice로](LEARNING_ROADMAP.md#c16)**
- [ ] **[C17 · 서비스 간 통신·분산 정합성·수평 확장](LEARNING_ROADMAP.md#c17)**
- [ ] **[C18 · 분산 관측·배포·운영](LEARNING_ROADMAP.md#c18)**

### 이전 단계의 대응

S01 → C01; S02~S05·S07~S08 → C02; S06 → C03. 기존 S단계 표와 Phase 0~13 체크리스트는 역사 및 검증 계약으로 유지한다. 새 변경의 회귀 확인을 거쳐 관련 증거를 연결한다.

### S01 재현 방법 (기존 Docker 기반 환경의 역사적 기록)

아래는 기존 Docker/MySQL 환경에서 확인했던 절차입니다. 신규 Docker 도입이 현재 학습의 요구사항은 아닙니다. 현재는 접근 가능한 MySQL을 사용하고 호스트에서 앱을 실행합니다. 이 기록은 재현성을 위해 보존합니다.

Windows PowerShell에서 프로젝트 루트 기준으로 실행합니다. `JAVA_HOME`이 JDK 21을 가리키는지 확인합니다.

```powershell
.\gradlew.bat --version
docker compose up -d --wait mysql
.\gradlew.bat bootRun
```

앱이 기동하면 다른 PowerShell 창에서 확인합니다.

```powershell
$health = Invoke-RestMethod http://localhost:8081/actuator/health
$health.status
$health.components.db.status
```

두 값이 모두 `UP`이면 S01을 체크합니다. 새 개발 MySQL은 기본 포트 `3311`과 독립 볼륨을 사용합니다. S01의 Hibernate 스키마 설정은 `none`입니다. 당시 게시글 테이블 생성은 첫 구현 단계에서 결정했습니다.

## 체크 및 인수인계 규칙

1. **시작할 때** `main`의 현재 커밋과 문서 상단의 현재 작업을 확인합니다.
2. **Chapter를 진행하거나 구현을 마칠 때** 실제 구현 범위·실패 조건·정적 검토와 후속 테스트 항목을 기록합니다. 현재는 테스트 작성/실행과 기능 검증을 별도 단계로 보류하며 사용자 요청에 맞춰 진행합니다. Phase는 [상세 로드맵](ROADMAP.md)의 해당 완료 조건과 실험 근거를 대조해 모두 충족했을 때 `[x]`로 체크합니다. 일부 구현·미실행·미검증이면 `[ ]`를 유지하고 확인한 범위와 보류 이유를 기록합니다.
3. **작업을 마치거나 넘길 때** 체크박스, 검증 기록, 다음 자연스러운 작업과 현재 Chapter를 함께 갱신합니다. 확인한 `main` 커밋과 재현 명령을 남깁니다.
4. **검증 범위를 기록합니다.** 기능 테스트, 성능·장애 실험, 실제 배포는 각자의 결과를 남깁니다. 재사용하는 실험은 당시 환경과 근거를 연결합니다. 여러 구간에서 Phase가 언급될 수 있으므로 완료 상태는 이 체크리스트에서 관리합니다.
5. **후속 검증 단계**에서는 실행 중인 개발용 MySQL을 재사용하고 앱을 호스트에서 실행합니다. 격리된 테스트 DB와 필요한 테스트 및 HTTP·DB 확인을 검증 요청 시 수행합니다. Docker 신규 도입·이미지 빌드·Testcontainers는 후속 단계에서 필요할 때 도입합니다. 테스트 DB는 격리하며 NO-SOURCE/0건을 테스트 검증으로 간주하지 않습니다.

## 기존 S01~S08 검증 상태

- [x] **S01 · 개발 환경 확인** — Java 21과 Docker, 앱 기동, MySQL 왕복을 확인합니다.
- [x] **S02 · HTTP API** — 게시글 생성 201과 Location, 상세 조회 200·404를 확인합니다.
- [x] **S03 · DTO·Validation** — 입력과 응답 모델을 확인하고 잘못된 요청에서 저장이 일어나지 않는지 검증합니다.
- [ ] **S04 · JPA·MySQL·트랜잭션** — 생성·조회 매핑과 DB 저장 행을 확인했습니다. 등록 SQL 관찰과 변경 실패 시 롤백 검증이 남았습니다.
- [ ] **S05 · 수정·삭제·목록** — 수정·삭제 후 DB 상태와 페이지 경계·고정 정렬을 검증합니다.
- [ ] **S06 · 회원·인증·인가** — 가입·로그인·로그아웃과 권한별 쓰기 동작을 새 구현에서 검증합니다.
- [ ] **S07 · 오류 응답** — 잘못된 입력 `400`과 없는 게시글 `404`를 확인했습니다. 권한 오류와 응답의 정보 노출 검증이 남았습니다.
- [ ] **S08 · 기능 통합 검증** — 컨트롤러·MySQL 통합 테스트, SQL·Actuator를 확인하고 해당 테스트 결과를 남깁니다.

## 기존 Phase 0~13

Phase 번호와 명칭은 저장소의 [Phase 0~13 상세 로드맵](ROADMAP.md)을 사용합니다.

- [ ] **[Phase 0 · 시스템 기반과 개발 환경](ROADMAP.md#phase-0-시스템-기반과-개발-환경)** — 새 `main`의 Phase 0 근거를 확인합니다. 초기화 전의 실험은 아래 검증 기록에서 확인할 수 있습니다.
- [ ] **[Phase 1 · 게시글과 분산 데이터베이스](ROADMAP.md#phase-1-게시글과-분산-데이터베이스)** — 게시글 구현, ID·인덱스·페이지네이션 비교, Replica·샤딩 검증.
- [ ] **[Phase 2 · 계층형 댓글](ROADMAP.md#phase-2-계층형-댓글)** — 댓글 모델별 읽기·쓰기·삭제 비용 비교.
- [ ] **[Phase 3 · 좋아요와 동시성](ROADMAP.md#phase-3-좋아요와-동시성)** — 중복과 Lost Update 재현, 정합성·락·재시도 방식 비교.
- [ ] **[Phase 4 · 조회수와 높은 쓰기 트래픽](ROADMAP.md#phase-4-조회수와-높은-쓰기-트래픽)** — MySQL과 Redis 방식 비교, 장애·종료 시 집계 차이 검증.
- [ ] **[Phase 5 · 인기글과 이벤트 기반 아키텍처](ROADMAP.md#phase-5-인기글과-이벤트-기반-아키텍처)** — Outbox, Kafka, 집계의 중복·지연·복구 검증.
- [ ] **[Phase 6 · 게시글 조회 최적화](ROADMAP.md#phase-6-게시글-조회-최적화)** — 읽기 모델과 캐시, 부하 감소 및 Redis 실패 시 동작 검증.
- [ ] **[Phase 7 · 전체 시스템 통합과 검증](ROADMAP.md#phase-7-전체-시스템-통합과-검증)** — 기능·성능·정합성·복구 결과 통합 검증.
- [ ] **[Phase 8 · Modular Monolith와 서비스 경계](ROADMAP.md#phase-8-modular-monolith와-서비스-경계)** — 모듈별 데이터 소유권과 트랜잭션 경계 확인.
- [ ] **[Phase 9 · Microservice 분리](ROADMAP.md#phase-9-microservice-분리)** — 분리 전후 변경 비용·배포 단위·장애 범위 비교.
- [ ] **[Phase 10 · 서비스 간 동기 통신과 장애 전파](ROADMAP.md#phase-10-서비스-간-동기-통신과-장애-전파)** — 지연·장애 주입, 타임아웃·재시도·격리 효과 검증.
- [ ] **[Phase 11 · 분산 데이터 일관성](ROADMAP.md#phase-11-분산-데이터-일관성)** — 이벤트 지연과 중복, 복구·보상·최종 상태 검증.
- [ ] **[Phase 12 · Multi-instance와 Load Balancing](ROADMAP.md#phase-12-multi-instance와-load-balancing)** — 다중 인스턴스 분산, 인증·정합성·병목 이동 검증.
- [ ] **[Phase 13 · Distributed Observability와 장애 실험](ROADMAP.md#phase-13-distributed-observability와-장애-실험)** — 로그·메트릭·Trace 연결, 장애 원인 규명과 복구 검증.

## 커뮤니티 확장 항목

아래는 과거 커뮤니티 확장 후보입니다. [개정 로드맵](LEARNING_ROADMAP.md#별도-선택-확장)에서 본 과정과 분리된 선택 심화로 관리합니다. 실제 착수할 범위와 검증 기준을 확인한 뒤 진행 상태를 기록합니다.

- [ ] **운영·신고** — 역할별 차단·숨김·복구와 처리 이력을 검증합니다.
- [ ] **정원제 모임** — 개설·신청·취소, 중복 요청, 마지막 자리 경쟁과 대기열 승격을 검증합니다.
- [ ] **모임 알림** — 신청 확정과 비동기 알림의 상태를 대조하고, 중복 이벤트와 중단 후 재처리를 검증합니다.
- [ ] **관리자 조회·검색·연동** — SQL·MyBatis·검색 인덱스 또는 외부 API의 적용 범위를 정하고 결과와 실패 조건을 검증합니다.
- [ ] **Spring Batch 통계** — 원본 집계와 배치 결과를 대조하고 재시작과 동일 기간 재집계 후 정확성을 검증합니다.

## 검증 기록

| 일자 · 항목 | 범위와 기준점 | 근거·결과 | 다음 작업 또는 남은 검증 |
| --- | --- | --- | --- |
| 2026-11-12 · Phase 0 | 기존 기반과 측정·장애 실험. 병합 커밋 [3b8bfa6](https://github.com/guseoh/large-scale-board/commit/3b8bfa66f5b478cc5f09ee6ccf51254ca08ba4ed) | [PR #4](https://github.com/guseoh/large-scale-board/pull/4), [적재 #2](https://github.com/guseoh/large-scale-board/issues/2), [MySQL 중단 #3](https://github.com/guseoh/large-scale-board/issues/3) | 당시 조건에서 검증한 결과입니다. 새 환경의 연결 확인은 S01에서 진행합니다. |
| 2026-11-19 · 회원·트랜잭션 일부 | 회원 엔티티, 비밀번호 인코더, 트랜잭션 실험. 병합 커밋 [5631212](https://github.com/guseoh/large-scale-board/commit/56312124163122bcf488f184bd2b474a748999d3) | [PR #5](https://github.com/guseoh/large-scale-board/pull/5)에 테스트 72개 통과 기록 | S06의 가입·로그인 HTTP 흐름 및 권한 테스트는 별도 확인이 필요합니다. |
| 2026-12-04 · S01 | `main` · [`f566abe`](https://github.com/guseoh/large-scale-board/commit/f566abebaf42d8786a2d52880cf067f9cb0d091c) | Gradle 9.5.1·Java 21.0.12, Docker 엔진 29.9.3, MySQL 8.4.11 healthy. `gradlew.bat bootRun --offline --console=plain`으로 기동 후 `curl.exe --noproxy "*" http://127.0.0.1:8081/actuator/health`에서 HTTP 200, 앱·DB 모두 UP. | 게시글 생성·상세 조회 |

이후에는 같은 형식으로 날짜, 단계, 테스트한 커밋·환경, 실행 명령 또는 PR·CI·실험 링크, 결과, 남은 작업을 한 줄씩 추가합니다.
| 2026-12-04 · 게시글 생성·상세 조회 | `main`의 `f566abe` 기반 작업 트리 · Java 21, 기존 MySQL 컨테이너 재사용 | 호스트 `gradlew.bat bootRun --offline --console=plain`으로 기동. 생성 `201`과 `Location`, 상세 `200`, 요청·응답·MySQL 저장값 일치, 공백 제목·잘못된 ID `400`, 없는 글 `404`, 실패 요청 전후 행 수 유지 확인. 검증용 행을 정리했습니다. | 수정·삭제·목록 Slice |
