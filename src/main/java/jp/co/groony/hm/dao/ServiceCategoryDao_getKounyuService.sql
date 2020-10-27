SELECT
	kos.service_cd,
	sc.service_cat_cd,
	sc.service_kbn,
	sc.service_cat_name,
	sc.service_price,
	min(kos.kos_syori_date) AS kos_syori_date,
	CASE WHEN (SELECT 
			kc.syori_ymd 
		FROM
			keiyaku_category kc
		WHERE
			kc.company_cd = /*companyCd*/35/*END*/
			AND kc.service_cat_cd = sm.service_cat_cd
			AND kc.ks_kbn = '1'		--契約のみ
			--閉め日を参照して料金表示かしないか返している。
		ORDER BY kc.kh_syori_date DESC LIMIT 1) < /*sime*/'2008-09-15'/*END*/ THEN TRUE ELSE FALSE END AS price_flg
FROM
	kounyu_service kos JOIN service_mapping sm ON kos.service_cd = sm.service_cd
	JOIN service_category sc ON sm.service_cat_cd = sc.service_cat_cd
WHERE
	kos.company_cd = /*companyCd*/35/*END*/
GROUP BY kos.service_cd,sc.service_cat_cd,sc.service_kbn,sc.service_cat_name,sc.service_price,sm.service_cat_cd

ORDER BY kos_syori_date,sc.service_cat_cd DESC