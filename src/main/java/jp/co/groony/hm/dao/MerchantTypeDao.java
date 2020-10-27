/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MerchantTypeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.hanzawa
 *
 */
@S2Dao(bean=MerchantTypeDto.class)
public interface MerchantTypeDao {

	/**
	 * @return
	 */
	public MerchantTypeDto[] selectAll();

	/**
	 * @param companyCd
	 * @param merchantTypeCd
	 * @return
	 */
	@Arguments({ "company_cd", "merchant_type_cd" })
	public MerchantTypeDto selectById(Integer companyCd, String merchantTypeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from merchant_type where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<MerchantTypeDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param merchantTypeDto
	 * @return
	 */
	public int insert(MerchantTypeDto merchantTypeDto);

	/**
	 * @param merchantTypeDto
	 * @return
	 */
	public int update(MerchantTypeDto merchantTypeDto);

	/**
	 * @param merchantTypeDto
	 * @return
	 */
	public int delete(MerchantTypeDto merchantTypeDto);

	/**
	 * シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('merchant_type_merchant_type_cd_seq') AS SEQ")
	public String getNextvalMerchantTypeCdSeq();

}
