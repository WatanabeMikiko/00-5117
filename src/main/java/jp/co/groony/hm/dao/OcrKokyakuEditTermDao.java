/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.OcrKokyakuEditTermDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 他社レセコン OCR顧客編集中テーブル
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=OcrKokyakuEditTermDto.class)
public interface OcrKokyakuEditTermDao {

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param exeKbn
	 * @param editPkKokyakuCd
	 * @param editOutsideRezeptKokyakuCd
	 * @return
	 */
	@Sql(
		"select * from ocr_kokyaku_edit_term " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and exe_kbn = /*exeKbn*/ " +
		"and edit_pk_kokyaku_cd = /*editPkKokyakuCd*/ and edit_outside_rezept_kokyaku_cd = /*editOutsideRezeptKokyakuCd*/"
			)
	@Arguments({ "companyCd", "officeCd", "exeKbn", "editPkKokyakuCd", "editOutsideRezeptKokyakuCd" })
	public OcrKokyakuEditTermDto selectById(Integer companyCd, Integer officeCd, String exeKbn, String editPkKokyakuCd, String editOutsideRezeptKokyakuCd);

	/**
	 * @param ocrKokyakuEditTermDto
	 * @return
	 */
	public int insert(OcrKokyakuEditTermDto ocrKokyakuEditTermDto);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param exeKbn
	 * @param editPkKokyakuCd
	 * @param editOutsideRezeptKokyakuCd
	 * @return
	 */
	@Sql(
		"delete from ocr_kokyaku_edit_term " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and exe_kbn = /*exeKbn*/ " +
		"and edit_pk_kokyaku_cd = /*editPkKokyakuCd*/ and edit_outside_rezept_kokyaku_cd = /*editOutsideRezeptKokyakuCd*/"
			)
	@Arguments({ "companyCd", "officeCd", "exeKbn", "editPkKokyakuCd", "editOutsideRezeptKokyakuCd" })
	public int deleteById(Integer companyCd, Integer officeCd, String exeKbn, String editPkKokyakuCd, String editOutsideRezeptKokyakuCd);

	/**
	 * 1日前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM ocr_kokyaku_edit_term WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-1 days', 'yyyymmddhh24miss')")
	public void delete1Day();

}
