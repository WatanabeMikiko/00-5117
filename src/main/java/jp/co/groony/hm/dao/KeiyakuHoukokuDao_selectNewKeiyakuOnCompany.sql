SELECT
	count(1)
FROM 
	keiyaku_houkoku
/*BEGIN*/
WHERE
/*IF companyCd!=null*/company_cd = /*companyCd*/3/*END*/
/*IF khCd!=null*/AND kh_cd > /*khCd*/1/*END*/
/*END*/
;