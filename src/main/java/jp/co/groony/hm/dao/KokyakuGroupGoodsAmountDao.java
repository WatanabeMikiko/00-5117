/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuGroupGoodsAmountDto.class)
public interface KokyakuGroupGoodsAmountDao {

	/**
	 * @return
	 */
	public KokyakuGroupGoodsAmountDto[] selectAll();

	/**
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param kgaGoodsId
	 * @return
	 */
	@Arguments({ "company_cd", "kokyaku_group_code", "kga_goods_id" })
	public KokyakuGroupGoodsAmountDto selectById(Integer companyCd,
			Integer kokyakuGroupCode, String kgaGoodsId);

	/**
	 * @param kokyakuGroupGoodsAmountDto
	 * @return
	 */
	public int insert(KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto);

	/**
	 * @param kokyakuGroupGoodsAmountDto
	 * @return
	 */
	public int update(KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto);

	/**
	 * @param kokyakuGroupGoodsAmountDto
	 * @return
	 */
	public int delete(KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto);

	/**
	 * 商品ごとの顧客グループ金額
	 * @param companyCd
	 * @param kgaGoodsId
	 */
	@Sql(
		"select kga.*, " +
		"kkg.kokyaku_group_name " +
		"from kokyaku_group_goods_amount kga, kokyaku_kanri_group kkg " +
		"where kga.company_cd = /*companyCd*/ and kga.kga_goods_id = /*kgaGoodsId*/ " +
		"and kga.kokyaku_group_code = kkg.kokyaku_group_code order by kkg.dsp_order"
		)
	@Arguments( {"companyCd", "kgaGoodsId"})
	public List<KokyakuGroupGoodsAmountDto> selectByKgaGoodsId(Integer companyCd, String kgaGoodsId);

	/**
	 * 顧客グループ金額の削除
	 * @param companyCd
	 * @param kgaGoodsId
	 */
	@Sql(
		"delete from kokyaku_group_goods_amount " +
		"where company_cd = /*companyCd*/ and kga_goods_id = /*kgaGoodsId*/ "
		)
	@Arguments( {"companyCd", "kgaGoodsId"})
	public void deleteByKgaGoodsId(Integer companyCd, String kgaGoodsId);

}
