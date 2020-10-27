/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;

/**
 * 来店動機別反響分析DTO
 * @author hyamada
 *
 */
public class RaitenDokiHankyoBunsekiDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -198925739198028908L;

	/**
	 * 来店動機グループ名
	 */
	private String raitenDokiGroupName;

	/**
	 * 来店動機名
	 */
	private String raitenDokiName;

	/**
	 * 反響数
	 */
	private Long hankyoCount;

	/**
	 * 予約数
	 */
	private Long reservationCount;

	/**
	 * 予約率
	 */
	private Float reservationPer;

	/**
	 * 実来店数
	 */
	private Long raitenCount;

	/**
	 * 実来店率
	 */
	private Float raitenPer;

	/**
	 * 初回時総売上
	 */
	private Long firstTotalSales;

	/**
	 * 初回客単価
	 */
	private Long firstTotalTanka;

	/**
	 * 初回契約総売上
	 */
	private Long firstKeiyakuTotalSales;

	/**
	 * 契約数
	 */
	private Long keiyakuCount;

	/**
	 * 契約単価
	 */
	private Long keiyakuTanka;

	/**
	 * 契約率
	 */
	private Float keiyakuPer;

	/**
	 * @return raitenDokiGroupName
	 */
	public String getRaitenDokiGroupName() {
		return raitenDokiGroupName;
	}

	/**
	 * @param raitenDokiGroupName セットする raitenDokiGroupName
	 */
	public void setRaitenDokiGroupName(String raitenDokiGroupName) {
		this.raitenDokiGroupName = raitenDokiGroupName;
	}

	/**
	 * @return raitenDokiName
	 */
	public String getRaitenDokiName() {
		return raitenDokiName;
	}

	/**
	 * @param raitenDokiName セットする raitenDokiName
	 */
	public void setRaitenDokiName(String raitenDokiName) {
		this.raitenDokiName = raitenDokiName;
	}

	/**
	 * @return hankyoCount
	 */
	public Long getHankyoCount() {
		return hankyoCount;
	}

	/**
	 * @param hankyoCount セットする hankyoCount
	 */
	public void setHankyoCount(Long hankyoCount) {
		this.hankyoCount = hankyoCount;
	}

	/**
	 * @return reservationCount
	 */
	public Long getReservationCount() {
		return reservationCount;
	}

	/**
	 * @param reservationCount セットする reservationCount
	 */
	public void setReservationCount(Long reservationCount) {
		this.reservationCount = reservationCount;
	}

	/**
	 * @return reservationPer
	 */
	public Float getReservationPer() {
		return reservationPer;
	}

	/**
	 * @param reservationPer セットする reservationPer
	 */
	public void setReservationPer(Float reservationPer) {
		this.reservationPer = reservationPer;
	}

	/**
	 * @return raitenCount
	 */
	public Long getRaitenCount() {
		return raitenCount;
	}

	/**
	 * @param raitenCount セットする raitenCount
	 */
	public void setRaitenCount(Long raitenCount) {
		this.raitenCount = raitenCount;
	}

	/**
	 * @return raitenPer
	 */
	public Float getRaitenPer() {
		return raitenPer;
	}

	/**
	 * @param raitenPer セットする raitenPer
	 */
	public void setRaitenPer(Float raitenPer) {
		this.raitenPer = raitenPer;
	}

	/**
	 * @return firstTotalSales
	 */
	public Long getFirstTotalSales() {
		return firstTotalSales;
	}

	/**
	 * @param firstTotalSales セットする firstTotalSales
	 */
	public void setFirstTotalSales(Long firstTotalSales) {
		this.firstTotalSales = firstTotalSales;
	}

	/**
	 * @return firstTotalTanka
	 */
	public Long getFirstTotalTanka() {
		return firstTotalTanka;
	}

	/**
	 * @param firstTotalTanka セットする firstTotalTanka
	 */
	public void setFirstTotalTanka(Long firstTotalTanka) {
		this.firstTotalTanka = firstTotalTanka;
	}

	/**
	 * @return firstKeiyakuTotalSales
	 */
	public Long getFirstKeiyakuTotalSales() {
		return firstKeiyakuTotalSales;
	}

	/**
	 * @param firstKeiyakuTotalSales セットする firstKeiyakuTotalSales
	 */
	public void setFirstKeiyakuTotalSales(Long firstKeiyakuTotalSales) {
		this.firstKeiyakuTotalSales = firstKeiyakuTotalSales;
	}

	/**
	 * @return keiyakuCount
	 */
	public Long getKeiyakuCount() {
		return keiyakuCount;
	}

	/**
	 * @param keiyakuCount セットする keiyakuCount
	 */
	public void setKeiyakuCount(Long keiyakuCount) {
		this.keiyakuCount = keiyakuCount;
	}

	/**
	 * @return keiyakuTanka
	 */
	public Long getKeiyakuTanka() {
		return keiyakuTanka;
	}

	/**
	 * @param keiyakuTanka セットする keiyakuTanka
	 */
	public void setKeiyakuTanka(Long keiyakuTanka) {
		this.keiyakuTanka = keiyakuTanka;
	}

	/**
	 * @return keiyakuPer
	 */
	public Float getKeiyakuPer() {
		return keiyakuPer;
	}

	/**
	 * @param keiyakuPer セットする keiyakuPer
	 */
	public void setKeiyakuPer(Float keiyakuPer) {
		this.keiyakuPer = keiyakuPer;
	}
}
