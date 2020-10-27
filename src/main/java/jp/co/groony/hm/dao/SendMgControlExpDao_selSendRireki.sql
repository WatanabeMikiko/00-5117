SELECT
*
,GET_ITEM_NAME('0040000004'/* HmConst.HCD_SMC_SEND_STS*/, rireki.smc_send_status) AS smcSendStatusName
FROM
	(SELECT
		smm.mg_no,				--メルマガ番号
		smc.smg_no,				--配信メルマガ番号
		smc.kokyaku_cd,			--顧客コード
		smm.smg_send_datetime,	--メルマガ配信日時
		smc.smc_send_datetime,	--顧客配信日時
		smc.smc_send_status,	--配信ステータス
		/*IF cutSmgTitleSize!=0*/CASE WHEN /*cutSmgTitleSize*/10 < CHAR_LENGTH( smm.smg_title ) THEN SUBSTR( smm.smg_title,1,/*cutSmgTitleSize*/10) || '...' ELSE smm.smg_title END AS smgCutTitleDsp,/*END*/
		smm.smg_title			--配信メルマガタイトル(Subject)
	FROM
		send_mg_control smc JOIN send_mail_magazine smm ON smc.smg_no = smm.smg_no

	/*BEGIN*/
	WHERE
		smc.company_cd = /*companyCd*/ and smc.kokyaku_cd = /*kokyakuCd*/9000
	ORDER BY smm.smg_send_datetime DESC /*IF limit>0*/ LIMIT /*limit*/100/*END*/
	/*END*/) AS rireki

/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_ASC*/ORDER BY smg_send_datetime ,smg_title DESC, smg_no ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_DESC*/ORDER BY smg_send_datetime DESC ,smg_title ASC, smg_no DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_ASC*/ORDER BY smg_title ASC, smg_no ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_DESC*/ORDER BY smg_title DESC, smg_no DESC/*END*/