/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.HuMobileInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ログインユーザモバイル情報
 * @author shimajiri
 *
 */
@S2Dao(bean=HuMobileInfoDto.class)
public interface HuMobileInfoDao {

	/**
	 * すべて取得
	 * @author shimajiri
	 * @return
	 */
	public HuMobileInfoDto[] selectAll();

	/**
	 * 主キー検索
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id" })
	public HuMobileInfoDto selectById(Integer companyCd, String haUserId);

	/**
	 * 携帯端末番号で検索
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hu_mobile_info " +
			"WHERE " +
				"hmi_mobile_no = /*hmiMobileNo*/ "
	)
	@Arguments( { "hmiMobileNo" })
	public HuMobileInfoDto selectByHmiMobileNo( String hmiMobileNo );
	
	/**
	 * ユーザID・携帯端末番号で検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hu_mobile_info " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"hmi_mobile_no = /*hmiMobileNo*/ "
	)
	@Arguments( { "companyCd","haUserId","hmiMobileNo" })
	public HuMobileInfoDto selectByHaUserIdAndMobileNo( Integer companyCd, String haUserId, String hmiMobileNo);
	
	/**
	 * 登録処理
	 * @author shimajiri
	 * @param dto
	 * @return
	 */
	public int insert(HuMobileInfoDto dto);

	/**
	 * 更新処理
	 * @author shimajiri
	 * @param dto
	 * @return
	 */
	public int update(HuMobileInfoDto dto);

	/**
	 * 削除処理
	 * @author shimajiri
	 * @param dto
	 * @return
	 */
	public int delete(HuMobileInfoDto dto);
	
	/**
	 * 削除処理
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"hu_mobile_info " +
			"WHERE " +
				"( " +
					"company_cd = /*companyCd*/ " +
					"AND " +
					"ha_user_id = /*haUserId*/ " +
				") " +
				"OR " +
				"hmi_mobile_no = /*hmiMobileNo*/ "
	)
	@Arguments( { "companyCd","haUserId","hmiMobileNo" })
	public int deleteByHaUserIdOrMobileNo( Integer companyCd, String haUserId, String hmiMobileNo);

}
