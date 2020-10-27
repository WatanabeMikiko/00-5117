SELECT
	sec.*,
	GET_ITEM_NAME('0130000007'/* HmConst.HCD_SEC_SEND_STS*/, sec.sec_send_status) AS secSendStatusName,
	ko.kya_mail_address AS kyaMailAddress,
	ko.kya_name AS kyaName,
	ko.kya_kbn AS kyaKbn
FROM
	(SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec LEFT OUTER JOIN kokyaku ko ON sec.kokyaku_cd = ko.kokyaku_cd
/*BEGIN*/
WHERE
/*IF companyCd!=null*/sec.company_cd = /*companyCd*/1/*END*/
/*IF schSecMailAddress!=null*/AND (sec.sec_mail_address LIKE '%' || /*schSecMailAddress*/'@' || '%')/*END*/
/*IF schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/
/*IF schSecSendStatus!=null*/AND sec.sec_send_status = /*schSecSendStatus*/'9'/*END*/
/*END*/
ORDER BY sec.sec_send_datetime ASC, sec.sec_mail_address ASC/*END*/
OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
;