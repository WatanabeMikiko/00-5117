SELECT
	( SELECT 
		sc.service_price 
	  FROM 
		service_category sc 
	  WHERE 
		sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_TENPO_CNT*/'10'  ) * 
		CASE WHEN kh.co_tenpo_cnt  >= 2 
			THEN kh.co_tenpo_cnt - 1 
			ELSE 0 
		END AS co_tenpo_cnt_price,		--店舗使用料
	( SELECT 
		sc.service_price 
	  FROM 
		service_category sc 
	  WHERE 
		sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_POS_TERM_CNT*/'11'  ) * 
		CASE WHEN kh.co_pos_term_cnt  >= 2 
			THEN kh.co_pos_term_cnt - 1 
			ELSE 0 
		END AS co_pos_term_cnt_price,	--POS端末使用料
	*
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) < /*dispMonth*/'2008-06'/*END*/
ORDER BY kh.kh_syori_date DESC LIMIT 1 