SELECT count(smg.smg_no)
FROM send_mail_magazine smg
WHERE
smg.company_cd = /*companyCd*/ AND
smg.mg_no = /*mgNo*/1 AND
smg.smg_delflg IS FALSE AND
smg.smg_send_status = /* HmConst.SMG_SEND_STATUS_EXPECTED*/'1' AND
((smg.smg_send_datetime >= CURRENT_TIMESTAMP) and (smg.smg_send_datetime <= CURRENT_TIMESTAMP + /*warntime*/'10 minutes'::INTERVAL))
;