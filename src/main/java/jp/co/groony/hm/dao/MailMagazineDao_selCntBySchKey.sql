SELECT
	count(m.*)
FROM
	mail_magazine m
/*BEGIN*/
/*IF isLimitedDisplayKokyaku1*/
	INNER JOIN ( SELECT DISTINCT
	                    u2.company_cd
	                  , u2.ha_user_id
	               FROM hansoku_user u1
	              INNER JOIN tenpo_group_mapping m1
	                 ON m1.company_cd = u1.company_cd
	                AND m1.tenpo_group_no = u1.tenpo_group_no
	              INNER JOIN tenpo_group_mapping m2
	                 ON m2.company_cd = m1.company_cd
	                AND m2.office_cd = m1.office_cd
	              INNER JOIN hansoku_user u2
	                 ON u2.company_cd = m2.company_cd
	                AND u2.tenpo_group_no = m2.tenpo_group_no
	              INNER JOIN tenpo_group tg
	                 ON tg.company_cd = u2.company_cd
	                AND tg.tenpo_group_no = u2.tenpo_group_no
	              WHERE u1.company_cd = /*companyCd*/
	                AND u1.ha_user_id = /*haUserId*/
	                AND (tg.tenpo_group_kbn IS NULL OR tg.tenpo_group_kbn = '1')
	           ) u
	   ON m.company_cd = u.company_cd
	  AND m.upd_user = u.ha_user_id
/*END*/
WHERE
/*IF companyCd!=null*/m.company_cd = /*companyCd*/1/*END*/
/*IF schMgName!=null*/AND m.mg_name LIKE '%' || /*schMgName*/'mgname1' || '%'/*END*/
AND m.mg_send_grp = TRUE
/*END*/
;