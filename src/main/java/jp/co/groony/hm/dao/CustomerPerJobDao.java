/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CustomerPerJobDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 職種別一人当たり客数 DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=CustomerPerJobDto.class)
public interface CustomerPerJobDao {

	/**
	 * @return
	 */
	public CustomerPerJobDto[] selectAll();

	/**
	 * @param companyCd
	 * @param cpjJobNo
	 * @return
	 */
	@Arguments( { "company_cd", "cpj_job_no" })
	public CustomerPerJobDto selectById(Integer companyCd, Integer cpjJobNo);
	
	/**
	 * 会社コード、オフィスコードから職種別一人当たり客数のリストを取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Query("order by cpj_disp_order")
	@Arguments( { "company_cd" , "office_cd" })
	public List<CustomerPerJobDto> selectByCompanyCdOfficeCd(Integer companyCd,Integer officeCd);

	
	
	/**
	 * キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " + 
				"customer_per_job " + 
			"WHERE " +
				"company_cd = /*company_cd*/ " +
			"AND " +
				"office_cd = /*office_cd*/"
			)
	@Arguments( { "company_cd" , "office_cd" })			
	public int selectCountByCompanyCdOfficeCd(Integer companyCd,Integer officeCd);
	
	
	/**
	 * キー項目によるデータ取得（表示分のみ）
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT" +
				"*" +
			"FROM " + 	
				"customer_per_job " +
			"WHERE " +
				"company_cd = /*company_cd*/ " +
			"AND " +
				"office_cd = /*office_cd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DISPORDER_ASC*/ ORDER BY cpj_disp_order ASC /*END*/ " +				
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DISPORDER_DESC*/ ORDER BY cpj_disp_order DESC /*END*/ " +				
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_JOBNAME_ASC*/ ORDER BY cpj_job_name ASC /*END*/ " +				
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_JOBNAME_DESC*/ ORDER BY cpj_job_name DESC /*END*/ " +				
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMIT_ASC*/ ORDER BY cpj_limit ASC /*END*/ " +				
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMIT_DESC*/ ORDER BY cpj_limit DESC /*END*/ " +				
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments( { "company_cd", "office_cd", "sortType", "dispCntFrom", "dispCnt" })
	public List<CustomerPerJobDto> selectLimitByCompanyCdOfficeCd(Integer companyCd
																, Integer officeCd
																, String sortType
																, int dispCntFrom
																, int dispCnt);
	
	
	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("cpjJobNo")
	public int insert(CustomerPerJobDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(CustomerPerJobDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(CustomerPerJobDto dto);

}
