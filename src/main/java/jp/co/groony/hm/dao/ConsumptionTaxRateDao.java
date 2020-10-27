/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ConsumptionTaxRateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 消費税率DAO
 * @author shirokawa
 */
@S2Dao(bean=ConsumptionTaxRateDto.class)
public interface ConsumptionTaxRateDao {

	/**
	 * @return
	 */
	public ConsumptionTaxRateDto[] selectAll();

	/**
	 * @param ctrId
	 * @param companyCd
	 * @return
	 */
	@Arguments( { "ctr_id", "company_cd" })
	public ConsumptionTaxRateDto selectById(Integer ctrId, Integer companyCd);

	/**
	 * 会社コード検索
	 * @return
	 */
	@Query("ORDER BY ctr_start_date")
	@Arguments( { "company_cd" })
	public List<ConsumptionTaxRateDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コードを条件に税率を取得
	 * @param companyCd	会社コード
	 * @return 税率
	 */
	@Sql(
		"SELECT " +
			"ctr.ctr_rate " +
		"FROM " +
			"consumption_tax_rate ctr " +
		"WHERE " +
			"ctr.company_cd = /*companyCd*/ " +
		"AND " +
			"ctr.ctr_start_date <= CURRENT_TIMESTAMP " +
		"AND " +
			"( ctr.ctr_end_date is null OR ctr.ctr_end_date >= CURRENT_TIMESTAMP ) "
			)
	@Arguments( { "companyCd" })
	public Float selectCtrRate(Integer companyCd);

	/**
	 * 会社コード、日付を条件に税率を取得
	 * @param 会社コード
	 * @param 日付
	 * @return 税率
	 */
	@Sql(
		"SELECT " +
			"ctr.ctr_rate " +
		"FROM " +
			"consumption_tax_rate ctr " +
		"WHERE " +
			"ctr.company_cd = /*companyCd*/ " +
		"AND " +
			"ctr.ctr_start_date <= /*date*/ " +
		"AND " +
			"( ctr.ctr_end_date is null OR ctr.ctr_end_date >= /*date*/ ) "
			)
	@Arguments( { "companyCd", "date" })
	public Float selectCtrRateByCompanyCdDate(Integer companyCd, Timestamp date);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("ctrId")
	public int insert(ConsumptionTaxRateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ConsumptionTaxRateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ConsumptionTaxRateDto dto);

}
