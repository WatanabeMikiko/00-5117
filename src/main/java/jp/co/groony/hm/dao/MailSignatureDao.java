/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailSignatureDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 共通メール署名
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MailSignatureDto.class)
public interface MailSignatureDao {

	/**
	 * @return
	 */
	public MailSignatureDto[] selectAll();

	/**
	 * @param companyCd
	 * @param sigNo
	 * @return
	 */
	@Arguments({ "company_cd", "sig_no" })
	public MailSignatureDto selectById(Integer companyCd, Integer sigNo);

	/**
	 * @param mailSignatureDto
	 * @return
	 */
	public int insert(MailSignatureDto mailSignatureDto);

	/**
	 * @param mailSignatureDto
	 * @return
	 */
	public int update(MailSignatureDto mailSignatureDto);

	/**
	 * @param mailSignatureDto
	 * @return
	 */
	public int delete(MailSignatureDto mailSignatureDto);

	/**
	 * 会社コードによる件数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"mail_signature " +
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
				"true as oldDataFlg " +
			"FROM " +
				"mail_signature " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MMS_NAME_ASC*/ORDER BY sig_name ASC, sig_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MMS_NAME_DESC*/ORDER BY sig_name DESC, sig_no ASC/*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<MailSignatureDto> selectByCompanyCd(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 会社コードで取得(全件)
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"true as oldDataFlg, " +
				"REPLACE(REPLACE(REPLACE(sig_text, '<', '&lt;'), '>', '&gt;'),'" + HmConst.NEWLINE_STR + "','" + HmConst.HTML_BR_TAG + "') AS mmsTextView " +
			"FROM " +
				"mail_signature " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY sig_no DESC "
		)
	@Arguments( { "companyCd" })
	public List<MailSignatureDto> selectAllOnCompany(Integer companyCd);

	/**
	 * 会社コードによる最大署名番号を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(sig_no) " +
			"FROM " +
				"mail_signature " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int selectMaxNo( Integer companyCd );
}
