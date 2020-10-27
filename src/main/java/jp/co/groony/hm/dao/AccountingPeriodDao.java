/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 会計期間DAO
 * @author shimajiri;2010/08/03
 */
@S2Dao(bean=AccountingPeriodDto.class)
public interface AccountingPeriodDao {

	/**
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public AccountingPeriodDto[] selectAll();

	/**
	 * @author shimajiri;2010/08/03
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	@Arguments( { "company_cd", "ap_no" })
	public AccountingPeriodDto selectById(int companyCd, Integer apNo);

	/**
	 * 会社コードで検索
	 * @author shimajiri;2010/08/04
	 * @return
	 */
	@Sql(
			"SELECT *," +
			"	to_char(beginning,'yyyy/MM/dd') as dispBeginning," +
			"	to_char(ending,'yyyy/MM/dd') as dispEnding " +
			"FROM accounting_period " +
			"WHERE company_cd = /*comapnyCd*/ " +
			"ORDER BY period ASC"
	)
	@Arguments({"companyCd"})
	public List<AccountingPeriodDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コード
	 * @author shimajiri;2010/08/04
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM accounting_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ap_no > /*apNo*/ " +
			"ORDER BY period ASC "
	)
	@Arguments({"companyCd","apNo"})
	public List<AccountingPeriodDto> selectByApNoAndCompany(Integer companyCd,Integer apNo);

	/**
	 *
	 * @author shimajiri;2010/08/05
	 * @param companyCd
	 * @param date
	 * @return
	 */
	@Sql(
			"SELECT * FROM accounting_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND beginning <= /*date*/ " +
			"AND ending >= /*date*/ "
	)
	@Arguments({"companyCd","date"})
	public AccountingPeriodDto selectByDateAndCompanyCd(Integer companyCd,Date date);

	@Sql(
			"SELECT MAX(period) " +
			"FROM accounting_period " +
			"WHERE company_cd = /*companyCd*/ "
	)
	@Arguments({"companyCd"})
	public Integer selectMaxPeriod(Integer companyCd);

	/**
	 * 今期の会計期間NOから前期を取得
	 * @author shirokawa;2010/08/25
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"ap1.* " +
			"FROM " +
				"accounting_period ap1 " +
			"WHERE " +
				"ap1.company_cd = /*companyCd*/ " +
				"AND ap1.period = ( " +
					"SELECT " +
						"ap2.period " +
					"FROM " +
						"accounting_period ap2 " +
					"WHERE " +
						"ap2.company_cd = /*companyCd*/ " +
						"AND ap2.ap_no = /*apNo*/ " +
				") - 1 "
	)
	@Arguments({"companyCd","apNo"})
	public AccountingPeriodDto selectPrecedingPeriod(Integer companyCd,Integer apNo);

	/**
	 * 会計期間の月一覧を取得
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_date(to_char(ap.beginning + (cast('1 days' AS INTERVAL) * days.days_count),'" + HmConst.FORMAT_YYYYMM + "'),'" + HmConst.FORMAT_YYYYMM + "') AS monthly " +
			"FROM " +
				"accounting_period ap " +
			"CROSS JOIN " +
				"days " +
			"WHERE " +
				"ap.company_cd = /*companyCd*/ " +
				"AND ap.ap_no = /*apNo*/ " +
				"AND (ap.beginning + (cast('1 days' AS INTERVAL) * days.days_count)) <= ap.ending " +
			"GROUP BY " +
				"monthly " +
			"ORDER BY " +
				"monthly ASC "
	)
	@Arguments({"companyCd","apNo"})
	public List<Date> selectAccountingPeriodMonthly(Integer companyCd,Integer apNo);
	
	/**
	 * 会社の最初の期の期首を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"MIN(ap.beginning) " +
			"FROM " +
				"accounting_period ap " +
			"WHERE " +
				"ap.company_cd = /*companyCd*/ ")
	@Arguments({"companyCd"})
	public Date selectFirstPeriodBeginning(Integer companyCd);

	/**
	 * 開始済み会計期間一覧を取得
	 * （開始していない会計期間は取得しない）
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"accounting_period " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND beginning <= /*nowDate*/ " +
			"ORDER BY " +
				"period ASC "
	)
	@Arguments({ "companyCd", "nowDate" })
	public List<AccountingPeriodDto> selectByCompanyCdNowDate(Integer companyCd, Date nowDate);

	/**
	 * 登録
	 * @author shimajiri;2010/08/03
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("apNo")
	public int insert(AccountingPeriodDto dto);

	/**
	 * 更新
	 * @author shimajiri;2010/08/03
	 * @param dto
	 * @return
	 */
	public int update(AccountingPeriodDto dto);

	/**
	 * 削除
	 * @author shimajiri;2010/08/03
	 * @param dto
	 * @return
	 */
	public int delete(AccountingPeriodDto dto);

}
