/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.KokyakuMileageMappingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客マイレージマッピングテーブルDAO
 * @author kyoya
 *
 */
@S2Dao(bean=KokyakuMileageMappingDto.class)
public interface KokyakuMileageMappingDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<KokyakuMileageMappingDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param mileagePriority
	 * @return
	 */
	@Arguments( { "kokyaku_cd", "kya_mileage_no" })
	public KokyakuMileageMappingDto selectById(Integer kokyakuCd, Integer kyaMileageNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(KokyakuMileageMappingDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuMileageMappingDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuMileageMappingDto dto);

	/**
	 * 一時テーブルに存在しないキーのレコードを削除
	 * @return
	 */
	@Sql(
		"DELETE FROM kokyaku_mileage_mapping kmm " +
		"WHERE " +
			"NOT EXISTS " +
			"( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"kokyaku_mileage_mapping_temp kmmt " +
				"WHERE " +
					"kmmt.kokyaku_cd = kmm.kokyaku_cd " +
					"AND kmmt.kya_mileage_no = kmm.kya_mileage_no " +
			") "
		)
	public int deleteNotExistsTempData();

	/**
	 * 一時テーブルから、存在しないキーのレコードを追加
	 * @param syncKeyDate
	 * @return
	 */
	@Sql(
		"INSERT INTO kokyaku_mileage_mapping " +
		"( " +
			"kokyaku_cd, " +
			"kya_mileage_no, " +
			"sync_key_date, " +
			"sync_kbn, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date, " +
			"company_cd " +
		") " +
		"SELECT " +
			"kokyaku_cd, " +
			"kya_mileage_no, " +
			"/*syncKeyDate*/ AS sync_key_date, " +
			"'0' AS sync_kbn, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date, " +
			"company_cd " +
		"FROM " +
			"kokyaku_mileage_mapping_temp kmmt " +
		"WHERE " +
			"NOT EXISTS " +
			"( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"kokyaku_mileage_mapping kmm " +
				"WHERE " +
					"kmm.kokyaku_cd = kmmt.kokyaku_cd " +
					"AND kmm.kya_mileage_no = kmmt.kya_mileage_no " +
			") "
		)
	@Arguments( {"syncKeyDate"})
	public int insertNotExistsTempData(Timestamp syncKeyDate);
}
