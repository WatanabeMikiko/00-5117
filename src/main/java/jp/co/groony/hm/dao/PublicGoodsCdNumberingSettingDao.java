package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PublicGoodsCdNumberingSettingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 公開商品コード発番設定DAO
 * @author shirokawa
 */
@S2Dao(bean=PublicGoodsCdNumberingSettingDto.class)
public interface PublicGoodsCdNumberingSettingDao {

	/**
	 * @return
	 */
	public PublicGoodsCdNumberingSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param pgnsOrder
	 * @return
	 */
	@Arguments({ "company_cd", "pgns_order" })
	public PublicGoodsCdNumberingSettingDto selectById(Integer companyCd,
			Integer pgnsOrder);

	/**
	 * 会社コードから取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"public_goods_cd_numbering_setting " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"pgns_order ASC ")
	@Arguments({ "companyCd" })
	public List<PublicGoodsCdNumberingSettingDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * @param publicGoodsCdNumberingSettingDto
	 * @return
	 */
	public int insert(
			PublicGoodsCdNumberingSettingDto publicGoodsCdNumberingSettingDto);

	/**
	 * @param publicGoodsCdNumberingSettingDto
	 * @return
	 */
	public int update(
			PublicGoodsCdNumberingSettingDto publicGoodsCdNumberingSettingDto);

	/**
	 * @param publicGoodsCdNumberingSettingDto
	 * @return
	 */
	public int delete(
			PublicGoodsCdNumberingSettingDto publicGoodsCdNumberingSettingDto);

	/**
	 * 会社コードで削除
	 * @param companyCd
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"public_goods_cd_numbering_setting " +
			"WHERE " +
				"company_cd = /*companyCd*/ ")
	@Arguments({ "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);

}
