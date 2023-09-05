/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TenpoGroupDto;

/**
 * 店舗グループ
 * @author matsuda
 */
@S2Dao(bean=TenpoGroupDto.class)
public interface TenpoGroupDao {

	/**
	 * @return
	 */
	public List<TenpoGroupDto> selectAll();

	/**
	 * 店舗グループ取得<BR/>
	 * <BR/>
	 *
	 * @param tenpoGroupNo	店舗グループNO
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"select * from tenpo_group where tenpo_group_no = /*tenpoGroupNo*/"
			)
	@Arguments( { "tenpoGroupNo" } )
	public TenpoGroupDto selectById(Integer tenpoGroupNo);

	/**
	 * 会社コードをキーに店舗グループ取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @return
	 *
	 * @author kakuta
	 */
	@Arguments( { "company_cd" } )
	public List<TenpoGroupDto> selectByCompanyCd(Integer companyCdo);

	/**
	 * 店舗グループ取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"select * from tenpo_group where company_cd = /*companyCd*/ AND tenpo_group_no = /*tenpoGroupNo*/"
			)
	@Arguments( { "companyCd", "tenpoGroupNo" } )
	public TenpoGroupDto selectByCompanyCdTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 会社コードをキーに店舗グループの件数を取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"tenpo_group tg  " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" } )
	public int selectCntByCompanyCd(Integer companyCdo);

	/**
	 * 会社コードをキーに店舗グループ取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param offset		開始位置
	 * @param limit			件数
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"tenpo_group tg  " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ " +
			"ORDER BY tg.tenpo_group_no " +
			"OFFSET /*offset*/ LIMIT /*limit*/ "
			)
	@Arguments( { "companyCd", "offset", "limit" } )
	public List<TenpoGroupDto> selectOnCompanyCd(Integer companyCdo, int offset, int limit);

	/**
	 * 会社コードをキーに全店・単独店舗以外の店舗グループの件数を取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"tenpo_group tg  " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ " +
			"AND " +
				"tg.tenpo_group_kbn is null " +
			"/*IF oyaTenpoGroupNo == null*/ " +
			"AND " +
				"tg.oya_tenpo_group_no is null " +
			"-- ELSE " +
			"AND " +
				"tg.oya_tenpo_group_no = /*oyaTenpoGroupNo*/ " +
			"/*END*/ "
			)
	@Arguments( { "companyCd", "oyaTenpoGroupNo" } )
	public int selectGroupCntByCompanyCd(Integer companyCdo, Integer oyaTenpoGroupNo);

	/**
	 * 会社コードをキーに全店・単独店舗以外の店舗グループ取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd			会社コード
	 * @param oyaTenpoGroupNo	親店舗グループNO
	 * @param offset			開始位置
	 * @param limit				件数
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
				"* " +
				",dsp_order AS dspOrderBackup " +
			"FROM " +
				"tenpo_group tg  " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ " +
			"AND " +
				"tg.tenpo_group_kbn is null " +
			"/*IF oyaTenpoGroupNo == null*/ " +
			"AND " +
				"tg.oya_tenpo_group_no is null " +
			"-- ELSE " +
			"AND " +
				"tg.oya_tenpo_group_no = /*oyaTenpoGroupNo*/ " +
			"/*END*/ " +
			"ORDER BY tg.dsp_order, tg.tenpo_group_no " +
			"/*IF offset != null*/ OFFSET /*offset*/ /*END*/ " +
			"/*IF limit != null*/ LIMIT /*limit*/ /*END*/ "
			)
	@Arguments( { "companyCd", "oyaTenpoGroupNo", "offset", "limit" } )
	public List<TenpoGroupDto> selectGroupOnCompanyCd(Integer companyCdo, Integer oyaTenpoGroupNo, Integer offset, Integer limit);

	/**
	 *
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.* " +
			"FROM " +
				"tenpo_group tg INNER JOIN hansoku_user hu ON tg.tenpo_group_no = hu.tenpo_group_no " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND " +
				"tg.tenpo_group_kbn = '0'"
			)
	@Arguments( { "companyCd" })
	public TenpoGroupDto selectTenpoGroupKbn( Integer companyCd );



	/**
	 * 所属店舗グループ取得
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.*, " +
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
					"),tg.tenpo_group_name ) as tenpo_group_name_disp " +
			"FROM " +
				"tenpo_group tg INNER JOIN hansoku_user hu ON tg.tenpo_group_no = hu.tenpo_group_no " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND " +
				"hu.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId" })
	public TenpoGroupDto selectSyozokuTenpoGroup( Integer companyCd, String haUserId );


	/**
	 * 所属店舗グループ取得
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"tenpo_group tg INNER JOIN hansoku_user hu ON tg.tenpo_group_no = hu.tenpo_group_no " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND " +
				"hu.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId" })
	public Integer selectSyozokuTenpoGroupCount( Integer companyCd, String haUserId );



	/**
	 * 権限内グループ店舗店舗グループリスト取得（権限全店舗）
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.* " +
			"FROM " +
				"tenpo_group tg " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND tg.oya_tenpo_group_no IS NULL " +
				"AND ( tg.tenpo_group_kbn IS NULL OR  tg.tenpo_group_kbn = '' ) "
			)
	@Arguments( { "companyCd" })
	public List<TenpoGroupDto> selectGroupTenpoByKengenAll( Integer companyCd );

	/**
	 * 店舗グループリスト取得（子グループ店舗）
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.*, " +
				"tg.tenpo_group_name AS tenpo_group_name_disp " +
			"FROM " +
				" tenpo_group tg " +
			"WHERE " +
				" tg.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY dsp_order, tenpo_group_no"
			)
	@Arguments( { "tenpoGroupNo" })
	public List<TenpoGroupDto> selectGroupTenpoByTenpoGroup( Integer tenpoGroupNo );

	/**
	 * 店舗グループリスト取得（単独店舗）
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.*, " +
				"COALESCE(of.of_s_name, tg.tenpo_group_name) AS tenpo_group_name_disp " +
			"FROM " +
				"( SELECT * FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) AS tgm1 " +
				" INNER JOIN tenpo_group_mapping tgm2 ON tgm1.office_cd = tgm2.office_cd " +
				" INNER JOIN office of ON tgm2.office_cd = of.office_cd " +
				" INNER JOIN tenpo_group tg ON tgm2.tenpo_group_no = tg.tenpo_group_no " +
			"WHERE " +
				" tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
			"ORDER BY " +
				"of.of_sort_no, of.office_cd"
			)
	@Arguments( { "tenpoGroupNo" })
	public List<TenpoGroupDto> selectOneTenpoByTenpoGroup( Integer tenpoGroupNo );

	/**
	 * 店舗グループリスト取得（全店舗＆単独店舗）
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.* " +
			"FROM " +
				"tenpo_group tg " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ " +
				"AND tg.tenpo_group_kbn IN ('"+ HmConst.TENPO_GROUP_KBN_ALL +"', '" + HmConst.TENPO_GROUP_KBN_ONE + "') " +
			"ORDER BY " +
				"tg.tenpo_group_kbn ASC " +
				",(" +
					"SELECT " +
						"MIN(of.of_sort_no)" +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"INNER JOIN " +
						"office of " +
					"ON " +
						"tgm.office_cd = of.office_cd " +
					"WHERE " +
						"tgm.tenpo_group_no = tg.tenpo_group_no" +
				") ASC, " +
				"(" +
					"SELECT " +
						"MIN(of.office_cd)" +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"INNER JOIN " +
						"office of " +
					"ON " +
						"tgm.office_cd = of.office_cd " +
					"WHERE " +
						"tgm.tenpo_group_no = tg.tenpo_group_no" +
				") ASC "
			)
	@Arguments( { "companyCd" })
	public List<TenpoGroupDto> selectAllAndOneTenpo(Integer companyCd);

	/**
	 * 全店舗の店舗グループ番号取得
	 * @author shirokawa
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.tenpo_group_no " +
			"FROM " +
				"tenpo_group tg " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ AND " +
				"tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ALL +"' "
			)
	@Arguments( { "companyCd" })
	public Integer getAllTenpoGroupNo( Integer companyCd );

	/**
	 * 店舗グループNOシーケンスを取得する
	 * @return tenpo_group_no
	 */
	@Sql( "SELECT CURRVAL('tenpo_group_tenpo_group_no_seq') AS seq")
	public Integer getCurrvalTenpoGroupNoSeq();

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("tenpoGroupNo")
	public int insert(TenpoGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int insert2(TenpoGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(TenpoGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(TenpoGroupDto dto);

	/**
	 * @author fukuie
	 * @return
	 */
	@Sql(
			"SELECT tg.*, tgm.office_cd " +
			"FROM tenpo_group tg " +
			"INNER JOIN tenpo_group_mapping tgm " +
			"ON tg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE tenpo_group_kbn = '1' " +
			"AND office_cd = /*officeCd*/ "
			)
	@Arguments( { "office_cd" })
	public TenpoGroupDto selectByGroupKbn(int officeCd);

	/**
	 * 店舗グループ番号シーケンスカレント取得
	 * @author fukuie
	 * @return
	 */
	@Sql("SELECT CURRVAL('tenpo_group_tenpo_group_no_seq') AS SEQ")
	public Integer getCurrvalTgNoSeq();

	/**
	 * 店舗グループ番号シーケンスネクスト取得
	 * @author fukuie
	 * @return
	 */
	@Sql("SELECT NEXTVAL('tenpo_group_tenpo_group_no_seq') AS SEQ")
	public Integer getNextvalTgNoSeq();

	/**
	 * 店舗グループの情報を取得
	 * @author fukuie
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.tenpo_group_name " +
			"FROM " +
				"tenpo_group tg " +
			"WHERE " +
				"tg.tenpo_group_no = /*tenpoGroupNo*/ "
			)
	@Arguments( { "tenpoGroupCd" })
	public String getTenpoGroupName( Integer tenpoGroupNo );

	/**
	 * オフィスコードをキーに店舗グループ取得
	 * @author fukuie
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"tenpo_group tg " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tg.tenpo_group_no = tgm.tenpo_group_no AND " +
				"tgm.office_cd = /*officeCd*/ "
			)
	@Arguments( { "officeCd" })
	public List<TenpoGroupDto> selectByOfficeCd(Integer officeCd);

	/**
	 * 削除店舗一覧から不要になる店舗グループの一覧を取得する
	 * @param companyCd
	 * @param delTenpoGroupNoItems
	 * @return
	 */
	@Sql(
			"SELECT " +
				"DISTINCT tg.* " +
			"FROM " +
				"tenpo_group tg " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tg.company_cd = tgm.company_cd " +
				"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ " +
				"AND tg.tenpo_group_kbn IS NULL " +
				"AND NOT EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping delTgm " +
					"WHERE " +
						"delTgm.company_cd = /*companyCd*/ " +
						"/*IF delTenpoGroupNoItems != null && delTenpoGroupNoItems.size() > 0*/" +
						"AND delTgm.office_cd NOT IN /*delTenpoGroupNoItems*/(0) " +
						"/*END*/" +
						"AND tgm.tenpo_group_no = delTgm.tenpo_group_no " +
				") "
			)
	@Arguments( { "companyCd", "delTenpoGroupNoItems" })
	public List<TenpoGroupDto> selectDeleteTenpoGroup(Integer companyCd ,List<Integer> delTenpoGroupNoItems);

	/**
	 * 略称を含めた店舗グループを取得する
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"select " +
				"g.*, " +
				"COALESCE" +
				"(" +
					"(" +
						"SELECT " +
							"of.of_s_name AS of_short_name " +
						"FROM " +
							" tenpo_group_mapping tgm1 " +
							" INNER JOIN office of " +
								"ON tgm1.office_cd = of.office_cd " +
							" INNER JOIN tenpo_group tg " +
								"ON tgm1.tenpo_group_no = tg.tenpo_group_no " +
						"WHERE " +
							" tgm1.tenpo_group_no = g.tenpo_group_no " +
							" AND tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
					"),g.tenpo_group_name ) as tenpo_group_name_disp " +
			"from " +
				"tenpo_group g " +
			"where " +
				"g.tenpo_group_no = /*tenpoGroupNo*/"
			)
	@Arguments( { "tenpoGroupNo" } )
	public TenpoGroupDto selectByIdWithOfficeShortName(Integer tenpoGroupNo);

	/**
	 * 所属店舗グループ取得
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
			"    tgm.tenpo_group_no, " +
			"COALESCE(of.of_s_name, tg.tenpo_group_name ) as tenpo_group_name_disp " +
			"FROM " +
			"    tenpo_group_mapping tgm " +
			"    INNER JOIN office of " +
			"    USING " +
			"        (office_cd) " +
			"    INNER JOIN " +
			"        tenpo_group tg " +
			"    USING " +
			"        (tenpo_group_no) " +
			"WHERE " +
			"    tgm.company_cd = /*companyCd*/ " +
			"AND tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
			"AND NOT EXISTS ( " +
			"        SELECT " +
			"            * " +
			"        FROM " +
			"/*IF goodsKbn==1*/ " +
			"            goods_details gd " +
			"-- ELSE     goods_work_details gd " +
			"/*END*/" +
			"        WHERE " +
			"            tgm.company_cd = gd.company_cd " +
			"        AND tgm.office_cd = gd.office_cd " +
			"/*IF goodsKbn==1*/ " +
			"        AND gd.gdd_goods_id = /*goodsId*/ " +
			"-- ELSE AND gd.gwd_goods_work_id = /*goodsId*/ " +
			"/*END*/" +
			"    ) " +
			"ORDER BY " +
			"    tgm.office_cd "
			)
	@Arguments({"companyCd", "goodsId", "goodsKbn" })
	public List<TenpoGroupDto> selectExcludeShopName(Integer companyCd, String goodsId, String goodsKbn);

	/**
	 * 店舗グループ名で検索
	 * 店舗グループNOの昇順で最初の1件を返す
	 * @return
	 */
	@Sql(
		"select * from tenpo_group where company_cd = /*companyCd*/ and tenpo_group_name = /*tenpoGroupName*/ order by tenpo_group_no limit 1"
			)
	@Arguments({ "companyCd", "tenpoGroupName" })
	public TenpoGroupDto selectByTenpoGroupName(Integer companyCd, String tenpoGroupName);

	/**
	 * 単独店舗以外の店舗グループ取得
	 *
	 * @return
	 */
	@Sql(
        "select * from tenpo_group " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and (tenpo_group_kbn = '0' or tenpo_group_kbn is null)"
			)
	@Arguments({ "companyCd" })
	public List<TenpoGroupDto> selectExceptSingle(Integer companyCd);

	/**
	 * 全店店舗グループ取得
	 * @return
	 */
	@Sql(
		"select * from tenpo_group where company_cd = /*companyCd*/ and tenpo_group_kbn = '0'"
			)
	@Arguments({"companyCd" })
	public TenpoGroupDto selectWholeOfficeGroup(Integer companyCd);

	/**
	 * 店舗ｸﾞﾙｰﾌﾟに含まれる単独店舗ｸﾞﾙｰﾌﾟを取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.* " +
				",COALESCE(o.of_s_name, tg.tenpo_group_name ) as tenpo_group_name_disp " +
			"FROM tenpo_group tg " +

			"INNER JOIN tenpo_group_mapping tgm " +
			"ON tg.company_cd = tgm.company_cd " +
			"AND tg.tenpo_group_no = tgm.tenpo_group_no " +

			"INNER JOIN office o " +
			"ON tgm.company_cd = o.company_cd " +
			"AND tgm.office_cd = o.office_cd " +

			"WHERE tg.company_cd = /*companyCd*/ " +
			"AND tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
			"AND EXISTS ( " +
				"SELECT tgm2.* " +
				"FROM tenpo_group_mapping tgm2 " +
				"WHERE tgm2.company_cd = /*companyCd*/ " +
				"AND tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND tgm2.company_cd = tgm.company_cd " +
				"AND tgm2.office_cd = tgm.office_cd " +
			") " +
			"ORDER BY o.of_sort_no "
	)
	@Arguments({"companyCd", "tenpoGroupNo" })
	public List<TenpoGroupDto> selectTenpoGroupKbnOne(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 店舗コードをキーに店舗グループを取得
	 * @return
	 */
	@Sql(
			"SELECT tg.* " +
			"FROM tenpo_group tg " +

			"INNER JOIN tenpo_group_mapping tgm " +
			"ON tg.company_cd = tgm.company_cd " +
			"AND tg.tenpo_group_no = tgm.tenpo_group_no " +

			"WHERE tg.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ " +
			"ORDER BY tg.tenpo_group_no "
			)
	@Arguments({"companyCd", "officeCd"})
	public List<TenpoGroupDto> selectListByOfficeCd(Integer companyCd, Integer officeCd);

	@Sql(
			"SELECT tg.*,tgm.office_cd FROM tenpo_group tg INNER JOIN tenpo_group_mapping tgm ON tg.company_cd=tgm.company_cd AND " +
			" tg.tenpo_group_no=tgm.tenpo_group_no WHERE tg.tenpo_group_no = /*tenpoGroupNo*/"
			)
	@Arguments( { "tenpoGroupNo" } )
	public TenpoGroupDto selectGroupMappingById(Integer tenpoGroupNo);

	/**
	 * 店舗ｸﾞﾙｰﾌﾟNoから単独店舗ｸﾞﾙｰﾌﾟをリストで取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tg.* " +
				",o.office_cd as office_cd " +
				",COALESCE(o.of_s_name, tg.tenpo_group_name ) as tenpo_group_name_disp " +
			"FROM tenpo_group tg " +

			"INNER JOIN tenpo_group_mapping tgm " +
			"ON tg.company_cd = tgm.company_cd " +
			"AND tg.tenpo_group_no = tgm.tenpo_group_no " +

			"INNER JOIN office o " +
			"ON tgm.company_cd = o.company_cd " +
			"AND tgm.office_cd = o.office_cd " +

			"WHERE tg.company_cd = /*companyCd*/ " +
			"AND tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
			"AND tg.tenpo_group_no IN /*tenpoGroupNo*/(0) " +
			"ORDER BY o.of_sort_no "
	)
	@Arguments({"companyCd", "tenpoGroupNo" })
	public List<TenpoGroupDto> selectTenpoGroupList(Integer companyCd, List<Integer> tenpoGroupNo);

	/*
	 * 店舗グループに所属している店舗の単独店舗グループNOリストを取得する。
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループNO
	 * @return 単独店舗グループNOリスト
	 */
	@Sql(
		"SELECT " +
		"	tg.tenpo_group_no " +
//		"	, tgm.office_cd " +
		"FROM tenpo_group tg " +
		"INNER JOIN tenpo_group_mapping tgm " +
		"ON tgm.company_cd = tg.company_cd " +
		"AND tgm.tenpo_group_no = tg.tenpo_group_no " +
		"AND tg.tenpo_group_kbn = '1' " +
		"WHERE tg.company_cd = /*companyCd*/12289 " +
		"AND EXISTS ( " +
		"	SELECT 1 " +
		"	FROM tenpo_group_mapping tgm2 " +
		"	WHERE tgm2.company_cd = tgm.company_cd " +
		"	AND tgm2.office_cd = tgm.office_cd " +
		"	AND tgm2.tenpo_group_no = /*tenpoGroupNo*/12291 " +
		");"
	)
	@Arguments({"companyCd", "tenpoGroupNo" })
	public List<Integer> selectOneTenpoNoList(Integer companyCd, Integer tenpoGroupNo);
}
