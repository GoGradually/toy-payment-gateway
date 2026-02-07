# 03. Ledger & Accounting Checklist

- [ ] 원장 모델(append-only, 정합성 규칙)을 확정한다.
- [ ] 거래 식별자(paymentId, ledgerEntryId, externalTxId) 규약을 확정한다.
- [ ] 잔액 상태(가용/보류/정산대기)와 전이 규칙을 정의한다.
- [ ] 승인/매입/환불 이벤트에 대응하는 원장 기록 규칙을 구현한다.
- [ ] 감사 로그 필수 필드(주체/시각/변경 전후/사유)를 고정한다.
- [ ] 결제-원장-정산 추적키(correlationId) 표준을 적용한다.

