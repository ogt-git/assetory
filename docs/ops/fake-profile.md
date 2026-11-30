# fake 프로필 — 데모 계정으로 화면 확인하기

> 관련: C1(fake 프로필 + 데모 계정), FAKE-1(가짜 OpenAI), 05 §4.7 · §4.8(asset_snapshots · asset_detail_snapshots), 01 §14 #19(누락일 표시)
> 실제 한투 · CODEF 키나 계좌 없이, 며칠 치 자산 기록이 쌓인 상태를 브라우저에서 확인하기 위한 **로컬 전용** 실행 방식이다.

---

## 1. 실행

Docker가 켜져 있어야 한다(MySQL · Redis를 Testcontainers로 띄운다).

```bash
cd backend && ./gradlew bootTestRun
```

```bash
cd frontend && npm run dev
```

- 백엔드는 `http://localhost:8080`, 프론트는 `http://localhost:5173`(`/api`는 8080으로 프록시).
- 로그에 `[FakeSeed] 데모 데이터 준비 완료`가 찍힌 뒤 로그인한다. 서버는 그 전에 이미 요청을 받지만, 시드가 끝나기 전에는 계정이 없다.
- 기동부터 시드 완료까지 약 80초(컨테이너 약 20초 · 스프링 초기화 · 시드 약 27초, 2026-10-30 측정).
- 일반 `./gradlew bootRun`(local 프로필)과 같은 8080 포트를 쓰므로 **둘 중 하나만** 띄운다.
- Swagger: `http://localhost:8080/swagger-ui/index.html` (fake에서는 켜져 있다).

### 종료

- 터미널에서 실행했으면 Ctrl+C로 끈다. 컨테이너는 앱 JVM이 끝나면 자동으로 정리된다.
- Windows에서 Gradle 작업만 끊기고 앱이 남아 8080을 계속 잡는 경우가 있었다. 포트가 안 풀리면 8080을 잡은 java 프로세스를 직접 종료한다.

```powershell
Get-NetTCPConnection -LocalPort 8080 -State Listen | Select-Object -ExpandProperty OwningProcess -Unique | ForEach-Object { Stop-Process -Id $_ -Force }
```

## 2. 매번 초기화

- 기동할 때마다 **새 MySQL · Redis 컨테이너**를 만들고 데모 데이터를 다시 넣는다. 화면에서 바꾼 데이터(수기 자산, 연동, 새로 만든 계정)는 재기동하면 사라진다.
- docker-compose의 로컬 DB(`docker compose up -d`)는 쓰지도 바꾸지도 않는다.
- 날짜는 **기동한 날의 직전 평일**을 마지막 기록일로 해서 거꾸로 만든다. 언제 띄워도 최근 데이터처럼 보인다. 평일을 모두 거래일로 보고 공휴일은 무시한다.

## 3. 데모 계정

비밀번호는 모든 계정 공통 `Demo1234!` — **로컬 전용 더미 값**이다. 실제 서비스 · 다른 환경에 쓰지 않는다.

| 계정 | 상황 | 자산 | 기록 | 확인할 화면 상태 |
|---|---|---|---|---|
| `demo1@assetory.test` | 기본(1년 이상) | 삼성증권 계좌(예수금 + 005930 · 000660 · 069500 · 035720), 정기예금, 현금 | 400 평일 | 전일 · 전월 · 전년 증감, 1개월 · 1년 · 전체 추이, 급등 · 급락일, 추가 매수 · 전량 매도, 누락일(PARTIAL 3 · FAILED 1) |
| `demo2@assetory.test` | 최근 누락 | 삼성증권 계좌(연동 상태 AUTH_FAILED), 현금 | 30 평일 | 최근 2일 PARTIAL — 직전 COMPLETE 금액과 기준 날짜 표시(#19), 부분 금액 숨김 |
| `demo3@assetory.test` | 연동 직후 | 삼성증권 계좌(예수금 + 035720) | 1일 | 비교 대상 없음(전일 대비 `available=false`) |
| `demo4@assetory.test` | 빈 계정 | 없음 | 없음 | 기록 없음 · 연동 유도 |

### demo1 이벤트 날짜

마지막 기록일에서 **몇 평일 전**인지로 정해져 있다. 실제 날짜는 기동일에 따라 바뀐다.

| 평일 전 | 이벤트 | 기록 상태 |
|---|---|---|
| 300 | 069500 시세 수집 실패 | PARTIAL |
| 200 | 005930 전 거래일 대비 +7% | COMPLETE |
| 150 | 035720 시세 수집 실패 | PARTIAL |
| 120 | 005930 10주 추가 매수(20주 → 30주) | COMPLETE |
| 90 | 증권 계좌 · 수기 자산 모두 실패 | FAILED |
| 60 | 000660 5주 전량 매도 | COMPLETE |
| 45 | 035720 전 거래일 대비 −8% | COMPLETE |
| 20 | 증권 계좌 수집 실패 | PARTIAL |
| 5 | 005930 전 거래일 대비 +6.1% (B5 추가) | COMPLETE |
| 0 (마지막 기록일) | 035720 전 거래일 대비 −6.3% · 069500 −5.4% (작업 13 — 변화 카드) | COMPLETE |

### demo1 이벤트별 근거 · 지수 (B5)

급등락 이벤트 3개마다 시연할 상태가 하나씩 있다. 시드가 가짜 서버에 데이터를 등록한 뒤 **실제 수집 서비스**를 돌려 넣는다(DB 직접 insert 없음).

| 평일 전 | 종목 | 공시 | 뉴스 | KOSPI · KOSDAQ | 분석 상태 · 시연 |
|---|---|---|---|---|---|
| 200 | 005930 +7% | 없음 | 없음 | 거의 평탄(+0.1%) | **NO_EVIDENCE** · NOT_FOUND — 근거 0건 "찾지 못함"(FR-CA-07), 개별 움직임 |
| 45 | 035720 −8% | 2건(B · I) | 없음 — 기사를 등록하지 않는다(보관 기간 20일이 지난 날짜). 수집 기록 건수도 공시 2건뿐이라 화면은 "보관 기간 지남"이 아니라 "보도 없음"으로 나온다 | 같은 방향으로 크게(KOSPI −4.5% · KOSDAQ −4%) | **FAILED**(요약 실패, 시도 1) · RELATED_FOUND — 공시만, 요약 시드가 500 실패로 만든다 |
| 45 | 069500(ETF) −5.5% | 수집 대상 아님 | 수집 대상 아님 | KOSPI −4.5% | **NO_EVIDENCE · MARKET_MOVE** — 초과 변동 −1.0%p, 시장 동반(Q-1 · Q-2) |
| 0 | 035720 −6.3% · 069500(ETF) −5.4% | 없음(035720) · 수집 대상 아님(069500) | 없음 | 평소 변동(±0.8% 안) | **NO_EVIDENCE · NOT_FOUND** 2건 — 대시보드 변화 카드의 하락 이벤트 2장(작업 13) |
| 5 | 005930 +6.1% | 2건(B · I) | 기사 5건 등록 → **4건 저장** | 거의 평탄(+0.1%) | **ANALYZED** · RELATED_FOUND — 공시 + "같은 날 보도" + 요약 문장 |

- 5평일 전 기사 5건: 장중(10:30) · **장 마감 후(16:10, FR-CA-08 구분)** · 제목에 종목명이 없는 업종 기사(남는다) · 같은 원문 URL 재전송(10:35) · 전날 기사. 같은 원문 URL 2건은 중복 제거로 1건만 남는다 — 실측(2026-11-30)에서는 10:35 재전송본이 남고 10:30 기사가 빠졌다. 저장 4건 = 재전송 · 업종 · 장 마감 후 · 전날
- 지수 · 지표는 마지막 기록일과 이벤트일마다 `MacroIndicatorCollectService`를 돌려 넣는다(45일 창 — 이벤트일 · 전일이 채워진다). 기준금리는 값만(변동률 NULL), 원/달러는 직접 계산.
- 공시 보고서명 · 기사 제목 · 링크(`news.demo.example`)는 모두 지어낸 문구다. 실제 공시 · 기사와 관계없다. 가짜 DART 고유번호도 더미(`9000000x`)다.
- **ETF는 시장 비교만** — ETF(069500)는 공시 · 뉴스 수집 대상이 아니고(FR-CA-01 · 02), 급락일에 KOSPI와 함께 떨어지는 시장 동반 사례로 쓴다. 가짜 한투 종목정보는 데모 종목 모두 `mket_id_cd = STK`(KOSPI 비교)다.
- 이벤트를 추가해 마지막 5평일의 005930 가격이 이전 데모보다 약 6% 높다(demo1 · demo2 최근 금액이 조금 바뀜).

- 달이 바뀐 첫 평일마다 현금이 50만 원 늘어난다 — "기타 자산 변화"가 보이게 하기 위한 값이다.
- FAILED 날은 수기 자산 값도 비워서 만들었다. 실제 배치에서는 수기 자산 값이 항상 있으므로 수기 자산이 있는 사용자는 FAILED가 되지 않는다. 화면의 FAILED 표시 확인용이다.
- 시세 수집 실패로 둔 (종목, 날짜)는 `stock_prices`에도 없다.

### demo1 요약 데모 (작업 9, FAKE-3 최소 범위)

근거 수집이 끝난 뒤(COLLECTING) 시드가 가짜 OpenAI에 종목별 시나리오를 등록하고 **실제 `CauseSummaryService`**를 돌린다(DB 직접 insert 없음, `DemoSummarySeeder`).

| 평일 전 | 종목 | 가짜 OpenAI 시나리오 | 결과 |
|---|---|---|---|
| 5 | 005930 삼성전자 | 정상 문장(숫자 없음 — 출력 검사 통과) | ANALYZED, 시도 1, 연결 이벤트 `summary_provided = true` |
| 45 | 035720 카카오 | 500(SERVER_ERROR, 재시도 가능한 오류) | FAILED, 시도 1, 요약 없음 |

- fake는 근거 재수집(30분 재시도 실행)이 꺼져 있어 FAILED가 그대로 남는다. 401은 설정 오류로 분류돼 재시도 실행의 요약을 멈추므로 쓰지 않는다.
- 10평일 전 035720(공시 없음 · 뉴스만)은 SUMMARY_SKIPPED라 요약 대상이 아니다 — 카카오에 500이 걸려 있어도 호출되지 않는다.
- 가짜 서버는 **종목명으로만** 매칭한다. 같은 종목의 다른 날짜에 다른 결과를 줄 수 없어, 한도 초과 · 장 마감 후만 같은 나머지 시나리오(FAKE-3)는 등록 키에 날짜를 넣는 확장이 필요하다.
- 시드 로그 `[FakeSeed] 데모 데이터 준비 완료` 의 `요약 [...]`에 대상별 결과(종목@날짜=결과/상태)만 남긴다(요약 본문 없음).

## 4. 가짜 외부 연동

| 대상 | 동작 |
|---|---|
| 한투 | E2E용 가짜 서버(`FakeKisServer`)를 띄우고 `assetory.kis.base-url`을 그 주소로 바꾼다. 실제 `KisApiClient` · 토큰 관리를 그대로 거친다. 시세는 데모 시세와 같다. **업종지수(KOSPI 0001 · KOSDAQ 1001)** 도 데모 시계열을 준다(B5) |
| DART | 가짜 서버(`FakeDartServer`) — `/api/list.json`(고유번호 · 유형 · 접수일 범위 · 페이지) · `/api/corpCode.xml`(등록 회사로 ZIP 즉석 생성). 실제 `DartApiClient` · 고유번호 캐시를 그대로 거친다. 더미 키 `fake-only-dart-api-key` |
| 네이버 뉴스 | 가짜 서버(`FakeNaverNewsServer`) — `/search/v1/news`(종목명 검색, 최신순 · 페이지). 실제 `NaverNewsApiClient`를 그대로 거친다. 더미 키 `fake-only-naver-client-id` · `fake-only-naver-client-secret` |
| ECOS | 가짜 서버(`FakeEcosServer`) — `/api/StatisticSearch/{키}/…`(경로에서 통계표 · 기간 · 항목). 실제 `EcosApiClient`를 그대로 거친다. 더미 키 `fake-only-ecos-api-key` |
| OpenAI | 가짜 서버(`FakeOpenAiServer`, FAKE-1) — `POST /v1/chat/completions`. 실제 `OpenAiApiClient`를 그대로 거친다. 더미 키 `fake-only-openai-api-key` · 모델 `fake-only-model`. 응답은 **종목별 등록**: 문장(`respond`) 또는 실패 모드(`fail` — 401 · 500, `slow` — 지연). user 메시지에서 가장 먼저 나오는 등록 종목명으로 고른다(같은 위치면 긴 이름). 등록이 없으면 기본 문장 "주가가 움직인 날 앞뒤로 접수된 공시가 있었습니다." 데모 시드는 005930 · 035720 두 분석에만 시나리오를 등록한다(아래 "요약 데모") |
| CODEF | `FakeCodefApiClient`가 고정 응답을 준다. 연동은 항상 성공한다(새로 연동한 계좌는 예수금 100만 원 + 005930 10주 + 069500 5주 + 000660 3주 — 000660은 Q-4 소급 전용 분석 시연용). demo1 · demo3 수동 새로고침은 마지막 기록과 같은 구성을 받는다 |
| 메일 | 보내지 않고 인증코드를 로그에 출력한다(`[LocalMail]`). 화면에서 가입 · 비밀번호 재설정을 시험할 때 로그에서 코드를 본다 |
| 일일 배치(16:00) | 꺼져 있다. 기록은 시드가 넣는다 |
| 근거 재수집(30분) | 꺼져 있다(`assetory.analysis.retry.enabled: false`). 데모 근거는 시드가 실제 수집 서비스로 넣는다 |
| 뉴스 보관 기한 삭제(03:30) | 꺼져 있다(매번 새 DB) |

- 가짜 DART · 네이버 · ECOS 서버는 공식 문서 기준 형식이다(실응답 미대조). **B0 실호출 결과가 문서와 다르면 함께 고칠 파일**:
  - 픽스처: `backend/src/test/resources/dart/*.json` · `naver/*.json` · `ecos/*.json` · `kis/index-daily-*.json`
  - 가짜 서버: `backend/src/test/java/.../e2e/FakeDartServer.java` · `FakeNaverNewsServer.java` · `FakeEcosServer.java` · `FakeKisServer.java`(업종지수)
- 가짜 OpenAI 서버도 공식 문서 기준 가정 형식이다(실응답 미대조). **작업 6 실호출(`llmLiveTest`) 결과가 다르면 함께 고칠 파일**:
  - 픽스처: `backend/src/test/resources/openai/*.json`
  - 가짜 서버: `backend/src/test/java/.../e2e/FakeOpenAiServer.java`(응답 · 오류 본문, 요청 형식 검사)
  - 클라이언트 테스트: `backend/src/test/java/.../ai/openai/OpenAiApiClientTest.java` · `OpenAiResponseParserTest.java`
- **fake에 실제 OpenAI 키를 넣지 않는다.** 기동할 때 OpenAI base-url이 가짜 서버가 아니거나 키가 `fake-only-`로 시작하지 않으면 기동이 실패한다(`FakeOpenAiConfig`). 실패하면 환경변수 `OPENAI_API_KEY` · `ASSETORY_AI_OPENAI_API_KEY` · `ASSETORY_AI_OPENAI_BASE_URL`을 지우고 다시 띄운다

- **가격은 가짜다.** 종목코드 · 이름만 실제 값이고, 시세는 고정 시드로 만든 값이라 실제 가격과 관계없다.
- 계좌번호 · connectedId · 키는 모두 더미 값이다.
- demo2는 인증 만료 계좌라 수동 새로고침 대상이 아니다(`CONNECTION_NOT_FOUND`, 기존 규칙).

### 대시보드 오늘의 변화 카드 시연 (작업 13)

마지막 기록일(0평일 전)에 demo1 보유 종목 035720 · 069500이 함께 내린다(감지 시드 · 근거 수집 대상 — `DemoScenario.detectionDates()` · `evidenceTargets()`). 남은 보유 종목 005930은 평소 변동이라 **"가장 선방한 종목"** 후보다(부호는 기동일마다 달라질 수 있다 — 2026-11-30 기동 실측 +₩12,090).

| 계정 | 대시보드 ① | 볼 것 |
|---|---|---|
| demo1 | "MM/DD 기준" + 하락 카드 2장(035720 · 069500, 근거 0건) + 선방 카드(005930) | 하락 카드 → S-04(근거 0건 템플릿), 선방 카드 → S-02 그 날짜 |
| demo3 | 이벤트 없음(감지는 demo1에만 돈다, 기록 1일이라 전일 대비도 없음) | 대체 카드 또는 빈 상태. 마지막 날 035720 하락으로 총자산은 이전보다 작다 |
| demo2 | 최근 2일 PARTIAL → 기준일은 그 전 COMPLETE 날 | 이벤트 없음 → 대체 카드 또는 빈 상태 |

### 직접 등록한 자산(수기 예금 · 적금 · 현금) 시연 절차 (작업 12)

계좌 연동 화면(S-10) 아래 "직접 등록한 자산" 영역에서 한다. 이름 · 금액은 지어낸 값만 쓴다.

| 계정 | 할 일 | 볼 것 |
|---|---|---|
| demo1 | 목록 → "생활비 통장"(현금) [수정] → 금액 변경 → 저장 | 목록에 바로 반영 + "수정 내용은 다음 자산 기록부터 반영돼요". 대시보드 · 자산 기록은 그대로(fake는 일일 배치 꺼짐) |
| demo1 | "정기예금" [수정] | 유형은 읽기 전용("바꾸려면 삭제 후 새로 등록"), 금리 · 날짜 · 원금 · 기간이 채워짐. 금리 150 → 서버 문구 |
| demo4 | [자산 등록] → 예금 → 가입일 · 만기일 입력 | 기간 자동 계산(예: 2027-01-15 → 2027-07-14 = 5개월, 03-31 → 09-30 = 6개월). 만기일 ≤ 가입일이면 서버 문구 |
| demo4 | [자산 등록] → 현금(입출금 포함) → 0원 → 금액 입력 | 0원은 서버 문구 + "0원이 되면 삭제해 주세요". 정상 금액은 등록됨 |
| demo4 | 등록한 현금 [삭제] → 확인 | "지난 자산 기록은 그대로 남아요…" → 목록에서 빠짐 |

- 화면에서 등록 · 수정한 값은 재기동하면 사라진다(§2).

### 가입 · 비밀번호 재설정 시연 절차 (작업 11)

메일은 보내지 않는다. 인증코드는 서버 로그 `[LocalMail] … code=NNNNNN`에서 읽는다(시연 때 로그 창을 함께 띄운다). 이메일은 `@assetory.test` 더미 주소만 쓴다.

| 순서 | 할 일 | 볼 것 |
|---|---|---|
| 1 | 로그인 화면 [회원가입] → 새 이메일(예: `newuser1@assetory.test`) → [인증코드 받기] | 2단계 + "60초 뒤에 다시 받을 수 있어요" 타이머 |
| 2 | 틀린 코드 → 로그의 코드 | 틀리면 같은 단계 · 코드 칸만 비움. 5번 틀리면 1단계로(이메일 유지) |
| 3 | 닉네임 · 비밀번호 · 약관 → [가입하기] | 정책 위반은 서버 문구 + 비밀번호 칸 비움. 성공하면 자동 로그인 → 계좌 연동 화면 |
| 4 | demo1 이메일로 가입 시도 | "이미 사용 중인 이메일입니다." |
| 5 (마지막) | 로그인 화면 [비밀번호를 잊으셨나요?] → demo4 → 로그의 코드 + 새 비밀번호 | 로그인 화면에 "비밀번호를 바꿨어요…" + 이메일 미리 채움 → 새 비밀번호로 로그인 |

- **비밀번호 재설정은 마지막에** 한다. 같은 기동 안에서는 demo4 비밀번호가 바뀐 채로 남는다(재기동하면 `Demo1234!`로 초기화 — §2). 중간에 하려면 같은 비밀번호로 되돌린다.
- 가입 안 된 이메일로 재설정을 요청해도 같은 안내가 나오고, 코드 확인에서 "만료"로 1단계로 돌아간다(가입 여부를 드러내지 않음). 가입 화면의 코드 요청은 가입된 이메일이면 409를 돌려준다(이식 코드 동작).

### 계좌 연동 화면(S-10) 시연 절차 (작업 10)

입력값은 아래 더미 값만 쓴다(실제 아이디 · 비밀번호 · 계좌번호 금지). 가짜 CODEF는 인증 방식과 값에 관계없이 성공한다.
예: 아이디 `test-only-id`, 비밀번호 `test-only-pw`, 계좌번호 `00000000001`. 인증서 방식은 아무 파일이나 `.der` · `.key`로 골라 전송까지만 확인한다.

| 계정 | 순서 | 볼 것 |
|---|---|---|
| demo4 | 대시보드 [계좌 연동] → 증권사 선택 → [아이디] → 입력 → [연결하기] | "아직 수집 기록이 없어요" → 몇 초 뒤 마지막 수집 시각 표시(자동 갱신). 대시보드는 "아직 자산 기록이 없어요" 그대로(일별 기록은 정해진 시각에만 — fake는 일일 배치 꺼짐) |
| demo4 | [증권 계좌 새로고침] 두 번 | 계정별 "완료" + 다음 가능 시각 → 쿨다운 "N분 N초 뒤에 다시 시도할 수 있어요"(5분) |
| demo4 | [해지] → 확인 → 같은 증권사 다시 연결 | 해지 확인 문구 → 빈 목록 → 다시 연결하면 정상 + 수집 시각 갱신, 현재 보유 종목 다시 채워짐 |
| demo2 | 삼성증권 "인증 실패" → [다시 연결] | 증권사가 미리 선택된 폼 → 연결 → "정상", 수집 시각 갱신 |
| demo1 | 삼성증권을 새로 연결 | "이미 연동된 금융기관입니다." |

- 일부 계좌만 실패하는 새로고침(502)은 가짜 CODEF가 항상 성공해 재현되지 않는다.

## 5. 구성 — 운영 jar에 포함되지 않음

fake 코드와 설정은 **테스트 소스에만** 있다. `./gradlew bootJar` 결과물에 들어가지 않는다(2026-10-30 jar 목록 검사로 확인).

| 파일 | 역할 |
|---|---|
| `backend/src/test/java/.../fake/FakeAssetoryApplication.java` | `bootTestRun` 진입점. 원래 앱에 아래 설정을 붙이고 `fake` 프로필만 켠다(`local` · `application-local.yml`은 읽지 않음) |
| `FakeInfraConfig` | MySQL · Redis 컨테이너, 로그 출력 메일 |
| `FakeKisConfig` | 가짜 한투 서버 + base-url 교체 |
| `FakeCodefConfig` · `FakeCodefApiClient` | 가짜 CODEF(`@Primary`) |
| `FakeEvidenceConfig` | 가짜 DART · 네이버 · ECOS 서버 + base-url 교체 (B5) |
| `FakeOpenAiConfig` | 가짜 OpenAI 서버 + base-url 교체, 기동 시 base-url · 키 검사 (FAKE-1) |
| `FakeSeedConfig` · `DemoDataSeeder` | 기동 직후 데모 데이터 시드. 기록은 실제 `SnapshotSaveService`로 날짜 오름차순 저장. 순서 = 시세 → 지수 · 지표 → 기록 → 급등락 감지 → 근거 → 요약 |
| `DemoEvidenceSeeder` | 지수 · 지표 · 근거 데모 — 가짜 서버 등록 후 실제 `MacroIndicatorCollectService` · `EvidenceCollectService` 실행 (B5, 빈 아님). 수집 대상 목록은 `DemoScenario.evidenceTargets()` |
| `DemoSummarySeeder` | 요약 데모 — 가짜 OpenAI 시나리오 등록 후 실제 `CauseSummaryService` 실행, 근거 다음 순서 (작업 9, 빈 아님, `DemoSummarySeederIntegrationTest`) |
| `DemoScenario` | 날짜 · 시세 · 수량 · 수집 결과 · 지수 · 지표 · 공시 · 기사를 만드는 순수 계산(`DemoScenarioTest`로 고정) |
| `backend/src/test/resources/application-fake.yml` | 더미 키(한투 · CODEF · DART · 네이버 · ECOS), 쿠키 Secure false, Swagger 켬, 일일 배치 · 뉴스 삭제 · 근거 재수집 끔 |

- fake 설정은 모두 `@TestConfiguration`이라 기존 `@SpringBootTest`의 컴포넌트 스캔에 잡히지 않는다(`FakeProfileIsolationTest`).
- 주의: 테스트 소스에 `@Component` · `@Configuration` 클래스를 새로 만들면 `bootTestRun` 실행 때 스캔에 잡힌다. 테스트 전용 설정은 `@TestConfiguration`으로 만든다.
