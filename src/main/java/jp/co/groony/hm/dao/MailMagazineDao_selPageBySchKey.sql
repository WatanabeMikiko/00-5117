SELECT
	mg.*,
	us.ha_user_name as upd_user_name,
	GET_ITEM_NAME('0040000002'/* HmConst.HCD_MG_TARGET_KBN*/, mg.mg_target_kbn) AS mgTargetKbnName
FROM
	mail_magazine mg left outer join hansoku_user us
	on mg.company_cd = us.company_cd and mg.upd_user = us.ha_user_id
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
	   ON mg.company_cd = u.company_cd
	  AND mg.upd_user = u.ha_user_id
/*END*/
WHERE
/*IF companyCd!=null*/mg.company_cd = /*companyCd*/1/*END*/
/*IF schMgName!=null*/AND mg.mg_name LIKE '%' || /*schMgName*/'mgname1' || '%'/*END*/
AND mg_send_grp = TRUE
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MGNAME_ASC*/ORDER BY mg.mg_name ASC, mg.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MGNAME_DESC*/ORDER BY mg.mg_name DESC, mg.reg_date ASC/*END*/
OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
;