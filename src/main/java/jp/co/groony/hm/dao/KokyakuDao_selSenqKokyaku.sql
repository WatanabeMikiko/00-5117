SELECT 
	ko1.*
FROM
	kokyaku ko1 
	LEFT OUTER JOIN (SELECT * FROM send_enq_control WHERE enq_no = /*senqDto.enqNo*/89) sec ON ko1.kokyaku_cd = sec.kokyaku_cd
	/*IF senqDto.senqTargetKyaKanriGrp != null*/ 
	JOIN (  
			SELECT  
				kokyaku_cd  
			FROM  
				kokyaku_kanri_group_link  
			WHERE  
				kokyaku_group_code = /*senqDto.senqTargetKyaKanriGrp*/  
		) kyagrp ON ko1.kokyaku_cd = kyagrp.kokyaku_cd  
	/*END*/
WHERE
	ko1.company_cd = /*senqDto.companyCd*/1
	AND ko1.enq_flg IS TRUE
	AND ko1.kya_mail_address IS NOT NULL
	AND sec.kokyaku_cd IS NULL
	/*IF senqDto.senqTargetKokbn!=null*/AND ko1.kya_kbn = /*senqDto.senqTargetKokbn*/'1'/*END*/
	/*IF senqDto.senqTargetTadd!=null*/AND ko1.mak_kbn = /*senqDto.senqTargetTadd*/'1'/*END*/
	/*IF senqDto.senqTargetSex!=null*/AND ko1.kya_sex = /*senqDto.senqTargetSex*/'1'/*END*/
	/*IF senqDto.senqTargetArea!=null*/AND ko1.kya_add_cd = /*senqDto.senqTargetArea*/'1'/*END*/
	/*IF senqDto.senqTargetJob!=null*/AND ko1.kya_syokugyo_cd = /*senqDto.senqTargetJob*/'1'/*END*/
	/*IF senqDto.senqTargetGene!=null*/AND ko1.kya_nendai = /*senqDto.senqTargetGene*/'1'/*END*/
	/*IF kokyakuCdList != null*/ AND ko1.kokyaku_cd IN /*kokyakuCdList*/(1)/*END*/
EXCEPT
SELECT
	ko2.*
FROM
	(SELECT * FROM senq_exception WHERE enq_no = /*senqDto.enqNo*/89) see INNER JOIN kokyaku ko2 ON see.kokyaku_cd = ko2.kokyaku_cd
;
