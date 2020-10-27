--メルマガ購入数以外のオプション料金(15日締め)
SELECT
	( CASE WHEN kh.co_app_accunt >= 10 
		THEN ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * 3 
			+ ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP*/'16'  ) * ( kh.co_app_accunt - 9 )
		ELSE ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * kh.co_app_accunt END 		--アプリケーション利用アカウント使用料
	+ ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_GROUP*/'13'  ) * CASE WHEN kh.co_app_group THEN 1 ELSE 0 END 	--グループ企業用統合アプリケーション
	+ ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD*/'14'  ) * CASE WHEN kh.co_kokyaku_record_cnt >= 2 THEN kh.co_kokyaku_record_cnt - 1 ELSE 0 END	--顧客管理レコード
 	) AS option_price		
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND kh.kh_keiyaku_syubetu = '1'	 	
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) < /*sime*/'2008-08-15'/*END*/::text
ORDER BY kh.kh_syori_date DESC LIMIT 1