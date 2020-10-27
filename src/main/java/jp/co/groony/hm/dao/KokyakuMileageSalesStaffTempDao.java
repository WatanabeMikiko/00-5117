/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.KokyakuMileageSalesStaffTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客マイレージマッピング用スタッフ売上ワークテーブルDAO
 * @author kyoya
 *
 */
@S2Dao(bean=KokyakuMileageSalesStaffTempDto.class)
public interface KokyakuMileageSalesStaffTempDao {

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(KokyakuMileageSalesStaffTempDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuMileageSalesStaffTempDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuMileageSalesStaffTempDto dto);

	/**
	 * 全件削除
	 * @return
	 */
	@Sql("DELETE FROM kokyaku_mileage_sales_staff_temp")
	public int deleteAll();

	/**
	 * 全データ登録
	 * @param haUserId
	 */
	@Sql(
			"INSERT INTO kokyaku_mileage_sales_staff_temp " +
			"SELECT DISTINCT "+
				"company_cd, "+
				"office_cd, "+
				"term_id, "+
				"sales_no, "+
				"/*haUserId*/ AS reg_user, "+
				"CURRENT_TIMESTAMP AS reg_date, "+
				"/*haUserId*/ AS upd_user, "+
				"CURRENT_TIMESTAMP AS upd_date "+
			"FROM " +
				"sales_staff " +
			"WHERE "+
				"sales_details_no IS NOT NULL "+
				"AND use_kbn = '0' "
		)
	@Arguments( { "haUserId" })
	public int insertAllSelect(String haUserId);
}
