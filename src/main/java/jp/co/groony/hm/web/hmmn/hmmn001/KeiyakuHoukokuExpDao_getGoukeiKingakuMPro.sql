--ジョイントメールオプション(契約サービスのジョイントメール解約判断)
SELECT
	( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_BOX*/'10'  ) * CASE WHEN kh.co_mail_box_size  >= 2 THEN kh.co_mail_box_size - 1 ELSE 0 END			--ジョイントメールメールBOXサイズ
--	+ ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_APP*/'11'  ) * CASE WHEN kh.co_mail_app_cnt  >= 2 THEN kh.co_mail_app_cnt - 1 ELSE 0 END 			--ジョイントメールアプリケーション
	+ ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_APP*/'11'  ) * (kh.co_mail_app_cnt * 5)		--ジョイントメールアプリケーション使用料
	+ ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MAIL_FOLDER*/'12'  ) * CASE WHEN kh.co_mail_folder_cnt  >= 2 THEN kh.co_mail_folder_cnt - 1 ELSE 0 END 	--ジョイントメールフォルダ
	  AS option_price		
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
	
AND kh.kh_keiyaku_syubetu = '1'
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) < /*simeMeilPro*/'2008-08-15'/*END*/
ORDER BY kh.kh_syori_date DESC LIMIT 1 