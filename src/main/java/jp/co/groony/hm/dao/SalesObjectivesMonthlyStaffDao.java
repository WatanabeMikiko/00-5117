package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.SalesObjectivesMonthlyStaffDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上目標（月単位・スタッフ単位）DTO
 * @author sekihara
 */
@S2Dao(bean=SalesObjectivesMonthlyStaffDto.class)
public interface SalesObjectivesMonthlyStaffDao {

	public SalesObjectivesMonthlyStaffDto[] selectAll();

	/**
	 * 会社コード、オフィスコード、日付、施術者IDをキーにレコードを取得
	 *
	 * @param companyCd			会社コード
	 * @param officeCd			オフィスコード
	 * @param objectivesDate	日付
	 * @param haUserId	　　　　施術者ID
	 * @return	売上目標（月単位・スタッフ単位）DTO
	 */
	@Arguments({ "company_cd", "office_cd", "objectives_date", "ha_user_id" })
	public SalesObjectivesMonthlyStaffDto selectById(Integer companyCd, Integer officeCd, Timestamp objectivesDate,
			String haUserId);
	
	/**
	 * 会社コード、オフィスコード、日付をキーにレコードを取得
	 *
	 * @param companyCd			会社コード
	 * @param officeCd			オフィスコード
	 * @param objectivesDate	日付
	 * @param haUserId	　　　　施術者ID
	 * @return	売上目標（月単位・スタッフ単位）DTO
	 */
	@Sql(
			"SELECT * " +
			"FROM sales_objectives_monthly_staff " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(objectives_date,'YYYY-MM') = to_char(to_date(/*objectivesDate*/,'YYYY-MM-DD'),'YYYY-MM') " +
			"ORDER BY ha_user_id ASC"
			)
	@Arguments({ "companyCd", "officeCd", "objectivesDate"})
	
	public List<SalesObjectivesMonthlyStaffDto> selectByObjectivesDate(Integer companyCd, Integer officeCd, Timestamp objectivesDate);

	/**
	 * 挿入
	 * @param 売上目標（月単位・スタッフ単位）DTO
	 * @return 件数
	 */
	public int insert(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto);

	/**
	 * 更新
	 * @param 売上目標（月単位・スタッフ単位）DTO
	 * @return 件数
	 */
	public int update(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto);

	/**
	 * 削除
	 * @param 売上目標（月単位・スタッフ単位）DTO
	 * @return 件数
	 */
	public int delete(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto);

}
