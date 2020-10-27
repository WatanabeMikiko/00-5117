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
 * メール基本データDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailStdDataDto.class)
public interface MailStdDataDao {
	
	/**
	 * 受信メールデータSELECT文
	 */
	public static final String RMD_SELECT = 
		"SELECT " +
			"rmd.company_cd as companyCd, " +
			"rmd.rmd_no as mdNo, " +
			"rmd.rmd_recept_date as mdDate, " +
			"rmd.rmd_subject as subject, " +
			"rmd.rmd_from_name as name, " +
			"rmd.mps_no as mpsNo, " +
			"hu.ha_user_name as haUserName, " +
			"false as smdFlg ";
	
	/**
	 * 送信メールデータSELECT文
	 */
	public static final String SMD_SELECT = 
		"SELECT " +
			"smd.company_cd as companyCd, " +
			"smd.smd_no as mdNo, " +
			"smd.smd_send_date as mdDate, " +
			"smd.smd_subject as subject, " +
			"get_mail_send_name(smd.company_cd, smd.smd_no) as name, " +
			"smd.mps_no as mpsNo, " +
			"hu.ha_user_name as haUserName, " +
			"true as smdFlg ";
	
	/**
	 * 受信・送信メールデータ共通ORDER BY句
	 */
	public static final String MD_ORDER_BY = 
		"/*BEGIN*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY mdDate ASC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY mpsNo ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY mpsNo DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY subject ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY subject DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY name ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY name DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY haUserName ASC, mdDate DESC, mdNo DESC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY haUserName DESC, mdDate DESC, mdNo DESC /*END*/" +
		"/*END*/ ";
	
	/**
	 * 画面入力された検索条件による受信メールデータ取得(コードのみ)
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"rmd.rmd_no as mdNo, " +
				"false as smdFlg " +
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
				"/*$mpsNoCond*/ " +
				"/*IF rmdNoList != null*/AND rmd.rmd_no IN /*rmdNoList*/(1)/*END*/ " +
				"/*IF haUserId != null*/AND rmd.ha_user_id = /*haUserId*//*END*/ " +
				"/*IF searchTermSta != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) >= /*searchTermSta*//*END*/ " +
				"/*IF searchTermEnd != null*/AND DATE_TRUNC('day', rmd.rmd_recept_date) <= /*searchTermEnd*//*END*/ " +
				"/*IF appendFlg != null*/AND rmd.rmd_append_flg = /*appendFlg*//*END*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY rmd.rmd_recept_date ASC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY rmd.mps_no ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY rmd.mps_no DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY rmd.rmd_subject ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY rmd.rmd_subject DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY rmd.rmd_from_name ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY rmd.rmd_from_name DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY hu.ha_user_name ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY hu.ha_user_name DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispFrom > -1*/OFFSET /*dispFrom*/ LIMIT 1/*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCond", "rmdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg", "sortType", "dispFrom"} )
	public MailStdDataDto selectRmdNoByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCond, List<Integer> rmdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg, String sortType, int dispFrom );
	
	/**
	 * 画面入力された検索条件による送信メールデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"smd.smd_no as mdNo, " +
				"true as smdFlg, " +
				"get_mail_send_name(smd.company_cd, smd.smd_no) as name " +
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
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY smd.smd_send_date ASC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY smd.mps_no ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY smd.mps_no DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY smd.smd_subject ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY smd.smd_subject DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY name ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY name DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY hu.ha_user_name ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY hu.ha_user_name DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispFrom > -1*/OFFSET /*dispFrom*/ LIMIT 1/*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCond", "smdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg", "sortType", "dispFrom"} )
	public MailStdDataDto selectSmdNoByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCond, List<Integer> smdNoList, String haUserId, Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg, String sortType, int dispFrom );
	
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
			"/*IF dispFrom > -1*/OFFSET /*dispFrom*/ LIMIT 1/*END*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo", "mpsNoCondRecv", "mpsNoCondSend", "rmdNoList", "smdNoList", "haUserId", "searchTermSta", "searchTermEnd", "appendFlg", "sortType", "dispFrom"} )
	public MailStdDataDto selectMdNoByInputCond
	( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpsNoCondRecv, String mpsNoCondSend, List<Integer> rmdNoList, List<Integer> smdNoList, String haUserId, 
			Timestamp searchTermSta, Timestamp searchTermEnd, Boolean appendFlg, String sortType, int dispFrom );
	
	/**
	 * 主キーとメールアドレスによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"rmd.rmd_no as mdNo, " +
				"false as smdFlg " +
			"FROM " +
				"receipt_mail_data rmd " +
				"LEFT OUTER JOIN mail_pro_stat mps on rmd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on rmd.company_cd = hu.company_cd and rmd.ha_user_id = hu.ha_user_id " +
				"JOIN mail_pro_folder mpf on rmd.mpf_no = mpf.mpf_no " +
			"WHERE " +
				"rmd.company_cd = /*companyCd*/ " +
				"AND " +
				"rmd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd.rmd_from_add = /*rmdFromAdd*/ " +
				"AND " +
				"rmd.rmd_comp_del_flg = false " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY rmd.rmd_recept_date ASC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY rmd.mps_no ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY rmd.mps_no DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY rmd.rmd_subject ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY rmd.rmd_subject DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY rmd.rmd_from_name ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY rmd.rmd_from_name DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY haUserName ASC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY haUserName DESC, rmd.rmd_recept_date DESC, mdNo DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispFrom > -1*/OFFSET /*dispFrom*/ LIMIT 1/*END*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "rmdFromAdd", "sortType", "dispFrom" } )
	public MailStdDataDto selectRmdByAddress( Integer companyCd, Integer mpaNo, String rmdFromAdd, String sortType, int dispFrom );
	
	/**
	 * 主キーとメールアドレスによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"smd.smd_no as mdNo, " +
				"true as smdFlg, " +
				"get_mail_send_name(smd.company_cd, smd.smd_no) as name " +
			"FROM " +
				"send_mail_data smd " +
				"LEFT OUTER JOIN mail_to mt ON smd.company_cd = mt.company_cd AND smd.smd_no = mt.smd_no " +
				"LEFT OUTER JOIN mail_cc mc ON smd.company_cd = mc.company_cd AND smd.smd_no = mc.smd_no " +
				"LEFT OUTER JOIN mail_bcc mb ON smd.company_cd = mb.company_cd AND smd.smd_no = mb.smd_no " +
			"WHERE " +
				"smd.company_cd = /*companyCd*/ " +
				"AND " +
				"smd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd.smd_comp_del_flg = false " +
				"AND " +
				"( " +
					"mt.mt_address = /*smdToAdd*/ " +
					"OR " +
					"mc.mc_address = /*smdToAdd*/ " +
					"OR " +
					"mb.mb_address = /*smdToAdd*/ " +
				") " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY smd.smd_send_date ASC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY smd.smd_subject ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY smd.smd_subject DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY name ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY name DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY haUserName ASC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY haUserName DESC, smd.smd_send_date DESC, mdNo DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispFrom > -1*/OFFSET /*dispFrom*/ LIMIT 1/*END*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "smdToAdd", "sortType", "dispFrom" } )
	public MailStdDataDto selectSmdByAddress( Integer companyCd, Integer mpaNo, String smdToAdd, String sortType, int dispFrom );
}
