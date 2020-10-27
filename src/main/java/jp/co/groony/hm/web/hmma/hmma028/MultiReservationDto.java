
/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;

/**
 * 複数予約用Dto(複数予約 AbsHmma028RegistReservationPage内)
 * @author maetani
 *
 */
public class MultiReservationDto implements Serializable {

	// 新規予約と同様のパラメータ指定

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7541058778280727130L;

	/**
	 * ダイアログメッセージ
	 */
	public String alertMessage;

	/**
	 * 確認ダイアログヘルプ時間外メッセージ確認済みフラグ
	 */
	public boolean confirmedHelpOutTimeMessageFlg;

	/**
	 * 特定機材確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean equipmentConfirmedFlg;

	/**
	 * 特定機材確認メッセージ
	 */
	public String equipmentConfirmMessage;

	/**
	 * チェックメッセージ表示フラグ
	 */
	public Boolean displayConfirmFlg;

	/**
	 * 枠不一致
	 * 登録時の枠とタイムチャートの枠が一致していない、または枠が設定されていない
	 * WEB予約以外の同時刻最大数が対応可能人数を超えている
	 */
	private boolean frameMissMatch;

	/**
	 * 商品ID
	 */
	public List<String> goodsIdItems;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	/**
	 * 商品グループ
	 */
	public List<String> groupIdItems;

	/**
	 * 予約不可時間確認済フラグ
	 */
	public Boolean impossibleReserveConfirmedFlg;

	/**
	 * 会員番号
	 */
	public String kaiinNo;

	/**
	 * 顧客コード
	 */
	public Integer kokyakuCd;

	/**
	 * 最低施術間隔未経過確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean medicalIntervalConfirmedFlg;

	/**
	 * 最低施術間隔未経過メッセージ
	 */
	public String medicalIntervalConfirmMessage;

	/**
	 * 全スタッフ予約対応数超過 確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean ngOverLimitAllConfirmedFlg;

	/**
	 * 満席確認メッセージ
	 */
	public String ngOverSeatConfirmMessage;

	/**
	 * 満席確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean ngOverSeatConfirmedFlg;

	/**
	 * 対応不可能商品確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean ngServiceGoodsConfirmedFlg;

	/**
	 * 対応不可能商品確認メッセージ
	 */
	public String ngServiceGoodsConfirmMessage;

	/**
	 * 指名無し予約で空きスタッフ無し 確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean noFreeStaffConfirmedFlg;

	/**
	 * 営業時間外確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	public Boolean offHourConfirmedFlg;

	/**
	 * 営業時間外メッセージ
	 */
	public String offHourConfirmMessage;

	/**
	 * 選択した予約の予約コード
	 */
	public Long reservationCd;

	/**
	 * 予約年月日
	 */
	public Timestamp reservationDate;

	/**
	 * 予約枠区分
	 * 0:WEB予約
	 * 1:WEB予約以外(POS、予約管理で登録した予約)
	 */
	public String reservationFrameKbn;

	/**
	 * 開始時間
	 * 担当選択でも使用するのでSubapplicationScope
	 */
	public Timestamp reservationStartTime;

	/**
	 * 開始時間差
	 * （もともとの開始時刻との差）
	 */
	public Long diffLongReservationTime;

	/**
	 * 終了時間
	 * 担当選択でも使用するのでSubapplicationScope
	 */
	public Timestamp reservationEndTime;

	/**
	 * 予約ヘルプ中状況確認メッセージ
	 */
	public String reserveHelpConfirmMessage;

	/**
	 * 予約ヘルプ時間外状況確認メッセージ
	 */
	public String reserveHelpOutTimeConfirmMessage;

	/**
	 * 選択したチケット詳細
	 */
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	/**
	 * 特定機材を使う商品が選択されていればtrue
	 */
	public boolean specificEquipmentUseFlg;

	/**
	 * 担当者リスト
	 */
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * 選択した予約の端末ID
	 */
	public String termId;





	/**
	 * @return alertMessage
	 */
	public String getAlertMessage() {
		return alertMessage;
	}

	/**
	 * @param alertMessage セットする alertMessage
	 */
	public void setAlertMessage(String alertMessage) {
		this.alertMessage = alertMessage;
	}

	/**
	 * @return confirmedHelpOutTimeMessageFlg
	 */
	public boolean isConfirmedHelpOutTimeMessageFlg() {
		return confirmedHelpOutTimeMessageFlg;
	}

	/**
	 * @param confirmedHelpOutTimeMessageFlg セットする confirmedHelpOutTimeMessageFlg
	 */
	public void setConfirmedHelpOutTimeMessageFlg(boolean confirmedHelpOutTimeMessageFlg) {
		this.confirmedHelpOutTimeMessageFlg = confirmedHelpOutTimeMessageFlg;
	}

	/**
	 * @return equipmentConfirmedFlg
	 */
	public Boolean getEquipmentConfirmedFlg() {
		return equipmentConfirmedFlg;
	}

	/**
	 * @param equipmentConfirmedFlg セットする equipmentConfirmedFlg
	 */
	public void setEquipmentConfirmedFlg(Boolean equipmentConfirmedFlg) {
		this.equipmentConfirmedFlg = equipmentConfirmedFlg;
	}

	/**
	 * @return equipmentConfirmMessage
	 */
	public String getEquipmentConfirmMessage() {
		return equipmentConfirmMessage;
	}

	/**
	 * @param equipmentConfirmMessage セットする equipmentConfirmMessage
	 */
	public void setEquipmentConfirmMessage(String equipmentConfirmMessage) {
		this.equipmentConfirmMessage = equipmentConfirmMessage;
	}

	/**
	 * @return displayConfirmFlg
	 */
	public Boolean getDisplayConfirmFlg() {
		return displayConfirmFlg;
	}

	/**
	 * @param displayConfirmFlg セットする displayConfirmFlg
	 */
	public void setDisplayConfirmFlg(Boolean displayConfirmFlg) {
		this.displayConfirmFlg = displayConfirmFlg;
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
	 * @return goodsIdItems
	 */
	public List<String> getGoodsIdItems() {
		return goodsIdItems;
	}

	/**
	 * @param goodsIdItems セットする goodsIdItems
	 */
	public void setGoodsIdItems(List<String> goodsIdItems) {
		this.goodsIdItems = goodsIdItems;
	}

	/**
	 * @return goodsTantouReservationDetailsDtoItems
	 */
	public List<ReservationDetailsDto> getGoodsTantouReservationDetailsDtoItems() {
		return goodsTantouReservationDetailsDtoItems;
	}

	/**
	 * @param goodsTantouReservationDetailsDtoItems セットする goodsTantouReservationDetailsDtoItems
	 */
	public void setGoodsTantouReservationDetailsDtoItems(
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems) {
		this.goodsTantouReservationDetailsDtoItems = goodsTantouReservationDetailsDtoItems;
	}

	/**
	 * @return groupIdItems
	 */
	public List<String> getGroupIdItems() {
		return groupIdItems;
	}

	/**
	 * @param groupIdItems セットする groupIdItems
	 */
	public void setGroupIdItems(List<String> groupIdItems) {
		this.groupIdItems = groupIdItems;
	}

	/**
	 * @return impossibleReserveConfirmedFlg
	 */
	public Boolean getImpossibleReserveConfirmedFlg() {
		return impossibleReserveConfirmedFlg;
	}

	/**
	 * @param impossibleReserveConfirmedFlg セットする impossibleReserveConfirmedFlg
	 */
	public void setImpossibleReserveConfirmedFlg(Boolean impossibleReserveConfirmedFlg) {
		this.impossibleReserveConfirmedFlg = impossibleReserveConfirmedFlg;
	}

	/**
	 * @return kaiinNo
	 */
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return medicalIntervalConfirmedFlg
	 */
	public Boolean getMedicalIntervalConfirmedFlg() {
		return medicalIntervalConfirmedFlg;
	}

	/**
	 * @param medicalIntervalConfirmedFlg セットする medicalIntervalConfirmedFlg
	 */
	public void setMedicalIntervalConfirmedFlg(Boolean medicalIntervalConfirmedFlg) {
		this.medicalIntervalConfirmedFlg = medicalIntervalConfirmedFlg;
	}

	/**
	 * @return medicalIntervalConfirmMessage
	 */
	public String getMedicalIntervalConfirmMessage() {
		return medicalIntervalConfirmMessage;
	}

	/**
	 * @param medicalIntervalConfirmMessage セットする medicalIntervalConfirmMessage
	 */
	public void setMedicalIntervalConfirmMessage(String medicalIntervalConfirmMessage) {
		this.medicalIntervalConfirmMessage = medicalIntervalConfirmMessage;
	}

	/**
	 * @return ngOverLimitAllConfirmedFlg
	 */
	public Boolean getNgOverLimitAllConfirmedFlg() {
		return ngOverLimitAllConfirmedFlg;
	}

	/**
	 * @param ngOverLimitAllConfirmedFlg セットする ngOverLimitAllConfirmedFlg
	 */
	public void setNgOverLimitAllConfirmedFlg(Boolean ngOverLimitAllConfirmedFlg) {
		this.ngOverLimitAllConfirmedFlg = ngOverLimitAllConfirmedFlg;
	}

	/**
	 * @return ngOverSeatConfirmMessage
	 */
	public String getNgOverSeatConfirmMessage() {
		return ngOverSeatConfirmMessage;
	}

	/**
	 * @param ngOverSeatConfirmMessage セットする ngOverSeatConfirmMessage
	 */
	public void setNgOverSeatConfirmMessage(String ngOverSeatConfirmMessage) {
		this.ngOverSeatConfirmMessage = ngOverSeatConfirmMessage;
	}

	/**
	 * @return ngOverSeatConfirmedFlg
	 */
	public Boolean getNgOverSeatConfirmedFlg() {
		return ngOverSeatConfirmedFlg;
	}

	/**
	 * @param ngOverSeatConfirmedFlg セットする ngOverSeatConfirmedFlg
	 */
	public void setNgOverSeatConfirmedFlg(Boolean ngOverSeatConfirmedFlg) {
		this.ngOverSeatConfirmedFlg = ngOverSeatConfirmedFlg;
	}

	/**
	 * @return ngServiceGoodsConfirmedFlg
	 */
	public Boolean getNgServiceGoodsConfirmedFlg() {
		return ngServiceGoodsConfirmedFlg;
	}

	/**
	 * @param ngServiceGoodsConfirmedFlg セットする ngServiceGoodsConfirmedFlg
	 */
	public void setNgServiceGoodsConfirmedFlg(Boolean ngServiceGoodsConfirmedFlg) {
		this.ngServiceGoodsConfirmedFlg = ngServiceGoodsConfirmedFlg;
	}

	/**
	 * @return ngServiceGoodsConfirmMessage
	 */
	public String getNgServiceGoodsConfirmMessage() {
		return ngServiceGoodsConfirmMessage;
	}

	/**
	 * @param ngServiceGoodsConfirmMessage セットする ngServiceGoodsConfirmMessage
	 */
	public void setNgServiceGoodsConfirmMessage(String ngServiceGoodsConfirmMessage) {
		this.ngServiceGoodsConfirmMessage = ngServiceGoodsConfirmMessage;
	}

	/**
	 * @return noFreeStaffConfirmedFlg
	 */
	public Boolean getNoFreeStaffConfirmedFlg() {
		return noFreeStaffConfirmedFlg;
	}

	/**
	 * @param noFreeStaffConfirmedFlg セットする noFreeStaffConfirmedFlg
	 */
	public void setNoFreeStaffConfirmedFlg(Boolean noFreeStaffConfirmedFlg) {
		this.noFreeStaffConfirmedFlg = noFreeStaffConfirmedFlg;
	}

	/**
	 * @return offHourConfirmedFlg
	 */
	public Boolean getOffHourConfirmedFlg() {
		return offHourConfirmedFlg;
	}

	/**
	 * @param offHourConfirmedFlg セットする offHourConfirmedFlg
	 */
	public void setOffHourConfirmedFlg(Boolean offHourConfirmedFlg) {
		this.offHourConfirmedFlg = offHourConfirmedFlg;
	}

	/**
	 * @return offHourConfirmMessage
	 */
	public String getOffHourConfirmMessage() {
		return offHourConfirmMessage;
	}

	/**
	 * @param offHourConfirmMessage セットする offHourConfirmMessage
	 */
	public void setOffHourConfirmMessage(String offHourConfirmMessage) {
		this.offHourConfirmMessage = offHourConfirmMessage;
	}

	/**
	 * @return reservationCd
	 */
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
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
	 * @return reservationFrameKbn
	 */
	public String getReservationFrameKbn() {
		return reservationFrameKbn;
	}

	/**
	 * @param reservationFrameKbn セットする reservationFrameKbn
	 */
	public void setReservationFrameKbn(String reservationFrameKbn) {
		this.reservationFrameKbn = reservationFrameKbn;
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
	 * @return diffLongReservationTime
	 */
	public Long getDiffLongReservationTime() {
		return diffLongReservationTime;
	}

	/**
	 * @param diffLongReservationTime セットする diffLongReservationTime
	 */
	public void setDiffLongReservationTime(Long diffLongReservationTime) {
		this.diffLongReservationTime = diffLongReservationTime;
	}

	/**
	 * @return reservationEndTime
	 */
	public Timestamp getReservationEndTime() {
		return reservationEndTime;
	}

	/**
	 * @param reservationEndTime セットする reservationEndTime
	 */
	public void setReservationEndTime(Timestamp reservationEndTime) {
		this.reservationEndTime = reservationEndTime;
	}

	/**
	 * @return reserveHelpConfirmMessage
	 */
	public String getReserveHelpConfirmMessage() {
		return reserveHelpConfirmMessage;
	}

	/**
	 * @param reserveHelpConfirmMessage セットする reserveHelpConfirmMessage
	 */
	public void setReserveHelpConfirmMessage(String reserveHelpConfirmMessage) {
		this.reserveHelpConfirmMessage = reserveHelpConfirmMessage;
	}

	/**
	 * @return reserveHelpOutTimeConfirmMessage
	 */
	public String getReserveHelpOutTimeConfirmMessage() {
		return reserveHelpOutTimeConfirmMessage;
	}

	/**
	 * @param reserveHelpOutTimeConfirmMessage セットする reserveHelpOutTimeConfirmMessage
	 */
	public void setReserveHelpOutTimeConfirmMessage(String reserveHelpOutTimeConfirmMessage) {
		this.reserveHelpOutTimeConfirmMessage = reserveHelpOutTimeConfirmMessage;
	}

	/**
	 * @return selectedSalesCourseTicketsDetailsDtoItems
	 */
	public List<SalesCourseTicketsDetailsDto> getSelectedSalesCourseTicketsDetailsDtoItems() {
		return selectedSalesCourseTicketsDetailsDtoItems;
	}

	/**
	 * @param selectedSalesCourseTicketsDetailsDtoItems セットする selectedSalesCourseTicketsDetailsDtoItems
	 */
	public void setSelectedSalesCourseTicketsDetailsDtoItems(
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems) {
		this.selectedSalesCourseTicketsDetailsDtoItems = selectedSalesCourseTicketsDetailsDtoItems;
	}

	/**
	 * @return specificEquipmentUseFlg
	 */
	public boolean isSpecificEquipmentUseFlg() {
		return specificEquipmentUseFlg;
	}

	/**
	 * @param specificEquipmentUseFlg セットする specificEquipmentUseFlg
	 */
	public void setSpecificEquipmentUseFlg(boolean specificEquipmentUseFlg) {
		this.specificEquipmentUseFlg = specificEquipmentUseFlg;
	}

	/**
	 * @return tantouIdItems
	 */
	public List<HansokuUserExpReservationDto> getTantouIdItems() {
		return tantouIdItems;
	}

	/**
	 * @param tantouIdItems セットする tantouIdItems
	 */
	public void setTantouIdItems(List<HansokuUserExpReservationDto> tantouIdItems) {
		this.tantouIdItems = tantouIdItems;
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

}
