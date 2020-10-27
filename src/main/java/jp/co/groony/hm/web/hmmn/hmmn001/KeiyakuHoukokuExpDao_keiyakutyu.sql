--契約中アプリ
SELECT
	*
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
	AND kc1.syori_ym = /*dispMonth*/'2008-07'/*END*/::text
	/*IF outSCateCdLis.size() != 0*/AND kc1.service_cat_cd NOT IN /*outSCateCdLis*/('5')/*END*/
	AND NOT EXISTS ( SELECT 1 FROM keiyaku_category kc2 WHERE kc2.service_cat_cd = kc1.service_cat_cd AND kc2.company_cd = kc1.company_cd AND kc2.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2' AND kc2.syori_ym <= /*dispMonth*/'2008-07'/*END*/::text AND kc2.syori_ymd >= kc1.syori_ymd ) 

ORDER BY kc1.kh_syori_date,kc1.kh_cd	