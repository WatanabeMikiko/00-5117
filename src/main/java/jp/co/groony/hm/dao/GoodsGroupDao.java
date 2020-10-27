/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * 商品グループDAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsGroupDto.class)
public interface GoodsGroupDao {

	/**
	 * 全件取得
	 *
	 * @return 商品グループリスト
	 */
	public GoodsGroupDto[] selectAll();

	/**
	 * 会社コード・商品グループをキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param goodsGroup	商品グループ
	 *
	 * @return 商品グループDTO
	 *
	 * @author kakuta
	 */
	@Arguments( { "company_cd", "goods_group" })
	public GoodsGroupDto selectById(Integer companyCd, String goodsGroup);

	/**
	 * 会社コード・商品グループ・店舗グループNOをキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param goodsGroup	商品グループ
	 * @param tenpoGroupNo	店舗グループNO
	 *
	 * @return 商品グループDTO
	 *
	 * @author kakuta
	 */
	@Arguments( { "company_cd", "goods_group", "tenpo_group_no" })
	public GoodsGroupDto selectById2(Integer companyCd, String goodsGroup, Integer tenpoGroupNo);

	/**
	 * 会社コードと店舗グループNOをキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 *
	 * @return 商品グループリスト
	 *
	 * @author kakuta
	 */
	@Sql(
        "select gg.*, gs.section_name " +
        "from goods_group gg " +
        "left outer join goods_section gs " +
        "on (gs.section_cd = gg.section_cd) " +
        "where " +
        "gg.company_cd = /*companyCd*/ " +
        "and gg.tenpo_group_no = /*tenpoGroupNo*/ " +
        "order by gg.dsp_order asc"
	)
	@Arguments( { "companyCd", "tenpoGroupNo"})
	public List<GoodsGroupDto> selectByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 会社コードと店舗グループNOをキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 *
	 * @return 商品グループリスト
	 *
	 * @author kubota
	 */
	@Sql(
			"SELECT * " +
			"FROM goods_group " +
			"WHERE company_cd = /*companyCd*/ " +
			"	AND tenpo_group_no IN ( " +
			"			SELECT tg.tenpo_group_no " +
			"			FROM tenpo_group AS tg " +
			"				INNER JOIN tenpo_group_mapping AS tgm " +
			"				ON tg.tenpo_group_no=tgm.tenpo_group_no " +
			"			WHERE tgm.office_cd IN ( " +
			"					SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no= /*tenpoGroupNo*/ AND company_cd= /*companyCd*/ " +
			"				) " +
			"				AND tg.tenpo_group_kbn='1' " +
			"				AND tg.company_cd= /*companyCd*/ " +
			"			UNION ALL " +
			"			SELECT tenpo_group_no " +
			"			FROM tenpo_group " +
			"			WHERE tenpo_group_kbn='0' " +
			"				AND company_cd= /*companyCd*/ " +
			"		) " +
			"ORDER BY dsp_order ASC "
		)
	@Arguments( { "companyCd", "tenpoGroupNo"})
	public List<GoodsGroupDto> selectByTenpoGroupNo2(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 会社コードキーに取得
	 *
	 * @param companyCd		会社コード
	 *
	 * @return 商品グループリスト
	 *
	 * @author fukuie
	 */
	@Sql(
			"SELECT *,true AS editFlg, " +
				"COALESCE" +
				"(" +
					"(" +
						"SELECT " +
							"of.of_s_name AS of_short_name " +
						"FROM " +
							" tenpo_group_mapping tgm1 " +
							" INNER JOIN office of " +
								"ON tgm1.office_cd = of.office_cd " +
							" INNER JOIN tenpo_group tg1 " +
								"ON tgm1.tenpo_group_no = tg1.tenpo_group_no " +
						"WHERE " +
							" tgm1.tenpo_group_no = tg.tenpo_group_no " +
							" AND tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
					")" +
					",tg.tenpo_group_name) as tenpo_group_name_disp, " +
					"(SELECT section_name from goods_section AS gs WHERE gs.company_cd = gg.company_cd AND gs.section_cd = gg.section_cd) AS section_name " +
			"FROM goods_group gg " +
				"LEFT JOIN " +
					"tenpo_group tg " +
				"ON " +
					"tg.company_cd = /*companyCd*/ " +
					"AND gg.tenpo_group_no = tg.tenpo_group_no " +
			"WHERE gg.company_cd = /*companyCd*/ "+
			"ORDER BY gg.dsp_order"
		)
	@Arguments( { "companyCd"})
	public List<GoodsGroupDto> selectByCoNo(Integer companyCd);


	/**
	 * 会社コードと店舗グループNOをキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param parentTenpoGroup	親店舗グループNO配列
	 * @param childTenpoGroup	子店舗グループNO配列
	 *
	 * @return 商品グループリスト
	 *
	 * @author fukuie
	 */
	@Sql(
			 "SELECT famtenpo.*,tg.tenpo_group_name AS tenpoGroupName, " +
				"COALESCE" +
				"(" +
					"(" +
						"SELECT " +
							"of.of_s_name AS of_short_name " +
						"FROM " +
							" tenpo_group_mapping tgm1 " +
							" INNER JOIN office of " +
								"ON tgm1.office_cd = of.office_cd " +
							" INNER JOIN tenpo_group tg1 " +
								"ON tgm1.tenpo_group_no = tg1.tenpo_group_no " +
						"WHERE " +
							" tgm1.tenpo_group_no = tg.tenpo_group_no " +
							" AND tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
					")" +
					",tg.tenpo_group_name) as tenpo_group_name_disp, " +
					"(SELECT section_name from goods_section AS gs WHERE gs.company_cd = famtenpo.company_cd AND gs.section_cd = famtenpo.section_cd) AS section_name " +
			 "FROM " +
			 "( " +
			 "SELECT  " +
			 "  oya.*,true AS editFlg " +
			 "FROM " +
			 "  goods_group oya " +
			 "WHERE " +
			 "  oya.company_cd = /*companyCd*/ AND " +
			 "  oya.tenpo_group_no IN /*parentTenpoGroup*/('aaa') " +
			 "UNION ALL " +
			 "SELECT " +
			 "  ko.*,false AS editFlg " +
			 "FROM " +
			 "  goods_group ko " +
			 "WHERE " +
			 "  ko.company_cd = /*companyCd*/ AND " +
			 "  ko.tenpo_group_no IN /*childTenpoGroup*/('aaa') " +
			 ") as famtenpo,tenpo_group tg " +
			 "WHERE famtenpo.tenpo_group_no = tg.tenpo_group_no " +
			 "ORDER BY dsp_order "
		)

	@Arguments( { "companyCd","parentTenpoGroup","childTenpoGroup"})
	public List<GoodsGroupDto> selectByFamCoTenpoNo(Integer companyCd,Integer[] parentTenpoGroup,Integer[] childTenpoGroup);

	/**
	 * 会社コードとオフィスコードをキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 *
	 * @return 商品グループリスト
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
			"ORDER BY gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd"})
	public List<GoodsGroupDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 会社コードとオフィスコードをキーに取得（サービス表示の商品のみ）
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 *
	 * @return 商品グループリスト
	 *
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
			"AND " +
			"(exists (select 1 from goods gs where gs.company_cd = gg.company_cd and gs.gds_goods_group = gg.goods_group and (gs.gds_service_disp_flg = '0' and gs.gds_service_disp_kbn = true)) " +
			"or " +
			"exists ( " +
			"select " +
			"    1 " +
			"from " +
			"    goods gs " +
			"    inner join " +
			"        goods_details gd " +
			"    on  gs.company_cd = gd.company_cd " +
			"    and gs.gds_goods_id = gd.gdd_goods_id " +
			"    and gd.office_cd = /*officeCd*/ " +
			"where " +
			"    gs.company_cd = gg.company_cd " +
			"and gs.gds_goods_group = gg.goods_group " +
			"and gs.gds_service_disp_flg = '1' " +
			"and gd.gdd_livemembers_exclude_shop = true) " +
			") " +
			"ORDER BY gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd"})
	public List<GoodsGroupDto> selectByOfficeCdServiceDisp(Integer companyCd, Integer officeCd);

	/**
	 * 会社コードとオフィスコード、売上区分をキーに取得
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @param salesKbn		売上区分
	 *
	 * @return 商品グループリスト
	 *
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
            "and exists (select 1 from goods gd where gd.company_cd = gg.company_cd " +
            "and gd.gds_goods_group = gg.goods_group and gd.gds_sales_kbn = /*salesKbn*/) " +
			"ORDER BY gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "salesKbn"})
	public List<GoodsGroupDto> selectByOfficeCdAndSalesKbn(Integer companyCd, Integer officeCd, String salesKbn);

	/**
	 * 会社コードとオフィスコードをキーに取得（昇順）
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @param cutGoodsGroupNameSize	商品グループ名カットサイズ
	 *
	 * @return 商品グループリスト
	 *
	 * @author shirokawa
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"/*IF cutGoodsGroupNameSize!=null */" +
			", CASE WHEN /*cutGoodsGroupNameSize*/10 < CHAR_LENGTH( gg.goods_group_name ) THEN " +
				"SUBSTR( gg.goods_group_name,1,/*cutGoodsGroupNameSize*/10 ) || '...' " +
			"ELSE " +
				"COALESCE( gg.goods_group_name, '　' ) " +
			"END AS goodsGroupCutName " +
			"/*END*/ " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
			"ORDER BY gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "cutGoodsGroupNameSize"})
	public List<GoodsGroupDto> selectByOfficeCd2(Integer companyCd, Integer officeCd, Integer cutGoodsGroupNameSize);

	/**
	 * 会社コードとオフィスコードをキーに取得（昇順）
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 *
	 * @return 商品グループリスト
	 *
	 * @author shirokawa
	 */
	@Sql(
			"SELECT " +
			"	gg.goods_group_name AS goodsGroupName, " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
			"ORDER BY gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd"})
	public List<GoodsGroupDto> selectByCoOfCdOutputSalesTotalZero(Integer companyCd, Integer officeCd);

	/**
	 * 会社コードとオフィスコードをキーに取得（昇順）
	 * オフセット・リミット付き
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 *
	 * @return 商品グループリスト
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
			"	Count(1) " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd", "officeCd"})
	public Integer selectCountByOfficeCd3(Integer companyCd, Integer officeCd);

	/**
	 * 会社コードとオフィスコードをキーに取得（昇順）
	 * オフセット・リミット付き
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @param dispCntFrom	オフセット
	 * @param dispCnt		リミット
	 *
	 * @return 商品グループリスト
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
			"ORDER BY gg.dsp_order ASC " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/6 "
			)
	@Arguments( { "companyCd", "officeCd", "dispCntFrom", "dispCnt"})
	public List<GoodsGroupDto> selectByOfficeCd3(Integer companyCd, Integer officeCd, Integer dispCntFrom, Integer dispCnt);

	/**
	 * 会社コードと店舗グループNOから関連店舗グループを取得（昇順）
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 *
	 * @return 商品グループリスト
	 *
	 * @author shirokawa
	 */
	@Sql(
			"SELECT " +
//				"* " +
				"gg.* " +
				",tg.tenpo_group_name as tenpo_group_name " +
			"FROM " +
				"goods_group gg " +
			"LEFT JOIN " +
				"tenpo_group tg " +
			"ON " +
				"gg.tenpo_group_no = tg.tenpo_group_no " +
			"WHERE " +
				"gg.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm1 " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm2 " +
					"ON " +
						"tgm1.company_cd = tgm2.company_cd " +
						"AND tgm1.office_cd = tgm2.office_cd " +
					"WHERE " +
						"tgm1.company_cd = /*companyCd*/ " +
						"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm2.tenpo_group_no = gg.tenpo_group_no" +
				") " +
			"ORDER BY gg.dsp_order ASC, gg.reg_date ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo"})
	public List<GoodsGroupDto> selectRelatedTenpoGroup(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 会社コードと店舗コードで商品グループ取得
	 * @author shimajiri;2010/12/21
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT * FROM goods_group " +
			"WHERE tenpo_group_no IN ( " +
			"	SELECT tg.tenpo_group_no " +
			"	FROM pos_system_manage AS psm " +
			"	LEFT OUTER JOIN tenpo_group_mapping AS tgm " +
			"	ON tgm.company_cd = psm.company_cd " +
			"	AND tgm.office_cd = psm.office_cd " +
			"	LEFT OUTER JOIN tenpo_group AS tg " +
			"	ON tg.company_cd = psm.company_cd " +
			"	AND tg.tenpo_group_no = tgm.tenpo_group_no " +
			"	WHERE psm.company_cd = /*companyCd*/ " +
			"	AND tgm.office_cd = /*officeCd*/ " +
			")"
	)
	@Arguments({"companyCd","officeCd"})
	public List<GoodsGroupDto> selectByCoCdOfCd(Integer companyCd,Integer officeCd);

	/**
	 * 挿入
	 *
	 * @param dto
	 * @return
	 */
	public int insert(GoodsGroupDto dto);

	/**
	 * 更新
	 *
	 * @param dto
	 * @return
	 */
	public int update(GoodsGroupDto dto);

	/**
	 * 会社コードと順序をキーに更新処理
	 *
	 * @param companyCd		会社コード
	 * @param dspOrder		順序
	 *
	 * @author fukuie
	 */
	@Sql(
			 "UPDATE " +
			 "  goods_group " +
			 "SET  " +
			 "  dsp_order = dsp_order + 1  " +
			 "WHERE  " +
			 "  company_cd = /*companyCd*/ AND " +
			 "  dsp_order BETWEEN /*dspOrder*/ AND  " +
			 "  COALESCE(" +
			 "  (SELECT  " +
			 "     gg1.dsp_order -1  " +
			 "   FROM ( " +
			 "     SELECT  " +
			 "       DISTINCT dsp_order " +
			 "     FROM  " +
			 "       goods_group  " +
			 "     WHERE " +
			 "       company_cd = /*companyCd*/ " +
			 "   )gg1 " +
			 "   LEFT JOIN ( " +
			 "     SELECT  " +
			 "       DISTINCT dsp_order + 1 AS add_dsp_order " +
			 "     FROM  " +
			 "       goods_group " +
			 "     WHERE " +
			 "       company_cd = /*companyCd*/ " +
			 "   )gg2 " +
			 "   ON  " +
			 "     gg1.dsp_order = gg2.add_dsp_order " +
			 "   WHERE  " +
			 "     gg2.add_dsp_order IS NULL AND  " +
			 "     gg1.dsp_order > /*dspOrder*/ " +
			 "   ORDER BY  " +
			 "     gg1.dsp_order " +
			 "   LIMIT 1 " +
			 "  ), (SELECT MAX(dsp_order) FROM goods_group WHERE company_cd = /*companyCd*/), /*dspOrder*/)"
		)
	@Arguments( { "companyCd", "dspOrder"})
	public int updateDspOrderAdd(Integer companyCd, Integer dspOrder);


	/**
	 * 削除
	 *
	 * @param dto
	 * @return
	 */
	public int delete(GoodsGroupDto dto);

	/**
	 * ECサイトでの商品グループ（ログインしている場合）
	 * 顧客が所属している顧客グループで金額が設定されている商品の商品グループ
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
        "select " +
        "gdg.* " +
        "FROM " +
        "( " +
        "select g.*, " +
        "gd.gdd_goods_price, " +
        "gd.gdd_point_kbn, " +
        "gd.gdd_manual_point " +
        "from goods g " +
        "inner join tenpo_group_mapping tgm on (g.company_cd = /*companyCd*/ and tgm.office_cd = /*officeCd*/ and g.tenpo_group_no = tgm.tenpo_group_no) " +
        "left join goods_details gd on (g.company_cd = gd.company_cd and g.gds_goods_id = gd.gdd_goods_id and tgm.office_cd = gd.office_cd) " +
        "where g.gds_kokyaku_grp_amount_flg = true and g.gds_sales_kbn = '2' " +
        ") g, " +
        "( " +
        "select gg.goods_group, gg.goods_group_name, gg.dsp_order from goods_group gg inner join tenpo_group_mapping tgm on (gg.tenpo_group_no = tgm.tenpo_group_no) " +
        "where gg.company_cd = /*companyCd*/ " +
        "and tgm.office_cd = /*officeCd*/ " +
        ") gdg, " +
        "( " +
        "select ga.kga_goods_id as kga_goods_id, min(ga.kga_goods_price) as kga_goods_price " +
        "from kokyaku_group_goods_amount ga, kokyaku_kanri_group_link gl " +
        "where ga.company_cd = /*companyCd*/ " +
        "and gl.kokyaku_cd = /*kokyakuCd*/ " +
        "and ga.kokyaku_group_code = gl.kokyaku_group_code " +
        "group by ga.kga_goods_id " +
        ") gda " +
        "where " +
        "g.gds_goods_group = gdg.goods_group " +
        "and g.gds_goods_id = gda.kga_goods_id " +
        "group by goods_group, goods_group_name, dsp_order " +
        "order by dsp_order"
			)
	@Arguments({ "companyCd", "officeCd", "kokyakuCd"})
	public List<GoodsGroupDto> selectECGoodsGroup(Integer companyCd, Integer officeCd, Integer kokyakuCd);

	/**
	 * ECサイトでの商品グループ（ログインしてない場合）
	 * ECサイトのデフォルト顧客グループ（kokyaku_kanri_group.ec_new_kokyaku_attache_flgがtrue）で金額が登録されている商品が対象
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
        "select " +
        "gdg.* " +
        "FROM " +
        "( " +
        "select g.*, " +
        "gd.gdd_goods_price, " +
        "gd.gdd_point_kbn, " +
        "gd.gdd_manual_point " +
        "from goods g " +
        "inner join tenpo_group_mapping tgm on (g.company_cd = /*companyCd*/ and tgm.office_cd = /*officeCd*/ and g.tenpo_group_no = tgm.tenpo_group_no) " +
        "left join goods_details gd on (g.company_cd = gd.company_cd and g.gds_goods_id = gd.gdd_goods_id and tgm.office_cd = gd.office_cd) " +
        "where g.gds_kokyaku_grp_amount_flg = true and g.gds_sales_kbn = '2' " +
        ") g, " +
        "( " +
        "select gg.goods_group, gg.goods_group_name, gg.dsp_order from goods_group gg inner join tenpo_group_mapping tgm on (gg.tenpo_group_no = tgm.tenpo_group_no) " +
        "where gg.company_cd = /*companyCd*/ " +
        "and tgm.office_cd = /*officeCd*/ " +
        ") gdg, " +
        "( " +
        "select ga.kga_goods_id as kga_goods_id, min(ga.kga_goods_price) as kga_goods_price " +
        "from kokyaku_group_goods_amount ga, kokyaku_kanri_group kkg " +
        "where ga.company_cd = /*companyCd*/ " +
        "and kkg.company_cd = /*companyCd*/ " +
        "and kkg.ec_new_kokyaku_attache_flg = true " +
        "and ga.kokyaku_group_code = kkg.kokyaku_group_code " +
        "group by ga.kga_goods_id " +
        ") gda " +
        "where " +
        "g.gds_goods_group = gdg.goods_group " +
        "and g.gds_goods_id = gda.kga_goods_id " +
        "group by goods_group, goods_group_name, dsp_order " +
        "order by dsp_order"
			)
	@Arguments({ "companyCd", "officeCd"})
	public List<GoodsGroupDto> selectNoLoginECGoodsGroup(Integer companyCd, Integer officeCd);


	/**
	 *	店舗グループ（複数）から対象の商品グループをすべて取得
	 *
	 * @param companyCd
	 * @param tenpoGroupNoList
	 * @return
	 */
	@Sql(
        "select * from goods_group where company_cd = /*companyCd*/ and tenpo_group_no in /*tenpoGroupNoList*/(1) " +
		"and exists (select 1 from goods where goods.company_cd = goods_group.company_cd and goods.gds_goods_group = goods_group.goods_group) " +
		"ORDER BY goods_group.dsp_order ASC "
			)
	@Arguments({ "companyCd", "tenpoGroupNoList" })
	public List<GoodsGroupDto> selectByTenpoGroupList(Integer companyCd, List<Integer> tenpoGroupNoList);

	/**
	 *	チケットが登録されている商品グループ
	 *
	 * @param companyCd
	 * @param gdsTicketKbn
	 * @return
	 */
	@Sql(
        "select * from goods_group " +
        "where company_cd = /*companyCd*/ " +
        "and exists (select 1 from goods where " +
        "goods_group.company_cd = goods.company_cd " +
        "and goods_group.goods_group = goods.gds_goods_group " +
        "and gds_ticket_kbn = /*gdsTicketKbn*/)"
			)
	@Arguments({ "companyCd", "gdsTicketKbn" })
	public List<GoodsGroupDto> selectTicketsGoodsGroupList(Integer companyCd, String gdsTicketKbn);

	/**
	 * 会社コードとオフィスコードをキーに取得（商品が登録されている商品グループのみ）
	 *
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 *
	 * @return 商品グループリスト
	 *
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	goods_group gg " +
			"INNER JOIN " +
			"   tenpo_group_mapping tgm " +
			"ON " +
			"   gg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"	gg.company_cd = /*companyCd*/ " +
			"AND " +
			"   tgm.office_cd = /*officeCd*/ " +
			"and exists (select 1 from goods where goods.company_cd = gg.company_cd and goods.gds_goods_group = gg.goods_group) " +
			"ORDER BY gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd"})
	public List<GoodsGroupDto> selectExistsGoodsByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループ（配下の店舗グループ含む）から取得（指定の売上区分の商品がある商品グループのみ）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param salesKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"gg.* " +
			"FROM " +
				"goods_group gg " +
			"WHERE " +
				"gg.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm1 " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm2 " +
					"ON " +
						"tgm1.company_cd = tgm2.company_cd " +
						"AND tgm1.office_cd = tgm2.office_cd " +
					"WHERE " +
						"tgm1.company_cd = /*companyCd*/ " +
						"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm2.tenpo_group_no = gg.tenpo_group_no" +
				") " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"goods g " +
					"WHERE " +
						"g.company_cd = /*companyCd*/ " +
						"AND g.gds_sales_kbn = /*salesKbn*/ " +
						"AND g.gds_goods_group = gg.goods_group " +
				") " +
			"ORDER BY gg.dsp_order ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "salesKbn"})
	public List<GoodsGroupDto> selectByTenpoGroupNoSalesKbn(Integer companyCd, Integer tenpoGroupNo, String salesKbn);

	/**
	 * 指定の売上区分の商品がある商品グループのみ
	 * @param companyCd
	 * @param salesKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"gg.* " +
			"FROM " +
				"goods_group gg " +
			"WHERE " +
				"gg.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"goods g " +
					"WHERE " +
						"g.company_cd = /*companyCd*/ " +
						"AND g.gds_sales_kbn = /*salesKbn*/ " +
						"AND g.gds_ticket_kbn = /*gdsTicketKbn*/ " +
						"AND g.gds_goods_group = gg.goods_group " +
				") " +
			"ORDER BY gg.dsp_order ASC ")
	@Arguments( { "companyCd", "salesKbn", "gdsTicketKbn" })
	public List<GoodsGroupDto> selectBySalesKbn(Integer companyCd, String salesKbn, String gdsTicketKbn);

	/**
	 * 店舗番号に紐づく店舗のグループを取得する
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(" SELECT  " +
			"  * " +
			" FROM ( " +
			" 	SELECT " +
			" 	 gg.*  " +
			" 	FROM " +
			" 	 goods_group gg " +
			" 	WHERE " +
			" 	 gg.company_cd = /*company_cd*/ " +
			" 	AND gg.tenpo_group_no = /*tenpo_group_no*/ " +
			" 	UNION ALL " +
			" 	SELECT " +
			" 	 gg.*  " +
			" 	FROM " +
			" 	 goods_group gg " +
			" 	INNER JOIN tenpo_group tg ON " +
			" 	 gg.company_cd = tg.company_cd " +
			" 	AND gg.tenpo_group_no = tg.tenpo_group_no " +
			" 	AND tg.company_cd = /*company_cd*/ " +
			" 	AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "' " +
			" ) un_gg " +
			" ORDER BY  " +
			"  dsp_order ASC ")
	@Arguments( { "company_cd", "tenpo_group_no"})
	public List<GoodsGroupDto> selectByTenpoGroupNoWithAll(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 部門に属するグループを取得する
	 * @param companyCd
	 * @param sectionCd
	 * @return
	 */
	@Sql(" SELECT " +
			"  * " +
			" FROM " +
			"  goods_group " +
			" WHERE " +
			"  company_cd = /*company_cd*/ " +
			" AND section_cd = /*section_cd*/ ")
	@Arguments( { "company_cd", "section_cd"})
	public List<GoodsGroupDto> selectBySectionId(Integer companyCd, Integer sectionCd);

	/**
	 * 会社コードにより取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from goods_group where company_cd = /*company_cd*/ order by dsp_order"
			)
	@Arguments( { "company_cd" })
	public List<GoodsGroupDto> selectByCompanyCd(Integer companyCd);


	@Sql(	"SELECT " +
			"gg.* " +
		"FROM " +
			"goods_group gg " +
		"WHERE " +
			"gg.company_cd = /*companyCd*/ " +
			"AND EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"tenpo_group_mapping tgm1 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm2 " +
				"ON " +
					"tgm1.company_cd = tgm2.company_cd " +
					"AND tgm1.office_cd = tgm2.office_cd " +
				"WHERE " +
					"tgm1.company_cd = /*companyCd*/ " +
					"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm2.tenpo_group_no = gg.tenpo_group_no" +
			") " +
			" AND ( (EXISTS( SELECT * FROM goods g " +
					"INNER JOIN course_tickets cot ON cot.company_cd=g.company_cd " +
					"AND cot.goods_id=g.gds_goods_id " +
					"WHERE g.company_cd = /*companyCd*/ " +
					"AND g.gds_sales_kbn = /*salesKbn*/ " +
					"AND g.gds_goods_group = gg.goods_group ) " +
					") " +
					"OR " +
					"(EXISTS( SELECT * FROM goods g " +
					"INNER JOIN charge_tickets cht ON cht.company_cd=g.company_cd " +
					"AND cht.goods_id=g.gds_goods_id " +
					"WHERE g.company_cd = /*companyCd*/ " +
					"AND g.gds_sales_kbn = /*salesKbn*/ " +
					"AND g.gds_goods_group = gg.goods_group ) )" +
					")" +
		"ORDER BY gg.dsp_order ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "salesKbn"})
	public List<GoodsGroupDto> selectCourseAndChargeTicketsByTenpoGroupNoSalesKbn(Integer companyCd, Integer tenpoGroupNo, String salesKbn);
}
