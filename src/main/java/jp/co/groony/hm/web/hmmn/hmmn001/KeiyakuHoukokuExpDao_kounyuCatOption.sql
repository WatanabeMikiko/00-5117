--メルマガ購入数以外のオプション
SELECT
	kh.reg_date,														--契約報告日
	TO_CHAR( kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd,		--処理日
CASE WHEN kh.co_app_accunt >= 10 
	THEN ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * 3 
		+ ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP*/'16'  ) * ( kh.co_app_accunt - 9 )
	ELSE ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * kh.co_app_accunt END AS co_app_accunt_price,				--アプリケーション利用アカウント使用料	
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_BOX*/'10'  ) * kh.co_mail_box_size AS co_mail_box_size_price,						--ジョイントメールメールBOXサイズ使用料
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_APP*/'11'  ) * kh.co_mail_app_cnt AS co_mail_app_price,							--ジョイントメールアプリケーション数使用料
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_FOLDER*/'12'  ) * kh.co_mail_folder_cnt AS co_mail_folder_price,					--ジョイントメールフォルダ使用料
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_GROUP*/'13'  ) * CASE WHEN kh.co_app_group THEN 1 ELSE 0 END AS co_app_group_price, 	--グループ企業用統合アプリケーション使用料
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD*/'14'  ) * kh.co_kokyaku_record_cnt AS co_kokyaku_record_price,			--顧客管理レコード使用料
	kh.ta_eigyo_name	--担当者名
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/53/*END*/
ORDER BY kh.kh_syori_date DESC LIMIT 1