SELECT
	count(1)
FROM
	(SELECT * FROM reply_answer WHERE enqq_no =/*enqqNo*/154) ra INNER JOIN reply_enquete re ON ra.reply_no = re.reply_no
WHERE
	re.company_cd = /*companyCd*/ AND re.rep_family =/*familyCd*/'1'
;