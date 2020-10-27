--当月の契約報告全て取得
SELECT
CASE WHEN kh.co_app_accunt >= 10 
	THEN ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * 3 
		+ ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP*/'16'  ) * ( kh.co_app_accunt - 9 )
	ELSE ( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_APP_ACCUNT*/'9'  ) * (kh.co_app_accunt * 3) END AS co_app_accunt_price,				--アプリケーション利用アカウント使用料
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_GROUP*/'13'  ) * CASE WHEN kh.co_app_group THEN 1 ELSE 0 END AS co_app_group_price, 	--グループ企業用統合アプリケーション使用料
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD*/'14'  ) * kh.co_kokyaku_record_cnt AS co_kokyaku_record_price,		--顧客管理レコード使用料
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_BOX*/'10'  ) * CASE WHEN kh.co_mail_box_size  >= 2 THEN kh.co_mail_box_size - 1 ELSE 0 END AS co_mail_box_size_price,		--ジョイントメールメールBOXサイズ使用料
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_APP*/'11'  ) * CASE WHEN kh.co_mail_app_cnt  >= 2 THEN kh.co_mail_app_cnt - 1 ELSE 0 END AS co_mail_app_price,		--ジョイントメールアプリケーション使用料
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_FOLDER*/'12'  ) * CASE WHEN kh.co_mail_folder_cnt  >= 2 THEN kh.co_mail_folder_cnt - 1 ELSE 0 END AS co_mail_folder_price,	--ジョイントメールフォルダ使用料
	( SELECT 
		sc.service_price 
	  FROM 
		service_category sc 
	  WHERE 
		sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_TENPO_CNT*/'20'  ) * 
		CASE WHEN kh.co_tenpo_cnt  >= 2 
			THEN kh.co_tenpo_cnt - 1 
			ELSE 0 
		END AS co_tenpo_cnt_price,	--店舗使用料
	( SELECT 
		sc.service_price 
	  FROM 
		service_category sc 
	  WHERE 
		sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_POS_TERM_CNT*/'21'  ) * 
		CASE WHEN kh.co_pos_term_cnt  >= 2 
			THEN kh.co_pos_term_cnt - 1 
			ELSE 0 
		END AS co_pos_term_cnt_price,	--POS端末使用料
	*
FROM
keiyaku_houkoku kh
WHERE
TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) = /*dispMonth*/'2008-06'/*END*/::text
AND KH.COMPANY_CD = /*companyCd*/'53'/*END*/
ORDER BY kh.kh_syori_date --処理済日付の昇順で取得
