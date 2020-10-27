package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客管理グループテーブルDAO
 * @author kakuta
 *
 */
@S2Dao(bean=KokyakuKanriGroupLinkDto.class)
public interface KokyakuKanriGroupLinkDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<KokyakuKanriGroupLinkDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param kokyakuGroupCode
	 * @param kokyakuCd
	 * @return
	 */
	@Arguments( {"kokyaku_group_code", "kokyaku_cd"} )
	public KokyakuKanriGroupLinkDto selectById(Integer kokyakuGroupCode, Integer kokyakuCd);

	/**
	 * 顧客コード検索
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_kanri_group_link " +
			"WHERE " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments("kokyaku_cd")
	public List<KokyakuKanriGroupLinkDto> selectByKokyakuCd(Integer kokyakuCd);

	/**
	 * 顧客コードによる件数検索
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku_kanri_group_link " +
			"WHERE " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({ "kokyakuCd" })
	public int selectCountByKokyakuCd( Integer kokyakuCd );

	/**
	 * 顧客グループコードよる検索
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_kanri_group_link " +
			"WHERE " +
				"kokyaku_group_code = /*kokyakuGroupCode*/ "
			)
	@Arguments("kokyakuGroupCode")
	public List<KokyakuKanriGroupLinkDto> selectByKokyakuGroupCode(Integer kokyakuGroupCode);

	/**
	 * 顧客グループコードによる件数検索
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku_kanri_group_link " +
			"WHERE " +
				"kokyaku_group_code = /*kokyakuGroupCode*/ "
			)
	@Arguments({ "kokyakuGroupCode" })
	public int selectCountByKokyakuGroupCode( Integer kokyakuGroupCode );

	/**
	 * 顧客グループコードによる件数検索
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"a.kokyaku_group_code, a.kokyaku_cd, b.kokyaku_group_name, " +
				"a.reg_user, a.reg_date, a.upd_user, a.upd_date " +
			"FROM " +
				"kokyaku_kanri_group_link a INNER JOIN kokyaku_kanri_group b " +
				"ON a.kokyaku_group_code = b.kokyaku_group_code " +
			"WHERE " +
				"a.kokyaku_cd = /*kokyakuCd*/ "+
			"ORDER BY "+
				"b.dsp_order "
			)
	@Arguments({ "kokyakuCd" })
	public List<KokyakuKanriGroupLinkDto> selectKokyakuGroupNameByKokyakuCd( Integer kokyakuCd );

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(KokyakuKanriGroupLinkDto dto);


	@Sql(
			"INSERT INTO kokyaku_kanri_group_link(" +
				"kokyaku_group_code" +
				", kokyaku_cd" +
				", reg_user" +
				", reg_date" +
				", upd_user" +
				", upd_date)" +
				" SELECT " +
				"/*kokyakuGroupCode*/" +
				",kati.kokyaku_cd" +
				",/*userId*/" +
				",current_timestamp" +
				",/*userId*/" +
				",current_timestamp " +
				" from ko_atonece_tmp_individual kati" +
				" WHERE kati.session_id = /*sessionId*/" +
				" AND NOT EXISTS(SELECT kokyaku_cd FROM kokyaku_kanri_group_link WHERE kokyaku_group_code = /*kokyakuGroupCode*/ AND kokyaku_cd = kati.kokyaku_cd)"
	)
	@Arguments( { "sessionId", "kokyakuGroupCode" ,"userId" } )
	public int insertAtonece(String sessionId, Integer kokyakuGroupCode, String userId);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuKanriGroupLinkDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuKanriGroupLinkDto dto);

	/**
	 * 顧客コードによる削除
	 * 排他制御しません。
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("DELETE FROM kokyaku_kanri_group_link WHERE kokyaku_cd = /*kokyakuCd*/")
	@Arguments( { "kokyakuCd" })
	public int deleteByKokyakuCd( Integer kokyakuCd );

	/**
	 * 主キーによる削除排他制御しません。
	 * @return
	 */
	@Sql("DELETE FROM kokyaku_kanri_group_link WHERE kokyaku_group_code = /*kokyakuGroupCode*/ AND kokyaku_cd = /*kokyakuCd*/")
	@Arguments( {"kokyakuGroupCode", "kokyakuCd"} )
	public int deleteById(Integer kokyakuGroupCode, Integer kokyakuCd);

	/**
	 * 一括設定の削除
	 * @param sessionId
	 * @param companyCd
	 * @return
	 */
	@Sql("DELETE FROM kokyaku_kanri_group_link kkgl" +
			" WHERE EXISTS(" +
				" SELECT kokyaku_cd FROM ko_atonece_tmp_individual kati" +
				" WHERE kkgl.kokyaku_cd = kati.kokyaku_cd" +
				" AND kati.session_id = /*sessionId*/)" +
			" AND EXISTS(" +
				" SELECT kokyaku_group_code FROM kokyaku_kanri_group kkg" +
				" WHERE kkgl.kokyaku_group_code = kkg.kokyaku_group_code" +
				" AND kkg.company_cd = /*companyCd*/)"
	)
	@Arguments( { "sessionId", "companyCd" })
	public int deleteByAtonece(String sessionId, Integer companyCd);


}
