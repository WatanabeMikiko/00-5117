/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ReceiptMailDataDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 受信メールデータテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=ReceiptMailDataDto.class)
public interface ReceiptMailDataDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<ReceiptMailDataDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param rmdNo
	 * @return
	 */
	@Arguments( { "company_cd", "rmd_no" })
	public ReceiptMailDataDto selectById(int companyCd, Integer rmdNo);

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
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mps_no = /*mpsNo*/ " +
				"AND " +
				"rmd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpsNo" })
	public int selectCntByMps( Integer companyCd, Integer mpsNo );

	/**
	 * 受信メール番号最大値(カレント)を取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT "+
				"max(rmd_no) "+
			"FROM "+
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments({ "companyCd" })
	public int selMaxRmdNo( Integer companyCd );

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
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_from_add = /*rmdFromAdd*/ " +
				"AND " +
				"rmd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "rmdFromAdd" })
	public int selectCntByAddress( Integer companyCd, Integer mpaNo, String rmdFromAdd );

	/**
	 * 主キーとメールアドレスによる検索(指定件数)
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"rmd.company_cd, " +
				"rmd.rmd_no, " +
				"rmd.rmd_recept_date, " +
				"CASE " +
					"WHEN length(replace(rmd.rmd_subject, '&nbsp;', ' ')) > 45 " +
					"THEN substr(replace(rmd.rmd_subject, '&nbsp;', ' '), 0, 45 ) || '...' " +
					"ELSE replace(rmd.rmd_subject, '&nbsp;', ' ') " +
					"END as rmdSubject, " +
				"rmd.rmd_subject as subjectFullLength, " +
				"rmd.rmd_from_name, " +
				"rmd.rmd_from_add, " +
				"rmd.mpa_no, " +
				"rmd.mps_no, " +
				"rmd.mpf_no, " +
				"rmd.ha_user_id, " +
				"rmd.rmd_append_flg, " +
				"rmd.rmd_comment, " +
				"rmd.rmd_del_flg, " +
				"rmd.rmd_emg_flg, " +
				"rmd.reg_user, " +
				"rmd.reg_date, " +
				"rmd.upd_user, " +
				"rmd.upd_date, " +
				"rmd.rmd_uid, " +
				"rmd.rmd_readed_flg, " +
				"rmd.rmd_comp_del_flg, " +
				"rmd.rmd_confirm_open_flg, " +
				"rmd.rmd_confirm_open_status, " +
				"rmd.rmd_confirm_open_to_address, " +
				"rmd.rmd_original_message_id, " +
				"replace( rmd.rmd_comment, '\r\n', '<br/>' ) as rmdCommentDisp, " +
				"mps.mps_name as mpsName, " +
				"mps.mps_color as mpsColor, " +
				"CASE " +
					"WHEN rmd.rmd_subject is null OR rmd.rmd_subject = '' " +
					"THEN false " +
					"ELSE true " +
					"END as subjectFlg, " +
				"hu.ha_user_name as haUserName " +
			"FROM " +
				"receipt_mail_data rmd " +
				"LEFT OUTER JOIN mail_pro_stat mps on rmd.mps_no = mps.mps_no " +
			    "LEFT OUTER JOIN hansoku_user hu on rmd.company_cd = hu.company_cd and rmd.ha_user_id = hu.ha_user_id " +
			"WHERE " +
				"rmd.company_cd = /*companyCd*/ " +
				"AND " +
				"rmd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd.rmd_from_add = /*rmdFromAdd*/ " +
				"AND " +
				"rmd.rmd_comp_del_flg = false " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY rmd.rmd_recept_date ASC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ ORDER BY rmd.mps_no ASC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ ORDER BY rmd.mps_no DESC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_ASC*/ ORDER BY rmd.rmd_append_flg ASC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_DESC*/ ORDER BY rmd.rmd_append_flg DESC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY rmd.rmd_subject ASC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY rmd.rmd_subject DESC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY rmd.rmd_from_name ASC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY rmd.rmd_from_name DESC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_ASC*/ ORDER BY rmd.rmd_from_add ASC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_DESC*/ ORDER BY rmd.rmd_from_add DESC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_ASC*/ ORDER BY haUserName ASC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_HAUSER_DESC*/ ORDER BY haUserName DESC, rmd.rmd_recept_date DESC, rmd.rmd_no DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "rmdFromAdd", "sortType", "dispCntFrom", "dispCnt" })
	public List<ReceiptMailDataDto> selectByAddress( Integer companyCd, Integer mpaNo, String rmdFromAdd, String sortType, int dispCntFrom, int dispCnt );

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
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public List<ReceiptMailDataDto> selectByMpaNo( Integer companyCd, Integer mpaNo );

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
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"AND " +
				"rmd_comp_del_flg = false " +
			"ORDER BY " +
				"rmd_recept_date desc "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo" })
	public List<ReceiptMailDataDto> selectByMpfNo( Integer companyCd, Integer mpaNo, Integer mpfNo );

	/**
	 * 画面から削除指示されたごみ箱内のメール情報取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_comp_del_flg = true " +
				"AND " +
				"rmd_cleared_flg = false " +
				"AND " +
				"( " +
					"( rmd_calc_del_flg = true ) " +
					"OR " +
					"( rmd_calc_add_flg = false " +
					"AND " +
					"rmd_calc_del_flg = false ) " +
				") " +
			"ORDER BY " +
				"rmd_no asc "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public List<ReceiptMailDataDto> selectCompDelMail( Integer companyCd, Integer mpaNo );

	/**
	 * ガジェット表示対象の新着メールリストを取得
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @param dispLimit
	 * @return
	 */
	@Sql(
			"SELECT " +
				"rmd.*, " +
				"CASE " +
					"WHEN length(replace(rmd.rmd_subject, '&nbsp;', ' ')) > 45 " +
					"THEN substr(replace(rmd.rmd_subject, '&nbsp;', ' '), 0, 45 ) || '...' " +
					"ELSE replace(rmd.rmd_subject, '&nbsp;', ' ') " +
					"END as rmdSubject " +
			"FROM " +
				"receipt_mail_data rmd " +
			"WHERE " +
				"rmd.company_cd = /*companyCd*/ " +
				"AND " +
				"rmd.mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd.mpf_no = /*mpfNo*/ " +
			"ORDER BY " +
				"rmd.rmd_recept_date desc " +
			"OFFSET 0 LIMIT /*dispLimit*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "dispLimit" })
	public List<ReceiptMailDataDto> selectGadgetDispRmd( Integer companyCd, Integer mpaNo, Integer mpfNo, Integer dispLimit );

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
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
//				"AND " +
//				"rmd_comp_del_flg = false " +
			"GROUP BY " +
				"company_cd, mpa_no, mpf_no"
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
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"/*IF storageRecvName == @jp.co.groony.hm.HmConst@RECV_MAIL_FOLDER_NAME*/AND ( rmd_storage_recv_name = /*storageRecvName*/ OR rmd_storage_recv_name is null OR rmd_storage_recv_name = '' )/*END*/ " +
				"/*IF storageRecvName != @jp.co.groony.hm.HmConst@RECV_MAIL_FOLDER_NAME*/AND rmd_storage_recv_name = /*storageRecvName*//*END*/ " +
				"AND " +
				"rmd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "storageRecvName" })
	public List<ReceiptMailDataDto> selectByStorageFolderNameOnMpf( Integer companyCd, Integer mpaNo, Integer mpfNo, String storageRecvName );

	/**
	 * UIDによる検索(件数のみ取得)
	 * @param rmdUid
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"rmd_uid = /*rmdUid*/ "
			)
	@Arguments( {"companyCd", "rmdUid"} )
	public int selectUidCntById( Integer companyCd, String rmdUid );
	
	/**
	 * アカウント単位の登録日付が最新のデータを取得
	 * @param rmdUid
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
			"ORDER BY " +
				"reg_date DESC " +
			"OFFSET 0 LIMIT 1 "
			)
	@Arguments( {"companyCd", "mpaNo"} )
	public ReceiptMailDataDto selectLatestUid( Integer companyCd, Integer mpaNo );
	
	/**
	 * 使用ディスク容量計算対象(追加)の受信データを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"rmd_comp_del_flg = false " +
				"AND " +
				"rmd_calc_add_flg = false " +
				"AND " +
				"rmd_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<ReceiptMailDataDto> selectCalcAddTarget( Integer companyCd, Timestamp timestamp );
	
	/**
	 * 使用ディスク容量計算対象(削除)の受信データを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"rmd_comp_del_flg = true " +
				"AND " +
				"rmd_calc_add_flg = true " +
				"AND " +
				"rmd_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<ReceiptMailDataDto> selectCalcDelTarget( Integer companyCd, Timestamp timestamp );
	
	/**
	 * 使用ディスク容量計算対象(削除)の受信データを取得(件数のみ)
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF mpaNo != null*/AND mpa_no = /*mpaNo*//*END*/ " +
				"/*IF mpfNo != null*/AND mpf_no = /*mpfNo*//*END*/ " +
				"AND " +
				"rmd_comp_del_flg = true " +
				"AND " +
				"rmd_calc_add_flg = true " +
				"AND " +
				"rmd_calc_del_flg = false "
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
	public int insert(ReceiptMailDataDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ReceiptMailDataDto dto);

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
				"receipt_mail_data " +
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
	 * 状況の更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
			"SET " +
				"mps_no = /*mpsNo*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*timestamp*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"rmd_no = /*rmdNo*/ "
			)
	@Arguments({ "companyCd", "rmdNo", "mpsNo", "updUser", "timestamp" })
	public int updateStatus( Integer companyCd, Integer rmdNo, Integer mpsNo, String updUser, Timestamp timestamp );

	/**
	 * 削除フラグの更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
			"SET " +
				"rmd_comp_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"/*IF mpfNo != null*/AND mpf_no = /*mpfNo*//*END*/ " +
				"/*IF rmdNo != null*/AND rmd_no = /*rmdNo*//*END*/ " +
				"AND " +
				"rmd_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "rmdNo" })
	public int updateCompDelFlg( Integer companyCd, Integer mpaNo, Integer mpfNo, Integer rmdNo );

	/**
	 * 一覧画面 ajaxによる更新処理
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
			"SET " +
				"mps_no = /*mpsNo*/, " +
				"ha_user_id = /*haUserId*/, " +
				"rmd_comment = /*rmdComment*/, " +
				"rmd_emg_flg = /*rmdEmgFlg*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*timestamp*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_no = /*rmdNo*/ " +
				"AND " +
				"upd_date = /*targetDate*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "rmdNo", "targetDate", "mpsNo", "haUserId", "rmdComment", "rmdEmgFlg", "updUser", "timestamp" })
	public int updateByAjax(
			Integer companyCd, Integer mpaNo, Integer rmdNo, Timestamp targetDate,
			String mpsNo, String haUserId, String rmdComment, boolean rmdEmgFlg, String updUser, Timestamp timestamp );

	/**
	 * 一覧画面 ajaxによる更新処理（状況のみ）
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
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
				"rmd_no = /*rmdNo*/ " +
				"AND " +
				"upd_date = /*targetDate*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "rmdNo", "targetDate", "mpsNo", "haUserId", "updUser", "timestamp" })
	public int updateStatByAjax(
			Integer companyCd, Integer mpaNo, Integer rmdNo, Timestamp targetDate,
			Integer mpsNo, String haUserId, String updUser, Timestamp timestamp );
	
	/**
	 * ファイル容量計算フラグ更新
	 * ※排他かけない
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
			"SET " +
				"rmd_calc_add_flg = /*rmdCalcAddFlg*/, " +
				"rmd_calc_del_flg = /*rmdCalcDelFlg*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_no = /*rmdNo*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "rmdNo", "rmdCalcAddFlg", "rmdCalcDelFlg" })
	public int updateDiscCalcStatus( 
			Integer companyCd, Integer mpaNo, Integer rmdNo,
			boolean rmdCalcAddFlg, boolean rmdCalcDelFlg);
	
	/**
	 * ごみ箱から削除されたメールを論理削除する
	 * ※排他かけない
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"receipt_mail_data " +
			"SET " +
				"rmd_cleared_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_comp_del_flg = true " +
				"AND " +
				"rmd_cleared_flg = false " +
				"AND " +
				"( " +
					"( rmd_calc_del_flg = true ) " +
					"OR " +
					"( rmd_calc_add_flg = false " +
					"AND " +
					"rmd_calc_del_flg = false ) " +
				") "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public int updateClearedFlg( Integer companyCd, Integer mpaNo );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ReceiptMailDataDto dto);

	/**
	 * 画面から削除指示されたごみ箱内のメール削除
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"rmd_comp_del_flg = true "
			)
	public int deleteCompDelMail();
	
	/**
	 * 画面から削除指示されたごみ箱内のメール削除
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"receipt_mail_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"rmd_comp_del_flg = true " +
				"AND " +
				"rmd_cleared_flg = false " +
				"AND " +
				"( " +
					"( rmd_calc_del_flg = true ) " +
					"OR " +
					"( rmd_calc_add_flg = false " +
					"AND " +
					"rmd_calc_del_flg = false ) " +
				") "
			)
	@Arguments({"companyCd", "mpaNo"})
	public int deleteCompDelMailByMpaNo( Integer companyCd, Integer mpaNo );
}
