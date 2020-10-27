--（売上仕様変更：主キー）
SELECT
/*IF cutSalHuNameSize>0*/CASE WHEN /*cutSalHuNameSize*/10 < CHAR_LENGTH( sal.sal_ha_user_name ) THEN SUBSTR( sal.sal_ha_user_name,1,/*cutSalHuNameSize*/10) || '...' ELSE sal.sal_ha_user_name END AS selCutHaUserNameDsp,/*END*/
/*IF cutKyaNameSize>0*/CASE WHEN /*cutKyaNameSize*/10 < CHAR_LENGTH( sal.sal_kya_name ) THEN SUBSTR( sal.sal_kya_name,1,/*cutKyaNameSize*/10) || '...' ELSE sal.sal_kya_name END AS selCutKyaNameDsp,/*END*/
--hu.ha_user_name AS salHaUserName,
--kya.kya_name AS salKyaName,
sal.*,
huop.ha_user_name AS salRegUserName
FROM
sales sal LEFT OUTER JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no
LEFT OUTER JOIN hansoku_user hu ON sal.company_cd = hu.company_cd AND sal.sal_ha_user_id = hu.ha_user_id
LEFT JOIN
  hansoku_user_of_period huop
ON
  sal.company_cd = huop.company_cd
  AND sal.reg_user = huop.ha_user_id
  AND sal.reg_date >= op_start_date
  AND sal.reg_date < op_end_date
WHERE
sal.company_cd = /*companyCd*/
AND sal.office_cd = /*officeCd*/
AND sal.sal_term_id = /*salTermId*/
AND sal.sales_no = /*salesNo*/
;