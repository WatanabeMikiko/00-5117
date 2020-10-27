SELECT
	ko.kya_tel1 AS kyaTelDsp,
	CASE WHEN ko.kya_tel1 IS NULL AND ko.kya_tel2 IS NULL AND ko.kya_tel3 IS NULL THEN FALSE ELSE TRUE END AS kyaTelDspFlg,

	coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || 	GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp,
	/*IF skey.cutAddressSize>0*/
	CASE
		WHEN /*skey.cutAddressSize*/20 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)) THEN
			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') ||
			SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3),1,/*skey.cutAddressSize*/35) || '...'
		ELSE
			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') ||
			GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)
	END AS kyaCutAddressDsp,/*END*/

	CASE WHEN ko.kya_add_cd IS NULL AND ko.kya_address1 IS NULL AND  ko.kya_address2 IS NULL AND ko.kya_address3 IS NULL THEN FALSE ELSE TRUE END AS kyaAddressDspFlg,
	/*IF skey.cutNameSize>0*/CASE WHEN /*skey.cutNameSize*/10 < CHAR_LENGTH( ko.kya_Name ) THEN SUBSTR( ko.kya_Name,1,/*skey.cutNameSize*/10) || '...' ELSE ko.kya_Name END AS kyaCutNameDsp,/*END*/
	( SELECT hu.ha_user_name FROM hansoku_user hu WHERE hu.company_cd = ko.company_cd AND hu.ha_user_id = ko.kya_tantou_cd )AS haUserName,
	/*IF skey.cutHuNameSize>0*/CASE WHEN /*skey.cutHuNameSize*/10 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*skey.cutHuNameSize*/10) || '...' ELSE hu.ha_user_name END AS kyaCutHaUserNameDsp,/*END*/
	ko.*
FROM
	kokyaku ko JOIN kokyaku_group kg ON ko.kokyaku_cd = kg.grp_kokyaku_cd LEFT OUTER JOIN hansoku_user hu ON ko.company_cd = hu.company_cd AND ko.kya_tantou_cd = hu.ha_user_id
WHERE
	ko.company_cd = /*companyCd*/
	and kg.kokyaku_cd = /*skey.schKokyakuCd*/91
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date ASC/*END*/;