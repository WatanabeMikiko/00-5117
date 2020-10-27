SELECT
    GET_ADDRESS(ko.kya_kinmu_saki_add_cd, ko.kya_kinmu_saki_add1, ko.kya_kinmu_saki_add2, ko.kya_kinmu_saki_add3) AS kyaKinmuSakiAddDsp,
    ko.kya_kinmu_saki_tel1 AS kyaKinmuSakiTelDsp,
    ko.kya_kinmu_saki_post1 AS kyaKinmuSakiPostDsp,
    ko.kya_post_no1 AS kyaPostNo,
	ko.kya_tel1 AS kyaTelDsp,
	CASE WHEN ko.kya_tel1 IS NULL AND ko.kya_tel2 IS NULL AND ko.kya_tel3 IS NULL THEN FALSE ELSE TRUE END AS kyaTelDspFlg,
	ko.kya_m_tel1 AS kyaMTelDsp,
	GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp,
	/*IF skey.cutAddressSize>0*/CASE WHEN /*skey.cutAddressSize*/20 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)) THEN SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3),1,/*skey.cutAddressSize*/20) || '...' ELSE GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) END AS kyaCutAddressDsp,/*END*/
	CASE WHEN ko.kya_add_cd IS NULL AND ko.kya_address1 IS NULL AND  ko.kya_address2 IS NULL AND ko.kya_address3 IS NULL THEN FALSE ELSE TRUE END AS kyaAddressDspFlg,
	/*IF skey.cutMeilSize>0*/CASE WHEN /*skey.cutMeilSize*/15 < CHAR_LENGTH( ko.kya_mail_address ) THEN SUBSTR( ko.kya_mail_address,1,/*skey.cutMeilSize*/15) || '...' ELSE ko.kya_mail_address END AS kyaCutMailAddressDsp,/*END*/
	/*IF skey.cutNameSize>0*/CASE WHEN /*skey.cutNameSize*/10 < CHAR_LENGTH( ko.kya_Name ) THEN SUBSTR( ko.kya_Name,1,/*skey.cutNameSize*/10) || '...' ELSE ko.kya_Name END AS kyaCutNameDsp,/*END*/
	( SELECT hu.ha_user_name FROM hansoku_user hu WHERE hu.company_cd = ko.company_cd AND hu.ha_user_id = ko.kya_tantou_cd )AS haUserName,
	ko.*
FROM 
	kokyaku ko
/*BEGIN*/

WHERE
/*IF skey.schCompanyCd!=null*/(ko.company_cd = /*skey.schCompanyCd*/1)/*END*/
/*IF skey.schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*skey.schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*skey.schKyaName*/'aaa' || '%'))/*END*/
/*IF skey.schKyaAddCd!=null*/AND (ko.kya_add_cd = /*skey.schKyaAddCd*/'1')/*END*/
/*IF skey.schKyaAddress!=null*/AND (ko.kya_address1 LIKE '%' || /*skey.schKyaAddress*/'西' || '%' OR ko.kya_address2 LIKE '%' || /*skey.schKyaAddress*/'西' || '%' OR ko.kya_address3 LIKE '%' || /*skey.schKyaAddress*/'西' || '%')/*END*/
/*IF skey.schKyaAddress1!=null*/AND (ko.kya_address1 LIKE '%' || /*skey.schKyaAddress1*/'西' || '%')/*END*/
/*IF skey.schKyaAddress2!=null*/AND (ko.kya_address2 LIKE '%' || /*skey.schKyaAddress2*/'西' || '%')/*END*/
/*IF skey.schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*skey.schKyaMailAddress*/'@' || '%')/*END*/
/*IF skey.maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/
/*IF skey.schKyaKbn!=null*/AND (ko.kya_kbn = /*skey.schKyaKbn*/'1')/*END*/
/*IF skey.schMakKbn!=null*/AND (ko.mak_kbn = /*skey.schMakKbn*/'1')/*END*/
/*IF skey.schKyaSex!=null*/AND (ko.kya_sex = /*skey.schKyaSex*/'1')/*END*/
/*IF skey.schKyaSyokugyoCd!=null*/AND (ko.kya_syokugyo_cd = /*skey.schKyaSyokugyoCd*/'1')/*END*/
/*IF skey.schKyaNendai!=null*/AND (ko.kya_nendai = /*skey.schKyaNendai*/'1')/*END*/
/*IF skey.schMgFlg=="true" */AND (ko.mg_flg IS TRUE)/*END*/
/*IF skey.schMgFlg=="false" */AND (ko.mg_flg IS FALSE)/*END*/
/*IF skey.schKyaKashira!=null*/AND (SUBSTR(ltrim(replace(ko.kya_furigana,'　','')),1,1) ~ /*skey.schKyaKashira*/'[カキクケコ]')/*END*/
/*IF skey.schKyaTantouCd!=null*/AND (ko.kya_tantou_cd = /*skey.schKyaTantouCd*/'1')/*END*/
/*IF skey.schOutKokyakuCd>0*/AND (ko.kokyaku_cd <> /*skey.schOutKokyakuCd*/'1')/*END*/
/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3, ko.kya_name, ko.kokyaku_cd/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY ko.kya_add_cd DESC, ko.kya_address1 DESC, ko.kya_address2 DESC, ko.kya_address3 DESC, ko.kya_name DESC, ko.kokyaku_cd DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY ko.kya_tantou_cd ASC, ko.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY ko.kya_tantou_cd DESC, ko.reg_date DESC/*END*/
;