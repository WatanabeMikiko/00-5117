/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsWorkDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 業務商品DAO
 * @author shirokawa
 */
@S2Dao(bean=GoodsWorkDto.class)
public interface GoodsWorkDao {

	/**
	 * @return
	 */
	public GoodsWorkDto[] selectAll();

	/**
	 * 主キーによる取得
	 * @param companyCd
	 * @param gwGoodsWorkId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gw.*, " +
				"ggw.goods_group_work_name AS gw_goods_group_work_name, " +
				"tg.tenpo_group_name " +
			"FROM " +
				"goods_work gw " +
			"LEFT JOIN " +
				"goods_group_work ggw " +
			"ON " +
				"ggw.company_cd = /*companyCd*/ " +
				"AND ggw.goods_group_work = gw.gw_goods_group_work " +
			"LEFT JOIN " +
				"tenpo_group tg " +
			"ON " +
				"tg.company_cd = /*companyCd*/ " +
				"AND tg.tenpo_group_no = gw.tenpo_group_no " +
			"WHERE " +
				"gw.company_cd = /*companyCd*/ " +
				"AND gw_goods_work_id = /*gwGoodsWorkId*/ ")
	@Arguments({ "companyCd", "gwGoodsWorkId" })
	public GoodsWorkDto selectById(Integer companyCd,String gwGoodsWorkId);

	/**
	 * 商品名によるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(1) FROM goods_work WHERE company_cd = /*companyCd*/ AND gw_goods_work_name = /*gwGoodsWorkName*/ AND gw_goods_group_work = /*gwGoodsGroupWork*/ ")
	@Arguments( {"companyCd", "gwGoodsWorkName","gwGoodsGroupWork"})
	public int selCntByGoodsName(Integer companyCd, String gwGoodsWorkName,String gwGoodsGroupWork);

	/**
	 * 業務用商品グループによるデータ件数取得
	 * @param companyCd
	 * @param goodsGroup
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"goods_work " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND gw_goods_group_work = /*gwGoodsGroupWork*/ ")
	@Arguments( {"companyCd", "gwGoodsGroupWork"})
	public int selCntByGoodsGroupWork(Integer companyCd,String gwGoodsGroupWork);

	/**
	 * 業務用商品リストの取得
	 * @param companyCd
	 * @param salesKbn
	 * @return
	 */
	@Sql(	"SELECT * FROM goods_work " +
			"WHERE company_cd = /*companyCd*/ AND gw_sales_kbn = /*salesKbn*/ AND tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY gw_goods_work_name ASC, gw_goods_work_id ASC")
	@Arguments( {"companyCd", "salesKbn", "tenpoGroupNo", "goodsGroup"})
	public List<GoodsWorkDto> selectGoodsWorkList(Integer companyCd, String salesKbn, Integer tenpoGroupNo);

	/**
	 * 業務用商品グループによる取得
	 * @param companyCd
	 * @param goodsGroup
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_work " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND gw_goods_group_work = /*gwGoodsGroupWork*/ ")
	@Arguments( {"companyCd", "gwGoodsGroupWork"})
	public List<GoodsWorkDto> selByGoodsGroupWork(Integer companyCd,String gwGoodsGroupWork);

	/**
	 * @param goodsWorkDto
	 * @return
	 */
	public int insert(GoodsWorkDto goodsWorkDto);

	/**
	 * @param goodsWorkDto
	 * @return
	 */
	public int update(GoodsWorkDto goodsWorkDto);

	/**
	 * @param dto
	 * @return
	 */
	public int updateList(List<GoodsWorkDto> list);

	/**
	 * @param goodsWorkDto
	 * @return
	 */
	public int delete(GoodsWorkDto goodsWorkDto);

	/**
	 * 主キーによる削除
	 * @param goodsWorkDto
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"goods_work " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND gw_goods_work_id = /*gwGoodsWorkId*/ ")
	@Arguments({ "companyCd", "gwGoodsWorkId" })
	public int deleteById(Integer companyCd,String gwGoodsWorkId);

	/**
	 * 公開商品コードを取得する
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"SELECT gw_public_goods_cd from goods_work where company_cd = /*companyCd*/ and gw_goods_work_id = /*goodsId*/"
			)
	@Arguments({ "companyCd", "goodsId" })
	public String selectPublicGoodsCdByKey(Integer companyCd, String goodsId);

	/**
	 * 
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param 業務商品グループ
	 * @param 店舗グループリスト
	 * @return 業務商品リスト
	 */
	@Sql(
		"SELECT gw.* " +
		"FROM goods_work gw " +
		"WHERE company_cd = /*companyCd*/1 " +
		"AND gw_goods_group_work = /*goodsGroupWork*/'10' " +
		"AND tenpo_group_no IN /*tgNoList*/(1) " +
		"ORDER BY gw.gw_goods_work_name_kana ASC, gw.gw_goods_work_name ASC "
		)
	@Arguments({"companyCd", "goodsGroupWork", "tgNoList"})
	public List<GoodsWorkDto> selectByTgNoList(Integer companyCd, String goodsGroupWork, List<Integer> tgNoList);
}
