/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.hm.dto.KokyakuDto;

/**
 * 顧客拡張DTO（再来店分析用）
 * @author shirokawa
 *
 */
public class KokyakuExpRevisitAnalyzeDto extends KokyakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4948922535472618837L;

	/**
	 * 来店日
	 */
	private Timestamp visitDate;

//	/**
//	 * 売上合計
//	 */
//	private Integer salTotal;

	/**
	 * 担当者名
	 */
	private String kyaTantouName2;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String salTermId;

	/**
	 * 売上No
	 */
	private Integer salesNo;

	/**
	 * @return visitDate
	 */
	public Timestamp getVisitDate() {
		return visitDate;
	}

	/**
	 * @param visitDate 設定する visitDate
	 */
	public void setVisitDate(Timestamp visitDate) {
		this.visitDate = visitDate;
	}

//	/**
//	 * @return salTotal
//	 */
//	public Integer getSalTotal() {
//		return salTotal;
//	}
//
//	/**
//	 * @param salTotal 設定する salTotal
//	 */
//	public void setSalTotal(Integer salTotal) {
//		this.salTotal = salTotal;
//	}

	/**
	 * @return kyaTantouName
	 */
	public String getKyaTantouName2() {
		return kyaTantouName2;
	}

	/**
	 * @param kyaTantouName セットする kyaTantouName
	 */
	public void setKyaTantouName2(String kyaTantouName2) {
		this.kyaTantouName2 = kyaTantouName2;
	}

	/**
	 * @return officeCd
	 */
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return salTermId
	 */
	public String getSalTermId() {
		return salTermId;
	}

	/**
	 * @param salTermId セットする salTermId
	 */
	public void setSalTermId(String salTermId) {
		this.salTermId = salTermId;
	}

	/**
	 * @return salesNo
	 */
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

}
