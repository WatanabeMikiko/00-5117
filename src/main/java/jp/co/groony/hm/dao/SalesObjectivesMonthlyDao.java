/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上目標（月単位）DAO
 * @author fukuie
 */
@S2Dao(bean=SalesObjectivesMonthlyDto.class)
public interface SalesObjectivesMonthlyDao {

	/**
	 * @return
	 */
	public SalesObjectivesMonthlyDto[] selectAll();

	/**
	 * 会社コード、オフィスコード、日付をキーにレコードを取得
	 *
	 * @param companyCd			会社コード
	 * @param officeCd			オフィスコード
	 * @param objectivesDate	日付
	 * @return	売上目標（月単位）DTO
	 */
	@Arguments( { "company_cd", "office_cd", "objectives_date" })
	public SalesObjectivesMonthlyDto selectById(Integer companyCd, Integer officeCd,
			Timestamp objectivesDate);

	/**
	 * 初回売上目標データ取得
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 */
	@Sql(
			"SELECT objectives_date " +
			"FROM sales_objectives_monthly " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY objectives_date ASC " +
			"limit 1 "
			)
	@Arguments( { "companyCd", "officeCd" } )
	public Timestamp selByFast( Integer companyCd,Integer officeCd );

	/**
	 * 最新日付売上目標データ取得
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 */
	@Sql(
			"SELECT objectives_date " +
			"FROM sales_objectives_monthly " +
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
			"SELECT to_char(objectives_date,'YYYYMM') AS yearMonth " +
			"FROM sales_objectives_monthly " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_Cd = /*officeCd*/ " +
			"ORDER BY objectives_date DESC " +
			"LIMIT 1 "
	)
	@Arguments( { "companyCd", "officeCd" })
	public String selectToDate(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループの目標金額合計を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param objectivesDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"SUM(so.objectives_proceeds) " +
			"FROM " +
				"sales_objectives_monthly so " +
			"WHERE " +
				"so.company_cd = /*companyCd*/ " +
				"AND to_char(so.objectives_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_date(/*objectivesDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMM + "')" +
				"AND EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm.office_cd = so.office_cd " +
				") "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "objectivesDate" })
	public Long selectByTenpoGroupNoObjectivesDate(Integer companyCd,Integer tenpoGroupNo,Timestamp objectivesDate);

	/**
	 * 挿入
	 * @param dto	売上目標（月単位）DTO
	 * @return 件数
	 */
	public int insert(SalesObjectivesMonthlyDto dto);

	/**
	 * 更新
	 * @param dto	売上目標（月単位）DTO
	 * @return 件数
	 */
	public int update(SalesObjectivesMonthlyDto dto);

	/**
	 * 削除
	 * @param dto	売上目標（月単位）DTO
	 * @return 件数
	 */
	public int delete(SalesObjectivesMonthlyDto dto);

	/**
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE " +
			"FROM sales_objectives_monthly " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND objectives_date = /*date*/ "
	)
	@Arguments({ "companyCd", "officeCd", "date" })
	public int deleteMonthly(Integer companyCd,Integer officeCd,Timestamp date);

	/**
	 * 会社コード、オフィスコード、日付の年をキーにレコードを削除
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param date		日付（年のみ使用）
	 * @return 件数
	 */
	@Sql(
			"DELETE " +
			"FROM sales_objectives_monthly " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(objectives_date,'YYYY') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY') "
	)
	@Arguments({ "companyCd", "officeCd", "date" })
	public int deleteYear(Integer companyCd, Integer officeCd, Timestamp date);

	/**
	 * @param dto
	 * @return
	 */
	@Sql(
			"INSERT INTO " +
			"  sales_objectives_monthly " +
			"  (company_cd,office_cd,objectives_date,objectives_proceeds,reg_user,reg_date,upd_user,upd_date,sync_no) " +
			"SELECT " +
			"  sod.company_cd, " +
			"  sod.office_cd, " +
			"  to_timestamp(to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') || '-01','YYYY-MM-DD') AS objectives_date, " +
			"  SUM(objectives_proceeds) AS objectives_proceeds, " +
			"  /*name*/ AS reg_user, " +
			"  to_timestamp(to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS'), 'YYYY-MM-DD HH24:MI:SS') AS reg_date, " +
			"  /*name*/ AS upd_user, " +
			"  to_timestamp(to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS'), 'YYYY-MM-DD HH24:MI:SS') AS upd_date, " +
			"  null AS sync_no " +
			"FROM  " +
			"  sales_objectives_daily sod  " +
			"WHERE  " +
			"  sod.company_cd = /*companyCd*/ " +
			"  AND sod.office_cd = /*officeCd*/ " +
			"  AND to_char(sod.objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') " +
			"GROUP BY  " +
			"  sod.company_cd,sod.office_cd "
	)
	@Arguments({ "companyCd", "officeCd", "date","name" })
	public int insertMonthly(Integer companyCd,Integer officeCd,Timestamp date,String name);

	/**
	 * 目標の最終登録月検索
	 * @author shimajiri;2010/08/19
	 * @param companyCd 会社コード
	 * @param officeCd	オフィスコード
	 * @return 日付
	 */
	@Sql(
			"SELECT MAX(objectives_date) " +
			"FROM sales_objectives_monthly " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "
	)
	@Arguments({"companyCd", "officeCd"})
	public Timestamp selectLastMonthly(Integer companyCd ,Integer officeCd );

	/**
	 * 会社コード、オフィスコード、日付の年をキーにレコードを取得
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param date		日付（年のみ使用）
	 * @return 売上目標（月単位）DTOのリスト
	 */
	//2010/10/04 hamada add
//	@Sql(
//			"SELECT * " +
//			"FROM sales_objectives_monthly " +
//			"WHERE company_cd = /*companyCd*/ " +
//			"AND office_cd = /*officeCd*/ " +
//			"AND to_char(objectives_date,'YYYY') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY') "
//	)
	@Sql(
			"SELECT * " +
			"FROM sales_objectives_monthly " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "
	)
	@Arguments({ "companyCd", "officeCd", "date" })
	public List<SalesObjectivesMonthlyDto> selectByObjectivesDateYear(Integer companyCd, Integer officeCd, Timestamp date);

	/**
	 * 全社の目標金額合計を取得
	 * @param companyCd
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(a.objectives_proceeds, 0) AS allObjectsProceeds " +
			"FROM ( " +
				"SELECT " +
					"SUM(objectives_proceeds) objectives_proceeds " +
				"FROM sales_objectives_monthly " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND to_char(objectives_date,'yyyymmdd') BETWEEN /*openDate*/ AND /*endDate*/ " +
					") a"
		)
	@Arguments( { "companyCd", "openDate", "endDate" })
	public Long selectByAllCompanyObjectsProceeds(Integer companyCd, String openDate, String endDate);
}
