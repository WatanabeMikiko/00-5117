/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.PosSystemManageCompanyDto;

/**
 * POS管理(会社単位)DAO
 * @author kakuta
 */
@S2Dao(bean=PosSystemManageCompanyDto.class)
public interface PosSystemManageCompanyDao {

	/**
	 * 全件取得
	 *
	 * @return
	 */
	public PosSystemManageCompanyDto[] selectAll();

	/**
	 * 会社コードをキーに取得する。
	 *
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public PosSystemManageCompanyDto selectById(Integer companyCd);

	/**
	 * 新商品金額適用済か？
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT ( " +
				"SELECT apply_new_price_flag " +
				"FROM pos_system_manage_company " +
				"WHERE company_cd = /*companyCd*/ " +
			") OR ( " +
				"SELECT count(*) > 0 " +
				"FROM pos_term " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND apply_new_price_flag " +
			") ")
	@Arguments("companyCd")
	public boolean selectApplyNewPrice(Integer companyCd);

	/**
	 * 挿入
	 *
	 * @param posSystemManageCompany
	 * @return
	 */
	public int insert(PosSystemManageCompanyDto posSystemManageCompanyDto);

	/**
	 * 挿入
	 *
	 * @param posSystemManageCompany
	 * @return
	 */
	@Sql(
		"INSERT INTO pos_system_manage_company " +
		"(company_cd, reg_user, reg_date, upd_user, upd_date) " +
		"VALUES " +
		"(/*companyCd*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp)"
		)
	@Arguments({"companyCd", "userId"})
	public int insertByCompanyCd(Integer companyCd, String userId);

	/**
	 * 更新
	 *
	 * @param posSystemManageCompany
	 * @return
	 */
	public int update(PosSystemManageCompanyDto posSystemManageCompanyDto);

	/**
	 * 新商品金額適用年月日・新商品金額適用済フラグ更新
	 * ※排他制御はかかりません。
	 * @param companyCd
	 * @param applyNewPriceDate
	 * @param applyNewPriceFlag
	 * @param updUser
	 * @return
	 */
	@Sql(
			"UPDATE pos_system_manage_company " +
			"SET " +
				"apply_new_price_date=/*applyNewPriceDate*/, " +
				"apply_new_price_flag=/*applyNewPriceFlag*/, " +
				"upd_user=/*updUser*/, " +
				"upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/"
		)
	@Arguments( {"companyCd", "applyNewPriceDate", "applyNewPriceFlag", "updUser"})
	public int updateApplyNewPriceDate(Integer companyCd, Timestamp applyNewPriceDate, boolean applyNewPriceFlag, String updUser);

	/**
	 * 新商品金額適用済フラグ更新
	 * ※排他制御はかかりません。
	 * @param companyCd
	 * @param applyNewPriceFlag
	 * @param updUser
	 * @return
	 */
	@Sql(
			"UPDATE pos_system_manage_company " +
			"SET " +
				"apply_new_price_flag=/*applyNewPriceFlag*/, " +
				"upd_user=/*updUser*/, " +
				"upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/"
		)
	@Arguments( {"companyCd", "applyNewPriceFlag", "updUser"})
	public int updateApplyNewPriceFlag(Integer companyCd, boolean applyNewPriceFlag, String updUser);

	/**
	 * 削除
	 *
	 * @param posSystemManageCompany
	 * @return
	 */
	public int delete(PosSystemManageCompanyDto posSystemManageCompanyDto);

}
