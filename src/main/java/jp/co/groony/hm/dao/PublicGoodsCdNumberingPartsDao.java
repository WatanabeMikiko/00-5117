package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 公開商品コード発番部品DAO
 * @author shirokawa
 */
@S2Dao(bean=PublicGoodsCdNumberingPartsDto.class)
public interface PublicGoodsCdNumberingPartsDao {

	/**
	 * @return
	 */
	public PublicGoodsCdNumberingPartsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param pgnpPartsCd
	 * @return
	 */
	@Arguments({ "company_cd", "pgnp_parts_cd" })
	public PublicGoodsCdNumberingPartsDto selectById(Integer companyCd,
			Integer pgnpPartsCd);

	/**
	 * 会社コードから取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"public_goods_cd_numbering_parts " +
			"WHERE " +
				"company_cd = /*companyCd*/ ")
	@Arguments({ "companyCd" })
	public List<PublicGoodsCdNumberingPartsDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 部品コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('public_goods_cd_numbering_parts_pgnp_parts_cd_seq')")
	public Integer getCurrvalPgnpPartsCdSeq();
	
	/**
	 * 設定されている部品を設定順に取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"pgnp.* " +
			"FROM " +
				"public_goods_cd_numbering_setting pgns " +
			"INNER JOIN " +
				"public_goods_cd_numbering_parts pgnp " +
			"ON " +
				"pgnp.company_cd = /*companyCd*/ " +
				"AND pgns.pgns_parts_cd = pgnp.pgnp_parts_cd " +
			"WHERE " +
				"pgns.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"pgns.pgns_order ASC ")
	@Arguments({ "companyCd" })
	public List<PublicGoodsCdNumberingPartsDto> selectSettingByCompanyCd(Integer companyCd);
	
	/**
	 * 設定されている部品を部品区分から取得
	 * （設定されていない場合はnullになる）
	 * @param companyCd
	 * @param pgnpPartsKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"pgnp.* " +
			"FROM " +
				"public_goods_cd_numbering_setting pgns " +
			"INNER JOIN " +
				"public_goods_cd_numbering_parts pgnp " +
			"ON " +
				"pgnp.company_cd = /*companyCd*/ " +
				"AND pgnp_parts_kbn = /*pgnpPartsKbn*/ " +
				"AND pgns.pgns_parts_cd = pgnp.pgnp_parts_cd " +
			"WHERE " +
				"pgns.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"pgns.pgns_order ASC ")
	@Arguments({ "companyCd", "pgnpPartsKbn" })
	public List<PublicGoodsCdNumberingPartsDto> selectSettingByCompanyCdPartsKbn(Integer companyCd, String pgnpPartsKbn);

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
						"public_goods_cd_numbering_parts " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
				") ")
	@Arguments({ "companyCd" })
	public boolean selectIsExistsByCompanyCd(Integer companyCd);

	/**
	 * @param publicGoodsCdNumberingPartsDto
	 * @return
	 */
	@NoPersistentProperty("pgnpPartsCd")
	public int insert(
			PublicGoodsCdNumberingPartsDto publicGoodsCdNumberingPartsDto);

	/**
	 * @param publicGoodsCdNumberingPartsDto
	 * @return
	 */
	public int update(
			PublicGoodsCdNumberingPartsDto publicGoodsCdNumberingPartsDto);

	/**
	 * @param publicGoodsCdNumberingPartsDto
	 * @return
	 */
	public int delete(
			PublicGoodsCdNumberingPartsDto publicGoodsCdNumberingPartsDto);

}
