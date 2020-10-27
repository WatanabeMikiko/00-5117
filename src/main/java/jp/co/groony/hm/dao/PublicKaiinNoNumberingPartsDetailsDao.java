package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 公開会員番号発番部品明細DAO
 * @author shirokawa
 */
@S2Dao(bean=PublicKaiinNoNumberingPartsDetailsDto.class)
public interface PublicKaiinNoNumberingPartsDetailsDao {

	/**
	 * @return
	 */
	public PublicKaiinNoNumberingPartsDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param pknpdPartsCd
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "pknpd_parts_cd", "office_cd" })
	public PublicKaiinNoNumberingPartsDetailsDto selectById(Integer companyCd,
			Integer pknpdPartsCd, Integer officeCd);

	/**
	 * 部品コードから取得
	 * @param companyCd
	 * @param pknpdPartsCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"pknpd.*," +
				"o.of_name, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"public_kaiin_no_numbering_parts_details pknpd " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"o.company_cd = /*companyCd*/ " +
				"AND o.office_cd =  pknpd.office_cd " +
			"WHERE " +
				"pknpd.company_cd = /*companyCd*/ " +
				"AND pknpd.pknpd_parts_cd = /*pknpdPartsCd*/ " +
			"ORDER BY " +
				"o.of_sort_no, pknpd.office_cd ")
	@Arguments({ "companyCd", "pknpdPartsCd" })
	public List<PublicKaiinNoNumberingPartsDetailsDto> selectByPknpdPartsCd(Integer companyCd, Integer pknpdPartsCd);

	/**
	 * 部品コードから足りないオフィスコードを取得する
	 * @param companyCd
	 * @param pknpdPartsCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.office_cd " +
			"FROM " +
				"office o " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"public_kaiin_no_numbering_parts_details pknpd " +
					"WHERE " +
						"pknpd.company_cd = /*companyCd*/ " +
						"AND pknpd.pknpd_parts_cd = /*pknpdPartsCd*/ " +
						"AND pknpd.office_cd = o.office_cd " +
				") ")
	@Arguments({ "companyCd", "pknpdPartsCd" })
	public List<Integer> selectNotExistsOfficeCd(Integer companyCd, Integer pknpdPartsCd);

	/**
	 * @param publicKaiinNoNumberingPartsDetailsDto
	 * @return
	 */
	public int insert(
			PublicKaiinNoNumberingPartsDetailsDto publicKaiinNoNumberingPartsDetailsDto);

	/**
	 * @param publicKaiinNoNumberingPartsDetailsDto
	 * @return
	 */
	public int update(
			PublicKaiinNoNumberingPartsDetailsDto publicKaiinNoNumberingPartsDetailsDto);

	/**
	 * @param publicKaiinNoNumberingPartsDetailsDto
	 * @return
	 */
	public int delete(
			PublicKaiinNoNumberingPartsDetailsDto publicKaiinNoNumberingPartsDetailsDto);

}
