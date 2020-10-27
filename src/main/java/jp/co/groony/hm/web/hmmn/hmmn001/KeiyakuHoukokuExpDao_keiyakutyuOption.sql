--メルマガ購入数以外のオプション料金(15日締め)
SELECT
CASE WHEN kh.co_app_accunt >= 10 
	THEN ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * 3 
		+ ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP*/'16'  ) * ( kh.co_app_accunt - 9 )
	ELSE ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * (kh.co_app_accunt * 3) END AS co_app_accunt_price,				--アプリケーション利用アカウント使用料
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_GROUP*/'13'  ) * CASE WHEN kh.co_app_group THEN 1 ELSE 0 END AS co_app_group_price, 	--グループ企業用統合アプリケーション使用料
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD*/'14'  ) * kh.co_kokyaku_record_cnt AS co_kokyaku_record_price,		--顧客管理レコード使用料
	*
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/53/*END*/
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) < /*sime*/'2008-08-15'/*END*/::text
ORDER BY kh.kh_syori_date DESC LIMIT 1