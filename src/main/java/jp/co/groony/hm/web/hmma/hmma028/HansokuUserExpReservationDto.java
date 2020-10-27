
/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDto;

/**
 * 販売促進ユーザ拡張Dto(予約管理用)
 * @author shirokawa
 *
 */
public class HansokuUserExpReservationDto extends HansokuUserDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 747289185747642886L;

	/**
	 * 過去の担当者フラグ
	 */
	private boolean kakoTantouFlg;

	/**
	 * 予約リスト
	 */
	private List<ReservationDto> reservationItems;

	/**
	 * 予約開始時間(hh:mm)
	 */
	private String reservationStartTimeStr;

	/**
	 * 予約終了時間(hh:mm)
	 */
	private String reservationEndTimeStr;

	/**
	 * 指名フラグ
	 */
	private Boolean nominateFlg;

	/**
	 * 予約表示行数
	 */
	private Integer rsvDspLines;

	/**
	 * メイン担当
     * DBの項目ではない
	 */
	private boolean selectedPowerFlg;

	/**
	 * 仮予約数
	 */
	private Integer tentativeCnt;

	/**
	 * 休日予約不可フラグ<BR>
	 * true : 通常勤務日<BR>
	 * false : スタッフは休日なので予約不可<BR>
	 */
	private boolean impossibleReserveDate;

	/**
	 * 枠不一致
	 * 登録時の枠とタイムチャートの枠が一致していない、または枠が設定されていない
	 * WEB予約以外の同時刻最大数が対応可能人数を超えている
	 */
	private boolean frameMissMatch;

	/**
	 * 予約日
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
	 */
	private Timestamp reservationDate;

	/**
	 * 表示時間（開始）
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
	 */
	private Timestamp dispTimeSt;

    /**
     * 表示時間（終了）
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
     */
    private Timestamp dispTimeEd;

	/**
	 * 営業開始日時
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
	 */
	private Timestamp pStartDate;

	/**
	 * 営業終了日時
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
	 */
	private Timestamp pEndDate;

	/**
	 * 営業開始日時
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
	 * 営業開始前をグレー表示にするときに使用
	 * pStartDateの分を30分単位で丸めたもの（30分未満ならば00分、30分以上ならば30分）
	 */
	private Timestamp pStartDateRound30Min;

	/**
	 * true:ヘルプスタッフ
	 */
	private boolean helpFlg;

	/**
	 * 所属店舗
	 */
	private Integer officeCd;

	/**
	 * 予約管理の表示枠数
	 * （WEB予約枠）
	 */
	private Integer webFrameLimit;

	/**
	 * @return kakoTantouFlg
	 */
	public boolean isKakoTantouFlg() {
		return kakoTantouFlg;
	}

	/**
	 * @param kakoTantouFlg セットする kakoTantouFlg
	 */
	public void setKakoTantouFlg(boolean kakoTantouFlg) {
		this.kakoTantouFlg = kakoTantouFlg;
	}

	/**
	 * @return reservationItems
	 */
	public List<ReservationDto> getReservationItems() {
		return reservationItems;
	}

	/**
	 * @param reservationItems セットする reservationItems
	 */
	public void setReservationItems(List<ReservationDto> reservationItems) {
		this.reservationItems = reservationItems;
	}

	/**
	 * 予約を1件追加する
	 * @param reservationDto
	 */
	public void addReservation(ReservationDto reservationDto){
		if(this.reservationItems == null)this.reservationItems = new ArrayList<ReservationDto>();
		this.reservationItems.add(reservationDto);
	}

	/**
	 * @return reservationStartTimeStr
	 */
	public String getReservationStartTimeStr() {
		return reservationStartTimeStr;
	}

	/**
	 * @param reservationStartTimeStr セットする reservationStartTimeStr
	 */
	public void setReservationStartTimeStr(String reservationStartTimeStr) {
		this.reservationStartTimeStr = reservationStartTimeStr;
	}


	/**
	 * @return reservationEndTimeStr
	 */
	public String getReservationEndTimeStr() {
		return reservationEndTimeStr;
	}

	/**
	 * @param reservationEndTimeStr セットする reservationEndTimeStr
	 */
	public void setReservationEndTimeStr(String reservationEndTimeStr) {
		this.reservationEndTimeStr = reservationEndTimeStr;
	}

	/**
	 * @return nominateFlg
	 */
	public Boolean isNominateFlg() {
		return nominateFlg;
	}

	/**
	 * @param nominateFlg セットする nominateFlg
	 */
	public void setNominateFlg(Boolean nominateFlg) {
		this.nominateFlg = nominateFlg;
	}

	/**
	 * @param rsvDspLines セットする rsvDspLines
	 */
	public void setRsvDspLines(Integer rsvDspLines) {
		this.rsvDspLines = rsvDspLines;
	}

	/**
	 * @return rsvDspLines
	 */
	public Integer getRsvDspLines() {
		return rsvDspLines;
	}

	/**
	 * @return selectedPowerFlg
	 */
	public boolean isSelectedPowerFlg() {
		return selectedPowerFlg;
	}

	/**
	 * @param selectedPowerFlg セットする selectedPowerFlg
	 */
	public void setSelectedPowerFlg(boolean selectedPowerFlg) {
		this.selectedPowerFlg = selectedPowerFlg;
	}

	/**
	 * @return tentativeCnt
	 */
	public Integer getTentativeCnt() {
		return tentativeCnt;
	}

	/**
	 * @param tentativeCnt セットする tentativeCnt
	 */
	public void setTentativeCnt(Integer tentativeCnt) {
		this.tentativeCnt = tentativeCnt;
	}

	public void setImpossibleReserveDate(boolean impossibleReserveDate) {
		this.impossibleReserveDate = impossibleReserveDate;
	}

	public boolean isImpossibleReserveDate() {
		return impossibleReserveDate;
	}

	/**
	 * @return frameMissMatch
	 */
	public boolean isFrameMissMatch() {
		return frameMissMatch;
	}

	/**
	 * @param frameMissMatch セットする frameMissMatch
	 */
	public void setFrameMissMatch(boolean frameMissMatch) {
		this.frameMissMatch = frameMissMatch;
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
	 * @return helpFlg
	 */
	public boolean isHelpFlg() {
		return helpFlg;
	}

	/**
	 * @param helpFlg セットする helpFlg
	 */
	public void setHelpFlg(boolean helpFlg) {
		this.helpFlg = helpFlg;
	}

	/**
	 * @return dispTimeSt
	 */
	public Timestamp getDispTimeSt() {
		return dispTimeSt;
	}

	/**
	 * @param dispTimeSt セットする dispTimeSt
	 */
	public void setDispTimeSt(Timestamp dispTimeSt) {
		this.dispTimeSt = dispTimeSt;
	}

	/**
	 * @return dispTimeEd
	 */
	public Timestamp getDispTimeEd() {
		return dispTimeEd;
	}

	/**
	 * @param dispTimeEd セットする dispTimeEd
	 */
	public void setDispTimeEd(Timestamp dispTimeEd) {
		this.dispTimeEd = dispTimeEd;
	}

	/**
	 * @return pStartDate
	 */
	public Timestamp getpStartDate() {
		return pStartDate;
	}

	/**
	 * @param pStartDate セットする pStartDate
	 */
	public void setpStartDate(Timestamp pStartDate) {
		this.pStartDate = pStartDate;
	}

	/**
	 * @return pEndDate
	 */
	public Timestamp getpEndDate() {
		return pEndDate;
	}

	/**
	 * @param pEndDate セットする pEndDate
	 */
	public void setpEndDate(Timestamp pEndDate) {
		this.pEndDate = pEndDate;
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
	 * @return pStartDateRound30Min
	 */
	public Timestamp getpStartDateRound30Min() {
		return pStartDateRound30Min;
	}

	/**
	 * @param pStartDateRound30Min セットする pStartDateRound30Min
	 */
	public void setpStartDateRound30Min(Timestamp pStartDateRound30Min) {
		this.pStartDateRound30Min = pStartDateRound30Min;
	}

	/**
	 * @return webFrameLimit
	 */
	public Integer getWebFrameLimit() {
		return webFrameLimit;
	}

	/**
	 * @param webFrameLimit セットする webFrameLimit
	 */
	public void setWebFrameLimit(Integer webFrameLimit) {
		this.webFrameLimit = webFrameLimit;
	}

}
