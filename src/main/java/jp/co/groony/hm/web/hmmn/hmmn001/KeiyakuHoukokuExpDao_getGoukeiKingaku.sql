SELECT
	--基本サービス
 SUM( ke1.service_price ) AS manth_goukei
FROM
	keiyaku_category ke1
	
LEFT JOIN	
	keiyaku_houkoku kh
ON ke1.kh_cd = kh.kh_cd	
	
WHERE
	ke1.company_cd = /*companyCd*/35/*END*/
AND	kh.kh_keiyaku_syubetu = '1'	
AND (ke1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1' AND ke1.syori_ymd < /*sime*/'2008-07-15'/*END*/::text) 
--契約日以降の解約を参照ＡＮＤ解約日が参照月以上なら課金対象のまま。
AND NOT EXISTS ( SELECT 1 FROM keiyaku_category ke2 WHERE ke2.service_cat_cd = ke1.service_cat_cd AND ke2.company_cd = ke1.company_cd AND ke2.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2' AND ke2.syori_ymd >= ke1.syori_ymd )
