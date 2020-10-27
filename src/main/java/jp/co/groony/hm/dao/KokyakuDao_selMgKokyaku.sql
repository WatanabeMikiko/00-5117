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
ko1.company_cd = /*mgDto.companyCd*/
AND ko1.mg_flg IS TRUE
AND ko1.kya_mail_address IS NOT NULL
/*IF mgDto.mgTargetKokbn!=null*/AND ko1.kya_kbn = /*mgDto.mgTargetKokbn*/'1'/*END*/
/*IF mgDto.mgTargetTadd!=null*/AND ko1.mak_kbn = /*mgDto.mgTargetTadd*/'1'/*END*/
/*IF mgDto.mgTargetSex!=null*/AND ko1.kya_sex = /*mgDto.mgTargetSex*/'1'/*END*/
/*IF mgDto.mgTargetArea!=null*/AND ko1.kya_add_cd = /*mgDto.mgTargetArea*/'1'/*END*/
/*IF mgDto.mgTargetJob!=null*/AND ko1.kya_syokugyo_cd = /*mgDto.mgTargetJob*/'1'/*END*/
/*IF mgDto.mgTargetGene!=null*/AND ko1.kya_nendai = /*mgDto.mgTargetGene*/'1'/*END*/
/*IF kokyakuCdList != null*/ AND ko1.kokyaku_cd IN /*kokyakuCdList*/(1)/*END*/
EXCEPT
(
SELECT
	coalesce(null, '〒' || ko2.kya_post_no1 || ' ', '') || GET_ADDRESS(ko2.kya_add_cd, ko2.kya_address1, ko2.kya_address2) AS kyaAddressDsp,
	CASE
		WHEN 35 < CHAR_LENGTH(GET_ADDRESS(ko2.kya_add_cd, ko2.kya_address1, ko2.kya_address2)) THEN
			coalesce(null, '〒' || ko2.kya_post_no1 || ' ', '') ||
			SUBSTR(GET_ADDRESS(ko2.kya_add_cd, ko2.kya_address1, ko2.kya_address2),1,35) || '...'
		ELSE
			coalesce(null, '〒' || ko2.kya_post_no1 || ' ', '') ||
			GET_ADDRESS(ko2.kya_add_cd, ko2.kya_address1, ko2.kya_address2)
	END AS kyaCutAddressDsp,
	ko2.*
FROM
(SELECT * FROM mg_exception WHERE mg_no = /*mgDto.mgNo*/28 and company_cd = /*mgDto.companyCd*/) mge INNER JOIN kokyaku ko2 ON mge.kokyaku_cd = ko2.kokyaku_cd
/*IF mgDto.mgKyaKanriGrpCd != null*/
JOIN (
		SELECT
			kokyaku_cd
		FROM
			kokyaku_kanri_group_link
		WHERE
			kokyaku_group_code = /*mgDto.mgKyaKanriGrpCd*/
	) kyagrp ON ko2.kokyaku_cd = kyagrp.kokyaku_cd
/*END*/
UNION
SELECT
	coalesce(null, '〒' || ko3.kya_post_no1 || ' ', '') || GET_ADDRESS(ko3.kya_add_cd, ko3.kya_address1, ko3.kya_address2) AS kyaAddressDsp,
	CASE
		WHEN 35 < CHAR_LENGTH(GET_ADDRESS(ko3.kya_add_cd, ko3.kya_address1, ko3.kya_address2)) THEN
			coalesce(null, '〒' || ko3.kya_post_no1 || ' ', '') ||
			SUBSTR(GET_ADDRESS(ko3.kya_add_cd, ko3.kya_address1, ko3.kya_address2),1,35) || '...'
		ELSE
			coalesce(null, '〒' || ko3.kya_post_no1 || ' ', '') ||
			GET_ADDRESS(ko3.kya_add_cd, ko3.kya_address1, ko3.kya_address2)
		END AS kyaCutAddressDsp,
	ko3.*
FROM
(SELECT * FROM mail_rejection_kokyaku WHERE mg_no = /*mgDto.mgNo*/28 and company_cd = /*mgDto.companyCd*/) mrej INNER JOIN kokyaku ko3 ON mrej.kokyaku_cd = ko3.kokyaku_cd
/*IF mgDto.mgKyaKanriGrpCd != null*/
JOIN (
		SELECT
			kokyaku_cd
		FROM
			kokyaku_kanri_group_link
		WHERE
			kokyaku_group_code = /*mgDto.mgKyaKanriGrpCd*/
	) kyagrp ON ko3.kokyaku_cd = kyagrp.kokyaku_cd
/*END*/
)
;
