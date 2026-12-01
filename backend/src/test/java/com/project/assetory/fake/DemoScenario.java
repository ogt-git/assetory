package com.project.assetory.fake;

import com.project.assetory.asset.domain.AssetType;
import com.project.assetory.connect.domain.ConnectedAccountStatus;
import com.project.assetory.snapshot.domain.SnapshotInput;
import com.project.assetory.snapshot.domain.SnapshotInput.Account;
import com.project.assetory.snapshot.domain.SnapshotInput.AccountStatus;
import com.project.assetory.snapshot.domain.SnapshotInput.HoldingPrice;
import com.project.assetory.snapshot.domain.SnapshotInput.Manual;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * fake 프로필 데모 시나리오 — 로컬 화면 확인 전용(테스트 소스, 운영 jar에 포함되지 않음). 스프링 · DB 없는 순수 계산.
 * 기동일 직전 평일부터 거꾸로 평일(= 거래일, 공휴일 무시)을 만들고, 고정 시드로 가짜 시세를 만든다.
 * 종목코드 · 이름만 실제 값이고 가격은 실제와 무관하다. 수량 · 금액은 모두 더미다.
 *
 * <pre>
 * demo1 기본       : 증권(예수금 + 005930 · 000660 · 069500 · 035720) + 정기예금 + 현금, 400 평일
 *                    급등 · 급락 각 1일, 추가 매수 1회 · 전량 매도 1회, PARTIAL 3일(시세 실패 2 · 계좌 실패 1) · FAILED 1일
 * demo2 최근 누락  : 증권(AUTH_FAILED) + 현금, 30 평일, 최근 2일은 인증 만료로 증권 미수집 → PARTIAL
 * demo3 연동 직후  : 증권 1계좌, 기록 1일
 * demo4 빈 계정    : 자산 · 기록 없음
 * </pre>
 *
 * 이벤트 날짜는 마지막 날에서 몇 평일 전인지로 정한다 — 기동일이 바뀌어도 모양이 같다.
 */
public final class DemoScenario {

    public static final int DEMO1_DAYS = 400;
    public static final int DEMO2_DAYS = 30;

    public static final String SURGE_TICKER = "005930";
    public static final String PLUNGE_TICKER = "035720";
    /** Q-2 — 급락일 시장 동반 시연: 지수를 따라가는 ETF가 KOSPI와 함께 하락(근거 0건 · 초과 변동 −1.0%p → MARKET_MOVE) */
    public static final String MARKET_MOVE_TICKER = "069500";
    public static final String BUY_TICKER = "005930";
    public static final String SALE_TICKER = "000660";
    /** B5 — 최근 급등(5평일 전): 공시 + 뉴스가 있는 이벤트. 뉴스 보관 기한(20일) 안이라 "같은 날 보도"를 보여 줄 수 있다 */
    public static final String RECENT_SURGE_TICKER = "005930";
    /** Q-3 — 뉴스만 있는 급등(10평일 전): 공시 0건 · 기사 2건 → RELATED_FOUND + SUMMARY_SKIPPED(LLM 미호출) 시연 */
    public static final String NEWS_ONLY_TICKER = "035720";
    /**
     * Q-4 — 소급 전용 분석 시연(15평일 전 +5.5%, 공시 1건): 데모 계정 누구도 그날 보유하지 않아(demo1은 60평일 전 전량 매도)
     * 감지 시드에는 이벤트가 없고, 화면에서 새로 연동하면(가짜 CODEF 000660 3주) 소급 → RELATED_FOUND + SUMMARY_SKIPPED
     */
    public static final String BACKFILL_ONLY_TICKER = "000660";
    /**
     * 작업 13 — 대시보드 변화 카드 시연(마지막 기록일): demo1 보유 종목 둘이 함께 하락(−5% 이상) → 하락 이벤트 2장 +
     * 남은 보유 종목(005930, 평소 변동)이 "가장 선방한 종목" 카드. 그날 공시 · 기사는 등록하지 않아 근거 수집 결과는 NO_EVIDENCE
     */
    public static final List<String> LATEST_DROP_TICKERS = List.of("035720", "069500");
    /**
     * 작업 14 — 놓친 이벤트 시연(마지막 기록일 바로 전 기록일 = 1평일 전): demo1 보유 069500(ETF) +5.2%. ETF라 공시 · 기사 수집 대상이 아니어서
     * 근거 수집 결과는 NO_EVIDENCE(결정적). 알림 시드가 이 날 알림을 안 읽음으로 남겨 대시보드에 "놓친 변화" 카드가 보인다
     */
    public static final String MISSED_UP_TICKER = "069500";

    private static final long SEED = 20261030L;

    // 마지막 날 기준 몇 평일 전인지
    private static final int SURGE_OFFSET = 200;
    private static final int PLUNGE_OFFSET = 45;
    private static final int BUY_OFFSET = 120;
    private static final int SALE_OFFSET = 60;
    private static final Map<Integer, String> PRICE_FAIL_OFFSETS = Map.of(300, "069500", 150, "035720");
    private static final int ACCOUNT_FAIL_OFFSET = 20;
    private static final int ALL_FAIL_OFFSET = 90;
    private static final int RECENT_SURGE_OFFSET = 5;
    private static final int NEWS_ONLY_OFFSET = 10;
    private static final int BACKFILL_ONLY_OFFSET = 15;
    private static final int LATEST_DROP_OFFSET = 0;
    private static final int MISSED_UP_OFFSET = 1;

    private static final BigDecimal SURGE_RATE = new BigDecimal("0.07");
    private static final BigDecimal PLUNGE_RATE = new BigDecimal("-0.08");
    private static final BigDecimal RECENT_SURGE_RATE = new BigDecimal("0.061");
    private static final BigDecimal MARKET_MOVE_RATE = new BigDecimal("-0.055");
    private static final BigDecimal NEWS_ONLY_RATE = new BigDecimal("0.058");
    private static final BigDecimal BACKFILL_ONLY_RATE = new BigDecimal("0.055");
    private static final Map<String, BigDecimal> LATEST_DROP_RATE = Map.of("035720", new BigDecimal("-0.063"),
            "069500", new BigDecimal("-0.054"));
    private static final BigDecimal MISSED_UP_RATE = new BigDecimal("0.052");
    // 평소 하루 변동 상한 — 급등락(±5%)은 위 이벤트 날에만 생긴다
    private static final double NORMAL_LIMIT = 0.04;
    private static final double NORMAL_SIGMA = 0.012;
    // 평균 매입가 = 첫 날 종가 × 0.9 (수익 구간으로 보이게)
    private static final BigDecimal AVERAGE_PRICE_RATIO = new BigDecimal("0.9");

    private static final Map<String, Stock> STOCKS = stocks(
            new Stock("005930", "삼성전자", "70000"),
            new Stock("000660", "SK하이닉스", "180000"),
            new Stock("069500", "KODEX 200", "35000"),
            new Stock("035720", "카카오", "45000"));

    // ---------- B5 근거 · 지수 데모 (모두 지어낸 더미 값 — 실제 공시 · 기사 · 지수와 무관) ----------

    /** 지수 시작값 · 평소 하루 변동(±0.8% 이내) · 급락일(45평일 전) 동반 하락 */
    private static final Map<String, String> INDEX_FIRST = Map.of("KOSPI", "2500.00", "KOSDAQ", "800.00");
    // KOSPI −4.5% — 같은 날 069500(−5.5%)이 시장 동반(초과 변동 −1.0%p)으로 판정되게 (Q-2)
    private static final Map<String, BigDecimal> INDEX_PLUNGE_RATE = Map.of("KOSPI", new BigDecimal("-0.045"), "KOSDAQ", new BigDecimal("-0.04"));
    private static final double INDEX_LIMIT = 0.008;
    private static final double INDEX_SIGMA = 0.003;
    /** 급등일(200 · 5평일 전)은 지수를 거의 평탄하게 — 개별 종목 움직임으로 보이게(판정은 11주차) */
    private static final BigDecimal INDEX_FLAT_RATE = new BigDecimal("0.001");
    /** 기준금리 — 이벤트일과 겹치지 않는 날(250 · 100평일 전)에만 바뀐다 */
    private static final int BASE_RATE_CUT_1 = 250;
    private static final int BASE_RATE_CUT_2 = 100;

    /** 가짜 DART 고유번호(8자리 더미) — 실제 고유번호가 아니다. ETF(069500)는 고유번호 없음(DART 근거 대상 아님) */
    private static final Map<String, String> CORP_CODES = Map.of("005930", "90000001", "000660", "90000002", "035720", "90000004");
    private static final java.time.ZoneId KST = java.time.ZoneId.of("Asia/Seoul");

    public enum DemoUser { DEMO1, DEMO2, DEMO3, DEMO4 }

    /** 지수 · 거시지표 일별 값 */
    public record SeriesPoint(LocalDate date, BigDecimal value) {}

    /** 데모 공시 1건 — 가짜 DART에 등록한다. type = pblntf_ty */
    public record DemoDisclosure(String ticker, String type, String receiptNo, String reportName, LocalDate receiptDate) {}

    /** 데모 기사 1건 — 가짜 네이버에 query(종목코드)로 등록한다 */
    public record DemoArticle(String query, String title, String originallink, String link, String description,
                              java.time.ZonedDateTime pubDate) {}

    public record Stock(String ticker, String name, String firstClose) {}

    public record PricePoint(LocalDate date, BigDecimal close) {}

    /** 그날 수집한 종목 1개 — price null = 시세 수집 실패(0이 아님) */
    public record HoldingDay(String ticker, BigDecimal quantity, BigDecimal price) {}

    /** 그날 증권 계좌 수집 결과 — SUCCESS가 아니면 예수금 null · 종목 없음 */
    public record AccountDay(AccountStatus status, BigDecimal deposit, List<HoldingDay> holdings) {}

    /** 그날 수기 자산 1개 — balance null = 실패(FAILED 날 표시용) */
    public record ManualDay(AssetType type, BigDecimal balance) {}

    /** 하루 수집 결과 — account null = 연동 계좌 없음 */
    public record Day(LocalDate date, AccountDay account, List<ManualDay> manuals) {

        /** 실제 판정 · 저장 입력으로 바꾼다. id는 시드가 만든 assets 행 */
        public SnapshotInput toInput(Long accountAssetId, Map<AssetType, Long> manualAssetIds) {
            List<Account> accounts = account == null ? List.of() : List.of(toAccount(accountAssetId));
            List<Manual> manualInputs = manuals.stream()
                    .map(m -> new Manual(manualAssetIds.get(m.type()), m.type(), m.balance()))
                    .toList();
            return new SnapshotInput(date, date.atTime(16, 5), accounts, manualInputs);
        }

        private Account toAccount(Long assetId) {
            if (account.status() != AccountStatus.SUCCESS) {
                return Account.of(assetId, account.status());
            }
            List<HoldingPrice> holdings = account.holdings().stream()
                    .map(h -> h.price() == null
                            ? HoldingPrice.failed(h.ticker(), h.quantity())
                            : HoldingPrice.collected(h.ticker(), h.quantity(), h.price()))
                    .toList();
            return Account.success(assetId, account.deposit(), holdings);
        }
    }

    /** 현재 보유 종목(holdings 테이블) — 마지막 성공 수집 수량 + 평균 매입가 */
    public record CurrentHolding(String ticker, String name, BigDecimal quantity, BigDecimal averagePrice) {}

    /**
     * 계정 1개의 계획.
     *
     * @param accountStatus 연동 계좌 상태 — 연동이 없으면 null
     * @param currentDeposit 현재 예수금(마지막 성공 수집 값) — 연동이 없으면 null
     */
    public record UserPlan(DemoUser user, ConnectedAccountStatus accountStatus, List<AssetType> manualTypes,
                           List<Day> days, List<CurrentHolding> currentHoldings, BigDecimal currentDeposit,
                           Map<AssetType, BigDecimal> currentManualBalances) {}

    private final List<LocalDate> calendar;
    private final Map<String, List<PricePoint>> prices;
    private final Map<String, Map<LocalDate, BigDecimal>> closes;
    private final Map<DemoUser, UserPlan> plans;
    private final Map<String, List<SeriesPoint>> indexes;
    private final Map<String, List<SeriesPoint>> macro;
    private final List<DemoDisclosure> disclosures;
    private final List<DemoArticle> articles;

    private DemoScenario(LocalDate baseDate) {
        this.calendar = calendar(baseDate);
        this.closes = closes(calendar);
        this.prices = pricePoints(closes);
        this.indexes = indexes(calendar);
        this.macro = macro(calendar);
        this.disclosures = buildDisclosures();
        this.articles = buildArticles();
        Map<DemoUser, UserPlan> built = new LinkedHashMap<>();
        built.put(DemoUser.DEMO1, demo1());
        built.put(DemoUser.DEMO2, demo2());
        built.put(DemoUser.DEMO3, demo3());
        built.put(DemoUser.DEMO4, new UserPlan(DemoUser.DEMO4, null, List.of(), List.of(), List.of(), null, Map.of()));
        this.plans = Collections.unmodifiableMap(built);
    }

    public static DemoScenario of(LocalDate baseDate) {
        return new DemoScenario(baseDate);
    }

    public static String stockName(String ticker) {
        return STOCKS.get(ticker).name();
    }

    /** demo1 전체 기간 평일(오래된 순) — 다른 계정은 이 끝부분을 쓴다 */
    public List<LocalDate> calendar() {
        return calendar;
    }

    /** 종목별 시세(오래된 순) — stock_prices 시드용. 시세 실패로 둔 (종목, 날짜)는 빠져 있다 */
    public Map<String, List<PricePoint>> prices() {
        return prices;
    }

    public UserPlan plan(DemoUser user) {
        return plans.get(user);
    }

    public LocalDate surgeDate() {
        return dateAt(SURGE_OFFSET);
    }

    public LocalDate plungeDate() {
        return dateAt(PLUNGE_OFFSET);
    }

    public LocalDate buyDate() {
        return dateAt(BUY_OFFSET);
    }

    public LocalDate saleDate() {
        return dateAt(SALE_OFFSET);
    }

    public LocalDate recentSurgeDate() {
        return dateAt(RECENT_SURGE_OFFSET);
    }

    public LocalDate newsOnlyDate() {
        return dateAt(NEWS_ONLY_OFFSET);
    }

    /** Q-4 소급 전용 시연일 — 감지 시드 대상이 아니다(detectionDates에 없음). 새 연동의 이벤트 소급이 분석을 만든다 */
    public LocalDate backfillOnlyDate() {
        return dateAt(BACKFILL_ONLY_OFFSET);
    }

    /** 작업 13 — 마지막 기록일(변화 카드 시연) */
    public LocalDate latestDropDate() {
        return dateAt(LATEST_DROP_OFFSET);
    }

    /** 작업 14 — 놓친 이벤트 시연일(1평일 전 = 마지막 기록일 바로 전 기록일) */
    public LocalDate missedEventDate() {
        return dateAt(MISSED_UP_OFFSET);
    }

    /** 급등락 감지(A6)를 돌릴 날 — 200 · 45 · 10 · 5 · 1 · 0평일 전. 근거 수집도 이 날들의 분석에 돌린다 */
    public List<LocalDate> detectionDates() {
        return List.of(surgeDate(), plungeDate(), newsOnlyDate(), recentSurgeDate(), missedEventDate(), latestDropDate());
    }

    /** 근거 수집을 돌릴 (날짜, 종목) — 감지가 만든 demo1 분석 전부. 빠지면 그 분석은 PENDING으로 남는다 */
    public record EvidenceTarget(LocalDate date, String ticker) {}

    public List<EvidenceTarget> evidenceTargets() {
        List<EvidenceTarget> targets = new ArrayList<>(List.of(
                new EvidenceTarget(surgeDate(), SURGE_TICKER),
                // 급락일에는 두 종목(035720 공시 · 069500 시장 동반 — Q-2)
                new EvidenceTarget(plungeDate(), PLUNGE_TICKER),
                new EvidenceTarget(plungeDate(), MARKET_MOVE_TICKER),
                new EvidenceTarget(newsOnlyDate(), NEWS_ONLY_TICKER),
                new EvidenceTarget(recentSurgeDate(), RECENT_SURGE_TICKER),
                new EvidenceTarget(missedEventDate(), MISSED_UP_TICKER)));
        for (String ticker : LATEST_DROP_TICKERS) {
            targets.add(new EvidenceTarget(latestDropDate(), ticker));
        }
        return List.copyOf(targets);
    }

    /** KOSPI · KOSDAQ 일별 지수(오래된 순, 달력 전체) — 가짜 한투에 등록한다 */
    public Map<String, List<SeriesPoint>> indexes() {
        return indexes;
    }

    /** BASE_RATE · USD_KRW 일별 값(오래된 순, 달력 전체) — 가짜 ECOS에 등록한다 */
    public Map<String, List<SeriesPoint>> macro() {
        return macro;
    }

    public List<DemoDisclosure> disclosures() {
        return disclosures;
    }

    public List<DemoArticle> articles() {
        return articles;
    }

    /** 가짜 DART 고유번호 — 없는 종목(ETF)은 null */
    public String corpCode(String ticker) {
        return CORP_CODES.get(ticker);
    }

    public Map<String, String> corpCodes() {
        return CORP_CODES;
    }

    /** 10평일 전(뉴스만) 이벤트에 저장될 뉴스 건수 — 중복 · 기간 밖 기사 없음 */
    public int expectedNewsOnlyCount() {
        return 2;
    }

    /** 5평일 전 이벤트에 저장될 뉴스 건수 — 기사 5건 중 같은 원문 URL 1건만 빠진다(제목 필터 없음, B0 N4) */
    public int expectedNewsCount() {
        return 4;
    }

    // ---------- 계정 ----------

    private UserPlan demo1() {
        Map<String, BigDecimal> quantities = new LinkedHashMap<>();
        quantities.put("005930", new BigDecimal("20"));
        quantities.put("000660", new BigDecimal("5"));
        quantities.put("069500", new BigDecimal("30"));
        quantities.put("035720", new BigDecimal("15"));
        Map<String, BigDecimal> averages = new LinkedHashMap<>();
        quantities.keySet().forEach(t -> averages.put(t, initialAverage(t)));

        BigDecimal deposit = new BigDecimal("1500000");
        BigDecimal cash = new BigDecimal("3000000");
        BigDecimal fixedDeposit = new BigDecimal("10000000");
        List<Day> days = new ArrayList<>();

        for (int i = 0; i < calendar.size(); i++) {
            LocalDate date = calendar.get(i);
            int offset = calendar.size() - 1 - i;

            if (offset == BUY_OFFSET) {
                BigDecimal added = new BigDecimal("10");
                BigDecimal price = close(BUY_TICKER, date);
                BigDecimal before = quantities.get(BUY_TICKER);
                BigDecimal after = before.add(added);
                averages.put(BUY_TICKER, averages.get(BUY_TICKER).multiply(before).add(price.multiply(added))
                        .divide(after, 2, RoundingMode.HALF_UP));
                quantities.put(BUY_TICKER, after);
                deposit = deposit.subtract(price.multiply(added));
            }
            if (offset == SALE_OFFSET) {
                deposit = deposit.add(close(SALE_TICKER, date).multiply(quantities.remove(SALE_TICKER)));
                averages.remove(SALE_TICKER);
            }
            // 월급 입금처럼 보이는 기타 자산 변화 — 달의 첫 평일마다 현금 증가
            if (i > 0 && date.getMonthValue() != calendar.get(i - 1).getMonthValue()) {
                cash = cash.add(new BigDecimal("500000"));
            }

            AccountDay account;
            List<ManualDay> manuals;
            if (offset == ALL_FAIL_OFFSET) {
                account = failedAccount(AccountStatus.FAILED);
                manuals = List.of(new ManualDay(AssetType.DEPOSIT, null), new ManualDay(AssetType.CASH, null));
            } else {
                account = offset == ACCOUNT_FAIL_OFFSET
                        ? failedAccount(AccountStatus.FAILED)
                        : collected(date, deposit, quantities);
                manuals = List.of(new ManualDay(AssetType.DEPOSIT, fixedDeposit), new ManualDay(AssetType.CASH, cash));
            }
            days.add(new Day(date, account, manuals));
        }

        return new UserPlan(DemoUser.DEMO1, ConnectedAccountStatus.ACTIVE, List.of(AssetType.DEPOSIT, AssetType.CASH),
                List.copyOf(days), currentHoldings(quantities, averages), deposit,
                Map.of(AssetType.DEPOSIT, fixedDeposit, AssetType.CASH, cash));
    }

    private UserPlan demo2() {
        Map<String, BigDecimal> quantities = new LinkedHashMap<>();
        quantities.put("005930", new BigDecimal("3"));
        quantities.put("069500", new BigDecimal("10"));
        BigDecimal deposit = new BigDecimal("200000");
        BigDecimal cash = new BigDecimal("1000000");
        List<Day> days = new ArrayList<>();

        List<LocalDate> dates = tail(DEMO2_DAYS);
        for (int i = 0; i < dates.size(); i++) {
            LocalDate date = dates.get(i);
            // 최근 2일은 인증 만료 — 분모에는 들어가지만 수집하지 않는다(EXCLUDED_AUTH)
            AccountDay account = i >= dates.size() - 2
                    ? failedAccount(AccountStatus.EXCLUDED_AUTH)
                    : collected(date, deposit, quantities);
            days.add(new Day(date, account, List.of(new ManualDay(AssetType.CASH, cash))));
        }

        return new UserPlan(DemoUser.DEMO2, ConnectedAccountStatus.AUTH_FAILED, List.of(AssetType.CASH),
                List.copyOf(days), currentHoldings(quantities, initialAverages(quantities)), deposit,
                Map.of(AssetType.CASH, cash));
    }

    private UserPlan demo3() {
        Map<String, BigDecimal> quantities = new LinkedHashMap<>();
        quantities.put("035720", new BigDecimal("10"));
        BigDecimal deposit = new BigDecimal("100000");
        LocalDate date = tail(1).get(0);

        return new UserPlan(DemoUser.DEMO3, ConnectedAccountStatus.ACTIVE, List.of(),
                List.of(new Day(date, collected(date, deposit, quantities), List.of())),
                currentHoldings(quantities, initialAverages(quantities)), deposit, Map.of());
    }

    // ---------- 계산 도우미 ----------

    private AccountDay collected(LocalDate date, BigDecimal deposit, Map<String, BigDecimal> quantities) {
        List<HoldingDay> holdings = quantities.entrySet().stream()
                .map(e -> new HoldingDay(e.getKey(), e.getValue(), closes.get(e.getKey()).get(date)))
                .toList();
        return new AccountDay(AccountStatus.SUCCESS, deposit, holdings);
    }

    private static AccountDay failedAccount(AccountStatus status) {
        return new AccountDay(status, null, List.of());
    }

    private List<CurrentHolding> currentHoldings(Map<String, BigDecimal> quantities, Map<String, BigDecimal> averages) {
        return quantities.entrySet().stream()
                .map(e -> new CurrentHolding(e.getKey(), stockName(e.getKey()), e.getValue(), averages.get(e.getKey())))
                .toList();
    }

    private Map<String, BigDecimal> initialAverages(Map<String, BigDecimal> quantities) {
        Map<String, BigDecimal> averages = new LinkedHashMap<>();
        quantities.keySet().forEach(t -> averages.put(t, initialAverage(t)));
        return averages;
    }

    private BigDecimal initialAverage(String ticker) {
        return close(ticker, calendar.get(0)).multiply(AVERAGE_PRICE_RATIO).setScale(2, RoundingMode.HALF_UP);
    }

    // 시세 실패 날에도 거래 계산(매수 · 매도)에 쓸 수 있는 원래 종가 — 매수 · 매도일은 시세 실패 날과 겹치지 않는다
    private BigDecimal close(String ticker, LocalDate date) {
        return closes.get(ticker).get(date);
    }

    private LocalDate dateAt(int offset) {
        return calendar.get(calendar.size() - 1 - offset);
    }

    private List<LocalDate> tail(int size) {
        return calendar.subList(calendar.size() - size, calendar.size());
    }

    private static List<LocalDate> calendar(LocalDate baseDate) {
        List<LocalDate> dates = new ArrayList<>();
        LocalDate date = baseDate.minusDays(1);
        while (dates.size() < DEMO1_DAYS) {
            if (date.getDayOfWeek() != DayOfWeek.SATURDAY && date.getDayOfWeek() != DayOfWeek.SUNDAY) {
                dates.add(date);
            }
            date = date.minusDays(1);
        }
        Collections.reverse(dates);
        return List.copyOf(dates);
    }

    /**
     * 종목별 종가(원 단위 정수). 시세 실패로 둔 (종목, 날짜)는 null — 시세 목록 · 수집 결과 양쪽에서 빠진다.
     * 랜덤 걷기는 실패 날과 관계없이 이어진다(다음 날 가격이 바뀌지 않게).
     */
    private static Map<String, Map<LocalDate, BigDecimal>> closes(List<LocalDate> calendar) {
        int last = calendar.size() - 1;
        Map<String, Map<LocalDate, BigDecimal>> result = new LinkedHashMap<>();
        for (Stock stock : STOCKS.values()) {
            Random random = new Random(SEED ^ stock.ticker().hashCode());
            Map<LocalDate, BigDecimal> series = new LinkedHashMap<>();
            BigDecimal close = new BigDecimal(stock.firstClose());
            for (int i = 0; i <= last; i++) {
                int offset = last - i;
                if (i > 0) {
                    close = close.multiply(BigDecimal.ONE.add(rate(stock.ticker(), offset, random)))
                            .setScale(0, RoundingMode.HALF_UP);
                }
                boolean priceFailed = stock.ticker().equals(PRICE_FAIL_OFFSETS.get(offset));
                series.put(calendar.get(i), priceFailed ? null : close);
            }
            result.put(stock.ticker(), Collections.unmodifiableMap(series));
        }
        return Collections.unmodifiableMap(result);
    }

    private static BigDecimal rate(String ticker, int offset, Random random) {
        // 랜덤 호출 수를 날짜마다 같게 유지 — 이벤트 날도 한 번 뽑고 버린다
        double normal = Math.max(-NORMAL_LIMIT, Math.min(NORMAL_LIMIT, random.nextGaussian() * NORMAL_SIGMA));
        if (offset == SURGE_OFFSET && ticker.equals(SURGE_TICKER)) {
            return SURGE_RATE;
        }
        if (offset == PLUNGE_OFFSET && ticker.equals(PLUNGE_TICKER)) {
            return PLUNGE_RATE;
        }
        if (offset == PLUNGE_OFFSET && ticker.equals(MARKET_MOVE_TICKER)) {
            return MARKET_MOVE_RATE;
        }
        if (offset == RECENT_SURGE_OFFSET && ticker.equals(RECENT_SURGE_TICKER)) {
            return RECENT_SURGE_RATE;
        }
        if (offset == NEWS_ONLY_OFFSET && ticker.equals(NEWS_ONLY_TICKER)) {
            return NEWS_ONLY_RATE;
        }
        if (offset == BACKFILL_ONLY_OFFSET && ticker.equals(BACKFILL_ONLY_TICKER)) {
            return BACKFILL_ONLY_RATE;
        }
        if (offset == MISSED_UP_OFFSET && ticker.equals(MISSED_UP_TICKER)) {
            return MISSED_UP_RATE;
        }
        if (offset == LATEST_DROP_OFFSET && LATEST_DROP_RATE.containsKey(ticker)) {
            return LATEST_DROP_RATE.get(ticker);
        }
        return BigDecimal.valueOf(normal).setScale(6, RoundingMode.HALF_UP);
    }

    // ---------- B5 근거 · 지수 ----------

    private static Map<String, List<SeriesPoint>> indexes(List<LocalDate> calendar) {
        int last = calendar.size() - 1;
        Map<String, List<SeriesPoint>> result = new LinkedHashMap<>();
        for (String code : List.of("KOSPI", "KOSDAQ")) {
            Random random = new Random(SEED ^ code.hashCode());
            List<SeriesPoint> series = new ArrayList<>();
            BigDecimal value = new BigDecimal(INDEX_FIRST.get(code));
            for (int i = 0; i <= last; i++) {
                int offset = last - i;
                // 랜덤 호출 수를 날짜마다 같게 — 이벤트 날도 한 번 뽑고 버린다
                double normal = Math.max(-INDEX_LIMIT, Math.min(INDEX_LIMIT, random.nextGaussian() * INDEX_SIGMA));
                if (i > 0) {
                    BigDecimal rate = offset == PLUNGE_OFFSET ? INDEX_PLUNGE_RATE.get(code)
                            : offset == SURGE_OFFSET || offset == RECENT_SURGE_OFFSET || offset == NEWS_ONLY_OFFSET
                                    || offset == BACKFILL_ONLY_OFFSET ? INDEX_FLAT_RATE
                            : BigDecimal.valueOf(normal).setScale(6, RoundingMode.HALF_UP);
                    value = value.multiply(BigDecimal.ONE.add(rate)).setScale(2, RoundingMode.HALF_UP);
                }
                series.add(new SeriesPoint(calendar.get(i), value));
            }
            result.put(code, List.copyOf(series));
        }
        return Collections.unmodifiableMap(result);
    }

    private static Map<String, List<SeriesPoint>> macro(List<LocalDate> calendar) {
        int last = calendar.size() - 1;
        List<SeriesPoint> baseRate = new ArrayList<>();
        List<SeriesPoint> usdKrw = new ArrayList<>();
        Random random = new Random(SEED ^ "USD_KRW".hashCode());
        BigDecimal fx = new BigDecimal("1350.00");
        for (int i = 0; i <= last; i++) {
            int offset = last - i;
            BigDecimal rate = offset > BASE_RATE_CUT_1 ? new BigDecimal("3.00")
                    : offset > BASE_RATE_CUT_2 ? new BigDecimal("2.75") : new BigDecimal("2.50");
            baseRate.add(new SeriesPoint(calendar.get(i), rate));
            double move = Math.max(-0.01, Math.min(0.01, random.nextGaussian() * 0.003));
            if (i > 0) {
                fx = fx.multiply(BigDecimal.ONE.add(BigDecimal.valueOf(move).setScale(6, RoundingMode.HALF_UP)))
                        .setScale(2, RoundingMode.HALF_UP);
            }
            usdKrw.add(new SeriesPoint(calendar.get(i), fx));
        }
        Map<String, List<SeriesPoint>> result = new LinkedHashMap<>();
        result.put("BASE_RATE", List.copyOf(baseRate));
        result.put("USD_KRW", List.copyOf(usdKrw));
        return Collections.unmodifiableMap(result);
    }

    // 5평일 전(005930) · 45평일 전(035720) · 15평일 전(000660, Q-4 소급 전용)에만 공시. 200평일 전은 근거 0건(NO_EVIDENCE 시연),
    // 10평일 전은 뉴스만(Q-3). 보고서명은 지어낸 문구
    private List<DemoDisclosure> buildDisclosures() {
        LocalDate recent = recentSurgeDate();
        LocalDate plunge = plungeDate();
        return List.of(
                disclosure(RECENT_SURGE_TICKER, "B", recent, 1, "[데모] 주요사항보고서(자기주식취득결정)"),
                disclosure(RECENT_SURGE_TICKER, "I", recent, 2, "[데모] 기업설명회(IR) 개최"),
                disclosure(PLUNGE_TICKER, "B", plunge, 1, "[데모] 주요사항보고서(유상증자결정)"),
                disclosure(PLUNGE_TICKER, "I", plunge, 2, "[데모] 단일판매ㆍ공급계약 해지"),
                disclosure(BACKFILL_ONLY_TICKER, "B", backfillOnlyDate(), 1, "[데모] 주요사항보고서(신규시설투자)"));
    }

    private static DemoDisclosure disclosure(String ticker, String type, LocalDate date, int seq, String name) {
        String receiptNo = date.format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE) + "8" + String.format("%05d", seq);
        return new DemoDisclosure(ticker, type, receiptNo, name, date);
    }

    /**
     * 5평일 전 이벤트 기사 5건(종목코드로 검색) — 장중 1 · 장 마감 후 1(FR-CA-08 구분) · 제목에 종목명 없는 업종 기사 1(남는다)
     * · 같은 원문 URL 1(중복 제거) · 전날 1. 10평일 전(035720, 공시 없음)은 기사 2건 — 장중 1 · 장 마감 후 1 (Q-3 뉴스만).
     * 45 · 200평일 전은 기사 없음(뉴스 보관 기한이 지난 이벤트). 제목 · 링크는 지어낸 더미 값
     */
    private List<DemoArticle> buildArticles() {
        List<DemoArticle> result = new ArrayList<>(recentSurgeArticles());
        LocalDate n = newsOnlyDate();
        String newsOnlyName = stockName(NEWS_ONLY_TICKER);
        result.add(new DemoArticle(NEWS_ONLY_TICKER, "<b>" + newsOnlyName + "</b> 장중 급등… 데모 기사", "https://news.demo.example/a/2001",
                "https://n.news.naver.com/demo/2001", "데모 요약: <b>" + newsOnlyName + "</b> 거래량 증가", at(n, 11, 20)));
        result.add(new DemoArticle(NEWS_ONLY_TICKER, "<b>" + newsOnlyName + "</b> 마감 뒤 데모 보도", "https://news.demo.example/a/2002",
                "https://n.news.naver.com/demo/2002", "데모 요약: 장 마감 뒤 나온 기사", at(n, 16, 40)));
        return List.copyOf(result);
    }

    private List<DemoArticle> recentSurgeArticles() {
        LocalDate d = recentSurgeDate();
        String name = stockName(RECENT_SURGE_TICKER);
        String q = RECENT_SURGE_TICKER;
        String press = "https://news.demo.example/a/";
        String portal = "https://n.news.naver.com/demo/";
        return List.of(
                new DemoArticle(q, "<b>" + name + "</b> 장중 강세… 데모 기사", press + "1001", portal + "1001",
                        "데모 요약: <b>" + name + "</b> 장중 거래량 증가", at(d, 10, 30)),
                new DemoArticle(q, "<b>" + name + "</b>, 장 마감 후 &quot;데모&quot; 보도", press + "1002", portal + "1002",
                        "데모 요약: 장 마감 뒤 나온 기사", at(d, 16, 10)),
                new DemoArticle(q, "반도체 업종 데모 동향", press + "1003", portal + "1003",
                        "데모 요약: <b>" + name + "</b> 등 업종 전반", at(d, 11, 0)),
                new DemoArticle(q, "<b>" + name + "</b> 장중 강세… 데모 기사(재전송)", press + "1001", portal + "1004",
                        "같은 원문을 다시 보낸 경우", at(d, 10, 35)),
                new DemoArticle(q, "<b>" + name + "</b> 전일 데모 기사", press + "1005", portal + "1005",
                        "데모 요약: 전날 기사", at(d.minusDays(1), 14, 0)));
    }

    private static java.time.ZonedDateTime at(LocalDate date, int hour, int minute) {
        return date.atTime(hour, minute).atZone(KST);
    }

    private static Map<String, List<PricePoint>> pricePoints(Map<String, Map<LocalDate, BigDecimal>> closes) {
        Map<String, List<PricePoint>> result = new LinkedHashMap<>();
        closes.forEach((ticker, series) -> result.put(ticker, series.entrySet().stream()
                .filter(e -> e.getValue() != null)
                .map(e -> new PricePoint(e.getKey(), e.getValue()))
                .toList()));
        return Collections.unmodifiableMap(result);
    }

    private static Map<String, Stock> stocks(Stock... stocks) {
        Map<String, Stock> map = new LinkedHashMap<>();
        for (Stock stock : stocks) {
            map.put(stock.ticker(), stock);
        }
        return Collections.unmodifiableMap(map);
    }

    // 이벤트 날짜끼리 겹치지 않게 — 겹치면 시나리오가 의도와 달라진다
    static {
        Set<Integer> offsets = new HashSet<>(PRICE_FAIL_OFFSETS.keySet());
        for (int offset : List.of(SURGE_OFFSET, PLUNGE_OFFSET, BUY_OFFSET, SALE_OFFSET, ACCOUNT_FAIL_OFFSET, ALL_FAIL_OFFSET,
                RECENT_SURGE_OFFSET, NEWS_ONLY_OFFSET, BACKFILL_ONLY_OFFSET, LATEST_DROP_OFFSET, MISSED_UP_OFFSET, BASE_RATE_CUT_1,
                BASE_RATE_CUT_2)) {
            if (!offsets.add(offset)) {
                throw new IllegalStateException("데모 이벤트 날짜가 겹친다: " + offset);
            }
        }
    }
}
