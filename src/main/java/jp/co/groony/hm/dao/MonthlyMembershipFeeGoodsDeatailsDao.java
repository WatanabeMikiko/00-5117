package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;

@S2Dao(bean = MonthlyMembershipFeeGoodsDetailsDto.class)
public interface MonthlyMembershipFeeGoodsDeatailsDao {

	/**
	 * @param monthlyMembershipFeeGoodsDetailsDto
	 * @return
	 */
	public int insert(MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto);

	/**
	 * @param monthlyMembershipFeeGoodsDetailsDto
	 * @return
	 */
	public int update(MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDto);

	/**
	 * @param monthlyMembershipFeeGoodsDetailsDto
	 * @return
	 */
	public int delete(MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDto);

	/**
	 * Get monthly membership fee goods details for goods ticket info
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql("select * from monthly_membership_fee_goods_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/")
	@Arguments({ "companyCd", "goodsId" })
	public List<MonthlyMembershipFeeGoodsDetailsDto> selectGoodsDetailById(Integer companyCd, String goodsId);

	/**
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql("select * from monthly_membership_fee_goods_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/ and round_no = /*roundNo*/")
	@Arguments({ "companyCd", "goodsId", "roundNo" })
	public MonthlyMembershipFeeGoodsDetailsDto selectById(Integer companyCd, String goodsId, Integer roundNo);

	/**
	 *
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql("delete from monthly_membership_fee_goods_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/ and round_no >= /*roundNo*/")
	@Arguments({ "companyCd", "goodsId", "roundNo" })
	public int deleteByAfterRoundNo(Integer companyCd, String goodsId, Integer roundNo);

	/**
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql("select * from monthly_membership_fee_goods_details where "
			+ "/*IF company_cd != null*/ company_cd = /*companyCd*/ AND /*END*/ goods_id = /*goodsId*/ order by round_no")
	@Arguments({ "companyCd", "goodsId" })
	public List<MonthlyMembershipFeeGoodsDetailsDto> selectByGoodsId(Integer companyCd, String goodsId);

	/**
	 * 一覧検索件数
	 * 
	 * @param companyCd
	 * @param goodsId
	 *
	 * @return
	 */
	@Sql("select count(1) from monthly_membership_fee_goods_details where company_cd = /*companyCd*/ "
			+ "AND goods_id = /*goodsId*/")
	@Arguments({ "companyCd", "goodsId" })
	public int selCntByGoodsId(Integer companyCd, String goodsId);

	/**
	 * 一覧検索
	 * 
	 * @param companyCd
	 * @param goodsId
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 *
	 * @return
	 */
	@Sql("with recursive t ( " + 
			"  round_no, company_cd, goods_id, smmfg_name, abbreviate_smmfg_name, working_mins, available_price, reg_user, reg_date, upd_user, upd_date " + 
			") as ( " + 
			"  select " + 
			"    round_no, company_cd, goods_id, smmfg_name, abbreviate_smmfg_name, working_mins, available_price, reg_user, reg_date, upd_user, upd_date " + 
			"  from " + 
			"    ( " + 
			"      select " + 
			"        round_no, company_cd, goods_id, smmfg_name, abbreviate_smmfg_name, working_mins, available_price, reg_user, reg_date, upd_user, upd_date " + 
			"       from " + 
			"        monthly_membership_fee_goods_details " + 
			"      where " + 
			"        company_cd= /*companyCd*/ " + 
			"        and goods_id = /*goodsId*/" + 
			"        and round_no <= /*roundNo*/ " +
			"      order by " + 
			"        round_no desc " + 
			"      limit " + 
			"        1 " + 
			"    ) x " + 
			"  union " + 
			"  select " + 
			"    t.round_no + 1 as round_no, t.company_cd, t.goods_id, t.smmfg_name, t.abbreviate_smmfg_name, t.working_mins, t.available_price, t.reg_user, t.reg_date, t.upd_user, t.upd_date " + 
			"  from " + 
			"    t " + 
			"  where " + 
			"    t.round_no <= /*roundNo*/ " + 
			") " + 
			"select " + 
			"  round_no, company_cd, goods_id, smmfg_name, abbreviate_smmfg_name, working_mins, available_price, reg_user, reg_date, upd_user, upd_date " + 
			"from " + 
			"  monthly_membership_fee_goods_details " + 
			"where " + 
			"  company_cd= /*companyCd*/ " + 
			"  and goods_id = /*goodsId*/" + 
			"  and round_no <= /*roundNo*/ " + 
			"union " + 
			"select " + 
			"  * " + 
			"from " + 
			"  t " + 
			"where " + 
			"  company_cd= /*companyCd*/ " + 
			"  and goods_id = /*goodsId*/" + 
			"  and round_no <= /*roundNo*/ " + 
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC*/ORDER BY round_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC*/ORDER BY round_no DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "goodsId", "roundNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<MonthlyMembershipFeeGoodsDetailsDto> selPageByGoodsId(Integer companyCd, String goodsId,
			Integer roundNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 一覧検索
	 * 
	 * @param companyCd
	 * @param goodsId
	 *
	 * @return
	 */
	@Sql("select * from monthly_membership_fee_goods_details where company_cd = /*companyCd*/  AND goods_id = /*goodsId*/"
			+ " order by round_no desc")
	@Arguments({ "companyCd", "goodsId" })
	public MonthlyMembershipFeeGoodsDetailsDto selLastRowByGoodsId(Integer companyCd, String goodsId);

}
