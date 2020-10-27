/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.SendMailDataDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 送信メールデータテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=SendMailDataDto.class)
public interface SendMailDataDao {

/*----------------------------------------------*/
/* create・drop									*/
/*----------------------------------------------*/
	/**
	 * 送信メール番号 会社別シーケンス作成
	 * @return
	 * @author ootsubo
	 */
	@Sql( "/*$query*/ ")
	public int createSmdNoSeq( String query );

	/**
	 * 送信メール番号 会社別シーケンス削除
	 * @return
	 * @author ootsubo
	 */
	@Sql( "/*$query*/ ")
	public int removeSmdNoSeq( String query );

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<SendMailDataDto> selectAll();

	/**
	 * 主キーにより検索
	 * @param companyCd
	 * @param smdNo
	 * @return
	 */
	@Arguments( { "company_cd", "smd_no" })
	public SendMailDataDto selectById(int companyCd, Integer smdNo);

	/**
	 * 送信メール番号シーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('send_mail_data_smd_no_seq') AS SEQ")
	public int getCurrvalSmdNoSeq();

	/**
	 * 主キーとメールアドレスによる件数検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"send_mail_data smd " +
				"JOIN mail_pro_folder mpf on smd.mpf_no = mpf.mpf_no " +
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
				") "
			)
	@Arguments({ "companyCd", "mpaNo", "smdToAdd" })
	public int selectCntByAddress( Integer companyCd, Integer mpaNo, String smdToAdd );

	/**
	 * 主キーとメールアドレスによる検索(指定件数)
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"smd.company_cd, " +
				"smd.smd_no, " +
				"smd.smd_send_date, " +
				"CASE " +
					"WHEN length(replace(smd.smd_subject, '&nbsp;', ' ')) > 45 " +
					"THEN substr(replace(smd.smd_subject, '&nbsp;', ' '), 0, 45 ) || '...' " +
					"ELSE replace(smd.smd_subject, '&nbsp;', ' ') " +
					"END as smdSubject, " +
				"smd.smd_subject as subjectFullLength, " +
				"smd.mpa_no, " +
				"smd.ha_user_id, " +
				"smd.smd_append_flg, " +
				"smd.smd_comment, " +
				"smd.smd_del_flg, " +
				"smd.reg_user, " +
				"smd.reg_date, " +
				"smd.upd_user, " +
				"smd.upd_date, " +
				"smd.mpf_no, " +
				"smd.mps_no, " +
				"smd.smd_comp_del_flg, " +
				"smd.smd_confirm_open_flg, " +
				"replace( smd.smd_comment, '\r\n', '<br/>' ) as smdCommentDisp, " +
				"mps.mps_name as mpsName, " +
				"mps.mps_color as mpsColor, " +
				"CASE " +
					"WHEN smd.smd_subject is null OR smd.smd_subject = '' " +
					"THEN false " +
					"ELSE true " +
					"END as subjectFlg, " +
				"hu.ha_user_name as haUserName, " +
				"CASE " +
					"WHEN mt.mt_address = /*smdToAdd*/ " +
					"THEN mt.mt_address " +
					"WHEN mc.mc_address = /*smdToAdd*/ " +
					"THEN mc.mc_address " +
					"WHEN mb.mb_address = /*smdToAdd*/ " +
					"THEN mb.mb_address " +
					"END as smdAdd, " +
				"CASE " +
					"WHEN mt.mt_address = /*smdToAdd*/ " +
					"THEN mt.mt_name " +
					"WHEN mc.mc_address = /*smdToAdd*/ " +
					"THEN mc.mc_name " +
					"WHEN mb.mb_address = /*smdToAdd*/ " +
					"THEN mb.mb_name " +
					"END as smdName " +
			"FROM " +
				"send_mail_data smd " +
				"LEFT OUTER JOIN mail_pro_stat mps on smd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on smd.company_cd = hu.company_cd and smd.ha_user_id = hu.ha_user_id " +
				"JOIN mail_pro_folder mpf on smd.mpf_no = mpf.mpf_no " +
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
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY smd.smd_send_date ASC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY mps_no ASC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY mps_no DESC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_ASC*/ ORDER BY smd.smd_append_flg ASC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_DESC*/ ORDER BY smd.smd_append_flg DESC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY smd.smd_subject ASC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY smd.smd_subject DESC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY smdName ASC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY smdName DESC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_ASC*/ ORDER BY smdAdd ASC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_DESC*/ ORDER BY smdAdd DESC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY haUserName ASC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY haUserName DESC, smd.smd_send_date DESC, smd_no DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "smdToAdd", "sortType", "dispCntFrom", "dispCnt" })
	public List<SendMailDataDto> selectByAddress( Integer companyCd, Integer mpaNo, String smdToAdd, String sortType, int dispCntFrom, int dispCnt );

	/**
	 * 送信メール番号最大値(カレント)を取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT "+
				"max(smd_no) "+
			"FROM "+
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments({ "companyCd" })
	public int selMaxSmdNo( Integer companyCd );

	/**
	 * 会社単位の件数を取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT "+
				"count(1) "+
			"FROM "+
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments({ "companyCd" })
	public int selCntOnCompany( Integer companyCd );

	/**
	 * アプリ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public List<SendMailDataDto> selectByMpaNo( Integer companyCd, Integer mpaNo );

	/**
	 * フォルダ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"AND " +
				"smd_comp_del_flg = false " +
			"ORDER BY " +
				"smd_send_date desc "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo" })
	public List<SendMailDataDto> selectByMpfNo( Integer companyCd, Integer mpaNo, Integer mpfNo );

	/**
	 * ジョイントメール状況による件数検索
	 * @param companyCd
	 * @param mpsNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mps_no = /*mpsNo*/ " +
				"AND " +
				"smd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpsNo" })
	public int selectCntByMps( Integer companyCd, Integer mpsNo );

	/**
	 * 画面から削除指示されたごみ箱内のメール情報取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd_comp_del_flg = true " +
				"AND " +
				"( " +
					"( smd_calc_del_flg = true ) " +
					"OR " +
					"( smd_calc_add_flg = false " +
					"AND " +
					"smd_calc_del_flg = false ) " +
				") " +
			"ORDER BY " +
				"smd_no asc "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public List<SendMailDataDto> selectCompDelMail( Integer companyCd, Integer mpaNo );

	/**
	 * ジョイントメールフォルダ内の件数検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @return
	 *
	 * 10/07/02 ootsubo ext3 ディレクトリ上限対応
	 * 10/07/10 2次対応済み
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
//				"AND " +
//				"smd_comp_del_flg = false " +
			"GROUP BY " +
				"company_cd,mpa_no,mpf_no"
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo" })
	public int selectCntByMpf( Integer companyCd, Integer mpaNo, Integer mpfNo );

	/**
	 * 会社コード・アプリ番号・フォルダ番号・格納フォルダ名で一覧取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"/*IF storageSendName == @jp.co.groony.hm.HmConst@SEND_MAIL_FOLDER_NAME*/AND ( smd_storage_send_name = /*storageSendName*/ OR smd_storage_send_name is null OR smd_storage_send_name = '' )/*END*/ " +
				"/*IF storageSendName != @jp.co.groony.hm.HmConst@SEND_MAIL_FOLDER_NAME*/AND smd_storage_send_name = /*storageSendName*//*END*/ " +
				"AND " +
				"smd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "storageSendName" })
	public List<SendMailDataDto> selectByStorageFolderNameOnMpf( Integer companyCd, Integer mpaNo, Integer mpfNo, String storageSendName );

	/**
	 * 送信番号シーケンスを取得する
	 */
	@Sql( "/*$query*/ ")
	public Integer getNextvalSendMailDataSmdNoSeq( String query );
	
	/**
	 * 使用ディスク容量計算対象(追加)の受信データを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"smd_comp_del_flg = false " +
				"AND " +
				"smd_calc_add_flg = false " +
				"AND " +
				"smd_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<SendMailDataDto> selectCalcAddTarget( Integer companyCd, Timestamp timestamp );
	
	/**
	 * 使用ディスク容量計算対象(削除)の受信データを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"smd_comp_del_flg = true " +
				"AND " +
				"smd_calc_add_flg = true " +
				"AND " +
				"smd_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<SendMailDataDto> selectCalcDelTarget( Integer companyCd, Timestamp timestamp );
	
	/**
	 * 使用ディスク容量計算対象(削除)の受信データを取得(件数のみ)
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF mpaNo != null*/AND mpa_no = /*mpaNo*//*END*/ " +
				"/*IF mpfNo != null*/AND mpf_no = /*mpfNo*//*END*/ " +
				"AND " +
				"smd_comp_del_flg = true " +
				"AND " +
				"smd_calc_add_flg = true " +
				"AND " +
				"smd_calc_del_flg = false "
			)
	@Arguments( {"companyCd", "mpaNo", "mpfNo"} )
	public int selectCalcDelTargetCnt( Integer companyCd, Integer mpaNo, Integer mpfNo );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SendMailDataDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SendMailDataDto dto);

	/**
	 * ユーザIDの更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @param haUserIdOld	変更前ユーザID
	 * @param updDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"send_mail_data " +
			"SET " +
				"ha_user_id = /*haUserId*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserIdOld*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haUserIdOld" })
	public int updateHaUserId( Integer companyCd, String haUserId, String haUserIdOld );

	/**
	 * 削除フラグの更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"send_mail_data " +
			"SET " +
				"smd_comp_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"/*IF mpfNo != null*/AND mpf_no = /*mpfNo*//*END*/ " +
				"/*IF smdNo != null*/AND smd_no = /*smdNo*//*END*/ " +
				"AND " +
				"smd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "smdNo" })
	public int updateCompDelFlg( Integer companyCd, Integer mpaNo, Integer mpfNo, Integer smdNo );

	/**
	 * 一覧画面 ajaxによる更新処理
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"send_mail_data " +
			"SET " +
				"mps_no = /*mpsNo*/, " +
				"ha_user_id = /*haUserId*/, " +
				"smd_comment = /*smdComment*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*timestamp*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd_no = /*smdNo*/ " +
				"AND " +
				"upd_date = /*targetDate*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "smdNo", "targetDate", "mpsNo", "haUserId", "smdComment", "updUser", "timestamp" })
	public int updateByAjax(
			Integer companyCd, Integer mpaNo, Integer smdNo, Timestamp targetDate,
			String mpsNo, String haUserId, String smdComment, String updUser, Timestamp timestamp );

	/**
	 * 一覧画面 ajaxによる更新処理（状況のみ）
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"send_mail_data " +
			"SET " +
				"mps_no = /*mpsNo*/, " +
				"ha_user_id = /*haUserId*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*timestamp*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd_no = /*smdNo*/ " +
				"AND " +
				"upd_date = /*targetDate*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "smdNo", "targetDate", "mpsNo", "haUserId", "updUser", "timestamp" })
	public int updateStatByAjax(
			Integer companyCd, Integer mpaNo, Integer smdNo, Timestamp targetDate,
			Integer mpsNo, String haUserId, String updUser, Timestamp timestamp );

	/**
	 * ファイル容量計算フラグ更新
	 * ※排他かけない
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"send_mail_data " +
			"SET " +
				"smd_calc_add_flg = /*smdCalcAddFlg*/, " +
				"smd_calc_del_flg = /*smdCalcDelFlg*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd_no = /*smdNo*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "smdNo", "smdCalcAddFlg", "smdCalcDelFlg" })
	public int updateDiscCalcStatus( 
			Integer companyCd, Integer mpaNo, Integer smdNo,
			boolean smdCalcAddFlg, boolean smdCalcDelFlg);
	
/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SendMailDataDto dto);

	/**
	 * 主キーによる削除
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"smd_no = /*smdNo*/ "
			)
	@Arguments({ "companyCd", "smdNo" })
	public int deleteById( Integer companyCd, Integer smdNo );

	/**
	 * 画面から削除指示されたごみ箱内のメール削除
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"send_mail_data " +
			"WHERE " +
				"smd_comp_del_flg = true "
			)
	public int deleteCompDelMail();
	
	/**
	 * 画面から削除指示されたごみ箱内のメール削除
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"send_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"smd_comp_del_flg = true " +
				"AND " +
				"( " +
					"( smd_calc_del_flg = true ) " +
					"OR " +
					"( smd_calc_add_flg = false " +
					"AND " +
					"smd_calc_del_flg = false ) " +
				") "
			)
	@Arguments({"companyCd", "mpaNo"})
	public int deleteCompDelMailByMpaNo( Integer companyCd, Integer mpaNo );
}
