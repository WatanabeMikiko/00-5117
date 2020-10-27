SELECT
	smc.*,
	GET_ITEM_NAME('0040000004'/* HmConst.HCD_SMC_SEND_STS*/, smc_send_status) AS smcSendStatusName,
	ko.kya_mail_address AS kyaMailAddress,
	ko.kya_name AS kyaName,
	ko.kya_pass AS kyaPass,
	smg.mg_from_madd AS mgFromMadd,
	smg.mg_from_name AS mgFromName
FROM
	(((SELECT * FROM send_mg_control WHERE smg_no = /*smgNo*/7 and substr(smc_mail_address, strpos(smc_mail_address, '@')+1, 50) not in (select item_cd from hanyou_mast where hanyou_cd = '0000000063')) smc
	INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd)
	INNER JOIN send_mail_magazine smg ON smc.smg_no = smg.smg_no)
	INNER JOIN mail_magazine mg ON smg.mg_no = mg.mg_no
WHERE
	smc.company_cd = /*companyCd*/ and smc.smc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1'
AND smc.smc_send_proc = false
ORDER BY smc.smg_no,smc.kokyaku_cd
OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/
