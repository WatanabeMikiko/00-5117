--メルマガ追加購入数取得(当月以前で2回目以上の場合はさらに解約以降)
SELECT
	SUM ( kh.co_mg_kounyu_cnt )
FROM
	keiyaku_houkoku kh
WHERE
	kh.company_cd = /*companyCd*/35/*END*/
AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) < /*dispMonth*/'2008-09'/*END*/::text
/*IF kaiyakuDate != null*/AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) >  /*kaiyakuDate*/'2008-08-10'/*END*/::text/*END*/
AND kh.co_mg_kounyu_cnt > 0