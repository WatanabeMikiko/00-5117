package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * レセコン連携リターン情報 DTO
 * @author s.takahashi
 */

public class RezeptLinkReturnDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4556117626369475022L;

	
	/**
	 * リターンコード
	 */
	private String returnCode;

	/**
	 * データ件数
	 */
	private Integer count;

	/**
	 * レセコン連携情報 (暗号化データ)
	 */
	
	private String rezeptLinkList;

	/**
	 * コンストラクタ
	 */
	public RezeptLinkReturnDto(){}
	
	/**
	 * コンストラクタ
	 * @param returnCode
	 * @param count
	 * @param rezeptLinkList
	 */
	public RezeptLinkReturnDto(String returnCode, Integer count, String rezeptLinkList) {
		super();
		
		this.returnCode = returnCode;
		this.count = count;
		this.rezeptLinkList = rezeptLinkList;
	}


	public String getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(String returnCode) {
		this.returnCode = returnCode;
	}
	
	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public String getRezeptLinkList() {
		return rezeptLinkList;
	}

	public void setRezeptLinkList(String rezeptLinkList) {
		this.rezeptLinkList = rezeptLinkList;
	}


}
