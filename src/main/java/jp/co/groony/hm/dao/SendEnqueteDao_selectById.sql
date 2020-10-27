SELECT
	*,
	GET_ITEM_NAME('0130000005'/* HmConst.HCD_SENQ_TARGET_KBN*/, senq_target_kbn) AS senqTargetKbnName,
	CASE
		WHEN senq_target_kokbn IS NOT NULL
			THEN GET_ITEM_NAME('0000000008'/* HmConst.HCD_KOKYAKU_KBN*/, senq_target_kokbn)
		WHEN senq_target_kokbn IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetKokbnName,
	CASE
		WHEN senq_target_tadd IS NOT NULL
			THEN GET_ITEM_NAME('0000000009'/* HmConst.HCD_TARGET_KBN*/, senq_target_tadd)
		WHEN senq_target_tadd IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetTaddName,
	CASE
		WHEN senq_target_sex IS NOT NULL
			THEN GET_ITEM_NAME('0000000006'/* HmConst.HCD_SEX_CD*/, senq_target_sex)
		WHEN senq_target_sex IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetSexName,
	CASE
		WHEN senq_target_area IS NOT NULL
			THEN GET_ITEM_NAME('0000000001'/* HmConst.HCD_AREA_CD*/, senq_target_area)
		WHEN senq_target_area IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetAreaName,
	CASE
		WHEN senq_target_job IS NOT NULL
			THEN GET_ITEM_NAME('0000000003'/* HmConst.HCD_JOB_CD*/, senq_target_job)
		WHEN senq_target_job IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetJobName,
	CASE
		WHEN senq_target_gene IS NOT NULL
			THEN GET_GENERATION_NAME(/*companyCd*/1, senq_target_gene)
		WHEN senq_target_gene IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetGeneName,
	CASE
		WHEN senq_target_kya_kanri_grp IS NOT NULL
			THEN ( SELECT kokyaku_group_name FROM kokyaku_kanri_group WHERE kokyaku_group_code = senq_target_kya_kanri_grp )
		WHEN senq_target_kya_kanri_grp IS NULL
			THEN '指定なし'
		ELSE NULL
	END AS senqTargetKyaKanriGrpName,
	GET_ITEM_NAME('0130000006'/* HmConst.HCD_SENQ_SEND_KBN*/, senq_send_kbn) AS senqSendKbnName,
	GET_ITEM_NAME('0130000003'/* HmConst.HCD_SENQ_SEND_STS*/, senq_send_status) AS senqSendStatusName
FROM
	send_enquete
WHERE
	company_cd = /*companyCd*/ AND enq_no = /*enqNo*/8
;