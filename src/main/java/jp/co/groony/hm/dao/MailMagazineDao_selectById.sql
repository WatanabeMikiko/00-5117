select
	mg.*,
	GET_ITEM_NAME('0040000002'/* HmConst.HCD_MG_TARGET_KBN*/, mg.mg_target_kbn) AS mgTargetKbnName,
	GET_ITEM_NAME('0040000005'/* HmConst.HCD_MG_RD_SETUP_STS*/, mg.mg_rd_setup_sts) AS mgRdSetupStsName,
	CASE
		WHEN mg.mg_target_kokbn IS NOT NULL
			THEN GET_ITEM_NAME('0000000008'/* HmConst.HCD_KOKYAKU_KBN*/, mg.mg_target_kokbn)
		WHEN mg.mg_target_kokbn IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS mgTargetKokbnName,
	CASE
		WHEN mg.mg_target_tadd IS NOT NULL
			THEN GET_ITEM_NAME('0000000009'/* HmConst.HCD_TARGET_KBN*/, mg.mg_target_tadd)
		WHEN mg.mg_target_tadd IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS mgTargetTaddName,
	CASE
		WHEN mg.mg_target_sex IS NOT NULL
			THEN GET_ITEM_NAME('0000000006'/* HmConst.HCD_SEX_CD*/, mg.mg_target_sex)
		WHEN mg.mg_target_sex IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS mgTargetSexName,
	CASE
		WHEN mg.mg_target_area IS NOT NULL
			THEN GET_ITEM_NAME('0000000001'/* HmConst.HCD_AREA_CD*/, mg.mg_target_area)
		WHEN mg.mg_target_area IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS mgTargetAreaName,
	CASE
		WHEN mg.mg_target_job IS NOT NULL
			THEN GET_ITEM_NAME('0000000003'/* HmConst.HCD_JOB_CD*/, mg.mg_target_job)
		WHEN mg.mg_target_job IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS mgTargetJobName,
	CASE
		WHEN mg.mg_target_gene IS NOT NULL
			THEN GET_GENERATION_NAME(/*companyCd*/1, mg.mg_target_gene)
		WHEN mg.mg_target_gene IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS mgTargetGeneName
from
	mail_magazine mg
where
	mg.company_cd = /*companyCd*/ and mg.mg_no = /*mgNo*/44
;