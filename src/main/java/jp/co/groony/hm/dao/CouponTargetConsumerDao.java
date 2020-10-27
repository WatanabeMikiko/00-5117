/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CouponTargetConsumerDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 手動設定クーポン対象者消費者種別TBL DAO
 * @author matsuda
 */
@S2Dao(bean=CouponTargetConsumerDto.class)
public interface CouponTargetConsumerDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<CouponTargetConsumerDto> selectAll();

	/**
	 * @param companyCd
	 * @param mcCouponMastNo
	 * @param ctcConsumerKbn
	 * @return
	 */
	@Arguments( { "company_cd", "mc_coupon_mast_no", "ctc_consumer_kbn" })
	public CouponTargetConsumerDto selectById(int companyCd, int mcCouponMastNo,
			String ctcConsumerKbn);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(CouponTargetConsumerDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(CouponTargetConsumerDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(CouponTargetConsumerDto dto);
	
	/**
	 * @param companyCd
	 * @param mcCouponMastNo
	 * @return
	 */
	@Arguments( { "company_cd", "mc_coupon_mast_no" })
	public List<CouponTargetConsumerDto> selectByCompanyCdMcCouponMastNo(int companyCd, int mcCouponMastNo);

}
