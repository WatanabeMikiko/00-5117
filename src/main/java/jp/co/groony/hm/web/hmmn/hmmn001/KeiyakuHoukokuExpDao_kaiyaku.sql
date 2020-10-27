--解約
SELECT
	CASE WHEN kc1.service_cat_cd = /* HmConst.SERVICE_CAT_CD_PRO*/'5' THEN TRUE ELSE FALSE END AS meil_pro_flg,
	CASE WHEN kc1.service_cat_cd = /* HmConst.SERVICE_CAT_CD_POS*/'17'
		THEN TRUE 
		ELSE FALSE 
	END AS pos_flg,	--POS解約フラグ
	--解約した項目の購入日が今月の課金対象の締め日前の契約場合に料金を返す。
	CASE WHEN ( SELECT  kc2.syori_ymd FROM keiyaku_category kc2 WHERE kc2.company_cd = kc1.company_cd AND kc2.service_cat_cd = kc1.service_cat_cd AND kc2.kh_syori_date < kc1.kh_syori_date ORDER BY kc2.kh_syori_date DESC LIMIT 1 ) < /*sime*/'2008-06-15'/*END*/::text THEN kc1.service_price  END AS service_price,
	*
FROM
	keiyaku_category kc1
WHERE
	kc1.company_cd = /*companyCd*/35/*END*/
AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2' 
AND kc1.syori_ym = /*dispMonth*/'2008-06'/*END*/::text