package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;

@S2Dao(bean = MonthlyMembershipFeeGoodsDto.class)
public interface MonthlyMembershipFeeGoodsDao {

	/**
	 * @param monthlyMembershipFeeGoodsDto
	 * @return
	 */
	public int insert(MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto);

	/**
	 * @param monthlyMembershipFeeGoodsDto
	 * @return
	 */
	public int update(MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto);

	/**
	 * @param monthlyMembershipFeeGoodsDto
	 * @return
	 */
	public int delete(MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto);

	/**
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql("select * from monthly_membership_fee_goods where company_cd = /*companyCd*/ and goods_id = /*goodsId*/")
	@Arguments({ "companyCd", "goodsId" })
	public MonthlyMembershipFeeGoodsDto selectById(Integer companyCd, String goodsId);

	/**
	 * 商品取得
	 * 
	 * @return
	 */
	@Sql("SELECT mmfp.*,g.gds_goods_name from  monthly_membership_fee_goods mmfp inner join goods g on mmfp.goods_id=g.gds_goods_id WHERE mmfp.company_cd=/*companyCd*/")
	@Arguments({ "companyCd" })
	public List<MonthlyMembershipFeeGoodsDto> getGoods(Integer companyCd);

	/**
	 * Get goods list with goods name which are avaialable for monthly membership
	 * @return
	 */
	@Sql("SELECT mmfp.*,g.gds_goods_name from  monthly_membership_fee_goods mmfp inner join goods g on mmfp.goods_id=g.gds_goods_id WHERE mmfp.company_cd=/*companyCd*/")
	@Arguments({ "companyCd" })
	public List<MonthlyMembershipFeeGoodsDto> GoodsId(Integer companyCd);

	@Sql("SELECT mg.company_cd,mg.goods_id,mg.usage_frequency,mg.deadline,mg.sales_posting_date," +
			"mg.total_round,mg.goods_equipment_setting_flg,mg.reg_user,mg.reg_date,mg.upd_user," +
			"mg.upd_date,mg.sync_key_date,mg.sync_kbn,CASE WHEN mg.usage_frequency = 0 " +
			"THEN gd.gdd_goods_price " +
			"ELSE mg.total_available_price END AS total_available_price " +
			"FROM monthly_membership_fee_goods mg " +
			"INNER JOIN goods_details gd ON gd.company_cd=mg.company_cd AND " +
			"gd.gdd_goods_id=mg.goods_id " +
			"WHERE mg.company_cd = /*companyCd*/ AND mg.goods_id = /*goodsId*/")
	@Arguments({ "companyCd", "goodsId" })
	public MonthlyMembershipFeeGoodsDto selectByGoodsAndMonthlyMembership(Integer companyCd, String goodsId);

}
