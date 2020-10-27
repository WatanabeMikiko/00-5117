/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuMileageMappingTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客マイレージマッピングの一時テーブルDAO
 * @author kyoya
 *
 */
@S2Dao(bean=KokyakuMileageMappingTempDto.class)
public interface KokyakuMileageMappingTempDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<KokyakuMileageMappingTempDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param mileagePriority
	 * @return
	 */
	@Arguments( { "kokyaku_cd", "kya_mileage_no" })
	public KokyakuMileageMappingTempDto selectById(Integer kokyakuCd, Integer kyaMileageNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(KokyakuMileageMappingTempDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuMileageMappingTempDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuMileageMappingTempDto dto);

	/**
	 * 全件削除
	 * @return
	 */
	@Sql("DELETE FROM kokyaku_mileage_mapping_temp")
	public int deleteAll();
}
