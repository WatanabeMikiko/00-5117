/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客所属店舗マッピングDTO
 * @author kakuta
 *
 */
@S2Dao(bean=KokyakuOfficeMappingDto.class)
public interface KokyakuOfficeMappingDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public KokyakuOfficeMappingDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "kokyaku_cd" })
	public KokyakuOfficeMappingDto selectById(Integer companyCd,
			Integer officeCd, Integer kokyakuCd);


	/**
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT * FROM kokyaku_office_mapping " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({ "companyCd", "officeCd", "kokyakuCd" })
	public KokyakuOfficeMappingDto selectByKey(Integer companyCd, Integer officeCd, Integer kokyakuCd);

	/**
	 * 顧客コードを条件に取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT * FROM kokyaku_office_mapping " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({ "companyCd", "kokyakuCd" })
	public List<KokyakuOfficeMappingDto> selectByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * 顧客コードを条件に取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT kom.* " +
			",COALESCE(of_s_name, of_name) AS ofNameDisp " +
		"FROM kokyaku_office_mapping kom " +

		"INNER JOIN office o " +
		"ON o.company_cd = kom.company_cd " +
		"AND o.office_cd = kom.office_cd " +
		"AND kom.company_cd = /*companyCd*/ " +
		"AND kom.kokyaku_cd IN /*kokyakuCdList*/(279995) " +

		"ORDER BY kom.kokyaku_cd, o.of_sort_no, o.office_cd ")
	@Arguments({ "companyCd", "kokyakuCdList" })
	public List<KokyakuOfficeMappingDto> selectOfNameDispByKokyakuCd(Integer companyCd, List<Integer> kokyakuCdList);

	/**
	 * @author kakuta
	 *
	 * @param kokyakuOfficeMappingDto
	 * @return
	 */
	public int insert(KokyakuOfficeMappingDto kokyakuOfficeMappingDto);

	/**
	 * @author kakuta
	 *
	 * @param kokyakuOfficeMappingDto
	 * @return
	 */
	public int update(KokyakuOfficeMappingDto kokyakuOfficeMappingDto);

	/**
	 * @author kakuta
	 *
	 * @param kokyakuOfficeMappingDto
	 * @return
	 */
	public int delete(KokyakuOfficeMappingDto kokyakuOfficeMappingDto);

	/**
	 * 主キーを条件にレコードを削除
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"DELETE FROM kokyaku_office_mapping " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({ "companyCd", "officeCd", "kokyakuCd" })
	public int deleteById(Integer companyCd, Integer officeCd, Integer kokyakuCd);

	/**
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param sessionId
	 * @param officeCd
	 * @param haUserId
	 */
	@Sql(
		"DELETE " +
		"FROM kokyaku_office_mapping kom " +
		"USING ko_atonece_tmp_individual kati " +
		"WHERE kom.kokyaku_cd = kati.kokyaku_cd " +
		"AND kom.company_cd = /*companyCd*/ " +
		"AND kom.office_cd = /*officeCd*/ " +
		"AND kati.session_id = /*sessionId*/")
	@Arguments({ "companyCd", "officeCd", "sessionId" })
	public void deleteKokyakuOfficeItemsAtonece(Integer companyCd, Integer officeCd, String sessionId);

	/**
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param sessionId
	 * @param officeCd
	 * @param haUserId
	 */
	@Sql(
		"INSERT INTO kokyaku_office_mapping(company_cd, office_cd, kokyaku_cd, reg_user, reg_date, upd_user, upd_date, kaiin_no) " +
		"SELECT /*companyCd*/, /*officeCd*/, kati.kokyaku_cd, /*haUserId*/, current_timestamp, /*haUserId*/, current_timestamp, kkk.kya_kaiin_no " +
		"FROM ko_atonece_tmp_individual kati " +
		"INNER JOIN kokyaku kkk " +
		"ON kkk.kokyaku_cd = kati.kokyaku_cd " +
		"AND kkk.company_cd = /*companyCd*/ " +
		"WHERE kati.session_id = /*sessionId*/ " +
		"AND NOT EXISTS ( " +
			"SELECT * " +
			"FROM kokyaku_office_mapping kom " +
			"WHERE kom.kokyaku_cd = kati.kokyaku_cd " +
			"AND kom.company_cd = /*companyCd*/ " +
			"AND kom.office_cd = /*officeCd*/ ) ")
	@Arguments({ "companyCd", "officeCd", "sessionId", "haUserId" })
	public void insertKokyakuOfficeItemsAtonece(Integer companyCd, Integer officeCd, String sessionId, String haUserId);

	/**
	 * 顧客コードにより削除
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 */
	@Sql(
		"delete from kokyaku_office_mapping where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/ "
		)
	@Arguments({ "companyCd", "kokyakuCd" })
	public void deleteByKokyakuCd(Integer companyCd, Integer kokyakuCd);
}
