/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * @author Administrator
 *
 */
public class KokyakuGroupExpDto extends KokyakuGroupDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8983533074912530522L;

	/*----------------------------------------------*/
	/* 項目											*/
	/*----------------------------------------------*/	

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 会員番号
	 */
	private String kyaKaiinNo;
	
	
	

	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
	}

	public String getKyaName() {
		return kyaName;
	}

	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}
	
	
	
}
