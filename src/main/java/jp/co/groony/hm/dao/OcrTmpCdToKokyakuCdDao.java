/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.OcrTmpCdToKokyakuCdDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 他社レセコン OCR仮顧客紐付けコードテーブル
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=OcrTmpCdToKokyakuCdDto.class)
public interface OcrTmpCdToKokyakuCdDao {

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param exeKbn
	 * @param tmpCd
	 * @return
	 */
	@Sql(
		"select * from ocr_tmp_cd_to_kokyaku_cd " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and exe_kbn = /*exeKbn*/ and tmp_cd = /*tmpCd*/"
			)
	@Arguments({ "companyCd", "officeCd", "exeKbn", "tmpCd" })
	public OcrTmpCdToKokyakuCdDto selectById(Integer companyCd, Integer officeCd, String exeKbn, String tmpCd);

	/**
	 * @param ocrTmpCdToKokyakuCdDto
	 * @return
	 */
	public int insert(OcrTmpCdToKokyakuCdDto ocrTmpCdToKokyakuCdDto);

	/**
	 * @param ocrTmpCdToKokyakuCdDto
	 * @return
	 */
	public int delete(OcrTmpCdToKokyakuCdDto ocrTmpCdToKokyakuCdDto);

	/**
	 * 仮コードに対する顧客（患者）コードを更新する
	 * @param companyCd
	 * @param officeCd
	 * @param exeKbn
	 * @param tmpCd
	 * @param kokyakuCd
	 * @param outsideRezeptKokyakuCd
	 * @param rezeptLinkKey
	 * @param userId
	 * @return
	 */
	@Sql(
		"update ocr_tmp_cd_to_kokyaku_cd set " +
		"kokyaku_cd = /*kokyakuCd*/, " +
		"outside_rezept_kokyaku_cd = /*outsideRezeptKokyakuCd*/, " +
		"rezept_link_key = /*rezeptLinkKey*/, " +
		"upd_user = /*userId*/, " +
		"upd_date = current_timestamp " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and exe_kbn = /*exeKbn*/ and tmp_cd = /*tmpCd*/"
			)
	@Arguments({ "companyCd", "officeCd", "exeKbn", "tmpCd", "kokyakuCd", "outsideRezeptKokyakuCd", "rezeptLinkKey", "userId" })
	public int updateRealCode(Integer companyCd, Integer officeCd, String exeKbn,
			String tmpCd, Integer kokyakuCd, String outsideRezeptKokyakuCd, String rezeptLinkKey, String userId);

	/**
	 * 1ヶ月前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM ocr_tmp_cd_to_kokyaku_cd WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-1 months', 'yyyymmddhh24miss')")
	public void delete1Month();
}
