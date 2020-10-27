/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アフターフォローメールテンプレートDAO
 * @author kakuta
 *
 */
@S2Dao(bean=AfterFollowMailTemplateDto.class)
public interface AfterFollowMailTemplateDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public AfterFollowMailTemplateDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param afmtNo
	 * @return
	 */
	@Arguments("afmt_no")
	public AfterFollowMailTemplateDto selectById(Integer afmtNo);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param schAfmtTitle
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM after_follow_mail_template AS afmt " +
		"WHERE afmt.company_cd = /*companyCd*/ " +
		"AND afmt.afmt_name LIKE /*afmtName*/ "
		)
	@Arguments({"companyCd", "afmtName"})
	public int selectByCompanyCdCount(Integer companyCd, String afmtName);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param schAfmtTitle
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM after_follow_mail_template AS afmt " +
		"WHERE afmt.company_cd = /*companyCd*/ " +
		"AND afmt.afmt_name = /*afmtName*/ "
		)
	@Arguments({"companyCd", "afmtName"})
	public int selectByCompanyCdAfmtNameCount(Integer companyCd, String afmtName);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param schAfmtTitle
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
		"SELECT * FROM after_follow_mail_template AS afmt " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND afmt_name LIKE /*schAfmtTitle*/ " +
		"ORDER BY afmt_name, afmt_no " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments({"companyCd", "schAfmtTitle", "dispCntFrom", "dispCnt"})
	public List<AfterFollowMailTemplateDto> selectByCompanyCd(Integer companyCd, String schAfmtTitle, int dispCntFrom, int dispCnt);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(
		"SELECT " +
			"afmt.*, " +
			"us.ha_user_name as upd_user_name " +
		"FROM " +
			"after_follow_mail_template afmt " +
		"LEFT JOIN " +
			"hansoku_user us " +
		"ON " +
			"afmt.company_cd = us.company_cd " +
		"AND " +
			"afmt.upd_user = us.ha_user_id " +
		"/*BEGIN*/ " +
		"WHERE " +
			"/*IF companyCd!=null*/afmt.company_cd = /*companyCd*//*END*/ " +
			"/*IF schAfmtName!=null*/AND afmt.afmt_name LIKE '%' || /*schAfmtName*/ || '%'/*END*/ " +
		"/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ ORDER BY afmt.reg_date ASC, afmt.mgt_name ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ ORDER BY afmt.reg_date DESC, afmt.mgt_name ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_AFMTNAME_ASC*/ ORDER BY afmt.afmt_name ASC, afmt.reg_date DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_AFMTNAME_DESC*/ ORDER BY afmt.afmt_name DESC, afmt.reg_date DESC/*END*/ " +
		"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "companyCd", "schAfmtName", "sortType", "dispCntFrom", "dispCnt" })
	public List<AfterFollowMailTemplateDto> selPageBySchKey(Integer companyCd, String schAfmtName, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) " +
		"FROM " +
			"after_follow_mail_template afmt " +
		"WHERE " +
			"afmt.company_cd = /*companyCd*/ " +
			"/*IF schMgtName!=null*/AND afmt.afmt_name LIKE '%' || /*schAfmtName*/ || '%'/*END*/ "
		)
	@Arguments( {"companyCd", "schAfmtName"})
	public int selCntBySchKey(Integer companyCd, String schAfmtName);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailTemplateDto
	 * @return
	 */
	@NoPersistentProperty("afmtNo")
	public int insert(AfterFollowMailTemplateDto afterFollowMailTemplateDto);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailTemplateDto
	 * @return
	 */
	public int update(AfterFollowMailTemplateDto afterFollowMailTemplateDto);

	/**
	 * 本文、署名の更新
	 * ※排他制御はかかりません。
	 * @param afmtNo	アフターフォローメールテンプレート番号
	 * @param afmtText	本文
	 * @param afmtSign	署名
	 * @return
	 */
	@Sql(	"UPDATE " +
				"after_follow_mail_template " +
			"SET " +
				"afmt_text = /*afmtText*/ " +
			"WHERE " +
				"afmt_no = /*afmtNo*/ ")
	@Arguments( {"afmtNo", "afmtText"})
	public int updateText(Integer afmtNo, String afmtText);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailTemplateDto
	 * @return
	 */
	public int delete(AfterFollowMailTemplateDto afterFollowMailTemplateDto);

	/**
	 * アフターフォローメール番号カレントシーケンス取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('after_follow_mail_template_afmt_no_seq') AS SEQ")
	public Integer getCurrvalAfmtNoSeq();
}
