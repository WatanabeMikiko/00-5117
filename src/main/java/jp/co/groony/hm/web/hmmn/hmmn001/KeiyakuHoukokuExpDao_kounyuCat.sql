--商品詳細(最新1件取得)
SELECT
	kc.service_cat_name,	--商品名
	kh.reg_date,			--契報告日
	kc.syori_ymd,			--処理日
	kc.service_price,		--料金
	kh.ta_eigyo_name,		--担当者名
	kh.kh_keiyaku_syubetu --契約種別
FROM
	keiyaku_category kc JOIN keiyaku_houkoku kh ON kc.kh_cd = kh.kh_cd
WHERE
	kc.company_cd = /*companyCd*/35/*END*/
AND kc.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1' 
AND kc.service_cat_cd =/*serviceCatCd*/'5'/*END*/
ORDER BY kc.kh_syori_date DESC LIMIT 1