SELECT
	ko.kya_tel1 AS kyaTelDsp,
	ko.kya_m_tel1 AS kyaMTelDsp,
	coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp,
	/*IF addDspSize!=null*/
	CASE
		WHEN /*addDspSize*/20 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2)) THEN
			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') ||
			SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2),1,/*addDspSize*/20) || '...'
		ELSE
			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') ||
			GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2)
		END AS kyaCutAddressDsp,/*END*/
	ko.*
FROM
	mg_exception mge INNER JOIN kokyaku ko ON mge.kokyaku_cd = ko.kokyaku_cd
WHERE
/*IF companyCd!=null*/mge.company_cd = /*companyCd*/ and mge.mg_no = /*mgNo*/3/*END*/
/*IF schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*schKyaMailAddress*/'@' || '%')/*END*/
/*IF schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/
OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
;