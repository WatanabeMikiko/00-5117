/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.KyaMobileInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author fukuie
 *
 */
@S2Dao(bean=KyaMobileInfoDto.class)
public interface KyaMobileInfoDao {

	/**
	 * @return
	 */
	public KyaMobileInfoDto[] selectAll();

	/**
	 * @param kokyakuCd
	 * @return
	 */
	@Arguments({"kokyaku_cd"})
	public KyaMobileInfoDto selectById(int kokyakuCd);
	
	/**
	 * 会社コードと顧客コードで検索
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kya_mobile_info " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({"companyCd","kokyakuCd"})
	public KyaMobileInfoDto selectByCompanyCdKokyakuCd(Integer companyCd,Integer kokyakuCd);

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(KyaMobileInfoDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(KyaMobileInfoDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(KyaMobileInfoDto dto);

}
