SELECT
	smg.*,
	us.ha_user_name as upd_user_name,
	smg_delflg as preSmgDelflg,
	GET_ITEM_NAME('0000000011'/* HmConst.HCD_SEND_STATUS*/, smg_send_status) AS smgSendStatusName,
	GET_MGNAME(mg_no) AS smgMgName,
	CASE
		WHEN smg_send_status = '1' THEN true
		ELSE false
	END AS smg_send_status_plan,
	CASE
		WHEN smg_send_datetime IS NULL THEN TO_TIMESTAMP('19700101','YYYYMMDD')
		ELSE smg_send_datetime
	END AS smg_send_datetime_forsort
FROM
	send_mail_magazine smg left outer join hansoku_user us
	on smg.company_cd = us.company_cd and smg.upd_user = us.ha_user_id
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
	   ON smg.company_cd = u.company_cd
	  AND smg.upd_user = u.ha_user_id
/*END*/
WHERE
smg_delflg != true AND
/*IF companyCd!=null*/smg.company_cd = /*companyCd*/1/*END*/
/*IF mgNo!=null*/AND mg_no = /*mgNo*/2/*END*/
/*IF schSmgTitle!=null*/AND smg_title LIKE '%' || /*schSmgTitle*/'a' || '%'/*END*/
/*IF schSmgSendStatus!=null*/AND smg_send_status = /*schSmgSendStatus*/'1'/*END*/
/*IF schSmgSendDatetimeFrom!=null*/AND DATE_TRUNC('day', smg_send_datetime) >= /*schSmgSendDatetimeFrom*/'2008-01-01'/*END*/
/*IF schSmgSendDatetimeTo!=null*/AND DATE_TRUNC('day', smg_send_datetime) <= /*schSmgSendDatetimeTo*/'2008-12-01'/*END*/
/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_ASC*/ ORDER BY smg_send_datetime_forsort ASC, smg_title ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_DESC*/ ORDER BY smg_send_datetime_forsort DESC, smg_title ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_ASC*/ ORDER BY smg_title ASC, smg_send_datetime_forsort DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_DESC*/ ORDER BY smg_title DESC, smg_send_datetime_forsort DESC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
;