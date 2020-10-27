/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 *
 * @author shimajiri;2011/02/07
 *
 */
public class PrintUserDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 870500132510502566L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private Integer putNo;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private String puName;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private double putFormY;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private double putFormX;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private String sheetSpeciation;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private String labelCnt;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private boolean delFlg;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private Integer company_cd;
	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	private boolean firstFlg;
	/**
	 * 種類区分
	 */
	private String putTypeKbn;
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * @author shimajiri;2011/02/07
	 * @return pusNo
	 */
	public Integer getPutNo() {
		return putNo;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param pusNo セットする pusNo
	 */
	public void setPutNo(Integer pusNo) {
		this.putNo = pusNo;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return pusName
	 */
	public String getPuName() {
		return puName;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param pusName セットする pusName
	 */
	public void setPuName(String pusName) {
		this.puName = pusName;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return putFormY
	 */
	public double getPutFormY() {
		return putFormY;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param putFormY セットする putFormY
	 */
	public void setPutFormY(double putFormY) {
		this.putFormY = putFormY;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return putFormX
	 */
	public double getPutFormX() {
		return putFormX;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param putFormX セットする putFormX
	 */
	public void setPutFormX(double putFormX) {
		this.putFormX = putFormX;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return sheetSpeciation
	 */
	public String getSheetSpeciation() {
		return sheetSpeciation;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param sheetSpeciation セットする sheetSpeciation
	 */
	public void setSheetSpeciation(String sheetSpeciation) {
		this.sheetSpeciation = sheetSpeciation;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return labelCnt
	 */
	public String getLabelCnt() {
		return labelCnt;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param labelCnt セットする labelCnt
	 */
	public void setLabelCnt(String labelCnt) {
		this.labelCnt = labelCnt;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return delFlg
	 */
	public boolean isDelFlg() {
		return delFlg;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param delFlg セットする delFlg
	 */
	public void setDelFlg(boolean delFlg) {
		this.delFlg = delFlg;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return company_cd
	 */
	public Integer getCompany_cd() {
		return company_cd;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param company_cd セットする company_cd
	 */
	public void setCompany_cd(Integer company_cd) {
		this.company_cd = company_cd;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @return firstFlg
	 */
	public boolean isFirstFlg() {
		return firstFlg;
	}
	/**
	 * @author shimajiri;2011/02/07
	 * @param firstFlg セットする firstFlg
	 */
	public void setFirstFlg(boolean firstFlg) {
		this.firstFlg = firstFlg;
	}
	/**
	 * @return putTypeKbn
	 */
	public String getPutTypeKbn() {
		return putTypeKbn;
	}
	/**
	 * @param putTypeKbn セットする putTypeKbn
	 */
	public void setPutTypeKbn(String putTypeKbn) {
		this.putTypeKbn = putTypeKbn;
	}
}
