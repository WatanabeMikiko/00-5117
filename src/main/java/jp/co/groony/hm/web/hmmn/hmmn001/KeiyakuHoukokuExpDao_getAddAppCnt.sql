SELECT
	--追加サービス数
COUNT(1)
FROM
	keiyaku_category ke1
WHERE
	ke1.company_cd = /*companyCd*/35/*END*/
AND ke1.service_cat_cd != /* HmConst.SERVICE_CAT_CD_KOKYAKU*/'6' --基本サービスの顧客管理排除
AND (ke1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1' AND ke1.syori_ymd < /*sime*/'2008-07-15'/*END*/::text) 
AND NOT EXISTS ( SELECT 1 FROM keiyaku_category ke2 WHERE ke2.service_cat_cd = ke1.service_cat_cd AND ke2.company_cd = ke1.company_cd AND ke2.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2' AND ke2.syori_ymd >= ke1.syori_ymd LIMIT 1 )
