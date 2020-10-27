SELECT
	*,
	CASE 
		WHEN ((psm_point_use_term_from IS NOT NULL) AND (psm_point_use_term_from <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= psm_point_use_term_to))
			THEN true
		ELSE false
	END AS InPointUseTermFlg
FROM
	pos_system_manage
WHERE
	company_cd = /*companyCd*/
;