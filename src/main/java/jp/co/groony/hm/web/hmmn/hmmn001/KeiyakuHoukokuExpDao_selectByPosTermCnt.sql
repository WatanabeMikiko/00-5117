--最新店舗数変更契約報告
SELECT
	TO_CHAR( kh1.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd,		--処理日
kh1.*
FROM
keiyaku_houkoku kh1 
WHERE
kh1.company_cd = /*companyCd*/53/*END*/
AND kh1.co_pos_term_cnt = /*PosTermCnt*/3/*END*/
AND kh1.co_pos_term_cnt != 
 ( 
	SELECT
		CASE WHEN kh2.co_pos_term_cnt IS NOT NULL 
			THEN kh2.co_pos_term_cnt 
			ELSE 0 
		END
	FROM
		keiyaku_houkoku kh2
	WHERE
		kh2.company_cd = /*companyCd*/53/*END*/
	AND 
		kh2.kh_syori_date < kh1.kh_syori_date 
	ORDER BY 
		kh2.kh_syori_date DESC 
	LIMIT 1
 )
ORDER BY kh1.kh_syori_date DESC
LIMIT 1