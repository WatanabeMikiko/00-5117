SELECT
	*
FROM
	keiyaku_houkoku
/*BEGIN*/
WHERE
	kh_cd = (
		select
			max(kh_cd)
		from
			keiyaku_houkoku
		where
			/*IF khCondition != null*//*$khCondition*//*END*/
			/*IF khSagyoKakunin != null*/and kh_sagyo_kakunin = /*khSagyoKakunin*//*END*/
			/*IF khKeiriKakunin != null*/and kh_keiri_kakunin = /*khKeiriKakunin*//*END*/
			/*IF companyCd != null*/and company_cd = /*companyCd*//*END*/
		group by
			company_cd
		)
/*END*/
;