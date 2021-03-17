/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 *
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.io.Serializable;

/**
 * 予約表示データ クラス
 *
 * @author abe
 *
 */
public class ReservationDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 予約コード
	 */
	private Long rsvCode;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 予約 年
	 */
	private String rsvYy;
	/**
	 * 予約 月
	 */
	private String rsvMm;
	/**
	 * 予約 日
	 */
	private String rsvDd;
	/**
	 * 予約 曜日
	 */
	private String rsvWeekDay;
	/**
	 * 予約 開始時刻
	 */
	private String rsvStart;
	/**
	 * 予約 終了時刻
	 */
	private String rsvEnd;
	/**
	 * 担当者名
	 */
	private String rsvStaffName;
	/**
	 * 担当者ID
	 */
	private String rsvTantouId;
	/**
	 * 担当者画像パス
	 */
	private String rsvStaffImagePath;
	/**
	 * 担当者データ格納ディレクトリ名
	 */
	private String rsvStaffDataDir;
	/**
	 * サービス名称
	 */
	private String rsvServiceName;
	/**
	 * 店舗名
	 */
	private String ofName;
	/**
	 * 店舗名フリガナ
	 */
	private String rsvOfKname;

	/**
	 * サービス料金合計
	 */
	private int serviceTotalPrice;

	/**
	 * 金額会計時に入力商品有り
	 */
	public boolean priceInputFlg;

	/**
	 * 予約キャンセル締切 年
	 */
	private String cancelLimitRsvYy;
	/**
	 * 予約キャンセル締切 月
	 */
	private String cancelLimitRsvMm;
	/**
	 * 予約キャンセル締切 日
	 */
	private String cancelLimitRsvDd;
	/**
	 * 予約キャンセル締切 曜日
	 */
	private String cancelLimitRsvWeekDay;
	/**
	 * 予約キャンセル締切 時刻
	 */
	private String cancelLimitRsvTime;

	/**
	 * 予約キャンセル締切フラグ
	 */
	private boolean cancelLimitOver = false;

	/**
	 * 店舗アイキャッチ画像URL
	 */
	private String syoukaiEyeCatchingImgUrl;

	/**
	 * 予約キャンセル締切期限（予約時間の○時間前までキャンセル可能）
	 */
	private Integer cancelLimitTimeHour;

	/**
	 * 料金（総額表示用）
	 */
	private int serviceTotalPriceIncludeTax;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 予約コード 設定
	 * @param 予約コード
	 */
	public void setRsvCode(Long rsvCode) {
		this.rsvCode = rsvCode;
	}

	/**
	 * 予約コード 取得
	 * @return 予約コード
	 */
	public Long getRsvCode() {
		return this.rsvCode;
	}

	/**
	 * 端末ID 設定
	 * @param 端末ID
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * 端末ID 取得
	 * @return 端末ID
	 */
	public String getTermId() {
		return this.termId;
	}

	/**
	 * オフィスコード 設定
	 * @param オフィスコード
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * オフィスコード 取得
	 * @return オフィスコード
	 */
	public Integer getOfficeCd() {
		return this.officeCd;
	}

	/**
	 * 予約 年 設定
	 * @param 年
	 */
	public void setRsvYy(String rsvYy) {
		this.rsvYy = rsvYy;
	}

	/**
	 * 予約 年 取得
	 * @return 年
	 */
	public String getRsvYy() {
		return this.rsvYy;
	}

	/**
	 * 予約 月 設定
	 * @param 月
	 */
	public void setRsvMm(String rsvMm) {
		this.rsvMm = rsvMm;
	}

	/**
	 * 予約 月 取得
	 * @return 月
	 */
	public String getRsvMm() {
		return this.rsvMm;
	}

	/**
	 * 予約 日 設定
	 * @param 日
	 */
	public void setRsvDd(String rsvDd) {
		this.rsvDd = rsvDd;
	}

	/**
	 * 予約 日 取得
	 * @return 日
	 */
	public String getRsvDd() {
		return this.rsvDd;
	}

	/**
	 * 予約 曜日 設定
	 * @param 曜日
	 */
	public void setRsvWeekDay(String rsvWeekDay) {
		this.rsvWeekDay = rsvWeekDay;
	}

	/**
	 * 予約 曜日 取得
	 * @return 曜日
	 */
	public String getRsvWeekDay() {
		return this.rsvWeekDay;
	}

	/**
	 * 予約 開始時刻 設定
	 * @param 開始時刻
	 */
	public void setRsvStart(String rsvStart) {
		this.rsvStart = rsvStart;
	}

	/**
	 * 予約 開始時刻 取得
	 * @return 開始時刻
	 */
	public String getRsvStart() {
		return this.rsvStart;
	}


	/**
	 * 予約 終了時刻 設定
	 * @param 終了時刻
	 */
	public void setRsvEnd(String rsvEnd) {
		this.rsvEnd = rsvEnd;
	}

	/**
	 * 予約 終了時刻 取得
	 * @return 終了時刻
	 */
	public String getRsvEnd() {
		return this.rsvEnd;
	}

	/**
	 * 担当スタッフID 設定
	 * @param tantouId
	 */
	public void setRsvTantouId(String tantouId) {
		this.rsvTantouId = tantouId;
	}

	/**
	 * 担当スタッフID 取得
	 * @return tantouId
	 */
	public String getRsvTantouId() {
		return this.rsvTantouId;
	}

	/**
	 * 担当スタッフ名称 設定
	 * @param 名称
	 */
	public void setRsvStaffName(String rsvStaffName) {
		this.rsvStaffName = rsvStaffName;
	}

	/**
	 * 担当スタッフ名称 取得
	 * @return 名称
	 */
	public String getRsvStaffName() {
		return this.rsvStaffName;
	}

	/**
	 * 担当スタッフ画像パス 設定
	 * @param 画像パス
	 */
	public void setRsvStaffImagePath(String rsvStaffImagePath) {
		this.rsvStaffImagePath = rsvStaffImagePath;
	}

	/**
	 * 担当スタッフ画像パス 取得
	 * @return 画像パス
	 */
	public String getRsvStaffImagePath() {
		return this.rsvStaffImagePath;
	}

	/**
	 * 担当者データ格納ディレクトリ名 設定
	 */
	public void setRsvStaffDataDir(String rsvStaffDataDir) {
		this.rsvStaffDataDir = rsvStaffDataDir;
	}

	/**
	 * 担当者データ格納ディレクトリ名 取得
	 */
	public String getRsvStaffDataDir() {
		return this.rsvStaffDataDir;
	}

	/**
	 * 選択サービス名称 設定
	 * @param リスト
	 */
	public void setRsvServiceName(String rsvServiceName) {
		this.rsvServiceName = rsvServiceName;
	}

	/**
	 * 選択サービス名称 取得
	 * @return リスト
	 */
	public String getRsvServiceName() {
		return this.rsvServiceName;
	}

	/**
	 * 店舗名 設定
	 * @param 店舗名
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * 店舗名 設定
	 * @return 店舗名
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * 店舗名フリガナ 取得
	 * @param 店舗名
	 */
	public String getRsvOfKname() {
		return rsvOfKname;
	}
	/**
	 * 店舗名フリガナ 設定
	 */
	public void setRsvOfKname(String rsvOfKname) {
		this.rsvOfKname = rsvOfKname;
	}

	/**
	 * @return serviceTotalPrice
	 */
	public int getServiceTotalPrice() {
		return serviceTotalPrice;
	}

	/**
	 * @param serviceTotalPrice セットする serviceTotalPrice
	 */
	public void setServiceTotalPrice(int serviceTotalPrice) {
		this.serviceTotalPrice = serviceTotalPrice;
	}

	/**
	 * @return priceInputFlg
	 */
	public boolean isPriceInputFlg() {
		return priceInputFlg;
	}

	/**
	 * @param priceInputFlg セットする priceInputFlg
	 */
	public void setPriceInputFlg(boolean priceInputFlg) {
		this.priceInputFlg = priceInputFlg;
	}

	/**
	 * @return cancelLimitRsvYy
	 */
	public String getCancelLimitRsvYy() {
		return cancelLimitRsvYy;
	}

	/**
	 * @param cancelLimitRsvYy セットする cancelLimitRsvYy
	 */
	public void setCancelLimitRsvYy(String cancelLimitRsvYy) {
		this.cancelLimitRsvYy = cancelLimitRsvYy;
	}

	/**
	 * @return cancelLimitRsvMm
	 */
	public String getCancelLimitRsvMm() {
		return cancelLimitRsvMm;
	}

	/**
	 * @param cancelLimitRsvMm セットする cancelLimitRsvMm
	 */
	public void setCancelLimitRsvMm(String cancelLimitRsvMm) {
		this.cancelLimitRsvMm = cancelLimitRsvMm;
	}

	/**
	 * @return cancelLimitRsvDd
	 */
	public String getCancelLimitRsvDd() {
		return cancelLimitRsvDd;
	}

	/**
	 * @param cancelLimitRsvDd セットする cancelLimitRsvDd
	 */
	public void setCancelLimitRsvDd(String cancelLimitRsvDd) {
		this.cancelLimitRsvDd = cancelLimitRsvDd;
	}

	/**
	 * @return cancelLimitRsvWeekDay
	 */
	public String getCancelLimitRsvWeekDay() {
		return cancelLimitRsvWeekDay;
	}

	/**
	 * @param cancelLimitRsvWeekDay セットする cancelLimitRsvWeekDay
	 */
	public void setCancelLimitRsvWeekDay(String cancelLimitRsvWeekDay) {
		this.cancelLimitRsvWeekDay = cancelLimitRsvWeekDay;
	}

	/**
	 * @return cancelLimitRsvTime
	 */
	public String getCancelLimitRsvTime() {
		return cancelLimitRsvTime;
	}

	/**
	 * @param cancelLimitRsvTime セットする cancelLimitRsvTime
	 */
	public void setCancelLimitRsvTime(String cancelLimitRsvTime) {
		this.cancelLimitRsvTime = cancelLimitRsvTime;
	}

	/**
	 * @return cancelLimitOver
	 */
	public boolean isCancelLimitOver() {
		return cancelLimitOver;
	}

	/**
	 * @param cancelLimitOver セットする cancelLimitOver
	 */
	public void setCancelLimitOver(boolean cancelLimitOver) {
		this.cancelLimitOver = cancelLimitOver;
	}

	/**
	 * @return cancelLimitOver
	 */
	public boolean getCancelLimitOver() {
		return cancelLimitOver;
	}

	public String getSyoukaiEyeCatchingImgUrl() {
		return syoukaiEyeCatchingImgUrl;
	}

	public void setSyoukaiEyeCatchingImgUrl(String syoukaiEyeCatchingImgUrl) {
		this.syoukaiEyeCatchingImgUrl = syoukaiEyeCatchingImgUrl;
	}

	public Integer getCancelLimitTimeHour() {
		return cancelLimitTimeHour;
	}

	public void setCancelLimitTimeHour(Integer cancelLimitTimeHour) {
		this.cancelLimitTimeHour = cancelLimitTimeHour;
	}

	/**
	 *
	 * @return serviceTotalPriceIncludeTax セットする serviceTotalPriceIncludeTax
	 */
	public int getServiceTotalPriceIncludeTax() {
		return serviceTotalPriceIncludeTax;
	}

	/**
	 *
	 * @param serviceTotalPriceIncludeTax
	 */
	public void setServiceTotalPriceIncludeTax(int serviceTotalPriceIncludeTax) {
		this.serviceTotalPriceIncludeTax = serviceTotalPriceIncludeTax;
	}



}