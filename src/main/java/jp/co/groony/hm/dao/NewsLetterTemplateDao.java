/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.NewsLetterTemplateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=NewsLetterTemplateDto.class)
public interface NewsLetterTemplateDao {

	/**
	 * @return
	 */
	public NewsLetterTemplateDto[] selectAll();

	/**
	 * @param nltNo
	 * @return
	 */
	@Arguments("nlt_no")
	public NewsLetterTemplateDto selectById(Integer nltNo);
	
//	/**
//	 * 会社コードによる検索
//	 * @param company_cd
//	 * @return
//	 */
//	@Arguments("company_cd")
//	public List<NewsLetterTemplateDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(nlt_no) " +
			"FROM " +
				"news_letter_template " +
			"WHERE " +
				"company_cd = /*companyCd*/1 " +
				"/*IF schNltName!=null*/AND nlt_name LIKE '%' || /*schNltName*/'nltname1' || '%'/*END*/")
	@Arguments( {"companyCd", "schNltName"})
	public int selCntBySchKey(Integer companyCd, String schNltName);
	
	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(	"SELECT " +
				"nlt.*," +
				"us.ha_user_name AS upd_user_name," +
				//"/*hmDataUrl*/'http://aaa/' || /* HmConst.COMPANY_FOLDER_NAME*/'company/' || mgt.company_cd || /* HmConst.MGT_FOLDER_NAME*/'/mgt/' || mgt.mgt_no || '/' || mgt.mgt_image AS imageUrl, " +
				"CASE WHEN nlt.nlt_image IS NULL " +
					"THEN false " +
					"ELSE true " +
				"END AS nltImageFlg " +
			"FROM " +
				"news_letter_template nlt " +
			"LEFT JOIN " +
				"hansoku_user us " +
			"ON " +
				"nlt.company_cd = us.company_cd AND " +
				"nlt.upd_user = us.ha_user_id " +
			"/*BEGIN*/" +
			"WHERE " +
				"/*IF companyCd!=null*/nlt.company_cd = /*companyCd*/1/*END*/ " +
				"/*IF schNltName!=null*/AND nlt.nlt_name LIKE '%' || /*schNltName*/'nltname1' || '%'/*END*/ " +
			"/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ ORDER BY nlt.reg_date ASC, nlt.nlt_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ ORDER BY nlt.reg_date DESC, nlt.nlt_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_NLT_NAME_ASC*/ ORDER BY nlt.nlt_name ASC, nlt.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_NLT_NAME_DESC*/ ORDER BY nlt.nlt_name DESC, nlt.reg_date DESC/*END*/ " +
			"OFFSET " +
				"/*dispCntFrom*/0 LIMIT /*dispCnt*/10")
	@Arguments( { "companyCd", "schNltName", "sortType", "dispCntFrom", "dispCnt" })
	public List<NewsLetterTemplateDto> selPageBySchKey(Integer companyCd, String schNltName, String sortType, int dispCntFrom, int dispCnt);
	
	/**
	 * テンプレート名によるデータ件数取得
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(nlt_no) " +
			"FROM " +
				"news_letter_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND " +
				"nlt_name = /*nltName*/")
	@Arguments( {"companyCd", "nltName"})
	public int selCntByNltName(Integer companyCd, String nltName);
	
	/**
	 * ニュースレターテンプレートコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('news_letter_template_nlt_no_seq') AS SEQ")
	public int getCurrvalNltNoSeq();
	
	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("nltNo")
	public int insert(NewsLetterTemplateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(NewsLetterTemplateDto dto);
	
	/**
	 * ニュースレター本文、署名の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql(	"UPDATE " +
				"news_letter_template " +
			"SET " +
				"nlt_text = /*nltText*/, " +
				"nlt_sign =/*nltSign*/ " +
			"WHERE " +
				"nlt_no=/*nltNo*/ ")
	@Arguments( {"nltNo", "nltText", "nltSign"})
	public int updateTextAndSign(Integer nltNo, String nltText, String nltSign);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(NewsLetterTemplateDto dto);

}
