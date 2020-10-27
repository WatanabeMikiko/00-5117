SELECT
	*
FROM 
	keiyaku_houkoku
WHERE
	kh_cd = ( 
		select 
			max(kh_cd) 
		from 
			keiyaku_houkoku 
		where 
			company_cd = /*companyCd*/
		group by 
			company_cd 
		)
;