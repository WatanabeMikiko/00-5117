SELECT 
	coalesce(null, '〒' || ko1.kya_post_no1 || ' ', '') || GET_ADDRESS(ko1.kya_add_cd, ko1.kya_address1, ko1.kya_address2) AS kyaAddressDsp,
	CASE 
		WHEN 35 < CHAR_LENGTH(GET_ADDRESS(ko1.kya_add_cd, ko1.kya_address1, ko1.kya_address2)) THEN
			coalesce(null, '〒' || ko1.kya_post_no1 || ' ', '') ||
			SUBSTR(GET_ADDRESS(ko1.kya_add_cd, ko1.kya_address1, ko1.kya_address2),1,35) || '...' 
		ELSE 
			coalesce(null, '〒' || ko1.kya_post_no1 || ' ', '') ||
			GET_ADDRESS(ko1.kya_add_cd, ko1.kya_address1, ko1.kya_address2) 
	END AS kyaCutAddressDsp,
	ko1.*
FROM
kokyaku ko1
/*IF mgDto.mgKyaKanriGrpCd != null*/ 
JOIN (  
		SELECT  
			kokyaku_cd  
		FROM  
			kokyaku_kanri_group_link
		WHERE  
			kokyaku_group_code = /*mgDto.mgKyaKanriGrpCd*/  
	) kyagrp ON ko1.kokyaku_cd = kyagrp.kokyaku_cd  
/*END*/
WHERE
ko1.company_cd = /*mgDto.companyCd*/1
AND ko1.mg_flg IS TRUE
AND ko1.kya_mail_address IS NOT NULL
/*IF mgDto.mgTargetKokbn!=null*/AND ko1.kya_kbn = /*mgDto.mgTargetKokbn*/'1'/*END*/
/*IF mgDto.mgTargetTadd!=null*/AND ko1.mak_kbn = /*mgDto.mgTargetTadd*/'1'/*END*/
/*IF mgDto.mgTargetSex!=null*/AND ko1.kya_sex = /*mgDto.mgTargetSex*/'1'/*END*/
/*IF mgDto.mgTargetArea!=null*/AND ko1.kya_add_cd = /*mgDto.mgTargetArea*/'1'/*END*/
/*IF mgDto.mgTargetJob!=null*/AND ko1.kya_syokugyo_cd = /*mgDto.mgTargetJob*/'1'/*END*/
/*IF mgDto.mgTargetGene!=null*/AND ko1.kya_nendai = /*mgDto.mgTargetGene*/'1'/*END*/
/*IF kokyakuCdList != null*/ AND ko1.kokyaku_cd IN /*kokyakuCdList*/(1)/*END*/
;
