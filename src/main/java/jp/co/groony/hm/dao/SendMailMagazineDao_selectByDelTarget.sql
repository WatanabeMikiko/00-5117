SELECT *
FROM send_mail_magazine smg
WHERE
smg_delflg IS TRUE
OR ((smg_send_status = /* HmConst.SMG_SEND_STATUS_END*/'3' OR smg_send_status = /* HmConst.SMG_SEND_STATUS_CANCEL*/'6') AND smg_send_datetime < (DATE_TRUNC('day', CURRENT_TIMESTAMP) - /*maintainPeriod*/'2 month'::interval) )
;
