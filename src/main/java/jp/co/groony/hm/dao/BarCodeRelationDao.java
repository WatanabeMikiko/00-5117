/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.BarCodeRelationDto;

/**
 * バーコード関連付けテーブルDao
 */
@S2Dao(bean=BarCodeRelationDto.class)
public interface BarCodeRelationDao {

	/**
	 * @return
	 */
	public List<BarCodeRelationDto> selectAll();

	/**
	 * 顧客コードによるデータ取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"barcode_relation " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"and kokyaku_cd = /*kokyakuCd*/ " +
			"ORDER BY " +
				"reg_date DESC" +
			"/*IF limit != null*/" +
				" Limit /*limit*/" +
			"/*END*/"
			)
	@Arguments( { "companyCd", "kokyakuCd", "limit" })
	public List<BarCodeRelationDto> selectAllByKokyakuCd(Integer companyCd, Integer kokyakuCd, Integer limit);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(BarCodeRelationDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(BarCodeRelationDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(BarCodeRelationDto dto);

	/**
	 * 顧客が存在しないデータを削除する
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"barcode_relation " +
			"WHERE " +
				"NOT EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"kokyaku " +
					"WHERE " +
						"barcode_relation.company_cd = kokyaku.company_cd " +
						"AND barcode_relation.kokyaku_cd = kokyaku.kokyaku_cd " +
				") ")
	public int deleteByNotExistsKokyaku();

}
