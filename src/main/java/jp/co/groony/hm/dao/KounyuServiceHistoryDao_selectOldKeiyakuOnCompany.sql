SELECT
	*
FROM 
	kounyu_service_history
WHERE
	kh_cd = ( 
		select 
			max(kh_cd) 
		from 
			kounyu_service_history 
		where 
			kh_cd < /*khCd*/
			and
			company_cd = /*companyCd*/
		group by 
			company_cd 
		)
;