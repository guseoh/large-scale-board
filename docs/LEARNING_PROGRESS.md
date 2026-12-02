# 학습 진행 체크리스트

이 문서에서 완료한 범위와 다음 작업을 확인합니다. 기능의 실행 순서는 [학습 로드맵](LEARNING_ROADMAP.md), 기존 Phase별 실험·완료 조건은 [상세 로드맵](ROADMAP.md), 코드 작성과 협업 방식은 [인수인계](PROJECT_HANDOFF.md)를 따릅니다.

## 현재 상태와 바로 이어갈 작업

| 항목 | 현재 기록 |
| --- | --- |
| 마지막 확인 | 2026-12-03. 원격 소스와 과거 실험 기록을 확인했습니다. 현재 작업 환경에서 앱·MySQL 기동과 API 실행은 검증 전입니다. |
| 현재 작업 | **S01 · 실행 환경 확인**. 학습 로드맵 0단계입니다. |
| 코드 기준 | 원격 [main의 문서·코드 기준 커밋](https://github.com/guseoh/large-scale-board/tree/dc7e184f537cd8ba483b63d8da3853bc57cadf10). 새 학습용 브랜치와 실제 기동 환경은 미확정입니다. 학습 문서의 검토본은 [PR #10](https://github.com/guseoh/large-scale-board/pull/10)에서 확인할 수 있습니다. |
| 확인할 파일 | [빌드 설정](../build.gradle), [Docker Compose](../compose.yaml), [앱 설정](../src/main/resources/application.yaml). |
| 다음 작업 | Java 21과 Docker를 확인한 뒤 로컬 MySQL과 앱을 실행합니다. `/api/v1/ping`과 `/api/v1/ping/db`가 성공하면 사용 환경과 확인 결과를 기록하고 **게시글 생성·상세 조회**로 들어갑니다. |
| 보류 사항 | 기존 MySQL 스키마·실험 데이터 보존 여부를 먼저 확인합니다. 앱 기본값인 `ddl-auto: create`는 기존 스키마를 재생성할 수 있습니다. 기존 DB를 환경 확인에 이용한다면 기동 옵션으로 스키마 생성을 끄고, 새 스키마 작업은 별도 개발 DB에서 진행합니다. |

Windows PowerShell에서 프로젝트 루트 기준으로 실행합니다. 포트 기본값은 앱 8081, 관리 8082, MySQL 3310입니다.

```powershell
java -version
docker compose up -d mysql
.\gradlew.bat bootRun --args="--spring.jpa.hibernate.ddl-auto=none"
```

앱이 기동한 뒤 다른 PowerShell 창에서 확인합니다.

```powershell
Invoke-RestMethod http://localhost:8081/api/v1/ping
Invoke-RestMethod http://localhost:8081/api/v1/ping/db
```

다른 채팅에서 이 작업을 이어갈 때는 다음 문장을 그대로 사용해도 됩니다.

> guseoh/large-scale-board의 최신 docs/LEARNING_PROGRESS.md를 읽어줘. main에 아직 없다면 열린 문서 PR #10의 진행표를 확인해줘. 현재 작업과 다음 작업을 확인하고, 실제 학습 브랜치·커밋 및 관련 테스트 결과를 대조한 뒤 이어서 진행해줘. 완료 조건을 충족한 항목은 체크하고 검증 근거와 다음 작업을 갱신해줘.

## 체크 및 인수인계 규칙

1. **시작할 때** 현재 작업 브랜치와 커밋을 확인하고 이 문서의 **현재 상태와 바로 이어갈 작업**부터 읽습니다. 공개 기준은 최신 `main`입니다. 진행 중인 PR이나 지정된 학습 브랜치에 더 최근 기록이 있으면 브랜치와 커밋을 함께 확인하고 읽습니다.
2. **Slice를 마칠 때** 코드가 동작하는 요청이나 테스트와 실패 조건을 확인합니다. Phase는 [상세 로드맵](ROADMAP.md)의 해당 완료 조건과 실험 근거를 대조해 모두 충족했을 때 `[x]`로 체크합니다. 일부 구현·미실행·미검증이면 `[ ]`를 유지하고 확인한 범위와 보류 이유를 기록합니다.
3. **작업을 마치거나 넘길 때** 체크박스, 검증 기록, 문서 상단의 다음 작업을 같은 변경에서 갱신합니다. 테스트나 실험을 수행한 정확한 브랜치·커밋과 재현 명령을 남깁니다. 열린 PR의 결과는 그 브랜치의 결과로 기록하고 `main` 반영 여부는 병합 상태를 확인해 기록합니다.
4. **검증 범위를 기록합니다.** 기능 테스트, 성능·장애 실험, 실제 배포는 각자의 결과를 남깁니다. 재사용하는 실험은 당시 환경과 근거를 연결합니다. 여러 구간에서 Phase가 언급될 수 있으므로 완료 상태는 이 체크리스트에서 관리합니다.

## Spring REST API 기본기

- [ ] **S01 · 개발 환경 확인** — Java 21과 Docker, 앱 기동, MySQL 왕복을 확인합니다.
- [ ] **S02 · HTTP API** — 게시글 생성 201과 Location, 상세 조회 200·404를 확인합니다.
- [ ] **S03 · DTO·Validation** — 입력과 응답 모델을 확인하고 잘못된 요청에서 저장이 일어나지 않는지 검증합니다.
- [ ] **S04 · JPA·MySQL·트랜잭션** — 엔티티 매핑, 등록 SQL, DB 행, 변경 실패 시 롤백을 확인합니다.
- [ ] **S05 · 수정·삭제·목록** — 수정·삭제 후 DB 상태와 페이지 경계·고정 정렬을 검증합니다.
- [ ] **S06 · 회원·인증·인가** — 로그인·로그아웃과 권한별 쓰기 동작을 검증합니다. 회원의 기존 모델·비밀번호 인코더 구현은 [PR #5](https://github.com/guseoh/large-scale-board/pull/5)의 근거를 재사용합니다.
- [ ] **S07 · 오류 응답** — Validation 실패, 없는 리소스, 인증·인가 오류별 응답과 정보 노출 여부를 확인합니다.
- [ ] **S08 · 기능 통합 검증** — 컨트롤러·MySQL 통합 테스트, SQL·Actuator를 확인하고 해당 테스트 결과를 남깁니다.

## 기존 Phase 0~13

Phase 번호와 명칭은 저장소의 [Phase 0~13 상세 로드맵](ROADMAP.md)을 사용합니다.

- [x] **[Phase 0 · 시스템 기반과 개발 환경](ROADMAP.md#phase-0-시스템-기반과-개발-환경)** — 기존 기반·측정 작업을 완료한 이력입니다. [기반 PR #4](https://github.com/guseoh/large-scale-board/pull/4), [적재 실험 #2](https://github.com/guseoh/large-scale-board/issues/2), [MySQL 장애 훈련 #3](https://github.com/guseoh/large-scale-board/issues/3)의 결과를 재사용합니다. 이번 실행 환경 확인은 S01에서 따로 체크합니다.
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

아래는 [확장 학습 로드맵](LEARNING_ROADMAP.md)의 구현·실험 후보입니다. 실제 착수할 범위와 검증 기준을 확인한 뒤 진행 상태를 기록합니다.

- [ ] **운영·신고** — 역할별 차단·숨김·복구와 처리 이력을 검증합니다.
- [ ] **정원제 모임** — 개설·신청·취소, 중복 요청, 마지막 자리 경쟁과 대기열 승격을 검증합니다.
- [ ] **모임 알림** — 신청 확정과 비동기 알림의 상태를 대조하고, 중복 이벤트와 중단 후 재처리를 검증합니다.
- [ ] **관리자 조회·검색·연동** — SQL·MyBatis·검색 인덱스 또는 외부 API의 적용 범위를 정하고 결과와 실패 조건을 검증합니다.
- [ ] **Spring Batch 통계** — 원본 집계와 배치 결과를 대조하고 재시작과 동일 기간 재집계 후 정확성을 검증합니다.

## 검증 기록

| 일자 · 항목 | 범위와 기준점 | 근거·결과 | 다음 작업 또는 남은 검증 |
| --- | --- | --- | --- |
| 2026-11-12 · Phase 0 | 기존 기반과 측정·장애 실험. 병합 커밋 [3b8bfa6](https://github.com/guseoh/large-scale-board/commit/3b8bfa66f5b478cc5f09ee6ccf51254ca08ba4ed) | [PR #4](https://github.com/guseoh/large-scale-board/pull/4), [적재 #2](https://github.com/guseoh/large-scale-board/issues/2), [MySQL 중단 #3](https://github.com/guseoh/large-scale-board/issues/3) | 당시에 검증한 결과를 재사용합니다. 새 환경의 연결 확인은 S01에서 진행합니다. |
| 2026-11-19 · 회원·트랜잭션 일부 | 회원 엔티티, 비밀번호 인코더, 트랜잭션 실험. 병합 커밋 [5631212](https://github.com/guseoh/large-scale-board/commit/56312124163122bcf488f184bd2b474a748999d3) | [PR #5](https://github.com/guseoh/large-scale-board/pull/5)에 테스트 72개 통과 기록 | S06의 가입·로그인 HTTP 흐름 및 권한 테스트는 별도 확인이 필요합니다. |
| 2026-12-03 · 새 학습 시작점 | 원격 코드·문서·기존 기록 검토 | [README](../README.md), [학습 로드맵](LEARNING_ROADMAP.md) | S01부터 시작합니다. 로컬 기동과 API는 검증 전입니다. |

이후에는 같은 형식으로 날짜, 단계, 테스트한 커밋·환경, 실행 명령 또는 PR·CI·실험 링크, 결과, 남은 작업을 한 줄씩 추가합니다.
