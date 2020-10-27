SELECT
	'メルマガ追加配信(' ||  kh.co_mg_monthly_add_cnt  || ')' AS service_cat_name,
	kh.co_mg_monthly_add_cnt * ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN*/'18' ) AS service_price,
	'2' AS disp_order,
	kh.kh_syori_date,
	kh.kh_keiyaku_syubetu
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) < /*dispMonth*/'2008-06'/*END*/::text
AND kh.co_mg_monthly_add_cnt > 0

ORDER BY disp_order, kh_syori_date