/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.dto.SalesObjectivesDailyDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上目標（日単位）DAO
 * @author fukuie
 */
@S2Dao(bean=SalesObjectivesDailyDto.class)
public interface SalesObjectivesDailyDao {

	/**
	 * @return
	 */
	public SalesObjectivesDailyDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param objectivesDate
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "objectives_date" })
	public SalesObjectivesDailyDto selectById(Integer companyCd, Integer officeCd,
			Timestamp objectivesDate);
	
	/**
	 * 初回売上目標データ取得
	 */
	@Sql(
			"SELECT objectives_date " +
			"FROM sales_objectives_daily " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY objectives_date ASC " +
			"limit 1 "
			)
	@Arguments( { "companyCd", "officeCd" } )
	public Timestamp selByFast( Integer companyCd,Integer officeCd );
	
	/**
	 * 最新日付売上目標データ取得
	 */
	@Sql(
			"SELECT objectives_date " +
			"FROM sales_objectives_daily " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY objectives_date DESC " +
			"limit 1 "
			)
	@Arguments( { "companyCd", "officeCd" } )
	public Timestamp selByLast( Integer companyCd,Integer officeCd );
	
	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT to_char(objectives_date,'YYYY-MM') AS yearMonth " +
			"FROM sales_objectives_daily " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_Cd = /*officeCd*/ " +
			"ORDER BY objectives_date DESC " +
			"LIMIT 1 "
	)
	@Arguments( { "companyCd", "officeCd" })
	public String selectToDate(Integer companyCd, Integer officeCd);

	/**
	 * 挿入
	 * 
	 * @param dto	売上目標（日単位）DTO
	 * @return	件数
	 */
	public int insert(SalesObjectivesDailyDto dto);

	/**
	 * 更新
	 * 
	 * @param dto	売上目標（日単位）DTO
	 * @return	件数
	 */
	public int update(SalesObjectivesDailyDto dto);

	/**
	 * 削除
	 * 
	 * @param dto	売上目標（日単位）DTO
	 * @return	件数
	 */
	public int delete(SalesObjectivesDailyDto dto);
	
	/**
	 * 会社コード、オフィスコード、日付（年月のみ使用）をキーに売上目標（日単位）からレコードを削除
	 * 
	 * @param 	companyCd	会社コード
	 * @return	officeCd	オフィスコード
	 * @return	date		日付（年月のみ使用）
	 */
	@Sql(
			"DELETE " +
			"FROM sales_objectives_daily " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') "
	)
	@Arguments({ "companyCd", "officeCd", "date" })
	public int deleteDaily(Integer companyCd,Integer officeCd,Timestamp date);
	
	/**
	 * @param 
	 * @return
	 */
	@Sql(
			"INSERT INTO " +
			"  sales_objectives_daily  " +
			"  (company_cd,office_cd,objectives_date,objectives_proceeds,reg_user,reg_date,upd_user,upd_date,sync_no) " +
			"SELECT  " +
			"  sogg.company_cd, " +
			"  sogg.office_cd, " +
			"  sogg.objectives_date, " +
			"  SUM(objectives_proceeds) AS objectives_proceeds, " +
			"  /*name*/ AS reg_user, " +
			"  to_timestamp(to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS'), 'YYYY-MM-DD HH24:MI:SS') AS reg_date, " +
			"  /*name*/ AS upd_user, " +
			"  to_timestamp(to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS'), 'YYYY-MM-DD HH24:MI:SS') AS upd_date, " +
			"  null AS sync_no " +
			"FROM  " +
			"  sales_objectives_goods_group sogg  " +
			"WHERE  " +
			"  sogg.company_cd = /*companyCd*/ " +
			"  AND sogg.office_cd = /*officeCd*/ " +
			"  AND to_char(sogg.objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') " +
			"GROUP BY  " +
			"  sogg.company_cd,sogg.office_cd,sogg.objectives_date " +
			"ORDER BY " +
			"  sogg.objectives_date "
	)
	@Arguments({ "companyCd", "officeCd", "date","name" })
	public int insertDaily(Integer companyCd,Integer officeCd,Timestamp date,String name);

}
