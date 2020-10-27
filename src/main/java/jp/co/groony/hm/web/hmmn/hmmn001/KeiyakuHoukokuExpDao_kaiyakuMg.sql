--メルマガ最新解約日取得
SELECT
	ke.syori_ymd
FROM
	keiyaku_category ke
WHERE ke.company_cd = /*companyCd*/35/*END*/
AND ke.syori_ym < /*dispMonth*/'2008-09'/*END*/::text
AND ke.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MM*/'1'
AND ke.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2' 
ORDER BY ke.kh_syori_date DESC LIMIT 1