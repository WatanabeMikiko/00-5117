package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesDailySummaryTaskRecoveryParameterDto;

import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 売上集計バッチ制御 リカバリー処理のパラメータDAO
 * @author shirokawa
 */
@S2Dao(bean=SalesDailySummaryTaskRecoveryParameterDto.class)
public interface SalesDailySummaryTaskRecoveryParameterDao {

	/**
	 * 全部取得
	 * @return
	 */
	public List<SalesDailySummaryTaskRecoveryParameterDto> selectAll();

//	/**
//	 * @param parameterNo
//	 * @return
//	 */
//	@Arguments("parameter_no")
//	public SalesDailySummaryTaskRecoveryParameterDto selectById(
//			Integer parameterNo);
//
//	/**
//	 * @param salesDailySummaryTaskRecoveryParameterDto
//	 * @return
//	 */
//	public int insert(
//			SalesDailySummaryTaskRecoveryParameterDto salesDailySummaryTaskRecoveryParameterDto);
//
//	/**
//	 * @param salesDailySummaryTaskRecoveryParameterDto
//	 * @return
//	 */
//	public int update(
//			SalesDailySummaryTaskRecoveryParameterDto salesDailySummaryTaskRecoveryParameterDto);
//
//	/**
//	 * @param salesDailySummaryTaskRecoveryParameterDto
//	 * @return
//	 */
//	public int delete(
//			SalesDailySummaryTaskRecoveryParameterDto salesDailySummaryTaskRecoveryParameterDto);

}
