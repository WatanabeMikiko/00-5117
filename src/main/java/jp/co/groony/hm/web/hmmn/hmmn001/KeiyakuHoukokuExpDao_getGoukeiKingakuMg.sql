--メルマガ追加購入数(購入月に課金)
SELECT
	( ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MG_HAISIN*/'15'  ) * SUM(kh.co_mg_kounyu_cnt) ) AS co_mg_cnt_price
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND kh.kh_keiyaku_syubetu = '1'		
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) = /*dispMonth*/'2008-08'/*END*/::text