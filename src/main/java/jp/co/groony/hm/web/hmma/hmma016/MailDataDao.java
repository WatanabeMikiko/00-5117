/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * メールデータDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailDataDto.class)
public interface MailDataDao {
	
	/**
	 * 受信メールデータSELECT文
	 */
	public static final String RMD_SELECT = 
		"SELECT " +
			"rmd.company_cd as companyCd, " +
			"rmd.rmd_no as mdNo, " +
			"rmd.rmd_recept_date as mdDate, " +
			"CASE " + 
				"WHEN length(replace(rmd.rmd_subject, '&nbsp;', ' ')) > 45 " +
				"THEN substr(replace(rmd.rmd_subject, '&nbsp;', ' '), 0, 45 ) || '...' " +
				"ELSE replace(rmd.rmd_subject, '&nbsp;', ' ') " +
				"END as subject, " +
			"rmd.rmd_subject as subjectFullLength, " +
			"CASE " + 
				"WHEN rmd.rmd_subject is null OR rmd.rmd_subject = '' " +
				"THEN false " +
				"ELSE true " +
				"END as subjectFlg, " +
			"rmd.rmd_from_name as name, " +
			"rmd.rmd_from_add as address, " +
			"rmd.mpa_no as mpaNo, " +
			"rmd.mps_no as mpsNo, " +
			"mps.mps_name as mpsName, " +
			"mps.mps_color as mpsColor, " +
			"rmd.mpf_no as mpfNo, " +
			"rmd.ha_user_id as haUserId, " +
			"hu.ha_user_name as haUserName, " +
			"rmd.rmd_append_flg as appendFlg, " +
			"rmd.rmd_comment as comment, " +
			"replace( rmd.rmd_comment, '\r\n', '<br/>' ) as commentDisp, " +
			"rmd.rmd_del_flg as delFlg, " +
			"rmd.rmd_emg_flg as emgFlg, " +
			"rmd.rmd_uid as uid, " +
			"rmd.reg_user as regUser, " +
			"rmd.reg_date as regDate, " +
			"rmd.upd_user as updUser, " +
			"rmd.upd_date as timestamp, " +
			"false as smdFlg, " +
			"rmd.rmd_readed_flg as readedFlg, " +
			"mpf.mpf_name as mpfName, " +
			"rmd.rmd_confirm_open_flg as confirmOpenFlg, " +
			"rmd.rmd_confirm_open_status as confirmOpenStatus, " +
			"rmd.rmd_confirm_open_to_address as confirmOpenToAddress, " +
			"rmd.rmd_original_message_id as originalMessageId, " +
			"rmd.rmd_storage_recv_name as storageFolderName ";
	
	/**
	 * 送信メールデータSELECT文
	 */
	public static final String SMD_SELECT = 
		"SELECT " +
			"smd.company_cd as companyCd, " +
			"smd.smd_no as mdNo, " +
			"smd.smd_send_date as mdDate, " +
			"CASE " + 
				"WHEN length(replace(smd.smd_subject, '&nbsp;', ' ')) > 45 " +
				"THEN substr(replace(smd.smd_subject, '&nbsp;', ' '), 0, 45 ) || '...' " +
				"ELSE replace(smd.smd_subject, '&nbsp;', ' ') " +
				"END as subject, " +
			"smd.smd_subject as subjectFullLength, " +
			"CASE " + 
				"WHEN smd.smd_subject is null OR smd.smd_subject = '' " +
				"THEN false " +
				"ELSE true " +
				"END as subjectFlg, " +
			// 10/12/13 ootsubo ストアドの処理が重い為、サブクエリ(こっちの方がまし)に変更。
			// 宛先が複数件の場合は、一覧上ではSELECTされた先頭のものだけ表示するよう変更。
//			"get_mail_send_name(smd.company_cd, smd.smd_no) as name, " +
//			"get_mail_send_address(smd.company_cd, smd.smd_no) as address, " +
			"( select mt_name from mail_to mt where smd.company_cd = mt.company_cd and smd.smd_no = mt.smd_no offset 0 limit 1 ) as name, " +
			"( select mt_address from mail_to mt where smd.company_cd = mt.company_cd and smd.smd_no = mt.smd_no offset 0 limit 1 ) as address, " +
			"smd.mpa_no as mpaNo, " +
			"smd.mps_no as mpsNo, " +
			"mps.mps_name as mpsName, " +
			"mps.mps_color as mpsColor, " +
			"smd.mpf_no as mpfNo, " +
			"smd.ha_user_id as haUserId, " +
			"hu.ha_user_name as haUserName, " +
			"smd.smd_append_flg as appendFlg, " +
			"smd.smd_comment as comment, " +
			"replace( smd.smd_comment, '\r\n', '<br/>' ) as commentDisp, " +
			"smd.smd_del_flg as delFlg, " +
			"false as emgFlg, " +
			"null as uid, " +
			"smd.reg_user as regUser, " +
			"smd.reg_date as regDate, " +
			"smd.upd_user as updUser, " +
			"smd.upd_date as timestamp, " +
			"true as smdFlg, " +
			"false as readedFlg, " +
			"mpf.mpf_name as mpfName, " +
			"smd.smd_confirm_open_flg as confirmOpenFlg, " +
			"null as confirmOpenStatus, " +
			"null as confirmOpenToAddress, " +
			"null as originalMessageId, " +
			"smd.smd_storage_send_name as storageFolderName ";
	
	/**
	 * 受信・送信メールデータ共通ORDER BY句
	 */
	public static final String MD_ORDER_BY = 
		"/*BEGIN*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY mdDate ASC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY mpsNo ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY mpsNo DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_EMG_ASC*/ ORDER BY emgFlg ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_EMG_DESC*/ ORDER BY emgFlg DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_ASC*/ ORDER BY appendFlg ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_DESC*/ ORDER BY appendFlg DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY subject ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY subject DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY name ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY name DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_ASC*/ ORDER BY address ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_DESC*/ ORDER BY address DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY haUserName ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY haUserName DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*END*/ ";
		

	/**
	 * 受信メールデータ件数取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"receipt_mail_data rmd " +
			"WHERE " +
				"rmd.company_cd  = /*companyCd*/ " +
				"AND " +
				"rmd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd.mpf_no = /*mpfNo*/ " +
				"AND " +
				"rmd.rmd_comp_del_flg = false " +
				"/*$mpsNoCond*/ " +
				"/*IF rmdNoList != null*/AND rmd.rmd_no IN /*rmdNoList*/(1)/*END*/ " +
				"/*IF haUserId != null*/AND rmd.ha_user_id = /*haUserId*//*END*/ " +
				"/*IF searchTermSta != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) >= /*searchTermSta*//*END*/ " +
				"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) <= /*searchTermEnd*//*END*/ " +
				"/*IF appendFlg != null*/AND rmd.rmd_append_flg = /*appendFlg*//*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCond", "rmdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg"} )
	public int selectRmdCntByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCond, List<Integer> rmdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg );
	
	/**
	 * 画面入力された検索条件による受信メールデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			RMD_SELECT +
			"FROM " +
				"receipt_mail_data rmd " +
				"LEFT OUTER JOIN  mail_pro_stat mps on rmd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on rmd.company_cd = hu.company_cd and rmd.ha_user_id = hu.ha_user_id " +
				"JOIN mail_pro_folder mpf on rmd.mpf_no = mpf.mpf_no " +
			"WHERE " +
				"rmd.company_cd  = /*companyCd*/ " +
				"AND " +
				"rmd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd.mpf_no = /*mpfNo*/ " +
				"AND " +
				"rmd.rmd_comp_del_flg = false " +
				"/*$mpsNoCond*/ " +
				"/*IF rmdNoList != null*/AND rmd.rmd_no IN /*rmdNoList*/(1)/*END*/ " +
				"/*IF haUserId != null*/AND rmd.ha_user_id = /*haUserId*//*END*/ " +
				"/*IF searchTermSta != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) >= /*searchTermSta*//*END*/ " +
				"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) <= /*searchTermEnd*//*END*/ " +
				"/*IF appendFlg != null*/AND rmd.rmd_append_flg = /*appendFlg*//*END*/ " + 
			MD_ORDER_BY +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCond", "rmdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg", "sortType", "dispCntFrom", "dispCnt"} )
	public List<MailDataDto> selectRmdByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCond, List<Integer> rmdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd,
			Boolean appendFlg, String sortType, int dispCntFrom, int dispCnt );
	
	/**
	 * 送信メールデータ件数取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"send_mail_data smd " +
			"WHERE " +
				"smd.company_cd  = /*companyCd*/ " +
				"AND " +
				"smd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd.mpf_no = /*mpfNo*/ " +
				"AND " +
				"smd.smd_comp_del_flg = false " +
				"/*$mpsNoCond*/ " +
				"/*IF smdNoList != null*/AND smd.smd_no IN /*smdNoList*/(1)/*END*/ " +
				"/*IF haUserId != null*/AND smd.ha_user_id = /*haUserId*//*END*/ " +
				"/*IF searchTermSta != null*/AND DATE_TRUNC('day', smd.smd_send_date) >= /*searchTermSta*//*END*/ " +
				"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', smd.smd_send_date) <= /*searchTermEnd*//*END*/ " +
				"/*IF appendFlg != null*/AND smd.smd_append_flg = /*appendFlg*//*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCond", "smdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg"} )
	public int selectSmdCntByInputCond( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCond, List<Integer> smdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg );
	
	/**
	 * 画面入力された検索条件による送信メールデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			SMD_SELECT +
			"FROM " +
				"send_mail_data smd " +
				"LEFT OUTER JOIN mail_pro_stat mps on smd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on smd.company_cd = hu.company_cd and smd.ha_user_id = hu.ha_user_id " +
				"JOIN mail_pro_folder mpf on smd.mpf_no = mpf.mpf_no " +
			"WHERE " +
				"smd.company_cd  = /*companyCd*/ " +
				"AND " +
				"smd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd.mpf_no = /*mpfNo*/ " +
				"AND " +
				"smd.smd_comp_del_flg = false " +
				"/*$mpsNoCond*/ " +
				"/*IF smdNoList != null*/AND smd.smd_no IN /*smdNoList*/(1)/*END*/ " +
				"/*IF haUserId != null*/AND smd.ha_user_id = /*haUserId*//*END*/ " +
				"/*IF searchTermSta != null*/AND DATE_TRUNC('day', smd.smd_send_date) >= /*searchTermSta*//*END*/ " +
				"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', smd.smd_send_date) <= /*searchTermEnd*//*END*/ " +
				"/*IF appendFlg != null*/AND smd.smd_append_flg = /*appendFlg*//*END*/ " +
			MD_ORDER_BY +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCond", "smdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg", "sortType", "dispCntFrom", "dispCnt"} )
	public List<MailDataDto> selectSmdByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCond, List<Integer> smdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd,
			Boolean appendFlg, String sortType, int dispCntFrom, int dispCnt );
	
	/**
	 * 受信・送信メールデータ件数取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"sum(cnt) " +
			"FROM " +
				"( " +
					"( " +
						"SELECT " +
							"count(1) as cnt " +
						"FROM " +
							"receipt_mail_data rmd " +
							"LEFT OUTER JOIN mail_pro_stat mps on rmd.mps_no = mps.mps_no " +
						    "LEFT OUTER JOIN hansoku_user hu on rmd.company_cd = hu.company_cd and rmd.ha_user_id = hu.ha_user_id " +
							"JOIN mail_pro_folder mpf on rmd.mpf_no = mpf.mpf_no " +
						"WHERE " +
							"rmd.company_cd  = /*companyCd*/ " +
							"AND " +
							"rmd.mpa_no = /*mpaNo*/ " +
							"AND " +
							"rmd.mpf_no = /*mpfNo*/ " +
							"AND " +
							"rmd.rmd_comp_del_flg = false " +
							"/*$mpsNoCondRecv*/ " +
							"/*IF rmdNoList != null*/AND rmd.rmd_no IN /*rmdNoList*/(1)/*END*/ " +
							"/*IF haUserId != null*/AND rmd.ha_user_id = /*haUserId*//*END*/ " +
							"/*IF searchTermSta != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) >= /*searchTermSta*//*END*/ " +
							"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) <= /*searchTermEnd*//*END*/ " +
							"/*IF appendFlg != null*/AND rmd.rmd_append_flg = /*appendFlg*//*END*/ " +
					") " +
					"union all " +
					"( " +
						"SELECT " +
							"count(1) as cnt " +
						"FROM " +
							"send_mail_data smd " +
						"WHERE " +
							"smd.company_cd  = /*companyCd*/ " +
							"AND " +
							"smd.mpa_no = /*mpaNo*/ " +
							"AND " +
							"smd.mpf_no = /*mpfNo*/ " +
							"AND " +
							"smd.smd_comp_del_flg = false " +
							"/*$mpsNoCondSend*/ " +
							"/*IF smdNoList != null*/AND smd.smd_no IN /*smdNoList*/(1)/*END*/ " +
							"/*IF haUserId != null*/AND smd.ha_user_id = /*haUserId*//*END*/ " +
							"/*IF searchTermSta != null*/AND DATE_TRUNC('day', smd.smd_send_date) >= /*searchTermSta*//*END*/ " +
							"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', smd.smd_send_date) <= /*searchTermEnd*//*END*/ " +
							"/*IF appendFlg != null*/AND smd.smd_append_flg = /*appendFlg*//*END*/ " +
					") " +
				") mail_data "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCondRecv", "mpsNoCondSend", "rmdNoList", "smdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg"} )
	public int selectMdCntByInputCond( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCondRecv, String mpsNoCondSend, 
			List<Integer> rmdNoList, List<Integer> smdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg );
	
	/**
	 * 画面入力された検索条件による受信・送信メールデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"( " +
					"( " +
						RMD_SELECT +
						"FROM " +
							"receipt_mail_data rmd " +
							"LEFT OUTER JOIN mail_pro_stat mps on rmd.mps_no = mps.mps_no " +
						    "LEFT OUTER JOIN hansoku_user hu on rmd.company_cd = hu.company_cd and rmd.ha_user_id = hu.ha_user_id " +
							"JOIN mail_pro_folder mpf on rmd.mpf_no = mpf.mpf_no " +
						"WHERE " +
							"rmd.company_cd  = /*companyCd*/ " +
							"AND " +
							"rmd.mpa_no = /*mpaNo*/ " +
							"AND " +
							"rmd.mpf_no = /*mpfNo*/ " +
							"AND " +
							"rmd.rmd_comp_del_flg = false " +
							"/*$mpsNoCondRecv*/ " +
							"/*IF rmdNoList != null*/AND rmd.rmd_no IN /*rmdNoList*/(1)/*END*/ " +
							"/*IF haUserId != null*/AND rmd.ha_user_id = /*haUserId*//*END*/ " +
							"/*IF searchTermSta != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) >= /*searchTermSta*//*END*/ " +
							"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) <= /*searchTermEnd*//*END*/ " +
							"/*IF appendFlg != null*/AND rmd.rmd_append_flg = /*appendFlg*//*END*/ " +
					") " +
					"union all " +
					"( " +
						SMD_SELECT +
						"FROM " +
							"send_mail_data smd " +
							"LEFT OUTER JOIN mail_pro_stat mps on smd.mps_no = mps.mps_no " +
						    "LEFT OUTER JOIN hansoku_user hu on smd.company_cd = hu.company_cd and smd.ha_user_id = hu.ha_user_id " +
							"JOIN mail_pro_folder mpf on smd.mpf_no = mpf.mpf_no " +
						"WHERE " +
							"smd.company_cd  = /*companyCd*/ " +
							"AND " +
							"smd.mpa_no = /*mpaNo*/ " +
							"AND " +
							"smd.mpf_no = /*mpfNo*/ " +
							"AND " +
							"smd.smd_comp_del_flg = false " +
							"/*$mpsNoCondSend*/ " +
							"/*IF smdNoList != null*/AND smd.smd_no IN /*smdNoList*/(1)/*END*/ " +
							"/*IF haUserId != null*/AND smd.ha_user_id = /*haUserId*//*END*/ " +
							"/*IF searchTermSta != null*/AND DATE_TRUNC('day', smd.smd_send_date) >= /*searchTermSta*//*END*/ " +
							"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', smd.smd_send_date) <= /*searchTermEnd*//*END*/ " +
							"/*IF appendFlg != null*/AND smd.smd_append_flg = /*appendFlg*//*END*/ " +
					") " +
				") mail_data " +
			MD_ORDER_BY +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCondRecv", "mpsNoCondSend", "rmdNoList", "smdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg", "sortType", "dispCntFrom", "dispCnt"} )
	public List<MailDataDto> selectMdByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCondRecv, String mpsNoCondSend, List<Integer> rmdNoList, List<Integer> smdNoList, String haUserId, 
			Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg, String sortType, int dispCntFrom, int dispCnt );
	
	/**
	 * 受信メール番号よる受信メールデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			RMD_SELECT +
			"FROM " +
				"receipt_mail_data rmd " +
				"LEFT OUTER JOIN mail_pro_stat mps on rmd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on rmd.company_cd = hu.company_cd and rmd.ha_user_id = hu.ha_user_id " +
				"JOIN mail_pro_folder mpf on rmd.mpf_no = mpf.mpf_no " +
			"WHERE " +
				"rmd.company_cd  = /*companyCd*/ " +
				"AND " +
				"rmd.rmd_no = /*rmdNo*/ " 
			)
	@Arguments( {"companyCd", "rmdNo"} )
	public MailDataDto selectRmdByRmdNo	( Integer companyCd, Integer rmdNo );
	
	/**
	 * 送信メール番号よる送信メールデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			SMD_SELECT +
			"FROM " +
				"send_mail_data smd " +
				"LEFT OUTER JOIN mail_pro_stat mps on smd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on smd.company_cd = hu.company_cd and smd.ha_user_id = hu.ha_user_id " +
				"JOIN mail_pro_folder mpf on smd.mpf_no = mpf.mpf_no " +
			"WHERE " +
				"smd.company_cd  = /*companyCd*/ " +
				"AND " +
				"smd.smd_no = /*smdNo*/ " 
			)
	@Arguments( {"companyCd", "smdNo"} )
	public MailDataDto selectSmdBySmdNo	( Integer companyCd, Integer smdNo );
	
	/**
	 * 受信メール開封状況更新
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
			"SET " +
				"rmd_readed_flg = /*readedFlg*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_no = /*rmdNo*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "rmdNo", "readedFlg"} )
	public int updateRmdReaded( Integer companyCd, Integer mpaNo, Integer rmdNo, boolean readedFlg );
}
