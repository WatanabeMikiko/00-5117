SELECT *
FROM
	DM_SENDER
WHERE
	/*IF companyCd!=null*/company_cd = /*companyCd*/1/*END*/
	/*IF schDmsCoName!=null*/AND (DMS_CO_NAME LIKE '%' || /*schDmsCoName*/'1' || '%')/*END*/
	/*IF schDmsName!=null*/AND (DMS_NAME LIKE '%' || /*schDmsName*/'1' || '%')/*END*/
	/*IF schDmsBusyo!=null*/AND (DMS_BUSYO LIKE '%' || /*schDmsBusyo*/'1' || '%')/*END*/
	/*IF schDmsBuka!=null*/AND (DMS_BUKA LIKE '%' || /*schDmsBuka*/'1' || '%')/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DM_SENDER_NM_ASC*/ ORDER BY dms_name ASC, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DM_SENDER_NM_DESC*/ ORDER BY dms_name DESC, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DM_SENDER_BSYO_ASC*/ ORDER BY dms_busyo ASC, dms_buka ASC, dms_name, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DM_SENDER_BSYO_DESC*/ ORDER BY dms_busyo DESC, dms_buka DESC, dms_name, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DM_SENDER_CO_ASC*/ ORDER BY dms_co_name ASC, dms_name, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DM_SENDER_CO_DESC*/ ORDER BY dms_co_name DESC, dms_name, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ ORDER BY reg_date ASC, dms_name, dms_no/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ ORDER BY reg_date DESC, dms_name, dms_no/*END*/
OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/
;
