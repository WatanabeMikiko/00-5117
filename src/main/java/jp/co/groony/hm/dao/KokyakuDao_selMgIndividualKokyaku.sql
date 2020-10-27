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
	END AS kyaCutAddressDsp,
	/*END*/
	ko.*
FROM
	mg_individual mi INNER JOIN
    (
        SELECT * FROM kokyaku
        EXCEPT
        SELECT
        ko3.*
        FROM
        (SELECT * FROM mail_rejection_kokyaku WHERE mg_no = /*mgNo*/28) mrej INNER JOIN kokyaku ko3 ON mrej.kokyaku_cd = ko3.kokyaku_cd
    ) as ko ON mi.kokyaku_cd = ko.kokyaku_cd
WHERE
mi.company_cd = /*companyCd*/ and mi.mg_no = /*mgNo*/4
/*IF maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/
/*IF schMgFlg=="true" */AND (ko.mg_flg IS TRUE)/*END*/
/*IF schMgFlg=="false" */AND (ko.mg_flg IS FALSE)/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date ASC/*END*/
OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
;