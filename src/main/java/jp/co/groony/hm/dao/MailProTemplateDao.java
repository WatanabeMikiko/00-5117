/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.MailProTemplateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ジョイントメールテンプレートDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProTemplateDto.class)
public interface MailProTemplateDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<MailProTemplateDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mptNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"CASE " +
					"WHEN mpt_category_no is null " +
					"THEN '共通' " +
					"ELSE (SELECT mpa_name FROM mail_pro_app WHERE mpa_no = cast(mpt.mpt_category_no as int) ) || '専用' " +
					"END as mpt_category_name " +
			"FROM " +
				"mail_pro_template mpt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_no = /*mptNo*/ "
			)
	@Arguments( { "companyCd", "mptNo" })
	public MailProTemplateDto selectById(int companyCd, Integer mptNo);

	/**
	 * 会社コードによる件数検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"mail_pro_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_comp_del_flg = false " +
				"/*IF mptNameCond != null*/AND mpt_name like /*mptNameCond*//*END*/ " +
				"/*IF mptCatNoCond != null*/AND mpt_category_no = /*mptCatNoCond*//*END*/ "
			)
	@Arguments({ "companyCd", "mptNameCond", "mptCatNoCond" })
	public int selectMptCntByCompanyCd( Integer companyCd, String mptNameCond, Integer mptCatNoCond );

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"CASE " +
					"WHEN mpt_category_no is null " +
					"THEN '共通' " +
					"ELSE (SELECT mpa_name FROM mail_pro_app WHERE mpa_no = cast(mpt.mpt_category_no as int) ) || '専用' " +
					"END as mpt_category_name, " +
				"CASE " +
				    "WHEN 30 < CHAR_LENGTH( mpt_name ) " +
			    	"THEN SUBSTR( mpt_name, 1, 30 ) || '...' " +
			    	"ELSE mpt_name " +
			    	"END AS mptNameCut " +
			"FROM " +
				"mail_pro_template mpt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_comp_del_flg = false " +
				"/*IF mptNameCond != null*/AND mpt_name like /*mptNameCond*//*END*/ " +
				"/*IF mptCatNoCond != null*/AND mpt_category_no = /*mptCatNoCond*//*END*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MPT_NAME_ASC*/ ORDER BY mpt_name ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MPT_NAME_DESC*/ ORDER BY mpt_name DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MPT_CAT_NO_ASC*/ ORDER BY mpt_category_no ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MPT_CAT_NO_DESC*/ ORDER BY mpt_category_no DESC /*END*/" +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( { "companyCd", "mptNameCond", "mptCatNoCond", "sortType", "dispCntFrom", "dispCnt" })
	public List<MailProTemplateDto> selectMptByCompanyCd( Integer companyCd, String mptNameCond, Integer mptCatNoCond, String sortType, Integer dispCntFrom, Integer dispCnt );

	/**
	 * テンプレ番号シーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('mail_pro_template_mpt_no_seq') AS SEQ")
	public int getCurrvalMptNoSeq();

	/**
	 * 使用ディスク容量計算対象(追加)のテンプレデータを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_comp_del_flg = false " +
				"AND " +
				"mpt_calc_add_flg = false " +
				"AND " +
				"mpt_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<MailProTemplateDto> selectCalcAddTarget( Integer companyCd, Timestamp timestamp );

	/**
	 * 使用ディスク容量計算対象(削除)のテンプレデータを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_comp_del_flg = true " +
				"AND " +
				"mpt_calc_add_flg = true " +
				"AND " +
				"mpt_calc_del_flg = false " +
				"AND " +
				"upd_date <= /*timestamp*/ "
			)
	@Arguments( {"companyCd", "timestamp"} )
	public List<MailProTemplateDto> selectCalcDelTarget( Integer companyCd, Timestamp timestamp );

	/**
	 * 論理削除されたテンプレートデータ取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_comp_del_flg = true " +
				"AND " +
				"( " +
					"( mpt_calc_del_flg = true ) " +
					"OR " +
					"( mpt_calc_add_flg = false " +
					"AND " +
					"mpt_calc_del_flg = false ) " +
				") " +
			"ORDER BY " +
				"mpt_no asc "
			)
	@Arguments({ "companyCd" })
	public List<MailProTemplateDto> selectCompDelMail( Integer companyCd );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mptNo")
	public int insert(MailProTemplateDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProTemplateDto dto);

	/**
	 * カテゴリ番号(アプリ番号)をキーにカテゴリ番号をnullで更新
	 * (アプリ削除時に実行)
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_template " +
			"SET " +
				"mpt_category_no = null " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_category_no = /*mptCategoryNo*/ "
			)
	@Arguments({ "companyCd", "mptCategoryNo" })
	public int updateMptCategory( Integer companyCd, Integer mptCategoryNo );

	/**
	 * テンプレ本文の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE mail_pro_template SET mpt_text=/*mptText*/ WHERE company_cd = /*companyCd*/ AND mpt_no=/*mptNo*/")
	@Arguments( {"mptText", "companyCd", "mptNo"})
	public int updateBodyText( String mptText, Integer companyCd, Integer mptNo );

	/**
	 * 論理削除
	 * ※排他はかけない
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_template " +
			"SET " +
				"mpt_comp_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_no = /*mptNo*/ "
			)
	@Arguments({ "companyCd", "mptNo" })
	public int updateLogicDelete( Integer companyCd, Integer mptNo );

	/**
	 * ファイル容量計算フラグ更新
	 * ※排他かけない
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_template " +
			"SET " +
				"mpt_calc_add_flg = /*mptCalcAddFlg*/, " +
				"mpt_calc_del_flg = /*mptCalcDelFlg*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_no = /*mptNo*/ "
			)
	@Arguments({ "companyCd", "mptNo", "mptCalcAddFlg", "mptCalcDelFlg" })
	public int updateDiscCalcStatus(
			Integer companyCd, Integer mptNo, boolean mptCalcAddFlg, boolean mptCalcDelFlg );

	/**
	 * 削除フラグの更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_template " +
			"SET " +
				"mpt_comp_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_no = /*mptNo*/ " +
				"AND " +
				"mpt_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mptNo" })
	public int updateCompDelFlg( Integer companyCd, Integer mptNo );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProTemplateDto dto);

	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"mail_pro_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 論理削除されたデータを削除する
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"mail_pro_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpt_comp_del_flg = true " +
				"AND " +
				"( " +
					"( mpt_calc_del_flg = true ) " +
					"OR " +
					"( mpt_calc_add_flg = false " +
					"AND " +
					"mpt_calc_del_flg = false ) " +
				") "
			)
	@Arguments({"companyCd"})
	public int deleteCompDelMailByCompanyCd( Integer companyCd );
}
