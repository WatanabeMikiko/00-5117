SELECT
mgt.*,
us.ha_user_name as upd_user_name,
/*hmDataUrl*/'http://aaa/' || /* HmConst.COMPANY_FOLDER_NAME*/'company/' || mgt.company_cd || /* HmConst.MGT_FOLDER_NAME*/'/mgt/' || mgt.mgt_no || '/' || mgt.mgt_image AS imageUrl,
CASE WHEN mgt.mgt_image IS NULL THEN false ELSE true END AS mgtImageFlg
FROM
	(mg_template mgt left outer join hansoku_user us 
	on mgt.company_cd = us.company_cd and mgt.upd_user = us.ha_user_id)
/*BEGIN*/
WHERE
/*IF companyCd!=null*/mgt.company_cd = /*companyCd*/1/*END*/
/*IF schMgtName!=null*/AND mgt.mgt_name LIKE '%' || /*schMgtName*/'テスト' || '%'/*END*/
/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ ORDER BY mgt.reg_date ASC, mgt.mgt_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ ORDER BY mgt.reg_date DESC, mgt.mgt_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MGTNAME_ASC*/ ORDER BY mgt.mgt_name ASC, mgt.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MGTNAME_DESC*/ ORDER BY mgt.mgt_name DESC, mgt.reg_date DESC/*END*/
OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
