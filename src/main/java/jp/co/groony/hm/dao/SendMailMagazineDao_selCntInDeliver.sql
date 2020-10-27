SELECT count(smg.smg_no)
FROM send_mail_magazine smg
WHERE
smg.company_cd = /*companyCd*/ AND
smg.mg_no = /*mgNo*/2 AND
smg.smg_delflg IS FALSE AND
(smg.smg_send_status = /* HmConst.SMG_SEND_STATUS_IN*/'2' OR smg.smg_send_status = /* HmConst.SMG_SEND_STATUS_INRE*/'4' OR smg.smg_send_status = /* HmConst.SMG_SEND_STATUS_ERREND*/'5')
;