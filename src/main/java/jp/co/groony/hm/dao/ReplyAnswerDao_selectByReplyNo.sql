SELECT
	ra.reply_no AS replyNo,
	ra.enqq_no AS enqqNo,
	ra.enq_no AS enqNo,
	ra.rep_oneq_aitem_no AS repOneqAitemNo,
	ra.rep_freeq_ans AS repFreeqAns,
	ra.reg_user AS regUser,
	ra.reg_date AS regDate,
	ra.upd_user AS updUser,
	ra.upd_date AS updDate,
	CASE
		WHEN ra.enqq_kbn IS NOT NULL THEN ra.enqq_kbn
		ELSE eqq.enqq_kbn
	END AS enqqKbn,
	eqq.enqq_text AS repEnqqText,
	eoa.aitem_text AS repAitemText
FROM
	((SELECT * FROM enq_question WHERE enq_no = /*enqNo*/72) eqq LEFT OUTER JOIN (SELECT * FROM reply_answer WHERE reply_no = /*replyNo*/138) ra ON ra.enqq_no = eqq.enqq_no)
	LEFT OUTER JOIN enq_oneq_ansitem eoa ON ra.rep_oneq_aitem_no = eoa.aitem_no
ORDER BY eqq.enqq_disp_order ASC
;