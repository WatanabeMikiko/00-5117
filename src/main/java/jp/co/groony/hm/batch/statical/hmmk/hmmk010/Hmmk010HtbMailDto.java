/**
 *
 */
package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 受信メール内容DTO
 * @author mcea-yamada
 *
 */
public class Hmmk010HtbMailDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3980477906596615324L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 顧客名
	 */
	private String kokyakuName;

	/**
	 * 顧客名(姓)
	 */
	private String kyaSei;

	/**
	 * 顧客名(名)
	 */
	private String kyaMei;

	/**
	 * 顧客ふりがな
	 */
	private String kyaFurigana;

	/**
	 * 予約年月日
	 */
	private Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	private Timestamp reservationStartTime;

	/**
	 * 担当スタッフ名
	 */
	private String tantouName;

	/**
	 * サービス名
	 */
	private String goodName;

	/**
	 * クーポン名
	 */
	private String couponName;

	/**
	 * 施術時間
	 */
	private Timestamp workTime;

	/**
	 * 予約番号
	 */
	private String reserveNo;

	/**
	 * キャンセルメールか判断する
	 */
	private boolean cancelFlag;

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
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
	 * @return termId
	 */
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return kokyakuName
	 */
	public String getKokyakuName() {
		return kokyakuName;
	}

	/**
	 * @param kokyakuName セットする kokyakuName
	 */
	public void setKokyakuName(String kokyakuName) {
		this.kokyakuName = kokyakuName;
	}

	/**
	 * @return kyaSei
	 */
	public String getKyaSei() {
		return kyaSei;
	}

	/**
	 * @param kyaSei セットする kyaSei
	 */
	public void setKyaSei(String kyaSei) {
		this.kyaSei = kyaSei;
	}

	/**
	 * @return kyaMei
	 */
	public String getKyaMei() {
		return kyaMei;
	}

	/**
	 * @param kyaMei セットする kyaMei
	 */
	public void setKyaMei(String kyaMei) {
		this.kyaMei = kyaMei;
	}

	/**
	 * @return kyaFurigana
	 */
	public String getKyaFurigana() {
		return kyaFurigana;
	}

	/**
	 * @param kyaFurigana セットする kyaFurigana
	 */
	public void setKyaFurigana(String kyaFurigana) {
		this.kyaFurigana = kyaFurigana;
	}

	/**
	 * @return reservationDate
	 */
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return reservationStartTime
	 */
	public Timestamp getReservationStartTime() {
		return reservationStartTime;
	}

	/**
	 * @param reservationStartTime セットする reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	/**
	 * @return tantouName
	 */
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName セットする tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	/**
	 * @return goodName
	 */
	public String getGoodName() {
		return goodName;
	}

	/**
	 * @param goodName セットする goodName
	 */
	public void setGoodName(String goodName) {
		this.goodName = goodName;
	}

	/**
	 * @return workTime
	 */
	public Timestamp getWorkTime() {
		return workTime;
	}

	/**
	 * @param workTime セットする workTime
	 */
	public void setWorkTime(Timestamp workTime) {
		this.workTime = workTime;
	}

	/**
	 * @return reserveNo
	 */
	public String getReserveNo() {
		return reserveNo;
	}

	/**
	 * @param reserveNo セットする reserveNo
	 */
	public void setReserveNo(String reserveNo) {
		this.reserveNo = reserveNo;
	}

	/**
	 * @return cancelFlag
	 */
	public boolean isCancelFlag() {
		return cancelFlag;
	}

	/**
	 * @param cancelFlag セットする cancelFlag
	 */
	public void setCancelFlag(boolean cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	/**
	 * @return couponName
	 */
	public String getCouponName() {
		return couponName;
	}

	/**
	 * @param couponName セットする couponName
	 */
	public void setCouponName(String couponName) {
		this.couponName = couponName;
	}


}
