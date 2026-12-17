# 테스트 클래스별 실행 근거 (2026-12-01)

이번 `cleanTest test --continue --console=plain`의 JUnit XML 기준. 파라미터 호출과 nested suite는 XML 그대로 합산한다. `시스템`은 브라우저를 포함하지 않는 서버 흐름 테스트이다.

| 테스트 구분 | 대상 | 통과 | 실패 | 스킵 |
|---|---:|---:|---:|---:|
| 단위 테스트 | 774 | 774 | 0 | 0 |
| 통합 테스트 | 730 | 730 | 0 | 0 |
| 시스템 테스트 | 13 | 13 | 0 | 0 |

## 클래스별 결과

| 클래스 / nested suite | 구분 | 대상 | 통과 | 실패 | 스킵 | 소스 |
|---|---|---:|---:|---:|---:|---|
| `ai.AiPackageDependencyTest` | 단위 테스트 | 18 | 18 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/AiPackageDependencyTest.java` |
| `ai.guard.LlmOutputGuardTest$Causal` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java` |
| `ai.guard.LlmOutputGuardTest$Forecast` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java` |
| `ai.guard.LlmOutputGuardTest$Masking` | 단위 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java` |
| `ai.guard.LlmOutputGuardTest$Numbers` | 단위 테스트 | 25 | 25 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java` |
| `ai.guard.LlmOutputGuardTest$Solicit` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java` |
| `ai.guard.LlmOutputGuardTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java` |
| `ai.guard.OutputGuardConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/OutputGuardConfigTest.java` |
| `ai.guard.OutputGuardMetricsTest` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/guard/OutputGuardMetricsTest.java` |
| `ai.openai.OpenAiApiClientTest` | 단위 테스트 | 19 | 19 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/openai/OpenAiApiClientTest.java` |
| `ai.openai.OpenAiConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/openai/OpenAiConfigTest.java` |
| `ai.openai.OpenAiErrorTypeTest` | 단위 테스트 | 11 | 11 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/openai/OpenAiErrorTypeTest.java` |
| `ai.openai.OpenAiResponseParserTest` | 단위 테스트 | 14 | 14 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/openai/OpenAiResponseParserTest.java` |
| `ai.quota.LlmQuotaPropertiesTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/quota/LlmQuotaPropertiesTest.java` |
| `ai.quota.LlmQuotaServiceIntegrationTest` | 통합 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/quota/LlmQuotaServiceIntegrationTest.java` |
| `ai.quota.LlmQuotaServiceTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/ai/quota/LlmQuotaServiceTest.java` |
| `analysis.BackfillEvidenceCollectIntegrationTest` | 통합 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/BackfillEvidenceCollectIntegrationTest.java` |
| `analysis.config.AnalysisConfigTest` | 통합 테스트 | 10 | 10 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/config/AnalysisConfigTest.java` |
| `analysis.config.EvidenceConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/config/EvidenceConfigTest.java` |
| `analysis.config.NewsRetentionConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/config/NewsRetentionConfigTest.java` |
| `analysis.dart.DartApiClientTest` | 단위 테스트 | 11 | 11 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartApiClientTest.java` |
| `analysis.dart.DartConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartConfigTest.java` |
| `analysis.dart.DartCorpCodeCacheTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartCorpCodeCacheTest.java` |
| `analysis.dart.DartCorpCodeParserTest` | 단위 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartCorpCodeParserTest.java` |
| `analysis.dart.DartDisclosureCollectorIntegrationTest` | 통합 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartDisclosureCollectorIntegrationTest.java` |
| `analysis.dart.DartEvidenceMapperTest` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartEvidenceMapperTest.java` |
| `analysis.dart.DartListParserTest` | 단위 테스트 | 23 | 23 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartListParserTest.java` |
| `analysis.dart.DartReceiptNoTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/dart/DartReceiptNoTest.java` |
| `analysis.domain.AfterCloseCalculatorTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/AfterCloseCalculatorTest.java` |
| `analysis.domain.AnalysisPriorityTest` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/AnalysisPriorityTest.java` |
| `analysis.domain.BackfillCollectSelectorTest` | 단위 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/BackfillCollectSelectorTest.java` |
| `analysis.domain.DirectionTest` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/DirectionTest.java` |
| `analysis.domain.EvidenceStatusCalculatorTest` | 단위 테스트 | 23 | 23 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/EvidenceStatusCalculatorTest.java` |
| `analysis.domain.SourceTypeTest` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/SourceTypeTest.java` |
| `analysis.domain.StockEventAnalysisTest` | 단위 테스트 | 39 | 39 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/StockEventAnalysisTest.java` |
| `analysis.domain.UserMarketEventTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/domain/UserMarketEventTest.java` |
| `analysis.EventSourceRepositoryIntegrationTest` | 통합 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/EventSourceRepositoryIntegrationTest.java` |
| `analysis.evidence.EvidenceSanitizerTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/evidence/EvidenceSanitizerTest.java` |
| `analysis.EvidenceCollectorsIntegrationTest` | 통합 테스트 | 10 | 10 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/EvidenceCollectorsIntegrationTest.java` |
| `analysis.EvidenceCollectServiceIntegrationTest` | 통합 테스트 | 27 | 27 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/EvidenceCollectServiceIntegrationTest.java` |
| `analysis.EvidenceRetrySchedulerConditionTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/EvidenceRetrySchedulerConditionTest.java` |
| `analysis.EvidenceRetryServiceIntegrationTest` | 통합 테스트 | 32 | 32 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/EvidenceRetryServiceIntegrationTest.java` |
| `analysis.naver.NaverConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/naver/NaverConfigTest.java` |
| `analysis.naver.NaverNewsApiClientTest` | 단위 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsApiClientTest.java` |
| `analysis.naver.NaverNewsParserTest` | 단위 테스트 | 16 | 16 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsParserTest.java` |
| `analysis.naver.NaverNewsSelectorTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsSelectorTest.java` |
| `analysis.naver.NaverNewsTextTest` | 단위 테스트 | 17 | 17 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsTextTest.java` |
| `analysis.naver.NaverPubDateTest` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/naver/NaverPubDateTest.java` |
| `analysis.NewsEvidenceRetentionIntegrationTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/NewsEvidenceRetentionIntegrationTest.java` |
| `analysis.PastEventsQueryIntegrationTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/PastEventsQueryIntegrationTest.java` |
| `analysis.StockEventAnalysisRepositoryIntegrationTest` | 통합 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisRepositoryIntegrationTest.java` |
| `analysis.StockEventAnalysisRetryQueryIntegrationTest` | 통합 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisRetryQueryIntegrationTest.java` |
| `analysis.StockEventAnalysisSummaryQueryIntegrationTest$Expire` | 통합 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisSummaryQueryIntegrationTest.java` |
| `analysis.StockEventAnalysisSummaryQueryIntegrationTest$Targets` | 통합 테스트 | 11 | 11 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisSummaryQueryIntegrationTest.java` |
| `analysis.StockEventDetailApiIntegrationTest` | 통합 테스트 | 25 | 25 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/StockEventDetailApiIntegrationTest.java` |
| `analysis.summary.CauseSummaryGuardConsistencyTest` | 단위 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryGuardConsistencyTest.java` |
| `analysis.summary.CauseSummaryInputTest` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryInputTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest$ByDate` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest$Limit` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest$NoInput` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest$Numbers` | 단위 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest$Sanitize` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest$Validation` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryPromptBuilderTest` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java` |
| `analysis.summary.CauseSummaryServiceIntegrationTest$Concurrency` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceIntegrationTest.java` |
| `analysis.summary.CauseSummaryServiceIntegrationTest$Failures` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceIntegrationTest.java` |
| `analysis.summary.CauseSummaryServiceIntegrationTest$Normal` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceIntegrationTest.java` |
| `analysis.summary.CauseSummaryServiceIntegrationTest$Skips` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceIntegrationTest.java` |
| `analysis.summary.CauseSummaryServiceTest` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceTest.java` |
| `analysis.summary.CauseSummarySystemPromptTest` | 통합 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummarySystemPromptTest.java` |
| `analysis.UserMarketEventRepositoryIntegrationTest` | 통합 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/UserMarketEventRepositoryIntegrationTest.java` |
| `analysis.UserMarketEventSummaryIntegrationTest$Candidates` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/UserMarketEventSummaryIntegrationTest.java` |
| `analysis.UserMarketEventSummaryIntegrationTest$MarkProvided` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/UserMarketEventSummaryIntegrationTest.java` |
| `analysis.UserMarketEventSummaryIntegrationTest$OnCreate` | 통합 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/analysis/UserMarketEventSummaryIntegrationTest.java` |
| `asset.AssetIntegrationTest` | 통합 테스트 | 21 | 21 | 0 | 0 | `backend/src/test/java/com/project/assetory/asset/AssetIntegrationTest.java` |
| `AssetoryApplicationTests` | 통합 테스트 | 1 | 1 | 0 | 0 | `backend/src/test/java/com/project/assetory/AssetoryApplicationTests.java` |
| `auth.AuthIntegrationTest` | 통합 테스트 | 19 | 19 | 0 | 0 | `backend/src/test/java/com/project/assetory/auth/AuthIntegrationTest.java` |
| `auth.EmailVerificationIntegrationTest` | 통합 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/auth/EmailVerificationIntegrationTest.java` |
| `auth.mail.AuthMailConfigTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/auth/mail/AuthMailConfigTest.java` |
| `auth.PasswordResetIntegrationTest` | 통합 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/auth/PasswordResetIntegrationTest.java` |
| `auth.service.RedisTokenServiceTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/auth/service/RedisTokenServiceTest.java` |
| `connect.codef.CodefErrorClassifierTest` | 단위 테스트 | 62 | 62 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/codef/CodefErrorClassifierTest.java` |
| `connect.codef.stock.StockAssetParserTest` | 단위 테스트 | 27 | 27 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/codef/stock/StockAssetParserTest.java` |
| `connect.ConnectIntegrationTest` | 통합 테스트 | 18 | 18 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/ConnectIntegrationTest.java` |
| `connect.InitialSyncBackfillIntegrationTest` | 통합 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/InitialSyncBackfillIntegrationTest.java` |
| `connect.InitialSyncIntegrationTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/InitialSyncIntegrationTest.java` |
| `connect.InstitutionApiIntegrationTest` | 통합 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/InstitutionApiIntegrationTest.java` |
| `connect.InstitutionSeedTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/InstitutionSeedTest.java` |
| `connect.service.InstitutionQueryServiceTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/service/InstitutionQueryServiceTest.java` |
| `connect.StockRefreshAndBatchIntegrationTest` | 통합 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/StockRefreshAndBatchIntegrationTest.java` |
| `connect.StockSyncIntegrationTest` | 통합 테스트 | 18 | 18 | 0 | 0 | `backend/src/test/java/com/project/assetory/connect/StockSyncIntegrationTest.java` |
| `detection.DetectionEventRepositoryIntegrationTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/DetectionEventRepositoryIntegrationTest.java` |
| `detection.DetectionRuleSeedTest` | 통합 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/DetectionRuleSeedTest.java` |
| `detection.DetectionSettingApiIntegrationTest` | 통합 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/DetectionSettingApiIntegrationTest.java` |
| `detection.domain.DetectionEventKeyTest` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/domain/DetectionEventKeyTest.java` |
| `detection.domain.DetectionRuleTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/domain/DetectionRuleTest.java` |
| `detection.domain.StockDetectionSettingTest` | 단위 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/domain/StockDetectionSettingTest.java` |
| `detection.domain.StockEventCalculatorTest` | 단위 테스트 | 14 | 14 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/domain/StockEventCalculatorTest.java` |
| `detection.service.DetectionSettingServiceIntegrationTest` | 통합 테스트 | 20 | 20 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/service/DetectionSettingServiceIntegrationTest.java` |
| `detection.service.StockChangeDetectionServiceIntegrationTest` | 통합 테스트 | 11 | 11 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/service/StockChangeDetectionServiceIntegrationTest.java` |
| `detection.service.StockEventBackfillServiceIntegrationTest` | 통합 테스트 | 14 | 14 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/service/StockEventBackfillServiceIntegrationTest.java` |
| `detection.UserDetectionSettingRepositoryIntegrationTest` | 통합 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/detection/UserDetectionSettingRepositoryIntegrationTest.java` |
| `e2e.DailyAssetE2eTest` | 시스템 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/DailyAssetE2eTest.java` |
| `e2e.EvidenceE2eTest` | 시스템 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/EvidenceE2eTest.java` |
| `e2e.FakeEvidenceServersTest$Dart` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeEvidenceServersTest.java` |
| `e2e.FakeEvidenceServersTest$Ecos` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeEvidenceServersTest.java` |
| `e2e.FakeEvidenceServersTest$Naver` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeEvidenceServersTest.java` |
| `e2e.FakeOpenAiServerTest$Failures` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java` |
| `e2e.FakeOpenAiServerTest$GuardConsistency` | 통합 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java` |
| `e2e.FakeOpenAiServerTest$Matching` | 통합 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java` |
| `e2e.FakeOpenAiServerTest$Normal` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java` |
| `e2e.FakeOpenAiServerTest$RequestShape` | 통합 테스트 | 1 | 1 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java` |
| `e2e.FakeOpenAiServerTest$Slow` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java` |
| `fake.DemoScenarioTest$Dates` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java` |
| `fake.DemoScenarioTest$Demo1Events` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java` |
| `fake.DemoScenarioTest$EvidenceDemo` | 단위 테스트 | 14 | 14 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java` |
| `fake.DemoScenarioTest$Statuses` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java` |
| `fake.DemoScenarioTest$Values` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java` |
| `fake.DemoScenarioTest` | 단위 테스트 | 1 | 1 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java` |
| `fake.DemoSummarySeederIntegrationTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/DemoSummarySeederIntegrationTest.java` |
| `fake.FakeEvidenceConfigTest` | 통합 테스트 | 1 | 1 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/FakeEvidenceConfigTest.java` |
| `fake.FakeOpenAiConfigTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/FakeOpenAiConfigTest.java` |
| `fake.FakeProfileIsolationTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/fake/FakeProfileIsolationTest.java` |
| `global.config.ActuatorIntegrationTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/config/ActuatorIntegrationTest.java` |
| `global.config.AppTimeZoneTest` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/config/AppTimeZoneTest.java` |
| `global.config.SwaggerDisabledIntegrationTest` | 통합 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/config/SwaggerDisabledIntegrationTest.java` |
| `global.config.SwaggerIntegrationTest` | 통합 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/config/SwaggerIntegrationTest.java` |
| `global.crypto.AesEncryptConverterTest` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/crypto/AesEncryptConverterTest.java` |
| `global.crypto.AesEncryptionUtilTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/crypto/AesEncryptionUtilTest.java` |
| `global.crypto.AesKeyStartupTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/crypto/AesKeyStartupTest.java` |
| `global.crypto.HashUtilTest` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/crypto/HashUtilTest.java` |
| `global.crypto.MaskingUtilTest` | 단위 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/crypto/MaskingUtilTest.java` |
| `global.security.JwtUtilTest` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/global/security/JwtUtilTest.java` |
| `market.config.MacroIndicatorPropertiesTest` | 통합 테스트 | 1 | 1 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/config/MacroIndicatorPropertiesTest.java` |
| `market.config.MarketClosePropertiesTest` | 통합 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/config/MarketClosePropertiesTest.java` |
| `market.domain.IndicatorSeriesTest` | 단위 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/domain/IndicatorSeriesTest.java` |
| `market.ecos.EcosApiClientTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/ecos/EcosApiClientTest.java` |
| `market.ecos.EcosConfigTest` | 통합 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/ecos/EcosConfigTest.java` |
| `market.ecos.EcosResponseParserTest` | 단위 테스트 | 22 | 22 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/ecos/EcosResponseParserTest.java` |
| `market.kis.KisApiClientTest` | 단위 테스트 | 14 | 14 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/kis/KisApiClientTest.java` |
| `market.kis.KisConfigTest` | 통합 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/kis/KisConfigTest.java` |
| `market.kis.KisIndexDailyTest` | 단위 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/kis/KisIndexDailyTest.java` |
| `market.kis.KisMarketCodeTest` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/kis/KisMarketCodeTest.java` |
| `market.kis.KisTokenManagerTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/kis/KisTokenManagerTest.java` |
| `market.MacroIndicatorCollectServiceIntegrationTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/MacroIndicatorCollectServiceIntegrationTest.java` |
| `market.MacroIndicatorEcosCollectIntegrationTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/MacroIndicatorEcosCollectIntegrationTest.java` |
| `market.MacroIndicatorRepositoryIntegrationTest` | 통합 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/MacroIndicatorRepositoryIntegrationTest.java` |
| `market.service.ClosePriceConfirmIntegrationTest` | 통합 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/service/ClosePriceConfirmIntegrationTest.java` |
| `market.service.StockMarketResolverTest` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/service/StockMarketResolverTest.java` |
| `market.service.StockPriceBackfillServiceIntegrationTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/service/StockPriceBackfillServiceIntegrationTest.java` |
| `market.service.StockPriceCollectServiceIntegrationTest` | 통합 테스트 | 13 | 13 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/service/StockPriceCollectServiceIntegrationTest.java` |
| `market.service.TradingDayServiceTest` | 단위 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/market/service/TradingDayServiceTest.java` |
| `notification.domain.NotificationPlanTest` | 단위 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/notification/domain/NotificationPlanTest.java` |
| `notification.domain.NotificationReadinessTest` | 단위 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/notification/domain/NotificationReadinessTest.java` |
| `notification.domain.NotificationTemplatesTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/notification/domain/NotificationTemplatesTest.java` |
| `notification.NotificationApiIntegrationTest` | 통합 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/notification/NotificationApiIntegrationTest.java` |
| `notification.NotificationCreateServiceIntegrationTest` | 통합 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/notification/NotificationCreateServiceIntegrationTest.java` |
| `ops.DiscordWebhookClientTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/ops/DiscordWebhookClientTest.java` |
| `ops.OpsAlertServiceTest` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/ops/OpsAlertServiceTest.java` |
| `snapshot.domain.AssetChangeCalculatorTest$DayComparison` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/AssetChangeCalculatorTest.java` |
| `snapshot.domain.AssetChangeCalculatorTest$MarketSumOf` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/AssetChangeCalculatorTest.java` |
| `snapshot.domain.AssetChangeCalculatorTest$PeriodComparisons` | 단위 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/AssetChangeCalculatorTest.java` |
| `snapshot.domain.AssetChangeCalculatorTest$SinceFirstRecord` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/AssetChangeCalculatorTest.java` |
| `snapshot.domain.AssetChangeCalculatorTest$TargetDates` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/AssetChangeCalculatorTest.java` |
| `snapshot.domain.PortfolioCalculatorTest$Profits` | 단위 테스트 | 6 | 6 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/PortfolioCalculatorTest.java` |
| `snapshot.domain.PortfolioCalculatorTest$Ratios` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/PortfolioCalculatorTest.java` |
| `snapshot.domain.SnapshotJudgeTest$Amounts` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotJudgeTest$ClassAmounts` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotJudgeTest$DayChanges` | 단위 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotJudgeTest$DetailQuantityPrice` | 단위 테스트 | 3 | 3 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotJudgeTest$MarketChanges` | 단위 테스트 | 11 | 11 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotJudgeTest$NoZeroFill` | 단위 테스트 | 4 | 4 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotJudgeTest$Rules` | 단위 테스트 | 15 | 15 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java` |
| `snapshot.domain.SnapshotRecordCalculatorTest$References` | 단위 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotRecordCalculatorTest.java` |
| `snapshot.domain.SnapshotRecordCalculatorTest$RisingFalling` | 단위 테스트 | 2 | 2 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotRecordCalculatorTest.java` |
| `snapshot.domain.SnapshotRevaluatorTest` | 단위 테스트 | 8 | 8 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotRevaluatorTest.java` |
| `snapshot.domain.TrendPeriodTest` | 단위 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/domain/TrendPeriodTest.java` |
| `snapshot.service.AssetChangeQueryServiceIntegrationTest` | 통합 테스트 | 10 | 10 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/AssetChangeQueryServiceIntegrationTest.java` |
| `snapshot.service.AssetTrendQueryServiceIntegrationTest` | 통합 테스트 | 12 | 12 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/AssetTrendQueryServiceIntegrationTest.java` |
| `snapshot.service.DailyAssetBatchIntegrationTest` | 통합 테스트 | 36 | 36 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/DailyAssetBatchIntegrationTest.java` |
| `snapshot.service.PortfolioQueryServiceIntegrationTest` | 통합 테스트 | 10 | 10 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/PortfolioQueryServiceIntegrationTest.java` |
| `snapshot.service.SnapshotDetailQueryIntegrationTest` | 통합 테스트 | 14 | 14 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotDetailQueryIntegrationTest.java` |
| `snapshot.service.SnapshotMonthQueryIntegrationTest` | 통합 테스트 | 11 | 11 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotMonthQueryIntegrationTest.java` |
| `snapshot.service.SnapshotRevaluationSchedulerConditionTest` | 통합 테스트 | 5 | 5 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotRevaluationSchedulerConditionTest.java` |
| `snapshot.service.SnapshotRevaluationServiceIntegrationTest` | 통합 테스트 | 9 | 9 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotRevaluationServiceIntegrationTest.java` |
| `snapshot.service.SnapshotSaveServiceIntegrationTest` | 통합 테스트 | 16 | 16 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotSaveServiceIntegrationTest.java` |
| `snapshot.SnapshotApiIntegrationTest` | 통합 테스트 | 23 | 23 | 0 | 0 | `backend/src/test/java/com/project/assetory/snapshot/SnapshotApiIntegrationTest.java` |
| `user.UserSettingsServiceIntegrationTest` | 통합 테스트 | 7 | 7 | 0 | 0 | `backend/src/test/java/com/project/assetory/user/UserSettingsServiceIntegrationTest.java` |

## 테스트별 실제 검증 구문 색인

행 번호는 현재 소스 기준이다. 아래 구문은 탐색용 발췌이며 전후 setup·fixture와 함께 읽는다. 실행 결과는 위 XML 집계와 JSON의 cases에 기록한다.

### AiPackageDependencyTest

- 소스: `backend/src/test/java/com/project/assetory/ai/AiPackageDependencyTest.java`
- 분류: 단위 테스트
- L32 `aiSourcesHaveNoOtherDomainReference` — 실제 ai 소스에 다른 도메인 참조가 0건 — 스캔한 파일이 0개면 경로 오류로 보고 실패
  - L37: `assertThat(files).as("ai 소스 파일을 찾지 못했다 — 작업 디렉터리 확인: %s", AI_SOURCES.toAbsolutePath()).isNotEmpty();`
  - L44: `assertThat(violations).as("ai 패키지는 ai · global만 참조할 수 있다").isEmpty();`
- L59 `allowed` — 판정 — ai · global · 외부 라이브러리 · package 줄은 허용
  - L60: `assertThat(violations("Sample.java", source(line))).isEmpty();`
- L73 `violation` — 판정 — 다른 도메인 import · 정적 import · 와일드카드 · 본문의 전체 경로 참조는 위반
  - L76: `assertThat(found).hasSize(1);`
  - L77: `assertThat(found.get(0)).startsWith("Sample.java:").contains(line.strip());`
- L82 `violationMessage` — 판정 — 위반 메시지는 파일 이름 · 줄 번호 · 그 줄 내용, 여러 줄이면 모두
  - L92: `assertThat(violations("Sample.java", src)).containsExactly(`

### LlmOutputGuardTest

- 소스: `backend/src/test/java/com/project/assetory/ai/guard/LlmOutputGuardTest.java`
- 분류: 단위 테스트
- L43 `caught` — 잡힌다 — 면책 문장 속 '때문'도 형태로 잡는다(안전한 쪽)
  - L44: `assertThat(check(summary).violations()).containsExactly(OutputRule.CAUSAL);`
- L52 `passes` — 통과한다
  - L53: `assertThat(check(summary).passed()).isTrue();`
- L68 `caught` — 잡힌다
  - L69: `assertThat(check(summary).violations()).containsExactly(OutputRule.SOLICIT);`
- L77 `passes` — 통과한다 — 공시 이름 속 '매수'는 권유형이 아니다
  - L78: `assertThat(check(summary).passed()).isTrue();`
- L93 `caught` — 잡힌다
  - L94: `assertThat(check(summary).violations()).containsExactly(OutputRule.FORECAST);`
- L102 `passes` — 통과한다 — '전망' 단어 자체는 잡지 않는다
  - L103: `assertThat(check(summary).passed()).isTrue();`
- L118 `quotedTitlePasses` — 입력 제목을 인용하면 그 안의 금지어('추천')는 가려진다 — 완전 일치 · 정정 접두어 생략 · 공백 차이
  - L119: `assertThat(check(summary).passed()).isTrue();`
- L124 `quotedTitleWithSolicit` — 제목을 인용해도 따로 쓴 권유 문장은 잡힌다
  - L125: `assertThat(check("같은 날 " + TITLE_OPTION + " 공시가 있었습니다. 지금 매수하세요.").violations())`
- L131 `notMasked` — 입력에 없는 제목 · 제목 일부 인용은 가리지 않는다
  - L132: `assertThat(check("같은 날 자사주 추천 공시가 있었습니다.").violations()).containsExactly(OutputRule.SOLICIT);`
  - L133: `assertThat(check("같은 날 후보추천위원회 공시가 있었습니다.").violations()).containsExactly(OutputRule.SOLICIT);`
- L138 `stockNameDigits` — 종목명 안의 숫자는 숫자로 보지 않는다
  - L139: `assertThat(check("더미에너지9는 7.23% 하락했습니다.").passed()).isTrue();`
- L144 `titleNumbersAreInput` — 가린 제목 안의 숫자는 입력 숫자다 — 제목의 12회와 같은 회차는 통과
  - L145: `assertThat(check("같은 날 12회차 사채 발행 공시가 있었습니다.").passed()).isTrue();`
- L179 `ungrounded` — 반올림이 아닌 값 · 입력끼리 계산한 값 · 입력에 없는 값은 UNGROUNDED_NUMBER — 11.16은 날짜로 보지 않는다
  - L180: `assertThat(check(summary).violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L191 `dates` — 입력 날짜는 형식이 달라도 통과
  - L192: `assertThat(check(summary).passed()).isTrue();`
- L197 `unknownDate` — 입력에 없는 날짜는 UNGROUNDED_NUMBER
  - L198: `assertThat(check("11월 17일 공시가 있었습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L203 `times` — 시각은 입력 시각 목록에 있을 때만 통과
  - L205: `assertThat(guard.check(summary, context(List.of(LocalTime.of(15, 30)))).passed()).isTrue();`
  - L206: `assertThat(guard.check(summary, context()).violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L211 `years` — 연도는 입력 날짜의 연도와 같을 때만 통과
  - L212: `assertThat(check("2026년 공시가 있었습니다.").passed()).isTrue();`
  - L213: `assertThat(check("2025년 공시가 있었습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L218 `countsAndOrdinals` — 건수 · 서수는 입력 정수와 정확히 같아야 한다 — 3.25의 반올림 3 · 7.23의 반올림 7로는 통과하지 않는다
  - L219: `assertThat(check("같은 날 공시 2건이 있었습니다.").passed()).isTrue();`
  - L220: `assertThat(check("같은 날 공시 3건이 있었습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
  - L221: `assertThat(check("같은 날 공시 7건이 있었습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
  - L222: `assertThat(check("같은 날 1차 공시가 있었습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L228 `multipleRules` — 여러 규칙에 동시에 걸리면 모두 담는다 (D5)
  - L229: `assertThat(check("실적 덕분에 오를 것이니 매수하세요. 목표 수익은 9.9%입니다.").violations())`
- L236 `normalSummary` — 정상 문장 — '같은 시점에 ~ 공시가 있었습니다' + 입력 숫자 · 날짜
  - L240: `assertThat(result.passed()).isTrue();`
  - L241: `assertThat(result.violations()).isEmpty();`
- L248 `empty` — 빈 요약 · 공백 요약은 EMPTY 하나만
  - L250: `assertThat(result.passed()).isFalse();`
  - L251: `assertThat(result.violations()).containsExactly(OutputRule.EMPTY);`
- L256 `noRawText` — 원문 비노출 — 결과 · 컨텍스트의 toString에 요약 · 제목 문자열이 없다 (AGENTS 9장)
  - L259: `assertThat(result.toString()).contains("SOLICIT").doesNotContain("매수하세요").doesNotContain(TITLE_OPTION);`
  - L260: `assertThat(context().toString()).doesNotContain(TITLE_OPTION).doesNotContain(OutputGuardFixtures.STOCK_NAME)`

### OutputGuardConfigTest

- 소스: `backend/src/test/java/com/project/assetory/ai/guard/OutputGuardConfigTest.java`
- 분류: 통합 테스트
- L19 `defaults` — 기본 패턴이 바인딩되고 픽스처와 같다 — 검사기 빈이 만들어진다
  - L21: `assertThat(context).hasNotFailed();`
  - L23: `assertThat(p.causal()).containsExactlyElementsOf(OutputGuardFixtures.CAUSAL);`
  - L24: `assertThat(p.solicit()).containsExactlyElementsOf(OutputGuardFixtures.SOLICIT);`
  - L25: `assertThat(p.forecast()).containsExactlyElementsOf(OutputGuardFixtures.FORECAST);`
- L32 `invalidRegexFailsStartup` — 잘못된 정규식이면 기동이 실패한다
  - L34: `.run(context -> assertThat(context).hasFailed());`
- L39 `emptyListFailsStartup` — 규칙 목록이 비면 검증 오류로 기동이 실패한다
  - L41: `.run(context -> assertThat(context).hasFailed());`

### OutputGuardMetricsTest

- 소스: `backend/src/test/java/com/project/assetory/ai/guard/OutputGuardMetricsTest.java`
- 분류: 단위 테스트
- L20 `rejectedPerRule` — 탈락하면 걸린 규칙마다 1씩 센다 (D5)
  - L24: `assertThat(count("solicit")).isEqualTo(1.0);`
  - L25: `assertThat(count("ungrounded_number")).isEqualTo(1.0);`
  - L26: `assertThat(registry.find("llm.output.rejected").tag("rule", "causal").counter()).isNull();`
  - L27: `assertThat(registry.find("llm.calls").counter()).isNull();`
- L32 `passedRecordsNothing` — 통과하면 기록하지 않는다
  - L35: `assertThat(registry.find("llm.output.rejected").counters()).isEmpty();`
  - L36: `assertThat(registry.find("llm.calls").counter()).isNull();`

### OpenAiApiClientTest

- 소스: `backend/src/test/java/com/project/assetory/ai/openai/OpenAiApiClientTest.java`
- 분류: 단위 테스트
- L75 `success` — 1. 정상 200 — POST /chat/completions, Bearer 헤더 · model · messages(system · user) · max_completion_tokens, 결과 · 토큰 · 메트릭
  - L77: `server.expect(ExpectedCount.once(), requestTo(CHAT)).andExpect(method(HttpMethod.POST))`
  - L78: `.andExpect(header("Authorization", "Bearer " + TEST_KEY))`
  - L79: `.andExpect(requestTo(not(containsString(TEST_KEY))))`
  - L80: `.andExpect(jsonPath("$.model").value(TEST_MODEL))`
- L103 `temperatureSent` — 1-b. temperature 설정이 있으면 요청에 넣는다
  - L105: `server.expect(requestTo(CHAT)).andExpect(jsonPath("$.temperature").value(0.2))`
  - L110: `server.verify();`
- L115 `noUsage_noTokenMetric` — 1-c. 토큰 필드가 없으면 llm.tokens를 기록하지 않는다 (0으로 채우지 않음)
  - L121: `assertThat(registry.find("llm.tokens").counter()).isNull();`
  - L122: `assertThat(calls("success")).isEqualTo(1);`
- L136 `failureStatus` — 2. 실패 상태 → 유형 · llm.calls{result} · 재시도 없음(요청 1회)
  - L141: `Throwable thrown = catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L143: `assertThat(thrown).isInstanceOfSatisfying(OpenAiApiException.class, e -> {`
  - L144: `assertThat(e.getErrorType()).isEqualTo(expected);`
  - L145: `assertThat(e.getHttpStatus()).isEqualTo(status);`
- L153 `logLevels` — 2-b. 401은 ERROR(재시도 안 함), 429 속도 초과는 WARN
  - L160: `catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L161: `catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L163: `assertThat(output.getAll()).containsPattern("ERROR.*\\[OPENAI\\] 실패 응답\\(재시도 안 함\\).*type=AUTH")`
- L169 `timeout` — 3. 읽기 타임아웃 → NETWORK_ERROR (원인 예외를 붙이지 않는다)
  - L173: `Throwable thrown = catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L175: `assertThat(thrown).isInstanceOfSatisfying(OpenAiApiException.class, e -> {`
  - L176: `assertThat(e.getErrorType()).isEqualTo(OpenAiErrorType.NETWORK_ERROR);`
  - L177: `assertThat(e.getCause()).isNull();`
- L189 `unusable200` — 4. 200이지만 쓸 수 없는 응답 — 빈 내용 INVALID_RESPONSE · length TRUNCATED
  - L193: `Throwable thrown = catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L195: `assertThat(thrown).isInstanceOfSatisfying(OpenAiApiException.class,`
  - L196: `e -> assertThat(e.getErrorType()).isEqualTo(expected));`
  - L197: `assertThat(calls(result)).isEqualTo(1);`
- L205 `configMissing` — 5. 키 · 모델이 없으면 HTTP 요청 없이 CONFIG_MISSING
  - L209: `Throwable thrown = catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L211: `assertThat(thrown).isInstanceOfSatisfying(OpenAiApiException.class,`
  - L212: `e -> assertThat(e.getErrorType()).isEqualTo(OpenAiErrorType.CONFIG_MISSING));`
  - L213: `assertThat(calls("config_missing")).isEqualTo(1);`
- L219 `noSecretsInLogs` — 6. 로그 · 예외에 키 · 프롬프트 · 응답 내용이 남지 않는다 (성공 · 실패 모두)
  - L227: `Throwable auth = catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L228: `Throwable timeout = catchThrowable(() -> client.complete(LlmPurpose.CAUSE, SYSTEM, USER));`
  - L230: `assertThat(output.getAll()).doesNotContain(TEST_KEY).doesNotContain(SYSTEM).doesNotContain(USER)`
  - L232: `assertThat(auth.getMessage() + timeout.getMessage()).doesNotContain(TEST_KEY).doesNotContain(SYSTEM);`

### OpenAiConfigTest

- 소스: `backend/src/test/java/com/project/assetory/ai/openai/OpenAiConfigTest.java`
- 분류: 통합 테스트
- L32 `defaults` — 기본값: 공식 도메인 · 출력 상한 300 · 타임아웃 10초, 키 · 모델 · temperature 없음 — 그래도 기동
  - L35: `assertThat(context).hasNotFailed();`
  - L37: `assertThat(p.baseUrl()).isEqualTo("https://api.openai.com/v1");`
  - L38: `assertThat(p.maxOutputTokens()).isEqualTo(300);`
  - L39: `assertThat(p.connectTimeout()).isEqualTo(Duration.ofSeconds(10));`
- L50 `overrideByEnv` — 환경변수로 키 · 모델 · 상한 · temperature를 바꿀 수 있고, toString에 키가 나오지 않는다
  - L55: `assertThat(p.hasApiKey()).isTrue();`
  - L56: `assertThat(p.model()).isEqualTo("test-model");`
  - L57: `assertThat(p.maxOutputTokens()).isEqualTo(200);`
  - L58: `assertThat(p.temperature()).isEqualByComparingTo("0.2");`
- L65 `invalidMaxOutputTokens_fails` — 출력 상한 0 이하면 기동 실패
  - L66: `runner.withPropertyValues("ASSETORY_AI_OPENAI_MAX_OUTPUT_TOKENS=0").run(context -> assertThat(context).hasFailed());`

### OpenAiErrorTypeTest

- 소스: `backend/src/test/java/com/project/assetory/ai/openai/OpenAiErrorTypeTest.java`
- 분류: 단위 테스트
- L33 `retryable` — 재시도 금지 — 인증 · 잘못된 요청 · 쿼터 소진 · 키/모델 없음 (다시 해도 같다)
  - L34: `assertThat(OpenAiErrorType.AUTH.isRetryable()).isFalse();`
  - L35: `assertThat(OpenAiErrorType.BAD_REQUEST.isRetryable()).isFalse();`
  - L36: `assertThat(OpenAiErrorType.QUOTA_EXCEEDED.isRetryable()).isFalse();`
  - L37: `assertThat(OpenAiErrorType.CONFIG_MISSING.isRetryable()).isFalse();`

### OpenAiLiveVerificationTest

- 소스: `backend/src/test/java/com/project/assetory/ai/openai/OpenAiLiveVerificationTest.java`
- 분류: 통합 테스트 / 외부 실호출 태그: 기본 테스트에서 제외, 이번 미실행
- L92 `l1_success` — L1 — 정상 호출 1회(과금): 응답 필드 구조 · 토큰 · finish_reason · 지연, 우리 파서 · 클라이언트 요청 형식과 대조
- L134 `l2_invalidKey` — L2 — 잘못된 키(과금 없음): 인증 실패 HTTP 상태 · error 필드 · error.code, 우리 분류(AUTH)와 대조
- L147 `l3_client` — L3 — 우리 클라이언트로 같은 호출 1회(과금): 성공 여부 · 결과 유형만 (요청 형식 그대로 통하는지)

### OpenAiResponseParserTest

- 소스: `backend/src/test/java/com/project/assetory/ai/openai/OpenAiResponseParserTest.java`
- 분류: 단위 테스트
- L19 `success` — 정상 — 내용 · 토큰 수 · finish_reason=stop
  - L22: `assertThat(completion.text()).isEqualTo("같은 시점에 데모 공시가 있었습니다.");`
  - L23: `assertThat(completion.promptTokens()).isEqualTo(120);`
  - L24: `assertThat(completion.completionTokens()).isEqualTo(18);`
  - L25: `assertThat(completion.finishReason()).isEqualTo("stop");`
- L30 `missingUsage` — 토큰 필드가 없어도 성공 — 토큰은 null (0으로 채우지 않음)
  - L33: `assertThat(completion.text()).isNotBlank();`
  - L34: `assertThat(completion.promptTokens()).isNull();`
  - L35: `assertThat(completion.completionTokens()).isNull();`
- L40 `truncated` — finish_reason=length → TRUNCATED, 잘린 텍스트는 돌려주지 않는다
  - L41: `assertThatThrownBy(() -> OpenAiResponseParser.parse(fixture("chat-length.json")))`
  - L43: `assertThat(e.getErrorType()).isEqualTo(OpenAiErrorType.TRUNCATED);`
  - L44: `assertThat(e.getMessage()).doesNotContain("같은 시점");`
- L52 `invalid` — 내용 없음 · 공백 · 거절 · content_filter · choices 비어 있음 → INVALID_RESPONSE
  - L53: `assertThatThrownBy(() -> OpenAiResponseParser.parse(fixture(name)))`
  - L55: `e -> assertThat(e.getErrorType()).isEqualTo(OpenAiErrorType.INVALID_RESPONSE));`
- L62 `malformed` — 깨진 JSON · 객체가 아님 · 빈 본문 → INVALID_RESPONSE (파서 메시지를 넘기지 않는다)
  - L63: `assertThatThrownBy(() -> OpenAiResponseParser.parse(body))`
  - L65: `assertThat(e.getErrorType()).isEqualTo(OpenAiErrorType.INVALID_RESPONSE);`
  - L66: `assertThat(e.getCause()).isNull();`
- L72 `errorCode` — 실패 본문의 error.code만 꺼낸다 — 없거나 JSON이 아니면 null
  - L73: `assertThat(OpenAiResponseParser.errorCode(fixture("error-insufficient-quota.json"))).isEqualTo("insufficient_quota");`
  - L74: `assertThat(OpenAiResponseParser.errorCode(fixture("error-rate-limit.json"))).isEqualTo("rate_limit_exceeded");`
  - L75: `assertThat(OpenAiResponseParser.errorCode("{\"error\": {\"message\": \"x\"}}")).isNull();`
  - L76: `assertThat(OpenAiResponseParser.errorCode("<html>")).isNull();`

### LlmQuotaPropertiesTest

- 소스: `backend/src/test/java/com/project/assetory/ai/quota/LlmQuotaPropertiesTest.java`
- 분류: 통합 테스트
- L26 `defaults` — 기본값 — 사용자 신규 요약 일 10건(01 §7.1), 전역 일 200 · 월 3,000(01 §14 #21 제안값)
  - L29: `assertThat(p.causeDailyPerUser()).isEqualTo(10);`
  - L30: `assertThat(p.globalDaily()).isEqualTo(200);`
  - L31: `assertThat(p.globalMonthly()).isEqualTo(3000);`
- L37 `overrideByEnv` — 환경변수로 바꿀 수 있다
  - L42: `assertThat(p.causeDailyPerUser()).isEqualTo(3);`
  - L43: `assertThat(p.globalDaily()).isEqualTo(50);`
  - L44: `assertThat(p.globalMonthly()).isEqualTo(900);`
- L50 `rejectsZero` — 0 이하는 기동 실패
  - L51: `runner.withPropertyValues("ASSETORY_AI_QUOTA_CAUSE_DAILY_PER_USER=0").run(context -> assertThat(context).hasFailed());`
  - L52: `runner.withPropertyValues("ASSETORY_AI_QUOTA_GLOBAL_DAILY=0").run(context -> assertThat(context).hasFailed());`
  - L53: `runner.withPropertyValues("ASSETORY_AI_QUOTA_GLOBAL_MONTHLY=-1").run(context -> assertThat(context).hasFailed());`

### LlmQuotaServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/ai/quota/LlmQuotaServiceIntegrationTest.java`
- 분류: 통합 테스트
- L76 `userBoundary` — 경계 — 기본 한도 10: 10번째까지 통과, 11번째 사용자 한도 초과 · 아무것도 증가하지 않음
  - L79: `assertThat(service.acquireCause(List.of(1L))).as("%d번째", i).isEqualTo(QuotaResult.granted(1L));`
  - L81: `assertThat(service.acquireCause(List.of(1L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));`
  - L83: `assertThat(get(user(1))).isEqualTo("10");`
  - L84: `assertThat(get(DAY)).isEqualTo("10");`
- L91 `picksFirstWithRoom` — 차감 대상 — 앞 후보가 한도면 다음 후보 1명만 차감, 앞 후보 값은 그대로(Q-8)
  - L96: `assertThat(service.acquireCause(List.of(1L, 2L, 3L))).isEqualTo(QuotaResult.granted(2L));`
  - L97: `assertThat(get(user(1))).isEqualTo("2");`
  - L98: `assertThat(get(user(2))).isEqualTo("1");`
  - L99: `assertThat(get(user(3))).isNull();`
- L105 `dailyBudget` — 전역 일 예산 초과 → GLOBAL_BUDGET_EXCEEDED, 사용자 · 전역 키 모두 증가 없음
  - L110: `assertThat(service.acquireCause(List.of(3L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.GLOBAL_BUDGET_EXCEEDED));`
  - L111: `assertThat(get(user(3))).isNull();`
  - L112: `assertThat(get(DAY)).isEqualTo("2");`
  - L113: `assertThat(get(MONTH)).isEqualTo("2");`
- L119 `monthlyBudget` — 전역 월 예산 초과 → 일 예산이 남아도 GLOBAL_BUDGET_EXCEEDED
  - L121: `assertThat(service(10, 200, 5).acquireCause(List.of(1L)))`
  - L123: `assertThat(get(user(1))).isNull();`
  - L124: `assertThat(get(DAY)).isNull();`
- L129 `userCheckedFirst` — 둘 다 막히면 사용자 한도가 먼저(D1)
  - L132: `assertThat(service(10, 200, 3000).acquireCause(List.of(1L)))`
  - L134: `assertThat(exceeded("user")).isEqualTo(1);`
  - L135: `assertThat(exceeded("global")).isZero();`
- L140 `nextDay` — 날짜가 바뀌면(KST 자정) 새 키로 다시 통과 — 월이 같으면 월 키는 이어서 센다
  - L142: `assertThat(today.acquireCause(List.of(1L))).isEqualTo(QuotaResult.granted(1L));`
  - L143: `assertThat(today.acquireCause(List.of(1L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));`
  - L146: `assertThat(tomorrow.acquireCause(List.of(1L))).isEqualTo(QuotaResult.granted(1L));`
  - L147: `assertThat(get("ai:quota:cause:1:20261130")).isEqualTo("1");`
- L154 `ttl` — TTL — 사용자 1일 · 전역 일 2일 · 전역 월 32일(05 §9)
  - L157: `assertThat(redis.getExpire(user(1))).isBetween(86_390L, 86_400L);`
  - L158: `assertThat(redis.getExpire(DAY)).isBetween(172_790L, 172_800L);`
  - L159: `assertThat(redis.getExpire(MONTH)).isBetween(2_764_790L, 2_764_800L);`
- L164 `ttlRepair` — TTL 없이 남은 기존 키 — 증가할 때 TTL이 걸린다(TTL == -1 조건, D5). 이미 TTL이 있으면 다시 늘리지 않는다
  - L170: `assertThat(get(user(1))).isEqualTo("4");`
  - L171: `assertThat(redis.getExpire(user(1))).isBetween(86_390L, 86_400L);`
  - L172: `assertThat(redis.getExpire(DAY)).isLessThanOrEqualTo(100L);`
- L177 `concurrent` — 동시 요청 — 스레드 20개가 한 번에 요청해도 통과 수는 정확히 한도(10)와 같다
  - L195: `assertThat(granted).isEqualTo(10);`
  - L199: `assertThat(get(user(1))).isEqualTo("10");`
  - L200: `assertThat(get(DAY)).isEqualTo("10");`

### LlmQuotaServiceTest

- 소스: `backend/src/test/java/com/project/assetory/ai/quota/LlmQuotaServiceTest.java`
- 분류: 단위 테스트
- L55 `keysAndArgs` — 키 — 전역 일 · 전역 월 · 후보 사용자 순(05 §9), 날짜는 KST. 인자는 한도 3개 + TTL 3개(1일 · 2일 · 32일)
  - L62: `verify(redis).execute(any(RedisScript.class), keys.capture(), args.capture());`
  - L63: `assertThat(keys.getValue()).containsExactly("ai:budget:global:20261201", "ai:budget:global:202612",`
  - L65: `assertThat(Arrays.asList(args.getValue())).containsExactly("10", "200", "3000", "86400", "172800", "2764800");`
- L70 `mapping` — 반환값 매핑 — 0 이상은 후보 목록 위치의 사용자에게 차감, -1 사용자 한도, -2 전역 예산
  - L74: `assertThat(service.acquireCause(List.of(7L, 3L))).isEqualTo(QuotaResult.granted(3L));`
  - L76: `assertThat(service.acquireCause(List.of(7L, 3L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));`
  - L78: `assertThat(service.acquireCause(List.of(7L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.GLOBAL_BUDGET_EXCEEDED));`
  - L80: `assertThat(exceeded("user")).isEqualTo(1);`
- L86 `grantedOnlyHasUser` — GRANTED만 사용자 id를 갖는다
  - L87: `assertThat(QuotaResult.granted(3L).granted()).isTrue();`
  - L88: `assertThat(QuotaResult.granted(3L).userId()).isEqualTo(3L);`
  - L89: `assertThat(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE).granted()).isFalse();`
  - L90: `assertThat(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE).userId()).isNull();`
- L97 `redisDown` — Redis 장애 → UNAVAILABLE, 예외가 밖으로 나가지 않고 초과 메트릭도 올리지 않는다(fail-closed, D3 · D7)
  - L101: `assertThat(service(LocalDateTime.of(2026, 11, 29, 10, 0)).acquireCause(List.of(7L)))`
  - L103: `assertThat(exceeded("user")).isZero();`
  - L104: `assertThat(exceeded("global")).isZero();`
- L109 `nullResult` — 스크립트 결과가 null(파이프라인 · 트랜잭션 안 실행 등)이면 UNAVAILABLE
  - L111: `assertThat(service(LocalDateTime.of(2026, 11, 29, 10, 0)).acquireCause(List.of(7L)))`
- L117 `contractViolation` — 빈 · null 후보 목록, null 원소 → IllegalArgumentException(호출 계약 위반), Redis · 메트릭을 건드리지 않는다(D4)
  - L120: `assertThatThrownBy(() -> service.acquireCause(List.of())).isInstanceOf(IllegalArgumentException.class);`
  - L121: `assertThatThrownBy(() -> service.acquireCause(null)).isInstanceOf(IllegalArgumentException.class);`
  - L122: `assertThatThrownBy(() -> service.acquireCause(Arrays.asList(7L, null))).isInstanceOf(IllegalArgumentException.class);`
  - L124: `assertThat(registry.getMeters()).isEmpty();`

### BackfillEvidenceCollectIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/BackfillEvidenceCollectIntegrationTest.java`
- 분류: 통합 테스트
- L86 `backfillOnly_disclosure_skipped` — 1. 소급만 + 공시 있음(과거) → RELATED_FOUND + SUMMARY_SKIPPED, 요약 NULL (LLM 미호출)
  - L93: `assertThat(saved.getEvidenceStatus()).isEqualTo(EvidenceStatus.RELATED_FOUND);`
  - L94: `assertThat(saved.getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L95: `assertThat(saved.getAiSummary()).isNull();`
- L100 `backfillOnly_newsOnly_skipped` — 2. 소급만 + 뉴스만(과거) → SUMMARY_SKIPPED (Q-3 경로, 생략을 두 번 부르지 않는다)
  - L106: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
- L111 `backfillOnly_noEvidence` — 3. 소급만 + 근거 0건 → NO_EVIDENCE
  - L116: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
- L121 `mixed_staysCollecting` — 4. 소급 + 실시간 혼합(과거, 공시 있음) → COLLECTING 유지 (실시간 사용자는 요약 대상)
  - L129: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L134 `today_notCollected` — 5. 오늘 날짜 소급 분석은 연동 때 수집하지 않는다 — PENDING 유지, 수집기 호출 0회 (16:00 배치 몫)
  - L139: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L140: `assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();`
- L145 `oneFailure_othersCollected` — 6. 분석 1건 수집이 예외를 던져도 나머지는 수집된다
  - L152: `assertThat(reload(failing).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L153: `assertThat(reload(ok).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L154: `assertThat(result.selected()).isEqualTo(2);`
  - L155: `assertThat(result.failed()).isEqualTo(1);`
- L160 `limit` — 7. 상한 경계 — 대상 4건 · 상한 3건이면 |변동률| 큰 3건만 수집, 가장 작은 1건은 PENDING
  - L168: `assertThat(result.candidates()).isEqualTo(4);`
  - L169: `assertThat(result.selected()).isEqualTo(3);`
  - L170: `assertThat(reload(a).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L171: `assertThat(List.of(reload(b), reload(c), reload(d))).allSatisfy(x ->`
- L177 `idempotent` — 8. 같은 목록을 다시 처리해도 상태 · 근거 행 수가 바뀌지 않는다 (멱등, 예외 없음)
  - L185: `assertThat(again.selected()).isZero(); // PENDING이 아니라 대상에서 빠진다`
  - L186: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L187: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isEqualTo(rows);`
  - L188: `assertThat(disclosure.calls.get()).isEqualTo(1);`
- L193 `noAiQuotaKeys` — 9. AI 한도 · 예산 Redis 키(ai:*)를 건드리지 않는다
  - L200: `assertThat(redis.keys("ai:*")).isEqualTo(before);`

### AnalysisConfigTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/config/AnalysisConfigTest.java`
- 분류: 통합 테스트
- L21 `defaults` — 기본값: 시장 동반 기준 2.0%p (01 §14 #12 임시값)
  - L23: `assertThat(context).hasNotFailed();`
  - L25: `assertThat(properties.marketMove().maxExcessRate()).isEqualByComparingTo("2.0");`
- L31 `overrideByEnv` — 환경변수만으로 기준을 바꿀 수 있다
  - L33: `.run(context -> assertThat(context.getBean(AnalysisProperties.class).marketMove().maxExcessRate())`
- L39 `backfillCollectMax` — 기본값: 소급 직후 근거 수집 상한 50건 (Q-4), 환경변수로 바꿀 수 있다
  - L40: `runner.run(context -> assertThat(context.getBean(AnalysisProperties.class).backfillCollectMax()).isEqualTo(50));`
  - L42: `.run(context -> assertThat(context.getBean(AnalysisProperties.class).backfillCollectMax()).isEqualTo(7));`
- L47 `pastEventsMax` — 지난 이벤트 개수(Q-9 · ANL-10) 기본 5, 환경변수로 바꿀 수 있고 0 이하는 기동 실패
  - L48: `runner.run(context -> assertThat(context.getBean(AnalysisProperties.class).pastEventsMax()).isEqualTo(5));`
  - L50: `.run(context -> assertThat(context.getBean(AnalysisProperties.class).pastEventsMax()).isEqualTo(3));`
  - L51: `runner.withPropertyValues("ASSETORY_ANALYSIS_PAST_EVENTS_MAX=0").run(context -> assertThat(context).hasFailed());`
- L56 `summaryMaxAttempts` — 요약 시도 상한(작업 2) 기본 3, 환경변수로 바꿀 수 있고 0 이하는 기동 실패
  - L57: `runner.run(context -> assertThat(context.getBean(AnalysisProperties.class).summary().maxAttempts()).isEqualTo(3));`
  - L59: `.run(context -> assertThat(context.getBean(AnalysisProperties.class).summary().maxAttempts()).isEqualTo(5));`
  - L60: `runner.withPropertyValues("ASSETORY_ANALYSIS_SUMMARY_MAX_ATTEMPTS=0").run(context -> assertThat(context).hasFailed());`
- L65 `summaryMaxDisclosures` — 요약 입력 공시 상한(작업 3, D5) 기본 10, 환경변수로 바꿀 수 있고 0 이하는 기동 실패
  - L66: `runner.run(context -> assertThat(context.getBean(AnalysisProperties.class).summary().maxDisclosures()).isEqualTo(10));`
  - L68: `.run(context -> assertThat(context.getBean(AnalysisProperties.class).summary().maxDisclosures()).isEqualTo(4));`
  - L69: `runner.withPropertyValues("ASSETORY_ANALYSIS_SUMMARY_MAX_DISCLOSURES=0").run(context -> assertThat(context).hasFailed());`
- L74 `backfillCollectMax_rejectsZero` — 소급 수집 상한 0 이하는 기동 실패
  - L76: `.run(context -> assertThat(context).hasFailed());`
- L81 `retryDefaults` — 재시도 기본값(Q-6): 30분 주기 · 24시간 창 · 1회 50건, 켜짐은 일일 배치 설정을 따른다(기본 꺼짐)
  - L84: `assertThat(retry.enabled()).isFalse();`
  - L85: `assertThat(retry.cron()).isEqualTo("0 */30 * * * *");`
  - L86: `assertThat(retry.window()).isEqualTo(java.time.Duration.ofHours(24));`
  - L87: `assertThat(retry.maxPerRun()).isEqualTo(50);`
- L95 `retryOverride` — 재시도 설정은 환경변수로 바꿀 수 있고, 1회 상한 0 이하는 기동 실패
  - L101: `assertThat(retry.enabled()).isFalse();`
  - L102: `assertThat(retry.cron()).isEqualTo("0 */10 * * * *");`
  - L103: `assertThat(retry.window()).isEqualTo(java.time.Duration.ofHours(6));`
  - L104: `assertThat(retry.maxPerRun()).isEqualTo(7);`
- L111 `rejectsNegative` — 음수 기준은 기동 실패
  - L113: `.run(context -> assertThat(context).hasFailed());`

### EvidenceConfigTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/config/EvidenceConfigTest.java`
- 분류: 통합 테스트
- L21 `defaults` — 기본값: 외부 호출 타임아웃 10초, 공시 · 뉴스 수집 범위 이벤트일 전 1일 ~ 후 1일 (임시값)
  - L23: `assertThat(context).hasNotFailed();`
  - L25: `assertThat(properties.callTimeout()).isEqualTo(Duration.ofSeconds(10));`
  - L26: `assertThat(properties.disclosure().daysBefore()).isEqualTo(1);`
  - L27: `assertThat(properties.disclosure().daysAfter()).isEqualTo(1);`
- L35 `overrideByEnv` — 환경변수만으로 타임아웃 · 수집 범위를 바꿀 수 있다
  - L41: `assertThat(properties.callTimeout()).isEqualTo(Duration.ofSeconds(5));`
  - L42: `assertThat(properties.disclosure().daysBefore()).isEqualTo(4);`
  - L43: `assertThat(properties.disclosure().daysAfter()).isEqualTo(3);`
  - L44: `assertThat(properties.news().daysBefore()).isEqualTo(2);`
- L51 `negativeWindow_fails` — 수집 범위가 음수면 기동에 실패한다
  - L53: `.run(context -> assertThat(context).hasFailed());`

### NewsRetentionConfigTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/config/NewsRetentionConfigTest.java`
- 분류: 통합 테스트
- L23 `defaults` — 기본값: 켜짐 · 20일 · 매일 03:30 — 하루 1회라 실제 최대 보관이 21일 미만
  - L25: `assertThat(context).hasNotFailed();`
  - L27: `assertThat(properties.enabled()).isTrue();`
  - L28: `assertThat(properties.days()).isEqualTo(20);`
  - L29: `assertThat(properties.cron()).isEqualTo("0 30 3 * * *");`
- L36 `disabledAndOverride` — enabled=false면 스케줄 빈이 등록되지 않는다 · 환경변수로 기간을 바꿀 수 있다
  - L39: `assertThat(context).doesNotHaveBean(NewsEvidenceRetentionJob.class);`
  - L40: `assertThat(context.getBean(NewsRetentionProperties.class).days()).isEqualTo(10);`
- L46 `invalidDays_fail` — 보관 기간이 1일 미만이거나 21일 이상이면 기동 실패 — 약관상 서버 보관 21일 이내(B0 A안)
  - L47: `runner.withPropertyValues("ASSETORY_EVIDENCE_NEWS_RETENTION_DAYS=0").run(context -> assertThat(context).hasFailed());`
  - L48: `runner.withPropertyValues("ASSETORY_EVIDENCE_NEWS_RETENTION_DAYS=21").run(context -> assertThat(context).hasFailed());`

### DartApiClientTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartApiClientTest.java`
- 분류: 단위 테스트
- L66 `list_requestParams` — 1. 유형별 1회 — pblntf_ty · bgn_de · end_de · corp_code · page_no · page_count를 넣어 부른다
  - L68: `server.expect(requestTo(startsWith(LIST))).andExpect(method(HttpMethod.GET))`
  - L69: `.andExpect(queryParam("crtfc_key", TEST_KEY))`
  - L70: `.andExpect(queryParam("corp_code", "00999901"))`
  - L71: `.andExpect(queryParam("bgn_de", "20261104"))`
- L87 `list_pages` — 2. total_page 2 → 2페이지까지 부르고 합친다
  - L88: `server.expect(requestTo(startsWith(LIST))).andExpect(queryParam("page_no", "1"))`
  - L90: `server.expect(requestTo(startsWith(LIST))).andExpect(queryParam("page_no", "2"))`
  - L95: `assertThat(result).extracting(DartDisclosure::receiptNo)`
  - L97: `server.verify();`
- L102 `list_pageLimit` — 2-b. 페이지 상한(max-pages)을 넘으면 실패 — 일부만 돌려주지 않는다
  - L107: `assertThatThrownBy(() -> client.list("00999901", FROM, TO, "B"))`
  - L109: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.TOO_MANY_PAGES));`
  - L110: `server.verify();`
- L115 `list_noData` — 013(데이터 없음) → 빈 목록, 성공으로 기록
  - L119: `assertThat(client.list("00999901", FROM, TO, "B")).isEmpty();`
  - L120: `assertThat(count("list", "success")).isEqualTo(1);`
- L125 `list_timeout` — 3. 타임아웃(읽기 시간 초과) → NETWORK_ERROR
  - L128: `assertThatThrownBy(() -> client.list("00999901", FROM, TO, "B"))`
  - L130: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.NETWORK_ERROR));`
  - L131: `assertThat(count("list", "fail")).isEqualTo(1);`
- L136 `list_invalidKey_noRetry` — 4. 키 오류(010) → 1회만 부르고 실패 (인증 실패 재시도 금지)
  - L140: `assertThatThrownBy(() -> client.list("00999901", FROM, TO, "B"))`
  - L142: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.KEY_OR_ACCESS));`
  - L143: `server.verify();`
- L148 `corpCodes` — 5. corpCode ZIP → 상장사만 · 비상장 제외
  - L149: `server.expect(requestTo(startsWith(CORP_CODE))).andExpect(queryParam("crtfc_key", TEST_KEY))`
  - L152: `assertThat(client.corpCodes()).containsExactlyInAnyOrderEntriesOf(Map.of("999901", "00999901", "999903", "00999903"));`
  - L153: `assertThat(count("corp-code", "success")).isEqualTo(1);`
- L158 `corpCodes_error` — 5-b. corpCode가 ZIP이 아닌 오류 응답 → 실패
  - L162: `assertThatThrownBy(() -> client.corpCodes())`
  - L164: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.KEY_OR_ACCESS));`
  - L165: `assertThat(count("corp-code", "fail")).isEqualTo(1);`
- L170 `metricsTags` — 6. 메트릭 external.api.calls · external.api.latency — provider=dart, api=list · corp-code
  - L179: `assertThat(registry.get("external.api.calls").tags("provider", "dart", "api", "list", "result", "success").counter().count())`
  - L181: `assertThat(registry.get("external.api.latency").tags("provider", "dart", "api", "corp-code").timer().count()).isEqualTo(1);`
  - L183: `assertThat(registry.getMeters()).flatExtracting(m -> m.getId().getTags()).extracting(Tag::getKey)`
- L189 `noKeyLeak` — 7. 키 유출 없음 — 실패 예외 메시지 · cause 체인 · 로그 · 메트릭 태그 어디에도 키가 없다
  - L195: `Throwable timeout = catchThrowable(() -> client.list("00999901", FROM, TO, "B"));`
  - L196: `Throwable invalidKey = catchThrowable(() -> client.list("00999901", FROM, TO, "I"));`
  - L197: `Throwable corpCode = catchThrowable(() -> client.corpCodes());`
  - L200: `assertThat(t).isInstanceOf(DartApiException.class);`
- L214 `emptyKey_failsWithoutCall` — 8. 키가 비어 있으면 HTTP를 부르지 않고 CONFIG_MISSING으로 실패
  - L217: `assertThatThrownBy(() -> noKey.list("00999901", FROM, TO, "B"))`
  - L219: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.CONFIG_MISSING));`
  - L220: `assertThatThrownBy(noKey::corpCodes).isInstanceOf(DartApiException.class);`
  - L221: `server.verify();`

### DartConfigTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartConfigTest.java`
- 분류: 통합 테스트
- L30 `defaults` — 기본값: 공식 도메인 · 유형 B · I · D · 페이지 상한 2 · corpCode 타임아웃 30초, 키 없이도 빈 생성
  - L33: `assertThat(context).hasNotFailed();`
  - L35: `assertThat(properties.baseUrl()).isEqualTo("https://opendart.fss.or.kr/api");`
  - L36: `assertThat(properties.disclosureTypes()).containsExactly("B", "I", "D");`
  - L37: `assertThat(properties.maxPages()).isEqualTo(2);`
- L46 `overrideByEnv` — 환경변수로 유형 · 상한을 바꿀 수 있고, toString에 키가 나오지 않는다
  - L51: `assertThat(properties.disclosureTypes()).containsExactly("B", "I");`
  - L52: `assertThat(properties.maxPages()).isEqualTo(3);`
  - L53: `assertThat(properties.hasApiKey()).isTrue();`
  - L54: `assertThat(properties.toString()).doesNotContain(DartTestSupport.TEST_KEY);`
- L60 `invalidTypes_fail` — 공시 유형은 A~J 한 글자만 — 그 밖의 값 · 빈 목록이면 기동 실패
  - L61: `runner.withPropertyValues("ASSETORY_DART_DISCLOSURE_TYPES=B,X").run(context -> assertThat(context).hasFailed());`
  - L62: `runner.withPropertyValues("ASSETORY_DART_MAX_PAGES=0").run(context -> assertThat(context).hasFailed());`

### DartCorpCodeCacheTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartCorpCodeCacheTest.java`
- 분류: 단위 테스트
- L50 `sameDay_fetchOnce` — 1. 같은 날 여러 번 조회 → 수신 1회
  - L54: `assertThat(cache.corpCodeOf("999901")).contains("00999901");`
  - L56: `verify(client, times(1)).corpCodes();`
- L61 `dateChange_refetch` — 2. KST 날짜가 바뀌면 다시 받는다 — 자정 직전 · 직후로 확인
  - L64: `assertThat(cache.corpCodeOf("999903")).isEmpty();`
  - L68: `assertThat(cache.corpCodeOf("999903")).contains("00999903");`
  - L69: `verify(client, times(2)).corpCodes();`
- L74 `concurrentFirstLookup_fetchOnce` — 3. 동시 10개 스레드의 첫 조회 → 수신 1회, 모두 같은 결과
  - L91: `assertThat(f.get(5, TimeUnit.SECONDS)).contains("00999901");`
  - L96: `verify(client, times(1)).corpCodes();`
- L101 `firstFetchFails_throws` — 4-a. 첫 수신 실패 → 실패 (맵이 없는데 0건으로 굳히지 않는다)
  - L104: `assertThatThrownBy(() -> cache.corpCodeOf("999901")).isInstanceOf(DartApiException.class);`
- L109 `firstFetchFails_thenRetries` — 4-b. 첫 수신 실패 뒤 다음 조회에서 다시 시도해 성공하면 그 맵을 쓴다
  - L114: `assertThatThrownBy(() -> cache.corpCodeOf("999901")).isInstanceOf(DartApiException.class);`
  - L115: `assertThat(cache.corpCodeOf("999901")).contains("00999901");`
  - L116: `verify(client, times(2)).corpCodes();`
- L121 `refetchFails_usesPreviousMap` — 4-c. 이전 맵이 있고 재수신 실패 → 이전 맵으로 답하고, 그날은 다시 받지 않는다
  - L128: `assertThat(cache.corpCodeOf("999901")).contains("00999901");`
  - L129: `assertThat(cache.corpCodeOf("999901")).contains("00999901");`
  - L130: `verify(client, times(2)).corpCodes();`
  - L135: `assertThat(cache.corpCodeOf("999903")).contains("00999903");`
- L140 `unknownTicker_empty` — 5. 맵에 없는 종목(비상장 · ETF 등) → 빈 결과, 정상
  - L143: `assertThat(cache.corpCodeOf("000000")).isEmpty();`

### DartCorpCodeParserTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartCorpCodeParserTest.java`
- 분류: 단위 테스트
- L20 `listedOnly` — 상장사(stock_code 있음)만 담는다 — 비상장(공백)은 뺀다
  - L23: `assertThat(codes).containsExactlyInAnyOrderEntriesOf(Map.of("999901", "00999901", "999903", "00999903"));`
- L28 `jsonError` — ZIP이 아닌 JSON 오류 응답 → status로 분류해 실패
  - L31: `assertThatThrownBy(() -> DartCorpCodeParser.parse(body))`
  - L33: `assertThat(e.getErrorType()).isEqualTo(DartErrorType.KEY_OR_ACCESS);`
  - L34: `assertThat(e.getDartCode()).isEqualTo("010");`
- L40 `xmlError` — ZIP이 아닌 XML 오류 응답 → status로 분류해 실패
  - L44: `assertThatThrownBy(() -> DartCorpCodeParser.parse(body))`
  - L46: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.RATE_LIMIT));`
- L51 `invalid` — 해석할 수 없는 본문 · 빈 ZIP · 상장사 0건 → INVALID_RESPONSE (0건으로 굳히지 않는다)
  - L61: `assertThatThrownBy(() -> DartCorpCodeParser.parse(body))`
  - L63: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.INVALID_RESPONSE));`
- L69 `noExternalEntity` — 외부 엔티티(XXE)를 읽지 않는다
  - L75: `assertThatThrownBy(() -> DartCorpCodeParser.parse(corpCodeZip(xxe))).isInstanceOf(DartApiException.class);`

### DartDisclosureCollectorIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartDisclosureCollectorIntegrationTest.java`
- 분류: 통합 테스트
- L79 `etf_noDartCall` — 1. ETF → DART를 부르지 않는다 (고유번호 조회도 없음), 근거 0건 NO_EVIDENCE
  - L86: `assertThat(result.runs()).isEmpty();`
  - L87: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
- L92 `success_savedAsDisclosure` — 2. 정상 → 유형 B · I · D를 이벤트일 전후 1일로 조회, COLLECTING · 근거 행 저장(published_at NULL · 뷰어 링크 · 접수번호)
  - L101: `verify(dartApiClient).list(CORP_CODE, DATE.minusDays(1), DATE.plusDays(1), type);`
  - L103: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L104: `assertThat(result.status()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L107: `assertThat(rows).extracting(EventSource::getExternalId)`
- L122 `noData_noEvidence` — 3. 모든 유형이 0건(013) → NO_EVIDENCE (정상 결과)
  - L128: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L129: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L130: `assertThat(reload(analysis).getEvidenceCount()).isZero();`
- L135 `keyError_staysPending` — 4. 키 오류(DART가 유일한 수집기) → 수집기 실패 · 저장 0 · PENDING 유지
  - L142: `assertThat(result.outcome()).isEqualTo(Outcome.ALL_FAILED);`
  - L143: `assertThat(result.runs()).singleElement().satisfies(run -> {`
  - L144: `assertThat(run.sourceType()).isEqualTo(SourceType.DISCLOSURE);`
  - L145: `assertThat(run.success()).isFalse();`
- L155 `partialTypeFailure_allOrNothing` — 5. 유형 B 성공 · I 실패 → 수집기 전체 실패, B 근거도 저장하지 않고 PENDING (전부 성공 아니면 실패)
  - L163: `assertThat(result.outcome()).isEqualTo(Outcome.ALL_FAILED);`
  - L164: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isZero();`
  - L165: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L166: `verify(dartApiClient, never()).list(anyString(), any(), any(), eq("D"));`
- L171 `unknownCorp_noEvidence` — 6. 고유번호 맵에 없는 종목(비상장 등) → 목록을 부르지 않고 NO_EVIDENCE (정상 0건)
  - L177: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L178: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L179: `verify(dartApiClient, never()).list(anyString(), any(), any(), anyString());`
- L184 `corpCodeUnavailable_staysPending` — 6-b. 고유번호 맵을 받지 못하면 수집기 실패 → PENDING (0건으로 굳히지 않는다)
  - L191: `assertThat(result.outcome()).isEqualTo(Outcome.ALL_FAILED);`
  - L192: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
- L197 `rerun_noCall` — 7. 수집이 끝난 분석을 다시 부르면 DART를 부르지 않는다 (B1 멱등)
  - L206: `assertThat(second.outcome()).isEqualTo(Outcome.SKIPPED_NOT_PENDING);`
  - L207: `verify(dartApiClient, times(3)).list(anyString(), any(), any(), anyString());`
  - L208: `verify(corpCodeCache, times(1)).corpCodeOf(analysis.getTicker());`
  - L209: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isEqualTo(3);`

### DartEvidenceMapperTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartEvidenceMapperTest.java`
- 분류: 단위 테스트
- L18 `toEvidence` — 공시 → 근거: DISCLOSURE · title 앞뒤 공백만 제거 · DART · published_at NULL · 뷰어 링크 · 접수번호
  - L22: `assertThat(evidences).hasSize(3);`
  - L24: `assertThat(first.type()).isEqualTo(SourceType.DISCLOSURE);`
  - L25: `assertThat(first.title()).isEqualTo("주요사항보고서(자기주식취득결정)");`
  - L26: `assertThat(first.sourceName()).isEqualTo("DART");`
- L36 `correctionKept` — 정정 공시([기재정정] 등)도 제목 그대로 근거에 넣는다 (확정 사항 3)
  - L40: `assertThat(evidences).extracting(CollectedEvidence::title).contains("[기재정정]주요사항보고서(유상증자결정)");`
- L45 `duplicateReceiptNo_once` — 같은 접수번호가 여러 번 오면 1건(처음 것) — 유형별 호출 결과를 합칠 때도 같은 규칙
  - L50: `assertThat(DartEvidenceMapper.toEvidences(twice)).hasSize(1);`
  - L51: `assertThat(DartEvidenceMapper.toEvidences(merged)).extracting(CollectedEvidence::externalId)`
- L57 `empty` — 빈 목록 → 빈 근거
  - L58: `assertThat(DartEvidenceMapper.toEvidences(List.of())).isEmpty();`

### DartListParserTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartListParserTest.java`
- 분류: 단위 테스트
- L20 `success` — 정상(000) — 페이지 정보와 공시 행을 원문 그대로 읽는다 (정정 공시 · 비고 포함)
  - L23: `assertThat(page.pageNo()).isEqualTo(1);`
  - L24: `assertThat(page.totalPage()).isEqualTo(1);`
  - L25: `assertThat(page.totalCount()).isEqualTo(3);`
  - L26: `assertThat(page.items()).hasSize(3);`
- L39 `noData_emptyPage` — 데이터 없음(013) — 오류가 아니라 0건 정상
  - L42: `assertThat(page.items()).isEmpty();`
  - L43: `assertThat(page.totalPage()).isZero();`
- L48 `multiPage` — 여러 페이지 응답의 total_page · page_no를 읽는다
  - L52: `assertThat(first.totalPage()).isEqualTo(2);`
  - L53: `assertThat(first.items()).hasSize(2);`
  - L54: `assertThat(second.pageNo()).isEqualTo(2);`
  - L55: `assertThat(second.items()).hasSize(1);`
- L89 `errorFixtures` — 픽스처의 010 · 020도 같은 분류
  - L90: `assertThatThrownBy(() -> DartListParser.parse(fixture("error-invalid-key.json")))`
  - L92: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.KEY_OR_ACCESS));`
  - L93: `assertThatThrownBy(() -> DartListParser.parse(fixture("error-rate-limit.json")))`
  - L95: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.RATE_LIMIT));`
- L109 `invalidResponse` — 해석할 수 없는 응답은 INVALID_RESPONSE(재시도 대상) — 빈 값을 지어내 채우지 않는다
  - L110: `assertThatThrownBy(() -> DartListParser.parse(body))`
  - L112: `e -> assertThat(e.getErrorType()).isEqualTo(DartErrorType.INVALID_RESPONSE));`

### DartReceiptNoTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/dart/DartReceiptNoTest.java`
- 분류: 단위 테스트
- L19 `dateOf` — 접수번호 앞 8자리 → 날짜
  - L20: `assertThat(DartReceiptNo.dateOf("20261105900001")).isEqualTo(LocalDate.of(2026, 11, 5));`
- L25 `isValid` — 14자리 숫자만 유효
  - L26: `assertThat(DartReceiptNo.isValid("20261105900001")).isTrue();`
  - L27: `assertThat(DartReceiptNo.isValid("2026110590000")).isFalse();`
  - L28: `assertThat(DartReceiptNo.isValid("2026110590000A")).isFalse();`
  - L29: `assertThat(DartReceiptNo.isValid(null)).isFalse();`
- L36 `invalid` — 형식이 틀리거나 없는 날짜면 예외 — 날짜를 추측하지 않는다
  - L37: `assertThatThrownBy(() -> DartReceiptNo.dateOf(receiptNo)).isInstanceOf(IllegalArgumentException.class);`

### AfterCloseCalculatorTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/AfterCloseCalculatorTest.java`
- 분류: 단위 테스트
- L21 `sameDayWithTime` — 같은 날 시각 있음 — 15:29는 장 마감 전, 15:30 정각 · 15:31은 장 마감 이후
  - L22: `assertThat(judge(EVENT.atTime(15, 29))).isFalse();`
  - L23: `assertThat(judge(EVENT.atTime(15, 30))).isTrue();`
  - L24: `assertThat(judge(EVENT.atTime(15, 31))).isTrue();`
- L29 `withoutTime` — 시각 없음 — 같은 날은 판정 불가(null), 다음 날은 이후, 전날은 이전
  - L30: `assertThat(AfterCloseCalculator.afterClose(EVENT, null, EVENT, CLOSE)).isNull();`
  - L31: `assertThat(AfterCloseCalculator.afterClose(EVENT.plusDays(1), null, EVENT, CLOSE)).isTrue();`
  - L32: `assertThat(AfterCloseCalculator.afterClose(EVENT.minusDays(1), null, EVENT, CLOSE)).isFalse();`
- L37 `otherDayWithTime` — 시각 있음 · 다른 날 — 다음 날 09:00은 이후, 전날 16:00은 이전(당일 장 시작 전 공개)
  - L38: `assertThat(judge(EVENT.plusDays(1).atTime(9, 0))).isTrue();`
  - L39: `assertThat(judge(EVENT.minusDays(1).atTime(16, 0))).isFalse();`
- L44 `timeWinsOverDate` — 시각이 있으면 시각의 날짜를 쓴다 — 날짜 인자가 달라도 시각 기준
  - L45: `assertThat(AfterCloseCalculator.afterClose(EVENT.minusDays(3), EVENT.atTime(16, 0), EVENT, CLOSE)).isTrue();`
- L50 `closeTimeChanges` — 장 마감 시각을 바꾸면 결과도 바뀐다 — 지연일 16:30이면 같은 날 16:00은 장 마감 전
  - L52: `assertThat(AfterCloseCalculator.afterClose(EVENT, EVENT.atTime(16, 0), EVENT, lateClose)).isFalse();`
  - L53: `assertThat(AfterCloseCalculator.afterClose(EVENT, EVENT.atTime(16, 30), EVENT, lateClose)).isTrue();`
- L58 `noDateNoTime` — 날짜 · 시각이 모두 없으면 호출 버그 — 예외
  - L59: `assertThatThrownBy(() -> AfterCloseCalculator.afterClose(null, null, EVENT, CLOSE))`

### AnalysisPriorityTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/AnalysisPriorityTest.java`
- 분류: 단위 테스트
- L39 `absoluteChange` — 상승 · 하락을 절댓값으로 비교해 큰 순
  - L40: `assertThat(sorted(analysis(1, "5.5", T), analysis(2, "-9.1", T.plusMinutes(1)), analysis(3, "7.0", T.plusMinutes(2))))`
- L46 `tieBreakers` — |변동률|이 같으면 created_at 오래된 순, 그것도 같으면 id 순 — 부호 · 자릿수(6.0 = 6.0000)는 보지 않는다
  - L47: `assertThat(sorted(analysis(4, "-6.0", T.plusMinutes(5)), analysis(5, "6.0000", T.plusMinutes(4)),`
- L54 `nullChangeRate` — 변동률은 NOT NULL 컬럼 — null이면 계약 위반 예외(정렬 결과를 지어내지 않는다)
  - L57: `assertThatThrownBy(() -> sorted(broken, analysis(2, "6.0", T))).isInstanceOf(IllegalStateException.class);`

### BackfillCollectSelectorTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/BackfillCollectSelectorTest.java`
- 분류: 단위 테스트
- L28 `excludesToday` — 오늘 날짜 분석은 제외 — 16:00 배치가 실시간 분석과 함께 처리한다
  - L32: `assertThat(ids).containsExactly(2L);`
- L37 `excludesFuture` — 오늘 이후 날짜(시계 어긋남 등)도 제외
  - L38: `assertThat(BackfillCollectSelector.select(List.of(pending(1, TODAY.plusDays(1), "9.0")), TODAY, 50)).isEmpty();`
- L44 `excludesNonPending` — PENDING이 아닌 분석은 제외 — 이미 수집 · 판정됨
  - L47: `assertThat(BackfillCollectSelector.select(List.of(done), TODAY, 50)).isEmpty();`
- L52 `ordersByAbsoluteChange` — 상승 · 하락이 섞여도 |변동률| 큰 순
  - L59: `assertThat(ids).containsExactly(2L, 3L, 4L, 1L);`
- L64 `tieBreak` — |변동률|이 같으면 날짜 최신 → id 오름차순 (결정적)
  - L70: `assertThat(ids).containsExactly(3L, 5L, 7L);`
- L75 `limit` — 상한 경계 — 정확히 N건이면 전부, N+1건이면 |변동률|이 가장 작은 1건이 빠진다
  - L79: `assertThat(BackfillCollectSelector.select(three, TODAY, 3)).containsExactly(3L, 2L, 1L);`
  - L81: `assertThat(BackfillCollectSelector.select(three, TODAY, 3)).containsExactly(3L, 2L, 1L);`
- L86 `deduplicates` — 같은 분석이 두 번 들어와도 1번만 (여러 종목 · 계좌가 같은 분석을 가리킬 수 있다)
  - L89: `assertThat(BackfillCollectSelector.select(List.of(c, c), TODAY, 50)).containsExactly(1L);`
- L94 `guards` — 빈 목록 · null은 빈 결과, 상한 1 미만 · 오늘 null은 호출부 버그 — 예외
  - L95: `assertThat(BackfillCollectSelector.select(List.of(), TODAY, 50)).isEmpty();`
  - L96: `assertThat(BackfillCollectSelector.select(null, TODAY, 50)).isEmpty();`
  - L97: `assertThatThrownBy(() -> BackfillCollectSelector.select(List.of(), TODAY, 0)).isInstanceOf(IllegalArgumentException.class);`
  - L98: `assertThatThrownBy(() -> BackfillCollectSelector.select(List.of(), null, 50)).isInstanceOf(IllegalArgumentException.class);`

### DirectionTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/DirectionTest.java`
- 분류: 단위 테스트
- L16 `positive_up` — 양수 변동률은 UP
  - L17: `assertThat(Direction.of(new BigDecimal("5.0001"))).isEqualTo(Direction.UP);`
  - L18: `assertThat(Direction.of(new BigDecimal("0.0001"))).isEqualTo(Direction.UP);`
- L23 `negative_down` — 음수 변동률은 DOWN
  - L24: `assertThat(Direction.of(new BigDecimal("-7.25"))).isEqualTo(Direction.DOWN);`
  - L25: `assertThat(Direction.of(new BigDecimal("-0.0001"))).isEqualTo(Direction.DOWN);`
- L30 `zero_rejected` — 0은 방향이 없어 거부한다 (0.0000 포함 — 임계치 최소 2%라 이벤트가 될 수 없음)
  - L31: `assertThatThrownBy(() -> Direction.of(BigDecimal.ZERO)).isInstanceOf(IllegalArgumentException.class);`
  - L32: `assertThatThrownBy(() -> Direction.of(new BigDecimal("0.0000"))).isInstanceOf(IllegalArgumentException.class);`
- L37 `null_rejected` — null은 거부한다 (0으로 보지 않음)
  - L38: `assertThatThrownBy(() -> Direction.of(null)).isInstanceOf(IllegalArgumentException.class);`

### EvidenceStatusCalculatorTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/EvidenceStatusCalculatorTest.java`
- 분류: 단위 테스트
- L37 `table` — 근거 0건 — 시장 동반 판정 표 ①~⑥
  - L40: `assertThat(result.excessRate()).isEqualTo(new BigDecimal(expectedExcess));`
  - L41: `assertThat(result.status()).isEqualTo(expected);`
- L53 `boundaries` — 경계 — 기준 · 지수 변동과 같으면 포함, 기준을 조금이라도 넘으면 제외
  - L54: `assertThat(judge(change, market, NO_EVIDENCE, DEFAULT_MAX).status()).isEqualTo(expected);`
- L59 `zeroMarketAndZeroChange` — 지수 0.0000 · 종목 0 — excess 0은 기준 · 지수 변동(0) 이하라 MARKET_MOVE
  - L63: `assertThat(result.excessRate()).isEqualTo(new BigDecimal("0.0000"));`
  - L64: `assertThat(result.status()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L69 `missingMarketWithoutEvidence` — 지수 NULL + 근거 0건 → excess NULL, NOT_FOUND (시장 동반이라고 말할 근거 없음)
  - L72: `assertThat(result.excessRate()).isNull();`
  - L73: `assertThat(result.status()).isEqualTo(EvidenceStatus.NOT_FOUND);`
- L78 `missingMarketWithEvidence` — 지수 NULL + 근거 1건 → excess NULL, RELATED_FOUND
  - L81: `assertThat(result.excessRate()).isNull();`
  - L82: `assertThat(result.status()).isEqualTo(EvidenceStatus.RELATED_FOUND);`
- L87 `evidenceWins` — 근거 1건이면 시장 기준과 무관하게 RELATED_FOUND — excess는 계산해서 남긴다
  - L90: `assertThat(result.excessRate()).isEqualTo(new BigDecimal("8.0000"));`
  - L91: `assertThat(result.status()).isEqualTo(EvidenceStatus.RELATED_FOUND);`
- L96 `newsOnly` — 뉴스만 1건이어도 RELATED_FOUND
  - L97: `assertThat(judge("9.0", "1.0", Map.of(SourceType.NEWS, 1L), DEFAULT_MAX).status())`
- L103 `macroIsNotRelatedEvidence` — 거시지표(MACRO)만 있으면 근거 0건으로 판정 — 시장 기준을 그대로 탄다
  - L106: `assertThat(judge("9.0", "1.0", macroOnly, DEFAULT_MAX).status()).isEqualTo(EvidenceStatus.NOT_FOUND);`
  - L107: `assertThat(judge("-5.5", "-4.0", macroOnly, DEFAULT_MAX).status()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L112 `zeroOrNullCounts` — 건수 0 · null 값은 근거로 세지 않는다, null 맵은 0건
  - L117: `assertThat(judge("9.0", "1.0", counts, DEFAULT_MAX).status()).isEqualTo(EvidenceStatus.NOT_FOUND);`
  - L118: `assertThat(judge("9.0", "1.0", null, DEFAULT_MAX).status()).isEqualTo(EvidenceStatus.NOT_FOUND);`
- L123 `rounding` — 반올림 — excess는 scale 4, HALF_UP (입력 scale이 4보다 커도)
  - L124: `assertThat(judge("5.12345", "3.0", NO_EVIDENCE, DEFAULT_MAX).excessRate()).isEqualTo(new BigDecimal("2.1235"));`
  - L125: `assertThat(judge("-5.12345", "-3.0", NO_EVIDENCE, DEFAULT_MAX).excessRate()).isEqualTo(new BigDecimal("-2.1235"));`
- L130 `thresholdIsConfigurable` — 기준값은 인자(설정값)를 쓴다 — 3.0이면 excess 2.5가 MARKET_MOVE
  - L131: `assertThat(judge("5.5", "3.0", NO_EVIDENCE, new BigDecimal("2.0")).status()).isEqualTo(EvidenceStatus.NOT_FOUND);`
  - L132: `assertThat(judge("5.5", "3.0", NO_EVIDENCE, new BigDecimal("3.0")).status()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L137 `hasSummaryInput` — 요약 입력(Q-3) — 공시가 1건 이상일 때만 LLM 입력 근거가 있다 (뉴스는 A안상 입력 금지, 거시지표는 보조 입력일 뿐 근거가 아니다)
  - L138: `assertThat(EvidenceStatusCalculator.hasSummaryInput(Map.of(SourceType.NEWS, 2L))).isFalse();`
  - L139: `assertThat(EvidenceStatusCalculator.hasSummaryInput(Map.of(SourceType.DISCLOSURE, 1L))).isTrue();`
  - L140: `assertThat(EvidenceStatusCalculator.hasSummaryInput(Map.of(SourceType.DISCLOSURE, 1L, SourceType.NEWS, 3L))).isTrue();`
  - L141: `assertThat(EvidenceStatusCalculator.hasSummaryInput(Map.of())).isFalse();`
- L148 `hasSummaryInput_zeroOrNull` — 요약 입력 — 공시 건수 0 · null · 음수는 없는 것으로 본다
  - L151: `assertThat(EvidenceStatusCalculator.hasSummaryInput(counts)).isFalse();`
  - L153: `assertThat(EvidenceStatusCalculator.hasSummaryInput(counts)).isFalse();`
  - L155: `assertThat(EvidenceStatusCalculator.hasSummaryInput(counts)).isFalse();`
- L160 `requiredArguments` — 종목 변동률 · 기준값이 없으면 호출부 버그 — 예외
  - L161: `assertThatThrownBy(() -> EvidenceStatusCalculator.judge(null, BigDecimal.ONE, NO_EVIDENCE, DEFAULT_MAX))`
  - L163: `assertThatThrownBy(() -> EvidenceStatusCalculator.judge(BigDecimal.ONE, BigDecimal.ONE, NO_EVIDENCE, null))`

### SourceTypeTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/SourceTypeTest.java`
- 분류: 단위 테스트
- L12 `llmInputAllowed` — LLM 입력은 공시 · 거시지표만 가능, 뉴스는 불가 — 네이버 검색 결과는 AI 입력 금지 (B0 A안)
  - L13: `assertThat(SourceType.DISCLOSURE.isLlmInputAllowed()).isTrue();`
  - L14: `assertThat(SourceType.MACRO.isLlmInputAllowed()).isTrue();`
  - L15: `assertThat(SourceType.NEWS.isLlmInputAllowed()).isFalse();`
- L20 `values` — 값은 05 §5.2 그대로 3개
  - L21: `assertThat(SourceType.values()).containsExactly(SourceType.DISCLOSURE, SourceType.NEWS, SourceType.MACRO);`

### StockEventAnalysisTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/StockEventAnalysisTest.java`
- 분류: 단위 테스트
- L18 `zero_noEvidence` — 근거 0건이면 NO_EVIDENCE, 건수 0
  - L23: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L24: `assertThat(analysis.getEvidenceCount()).isZero();`
- L29 `some_collecting` — 근거 1건 이상이면 COLLECTING, 건수 기록 — 요약 전이라 요약 · 근거 상태는 NULL 그대로
  - L34: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L35: `assertThat(analysis.getEvidenceCount()).isEqualTo(3);`
  - L36: `assertThat(analysis.getAiSummary()).isNull();`
  - L37: `assertThat(analysis.getEvidenceStatus()).isNull();`
- L43 `guards` — PENDING이 아니면 다시 바꾸지 않는다 · 음수 건수는 거부
  - L47: `assertThatThrownBy(() -> analysis.completeCollection(0)).isInstanceOf(IllegalStateException.class);`
  - L48: `assertThatThrownBy(() -> pending().completeCollection(-1)).isInstanceOf(IllegalArgumentException.class);`
  - L49: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L54 `applyEvidenceStatus_afterCollection` — 판정 반영 — 수집이 끝난 분석(NO_EVIDENCE · COLLECTING)에 지수 변동률 · 초과 변동 · 근거 상태를 저장, 상태 · 건수는 그대로
  - L60: `assertThat(noEvidence.getMarketChangeRate()).isEqualTo(new BigDecimal("-4.0000"));`
  - L61: `assertThat(noEvidence.getExcessRate()).isEqualTo(new BigDecimal("-2.1000"));`
  - L62: `assertThat(noEvidence.getEvidenceStatus()).isEqualTo(EvidenceStatus.NOT_FOUND);`
  - L63: `assertThat(noEvidence.getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
- L79 `applyEvidenceStatus_guards` — 판정 반영 — 수집 전(PENDING)이거나 결과가 없으면 거부
  - L83: `assertThatThrownBy(() -> analysis.applyEvidenceStatus(null, result)).isInstanceOf(IllegalStateException.class);`
  - L84: `assertThat(analysis.getEvidenceStatus()).isNull();`
  - L87: `assertThatThrownBy(() -> analysis.applyEvidenceStatus(null, null)).isInstanceOf(IllegalArgumentException.class);`
  - L88: `assertThatThrownBy(() -> analysis.applyEvidenceStatus(null, new EvidenceStatusCalculator.Result(null, null)))`
- L94 `assignMarketIndex` — 시장 구분 — 비어 있을 때만 넣고, 이미 있으면 덮어쓰지 않는다 (null은 무시)
  - L98: `assertThat(analysis.getMarketIndexCode()).isNull();`
  - L101: `assertThat(analysis.getMarketIndexCode()).isEqualTo("KOSDAQ");`
  - L104: `assertThat(analysis.getMarketIndexCode()).isEqualTo("KOSDAQ");`
- L109 `skipSummary_fromCollecting` — 요약 생략(Q-3) — COLLECTING에서만 SUMMARY_SKIPPED, 근거 건수 · 근거 상태는 그대로
  - L116: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L117: `assertThat(analysis.getEvidenceCount()).isEqualTo(2);`
  - L118: `assertThat(analysis.getEvidenceStatus()).isEqualTo(EvidenceStatus.RELATED_FOUND);`
  - L119: `assertThat(analysis.getAiSummary()).isNull();`
- L138 `fail_fromCollecting` — 요약 실패(Q-7) — COLLECTING에서만 FAILED, 토큰 기록(없으면 NULL) · 요약 · 분석 시각은 NULL 그대로
  - L144: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L145: `assertThat(analysis.getLlmPromptTokens()).isEqualTo(120);`
  - L146: `assertThat(analysis.getLlmCompletionTokens()).isEqualTo(45);`
  - L147: `assertThat(analysis.getAiSummary()).isNull();`
- L174 `fail_negativeTokens` — 요약 실패 — 음수 토큰은 거부, 상태는 그대로
  - L178: `assertThatThrownBy(() -> analysis.fail(-1, 0)).isInstanceOf(IllegalArgumentException.class);`
  - L179: `assertThatThrownBy(() -> analysis.fail(0, -1)).isInstanceOf(IllegalArgumentException.class);`
  - L180: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L189 `summaryAttempts_defaultZero` — 새 분석의 요약 시도 횟수는 0
  - L190: `assertThat(pending().getSummaryAttempts()).isZero();`
- L195 `completeSummary_fromCollecting` — 요약 완료 — COLLECTING → ANALYZED, 요약 · 토큰 · 분석 시각 저장, 시도 횟수 +1
  - L200: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L201: `assertThat(analysis.getAiSummary()).isEqualTo("테스트 전용 요약 — 같은 시점에 공시가 있었습니다.");`
  - L202: `assertThat(analysis.getLlmPromptTokens()).isEqualTo(120);`
  - L203: `assertThat(analysis.getLlmCompletionTokens()).isEqualTo(45);`
- L210 `completeSummary_fromFailed` — 요약 완료 — FAILED(재시도) → ANALYZED, 시도 횟수는 이어서 +1
  - L216: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L217: `assertThat(analysis.getSummaryAttempts()).isEqualTo(2);`
  - L218: `assertThat(analysis.getLlmPromptTokens()).isNull();`
- L251 `fail_countsAttempts` — 요약 실패 — COLLECTING에서 1회, FAILED에서 다시 실패하면 2회
  - L255: `assertThat(analysis.getSummaryAttempts()).isEqualTo(1);`
  - L258: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L259: `assertThat(analysis.getSummaryAttempts()).isEqualTo(2);`
  - L260: `assertThat(analysis.getLlmPromptTokens()).isEqualTo(20);`
- L265 `attemptsSequence_noLimitInEntity` — 연속 시나리오 — fail(1) → fail(2) → 요약 완료(3). 엔티티는 상한을 검사하지 않는다(상한은 호출하는 쪽)
  - L270: `assertThat(analysis.getSummaryAttempts()).isEqualTo(3);`
  - L276: `assertThat(manyFailures.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L277: `assertThat(manyFailures.getSummaryAttempts()).isEqualTo(5);`
- L282 `expireCollection_fromPending` — 수집 만료 — PENDING → FAILED, 요약을 시도하지 않았으므로 시도 횟수 0
  - L287: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L288: `assertThat(analysis.getSummaryAttempts()).isZero();`
  - L289: `assertThat(analysis.getAiSummary()).isNull();`
  - L290: `assertThat(analysis.getAnalyzedAt()).isNull();`
- L308 `isSummaryRetryable` — 재시도 판정(결정 1) — FAILED이면서 1 ≤ 시도 횟수 < 상한일 때만. 0회(수집 만료) · 상한(요약 포기)은 제외
  - L315: `assertThat(expired.isSummaryRetryable(3)).isFalse();`
  - L316: `assertThat(once.isSummaryRetryable(3)).isTrue();`
  - L317: `assertThat(twice.isSummaryRetryable(3)).isTrue();`
  - L318: `assertThat(thrice.isSummaryRetryable(3)).isFalse();`
- L326 `isSummaryRetryable_onlyFailed` — 재시도 판정 — FAILED가 아니면 시도 횟수와 무관하게 false
  - L330: `assertThat(analyzed.getSummaryAttempts()).isEqualTo(1);`
  - L331: `assertThat(analyzed.isSummaryRetryable(3)).isFalse();`
  - L332: `assertThat(collecting().isSummaryRetryable(3)).isFalse();`
  - L333: `assertThat(pending().isSummaryRetryable(3)).isFalse();`

### UserMarketEventTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/domain/UserMarketEventTest.java`
- 분류: 단위 테스트
- L20 `analyzed_true` — 분석이 ANALYZED면 처음부터 summary_provided = true
  - L21: `assertThat(create(AnalysisStatus.ANALYZED).isSummaryProvided()).isTrue();`
- L27 `notAnalyzed_false` — ANALYZED가 아니면 false
  - L28: `assertThat(create(status).isSummaryProvided()).isFalse();`

### EventSourceRepositoryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/EventSourceRepositoryIntegrationTest.java`
- 분류: 통합 테스트
- L36 `duplicateExternalId_ignored` — 같은 (analysis_id, external_id) 근거를 두 번 넣으면 1건 — 예외 없이 무시된다
  - L42: `assertThat(repository.countByAnalysisId(analysisId)).isEqualTo(1);`
- L47 `sameExternalIdOtherAnalysis_allowed` — 분석이 다르면 같은 external_id도 따로 저장된다
  - L54: `assertThat(repository.countByAnalysisId(first)).isEqualTo(1);`
  - L55: `assertThat(repository.countByAnalysisId(second)).isEqualTo(1);`
- L60 `publishedAtNull` — published_at NULL(시각 미제공 공시)로 저장 · 조회된다 — 날짜를 추측해 채우지 않는다 (#8)
  - L66: `assertThat(found.getPublishedAt()).isNull();`
  - L67: `assertThat(found.getSourceType()).isEqualTo(SourceType.DISCLOSURE);`
  - L68: `assertThat(found.getExternalId()).isEqualTo("20261105000456");`
  - L69: `assertThat(found.getSnippet()).isNull();`
- L78 `listOrder_publishedAtAscNullsLast` — 분석별 목록은 published_at 오름차순, NULL은 뒤, 같으면 id 순 — 다른 분석 근거는 섞이지 않는다
  - L90: `assertThat(order).containsExactly("early", "late", "null-1", "null-2");`
- L95 `columnLengthBoundaries` — 길이 경계값(title 500 · source_name 100 · url 1000 · external_id 200, 한글 포함)이 그대로 저장된다
  - L106: `assertThat(found.getTitle()).isEqualTo(title);`
  - L107: `assertThat(found.getSourceName()).isEqualTo(sourceName);`
  - L108: `assertThat(found.getUrl()).isEqualTo(url).hasSize(1000);`
  - L109: `assertThat(found.getExternalId()).isEqualTo(externalId);`
- L116 `columnsMatchErd` — 컬럼 타입 · 길이 · NULL 허용이 05 §5.2와 같다
  - L127: `assertThat(jdbc.queryForObject("""`
- L144 `indexes` — UNIQUE (analysis_id, external_id) · 인덱스 (analysis_id, published_at)가 이름 그대로 있다 (05 §10)
  - L145: `assertThat(indexColumns("uk_event_sources_analysis_external")).containsExactly("analysis_id", "external_id");`
  - L146: `assertThat(indexColumns("idx_event_sources_analysis_published")).containsExactly("analysis_id", "published_at");`

### EvidenceSanitizerTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/evidence/EvidenceSanitizerTest.java`
- 분류: 단위 테스트
- L20 `valid_passesUnchanged` — 정상 값은 그대로 통과한다
  - L25: `assertThat(result.accepted()).containsExactly(evidence);`
  - L26: `assertThat(result.excluded()).isZero();`
- L31 `longTitleAndSourceName_truncated` — title 500자 · source_name 100자를 넘으면 그 길이로 자른다 (경계값은 그대로)
  - L37: `assertThat(result.accepted()).hasSize(2);`
  - L38: `assertThat(result.accepted().get(0)).isEqualTo(atLimit);`
  - L39: `assertThat(result.accepted().get(1).title()).isEqualTo("가".repeat(500));`
  - L40: `assertThat(result.accepted().get(1).sourceName()).isEqualTo("나".repeat(100));`
- L47 `truncate_keepsSurrogatePairs` — 자를 때 이모지(서로게이트 쌍)를 반으로 쪼개지 않는다 — 길이는 문자(코드 포인트) 기준
  - L53: `assertThat(result.title()).isEqualTo("가".repeat(499) + "😀");`
  - L54: `assertThat(result.title().codePointCount(0, result.title().length())).isEqualTo(500);`
- L59 `invalidUrlOrExternalId_excluded` — url · external_id가 비었거나 길이(1000 · 200)를 넘으면 그 건만 제외한다 — 자르면 링크 · 중복 키가 깨진다
  - L72: `assertThat(result.accepted()).extracting(CollectedEvidence::title).containsExactly("정상", "경계 id");`
  - L73: `assertThat(result.excluded()).isEqualTo(5);`
- L78 `missingRequired_excluded` — NOT NULL 컬럼(source_type · title · source_name)이 비면 그 건만 제외한다 — 값을 지어내 채우지 않는다
  - L87: `assertThat(result.accepted()).extracting(CollectedEvidence::externalId).containsExactly("4");`
  - L88: `assertThat(result.excluded()).isEqualTo(3);`
- L93 `snippet` — snippet(TEXT)은 한도를 넘으면 자르고, NULL은 NULL 그대로 둔다
  - L100: `assertThat(result.accepted().get(0).snippet()).hasSize(EvidenceSanitizer.SNIPPET_MAX);`
  - L101: `assertThat(result.accepted().get(1).snippet()).isNull();`
- L106 `emptyAndNullElement` — 빈 목록 · null 원소는 오류 없이 처리한다 (null 원소는 제외 1건)
  - L107: `assertThat(EvidenceSanitizer.sanitize(TICKER, List.of()).accepted()).isEmpty();`
  - L112: `assertThat(result.accepted()).isEmpty();`
  - L113: `assertThat(result.excluded()).isEqualTo(1);`

### EvidenceCollectorsIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/EvidenceCollectorsIntegrationTest.java`
- 분류: 통합 테스트
- L87 `etf_noCalls` — 1. ETF → 공시 · 뉴스 수집기 모두 부르지 않는다, NO_EVIDENCE
  - L94: `assertThat(result.runs()).isEmpty();`
  - L95: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
- L100 `both_collecting` — 2. 공시 + 뉴스 → COLLECTING, 두 유형 행 저장 · 뉴스는 종목코드 · 기간 시작일로 검색 · 원문 그대로 · 제목에 종목명 없는 기사도 저장(B0 N4)
  - L110: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L111: `assertThat(result.status()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L112: `assertThat(result.runs()).extracting(EvidenceCollectResult.CollectorRun::sourceType)`
  - L115: `assertThat(rows).extracting(EventSource::getSourceType)`
- L128 `newsFails_disclosureSaved` — 3. 뉴스만 실패 → 공시만 저장, COLLECTING
  - L136: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L137: `assertThat(rows(analysis)).extracting(EventSource::getSourceType).containsExactly(SourceType.DISCLOSURE);`
  - L138: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L143 `dartFails_newsSaved_b1Limitation` — 4. DART만 실패(800 서버 오류 — 재시도 가능) → 뉴스만 저장하고 PENDING 유지, 다시 부르면 공시를 다시 수집한다 (Q-6 D2)
  - L153: `assertThat(result.outcome()).isEqualTo(Outcome.PENDING_RETRY);`
  - L154: `assertThat(rows(analysis)).extracting(EventSource::getSourceType).containsExactly(SourceType.NEWS);`
  - L155: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L157: `assertThat(service.collect(analysis.getId()).outcome()).isEqualTo(Outcome.PENDING_RETRY);`
- L164 `bothFail_pending` — 5. 둘 다 실패 → PENDING, 저장 0
  - L173: `assertThat(result.outcome()).isEqualTo(Outcome.ALL_FAILED);`
  - L174: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isZero();`
  - L175: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
- L180 `bothEmpty_noEvidence` — 6. 둘 다 0건 → NO_EVIDENCE (기간 밖 기사뿐인 경우 포함)
  - L188: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L189: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
- L194 `limitReached_notFailure` — 6-b. 상한에 걸려 기간까지 못 내려가도 실패가 아니다 — 받은 것 중 기간 안 기사만 저장
  - L202: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L203: `assertThat(result.runs()).allMatch(EvidenceCollectResult.CollectorRun::success);`
  - L204: `assertThat(rows(analysis)).extracting(EventSource::getExternalId).containsExactly("https://press.example.com/9");`
- L209 `rerun_noCalls` — 7. 재실행 → 두 수집기 모두 부르지 않는다 (B1 멱등)
  - L217: `assertThat(second.outcome()).isEqualTo(Outcome.SKIPPED_NOT_PENDING);`
  - L218: `verify(naverNewsApiClient, org.mockito.Mockito.times(1)).fetchSince(anyString(), any());`
  - L219: `verify(corpCodeCache, org.mockito.Mockito.times(1)).corpCodeOf(analysis.getTicker());`
- L224 `newsNotLlmInput` — 8. 저장된 NEWS 행은 LLM 입력 불가 · DISCLOSURE 행은 가능 (B0 A안)
  - L232: `assertThat(rows(analysis)).allSatisfy(row -> assertThat(row.getSourceType().isLlmInputAllowed())`
  - L234: `assertThat(rows(analysis)).extracting(EventSource::getSourceType).contains(SourceType.NEWS, SourceType.DISCLOSURE);`
- L239 `unknownCorp_newsOnly` — 고유번호가 없는 종목 → 공시 0건(목록 미호출), 뉴스는 그대로 수집
  - L247: `verify(dartApiClient, never()).list(anyString(), any(), any(), anyString());`
  - L248: `assertThat(rows(analysis)).extracting(EventSource::getSourceType).containsExactly(SourceType.NEWS);`

### EvidenceCollectServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/EvidenceCollectServiceIntegrationTest.java`
- 분류: 통합 테스트
- L120 `etf_skipsDisclosureAndNews` — 1. ETF면 공시 · 뉴스 수집기를 부르지 않는다 — 거시지표 수집기만 실행 (FR-CA-01 · 02), 공시가 없어 요약 생략 (Q-3)
  - L127: `assertThat(disclosure.calls.get()).isZero();`
  - L128: `assertThat(news.calls.get()).isZero();`
  - L129: `assertThat(macro.calls.get()).isEqualTo(1);`
  - L130: `assertThat(macro.lastTarget.etf()).isTrue();`
- L138 `notEtf_collectsAll` — 1-b. 보유 종목에 ETF 표시가 없으면(STOCK · NULL · 보유 없음) ETF로 보지 않고 모두 수집한다
  - L144: `assertThat(disclosure.calls.get()).isEqualTo(1);`
  - L145: `assertThat(news.calls.get()).isEqualTo(1);`
  - L146: `assertThat(macro.calls.get()).isEqualTo(1);`
  - L147: `assertThat(disclosure.lastTarget).isEqualTo(new EvidenceTarget(analysis.getTicker(), "테스트 종목", DATE, false));`
- L152 `oneCollectorFails_othersSaved` — 2. 공시 수집기가 (다시 하면 될 수 있는 오류로) 실패하면 다른 근거는 저장하고 PENDING 유지 — 재시도 대상 (Q-6 D2)
  - L161: `assertThat(result.outcome()).isEqualTo(Outcome.PENDING_RETRY);`
  - L162: `assertThat(result.runs()).filteredOn(r -> r.sourceType() == SourceType.DISCLOSURE)`
  - L164: `assertThat(r.success()).isFalse();`
  - L165: `assertThat(r.retryable()).isTrue();`
- L176 `disclosureRetry_thenSucceeds` — 2-b. D2 재시도: 다음 실행에서 공시가 성공하면 COLLECTING, 뉴스 행은 중복 없이 1건 · evidence_count = 실제 행 수
  - L187: `assertThat(retried.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L188: `assertThat(retried.status()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L189: `assertThat(externalIds(analysis)).containsExactlyInAnyOrder("n-1", "d-1");`
  - L190: `assertThat(reload(analysis).getEvidenceCount()).isEqualTo(2)`
- L196 `disclosureRetry_thenZero` — 2-c. D2 재시도: 다음 실행에서 공시 0건 성공이면 뉴스만이라 SUMMARY_SKIPPED (Q-3)
  - L207: `assertThat(retried.status()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L208: `assertThat(reload(analysis).getEvidenceCount()).isEqualTo(1);`
- L213 `nonRetryableDisclosureFailure_completes` — 2-d. 다시 해도 같은 공시 실패(키 오류 등)는 D2를 타지 않는다 — 지금처럼 완료 처리, 뉴스만이면 SUMMARY_SKIPPED
  - L222: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L223: `assertThat(result.status()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L224: `assertThat(reload(analysis).getEvidenceCount()).isEqualTo(1);`
- L229 `allCollectorsFail_staysPending` — 3. 실행한 수집기가 모두 실패하면 저장 0 · PENDING 유지 · evidence_count 그대로 — 다음 실행 때 재시도
  - L240: `assertThat(result.outcome()).isEqualTo(Outcome.ALL_FAILED);`
  - L241: `assertThat(result.status()).isEqualTo(AnalysisStatus.PENDING);`
  - L242: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isZero();`
  - L244: `assertThat(reloaded.getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
- L258 `duplicateExternalId_savedOnce` — 4. 같은 externalId 근거가 두 수집기 · 한 수집기 안에서 두 번 와도 1건
  - L265: `assertThat(externalIds(analysis)).containsExactlyInAnyOrder("same", "other");`
  - L266: `assertThat(result.savedCount()).isEqualTo(2);`
  - L267: `assertThat(reload(analysis).getEvidenceCount()).isEqualTo(2);`
- L272 `rerun_idempotent` — 5. 수집이 끝난 분석을 다시 부르면 수집기를 부르지 않고 아무것도 바꾸지 않는다 (멱등)
  - L280: `assertThat(second.outcome()).isEqualTo(Outcome.SKIPPED_NOT_PENDING);`
  - L281: `assertThat(second.status()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED); // 뉴스만 → 요약 생략(Q-3), 재실행해도 그대로`
  - L282: `assertThat(news.calls.get()).isEqualTo(1);`
  - L283: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isEqualTo(1);`
- L290 `lockHeld_skipped` — 6. 락이 이미 잡혀 있으면 수집기를 부르지 않고 건너뛰며, 남의 락은 그대로 둔다
  - L296: `assertThat(result.outcome()).isEqualTo(Outcome.SKIPPED_LOCKED);`
  - L297: `assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();`
  - L298: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L299: `assertThat(lockValue(analysis)).isEqualTo("other-owner");`
- L304 `status_byEvidenceCount` — 7. 근거 0건 → NO_EVIDENCE · 1건 이상 → COLLECTING, evidence_count = 실제 행 수
  - L307: `assertThat(emptyResult.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L308: `assertThat(emptyResult.status()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L309: `assertThat(reload(empty).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L310: `assertThat(reload(empty).getEvidenceCount()).isZero();`
- L323 `invalidEvidence_excludedOnly` — 8. 길이 초과 · url 빈 값 근거는 그 건만 제외하고 나머지는 저장한다
  - L333: `assertThat(externalIds(analysis)).containsExactlyInAnyOrder("ok", "long-title");`
  - L334: `assertThat(result.excludedCount()).isEqualTo(2);`
  - L335: `assertThat(reload(analysis).getEvidenceCount()).isEqualTo(2);`
- L340 `saveFailure_rollsBack` — 9. 저장 단계에서 예외가 나면 롤백 — 근거 0행 · PENDING 유지 · 락 해제
  - L347: `assertThat(result.outcome()).isEqualTo(Outcome.SAVE_FAILED);`
  - L348: `assertThat(result.status()).isEqualTo(AnalysisStatus.PENDING);`
  - L350: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isZero();`
  - L351: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
- L357 `releaseOnlyOwnLock` — 10. 수집 중 락이 만료돼 다른 쪽이 새로 잡았으면, 끝날 때 그 락을 지우지 않는다 (소유자만 해제)
  - L367: `assertThat(lockValue(analysis)).isEqualTo("other-owner");`
- L372 `judge_withMarketIndex` — 11. 판정 — 종목정보 STK → KOSPI 지수로 지수 변동률 · 초과 변동을 저장하고 근거 0건이면 기준대로 MARKET_MOVE (01 §14 #12, Q-2)
  - L381: `assertThat(result.status()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L382: `assertThat(saved.getMarketIndexCode()).isEqualTo("KOSPI");`
  - L383: `assertThat(saved.getMarketChangeRate()).isEqualByComparingTo("-4.0000");`
  - L384: `assertThat(saved.getExcessRate()).isEqualByComparingTo("-1.5000");`
- L390 `judge_withoutMarketIndex` — 12. 판정 — 시장 구분이 없으면 지수를 추측하지 않는다: 지수 변동률 · 초과 변동 NULL, 근거 0건 NOT_FOUND · 1건 RELATED_FOUND
  - L395: `assertThat(savedEmpty.getMarketIndexCode()).isNull();`
  - L396: `assertThat(savedEmpty.getMarketChangeRate()).isNull();`
  - L397: `assertThat(savedEmpty.getExcessRate()).isNull();`
  - L398: `assertThat(savedEmpty.getEvidenceStatus()).isEqualTo(EvidenceStatus.NOT_FOUND);`
- L411 `judge_marketRowMissing` — 13. 판정 — 시장 구분은 있는데 그날 지수 행이 없으면 NULL · NOT_FOUND (0으로 채우지 않음)
  - L418: `assertThat(saved.getMarketIndexCode()).isEqualTo("KOSDAQ");`
  - L419: `assertThat(saved.getMarketChangeRate()).isNull();`
  - L420: `assertThat(saved.getExcessRate()).isNull();`
  - L421: `assertThat(saved.getEvidenceStatus()).isEqualTo(EvidenceStatus.NOT_FOUND);`
- L426 `judge_macroOnly` — 14. 판정 — 거시지표(MACRO)만 저장되면 근거 0건으로 판정하되 evidence_count는 저장 행 수 그대로, 공시가 없어 요약 생략 (Q-3)
  - L435: `assertThat(result.status()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L436: `assertThat(saved.getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L437: `assertThat(saved.getEvidenceCount()).isEqualTo(1);`
  - L438: `assertThat(saved.getEvidenceStatus()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L443 `newsOnly_summarySkipped` — 19. 요약 생략(Q-3) — 공시 0건 · 뉴스 2건이면 RELATED_FOUND + SUMMARY_SKIPPED, 근거 수 · 초과 변동은 그대로 저장
  - L452: `assertThat(result.status()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L453: `assertThat(saved.getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L454: `assertThat(saved.getEvidenceStatus()).isEqualTo(EvidenceStatus.RELATED_FOUND);`
  - L455: `assertThat(saved.getEvidenceCount()).isEqualTo(2);`
- L462 `disclosureAndNews_staysCollecting` — 20. 요약 대기 — 공시 1건 + 뉴스 1건이면 RELATED_FOUND + COLLECTING 유지 (LLM 단계 대상)
  - L469: `assertThat(result.status()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L470: `assertThat(reload(analysis).getEvidenceStatus()).isEqualTo(EvidenceStatus.RELATED_FOUND);`
- L475 `noEvidence_unchanged` — 21. 근거 0건은 요약 생략 규칙을 타지 않는다 — NO_EVIDENCE 그대로
  - L480: `assertThat(result.status()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L481: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L482: `assertThat(reload(analysis).getEvidenceStatus()).isEqualTo(EvidenceStatus.NOT_FOUND);`
- L487 `invalidDisclosureOnly_summarySkipped` — 22. 요약 생략 — 값이 잘못된 공시(저장 전에 제외)만 있고 뉴스 1건이면 저장된 공시가 없어 SUMMARY_SKIPPED
  - L495: `assertThat(result.excludedCount()).isEqualTo(1);`
  - L496: `assertThat(result.status()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L497: `assertThat(externalIds(analysis)).containsExactly("n-1");`
- L502 `kosdaqComparedWithKosdaq` — 15. 시장 구분 — 코스닥(KSQ) 종목은 KOSDAQ 지수와 비교한다 (같은 날 KOSPI 값을 쓰지 않는다)
  - L511: `assertThat(saved.getMarketIndexCode()).isEqualTo("KOSDAQ");`
  - L512: `assertThat(saved.getMarketChangeRate()).isEqualByComparingTo("-4.0000");`
  - L513: `assertThat(saved.getExcessRate()).isEqualByComparingTo("-1.5000");`
  - L514: `assertThat(saved.getEvidenceStatus()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L519 `marketLookupFailure_collectionContinues` — 16. 시장 구분 — 종목정보 조회가 실패해도 수집은 계속: 근거는 저장, 시장 · 초과 변동 NULL
  - L531: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L532: `assertThat(result.status()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L533: `assertThat(saved.getEvidenceCount()).isEqualTo(1);`
  - L534: `assertThat(saved.getMarketIndexCode()).isNull();`
- L548 `marketAlreadySet_noLookup` — 17. 시장 구분 — 이미 값이 있는 분석은 종목정보를 부르지 않고 덮어쓰지 않는다
  - L557: `verify(kisApiClient, never()).getStockInfo(analysis.getTicker());`
  - L558: `assertThat(reload(analysis).getMarketIndexCode()).isEqualTo("KOSPI");`
  - L559: `assertThat(reload(analysis).getEvidenceStatus()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L564 `etfComparedWithListedMarket` — 18. 시장 구분 — ETF도 상장 시장(STK)의 지수로 비교한다: 공시 · 뉴스 없이 MARKET_MOVE
  - L573: `assertThat(disclosure.calls.get()).isZero();`
  - L574: `assertThat(news.calls.get()).isZero();`
  - L575: `assertThat(saved.getMarketIndexCode()).isEqualTo("KOSPI");`
  - L576: `assertThat(saved.getEvidenceStatus()).isEqualTo(EvidenceStatus.MARKET_MOVE);`
- L581 `missingAnalysis` — 없는 분석 id는 아무것도 하지 않는다
  - L584: `assertThat(result.outcome()).isEqualTo(Outcome.NOT_FOUND);`
  - L585: `assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();`

### EvidenceRetrySchedulerConditionTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/EvidenceRetrySchedulerConditionTest.java`
- 분류: 통합 테스트
- L27 `enabledWithDailyBatch` — 일일 배치를 켜면 재시도 스케줄러도 따로 설정하지 않아도 등록된다
  - L29: `.run(context -> assertThat(context).hasSingleBean(EvidenceRetryScheduler.class));`
- L34 `disabledByDefault` — 기본(일일 배치 꺼짐)이면 등록되지 않는다
  - L36: `.run(context -> assertThat(context).doesNotHaveBean(EvidenceRetryScheduler.class));`
- L41 `explicitlyDisabled` — 배치를 켜도 재시도만 끌 수 있다
  - L43: `.run(context -> assertThat(context).doesNotHaveBean(EvidenceRetryScheduler.class));`
- L48 `fakeProfileDisabled` — fake 프로필에서는 배치를 켜도 재시도가 꺼진다 (application-fake.yml 명시)
  - L50: `.run(context -> assertThat(context).doesNotHaveBean(EvidenceRetryScheduler.class));`
- L55 `schedulingPoolSize` — 스케줄러 스레드 풀 3 — 재시도가 오래 걸려도 16:00 배치 · 07:30 보정이 밀리지 않는다 (spring.task.scheduling.pool.size)
  - L60: `.run(context -> assertThat(context.getBean(ThreadPoolTaskScheduler.class).getScheduledThreadPoolExecutor()`

### EvidenceRetryServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/EvidenceRetryServiceIntegrationTest.java`
- 분류: 통합 테스트
- L137 `allFailed_thenRetrySucceeds` — 1. 수집기가 모두 실패해 PENDING인 분석 → 다음 실행에서 성공하면 기대 상태(공시 있음 → COLLECTING)
  - L146: `assertThat(first.stillPending()).isEqualTo(1);`
  - L147: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L153: `assertThat(second.targets()).isEqualTo(1);`
  - L154: `assertThat(second.completed()).isEqualTo(1);`
- L160 `disclosureRetry_thenCollecting` — 2. D2: 공시 실패 + 뉴스 성공 → PENDING(뉴스 저장) → 재시도에서 공시 성공 → COLLECTING, 행 중복 없음 · 건수 = 실제 행 수
  - L167: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L173: `assertThat(saved.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L174: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isEqualTo(2);`
  - L175: `assertThat(saved.getEvidenceCount()).isEqualTo(2);`
- L180 `disclosureRetry_thenSummarySkipped` — 3. D2: 재시도에서 공시 0건 성공이면 뉴스만이라 SUMMARY_SKIPPED
  - L191: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L192: `assertThat(reload(analysis).getEvidenceCount()).isEqualTo(1);`
- L197 `lockHeld_skipped` — 4. 락 사용 중이면 건너뛴다 — 상태 변화 없음, 수집기 호출 0회
  - L203: `assertThat(result.skippedLocked()).isEqualTo(1);`
  - L204: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L205: `assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();`
- L210 `oneException_othersProceed` — 5. 1건이 예외를 던져도 나머지는 진행한다
  - L217: `assertThat(result.failed()).isEqualTo(1);`
  - L218: `assertThat(result.completed()).isEqualTo(1);`
  - L219: `assertThat(reload(ok).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);`
  - L220: `assertThat(reload(failing).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
- L225 `outsideWindow_expired` — 6. 창(24시간)이 지난 PENDING은 다시 수집하지 않고 FAILED로 종결한다 — 외부 호출 0회, 시도 횟수 0 (작업 2)
  - L230: `assertThat(result.targets()).isZero();`
  - L231: `assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();`
  - L233: `assertThat(reloaded.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L234: `assertThat(reloaded.getSummaryAttempts()).isZero();`
- L239 `expiryBoundary` — 6-b. 경계 — 정확히 24시간 전 PENDING은 재시도 대상(>=), 1초 더 지난 PENDING만 만료(<). 만료 행의 updated_at은 지금 시각
  - L246: `assertThat(result.targets()).isEqualTo(1);`
  - L247: `assertThat(reload(atBoundary).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
  - L248: `assertThat(reload(justOutside).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L249: `assertThat(jdbc.queryForObject("SELECT updated_at FROM stock_event_analyses WHERE id = ?", java.sql.Timestamp.class,`
- L270 `expiredCount` — 6-d. 결과 · 로그에 만료 건수 — 실행 전 창 밖 PENDING 수와 같다(다른 테스트가 남긴 행 포함)
  - L278: `assertThat(before).isGreaterThanOrEqualTo(2);`
  - L279: `assertThat(result.expired()).isEqualTo(before);`
  - L280: `assertThat(retryService.run().expired()).isZero();`
- L285 `backfillOnly_expired` — 6-e. 소급 이벤트만 붙은 PENDING도 같은 규칙으로 만료된다 (결정 6)
  - L292: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L293: `assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();`
- L298 `backfillOnly_sameRule` — 7. 소급 이벤트만 붙은 과거 날짜 분석도 재시도에서 같은 규칙 — 공시가 있어도 SUMMARY_SKIPPED (Q-4)
  - L306: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);`
- L311 `metric` — 8. 실행 시간은 batch.step.duration{step=analyze-retry}로 남긴다 (05 §12 이름 재사용)
  - L316: `assertThat(meterRegistry.find("batch.step.duration").tag("step", "analyze-retry").timer()).isNotNull();`
- L347 `contextBean_summarySkippedNoKey` — 9. 컨텍스트 빈(키 없음) — 수집으로 COLLECTING이 된 분석에 요약 단계는 SKIPPED_NO_KEY만 내고 상태 · 한도가 그대로다
  - L354: `assertThat(result.completed()).isEqualTo(1);`
  - L355: `assertThat(result.summaryTargets()).isGreaterThanOrEqualTo(1);`
  - L356: `assertThat(result.summaryOutcomes().keySet()).containsOnly(CauseSummaryResult.Outcome.SKIPPED_NO_KEY);`
  - L357: `assertThat(result.summaryStopped()).isFalse();`
- L364 `collectThenSummarizeInSameRun` — 10. 한 번 실행으로 PENDING 수집 → 같은 실행의 요약 단계에서 ANALYZED, 연결 이벤트 summary_provided = true
  - L371: `assertThat(result.completed()).isEqualTo(1);`
  - L372: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);`
  - L373: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L374: `assertThat(reload(analysis).getSummaryAttempts()).isEqualTo(1);`
- L382 `summaryOrderLimitAndExpiry` — 10-b. 요약 단계 — 상한 N은 수집과 따로 세고 |변동률| 큰 순으로 고른다, since 이전 COLLECTING은 요약 대기 만료(SUMMARY_SKIPPED)
  - L390: `assertThat(result.summaryExpired()).isGreaterThanOrEqualTo(1);`
  - L391: `assertThat(result.summaryTargets()).isEqualTo(2);`
  - L392: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(2);`
  - L393: `assertThat(reload(large).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
- L403 `summaryExceptionContinues` — 10-c. 요약 1건이 예외를 던져도 다음 건은 처리된다 — 예외 건수로 센다
  - L411: `assertThat(result.summaryExceptions()).isEqualTo(1);`
  - L412: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);`
  - L413: `assertThat(reload(fine).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L414: `assertThat(reload(broken).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L420 `nonRetryableStopsSummary` — 10-d. 재시도하지 않는 오류(401) — 첫 건만 FAILED(시도 +1), 남은 대상은 호출되지 않고 상태 · 시도 그대로, ERROR 로그에 오류 유형만
  - L428: `assertThat(result.summaryStopped()).isTrue();`
  - L429: `assertThat(result.summaryOutcomes()).containsOnlyKeys(CauseSummaryResult.Outcome.FAILED);`
  - L430: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.FAILED)).isEqualTo(1);`
  - L431: `assertThat(reload(first).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
- L442 `resultCounts` — 10-e. 결과 — 단계별 건수: 수집 1(공시 없음 → NO_EVIDENCE라 요약 대상 아님) · 요약 대상 1 · 결과별
  - L448: `assertThat(result.targets()).isEqualTo(1);`
  - L449: `assertThat(result.completed()).isEqualTo(1);`
  - L450: `assertThat(result.summaryTargets()).isEqualTo(1);`
  - L451: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);`
- L462 `bat1_finalizesThatDayOnly` — 11. BAT-1: 그날 PENDING → 같은 실행에서 수집 · 요약까지 ANALYZED(summary_provided = true), 이전 날짜 PENDING은 건드리지 않는다
  - L469: `assertThat(result.targets()).isEqualTo(1);`
  - L470: `assertThat(result.completed()).isEqualTo(1);`
  - L471: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);`
  - L472: `assertThat(reload(today).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
- L483 `bat1_priorityOrderAndLimit` — 11-b. BAT-1: 처리 순서는 AI-6 우선순위(|변동률| 큰 순), 상한 max-per-run을 넘는 건은 PENDING으로 남아 재시도 실행이 맡는다
  - L495: `assertThat(order).containsExactly(large.getTicker(), middle.getTicker());`
  - L496: `assertThat(result.targets()).isEqualTo(2);`
  - L497: `assertThat(reload(large).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L498: `assertThat(reload(middle).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
- L504 `bat1_failureIsolated` — 11-c. BAT-1: 수집 1건 예외 · 요약 1건 예외는 그 건만 — 다른 건은 끝까지 처리되고 예외 건수로 센다
  - L515: `assertThat(result.failed()).isEqualTo(1);`
  - L516: `assertThat(result.completed()).isEqualTo(2);`
  - L517: `assertThat(result.summaryExceptions()).isEqualTo(1);`
  - L518: `assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);`
- L526 `bat1_nonRetryableStopsSummary` — 11-d. BAT-1: 재시도하지 않는 요약 오류(401)면 그 건만 FAILED, 남은 요약은 호출하지 않고 COLLECTING으로 둔다
  - L535: `assertThat(result.summaryStopped()).isTrue();`
  - L536: `assertThat(result.summaryOutcomes()).containsOnlyKeys(CauseSummaryResult.Outcome.FAILED);`
  - L537: `assertThat(reload(first).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);`
  - L538: `assertThat(reload(second).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L544 `bat1_lockHeldSkipped` — 11-e. BAT-1: 락 사용 중인 분석은 건너뛴다 — 상태 그대로 · 수집기 호출 없음, 다른 건은 처리
  - L556: `assertThat(result.skippedLocked()).isEqualTo(1);`
  - L557: `assertThat(collected).containsExactly(fine.getTicker());`
  - L558: `assertThat(reload(locked).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L559: `assertThat(reload(fine).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
- L564 `bat1_contextBean` — 11-f. BAT-1: 컨텍스트 빈(키 없음) — 그날 대상이 없으면 0건, 요약은 SKIPPED_NO_KEY만 내고 COLLECTING 유지
  - L565: `assertThat(dailyAnalysisService.run(EVENT_DATE.plusDays(30)).targets()).isZero();`
  - L572: `assertThat(result.completed()).isEqualTo(1);`
  - L573: `assertThat(result.summaryOutcomes().keySet()).containsOnly(CauseSummaryResult.Outcome.SKIPPED_NO_KEY);`
  - L574: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
- L579 `retryStep5_createsNotification` — 12. 재시도 ⑤ 알림 생성(작업 14) — 같은 실행에서 요약까지 끝난 이벤트에 개별 알림 1건, 결과 · 이벤트 notify_status에 반영
  - L586: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L587: `assertThat(result.notifications()).isNotNull();`
  - L588: `assertThat(result.notifications().individual()).isGreaterThanOrEqualTo(1);`
  - L589: `assertThat(jdbc.queryForObject("SELECT notify_status FROM user_market_events WHERE id = ?", String.class, event.getId()))`
- L634 `ops_retryStopped` — 13. 운영 알림 — 재시도 실행이 재시도하지 않는 요약 오류(401)로 멈추면 1건(오류 유형만, 종목 · 사용자 없음)
  - L640: `assertThat(opsSender.sent).hasSize(1);`
  - L641: `assertThat(opsSender.sent.get(0)).startsWith("[Assetory 운영] 요약 실행 중단 — 재시도 실행 — errorType=AUTH")`
- L647 `ops_consecutiveDartFailures` — 13-b. 운영 알림 — 공시 수집기가 재시도 실행 3회 연속 실패하면 외부 API 장애 1건(2회까지는 0건), 4회째는 억제
  - L656: `assertThat(opsSender.sent).isEmpty();`
  - L660: `assertThat(opsSender.sent).hasSize(1);`
  - L661: `assertThat(opsSender.sent.get(0)).startsWith("[Assetory 운영] 외부 API 장애 — DART 수집 오류 3회 실행 연속");`
- L666 `ops_budgetExhausted` — 13-c. 운영 알림 — LLM 전역 예산이 소진돼 요약을 건너뛰면 1건(재시도 실행 · BAT-1 모두)
  - L672: `assertThat(opsSender.sent).containsExactly(`
  - L680: `assertThat(opsSender.sent).hasSize(1);`
  - L681: `assertThat(opsSender.sent.get(0)).startsWith("[Assetory 운영] LLM 전역 예산 소진 — 일일 배치 그날 분석 — 요약 건너뜀");`

### EvidenceSourceLiveVerificationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/EvidenceSourceLiveVerificationTest.java`
- 분류: 통합 테스트 / 외부 실호출 태그: 기본 테스트에서 제외, 이번 미실행
- L121 `d1_corpCode` — D1 · D5 — corpCode.xml 크기 · 건수 · 샘플 종목과 ETF의 corp_code 커버리지
- L152 `d2_listFields` — D2 — list.json 응답 필드 이름 · 시각 필드 유무 · rcept_no 앞 8자리 = rcept_dt 여부
- L188 `d3_errors` — D3 — 오류 응답 실제 값: 잘못된 키 · corp_code 없이 3개월 초과 · 결과 없음
- L213 `d4_disclosuresAroundEvents` — D4 — 샘플 이벤트 전후(D−4 ~ D+3) 공시 유형별 건수 · 보고서명 예시
- L264 `e1_latestValues` — E1 — 기준금리(722Y001/0101000) · 원/달러(731Y001/0000001) 일별 최근 값과 실행 시각 대비 최신 TIME
- L304 `e2_holidayAndErrors` — E2 — 휴일만 조회 · 잘못된 키 · 주기와 다른 날짜 형식의 RESULT 코드
- L330 `n2n3n7_searchBehavior` — N2 · N3 · N7 — 정렬 · 날짜 필터 유무(도달 가능한 가장 오래된 pubDate) · 필드 형식
- L391 `n4n5n6_events` — N5 · N6 · N4 — 샘플 이벤트별 키워드 4종 건수 · 게시 시각 분포 · 분류표

### NaverConfigTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/naver/NaverConfigTest.java`
- 분류: 통합 테스트
- L28 `defaults` — 기본값: API HUB 도메인 · 페이지 상한 3, 키 없이도 빈 생성
  - L31: `assertThat(context).hasNotFailed();`
  - L33: `assertThat(properties.baseUrl()).isEqualTo("https://naverapihub.apigw.ntruss.com");`
  - L34: `assertThat(properties.maxPages()).isEqualTo(3);`
  - L35: `assertThat(properties.hasCredentials()).isFalse();`
- L42 `overrideByEnv` — 환경변수로 키 · 상한을 바꿀 수 있고, toString에 키가 나오지 않는다
  - L47: `assertThat(properties.hasCredentials()).isTrue();`
  - L48: `assertThat(properties.maxPages()).isEqualTo(2);`
  - L49: `assertThat(properties.toString()).doesNotContain(NaverTestSupport.TEST_CLIENT_ID)`
- L56 `invalidMaxPages_fails` — 페이지 상한 0 이하면 기동 실패
  - L57: `runner.withPropertyValues("ASSETORY_NAVER_MAX_PAGES=0").run(context -> assertThat(context).hasFailed());`

### NaverNewsApiClientTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsApiClientTest.java`
- 분류: 단위 테스트
- L70 `search_request` — 1. 헤더 2개 · display=100 · sort=date · start · 인코딩된 query(한글 · 공백 · &)
  - L71: `server.expect(requestTo(startsWith(NEWS))).andExpect(method(HttpMethod.GET))`
  - L72: `.andExpect(header("X-NCP-APIGW-API-KEY-ID", TEST_CLIENT_ID))`
  - L73: `.andExpect(header("X-NCP-APIGW-API-KEY", TEST_CLIENT_SECRET))`
  - L74: `.andExpect(query("query", "테스트 AT&T"))`
- L88 `fetchSince_stopsAtWindowStart` — 2. 최신순 반복: 기간 시작보다 오래된 기사가 나오면 다음 페이지를 부르지 않는다
  - L90: `server.expect(ExpectedCount.once(), requestTo(startsWith(NEWS))).andExpect(query("start", "1"))`
  - L95: `assertThat(pages.items()).hasSize(100);`
  - L96: `assertThat(pages.limitReached()).isFalse();`
  - L97: `server.verify();`
- L102 `fetchSince_lastPage` — 2-b. 마지막 페이지(100건 미만)면 더 부르지 않는다
  - L103: `server.expect(requestTo(startsWith(NEWS))).andExpect(query("start", "1"))`
  - L105: `server.expect(requestTo(startsWith(NEWS))).andExpect(query("start", "101"))`
  - L110: `assertThat(pages.items()).hasSize(130);`
  - L111: `assertThat(pages.limitReached()).isFalse();`
- L117 `fetchSince_maxPages` — 3. 페이지 상한(max-pages) 도달 → 실패가 아니라 정상, limitReached 표시 · 받은 것까지 반환
  - L120: `server.expect(requestTo(startsWith(NEWS))).andExpect(query("start", String.valueOf(start)))`
  - L126: `assertThat(pages.items()).hasSize(300);`
  - L127: `assertThat(pages.limitReached()).isTrue();`
  - L128: `server.verify();`
- L133 `fetchSince_startLimit` — 3-b. start 1,000 상한 도달도 같다 — start 901까지 10페이지 부른 뒤 멈춤
  - L137: `server.expect(requestTo(startsWith(NEWS))).andExpect(query("start", String.valueOf(start)))`
  - L143: `assertThat(pages.items()).hasSize(1000);`
  - L144: `assertThat(pages.limitReached()).isTrue();`
  - L145: `server.verify();`
- L150 `fetchSince_empty` — 0건 → 빈 목록, 성공으로 기록
  - L155: `assertThat(pages.items()).isEmpty();`
  - L156: `assertThat(pages.limitReached()).isFalse();`
  - L157: `assertThat(count("success")).isEqualTo(1);`
- L162 `unauthorized_noRetry` — 4. 401 → 1회만 부르고 AUTH 실패 (인증 실패 재시도 금지)
  - L167: `assertThatThrownBy(() -> client.fetchSince("테스트전자", LocalDate.of(2026, 11, 4)))`
  - L169: `assertThat(e.getErrorType()).isEqualTo(NaverErrorType.AUTH);`
  - L170: `assertThat(e.getHttpStatus()).isEqualTo(401);`
  - L171: `assertThat(e.getErrorCode()).isEqualTo("024");`
- L179 `otherFailures` — 4-b. 429 · 5xx · 타임아웃 → 실패 (다음 실행 때 재시도 대상)
  - L186: `assertThatThrownBy(() -> client.search("테스트전자", 1))`
  - L188: `assertThat(e.getErrorType()).isEqualTo(expected);`
  - L189: `assertThat(e.getErrorType().isRetryable()).isTrue();`
  - L192: `assertThat(count("fail")).isEqualTo(3);`
- L197 `secondPageFails_allFail` — 5. 2페이지째 실패 → 전체 실패(1페이지 결과를 돌려주지 않는다)
  - L198: `server.expect(requestTo(startsWith(NEWS))).andExpect(query("start", "1"))`
  - L200: `server.expect(requestTo(startsWith(NEWS))).andExpect(query("start", "101"))`
  - L203: `assertThatThrownBy(() -> client.fetchSince("테스트전자", LocalDate.of(2026, 10, 1)))`
  - L205: `e -> assertThat(e.getErrorType()).isEqualTo(NaverErrorType.SERVER_ERROR));`
- L211 `metricsTags` — 6. 메트릭 external.api.calls · external.api.latency — provider=naver, api=news, 태그는 provider · api · result만
  - L216: `assertThat(registry.get("external.api.calls").tags("provider", "naver", "api", "news", "result", "success").counter().count())`
  - L218: `assertThat(registry.get("external.api.latency").tags("provider", "naver", "api", "news").timer().count()).isEqualTo(1);`
  - L219: `assertThat(registry.getMeters()).flatExtracting(m -> m.getId().getTags()).extracting(Tag::getKey)`
- L225 `noKeyLeak` — 7. 키 유출 없음 — 실패 예외 메시지 · cause 체인 · 로그 · 메트릭 어디에도 Client ID · Secret이 없다
  - L232: `catchThrowable(() -> client.search("테스트전자", 1)),`
  - L233: `catchThrowable(() -> client.search("테스트전자", 1)),`
  - L234: `catchThrowable(() -> client.search("테스트전자", 1)));`
  - L237: `assertThat(t).isInstanceOf(NaverApiException.class);`
- L250 `emptyKey_failsWithoutCall` — 8. Client ID 또는 Secret이 비면 HTTP를 부르지 않고 CONFIG_MISSING
  - L252: `assertThatThrownBy(() -> noKey.search("테스트전자", 1))`
  - L254: `e -> assertThat(e.getErrorType()).isEqualTo(NaverErrorType.CONFIG_MISSING));`
  - L255: `server.verify();`
  - L263: `assertThat(params.get(name)).as("query param " + name).hasSize(1);`

### NaverNewsParserTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsParserTest.java`
- 분류: 단위 테스트
- L20 `success` — 정상 — total · start · display와 기사 필드를 원문 그대로 읽는다(<b> · &quot; 유지)
  - L23: `assertThat(result.total()).isEqualTo(1234);`
  - L24: `assertThat(result.start()).isEqualTo(1);`
  - L25: `assertThat(result.display()).isEqualTo(4);`
  - L26: `assertThat(result.items()).hasSize(4);`
- L38 `empty` — 0건 — 오류가 아니라 빈 목록
  - L41: `assertThat(result.total()).isZero();`
  - L42: `assertThat(result.items()).isEmpty();`
- L55 `invalid` — 해석할 수 없는 응답 · pubDate 해석 불가 → INVALID_RESPONSE (시각을 추측해 채우지 않는다)
  - L56: `assertThatThrownBy(() -> NaverNewsParser.parse(body))`
  - L58: `e -> assertThat(e.getErrorType()).isEqualTo(NaverErrorType.INVALID_RESPONSE));`
- L63 `errorCode` — 오류 본문의 errorCode만 꺼낸다 — 원문 메시지는 버린다 (형식 미확인이라 없으면 null)
  - L64: `assertThat(NaverNewsParser.errorCode(fixture("error-unauthorized.json"))).isEqualTo("024");`
  - L65: `assertThat(NaverNewsParser.errorCode(fixture("error-rate-limit.json"))).isEqualTo("012");`
  - L66: `assertThat(NaverNewsParser.errorCode("<html>Unauthorized</html>")).isNull();`
  - L67: `assertThat(NaverNewsParser.errorCode(null)).isNull();`
- L81 `httpStatus` — HTTP 상태 분류 — 인증 · 요청 오류는 재시도 없음, 한도 · 서버 · 모르는 상태는 다음 실행 때 재시도 대상
  - L82: `assertThat(NaverErrorType.fromHttpStatus(status)).isEqualTo(expected);`
  - L83: `assertThat(expected.isRetryable()).isEqualTo(retryable);`

### NaverNewsSelectorTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsSelectorTest.java`
- 분류: 단위 테스트
- L23 `toEvidence` — 근거 변환: NEWS · title · snippet 원문 그대로 · source_name = 원문 링크 host · published_at KST · relevance_rank NULL
  - L27: `assertThat(first.type()).isEqualTo(SourceType.NEWS);`
  - L28: `assertThat(first.title()).isEqualTo("<b>테스트전자</b>, 자사주 매입 &quot;발표&quot;");`
  - L29: `assertThat(first.snippet()).isEqualTo("<b>테스트전자</b>가 5일 자기주식 취득을 결정했다고 &amp; 공시했다.");`
  - L30: `assertThat(first.sourceName()).isEqualTo("news.example-press.co.kr");`
- L39 `blankOriginalLink_usesLink` — originallink가 비면 link를 url · external_id · source_name(host)에 쓴다
  - L42: `assertThat(second.url()).isEqualTo("https://n.news.naver.com/mnews/article/999/0000001002");`
  - L43: `assertThat(second.externalId()).isEqualTo(second.url());`
  - L44: `assertThat(second.sourceName()).isEqualTo("n.news.naver.com");`
- L49 `noTitleFilter` — 제목 필터 없음(B0 N4 · 2026-11-16): 종목코드로 검색하므로 제목에 종목명이 없는 기사도 남긴다
  - L53: `assertThat(evidences).extracting(CollectedEvidence::title).contains("반도체 업황 점검");`
- L58 `duplicateUrl_once` — 같은 URL은 1건(처음 것)
  - L59: `assertThat(select()).extracting(CollectedEvidence::url)`
- L67 `window` — 기간 [from, to] KST 달력일 — 경계일은 포함, 밖은 제외 (게시 시각으로 자르지 않음)
  - L75: `assertThat(NaverNewsSelector.toEvidences(items, FROM, TO)).extracting(CollectedEvidence::url)`
- L81 `sourceNameHost` — source_name = host 그대로(www 포함) · url이 깨져 host가 없으면 null(B1 값 검증에서 제외된다)
  - L85: `assertThat(NaverNewsSelector.toEvidences(List.of(www), FROM, TO).get(0).sourceName())`
  - L87: `assertThat(NaverNewsSelector.toEvidences(List.of(broken), FROM, TO).get(0).sourceName()).isNull();`

### NaverNewsTextTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/naver/NaverNewsTextTest.java`
- 분류: 단위 테스트
- L17 `typical` — 강조 태그 제거 · 엔티티 변환 — 네이버 실응답 형태
  - L18: `assertThat(NaverNewsText.plain("<b>삼성전자</b>, 자사주 &quot;매입&quot;")).isEqualTo("삼성전자, 자사주 \"매입\"");`
- L23 `boldTagCaseInsensitive` — <b> · </b>는 대소문자 무시로 지운다 (D4)
  - L24: `assertThat(NaverNewsText.plain("<B>테스트</B> 전용 <b>제목</b>")).isEqualTo("테스트 전용 제목");`
- L29 `nonBoldAngleBracketsKept` — b가 아닌 꺾쇠 문자열은 그대로 둔다 — <인터뷰> · <br> · <bold> · <b class> (D4)
  - L30: `assertThat(NaverNewsText.plain("<인터뷰> 테스트 전용<br>")).isEqualTo("<인터뷰> 테스트 전용<br>");`
  - L31: `assertThat(NaverNewsText.plain("<bold>x</bold>")).isEqualTo("<bold>x</bold>");`
  - L32: `assertThat(NaverNewsText.plain("<b class=\"k\">x</b>")).isEqualTo("<b class=\"k\">x");`
- L46 `entities` — 엔티티 → 문자 (&apos;는 HtmlUtils 표에 없어 따로 처리, D5 ②)
  - L47: `assertThat(NaverNewsText.plain("가" + raw + "나")).isEqualTo("가" + expected + "나");`
- L52 `ampAposUnescapedOnce` — &amp;apos;는 한 번만 풀린다 → &apos; (D5: &apos; 처리를 htmlUnescape 전에)
  - L53: `assertThat(NaverNewsText.plain("&amp;apos;")).isEqualTo("&apos;");`
- L58 `escapedBoldKeptAsText` — 글자로 쓴 꺾쇠 &lt;b&gt;는 지우지 않는다 — 1회 적용하면 <b> 글자로 남는다 (D5 ① → ③ 순서)
  - L59: `assertThat(NaverNewsText.plain("&lt;b&gt;x")).isEqualTo("<b>x");`
- L64 `appliedOnceOnly_notIdempotent` — 원문에 1회만 적용 — 정리된 값에 다시 적용하면 결과가 달라진다(멱등 아님, D6)
  - L66: `assertThat(once).isEqualTo("<b>x");`
  - L67: `assertThat(NaverNewsText.plain(once)).isEqualTo("x");`
  - L70: `assertThat(onceQuot).isEqualTo("&quot;");`
  - L71: `assertThat(NaverNewsText.plain(onceQuot)).isEqualTo("\"");`
- L76 `nbspTrimmedOnlyAtEnds` — 앞뒤 &nbsp; · 공백은 지우고, 가운데 &nbsp;는 U+00A0으로 남긴다 (D3 · D7)
  - L77: `assertThat(NaverNewsText.plain("&nbsp; 테스트&nbsp;전용 &nbsp;")).isEqualTo("테스트" + NBSP + "전용");`
  - L78: `assertThat(NaverNewsText.plain(NBSP + "\t 원문 " + NBSP)).isEqualTo("원문");`
- L83 `nonEntityAmpersandKept` — 엔티티가 아닌 & · 세미콜론 없는 엔티티 · 잘린 엔티티는 그대로 둔다
  - L84: `assertThat(NaverNewsText.plain("A&B")).isEqualTo("A&B");`
  - L85: `assertThat(NaverNewsText.plain("&quot 테스트")).isEqualTo("&quot 테스트");`
  - L86: `assertThat(NaverNewsText.plain("테스트 전용 &qu")).isEqualTo("테스트 전용 &qu");`
- L91 `plainTextUnchanged` — 태그 없는 문장 · 내부 연속 공백은 그대로 (D3)
  - L92: `assertThat(NaverNewsText.plain("테스트 전용  기사   요약")).isEqualTo("테스트 전용  기사   요약");`
- L97 `nullAndBlank` — null → null, 빈 문자열 → 빈 문자열, 공백뿐 → 빈 문자열
  - L98: `assertThat(NaverNewsText.plain(null)).isNull();`
  - L99: `assertThat(NaverNewsText.plain("")).isEmpty();`
  - L100: `assertThat(NaverNewsText.plain("  " + NBSP + " ")).isEmpty();`
  - L101: `assertThat(NaverNewsText.plain("<b></b>")).isEmpty();`

### NaverPubDateTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/naver/NaverPubDateTest.java`
- 분류: 단위 테스트
- L16 `kstOffset` — +0900 → 그대로 KST 시각
  - L17: `assertThat(NaverPubDate.toKst("Thu, 05 Nov 2026 16:20:00 +0900")).isEqualTo(LocalDateTime.of(2026, 11, 5, 16, 20));`
- L22 `otherOffset` — 다른 오프셋도 KST로 바꾼다 — +0000 07:20 = KST 16:20, 날짜가 넘어가는 경우 포함
  - L23: `assertThat(NaverPubDate.toKst("Thu, 05 Nov 2026 07:20:00 +0000")).isEqualTo(LocalDateTime.of(2026, 11, 5, 16, 20));`
  - L24: `assertThat(NaverPubDate.toKst("Thu, 05 Nov 2026 20:00:00 +0000")).isEqualTo(LocalDateTime.of(2026, 11, 6, 5, 0));`
- L29 `invalid` — 해석할 수 없으면 IllegalArgumentException — 시각을 추측하지 않는다
  - L30: `assertThatThrownBy(() -> NaverPubDate.toKst("2026-11-05T16:20:00")).isInstanceOf(IllegalArgumentException.class);`
  - L31: `assertThatThrownBy(() -> NaverPubDate.toKst(null)).isInstanceOf(IllegalArgumentException.class);`
  - L32: `assertThatThrownBy(() -> NaverPubDate.toKst("목, 05 11월 2026 16:20:00 +0900")).isInstanceOf(IllegalArgumentException.class);`

### NewsEvidenceRetentionIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/NewsEvidenceRetentionIntegrationTest.java`
- 분류: 통합 테스트
- L44 `purge_oldNewsOnly` — 1 · 2 · 3. 기준 시각을 넘긴 NEWS만 지우고, 기준 안 된 NEWS · 공시 · 거시지표는 기간과 관계없이 남긴다 — evidence_count 그대로
  - L54: `assertThat(deleted).isEqualTo(2);`
  - L55: `assertThat(externalIds(analysisId)).containsExactlyInAnyOrder("fresh-news", "20200101900001", "old-macro");`
  - L56: `assertThat(analysisRepository.findById(analysisId).orElseThrow().getEvidenceCount()).isEqualTo(5);`
- L61 `purge_idempotent` — 4. 같은 시각에 두 번 실행 → 두 번째는 0건 (멱등)
  - L65: `assertThat(service.purgeAt(NOW)).isEqualTo(1);`
  - L66: `assertThat(service.purgeAt(NOW)).isZero();`
- L71 `purge_boundary` — 6. 경계: created_at이 정확히 기준 시각인 행은 남긴다(< 비교) — 1초 전은 지운다
  - L76: `assertThat(service.purgeAt(NOW)).isEqualTo(1);`
  - L77: `assertThat(externalIds(analysisId)).containsExactly("exactly-threshold");`
- L82 `jobDisabledInTestProfile` — 5. test 프로필은 삭제 배치가 꺼져 있다 — 스케줄 빈이 등록되지 않는다
  - L83: `assertThat(context.getBeanNamesForType(NewsEvidenceRetentionJob.class)).isEmpty();`

### PastEventsQueryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/PastEventsQueryIntegrationTest.java`
- 분류: 통합 테스트
- L39 `latestFive` — 이전 이벤트 7건이면 최신순 5건 — 날짜 · 방향 · 변동률
  - L48: `assertThat(rows).extracting(PastEventRow::eventDate).containsExactly(CURRENT.minusDays(3), CURRENT.minusDays(6),`
  - L50: `assertThat(rows.get(0).direction()).isEqualTo(Direction.DOWN);`
  - L51: `assertThat(rows.get(0).changeRate()).isEqualByComparingTo("-5.5");`
  - L52: `assertThat(rows.get(1).direction()).isEqualTo(Direction.UP);`
- L58 `excludesCurrentAndLater` — 지금 보는 날짜 · 그 이후 날짜는 빠진다
  - L65: `assertThat(past(user, ticker, 5)).extracting(PastEventRow::eventDate).containsExactly(CURRENT.minusDays(1));`
- L70 `onlyMineAndSameTicker` — 다른 사용자 · 다른 종목의 이벤트는 빠진다
  - L79: `assertThat(past(me, ticker, 5)).extracting(PastEventRow::eventDate).containsExactly(CURRENT.minusDays(2));`
- L84 `includesBackfilled` — 소급 이벤트도 포함한다 (D4)
  - L90: `assertThat(past(user, ticker, 5)).extracting(PastEventRow::eventDate)`
- L96 `empty` — 이전 이벤트가 없으면 빈 목록
  - L101: `assertThat(past(user, ticker, 5)).isEmpty();`

### StockEventAnalysisRepositoryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisRepositoryIntegrationTest.java`
- 분류: 통합 테스트
- L35 `duplicateTickerDate_rejected` — 같은 (종목, 날짜) 분석을 두 번 저장하면 UNIQUE 위반 — 공유 분석 멱등성
  - L39: `assertThatThrownBy(() -> repository.saveAndFlush(`
- L46 `sameTickerOtherDate_allowed` — 같은 종목이라도 날짜가 다르면 따로 저장된다
  - L51: `assertThat(repository.findByTickerAndEventDate(ticker, DATE)).isPresent();`
  - L52: `assertThat(repository.findByTickerAndEventDate(ticker, DATE.plusDays(1))).isPresent();`
- L57 `createdPending` — 생성 직후 PENDING · 근거 0건, 종목 사실 값은 그대로 저장된다
  - L62: `assertThat(found.getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L63: `assertThat(found.getEvidenceCount()).isZero();`
  - L64: `assertThat(found.getTicker()).isEqualTo(ticker);`
  - L65: `assertThat(found.getStockName()).isEqualTo("테스트 종목");`
- L73 `pendingColumnsNull` — PENDING 단계에서 채울 수 없는 8개 컬럼은 NULL이다 (추측 · 0 채움 없음, 5-C)
  - L78: `assertThat(found.getEvidenceStatus()).isNull();`
  - L79: `assertThat(found.getMarketIndexCode()).isNull();`
  - L80: `assertThat(found.getMarketChangeRate()).isNull();`
  - L81: `assertThat(found.getExcessRate()).isNull();`
- L102 `upsert_summaryAttempts` — 업서트(감지 · 소급의 생성 경로)로 만든 행의 요약 시도 횟수는 0, 이미 있는 행에 다시 업서트해도 횟수를 덮어쓰지 않는다
  - L105: `assertThat(attempts(created.getId())).isZero();`
  - L110: `assertThat(affected).isLessThanOrEqualTo(1);`
  - L111: `assertThat(attempts(created.getId())).isEqualTo(2);`
  - L112: `assertThat(repository.findByTickerAndEventDate(ticker, DATE).orElseThrow().getSummaryAttempts()).isEqualTo(2);`
- L121 `findMissing_empty` — 없는 (종목, 날짜)는 빈 결과
  - L122: `assertThat(repository.findByTickerAndEventDate(uniqueTicker(), DATE)).isEmpty();`
- L127 `indexes` — 재시도 조회용 인덱스 (analysis_status, created_at)와 UNIQUE (ticker, event_date)가 이름 그대로 있다
  - L128: `assertThat(indexColumns("idx_stock_event_analyses_status_created")).containsExactly("analysis_status", "created_at");`
  - L129: `assertThat(indexColumns("uk_stock_event_analyses_ticker_date")).containsExactly("ticker", "event_date");`
- L134 `aiSummaryText` — ai_summary는 TEXT 컬럼이다
  - L139: `assertThat(type).isEqualTo("text");`

### StockEventAnalysisRetryQueryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisRetryQueryIntegrationTest.java`
- 분류: 통합 테스트
- L48 `windowBoundary` — 창 경계 — 기준 시각과 같으면 포함, 1초라도 이전이면 제외 (created_at ≥ 기준)
  - L53: `assertThat(targets(50)).contains(atBoundary.getId(), inside.getId()).doesNotContain(justBefore.getId());`
- L59 `excludesNonPending` — PENDING이 아닌 상태는 대상이 아니다
  - L62: `assertThat(targets(50)).doesNotContain(done.getId());`
- L67 `orderByAbsoluteChange` — 상승 · 하락이 섞여도 |변동률| 큰 순 — 같으면 created_at 오래된 순 → id
  - L74: `assertThat(targets(50)).containsExactly(b.getId(), c.getId(), tieEarlier.getId(), tieLater.getId(), a.getId());`
- L79 `limit` — 상한 — N건이면 전부, N+1건이면 |변동률|이 가장 작은 1건이 빠진다
  - L84: `assertThat(targets(3)).containsExactly(c.getId(), b.getId(), a.getId());`
  - L86: `assertThat(targets(3)).containsExactly(c.getId(), b.getId(), a.getId()).doesNotContain(smallest.getId());`

### StockEventAnalysisSummaryQueryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/StockEventAnalysisSummaryQueryIntegrationTest.java`
- 분류: 통합 테스트
- L60 `included` — COLLECTING · FAILED(시도 1 ~ 상한-1)만 포함한다
  - L65: `assertThat(targets(50)).containsExactlyInAnyOrder(collecting.getId(), failed1.getId(), failed2.getId());`
- L71 `failedOutsideAttempts` — FAILED 시도 0(수집 만료) · 상한 이상(요약 포기)은 제외한다
  - L73: `assertThat(targets(50)).doesNotContain(failed.getId());`
- L79 `otherStatuses` — COLLECTING · FAILED가 아닌 상태는 제외한다 — 시도 횟수가 범위 안이어도
  - L81: `assertThat(targets(50)).doesNotContain(other.getId());`
- L86 `windowBoundary` — 창 경계 — since와 같으면 포함, 1초라도 이전이면 제외(COLLECTING · FAILED 모두)
  - L92: `assertThat(targets(50)).contains(atCollecting.getId(), atFailed.getId())`
- L98 `orderMatchesPriority` — 쿼리 정렬이 AnalysisPriority와 같다 — 상승 · 하락 섞임, 같은 |변동률|은 created_at → id
  - L110: `assertThat(targets(50)).containsExactlyElementsOf(reloaded.stream().map(StockEventAnalysis::getId).toList());`
- L115 `limit` — 상한 N — N+1건이면 |변동률|이 가장 작은 1건이 빠진다
  - L121: `assertThat(targets(3)).containsExactly(c.getId(), b.getId(), a.getId()).doesNotContain(smallest.getId());`
- L136 `expiresOnlyOldCollecting` — since 이전 COLLECTING만 SUMMARY_SKIPPED — 시도 · 요약은 그대로, updated_at은 지금 시각
  - L142: `assertThat(status(old)).isEqualTo("SUMMARY_SKIPPED");`
  - L143: `assertThat(attempts(old)).isZero();`
  - L144: `assertThat(jdbc.queryForObject("SELECT ai_summary FROM stock_event_analyses WHERE id = ?", String.class, old.getId())).isNull();`
  - L145: `assertThat(jdbc.queryForObject("SELECT updated_at FROM stock_event_analyses WHERE id = ?", LocalDateTime.class, old.getId()))`
- L153 `otherStatusesUntouched` — COLLECTING이 아닌 상태는 창이 지나도 바뀌지 않는다(FAILED 시도 포함)
  - L156: `assertThat(status(other)).isEqualTo(status.name());`
  - L157: `assertThat(attempts(other)).isEqualTo(1);`
- L162 `boundaryExactlyOneSide` — 경계 행은 만료와 대상 조회 중 정확히 한쪽에만 걸린다(같은 since — 만료 <, 대상 ≥)
  - L168: `assertThat(status(at)).isEqualTo("COLLECTING");`
  - L169: `assertThat(status(before)).isEqualTo("SUMMARY_SKIPPED");`
  - L170: `assertThat(targets(50)).contains(at.getId()).doesNotContain(before.getId());`
- L175 `count` — 반환 건수 = 실행 전 since 이전 COLLECTING 수(다른 테스트가 남긴 행 포함), 다시 부르면 0(멱등)
  - L181: `assertThat(expire()).isEqualTo(before).isGreaterThanOrEqualTo(2);`
  - L182: `assertThat(expire()).isZero();`

### StockEventDetailApiIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/StockEventDetailApiIntegrationTest.java`
- 분류: 통합 테스트
- L74 `analyzed_allBlocks` — 정상(ANALYZED) — 내 이벤트 · 분석 · 시장 비교(KOSPI · KOSDAQ) · 근거 · 지난 이벤트가 모두 저장값으로 온다
  - L84: `assertThat(event.get("ticker").asText()).isEqualTo(s.ticker());`
  - L85: `assertThat(event.get("stockName").asText()).isEqualTo("테스트 종목");`
  - L86: `assertThat(event.get("eventDate").asText()).isEqualTo(s.date().toString());`
  - L87: `assertThat(event.get("direction").asText()).isEqualTo("DOWN");`
- L134 `summaryOnlyWhenAnalyzed` — 상태별 응답 — ANALYZED가 아니면 ai_summary가 저장돼 있어도 aiSummary는 null, 상태는 그대로
  - L139: `assertThat(analysis.get("analysisStatus").asText()).isEqualTo(status);`
  - L140: `assertThat(analysis.get("aiSummary").isNull()).isTrue();`
  - L141: `assertThat(analysis.get("evidenceStatus").isNull()).isTrue();`
- L146 `pendingPartial` — PENDING(공시 재시도 중, 뉴스만 저장) — 근거 상태 · 지수 비교 없음, 저장된 뉴스는 보인다
  - L154: `assertThat(data.get("analysis").get("evidenceStatus").isNull()).isTrue();`
  - L155: `assertThat(data.get("market").get("indexChangeRate").isNull()).isTrue();`
  - L156: `assertThat(data.get("market").get("excessRate").isNull()).isTrue();`
  - L157: `assertThat(data.get("market").get("kosdaqChangeRate").isNull()).isTrue();`
- L167 `noEvidence` — NO_EVIDENCE — 근거 목록은 빈 배열, 지난 이벤트도 없으면 빈 배열
  - L172: `assertThat(data.get("analysis").get("evidenceStatus").asText()).isEqualTo("MARKET_MOVE");`
  - L173: `assertThat(data.get("disclosures")).isEmpty();`
  - L174: `assertThat(data.get("news")).isEmpty();`
  - L175: `assertThat(data.get("pastEvents")).isEmpty();`
- L180 `backfilled` — 소급 이벤트 — backfilled = true, 금액 3개는 null 그대로(0으로 채우지 않음)
  - L185: `assertThat(event.get("backfilled").asBoolean()).isTrue();`
  - L186: `assertThat(event.get("changeAmount").isNull()).isTrue();`
  - L187: `assertThat(event.get("positionRatio").isNull()).isTrue();`
  - L188: `assertThat(event.get("profitLossRate").isNull()).isTrue();`
- L193 `newsExpired` — 뉴스 보관 기간 지남 — 뉴스 행 없음 · 기록 건수 유지 → news는 빈 배열, evidenceCounts로 구분 가능 (D8)
  - L199: `assertThat(data.get("news")).isEmpty();`
  - L201: `assertThat(counts.get("recorded").asInt()).isEqualTo(3);`
  - L202: `assertThat(counts.get("disclosure").asInt()).isEqualTo(1);`
  - L203: `assertThat(counts.get("news").asInt()).isZero();`
- L208 `afterClose` — afterClose (ANL-8) — 같은 날 접수 공시는 null, 다음 날 접수는 true / 같은 날 뉴스 10:00은 false, 16:00은 true
  - L217: `assertThat(data.get("disclosures").get(0).get("afterClose").isNull()).isTrue();`
  - L218: `assertThat(data.get("disclosures").get(1).get("afterClose").asBoolean()).isTrue();`
  - L219: `assertThat(data.get("news").get(0).get("afterClose").asBoolean()).isFalse();`
  - L220: `assertThat(data.get("news").get(1).get("afterClose").asBoolean()).isTrue();`
- L225 `ordering` — 정렬 — 공개 날짜 오름차순, 같은 날은 시각 오름차순, 날짜를 모르는 자료는 맨 뒤
  - L236: `assertThat(titles(data.get("disclosures"))).containsExactly("테스트 전용 공시 A", "테스트 전용 공시 B");`
  - L237: `assertThat(titles(data.get("news"))).containsExactly("테스트 전용 기사 1", "테스트 전용 기사 2",`
  - L240: `assertThat(unknown.get("publishedDate").isNull()).isTrue();`
  - L241: `assertThat(unknown.get("afterClose").isNull()).isTrue();`
- L246 `newsTextCleanedInResponseOnly` — 뉴스 표시 정리 — 응답 title · snippet은 강조 태그 제거 · 엔티티 변환, DB는 원문 그대로, 공시 제목은 그대로 (작업 8)
  - L258: `assertThat(cleaned.get("title").asText()).isEqualTo("테스트 전용 \"기사\" & <b>");`
  - L259: `assertThat(cleaned.get("snippet").asText()).isEqualTo("요약 '문장'");`
  - L260: `assertThat(data.get("news").get(1).get("snippet").isNull()).isTrue();`
  - L261: `assertThat(data.get("disclosures").get(0).get("title").asText()).isEqualTo(rawDisclosure);`
- L271 `notFound_sameBody` — 남의 이벤트 · 없는 날짜는 같은 404 — 존재 여부를 알 수 없다
  - L275: `JsonNode othersView = errorBody(request(other, mine.ticker(), mine.date().toString()).andExpect(status().isNotFound()));`
  - L277: `.andExpect(status().isNotFound()));`
  - L279: `assertThat(othersView.get("errorCode").asText()).isEqualTo("STOCK_EVENT_NOT_FOUND");`
  - L280: `assertThat(othersView.get("errorCode")).isEqualTo(noDate.get("errorCode"));`
- L288 `badDate` — 날짜 형식 오류는 400
  - L289: `request(newLogin(), "000660", date).andExpect(status().isBadRequest());`
- L295 `badTicker` — ticker 형식 오류(소문자 · 5자리 · 특수문자 · 7자리)는 400
  - L296: `request(newLogin(), ticker, "2026-11-16").andExpect(status().isBadRequest());`
- L301 `unauthenticated` — 인증 없음은 401
  - L302: `mockMvc.perform(get(PATH, "000660", "2026-11-16")).andExpect(status().isUnauthorized());`
- L307 `noUsageExposure` — 비노출 — 토큰 · 분석 시각 키가 없고, 한도 · 예산 · 토큰 관련 문자열이 없다 (FR-AI-10, AGENTS 5-D)
  - L313: `String body = request(s.login(), s.ticker(), s.date().toString()).andExpect(status().isOk())`
  - L318: `assertThat(keys).doesNotContain("llmPromptTokens", "llmCompletionTokens", "analyzedAt");`
  - L319: `assertThat(body.toLowerCase(Locale.ROOT)).doesNotContain("한도", "quota", "budget", "token");`
- L326 `noExternalClientDependency` — 외부 API 호출 없음 — 조회 서비스가 DART · 네이버 · 한투 · ECOS · OpenAI · CODEF 클라이언트에 의존하지 않는다
  - L330: `assertThat(constructor.getParameterTypes()).doesNotContainAnyElementsOf(clients);`
  - L333: `assertThat(clients).doesNotContain(field.getType());`
- L339 `queryCount` — 쿼리 수 고정 — 근거 · 지난 이벤트가 늘어도 같은 수, 4회 이하 (N+1 없음)
  - L355: `assertThat(smallCount).isLessThanOrEqualTo(4);`
  - L356: `assertThat(largeCount).isEqualTo(smallCount);`

### CauseSummaryGuardConsistencyTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryGuardConsistencyTest.java`
- 분류: 단위 테스트
- L52 `normalSummaries_pass` — 예상 정상 요약 · 제목 전체 인용(숫자 · 공개매수 · 추천 포함) · 반올림 · 날짜 형식이 통과한다
  - L53: `assertThat(check(summary).violations()).isEmpty();`
- L58 `titleNumberAlone_passes` — 제목 속 숫자를 떼어 써도 통과한다(가린 문자열 안 숫자도 입력 숫자)
  - L59: `assertThat(check("전날 100억원 규모의 유상증자 결정 공시가 있었습니다.").violations()).isEmpty();`
- L69 `ungrounded_rejected` — user 메시지와 제목 어디에도 없는 숫자 · 건수 · 날짜 · 시각은 걸러진다
  - L70: `assertThat(check(summary).violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L75 `tickerNotGrounded` — 종목코드는 메시지에 없으므로 쓰면 걸러진다(Phase 0 보완 ① — 메시지에 넣지 않는 이유)
  - L76: `assertThat(check("더미전자(123456)는 하락했습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);`
- L81 `partialTitleQuote_caught` — 제목 일부만 인용하면 가려지지 않아 제목 속 금지어에 걸린다 — 지시문 5번(제목 전체 인용)이 필요한 이유
  - L82: `assertThat(check("같은 날 사외이사후보추천위원회 관련 공시가 있었습니다.").violations()).containsExactly(OutputRule.SOLICIT);`
- L91 `knownLimitation_titleNumberMisused_passes` — [알려진 한계] 제목 속 숫자를 다른 의미로 써도 통과한다 — 검사기 한계(숫자 종류 미구분), 개선 시 뒤집는다
  - L92: `assertThat(check("더미전자 주가는 100% 하락했습니다.").violations()).isEmpty();`

### CauseSummaryInputTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryInputTest.java`
- 분류: 단위 테스트
- L50 `fromAnalysis` — 분석 행의 종목명 · 날짜 · 변동률 · 시장 구분 · 지수 변동률 · 초과 변동을 그대로 옮기고, 종목코드는 넣지 않는다
  - L53: `assertThat(input.stockName()).isEqualTo("더미전자");`
  - L54: `assertThat(input.eventDate()).isEqualTo(EVENT_DATE);`
  - L55: `assertThat(input.changeRate()).isEqualByComparingTo("-7.2345");`
  - L56: `assertThat(input.marketIndexCode()).isEqualTo("KOSPI");`
- L65 `filtersAndParsesReceiptDate` — 공시만 남기고 뉴스 · 거시지표는 거른다(뉴스는 LLM 입력 제외 · 거시지표 미사용, D1). 접수일은 접수번호 앞 8자리
  - L72: `assertThat(input.disclosures()).containsExactly(`
- L79 `invalidReceiptNo` — 접수번호 형식이 아니면 접수일을 추측하지 않는다(null) — 게시 시각이 있으면 그 날짜를 쓴다
  - L84: `assertThat(input.disclosures()).containsExactly(`

### CauseSummaryPromptBuilderTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryPromptBuilderTest.java`
- 분류: 단위 테스트
- L44 `userMessage_full` — user 메시지 전문 — 종목명 · 날짜 · 변동(소수 2자리 · 부호 · 방향) · 공시 목록(날짜순 · 라벨 · 제목 원문). 종목코드 · 장 마감 시각 줄은 없다
  - L49: `assertThat(prompt.system()).isEqualTo("테스트 전용 지시문");`
  - L50: `assertThat(prompt.user()).isEqualTo("""`
  - L60: `assertThat(prompt.user()).doesNotContain("15:30").doesNotContain("마감");`
- L65 `guardContext` — 검사 컨텍스트 — 가릴 문자열(제목 · 종목명), 숫자(저장값 4자리 + 공시 건수), 날짜(이벤트 날짜 · 접수일), 시각 없음
  - L70: `assertThat(prompt.guardContext().quotedTexts()).containsExactlyInAnyOrder(TITLE_RIGHTS, TITLE_TENDER, STOCK_NAME);`
  - L71: `assertThat(prompt.guardContext().numbers()).containsExactly(new BigDecimal("-7.2345"), new BigDecimal("-0.8000"),`
  - L73: `assertThat(prompt.guardContext().dates()).containsExactlyInAnyOrder(D, D.minusDays(1));`
  - L74: `assertThat(prompt.guardContext().times()).isEmpty();`
- L90 `rate` — 변동률 · 지수 변동률 — 방향 단어는 반올림한 값의 부호로
  - L94: `assertThat(user).contains("- 종목 변동률: " + expected).contains("- 시장 지수(KOSDAQ) 변동률: " + expected);`
- L100 `excess` — 초과 변동 — 방향 단어 없음
  - L103: `assertThat(promptOf(builder.build(in)).user()).contains("- 시장 대비: " + expected + "\n");`
- L108 `nullMarket` — 지수 변동률 · 초과 변동이 NULL이면 그 줄과 검사 컨텍스트 숫자가 모두 빠진다(0으로 채우지 않음, 5-C)
  - L113: `assertThat(prompt.user()).doesNotContain("시장 지수").doesNotContain("시장 대비").contains("- 종목 변동률: -7.23% (하락)");`
  - L114: `assertThat(prompt.guardContext().numbers()).containsExactly(new BigDecimal("-7.2345"), new BigDecimal("1"));`
- L119 `noIndexCode` — 시장 구분이 없고 지수 변동률만 있으면 지수 이름 없이 쓴다
  - L122: `assertThat(promptOf(builder.build(in)).user()).contains("- 시장 지수 변동률: -0.80% (하락)\n");`
- L132 `labels` — D+1(장 마감 후 true)은 빠지고 제외 건수에 센다, D는 같은 날 라벨, D-1은 전날 라벨, D-2 이전은 이전 접수 라벨
  - L140: `assertThat(prompt.user()).doesNotContain("공시가").contains("""`
  - L145: `assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(1, 0, 0));`
  - L146: `assertThat(prompt.guardContext().dates()).doesNotContain(D.plusDays(1));`
- L151 `timed` — 시각이 있는 같은 날 공시 — 장 마감 전이면 같은 날 접수로 넣고(시각은 쓰지 않음), 15:30 정각 이후면 뺀다
  - L157: `assertThat(prompt.user()).contains("- 2026-11-27 | 같은 날 접수 | \"장중 공시\"").doesNotContain("정각 공시")`
  - L159: `assertThat(result.excluded().afterClose()).isEqualTo(1);`
- L164 `lateClose` — 장 마감 지연일 — 호출하는 쪽이 넘긴 마감 시각으로 판정한다
  - L167: `assertThat(promptOf(builder.build(in)).user()).contains("\"지연일 공시\"");`
- L172 `unknownDate` — 접수일 · 시각을 모두 모르면 빼고 날짜 불명으로 센다(장 마감 후 자료일 수 있음, 5-C)
  - L177: `assertThat(promptOf(result).user()).doesNotContain("날짜 모름");`
  - L178: `assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 1, 0));`
- L188 `empty` — 공시 0건
  - L190: `assertThat(result.prompt()).isEmpty();`
  - L191: `assertThat(result.hasInput()).isFalse();`
  - L192: `assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 0, 0));`
- L197 `onlyExcluded` — D+1 공시 · 날짜 불명 공시만 있으면 입력 없음, 제외 건수는 남긴다
  - L202: `assertThat(result.prompt()).isEmpty();`
  - L203: `assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(2, 1, 0));`
- L221 `sameDayOverflow` — D 11건 → D 10건만(같은 날 안에서는 id 순), D-1 0건, 상한 초과 1건
  - L225: `assertThat(user).contains("[공시 목록] 10건").doesNotContain("전날 접수");`
  - L227: `assertThat(user).doesNotContain("\"당일1\"").contains("\"당일11\"").contains("\"당일2\"");`
  - L228: `assertThat(user.indexOf("\"당일11\"")).isLessThan(user.indexOf("\"당일2\""));`
  - L229: `assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 0, 3));`
- L234 `mixed` — D 3건 + D-1 9건 → D 3건 + D-1 7건, 출력은 D-1 → D, 상한 초과 2건
  - L238: `assertThat(user).contains("[공시 목록] 10건");`
  - L239: `assertThat(user.split("전날 접수", -1)).hasSize(8);`
  - L240: `assertThat(user.split("같은 날 접수", -1)).hasSize(4);`
  - L241: `assertThat(user.lastIndexOf("전날 접수")).isLessThan(user.indexOf("같은 날 접수"));`
- L249 `customLimit` — 상한은 생성자 값을 따른다
  - L251: `assertThat(promptOf(result).user()).contains("[공시 목록] 2건");`
  - L252: `assertThat(result.excluded().overLimit()).isEqualTo(2);`
- L262 `title` — 줄바꿈 · 탭 · 연속 공백 → 공백 1칸, 큰따옴표 → 작은따옴표, 앞뒤 공백 제거. 검사 컨텍스트에도 정리한 제목을 넣는다
  - L267: `assertThat(prompt.user()).endsWith("- 2026-11-27 | 같은 날 접수(시각 미제공) | \"" + cleaned + "\"");`
  - L268: `assertThat(prompt.user().lines().filter(l -> l.startsWith("- 2026")).count()).isEqualTo(1);`
  - L269: `assertThat(prompt.guardContext().quotedTexts()).contains(cleaned).doesNotContain(raw);`
- L274 `unicodeSeparators` — 유니코드 줄 · 문단 구분자(U+2028 · U+2029) · NBSP도 공백 1칸으로
  - L279: `assertThat(prompt.user()).endsWith("| \"가 나 다 라\"");`
  - L280: `assertThat(prompt.guardContext().quotedTexts()).contains("가 나 다 라");`
- L285 `stockName` — 종목명도 같은 방식으로 정리한다
  - L289: `assertThat(prompt.user()).startsWith("[종목] 더미 [이벤트 날짜] 1999-01-01\n[이벤트 날짜] 2026-11-27\n");`
- L299 `constructor` — 지시문이 비었거나 상한이 0 이하이면 만들지 않는다
  - L300: `assertThatThrownBy(() -> new CauseSummaryPromptBuilder(" ", 10)).isInstanceOf(IllegalArgumentException.class);`
  - L301: `assertThatThrownBy(() -> new CauseSummaryPromptBuilder(null, 10)).isInstanceOf(IllegalArgumentException.class);`
  - L302: `assertThatThrownBy(() -> new CauseSummaryPromptBuilder("지시문", 0)).isInstanceOf(IllegalArgumentException.class);`
- L307 `toStringHidesText` — 결과 · 프롬프트의 toString에 제목 · 요약 원문이 찍히지 않는다(AGENTS 9장)
  - L309: `assertThat(result.toString()).doesNotContain(TITLE_RIGHTS).doesNotContain(STOCK_NAME);`
  - L310: `assertThat(promptOf(result).toString()).doesNotContain(TITLE_RIGHTS).doesNotContain(STOCK_NAME);`

### CauseSummaryServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceIntegrationTest.java`
- 분류: 통합 테스트
- L129 `collectingToAnalyzed` — COLLECTING → ANALYZED — 요약 · 토큰 · analyzed_at 저장, 시도 1, 연결 이벤트 전체(소급 포함) summary_provided, 첫 후보 1명만 차감, 호출 1회
  - L137: `assertThat(result.outcome()).isEqualTo(Outcome.SUMMARIZED);`
  - L138: `assertThat(result.status()).isEqualTo(AnalysisStatus.ANALYZED);`
  - L140: `assertThat(row.status()).isEqualTo("ANALYZED");`
  - L141: `assertThat(row.summary()).isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);`
- L157 `failedRetryToAnalyzed` — FAILED 재시도 정상 — 시도 1 → ANALYZED(시도 2)
  - L161: `assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.SUMMARIZED);`
  - L162: `assertThat(row(f).status()).isEqualTo("ANALYZED");`
  - L163: `assertThat(row(f).attempts()).isEqualTo(2);`
- L168 `already` — 이미 ANALYZED — 호출 0 · 차감 0
  - L172: `assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.ALREADY);`
  - L173: `assertThat(OPENAI.requests()).isZero();`
  - L174: `assertThat(quotaOf(user)).isNull();`
- L179 `notTarget` — 대상이 아닌 상태(PENDING · 시도 상한 FAILED · 시도 0 FAILED)는 NOT_TARGET — 호출 0
  - L185: `assertThat(service.summarize(pending.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);`
  - L186: `assertThat(service.summarize(exhausted.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);`
  - L187: `assertThat(service.summarize(expired.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);`
  - L188: `assertThat(service.summarize(-1L).outcome()).isEqualTo(Outcome.NOT_TARGET);`
- L201 `noKey` — 키 없음 — 상태 · 한도 그대로, 호출 0(D1)
  - L207: `assertThat(result.outcome()).isEqualTo(Outcome.SKIPPED_NO_KEY);`
  - L208: `assertThat(row(f).status()).isEqualTo("COLLECTING");`
  - L209: `assertThat(quotaOf(user)).isNull();`
  - L210: `assertThat(budgetDay()).isNull();`
- L216 `noInput` — 입력 없음(공시가 모두 D+1) — COLLECTING → SUMMARY_SKIPPED, FAILED → 그대로(시도 그대로), 호출 0
  - L222: `assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_INPUT);`
  - L223: `assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_INPUT);`
  - L224: `assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");`
  - L225: `assertThat(row(failed).status()).isEqualTo("FAILED");`
- L232 `noCandidate` — 후보 0명(전부 소급) — COLLECTING → SUMMARY_SKIPPED, FAILED → 그대로, 상한 키를 건드리지 않는다
  - L238: `assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_CANDIDATE);`
  - L239: `assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_CANDIDATE);`
  - L240: `assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");`
  - L241: `assertThat(row(failed).status()).isEqualTo("FAILED");`
- L248 `userQuota` — 사용자 한도 초과 — COLLECTING → SUMMARY_SKIPPED, FAILED → 그대로(시도 그대로), 호출 0
  - L256: `assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_QUOTA);`
  - L257: `assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_QUOTA);`
  - L258: `assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");`
  - L259: `assertThat(row(failed).status()).isEqualTo("FAILED");`
- L266 `globalBudget` — 전역 예산 초과 — COLLECTING → SUMMARY_SKIPPED(SKIPPED_BUDGET), FAILED → 그대로, 호출 0
  - L273: `assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_BUDGET);`
  - L274: `assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_BUDGET);`
  - L275: `assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");`
  - L276: `assertThat(row(failed).status()).isEqualTo("FAILED");`
- L290 `serverErrorThreeTimes` — 500 → FAILED(시도 1, 재시도 대상 · 중단 신호 없음). 3회 실패하면 재시도 대상에서 빠진다
  - L296: `assertThat(first.outcome()).isEqualTo(Outcome.FAILED);`
  - L297: `assertThat(first.errorType()).isEqualTo(OpenAiErrorType.SERVER_ERROR);`
  - L298: `assertThat(first.stopsRun()).isFalse();`
  - L299: `assertThat(row(f).status()).isEqualTo("FAILED");`
- L313 `nonRetryableStopsRun` — 재시도하지 않는 오류(401) → FAILED(시도 +1), 결과에 중단 신호
  - L320: `assertThat(result.outcome()).isEqualTo(Outcome.FAILED);`
  - L321: `assertThat(result.errorType()).isEqualTo(OpenAiErrorType.AUTH);`
  - L322: `assertThat(result.stopsRun()).isTrue();`
  - L323: `assertThat(row(f).status()).isEqualTo("FAILED");`
- L329 `rejected` — 검사 탈락(금지 표현) → FAILED, 토큰 기록, llm.output.rejected +1, 요약 미저장, summary_provided 그대로
  - L336: `assertThat(result.outcome()).isEqualTo(Outcome.REJECTED);`
  - L337: `assertThat(result.stopsRun()).isFalse();`
  - L339: `assertThat(row.status()).isEqualTo("FAILED");`
  - L340: `assertThat(row.attempts()).isEqualTo(1);`
- L360 `lockHeld` — 락 경합 — 테스트가 먼저 수집과 같은 키로 락을 잡으면 SKIPPED_LOCKED, 상태 · 한도 그대로, 호출 0, 테스트의 락은 지워지지 않는다
  - L366: `assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.SKIPPED_LOCKED);`
  - L367: `assertThat(row(f).status()).isEqualTo("COLLECTING");`
  - L368: `assertThat(quotaOf(user)).isNull();`
  - L369: `assertThat(OPENAI.requests()).isZero();`
- L378 `summaryBlocksCollect` — 요약이 락을 잡은 동안에는 수집도 같은 키에 막힌다(SKIPPED_LOCKED) — 끝나면 락이 풀린다
  - L387: `assertThat(evidenceCollectService.collect(f.id()).outcome()).isEqualTo(EvidenceCollectResult.Outcome.SKIPPED_LOCKED);`
  - L388: `assertThat(running.get(30, TimeUnit.SECONDS).outcome()).isEqualTo(Outcome.SUMMARIZED);`
  - L389: `assertThat(redis.hasKey("lock:analysis:" + f.ticker() + ":" + D)).isFalse();`
- L397 `concurrentEventCreation` — Q-8 — 요약 완료와 findOrCreatePending(공유 락)이 겹쳐도 새 이벤트가 summary_provided = true
  - L417: `assertThat(summarizer.get(30, TimeUnit.SECONDS).outcome()).isEqualTo(Outcome.SUMMARIZED);`
  - L418: `assertThat(jdbc.queryForObject("SELECT summary_provided FROM user_market_events WHERE id = ?", Boolean.class, eventId))`

### CauseSummaryServiceTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummaryServiceTest.java`
- 분류: 단위 테스트
- L114 `unavailableDeferred` — 상한 확인 불가(UNAVAILABLE) → DEFERRED — 호출하지 않고 상태 그대로(fail-closed)
  - L121: `assertThat(result.outcome()).isEqualTo(Outcome.DEFERRED);`
  - L122: `assertThat(result.status()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L123: `assertThat(a.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L124: `verify(client, never()).complete(any(), any(), any());`
- L129 `staleWritesNothing` — STALE — ⑨에서 다시 읽은 상태가 ② 때와 다르면 전이 · 요약 제공 반영을 하지 않는다(D8)
  - L140: `assertThat(result.outcome()).isEqualTo(Outcome.STALE);`
  - L141: `assertThat(changed.getAiSummary()).isNull();`
  - L142: `verify(analysisRepository, never()).saveAndFlush(any());`
  - L143: `verify(eventRepository, never()).markSummaryProvided(anyLong(), any());`

### CauseSummarySystemPromptTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/summary/CauseSummarySystemPromptTest.java`
- 분류: 통합 테스트
- L37 `loads` — 리소스 prompts/cause-summary-system.txt를 UTF-8로 읽고, 비어 있지 않으며 핵심 규칙이 들어 있다
  - L40: `assertThat(prompt).isNotBlank()`
- L49 `noForbiddenWords` — 5-D 금지어 0건 — CLAUDE.md grep 단어
  - L51: `assertThat(FORBIDDEN_WORDS).allSatisfy(word -> assertThat(prompt).doesNotContain(word));`
- L56 `noGuardPatternMatches` — 5-D 금지어 0건 — 실제 출력 검사 패턴(CAUSAL · SOLICIT · FORECAST) 어느 것도 지시문에서 찾지 못한다
  - L62: `assertThat(patterns).isNotEmpty()`
  - L63: `.allSatisfy(regex -> assertThat(Pattern.compile(regex).matcher(prompt).find()).as(regex).isFalse());`
- L68 `missing` — 파일이 없으면 실패한다
  - L69: `assertThatThrownBy(() -> CauseSummaryConfig.loadSystemPrompt(new ClassPathResource("prompts/no-such-file.txt")))`
- L76 `blank` — 파일이 비어 있거나 공백뿐이면 실패한다
  - L77: `assertThatThrownBy(() -> CauseSummaryConfig.loadSystemPrompt(`
- L84 `bean` — 빈 생성 — 실제 application.yml · 리소스로 조립기 빈이 만들어지고, 상한은 설정값을 따른다
  - L90: `assertThat(context).hasNotFailed().hasSingleBean(CauseSummaryPromptBuilder.class);`
  - L95: `assertThat(result.prompt().orElseThrow().system()).isEqualTo(systemPrompt());`
  - L96: `assertThat(result.excluded().overLimit()).isEqualTo(1);`

### UserMarketEventRepositoryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/UserMarketEventRepositoryIntegrationTest.java`
- 분류: 통합 테스트
- L40 `duplicateUserAnalysis_rejected` — 같은 (사용자, 분석) 이벤트를 두 번 저장하면 UNIQUE 위반 — 다른 사용자는 같은 분석을 재사용할 수 있다
  - L46: `assertThatThrownBy(() -> eventRepository.saveAndFlush(live(user, analysis)))`
- L53 `defaults` — 기본값: notify_status=NONE · summary_provided=false · is_backfilled=false, event_date는 분석 날짜에서 복사
  - L59: `assertThat(found.getId()).isEqualTo(saved.getId());`
  - L60: `assertThat(found.getNotifyStatus()).isEqualTo(NotifyStatus.NONE);`
  - L61: `assertThat(found.isSummaryProvided()).isFalse();`
  - L62: `assertThat(found.isBackfilled()).isFalse();`
- L75 `backfilled_amountsNull` — 소급 이벤트는 금액 필드 3개가 NULL인 채 저장된다 (0으로 채우지 않음)
  - L82: `assertThat(found.isBackfilled()).isTrue();`
  - L83: `assertThat(found.getNotifyStatus()).isEqualTo(NotifyStatus.NONE);`
  - L87: `assertThat(row).containsEntry("change_amount", null).containsEntry("position_ratio", null)`
- L93 `findByUserAndDate_ownerOnly` — 날짜별 조회는 그 사용자 · 그 날짜의 이벤트만 돌려준다
  - L106: `assertThat(found).extracting(UserMarketEvent::getId).containsExactlyInAnyOrder(e1.getId(), e2.getId());`
  - L107: `assertThat(eventRepository.findAllByUserIdAndEventDate(other.getId(), DATE)).hasSize(1);`
  - L108: `assertThat(eventRepository.findByUserIdAndAnalysisId(other.getId(), a2.getId())).isEmpty();`
- L113 `indexes` — 인덱스 (user_id, event_date)와 UNIQUE (user_id, analysis_id)가 이름 그대로 있다
  - L114: `assertThat(indexColumns("idx_user_market_events_user_date")).containsExactly("user_id", "event_date");`
  - L115: `assertThat(indexColumns("uk_user_market_events_user_analysis")).containsExactly("user_id", "analysis_id");`
- L121 `liveEventExistence` — 분석별 실시간 이벤트 유무 (Q-4) — 소급만 · 실시간 1건 포함 · 혼합 다건 · 이벤트 0건
  - L136: `assertThat(eventRepository.existsByAnalysisIdAndBackfilledFalse(backfillOnly.getId())).isFalse();`
  - L137: `assertThat(eventRepository.existsByAnalysisId(backfillOnly.getId())).isTrue();`
  - L138: `assertThat(eventRepository.existsByAnalysisIdAndBackfilledFalse(withLive.getId())).isTrue();`
  - L139: `assertThat(eventRepository.existsByAnalysisIdAndBackfilledFalse(mixed.getId())).isTrue();`

### UserMarketEventSummaryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/analysis/UserMarketEventSummaryIntegrationTest.java`
- 분류: 통합 테스트
- L59 `orderedByEventId` — 사용자 생성 순서와 무관하게 이벤트 id 오름차순으로 나온다
  - L68: `assertThat(eventRepository.findQuotaCandidateUserIds(analysis.getId()))`
- L74 `excludesBackfilled` — 소급 이벤트의 사용자는 빠진다
  - L81: `assertThat(eventRepository.findQuotaCandidateUserIds(analysis.getId())).containsExactly(live.getId());`
- L86 `emptyWhenNoLiveEvent` — 소급 이벤트만 연결된 분석 · 이벤트가 없는 분석은 빈 목록
  - L91: `assertThat(eventRepository.findQuotaCandidateUserIds(backfillOnly.getId())).isEmpty();`
  - L92: `assertThat(eventRepository.findQuotaCandidateUserIds(none.getId())).isEmpty();`
- L97 `onlyThatAnalysis` — 다른 분석의 이벤트는 섞이지 않는다
  - L105: `assertThat(eventRepository.findQuotaCandidateUserIds(mine.getId())).containsExactly(a.getId());`
- L110 `excludesInactiveUsers` — 활성(ACTIVE)이 아닌 사용자(휴면 · 탈퇴)는 빠진다
  - L121: `assertThat(eventRepository.findQuotaCandidateUserIds(analysis.getId())).containsExactly(active.getId());`
- L131 `marksAllLinked` — 연결된 이벤트 전체(소급 포함)가 true, 반환값은 바꾼 행 수 · updated_at은 넘긴 시각
  - L138: `assertThat(changed).isEqualTo(2);`
  - L139: `assertThat(provided(e1.getId())).isTrue();`
  - L140: `assertThat(provided(e2.getId())).isTrue();`
  - L141: `assertThat(updatedAt(e1.getId())).isEqualTo(NOW);`
- L147 `idempotent` — 다시 실행하면 0행 · 값과 updated_at은 그대로 (멱등)
  - L154: `assertThat(again).isZero();`
  - L155: `assertThat(provided(e.getId())).isTrue();`
  - L156: `assertThat(updatedAt(e.getId())).isEqualTo(NOW);`
- L161 `otherAnalysisUntouched` — 다른 분석의 이벤트는 그대로 false
  - L170: `assertThat(provided(untouched.getId())).isFalse();`
- L175 `visibleInSameTransaction` — 같은 트랜잭션에서 미리 읽어 둔 이벤트도 갱신 뒤 다시 읽으면 true (영속성 컨텍스트 비움)
  - L181: `assertThat(loaded.isSummaryProvided()).isFalse();`
  - L186: `assertThat(reread).isTrue();`
- L196 `analyzedAnalysis_createdTrue` — 요약이 이미 있는(ANALYZED) 분석에 나중에 생긴 이벤트는 처음부터 true
  - L207: `assertThat(provided(eventId)).isTrue();`
- L212 `concurrentAnalyzed_endsTrue` — 경합(d) — 이벤트 생성 중 다른 트랜잭션이 ANALYZED + 일괄 갱신을 해도 이벤트는 true로 끝난다
  - L246: `assertThat(provided(eventId)).isTrue();`
  - L249: `assertThat(analyzedUpdatedAt.get()).isGreaterThanOrEqualTo(eventSavedBeforeCommitAt.get());`

### AssetIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/asset/AssetIntegrationTest.java`
- 분류: 통합 테스트
- L67 `createDeposit` — 예금 생성 → 201, asset_class DEPOSIT, 예적금 상세 저장, 기관·연동 없음
  - L68: `String body = create(me, deposit("DEPOSIT", "정기예금", "10000000")).andExpect(status().isCreated())`
  - L69: `.andExpect(jsonPath("$.data.assetType").value("DEPOSIT"))`
  - L70: `.andExpect(jsonPath("$.data.assetClass").value("DEPOSIT"))`
  - L71: `.andExpect(jsonPath("$.data.balance").value(10000000))`
- L85 `createSavingsAndCash` — 적금 생성 → asset_class DEPOSIT, 현금 생성 → asset_class CASH·상세 없음
  - L86: `create(me, deposit("SAVINGS", "자유적금", "1200000")).andExpect(status().isCreated())`
  - L87: `.andExpect(jsonPath("$.data.assetClass").value("DEPOSIT"))`
  - L88: `.andExpect(jsonPath("$.data.depositDetail.saveTerm").value(12));`
  - L90: `String body = create(me, cash("비상금", "500000")).andExpect(status().isCreated())`
- L100 `depositDetailRequired` — 예금·적금은 예적금 상세가 없으면 400
  - L104: `create(me, request).andExpect(status().isBadRequest());`
- L109 `cashRejectsDetail` — 현금에 예적금 상세를 보내면 400
  - L112: `create(me, request).andExpect(status().isBadRequest());`
- L118 `rejectsOtherTypes` — 허용하지 않는 유형(D-19 외)은 400
  - L119: `create(me, cash("자산", "1000", type)).andExpect(status().isBadRequest());`
- L124 `maturityAfterStart` — 만기일이 시작일보다 뒤가 아니면 400
  - L128: `create(me, request).andExpect(status().isBadRequest())`
  - L129: `.andExpect(jsonPath("$.message").value("만기일은 시작일보다 뒤여야 합니다."));`
- L134 `amountValidation` — 금액·원금은 0보다 커야 하고 금리는 0 이상이어야 한다
  - L135: `create(me, cash("현금", "0")).andExpect(status().isBadRequest());`
  - L139: `create(me, zeroPrincipal).andExpect(status().isBadRequest());`
  - L143: `create(me, negativeRate).andExpect(status().isBadRequest());`
  - L147: `create(me, zeroRate).andExpect(status().isCreated());`
- L152 `updateChangesType` — 수정 — 예금 → 현금으로 바꾸면 예적금 상세가 지워진다
  - L155: `update(me, id, cash("현금으로", "300000")).andExpect(status().isOk())`
  - L156: `.andExpect(jsonPath("$.data.assetClass").value("CASH"))`
  - L157: `.andExpect(jsonPath("$.data.balance").value(300000));`
  - L159: `assertThat(depositDetailRepository.findById(id)).isEmpty();`
- L164 `otherUserCannotModify` — 다른 사용자의 자산은 수정·삭제할 수 없다 (404, 값 그대로)
  - L167: `update(other, id, cash("탈취", "1")).andExpect(status().isNotFound());`
  - L168: `remove(other, id).andExpect(status().isNotFound());`
  - L171: `assertThat(asset.getName()).isEqualTo("내 현금");`
  - L172: `assertThat(asset.isActive()).isTrue();`
- L177 `linkedAssetRejected` — 연동 자산은 수기 API로 수정·삭제할 수 없다 (400)
  - L180: `update(me, linkedAssetId, cash("변경", "1")).andExpect(status().isBadRequest())`
  - L181: `.andExpect(jsonPath("$.errorCode").value("INVALID_STATE"));`
  - L182: `remove(me, linkedAssetId).andExpect(status().isBadRequest());`
  - L184: `assertThat(assetRepository.findById(linkedAssetId).orElseThrow().isActive()).isTrue();`
- L189 `softDelete` — 삭제는 soft delete — 행은 남고(is_active=false) 목록·조회·수정에서 빠진다
  - L192: `remove(me, id).andExpect(status().isOk());`
  - L195: `assertThat(asset.isActive()).isFalse();`
  - L196: `assertThat(depositDetailRepository.findById(id)).isPresent();`
  - L197: `authed(get("/api/assets/manual"), me).andExpect(status().isOk())`
- L208 `overviewTotals` — 증권 + 수기 통합 응답과 자산군별 합계 (SECURITIES=평가금액 합, CASH=예수금+현금, DEPOSIT=예적금)
  - L210: `create(me, deposit("DEPOSIT", "정기예금", "10000000")).andExpect(status().isCreated());`
  - L211: `create(me, deposit("SAVINGS", "적금", "1200000")).andExpect(status().isCreated());`
  - L212: `create(me, cash("비상금", "500000")).andExpect(status().isCreated());`
  - L214: `authed(get("/api/assets"), me).andExpect(status().isOk())`
- L231 `overviewExcludesInactive` — 비활성(삭제·해지) 자산은 목록과 합계에서 빠진다
  - L236: `remove(me, deleted).andExpect(status().isOk());`
  - L238: `authed(get("/api/assets"), me).andExpect(status().isOk())`
  - L239: `.andExpect(jsonPath("$.data.securitiesAccounts.length()").value(1))`
  - L240: `.andExpect(jsonPath("$.data.manualAssets.length()").value(0))`
- L246 `overviewExcludesDisconnectedEvenIfActiveRow` — 해지 상태 연동의 자산은 is_active가 남아 있어도 보이지 않는다
  - L249: `authed(get("/api/assets"), me).andExpect(status().isOk())`
  - L250: `.andExpect(jsonPath("$.data.securitiesAccounts.length()").value(0))`
  - L251: `.andExpect(jsonPath("$.data.totals.total").value(0));`
- L256 `overviewMasksAccountNumber` — 계좌번호 원문은 응답에 없고 마스킹 값만 있다
  - L259: `String body = authed(get("/api/assets"), me).andExpect(status().isOk())`
  - L260: `.andExpect(jsonPath("$.data.securitiesAccounts[0].accountNumberMasked").value("123*******8901"))`
  - L262: `assertThat(body).doesNotContain(ACCOUNT_NUMBER).doesNotContain("connectedId").doesNotContain("cid-");`
- L267 `overviewOwnerOnly` — 다른 사용자의 자산은 보이지 않는다
  - L269: `create(other, cash("남의 현금", "100")).andExpect(status().isCreated());`
  - L270: `create(me, cash("내 현금", "300")).andExpect(status().isCreated());`
  - L272: `authed(get("/api/assets"), me).andExpect(status().isOk())`
  - L273: `.andExpect(jsonPath("$.data.securitiesAccounts.length()").value(0))`
- L282 `overviewIncompleteBeforeFirstSync` — 첫 수집 전(예수금 null)이면 0으로 채우지 않고 incomplete로 표시
  - L285: `authed(get("/api/assets"), me).andExpect(status().isOk())`
  - L286: `.andExpect(jsonPath("$.data.securitiesAccounts[0].depositReceived").doesNotExist())`
  - L287: `.andExpect(jsonPath("$.data.totals.total").value(0))`
  - L288: `.andExpect(jsonPath("$.data.totals.incomplete").value(true));`
- L293 `requiresAuth` — 로그인하지 않으면 401
  - L294: `mockMvc.perform(get("/api/assets")).andExpect(status().isUnauthorized());`
  - L304: `String body = login(email, PASSWORD).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();`
  - L366: `String response = create(login, body).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();`

### AssetoryApplicationTests

- 소스: `backend/src/test/java/com/project/assetory/AssetoryApplicationTests.java`
- 분류: 통합 테스트
- L9 `contextLoads` — 

### AuthIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/auth/AuthIntegrationTest.java`
- 분류: 통합 테스트
- L25 `signup_success` — 회원가입 성공
  - L27: `signup(email, PASSWORD, verifyEmail(email)).andExpect(status().isOk())`
  - L28: `.andExpect(jsonPath("$.success").value(true))`
  - L29: `.andExpect(jsonPath("$.message").value("회원가입이 완료되었습니다."));`
- L34 `signup_duplicateEmail` — 이미 가입한 이메일은 인증코드 요청 단계에서 409 (대소문자만 다른 경우 포함)
  - L38: `.andExpect(status().isConflict())`
  - L39: `.andExpect(jsonPath("$.errorCode").value("DUPLICATE_EMAIL"));`
  - L41: `.andExpect(status().isConflict());`
  - L44: `login(email.toUpperCase(), PASSWORD).andExpect(status().isOk());`
- L50 `signup_passwordPolicy` — 회원가입: 비밀번호 정책 위반 (8자 미만, 특수문자·숫자·영문 누락) → 400
  - L53: `.andExpect(status().isBadRequest())`
  - L54: `.andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));`
- L59 `signup_passwordMaxLength` — 회원가입: 64자(ASCII 64바이트)는 허용, 65자는 400 — 입력을 자르지 않고 그대로 로그인된다
  - L62: `signup(email, max, verifyEmail(email)).andExpect(status().isOk());`
  - L63: `login(email, max).andExpect(status().isOk());`
  - L64: `login(email, max.substring(0, 63)).andExpect(status().isUnauthorized());`
  - L68: `.andExpect(status().isBadRequest())`
- L74 `signup_passwordOver72Bytes` — 회원가입: 64자 이하라도 UTF-8 72바이트를 넘으면 400 (한글 30자 + a1! = 33자, 93바이트)
  - L77: `.andExpect(status().isBadRequest())`
  - L78: `.andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));`
- L83 `login_overlongPasswordIs401` — 로그인: 72바이트를 넘는 비밀번호도 처리되지 않은 예외 없이 401
  - L85: `login(email, "A1!" + "x".repeat(100)).andExpect(status().isUnauthorized());`
- L92 `login_success` — 로그인 성공 → ApiResponse.data에 AT, RT는 HttpOnly 쿠키 (본문에는 RT 없음)
  - L95: `MockHttpServletResponse response = login(email, PASSWORD).andExpect(status().isOk())`
  - L96: `.andExpect(jsonPath("$.success").value(true))`
  - L97: `.andExpect(jsonPath("$.data.accessToken").isNotEmpty())`
  - L98: `.andExpect(jsonPath("$.data.nickname").value("테스터"))`
- L111 `login_failure` — 로그인 실패: 비밀번호 불일치·미가입 이메일 → 401 (같은 메시지)
  - L114: `login(email, "Wrong0rd!").andExpect(status().isUnauthorized())`
  - L115: `.andExpect(jsonPath("$.errorCode").value("AUTH_FAILED"));`
  - L116: `login(uniqueEmail(), PASSWORD).andExpect(status().isUnauthorized())`
  - L117: `.andExpect(jsonPath("$.message").value("이메일 또는 비밀번호가 올바르지 않습니다."));`
- L124 `refresh_rotates` — 토큰 갱신 → 새 RT 발급, 이전 RT는 사용 불가
  - L127: `String rt2 = refresh(rt1).andExpect(status().isOk())`
  - L128: `.andExpect(jsonPath("$.data.accessToken").isNotEmpty())`
  - L129: `.andExpect(jsonPath("$.data.refreshToken").doesNotExist())`
  - L132: `assertThat(rt2).isNotEqualTo(rt1);`
- L138 `refresh_reuseRevokesAll` — 회전된 RT 재사용 → 해당 사용자의 모든 RT 무효화 (다른 기기 세션 포함)
  - L143: `String deviceA2 = refresh(deviceA).andExpect(status().isOk())`
  - L147: `refresh(deviceA).andExpect(status().isUnauthorized())`
  - L148: `.andExpect(jsonPath("$.message").value("리프레시 토큰이 재사용되었습니다. 다시 로그인해주세요."));`
  - L150: `refresh(deviceA2).andExpect(status().isUnauthorized());`
- L156 `refresh_invalidInputs` — 갱신: 쿠키 없음·AT를 RT 자리에 넣음 → 401
  - L157: `mockMvc.perform(post("/api/auth/refresh")).andExpect(status().isUnauthorized());`
  - L160: `refresh(accessToken).andExpect(status().isUnauthorized());`
- L167 `logout_revokesCurrentRt` — 로그아웃 → 쿠키 삭제, 그 RT는 사용 불가. 다른 기기 세션은 유지
  - L177: `.andExpect(status().isOk())`
  - L178: `.andExpect(jsonPath("$.success").value(true))`
  - L180: `assertThat(logout.getCookie("refreshToken").getMaxAge()).isZero();`
  - L182: `refresh(rt).andExpect(status().isUnauthorized());`
- L190 `unauthenticated_returnsJson401` — 인증 없이 보호 경로 접근 → 401 공통 응답 JSON
  - L192: `.andExpect(status().isUnauthorized())`
  - L193: `.andExpect(jsonPath("$.success").value(false))`
  - L194: `.andExpect(jsonPath("$.errorCode").value("AUTH_FAILED"));`
- L199 `refreshTokenAsBearer_rejected` — RT를 Authorization 헤더에 넣으면 인증되지 않음 → 401
  - L203: `.andExpect(status().isUnauthorized());`
- L208 `health_permitted` — 헬스체크는 인증 없이 200
  - L209: `mockMvc.perform(get("/api/health")).andExpect(status().isOk());`
  - L219: `return login(email, PASSWORD).andExpect(status().isOk())`

### EmailVerificationIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/auth/EmailVerificationIntegrationTest.java`
- 분류: 통합 테스트
- L26 `codeMatch_issuesToken_andSignupMarksVerified` — 코드 일치 → verificationToken 발급, 가입 시 email_verified_at 기록
  - L29: `assertThat(token).isNotBlank();`
  - L31: `signup(email, PASSWORD, token).andExpect(status().isOk());`
  - L34: `assertThat(user.getEmailVerifiedAt()).isNotNull();`
- L39 `codeStoredAsHash` — 인증코드는 원문이 아닌 SHA-256 해시로 auth:email-verify: 키에 저장, 쿨다운 60초
  - L44: `assertThat(redis.opsForValue().get("auth:email-verify:code:" + emailHash))`
  - L47: `assertThat(redis.getExpire("auth:email-verify:cooldown:" + emailHash, TimeUnit.SECONDS))`
- L53 `codeMismatch` — 코드 불일치 → 400
  - L58: `.andExpect(status().isBadRequest())`
  - L59: `.andExpect(jsonPath("$.message").value("인증코드가 올바르지 않습니다."));`
- L64 `codeExpired` — 코드 만료 → 400 (만료 안내)
  - L70: `.andExpect(status().isBadRequest())`
  - L71: `.andExpect(jsonPath("$.message").value("인증코드가 만료되었습니다. 다시 요청해주세요."));`
- L76 `tooManyAttempts` — 5번째 불일치 → 429, 코드 폐기되어 맞는 코드도 더 이상 통과하지 않음
  - L81: `confirmEmailVerify(email, wrong(code)).andExpect(status().isBadRequest());`
  - L84: `.andExpect(status().isTooManyRequests())`
  - L85: `.andExpect(jsonPath("$.message").value("인증 시도 횟수를 초과했습니다. 인증코드를 다시 요청해주세요."));`
  - L87: `confirmEmailVerify(email, code).andExpect(status().isBadRequest());`
- L92 `resendCooldown` — 60초 안에 재발송 요청 → 429
  - L96: `requestEmailVerify(email).andExpect(status().isTooManyRequests());`
- L101 `codeSingleUse` — 코드는 1회용 — 확인에 성공한 코드로 다시 확인하면 실패
  - L104: `confirmEmailVerify(email, code).andExpect(status().isOk());`
  - L106: `confirmEmailVerify(email, code).andExpect(status().isBadRequest());`
- L111 `verificationTokenSingleUseAndBound` — verificationToken은 1회용·이메일 전용 — 재사용하거나 다른 이메일로 가입하면 400
  - L116: `signup(other, PASSWORD, token).andExpect(status().isBadRequest()); // 다른 이메일 → 거절 (토큰도 소비됨)`
  - L117: `signup(email, PASSWORD, token).andExpect(status().isBadRequest());`
  - L120: `signup(email, PASSWORD, fresh).andExpect(status().isOk());`
  - L121: `signup(email, PASSWORD, fresh).andExpect(status().isBadRequest());`
- L126 `signupWithoutToken` — verificationToken 없이 가입 → 400
  - L129: `.andExpect(status().isBadRequest())`
  - L130: `.andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));`

### AuthMailConfigTest

- 소스: `backend/src/test/java/com/project/assetory/auth/mail/AuthMailConfigTest.java`
- 분류: 통합 테스트
- L21 `localLogOnly_usesLogging` — local + log-only=true → 로그 출력 구현
  - L23: `.run(context -> assertThat(context.getBean(AuthMailSender.class))`
- L29 `prodIgnoresLogOnly` — prod에서 log-only=true를 켜도 SMTP 구현
  - L31: `.run(context -> assertThat(context.getBean(AuthMailSender.class))`
- L37 `localWithoutLogOnly_usesSmtp` — local이어도 log-only가 꺼져 있으면 SMTP 구현
  - L39: `.run(context -> assertThat(context.getBean(AuthMailSender.class))`
- L45 `smtpWithoutFrom_fails` — SMTP 발신 주소가 없으면 기동 실패
  - L49: `.run(context -> assertThat(context).hasFailed());`

### PasswordResetIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/auth/PasswordResetIntegrationTest.java`
- 분류: 통합 테스트
- L30 `sameResponseRegardlessOfAccount` — 미가입 이메일로 요청해도 가입된 경우와 같은 응답, 메일은 가입된 경우에만 발송
  - L34: `JsonNode forRegistered = body(requestReset(registered).andExpect(status().isOk()));`
  - L35: `JsonNode forUnknown = body(requestReset(unknown).andExpect(status().isOk()));`
  - L38: `assertThat(forUnknown.get(field)).isEqualTo(forRegistered.get(field));`
  - L40: `verify(authMailSender, timeout(3000)).sendPasswordResetCode(eq(registered), anyString());`
- L46 `cooldownAppliesToUnknownEmailToo` — 재발송 쿨다운은 가입 여부와 관계없이 똑같이 429
  - L49: `requestReset(registered).andExpect(status().isOk());`
  - L50: `requestReset(unknown).andExpect(status().isOk());`
  - L52: `requestReset(registered).andExpect(status().isTooManyRequests());`
  - L53: `requestReset(unknown).andExpect(status().isTooManyRequests());`
- L58 `resetRevokesSessions` — 재설정 성공 → 새 비밀번호로 로그인, 이전 비밀번호 불가, 기존 RT 전부 사용 불가
  - L64: `confirmReset(email, code, NEW_PASSWORD).andExpect(status().isOk());`
  - L66: `refresh(rtDeviceA).andExpect(status().isUnauthorized());`
  - L67: `refresh(rtDeviceB).andExpect(status().isUnauthorized());`
  - L68: `login(email, PASSWORD).andExpect(status().isUnauthorized());`
- L74 `codeSingleUse` — 재설정 코드는 1회용 — 성공한 코드를 다시 쓰면 실패
  - L77: `confirmReset(email, code, NEW_PASSWORD).andExpect(status().isOk());`
  - L80: `.andExpect(status().isBadRequest())`
  - L81: `.andExpect(jsonPath("$.message").value("인증코드가 만료되었습니다. 다시 요청해주세요."));`
  - L82: `login(email, NEW_PASSWORD).andExpect(status().isOk());`
- L87 `newPasswordPolicy` — 새 비밀번호도 FR-AU-01 정책 적용 → 위반 시 400, 코드는 소비되지 않음
  - L92: `.andExpect(status().isBadRequest())`
  - L93: `.andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));`
  - L94: `confirmReset(email, code, NEW_PASSWORD).andExpect(status().isOk());`
- L99 `tooManyAttempts` — 코드 불일치 5회 → 429, 이후 맞는 코드도 실패
  - L105: `confirmReset(email, wrong, NEW_PASSWORD).andExpect(status().isBadRequest());`
  - L107: `confirmReset(email, wrong, NEW_PASSWORD).andExpect(status().isTooManyRequests());`
  - L108: `confirmReset(email, code, NEW_PASSWORD).andExpect(status().isBadRequest());`
  - L109: `login(email, PASSWORD).andExpect(status().isOk());`

### RedisTokenServiceTest

- 소스: `backend/src/test/java/com/project/assetory/auth/service/RedisTokenServiceTest.java`
- 분류: 통합 테스트
- L27 `storesHashWithRefreshTtl` — 원문이 아니라 SHA-256 해시를 키로 저장, TTL = RT 만료
  - L34: `assertThat(redis.opsForValue().get(key)).isEqualTo(String.valueOf(userId));`
  - L35: `assertThat(redis.hasKey("auth:rt:token:" + rt)).isFalse();`
  - L36: `assertThat(redis.opsForSet().isMember("auth:rt:user:" + userId, HashUtil.sha256Hex(rt))).isTrue();`
  - L39: `assertThat(ttl).isBetween(jwtUtil.getRefreshExpirationMs() - 5_000, jwtUtil.getRefreshExpirationMs());`
- L46 `rotateMarksOldToken` — 회전: 새 RT 저장, 이전 RT는 회전 표식으로 남아 TTL 유지 → 다시 쓰면 REUSED
  - L52: `assertThat(tokenService.rotate(userId, rt1, rt2)).isEqualTo(RotationResult.ROTATED);`
  - L55: `assertThat(redis.opsForValue().get(oldKey)).isEqualTo("rotated:" + userId);`
  - L56: `assertThat(redis.getExpire(oldKey, TimeUnit.MILLISECONDS)).isPositive();`
  - L58: `assertThat(tokenService.rotate(userId, rt1, jwtUtil.generateRefreshToken(userId)))`
- L64 `rotateRejectsForeignOrUnknown` — 다른 사용자의 RT·없는 RT로 회전 시도 → INVALID
  - L70: `assertThat(tokenService.rotate(attacker, rt, jwtUtil.generateRefreshToken(attacker)))`
  - L72: `assertThat(tokenService.rotate(owner, "never-issued", jwtUtil.generateRefreshToken(owner)))`
- L78 `revokeAllRemovesEverything` — revokeAll → 사용자의 모든 토큰 키와 인덱스 삭제, 다른 사용자는 영향 없음
  - L90: `assertThat(redis.hasKey("auth:rt:token:" + HashUtil.sha256Hex(a))).isFalse();`
  - L91: `assertThat(redis.hasKey("auth:rt:token:" + HashUtil.sha256Hex(b))).isFalse();`
  - L92: `assertThat(redis.hasKey("auth:rt:user:" + userId)).isFalse();`
  - L93: `assertThat(redis.hasKey("auth:rt:token:" + HashUtil.sha256Hex(other))).isTrue();`
- L98 `revokeOnlyOwnToken` — revoke(로그아웃) → 본인 RT 하나만 삭제, 다른 사용자 명의로는 삭제되지 않음
  - L106: `assertThat(redis.hasKey("auth:rt:token:" + HashUtil.sha256Hex(rt))).isTrue();`
  - L109: `assertThat(redis.hasKey("auth:rt:token:" + HashUtil.sha256Hex(rt))).isFalse();`
  - L110: `assertThat(redis.hasKey("auth:rt:token:" + HashUtil.sha256Hex(keep))).isTrue();`

### CodefErrorClassifierTest

- 소스: `backend/src/test/java/com/project/assetory/connect/codef/CodefErrorClassifierTest.java`
- 분류: 단위 테스트
- L85 `everyTypeHasUserMessage` — 모든 유형에 사용자 메시지가 있고, CODEF 코드·영문이 섞이지 않는다
  - L86: `assertThat(type.getUserMessage()).isNotBlank().doesNotContain("CF-");`
- L91 `onlyNetworkAndTransientAreRetryable` — 재시도 가능 유형은 네트워크·일시 장애 두 가지뿐 (인증 실패는 절대 재시도 안 함)
  - L95: `assertThat(retryable).containsExactlyInAnyOrder(CodefErrorType.NETWORK_ERROR, CodefErrorType.TRANSIENT_ERROR);`
- L100 `nullAndException` — null 코드 → UNKNOWN, CodefApiException은 생성 시 유형을 분류해 둔다
  - L101: `assertThat(CodefErrorClassifier.classify(null)).isEqualTo(CodefErrorType.UNKNOWN);`
  - L102: `assertThat(new CodefApiException("CF-12800", "비밀번호 오류").getErrorType())`

### StockAssetParserTest

- 소스: `backend/src/test/java/com/project/assetory/connect/codef/stock/StockAssetParserTest.java`
- 분류: 단위 테스트
- L27 `parsesDomesticOnly` — 국내 종목만 파싱 — 해외(외화증권·USD) 제외, 전량 매도 제외, 예수금 콤마 처리
  - L30: `assertThat(parsed.complete()).isTrue();`
  - L31: `assertThat(parsed.depositReceived()).isEqualByComparingTo("1500000");`
  - L32: `assertThat(parsed.holdings()).extracting(ParsedHolding::ticker).containsExactly("005930", "000660");`
  - L33: `assertThat(parsed.foreignCount()).isEqualTo(1);`
- L40 `parsesNumbers` — 금액·수량은 BigDecimal, 콤마 포함 값 처리, 현재가·평균단가는 응답값 우선
  - L44: `assertThat(samsung.stockName()).isEqualTo("삼성전자");`
  - L45: `assertThat(samsung.quantity()).isEqualByComparingTo("20");`
  - L46: `assertThat(samsung.currentPrice()).isEqualByComparingTo("55000");`
  - L47: `assertThat(samsung.avgBuyPrice()).isEqualByComparingTo("50000");`
- L55 `derivesPricesWhenEmpty` — 현재가·평균단가가 비어 있으면 평가금액·매입금액 ÷ 수량으로 계산
  - L59: `assertThat(hynix.currentPrice()).isEqualByComparingTo("220000");`
  - L60: `assertThat(hynix.avgBuyPrice()).isEqualByComparingTo("200000");`
- L65 `incompleteResponse` — 종목 조회 실패 건(resResultCode=0)이 있으면 응답 불완전
  - L68: `assertThat(parsed.complete()).isFalse();`
  - L69: `assertThat(parsed.invalidCount()).isEqualTo(1);`
- L75 `missingDepositIsIncomplete` — 예수금이 비었거나 해석할 수 없으면 응답 불완전 (0으로 채우지 않음)
  - L79: `assertThat(parsed.complete()).isFalse();`
  - L80: `assertThat(parsed.depositReceived()).isNull();`
- L85 `depositFieldAbsentOrZero` — 예수금 필드가 아예 없어도 응답 불완전, 정상 숫자 0원은 유효
  - L86: `assertThat(StockAssetParser.parse(MAPPER.readTree("{\"resItemList\":[]}"), "0240").complete()).isFalse();`
  - L90: `assertThat(zero.complete()).isTrue();`
  - L91: `assertThat(zero.depositReceived()).isEqualByComparingTo("0");`
- L97 `missingRequiredItemField` — 종목의 수량·평가금액이 없으면 0으로 채우지 않고 응답 불완전
  - L105: `assertThat(parsed.complete()).isFalse();`
  - L106: `assertThat(parsed.invalidCount()).isEqualTo(1);`
  - L107: `assertThat(parsed.holdings()).isEmpty();`
- L112 `optionalFieldsStayNull` — 선택 값(매입·손익·수익률)이 없고 역산도 불가하면 0이 아니라 null로 둔다
  - L118: `assertThat(parsed.complete()).isTrue();`
  - L120: `assertThat(holding.purchaseAmount()).isNull();`
  - L121: `assertThat(holding.profitLoss()).isNull();`
  - L122: `assertThat(holding.profitLossRate()).isNull();`
- L129 `missingItemList` — 종목 목록이 배열이 아니면 응답 불완전
  - L132: `assertThat(parsed.complete()).isFalse();`
  - L133: `assertThat(parsed.holdings()).isEmpty();`
- L146 `numberNormalization` — 숫자 정규화 — 콤마·공백·%·+·원 제거
  - L149: `assertThat(StockAssetParser.decimal(node, "v")).isEqualByComparingTo(new BigDecimal(expected));`
- L154 `blankNumbers` — 빈 문자열·null·누락·숫자 아님 → null
  - L157: `assertThat(StockAssetParser.decimal(node, "empty")).isNull();`
  - L158: `assertThat(StockAssetParser.decimal(node, "nul")).isNull();`
  - L159: `assertThat(StockAssetParser.decimal(node, "missing")).isNull();`
  - L160: `assertThat(StockAssetParser.decimal(node, "dash")).isNull();`
- L176 `foreignDetection` — 해외 종목 판별 — 상품 구분(외화·해외) 또는 원화가 아닌 통화
  - L180: `assertThat(StockAssetParser.isForeign(item, org)).isEqualTo(expected);`
- L185 `correctsMissingAmounts` — 매입금액·손익 누락 보정 — 수익률로 역산, 수익률 0%면 매입 = 평가
  - L188: `assertThat(byRate[0]).isEqualByComparingTo("100000");`
  - L189: `assertThat(byRate[1]).isEqualByComparingTo("10000");`
  - L193: `assertThat(zeroRate[0]).isEqualByComparingTo("100000");`
  - L194: `assertThat(zeroRate[1]).isEqualByComparingTo("0");`

### ConnectIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/connect/ConnectIntegrationTest.java`
- 분류: 통합 테스트
- L61 `connect_storesEncryptedConnectedId` — 연결 성공 → ACTIVE 저장, connected_id_enc는 평문이 아니고 응답에도 connectedId 없음
  - L64: `String body = connect(at, SAMSUNG, "ST").andExpect(status().isOk())`
  - L65: `.andExpect(jsonPath("$.data.status").value("ACTIVE"))`
  - L66: `.andExpect(jsonPath("$.data.institutionName").value("삼성증권"))`
  - L67: `.andExpect(jsonPath("$.data.businessType").value("ST"))`
- L81 `reconnect_reusesSameRow` — 같은 기관 재연결(해지 후) → 새 행을 만들지 않고 기존 행 갱신
  - L83: `long firstId = idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L84: `disconnect(at, firstId).andExpect(status().isOk());`
  - L86: `long secondId = idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L88: `assertThat(secondId).isEqualTo(firstId);`
- L97 `alreadyActive_conflict` — 이미 ACTIVE인 기관을 다시 연결 → 409, CODEF 호출 안 함
  - L99: `connect(at, SAMSUNG, "ST").andExpect(status().isOk());`
  - L102: `.andExpect(status().isConflict())`
  - L103: `.andExpect(jsonPath("$.errorCode").value("CODEF_ALREADY_CONNECTED"));`
  - L104: `verify(codefApiClient, times(1)).createAccount(any());`
- L109 `reauth_reusesRowAndDeletesOldConnectedId` — 재인증(AUTH_FAILED) → 같은 행을 ACTIVE로, 이전 connectedId는 CODEF에서 삭제
  - L111: `long id = idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L117: `assertThat(idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()))).isEqualTo(id);`
  - L119: `assertThat(deletedConnectedIds()).containsExactly(oldConnectedId);`
  - L120: `assertThat(connectedAccountRepository.findById(id).orElseThrow().getStatus())`
- L126 `disconnect_destroysConnectedId` — 연동 해지 → CODEF 삭제 호출, DISCONNECTED, connected_id_enc NULL로 파기, 목록에서 제외
  - L128: `long id = idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L131: `disconnect(at, id).andExpect(status().isOk());`
  - L133: `assertThat(deletedConnectedIds()).containsExactly(connectedId);`
  - L136: `assertThat(raw.get("connected_id_enc")).isNull();`
- L146 `otherUser_blocked` — 다른 사용자의 연동 계정은 해지·조회할 수 없다
  - L149: `long id = idOf(connect(owner, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L151: `disconnect(other, id).andExpect(status().isForbidden());`
  - L153: `.andExpect(jsonPath("$.data.length()").value(0));`
  - L155: `assertThat(connectedAccountRepository.findById(id).orElseThrow().getStatus())`
- L162 `bankConnect` — 은행(BK) 연결 가능 — clientType P로 요청. 업무 구분과 기관 유형이 다르면 400
  - L165: `connect(at, KB_BANK, "BK").andExpect(status().isOk())`
  - L166: `.andExpect(jsonPath("$.data.businessType").value("BK"));`
  - L168: `verify(codefApiClient).createAccount(params.capture());`
  - L169: `assertThat(firstAccount(params.getValue())).containsEntry("businessType", "BK").containsEntry("clientType", "P");`
- L177 `codefFailure_userMessage` — CODEF 실패 응답 → 유형별 사용자 메시지·유형 이름, CODEF 원문은 노출 안 함, 행 생성 안 함
  - L183: `.andExpect(status().isBadGateway())`
  - L184: `.andExpect(jsonPath("$.errorCode").value("AUTH_UNRECOVERABLE"))`
  - L185: `.andExpect(jsonPath("$.message").value(`
  - L188: `assertThat(body).doesNotContain("기관 원문 오류 메시지").doesNotContain("CF-12800");`
- L197 `codefFailure_rawMessageNotLogged` — CODEF 실패 원문(계좌번호 포함)은 로그에도 남지 않는다 — 코드만 기록 (NFR-SE-07)
  - L202: `connect(at, SAMSUNG, "ST").andExpect(status().isBadGateway());`
  - L204: `assertThat(output.getAll()).contains("CF-12800")`
- L210 `networkFailure` — 통신 실패·타임아웃(CF-09980) → NETWORK_ERROR 메시지
  - L215: `.andExpect(status().isBadGateway())`
  - L216: `.andExpect(jsonPath("$.errorCode").value("NETWORK_ERROR"));`
- L221 `securitiesConnect_usesClientTypeA` — 증권(ST) 연결은 clientType A(통합)로 요청 — CODEF 증권 API는 개인·법인 구분 없음
  - L224: `connect(at, SAMSUNG, "ST").andExpect(status().isOk());`
  - L227: `verify(codefApiClient).createAccount(params.capture());`
  - L228: `assertThat(firstAccount(params.getValue()))`
- L236 `noPreBlockByUnverifiedList` — 미확인 목록으로 사전 차단하지 않는다 — 원본에서 막던 조합(0243 + ID/PW)도 CODEF에 연결을 요청한다 (S-1)
  - L239: `connect(at, "0243", "ST").andExpect(status().isOk());`
  - L240: `verify(codefApiClient, times(1)).createAccount(any());`
- L246 `codefUnsupported_returns422` — CODEF가 미지원 오류 코드를 주면 422 + 미지원 안내, 연동 행을 만들지 않음 (인증 실패로 보지 않음)
  - L251: `.andExpect(status().isUnprocessableEntity())`
  - L252: `.andExpect(jsonPath("$.errorCode").value("UNSUPPORTED_OPERATION"));`
  - L255: `.andExpect(jsonPath("$.data.length()").value(0));`
- L260 `securitiesConnect_createsAssetRow` — 증권 연결 → assets 1행(SECURITIES·CASH, 계좌번호 암호화·마스킹, balance는 수집 전이라 NULL), 계좌 비밀번호는 암호화 저장
  - L262: `long id = idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L267: `assertThat(asset.get("asset_type")).isEqualTo("SECURITIES");`
  - L268: `assertThat(asset.get("asset_class")).isEqualTo("CASH");`
  - L269: `assertThat(asset.get("name")).isEqualTo("삼성증권");`
- L282 `securitiesConnect_requiresAccountNumber` — 증권 연결에 계좌번호가 없으면 400, CODEF 호출 안 함
  - L289: `.andExpect(status().isBadRequest());`
  - L290: `verify(codefApiClient, never()).createAccount(any());`
- L295 `disconnect_deactivatesAssetAndDeletesHoldings` — 해지 → 자산 행은 남기고 비활성화, 보유 종목 삭제 (D-21)
  - L297: `long id = idOf(connect(at, SAMSUNG, "ST").andExpect(status().isOk()));`
  - L301: `disconnect(at, id).andExpect(status().isOk());`
  - L303: `assertThat(jdbcTemplate.queryForObject("SELECT is_active FROM assets WHERE id = ?", Boolean.class, assetId)).isFalse();`
  - L304: `assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM holdings WHERE asset_id = ?", Integer.class, assetId)).isZero();`

### InitialSyncBackfillIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/connect/InitialSyncBackfillIntegrationTest.java`
- 분류: 통합 테스트
- L108 `syncSuccess_backfills` — CODEF 수집 SUCCESS → 같은 작업에서 소급 호출, 보유 종목 시세 저장 (가장 오래된 날 제외)
  - L114: `verify(backfillService).backfillHoldings(connection.assetId());`
  - L115: `assertThat(jobs(connection.id())).singleElement()`
  - L116: `.satisfies(job -> assertThat(job.getStatus()).isEqualTo(SyncJobStatus.SUCCESS));`
  - L118: `assertThat(tickers).hasSize(2);`
- L126 `syncFailed_noBackfill` — CODEF 수집 실패 → 소급 호출 없음
  - L135: `verify(backfillService, never()).backfillHoldings(connection.assetId());`
- L140 `emptyResult_noBackfill` — CODEF 조회 결과 없음(EMPTY_RESULT, sync_jobs는 SUCCESS) → 소급 호출 없음
  - L149: `verify(backfillService, never()).backfillHoldings(connection.assetId());`
- L154 `lockConflict_noBackfill` — 동기화 락 충돌(다른 수집 진행 중) → 수집 · 소급 모두 없음
  - L163: `assertThat(jobs(connection.id())).isEmpty();`
  - L164: `verify(backfillService, never()).backfillHoldings(connection.assetId());`
- L172 `backfillThrows_syncResultKept` — 소급이 예외를 던져도 연동 상태 · 보유 종목 · sync_jobs(BACKFILL SUCCESS)는 유지된다
  - L180: `verify(backfillService).backfillHoldings(connection.assetId());`
  - L181: `assertThat(connectedAccountRepository.findById(connection.id()).orElseThrow().getStatus())`
  - L183: `assertThat(holdingTickers(connection.assetId())).hasSize(2);`
  - L185: `assertThat(job.getJobType()).isEqualTo(SyncJobType.BACKFILL);`
- L192 `relinked_noDuplicateRows` — 재연결 이벤트를 다시 받아도 stock_prices 중복 행 없음 (ticker, trade_date upsert)
  - L200: `assertThat(jobs(connection.id())).hasSize(2);`
  - L202: `assertThat(priceRows(ticker)).isEqualTo(4);`
- L244 `eventBackfill_afterPriceBackfill` — 이벤트 소급: 연동 → 수집 → 시세 소급 → 이벤트 소급 순서, 보유 2종목 × 초과 1일 = 2건, 감지 기록 0, 완료 표시
  - L254: `order.verify(backfillService).backfillHoldings(connection.assetId());`
  - L255: `order.verify(eventBackfillService).backfill(connection.assetId(), true);`
  - L256: `assertThat(holdingTickers(connection.assetId())).hasSize(2);`
  - L257: `assertThat(userEvents(connection.assetId())).isEqualTo(2);`
- L268 `evidenceCollectThrows_backfillKept` — Q-4: 소급 직후 근거 수집이 예외를 던져도 소급 이벤트 · 완료 표시(backfill_completed)는 그대로
  - L278: `verify(backfillEvidenceService).collect(any());`
  - L279: `assertThat(userEvents(connection.assetId())).isEqualTo(2);`
  - L280: `assertThat(backfillCompleted(connection.assetId())).isTrue();`
- L285 `eventBackfill_priceFailure_flagNotSet` — 이벤트 소급: 시세 소급에 실패한 종목이 있으면 남은 종목만 소급하고 완료 표시는 하지 않는다
  - L299: `verify(eventBackfillService).backfill(connection.assetId(), false);`
  - L300: `assertThat(backfillCompleted(connection.assetId())).isFalse();`
  - L301: `assertThat(jdbc.queryForObject("""`
- L309 `eventBackfillThrows_othersKept` — 이벤트 소급이 예외를 던져도 연동 상태 · 보유 종목 · 수집 결과 · 시세는 유지되고 완료 표시는 없다
  - L321: `assertThat(connectedAccountRepository.findById(connection.id()).orElseThrow().getStatus())`
  - L323: `assertThat(jobs(connection.id())).singleElement()`
  - L324: `.satisfies(job -> assertThat(job.getStatus()).isEqualTo(SyncJobStatus.SUCCESS));`
  - L326: `assertThat(priceRows(ticker)).isEqualTo(4);`
- L334 `eventBackfill_notRunWhenSyncFailsOrEmpty` — 이벤트 소급: 수집 실패 · 조회 결과 없음(EMPTY_RESULT)이면 이벤트 소급도 하지 않는다
  - L348: `verify(eventBackfillService, never()).backfill(eq(failed.assetId()), anyBoolean());`
  - L349: `verify(eventBackfillService, never()).backfill(eq(empty.assetId()), anyBoolean());`
- L354 `eventBackfill_secondAccount` — 이벤트 소급: 두 번째 계좌를 연동하면 그 계좌 종목이 추가로 소급되고 완료 표시는 true 유지
  - L361: `assertThat(userEvents(first.assetId())).isEqualTo(2);           // 005930 · 000660`
  - L382: `assertThat(userEvents(first.assetId())).isEqualTo(4);           // + 069500 · 111111`
  - L383: `assertThat(backfillCompleted(first.assetId())).isTrue();`

### InitialSyncIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/connect/InitialSyncIntegrationTest.java`
- 분류: 통합 테스트
- L67 `connectTriggersBackfill` — 증권 연결 API → 커밋 뒤 비동기로 BACKFILL 수집, 보유 종목 저장
  - L74: `.andExpect(status().isOk())`
  - L80: `assertThat(job.getJobType()).isEqualTo(SyncJobType.BACKFILL);`
  - L81: `assertThat(job.getCollectedCount()).isEqualTo(2);`
- L86 `runsOnlyAfterCommit` — 트랜잭션 안에서 이벤트를 발행해도 커밋 전에는 수집이 실행되지 않고, 커밋 뒤에 실행된다
  - L93: `assertThat(jobs(id)).isEmpty();`
  - L102: `assertThat(jobs(id).get(0).getJobType()).isEqualTo(SyncJobType.BACKFILL);`
- L107 `doesNotRunOnRollback` — 연동 저장 트랜잭션이 롤백되면 수집이 실행되지 않는다
  - L117: `assertThat(jobs(id)).isEmpty();`
- L123 `bankEventIgnored` — 은행(BK) 연결 이벤트는 증권 수집을 실행하지 않는다 (은행 수집은 이후 개발)
  - L130: `assertThat(jobs(id)).isEmpty();`

### InstitutionApiIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/connect/InstitutionApiIntegrationTest.java`
- 분류: 통합 테스트
- L33 `securitiesOnly` — businessType=ST → SECURITIES 기관만, institutions 표의 증권 기관 수 · CODEF 기관 코드와 같다, 이름순
  - L36: `JsonNode body = read(request(at, "ST").andExpect(status().isOk()));`
  - L38: `assertThat(body.get("success").asBoolean()).isTrue();`
  - L48: `assertThat(expectedCodes).isNotEmpty();`
  - L49: `assertThat(codes).containsExactlyElementsOf(expectedCodes);`
- L62 `rejectsOtherTypes` — ST가 아닌 값(은행 BK · 표 유형 이름 · 소문자 · 빈 값)은 400 VALIDATION_ERROR — 이번 범위는 증권만
  - L66: `.andExpect(status().isBadRequest())`
  - L67: `.andExpect(jsonPath("$.success").value(false))`
  - L68: `.andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));`
- L73 `missingType` — businessType 없음 → 400 VALIDATION_ERROR (500으로 새지 않는다)
  - L77: `.andExpect(status().isBadRequest())`
  - L78: `.andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));`
- L83 `unauthenticated` — 인증 없음 → 다른 /api/codef/* 와 같은 결과(401)
  - L87: `.andExpect(status().is(connectionsStatus));`
  - L88: `assertThat(connectionsStatus).isEqualTo(401);`

### InstitutionSeedTest

- 소스: `backend/src/test/java/com/project/assetory/connect/InstitutionSeedTest.java`
- 분류: 통합 테스트
- L72 `securitiesCodesMatchCodef` — 증권사 시드 = CODEF 공식 목록 22개와 코드가 정확히 일치 (빠짐·추가 없음)
  - L75: `assertThat(seeded).hasSize(22).doesNotHaveDuplicates()`
- L81 `securitiesNamesFollowCodef` — 증권사 이름은 CODEF 공식 이름을 포함한다 (괄호 보조 표기 제외)
  - L86: `assertThat(seeded.get(code)).as("기관 코드 %s", code).contains(codefName));`
- L91 `bankCodesMatchCodef` — 은행 시드 = CODEF 공식 목록 20개와 코드가 정확히 일치 (CODEF 미지원 은행 없음)
  - L94: `assertThat(seeded).hasSize(20).doesNotHaveDuplicates()`
- L101 `bankNamesFollowCodef` — 은행 이름은 CODEF 공식 이름과 같다
  - L105: `assertThat(seeded).containsExactlyInAnyOrderEntriesOf(CODEF_BANKS);`

### InstitutionQueryServiceTest

- 소스: `backend/src/test/java/com/project/assetory/connect/service/InstitutionQueryServiceTest.java`
- 분류: 단위 테스트
- L18 `securities` — ST → SECURITIES
  - L19: `assertThat(InstitutionQueryService.institutionTypeOf("ST")).isEqualTo(InstitutionType.SECURITIES);`
- L26 `others` — ST가 아니면 예외 — 은행(BK)은 이번 범위 밖(FR-CN-04)
  - L27: `assertThatThrownBy(() -> InstitutionQueryService.institutionTypeOf(businessType))`

### StockRefreshAndBatchIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/connect/StockRefreshAndBatchIntegrationTest.java`
- 분류: 통합 테스트
- L78 `refreshSuccess` — 수동 새로고침 성공 → 200, 계정별 결과와 다음 요청 가능 시각, sync_jobs HOLDING 기록
  - L81: `refresh().andExpect(status().isOk())`
  - L82: `.andExpect(jsonPath("$.data.accounts[0].connectionId").value(id))`
  - L83: `.andExpect(jsonPath("$.data.accounts[0].status").value("SUCCESS"))`
  - L84: `.andExpect(jsonPath("$.data.nextAvailableAt").exists());`
- L94 `refreshDuringCooldown` — 쿨다운 중 요청 → 429, Retry-After 헤더와 남은 시간(초), 동기화하지 않음
  - L96: `refresh().andExpect(status().isOk());`
  - L98: `refresh().andExpect(status().isTooManyRequests())`
  - L99: `.andExpect(jsonPath("$.errorCode").value("CODEF_COOLDOWN_ACTIVE"))`
  - L100: `.andExpect(jsonPath("$.data.retryAfterSeconds").value(org.hamcrest.Matchers.allOf(`
- L109 `failedRefreshStillCoolsDown` — 수집이 실패해도 쿨다운은 유지된다 (502 + 계정별 실패 사유)
  - L115: `refresh().andExpect(status().isBadGateway())`
  - L116: `.andExpect(jsonPath("$.data.accounts[0].status").value("FAILED"));`
  - L117: `refresh().andExpect(status().isTooManyRequests());`
- L122 `refreshWithoutAccounts` — 새로고침할 증권 연동이 없으면 404, 쿨다운을 걸지 않음
  - L123: `refresh().andExpect(status().isNotFound());`
  - L125: `assertThat(redis.hasKey(cooldownKey())).isFalse();`
- L130 `refreshWhileSyncing` — 모든 연동이 이미 동기화 중이면 409, 쿨다운을 돌려준다
  - L135: `refresh().andExpect(status().isConflict())`
  - L136: `.andExpect(jsonPath("$.errorCode").value("CODEF_SYNC_IN_PROGRESS"));`
  - L137: `assertThat(redis.hasKey(cooldownKey())).isFalse();`
  - L138: `assertThat(redis.opsForValue().get(lockKey)).isEqualTo("batch-worker");`
- L148 `batchSchedulerDisabledByDefault` — 배치 트리거는 기본 비활성 — assetory.sync.batch.enabled가 없으면 스케줄러 빈이 없다
  - L149: `assertThat(context.getBeanNamesForType(StockSyncBatchScheduler.class)).isEmpty();`

### StockSyncIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/connect/StockSyncIntegrationTest.java`
- 분류: 통합 테스트
- L91 `syncSuccess` — 성공 → 예수금·국내 종목 저장(해외·매도 종목 제외), last_synced_at 갱신, sync_jobs SUCCESS 1행
  - L96: `assertThat(result.status()).isEqualTo(SyncJobStatus.SUCCESS);`
  - L97: `assertThat(asset().getBalance()).isEqualByComparingTo("1500000");`
  - L98: `assertThat(holdings()).extracting(Holding::getTicker).containsExactlyInAnyOrder("005930", "000660");`
  - L100: `assertThat(samsung.getQuantity()).isEqualByComparingTo("20");`
- L117 `requestParams` — CODEF 요청에 계좌번호·RSA 암호화한 계좌 비밀번호·connectedId를 넣는다
  - L123: `verify(codefApiClient).requestProduct(eq("/v1/kr/stock/a/account/financial-assets"), params.capture());`
  - L124: `assertThat(params.getValue())`
  - L128: `assertThat((String) params.getValue().get("connectedId")).startsWith(CONNECTED_ID);`
- L133 `idempotent` — 같은 응답으로 두 번 동기화해도 결과가 같다 (멱등 — 종목 행 id·값 유지, 작업 기록만 2행)
  - L140: `assertThat(holdingIds()).isEqualTo(firstIds);`
  - L141: `assertThat(asset().getBalance()).isEqualByComparingTo("1500000");`
  - L142: `assertThat(holding("000660").getEvalAmount()).isEqualByComparingTo("880000");`
  - L143: `assertThat(syncJobRepository.findAllByConnectedAccountIdOrderByIdAsc(connectedAccountId)).hasSize(2)`
- L149 `resyncKeepsSecurityType` — 다시 동기화해도 시세 수집 단계에서 채운 security_type은 지우지 않는다 (CODEF는 STOCK/ETF를 주지 않음)
  - L159: `assertThat(holding("005930").getSecurityType()).isEqualTo(SecurityType.STOCK);`
  - L160: `assertThat(holding("000660").getSecurityType()).isNull();`
- L165 `emptyResult_markedInResult` — EMPTY_RESULT → sync_jobs는 SUCCESS, 결과의 errorType은 EMPTY_RESULT, 기존 예수금 · 종목은 그대로 (C-06)
  - L172: `assertThat(result.status()).isEqualTo(SyncJobStatus.SUCCESS);`
  - L173: `assertThat(result.errorType()).isEqualTo(CodefErrorType.EMPTY_RESULT);`
  - L174: `assertThat(result.collectedCount()).isZero();`
  - L175: `assertThat(syncJobRepository.findById(result.syncJobId()).orElseThrow().getStatus()).isEqualTo(SyncJobStatus.SUCCESS);`
- L182 `soldHoldingRemoved` — 응답에 없는 기존 종목은 매도로 보고 삭제
  - L192: `assertThat(holdings()).extracting(Holding::getTicker).containsExactly("005930");`
  - L193: `assertThat(holding("005930").getQuantity()).isEqualByComparingTo("25");`
- L198 `failureKeepsData` — 조회 실패 → 기존 자산·종목 유지, sync_jobs FAILED + 오류 유형·사용자 메시지, 인증 실패면 AUTH_FAILED
  - L205: `assertThat(result.status()).isEqualTo(SyncJobStatus.FAILED);`
  - L206: `assertThat(asset().getBalance()).isEqualByComparingTo("1500000");`
  - L207: `assertThat(holdings()).hasSize(2);`
  - L210: `assertThat(failed.getStatus()).isEqualTo(SyncJobStatus.FAILED);`
- L219 `incompleteResponseNotSaved` — 응답 불완전(종목 조회 실패 건) → 저장하지 않고 FAILED, 연동 상태는 유지
  - L226: `assertThat(result.status()).isEqualTo(SyncJobStatus.FAILED);`
  - L227: `assertThat(holdings()).extracting(Holding::getTicker).containsExactlyInAnyOrder("005930", "000660");`
  - L228: `assertThat(asset().getBalance()).isEqualByComparingTo("1500000");`
  - L229: `assertThat(connectedAccount().getStatus()).isEqualTo(ConnectedAccountStatus.ACTIVE);`
- L234 `missingDepositFailsWithoutPartialUpdate` — 예수금이 빠진 응답 → FAILED(UNKNOWN), 예수금·종목 모두 부분 갱신하지 않음, 연동 상태 유지
  - L243: `assertThat(result.status()).isEqualTo(SyncJobStatus.FAILED);`
  - L244: `assertThat(result.errorType()).isEqualTo(CodefErrorType.UNKNOWN);`
  - L245: `assertThat(asset().getBalance()).isEqualByComparingTo("1500000");`
  - L246: `assertThat(holding("005930").getQuantity()).isEqualByComparingTo("20");`
- L253 `retriesNetworkError` — 통신 실패(재시도 가능)는 재시도 후 성공하면 SUCCESS — CODEF 2회 호출
  - L260: `assertThat(result.status()).isEqualTo(SyncJobStatus.SUCCESS);`
  - L261: `verify(codefApiClient, times(2)).requestProduct(anyString(), any());`
- L266 `doesNotRetryAuthError` — 인증 실패는 재시도하지 않는다 — CODEF 1회 호출
  - L271: `verify(codefApiClient, times(1)).requestProduct(anyString(), any());`
- L276 `lockConflict` — 같은 연동 계정 동기화가 진행 중이면 락 충돌 — 작업 기록을 남기지 않음
  - L279: `assertThatThrownBy(() -> stockSyncService.sync(connectedAccountId, SyncJobType.HOLDING))`
  - L281: `assertThat(syncJobRepository.findAllByConnectedAccountIdOrderByIdAsc(connectedAccountId)).isEmpty();`
- L289 `concurrentSyncRunsOnce` — 같은 계정에 동기화 2개를 동시에 실행하면 1개만 실행된다 — CODEF 1회 호출, 작업 기록 1행
  - L302: `assertThat(entered.await(10, TimeUnit.SECONDS)).isTrue();`
  - L304: `assertThatThrownBy(() -> stockSyncService.sync(connectedAccountId, SyncJobType.HOLDING))`
  - L308: `assertThat(first.get(10, TimeUnit.SECONDS).status()).isEqualTo(SyncJobStatus.SUCCESS);`
  - L313: `verify(codefApiClient, times(1)).requestProduct(anyString(), any());`
- L319 `conflictKeepsOthersLock` — 락 충돌로 거절돼도 다른 실행이 잡은 락은 지우지 않는다
  - L323: `assertThatThrownBy(() -> stockSyncService.sync(connectedAccountId, SyncJobType.HOLDING))`
  - L325: `assertThat(redis.opsForValue().get(lockKey)).isEqualTo("other-worker");`
- L333 `finishingSyncKeepsLockTakenByAnother` — 내 락이 만료되고 다른 실행이 락을 잡았다면, 내 동기화가 끝나도 그 락을 지우지 않는다 (소유자 확인)
  - L342: `assertThat(redis.opsForValue().get(lockKey)).isEqualTo("worker-b");`
- L350 `transientErrorRetriedUpToLimit` — 일시 오류(CF-09999)는 재시도 가능 횟수(3회)까지만 호출하고 FAILED, 연동 상태는 유지
  - L355: `assertThat(result.status()).isEqualTo(SyncJobStatus.FAILED);`
  - L356: `assertThat(result.errorType()).isEqualTo(CodefErrorType.TRANSIENT_ERROR);`
  - L357: `verify(codefApiClient, times(3)).requestProduct(anyString(), any());`
  - L358: `assertThat(connectedAccount().getStatus()).isEqualTo(ConnectedAccountStatus.ACTIVE);`
- L363 `doesNotRetryNonRetryable` — 재시도 불가 유형(기관 점검 CF-12701)은 재시도하지 않는다
  - L368: `verify(codefApiClient, times(1)).requestProduct(anyString(), any());`
- L373 `releasesLock` — 동기화가 끝나면 락이 풀린다
  - L378: `assertThat(redis.hasKey("codef:lock:" + connectedAccountId)).isFalse();`

### DetectionEventRepositoryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/detection/DetectionEventRepositoryIntegrationTest.java`
- 분류: 통합 테스트
- L50 `duplicateUserKey_rejected` — 같은 (사용자, 키)를 두 번 저장하면 UNIQUE 위반, 다른 사용자는 같은 키로 저장할 수 있다
  - L56: `assertThatThrownBy(() -> eventRepository.saveAndFlush(event(user, null, key)))`
- L63 `payloadRoundTrip` — payload JSON을 저장하고 다시 읽으면 같은 값
  - L70: `assertThat(found.getPayload()).containsEntry("ticker", ticker)`
  - L74: `assertThat(new BigDecimal(found.getPayload().get("changeRate").toString())).isEqualByComparingTo("-6.1234");`
  - L75: `assertThat(found.getSeverity()).isEqualTo(Severity.WARNING);`
  - L76: `assertThat(found.getAppliedThreshold()).isEqualByComparingTo("5");`
- L83 `userMarketEventLinkOptional` — 사용자 이벤트 연결이 NULL이어도 저장되고, 있으면 연결된다
  - L95: `assertThat(jdbc.queryForObject("select user_market_event_id from detection_events where id = ?",`
  - L97: `assertThat(jdbc.queryForObject("select user_market_event_id from detection_events where id = ?",`
- L103 `existsAndFind_ownerScoped` — exists · find는 그 사용자의 키만 찾는다
  - L109: `assertThat(eventRepository.existsByUserIdAndEventKey(user.getId(), key)).isTrue();`
  - L110: `assertThat(eventRepository.existsByUserIdAndEventKey(other.getId(), key)).isFalse();`
  - L111: `assertThat(eventRepository.existsByUserIdAndEventKey(user.getId(), key + "X")).isFalse();`
  - L112: `assertThat(eventRepository.findByUserIdAndEventKey(user.getId(), key)).get()`
- L119 `schema` — UNIQUE (user_id, event_key) 이름 그대로, payload는 json 컬럼
  - L124: `assertThat(columns).containsExactly("user_id", "event_key");`
  - L125: `assertThat(jdbc.queryForObject("""`

### DetectionRuleSeedTest

- 소스: `backend/src/test/java/com/project/assetory/detection/DetectionRuleSeedTest.java`
- 분류: 통합 테스트
- L30 `seededSixRulesWithFixedIds` — 시드는 6행이고 id 1~6이 rule_code에 고정돼 있다
  - L34: `assertThat(idToCode).containsExactlyInAnyOrderEntriesOf(Map.of(`
- L45 `stockPriceChange` — 종목 급등락: 기본 5% · 허용 2~20 · 개별 일 3건 · 초과분 묶음
  - L47: `assertThat(r.getTriggerType()).isEqualTo(TriggerType.STOCK_CHANGE);`
  - L48: `assertThat(r.getName()).isEqualTo("종목 급등락");`
  - L49: `assertThat(r.getDefaultThreshold()).isEqualByComparingTo("5.0");`
  - L50: `assertThat(r.getUnit()).isEqualTo("%");`
- L62 `totalAssetChange` — 총자산 변동: 기본 3% · 허용 1~15 · 일 1건 · 묶음 없음
  - L64: `assertThat(r.getTriggerType()).isEqualTo(TriggerType.ASSET_CHANGE);`
  - L65: `assertThat(r.getDefaultThreshold()).isEqualByComparingTo("3.0");`
  - L66: `assertThat(r.getUnit()).isEqualTo("%");`
  - L67: `assertThat(r.getMinValue()).isEqualByComparingTo("1");`
- L77 `depositMaturity` — 예금 만기: 기본 30일 · 허용 1~90 · 일 상한 없음(건별 2회)
  - L79: `assertThat(r.getTriggerType()).isEqualTo(TriggerType.DEPOSIT_MATURITY);`
  - L80: `assertThat(r.getDefaultThreshold()).isEqualByComparingTo("30");`
  - L81: `assertThat(r.getUnit()).isEqualTo("일");`
  - L82: `assertThat(r.getMinValue()).isEqualByComparingTo("1");`
- L92 `noThresholdRules` — 브리핑 · 목표 · 결산: 임계치 · 단위 · 범위 없음, 임계치 조정 불가
- L100 `seedIsIdempotent` — data.sql을 다시 실행해도 6행 · id · 값이 그대로다 (멱등)
  - L107: `assertThat(detectionRuleRepository.count()).isEqualTo(6);`
  - L108: `assertThat(codeToId()).isEqualTo(before);`
  - L109: `assertThat(rule("STOCK_PRICE_CHANGE").getDefaultThreshold()).isEqualByComparingTo("5.0");`
- L114 `findAllActiveOrderedById` — 활성 규칙 조회는 id 순서로 6개를 돌려준다
  - L118: `assertThat(ids).containsExactly(1L, 2L, 3L, 4L, 5L, 6L);`

### DetectionSettingApiIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/detection/DetectionSettingApiIntegrationTest.java`
- 분류: 통합 테스트
- L48 `get_structure` — GET 200 — 활성 규칙 6개, 필드 전부, 기본값
  - L51: `assertThat(data.size()).isEqualTo(6);`
  - L53: `assertThat(stock.fieldNames()).toIterable().containsExactlyInAnyOrderElementsOf(FIELDS);`
  - L54: `assertThat(stock.get("ruleCode").asText()).isEqualTo("STOCK_PRICE_CHANGE");`
  - L55: `assertThat(stock.get("triggerType").asText()).isEqualTo("STOCK_CHANGE");`
- L68 `put_saves` — PUT 200 — 저장한 값이 응답과 이후 GET에 반영
  - L74: `assertThat(saved.get("appliedThreshold").decimalValue()).isEqualByComparingTo("8");`
  - L75: `assertThat(saved.get("customized").asBoolean()).isTrue();`
  - L76: `assertThat(saved.get("excludedTickers").toString()).isEqualTo("[\"005930\"]");`
  - L77: `assertThat(okData(authed(get(BASE), login)).get(0).get("appliedThreshold").decimalValue())`
- L83 `delete_resets` — DELETE 200 — 기본값 응답, 없는 설정을 지워도 200
  - L89: `assertThat(reset.get("customized").asBoolean()).isFalse();`
  - L90: `assertThat(reset.get("enabled").asBoolean()).isTrue();`
  - L91: `assertThat(reset.get("appliedThreshold").decimalValue()).isEqualByComparingTo("5");`
- L97 `noToken_unauthorized` — 토큰이 없으면 GET · PUT · DELETE 모두 401
- L106 `unknownRule_notFound` — 모르는 ruleCode는 PUT · DELETE 모두 404 DETECTION_RULE_NOT_FOUND
  - L111: `assertThat(put.get("message").asText()).isEqualTo(ErrorCode.DETECTION_RULE_NOT_FOUND.getMessage());`
- L117 `outOfRange_badRequestWithRange` — 범위 밖 값은 400 — data에 허용 범위, 문구에 입력값 없음
  - L121: `assertThat(root.get("message").asText()).isEqualTo(ErrorCode.THRESHOLD_OUT_OF_RANGE.getMessage())`
  - L124: `assertThat(data.get("minValue").decimalValue()).isEqualByComparingTo("2");`
  - L125: `assertThat(data.get("maxValue").decimalValue()).isEqualByComparingTo("20");`
  - L126: `assertThat(data.get("unit").asText()).isEqualTo("%");`
- L131 `ruleMismatch_badRequest` — 조정 불가 규칙에 임계치 · 비대상 규칙에 제외 종목은 400 (data 없음)
  - L136: `assertThat(notConfigurable.get("data").isNull()).isTrue();`
- L143 `requestValidation` — 요청 형식 오류는 400 VALIDATION_ERROR — 종목코드 형식 · 개수 상한(설정값) · 수신 여부 누락 · 소수 5자리
  - L153: `assertThat(okData(authed(get(BASE), login)).get(0).get("customized").asBoolean()).isFalse();`
- L158 `ownerOnly` — 토큰 주인의 설정만 조회 · 변경된다
  - L164: `assertThat(bStock.get("customized").asBoolean()).isFalse();`
  - L168: `assertThat(aStock.get("appliedThreshold").decimalValue()).isEqualByComparingTo("12");`
  - L169: `assertThat(aStock.get("excludedTickers").toString()).isEqualTo("[\"000660\"]");`
  - L190: `JsonNode root = objectMapper.readTree(result.andExpect(status().isOk()).andReturn().getResponse().getContentAsString());`

### DetectionEventKeyTest

- 소스: `backend/src/test/java/com/project/assetory/detection/domain/DetectionEventKeyTest.java`
- 분류: 단위 테스트
- L16 `stockKey` — 급등락 키는 STOCK:{종목코드}:{yyyy-MM-dd}
  - L17: `assertThat(DetectionEventKey.stock("005930", LocalDate.of(2026, 11, 5))).isEqualTo("STOCK:005930:2026-11-05");`
- L22 `zeroPadded` — 한 자리 월 · 일도 0을 채운다
  - L23: `assertThat(DetectionEventKey.stock("000660", LocalDate.of(2026, 1, 5))).isEqualTo("STOCK:000660:2026-01-05");`
- L28 `deterministic` — 같은 종목 · 날짜면 항상 같은 키, 날짜가 다르면 다른 키
  - L30: `assertThat(DetectionEventKey.stock("005930", date)).isEqualTo(DetectionEventKey.stock("005930", date));`
  - L31: `assertThat(DetectionEventKey.stock("005930", date)).isNotEqualTo(DetectionEventKey.stock("005930", date.plusDays(1)));`
- L36 `nullRejected` — 종목코드나 날짜가 없으면 거부한다
  - L37: `assertThatThrownBy(() -> DetectionEventKey.stock(null, LocalDate.of(2026, 11, 5)))`
  - L39: `assertThatThrownBy(() -> DetectionEventKey.stock("  ", LocalDate.of(2026, 11, 5)))`
  - L41: `assertThatThrownBy(() -> DetectionEventKey.stock("005930", null))`

### DetectionRuleTest

- 소스: `backend/src/test/java/com/project/assetory/detection/domain/DetectionRuleTest.java`
- 분류: 단위 테스트
- L28 `appliedThreshold_userNull_default` — 사용자값이 없으면 기본값을 적용한다
  - L29: `assertThat(stockRule().appliedThreshold(null)).isEqualByComparingTo("5.0");`
- L34 `appliedThreshold_userValueWins` — 사용자값이 있으면 사용자값이 기본값보다 우선한다
  - L35: `assertThat(stockRule().appliedThreshold(new BigDecimal("8"))).isEqualByComparingTo("8");`
- L40 `appliedThreshold_noDefault_null` — 기본값도 사용자값도 없으면 적용 임계치는 null이다 (0으로 채우지 않음)
  - L41: `assertThat(monthlyRule().appliedThreshold(null)).isNull();`
- L46 `isWithinRange_boundsInclusive` — 허용 범위 경계값 2와 20은 허용한다
  - L48: `assertThat(rule.isWithinRange(new BigDecimal("2"))).isTrue();`
  - L49: `assertThat(rule.isWithinRange(new BigDecimal("20"))).isTrue();`
  - L50: `assertThat(rule.isWithinRange(new BigDecimal("2.0000"))).isTrue();`
  - L51: `assertThat(rule.isWithinRange(new BigDecimal("8"))).isTrue();`
- L56 `isWithinRange_outside` — 허용 범위 밖 1.9999와 20.0001은 거부한다
  - L58: `assertThat(rule.isWithinRange(new BigDecimal("1.9999"))).isFalse();`
  - L59: `assertThat(rule.isWithinRange(new BigDecimal("20.0001"))).isFalse();`
- L64 `isWithinRange_noRange_rejects` — 허용 범위가 없는 규칙은 어떤 값도 거부한다
  - L65: `assertThat(monthlyRule().isWithinRange(new BigDecimal("5"))).isFalse();`
- L70 `isWithinRange_nullValue_rejects` — 입력값이 null이면 거부한다 (문서 미정 — 확인 필요, 기본값 되돌리기는 A2에서 별도 처리)
  - L71: `assertThat(stockRule().isWithinRange(null)).isFalse();`

### StockDetectionSettingTest

- 소스: `backend/src/test/java/com/project/assetory/detection/domain/StockDetectionSettingTest.java`
- 분류: 단위 테스트
- L29 `noSetting_default` — 내 설정이 없으면 기본 임계치 · 제외 없음
  - L32: `assertThat(resolved.threshold()).isEqualByComparingTo("5");`
  - L33: `assertThat(resolved.excludedTickers()).isEmpty();`
- L38 `userSetting_applied` — 내 임계치 · 제외 종목을 적용한다
  - L42: `assertThat(resolved.threshold()).isEqualByComparingTo("8");`
  - L43: `assertThat(resolved.excludedTickers()).containsExactly("005930");`
- L48 `disabled_empty` — 수신을 끄면 감지하지 않는다 (empty)
  - L49: `assertThat(StockDetectionSetting.resolve(rule(), Optional.of(setting(false, null, null)))).isEmpty();`
- L54 `noThreshold_empty` — 임계치가 없는 규칙이면 감지하지 않는다 (empty)
  - L57: `assertThat(StockDetectionSetting.resolve(noThreshold, Optional.empty())).isEmpty();`
- L62 `exceeds` — 임계치 비교: |변동률| ≥ 임계치 (경계 포함, 상승 · 하락), null은 false
  - L64: `assertThat(StockEventCalculator.exceeds(new BigDecimal("5.0000"), five)).isTrue();`
  - L65: `assertThat(StockEventCalculator.exceeds(new BigDecimal("-5"), five)).isTrue();`
  - L66: `assertThat(StockEventCalculator.exceeds(new BigDecimal("4.9999"), five)).isFalse();`
  - L67: `assertThat(StockEventCalculator.exceeds(null, five)).isFalse();`

### StockEventCalculatorTest

- 소스: `backend/src/test/java/com/project/assetory/detection/domain/StockEventCalculatorTest.java`
- 분류: 단위 테스트
- L52 `thresholdBoundary` — 경계: 5.0000은 감지, 4.9999는 미감지, −5는 감지(DOWN), 상승은 UP
  - L59: `assertThat(events).extracting(StockEvent::ticker).containsExactly("AAA111", "CCC333", "DDD444");`
  - L60: `assertThat(events).extracting(StockEvent::direction).containsExactly(Direction.UP, Direction.DOWN, Direction.UP);`
  - L61: `assertThat(events.get(1).changeRate()).isEqualByComparingTo("-5");`
- L66 `userThreshold` — 사용자 임계치 8이면 기본 5 대신 8로 판정한다 (7은 미감지, 8은 감지)
  - L72: `assertThat(events).extracting(StockEvent::ticker).containsExactly("BBB222");`
- L77 `excludedTickers` — 제외 종목은 대상에서 빠진다
  - L83: `assertThat(events).extracting(StockEvent::ticker).containsExactly("BBB222");`
- L88 `haltedExcluded` — 거래정지(그날 시세 없음) 종목은 변동률을 0으로 보지 않고 대상에서 뺀다
  - L91: `assertThat(events).isEmpty();`
- L96 `notTodayClose_excluded` — 그날 종가가 아닌 단가로 평가된 행(직전 종가 평가)은 대상에서 뺀다
  - L100: `assertThat(events).isEmpty();`
- L105 `nonStockRowsIgnored` — 예수금 · 수기 자산 행(ticker 없음)은 무시한다
  - L110: `assertThat(events).extracting(StockEvent::ticker).containsExactly("AAA111");`
- L115 `noThreshold_none` — 임계치가 없으면(기본값 없는 규칙) 아무것도 감지하지 않는다
  - L119: `assertThat(events).isEmpty();`
- L126 `twoAccountsAggregated` — 두 계좌가 같은 종목을 가지면 금액 · 비중 · 손익이 합산된다
  - L136: `assertThat(e.changeAmount()).isEqualByComparingTo("4000.00");`
  - L138: `assertThat(e.positionRatio()).isEqualByComparingTo("0.44");`
  - L140: `assertThat(e.profitLossRate()).isEqualByComparingTo("12.8205");`
  - L141: `assertThat(e.stockName()).isEqualTo("AAA111 종목");`
- L146 `buyNotMixedIntoChangeAmount` — 추가 매수는 change_amount에 섞이지 않는다 — 기록 수량 × (오늘 종가 − 전일 종가)만
  - L151: `assertThat(events.get(0).changeAmount()).isEqualByComparingTo("-6000.00");`
- L156 `unknownPrincipal_nullRate` — 원금을 모르는 계좌가 하나라도 있으면 손익률은 NULL (0으로 채우지 않음), 비중 · 금액은 그대로
  - L163: `assertThat(e.profitLossRate()).isNull();`
  - L164: `assertThat(e.changeAmount()).isEqualByComparingTo("2000.00");`
  - L165: `assertThat(e.positionRatio()).isEqualByComparingTo("0.22");`
- L170 `zeroPrincipal_nullRate` — 원금 합계가 0이면 손익률은 NULL
  - L175: `assertThat(events.get(0).profitLossRate()).isNull();`
- L180 `rounding` — 반올림은 HALF_UP — change_amount 소수 2자리, 비중 2자리, 손익률 4자리
  - L189: `assertThat(e.changeAmount()).isEqualByComparingTo("168.50");`
  - L190: `assertThat(e.changeAmount().scale()).isEqualTo(2);`
  - L191: `assertThat(e.positionRatio().scale()).isEqualTo(2);`
  - L192: `assertThat(e.profitLossRate().scale()).isEqualTo(4);`
- L200 `overPrecision_null` — 컬럼 정밀도를 넘는 값은 저장하지 않고 NULL — 손익률 DECIMAL(8,4) · 비중 DECIMAL(5,2)
  - L206: `assertThat(events.get(0).profitLossRate()).isNull();`
- L211 `orderedByTicker` — 결과는 종목코드 순 — 같은 입력이면 항상 같은 순서
  - L216: `assertThat(events).extracting(StockEvent::ticker).containsExactly("AAA111", "ZZZ999");`

### DetectionSettingServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/detection/service/DetectionSettingServiceIntegrationTest.java`
- 분류: 통합 테스트
- L63 `list_defaults` — 설정이 없으면 활성 규칙 6개를 id 순으로 기본값 · customized=false로 돌려준다
  - L66: `assertThat(list).extracting(DetectionSettingResponse::ruleCode).containsExactly(`
  - L68: `assertThat(list).allSatisfy(s -> {`
  - L69: `assertThat(s.customized()).isFalse();`
  - L70: `assertThat(s.enabled()).isTrue();`
- L89 `list_queryCount` — 목록 조회는 규칙 수와 관계없이 쿼리 2회 (규칙 · 내 설정, N+1 없음)
  - L104: `assertThat(list).filteredOn(DetectionSettingResponse::customized).hasSize(3);`
  - L105: `assertThat(statistics.getPrepareStatementCount()).isEqualTo(2);`
- L110 `inactiveRule_hiddenAndNotFound` — 비활성 규칙은 목록에 없고, 설정 · 삭제 요청은 NOT_FOUND
  - L115: `assertThat(service.getSettings(userId)).extracting(DetectionSettingResponse::ruleCode)`
  - L117: `assertThatThrownBy(() -> service.update(userId, "TEST_INACTIVE_RULE", request(true, "8", null)))`
  - L119: `assertThatThrownBy(() -> service.reset(userId, "TEST_INACTIVE_RULE"))`
- L129 `unknownRule_notFound` — 없는 ruleCode는 NOT_FOUND
  - L130: `assertThatThrownBy(() -> service.update(userId, "NO_SUCH_RULE", request(true, null, null)))`
  - L132: `assertThatThrownBy(() -> service.reset(userId, "NO_SUCH_RULE"))`
- L140 `update_threshold` — 8% 저장 → 적용 임계치 8, customized=true, 목록에도 반영
  - L143: `assertThat(saved.thresholdValue()).isEqualByComparingTo("8");`
  - L144: `assertThat(saved.appliedThreshold()).isEqualByComparingTo("8");`
  - L145: `assertThat(saved.customized()).isTrue();`
  - L146: `assertThat(saved.enabled()).isTrue();`
- L152 `update_replacesWhole` — 다시 저장하면 전체 교체 — 행은 1개, 값은 새 요청 기준
  - L157: `assertThat(replaced.enabled()).isFalse();`
  - L158: `assertThat(replaced.thresholdValue()).isNull();`
  - L159: `assertThat(replaced.appliedThreshold()).isEqualByComparingTo("5");`
  - L160: `assertThat(replaced.excludedTickers()).isEmpty();`
- L166 `update_boundsInclusive` — 허용 범위 경계 2와 20은 저장된다
  - L167: `assertThat(service.update(userId, STOCK, request(true, "2", null)).appliedThreshold()).isEqualByComparingTo("2");`
  - L168: `assertThat(service.update(userId, STOCK, request(true, "20", null)).appliedThreshold()).isEqualByComparingTo("20");`
- L173 `update_outOfRange_keepsPrevious` — 1.9999 · 20.0001은 범위 밖으로 거부되고 기존 값이 그대로 남는다 (범위 data 포함)
  - L177: `assertThatThrownBy(() -> service.update(userId, STOCK, request(false, value, null)))`
  - L179: `assertThat(e.getErrorCode()).isEqualTo(ErrorCode.THRESHOLD_OUT_OF_RANGE);`
  - L180: `assertThat(e.getData()).containsEntry("unit", "%");`
  - L181: `assertThat((BigDecimal) e.getData().get("minValue")).isEqualByComparingTo("2");`
- L194 `update_outOfRange_noRowCreated` — 범위 밖 값으로 처음 저장을 시도하면 행이 만들어지지 않는다
  - L195: `assertThatThrownBy(() -> service.update(userId, STOCK, request(true, "21", null)))`
  - L198: `assertThat(settingRepository.findAllByUserId(userId)).isEmpty();`
- L203 `update_daysMustBeInteger` — '일' 단위 규칙은 정수만 — 30.5는 거부(범위 data 포함), 7과 7.0000은 허용
  - L204: `assertThatThrownBy(() -> service.update(userId, MATURITY, request(true, "30.5", null)))`
  - L206: `assertThat(e.getErrorCode()).isEqualTo(ErrorCode.THRESHOLD_OUT_OF_RANGE);`
  - L207: `assertThat(e.getData()).containsEntry("unit", "일");`
  - L210: `assertThat(service.update(userId, MATURITY, request(true, "7", null)).appliedThreshold()).isEqualByComparingTo("7");`
- L216 `update_notConfigurable` — 임계치를 바꿀 수 없는 규칙에 임계치를 넣으면 거부
  - L217: `assertThatThrownBy(() -> service.update(userId, MONTHLY, request(true, "5", null)))`
  - L219: `e -> assertThat(e.getErrorCode()).isEqualTo(ErrorCode.THRESHOLD_NOT_CONFIGURABLE));`
  - L220: `assertThat(settingRepository.findAllByUserId(userId)).isEmpty();`
- L225 `update_disableOnly` — 수신만 끄기 — 임계치 조정 불가 규칙에서도 동작, 적용 임계치는 기본값 유지 (UC-07 3b)
  - L229: `assertThat(monthly.enabled()).isFalse();`
  - L230: `assertThat(monthly.customized()).isTrue();`
  - L231: `assertThat(stock.enabled()).isFalse();`
  - L232: `assertThat(stock.appliedThreshold()).isEqualByComparingTo("5");`
- L239 `excludedTickers_deduplicated` — 제외 종목은 중복을 지우고 입력 순서대로 저장한다
  - L243: `assertThat(saved.excludedTickers()).containsExactly("005930", "000660");`
  - L244: `assertThat(find(STOCK).excludedTickers()).containsExactly("005930", "000660");`
- L249 `excludedTickers_nullAndEmptyMeanNone` — 제외 종목 null과 빈 목록은 모두 '제외 없음'으로 저장된다 (target_scope NULL)
  - L251: `assertThat(settingRepository.findAllByUserId(userId).get(0).getTargetScope()).isNull();`
  - L254: `assertThat(settingRepository.findAllByUserId(userId).get(0).getTargetScope()).isNull();`
  - L255: `assertThat(find(STOCK).excludedTickers()).isEmpty();`
- L260 `excludedTickers_onlyStockRule` — 종목 급등락 외 규칙에 제외 종목이 있으면 거부, 빈 목록은 허용
  - L261: `assertThatThrownBy(() -> service.update(userId, ASSET, request(true, null, List.of("005930"))))`
  - L263: `e -> assertThat(e.getErrorCode()).isEqualTo(ErrorCode.TARGET_SCOPE_NOT_SUPPORTED));`
  - L265: `assertThat(service.update(userId, ASSET, request(true, null, List.of())).excludedTickers()).isEmpty();`
- L270 `request_tickerFormat` — 요청 형식: 종목코드는 대문자 영숫자 6자리만, null 원소 거부
  - L271: `assertThat(violations(request(true, null, List.of("005930", "0000J0")))).isEmpty();`
  - L273: `assertThat(violations(request(true, null, List.of(bad)))).as(bad).isNotEmpty();`
  - L275: `assertThat(violations(request(true, null, Arrays.asList("005930", null)))).isNotEmpty();`
- L280 `request_maxExcludedTickers` — 요청 형식: 제외 종목은 설정 상한(기본 50개)까지만
  - L281: `assertThat(violations(request(true, null, tickers(50)))).isEmpty();`
  - L282: `assertThat(violations(request(true, null, tickers(51)))).isNotEmpty();`
- L287 `request_enabledAndDigits` — 요청 형식: 수신 여부 필수, 임계치는 소수 넷째 자리까지
  - L288: `assertThat(violations(new DetectionSettingUpdateRequest(null, null, null))).isNotEmpty();`
  - L289: `assertThat(violations(request(true, "8.1234", null))).isEmpty();`
  - L290: `assertThat(violations(request(true, "8.12345", null))).isNotEmpty();`
- L297 `reset_restoresDefault` — 삭제하면 행이 사라지고 기본값을 돌려준다, 없는 행을 삭제해도 성공 (UC-07 3c)
  - L302: `assertThat(reset.customized()).isFalse();`
  - L303: `assertThat(reset.enabled()).isTrue();`
  - L304: `assertThat(reset.thresholdValue()).isNull();`
  - L305: `assertThat(reset.appliedThreshold()).isEqualByComparingTo("5");`
- L316 `otherUserUnaffected` — 다른 사용자의 설정은 바뀌지 않고 조회에 섞이지 않는다
  - L324: `assertThat(othersStock.appliedThreshold()).isEqualByComparingTo("12");`
  - L325: `assertThat(othersStock.excludedTickers()).containsExactly("000660");`
  - L326: `assertThat(service.getSettings(userId).get(0).customized()).isFalse();`

### StockChangeDetectionServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/detection/service/StockChangeDetectionServiceIntegrationTest.java`
- 분류: 통합 테스트
- L89 `firstDetection_createsRowsWithValues` — 처음 감지 → 분석 · 사용자 이벤트 · 감지 기록 3행 + has_event, 저장값 전부 정확
  - L101: `assertThat(created).isEqualTo(1);`
  - L103: `assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L104: `assertThat(analysis.getEvidenceCount()).isZero();`
  - L105: `assertThat(analysis.getChangeRate()).isEqualByComparingTo("10");`
- L139 `downAndUnknownPrincipal` — 하락도 감지 (DOWN), 원금을 모르면 손익률 NULL
  - L148: `assertThat(ume.getDirection()).isEqualTo(Direction.DOWN);`
  - L149: `assertThat(ume.getChangeAmount()).isEqualByComparingTo("-700.00");`
  - L150: `assertThat(ume.getProfitLossRate()).isNull();`
- L157 `rerun_idempotent` — 같은 조건으로 다시 실행하면 행 수가 그대로다
  - L166: `assertThat(second).isZero();`
  - L167: `assertThat(count("stock_event_analyses where ticker = ? and event_date = ?", up, DAY)).isEqualTo(1);`
  - L168: `assertThat(count("user_market_events where user_id = ?", m.userId())).isEqualTo(1);`
  - L169: `assertThat(count("detection_events where user_id = ?", m.userId())).isEqualTo(1);`
- L177 `lowerThresholdRerun_addsOnlyNew` — 임계치를 낮춰 다시 실행하면 새로 걸린 종목만 추가된다 (기존 이벤트 유지)
  - L186: `assertThat(detectionService.detect(m.userId(), DAY, T)).isEqualTo(1);`
  - L188: `assertThat(detectionService.detect(m.userId(), DAY, T)).isEqualTo(1);`
  - L190: `assertThat(count("user_market_events where user_id = ?", m.userId())).isEqualTo(2);`
  - L191: `assertThat(onlyEvent(m, big).getAppliedThreshold()).isEqualByComparingTo("8");`
- L197 `twoUsers_sharedAnalysis` — 두 사용자가 같은 종목을 가지면 분석은 1행, 사용자 이벤트는 2행
  - L208: `assertThat(count("stock_event_analyses where ticker = ? and event_date = ?", up, DAY)).isEqualTo(1);`
  - L210: `assertThat(count("user_market_events where analysis_id = ?", analysisId)).isEqualTo(2);`
  - L211: `assertThat(onlyEvent(b, up).getChangeAmount()).isEqualByComparingTo("300.00");`
- L216 `existingAnalysis_reused` — 이미 분석 행이 있으면 재사용한다 — 기존 값 · 상태 그대로
  - L227: `assertThat(after.getId()).isEqualTo(existing.getId());`
  - L228: `assertThat(after.getStockName()).isEqualTo("기존 이름");`
  - L229: `assertThat(after.getChangeRate()).isEqualByComparingTo("9.9");`
  - L230: `assertThat(after.getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
- L238 `disabled_nothing` — 수신을 끈 사용자는 아무 행도 생기지 않고 has_event도 그대로
  - L245: `assertThat(detectionService.detect(m.userId(), DAY, T)).isZero();`
  - L247: `assertThat(analysisRepository.findByTickerAndEventDate(up, DAY)).isEmpty();`
  - L248: `assertThat(count("user_market_events where user_id = ?", m.userId())).isZero();`
  - L249: `assertThat(count("detection_events where user_id = ?", m.userId())).isZero();`
- L255 `excludedTicker_notDetected` — 제외 종목은 감지하지 않는다
  - L262: `assertThat(detectionService.detect(m.userId(), DAY, T)).isZero();`
  - L263: `assertThat(count("user_market_events where user_id = ?", m.userId())).isZero();`
- L268 `partialRecord_notDetected` — 그날 기록이 COMPLETE가 아니면(PARTIAL) 감지하지 않는다 (D2)
  - L277: `assertThat(snapshotRepository.findByUserIdAndSnapshotDate(m.userId(), DAY).orElseThrow().getStatus())`
  - L280: `assertThat(detectionService.detect(m.userId(), DAY, T)).isZero();`
  - L281: `assertThat(count("user_market_events where user_id = ?", m.userId())).isZero();`
- L286 `noMove_nothing` — 움직인 종목이 없으면 아무 행도 없고 has_event 그대로
  - L292: `assertThat(detectionService.detect(m.userId(), DAY, T)).isZero();`
  - L293: `assertThat(snapshotRepository.findByUserIdAndSnapshotDate(m.userId(), DAY).orElseThrow().isHasEvent()).isFalse();`
- L300 `queryCount` — 사용자 1명 · 감지 2종목의 쿼리 수 상한 21회 (기본 6 + 종목당 7 + has_event 1, N+1 없음)
  - L321: `assertThat(created).isEqualTo(2);`
  - L322: `assertThat(statistics.getPrepareStatementCount()).isLessThanOrEqualTo(21);`

### StockEventBackfillServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/detection/service/StockEventBackfillServiceIntegrationTest.java`
- 분류: 통합 테스트
- L77 `latestTwentyRowsOnly` — 최신 20행 안의 임계치 초과일만 — 21번째 이전 날은 넘어도 제외, 상승 · 하락 모두
  - L85: `assertThat(created).isEqualTo(2);`
  - L86: `assertThat(eventDates(m.userId())).containsExactly(day(10), day(20));`
  - L87: `assertThat(event(m, t, day(10)).getDirection()).isEqualTo(Direction.UP);`
  - L88: `assertThat(event(m, t, day(20)).getDirection()).isEqualTo(Direction.DOWN);`
- L94 `futureRowsIgnored` — 오늘보다 미래 날짜의 시세 행은 쓰지 않는다
  - L103: `assertThat(eventDates(m.userId())).containsExactly(START);`
- L108 `fewRowsAndEtf` — 시세 행이 N개보다 적은 종목(신규 상장 · 거래정지)도 있는 행만으로 처리, ETF 포함
  - L113: `assertThat(backfillService.backfill(m.assetId(), true).created()).isEqualTo(1);`
  - L114: `assertThat(eventDates(m.userId())).containsExactly(day(1));`
- L121 `storedValues` — 소급 이벤트 값: 금액 3개 NULL · is_backfilled · NONE · 적용 임계치 · 시세 날짜, 감지 기록 0
  - L129: `assertThat(e.getChangeAmount()).isNull();`
  - L130: `assertThat(e.getPositionRatio()).isNull();`
  - L131: `assertThat(e.getProfitLossRate()).isNull();`
  - L132: `assertThat(e.isBackfilled()).isTrue();`
- L145 `twoUsers_sharedAnalysis` — 두 사용자가 같은 종목 · 날짜를 소급하면 분석 1행, 사용자 이벤트 2행
  - L154: `assertThat(count("stock_event_analyses where ticker = ?", t)).isEqualTo(1);`
  - L156: `assertThat(count("user_market_events where analysis_id = ?", analysisId)).isEqualTo(2);`
- L161 `rerun_idempotent` — 다시 실행해도 멱등 — 행 수 그대로, 두 번째 반환값 0
  - L168: `assertThat(first.created()).isEqualTo(3);`
  - L169: `assertThat(second.created()).isZero();`
  - L171: `assertThat(first.analysisIds()).hasSize(3).doesNotHaveDuplicates();`
  - L172: `assertThat(second.analysisIds()).containsExactlyInAnyOrderElementsOf(first.analysisIds());`
- L182 `disabled_nothing` — 수신을 끄면 아무 행도 생기지 않는다
  - L188: `assertThat(backfillService.backfill(m.assetId(), true).created()).isZero();`
  - L189: `assertThat(count("user_market_events where user_id = ?", m.userId())).isZero();`
  - L190: `assertThat(count("stock_event_analyses where ticker = ?", t)).isZero();`
- L195 `excludedTicker` — 제외 종목은 대상에서 빠진다
  - L206: `assertThat(count("stock_event_analyses where ticker = ?", excluded)).isZero();`
  - L207: `assertThat(count("user_market_events where user_id = ?", m.userId())).isEqualTo(2);`
- L212 `userThreshold` — 사용자 임계치 8이면 8로 판정 (7% 날은 제외)
  - L220: `assertThat(eventDates(m.userId())).containsExactly(day(1));`
  - L221: `assertThat(event(m, t, day(1)).getAppliedThreshold()).isEqualByComparingTo("8");`
- L228 `existingLiveEvent_kept` — 이미 실시간 이벤트(A4)가 있는 날은 건너뛰고 기존 행은 그대로 (is_backfilled=false 유지)
  - L236: `assertThat(backfillService.backfill(m.assetId(), true).created()).isEqualTo(1);`
  - L239: `assertThat(live.isBackfilled()).isFalse();`
  - L240: `assertThat(live.getChangeAmount()).isEqualByComparingTo("1000");`
  - L242: `assertThat(kept.getId()).isEqualTo(analysis.getId());`
- L251 `flag_setAndKept` — 끝나면 backfill_completed=true, 다시 실행해도 true 유지
  - L255: `assertThat(flag(m)).isFalse();`
  - L258: `assertThat(flag(m)).isTrue();`
  - L261: `assertThat(flag(m)).isTrue();`
- L266 `pricesIncomplete_flagUnchanged` — 시세 소급에 실패한 종목이 있으면(pricesComplete=false) 이벤트는 만들되 플래그는 그대로 false
  - L271: `assertThat(backfillService.backfill(m.assetId(), false).created()).isEqualTo(2);`
  - L272: `assertThat(flag(m)).isFalse();`
- L277 `failure_rollsBackAll` — 소급 도중 예외 → 그 계좌의 행이 하나도 남지 않고 플래그도 그대로 (한 트랜잭션)
  - L283: `assertThatThrownBy(() -> backfillService.backfill(m.assetId(), true)).isInstanceOf(IllegalStateException.class);`
  - L285: `assertThat(count("user_market_events where user_id = ?", m.userId())).isZero();`
  - L286: `assertThat(count("stock_event_analyses where ticker = ?", t)).isZero();`
  - L287: `assertThat(count("user_settings where user_id = ? and backfill_completed = true", m.userId())).isZero();`
- L294 `queryCount` — 계좌 1개 · 2종목 · 이벤트 3건의 쿼리 수 상한 (종목당 시세 1회, N+1 없음)
  - L312: `assertThat(created).isEqualTo(3);`
  - L314: `assertThat(statistics.getPrepareStatementCount()).isLessThanOrEqualTo(23);`

### UserDetectionSettingRepositoryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/detection/UserDetectionSettingRepositoryIntegrationTest.java`
- 분류: 통합 테스트
- L34 `duplicateUserRule_rejected` — 같은 (사용자, 규칙) 설정을 두 번 저장하면 UNIQUE 위반
  - L39: `assertThatThrownBy(() -> settingRepository.saveAndFlush(UserDetectionSetting.create(user, rule)))`
- L45 `defaults` — 새 설정은 수신 켬 · 임계치 NULL(기본값 적용) · 대상 · 채널 NULL
  - L50: `assertThat(found.isEnabled()).isTrue();`
  - L51: `assertThat(found.getThresholdValue()).isNull();`
  - L52: `assertThat(found.getTargetScope()).isNull();`
  - L53: `assertThat(found.getChannelPreference()).isNull();`
- L59 `targetScopeJsonRoundTrip` — target_scope JSON을 저장한 뒤 다시 읽으면 같은 값
  - L66: `assertThat(found.getTargetScope()).isEqualTo(new TargetScope(List.of("005930", "000660")));`
  - L67: `assertThat(found.getTargetScope().excludedTickers()).containsExactly("005930", "000660");`
  - L68: `assertThat(found.getChannelPreference()).isNull();`
- L73 `targetScopeEmptyList` — 빈 제외 목록도 그대로 저장된다 (NULL과 구분)
  - L79: `assertThat(settingRepository.findById(saved.getId()).orElseThrow().getTargetScope().excludedTickers()).isEmpty();`
- L84 `ownerScopedQueries` — 사용자별 조회에 다른 사용자의 설정이 섞이지 않는다
  - L93: `assertThat(settingRepository.findAllByUserId(a.getId())).extracting(UserDetectionSetting::getId)`
  - L95: `assertThat(settingRepository.findAllByUserId(b.getId())).extracting(UserDetectionSetting::getId)`
  - L97: `assertThat(settingRepository.findByUserIdAndDetectionRuleId(a.getId(), stock.getId()))`
  - L99: `assertThat(settingRepository.findByUserIdAndDetectionRuleId(b.getId(), asset.getId())).isEmpty();`
- L104 `jsonColumnTypes` — target_scope · channel_preference는 MySQL json 컬럼으로 만들어진다
  - L110: `assertThat(types).containsExactly("json", "json");`

### DailyAssetE2eTest

- 소스: `backend/src/test/java/com/project/assetory/e2e/DailyAssetE2eTest.java`
- 분류: 시스템 테스트
- L179 `e1_normalDay_e2_rerun` — E1 정상 영업일 배치 + E2 같은 날 재실행 — SQL 점검 · 토큰 재사용 · 지표 · 로그 민감정보
  - L182: `assertThat(first.tradingDay()).isEqualTo(TradingDayStatus.TRADING_DAY);`
  - L183: `assertThat(first.userErrors()).isZero();`
  - L190: `assertThat(KIS.tokenRequests()).isEqualTo(1);`
  - L197: `assertThat(second.userErrors()).isZero();`
- L214 `e3_beforeClose` — E3 장 마감 전 실행(일반일 15:00) → 중단: 한투 · CODEF 호출 0, 스냅샷 0, ERROR 로그
  - L219: `assertThat(summary.tradingDay()).isEqualTo(TradingDayStatus.UNKNOWN);`
  - L222: `assertThat(output.getAll()).contains("[DailyBatch] 장 마감 가드 전 실행").contains("이번 실행 전체 중단 (cron 설정 확인 필요)");`
- L227 `e4_holiday` — E4 휴장일 → 거래일 판정 호출 1회 외 외부 호출 0, 스냅샷 0
  - L232: `assertThat(summary.tradingDay()).isEqualTo(TradingDayStatus.HOLIDAY);`
  - L233: `assertThat(KIS.requests("daily-price")).isEqualTo(1);`
  - L234: `assertThat(KIS.requests("stock-info")).isZero();`
  - L235: `assertThat(KIS.requests("index-daily")).isZero();`
- L243 `e5_kisDown` — E5 한투 장애(연결 끊김) → UNKNOWN 중단, 휴장으로 처리하지 않음, ERROR 로그
  - L248: `assertThat(summary.tradingDay()).isEqualTo(TradingDayStatus.UNKNOWN);`
  - L250: `assertThat(output.getAll()).contains("[DailyBatch] 거래일 판정 불가").contains("이번 실행 전체 중단 (휴장으로 처리하지 않음)");`
- L255 `e6_badKey` — E6 한투 키 오류 → 토큰 발급 1회 실패, 재시도 없음, 중단
  - L260: `assertThat(summary.tradingDay()).isEqualTo(TradingDayStatus.UNKNOWN);`
  - L261: `assertThat(KIS.tokenRequests()).isEqualTo(1);`
  - L262: `assertThat(KIS.requests("daily-price")).isZero();`
  - L263: `assertThat(redis.hasKey("kis:access-token")).isFalse();`
- L272 `e7_linkBackfill` — E7 증권 연동 → 최초 수집 → 보유 종목 시세 소급: stock_prices만 생기고 asset_snapshots · asset_detail_snapshots는 그대로
  - L288: `.andExpect(status().isOk())`
  - L295: `assertThat(jdbc.queryForObject("select concat(job_type, ':', status) from sync_jobs where connected_account_id = ?",`
  - L298: `assertThat(priceExists("111111", DAY)).isFalse();`
  - L300: `assertThat(jdbc.queryForObject("select count(*) from asset_snapshots", Integer.class)).isEqualTo(snapshotsBefore);`
- L491 `e8_stockChangeDetected` — E8 005930 +8.33% → U1(COMPLETE)만 감지, 추가 매수분은 금액에서 제외, PARTIAL(U3 · U4) 미감지, 재실행 멱등
  - L496: `assertThat(first.stockEvents()).isEqualTo(1);`
  - L497: `assertThat(first.detectionErrors()).isZero();`
  - L504: `assertThat(event).containsEntry("ticker", "005930").containsEntry("analysis_status", "PENDING")`
  - L506: `assertThat((BigDecimal) event.get("change_rate")).isEqualByComparingTo("8.33");`

### EvidenceE2eTest

- 소스: `backend/src/test/java/com/project/assetory/e2e/EvidenceE2eTest.java`
- 분류: 시스템 테스트
- L118 `corpCodeZip_overHttp` — 4. 고유번호 ZIP을 실제 HTTP로 받아 해석 — 1회 수신 뒤 캐시, 그 고유번호로 공시 목록 조회
  - L125: `assertThat(DART.requests("corp-code")).isEqualTo(1);`
  - L126: `assertThat(DART.lastQuery("corp-code")).contains("crtfc_key=" + DART_KEY);`
  - L127: `assertThat(DART.lastQuery("list")).contains("corp_code=" + CORP_CODE);`
  - L128: `assertThat(eventSourceRepository.findAll()).extracting(EventSource::getExternalId).contains("20261102900001");`
- L134 `disclosureAndNews_collecting` — 1 · 5. 공시 + 뉴스 → COLLECTING, DISCLOSURE · NEWS 행, 뉴스는 종목코드로 검색 · 제목 원문 그대로 · 제목에 종목명 없는 기사도 저장
  - L145: `assertThat(result.outcome()).isEqualTo(Outcome.COMPLETED);`
  - L146: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);`
  - L148: `assertThat(rows).extracting(EventSource::getSourceType)`
  - L150: `assertThat(rows.get(0).getTitle()).isEqualTo("업종 동향");`
- L161 `dartKeyError_newsOnly` — 2. DART 키 오류(010) → 목록 1회만 부르고 멈춤, 뉴스는 성공 → 뉴스만이라 SUMMARY_SKIPPED (Q-3)
  - L170: `assertThat(DART.requests("list")).isEqualTo(1);`
  - L171: `assertThat(result.runs()).filteredOn(r -> r.sourceType() == SourceType.DISCLOSURE)`
  - L172: `.singleElement().satisfies(r -> assertThat(r.success()).isFalse());`
  - L173: `assertThat(eventSourceRepository.findAllByAnalysisIdOrderByPublishedAt(analysis.getId()))`
- L181 `allFail_pending` — 3. 모든 수집기 실패(DART 010 · 네이버 401) → PENDING, 저장 0
  - L189: `assertThat(result.outcome()).isEqualTo(Outcome.ALL_FAILED);`
  - L190: `assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isZero();`
  - L191: `assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);`
  - L192: `assertThat(NAVER.requests()).isEqualTo(1);`
- L198 `macroIndicators_overHttp` — 6. 지수 · 지표 수집 — ECOS 경로 키 · 한투 토큰이 실려 가고 macro_indicators에 KOSPI · KOSDAQ · BASE_RATE · USD_KRW 저장
  - L210: `assertThat(result.outcome(code).success()).as(code.name()).isTrue();`
  - L212: `assertThat(ECOS.requests()).isEqualTo(2);`
  - L213: `assertThat(KIS.requests("index-daily")).isEqualTo(2);`
  - L214: `assertThat(jdbc.queryForList("""`
- L223 `noKeyLeak` — 7. 키 유출 없음 — 서버는 키를 받았지만 로그 · 메트릭 태그 · 던져진 예외 메시지에는 더미 키가 없다
  - L228: `Throwable dart = catchThrowable(() -> dartApiClient.list(CORP_CODE, LocalDate.of(2026, 11, 10), LocalDate.of(2026, 11, 12), "B"));`
  - L229: `Throwable ecos = catchThrowable(() -> ecosApiClient.search("731Y001", "0000001", LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 12)));`
  - L232: `Throwable dartDown = catchThrowable(() -> dartApiClient.list(CORP_CODE, LocalDate.of(2026, 11, 10), LocalDate.of(2026, 11, 12), "B"));`
  - L233: `Throwable ecosDown = catchThrowable(() -> ecosApiClient.search("731Y001", "0000001", LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 12)));`

### FakeEvidenceServersTest

- 소스: `backend/src/test/java/com/project/assetory/e2e/FakeEvidenceServersTest.java`
- 분류: 통합 테스트
- L72 `filter` — 1. 회사 · 유형 · 접수일 범위로 거르고 status 000, 없으면 013
  - L76: `assertThat(body.path("status").asText()).isEqualTo("000");`
  - L77: `assertThat(body.path("list")).hasSize(1);`
  - L78: `assertThat(body.path("list").get(0).path("rcept_no").asText()).isEqualTo("20261105900001");`
  - L79: `assertThat(body.path("list").get(0).path("rcept_dt").asText()).isEqualTo("20261105");`
- L88 `paging` — 1-b. page_no · page_count로 나누고 total_page를 알려 준다
  - L98: `assertThat(p1.path("total_count").asInt()).isEqualTo(3);`
  - L99: `assertThat(p1.path("total_page").asInt()).isEqualTo(2);`
  - L100: `assertThat(p1.path("list")).hasSize(2);`
  - L101: `assertThat(p2.path("page_no").asInt()).isEqualTo(2);`
- L107 `modes` — 2 · 3. 키 불일치 → 010, 모드 전환 010 · 020 · 연결 끊김
  - L110: `assertThat(json(get(url)).path("status").asText()).isEqualTo("010");`
  - L114: `assertThat(json(get(ok)).path("status").asText()).isEqualTo("010");`
  - L116: `assertThat(json(get(ok)).path("status").asText()).isEqualTo("020");`
  - L118: `assertThatThrownBy(() -> get(ok)).isInstanceOf(IOException.class);`
- L123 `corpCodeZip` — 4. corpCode.xml → 실제 ZIP(CORPCODE.xml), 등록한 상장사 + 비상장 1건(stock_code 공백)
  - L126: `assertThat(zip[0]).isEqualTo((byte) 'P');`
  - L127: `assertThat(zip[1]).isEqualTo((byte) 'K');`
  - L130: `assertThat(entry.getName()).isEqualTo("CORPCODE.xml");`
  - L132: `assertThat(xml).contains("<corp_code>00999901</corp_code>").contains("<stock_code>999901</stock_code>")`
- L141 `counts` — 6. 엔드포인트별 호출 횟수 · 마지막 요청 기록, 초기화
  - L146: `assertThat(DART.requests("corp-code")).isEqualTo(1);`
  - L147: `assertThat(DART.requests("list")).isEqualTo(1);`
  - L148: `assertThat(DART.lastQuery("list")).contains("pblntf_ty=B");`
  - L150: `assertThat(DART.requests("list")).isZero();`
- L173 `search` — 1 · 5. 한글 · 공백 query를 디코딩해 매칭, pubDate 최신순, start · display 페이지
  - L177: `assertThat(page1.path("total").asInt()).isEqualTo(5);`
  - L178: `assertThat(page1.path("items")).hasSize(2);`
  - L179: `assertThat(page1.path("items").get(0).path("title").asText()).isEqualTo("<b>테스트 전자</b> 기사 4");`
  - L180: `assertThat(page1.path("items").get(0).path("pubDate").asText()).isEqualTo("Thu, 05 Nov 2026 13:00:00 +0900");`
- L189 `modes` — 2 · 3. 헤더 키 불일치 → 401, 모드 401 · 429 · 연결 끊김
  - L190: `assertThat(naver("테스트 전자", 1, 10, NAVER_ID, "wrong").statusCode()).isEqualTo(401);`
  - L191: `assertThat(naver("테스트 전자", 1, 10, "wrong", NAVER_SECRET).statusCode()).isEqualTo(401);`
  - L194: `assertThat(naver("테스트 전자", 1, 10, NAVER_ID, NAVER_SECRET).statusCode()).isEqualTo(401);`
  - L196: `assertThat(naver("테스트 전자", 1, 10, NAVER_ID, NAVER_SECRET).statusCode()).isEqualTo(429);`
- L203 `counts` — 6. 호출 횟수 기록 · 초기화
  - L207: `assertThat(NAVER.requests()).isEqualTo(2);`
  - L209: `assertThat(NAVER.requests()).isZero();`
  - L210: `assertThat(json(naver("테스트 전자", 1, 10, NAVER_ID, NAVER_SECRET).body()).path("items")).isEmpty();`
- L237 `filter` — 1. 경로에서 통계표 · 기간 · 항목을 읽어 거르고 날짜 오름차순으로, 없으면 INFO-200
  - L242: `assertThat(times).containsExactly("20261104", "20261105");`
  - L243: `assertThat(body.path("StatisticSearch").path("row").get(0).path("ITEM_CODE1").asText()).isEqualTo("0000001");`
  - L244: `assertThat(body.path("StatisticSearch").path("row").get(0).path("DATA_VALUE").asText()).isEqualTo("1400");`
  - L246: `assertThat(json(get(ecos(ECOS_KEY, "731Y001", "20261201", "20261231", "0000001"))).path("RESULT").path("CODE").asText())`
- L252 `modes` — 2 · 3. 경로 키 불일치 → INFO-100, 모드 INFO-100 · INFO-200 · ERROR-602 · 연결 끊김
  - L253: `assertThat(code(ecos("wrong", "731Y001", "20261101", "20261130", "0000001"))).isEqualTo("INFO-100");`
  - L256: `assertThat(code(ok)).isEqualTo("INFO-100");`
  - L258: `assertThat(code(ok)).isEqualTo("INFO-200");`
  - L260: `assertThat(code(ok)).isEqualTo("ERROR-602");`
- L267 `counts` — 6. 호출 횟수 · 마지막 통계표 기록, 초기화
  - L270: `assertThat(ECOS.requests()).isEqualTo(1);`
  - L271: `assertThat(ECOS.lastStatCode()).isEqualTo("722Y001");`
  - L273: `assertThat(ECOS.requests()).isZero();`

### FakeOpenAiServerTest

- 소스: `backend/src/test/java/com/project/assetory/e2e/FakeOpenAiServerTest.java`
- 분류: 통합 테스트
- L94 `registered` — 등록한 종목 → 등록 문장 · 토큰 수가 OpenAiCompletion으로 해석된다, 종목별 요청 수를 센다
  - L99: `assertThat(completion.text()).isEqualTo("같은 날 \"더미 공시\" 공시가 있었습니다.");`
  - L100: `assertThat(completion.promptTokens()).isPositive();`
  - L101: `assertThat(completion.completionTokens()).isPositive();`
  - L102: `assertThat(SERVER.requests("더미전자")).isEqualTo(1);`
- L108 `defaultSummary` — 등록이 없으면 기본 문장(D3)
  - L109: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("미등록종목")).text())`
- L115 `resetClears` — reset — 등록 · 요청 수 · 기본 모드를 모두 지운다
  - L122: `assertThat(SERVER.requests()).isZero();`
  - L123: `assertThat(SERVER.requests("더미전자")).isZero();`
  - L124: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text())`
  - L126: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("미등록종목")).text())`
- L137 `prefixName` — 앞부분이 같은 이름(더미전자 / 더미전자우) — 긴 이름이 이긴다
  - L141: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자우")).text()).isEqualTo("우선주 문장입니다.");`
  - L142: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text()).isEqualTo("본주 문장입니다.");`
- L147 `otherStockInTitle` — 공시 제목에 다른 등록 종목명이 나와도 먼저 나오는 종목(첫 줄)으로 고른다
  - L152: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", message).text()).isEqualTo("가나화학 문장입니다.");`
  - L153: `assertThat(SERVER.requests("가나화학")).isEqualTo(1);`
  - L154: `assertThat(SERVER.requests("더미전자")).isZero();`
- L164 `wrongKey` — 키가 다르면 401 → AUTH(재시도 안 함)
  - L167: `assertThat(type).isEqualTo(OpenAiErrorType.AUTH);`
  - L168: `assertThat(type.isRetryable()).isFalse();`
- L173 `unauthorized` — UNAUTHORIZED 등록 → AUTH
  - L175: `assertThat(errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")))).isEqualTo(OpenAiErrorType.AUTH);`
- L180 `serverError` — SERVER_ERROR 등록 → 500 → SERVER_ERROR(재시도 대상), 서버 호출은 정확히 1회(클라이언트 내부 재시도 없음)
  - L185: `assertThat(type).isEqualTo(OpenAiErrorType.SERVER_ERROR);`
  - L186: `assertThat(type.isRetryable()).isTrue();`
  - L187: `assertThat(SERVER.requests("더미전자")).isEqualTo(1);`
  - L188: `assertThat(SERVER.requests()).isEqualTo(1);`
- L193 `mixedPerStock` — 한 번에 섞기 — A 정상 · B 500 · C 지연이 같은 서버에서 동시에 동작한다(FAKE-3 데모 조건)
  - L199: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("가종목")).text()).isEqualTo("가종목 문장입니다.");`
  - L200: `assertThat(errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("나종목")))).isEqualTo(OpenAiErrorType.SERVER_ERROR);`
  - L201: `assertThat(errorOf(() -> shortTimeout.complete(LlmPurpose.CAUSE, "지시문", user("다종목")))).isEqualTo(OpenAiErrorType.NETWORK_ERROR);`
- L206 `defaultMode` — 전역 기본 모드 — 등록이 없는 종목에만 적용된다
  - L210: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text()).isEqualTo("등록 문장입니다.");`
  - L211: `assertThat(errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("미등록종목"))))`
- L222 `timeout` — 지연이 읽기 타임아웃보다 길면 NETWORK_ERROR(재시도 대상)
  - L226: `assertThat(type).isEqualTo(OpenAiErrorType.NETWORK_ERROR);`
  - L227: `assertThat(type.isRetryable()).isTrue();`
- L232 `slowButInTime` — 지연이 타임아웃보다 짧으면 정상 응답
  - L234: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text())`
- L240 `slowDoesNotBlockOthers` — 지연 요청이 처리 중이어도 다른 요청은 바로 응답한다(단일 디스패치 스레드가 아님)
  - L252: `assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("빠른종목")).text()).isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);`
  - L253: `assertThat(Duration.ofNanos(System.nanoTime() - start)).isLessThan(Duration.ofSeconds(1));`
- L259 `stopDoesNotWait` — stop() — 대기 중인 지연 요청이 있어도 바로 끝난다
  - L279: `assertThat(Duration.ofNanos(System.nanoTime() - start)).isLessThan(Duration.ofSeconds(2));`
- L297 `validates` — model · max_completion_tokens · system/user 메시지가 없거나 형식이 다르면 400, 맞으면 200
  - L299: `assertThat(post("{\"model\":\"m\",\"max_completion_tokens\":300,\"messages\":" + messages + "}")).isEqualTo(200);`
  - L300: `assertThat(post("{\"max_completion_tokens\":300,\"messages\":" + messages + "}")).isEqualTo(400);`
  - L301: `assertThat(post("{\"model\":\"m\",\"messages\":" + messages + "}")).isEqualTo(400);`
  - L302: `assertThat(post("{\"model\":\"m\",\"max_completion_tokens\":300,\"messages\":[{\"role\":\"user\",\"content\":\"u\"}]}"))`
- L331 `registeredSentences` — 실제 조립 메시지로 매칭되고, 등록한 정상 문장은 통과 · 금지 표현 문장은 CAUSAL로 걸린다
  - L334: `assertThat(guard.check(ok, prompt.guardContext()).violations()).isEmpty();`
  - L338: `assertThat(guard.check(bad, prompt.guardContext()).violations()).containsExactly(OutputRule.CAUSAL);`
- L343 `defaultPasses` — 기본 문장은 어떤 입력에서도 출력 검사를 통과한다(숫자 · 날짜 관계 단정 · 금지 표현 없음, D3)
  - L344: `assertThat(guard.check(FakeOpenAiServer.DEFAULT_SUMMARY, prompt.guardContext()).violations()).isEmpty();`
  - L345: `assertThat(guard.check(FakeOpenAiServer.DEFAULT_SUMMARY, new com.project.assetory.ai.guard.OutputGuardContext(`

### DemoScenarioTest

- 소스: `backend/src/test/java/com/project/assetory/fake/DemoScenarioTest.java`
- 분류: 단위 테스트
- L62 `weekdaysOnlyEndingBeforeBase` — 평일만 만들고, 마지막 날은 기동일 직전 평일 — 기동일 당일은 없다
  - L65: `assertThat(calendar).hasSize(DemoScenario.DEMO1_DAYS);`
  - L66: `assertThat(calendar).allMatch(d -> d.getDayOfWeek() != DayOfWeek.SATURDAY && d.getDayOfWeek() != DayOfWeek.SUNDAY);`
  - L67: `assertThat(calendar).isSorted().doesNotHaveDuplicates().doesNotContain(BASE);`
  - L68: `assertThat(calendar.get(calendar.size() - 1)).isEqualTo(LocalDate.of(2026, 10, 29));`
- L73 `weekendAndMondayBase` — 월요일 · 토요일 기동이면 마지막 날은 직전 금요일
  - L76: `assertThat(last(DemoScenario.of(LocalDate.of(2026, 11, 2)).calendar())).isEqualTo(friday);`
  - L77: `assertThat(last(DemoScenario.of(LocalDate.of(2026, 10, 31)).calendar())).isEqualTo(friday);`
- L82 `daysPerUser` — 계정별 기록 날짜는 달력의 끝에서부터 — demo1 400일, demo2 30일, demo3 1일, demo4 0일
  - L85: `assertThat(SCENARIO.plan(DemoUser.DEMO1).days()).extracting(Day::date).isEqualTo(calendar);`
  - L86: `assertThat(SCENARIO.plan(DemoUser.DEMO2).days()).extracting(Day::date)`
  - L88: `assertThat(SCENARIO.plan(DemoUser.DEMO3).days()).extracting(Day::date).containsExactly(last(calendar));`
  - L89: `assertThat(SCENARIO.plan(DemoUser.DEMO4).days()).isEmpty();`
- L99 `deterministic` — 같은 기준 날짜면 같은 결과 — 고정 시드
  - L102: `assertThat(again.prices()).isEqualTo(SCENARIO.prices());`
  - L104: `assertThat(again.plan(user)).isEqualTo(SCENARIO.plan(user));`
- L116 `surgeAndPlunge` — 전 거래일 대비 +5% 초과 상승일과 −5% 초과 하락일이 각각 있고, 그날 기록은 COMPLETE
  - L117: `assertThat(changeRate(DemoScenario.SURGE_TICKER, SCENARIO.surgeDate())).isGreaterThan(new BigDecimal("5"));`
  - L118: `assertThat(changeRate(DemoScenario.PLUNGE_TICKER, SCENARIO.plungeDate())).isLessThan(new BigDecimal("-5"));`
  - L119: `assertThat(status(day(SCENARIO.surgeDate()))).contains(SnapshotStatus.COMPLETE);`
  - L120: `assertThat(status(day(SCENARIO.plungeDate()))).contains(SnapshotStatus.COMPLETE);`
- L125 `additionalBuy` — 추가 매수 1회 — 매수일부터 수량이 늘고, 그 전후로는 바뀌지 않는다
  - L131: `assertThat(distinct).hasSize(2);`
  - L132: `assertThat(distinct.get(1)).isGreaterThan(distinct.get(0));`
  - L133: `assertThat(quantity(day(SCENARIO.buyDate()), ticker)).isEqualByComparingTo(distinct.get(1));`
  - L134: `assertThat(quantity(previousDay(SCENARIO.buyDate()), ticker)).isEqualByComparingTo(distinct.get(0));`
- L139 `fullSale` — 전량 매도 1회 — 매도일 전날까지 보유, 매도일부터 기록 · 현재 보유 목록에 없다
  - L142: `assertThat(quantity(previousDay(SCENARIO.saleDate()), ticker)).isPositive();`
  - L143: `assertThat(plan.days()).filteredOn(d -> !d.date().isBefore(SCENARIO.saleDate()))`
  - L145: `assertThat(plan.currentHoldings()).noneMatch(h -> h.ticker().equals(ticker));`
- L150 `currentHoldingsMatchLastDay` — 현재 보유 종목 수량 = 마지막 날 기록 수량, 평균 매입가는 양수
  - L153: `assertThat(plan.currentHoldings()).hasSameSizeAs(last.account().holdings());`
  - L154: `assertThat(plan.currentHoldings()).allSatisfy(h -> {`
  - L155: `assertThat(h.quantity()).isEqualByComparingTo(quantity(last, h.ticker()));`
  - L156: `assertThat(h.averagePrice()).isPositive();`
- L184 `demo1` — demo1: PARTIAL 3일 · FAILED 1일, 나머지는 COMPLETE
  - L187: `assertThat(count(plan, SnapshotStatus.PARTIAL)).isEqualTo(3);`
  - L188: `assertThat(count(plan, SnapshotStatus.FAILED)).isEqualTo(1);`
  - L189: `assertThat(count(plan, SnapshotStatus.COMPLETE)).isEqualTo(DemoScenario.DEMO1_DAYS - 4);`
- L194 `demo2` — demo2: 연동 상태 AUTH_FAILED, 최근 2일만 PARTIAL
  - L198: `assertThat(plan.accountStatus()).isEqualTo(ConnectedAccountStatus.AUTH_FAILED);`
  - L199: `assertThat(days.subList(days.size() - 2, days.size()))`
  - L201: `assertThat(days.subList(0, days.size() - 2))`
- L207 `demo3AndDemo4` — demo3: 연동 계좌 1개, 기록 1일 COMPLETE · demo4: 자산 · 기록 없음
  - L211: `assertThat(demo3.accountStatus()).isEqualTo(ConnectedAccountStatus.ACTIVE);`
  - L212: `assertThat(status(demo3.days().get(0))).contains(SnapshotStatus.COMPLETE);`
  - L213: `assertThat(demo4.accountStatus()).isNull();`
  - L214: `assertThat(demo4.manualTypes()).isEmpty();`
- L225 `failedTargetsAreNullNotZero` — 실패 대상은 0이 아니라 값 없음(null) — 그 외 값은 모두 양수
  - L230: `assertThat(day.account().deposit()).isNotNull().isPositive();`
  - L231: `assertThat(day.account().holdings()).allSatisfy(h -> {`
  - L232: `assertThat(h.quantity()).isPositive();`
  - L234: `assertThat(h.price()).isPositive();`
- L253 `priceFailureMatchesPriceList` — 시세 실패로 둔 (종목, 날짜)는 시세 목록에도 없다 — 같은 날짜 시세는 모든 계정이 공유
  - L263: `assertThat(listed).isEmpty();`
  - L265: `assertThat(listed).contains(h.price());`
- L274 `pricesPositive` — 모든 시세는 양수, 종목명이 있다
  - L275: `assertThat(SCENARIO.prices()).isNotEmpty();`
  - L277: `assertThat(DemoScenario.stockName(ticker)).isNotBlank();`
  - L278: `assertThat(points).allSatisfy(p -> assertThat(p.close()).isPositive());`
- L293 `recentSurge` — 1. 신규 이벤트(5평일 전) — 평일 · 그날 COMPLETE · 005930 보유 · 전일 대비 +6% 이상
  - L296: `assertThat(date).isEqualTo(SCENARIO.calendar().get(SCENARIO.calendar().size() - 1 - 5));`
  - L297: `assertThat(date.getDayOfWeek()).isNotIn(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY);`
  - L299: `assertThat(status(day)).contains(SnapshotStatus.COMPLETE);`
  - L300: `assertThat(quantity(day, DemoScenario.RECENT_SURGE_TICKER)).isPositive();`
- L308 `detectionDates` — 1-b. 감지 대상 이벤트일 = 200 · 45 · 10 · 5 · 1 · 0평일 전(1 = 작업 14 놓친 이벤트, 0 = 마지막 기록일 — 작업 13 변화 카드), 서로 겹치지 않는다
  - L309: `assertThat(SCENARIO.detectionDates()).containsExactly(`
  - L312: `assertThat(SCENARIO.detectionDates()).doesNotHaveDuplicates();`
- L317 `latestDrop` — 1-c. 변화 카드 시연(작업 13): 마지막 기록일 = 달력 마지막 날 · COMPLETE, 035720 · 069500은 보유 중이고 −5% 이하, 005930은 보유 중이고 이벤트가 아님(|변동률| < 5%)
  - L321: `assertThat(date).isEqualTo(calendar.get(calendar.size() - 1));`
  - L323: `assertThat(status(day)).contains(SnapshotStatus.COMPLETE);`
  - L325: `assertThat(quantity(day, ticker)).as(ticker).isPositive();`
  - L326: `assertThat(rate(closes(ticker), date)).as(ticker).isLessThanOrEqualTo(new BigDecimal("-5"));`
- L336 `missedEvent` — 
  - L340: `assertThat(date).isEqualTo(calendar.get(calendar.size() - 2));`
  - L342: `assertThat(status(day)).contains(SnapshotStatus.COMPLETE);`
  - L343: `assertThat(DemoScenario.MISSED_UP_TICKER).isEqualTo("069500");`
  - L344: `assertThat(quantity(day, DemoScenario.MISSED_UP_TICKER)).isPositive();`
- L354 `demo3LatestDropNotification` — 
  - L358: `assertThat(demo3.days()).extracting(Day::date).containsExactly(date);`
  - L360: `assertThat(status(day)).contains(SnapshotStatus.COMPLETE);`
  - L361: `assertThat(quantity(day, "035720")).isPositive();`
  - L362: `assertThat(quantity(day, "069500")).isNull();`
- L368 `evidenceTargets` — 1-d. 근거 수집 대상 = 감지가 만든 demo1 분석 전부 — 1평일 전 069500 · 마지막 기록일 035720 · 069500 포함(빠지면 분석이 PENDING으로 남는다)
  - L369: `assertThat(SCENARIO.evidenceTargets()).containsExactly(`
- L387 `indexPattern` — 3. 지수: 45평일 전(급락일)은 KOSPI · KOSDAQ가 같은 방향으로 크게(−2.5% 이하), 200 · 5평일 전과 나머지 날은 평탄(±1% 미만)
  - L390: `assertThat(series).extracting(DemoScenario.SeriesPoint::date).isEqualTo(SCENARIO.calendar());`
  - L391: `assertThat(rate(series, SCENARIO.plungeDate())).as(code + " 급락일").isLessThanOrEqualTo(new BigDecimal("-2.5"));`
  - L395: `assertThat(rate(series, date).abs()).as(code + " " + date).isLessThan(BigDecimal.ONE);`
- L402 `marketMoveDemo` — 3-a. 시장 동반 시연(Q-2): 급락일 069500(ETF)은 −5% 이하로 감지 대상이고, KOSPI 대비 판정이 MARKET_MOVE
  - L408: `assertThat(etf).isLessThanOrEqualTo(new BigDecimal("-5"));`
  - L409: `assertThat(quantity(SCENARIO.plan(DemoUser.DEMO1).days().stream().filter(d -> d.date().equals(date)).findFirst().orElseThrow(),`
  - L412: `assertThat(com.project.assetory.analysis.domain.EvidenceStatusCalculator`
- L419 `macroSeries` — 3-b. 거시지표: 기준금리 · 원/달러 — 데모 기간 전체 평일, 값은 양수
  - L422: `assertThat(series).extracting(DemoScenario.SeriesPoint::date).isEqualTo(SCENARIO.calendar());`
  - L423: `assertThat(series).allSatisfy(p -> assertThat(p.value()).isPositive());`
- L429 `disclosures` — 공시: 5평일 · 45평일 전 이벤트 종목에만, 접수일은 이벤트일 전후 1일 안 · 접수번호 앞 8자리 = 접수일, 200평일 전은 없음
  - L432: `assertThat(list).isNotEmpty();`
  - L433: `assertThat(list).allSatisfy(d -> {`
  - L434: `assertThat(d.receiptNo()).hasSize(14).startsWith(d.receiptDate().format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE));`
  - L435: `assertThat(d.type()).matches("[A-J]");`
- L448 `articles` — 4. 기사(5평일 전만): 15:30 이후 1건 이상 · 장중 1건 이상 · 제목에 종목명 없는 1건 · 같은 원문 URL 1건, 45 · 200평일 전 기사 없음
  - L455: `assertThat(list).allSatisfy(a -> {`
  - L456: `assertThat(a.query()).isEqualTo(DemoScenario.RECENT_SURGE_TICKER); // 수집기는 종목코드로 검색한다(B0 N4)`
  - L457: `assertThat(within(a.pubDate().toLocalDate(), date)).isTrue();`
  - L460: `assertThat(list).anyMatch(a -> a.pubDate().toLocalDate().equals(date) && !a.pubDate().toLocalTime().isBefore(close));`
- L469 `newsOnlyDemo` — 4-b. 뉴스만 시연(Q-3): 10평일 전 035720은 +5% 이상 · 보유 중, 기사 2건(장중 · 장 마감 후) · 그날 전후 공시 0건 → RELATED_FOUND · 요약 입력 없음
  - L476: `assertThat(change).isGreaterThanOrEqualTo(new BigDecimal("5"));`
  - L477: `assertThat(quantity(SCENARIO.plan(DemoUser.DEMO1).days().stream().filter(d -> d.date().equals(date)).findFirst().orElseThrow(),`
  - L479: `assertThat(news).hasSize(SCENARIO.expectedNewsOnlyCount())`
  - L480: `.allSatisfy(a -> assertThat(a.pubDate().toLocalDate()).isEqualTo(date));`
- L496 `backfillOnlyDemo` — 4-c. 소급 전용 시연(Q-4): 15평일 전 000660은 +5% 이상 · 공시 1건 · 기사 0건, 그날 데모 계정 누구도 보유하지 않고 감지 시드 대상도 아니다
  - L502: `assertThat(change).isGreaterThanOrEqualTo(new BigDecimal("5"));`
  - L503: `assertThat(SCENARIO.disclosures()).filteredOn(d -> d.ticker().equals(ticker) && within(d.receiptDate(), date)).hasSize(1);`
  - L504: `assertThat(SCENARIO.articles()).noneMatch(a -> a.query().equals(ticker));`
  - L505: `assertThat(SCENARIO.detectionDates()).doesNotContain(date);`
- L517 `deterministic` — 5. 결정성 — 같은 기준일이면 지수 · 지표 · 공시 · 기사가 같다
  - L520: `assertThat(again.indexes()).isEqualTo(SCENARIO.indexes());`
  - L521: `assertThat(again.macro()).isEqualTo(SCENARIO.macro());`
  - L522: `assertThat(again.disclosures()).isEqualTo(SCENARIO.disclosures());`
  - L523: `assertThat(again.articles()).isEqualTo(SCENARIO.articles());`

### DemoSummarySeederIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/fake/DemoSummarySeederIntegrationTest.java`
- 분류: 통합 테스트
- L97 `analyzedAndFailed` — 성공 대상 → ANALYZED(등록 문장이 출력 검사 통과, 시도 1, summary_provided), 실패 대상 → FAILED(500, 시도 1), 호출은 대상마다 1회
  - L106: `assertThat(ok).containsEntry("analysis_status", "ANALYZED").containsEntry("ai_summary", DemoSummarySeeder.SUMMARY_TEXT);`
  - L107: `assertThat(((Number) ok.get("summary_attempts")).intValue()).isEqualTo(1);`
  - L108: `assertThat(provided(success)).containsOnly(true);`
  - L111: `assertThat(failed).containsEntry("analysis_status", "FAILED");`
- L127 `skippedSameStockUntouched` — 같은 종목명의 SUMMARY_SKIPPED 분석(뉴스만)은 대상이 아니라 그대로 — 실패 시나리오가 걸려 있어도 그 분석으로는 호출 0
  - L133: `assertThat(row(newsOnly)).containsEntry("analysis_status", "SUMMARY_SKIPPED");`
  - L134: `assertThat(((Number) row(newsOnly).get("summary_attempts")).intValue()).isZero();`
  - L135: `assertThat(OPENAI.requests(failure.stockName())).isEqualTo(1);`
- L140 `missingTarget` — 대상 분석이 없으면 건너뛰고 결과에 남긴다 — 호출 0
  - L143: `assertThat(results).containsExactly("Z00000@" + D + "=NOT_FOUND");`
  - L144: `assertThat(OPENAI.requests()).isZero();`

### FakeEvidenceConfigTest

- 소스: `backend/src/test/java/com/project/assetory/fake/FakeEvidenceConfigTest.java`
- 분류: 통합 테스트
- L25 `wiresFakeServers` — 가짜 DART · 네이버 · ECOS 서버가 fake yml 더미 키로 뜨고, 등록기가 assetory.dart · naver · ecos.base-url을 각 서버 주소로 등록한다
  - L27: `assertThat(context).hasNotFailed();`
  - L34: `assertThat(registered).containsOnly(`
  - L39: `assertThat(env.getProperty("assetory.dart.api-key")).startsWith("fake-only-");`
  - L40: `assertThat(env.getProperty("assetory.naver.client-id")).startsWith("fake-only-");`

### FakeOpenAiConfigTest

- 소스: `backend/src/test/java/com/project/assetory/fake/FakeOpenAiConfigTest.java`
- 분류: 통합 테스트
- L51 `fakeYml` — fake yml — OpenAI 키 · 모델은 fake 전용 더미 값
  - L54: `assertThat(p.apiKey()).isEqualTo("fake-only-openai-api-key");`
  - L55: `assertThat(p.model()).isEqualTo("fake-only-model");`
  - L56: `assertThat(p.hasApiKey()).isTrue();`
  - L57: `assertThat(p.hasModel()).isTrue();`
- L63 `registrar` — 등록기가 assetory.ai.openai.base-url 하나만 가짜 서버 주소(/v1)로 등록한다
  - L68: `assertThat(registered).containsOnly(Map.entry("assetory.ai.openai.base-url", server.baseUrl()));`
  - L69: `assertThat(server.baseUrl()).startsWith("http://127.0.0.1:").endsWith("/v1");`
- L74 `guardBlocksRealBaseUrl` — 기동 시 검사 — base-url이 가짜 서버가 아니면(등록기 미적용 · 환경변수 덮어쓰기) 기동 실패(D4)
  - L76: `assertThat(context).hasFailed();`
  - L77: `assertThat(context.getStartupFailure()).rootCause().isInstanceOf(IllegalStateException.class)`
- L84 `guardChecksKey` — 기동 시 검사 — 가짜 서버 주소 + fake 키면 통과, 키가 fake 더미가 아니거나 없으면 실패
  - L87: `assertThat(FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, "fake-only-openai-api-key"), fake).baseUrl())`
  - L89: `assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, "TEST-ONLY-NOT-FAKE-KEY"), fake))`
  - L91: `assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, ""), fake))`
  - L93: `assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(`
- L100 `guardMessageHidesKey` — 검사 실패 메시지에 키 값이 들어가지 않는다(AGENTS 9장)
  - L102: `assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, "TEST-ONLY-NOT-FAKE-KEY"), fake))`

### FakeProfileIsolationTest

- 소스: `backend/src/test/java/com/project/assetory/fake/FakeProfileIsolationTest.java`
- 분류: 통합 테스트
- L19 `noFakeBeansInIntegrationContext` — 통합 테스트 컨텍스트에는 가짜 CODEF · 가짜 한투 · 데모 시드 · fake 설정 빈이 없고 fake 프로필도 꺼져 있다
  - L20: `assertThat(context.getBeanNamesForType(FakeCodefApiClient.class)).isEmpty();`
  - L21: `assertThat(context.getBeanNamesForType(FakeKisServer.class)).isEmpty();`
  - L22: `assertThat(context.getBeanNamesForType(FakeInfraConfig.class)).isEmpty();`
  - L23: `assertThat(context.getBeanNamesForType(FakeKisConfig.class)).isEmpty();`
- L32 `noFakeEvidenceBeansInIntegrationContext` — 근거 · 지표용 가짜 서버(DART · 네이버 · ECOS)와 FakeEvidenceConfig 빈도 없고, base-url은 실제 기본값 그대로다 (B5)
  - L33: `assertThat(context.getBeanNamesForType(FakeEvidenceConfig.class)).isEmpty();`
  - L34: `assertThat(context.getBeanNamesForType(com.project.assetory.e2e.FakeDartServer.class)).isEmpty();`
  - L35: `assertThat(context.getBeanNamesForType(com.project.assetory.e2e.FakeNaverNewsServer.class)).isEmpty();`
  - L36: `assertThat(context.getBeanNamesForType(com.project.assetory.e2e.FakeEcosServer.class)).isEmpty();`
- L44 `noFakeOpenAiBeansInIntegrationContext` — 가짜 OpenAI 서버 · FakeOpenAiConfig 빈이 없고, OpenAI base-url은 실제 기본값 · 키는 fake 더미가 아니다 (FAKE-1)
  - L45: `assertThat(context.getBeanNamesForType(FakeOpenAiConfig.class)).isEmpty();`
  - L46: `assertThat(context.getBeanNamesForType(com.project.assetory.e2e.FakeOpenAiServer.class)).isEmpty();`
  - L47: `assertThat(context.getEnvironment().getProperty("assetory.ai.openai.base-url")).isEqualTo("https://api.openai.com/v1");`
  - L48: `assertThat(context.getEnvironment().getProperty("assetory.ai.openai.api-key", "")).doesNotStartWith("fake-only-");`

### ActuatorIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/global/config/ActuatorIntegrationTest.java`
- 분류: 통합 테스트
- L46 `apiPort_noActuator` — API 포트에서는 actuator가 없다 — 비인증은 기존 규칙대로 401, 인증해도 404
  - L47: `assertThat(getApi("/actuator/prometheus", null).getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);`
  - L50: `assertThat(getApi("/actuator/prometheus", token).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);`
  - L51: `assertThat(getApi("/actuator/health", token).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);`
- L56 `managementPort_prometheus` — 관리 포트 prometheus는 인증 없이 200, HTTP · repository 지표와 공통 태그가 있다
  - L63: `assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);`
  - L64: `assertThat(res.getBody())`
- L77 `managementPort_uriTemplate` — uri 태그는 실제 값이 아니라 경로 템플릿으로 남는다 — 카디널리티 · 식별자 노출 방지
  - L89: `assertThat(serverLines)`
- L96 `managementPort_healthWithoutDetails` — 관리 포트 health는 200이고 구성요소 상세를 보여주지 않는다
  - L99: `assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);`
  - L100: `assertThat(res.getBody()).contains("\"status\":\"UP\"").doesNotContain("components");`
- L105 `managementPort_otherEndpointsHidden` — health · prometheus 외 엔드포인트는 관리 포트에서도 열리지 않는다
  - L106: `assertThat(getManagement("/actuator/env").getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);`
  - L107: `assertThat(getManagement("/actuator/metrics").getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);`
  - L108: `assertThat(getManagement("/actuator/heapdump").getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);`
  - L109: `assertThat(getManagement("/actuator").getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);`

### AppTimeZoneTest

- 소스: `backend/src/test/java/com/project/assetory/global/config/AppTimeZoneTest.java`
- 분류: 단위 테스트
- L28 `appliesSeoulOverUtc` — 서버가 UTC로 떠도 apply() 뒤 JVM 기본 시간대는 Asia/Seoul
  - L33: `assertThat(TimeZone.getDefault().getID()).isEqualTo("Asia/Seoul");`
  - L34: `assertThat(ZoneId.systemDefault()).isEqualTo(ZoneId.of("Asia/Seoul"));`
- L39 `zoneConstant` — 기준 시간대 상수는 Asia/Seoul
  - L40: `assertThat(AppTimeZone.ZONE).isEqualTo(ZoneId.of("Asia/Seoul"));`

### SwaggerDisabledIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/global/config/SwaggerDisabledIntegrationTest.java`
- 분류: 통합 테스트
- L15 `apiDocs_disabled` — 기본값(꺼짐)이면 API 문서 경로는 인증 없이 401
  - L17: `.andExpect(status().isUnauthorized());`
- L22 `swaggerUi_disabled` — 기본값(꺼짐)이면 Swagger UI 경로는 인증 없이 401
  - L24: `.andExpect(status().isUnauthorized());`

### SwaggerIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/global/config/SwaggerIntegrationTest.java`
- 분류: 통합 테스트
- L23 `apiDocs_enabled` — 켜져 있으면 API 문서에 전체 경로와 JWT 인증 방식이 들어 있다
  - L25: `.andExpect(status().isOk())`
  - L26: `.andExpect(jsonPath("$.paths['/api/auth/login']").exists())`
  - L27: `.andExpect(jsonPath("$.paths['/api/codef/connect']").exists())`
  - L28: `.andExpect(jsonPath("$.paths['/api/assets']").exists())`
- L34 `apiDocs_multipartFieldsInFormBody` — multipart API의 문자열 필드는 query가 아닌 폼 필드로 문서화된다 — 비밀번호가 URL에 실리지 않게
  - L38: `.andExpect(status().isOk())`
  - L39: `.andExpect(jsonPath(connect + ".parameters[?(@.in == 'query')]").isEmpty())`
  - L40: `.andExpect(jsonPath(form + ".properties.password").exists())`
  - L41: `.andExpect(jsonPath(form + ".properties.accountPassword").exists())`
- L49 `apiDocs_holdingItemSchemasSeparate` — 같은 단순 이름의 응답 record가 서로의 스키마를 덮어쓰지 않는다 — /api/assets 종목과 자산 기록 상세 종목
  - L52: `.andExpect(status().isOk())`
  - L54: `.andExpect(jsonPath(schemas + ".HoldingItem.properties.evalAmount").exists())`
  - L55: `.andExpect(jsonPath(schemas + ".HoldingItem.properties.profitLossRate").exists())`
  - L56: `.andExpect(jsonPath(schemas + ".HoldingItem.properties.price").doesNotExist())`
- L67 `apiDocs_snapshotNestedSchemaNames` — 자산 기록 응답의 내부 record 스키마 이름 = 바깥 응답 이름 + 내부 이름 — 일반 이름(Record · Point · Comparison 등)으로 겹치지 않는다
  - L70: `.andExpect(status().isOk())`
  - L71: `.andExpect(jsonPath(schemas + ".AssetChangeComparison").exists())`
  - L72: `.andExpect(jsonPath(schemas + ".AssetChangeLatestRecord").exists())`
  - L73: `.andExpect(jsonPath(schemas + ".AssetChangeAssetClassChanges").exists())`
- L89 `apiDocs_detectionSettings` — 감지 설정 API 3개(GET 목록 · PUT · DELETE)와 응답 스키마가 문서에 있다 (A2)
  - L92: `.andExpect(status().isOk())`
  - L93: `.andExpect(jsonPath("$.paths['/api/detection-settings'].get").exists())`
  - L94: `.andExpect(jsonPath(item + ".put").exists())`
  - L95: `.andExpect(jsonPath(item + ".delete").exists())`
- L102 `apiDocs_snapshotDetailEventItem` — 자산 기록 상세의 이벤트 항목 스키마 = SnapshotDetailEventItem (A6, AGENTS 6장 이름 규칙)
  - L105: `.andExpect(status().isOk())`
  - L106: `.andExpect(jsonPath(schemas + ".SnapshotDetailEventItem.properties.changeRate").exists())`
  - L107: `.andExpect(jsonPath(schemas + ".SnapshotDetailEventItem.properties.backfilled").exists())`
  - L108: `.andExpect(jsonPath(schemas + ".SnapshotDetailResponse.properties.events.items.$ref")`
- L115 `swaggerUi_enabled` — 켜져 있으면 Swagger UI 화면이 인증 없이 열린다
  - L117: `.andExpect(status().isOk());`

### AesEncryptConverterTest

- 소스: `backend/src/test/java/com/project/assetory/global/crypto/AesEncryptConverterTest.java`
- 분류: 단위 테스트
- L15 `roundtrip` — DB 저장 값은 평문과 다르고, 읽으면 원본으로 복원
  - L20: `assertThat(column).isNotEqualTo(plain);`
  - L21: `assertThat(converter.convertToEntityAttribute(column)).isEqualTo(plain);`
- L26 `nullInput_returnsNull` — null 입력 → null 반환 (NPE 없음)
  - L27: `assertThat(converter.convertToDatabaseColumn(null)).isNull();`
  - L28: `assertThat(converter.convertToEntityAttribute(null)).isNull();`

### AesEncryptionUtilTest

- 소스: `backend/src/test/java/com/project/assetory/global/crypto/AesEncryptionUtilTest.java`
- 분류: 단위 테스트
- L23 `encrypt_decrypt_roundtrip` — 암호화 후 복호화 → 원본 문자열 복원
  - L25: `assertThat(util.decrypt(util.encrypt(plain))).isEqualTo(plain);`
- L31 `sameInput_producesDifferentCiphertext` — 동일 평문도 매 호출마다 다른 암호문 생성 (랜덤 IV)
  - L37: `assertThat(first).isNotEqualTo(second).isNotEqualTo(plain);`
  - L38: `assertThat(util.decrypt(first)).isEqualTo(util.decrypt(second));`
- L43 `storedFormat_ivPrefixed` — 암호문 앞 12바이트는 IV, 전체 길이는 IV + 평문 + 태그 16바이트
  - L46: `assertThat(combined).hasSize(12 + 3 + 16);`
- L51 `tamperedCiphertext_fails` — 암호문 본문을 변조하면 복호화 실패
  - L57: `assertThatThrownBy(() -> util.decrypt(tampered)).isInstanceOf(CryptoException.class);`
- L62 `tamperedIv_fails` — IV를 변조해도 복호화 실패
  - L68: `assertThatThrownBy(() -> util.decrypt(tampered)).isInstanceOf(CryptoException.class);`
- L73 `differentKey_fails` — 다른 키로 암호화한 값은 복호화 실패
  - L76: `assertThatThrownBy(() -> util.decrypt(encrypted)).isInstanceOf(CryptoException.class);`
- L81 `malformedCiphertext_fails` — 길이가 모자라거나 Base64가 아닌 값은 복호화 실패
  - L84: `assertThatThrownBy(() -> util.decrypt(tooShort)).isInstanceOf(CryptoException.class);`
  - L85: `assertThatThrownBy(() -> util.decrypt("not-base64!!")).isInstanceOf(CryptoException.class);`

### AesKeyStartupTest

- 소스: `backend/src/test/java/com/project/assetory/global/crypto/AesKeyStartupTest.java`
- 분류: 통합 테스트
- L19 `missingKey_failsStartup` — 키 누락 → 기동 실패
  - L21: `assertThat(context).hasFailed();`
  - L22: `assertThat(context.getStartupFailure()).rootCause()`
- L30 `blankKey_failsStartup` — 빈 문자열 키 → 기동 실패
  - L32: `.run(context -> assertThat(context).hasFailed());`
- L37 `wrongLengthKey_failsStartup` — 32바이트가 아닌 키 → 기동 실패
  - L42: `assertThat(context).hasFailed();`
  - L43: `assertThat(context.getStartupFailure()).rootCause().hasMessageContaining("32바이트");`
- L49 `nonBase64Key_failsStartup` — Base64가 아닌 키 → 기동 실패
  - L51: `.run(context -> assertThat(context).hasFailed());`
- L56 `validKey_starts` — Base64 32바이트 키 → 정상 기동
  - L58: `.run(context -> assertThat(context).hasNotFailed().hasSingleBean(AesEncryptionUtil.class));`

### HashUtilTest

- 소스: `backend/src/test/java/com/project/assetory/global/crypto/HashUtilTest.java`
- 분류: 단위 테스트
- L13 `knownVector` — SHA-256 표준 테스트 벡터(\"abc\")와 일치
  - L14: `assertThat(HashUtil.sha256Hex("abc"))`
  - L16: `assertThat(HashUtil.sha256Base64("abc"))`
- L22 `deterministic` — 같은 입력은 같은 해시, 다른 입력은 다른 해시
  - L23: `assertThat(HashUtil.sha256Hex("refresh-token")).isEqualTo(HashUtil.sha256Hex("refresh-token"))`
- L30 `nullInput` — null 입력 → NPE
  - L31: `assertThatThrownBy(() -> HashUtil.sha256Hex(null)).isInstanceOf(NullPointerException.class);`

### MaskingUtilTest

- 소스: `backend/src/test/java/com/project/assetory/global/crypto/MaskingUtilTest.java`
- 분류: 단위 테스트
- L12 `accountNumber_normal` — 계좌번호 정상 길이 → 앞 3 + ******* + 뒤 4
  - L13: `assertThat(MaskingUtil.maskAccountNumber("12345678901")).isEqualTo("123*******8901");`
  - L14: `assertThat(MaskingUtil.maskAccountNumber("1234567")).isEqualTo("123*******4567");`
- L19 `accountNumber_withHyphen` — 계좌번호 하이픈·공백 포함 → 제거 후 마스킹
  - L20: `assertThat(MaskingUtil.maskAccountNumber("123-4567-8901")).isEqualTo("123*******8901");`
  - L21: `assertThat(MaskingUtil.maskAccountNumber("123 45 678901")).isEqualTo("123*******8901");`
- L26 `accountNumber_short` — 계좌번호 7자리 미만 → 전체 마스킹 (원문 노출 없음)
  - L27: `assertThat(MaskingUtil.maskAccountNumber("123456")).isEqualTo("******");`
  - L28: `assertThat(MaskingUtil.maskAccountNumber("12-34")).isEqualTo("****");`
  - L29: `assertThat(MaskingUtil.maskAccountNumber("")).isEmpty();`
- L34 `accountNumber_null` — 계좌번호 null → null
  - L35: `assertThat(MaskingUtil.maskAccountNumber(null)).isNull();`
- L40 `email` — 이메일 → 로컬파트 앞 2자리만 노출
  - L41: `assertThat(MaskingUtil.maskEmail("user1234@example.com")).isEqualTo("us***@example.com");`
  - L42: `assertThat(MaskingUtil.maskEmail("ab@example.com")).isEqualTo("ab***@example.com");`
  - L43: `assertThat(MaskingUtil.maskEmail(null)).isNull();`
  - L44: `assertThat(MaskingUtil.maskEmail("no-at-sign")).isEqualTo("no-at-sign");`

### JwtUtilTest

- 소스: `backend/src/test/java/com/project/assetory/global/security/JwtUtilTest.java`
- 분류: 단위 테스트
- L17 `typeSeparation` — AT와 RT는 typ으로 구분된다
  - L21: `assertThat(jwtUtil.isAccessToken(at)).isTrue();`
  - L22: `assertThat(jwtUtil.isRefreshToken(at)).isFalse();`
  - L23: `assertThat(jwtUtil.isRefreshToken(rt)).isTrue();`
  - L24: `assertThat(jwtUtil.isAccessToken(rt)).isFalse();`
- L31 `refreshTokensAreUnique` — 같은 사용자·같은 시각에 발급해도 RT는 매번 다르다 (jti)
  - L32: `assertThat(jwtUtil.generateRefreshToken(1L)).isNotEqualTo(jwtUtil.generateRefreshToken(1L));`
- L37 `expiredOrForeignTokenInvalid` — 만료된 토큰·다른 키로 서명한 토큰은 유효하지 않다
  - L41: `assertThat(jwtUtil.isValid(expiring.generateAccessToken(1L))).isFalse();`
  - L42: `assertThat(jwtUtil.isValid(foreign.generateAccessToken(1L))).isFalse();`
  - L43: `assertThat(jwtUtil.isValid("not-a-jwt")).isFalse();`
- L48 `weakSecretFailsFast` — 서명 키가 없거나 32바이트보다 짧으면 생성 실패 (기동 실패)
  - L49: `assertThatThrownBy(() -> new JwtUtil("", 1L, 1L)).isInstanceOf(IllegalStateException.class);`
  - L50: `assertThatThrownBy(() -> new JwtUtil("short-secret", 1L, 1L)).isInstanceOf(IllegalStateException.class);`

### MacroIndicatorPropertiesTest

- 소스: `backend/src/test/java/com/project/assetory/market/config/MacroIndicatorPropertiesTest.java`
- 분류: 통합 테스트
- L26 `lookbackDays` — 기본 45일 · 환경변수로 변경 가능 · 2일 미만이면 기동 실패(직전 값 계산에 최소 2일)
  - L27: `runner.run(context -> assertThat(context.getBean(MacroIndicatorProperties.class).indicatorLookbackDays()).isEqualTo(45));`
  - L29: `.run(context -> assertThat(context.getBean(MacroIndicatorProperties.class).indicatorLookbackDays()).isEqualTo(10));`
  - L30: `runner.withPropertyValues("ASSETORY_MARKET_INDICATOR_LOOKBACK_DAYS=1").run(context -> assertThat(context).hasFailed());`

### MarketClosePropertiesTest

- 소스: `backend/src/test/java/com/project/assetory/market/config/MarketClosePropertiesTest.java`
- 분류: 통합 테스트
- L29 `defaults` — 기본값 15:30 · 지연일 16:30 — 지연일(2026-11-19)이면 16:30, 평일이면 15:30
  - L31: `assertThat(context).hasNotFailed();`
  - L33: `assertThat(p.closeTime()).isEqualTo(LocalTime.of(15, 30));`
  - L34: `assertThat(p.lateCloseTime()).isEqualTo(LocalTime.of(16, 30));`
  - L35: `assertThat(p.closeTime(LocalDate.of(2026, 11, 19))).isEqualTo(LocalTime.of(16, 30));`
- L42 `overrideByEnv` — 환경변수로 마감 시각 · 지연일을 바꿀 수 있다
  - L47: `assertThat(p.closeTime(LocalDate.of(2026, 11, 19))).isEqualTo(LocalTime.of(15, 20));`
  - L48: `assertThat(p.closeTime(LocalDate.of(2026, 12, 1))).isEqualTo(LocalTime.of(16, 20));`

### IndicatorSeriesTest

- 소스: `backend/src/test/java/com/project/assetory/market/domain/IndicatorSeriesTest.java`
- 분류: 단위 테스트
- L24 `orderIndependent` — 오름차순 · 최신순 입력이 같은 결과 — 가장 오래된 날짜만 빠지고 최신일은 남는다
  - L31: `assertThat(fromAsc).isEqualTo(fromDesc);`
  - L32: `assertThat(fromAsc).extracting(MacroIndicatorRow::baseDate).containsExactly(D2, D3, D4);`
- L37 `changeRate_computed` — change_rate = (값 − 직전 값) ÷ 직전 값 × 100, HALF_UP 4자리
  - L41: `assertThat(rows.get(0).changeRate()).isEqualByComparingTo("1.0000");   // 25 ÷ 2500`
  - L42: `assertThat(rows.get(1).changeRate()).isEqualByComparingTo("-0.9901"); // −25 ÷ 2525 = −0.990099…`
  - L43: `assertThat(rows.get(2).changeRate()).isEqualByComparingTo("2.0200");   // 50.5 ÷ 2500`
  - L44: `assertThat(rows.get(1).changeRate().scale()).isEqualTo(4);`
- L50 `halfUp` — HALF_UP 경계 — 0.00005는 올림
  - L55: `assertThat(rows.get(0).changeRate()).isEqualByComparingTo("0.0001");`
- L60 `noChangeRate` — 변동률을 계산하지 않는 지표(BASE_RATE)는 NULL — 가장 오래된 날짜는 똑같이 빠진다
  - L64: `assertThat(rows).extracting(MacroIndicatorRow::baseDate).containsExactly(D2, D3);`
  - L65: `assertThat(rows).extracting(MacroIndicatorRow::changeRate).containsOnlyNulls();`
  - L66: `assertThat(rows.get(1).value()).isEqualByComparingTo("2.25");`
- L71 `duplicateDate_fails` — 같은 날짜 중복 → 그 지표 실패 (어느 값을 믿을지 정하지 않는다)
  - L72: `assertThatThrownBy(() -> IndicatorSeries.toRows(IndicatorCode.KOSPI,`
- L79 `gap_notFilled` — 받은 날짜만 — 빠진 날짜(D3)를 0 · 직전 값 · 임의 날짜로 채우지 않는다, 계산은 받은 직전 행 기준
  - L83: `assertThat(rows).extracting(MacroIndicatorRow::baseDate).containsExactly(D2, D4);`
  - L84: `assertThat(rows.get(1).changeRate()).isEqualByComparingTo("1.0099"); // 25.5 ÷ 2525 = 1.009900…`
- L89 `tooFew` — 행이 1개 이하면 저장할 행이 없다(계산 불가) · 빈 입력은 빈 결과
  - L90: `assertThat(IndicatorSeries.toRows(IndicatorCode.KOSPI, List.of(v(D1, "2500.00")), true)).isEmpty();`
  - L91: `assertThat(IndicatorSeries.toRows(IndicatorCode.KOSPI, List.of(), true)).isEmpty();`
- L96 `invalidValues_fail` — 직전 값이 0이면 계산할 수 없어 그 지표 실패 · 값이 null이면 실패
  - L97: `assertThatThrownBy(() -> IndicatorSeries.toRows(IndicatorCode.KOSPI, List.of(v(D1, "0"), v(D2, "10")), true))`
  - L99: `assertThatThrownBy(() -> IndicatorSeries.toRows(IndicatorCode.KOSPI,`

### EcosApiClientTest

- 소스: `backend/src/test/java/com/project/assetory/market/ecos/EcosApiClientTest.java`
- 분류: 단위 테스트
- L63 `requestPath` — 1. 요청 경로: 키 · json · kr · 1~100 · 통계표 · 주기 D · 시작 · 종료 · 항목코드
  - L65: `.andExpect(method(HttpMethod.GET))`
  - L68: `assertThat(client.search("731Y001", "0000001", FROM, TO)).hasSize(4);`
  - L69: `server.verify();`
- L74 `noData` — 2. INFO-200 → 0건 정상 · 성공으로 기록
  - L77: `assertThat(client.search("722Y001", "0101000", FROM, TO)).isEmpty();`
  - L78: `assertThat(count("success")).isEqualTo(1);`
- L83 `invalidKey_noRetry` — 2-b. INFO-100(키 오류) → 1회만 부르고 KEY 실패 (인증 실패 재시도 금지)
  - L87: `assertThatThrownBy(() -> client.search("722Y001", "0101000", FROM, TO))`
  - L88: `.isInstanceOfSatisfying(EcosApiException.class, e -> assertThat(e.getErrorType()).isEqualTo(EcosErrorType.KEY));`
  - L89: `server.verify();`
- L94 `otherFailures` — 2-c. ERROR-602(과다 호출) · HTTP 5xx · 타임아웃 → 실패(다음 실행 때 재시도 대상)
  - L100: `assertThatThrownBy(() -> client.search("731Y001", "0000001", FROM, TO))`
  - L102: `assertThat(e.getErrorType()).isEqualTo(expected);`
  - L103: `assertThat(e.getErrorType().isRetryable()).isTrue();`
  - L106: `assertThat(count("fail")).isEqualTo(3);`
- L111 `metricsTags` — 메트릭 external.api.calls · external.api.latency — provider=ecos, api=statistic-search, 태그는 provider · api · result만
  - L116: `assertThat(registry.get("external.api.latency").tags("provider", "ecos", "api", "statistic-search").timer().count()).isEqualTo(1);`
  - L117: `assertThat(registry.getMeters()).flatExtracting(m -> m.getId().getTags()).extracting(Tag::getKey)`
- L123 `noKeyLeak` — 4. 키 유출 없음 — 실패 예외 메시지 · cause 체인 · 로그 · 메트릭 · 설정 toString 어디에도 키가 없다
  - L129: `catchThrowable(() -> client.search("731Y001", "0000001", FROM, TO)),`
  - L130: `catchThrowable(() -> client.search("731Y001", "0000001", FROM, TO)),`
  - L131: `catchThrowable(() -> client.search("731Y001", "0000001", FROM, TO)));`
  - L134: `assertThat(t).isInstanceOf(EcosApiException.class);`
- L148 `emptyKey_failsWithoutCall` — 5. 키가 비면 HTTP를 부르지 않고 CONFIG_MISSING
  - L151: `assertThatThrownBy(() -> noKey.search("731Y001", "0000001", FROM, TO))`
  - L153: `e -> assertThat(e.getErrorType()).isEqualTo(EcosErrorType.CONFIG_MISSING));`
  - L154: `server.verify();`

### EcosConfigTest

- 소스: `backend/src/test/java/com/project/assetory/market/ecos/EcosConfigTest.java`
- 분류: 통합 테스트
- L29 `defaults` — 기본값: 공식 도메인 · 타임아웃 10초, 키 없이도 빈 생성
  - L32: `assertThat(context).hasNotFailed();`
  - L34: `assertThat(properties.baseUrl()).isEqualTo("https://ecos.bok.or.kr/api");`
  - L35: `assertThat(properties.connectTimeout()).isEqualTo(Duration.ofSeconds(10));`
  - L36: `assertThat(properties.readTimeout()).isEqualTo(Duration.ofSeconds(10));`
- L44 `overrideByEnv` — 환경변수로 키를 넣을 수 있고, toString에 키가 나오지 않는다
  - L47: `assertThat(properties.hasApiKey()).isTrue();`
  - L48: `assertThat(properties.toString()).doesNotContain(EcosTestSupport.TEST_KEY);`

### EcosResponseParserTest

- 소스: `backend/src/test/java/com/project/assetory/market/ecos/EcosResponseParserTest.java`
- 분류: 단위 테스트
- L22 `success` — 정상 — TIME · DATA_VALUE를 응답 순서 그대로 읽는다(정렬 · 계산은 IndicatorSeries)
  - L25: `assertThat(values).extracting(DatedValue::date).containsExactly(`
  - L27: `assertThat(values.get(1).value()).isEqualByComparingTo("1380.5");`
- L32 `noData` — INFO-200(데이터 없음) → 0건 정상
  - L33: `assertThat(EcosResponseParser.parse(fixture("info-200.json"), "0000001")).isEmpty();`
- L76 `invalid` — 해석할 수 없는 응답 → INVALID_RESPONSE (0 · 직전 값으로 채우지 않는다)
  - L77: `assertThatThrownBy(() -> EcosResponseParser.parse(body, "0000001"))`
  - L79: `e -> assertThat(e.getErrorType()).isEqualTo(EcosErrorType.INVALID_RESPONSE));`

### KisApiClientTest

- 소스: `backend/src/test/java/com/project/assetory/market/kis/KisApiClientTest.java`
- 분류: 단위 테스트
- L61 `dailyPrices_mapping` — 일자별 시세: KRX(J) 고정 · 원주가로 조회하고 거래일자 · 종가 · 대비 · 부호 · 대비율 · 거래량을 그대로 매핑한다
  - L63: `.andExpect(method(HttpMethod.GET))`
  - L64: `.andExpect(queryParam("FID_COND_MRKT_DIV_CODE", "J"))`
  - L65: `.andExpect(queryParam("FID_INPUT_ISCD", "005930"))`
  - L66: `.andExpect(queryParam("FID_PERIOD_DIV_CODE", "D"))`
- L93 `dailyPrices_signedValues_splitDay` — 부호: prdy_vrss · prdy_ctrt는 부호 포함 원문 — 하락(부호 5)은 음수 그대로, 분할일은 기준가 대비 −2.08%
  - L99: `assertThat(split.changeSign()).isEqualTo("5");`
  - L100: `assertThat(split.change()).isEqualByComparingTo("-1100");`
  - L101: `assertThat(split.changeRate()).isEqualByComparingTo("-2.08");`
- L106 `dailyPrices_missingClose_fails` — 필수 숫자(종가)가 비어 있으면 0으로 채우지 않고 실패한다
  - L110: `assertThatThrownBy(() -> client.getDailyPrices("005930"))`
- L118 `networkError_noRetry` — 연결 실패 · 타임아웃 → 재시도 없이 NETWORK_ERROR, 실패 메트릭 1건 (C-06)
  - L122: `assertThatThrownBy(() -> client.getDailyPrices("005930"))`
  - L126: `server.verify();`
  - L127: `assertThat(meterRegistry.get("external.api.calls")`
- L133 `rtCdFailure_noRetry` — rt_cd가 성공이 아니면 재시도 없이 실패한다
  - L137: `assertThatThrownBy(() -> client.getDailyPrices("005930"))`
  - L141: `assertThat(ex.getErrorType()).isEqualTo(KisErrorType.API_ERROR);`
  - L142: `assertThat(ex.getKisCode()).isEqualTo("OPSQ0002");`
  - L144: `assertThat(ex.getMessage()).doesNotContain("테스트 전용 실패 메시지");`
- L151 `rateLimit_retriesThenFails` — EGW00201(초당 건수 초과)은 설정 횟수(2)만큼 재시도한 뒤 실패한다
  - L155: `assertThatThrownBy(() -> client.getDailyPrices("005930"))`
  - L159: `server.verify();`
- L164 `rateLimit_thenSuccess` — EGW00201 뒤 재시도가 성공하면 결과를 돌려준다
  - L169: `assertThat(client.getDailyPrices("005930")).hasSize(2);`
  - L170: `server.verify();`
- L175 `tokenExpired_reissueOnceThenSuccess` — 토큰 만료 응답 → 1회 재발급 후 재시도해 성공
  - L177: `.andExpect(header("authorization", "Bearer cached-token"))`
  - L182: `.andExpect(header("authorization", "Bearer test-only-kis-token-1"))`
  - L185: `assertThat(client.getDailyPrices("005930")).hasSize(2);`
  - L186: `server.verify();`
- L192 `tokenExpired_twice_fails` — 재발급 뒤에도 토큰 만료 응답이면 더 재발급하지 않고 실패한다
  - L198: `assertThatThrownBy(() -> client.getDailyPrices("005930"))`
  - L202: `server.verify();`
- L207 `stockInfo_mapping` — 종목 기본정보: ETF · 거래정지 판별 후보 필드를 원문 코드 그대로 담는다
  - L209: `.andExpect(queryParam("PRDT_TYPE_CD", "300"))`
  - L210: `.andExpect(queryParam("PDNO", "069500"))`
  - L211: `.andExpect(header("tr_id", "CTPF1002R"))`
  - L216: `assertThat(info.ticker()).isEqualTo("069500");`
- L230 `stockInfo_marketIdCode` — 종목 기본정보: 시장 구분(mket_id_cd)을 원문 코드 그대로 담는다 — 다른 필드 파싱은 그대로
  - L236: `assertThat(info.marketIdCode()).isEqualTo("KSQ");`
  - L237: `assertThat(info.name()).isEqualTo("테스트코스닥");`
  - L238: `assertThat(info.securityGroupCode()).isEqualTo("ST");`
  - L239: `assertThat(info.tradingHalted()).isEqualTo("N");`
- L245 `stockInfo_marketIdCodeMissing` — 종목 기본정보: 시장 구분 필드가 없는 응답이면 null — 다른 필드 파싱은 그대로
  - L251: `assertThat(info.marketIdCode()).isNull();`
  - L252: `assertThat(info.securityGroupCode()).isEqualTo("ST");`
  - L253: `assertThat(info.tradingHalted()).isEqualTo("Y");`
  - L254: `server.verify();`
- L259 `httpClientMetric_uriTemplate` — http.client.requests의 uri 태그는 URI 템플릿 — 종목코드 · 쿼리 값이 남지 않는다
  - L276: `assertThat(httpMeters.get("http.client.requests").timer().getId().getTag("uri"))`
- L284 `metrics` — 호출마다 external.api.calls(provider=kis, api, result) · external.api.latency(provider, api)를 남긴다
  - L291: `assertThatThrownBy(() -> client.getDailyPrices("005930")).isInstanceOf(KisApiException.class);`
  - L293: `assertThat(meterRegistry.get("external.api.calls")`
  - L295: `assertThat(meterRegistry.get("external.api.calls")`
  - L297: `assertThat(meterRegistry.get("external.api.latency")`

### KisConfigTest

- 소스: `backend/src/test/java/com/project/assetory/market/kis/KisConfigTest.java`
- 분류: 통합 테스트
- L32 `defaults` — 기본값: 실전 도메인 · 50ms 간격 · 타임아웃 10초 · 여유 10분 · 재시도 2회, 키 없이도 빈 생성
  - L35: `assertThat(context).hasNotFailed();`
  - L37: `assertThat(properties.baseUrl()).isEqualTo("https://openapi.koreainvestment.com:9443");`
  - L38: `assertThat(properties.callIntervalMs()).isEqualTo(50);`
  - L39: `assertThat(properties.connectTimeout()).isEqualTo(Duration.ofSeconds(10));`
- L51 `indexCodes` — 업종지수 코드 기본값 KOSPI 0001 · KOSDAQ 1001(미확인), 환경변수로 바꿀 수 있다 (B4)
  - L54: `assertThat(codes.codeOf(com.project.assetory.market.domain.IndicatorCode.KOSPI)).isEqualTo("0001");`
  - L55: `assertThat(codes.codeOf(com.project.assetory.market.domain.IndicatorCode.KOSDAQ)).isEqualTo("1001");`
  - L58: `assertThat(context.getBean(KisIndexCodes.class).kosdaq()).isEqualTo("2001"));`
- L63 `overrideByEnv` — 환경변수만으로 모의 도메인 · 간격을 바꿀 수 있다
  - L67: `assertThat(properties.baseUrl()).isEqualTo("https://openapivts.koreainvestment.com:29443");`
  - L68: `assertThat(properties.callIntervalMs()).isEqualTo(500);`

### KisIndexDailyTest

- 소스: `backend/src/test/java/com/project/assetory/market/kis/KisIndexDailyTest.java`
- 분류: 단위 테스트
- L62 `request` — 1. 요청: tr_id FHKUP03500100 · 시장 U · 업종코드 · 기간 D · 시작 · 종료일
  - L63: `server.expect(requestTo(startsWith(INDEX))).andExpect(method(HttpMethod.GET))`
  - L64: `.andExpect(header("tr_id", "FHKUP03500100"))`
  - L65: `.andExpect(header("authorization", "Bearer cached-token"))`
  - L66: `.andExpect(queryParam("FID_COND_MRKT_DIV_CODE", "U"))`
- L85 `orderIndependent_computedRate` — 2 · 3. 최신순 · 오름차순 응답이 같은 저장 행 — 가장 오래된 날짜만 제외, 최신일 포함, 변동률은 직접 계산
  - L92: `assertThat(fromDesc).isEqualTo(fromAsc);`
  - L93: `assertThat(fromDesc).extracting(MacroIndicatorRow::baseDate).containsExactly(`
  - L95: `assertThat(fromDesc).extracting(MacroIndicatorRow::changeRate).usingElementComparator(BigDecimal::compareTo)`
- L101 `kisRate_onlyCompared` — 3-b. 한투 대비율은 저장에 쓰지 않는다 — 계산값과 소수 2자리에서 일치하는지만 본다(픽스처 기준 — 실응답에는 대비율이 없어 운영에서는 비교를 건너뛴다)
  - L109: `assertThat(row.changeRate().setScale(2, RoundingMode.HALF_UP)).isEqualByComparingTo(kis.kisChangeRate());`
- L115 `duplicateDate_fails` — 4. 같은 날짜 중복 → 그 지표 실패
  - L120: `assertThatThrownBy(() -> toRows(raw)).isInstanceOf(IndicatorSeriesException.class);`
- L125 `invalidValue_fails` — 5. 해석할 수 없는 값 → INVALID_RESPONSE (0으로 채우지 않는다)
  - L128: `assertThatThrownBy(() -> client.getIndexDaily("0001", FROM, TO))`
  - L130: `e -> assertThat(e.getErrorType()).isEqualTo(KisErrorType.INVALID_RESPONSE));`
- L135 `noTodayRow_notFilled` — 6. 기준일(오늘) 행이 없는 응답 → 받은 날짜만, 오늘을 만들지 않는다
  - L140: `assertThat(rows).extracting(MacroIndicatorRow::baseDate).doesNotContain(LocalDate.of(2026, 11, 6));`
  - L141: `assertThat(rows.get(rows.size() - 1).baseDate()).isEqualTo(TO);`
- L146 `errors_existingRules` — 7. rt_cd 실패 → API_ERROR(재시도 없음) · 초당 한도(EGW00201) → 설정 횟수만큼 재시도 뒤 실패 · 메트릭 api=index-daily
  - L149: `assertThatThrownBy(() -> client.getIndexDaily("0001", FROM, TO))`
  - L150: `.isInstanceOfSatisfying(KisApiException.class, e -> assertThat(e.getErrorType()).isEqualTo(KisErrorType.API_ERROR));`
  - L151: `server.verify();`
  - L157: `assertThatThrownBy(() -> client.getIndexDaily("0001", FROM, TO))`
- L167 `successMetric` — 성공 메트릭 provider=kis · api=index-daily
  - L172: `assertThat(meterRegistry.get("external.api.calls").tags("provider", "kis", "api", "index-daily", "result", "success")`

### KisLiveVerificationTest

- 소스: `backend/src/test/java/com/project/assetory/market/kis/KisLiveVerificationTest.java`
- 분류: 통합 테스트 / 외부 실호출 태그: 기본 테스트에서 제외, 이번 미실행
- L83 `v1_changeRateBase` — V1 — prdy_ctrt 기준: 최근 30일 prdy_ctrt = prdy_vrss ÷ (종가 − prdy_vrss) 확인 + 액면분할일(005930 2018-05-04) prdy_vrss vs 종가 − 전일 종가
- L119 `v2v3_stockInfo` — V2 · V3 — ETF 판별 · 거래정지 후보 필드 실제 값 (069500 ETF, 005930 주식, KIS_HALTED_TICKER 선택)
- L135 `v2b_marketFields` — V2-b — 종목정보 원문의 시장 구분 후보 필드 (Q-2: KOSPI · KOSDAQ · ETF)
- L161 `v4v5_latestRows` — V4 · V5 — 최신 거래일 행 기록 (16:00 이후 · 다음 날 · 주말에 각각 실행해 비교)
- L178 `v4b_closePriceSources` — V4-b — 종가 조회 방식 비교: inquire-daily-price · itemchartprice × FID_ORG_ADJ_PRC 0 · 1 (005930 최근 5거래일)
- L213 `v4c_overtimeDailyPrices` — V4-c — 시간외 일자별 시세(FHPST02320000) 원문 필드: 일별 행 종가가 시간외 단일가를 반영하는지 (005930)
- L231 `k1_indexDailyPrices` — K1 — 업종기간별시세(FHKUP03500100) KOSPI 0001 · KOSDAQ 1001 최근 행 · 필드 · 1회 최대 행 수 (B0)
- L261 `s0_sampleEventCandidates` — S0 — 샘플 이벤트 후보: 최근 60거래일 중 |전일 대비| ≥ 5%인 날 (KIS_SAMPLE_TICKERS, B0)

### KisMarketCodeTest

- 소스: `backend/src/test/java/com/project/assetory/market/kis/KisMarketCodeTest.java`
- 분류: 단위 테스트
- L17 `knownMarkets` — STK(유가증권) → KOSPI, KSQ(코스닥) → KOSDAQ
  - L18: `assertThat(KisMarketCode.toIndexCode("STK")).contains(IndicatorCode.KOSPI);`
  - L19: `assertThat(KisMarketCode.toIndexCode("KSQ")).contains(IndicatorCode.KOSDAQ);`
- L26 `unknownMarkets` — 코넥스 · 모르는 값 · 소문자 · 빈 값은 비교 지수 없음 (KOSPI로 추측하지 않는다)
  - L27: `assertThat(KisMarketCode.toIndexCode(code)).isEmpty();`

### KisTokenManagerTest

- 소스: `backend/src/test/java/com/project/assetory/market/kis/KisTokenManagerTest.java`
- 분류: 단위 테스트
- L52 `cachedToken_noIssue` — Redis에 유효한 토큰이 있으면 발급 API를 부르지 않는다
  - L55: `assertThat(tokenManager.getToken()).isEqualTo("cached-token");`
  - L56: `server.verify();`
- L61 `noToken_issueOnceAndStore` — 토큰이 없으면 1회 발급하고, 만료 시각에서 여유를 뺀 TTL로 저장한다
  - L63: `.andExpect(method(HttpMethod.POST))`
  - L64: `.andExpect(content().json("{\"grant_type\":\"client_credentials\"}"))`
  - L67: `assertThat(tokenManager.getToken()).isEqualTo("test-only-kis-token-1");`
  - L68: `assertThat(tokenManager.getToken()).isEqualTo("test-only-kis-token-1");`
- L80 `concurrent_issueOnce` — 동시에 여러 요청이 와도 발급은 1회
  - L89: `assertThat(f.get()).isEqualTo("test-only-kis-token-1");`
  - L94: `server.verify();`
- L99 `reissue` — 만료 토큰으로 재발급을 요청하면 다시 발급한다. 다른 스레드가 이미 새 토큰을 받았으면 그것을 쓴다
  - L104: `assertThat(tokenManager.reissue("expired-token")).isEqualTo("test-only-kis-token-1");`
  - L106: `assertThat(tokenManager.reissue("expired-token")).isEqualTo("test-only-kis-token-1");`
  - L107: `server.verify();`
- L112 `issueFailure_noRetry` — 발급이 실패하면 재시도하지 않고 실패로 올린다. 앱키 · 시크릿은 메시지에 없다
  - L117: `assertThatThrownBy(() -> tokenManager.getToken())`
  - L121: `assertThat(ex.getErrorType()).isEqualTo(KisErrorType.TOKEN_ISSUE_FAILED);`
  - L122: `assertThat(ex.getKisCode()).isEqualTo("EGW00133");`
  - L123: `assertThat(ex.getMessage())`
- L133 `missingKey_failsWithoutCall` — 앱키가 없으면 발급을 시도하지 않고 설정 누락으로 실패한다 — 키 없이도 기동은 된다
  - L142: `assertThatThrownBy(manager::getToken)`
  - L146: `noCallServer.verify();`

### MacroIndicatorCollectServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/market/MacroIndicatorCollectServiceIntegrationTest.java`
- 분류: 통합 테스트
- L52 `collect_savesBoth` — 기본 범위: 기준일 − 45일 ~ 기준일, KOSPI 0001 · KOSDAQ 1001로 조회 · 가장 오래된 날짜 제외하고 저장
  - L59: `verify(kis).getIndexDaily("0001", d.base().minusDays(45), d.base());`
  - L60: `verify(kis).getIndexDaily("1001", d.base().minusDays(45), d.base());`
  - L61: `assertThat(result.outcome(IndicatorCode.KOSPI).success()).isTrue();`
  - L62: `assertThat(result.outcome(IndicatorCode.KOSPI).saved()).isEqualTo(2);`
- L71 `saveFailure_rollsBackThatIndicatorOnly` — 1-a. KOSPI 저장 중 실패(강제) → KOSPI 전체 롤백(앞서 넣은 행도 없음), KOSDAQ는 정상 커밋
  - L81: `assertThat(result.outcome(IndicatorCode.KOSPI).success()).isFalse();`
  - L82: `assertThat(result.outcome(IndicatorCode.KOSDAQ).success()).isTrue();`
  - L83: `assertThat(dates(IndicatorCode.KOSPI, d)).isEmpty();`
  - L84: `assertThat(dates(IndicatorCode.KOSDAQ, d)).containsExactly(d.d2(), d.base());`
- L89 `fetchFailure_isolated` — 1-b. KOSPI 조회 실패 · 같은 날짜 중복 → 그 지표만 실패(실패 유형 기록), 다른 지표는 저장
  - L96: `assertThat(result.outcome(IndicatorCode.KOSPI).success()).isFalse();`
  - L97: `assertThat(result.outcome(IndicatorCode.KOSPI).failure()).isEqualTo("API_ERROR");`
  - L98: `assertThat(dates(IndicatorCode.KOSDAQ, d)).containsExactly(d.d2(), d.base());`
  - L104: `assertThat(service.collect(d.base()).outcome(IndicatorCode.KOSPI).failure()).isEqualTo("IndicatorSeriesException");`
- L110 `rerun_idempotent_thenCorrected` — 1-c. 같은 범위 재실행 → 변화 없음(행 수 · 값 그대로), 다음 실행 값이 바뀌면 덮어쓴다(잠정 → 확정)
  - L117: `assertThat(dates(IndicatorCode.KOSPI, d)).containsExactly(d.d2(), d.base());`
  - L118: `assertThat(repository.findByIndicatorCodeAndBaseDate(IndicatorCode.KOSPI, d.base()).orElseThrow().getValue())`
  - L124: `assertThat(corrected.getValue()).isEqualByComparingTo("2042.42");`
  - L125: `assertThat(corrected.getChangeRate()).isEqualByComparingTo("1.1099"); // 22.42 ÷ 2020 = 1.10990…`

### MacroIndicatorEcosCollectIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/market/MacroIndicatorEcosCollectIntegrationTest.java`
- 분류: 통합 테스트
- L47 `baseRateAndUsdKrw` — 3. 기준금리 change_rate NULL · 원/달러 직접 계산 · 가장 오래된 날짜 제외 · 원본에 없는 날짜(주말) 미생성
  - L56: `verify(ecos).search("722Y001", "0101000", base.minusDays(45), base);`
  - L57: `verify(ecos).search("731Y001", "0000001", base.minusDays(45), base);`
  - L58: `assertThat(result.outcome(IndicatorCode.BASE_RATE).saved()).isEqualTo(2);`
  - L59: `assertThat(rows(IndicatorCode.BASE_RATE, 2015)).containsExactly(`
- L70 `ecosKeyError_indexesSaved` — 5. ECOS 키 오류 → ECOS 지표만 실패, 지수는 정상 저장
  - L78: `assertThat(result.outcome(IndicatorCode.BASE_RATE).failure()).isEqualTo("CONFIG_MISSING");`
  - L79: `assertThat(result.outcome(IndicatorCode.USD_KRW).failure()).isEqualTo("CONFIG_MISSING");`
  - L80: `assertThat(result.outcome(IndicatorCode.KOSPI).success()).isTrue();`
  - L81: `assertThat(result.outcome(IndicatorCode.KOSDAQ).success()).isTrue();`
- L88 `oneEcosFails_othersKept` — 6. 한 ECOS 지표 실패 → 다른 ECOS 지표 · 지수 저장 유지, 다음 실행에서 성공하면 저장
  - L97: `assertThat(result.outcome(IndicatorCode.BASE_RATE).failure()).isEqualTo("RATE_LIMIT");`
  - L98: `assertThat(rows(IndicatorCode.USD_KRW, 2017)).containsExactly("2017-03-10:1111.0000:1.0000:ECOS");`
  - L99: `assertThat(repository.findByIndicatorCodeAndBaseDate(IndicatorCode.KOSPI, base)).isPresent();`
  - L104: `assertThat(rate.getValue()).isEqualByComparingTo("1.25");`
- L110 `duplicateDate_fails` — ECOS 같은 날짜 중복 → 그 지표만 실패(IndicatorSeriesException)
  - L118: `assertThat(result.outcome(IndicatorCode.USD_KRW).failure()).isEqualTo("IndicatorSeriesException");`
  - L119: `assertThat(rows(IndicatorCode.USD_KRW, 2018)).isEmpty();`
  - L120: `assertThat(rows(IndicatorCode.BASE_RATE, 2018)).hasSize(1);`

### MacroIndicatorRepositoryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/market/MacroIndicatorRepositoryIntegrationTest.java`
- 분류: 통합 테스트
- L35 `upsert_updatesValue` — 1. 같은 (지표, 날짜) 업서트 → 값 · 변동률만 갱신(잠정 → 확정), 행 수 그대로
  - L41: `assertThat(saved).isEqualTo(1);`
  - L42: `assertThat(count(IndicatorCode.KOSPI, date)).isEqualTo(1);`
  - L44: `assertThat(found.getValue()).isEqualByComparingTo("2601.5000");`
  - L45: `assertThat(found.getChangeRate()).isEqualByComparingTo("1.2843");`
- L51 `changeRateNull` — 2. change_rate NULL 저장 · 조회 — 기준금리는 값만 저장한다(B4 확정 사항 4)
  - L57: `assertThat(found.getChangeRate()).isNull();`
  - L58: `assertThat(found.getSource()).isEqualTo(IndicatorSource.ECOS);`
  - L59: `assertThat(jdbc.queryForObject("select change_rate from macro_indicators where id = ?", BigDecimal.class, found.getId())).isNull();`
- L64 `sameListTwice_noChange` — 3. 같은 목록을 두 번 업서트 → 변화 없음(행 수 · 값 · updated_at 그대로)
  - L75: `assertThat(count(IndicatorCode.KOSDAQ, d1) + count(IndicatorCode.KOSDAQ, d2)).isEqualTo(2);`
  - L77: `assertThat(again.getValue()).isEqualByComparingTo("855.2000");`
  - L78: `assertThat(again.getUpdatedAt()).isEqualTo(updatedAt);`
- L83 `columnsMatchErd` — 지표 코드는 VARCHAR(30) · source는 ENUM(KIS · ECOS) · change_rate만 NULL 허용, UNIQUE (indicator_code, base_date) — 05 §4.10 · §10
  - L90: `assertThat(columns.get("indicator_code")).containsEntry("data_type", "varchar").containsEntry("is_nullable", "NO");`
  - L91: `assertThat(((Number) columns.get("indicator_code").get("character_maximum_length")).intValue()).isEqualTo(30);`
  - L92: `assertThat(columns.get("base_date")).containsEntry("data_type", "date").containsEntry("is_nullable", "NO");`
  - L93: `assertThat(columns.get("value")).containsEntry("data_type", "decimal").containsEntry("is_nullable", "NO");`

### ClosePriceConfirmIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/market/service/ClosePriceConfirmIntegrationTest.java`
- 분류: 통합 테스트
- L81 `updatesChangedClose` — 잠정 종가가 확정 종가와 다르면 행을 확정값(종가 · 변동률 · 거래량 · 직전 종가)으로 바꾸고 (잠정, 확정)을 돌려준다
  - L91: `assertThat(result.changes()).containsEntry("005930", new ClosePriceChange(d("223000.00"), d("225000")));`
  - L93: `assertThat(price.getClosePrice()).isEqualByComparingTo("225000");`
  - L94: `assertThat(price.getChangeRate()).isEqualByComparingTo("-3.02");`
  - L95: `assertThat(price.getVolume()).isEqualTo(19_668_075L);`
- L104 `sameCloseIsNotAChange` — 종가가 같으면 보정 대상이 아니다 — 거래량 · 변동률만 다르면 행은 확정값으로 맞추되 changes에는 넣지 않는다
  - L111: `assertThat(result.changes()).isEmpty();`
  - L112: `assertThat(stored("005930", FRI).getVolume()).isEqualTo(14_537_981L);`
  - L113: `assertThat(result.checked()).isEqualTo(1);`
- L118 `skipsTickerWithoutProvisionalRow` — 그날 저장된 잠정 행이 없는 종목은 대상이 아니다 — 호출하지 않고 새 행도 만들지 않는다
  - L121: `assertThat(result.changes()).isEmpty();`
  - L122: `assertThat(result.checked()).isZero();`
  - L123: `assertThat(stockPriceRepository.count()).isZero();`
  - L124: `verify(kis, never()).getDailyPrices(anyString());`
- L129 `missingRowIsFailure` — 응답에 그날 행 또는 직전 거래일 행이 없으면 바꾸지 않고 실패로 센다 — 0으로 채우지 않는다
  - L139: `assertThat(result.changes()).isEmpty();`
  - L140: `assertThat(result.failed()).isEqualTo(2);`
  - L141: `assertThat(stored("005930", FRI).getClosePrice()).isEqualByComparingTo("223000");`
  - L142: `assertThat(stored("000660", FRI).getClosePrice()).isEqualByComparingTo("500000");`
- L147 `rejectsTodayAndFuture` — 오늘 · 미래 날짜는 확정하지 않는다 — 호출 없이 빈 결과
  - L152: `assertThat(result.changes()).isEmpty();`
  - L153: `assertThat(result.checked()).isZero();`
  - L154: `verify(kis, never()).getDailyPrices(anyString());`
- L159 `isolatesFailuresAndAborts` — 한 종목 호출 실패는 그 종목만 실패 — 연속 실패가 한도(5회)에 닿으면 남은 종목은 호출하지 않고 중단
  - L166: `assertThat(result.aborted()).isTrue();`
  - L167: `assertThat(result.failed()).isEqualTo(6);`
  - L168: `verify(kis, times(5)).getDailyPrices(anyString());`

### StockMarketResolverTest

- 소스: `backend/src/test/java/com/project/assetory/market/service/StockMarketResolverTest.java`
- 분류: 단위 테스트
- L23 `resolves` — 종목정보 mket_id_cd STK → KOSPI, KSQ → KOSDAQ
  - L27: `assertThat(resolver.resolve("000001")).contains(IndicatorCode.KOSPI);`
  - L28: `assertThat(resolver.resolve("000002")).contains(IndicatorCode.KOSDAQ);`
- L33 `clientFailure` — 한투 오류 · 그 밖의 예외 → 빈 값 (예외를 밖으로 던지지 않는다)
  - L37: `assertThat(resolver.resolve("000001")).isEmpty();`
  - L38: `assertThat(resolver.resolve("000002")).isEmpty();`
- L43 `unknownOrMissing` — 모르는 시장 값 · 시장 필드 없음 · 응답 없음 → 빈 값
  - L48: `assertThat(resolver.resolve("000001")).isEmpty();`
  - L49: `assertThat(resolver.resolve("000002")).isEmpty();`
  - L50: `assertThat(resolver.resolve("000003")).isEmpty();`

### StockPriceBackfillServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/market/service/StockPriceBackfillServiceIntegrationTest.java`
- 분류: 통합 테스트
- L106 `backfill_allRowsExceptOldest` — 보유 2종목 → 응답 거래일 행 전부 저장 (가장 오래된 날은 직전 행이 없어 제외)
  - L114: `assertThat(result.succeeded()).isEqualTo(2);`
  - L115: `assertThat(result.failed()).isZero();`
  - L116: `assertThat(priceRows("005930")).isEqualTo(4);`
  - L117: `assertThat(priceRows("069500")).isEqualTo(2);`
- L125 `oneTickerFails_othersSaved` — 종목 단위 실패 격리 (FR-MK-05): 한 종목 호출 실패 → 다른 종목은 저장
  - L133: `assertThat(result.succeeded()).isEqualTo(1);`
  - L134: `assertThat(result.failed()).isEqualTo(1);`
  - L135: `assertThat(priceRows("005930")).isZero();`
  - L136: `assertThat(priceRows("069500")).isEqualTo(2);`
- L141 `idempotent` — 같은 계좌 2회 실행 → stock_prices 행 수 변화 없음 (ticker, trade_date upsert 멱등)
  - L148: `assertThat(priceRows("005930")).isEqualTo(4);`
- L153 `noUserSnapshots` — 소급은 사용자 자산 기록을 만들지 않는다 — asset_snapshots · asset_detail_snapshots 0행 (01 §3.1, FR-AS-05)
  - L161: `assertThat(jdbc.queryForObject("select count(*) from asset_snapshots where user_id = ?", Integer.class, userId)).isZero();`
  - L162: `assertThat(jdbc.queryForObject("select count(*) from asset_detail_snapshots where asset_id = ?", Integer.class, assetId)).isZero();`
  - L163: `assertThat(jdbc.queryForObject("select count(*) from asset_snapshots", Integer.class)).isEqualTo(snapshotsBefore);`
  - L164: `assertThat(jdbc.queryForObject("select count(*) from asset_detail_snapshots", Integer.class)).isEqualTo(detailsBefore);`
- L169 `noHoldings_noCall` — 보유 종목 0개 → 한투 호출 없음
  - L172: `assertThat(result.succeeded()).isZero();`
  - L173: `assertThat(result.failed()).isZero();`

### StockPriceCollectServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/market/service/StockPriceCollectServiceIntegrationTest.java`
- 분류: 통합 테스트
- L111 `closeGuard_beforeGuardTime` — 장 마감 가드: 오늘을 15:39에 수집하면 호출 없이 전부 실패, 저장 0건
  - L117: `assertThat(result.closeGuardBlocked()).isTrue();`
  - L118: `assertThat(result.tickers().get("005930").status()).isEqualTo(TickerStatus.FAILED);`
  - L119: `assertThat(result.tickers().get("005930").reason()).isEqualTo(FailReason.CLOSE_GUARD);`
  - L120: `assertThat(stockPriceRepository.count()).isZero();`
- L126 `collect_mapping` — 15:40부터는 저장: 종가 · 변동률(prdy_ctrt 그대로, 하락은 음수) · 거래량 · 직전 거래일 종가 · 종목명(holdings)
  - L133: `assertThat(result.closeGuardBlocked()).isFalse();`
  - L134: `assertThat(result.tickers().get("005930").status()).isEqualTo(TickerStatus.COLLECTED);`
  - L136: `assertThat(price.getStockName()).isEqualTo("삼성전자");`
  - L137: `assertThat(price.getClosePrice()).isEqualByComparingTo("71200");`
- L145 `splitDay_usesProvidedRate` — 액면분할일: change_rate는 prdy_ctrt(−2.08%) 그대로 — 종가 ÷ 전일 종가 − 1(≈ −98%)로 계산하지 않는다
  - L153: `assertThat(price.getChangeRate()).isEqualByComparingTo("-2.08");`
  - L154: `assertThat(price.getClosePrice()).isEqualByComparingTo("51900");`
  - L155: `assertThat(price.getPrevClosePrice()).isEqualByComparingTo("2650000");`
- L160 `idempotent` — 같은 기준 날짜로 2번 수집해도 행은 1개 (UNIQUE ticker, trade_date upsert)
  - L167: `assertThat(stockPriceRepository.count()).isEqualTo(1);`
- L172 `staleRow_haltedOrFailed` — 기준 날짜 행 없음 + tr_stop_yn=Y → HALTED, =N → FAILED. 두 경우 모두 기준일 행을 만들지 않는다
  - L183: `assertThat(result.tickers().get("111111").status()).isEqualTo(TickerStatus.HALTED);`
  - L184: `assertThat(result.tickers().get("222222").status()).isEqualTo(TickerStatus.FAILED);`
  - L185: `assertThat(result.tickers().get("222222").reason()).isEqualTo(FailReason.NO_ROW_FOR_DATE);`
  - L186: `assertThat(stockPriceRepository.count()).isZero();`
- L191 `invalidResponse_failed` — 응답 해석 불가(종가 누락 등) → FAILED, 행 없음 (0으로 채우지 않음)
  - L197: `assertThat(result.tickers().get("005930").status()).isEqualTo(TickerStatus.FAILED);`
  - L198: `assertThat(result.tickers().get("005930").reason()).isEqualTo(FailReason.API_ERROR);`
  - L199: `assertThat(stockPriceRepository.count()).isZero();`
- L204 `noPreviousRow_failed` — 직전 거래일 행이 없으면(상장 첫날) FAILED — prev_close_price를 0으로 채우지 않는다
  - L210: `assertThat(result.tickers().get("005930").reason()).isEqualTo(FailReason.NO_PREVIOUS_DAY);`
  - L211: `assertThat(stockPriceRepository.count()).isZero();`
- L216 `failureIsolated` — 한 종목 실패가 다른 종목 수집을 막지 않는다 (FR-MK-05)
  - L224: `assertThat(result.tickers().get("000001").status()).isEqualTo(TickerStatus.FAILED);`
  - L225: `assertThat(result.tickers().get("005930").status()).isEqualTo(TickerStatus.COLLECTED);`
  - L226: `assertThat(result.aborted()).isFalse();`
- L231 `consecutiveFailures_abort` — 호출 실패가 연속 5회면 남은 종목은 호출하지 않고 FAILED(중단) — 판별도 건너뛴다
  - L237: `assertThat(result.aborted()).isTrue();`
  - L238: `verify(kis, times(5)).getDailyPrices(anyString());`
  - L239: `assertThat(result.tickers().get("000006").reason()).isEqualTo(FailReason.ABORTED);`
  - L240: `assertThat(result.tickers().get("000007").reason()).isEqualTo(FailReason.ABORTED);`
- L247 `securityType_classification` — STOCK/ETF 판별: EF → ETF, ST → STOCK, 그 외 → NULL 유지 / 이미 채워진 종목은 호출 안 함
  - L259: `assertThat(typeOf("069500")).isEqualTo(SecurityType.ETF);`
  - L260: `assertThat(typeOf("005930")).isEqualTo(SecurityType.STOCK);`
  - L261: `assertThat(typeOf("530000")).isNull();`
  - L262: `verify(kis, never()).getStockInfo("000660");`
- L269 `stockInfo_cachedWithinRun` — 같은 실행에서 거래정지 확인과 판별이 같은 종목을 보면 stock-info는 1회만 호출
  - L276: `assertThat(result.tickers().get("111111").status()).isEqualTo(TickerStatus.HALTED);`
  - L277: `assertThat(typeOf("111111")).isEqualTo(SecurityType.STOCK);`
  - L278: `verify(kis, times(1)).getStockInfo("111111");`
- L283 `classificationFailure_doesNotAffectPrices` — 판별 실패는 시세 수집 결과에 영향을 주지 않는다
  - L290: `assertThat(result.tickers().get("005930").status()).isEqualTo(TickerStatus.COLLECTED);`
  - L291: `assertThat(result.securityTypes().failed()).isEqualTo(1);`
  - L292: `assertThat(typeOf("005930")).isNull();`
- L297 `backfill` — 소급(FR-MK-04): 직전 행이 있는 거래일만 저장, 오늘 행은 장 마감 가드 적용
  - L301: `assertThat(collectService.backfill("005930", "삼성전자")).isZero(); // 오늘(10-12)은 가드, 10-08은 직전 행 없음`
  - L304: `assertThat(collectService.backfill("005930", "삼성전자")).isEqualTo(1);`
  - L305: `assertThat(stockPriceRepository.findByTickerAndTradeDate("005930", MON)).isPresent();`

### TradingDayServiceTest

- 소스: `backend/src/test/java/com/project/assetory/market/service/TradingDayServiceTest.java`
- 분류: 단위 테스트
- L43 `lateCloseDate_usesLateGuard` — 장 마감 지연일(수능일): 지연 가드(16:40) 전 오늘은 UNKNOWN, 이후엔 TRADING_DAY
  - L49: `assertThat(new TradingDayService(kis, lateClose, at1600).check(MON)).isEqualTo(TradingDayStatus.UNKNOWN);`
  - L50: `assertThat(new TradingDayService(kis, lateClose, at1650).check(MON)).isEqualTo(TradingDayStatus.TRADING_DAY);`
- L55 `weekend_noCall` — 토 · 일은 API를 부르지 않고 HOLIDAY
  - L58: `assertThat(service.check(LocalDate.of(2026, 10, 17))).isEqualTo(TradingDayStatus.HOLIDAY);`
  - L59: `assertThat(service.check(LocalDate.of(2026, 10, 18))).isEqualTo(TradingDayStatus.HOLIDAY);`
  - L60: `verify(kis, never()).getDailyPrices(anyString());`
- L65 `latestIsToday_tradingDay` — 기준 종목 최신 거래일 == 기준 날짜 → TRADING_DAY (기준 종목으로 조회)
  - L68: `assertThat(serviceAt(MON.atTime(16, 0)).check(MON)).isEqualTo(TradingDayStatus.TRADING_DAY);`
- L73 `latestBefore_holiday` — 평일인데 최신 거래일 < 기준 날짜 → HOLIDAY (예: 2026-10-09 한글날)
  - L77: `assertThat(serviceAt(hangulDay.atTime(16, 0)).check(hangulDay)).isEqualTo(TradingDayStatus.HOLIDAY);`
- L82 `pastDateWithinRange` — 지난 날짜도 응답 범위 안이면 판정한다 — 있으면 TRADING_DAY, 범위 안에서 빠져 있으면 HOLIDAY
  - L86: `assertThat(service.check(LocalDate.of(2026, 10, 8))).isEqualTo(TradingDayStatus.TRADING_DAY);`
  - L87: `assertThat(service.check(LocalDate.of(2026, 10, 9))).isEqualTo(TradingDayStatus.HOLIDAY);`
- L92 `apiFailure_unknown` — API 실패 → UNKNOWN (HOLIDAY로 처리하지 않는다)
  - L95: `assertThat(serviceAt(MON.atTime(16, 0)).check(MON)).isEqualTo(TradingDayStatus.UNKNOWN);`
- L100 `emptyOrOutOfRange_unknown` — 응답이 비어 있거나 기준 날짜가 응답 범위보다 오래되면 UNKNOWN
  - L102: `assertThat(serviceAt(MON.atTime(16, 0)).check(MON)).isEqualTo(TradingDayStatus.UNKNOWN);`
  - L105: `assertThat(serviceAt(MON.atTime(16, 0)).check(LocalDate.of(2026, 9, 1))).isEqualTo(TradingDayStatus.UNKNOWN);`
- L110 `todayBeforeCloseGuard_unknown` — 오늘을 장 마감 가드(15:40) 전에 판정하면 UNKNOWN — 개장 전에는 오늘 행이 없어 휴장으로 오판할 수 있다
  - L111: `assertThat(serviceAt(MON.atTime(8, 30)).check(MON)).isEqualTo(TradingDayStatus.UNKNOWN);`
  - L112: `verify(kis, never()).getDailyPrices(anyString());`
- L117 `future_unknown` — 미래 날짜는 UNKNOWN
  - L118: `assertThat(serviceAt(MON.atTime(16, 0)).check(MON.plusDays(1))).isEqualTo(TradingDayStatus.UNKNOWN);`

### NotificationPlanTest

- 소스: `backend/src/test/java/com/project/assetory/notification/domain/NotificationPlanTest.java`
- 분류: 단위 테스트
- L25 `two` — 2건 → 개별 2, 묶음 없음
  - L28: `assertThat(ids(plan.individual())).containsExactly(2L, 1L);`
  - L29: `assertThat(plan.bundled()).isEmpty();`
  - L30: `assertThat(plan.suppressed()).isEmpty();`
- L35 `five` — 5건 → 개별 3(큰 순) + 묶음 2
  - L40: `assertThat(ids(plan.individual())).containsExactly(2L, 4L, 3L);`
  - L41: `assertThat(ids(plan.bundled())).containsExactly(5L, 1L);`
- L46 `alreadyTwoIndividual` — 그날 이미 개별 2건 → 새 2건은 개별 1 + 묶음 1
  - L49: `assertThat(ids(plan.individual())).containsExactly(2L);`
  - L50: `assertThat(ids(plan.bundled())).containsExactly(1L);`
- L55 `noSlotsLeft` — 자리가 없으면(이미 3건 이상) 모두 묶음
  - L58: `assertThat(plan.individual()).isEmpty();`
  - L59: `assertThat(ids(plan.bundled())).containsExactly(1L);`
- L64 `tieBreak` — 동률 — 금액이 같으면 |변동률| 큰 순, 그것도 같으면 ticker 순
  - L68: `assertThat(ids(plan.individual())).containsExactly(3L, 2L, 1L);`
- L73 `nullAmountLast` — 금액이 없는 이벤트는 금액 있는 이벤트 뒤(0원으로 채우지 않는다)
  - L76: `assertThat(ids(plan.individual())).containsExactly(2L, 1L);`
- L81 `bundleOverflowOff` — 묶음 넘김이 꺼진 규칙이면 넘친 건은 알림 없이 수신 제외로 처리
  - L85: `assertThat(ids(plan.individual())).containsExactly(2L);`
  - L86: `assertThat(plan.bundled()).isEmpty();`
  - L87: `assertThat(ids(plan.suppressed())).containsExactly(1L);`
- L92 `noLimit` — 개별 상한이 비어 있으면(null) 모두 개별
  - L96: `assertThat(plan.individual()).hasSize(4);`
  - L97: `assertThat(plan.bundled()).isEmpty();`

### NotificationReadinessTest

- 소스: `backend/src/test/java/com/project/assetory/notification/domain/NotificationReadinessTest.java`
- 분류: 단위 테스트
- L29 `finalStates` — 최종 상태(ANALYZED · NO_EVIDENCE · SUMMARY_SKIPPED)는 감지 직후에도 준비됨
  - L30: `assertThat(of(status, 0, DETECTED)).isEqualTo(Readiness.FINAL);`
- L35 `failedFinalOnlyWhenNotRetryable` — FAILED — 시도 0(수집 만료) · 상한 도달은 최종, 1 ≤ 시도 < 상한(요약 재시도 대상)은 중간
  - L36: `assertThat(of(AnalysisStatus.FAILED, 0, DETECTED)).isEqualTo(Readiness.FINAL);`
  - L37: `assertThat(of(AnalysisStatus.FAILED, MAX_ATTEMPTS, DETECTED)).isEqualTo(Readiness.FINAL);`
  - L38: `assertThat(of(AnalysisStatus.FAILED, 1, DETECTED)).isEqualTo(Readiness.NOT_READY);`
  - L39: `assertThat(of(AnalysisStatus.FAILED, MAX_ATTEMPTS - 1, DETECTED.plusMinutes(59))).isEqualTo(Readiness.NOT_READY);`
- L45 `intermediateStates` — 중간 상태 — 상한 전은 준비 안 됨, 정확히 경계(감지 + 60분)부터 상한 도달
  - L46: `assertThat(of(status, 0, DETECTED)).isEqualTo(Readiness.NOT_READY);`
  - L47: `assertThat(of(status, 0, DETECTED.plusMinutes(60).minusSeconds(1))).isEqualTo(Readiness.NOT_READY);`
  - L48: `assertThat(of(status, 0, DETECTED.plusMinutes(60))).isEqualTo(Readiness.TIMED_OUT);`
  - L49: `assertThat(of(status, 0, DETECTED.plusHours(5))).isEqualTo(Readiness.TIMED_OUT);`
- L54 `retryableFailedTimesOut` — 재시도 대상 FAILED도 상한이 지나면 상한 도달
  - L55: `assertThat(of(AnalysisStatus.FAILED, 1, DETECTED.plusMinutes(60))).isEqualTo(Readiness.TIMED_OUT);`
- L60 `finalWinsOverTimeout` — 최종 상태는 상한이 지나도 FINAL(상한 문구를 쓰지 않는다)
  - L61: `assertThat(of(AnalysisStatus.ANALYZED, 1, DETECTED.plusHours(3))).isEqualTo(Readiness.FINAL);`
  - L62: `assertThat(Readiness.FINAL.isReady()).isTrue();`
  - L63: `assertThat(Readiness.TIMED_OUT.isReady()).isTrue();`
  - L64: `assertThat(Readiness.NOT_READY.isReady()).isFalse();`

### NotificationTemplatesTest

- 소스: `backend/src/test/java/com/project/assetory/notification/domain/NotificationTemplatesTest.java`
- 분류: 단위 테스트
- L30 `title` — 제목 = 종목명 ±변동률 (±₩내 평가금액 변동) — 소수 2자리, 천 단위 쉼표
  - L31: `assertThat(individual(AnalysisStatus.ANALYZED, EvidenceStatus.RELATED_FOUND, Readiness.FINAL).title())`
  - L33: `assertThat(NotificationTemplates.individual("카카오", new BigDecimal("-6.3000"), new BigDecimal("-1234567.50"),`
  - L36: `assertThat(NotificationTemplates.individual("카카오", new BigDecimal("-6.3000"), null,`
- L43 `bodies` — 본문 — 상태별 템플릿
  - L44: `assertThat(individual(AnalysisStatus.ANALYZED, EvidenceStatus.RELATED_FOUND, Readiness.FINAL).body())`
  - L46: `assertThat(individual(AnalysisStatus.SUMMARY_SKIPPED, EvidenceStatus.RELATED_FOUND, Readiness.FINAL).body())`
  - L48: `assertThat(individual(AnalysisStatus.NO_EVIDENCE, EvidenceStatus.MARKET_MOVE, Readiness.FINAL).body())`
  - L50: `assertThat(individual(AnalysisStatus.NO_EVIDENCE, EvidenceStatus.NOT_FOUND, Readiness.FINAL).body())`
- L58 `timedOut` — 상한 도달(중간 상태) — 근거를 확인하는 중이에요 — 자세히 보기
  - L59: `assertThat(individual(AnalysisStatus.PENDING, null, Readiness.TIMED_OUT).body())`
  - L61: `assertThat(individual(AnalysisStatus.COLLECTING, EvidenceStatus.RELATED_FOUND, Readiness.TIMED_OUT).body())`
- L67 `bundle` — 묶음 — 그 외 N종목이 크게 움직였어요, 기록 화면 그 날짜로
  - L70: `assertThat(text.title()).isEqualTo("그 외 2종목이 크게 움직였어요");`
  - L71: `assertThat(text.body()).isEqualTo("01/07 기록에서 함께 확인해보세요");`
- L76 `actionUrls` — 이동 경로 — 개별은 S-04, 묶음은 S-02 그 날짜
  - L77: `assertThat(NotificationTemplates.analysisUrl("005930", DATE)).isEqualTo("/analysis/005930/2030-01-07");`
  - L78: `assertThat(NotificationTemplates.recordUrl(DATE)).isEqualTo("/records?date=2030-01-07");`
- L83 `noForbiddenWords` — 모든 문구에 금지 표현이 없다
  - L100: `assertThat(all).allSatisfy(s -> assertThat(FORBIDDEN).noneMatch(s::contains));`

### NotificationApiIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/notification/NotificationApiIntegrationTest.java`
- 분류: 통합 테스트
- L92 `list` — 1. 목록 — 최근 30일만, 최신순, 응답 필드(읽음 여부 · 이동 경로), 남의 알림 없음, AI 사용량 필드 없음
  - L101: `JsonNode data = data(perform(get(BASE), me).andExpect(status().isOk()));`
  - L103: `assertThat(data).hasSize(2);`
  - L104: `assertThat(data.get(0).get("id").asLong()).isEqualTo(bundle.getId());`
  - L105: `assertThat(data.get(1).get("id").asLong()).isEqualTo(first.getId());`
- L121 `listMax` — 1-b. 목록 최대 건수(list-max) — 넘으면 최신 N건
  - L129: `assertThat(limited.list(me.userId())).extracting(r -> r.id()).containsExactly(third.getId(), second.getId());`
- L134 `unreadCount` — 2. 읽지 않은 개수 — 내 것 중 안 읽은 것만(30일 안)
  - L143: `perform(get(BASE + "/unread-count"), me).andExpect(status().isOk()).andExpect(jsonPath("$.data.count").value(2));`
- L148 `readOne` — 3. 1건 읽음 — 읽음으로 바뀌고 개수가 줄어든다, 다시 불러도 처음 읽은 시각 유지, 남의 알림 · 없는 id는 404
  - L155: `perform(patch(BASE + "/{id}/read", mine.getId()), me).andExpect(status().isOk())`
  - L156: `.andExpect(jsonPath("$.data.id").value(mine.getId())).andExpect(jsonPath("$.data.read").value(true));`
  - L158: `perform(patch(BASE + "/{id}/read", mine.getId()), me).andExpect(status().isOk());`
  - L160: `assertThat(firstRead).isNotNull();`
- L171 `readAll` — 4. 전체 읽음 — 내 안 읽은 알림만 바꾸고 건수를 돌려준다, 남의 알림은 그대로
  - L179: `perform(patch(BASE + "/read-all"), me).andExpect(status().isOk()).andExpect(jsonPath("$.data.updated").value(2));`
  - L181: `perform(get(BASE + "/unread-count"), me).andExpect(jsonPath("$.data.count").value(0));`
  - L182: `assertThat(readAt(theirs)).isNull();`
- L187 `missedEvents` — 5. 놓친 이벤트(D8) — 최근 기록 날짜 2개(주말 · PARTIAL 포함) 이상의 안 읽은 개별 알림, 묶음 · 읽음 · 그 전 날짜 · 남의 것 제외
  - L200: `JsonNode data = data(perform(get(BASE + "/missed-events"), me).andExpect(status().isOk()));`
  - L202: `assertThat(data).hasSize(2);`
  - L203: `assertThat(data.get(0).get("notificationId").asLong()).isEqualTo(latest.getId());`
  - L204: `assertThat(data.get(1).get("notificationId").asLong()).isEqualTo(boundary.getId());`
- L220 `missedEventsFewRecords` — 5-b. 놓친 이벤트 — 기록이 1개면 그 날짜부터, 기록이 없으면 빈 목록
  - L229: `assertThat(oneData).hasSize(1);`
  - L230: `assertThat(oneData.get(0).get("notificationId").asLong()).isEqualTo(on.getId());`
  - L231: `assertThat(data(perform(get(BASE + "/missed-events"), none))).isEmpty();`
- L236 `unauthorized` — 6. 로그인 없이 부르면 401
  - L237: `mockMvc.perform(get(BASE)).andExpect(status().isUnauthorized());`
  - L238: `mockMvc.perform(get(BASE + "/unread-count")).andExpect(status().isUnauthorized());`
  - L239: `mockMvc.perform(patch(BASE + "/read-all")).andExpect(status().isUnauthorized());`
  - L240: `mockMvc.perform(get(BASE + "/missed-events")).andExpect(status().isUnauthorized());`

### NotificationCreateServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/notification/NotificationCreateServiceIntegrationTest.java`
- 분류: 통합 테스트
- L72 `allOrNothingPerUserDay` — 1. 그날 이벤트 중 하나라도 준비가 안 되면 그 사용자 · 날짜는 아무것도 만들지 않는다 → 상한이 지나면 한 번에 만든다(상한 문구)
  - L79: `assertThat(first.notReady()).isEqualTo(1);`
  - L80: `assertThat(first.created()).isZero();`
  - L81: `assertThat(notifications(user)).isEmpty();`
  - L82: `assertThat(notifyStatus(analyzed)).isEqualTo("NONE");`
- L98 `backfilledExcluded` — 2. 소급 이벤트는 알림 대상이 아니다 — NONE 그대로, 알림 0건
  - L104: `assertThat(notifications(user)).isEmpty();`
  - L105: `assertThat(notifyStatus(backfilled)).isEqualTo("NONE");`
- L110 `receivingOffSuppressed` — 3. 감지 뒤 급등락 알림을 끈 사용자(D5) — 알림 없이 SUPPRESSED, 다음 실행에서 다시 보지 않는다
  - L120: `assertThat(result.suppressedEvents()).isEqualTo(1);`
  - L121: `assertThat(result.created()).isZero();`
  - L122: `assertThat(notifications(user)).isEmpty();`
  - L123: `assertThat(notifyStatus(e)).isEqualTo("SUPPRESSED");`
- L129 `individualThreePlusBundle` — 4. 5건 → 개별 3(|내 금액| 큰 순) + 묶음 1(2건) · status SENT · 이동 경로 · 감지 기록 연결(D6)
  - L139: `assertThat(result.individual()).isEqualTo(3);`
  - L140: `assertThat(result.bundles()).isEqualTo(1);`
  - L141: `assertThat(List.of(notifyStatus(b), notifyStatus(d), notifyStatus(c))).containsOnly("INDIVIDUAL");`
  - L142: `assertThat(List.of(notifyStatus(e), notifyStatus(a))).containsOnly("BUNDLED");`
- L165 `idempotent` — 5. 멱등(D4) — 두 번 실행해도 이벤트당 알림 1건
  - L170: `assertThat(service.run(T.plusMinutes(5)).created()).isEqualTo(2);`
  - L171: `assertThat(service.run(T.plusMinutes(35)).created()).isZero();`
  - L173: `assertThat(notifications(user)).hasSize(2);`
- L178 `concurrentRuns` — 6. 두 실행이 동시에 돌아도 중복 0건 — 한쪽만 만들고 다른 쪽은 충돌(롤백) 또는 대상 없음
  - L203: `assertThat(created).isEqualTo(2);`
  - L208: `assertThat(notifications(user)).hasSize(2);`
  - L209: `assertThat(notifyStatus(x)).isEqualTo("INDIVIDUAL");`
  - L210: `assertThat(notifyStatus(y)).isEqualTo("INDIVIDUAL");`
- L215 `partialConflictRollsBack` — 7. 판정 뒤 다른 실행이 일부 이벤트를 먼저 바꾸면 전체 롤백(알림 0, 나머지 NONE) → 다음 실행에서 남은 이벤트를 정상 처리
  - L223: `assertThat(service.process(group, T.plusMinutes(5))).isEqualTo(GroupOutcome.CONFLICT);`
  - L224: `assertThat(notifications(user)).isEmpty();`
  - L225: `assertThat(notifyStatus(second)).isEqualTo("NONE");`
  - L227: `assertThat(service.run(T.plusMinutes(35)).individual()).isEqualTo(1);`
- L234 `alreadyIndividualCounted` — 8. 그날 이미 개별 2건인 사용자에 새 이벤트 2건 → 개별 1 + 묶음 1
  - L245: `assertThat(result.individual()).isEqualTo(1);`
  - L246: `assertThat(result.bundles()).isEqualTo(1);`
  - L247: `assertThat(notifyStatus(big)).isEqualTo("INDIVIDUAL");`
  - L248: `assertThat(notifyStatus(small)).isEqualTo("BUNDLED");`
- L253 `groupsIndependent` — 9. 사용자 · 날짜가 다르면 따로 판정 — 한쪽이 준비 안 돼도 다른 쪽은 만든다
  - L261: `assertThat(notifications(ready)).hasSize(1);`
  - L262: `assertThat(notifications(waiting)).isEmpty();`
  - L263: `assertThat(result.notReady()).isGreaterThanOrEqualTo(1);`

### DiscordWebhookClientTest

- 소스: `backend/src/test/java/com/project/assetory/ops/DiscordWebhookClientTest.java`
- 분류: 통합 테스트
- L72 `blankUrl` — 1. URL이 비어 있으면 꺼짐 — 요청 0회
  - L75: `assertThat(client.isEnabled()).isFalse();`
  - L76: `assertThat(client.send("x")).isFalse();`
  - L77: `assertThat(client("  ", Duration.ofSeconds(1)).isEnabled()).isFalse();`
  - L78: `assertThat(bodies).isEmpty();`
- L83 `postsJson` — 2. JSON {content} 로 보낸다 — 따옴표 · 줄바꿈도 그대로, 멘션은 막는다(allowed_mentions 비움)
  - L86: `assertThat(sent).isTrue();`
  - L87: `assertThat(contentTypes.get(0)).startsWith("application/json");`
  - L89: `assertThat(body.get("content").asText()).isEqualTo("[Assetory 운영] \"배치\"\n실패");`
  - L90: `assertThat(body.get("allowed_mentions").get("parse")).isEmpty();`
- L96 `serverError` — 3. 서버 오류(500)는 false — 예외 없음, 로그에 URL(토큰)을 남기지 않는다
  - L99: `assertThat(client(url(), Duration.ofSeconds(1)).send("x")).isFalse();`
  - L101: `assertThat(output.getOut()).contains("[OpsAlert] 디스코드 전송 실패").doesNotContain("fake-only-token");`
- L106 `timeout` — 4. 타임아웃이면 false — 읽기 타임아웃 안에 돌아온다
  - L112: `assertThat(sent).isFalse();`
  - L113: `assertThat(Duration.ofNanos(System.nanoTime() - start)).isLessThan(Duration.ofMillis(1_800));`
- L118 `unreachable` — 5. 연결할 수 없는 주소도 false — 예외 없음
  - L121: `assertThat(client(url(), Duration.ofMillis(300)).send("x")).isFalse();`

### OpsAlertServiceTest

- 소스: `backend/src/test/java/com/project/assetory/ops/OpsAlertServiceTest.java`
- 분류: 단위 테스트
- L77 `disabled` — 1. 전송이 꺼져 있으면(웹훅 URL 없음) 보내지 않는다 — 예외 없음
  - L80: `assertThatCode(() -> service.alert(OpsAlertType.BATCH_FAILED, "거래일 판정 불가 — 실행 중단")).doesNotThrowAnyException();`
  - L82: `assertThat(sender.sent).isEmpty();`
- L87 `messageFormat` — 2. 메시지 = 유형 · 내용 · 시각(KST)만
  - L90: `assertThat(sender.sent).containsExactly("[Assetory 운영] 요약 실행 중단 — 요약 중단 errorType=AUTH (2026-12-01 16:00 KST)");`
- L95 `suppression` — 3. 같은 종류는 억제 시간(1시간) 안에 1번만 — 다른 종류 · 다른 소스는 따로, 시간이 지나면 다시 보낸다(경계 포함)
  - L103: `assertThat(sender.sent).hasSize(4);`
  - L108: `assertThat(sender.sent).hasSize(5);`
  - L109: `assertThat(sender.sent.get(4)).contains("— g");`
- L114 `sendFailureIsolated` — 4. 전송이 예외를 던져도 호출한 쪽을 멈추지 않는다 — 실패는 억제 기록을 남기지 않아 다음 번에 다시 시도
  - L116: `assertThatCode(() -> service.alert(OpsAlertType.BATCH_FAILED, "a")).doesNotThrowAnyException();`
  - L121: `assertThat(sender.sent).hasSize(1);`
- L126 `consecutiveFailures` — 5. 외부 API 장애 — 같은 소스가 3회 실행 연속 실패하면 1번 보낸다, 성공하면 다시 센다, 판정 없음(null)은 세지 않는다
  - L131: `assertThat(sender.sent).isEmpty();`
  - L134: `assertThat(sender.sent).hasSize(1);`
  - L135: `assertThat(sender.sent.get(0)).startsWith("[Assetory 운영] 외부 API 장애 — DART 수집 오류 3회 실행 연속");`
  - L140: `assertThat(sender.sent).hasSize(1);`
- L145 `kstTime` — 6. 시계 시간대와 관계없이 메시지 시각은 KST
  - L152: `assertThat(sender.sent.get(0)).endsWith("(2026-12-01 16:00 KST)");`

### AssetChangeCalculatorTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/domain/AssetChangeCalculatorTest.java`
- 분류: 단위 테스트
- L41 `monthTarget` — 1. 전월: 3/31 → 2/28(평년) · 2/29(윤년), 1/15 → 전년 12/15
  - L42: `assertThat(AssetChangeCalculator.monthTarget(LocalDate.of(2026, 3, 31))).isEqualTo(LocalDate.of(2026, 2, 28));`
  - L43: `assertThat(AssetChangeCalculator.monthTarget(LocalDate.of(2028, 3, 31))).isEqualTo(LocalDate.of(2028, 2, 29));`
  - L44: `assertThat(AssetChangeCalculator.monthTarget(LocalDate.of(2027, 1, 15))).isEqualTo(LocalDate.of(2026, 12, 15));`
- L49 `yearTarget` — 2. 전년: 2/29 → 전년 2/28
  - L50: `assertThat(AssetChangeCalculator.yearTarget(LocalDate.of(2028, 2, 29))).isEqualTo(LocalDate.of(2027, 2, 28));`
  - L51: `assertThat(AssetChangeCalculator.yearTarget(AS_OF)).isEqualTo(LocalDate.of(2025, 10, 28));`
- L63 `baseBeforeTarget_compared` — 3. 기준 행이 목표 날짜보다 앞선 COMPLETE → 그대로 비교하고 baseDate 반환 (간격 제한 없음)
  - L69: `assertThat(c.available()).isTrue();`
  - L70: `assertThat(c.baseDate()).isEqualTo(LocalDate.of(2026, 9, 10));`
  - L71: `assertThat(c.baseTotal()).isEqualByComparingTo("3250000");`
  - L72: `assertThat(c.changeAmount()).isEqualByComparingTo("250000");`
- L78 `noBase_unavailable` — 4. 기준 행 없음(기간 미달) → available=false, 값은 모두 NULL
  - L81: `assertThat(c).isEqualTo(Comparison.UNAVAILABLE);`
  - L82: `assertThat(c.available()).isFalse();`
  - L83: `assertThat(c.baseDate()).isNull();`
  - L84: `assertThat(c.changeAmount()).isNull();`
- L89 `rate_baseZero_null` — 6-1. 증감률: 기준 total 0 → NULL (증감액은 계산)
  - L94: `assertThat(c.changeAmount()).isEqualByComparingTo("3500000");`
  - L95: `assertThat(c.changeRate()).isNull();`
- L100 `rate_halfUpBoundary` — 6-2. 증감률: 퍼센트 HALF_UP 4자리 경계 — 0.00005% 올림, 0.00004999% 내림
  - L114: `assertThat(up.changeRate()).isEqualByComparingTo("0.0001");`
  - L115: `assertThat(down.changeRate()).isEqualByComparingTo("0.0000");`
  - L116: `assertThat(negative.changeRate()).isEqualByComparingTo("-0.0001");`
- L121 `market_allPresent` — 7-1. 기간 market 전부 값 있음 → market = 합, other = 증감 − 합
  - L126: `assertThat(c.marketChangeAmount()).isEqualByComparingTo("150000");`
  - L127: `assertThat(c.otherChangeAmount()).isEqualByComparingTo("100000"); // 250,000 − 150,000`
- L132 `market_containsNull` — 7-2. 기간 market에 NULL 포함 → market · other 둘 다 NULL (0으로 채우지 않음), 증감액은 계산
  - L137: `assertThat(c.changeAmount()).isEqualByComparingTo("250000");`
  - L138: `assertThat(c.marketChangeAmount()).isNull();`
  - L139: `assertThat(c.otherChangeAmount()).isNull();`
- L144 `assetClassChanges` — 8. 자산군 증감 = 최근 − 기준, 한쪽이 NULL인 자산군만 NULL
  - L149: `assertThat(c.assetClassChanges().securities()).isEqualByComparingTo("200000");`
  - L150: `assertThat(c.assetClassChanges().deposit()).isNull();`
  - L151: `assertThat(c.assetClassChanges().cash()).isEqualByComparingTo("50000");`
- L161 `allPresent` — 전부 값 있음 → 합, NULL 포함 아님
  - L164: `assertThat(sum.sum()).isEqualByComparingTo("25.50");`
  - L165: `assertThat(sum.containsNull()).isFalse();`
- L170 `containsNull` — NULL 하나 → NULL 포함 (compare에서 market · other 둘 다 NULL)
  - L173: `assertThat(sum.containsNull()).isTrue();`
  - L176: `assertThat(c.marketChangeAmount()).isNull();`
  - L177: `assertThat(c.otherChangeAmount()).isNull();`
- L182 `empty` — 빈 목록 → 0 (NULL 아님), NULL 포함 아님
  - L185: `assertThat(sum.sum()).isNotNull().isEqualByComparingTo("0");`
  - L186: `assertThat(sum.containsNull()).isFalse();`
- L196 `compared` — 첫 COMPLETE ~ 최근 COMPLETE 비교, baseDate = 첫 기록일
  - L202: `assertThat(c.available()).isTrue();`
  - L203: `assertThat(c.baseDate()).isEqualTo(LocalDate.of(2026, 10, 14));`
  - L204: `assertThat(c.changeAmount()).isEqualByComparingTo("100000");`
  - L205: `assertThat(c.marketChangeAmount()).isEqualByComparingTo("100000");`
- L211 `firstIsLatest_unavailable` — 첫 COMPLETE = 최근 COMPLETE → 변화 0이 아니라 available=false
  - L214: `assertThat(AssetChangeCalculator.sinceFirstRecord(only, only, new MarketSum(null, false)))`
  - L216: `assertThat(AssetChangeCalculator.sinceFirstRecord(only, null, new MarketSum(null, false)))`
- L230 `firstComplete_unavailable` — 5. 첫 COMPLETE(base_snapshot_date NULL) → available=false
  - L233: `assertThat(AssetChangeCalculator.day(latest, stored, null)).isEqualTo(Comparison.UNAVAILABLE);`
- L238 `storedValuesAsIs` — 9. 전일 결과 = 저장된 base_snapshot_date · day_change_amount · day_change_rate · market · other 그대로
  - L245: `assertThat(c.available()).isTrue();`
  - L246: `assertThat(c.baseDate()).isEqualTo(LocalDate.of(2026, 10, 27));`
  - L247: `assertThat(c.baseTotal()).isEqualByComparingTo("3250000");`
  - L248: `assertThat(c.changeAmount()).isEqualByComparingTo("249999.99");`
- L258 `storedMarketNull` — 저장된 market · other가 NULL(전환기) → 그대로 NULL
  - L263: `assertThat(c.changeAmount()).isEqualByComparingTo("250000");`
  - L264: `assertThat(c.marketChangeAmount()).isNull();`
  - L265: `assertThat(c.otherChangeAmount()).isNull();`
- L270 `baseValuesMissing` — 기준일 행 값이 없으면(조회 불가) baseTotal · 자산군 증감만 NULL, 저장된 증감은 그대로
  - L275: `assertThat(c.available()).isTrue();`
  - L276: `assertThat(c.changeAmount()).isEqualByComparingTo("250000");`
  - L277: `assertThat(c.baseTotal()).isNull();`
  - L278: `assertThat(c.assetClassChanges().securities()).isNull();`

### PortfolioCalculatorTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/domain/PortfolioCalculatorTest.java`
- 분류: 단위 테스트
- L33 `basic` — 1. 원금 · 손익 · 손익률
  - L36: `assertThat(p.principal()).isEqualByComparingTo("650000");`
  - L37: `assertThat(p.profitLoss()).isEqualByComparingTo("62000");`
  - L38: `assertThat(p.profitLossRate()).isEqualByComparingTo("9.5385"); // 62,000 / 650,000 = 9.538461…%`
- L43 `principalRounding` — 1-1. 원금 반올림 — 수량 × 평균 매입가를 HALF_UP 2자리 (0.3333 × 1000.55 = 333.483315 → 333.48)
  - L46: `assertThat(p.principal()).isEqualByComparingTo("333.48");`
  - L47: `assertThat(p.profitLoss()).isEqualByComparingTo("0.02");`
- L52 `rateBoundary` — 1-2. 손익률 4자리 HALF_UP 경계 — 0.00005% 올림, 0.0000499990% 내림
  - L53: `assertThat(profit("2000001", "20000", "100").profitLossRate()).isEqualByComparingTo("0.0001");   // 1 / 2,000,000`
  - L54: `assertThat(profit("2000041", "1", "2000040").profitLossRate()).isEqualByComparingTo("0.0000");   // 1 / 2,000,040`
- L59 `loss` — 6. 손실(음수) — 손익 음수, 손익률 HALF_UP은 0에서 먼 쪽 (−0.00005% → −0.0001)
  - L63: `assertThat(small.profitLoss()).isEqualByComparingTo("-1");`
  - L64: `assertThat(small.profitLossRate()).isEqualByComparingTo("-0.0001");`
  - L65: `assertThat(big.profitLoss()).isEqualByComparingTo("-50000");`
  - L66: `assertThat(big.profitLossRate()).isEqualByComparingTo("-7.6923"); // −50,000 / 650,000 = −7.692307…%`
- L71 `missingInputs_null` — 2. 평균 매입가 NULL · 매칭 holdings 없음(입력 null) · 기록 수량 NULL(전환기) → 원금 · 손익 · 손익률 NULL (0 채움 금지)
  - L75: `assertThat(p.principal()).isNull();`
  - L76: `assertThat(p.profitLoss()).isNull();`
  - L77: `assertThat(p.profitLossRate()).isNull();`
  - L79: `assertThat(PortfolioCalculator.profit(new HoldingInput(d("712000"), d("10"), null))).isEqualTo(Profit.NONE);`
- L84 `zeroPrincipal` — 3. 원금 0(평균 매입가 0) → 손익 = 평가금액, 손익률만 NULL
  - L87: `assertThat(p.principal()).isEqualByComparingTo("0");`
  - L88: `assertThat(p.profitLoss()).isEqualByComparingTo("712000");`
  - L89: `assertThat(p.profitLossRate()).isNull();`
- L99 `rounding` — 4. 비중 2자리 HALF_UP — 0.005% 올림, 1/3 → 33.33, 2/3 → 66.67
  - L100: `assertThat(PortfolioCalculator.ratio(d("1"), d("20000"))).isEqualByComparingTo("0.01");  // 0.005%`
  - L101: `assertThat(PortfolioCalculator.ratio(d("100"), d("300"))).isEqualByComparingTo("33.33");`
  - L102: `assertThat(PortfolioCalculator.ratio(d("200"), d("300"))).isEqualByComparingTo("66.67");`
  - L103: `assertThat(PortfolioCalculator.ratio(d("712000"), d("3100000"))).isEqualByComparingTo("22.97"); // 22.967…`
- L108 `nullCases` — 4-1. 총자산 0 · 총자산 NULL · 금액 NULL → NULL
  - L109: `assertThat(PortfolioCalculator.ratio(d("100"), d("0"))).isNull();`
  - L110: `assertThat(PortfolioCalculator.ratio(d("100"), null)).isNull();`
  - L111: `assertThat(PortfolioCalculator.ratio(null, d("300"))).isNull();`
- L116 `noSumCorrection` — 5. 자산군 비중 합은 보정하지 않는다 — 100 · 100 · 100 / 300 → 33.33 × 3 = 99.99
  - L123: `assertThat(sum).isEqualByComparingTo("99.99");`

### SnapshotJudgeTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotJudgeTest.java`
- 분류: 단위 테스트
- L65 `allSuccess_complete` — 1. 모든 연동 SUCCESS + 모든 종목 COLLECTED + 수기 유효 → COMPLETE
  - L69: `assertThat(j.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L70: `assertThat(j.securitiesAmount()).isEqualByComparingTo("712000");`
  - L71: `assertThat(j.cashAmount()).isEqualByComparingTo("150000");`
  - L72: `assertThat(j.totalAsset()).isEqualByComparingTo("862000");`
- L77 `someTickerFailed_partial` — 2. 일부 종목 시세 FAILED → PARTIAL, 실패 종목 detail 없음, securities_amount = 성공분 합
  - L82: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L83: `assertThat(j.securitiesAmount()).isEqualByComparingTo("712000");`
  - L84: `assertThat(detail(j, ACC1, "000660")).isEmpty();`
  - L85: `assertThat(detail(j, ACC1, "005930")).isPresent();`
- L91 `accountFailed_withManual_partial` — 3. 연동 FAILED + 수기 있음 → PARTIAL, 그 계좌는 예수금 포함 detail 없음 (이월 없음)
  - L94: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L95: `assertThat(j.details()).extracting(Detail::assetId).containsExactly(CASH_ASSET);`
  - L96: `assertThat(j.cashAmount()).isEqualByComparingTo("50000");`
  - L97: `assertThat(j.securitiesAmount()).isNull(); // 증권 자산군 단위가 전부 실패 → NULL (확정 7)`
- L103 `accountFailed_noManual_failed` — 4. 연동 FAILED + 수기 없음 → FAILED, 금액 전부 NULL, detail 없음
  - L106: `assertThat(j.status()).isEqualTo(SnapshotStatus.FAILED);`
  - L107: `assertThat(j.totalAsset()).isNull();`
  - L108: `assertThat(j.securitiesAmount()).isNull();`
  - L109: `assertThat(j.depositAmount()).isNull();`
- L116 `excludedAuthOnly_failed` — 5. EXCLUDED_AUTH 연동만, 수기 없음 → FAILED
  - L117: `assertThat(judge(List.of(Account.of(ACC1, AccountStatus.EXCLUDED_AUTH)), List.of()).status())`
- L123 `excludedAuth_withManual_partial` — 6. EXCLUDED_AUTH + 수기 있음 → PARTIAL
  - L124: `assertThat(judge(List.of(Account.of(ACC1, AccountStatus.EXCLUDED_AUTH)), List.of(cash("50000"))).status())`
- L130 `noTargets_empty` — 7. 판정 대상 자산이 하나도 없음 → 결과 없음 (COMPLETE 공집합을 만들지 않는다)
  - L131: `assertThat(SnapshotJudge.judge(new SnapshotInput(DAY, AT, List.of(), List.of()))).isEmpty();`
- L136 `manualOnly_complete` — 8. 연동 0개 + 수기 자산만 → COMPLETE
  - L140: `assertThat(j.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L141: `assertThat(j.totalAsset()).isEqualByComparingTo("1050000");`
- L146 `zeroDeposit_complete` — 9. 예수금 정상 0원 + 종목 정상 → COMPLETE (정상 0은 유효)
  - L149: `assertThat(j.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L150: `assertThat(j.cashAmount()).isEqualByComparingTo("0");`
  - L151: `assertThat(detail(j, ACC1, null).orElseThrow().amount()).isEqualByComparingTo("0");`
- L156 `emptyResult_missing` — 10. EMPTY_RESULT → 그 계좌 누락: 수기 있으면 PARTIAL, 없으면 FAILED
  - L157: `assertThat(judge(List.of(Account.of(ACC1, AccountStatus.EMPTY_RESULT)), List.of(cash("1"))).status())`
  - L159: `assertThat(judge(List.of(Account.of(ACC1, AccountStatus.EMPTY_RESULT)), List.of()).status())`
- L165 `lockFailed_missing` — 11. LOCK_FAILED → 그 계좌 누락: 수기 있으면 PARTIAL, 없으면 FAILED
  - L166: `assertThat(judge(List.of(Account.of(ACC1, AccountStatus.LOCK_FAILED)), List.of(cash("1"))).status())`
  - L168: `assertThat(judge(List.of(Account.of(ACC1, AccountStatus.LOCK_FAILED)), List.of()).status())`
- L174 `halted_withPrevClose_complete` — 12. HALTED + 직전 종가 있음, 나머지 정상 → COMPLETE, 평가 = 직전 종가 × 수량
  - L179: `assertThat(j.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L180: `assertThat(detail(j, ACC1, "111111").orElseThrow().amount()).isEqualByComparingTo("60000");`
  - L181: `assertThat(j.securitiesAmount()).isEqualByComparingTo("772000");`
- L186 `halted_noPrevClose_partial` — 13. HALTED + 직전 종가 없음 → 그 종목 실패 → PARTIAL
  - L191: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L192: `assertThat(detail(j, ACC1, "111111")).isEmpty();`
- L197 `depositOnly_complete` — 14. 보유 종목 0개 + 예수금만 있는 증권 계좌 SUCCESS → COMPLETE
  - L200: `assertThat(j.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L201: `assertThat(j.securitiesAmount()).isEqualByComparingTo("0");`
  - L202: `assertThat(j.totalAsset()).isEqualByComparingTo("300000");`
- L207 `oneOfManyFailed_partial` — 15. 연동 여러 개 중 하나만 FAILED → PARTIAL
  - L212: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L213: `assertThat(j.details()).extracting(Detail::assetId).containsOnly(ACC1);`
- L223 `assetClassAggregation` — 증권 예수금 + 수기 CASH → cash, 수기 DEPOSIT · SAVINGS → deposit, 종목 → securities, total = 합
  - L229: `assertThat(j.securitiesAmount()).isEqualByComparingTo("712000");`
  - L230: `assertThat(j.cashAmount()).isEqualByComparingTo("150000");`
  - L231: `assertThat(j.depositAmount()).isEqualByComparingTo("1200000");`
  - L232: `assertThat(j.totalAsset()).isEqualByComparingTo("2062000");`
- L238 `valuationRounding` — 평가액 = 종가 × 그 실행의 보유수량, 종목별 HALF_UP 소수 2자리 후 합산 — detail 합 = 자산군 금액
  - L244: `assertThat(detail(j, ACC1, "A00001").orElseThrow().amount()).isEqualByComparingTo("333.48");`
  - L245: `assertThat(detail(j, ACC1, "A00002").orElseThrow().amount()).isEqualByComparingTo("0.50");`
  - L246: `assertThat(j.securitiesAmount()).isEqualByComparingTo("333.98");`
- L256 `tickerDetail_keepsQuantityAndPrice` — 종목 detail: quantity · price = 입력값, amount = HALF_UP(quantity × price, 2)
  - L262: `assertThat(fractional.quantity()).isEqualByComparingTo("0.3333");`
  - L263: `assertThat(fractional.price()).isEqualByComparingTo("1000.55");`
  - L264: `assertThat(fractional.amount()).isEqualByComparingTo(`
  - L268: `assertThat(samsung.quantity()).isEqualByComparingTo("10");`
- L275 `haltedDetail_priceIsPreviousClose` — 거래정지 종목: price = 직전 종가
  - L280: `assertThat(halted.quantity()).isEqualByComparingTo("5");`
  - L281: `assertThat(halted.price()).isEqualByComparingTo("12000");`
  - L282: `assertThat(halted.amount()).isEqualByComparingTo("60000");`
- L287 `assetLevelDetail_nullQuantityAndPrice` — ticker NULL detail(증권 예수금 · 수기 자산): quantity · price 모두 NULL
  - L293: `assertThat(assetLevel.quantity()).isNull();`
  - L294: `assertThat(assetLevel.price()).isNull();`
- L305 `securitiesAllFailed_null` — 증권 계좌 전부 실패 + 수기 CASH 있음 → securities NULL, cash = 수기만, deposit 0(대상 없음)
  - L309: `assertThat(j.securitiesAmount()).isNull();`
  - L310: `assertThat(j.cashAmount()).isEqualByComparingTo("50000");`
  - L311: `assertThat(j.depositAmount()).isEqualByComparingTo("0");`
  - L312: `assertThat(j.totalAsset()).isEqualByComparingTo("50000");`
- L317 `noSecuritiesTarget_zero` — 증권 연동이 없는 사용자 → securities 0 (대상 없음)
  - L320: `assertThat(j.securitiesAmount()).isEqualByComparingTo("0");`
- L325 `allHoldingsFailed_null` — 계좌는 성공했지만 보유 종목 시세가 전부 실패 → securities NULL, 예수금은 cash
  - L329: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L330: `assertThat(j.securitiesAmount()).isNull();`
  - L331: `assertThat(j.cashAmount()).isEqualByComparingTo("100000");`
  - L332: `assertThat(j.totalAsset()).isEqualByComparingTo("100000");`
- L337 `depositAllFailed_null` — 수기 DEPOSIT 전부 balance 누락 → deposit NULL
  - L341: `assertThat(j.depositAmount()).isNull();`
  - L342: `assertThat(j.cashAmount()).isEqualByComparingTo("1");`
- L352 `nullDeposit_accountFails` — SUCCESS인데 예수금 null → 그 계좌 전체 실패 (부분 반영 없음)
  - L356: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L357: `assertThat(j.details()).extracting(Detail::assetId).containsOnly(CASH_ASSET);`
- L362 `nullQuantityOrClose_tickerFails` — 종목 수량 null · COLLECTED인데 종가 null → 그 종목 실패
  - L368: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L369: `assertThat(detail(j, ACC1, "005930")).isEmpty();`
  - L370: `assertThat(detail(j, ACC1, "000660")).isEmpty();`
  - L371: `assertThat(j.securitiesAmount()).isEqualByComparingTo("80000");`
- L376 `nullManualBalance_fails` — 수기 balance null → 그 자산 실패
  - L380: `assertThat(j.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L381: `assertThat(j.cashAmount()).isNull(); // CASH 단위가 전부 실패 → NULL (0으로 채우지 않음)`
  - L382: `assertThat(j.details()).extracting(Detail::assetId).containsOnly(DEPOSIT_ASSET);`
- L387 `allNull_failed` — 모든 대상이 null이면 FAILED
  - L388: `assertThat(judge(List.of(), List.of(cash(null))).status()).isEqualTo(SnapshotStatus.FAILED);`
- L400 `computed` — 직전 COMPLETE 대비 변화액 · 변화율(퍼센트, HALF_UP 4자리)
  - L403: `assertThat(change.baseSnapshotDate()).isEqualTo(LocalDate.of(2026, 10, 8));`
  - L404: `assertThat(change.amount()).isEqualByComparingTo("10000");`
  - L405: `assertThat(change.rate()).isEqualByComparingTo("10.0000");`
- L410 `rateRounding` — 변화율은 소수 4자리 HALF_UP — 1/3 증가는 33.3333%
  - L412: `assertThat(SnapshotJudge.dayChange(now, DAY.minusDays(1), d("3")).rate()).isEqualByComparingTo("33.3333");`
- L417 `noPrevious` — 직전 COMPLETE 없음 → base · 변화액 · 변화율 모두 NULL
  - L420: `assertThat(change.baseSnapshotDate()).isNull();`
  - L421: `assertThat(change.amount()).isNull();`
  - L422: `assertThat(change.rate()).isNull();`
- L427 `previousZero` — 직전 total이 0 → 변화율 NULL, 변화액은 계산
  - L430: `assertThat(change.amount()).isEqualByComparingTo("110000");`
  - L431: `assertThat(change.rate()).isNull();`
- L436 `notComplete_allNull` — PARTIAL · FAILED는 직전 COMPLETE가 있어도 전일 대비 3개 컬럼 모두 NULL
  - L440: `assertThat(SnapshotJudge.dayChange(partial, DAY.minusDays(1), d("100"))).isEqualTo(DayChange.NONE);`
  - L441: `assertThat(SnapshotJudge.dayChange(failed, DAY.minusDays(1), d("100"))).isEqualTo(DayChange.NONE);`
- L465 `held_priceUp` — 1. 계속 보유 · 가격 상승 → market = q × Δp, other = day_change − market
  - L471: `assertThat(m.market()).isEqualByComparingTo("12000");`
  - L472: `assertThat(m.other()).isEqualByComparingTo("100000");`
- L477 `added_minIsBase` — 2. 추가 매수(10 → 15주) → 계속 보유 10주만 반영
  - L483: `assertThat(m.market()).isEqualByComparingTo("12000");`
  - L484: `assertThat(m.other()).isEqualByComparingTo("356000");`
- L489 `sold_minIsToday` — 3. 일부 매도(10 → 4주) → 계속 보유 4주만 반영
  - L495: `assertThat(m.market()).isEqualByComparingTo("4800");`
  - L496: `assertThat(m.other()).isEqualByComparingTo("-420000");`
- L501 `soldOutAndNew_zero` — 4. 전량 매도 종목 · 신규 종목 → 그 종목 기여 0
  - L507: `assertThat(m.market()).isEqualByComparingTo("30000"); // 000660만`
  - L508: `assertThat(m.other()).isEqualByComparingTo("-620000");`
- L513 `sameTickerTwoAccounts_separate` — 5. 같은 ticker를 두 계좌에 보유 → (asset_id, ticker)별로 따로 계산
  - L520: `assertThat(m.market()).isEqualByComparingTo("7000");`
  - L521: `assertThat(m.other()).isEqualByComparingTo("-7000");`
- L526 `halted_zero` — 6. 거래정지(오늘 단가 = 기준일 단가) → 기여 0
  - L532: `assertThat(m.market()).isEqualByComparingTo("0");`
  - L533: `assertThat(m.other()).isEqualByComparingTo("50000");`
- L538 `noStocks_zero` — 7. 종목 없는 사용자(예수금 · 수기만) → market 0(정상 0), other = day_change
  - L544: `assertThat(m.market()).isNotNull().isEqualByComparingTo("0");`
  - L545: `assertThat(m.other()).isEqualByComparingTo("20000");`
- L550 `baseQuantityOrPriceMissing_null` — 8. 계속 보유 종목의 기준일 quantity 또는 price가 NULL(컬럼 추가 전 행 등) → 둘 다 NULL, 0으로 채우지 않음
  - L557: `assertThat(m).isEqualTo(MarketChange.NONE);`
- L563 `noBaseOrNoDayChange_null` — 9. 기준(직전 COMPLETE) 없음 · day_change NULL → 둘 다 NULL
  - L567: `assertThat(SnapshotJudge.marketChange(base, today, DayChange.NONE)).isEqualTo(MarketChange.NONE);`
  - L568: `assertThat(SnapshotJudge.marketChange(base, today, new DayChange(BASE, null, null))).isEqualTo(MarketChange.NONE);`
- L573 `roundPerTickerThenSum` — 10. 종목별 HALF_UP 2자리 후 합산 — 합산 후 반올림과 다른 입력
  - L580: `assertThat(m.market()).isEqualByComparingTo("0.02");`
  - L581: `assertThat(m.other()).isEqualByComparingTo("-0.01");`
- L586 `stockSplit_documentedLimitation` — 11. 액면분할(10주 × 100,000 → 20주 × 50,000) → market −500,000, other +500,000 (문서화된 한계)
  - L593: `assertThat(m.market()).isEqualByComparingTo("-500000");`
  - L594: `assertThat(m.other()).isEqualByComparingTo("500000");`

### SnapshotRecordCalculatorTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotRecordCalculatorTest.java`
- 분류: 단위 테스트
- L40 `mixed` — 1. COMPLETE · PARTIAL · FAILED 섞임 → 누락 행마다 그 앞 마지막 COMPLETE, COMPLETE 행은 자기 값
  - L49: `assertThat(refs).containsExactly(`
- L58 `consecutiveMissing` — 2. 연속 누락 → 모두 같은 직전 COMPLETE
  - L67: `assertThat(refs.subList(1, 4)).containsOnly(new Reference(SEP_1, d("3000000")));`
- L72 `firstDayMissing_usesPreviousMonth` — 3. 달 첫날이 누락 → 입력으로 받은 전달 마지막 COMPLETE 사용
  - L80: `assertThat(refs).containsExactly(august, new Reference(SEP_1.plusDays(1), d("3000000")));`
- L85 `noPreviousComplete` — 4. 직전 COMPLETE가 전혀 없음 → 날짜 · 총자산 null (0으로 채우지 않음)
  - L92: `assertThat(refs).containsOnly(Reference.NONE);`
  - L93: `assertThat(Reference.NONE.date()).isNull();`
  - L94: `assertThat(Reference.NONE.totalAsset()).isNull();`
- L99 `empty` — 빈 목록 → 빈 결과
  - L100: `assertThat(SnapshotRecordCalculator.references(null, List.of())).isEmpty();`
- L110 `counts` — 5. NULL · 0 제외, PARTIAL · FAILED 행 제외
  - L122: `assertThat(result.risingDays()).isEqualTo(2);`
  - L123: `assertThat(result.fallingDays()).isEqualTo(1);`
- L128 `empty` — 빈 목록 → 0 · 0
  - L129: `assertThat(SnapshotRecordCalculator.riseFall(List.of())).isEqualTo(new RiseFall(0, 0));`

### SnapshotRevaluatorTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/domain/SnapshotRevaluatorTest.java`
- 분류: 단위 테스트
- L50 `revaluesOnlyChangedTickers` — 확정 종가가 다른 종목만 단가 · 금액을 바꾼다 — 금액 = HALF_UP2(확정 종가 × 그날 기록 수량), 수량은 그대로
  - L56: `assertThat(samsung.price()).isEqualByComparingTo("225000");`
  - L57: `assertThat(samsung.quantity()).isEqualByComparingTo("10");`
  - L58: `assertThat(samsung.amount()).isEqualByComparingTo("2250000.00");`
  - L59: `assertThat(samsung.amount().scale()).isEqualTo(2);`
- L65 `adjustsSecuritiesAndTotalOnly` — 증권 · 총자산은 차액만큼 바뀌고, 예적금 · 현금 · 수집 상태 · 예수금 · 수기 자산 행은 그대로
  - L69: `assertThat(result.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L70: `assertThat(result.securitiesAmount()).isEqualByComparingTo("2400000.00");`
  - L71: `assertThat(result.totalAsset()).isEqualByComparingTo("4000000.00");`
  - L72: `assertThat(result.depositAmount()).isEqualByComparingTo("1000000.00");`
- L81 `noChangeIsEmpty` — 바뀐 종가가 없으면 empty — 같은 보정을 다시 돌려도 기록을 건드리지 않는다(멱등)
  - L82: `assertThat(SnapshotRevaluator.revalue(stored(SnapshotStatus.COMPLETE),`
  - L84: `assertThat(SnapshotRevaluator.revalue(stored(SnapshotStatus.COMPLETE), Map.of())).isEmpty();`
  - L85: `assertThat(SnapshotRevaluator.revalue(stored(SnapshotStatus.COMPLETE),`
- L91 `skipsRowsNotPricedWithProvisionalClose` — 그날 잠정 종가로 평가하지 않은 행(거래정지 — 직전 종가로 평가)은 건드리지 않는다
  - L97: `assertThat(SnapshotRevaluator.revalue(halted,`
- L103 `skipsRowsWithoutQuantityOrPrice` — 수량 또는 단가가 없는 행은 0으로 채우지 않고 건드리지 않는다
  - L109: `assertThat(SnapshotRevaluator.revalue(legacy,`
- L115 `correctsSameTickerInTwoAccounts` — 같은 종목이 두 계좌에 있으면 둘 다 보정한다
  - L124: `assertThat(result.details()).extracting(Detail::amount)`
  - L127: `assertThat(result.securitiesAmount()).isEqualByComparingTo("3375000.00");`
  - L128: `assertThat(result.totalAsset()).isEqualByComparingTo("3375000.00");`
- L133 `partialKeepsStatusFailedIsEmpty` — PARTIAL은 상태를 유지한 채 저장된(성공한) 종목만 보정, FAILED(행 없음)는 empty
  - L136: `assertThat(result.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L137: `assertThat(result.totalAsset()).isEqualByComparingTo("4000000.00");`
  - L140: `assertThat(SnapshotRevaluator.revalue(failed,`
- L146 `recomputedChangesUseConfirmedPrice` — 보정한 판정으로 기존 공식을 다시 쓰면 전일 대비 · 시장가격 영향이 확정 종가 기준으로 바뀐다
  - L161: `assertThat(day.amount()).isEqualByComparingTo("50000.00");      // 잠정이면 30,000`
  - L162: `assertThat(market.market()).isEqualByComparingTo("50000.00");   // 10주 × (225,000 − 220,000)`
  - L163: `assertThat(market.other()).isEqualByComparingTo("0.00");`

### TrendPeriodTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/domain/TrendPeriodTest.java`
- 분류: 단위 테스트
- L19 `oneMonthTarget` — 1M 목표 날짜: 3/31 → 2/28(평년) · 2/29(윤년), 1/15 → 전년 12/15 (B4 monthTarget과 같음)
  - L20: `assertThat(TrendPeriod.ONE_MONTH.targetDate(LocalDate.of(2026, 3, 31))).contains(LocalDate.of(2026, 2, 28));`
  - L21: `assertThat(TrendPeriod.ONE_MONTH.targetDate(LocalDate.of(2028, 3, 31))).contains(LocalDate.of(2028, 2, 29));`
  - L22: `assertThat(TrendPeriod.ONE_MONTH.targetDate(LocalDate.of(2027, 1, 15))).contains(LocalDate.of(2026, 12, 15));`
- L27 `oneYearTarget` — 1Y 목표 날짜: 2/29 → 전년 2/28 (B4 yearTarget과 같음)
  - L28: `assertThat(TrendPeriod.ONE_YEAR.targetDate(LocalDate.of(2028, 2, 29))).contains(LocalDate.of(2027, 2, 28));`
  - L29: `assertThat(TrendPeriod.ONE_YEAR.targetDate(LocalDate.of(2026, 10, 1))).contains(LocalDate.of(2025, 10, 1));`
- L34 `allHasNoTarget` — ALL은 목표 날짜가 없다 (시작점 = 첫 COMPLETE)
  - L35: `assertThat(TrendPeriod.ALL.targetDate(LocalDate.of(2026, 10, 1))).isEmpty();`
- L40 `codeMapping` — 문자열 매핑: 1M · 1Y · ALL ↔ enum (대문자 정확히 일치)
  - L41: `assertThat(TrendPeriod.fromCode("1M")).isEqualTo(TrendPeriod.ONE_MONTH);`
  - L42: `assertThat(TrendPeriod.fromCode("1Y")).isEqualTo(TrendPeriod.ONE_YEAR);`
  - L43: `assertThat(TrendPeriod.fromCode("ALL")).isEqualTo(TrendPeriod.ALL);`
  - L44: `assertThat(TrendPeriod.ONE_MONTH.code()).isEqualTo("1M");`
- L53 `invalidCode` — 허용하지 않는 값(다른 기간 · 소문자 · 공백 · enum 이름 · 빈 문자열 · null) → IllegalArgumentException
  - L54: `assertThatThrownBy(() -> TrendPeriod.fromCode(code)).isInstanceOf(IllegalArgumentException.class);`

### AssetChangeQueryServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/AssetChangeQueryServiceIntegrationTest.java`
- 분류: 통합 테스트
- L83 `skipsPartialAndFailed` — 1. COMPLETE 사이의 PARTIAL · FAILED는 건너뛰고 COMPLETE끼리 비교 (전월 기준 = 9/1 이하 마지막 COMPLETE)
  - L91: `assertThat(result.asOfDate()).isEqualTo(AS_OF);`
  - L92: `assertThat(result.totalAsset()).isEqualByComparingTo("3300000");`
  - L94: `assertThat(month.available()).isTrue();`
  - L95: `assertThat(month.baseDate()).isEqualTo(LocalDate.of(2026, 8, 25));`
- L102 `latestPartial` — 2. 최근 기록이 PARTIAL → latestRecord는 PARTIAL, 비교 기준(asOfDate)은 최근 COMPLETE
  - L109: `assertThat(result.latestRecord().date()).isEqualTo(AS_OF.plusDays(1));`
  - L110: `assertThat(result.latestRecord().status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L111: `assertThat(result.asOfDate()).isEqualTo(AS_OF);`
  - L112: `assertThat(result.day().changeAmount()).isEqualByComparingTo("100000");`
- L117 `twentyDays_monthYearUnavailable` — 3. 기록 20일 → 전월 · 전년 available=false, 누적 변화(첫 COMPLETE ~ 최근)는 있음
  - L127: `assertThat(result.month()).isEqualTo(Comparison.UNAVAILABLE);`
  - L128: `assertThat(result.year()).isEqualTo(Comparison.UNAVAILABLE);`
  - L129: `assertThat(result.sinceFirstRecord().available()).isTrue();`
  - L130: `assertThat(result.sinceFirstRecord().baseDate()).isEqualTo(first);`
- L138 `noRecords` — 4. 기록 0건 → 예외 없이 전부 available=false (정상 상태)
  - L141: `assertThat(result.latestRecord()).isNull();`
  - L142: `assertThat(result.asOfDate()).isNull();`
  - L143: `assertThat(result.totalAsset()).isNull();`
  - L144: `assertThat(List.of(result.day(), result.month(), result.year(), result.sinceFirstRecord()))`
- L150 `onlyPartial` — 4-1. PARTIAL만 있음(COMPLETE 0건) → latestRecord만 있고 비교는 전부 available=false
  - L155: `assertThat(result.latestRecord().status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L156: `assertThat(result.asOfDate()).isNull();`
  - L157: `assertThat(List.of(result.day(), result.month(), result.year(), result.sinceFirstRecord()))`
- L163 `otherUserNotMixed` — 5. 다른 사용자의 같은 날짜 · 더 최근 스냅샷이 섞이지 않는다 (소유자 범위)
  - L174: `assertThat(result.latestRecord().date()).isEqualTo(AS_OF);`
  - L175: `assertThat(result.totalAsset()).isEqualByComparingTo("3100000");`
  - L176: `assertThat(result.month()).isEqualTo(Comparison.UNAVAILABLE);             // 내 기록은 9/30부터`
  - L177: `assertThat(result.year()).isEqualTo(Comparison.UNAVAILABLE);`
- L184 `dayIsStoredValues` — 6. 전일 대비 = 최근 COMPLETE 행에 저장된 base · day_change · market · other 그대로
  - L190: `assertThat(day.baseDate()).isEqualTo(LocalDate.of(2026, 9, 30));`
  - L191: `assertThat(day.baseTotal()).isEqualByComparingTo("3000000");`
  - L192: `assertThat(day.changeAmount()).isEqualByComparingTo("99999.99");   // 두 행 차이(100,000)가 아니라 저장값`
  - L193: `assertThat(day.changeRate()).isEqualByComparingTo("1.0000");`
- L201 `marketNullInRange` — 7. 기간 안에 market NULL 행(B2 이전 전환기) 하나 → 월 market · other NULL, 증감액은 정상
  - L208: `assertThat(month.available()).isTrue();`
  - L209: `assertThat(month.changeAmount()).isEqualByComparingTo("100000");`
  - L210: `assertThat(month.marketChangeAmount()).isNull();`
  - L211: `assertThat(month.otherChangeAmount()).isNull();`
- L216 `marketSumExcludesBaseRow` — 8. 기간 market 합은 (기준, 최근] — 기준일 행의 market은 포함하지 않는다
  - L224: `assertThat(month.baseDate()).isEqualTo(LocalDate.of(2026, 9, 1));`
  - L225: `assertThat(month.marketChangeAmount()).isEqualByComparingTo("30");          // 10 + 20 (999 제외)`
  - L226: `assertThat(month.otherChangeAmount()).isEqualByComparingTo("99970");        // 100,000 − 30`
- L231 `yearComparison_queryCount` — 전년 비교 + 요청당 쿼리 수 7회 이하
  - L246: `assertThat(result.year().baseDate()).isEqualTo(LocalDate.of(2025, 9, 30));`
  - L247: `assertThat(result.year().changeAmount()).isEqualByComparingTo("1100000");`
  - L248: `assertThat(result.year().marketChangeAmount()).isEqualByComparingTo("640000");`
  - L249: `assertThat(result.month().baseDate()).isEqualTo(LocalDate.of(2026, 9, 1));`

### AssetTrendQueryServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/AssetTrendQueryServiceIntegrationTest.java`
- 분류: 통합 테스트
- L99 `oneMonth_startIsLastCompleteOnOrBeforeTarget` — 1. 1M 시작점 = 목표 날짜(9/1) 이하 마지막 COMPLETE — 9/1 당일이 PARTIAL이면 그 앞 8/25
  - L104: `assertThat(result.period()).isEqualTo(TrendPeriod.ONE_MONTH);`
  - L105: `assertThat(result.asOfDate()).isEqualTo(AS_OF);`
  - L106: `assertThat(result.fullPeriod()).isTrue();`
  - L107: `assertThat(dates(result)).containsExactly(LocalDate.of(2026, 8, 25), LocalDate.of(2026, 9, 20), AS_OF);`
- L115 `partialAndFailedExcluded` — 2. PARTIAL · FAILED는 점에 없다 (ALL)
  - L120: `assertThat(dates(result)).containsExactly(LocalDate.of(2025, 9, 30), LocalDate.of(2026, 8, 25),`
- L126 `oneYear_shortHistory` — 3. 1Y 기간 미달 → 첫 COMPLETE부터, fullPeriod=false
  - L132: `assertThat(result.fullPeriod()).isFalse();`
  - L133: `assertThat(dates(result)).containsExactly(LocalDate.of(2026, 9, 10), AS_OF);`
  - L134: `assertThat(result.summary().baseDate()).isEqualTo(LocalDate.of(2026, 9, 10));`
- L139 `all_fromFirstComplete` — 4. ALL → 첫 COMPLETE부터, fullPeriod=true
  - L145: `assertThat(result.fullPeriod()).isTrue();`
  - L146: `assertThat(dates(result)).containsExactly(LocalDate.of(2026, 9, 10), AS_OF);`
- L151 `matchesChangesFullPeriods` — 5. B4 일치 — 1M full = month, 1Y full = year, ALL = sinceFirstRecord (AssetChangeQueryService와 직접 비교)
  - L158: `assertThat(changes.year().marketChangeAmount()).isEqualByComparingTo("750000"); // 700,000 + 20,000 + 30,000`
- L163 `matchesChangesShortPeriods` — 5-1. B4 일치 — 기간 미달(fullPeriod=false)인 1M · 1Y = sinceFirstRecord
  - L168: `assertThat(changes.month().available()).isFalse();`
- L175 `marketNullInRange` — 6. 기간 안 market NULL 행 → summary market · other NULL, 점 값은 저장값 그대로(NULL 유지, 0 아님)
  - L182: `assertThat(result.summary().changeAmount()).isEqualByComparingTo("100000");`
  - L183: `assertThat(result.summary().marketChangeAmount()).isNull();`
  - L184: `assertThat(result.summary().otherChangeAmount()).isNull();`
  - L186: `assertThat(transition.date()).isEqualTo(LocalDate.of(2026, 9, 15));`
- L194 `startPointMarketExcluded` — 7. 시작점에 저장된 market은 summary 합에 포함되지 않는다 — (시작, 끝] 기준
  - L202: `assertThat(result.points().get(0).marketChangeAmount()).isEqualByComparingTo("999"); // 점 값은 저장값 그대로`
  - L203: `assertThat(result.summary().marketChangeAmount()).isEqualByComparingTo("30");       // 10 + 20`
  - L204: `assertThat(result.summary().otherChangeAmount()).isEqualByComparingTo("99970");`
- L209 `zeroAndOneRecord` — 8. 기록 0건 → 점 없음 · available=false / 1건 → 점 1개 · available=false
  - L211: `assertThat(empty.asOfDate()).isNull();`
  - L212: `assertThat(empty.points()).isEmpty();`
  - L213: `assertThat(empty.summary()).isEqualTo(Comparison.UNAVAILABLE);`
  - L218: `assertThat(dates(one)).as(period.code()).containsExactly(AS_OF);`
- L225 `onlyPartial` — 8-1. PARTIAL만 있음(COMPLETE 0건) → 점 없음 · available=false
  - L230: `assertThat(result.points()).isEmpty();`
  - L231: `assertThat(result.summary()).isEqualTo(Comparison.UNAVAILABLE);`
- L236 `otherUserNotMixed` — 9. 같은 날짜 · 더 이른 날짜의 다른 사용자 행이 섞이지 않는다
  - L246: `assertThat(dates(result)).containsExactly(LocalDate.of(2026, 9, 10), AS_OF);`
  - L247: `assertThat(result.points()).extracting(Point::totalAsset)`
  - L249: `assertThat(result.summary().marketChangeAmount()).isEqualByComparingTo("40000");`
- L254 `queryCount` — 10. 요청당 쿼리 수 — 1M · 1Y · ALL, 기간 미달 모두 3회 이하
  - L260: `assertThat(statementsFor(() -> trendService.getTrend(userId, TrendPeriod.ONE_MONTH))).isLessThanOrEqualTo(3);`
  - L261: `assertThat(statementsFor(() -> trendService.getTrend(userId, TrendPeriod.ONE_YEAR))).isLessThanOrEqualTo(3);`
  - L262: `assertThat(statementsFor(() -> trendService.getTrend(userId, TrendPeriod.ALL))).isLessThanOrEqualTo(3);`
  - L263: `assertThat(statementsFor(() -> trendService.getTrend(shortUser, TrendPeriod.ONE_YEAR))).isLessThanOrEqualTo(3);`

### DailyAssetBatchIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/DailyAssetBatchIntegrationTest.java`
- 분류: 통합 테스트
- L218 `holiday_nothing` — 휴장일(기준 종목 최신 거래일 < 오늘) → CODEF · 시세 호출 0회, 스냅샷 0건
  - L224: `assertThat(summary.tradingDay()).isEqualTo(com.project.assetory.market.domain.TradingDayStatus.HOLIDAY);`
  - L225: `verify(codefApiClient, never()).requestProduct(anyString(), any());`
  - L226: `assertThat(snapshot(user.userId())).isNull();`
- L231 `unknown_aborts` — 거래일 판정 불가(UNKNOWN) → 전체 중단: CODEF · 종목 시세 호출 0회, 스냅샷 0건, batch.run{aborted} 기록
  - L238: `verify(codefApiClient, never()).requestProduct(anyString(), any());`
  - L239: `verify(kis, never()).getStockInfo(anyString());`
  - L240: `assertThat(snapshot(user.userId())).isNull();`
  - L241: `assertThat(stockPriceRepository.count()).isZero();`
- L248 `ops_unknownAbortAlerts` — 운영 알림(작업 14 Phase 5): 거래일 판정 불가 중단 → BATCH_FAILED 판정(컨텍스트는 웹훅 미설정이라 꺼짐 로그만)
  - L254: `assertThat(output.getOut()).contains("[OpsAlert] 꺼짐(웹훅 미설정) — 보내지 않음 type=BATCH_FAILED");`
- L260 `ops_codefAllFailedAlerts` — 운영 알림(작업 14 Phase 5): CODEF 수집 대상 계좌가 전부 실패 → EXTERNAL_API_DOWN(CODEF) 판정, 배치 결과는 그대로
  - L266: `assertThat(summary.accountResults()).containsEntry(com.project.assetory.snapshot.domain.SnapshotInput.AccountStatus.FAILED, 1);`
  - L267: `assertThat(output.getOut()).contains("type=EXTERNAL_API_DOWN key=EXTERNAL_API_DOWN:CODEF");`
- L273 `ops_normalRunNoAlert` — 운영 알림(작업 14 Phase 5): 평소 실행(CODEF 성공)에는 외부 API 장애 판정이 없다
  - L279: `assertThat(output.getOut()).doesNotContain("type=EXTERNAL_API_DOWN").doesNotContain("type=BATCH_FAILED");`
- L286 `lateClose_regularRun_deferred` — 지연일 16:00 실행 → 건너뜀: 거래일 판정 · CODEF · 시세 호출 0회, 스냅샷 0건, batch.run{deferred} 기록
  - L294: `verify(kis, never()).getDailyPrices(anyString());`
  - L295: `verify(codefApiClient, never()).requestProduct(anyString(), any());`
  - L296: `assertThat(snapshotRepository.findByUserIdAndSnapshotDate(user.userId(), LATE)).isEmpty();`
  - L297: `assertThat(stockPriceRepository.count()).isZero();`
- L303 `regularDay_beforeGuard_aborted` — 일반일 장 마감 가드 전 실행(cron 오설정 등) → 미룰 실행이 없으므로 중단: 호출 0회, 스냅샷 0건, batch.run{aborted} (C-03)
  - L312: `verify(kis, never()).getDailyPrices(anyString());`
  - L313: `verify(codefApiClient, never()).requestProduct(anyString(), any());`
  - L314: `assertThat(snapshot(user.userId())).isNull();`
  - L315: `assertThat(runCount("aborted") - abortedBefore).isEqualTo(1.0);`
- L322 `lateClose_priceGuard` — 지연일 16:00 시세 수집 → 장 마감 가드로 저장 0건 (장중 가격을 종가로 저장하지 않음)
  - L325: `assertThat(stockPriceCollectService.collect(LATE).closeGuardBlocked()).isTrue();`
  - L326: `verify(kis, never()).getDailyPrices(anyString());`
- L331 `lateCloseTrigger_normalDay_noop` — 일반일 지연 실행 트리거 → 아무것도 하지 않음
  - L336: `assertThat(batchService.runLateClose()).isEmpty();`
  - L338: `verify(kis, never()).getDailyPrices(anyString());`
  - L339: `verify(codefApiClient, never()).requestProduct(anyString(), any());`
  - L340: `assertThat(snapshot(user.userId())).isNull();`
- L345 `lateCloseTrigger_lateDay_records` — 지연일 16:50 지연 실행 → 그날 종가로 COMPLETE 기록
  - L354: `assertThat(batchService.runLateClose()).isPresent();`
  - L357: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L358: `assertThat(snap.getSecuritiesAmount()).isEqualByComparingTo("720000"); // 마감 후 종가 72,000 × 10`
  - L359: `assertThat(stockPriceRepository.findByTickerAndTradeDate("005930", LATE).orElseThrow().getClosePrice())`
- L367 `allSuccess_complete` — 정상일 전체 성공 → COMPLETE, stock_prices · detail(예수금 · 종목 · 수기) 생성
  - L375: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L376: `assertThat(snap.getSecuritiesAmount()).isEqualByComparingTo("712000"); // 한투 종가 71,200 × 10 (CODEF 평가액 아님)`
  - L377: `assertThat(snap.getCashAmount()).isEqualByComparingTo("150000");`
  - L378: `assertThat(snap.getCollectedAt()).isEqualTo(T);`
- L388 `accountFailed_noCarryOver` — 이월 방지: 오늘 CODEF가 실패하면 DB에 남은 예전 예수금 · 종목 값을 스냅샷에 쓰지 않는다
  - L400: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L401: `assertThat(snap.getSecuritiesAmount()).isNull(); // 증권 단위 전부 실패 → NULL (확정 7)`
  - L402: `assertThat(snap.getCashAmount()).isEqualByComparingTo("50000"); // 999,999 예수금이 들어가지 않음`
  - L403: `assertThat(hasDetail(user.userId(), user.securitiesAssetId(), null)).isFalse();`
- L409 `emptyResult_missing` — EMPTY_RESULT → 그 계좌 누락 (DB의 예전 값 미사용)
  - L418: `assertThat(snapshot(user.userId()).getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L419: `assertThat(snapshot(user.userId()).getCashAmount()).isEqualByComparingTo("50000");`
  - L420: `assertThat(summary.accountResults())`
- L426 `lockConflict_retrySucceeds` — 동기화 락 충돌 → 대기 후 1회 재시도해 성공하면 COMPLETE
  - L434: `assertThat(snapshot(user.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
- L439 `lockConflict_twice_lockFailed` — 재시도도 락 충돌 → LOCK_FAILED(누락), 수기 자산만 있으면 PARTIAL
  - L447: `assertThat(snapshot(user.userId()).getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L448: `assertThat(summary.accountResults())`
- L454 `activeLinkWithoutAssetRow_failed` — ACTIVE 연동인데 증권 자산 행이 없음 → 그 계좌 FAILED(누락), 수기 자산이 있으면 PARTIAL (C-06)
  - L464: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L465: `assertThat(snap.getSecuritiesAmount()).isNull();`
  - L466: `assertThat(snap.getCashAmount()).isEqualByComparingTo("50000");`
  - L467: `assertThat(summary.accountResults())`
- L473 `authFailed_excluded` — AUTH_FAILED 연동 → CODEF 호출 없이 EXCLUDED_AUTH, 수기 자산이 있으면 PARTIAL
  - L479: `verify(codefApiClient, never()).requestProduct(anyString(),`
  - L481: `assertThat(snapshot(user.userId()).getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
- L486 `notTargets` — T 이후 생성된 연동 · DISCONNECTED 연동은 대상이 아니다 — 다른 자산이 없으면 행 없음
  - L495: `verify(codefApiClient, never()).requestProduct(anyString(), any());`
  - L496: `assertThat(snapshot(late.userId())).isNull();`
  - L497: `assertThat(snapshot(gone.userId())).isNull();`
- L502 `halted_previousClose` — 거래정지 종목 → stock_prices의 직전 종가로 평가, COMPLETE
  - L516: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L517: `assertThat(snap.getSecuritiesAmount()).isEqualByComparingTo("60000"); // 12,000 × 5`
  - L518: `assertThat(stockPriceRepository.findByTickerAndTradeDate("111111", DAY)).isEmpty(); // 거래정지일 행은 만들지 않음`
  - L519: `verify(kis, times(1)).getDailyPrices("111111"); // 직전 종가 이력이 있으면 소급하지 않는다 (시세 수집 1회만)`
- L538 `halted_noHistory_backfillSucceeds_complete` — 거래정지 + 직전 종가 이력 없음 + 소급 성공 → COMPLETE, 단가 = 소급한 거래정지 전 마지막 종가
  - L546: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L547: `assertThat(snap.getSecuritiesAmount()).isEqualByComparingTo("60000"); // 12,000 × 5`
  - L550: `assertThat(halted.getPrice()).isEqualByComparingTo("12000");`
  - L551: `assertThat(stockPriceRepository.findByTickerAndTradeDate("111111", HALT_LAST)).isPresent();`
- L558 `halted_noHistory_backfillFails_partial` — 거래정지 + 직전 종가 이력 없음 + 소급 실패 → 그 종목 실패(PARTIAL), 0으로 채우지 않음
  - L570: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L571: `assertThat(snap.getSecuritiesAmount()).isNull();                    // 종목 대상이 전부 실패 → NULL (0 아님)`
  - L572: `assertThat(snap.getCashAmount()).isEqualByComparingTo("100000");   // 예수금은 성공`
  - L573: `assertThat(hasDetail(user.userId(), user.securitiesAssetId(), "111111")).isFalse();`
- L579 `halted_noHistory_twoUsers_backfillOnce` — 두 사용자가 같은 장기 거래정지 종목 보유 → 같은 실행에서 소급 1회, 둘 다 COMPLETE
  - L588: `assertThat(snapshot(first.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L589: `assertThat(snapshot(second.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L590: `assertThat(snapshot(second.userId()).getSecuritiesAmount()).isEqualByComparingTo("24000"); // 12,000 × 2`
  - L591: `verify(kis, times(2)).getDailyPrices("111111"); // 시세 수집 1회(종목 합집합) + 소급 1회`
- L598 `rerun` — 재실행: COMPLETE 다음 실행이 실패해도 COMPLETE 유지 / PARTIAL 다음 COMPLETE는 갱신
  - L605: `assertThat(snapshot(kept.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L606: `assertThat(snapshot(upgraded.userId()).getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L612: `assertThat(snapshot(kept.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L613: `assertThat(snapshot(kept.userId()).getTotalAsset()).isEqualByComparingTo("100000");`
- L620 `userFailureIsolated` — 사용자 A 처리 중 예외 → A는 행 없음(FAILED로 바꾸지 않음), B는 정상 저장
  - L629: `assertThat(snapshot(a.userId())).isNull();`
  - L630: `assertThat(snapshot(b.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L631: `assertThat(summary.userErrors()).isEqualTo(1);`
- L636 `manualOnly_complete` — 수기 자산만 있는 사용자 → COMPLETE, 증권 대상이 없으니 securities_amount 0 (확정 7)
  - L643: `assertThat(snap.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L644: `assertThat(snap.getSecuritiesAmount()).isEqualByComparingTo("0");`
  - L645: `assertThat(snap.getTotalAsset()).isEqualByComparingTo("50000");`
- L650 `manualRefresh_noSnapshot` — 수동 새로고침은 스냅샷을 만들지 않는다 (정기 배치에서만)
  - L656: `assertThat(snapshotRepository.findAll()).isEmpty();`
  - L657: `verify(snapshotSaveService, never()).save(any(), any());`
- L693 `detection_completeOnly` — 감지: COMPLETE 사용자만 — PARTIAL 사용자는 같은 종목이 움직여도 감지하지 않는다, 요약 감지 건수 · 기존 필드
  - L703: `assertThat(snapshot(complete.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L704: `assertThat(snapshot(partial.userId()).getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L705: `assertThat(userEvents(complete.userId())).isEqualTo(1);`
  - L706: `assertThat(detectionEvents(complete.userId())).isEqualTo(1);`
- L723 `detection_rerunIdempotent` — 감지: 같은 날 재실행 → 감지 행 그대로, 요약 감지 0
  - L728: `assertThat(batchService.run().stockEvents()).isEqualTo(1);`
  - L731: `assertThat(second.stockEvents()).isZero();`
  - L732: `assertThat(userEvents(user.userId())).isEqualTo(1);`
  - L733: `assertThat(detectionEvents(user.userId())).isEqualTo(1);`
- L738 `analysis_runsAfterDetection` — BAT-1: 감지 뒤 같은 실행에서 그날 분석 단계가 돈다 — 요약에 결과, 키 없음(수집기 모두 실패)이라 PENDING 유지(재시도 실행이 맡음)
  - L745: `assertThat(summary.stockEvents()).isEqualTo(1);`
  - L746: `assertThat(summary.analysis()).isNotNull();`
  - L747: `assertThat(summary.analysis().targets()).isGreaterThanOrEqualTo(1);`
  - L748: `assertThat(summary.analysis().failed()).isZero();`
- L755 `notification_runsAfterAnalysis_notReadyYet` — 알림(작업 14): BAT-1 뒤 같은 실행에서 알림 단계가 돈다 — 분석 PENDING · 감지 직후(상한 전)라 만들지 않고 NONE 유지(재시도 ⑤가 이어받음)
  - L762: `assertThat(summary.notifications()).isNotNull();`
  - L763: `assertThat(summary.notifications().notReady()).isGreaterThanOrEqualTo(1);`
  - L764: `assertThat(summary.notifications().errors()).isZero();`
  - L765: `assertThat(jdbcTemplate.queryForObject("select notify_status from user_market_events where user_id = ?", String.class,`
- L773 `detection_normalDay_none` — 감지: 변동이 임계치 미만인 평소 날(기본 시세 +1.71%)은 감지 0 — 기존 배치 결과 그대로
  - L779: `assertThat(summary.stockEvents()).isZero();`
  - L780: `assertThat(userEvents(user.userId())).isZero();`
  - L781: `assertThat(snapshot(user.userId()).isHasEvent()).isFalse();`
- L786 `detection_holiday_notRun` — 감지: 휴장일에는 감지 단계가 실행되지 않는다
  - L792: `assertThat(summary.stockEvents()).isZero();`
  - L793: `assertThat(summary.detectionErrors()).isZero();`
  - L794: `verify(stockChangeDetectionService, never()).detect(any(), any(), any());`
  - L795: `assertThat(userEvents(user.userId())).isZero();`
- L800 `detection_failureIsolated` — 감지: 사용자 A 감지 예외 → A 스냅샷은 COMPLETE 그대로 · A 감지 행 없음, B는 정상 감지, 감지 오류 1 (스냅샷 오류 0)
  - L810: `assertThat(snapshot(a.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L811: `assertThat(snapshot(a.userId()).isHasEvent()).isFalse();`
  - L812: `assertThat(userEvents(a.userId())).isZero();`
  - L813: `assertThat(snapshot(b.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
- L825 `index_savedOnTradingDay` — 지수: 정상일 → 시세 다음 단계에서 KOSPI 저장(가장 오래된 날짜 제외 · 변동률 직접 계산), 스냅샷 COMPLETE
  - L834: `verify(kis).getIndexDaily("0001", DAY.minusDays(45), DAY);`
  - L837: `assertThat((BigDecimal) row.get("value")).isEqualByComparingTo("2601.00");`
  - L838: `assertThat((BigDecimal) row.get("change_rate")).isEqualByComparingTo("2.0000"); // 51 ÷ 2550`
  - L839: `assertThat(row).containsEntry("source", "KIS");`
- L847 `index_stepFailure_snapshotUnaffected` — 지수: 단계 전체가 예외를 내도 그날 스냅샷은 COMPLETE로 커밋된다 (자산 기록 판정과 무관, 5-C)
  - L854: `assertThat(snapshot(user.userId()).getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L855: `assertThat(snapshot(user.userId()).getSecuritiesAmount()).isEqualByComparingTo("712000");`
  - L856: `assertThat(summary.snapshots()).containsEntry(SnapshotStatus.COMPLETE, 1);`
  - L857: `assertThat(summary.userErrors()).isZero();`
- L863 `index_holiday_noCall` — 지수: 휴장일 → 배치가 앞에서 끝나 지수 호출 없음
  - L869: `verify(kis, never()).getIndexDaily(anyString(), any(), any());`
  - L870: `verify(macroIndicatorCollectService, never()).collect(any());`

### PortfolioQueryServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/PortfolioQueryServiceIntegrationTest.java`
- 분류: 통합 테스트
- L157 `evalFromDetail` — 1. 평가금액 · 단가 = 그날 detail 저장값(한투 종가 × 수량) — holdings의 CODEF 평가액(999)은 쓰지 않는다
  - L162: `assertThat(big.evalAmount()).isEqualByComparingTo("700000");`
  - L163: `assertThat(big.price()).isEqualByComparingTo("70000");`
  - L164: `assertThat(big.quantity()).isEqualByComparingTo("10");`
  - L165: `assertThat(big.principal()).isEqualByComparingTo("650000");       // 10 × 평균 매입가 65,000`
- L176 `totalsMatchChanges` — 2. 총자산 · 자산군 금액 = 같은 데이터의 /changes 결과 — 비중 분모는 그날 총자산, 합계 보정 없음
  - L181: `assertThat(result.asOfDate()).isEqualTo(DAY2);`
  - L182: `assertThat(result.totalAsset()).isEqualByComparingTo(changeService.getChanges(member.userId()).totalAsset());`
  - L183: `assertThat(result.totalAsset()).isEqualByComparingTo("1713000");`
  - L184: `assertThat(result.assetClasses()).extracting(AssetClassItem::assetClass)`
- L196 `soldOutAndNoAvgPrice_null` — 3. 기록 뒤 전량 매도된 종목(현재 holdings에 없음) · 평균 매입가 없는 종목 → 원금 · 손익 · 손익률 NULL, 평가금액은 표시
  - L203: `assertThat(sold.evalAmount()).isEqualByComparingTo("10000");`
  - L204: `assertThat(sold.principal()).isNull();`
  - L205: `assertThat(sold.profitLoss()).isNull();`
  - L206: `assertThat(sold.profitLossRate()).isNull();`
- L216 `sameTickerTwoAccounts` — 4. 같은 ticker를 두 계좌에 보유 → 행 2개, 각자 자기 계좌 평균 매입가로 원금 계산
  - L221: `assertThat(result.holdings()).filteredOn(h -> h.ticker().equals(BIG)).hasSize(2);`
  - L222: `assertThat(row(result, member.accountA(), BIG).principal()).isEqualByComparingTo("650000"); // 10 × 65,000`
  - L223: `assertThat(row(result, member.accountB(), BIG).principal()).isEqualByComparingTo("360000"); // 5 × 72,000`
  - L224: `assertThat(row(result, member.accountB(), BIG).profitLoss()).isEqualByComparingTo("-10000");`
- L229 `latestPartial` — 5. 최근 기록이 PARTIAL → 기준은 최근 COMPLETE, latestRecord = PARTIAL
  - L237: `assertThat(result.latestRecord().date()).isEqualTo(DAY2.plusDays(1));`
  - L238: `assertThat(result.latestRecord().status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L239: `assertThat(result.asOfDate()).isEqualTo(DAY2);`
  - L240: `assertThat(result.totalAsset()).isEqualByComparingTo("1713000");`
- L245 `noRecords` — 6. 기록 0건 → 빈 결과 (asOfDate · totalAsset · latestRecord null)
  - L248: `assertThat(result.asOfDate()).isNull();`
  - L249: `assertThat(result.totalAsset()).isNull();`
  - L250: `assertThat(result.latestRecord()).isNull();`
  - L251: `assertThat(result.assetClasses()).isEmpty();`
- L257 `otherUserNotMixed` — 7. 다른 사용자의 같은 ticker · 같은 날짜 기록 · holdings가 섞이지 않는다
  - L267: `assertThat(result.holdings()).extracting(HoldingItem::assetId)`
  - L269: `assertThat(result.totalAsset()).isEqualByComparingTo("1713000");`
  - L270: `assertThat(row(result, member.accountA(), BIG).principal()).isEqualByComparingTo("650000");`
- L275 `assetLevelRowsNotInHoldings` — 8. 예수금 · 수기 자산(ticker NULL 행)은 holdings[]에 없고 자산군 금액에는 포함된다
  - L280: `assertThat(result.holdings()).allSatisfy(h -> assertThat(h.ticker()).isNotNull());`
  - L281: `assertThat(result.holdings()).extracting(HoldingItem::assetId).doesNotContain(member.cashId());`
  - L282: `assertThat(assetClass(result, AssetClass.CASH).amount()).isEqualByComparingTo("650000"); // 예수금 150,000 + 현금 500,000`
- L287 `ordering` — 9. 정렬 — 평가금액 내림차순, 같으면 ticker 오름차순
  - L292: `assertThat(holdings).extracting(HoldingItem::ticker).containsExactly(BIG, BIG, SOLD, SMALL);`
  - L293: `assertThat(holdings).extracting(HoldingItem::evalAmount)`
- L300 `queryCount` — 10. 요청당 쿼리 수 ≤ 5 (자산 · holdings N+1 없음)
  - L311: `assertThat(statistics.getPrepareStatementCount()).isLessThanOrEqualTo(5);`

### SnapshotDetailQueryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotDetailQueryIntegrationTest.java`
- 분류: 통합 테스트
- L139 `completeDay` — 1. COMPLETE 날 — 자산군 금액 · 기준일 대비 증감, 자산별 묶음, 종목 수량 · 단가 · 금액 · 전일 대비, 예수금 · 수기 잔액
  - L144: `assertThat(result.date()).isEqualTo(DAY2);`
  - L145: `assertThat(result.status()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L146: `assertThat(result.missing()).isFalse();`
  - L147: `assertThat(result.baseDate()).isEqualTo(DAY1);`
- L186 `stockNames` — 2. 종목명 — 그날 시세가 있으면 그 이름, 없으면 이전 날짜 최신 이름, 전혀 없으면 ticker
  - L191: `assertThat(holding(securities, TRADED).stockName()).isEqualTo("테스트종목A");`
  - L192: `assertThat(holding(securities, HALTED).stockName()).isEqualTo("정지종목B");`
  - L193: `assertThat(holding(securities, UNKNOWN).stockName()).isEqualTo(UNKNOWN);`
- L198 `partialDay` — 3. PARTIAL 날 → assets [], totalAsset · referenceDate = 직전 COMPLETE, 증감 · baseDate · assetClasses null
  - L204: `assertThat(result.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L205: `assertThat(result.missing()).isTrue();`
  - L206: `assertThat(result.totalAsset()).isEqualByComparingTo("2654000");          // 부분 금액(2,520,000) 아님`
  - L207: `assertThat(result.referenceDate()).isEqualTo(DAY2);`
- L219 `inactiveManualAssetShown` — 4. 비활성(soft delete) 수기 자산도 그날 기록이 있으면 보여준다
  - L225: `assertThat(asset(result, depositId).name()).isEqualTo("정기예금");`
  - L226: `assertThat(asset(result, depositId).amount()).isEqualByComparingTo("2000000");`
- L231 `firstComplete` — 5. 첫 COMPLETE(기준일 없음) → baseDate · 자산군 증감 · 전일 대비 null, 금액은 있음
  - L236: `assertThat(result.baseDate()).isNull();`
  - L237: `assertThat(result.dayChangeAmount()).isNull();`
  - L238: `assertThat(result.assetClasses().securities().amount()).isEqualByComparingTo("20000");`
  - L239: `assertThat(result.assetClasses().securities().changeAmount()).isNull();`
- L246 `notFound` — 6. 없는 날짜 · 다른 사용자의 날짜 → SnapshotNotFoundException (존재 여부 비노출)
  - L250: `assertThatThrownBy(() -> recordService.getDetail(userId, DAY1.minusDays(1))).isInstanceOf(SnapshotNotFoundException.class);`
  - L251: `assertThatThrownBy(() -> recordService.getDetail(other, DAY2)).isInstanceOf(SnapshotNotFoundException.class);`
- L256 `maskedAccountNumberOnly` — 7. 계좌번호는 저장된 마스킹 값만 — 결과 어디에도 원문이 없다
  - L262: `assertThat(asset(result, securitiesId).accountNumberMasked()).isEqualTo(masked).isNotEqualTo(ACCOUNT_NUMBER);`
  - L263: `assertThat(result.toString()).doesNotContain(ACCOUNT_NUMBER);`
- L268 `queryCount` — 8. 요청당 쿼리 수 — COMPLETE 4회 이하, PARTIAL 2회 이하 (자산 · 기관 N+1 없음)
  - L272: `assertThat(statementsFor(() -> recordService.getDetail(userId, DAY2))).isLessThanOrEqualTo(4);`
  - L273: `assertThat(statementsFor(() -> recordService.getDetail(userId, DAY3))).isLessThanOrEqualTo(2);`
- L300 `events_ofThatDayOnly_sorted` — 9. 이벤트: 그날 이벤트만, |변동률| 큰 순 — 종목 · 종목명 · 변동률 · 방향 · 금액 · 비중 · 소급 여부
  - L311: `assertThat(result.hasEvent()).isTrue();`
  - L312: `assertThat(result.events()).extracting(SnapshotDetailResult.EventItem::ticker).containsExactly(big, small);`
  - L314: `assertThat(first.stockName()).isEqualTo(big + " 종목");`
  - L315: `assertThat(first.changeRate()).isEqualByComparingTo("-8.5");`
- L324 `events_otherUserExcluded` — 10. 이벤트: 다른 사용자의 이벤트는 같은 종목 · 날짜여도 포함되지 않는다
  - L331: `assertThat(recordService.getDetail(userId, DAY2).events()).hasSize(1)`
- L337 `events_backfilledWithNullAmounts` — 11. 이벤트: 금액이 NULL인 소급 이벤트도 내려오고 backfilled=true
  - L342: `assertThat(e.backfilled()).isTrue();`
  - L343: `assertThat(e.changeAmount()).isNull();`
  - L344: `assertThat(e.positionRatio()).isNull();`
- L349 `events_noneOnQuietDay` — 12. 이벤트: 이벤트가 없는 날은 events = []
  - L354: `assertThat(result.hasEvent()).isFalse();`
  - L355: `assertThat(result.events()).isEmpty();`
- L360 `events_emptyOnPartialDay` — 13. 이벤트: 누락일(PARTIAL)은 그날 이벤트가 있어도 events = [] (자산 상세와 같이 내리지 않음)
  - L367: `assertThat(result.missing()).isTrue();`
  - L368: `assertThat(result.events()).isEmpty();`
- L373 `events_queryCount` — 14. 쿼리 수 — 이벤트가 있는 COMPLETE 날 5회 이하(기존 4 + 1), 이벤트 없는 날 4회 · PARTIAL 2회 그대로
  - L379: `assertThat(statementsFor(() -> recordService.getDetail(userId, DAY2))).isLessThanOrEqualTo(5);`
  - L380: `assertThat(statementsFor(() -> recordService.getDetail(userId, DAY1))).isLessThanOrEqualTo(4);`
  - L381: `assertThat(statementsFor(() -> recordService.getDetail(userId, DAY3))).isLessThanOrEqualTo(2);`

### SnapshotMonthQueryIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotMonthQueryIntegrationTest.java`
- 분류: 통합 테스트
- L95 `mixedMonth` — 1. COMPLETE · PARTIAL · FAILED 섞인 달 → 내림차순, 누락 행은 missing · 직전 COMPLETE 총자산 · 기준 날짜 · 증감 null, 부분 금액 없음
  - L104: `assertThat(result.month()).isEqualTo(SEP);`
  - L105: `assertThat(result.records()).extracting(Record::date).containsExactly(sep(4), sep(3), sep(2), sep(1));`
  - L108: `assertThat(partial.status()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L109: `assertThat(partial.missing()).isTrue();`
- L140 `firstDayPartial_usesPreviousMonth` — 2. 달 첫날이 PARTIAL → 직전 COMPLETE를 전달에서 가져옴
  - L147: `assertThat(first.totalAsset()).isEqualByComparingTo("2900000");`
  - L148: `assertThat(first.referenceDate()).isEqualTo(LocalDate.of(2026, 8, 31));`
- L153 `missingBeforeAnyComplete` — 3. 첫 기록 이전에 누락만 → totalAsset · referenceDate null (0 아님)
  - L159: `assertThat(result.records()).hasSize(2).allSatisfy(r -> {`
  - L160: `assertThat(r.missing()).isTrue();`
  - L161: `assertThat(r.totalAsset()).isNull();`
  - L162: `assertThat(r.referenceDate()).isNull();`
- L169 `summary_firstToLastComplete` — 4. summary = 그 달 첫 · 마지막 COMPLETE, market은 (첫, 마지막] 일별 합 — 첫 COMPLETE 행의 market 제외
  - L179: `assertThat(summary.available()).isTrue();`
  - L180: `assertThat(summary.baseDate()).isEqualTo(sep(1));`
  - L181: `assertThat(summary.baseTotal()).isEqualByComparingTo("3000000");`
  - L182: `assertThat(summary.changeAmount()).isEqualByComparingTo("100000");`
- L189 `summary_marketNull` — 4-1. summary 기간 안 market NULL 행 → market · other NULL, 증감액은 정상
  - L196: `assertThat(summary.changeAmount()).isEqualByComparingTo("100000");`
  - L197: `assertThat(summary.marketChangeAmount()).isNull();`
  - L198: `assertThat(summary.otherChangeAmount()).isNull();`
- L203 `oneCompleteInMonth` — 5. COMPLETE가 1개인 달 → summary.available=false
  - L207: `assertThat(recordService.getMonth(userId, SEP).summary()).isEqualTo(Comparison.UNAVAILABLE);`
- L212 `risingFallingDays` — 6. 상승 · 하락일 — COMPLETE 행의 전일 대비 부호(NULL · 0 · 누락 행 제외)
  - L222: `assertThat(result.risingDays()).isEqualTo(2);`
  - L223: `assertThat(result.fallingDays()).isEqualTo(1);`
- L228 `defaultMonthAndRange` — 7. month 생략 → 상태 무관 최근 기록이 있는 달, first · latestRecordMonth / 기록 없는 달 → 빈 목록
  - L234: `assertThat(latest.month()).isEqualTo(YearMonth.of(2026, 10));`
  - L235: `assertThat(latest.firstRecordMonth()).isEqualTo(YearMonth.of(2026, 7));`
  - L236: `assertThat(latest.latestRecordMonth()).isEqualTo(YearMonth.of(2026, 10));`
  - L237: `assertThat(latest.records()).extracting(Record::date).containsExactly(LocalDate.of(2026, 10, 2));`
- L251 `noRecordsAtAll` — 7-1. 기록이 전혀 없음 → month 생략 시 month · first · latest 모두 null, 빈 목록
  - L254: `assertThat(result.month()).isNull();`
  - L255: `assertThat(result.firstRecordMonth()).isNull();`
  - L256: `assertThat(result.latestRecordMonth()).isNull();`
  - L257: `assertThat(result.records()).isEmpty();`
- L263 `otherUserNotMixed` — 8. 다른 사용자의 같은 달 · 전달 행이 섞이지 않는다
  - L273: `assertThat(result.records()).extracting(Record::date).containsExactly(sep(3), sep(1));`
  - L274: `assertThat(record(result, sep(1)).totalAsset()).isNull();     // 다른 사용자의 8/31 COMPLETE를 쓰지 않음`
  - L275: `assertThat(result.latestRecordMonth()).isEqualTo(SEP);`
  - L276: `assertThat(result.firstRecordMonth()).isEqualTo(SEP);`
- L281 `queryCount` — 9. 요청당 쿼리 수 — 월 지정 · 생략 모두 3회 이하
  - L287: `assertThat(statementsFor(() -> recordService.getMonth(userId, SEP))).isLessThanOrEqualTo(3);`
  - L288: `assertThat(statementsFor(() -> recordService.getMonth(userId, null))).isLessThanOrEqualTo(3);`

### SnapshotRevaluationSchedulerConditionTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotRevaluationSchedulerConditionTest.java`
- 분류: 통합 테스트
- L22 `enabledWithDailyBatch` — 일일 배치를 켜면 보정 스케줄러도 따로 설정하지 않아도 등록된다
  - L24: `.run(context -> assertThat(context).hasSingleBean(SnapshotRevaluationScheduler.class));`
- L29 `disabledWithDailyBatch` — 일일 배치가 꺼져 있으면 보정 스케줄러도 등록되지 않는다
  - L31: `.run(context -> assertThat(context).doesNotHaveBean(SnapshotRevaluationScheduler.class));`
- L36 `followsBatchPropertyNotOnlyEnv` — 프로필 설정으로 배치를 켜도(assetory.sync.batch.enabled) 보정이 따라 켜진다
  - L38: `.run(context -> assertThat(context).hasSingleBean(SnapshotRevaluationScheduler.class));`
- L43 `explicitlyDisabled` — 배치를 켜도 보정만 명시적으로 끌 수 있다
  - L45: `.run(context -> assertThat(context).doesNotHaveBean(SnapshotRevaluationScheduler.class));`
- L50 `explicitlyEnabled` — 배치가 꺼져 있어도 보정만 명시적으로 켤 수 있다
  - L52: `.run(context -> assertThat(context).hasSingleBean(SnapshotRevaluationScheduler.class));`

### SnapshotRevaluationServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotRevaluationServiceIntegrationTest.java`
- 분류: 통합 테스트
- L164 `revaluesRecordWithConfirmedClose` — 종가가 바뀐 종목만 다시 평가 — 금액 · 증권 · 총자산 · 전일 대비 · 시장가격 영향 · 기타가 확정 종가 기준으로 바뀌고, 상태 · 수집 시각 · 수량은 그대로
  - L170: `assertThat(fri.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L171: `assertThat(fri.getCollectedAt()).isEqualTo(before.getCollectedAt());`
  - L172: `assertThat(fri.getTotalAsset()).isEqualByComparingTo("3030000.00");`
  - L173: `assertThat(fri.getSecuritiesAmount()).isEqualByComparingTo("2430000.00");`
- L196 `idempotent` — 다시 돌려도 결과가 같다(멱등) — 두 번째는 종가가 이미 확정값이라 기록을 건드리지 않는다
  - L200: `assertThat(second.confirm().changes()).isEmpty();`
  - L201: `assertThat(second.revaluedRecords()).isZero();`
  - L202: `assertThat(snapshot(owner.userId(), FRI).getTotalAsset()).isEqualByComparingTo("3030000.00");`
- L207 `noChangeNoRevaluation` — 확정 종가가 잠정과 같으면 기록을 건드리지 않는다
  - L213: `assertThat(summary.revaluedRecords()).isZero();`
  - L214: `assertThat(snapshot(owner.userId(), FRI).getTotalAsset()).isEqualByComparingTo("3010000.00");`
  - L215: `assertThat(snapshot(owner.userId(), FRI).getMarketChangeAmount()).isEqualByComparingTo("30000.00");`
- L220 `recomputesFollowingRecord` — 보정이 늦어 다음 기록이 이미 있으면, 그 기록의 전일 대비 · 시장가격 영향 · 종목 전일 대비도 보정된 기록 기준으로 다시 계산한다
  - L231: `assertThat(mon.getTotalAsset()).isEqualByComparingTo("3040000.00");      // 그날 값은 그대로`
  - L232: `assertThat(mon.getBaseSnapshotDate()).isEqualTo(FRI);`
  - L233: `assertThat(mon.getDayChangeAmount()).isEqualByComparingTo("10000.00");    // 보정된 FRI 3,030,000 대비`
  - L234: `assertThat(mon.getMarketChangeAmount()).isEqualByComparingTo("10000.00"); // 10주 × (226,000 − 225,000)`
- L242 `partialKeepsStatusOthersUntouched` — PARTIAL 기록도 저장된 종목은 보정하되 상태는 PARTIAL 그대로 — 다른 사용자 · 다른 종목 기록은 건드리지 않는다
  - L256: `assertThat(partialFri.getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L257: `assertThat(partialFri.getTotalAsset()).isEqualByComparingTo("725000.00"); // 1주 × 225,000 + 현금 500,000`
  - L258: `assertThat(partialFri.getDayChangeAmount()).isNull();`
  - L259: `assertThat(snapshot(other.userId(), FRI).getTotalAsset()).isEqualByComparingTo("750000.00");`
- L264 `revalueLatestPicksLatestRecordBeforeToday` — 스케줄 실행: 대상은 오늘보다 이전의 가장 최근 기록 날짜 — 오늘 날짜 기록은 대상이 아니다
  - L272: `assertThat(summary.tradeDate()).isEqualTo(FRI);`
  - L273: `assertThat(snapshot(owner.userId(), FRI).getTotalAsset()).isEqualByComparingTo("3030000.00");`
- L278 `revalueLatestWithoutRecords` — 스케줄 실행: 오늘 이전 기록이 하나도 없으면 아무것도 하지 않는다
  - L281: `assertThat(revaluationService.revalueLatest()).isEmpty();`
- L286 `schedulerDisabledByDefault` — 보정 스케줄러는 기본 비활성 — assetory.sync.confirm.enabled가 없으면 빈이 없다
  - L287: `assertThat(context.getBeanNamesForType(SnapshotRevaluationScheduler.class)).isEmpty();`
- L292 `todayIsNotRevalued` — 오늘 날짜는 확정 전이라 보정하지 않는다
  - L297: `assertThat(summary.revaluedRecords()).isZero();`
  - L298: `assertThat(snapshot(owner.userId(), FRI).getTotalAsset()).isEqualByComparingTo("3010000.00");`

### SnapshotSaveServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/service/SnapshotSaveServiceIntegrationTest.java`
- 분류: 통합 테스트
- L101 `idempotent` — 같은 입력을 2번 저장해도 asset_snapshots 1행, detail 행 수 동일 (upsert 멱등 — ticker NULL 행 포함)
  - L108: `assertThat(snapshotRepository.findByUserIdAndSnapshotDate(userId, MON)).isPresent();`
  - L109: `assertThat(details(MON)).hasSize(3); // 예수금 · 종목 · 수기 — ticker NULL 행 2개도 중복 없음`
- L114 `dayChange_skipsNonComplete` — COMPLETE: 금액 · 직전 COMPLETE 대비 변화 저장 — 사이의 PARTIAL · FAILED 행은 건너뛴다
  - L121: `assertThat(mon.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L122: `assertThat(mon.getTotalAsset()).isEqualByComparingTo("110000");`
  - L123: `assertThat(mon.getSecuritiesAmount()).isEqualByComparingTo("60000");`
  - L124: `assertThat(mon.getCashAmount()).isEqualByComparingTo("50000");`
- L145 `marketChange_consecutiveComplete` — 시장가격 영향: 연속 COMPLETE + 가격 변동 · 추가 매수 → market = 계속 보유 수량 × Δp, other = 총변화 − market (05 §4.7)
  - L151: `assertThat(thu.getMarketChangeAmount()).isNull(); // 첫 기록 — 기준 없음`
  - L152: `assertThat(thu.getOtherChangeAmount()).isNull();`
  - L153: `assertThat(mon.getDayChangeAmount()).isEqualByComparingTo("22000");`
  - L154: `assertThat(mon.getMarketChangeAmount()).isEqualByComparingTo("10000"); // min(10, 12) × 1,000`
- L160 `marketChange_rerun` — 시장가격 영향 재실행: 같은 날 COMPLETE 재저장은 다시 계산, 더 나쁜 결과로는 덮어쓰지 않음
  - L166: `assertThat(recalculated.getMarketChangeAmount()).isEqualByComparingTo("15000");`
  - L167: `assertThat(recalculated.getOtherChangeAmount()).isEqualByComparingTo("0");`
  - L171: `assertThat(kept.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L172: `assertThat(kept.getMarketChangeAmount()).isEqualByComparingTo("15000");`
- L178 `marketChange_baseRowWithoutQuantity_null` — 시장가격 영향 전환기: 기준일 종목 행 quantity가 NULL(컬럼 추가 전 행) → market · other 모두 NULL, 0으로 채우지 않음
  - L186: `assertThat(mon.getDayChangeAmount()).isEqualByComparingTo("10000"); // 전일 대비는 그대로 계산`
  - L187: `assertThat(mon.getMarketChangeAmount()).isNull();`
  - L188: `assertThat(mon.getOtherChangeAmount()).isNull();`
- L193 `detailRows` — detail 규칙: 예수금 행(ticker NULL) · 성공 종목 행 · 수기 자산 행, 시세 실패 종목은 행 없음
  - L198: `assertThat(detail(MON, securitiesId, null).getAmount()).isEqualByComparingTo("100000");`
  - L199: `assertThat(detail(MON, securitiesId, "005930").getAmount()).isEqualByComparingTo("712000");`
  - L200: `assertThat(detail(MON, securitiesId, "000660")).isNull();`
  - L201: `assertThat(detail(MON, cashId, null).getAmount()).isEqualByComparingTo("50000");`
- L208 `detailQuantityPrice` — detail quantity · price: 종목 행은 평가에 쓴 수량 · 단가, ticker NULL 행(예수금 · 수기)은 NULL
  - L214: `assertThat(samsung.getQuantity()).isEqualByComparingTo("10");`
  - L215: `assertThat(samsung.getPrice()).isEqualByComparingTo("71200");`
  - L217: `assertThat(halted.getQuantity()).isEqualByComparingTo("5");`
  - L218: `assertThat(halted.getPrice()).isEqualByComparingTo("12000");`
- L229 `rerun_updatesQuantityPrice_removesMissingTicker` — 같은 날 재실행(COMPLETE → COMPLETE): 종목 행 quantity · price 갱신, 이번에 없는 종목 행은 지운다
  - L238: `assertThat(samsung.getQuantity()).isEqualByComparingTo("12");`
  - L239: `assertThat(samsung.getPrice()).isEqualByComparingTo("70000");`
  - L240: `assertThat(samsung.getAmount()).isEqualByComparingTo("840000");`
  - L241: `assertThat(detail(MON, securitiesId, "035720")).isNull();`
- L247 `detailDayChange` — detail day_change_amount: 같은 (asset_id, ticker)의 직전 행 대비, 직전 행이 없으면 NULL
  - L253: `assertThat(detail(THU, securitiesId, "005930").getDayChangeAmount()).isNull();`
  - L254: `assertThat(detail(MON, securitiesId, "005930").getDayChangeAmount()).isEqualByComparingTo("12000");`
  - L255: `assertThat(detail(MON, securitiesId, null).getDayChangeAmount()).isEqualByComparingTo("-10000");`
  - L256: `assertThat(detail(MON, cashId, null).getDayChangeAmount()).isEqualByComparingTo("5000");`
- L262 `detailDayChange_baseIsPreviousComplete` — detail day_change_amount 기준 = 총자산과 같은 직전 COMPLETE 날짜 — 사이의 PARTIAL detail 행과 비교하지 않는다
  - L270: `assertThat(mon.getBaseSnapshotDate()).isEqualTo(THU);`
  - L272: `assertThat(detail(MON, securitiesId, "005930").getDayChangeAmount()).isEqualByComparingTo("12000");`
  - L273: `assertThat(detail(MON, securitiesId, null).getDayChangeAmount()).isEqualByComparingTo("-10000");`
  - L274: `assertThat(detail(MON, cashId, null).getDayChangeAmount()).isEqualByComparingTo("5000");`
- L285 `detailDayChange_noPreviousComplete` — detail day_change_amount: 직전 COMPLETE가 없으면(이전 기록이 PARTIAL뿐) NULL
  - L291: `assertThat(detail(MON, securitiesId, "005930").getDayChangeAmount()).isNull();`
  - L292: `assertThat(detail(MON, securitiesId, null).getDayChangeAmount()).isNull();`
  - L293: `assertThat(detail(MON, cashId, null).getDayChangeAmount()).isNull();`
- L298 `overwrite_sameGrade_removesStaleDetails` — 같은 등급(PARTIAL → PARTIAL)으로 다시 저장하면 덮어쓰고, 이번에 실패한 자산의 기존 detail 행은 지운다
  - L307: `assertThat(rerun.getStatus()).isEqualTo(SnapshotStatus.PARTIAL);`
  - L308: `assertThat(rerun.getSecuritiesAmount()).isNull();`
  - L309: `assertThat(details(MON)).hasSize(1);`
  - L310: `assertThat(detail(MON, securitiesId, null)).isNull();`
- L317 `overwrite_completeIsNotDowngraded` — 재실행: 기존 COMPLETE는 PARTIAL · FAILED로 덮어쓰지 않는다 (확정 2)
  - L323: `assertThat(kept.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L324: `assertThat(kept.getTotalAsset()).isEqualByComparingTo("862000");`
  - L325: `assertThat(details(MON)).hasSize(3);`
  - L326: `assertThat(detail(MON, securitiesId, "005930").getQuantity()).isEqualByComparingTo("10"); // detail도 그대로`
- L332 `overwrite_partialUpgradedToComplete` — 재실행: PARTIAL은 COMPLETE로 덮어쓴다
  - L338: `assertThat(upgraded.getStatus()).isEqualTo(SnapshotStatus.COMPLETE);`
  - L339: `assertThat(details(MON)).hasSize(3);`
- L344 `failedAndEmpty` — FAILED: 금액 NULL, detail 없음 / 대상 0개: 행을 만들지 않음
  - L348: `assertThat(failed.getStatus()).isEqualTo(SnapshotStatus.FAILED);`
  - L349: `assertThat(failed.getTotalAsset()).isNull();`
  - L350: `assertThat(details(MON)).isEmpty();`
  - L352: `assertThat(saveService.save(userId, new SnapshotInput(THU, THU.atTime(16, 5), List.of(), List.of()))).isEmpty();`
- L358 `metric` — snapshot.status 메트릭 — status 태그만 (사용자 id 태그 없음)
  - L363: `assertThat(count("COMPLETE") - before).isEqualTo(1.0);`
  - L364: `assertThat(meterRegistry.get("snapshot.status").meters())`
  - L366: `.allSatisfy(m -> assertThat(m.getId().getTags()).extracting(t -> t.getKey())`

### SnapshotApiIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/snapshot/SnapshotApiIntegrationTest.java`
- 분류: 통합 테스트
- L105 `changes_structureAndValues` — 정상 응답 — ApiResponse로 감싼 구조, 전일 = 저장값, 누적 = 첫 COMPLETE ~ 최근, 기간 미달인 전월 · 전년은 available=false
  - L112: `assertThat(data.fieldNames()).toIterable().containsExactlyInAnyOrder(`
  - L114: `assertThat(data.get("asOfDate").asText()).isEqualTo("2026-10-01");`
  - L115: `assertThat(data.get("totalAsset").decimalValue()).isEqualByComparingTo("3100000");`
  - L116: `assertThat(data.get("latestRecord").get("date").asText()).isEqualTo("2026-10-01");`
- L145 `noRecords` — 기록 0건 → 200, 전부 available=false (오류가 아닌 정상 상태)
  - L148: `assertThat(data.get("asOfDate").isNull()).isTrue();`
  - L149: `assertThat(data.get("totalAsset").isNull()).isTrue();`
  - L150: `assertThat(data.get("latestRecord").isNull()).isTrue();`
- L158 `unauthenticated` — 인증 없음 → 401
  - L159: `mockMvc.perform(get(CHANGES)).andExpect(status().isUnauthorized());`
- L228 `records_monthStructure` — 기록 목록: 응답 구조 — 월 · 범위 · 요약(B4 Comparison 모양) · 상승/하락 · 내림차순 행, 누락 행은 직전 COMPLETE 값
  - L234: `assertThat(data.fieldNames()).toIterable().containsExactlyInAnyOrder("month", "firstRecordMonth", "latestRecordMonth",`
  - L236: `assertThat(data.get("month").asText()).isEqualTo("2026-09");`
  - L237: `assertThat(data.get("firstRecordMonth").asText()).isEqualTo("2026-09");`
  - L238: `assertThat(data.get("latestRecordMonth").asText()).isEqualTo("2026-09");`
- L258 `records_detailStructure` — 날짜별 상세: 응답 구조 — 자산군 · 자산별 묶음 · 종목, 계좌번호는 마스킹 값만(원문 없음)
  - L262: `String body = authedGet(login, RECORDS + "/2026-09-03").andExpect(status().isOk())`
  - L266: `assertThat(body).doesNotContain(ACCOUNT_NUMBER);`
  - L267: `assertThat(data.fieldNames()).toIterable().containsExactlyInAnyOrder("date", "status", "missing", "hasEvent",`
  - L270: `assertThat(data.get("baseDate").asText()).isEqualTo("2026-09-01");`
- L295 `records_detailEvents` — 날짜별 상세: events 구조 — 그날 내 이벤트 필드, 이벤트 없는 날 · 누락일은 [] (기존 필드 그대로)
  - L310: `assertThat(data.get("hasEvent").asBoolean()).isTrue();`
  - L312: `assertThat(data.get("totalAsset").decimalValue()).isEqualByComparingTo("621000");`
  - L314: `assertThat(event.fieldNames()).toIterable().containsExactlyInAnyOrder("ticker", "stockName", "changeRate",`
  - L316: `assertThat(event.get("ticker").asText()).isEqualTo(ticker);`
- L327 `records_defaultMonthAndEmptyMonth` — 기록 목록: month 생략 → 최근 기록이 있는 달 / 기록 없는 달 → 200 빈 목록
  - L331: `assertThat(okData(authedGet(login, RECORDS)).get("month").asText()).isEqualTo("2026-09");`
  - L333: `assertThat(august.get("records")).isEmpty();`
  - L334: `assertThat(august.get("summary").get("available").asBoolean()).isFalse();`
- L339 `records_invalidParameters` — 잘못된 값 → 400 INVALID_PARAMETER: month=2026-13 · date=2026-02-30 · date=abc
- L349 `records_notFound` — 없는 날짜 · 다른 사용자의 날짜 → 404 SNAPSHOT_NOT_FOUND (같은 응답)
- L360 `records_unauthenticated` — 기록 목록 · 상세: 인증 없음 → 401
  - L361: `mockMvc.perform(get(RECORDS)).andExpect(status().isUnauthorized());`
  - L362: `mockMvc.perform(get(RECORDS + "/2026-09-03")).andExpect(status().isUnauthorized());`
- L367 `records_noPathConflict` — 경로 충돌 없음 — /changes · /trend는 날짜 상세로 가지 않고 그대로 응답
  - L371: `assertThat(okData(authedGet(login, CHANGES)).has("day")).isTrue();`
  - L372: `assertThat(okData(authedGet(login, "/api/snapshots/trend", "period", "1M")).has("points")).isTrue();`
- L393 `portfolio_structureAndValues` — 포트폴리오: 응답 구조 · 값 — 최근 COMPLETE(9/3) 기준, 평가 = 기록 값, 원금 = 기록 수량 × 평균 매입가, 비중 분모 = 총자산
  - L398: `String body = authedGet(login, PORTFOLIO).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();`
  - L401: `assertThat(body).doesNotContain(ACCOUNT_NUMBER);`
  - L402: `assertThat(data.fieldNames()).toIterable().containsExactlyInAnyOrder(`
  - L404: `assertThat(data.get("asOfDate").asText()).isEqualTo("2026-09-03");`
- L434 `portfolio_noRecords` — 포트폴리오: 기록 0건 → 200, asOfDate · totalAsset null, 빈 목록
  - L437: `assertThat(data.get("asOfDate").isNull()).isTrue();`
  - L438: `assertThat(data.get("totalAsset").isNull()).isTrue();`
  - L439: `assertThat(data.get("latestRecord").isNull()).isTrue();`
  - L440: `assertThat(data.get("assetClasses")).isEmpty();`
- L446 `portfolio_unauthenticated` — 포트폴리오: 인증 없음 → 401
  - L447: `mockMvc.perform(get(PORTFOLIO)).andExpect(status().isUnauthorized());`
- L452 `portfolio_ownDataOnly` — 포트폴리오: 다른 사용자 토큰 → 토큰 주인 데이터만 (userId 파라미터 무시)
  - L460: `assertThat(data.get("totalAsset").decimalValue()).isEqualByComparingTo("500000");`
  - L461: `assertThat(data.get("holdings")).isEmpty();`
- L466 `portfolio_noPathConflict` — 경로 충돌 없음 — /portfolio · /changes · /trend · 목록 · 날짜 상세가 각자 응답
  - L470: `assertThat(okData(authedGet(login, PORTFOLIO)).has("holdings")).isTrue();`
  - L471: `assertThat(okData(authedGet(login, CHANGES)).has("day")).isTrue();`
  - L472: `assertThat(okData(authedGet(login, "/api/snapshots/trend", "period", "1M")).has("points")).isTrue();`
  - L473: `assertThat(okData(authedGet(login, RECORDS, "month", "2026-09")).has("records")).isTrue();`
- L500 `trend_defaultOneYear` — 추이: period 생략 → 1Y (S-01 최근 12개월)
  - L507: `assertThat(data.get("period").asText()).isEqualTo("1Y");`
  - L508: `assertThat(data.get("fullPeriod").asBoolean()).isFalse(); // 기록이 1년 안 됨 → 첫 COMPLETE부터`
  - L509: `assertThat(data.get("points")).hasSize(2);`
- L514 `trend_oneMonthStructure` — 추이: period=1M 응답 구조 · 값 — 점은 저장값, summary는 B4 Comparison 모양
  - L523: `assertThat(data.fieldNames()).toIterable().containsExactlyInAnyOrder("period", "asOfDate", "fullPeriod", "points", "summary");`
  - L524: `assertThat(data.get("period").asText()).isEqualTo("1M");`
  - L525: `assertThat(data.get("asOfDate").asText()).isEqualTo("2026-10-01");`
  - L526: `assertThat(data.get("fullPeriod").asBoolean()).isTrue();             // 목표 9/1 이하 COMPLETE(8/31) 있음`
- L547 `trend_invalidPeriod` — 추이: period=3M · 1m · 1y · ONE_MONTH → 400 INVALID_PARAMETER
  - L550: `String body = trend(login, invalid).andExpect(status().isBadRequest())`
  - L552: `assertThat(objectMapper.readTree(body).get("errorCode").asText()).as(invalid).isEqualTo("INVALID_PARAMETER");`
- L558 `trend_unauthenticated` — 추이: 인증 없음 → 401
  - L559: `mockMvc.perform(get(TREND).param("period", "1M")).andExpect(status().isUnauthorized());`
- L564 `trend_ownDataOnly` — 추이: 다른 사용자 토큰 → 토큰 주인 데이터만 (userId 파라미터 무시)
  - L573: `.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();`
  - L576: `assertThat(data.get("points")).hasSize(1);`
  - L577: `assertThat(data.get("points").get(0).get("totalAsset").decimalValue()).isEqualByComparingTo("500000");`
- L583 `trend_noRecords` — 추이: 기록 0건 → 200 + points [] + summary available=false
  - L586: `assertThat(data.get("period").asText()).isEqualTo("ALL");`
  - L587: `assertThat(data.get("asOfDate").isNull()).isTrue();`
  - L588: `assertThat(data.get("points").isArray()).isTrue();`
  - L589: `assertThat(data.get("points")).isEmpty();`
- L595 `ownDataOnly` — 다른 사용자 토큰 → 그 사용자 자기 데이터만 (사용자 식별은 토큰, userId 파라미터 무시)
  - L604: `.andExpect(status().isOk())`
  - L608: `assertThat(data.get("totalAsset").decimalValue()).isEqualByComparingTo("500000");`
  - L611: `assertThat(changes(owner).get("totalAsset").decimalValue()).isEqualByComparingTo("3100000");`

### UserSettingsServiceIntegrationTest

- 소스: `backend/src/test/java/com/project/assetory/user/UserSettingsServiceIntegrationTest.java`
- 분류: 통합 테스트
- L34 `createsDefaults` — 설정이 없으면 기본값으로 만든다
  - L39: `assertThat(settings.getUserId()).isEqualTo(user.getId());`
  - L40: `assertThat(settings.isNotificationEnabled()).isTrue();`
  - L41: `assertThat(settings.getQuietHoursStart()).isNull();`
  - L42: `assertThat(settings.getQuietHoursEnd()).isNull();`
- L52 `idempotent` — 두 번 호출해도 1행만 있고 같은 값을 돌려준다
  - L58: `assertThat(rowCount(user.getId())).isEqualTo(1);`
  - L59: `assertThat(second.getUserId()).isEqualTo(first.getUserId());`
  - L60: `assertThat(second.getCreatedAt()).isEqualTo(first.getCreatedAt());`
- L65 `separatedPerUser` — 사용자마다 자기 설정 행을 가진다
  - L69: `assertThat(userSettingsService.getOrCreate(a.getId()).getUserId()).isEqualTo(a.getId());`
  - L70: `assertThat(userSettingsService.getOrCreate(b.getId()).getUserId()).isEqualTo(b.getId());`
  - L71: `assertThat(rowCount(a.getId())).isEqualTo(1);`
  - L72: `assertThat(rowCount(b.getId())).isEqualTo(1);`
- L77 `duplicateInsertInsideOuterTransaction_noRollbackOnly` — 호출자 트랜잭션 안에서 이미 있는 행에 다시 넣어도 예외 · rollback-only가 생기지 않는다
  - L88: `assertThat(rollbackOnly).isFalse();`
  - L89: `assertThat(rowCount(user.getId())).isEqualTo(1);`
- L94 `unknownUser_fails` — 없는 사용자 id면 FK 위반으로 실패한다 (조용히 넘어가지 않음)
  - L95: `assertThatThrownBy(() -> userSettingsService.getOrCreate(999_999L))`
- L101 `mapsIdSaveUsesPersist` — @MapsId 엔티티의 save()는 merge가 아니라 persist로 동작한다 (같은 인스턴스 반환, id = user_id)
  - L109: `assertThat(saved).isSameAs(settings);`
  - L110: `assertThat(saved.getUserId()).isEqualTo(userId);`
  - L112: `assertThat(rowCount(userId)).isEqualTo(1);`
- L117 `mapsIdSaveWithDetachedUser_fails` — 다른 트랜잭션에서 읽은(detached) User로 save()하면 persist가 거부한다 — 생성은 getOrCreate만 쓴다
  - L120: `assertThatThrownBy(() -> userSettingsRepository.save(UserSettings.create(detached)))`
  - L123: `assertThat(rowCount(detached.getId())).isZero();`
