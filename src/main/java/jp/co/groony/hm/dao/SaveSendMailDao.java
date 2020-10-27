/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.SaveSendMailDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 未送信メール情報テーブルDAO
 * @author Administrator
 *
 */
@S2Dao(bean=SaveSendMailDto.class)
public interface SaveSendMailDao {

/*----------------------------------------------*/
/* create・drop									*/
/*----------------------------------------------*/
	/**
	 * 未送信メール番号 会社別シーケンス作成
	 * @return
	 * @author ootsubo
	 */
	@Sql( "/*$query*/ ")
	public int createSsmNoSeq( String query );

	/**
	 * 未送信メール番号 会社別シーケンス削除
	 * @return
	 * @author ootsubo
	 */
	@Sql( "/*$query*/ ")
	public int removeSsmNoSeq( String query );
		
/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<SaveSendMailDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param ssmNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "ssm_no" } )
	public SaveSendMailDto selectById(Integer companyCd, Integer mpaNo, Integer ssmNo);
	
	/**
	 * アプリ番号による件数検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"save_send_mail " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"ssm_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public int selectDraftCntByMpaNo( Integer companyCd, Integer mpaNo );
	
	/**
	 * アプリ番号による検索
	 * @param companyCd
	 * @return
	 * @author ootsubo 
	 */
	@Sql(
			"SELECT " +
				"*," +
				"get_save_mail_send_name(ssm.company_cd, ssm.mpa_no, ssm.ssm_no) as smtName, " +
				"get_save_mail_send_address(ssm.company_cd, ssm.mpa_no, ssm.ssm_no) as smtAddress " +
			"FROM " +
				"save_send_mail ssm " +
			"WHERE " +
				"ssm.company_cd = /*companyCd*/ " +
				"AND " +
				"ssm.mpa_no = /*mpaNo*/ " +
				"AND " +
				"ssm_del_flg = false " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_ASC*/ ORDER BY ssm.reg_date ASC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_DATE_DESC*/ ORDER BY ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_ASC*/ ORDER BY ssm.ssm_append_flg ASC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_APPEND_DESC*/ ORDER BY ssm.ssm_append_flg DESC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_ASC*/ ORDER BY ssm.ssm_subject ASC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_SUBJECT_DESC*/ ORDER BY ssm.ssm_subject DESC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_ASC*/ ORDER BY smtName ASC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_NAME_DESC*/ ORDER BY smtName DESC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_ASC*/ ORDER BY smtAddress ASC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_ADDRESS_DESC*/ ORDER BY smtAddress DESC, ssm.reg_date DESC, ssm.ssm_no DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<SaveSendMailDto> selectDraftByMpaNo( Integer companyCd, Integer mpaNo, String sortType, int dispCntFrom, int dispCnt );
	
	/**
	 * 送信済みのメール情報を取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"save_send_mail ssm " +
			"WHERE " +
				"ssm_del_flg = true "
			)
	@Arguments( { "companyCd", "mpaNo" })
	public List<SaveSendMailDto> selectSendedMail();
	
	/**
	 * 未送信番号シーケンスを取得する
	 */
	@Sql( "/*$query*/ ")
	public Integer getNextvalSaveSendMailSsmNoSeq( String query );
	
	/**
	 * 使用ディスク容量計算対象(追加)の未送信データを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"save_send_mail " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ssm_del_flg = false " +
				"AND " +
				"ssm_calc_add_flg = false " +
				"AND " +
				"ssm_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<SaveSendMailDto> selectCalcAddTarget( Integer companyCd, Timestamp timestamp );
	
	/**
	 * 使用ディスク容量計算対象(削除)の未送信データを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"save_send_mail " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ssm_del_flg = true " +
				"AND " +
				"ssm_calc_add_flg = true " +
				"AND " +
				"ssm_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<SaveSendMailDto> selectCalcDelTarget( Integer companyCd, Timestamp timestamp );
	
	/**
	 * 論理削除された未送信データ取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"save_send_mail " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ssm_del_flg = true " +
				"AND " +
				"( " +
					"( ssm_calc_del_flg = true ) " +
					"OR " +
					"( ssm_calc_add_flg = false " +
					"AND " +
					"ssm_calc_del_flg = false ) " +
				") " +
			"ORDER BY " +
				"ssm_no asc "
			)
	@Arguments({ "companyCd" })
	public List<SaveSendMailDto> selectCompDelMail( Integer companyCd );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(SaveSendMailDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SaveSendMailDto dto);
	
	/**
	 * 削除フラグの更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"save_send_mail " +
			"SET " +
				"ssm_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF mpaNo != null*/AND mpa_no = /*mpaNo*//*END*/ " +
				"/*IF ssmNo != null*/AND ssm_no = /*ssmNo*//*END*/ " +
				"AND " +
				"ssm_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "ssmNo" })
	public int updateCompDelFlg( Integer companyCd, Integer mpaNo, Integer ssmNo );
	
	/**
	 * ファイル容量計算フラグ更新
	 * ※排他かけない
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"save_send_mail " +
			"SET " +
				"ssm_calc_add_flg = /*ssmCalcAddFlg*/, " +
				"ssm_calc_del_flg = /*ssmCalcDelFlg*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ssm_no = /*ssmNo*/ "
			)
	@Arguments({ "companyCd", "ssmNo", "ssmCalcAddFlg", "ssmCalcDelFlg" })
	public int updateDiscCalcStatus( 
			Integer companyCd, Integer ssmNo, boolean ssmCalcAddFlg, boolean ssmCalcDelFlg );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SaveSendMailDto dto);
	
	/**
	 * 論理削除されたデータを削除する
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"save_send_mail " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ssm_del_flg = true " +
				"AND " +
				"( " +
					"( ssm_calc_del_flg = true ) " +
					"OR " +
					"( ssm_calc_add_flg = false " +
					"AND " +
					"ssm_calc_del_flg = false ) " +
				") "
			)
	@Arguments({"companyCd"})
	public int deleteCompDelMailByCompanyCd( Integer companyCd );
}
