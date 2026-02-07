# Subdomain Documentation

## Folder Index
- `docs/01-identity-access`
- `docs/02-payment-orchestration`
- `docs/03-ledger-accounting`
- `docs/04-settlement-pricing`
- `docs/05-risk-compliance`
- `docs/06-operations-reliability`

## Cross-domain Contracts Checklist
- [ ] 공통 ID 규약: `paymentId`, `merchantId`, `ledgerEntryId`, `idempotencyKey`, `correlationId`
- [ ] 공통 상태 타입: `PaymentStatus`, `RiskDecision`, `SettlementStatus`
- [ ] 공통 이벤트: `PaymentStatusChanged`, `LedgerEntryRecorded`, `RiskDecisionMade`, `SettlementBatchClosed`
- [ ] 공통 오류 포맷: `domainCode`, `externalCode`, `retryable`, `message`, `occurredAt`

## Related
- [ ] 요구사항 원문 체크리스트: `docs/001 요구사항 작성/요구사항-체크리스트.md`
