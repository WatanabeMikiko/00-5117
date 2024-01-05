/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ProcessRoundDto;

/**
 * 工程回目DAO
 *
 * @author shrinidhi
 */
@S2Dao(bean=ProcessRoundDto.class)
public interface ProcessRoundDao {

	/**
	 * @author shrinidhi
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param prcGoodsId
	 * @param prcRoundNo
	 * @param processId
	 * @return
	 */
	@Sql(	"SELECT * " +
			"FROM process_round " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND prc_goods_id = /*prcGoodsId*/ " +
			"AND prc_round_no = /*prcRoundNo*/ " +
			"AND process_id = /*processId*/ "

			)
	@Arguments( { "companyCd", "officeCd", "prcGoodsId", "prcRoundNo", "processId" })
	public ProcessRoundDto selectById(Integer companyCd, Integer officeCd,
			String prcGoodsId, Integer prcRoundNo, Integer processId);

	/**
	 * 商品単位の工程一覧の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 */
	@Sql(
		"SELECT " +
			"p.process_name, " +
			"pr.company_cd, " +
			"pr.office_cd, " +
			"pr.prc_goods_id, " +
			"pr.prc_round_no, " +
			"pr.process_id, " +
			"pr.disp_order, " +
			"pr.money_division, " +
			"pr.money_division_kbn, " +
			"pr.work_point, " +
			"pr.delete_flg, " +
			"pr.process_set_flg, " +
			"pr.reg_user, " +
			"pr.reg_date, " +
			"pr.upd_user, " +
			"pr.upd_date " +
		"FROM " +
			"process_round pr " +
			"LEFT JOIN process p " +
			"ON p.company_cd = pr.company_cd " +
			"AND p.office_cd = pr.office_cd " +
			"AND p.process_id = pr.process_id " +
		"WHERE " +
			"pr.company_cd = /*companyCd*/ " +
			"AND pr.office_cd = /*officeCd*/ " +
			"AND pr.prc_goods_id = /*goodsId*/ " +
			"AND pr.prc_round_no = /*prcRoundNo*/ " +
			"AND pr.delete_flg = false " +
		"ORDER BY disp_order "
	)
	@Arguments({ "companyCd", "officeCd", "goodsId", "prcRoundNo" })
	public List<ProcessRoundDto> getProcessListByGoodsIdAndOfficeCd(Integer companyCd, Integer officeCd, String goodsId, Integer prcRoundNo);

	/**
	 * @author shrinidhi
	 *
	 * @param ProcessRoundDto
	 * @return
	 */
	public int insert(ProcessRoundDto processRoundDto);

	/**
	 * @author shrinidhi
	 *
	 * @param processRoundDto
	 * @return
	 */
	public int update(ProcessRoundDto processRoundDto);

	/**
	 * 商品コードをキーに商品工程を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql(
        "select pr.*, p.process_name " +
        "from process_round pr " +
        "inner join process p " +
        "on (pr.company_cd = p.company_cd " +
        "and pr.office_cd = p.office_cd " +
        "and pr.process_id = p.process_id " +
        "and p.delete_flg != true) " +
        "where " +
        "pr.company_cd = /*companyCd*/ " +
        "and pr.office_cd = /*officeCd*/ " +
        "and pr.prc_goods_id = /*goodsId*/ " +
        "and pr.prc_round_no = /*roundNo*/ " +
        "and pr.delete_flg != true " +
        "order by pr.disp_order"
			)
	@Arguments( { "companyCd", "officeCd", "goodsId", "roundNo" })
	public List<ProcessRoundDto> selectByGoodsId(Integer companyCd, Integer officeCd, String goodsId, Integer roundNo);

	/**
	 * @author shrinidhi
	 *
	 * @param processRoundDto
	 * @return
	 */
	@Sql(
		"UPDATE process_round " +
		"SET delete_flg=true, upd_user=/*haUserId*/, upd_date=current_timestamp " +
		"WHERE company_cd=/*companyCd*/ AND office_cd=/*officeCd*/ AND prc_goods_id=/*goodsId*/ AND prc_round_no=/*prcRoundNo*/ "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "prcRoundNo", "haUserId" })
	public int updateDeleteFlgUnit(Integer companyCd, Integer officeCd, String goodsId, Integer prcRoundNo, String haUserId);

	/**
	 * @author shrinidhi
	 *
	 * @param processRoundDto
	 * @return
	 */
	@Sql(
		"UPDATE process_round " +
		"SET delete_flg=true, upd_user=/*haUserId*/, upd_date=current_timestamp " +
		"WHERE company_cd=/*companyCd*/ AND prc_goods_id=/*goodsId*/ "
	)
	@Arguments( { "companyCd", "goodsId", "haUserId" })
	public int updateDeleteFlgAll(Integer companyCd, String goodsId, String haUserId);

	/**
	 * 商品コードにより削除
	 *
	 * @return
	 */
	@Sql(
		"delete from process_round " +
		"where company_cd=/*companyCd*/ AND prc_goods_id=/*goodsId*/ AND prc_round_no=/*roundNo*/ "
	)
	@Arguments( { "companyCd", "goodsId", "roundNo" })
	public int deleteByGoodsIdRoundNo(Integer companyCd, String goodsId, Integer roundNo);

	/**
	 * 引数の回数以降のレコードをすべて削除
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql(
		"delete from process_round where company_cd = /*companyCd*/ and prc_goods_id = /*goodsId*/ and prc_round_no >= /*roundNo*/"
			)
	@Arguments({ "companyCd", "goodsId", "roundNo" })
	public int deleteByAfterRoundNo(Integer companyCd, String goodsId, Integer roundNo);

}
