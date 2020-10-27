package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 公開会員番号発番部品DAO
 * @author shirokawa
 */
@S2Dao(bean=PublicKaiinNoNumberingPartsDto.class)
public interface PublicKaiinNoNumberingPartsDao {

	/**
	 * @return
	 */
	public PublicKaiinNoNumberingPartsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param pknpPartsCd
	 * @return
	 */
	@Arguments({ "company_cd", "pknp_parts_cd" })
	public PublicKaiinNoNumberingPartsDto selectById(Integer companyCd,
			Integer pknpPartsCd);

	/**
	 * 会社コードから取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"public_kaiin_no_numbering_parts " +
			"WHERE " +
				"company_cd = /*companyCd*/ ")
	@Arguments({ "companyCd" })
	public List<PublicKaiinNoNumberingPartsDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 部品コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('public_kaiin_no_numbering_parts_pknp_parts_cd_seq')")
	public Integer getCurrvalPknpPartsCdSeq();
	
	/**
	 * 設定されている部品を設定順に取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"pknp.* " +
			"FROM " +
				"public_kaiin_no_numbering_setting pkns " +
			"INNER JOIN " +
				"public_kaiin_no_numbering_parts pknp " +
			"ON " +
				"pknp.company_cd = /*companyCd*/ " +
				"AND pkns.pkns_parts_cd = pknp.pknp_parts_cd " +
			"WHERE " +
				"pkns.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"pkns.pkns_order ASC ")
	@Arguments({ "companyCd" })
	public List<PublicKaiinNoNumberingPartsDto> selectSettingByCompanyCd(Integer companyCd);
	
	/**
	 * 設定されている部品を部品区分から取得
	 * （設定されていない場合はnullになる）
	 * @param companyCd
	 * @param pknpPartsKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"pknp.* " +
			"FROM " +
				"public_kaiin_no_numbering_setting pkns " +
			"INNER JOIN " +
				"public_kaiin_no_numbering_parts pknp " +
			"ON " +
				"pknp.company_cd = /*companyCd*/ " +
				"AND pknp_parts_kbn = /*pknpPartsKbn*/ " +
				"AND pkns.pkns_parts_cd = pknp.pknp_parts_cd " +
			"WHERE " +
				"pkns.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"pkns.pkns_order ASC ")
	@Arguments({ "companyCd", "pknpPartsKbn" })
	public List<PublicKaiinNoNumberingPartsDto> selectSettingByCompanyCdPartsKbn(Integer companyCd, String pknpPartsKbn);
	
	/**
	 * 部品が存在するか
	 * (初期設定されているかどうかの判定用)
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"public_kaiin_no_numbering_parts " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
				") ")
	@Arguments({ "companyCd" })
	public boolean selectIsExistsByCompanyCd(Integer companyCd);
	
	/**
	 * @param publicKaiinNoNumberingPartsDto
	 * @return
	 */
	@NoPersistentProperty("pknpPartsCd")
	public int insert(
			PublicKaiinNoNumberingPartsDto publicKaiinNoNumberingPartsDto);

	/**
	 * @param publicKaiinNoNumberingPartsDto
	 * @return
	 */
	public int update(
			PublicKaiinNoNumberingPartsDto publicKaiinNoNumberingPartsDto);

	/**
	 * @param publicKaiinNoNumberingPartsDto
	 * @return
	 */
	public int delete(
			PublicKaiinNoNumberingPartsDto publicKaiinNoNumberingPartsDto);
	
}
