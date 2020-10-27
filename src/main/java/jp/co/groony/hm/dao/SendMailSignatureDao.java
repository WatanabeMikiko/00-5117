/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendMailSignatureDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 署名テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=SendMailSignatureDto.class)
public interface SendMailSignatureDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SendMailSignatureDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param smsNo
	 * @return
	 */
	@Arguments( { "company_cd", "sms_no" })
	public SendMailSignatureDto selectById(Integer companyCd, Integer smsNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(SendMailSignatureDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SendMailSignatureDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SendMailSignatureDto dto);
	
	/**
	 * 会社コードによる件数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"send_mail_signature " +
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
				"send_mail_signature " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMS_NAME_ASC*/ORDER BY sms_name ASC, sms_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMS_NAME_DESC*/ORDER BY sms_name DESC, sms_no ASC/*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 " 
		)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<SendMailSignatureDto> selectByCompanyCd(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);
	
	/**
	 * 会社コードで取得(全件)
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"true as oldDataFlg " +
			"FROM " +
				"send_mail_signature " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY sms_name ASC, sms_no ASC "
		)
	@Arguments( { "companyCd" })
	public List<SendMailSignatureDto> selectAllOnCompany(Integer companyCd);

	/**
	 * 会社コードによる最大署名番号を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(sms_no) " +
			"FROM " +
				"send_mail_signature " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int selectMaxNo( Integer companyCd );
}
