/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;

/**
 * 顧客 他社レセコン連携 保険情報
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuRezeptDto.class)
public interface KokyakuRezeptDao {

	/**
	 * @param kokyakuInsuranceDto
	 * @return
	 */
	public int insert(KokyakuRezeptDto kokyakuRezeptDto);

	/**
	 * レセコン側患者識別コードで件数取得
	 *
	 * @param companyCd
	 * @param outsideRezeptKokyakuCd
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku_rezept where company_cd = /*companyCd*/ and outside_rezept_kokyaku_cd = /*outsideRezeptKokyakuCd*/"
		)
	@Arguments({ "companyCd", "outsideRezeptKokyakuCd" })
	public int selectCntByOutsideRezeptKokyakuCd(Integer companyCd, String outsideRezeptKokyakuCd);

	/**
	 * レセコン側患者識別コードで取得
	 *
	 * @param companyCd
	 * @param outsideRezeptKokyakuCd
	 * @return
	 */
	@Sql(
		"select * from kokyaku_rezept where company_cd = /*companyCd*/ and outside_rezept_kokyaku_cd = /*outsideRezeptKokyakuCd*/"
		)
	@Arguments({ "companyCd", "outsideRezeptKokyakuCd" })
	public KokyakuRezeptDto selectByOutsideRezeptKokyakuCd(Integer companyCd, String outsideRezeptKokyakuCd);

	/**
	 * 顧客連携キー（PK、レセコンで共通の顧客識別子）で取得
	 *
	 * @param companyCd
	 * @param outsideRezeptKokyakuCd
	 * @return
	 */
	@Sql(
		"select * from kokyaku_rezept where company_cd = /*companyCd*/ and rezept_link_key = /*rezeptLinkKey*/"
		)
	@Arguments({ "companyCd", "rezeptLinkKey" })
	public KokyakuRezeptDto selectByRezeptLinkKey(Integer companyCd, String rezeptLinkKey);

	/**
	 * 更新
	 *
	 * ※排他制御はかかりません。
	 */
	@Sql(
		"update kokyaku_rezept set " +
		"rezept_link_key = /*kokyakuRezeptDto.rezeptLinkKey*/, " +
		"outside_rezept_kokyaku_cd = /*kokyakuRezeptDto.outsideRezeptKokyakuCd*/, " +
		"insurance_flg = /*kokyakuRezeptDto.insuranceFlg*/, " +
		"medical_date = /*kokyakuRezeptDto.medicalDate*/, " +
		"insurance_number = /*kokyakuRezeptDto.insuranceNumber*/, " +
		"ins_symbol = /*kokyakuRezeptDto.insSymbol*/, " +
		"ins_number = /*kokyakuRezeptDto.insNumber*/, " +
		"license_date = /*kokyakuRezeptDto.licenseDate*/, " +
		"license_limit_date = /*kokyakuRezeptDto.licenseLimitDate*/, " +
		"ins_office_name = /*kokyakuRezeptDto.insOfficeName*/, " +
		"ins_office_address = /*kokyakuRezeptDto.insOfficeAddress*/, " +
		"relationship_kbn = /*kokyakuRezeptDto.relationshipKbn*/, " +
		"burden_ratio_kbn = /*kokyakuRezeptDto.burdenRatioKbn*/, " +
		"insured_name_sei = /*kokyakuRezeptDto.insuredNameSei*/, " +
		"insured_name_mei = /*kokyakuRezeptDto.insuredNameMei*/, " +
		"insured_name_kana = /*kokyakuRezeptDto.insuredNameKana*/, " +
		"insured_gender_kbn = /*kokyakuRezeptDto.insuredGenderKbn*/, " +
		"insured_post_no = /*kokyakuRezeptDto.insuredPostNo*/, " +
		"insured_add_cd = /*kokyakuRezeptDto.insuredAddCd*/, " +
		"insured_address1 = /*kokyakuRezeptDto.insuredAddress1*/, " +
		"insured_address2 = /*kokyakuRezeptDto.insuredAddress2*/, " +
		"insured_address3 = /*kokyakuRezeptDto.insuredAddress3*/, " +
		"insured_tel = /*kokyakuRezeptDto.insuredTel*/, " +
		"assist_flg = /*kokyakuRezeptDto.assistFlg*/, " +
		"assist_type = /*kokyakuRezeptDto.assistType*/, " +
		"assist_burden_ratio = /*kokyakuRezeptDto.assistBurdenRatio*/, " +
		"assist_public_number = /*kokyakuRezeptDto.assistPublicNumber*/, " +
		"assist_recipient_number = /*kokyakuRezeptDto.assistRecipientNumber*/, " +
		"assist_license_date = /*kokyakuRezeptDto.assistLicenseDate*/, " +
		"assist_limit_date = /*kokyakuRezeptDto.assistLimitDate*/, " +
		"upd_user = /*kokyakuRezeptDto.updUser*/, " +
		"upd_date = /*kokyakuRezeptDto.timestamp*/, " +
		"insurance_name = /*kokyakuRezeptDto.insuranceName*/, " +
		"insurance_type = /*kokyakuRezeptDto.insuranceType*/, " +
		"insurance_switch_last_time = /*kokyakuRezeptDto.insuranceSwitchLastTime*/ " +
		"where " +
		"company_cd = /*kokyakuRezeptDto.companyCd*/ " +
		"and kokyaku_cd = /*kokyakuRezeptDto.kokyakuCd*/"
		)
	@Arguments( {"kokyakuRezeptDto"})
	public int updateNoExclusion(KokyakuRezeptDto kokyakuRezeptDto);

	/**
	 * OCR更新日付
	 *
	 * ※排他制御はかかりません。
	 */
	@Sql(
		"update kokyaku_rezept set " +
		"ocr_upd_date = current_timestamp " +
		"where " +
		"company_cd = /*kokyakuRezeptDto.companyCd*/ " +
		"and kokyaku_cd = /*kokyakuRezeptDto.kokyakuCd*/"
		)
	@Arguments( {"kokyakuRezeptDto"})
	public int updateOcrUpdDate(KokyakuRezeptDto kokyakuRezeptDto);

	/**
	 * PK側顧客コードで取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"select *, " +
		"GET_ITEM_NAME(/* HmConst.HCD_RELATIONSHIP_KBN*/'0000000155', relationship_kbn ) AS relationshipKbnDsp, " +
		"GET_ITEM_NAME(/* HmConst.HCD_BURDEN_RATIO_KBN*/'0000000156', burden_ratio_kbn ) AS burdenRatioKbnDsp, " +
		"GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', insured_gender_kbn ) AS insuredGenderKbnDsp, " +
		"GET_ITEM_NAME(/* HmConst.HCD_AREA_CD*/'0000000001', insured_add_cd ) AS insuredAddCdDsp " +
		"from kokyaku_rezept where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/"
		)
	@Arguments({ "companyCd", "kokyakuCd" })
	public KokyakuRezeptDto selectByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * 未連携顧客数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku_office_mapping offmap " +
		"inner join kokyaku on (kokyaku.company_cd = offmap.company_cd and kokyaku.kokyaku_cd = offmap.kokyaku_cd) " +
		"where " +
		"offmap.company_cd = /*companyCd*/ " +
		"and offmap.office_cd = /*officeCd*/ " +
		"and not exists (select 1 from kokyaku_rezept krez where " +
		"krez.company_cd = offmap.company_cd " +
		"and krez.kokyaku_cd = offmap.kokyaku_cd)"
		)
	@Arguments({ "companyCd", "officeCd" })
	public int selectNoLinkKokyakuCnt(Integer companyCd, Integer officeCd);


	/**
	 * 未連携顧客数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select " +
		"kokyaku.company_cd, " +
		"kokyaku.kokyaku_cd, " +
		"kya_name, " +
		"kya_furigana, " +
		"kya_name_sei, " +
		"kya_name_mei, " +
		"kya_sex, " +
		"kya_birthday, " +
		"kya_post_no1, " +
		"kya_add_cd, " +
		"kya_address1, " +
		"kya_address2, " +
		"kya_address3, " +
		"kya_tel1, " +
		"kya_m_tel1, " +
		"kya_mail_address, " +
		"mak_kbn, " +
		"kya_dm_flg " +
		"from kokyaku_office_mapping offmap " +
		"inner join kokyaku on (kokyaku.company_cd = offmap.company_cd and kokyaku.kokyaku_cd = offmap.kokyaku_cd) " +
		"where " +
		"offmap.company_cd = /*companyCd*/ " +
		"and offmap.office_cd = /*officeCd*/ " +
		"and not exists (select 1 from kokyaku_rezept krez where " +
		"krez.company_cd = kokyaku.company_cd " +
		"and krez.kokyaku_cd = kokyaku.kokyaku_cd) " +
		"order by kokyaku.kokyaku_cd limit 1000 "
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<KokyakuDto> selectNoLinkKokyakuDtoList1000(Integer companyCd, Integer officeCd);

}
