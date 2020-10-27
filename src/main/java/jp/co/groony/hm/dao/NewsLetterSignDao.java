/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterSignDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=NewsLetterSignDto.class)
public interface NewsLetterSignDao {

	/**
	 * @return
	 */
	public NewsLetterSignDto[] selectAll();

	/**
	 * @param companyCd
	 * @param nlsNo
	 * @return
	 */
	@Arguments( { "company_cd", "nls_no" })
	public NewsLetterSignDto selectById(Integer companyCd, Integer nlsNo);

	/**
	 * 会社コードで取得(全件)
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				//"true as oldDataFlg, " +
				"REPLACE(REPLACE(REPLACE(nls_text, '<', '&lt;'), '>', '&gt;'),'" + HmConst.NEWLINE_STR + "','" + HmConst.HTML_BR_TAG + "') AS nlsTextView " +
			"FROM " +
				"news_letter_sign " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY nls_no DESC "
		)
	@Arguments( { "companyCd" })
	public List<NewsLetterSignDto> selectByCompanyCd(Integer companyCd);


	/**
	 * 会社コードによる件数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"news_letter_sign " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int selectCntByCompanyCd( Integer companyCd );


	/**
	 * 会社コードで取得(件数指定)
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"*, " +
			"true as oldDataFlg, " +
			"REPLACE(REPLACE(REPLACE(nls_text, '<', '&lt;'), '>', '&gt;'),'" + HmConst.NEWLINE_STR + "','" + HmConst.HTML_BR_TAG + "') AS nlsTextView " +
			"FROM " +
				"news_letter_sign " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +

			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMS_NAME_ASC*/ORDER BY nls_name ASC, nls_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMS_NAME_DESC*/ORDER BY nls_name DESC, nls_no ASC/*END*/ " +

			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<NewsLetterSignDto> selectByCompanyCdLimit(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);


	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("nlsNo")
	public int insert(NewsLetterSignDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(NewsLetterSignDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(NewsLetterSignDto dto);

	/**
	 * ニュースレター署名番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('news_letter_sign_nls_no_seq') AS SEQ")
	public Integer getCurrvalNlsNoSeq();

	/**
	 * 会社コードによる最大署名番号を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(nls_no) " +
			"FROM " +
				"news_letter_sign " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int selectMaxNo( Integer companyCd );
}
