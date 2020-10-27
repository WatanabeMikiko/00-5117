--当月追加基本項目(当月に解約が無い項目のみ)
SELECT
	kc1.service_cat_name,
	CASE WHEN kc1.syori_ymd < /*sime*/'2008-06-15' THEN kc1.service_price ELSE 0 END AS service_price,
	'1' AS disp_order,
	kc1.kh_syori_date,
	kc1.kh_cd,
	kh.kh_keiyaku_syubetu
FROM
	keiyaku_category kc1
LEFT JOIN 
	keiyaku_houkoku kh
ON	
	kc1.company_cd = kh.company_cd
AND
	kc1.kh_cd = kh.kh_cd
	
WHERE
	kc1.company_cd = /*companyCd*/35/*END*/
AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1' 
AND kc1.syori_ym = /*dispMonth*/'2008-06'/*END*/::text
/*IF outSCateCdLis.size() != 0*/AND kc1.service_cat_cd NOT IN /*outSCateCdLis*/('5')/*END*/
UNION
--メルマガ配信追加購入数
SELECT
	'メルマガ配信追加購入数(' ||  kh.co_mg_kounyu_cnt  || ')' AS service_cat_name,
	kh.co_mg_kounyu_cnt * ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MG_HAISIN*/'15' ) AS service_price,
	'2' AS disp_order,
	kh.kh_syori_date,
	kh.kh_cd,
	kh.kh_keiyaku_syubetu
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) = /*dispMonth*/'2008-06'/*END*/::text
AND kh.co_mg_kounyu_cnt > 0

ORDER BY disp_order, kh_syori_date, kh_cd