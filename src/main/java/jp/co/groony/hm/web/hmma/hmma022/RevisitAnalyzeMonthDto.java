/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * 月単位再来店分析データ情報DTO
 * @author shirokawa
 *
 */
public class RevisitAnalyzeMonthDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6774388034260271061L;

	/**
	 * 年月
	 */
	private Timestamp month;
	
	/**
	 * 新規
	 */
	private RevisitAnalyzeDto firstRevisitAnalyzeDto;
	
	/**
	 * ２回目
	 */
	private RevisitAnalyzeDto secondRevisitAnalyzeDto;
	
	/**
	 * ３回以上
	 */
	private RevisitAnalyzeDto repeaterRevisitAnalyzeDto;
	
	
	/**
	 * @return firstRevisitAnalyzeDto
	 */
	public RevisitAnalyzeDto getFirstRevisitAnalyzeDto() {
		return firstRevisitAnalyzeDto;
	}

	/**
	 * @param firstRevisitAnalyzeDto 設定する firstRevisitAnalyzeDto
	 */
	public void setFirstRevisitAnalyzeDto(RevisitAnalyzeDto firstRevisitAnalyzeDto) {
		this.firstRevisitAnalyzeDto = firstRevisitAnalyzeDto;
	}

	/**
	 * @return month
	 */
	public Timestamp getMonth() {
		return month;
	}

	/**
	 * @param month 設定する month
	 */
	public void setMonth(Timestamp month) {
		this.month = month;
	}

	/**
	 * @return repeaterRevisitAnalyzeDto
	 */
	public RevisitAnalyzeDto getRepeaterRevisitAnalyzeDto() {
		return repeaterRevisitAnalyzeDto;
	}

	/**
	 * @param repeaterRevisitAnalyzeDto 設定する repeaterRevisitAnalyzeDto
	 */
	public void setRepeaterRevisitAnalyzeDto(
			RevisitAnalyzeDto repeaterRevisitAnalyzeDto) {
		this.repeaterRevisitAnalyzeDto = repeaterRevisitAnalyzeDto;
	}

	/**
	 * @return secondRevisitAnalyzeDto
	 */
	public RevisitAnalyzeDto getSecondRevisitAnalyzeDto() {
		return secondRevisitAnalyzeDto;
	}

	/**
	 * @param secondRevisitAnalyzeDto 設定する secondRevisitAnalyzeDto
	 */
	public void setSecondRevisitAnalyzeDto(RevisitAnalyzeDto secondRevisitAnalyzeDto) {
		this.secondRevisitAnalyzeDto = secondRevisitAnalyzeDto;
	}
	
	/**
	 * @return firstRevisitAnalyzeDto
	 */
	public List<RevisitAnalyzeDto> getFirstRevisitAnalyzeItems() {
		List<RevisitAnalyzeDto> fraItems = new ArrayList<RevisitAnalyzeDto>();
		fraItems.add(firstRevisitAnalyzeDto);
		return fraItems;
	}
	/**
	 * @return secondRevisitAnalyzeDto
	 */
	public List<RevisitAnalyzeDto> getSecondRevisitAnalyzeItems() {
		List<RevisitAnalyzeDto> sraItems = new ArrayList<RevisitAnalyzeDto>();
		sraItems.add(secondRevisitAnalyzeDto);
		return sraItems;
	}
	/**
	 * @return firstRevisitAnalyzeDto
	 */
	public List<RevisitAnalyzeDto> getRepeaterRevisitAnalyzeItems() {
		List<RevisitAnalyzeDto> rraItems = new ArrayList<RevisitAnalyzeDto>();
		rraItems.add(repeaterRevisitAnalyzeDto);
		return rraItems;
	}
}
