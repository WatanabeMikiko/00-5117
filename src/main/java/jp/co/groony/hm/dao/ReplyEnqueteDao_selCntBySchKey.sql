SELECT
	count(*)
FROM
	reply_enquete
WHERE
company_cd = /*companyCd*/ AND enq_no = /*enqNo*/54/*END*/
/*IF schRepMail!=null*/AND rep_mail = /*schRepMail*/'aaa@bbb'/*END*/
/*IF schRepName!=null*/AND ((rep_name LIKE '%' || /*schRepName*/'太郎' || '%') OR (rep_nick LIKE '%' || /*schRepName*/'太郎' || '%'))/*END*/
;