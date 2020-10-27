--POS解約日付取得
SELECT 
	CASE WHEN  ke.ks_kbn = '2' 
		THEN ke.syori_ymd 
		ELSE /*sime*/'2008-05-15'/*END*/::text 
	END 
FROM 
	keiyaku_category ke 
WHERE 
	ke.company_cd = /*companyCd*/54/*END*/
AND 
	ke.service_cat_cd = /* HmConst.SERVICE_CAT_CD_POS*/'5' 
AND 
	ke.syori_ym = /*dispMonth*/'2008-05'/*END*/::text 
AND 
	ke.syori_ymd < /*sime*/'2008-05-15'/*END*/::text 
ORDER BY ke.kh_syori_date DESC LIMIT 1 