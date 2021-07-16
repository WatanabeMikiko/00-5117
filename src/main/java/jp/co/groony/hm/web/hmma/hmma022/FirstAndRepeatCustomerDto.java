package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 新規・リピート分析Dto
 * @author y.matsuura
 *
 */
public class FirstAndRepeatCustomerDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3167067525647293672L;

	/**
	 * 担当者名
	 */
	private String tantouName;

	/**
	 * 担当者ID
	 */
	private String tantouId;

	/**
	 * 新規顧客分析
	 */
	private VisitCustomerAnalyzeDto firstVisitAnalyzeDto;

	/**
	 * リピート顧客分析
	 */
	private VisitCustomerAnalyzeDto repeatVisitAnalyzeDto;

	public String getTantouName() {
		return tantouName;
	}

	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	public String getTantouId() {
		return tantouId;
	}

	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	public List<VisitCustomerAnalyzeDto> getFirstVisitAnalyzeItems() {
		List<VisitCustomerAnalyzeDto> fvaItems = new ArrayList<VisitCustomerAnalyzeDto>();
		fvaItems.add(firstVisitAnalyzeDto);
		return fvaItems;
	}

	public VisitCustomerAnalyzeDto getFirstVisitAnalyzeDto() {
		return firstVisitAnalyzeDto;
	}

	public void setFirstVisitAnalyzeDto(VisitCustomerAnalyzeDto firstVisitAnalyzeDto) {
		this.firstVisitAnalyzeDto = firstVisitAnalyzeDto;
	}

	public List<VisitCustomerAnalyzeDto> getRepeatVisitAnalyzeItems() {
		List<VisitCustomerAnalyzeDto> rvaItems = new ArrayList<VisitCustomerAnalyzeDto>();
		rvaItems.add(repeatVisitAnalyzeDto);
		return rvaItems;
	}

	public VisitCustomerAnalyzeDto getRepeatVisitAnalyzeDto() {
		return repeatVisitAnalyzeDto;
	}

	public void setRepeatVisitAnalyzeDto(VisitCustomerAnalyzeDto repeatVisitAnalyzeDto) {
		this.repeatVisitAnalyzeDto = repeatVisitAnalyzeDto;
	}


}