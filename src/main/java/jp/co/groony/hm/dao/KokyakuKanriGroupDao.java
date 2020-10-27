package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuKanriGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 顧客管理グループテーブルDAO
 * @author kakuta
 *
 */
@S2Dao(bean=KokyakuKanriGroupDto.class)
public interface KokyakuKanriGroupDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<KokyakuKanriGroupDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param meilGrpCd
	 * @return
	 */
	@Arguments("kokyaku_group_code")
	public KokyakuKanriGroupDto selectById(Integer kokyakuGroupCode);

	/**
	 * 会社コード検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_kanri_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"dsp_order "
			)
	@Arguments("company_cd")
	public List<KokyakuKanriGroupDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("kokyakuGroupCode")
	public int insert(KokyakuKanriGroupDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuKanriGroupDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuKanriGroupDto dto);

	/**
	 * 会社コードによる件数検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku_kanri_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments({ "companyCd" })
	public int selectKokyakuKanriGroupCntByCompanyCd( Integer companyCd );

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"kokyaku_kanri_group.*, " +
				"ilay.item_row_cnt " +
			"FROM " +
				"kokyaku_kanri_group left outer join " +
				"(select company_cd, kokyaku_group_code, count(row_no) as item_row_cnt from kokyaku_group_item_layout where company_cd = /*companyCd*/ group by company_cd, kokyaku_group_code) as ilay " +
				"on (kokyaku_kanri_group.company_cd = ilay.company_cd and kokyaku_kanri_group.kokyaku_group_code = ilay.kokyaku_group_code) " +
			"WHERE " +
				"kokyaku_kanri_group.company_cd = /*companyCd*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_DISPORDER_ASC*/ ORDER BY kokyaku_kanri_group.dsp_order ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_DISPORDER_DESC*/ ORDER BY kokyaku_kanri_group.dsp_order DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_CD_ASC*/ ORDER BY kokyaku_kanri_group.kokyaku_group_code ASC, kokyaku_kanri_group.dsp_order ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_CD_DESC*/ ORDER BY kokyaku_kanri_group.kokyaku_group_code DESC, kokyaku_kanri_group.dsp_order DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_NAME_ASC*/ ORDER BY kokyaku_kanri_group.kokyaku_group_name ASC, kokyaku_kanri_group.dsp_order ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_NAME_DESC*/ ORDER BY kokyaku_kanri_group.kokyaku_group_name DESC, kokyaku_kanri_group.dsp_order ASC /*END*/" +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuKanriGroupDto> selectKokyakuKanriGroupByCompanyCd( Integer companyCd, String sortType, int dispCntFrom, int dispCnt );

	/**
	 * 顧客グループコードによる件数検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku_kanri_group " +
			"WHERE " +
				"kokyaku_group_code = /*kokyakuGroupCode*/ "
			)
	@Arguments({ "kokyakuGroupCode" })
	public int selectCntByKokyakuGroupCode( Integer kokyakuGroupCode );

	/**
	 * 顧客グループコードよる検索
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_kanri_group " +
			"WHERE " +
				"kokyaku_group_code = /*kokyakuGroupCode*/ "
			)
	@Arguments("kokyakuGroupCode")
	public KokyakuKanriGroupDto selectByKokyakuGroupCode(Integer kokyakuGroupCode);
	
	/**
	 * 顧客グループコードと会社コードによる検索
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_kanri_group " +
			"WHERE " +
				"kokyaku_group_code = /*kokyakuGroupCode*/ " +
				"AND company_cd = /*companyCd*/ "
			)
	@Arguments({"kokyakuGroupCode","companyCd"})
	public KokyakuKanriGroupDto selectByIdAndcompanyCd(Integer kokyakuGroupCode, Integer companyCd);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments({"skey"})
	public int selCntBySchKey(KokyakuKanriGroupSKey skey);

	/**
	 * 検索キー項目によるデータ取得
	 * @return
	 */
	@SqlFile
	@Arguments({"skey", "sortType", "dispCntFrom", "dispCnt"})
	public List<KokyakuKanriGroupDto> selPageBySchKey(KokyakuKanriGroupSKey skey, String sortType, int dispCntFrom, int dispCnt);


	/**
	 * 顧客が所属している、かつ顧客グループが登録されている顧客グループ
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
        "select " +
        "kkg.* " +
        "from " +
        "kokyaku_kanri_group_link kgl, kokyaku_kanri_group kkg " +
        "where kgl.kokyaku_cd = /*kokyakuCd*/ " +
        "and kkg.company_cd = /*companyCd*/ " +
        "and kkg.kokyaku_group_code = kgl.kokyaku_group_code " +
        "and exists " +
        "(select 1 from kokyaku_group_item_layout kgi " +
        "where kgi.company_cd = kkg.company_cd " +
        "and kgi.kokyaku_group_code = kkg.kokyaku_group_code) " +
        "order by kkg.dsp_order"
			)
	@Arguments( { "companyCd", "kokyakuCd" })
	public List<KokyakuKanriGroupDto> selectExistsItemByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * 顧客グループ項目が登録されている顧客グループ
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "select " +
        "kkg.* " +
        "from " +
        "kokyaku_kanri_group kkg " +
        "where kkg.company_cd = /*companyCd*/ " +
        "and exists " +
        "(select 1 from kokyaku_group_item kgi " +
        "where kgi.company_cd = kkg.company_cd " +
        "and kgi.kokyaku_group_code = kkg.kokyaku_group_code " +
        "and (kgi.kgi_item_search_flg = true or kgi.kgi_item_notice_kbn != '0')) " +
        "order by kkg.dsp_order"
			)
	@Arguments( { "companyCd" })
	public List<KokyakuKanriGroupDto> selectExistsSearchItemByCompanyCd(Integer companyCd);

	/**
	 * [ECサイトから登録された顧客の所属グループフラグ]を全てfalseに更新
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "update kokyaku_kanri_group set ec_new_kokyaku_attache_flg = false where company_cd = /*companyCd*/"
			)
	@Arguments( { "companyCd" })
	public void updateAllFalseEcNewKokyakuAttacheFlg(Integer companyCd);

	/**
	 * [ECサイトから登録された顧客の所属グループ]を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "select * from kokyaku_kanri_group where company_cd = /*companyCd*/ and ec_new_kokyaku_attache_flg = true"
			)
	@Arguments( { "companyCd" })
	public KokyakuKanriGroupDto selectEcNewKokyakuAttacheGroup(Integer companyCd);
}
