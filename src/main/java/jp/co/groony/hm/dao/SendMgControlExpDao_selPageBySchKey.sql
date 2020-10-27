SELECT
	smc.*,
	GET_ITEM_NAME('0040000004'/* HmConst.HCD_SMC_SEND_STS*/, smc_send_status) AS smcSendStatusName,
	ko.kya_mail_address AS kyaMailAddress,
	ko.kya_name AS kyaName,
	ko.kya_kbn AS kyaKbn
FROM
	(SELECT * FROM send_mg_control WHERE smg_no = /*smgNo*/7) smc LEFT OUTER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd
/*BEGIN*/
WHERE
/*IF companyCd!=null*/smc.company_cd = /*companyCd*/1/*END*/
/*IF schSmcMailAddress!=null*/AND (smc.smc_mail_address LIKE '%' || /*schSmcMailAddress*/'@' || '%')/*END*/
/*IF schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/
/*IF schSmcSendStatus!=null*/AND smc.smc_send_status = /*schSmcSendStatus*/'9'/*END*/
/*END*/
ORDER BY smc.smc_send_datetime ASC, smc.smc_mail_address ASC/*END*/
OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
;