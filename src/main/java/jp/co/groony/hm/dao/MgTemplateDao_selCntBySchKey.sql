SELECT
	count(mgt_no)
FROM
	mg_template
WHERE
/*IF companyCd!=null*/company_cd = /*companyCd*/1/*END*/
/*IF schMgtName!=null*/AND mgt_name LIKE '%' || /*schMgtName*/'mgtname1' || '%'/*END*/
;