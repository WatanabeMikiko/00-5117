SELECT
	*
FROM
	reply_enquete
WHERE
company_cd = /*companyCd*/ AND enq_no = /*enqNo*/54/*END*/
/*IF schRepMail!=null*/AND rep_mail = /*schRepMail*/'aaa@bbb'/*END*/
/*IF schRepName!=null*/AND ((rep_name LIKE '%' || /*schRepName*/'太郎' || '%') OR (rep_nick LIKE '%' || /*schRepName*/'太郎' || '%'))/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY reg_date ASC/*END*/
--/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY reg_date DESC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
;