package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.StepMailGoodsRankDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ステップメール特定商品の優先順位
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=StepMailGoodsRankDto.class)
public interface StepMailGoodsRankDao {

	/**
	 *
	 * @param stepMailGoodsRankDto
	 * @return
	 */
	public int insert(StepMailGoodsRankDto stepMailGoodsRankDto);

	/**
	 *
	 * @param stepMailGoodsRankDto
	 * @return
	 */
	public int update(StepMailGoodsRankDto stepMailGoodsRankDto);

	/**
	 *
	 * @param stepMailGoodsRankDto
	 * @return
	 */
	public int delete(StepMailGoodsRankDto stepMailGoodsRankDto);

	/**
	 * 店舗に紐付く特定商品の優先順を取得
	 *
	 * @param companyCd
	 * @param equipmentId
	 * @return
	 */
	@Sql(
		"select " +
		"mgr.*, " +
		"goods.gds_goods_name " +
		"from step_mail_goods_rank mgr " +
		"inner join goods on (mgr.company_cd = goods.company_cd and mgr.stgr_goods_id = goods.gds_goods_id) " +
		"where mgr.company_cd = /*companyCd*/ and mgr.office_cd = /*officeCd*/ " +
		"order by mgr.stgr_rank_no"
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<StepMailGoodsRankDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗に紐付く特定商品の優先順を取得
	 *
	 * @param companyCd
	 * @param equipmentId
	 * @return
	 */
	@Sql(
        "select " +
        "mgr.*, " +
        "goods.gds_goods_name " +
        "from step_mail_goods_rank mgr " +
        "inner join goods on (mgr.company_cd = goods.company_cd and mgr.stgr_goods_id = goods.gds_goods_id) " +
        "where mgr.company_cd = /*companyCd*/ and mgr.office_cd = /*officeCd*/ " +
        "and not exists ( " +
        "select 1 from step_send_mail_magazine ssmm " +
        "where ssmm.stmg_no = /*stmgNo*/ " +
        "and mgr.stgr_goods_id = ssmm.stmg_goods_id " +
        ")"
		)
	@Arguments({ "companyCd", "officeCd", "stmgNo" })
	public List<StepMailGoodsRankDto> selectNotExistsStmgNoByOfficeCd(Integer companyCd, Integer officeCd, Integer stmgNo);

	/**
	 * 店舗に紐付く特定商品の優先順を削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"delete from step_mail_goods_rank where company_cd = /*companyCd*/ and office_cd = /*OfficeCd*/"
		)
	@Arguments({ "companyCd", "officeCd" })
	public void deleteByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗、商品に紐付く特定商品の優先順を削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stgrGoodsId
	 * @return
	 */
	@Sql(
		"delete from step_mail_goods_rank where company_cd = /*companyCd*/ and office_cd = /*OfficeCd*/ and stgr_goods_id = /*stgrGoodsId*/"
		)
	@Arguments({ "companyCd", "officeCd", "stgrGoodsId" })
	public void deleteByOfficeCdGoodsId(Integer companyCd, Integer officeCd, String stgrGoodsId);

	/**
	 * 登録
	 *
	 * @param stepMailGoodsRankDtoList
	 * @return
	 */
	public int insertBatch(List<StepMailGoodsRankDto> stepMailGoodsRankDtoList);
}
