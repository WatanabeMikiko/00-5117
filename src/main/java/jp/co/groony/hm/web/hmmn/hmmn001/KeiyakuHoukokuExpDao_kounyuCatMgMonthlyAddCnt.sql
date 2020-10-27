--メルマガ購入数詳細
SELECT
	kh.reg_date,																--契約報告日
	TO_CHAR( kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd,				--処理日
	kh.co_mg_monthly_add_cnt,														--メルマガ追加購入数
	( SELECT sc.service_price FROM service_category sc where sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN*/'18'  ) * kh.co_mg_monthly_add_cnt AS service_price,
	kh.ta_eigyo_name,
	kh.kh_keiyaku_syubetu
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND kh.co_mg_monthly_add_cnt > 0
ORDER BY kh.kh_syori_date DESC LIMIT 1