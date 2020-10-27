/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EcPurchaseCompleteMailAddressDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EcPurchaseCompleteMailAddressDto.class)
public interface EcPurchaseCompleteMailAddressDao {

	/**
	 * @return
	 */
	public EcPurchaseCompleteMailAddressDto[] selectAll();

	/**
	 * @param companyCd
	 * @param epcmMailAddress
	 * @return
	 */
	@Arguments({ "company_cd", "epcm_mail_address" })
	public EcPurchaseCompleteMailAddressDto selectById(Integer companyCd,
			String epcmMailAddress);

	/**
	 * @param ecPurchaseCompleteMailAddressDto
	 * @return
	 */
	public int insert(
			EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto);

	/**
	 * @param ecPurchaseCompleteMailAddressDto
	 * @return
	 */
	public int update(
			EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto);

	/**
	 * @param ecPurchaseCompleteMailAddressDto
	 * @return
	 */
	public int delete(
			EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto);


	/**
	 * 会社コード、メールアドレスでの取得
	 * @return
	 */
	@Sql(
		"select * from ec_purchase_complete_mail_address where company_cd = /*companyCd*/ and epcm_mail_address = /*epcmMailAddress*/"
		)
	@Arguments( { "companyCd", "epcmMailAddress" })
	public EcPurchaseCompleteMailAddressDto selectByEpcmMailAddress(Integer companyCd, String epcmMailAddress);

	/**
	 * 会社コードでの取得
	 * @return
	 */
	@Sql(
		"select * from ec_purchase_complete_mail_address where company_cd = /*companyCd*/ order by reg_date"
		)
	@Arguments( { "companyCd" })
	public List<EcPurchaseCompleteMailAddressDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コードでの削除
	 * @return
	 */
	@Sql(
		"delete from ec_purchase_complete_mail_address where company_cd = /*companyCd*/"
		)
	@Arguments( { "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);

}
