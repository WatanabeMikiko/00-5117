package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;

/**
 * 顧客セルフ属性登録設定DAO
 * @author shirokawa
 */
@S2Dao(bean=KokyakuSelfRegistrationSettingDto.class)
public interface KokyakuSelfRegistrationSettingDao {

	/**
	 * @return
	 */
	public KokyakuSelfRegistrationSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd" })
	public KokyakuSelfRegistrationSettingDto selectById(Integer companyCd,
			Integer officeCd);

	/**
	 * @param kokyakuSelfRegistrationSettingDto
	 * @return
	 */
	public int insert(
			KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto);

	/**
	 * @param kokyakuSelfRegistrationSettingDto
	 * @return
	 */
	public int update(
			KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto);

	/**
	 * @param kokyakuSelfRegistrationSettingDto
	 * @return
	 */
	public int delete(
			KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     ksrs1.company_cd " +
		"     ,ksrs1.office_cd " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_name_mei_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_name_mei_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_sex_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_sex_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_birthday_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_birthday_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_post_no1_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_post_no1_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_add_cd_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_add_cd_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_address1_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_address1_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_address2_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_address2_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_address3_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_address3_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_tel1_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_tel1_required " +
		"     ,CASE " +
		"         WHEN(SUM(CASE WHEN ksrs1.ksrs_kya_m_tel1_required THEN 1 ELSE 0 END)) > 0 THEN true " +
		"         ELSE false " +
		"     END AS ksrs_kya_m_tel1_required " +
		" FROM " +
		"     kokyaku_self_registration_setting ksrs1 " +
		"     INNER JOIN " +
		"         kokyaku_office_mapping kom1 " +
		"     ON  ksrs1.company_cd = kom1.company_cd " +
		"     AND ksrs1.office_cd = kom1.office_cd " +
		" WHERE " +
		"     ksrs1.company_cd = /*companyCd*/311 " +
		" AND kom1.kokyaku_cd = /*kokyakuCd*/124837 " +
		" GROUP BY " +
		"     ksrs1.company_cd " +
		"     ,ksrs1.office_cd "
			)
	@Arguments({ "companyCd", "kokyakuCd" })
	public KokyakuSelfRegistrationSettingDto selectByKokyakuCd(Integer companyCd, Integer kokyakuCd);

}
