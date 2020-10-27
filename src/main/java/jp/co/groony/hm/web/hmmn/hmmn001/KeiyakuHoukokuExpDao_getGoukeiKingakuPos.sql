--POSオプション(契約サービスのPOS解約判断)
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
		END			--店舗数
	+ 
	( SELECT 
		sc.service_price 
	  FROM 
		service_category sc 
	  WHERE 
		sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_POS_TERM_CNT*/'11'  ) * 
		CASE WHEN kh.co_pos_term_cnt  >= 2 
			THEN kh.co_pos_term_cnt - 1 
			ELSE 0 
		END 			--POS端末数
	  AS option_price	
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND kh.kh_keiyaku_syubetu = '1'	
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) < /*simePos*/'2008-08-15'/*END*/
ORDER BY kh.kh_syori_date DESC LIMIT 1 