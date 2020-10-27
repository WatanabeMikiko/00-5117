SELECT
	*,
	GET_ITEM_NAME('0000000006'/* HmConst.HCD_SEX_CD*/, rep_sex) AS repSexName,
	GET_ITEM_NAME('0000000003'/* HmConst.HCD_JOB_CD*/, rep_job) AS repJobName,
	GET_ITEM_NAME('0000000001'/* HmConst.HCD_AREA_CD*/, rep_add_cd) AS repAddCdName,
	GET_ITEM_NAME('0000000012'/* HmConst.HCD_INCOME_KBN*/, rep_nensyu) AS repNensyuName,
	GET_ITEM_NAME('0000000036'/* HmConst.HCD_FAMILY_STRUCT*/, rep_family) AS repFamilyName,
	GET_GENERATION_NAME(/*companyCd*/1, rep_age) AS repAgeName
FROM
	reply_enquete
WHERE
	company_cd = /*companyCd*/ AND reply_no = /*replyNo*/'9'
;