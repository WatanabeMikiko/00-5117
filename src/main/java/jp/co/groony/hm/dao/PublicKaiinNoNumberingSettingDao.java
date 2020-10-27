package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PublicKaiinNoNumberingSettingDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 公開会員番号発番設定DAO
 * @author shirokawa
 */
@S2Dao(bean=PublicKaiinNoNumberingSettingDto.class)
public interface PublicKaiinNoNumberingSettingDao {

	/**
	 * @return
	 */
	public PublicKaiinNoNumberingSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param pknsOrder
	 * @return
	 */
	@Arguments({ "company_cd", "pkns_order" })
	public PublicKaiinNoNumberingSettingDto selectById(Integer companyCd,
			Integer pknsOrder);
	
	/**
	 * 会社コードから取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"public_kaiin_no_numbering_setting " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"pkns_order ASC ")
	@Arguments({ "companyCd" })
	public List<PublicKaiinNoNumberingSettingDto> selectByCompanyCd(Integer companyCd);
	
	
	/**
	 * 会社コードから店舗毎設定が存在するか取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"public_kaiin_no_numbering_setting pkns " +
					"INNER JOIN " +
						"public_kaiin_no_numbering_parts pknp " +
					"ON " +
						"pknp.company_cd = /*companyCd*/ " +
						"AND pknp_parts_kbn IN ('" + PublicKaiinNoLogic.PARTS_KBN_OFFICE_NUMBER + "','" + PublicKaiinNoLogic.PARTS_KBN_OFFICE_FIXED_VALUE + "') " +
						"AND pkns.pkns_parts_cd = pknp.pknp_parts_cd " +
					"WHERE " +
						"pkns.company_cd = /*companyCd*/ " +
				") ")
	@Arguments({ "companyCd" })
	public boolean selectIsExistsOfficeSetting(Integer companyCd);
	
	/**
	 * @param publicKaiinNoNumberingSettingDto
	 * @return
	 */
	public int insert(
			PublicKaiinNoNumberingSettingDto publicKaiinNoNumberingSettingDto);

	/**
	 * @param publicKaiinNoNumberingSettingDto
	 * @return
	 */
	public int update(
			PublicKaiinNoNumberingSettingDto publicKaiinNoNumberingSettingDto);

	/**
	 * @param publicKaiinNoNumberingSettingDto
	 * @return
	 */
	public int delete(
			PublicKaiinNoNumberingSettingDto publicKaiinNoNumberingSettingDto);

	/**
	 * 会社コードで削除
	 * @param companyCd
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"public_kaiin_no_numbering_setting " +
			"WHERE " +
				"company_cd = /*companyCd*/ ")
	@Arguments({ "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);
	
}
