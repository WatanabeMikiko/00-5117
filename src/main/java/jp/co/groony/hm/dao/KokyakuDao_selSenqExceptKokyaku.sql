SELECT
	ko.kya_tel1 AS kyaTelDsp,
	ko.kya_m_tel1 AS kyaMTelDsp,
	GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp,
	/*IF addDspSize!=null*/CASE WHEN /*addDspSize*/20 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2)) THEN SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2),1,/*addDspSize*/20) || '...' ELSE GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) END AS kyaCutAddressDsp,/*END*/
	ko.*
FROM
	senq_exception see INNER JOIN kokyaku ko ON see.kokyaku_cd = ko.kokyaku_cd
WHERE
/*IF companyCd!=null*/see.company_cd = /*companyCd*/ and see.enq_no = /*enqNo*/7/*END*/
/*IF maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/
/*IF schEnqFlg=="true" */AND (ko.enq_flg IS TRUE)/*END*/
/*IF schEnqFlg=="false" */AND (ko.enq_flg IS FALSE)/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
;