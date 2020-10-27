SELECT
	*
FROM 
	keiyaku_service
/*BEGIN*/
WHERE
/*IF companyCd!=null*/company_cd = /*companyCd*/3/*END*/
/*IF khCd!=null*/AND kh_cd = /*khCd*/1/*END*/
/*END*/