SELECT
	ko.kya_tel1 AS kyaTelDsp,
	ko.kya_m_tel1 AS kyaMTelDsp,
	coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp,
	/*IF addDspSize!=null*/CASE WHEN /*addDspSize*/20 < CHAR_LENGTH(coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)) THEN SUBSTR(coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3),1,/*addDspSize*/20) || '...' ELSE coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) END AS kyaCutAddressDsp,/*END*/
	CASE
		WHEN sec.sec_send_status IS NOT NULL
			THEN GET_ITEM_NAME('0130000007'/* HmConst.HCD_SEC_SEND_STS*/, sec.sec_send_status)
		WHEN sec.sec_send_status IS NULL
			THEN '未送信'
		ELSE NULL
	END AS kyaSecSendStatusName,
	ko.*
FROM
	(send_enq_kokyaku sek INNER JOIN kokyaku ko ON sek.kokyaku_cd = ko.kokyaku_cd)
	LEFT OUTER JOIN (SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/89) sec ON sek.enq_no = sec.enq_no AND sek.kokyaku_cd = sec.kokyaku_cd
WHERE
/*IF companyCd!=null*/sek.company_cd = /*companyCd*/ and sek.enq_no = /*enqNo*/89/*END*/
/*IF maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/
/*IF schEnqFlg=="true" */AND (ko.enq_flg IS TRUE)/*END*/
/*IF schEnqFlg=="false" */AND (ko.enq_flg IS FALSE)/*END*/
/*IF secRegExpFlg==true */AND (sec.kokyaku_cd IS NULL)/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date ASC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
;