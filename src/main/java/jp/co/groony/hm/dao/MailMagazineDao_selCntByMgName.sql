SELECT
	count(*)
FROM
	mail_magazine
/*BEGIN*/
WHERE
/*IF companyCd!=null*/company_cd = /*companyCd*/1/*END*/
/*IF mgName!=null*/AND mg_name = /*mgName*/'mgname1'/*END*/
/*END*/
;