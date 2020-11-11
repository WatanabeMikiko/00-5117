/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

/**
 * 業務商品明細DAO
 * @author shirokawa
 */
@S2Dao(bean=GoodsWorkDetailsDto.class)
public interface GoodsWorkDetailsDao {

	/**
	 * @return
	 */
	public GoodsWorkDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param gwdGoodsWorkId
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "gwd_goods_work_id", "office_cd" })
	public GoodsWorkDetailsDto selectById(Integer companyCd, String gwdGoodsWorkId, Integer officeCd);

	/**
	 * @param companyCd
	 * @param gwdGoodsWorkId
	 * @return
	 */
	@Arguments({ "company_cd", "gwd_goods_work_id" })
	public List<GoodsWorkDetailsDto> selectByCompanyCdId(Integer companyCd, String gwdGoodsWorkId);

	/**
	 * 同一店販用商品IDの設定
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param officeCd		オフィスコード
	 * @param commonGoodsId	同一業務用商品ID
	 * @return なし
	 */
	@Sql(
		"UPDATE " +
			"goods_work_details " +
		"SET " +
			"gwd_goods_common_work_id = tgm /*commonGoodsId*/ " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND gwd_goods_work_id = /*gddGoodsId*/ " +
			"AND office_cd = /*officeCd*/ "
			)
	@Arguments( {"companyCd", "gddGoodsId", "commonGoodsId", "gwd_goods_common_work_id"})
	public void setGddCommonGoodsId(Integer companyCd, String gddGoodsId, Integer officeCd, Integer commonGoodsId);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの業務商品明細を取得
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 業務商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd, " +
			"tgm.office_cd, " +
			"o.of_name, " +
			"o.of_use_pos_term, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
		"FROM " +
			"tenpo_group_mapping tgm " +
		"INNER JOIN " +
			"office o " +
		"ON " +
			"tgm.office_cd = o.office_cd " +
		"WHERE " +
			"tenpo_group_no = /*tenpoGroupNo*/ " +
		"ORDER BY " +
			"o.of_sort_no, " +
			"o.office_cd "
			)
	@Arguments( {"tenpoGroupNo"})
	public List<GoodsWorkDetailsDto> selectByTenpoGroupNo(Integer tenpoGroupNo);

	/**
	 * 店舗グループNOを条件に取得
	 * @param companyCd			会社コード
	 * @param gwdGoodsWorkId	業務商品コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @return 業務商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd,gwd.gwd_goods_work_id,tgm.office_cd," +
			"o.of_name,o.of_use_pos_term," +
			"gwd.reg_user,gwd.reg_date,gwd.upd_user,gwd.upd_date," +
			"gwd.gwd_supplier_cd, gwd.gwd_same_goods_sell_id," +
			"gwd.gwd_goods_exclude_shop, " +
			"(SELECT supplier_name FROM supplier WHERE company_cd = gwd.company_cd AND supplier_cd = gwd.gwd_supplier_cd) AS gwdSupplierName, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			",gwd.gwd_goods_cost " +
			",gwd.usage_count_kbn " +
			",gwd.usage_count_dsp_order " +
		"FROM tenpo_group_mapping tgm " +
			"INNER JOIN goods_work_details gwd ON gwd.company_cd = tgm.company_cd AND gwd.office_cd = tgm.office_cd AND gwd.gwd_goods_work_id = /*gwdGoodsWorkId*/ " +
			"INNER JOIN office o ON o.office_cd = tgm.office_cd " +
		"WHERE tgm.tenpo_group_no = /*tenpoGroupNo*/ AND tgm.company_cd = /*companyCd*/ " +
		"ORDER BY o.of_sort_no ASC, o.office_cd ASC"
			)
	@Arguments( {"companyCd", "gwdGoodsWorkId", "tenpoGroupNo"})
	public List<GoodsWorkDetailsDto> selectByTenpoGroup(Integer companyCd, String gddGoodsId, Integer tenpoGroupNo);

	/**
	 * @param goodsWorkDetailsDto
	 * @return
	 */
	public int insert(GoodsWorkDetailsDto goodsWorkDetailsDto);

	/**
	 * @param goodsWorkDetailsDto
	 * @return
	 */
	public int update(GoodsWorkDetailsDto goodsWorkDetailsDto);

	/**
	 * 仕入先コードを消す
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_work_details " +
			"SET " +
				"gwd_supplier_cd = null, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND gwd_supplier_cd = /*supplierCd*/ ")
	@Arguments({ "companyCd", "supplierCd", "haUserId" })
	public int updateSupplierCdNull(Integer companyCd, Integer supplierCd, String haUserId);

	/**
	 * 同一商品IDを設定する
	 * @param companyCd
	 * @param gwdGoodsWorkId
	 * @param officeCd
	 * @param gddSameGoodsWorkId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_work_details " +
			"SET " +
				"gwd_same_goods_sell_id = /*gwdSameGoodsSellId*/ " +
			"WHERE " +
				"company_cd				= /*companyCd*/ " +
				"AND gwd_goods_work_id	= /*gwdGoodsWorkId*/ " +
				"AND office_cd			= /*officeCd*/ "
	)
	@Arguments({ "companyCd", "gwdGoodsWorkId", "officeCd", "gwdSameGoodsSellId" })
	public int updateSameGoodsSellId(Integer companyCd, String gwdGoodsWorkId, Integer officeCd, String gwdSameGoodsSellId);

	/**
	 * @param goodsWorkDetailsDto
	 * @return
	 */
	public int delete(GoodsWorkDetailsDto goodsWorkDetailsDto);

	/**
	 *  更新処理前用のDELETE文
	 */
	@Sql(
		"DELETE FROM " +
			"goods_work_details " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND gwd_goods_work_id = /*goodsWorkId*/ ")
	@Arguments({ "companyCd", "goodsWorkId" })
	public int deleteBeforInsert(Integer companyCd, String goodsWorkId);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの業務商品明細を取得
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 業務商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd, " +
			"tgm.office_cd, " +
			"o.of_name, " +
			"o.of_use_pos_term, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			",false AS usage_count_kbn " +
		"FROM " +
			"tenpo_group_mapping tgm " +
		"INNER JOIN " +
			"office o " +
		"ON " +
			"tgm.office_cd = o.office_cd " +
		"WHERE " +
			"tenpo_group_no = /*tenpoGroupNo*/ " +
		"ORDER BY " +
			"o.of_sort_no, " +
			"o.office_cd " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
			)
	@Arguments( {"tenpoGroupNo", "dispCntFrom", "dispCnt"})
	public List<GoodsWorkDetailsDto> selectOfficeCd(Integer tenpoGroupNo, int dispCntFrom, int dispCntTo);

	/**
	 *　使用回数算出－表示設定されている商品を取得
	 * @author a.satou
	 *
	 * @param 会社コード
	 * @param 業務商品グループ
	 * @param 店舗グループリスト
	 * @return 業務商品リスト
	 */
	@Sql(
			"select " +
			"	gw.company_cd, " +
			"	gwd.gwd_goods_work_id, " +
			"	gw.tenpo_group_no, " +
			"	gw.gw_goods_group_work, " +
			"	gw.gw_goods_work_name, " +
			"	gwd.usage_count_kbn as goodsWorkUsageCountKbn, " +
			"   false AS allFlg, " +
			"	/*officeCd*/ as officeCd, " +
			"	MIN(gwd.usage_count_dsp_order) as goodsWorkUsageCountDspOrder " +
			"	from goods_work_details gwd " +

			"	LEFT OUTER JOIN goods_work gw  " +
			"	ON gw.company_cd = gwd.company_cd " +
			"	and gw.gw_goods_work_id = gwd.gwd_goods_work_id " +
			"where gw.company_cd = /*companyCd*/ " +
			"	and gwd.usage_count_kbn = true " +
			"	/*IF officeCd != 0*/ and gwd.office_cd = /*officeCd*/  /*END*/ "  +
			"group by gw.company_cd, gwd.gwd_goods_work_id, gw.tenpo_group_no, gw.gw_goods_group_work, gw_goods_work_name, gwd.usage_count_kbn, usage_count_dsp_order " +
			"order by usage_count_dsp_order "
		)
	@Arguments({"companyCd", "officeCd"})
	public List<GoodsWorkDetailsDto> selectGoodsUsageCountKbn(Integer companyCd, Integer officeCd);

	/**
	 * 使用回数算出表示順を設定する
	 * @param companyCd
	 * @param gwdGoodsWorkId
	 * @param officeCd
	 * @param gddSameGoodsWorkId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_work_details " +
			"SET " +
				"usage_count_dsp_order = /*goodsWorkUsageCountDspOrder*/ " +
				", usage_count_kbn = /*goodsWorkUsageCountKbn*/ " +
			"WHERE " +
				"company_cd				= /*companyCd*/ " +
				"AND gwd_goods_work_id	= /*gwdGoodsWorkId*/ "
	)
	@Arguments({ "companyCd", "gwdGoodsWorkId", "goodsWorkUsageCountKbn",  "goodsWorkUsageCountDspOrder" })
	public int updateGoodsWorkUsageCountDspOrder(Integer companyCd, String gwdGoodsWorkId, Boolean goodsWorkUsageCountKbn, Integer goodsWorkUsageCountDspOrder);

	/**
	 * 使用回数算出表示順を設定する
	 * @param companyCd
	 * @param gwdGoodsWorkId
	 * @param officeCd
	 * @param gddSameGoodsWorkId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_work_details " +
			"SET " +
				"usage_count_dsp_order = /*goodsWorkUsageCountDspOrder*/ " +
				", usage_count_kbn = /*goodsWorkUsageCountKbn*/ " +
			"WHERE " +
				"company_cd				= /*companyCd*/ " +
				"AND office_cd 			= /*officeCd*/ " +
				"AND gwd_goods_work_id	= /*gwdGoodsWorkId*/ "
	)
	@Arguments({ "companyCd", "officeCd", "gwdGoodsWorkId", "goodsWorkUsageCountKbn", "goodsWorkUsageCountDspOrder" })
	public int updateGoodsWorkUsageCountKbnAndDspOrder(Integer companyCd, Integer officeCd, String gwdGoodsWorkId, Boolean goodsWorkUsageCountKbn, Integer goodsWorkUsageCountDspOrder);
	/**
	 * 業務商品コードを条件に一括設定か店舗設定かを取得
	 * @param companyCd			会社コード
	 * @param gwdGoodsWorkId	業務商品コード
	 * @return 一括店舗フラグ
	 */
	@Sql(
		"SELECT COUNT(1) = 1 " +
			"FROM ( " +
			"SELECT DISTINCT company_cd, gwd_goods_work_id, usage_count_kbn " +
			  "FROM goods_work_details " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND gwd_goods_work_id = /*gwdGoodsWorkId*/ " +
			") a " +
			"GROUP BY gwd_goods_work_id "
			)
	@Arguments( {"companyCd", "gwdGoodsWorkId"})
	public boolean selectByTenpoFlag(Integer companyCd, String gddGoodsId);

	/**
	 * キーを条件に仕入先名付きで取得
	 * @param companyCd
	 * @param gddGoodsId
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"gwd.*, " +
				"sup.supplier_name AS gwd_supplier_name " +
			"FROM " +
				"goods_work_details gwd " +
			"LEFT JOIN " +
				"supplier sup " +
			"ON " +
				"gwd.company_cd = sup.company_cd " +
				"AND gwd.gwd_supplier_cd = sup.supplier_cd " +
			"WHERE " +
				"gwd.company_cd = /*companyCd*/ " +
				"AND gwd.gwd_goods_work_id = /*gwdGoodsWorkId*/ " +
				"AND gwd.office_cd = /*officeCd*/ " )
	@Arguments( { "companyCd", "gwdGoodsWorkId", "officeCd"})
	public GoodsWorkDetailsDto selectSupplierNameById(Integer companyCd, String gwdGoodsWorkId, Integer officeCd);

	/**
	 * 店舗コードを条件に商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 			[必須] 店舗コード
	 * @param regUser				[必須] 登録ユーザ
	 * @return 商品明細リスト
	 */
	@Sql(
		"SELECT gwd.*, " +
			"/*officeCd*/ as office_cd, " +
			"/*regUser*/ as  reg_user, " +
			"current_timestamp as  reg_date, " +
			"/*regUser*/ as  upd_user, " +
			"current_timestamp as  upd_date, " +
			"0 as usage_count_dsp_order " +
		"FROM ( " +
			"SELECT gwd1.* " +
			"FROM ( " +
				"SELECT company_cd, gwd_goods_work_id, " +
					"CASE WHEN gw_supplier_flg = '0' THEN gwd_supplier_cd ELSE null END as gwd_supplier_cd, " +	//仕入先コード
					"CASE WHEN gw_goods_cost_flg = '0' THEN COALESCE(gwd_goods_cost, 0) ELSE 0 END as gwd_goods_cost, " +		//商品原価
					"gwd_same_goods_sell_id " +	//同一店販用商品ID
				"FROM (" +
					"SELECT gwd.*, " +
						"gw.gw_supplier_flg, " +
						"gw.gw_goods_cost_flg " +
					"FROM goods_work_details gwd " +
					"INNER JOIN ( " +
						"SELECT gw.* " +
						"FROM goods_work gw " +
						"INNER JOIN tenpo_group_mapping tgm " +
						"ON gw.company_cd = tgm.company_cd " +
						"AND gw.tenpo_group_no = tgm.tenpo_group_no " +
						"AND tgm.company_cd = /*companyCd*/ " +
						"AND tgm.office_cd = /*officeCd*/ " +
					") gw " +
					"ON gw.company_cd = gwd.company_cd " +
					"AND gw.gw_goods_work_id = gwd.gwd_goods_work_id " +
				") gwd " +
			") gwd1 " +
			"LEFT JOIN ( " +
				"SELECT company_cd, gwd_goods_work_id " +
				"FROM goods_work_details " +
				"WHERE  company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
			") gwd2 " +
			"ON gwd1.company_cd = gwd2.company_cd " +
			"AND gwd1.gwd_goods_work_id = gwd2.gwd_goods_work_id " +
			"WHERE gwd2.gwd_goods_work_id is null " +
		") gwd " +
		"GROUP BY gwd.company_cd, gwd.gwd_goods_work_id, gwd.gwd_supplier_cd, gwd.gwd_goods_cost, gwd_same_goods_sell_id " +
		"ORDER BY gwd.company_cd, gwd.gwd_goods_work_id "
		)
	@Arguments({ "companyCd", "officeCd", "regUser" })
	public List<GoodsWorkDetailsDto> selectAddGoodsWorkDetails(Integer companyCd, Integer officeCd, String regUser);

	/**
	 * @param 業務商品明細DTOリスト
	 * @return 件数
	 */
	public int insertList(List<GoodsWorkDetailsDto> list);
}
