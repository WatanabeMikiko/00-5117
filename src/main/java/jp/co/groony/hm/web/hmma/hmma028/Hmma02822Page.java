/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-月会費選択
 *
 * @author Sumukha
 *
 */
public class Hmma02822Page extends Hmma028Page {


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 販売済み月会費
	 */
	@PageScope
	public List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems;
	
	/**
	 * 売上月会費支払いDtoIndex
	 */
	@PageScope
	public int salesMonthlyMembershipFeePaymentDtoIndex;

	/**
	 * 月会費名
	 */
	@PageScope
	public String goodsName;
	
	/**
	 * 販売済み月会費明細
	 */
	@PageScope
	public List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems;
	
	@PageScope
	public int salesMonthlyMembershipFeeTicketsDtoIndex;

	/**
	 * 回数
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String smmfgName;

	/**
	 * 利用金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer saleProceeds;
	
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 性別（表示用）
	 */
	@SubapplicationScope
	public String kyaSexDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 担当スタッフ 性別
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;

	//チケットの所有者名
	@PageScope
	public String ticketOwnerName;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 選択したチケット
	 */
	@PageScope
	public SalesMonthlyMembershipFeePaymentDto selectedSalesMonthlyMembershipFeePaymentDto;

	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems;

	/**
	 * 選択したチケット詳細（戻る用）
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	@SubapplicationScope
	public Integer goodsIdItemsCnt;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public List<String> groupIdItems;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 終了時間
	 * 月会費の選択で加算
	 * 選択解除で減算
	 * 保存ボタン押下でreservationEndTimeに設定する
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp tmpReservationEndTime;

	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * チケットID
	 */
	@SubapplicationScope
	public String schTicketsNoRemarks;

	/**
	 * reservationテーブルのoffice_cd
	 * sales_monthly_membership_fee_payment、sales_monthly_membership_fee_ticketsのoffice_cdによりthis.officeCdが上書きされるので別変数で保持
	 */
	@PageScope
	public Integer rsvOfficeCd;

	/**
	 * reservationテーブルのterm_id
	 * sales_monthly_membership_fee_payment、sales_monthly_membership_fee_tickets のterm_idによりthis.termIdが上書きされるので別変数で保持
	 */
	@PageScope
	public String rsvTermId;

	/**
	 * reservationテーブルのreservation_cd
	 * sales_monthly_membership_fee_payment、sales_monthly_membership_fee_ticketsのreservation_cdによりthis.reservationCdが上書きされるので別変数で保持
	 */
	@PageScope
	public Long rsvReservationCd;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02822Logic hmma02822Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {

    	rsvOfficeCd = officeCd;
    	rsvTermId = termId;
    	rsvReservationCd = reservationCd;

		//戻る用のリスト
		if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null && selectedSalesMonthlyMembershipFeeTicketsDtoItems.size() > 0) {

			selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp.add(salesMonthlyMembershipFeeTicketsDto.clone());
			}

		} else if (null != selectedSalesMonthlyMembershipFeeTicketsDtoItems && selectedSalesMonthlyMembershipFeeTicketsDtoItems.isEmpty()) {
			// selectedSalesCourseTicketsDetailsDtoItemsが空リストだった場合は空のバックアップを保持する
			selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
		}

		if (kokyakuCd != null) {
			salesMonthlyMembershipFeePaymentDtoItems = hmma02822Logic
					.getSalesMonthlyMembershipFeePaymentDtoListByKokyakuCd(this.getHansokuUserDto().getCompanyCd(),
							kokyakuCd, reservationDate);
		}

		// チケット詳細
		if (salesMonthlyMembershipFeePaymentDtoItems != null && salesMonthlyMembershipFeePaymentDtoItems.size() > 0) {

			// 先頭行を選択
			selectedSalesMonthlyMembershipFeePaymentDto = salesMonthlyMembershipFeePaymentDtoItems.get(0);

			salesMonthlyMembershipFeeTicketsDtoItems = hmma02822Logic.getSalesMonthlyMembershipFeeTicketsDtoList(
					selectedSalesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					selectedSalesMonthlyMembershipFeePaymentDto.getOfficeCd(),
					selectedSalesMonthlyMembershipFeePaymentDto.getTermId(),
					salesMonthlyMembershipFeePaymentDtoItems.get(0).getSmmfgNo(),
					salesMonthlyMembershipFeePaymentDtoItems.get(0).getSmmfpNo(),
					salesMonthlyMembershipFeePaymentDtoItems.get(0).getRegistKbn(),
					reservationDate);
					

			// チケットの所有者名
			ticketOwnerName = selectedSalesMonthlyMembershipFeePaymentDto.getKyaName();

		} else {

			// チケットの所有者名
			ticketOwnerName = kyaName;

			salesMonthlyMembershipFeeTicketsDtoItems = null;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 */
	public Class<?> doUpdate02804() {

		//予約終了時間を設定
		if (this.tmpReservationEndTime != null) {
			this.reservationEndTime = this.tmpReservationEndTime;
		}

		if(this.tentativeFlg) {
    		// 仮予約
    		return Hmma02817Page.class;
    	} else {
    		return Hmma02804Page.class;
    	}
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {

		// 戻る用のリスト
		if (selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp != null
				&& selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp.size() > 0) {

			if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
				selectedSalesMonthlyMembershipFeeTicketsDtoItems.clear();
				selectedSalesMonthlyMembershipFeeTicketsDtoItems = null;
			}
			selectedSalesMonthlyMembershipFeeTicketsDtoItems = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp) {
				selectedSalesMonthlyMembershipFeeTicketsDtoItems.add(salesMonthlyMembershipFeeTicketsDto.clone());
			}

		} else if (null != selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp
				&& selectedSalesMonthlyMembershipFeeTicketsDtoItemsBackUp.isEmpty()) {

			// selectedSalesMonthlyMembershipFeeTicketsDtoItemsが空リストだった場合は空リストを復元する
			if (null != selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				selectedSalesMonthlyMembershipFeeTicketsDtoItems.clear();
			} else {
				selectedSalesMonthlyMembershipFeeTicketsDtoItems = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
			}

		} else {

			if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
				selectedSalesMonthlyMembershipFeeTicketsDtoItems.clear();
				selectedSalesMonthlyMembershipFeeTicketsDtoItems = null;
			}
		}

		if (this.tentativeFlg) {
			// 仮予約
			return Hmma02817Page.class;
		} else {
			return Hmma02804Page.class;
		}
	}

	/**
	 * チケット選択
	 *
	 * @return
	 */
	public Class<?> doSelectTicket() {

		selectedSalesMonthlyMembershipFeePaymentDto = salesMonthlyMembershipFeePaymentDtoItems
				.get(salesMonthlyMembershipFeePaymentDtoIndex);

		salesMonthlyMembershipFeeTicketsDtoItems = hmma02822Logic.getSalesMonthlyMembershipFeeTicketsDtoList(
				selectedSalesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				selectedSalesMonthlyMembershipFeePaymentDto.getOfficeCd(),
				selectedSalesMonthlyMembershipFeePaymentDto.getTermId(),
				selectedSalesMonthlyMembershipFeePaymentDto.getSmmfgNo(),
				selectedSalesMonthlyMembershipFeePaymentDto.getSmmfpNo(),
				selectedSalesMonthlyMembershipFeePaymentDto.getRegistKbn(),
				reservationDate);

		// チケットの所有者名（チケットIDでの検索で所有者が変わることがあるので）
		ticketOwnerName = selectedSalesMonthlyMembershipFeePaymentDto.getKyaName();

		return null;
	}

	/**
	 * チケット明細選択
	 *
	 * @return
	 */
	public Class<?> doSelectTicketDetail() {

		// 使用可、かつ予約済み以外の場合のみ
		if (!isUsedTicket() && !isReserved()) {

			Integer idx = indexSelectedTicketDetail(
					salesMonthlyMembershipFeeTicketsDtoItems.get(salesMonthlyMembershipFeeTicketsDtoIndex));

			// 予約終了時間を保持
			if (this.tmpReservationEndTime == null) {
				this.tmpReservationEndTime = this.reservationEndTime;
			}

			// 未選択
			if (idx == null) {

				if (selectedSalesMonthlyMembershipFeeTicketsDtoItems == null) {
					selectedSalesMonthlyMembershipFeeTicketsDtoItems = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
				}
				SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto = salesMonthlyMembershipFeeTicketsDtoItems
						.get(salesMonthlyMembershipFeeTicketsDtoIndex);

				// 特定機材の使用終了時間
				// サービスの施術時間合計を求める
				int min = salesMonthlyMembershipFeeTicketsDto.getWorkingMins();
				// 予約開始時間＋施術時間合計＝デフォルトの予約終了時間を求める
				Timestamp endTime = GrDate.addMinuteTimestamp(this.reservationStartTime, min);

				// 予約特定機材リスト
				salesMonthlyMembershipFeeTicketsDto.setReservationSpecificEquipmentDtoItems(
						hmma02822Logic.getGoodsSpecific(salesMonthlyMembershipFeeTicketsDto.getCompanyCd(),
								salesMonthlyMembershipFeeTicketsDto.getOfficeCd(), salesMonthlyMembershipFeeTicketsDto.getGoodsId(),
								salesMonthlyMembershipFeeTicketsDto.getRoundNo(), this.reservationStartTime, endTime));

				// 予約終了時間
				// 選択サービスが無ければ
				if (!this.existsService()) {

					// 施術時間を予約開始時間に加算
					this.calculateReservationEndTime(this.reservationStartTime, min);
				} else {

					// 施術時間を予約終了時間に加算
					this.calculateReservationEndTime(this.tmpReservationEndTime, min);
				}

				selectedSalesMonthlyMembershipFeeTicketsDtoItems.add(salesMonthlyMembershipFeeTicketsDto);

			} else {

				SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto = salesMonthlyMembershipFeeTicketsDtoItems
						.get(salesMonthlyMembershipFeeTicketsDtoIndex);

				// 施術時間を予約終了時間から減算
				int min = salesMonthlyMembershipFeeTicketsDto.getWorkingMins();
				this.calculateReservationEndTime(this.tmpReservationEndTime, min * -1);

				selectedSalesMonthlyMembershipFeeTicketsDtoItems.remove(idx.intValue()); // removeにidxを渡すと動かない

			}
		}

		return null;
	}

	/**
	 * 予約終了時間の算出
	 *
	 * @param srcTime
	 * @param min
	 */
	private void calculateReservationEndTime(Timestamp srcTime, int min) {

		// 施術時間を予約開始時間に加算
		this.tmpReservationEndTime = GrDate.addMinuteTimestamp(srcTime, min);

		// 開始と終了が同じなら開始から30分後を終了とする
		if (this.tmpReservationEndTime.compareTo(this.reservationStartTime) == 0) {

			this.tmpReservationEndTime = GrDate.addMinuteTimestamp(this.reservationStartTime, 30);
		}
	}

	/**
	 * 選択サービス有りならtrue
	 * 
	 * @return
	 */
	private boolean existsService() {

		// 予約月会費有り
		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null
				&& this.selectedSalesMonthlyMembershipFeeTicketsDtoItems.size() > 0) {
			return true;
		}

		if (this.goodsTantouReservationDetailsDtoItems != null) {
			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
				if (!ReservationLogic.GOODS_CANCEL_STR.equals(reservationDetailsDto.getGoodsId())) {
					return true;
				}
			}
		}

		return false;
	}

	/**
	 * 選択済みリストに含まれている場合、インデックスを返す 含まれていない場合はnull
	 * 
	 * @param salesMonthlyMembershipFeeTicketsDto
	 * @return
	 */
	private Integer indexSelectedTicketDetail(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto) {

		if (selectedSalesMonthlyMembershipFeeTicketsDtoItems == null
				|| selectedSalesMonthlyMembershipFeeTicketsDtoItems.size() == 0) {
			return null;
		}

		// 選択済みリストに含まれていない
		for (int i = 0; i < selectedSalesMonthlyMembershipFeeTicketsDtoItems.size(); i++) {
			SalesMonthlyMembershipFeeTicketsDto selectedDto = selectedSalesMonthlyMembershipFeeTicketsDtoItems.get(i);

			if (salesMonthlyMembershipFeeTicketsDto.getCompanyCd().equals(selectedDto.getCompanyCd())
					&& salesMonthlyMembershipFeeTicketsDto.getOfficeCd().equals(selectedDto.getOfficeCd())
					&& salesMonthlyMembershipFeeTicketsDto.getTermId().equals(selectedDto.getTermId())
					&& salesMonthlyMembershipFeeTicketsDto.getSmmfgNo().equals(selectedDto.getSmmfgNo())
					&& salesMonthlyMembershipFeeTicketsDto.getRoundNo().equals(selectedDto.getRoundNo())) {
				return i;
			}

		}

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getticketRowStyleClass() {

		String ret = "";

		if (selectedSalesMonthlyMembershipFeePaymentDto != null) {

			// 選択チケット
			Integer companyCd = salesMonthlyMembershipFeePaymentDtoItems.get(salesMonthlyMembershipFeePaymentDtoIndex)
					.getCompanyCd();
			Integer sctOfficeCd = salesMonthlyMembershipFeePaymentDtoItems.get(salesMonthlyMembershipFeePaymentDtoIndex)
					.getOfficeCd();
			String sctTermId = salesMonthlyMembershipFeePaymentDtoItems.get(salesMonthlyMembershipFeePaymentDtoIndex)
					.getTermId();
			Integer smmfgNo = salesMonthlyMembershipFeePaymentDtoItems.get(salesMonthlyMembershipFeePaymentDtoIndex)
					.getSmmfgNo();
			Integer smmfpNo = salesMonthlyMembershipFeePaymentDtoItems.get(salesMonthlyMembershipFeePaymentDtoIndex)
					.getSmmfpNo();
			String registKbn = salesMonthlyMembershipFeePaymentDtoItems.get(salesMonthlyMembershipFeePaymentDtoIndex)
					.getRegistKbn();
			if (selectedSalesMonthlyMembershipFeePaymentDto.getCompanyCd().equals(companyCd)
					&& selectedSalesMonthlyMembershipFeePaymentDto.getOfficeCd().equals(sctOfficeCd)
					&& selectedSalesMonthlyMembershipFeePaymentDto.getTermId().equals(sctTermId)
					&& selectedSalesMonthlyMembershipFeePaymentDto.getSmmfgNo().equals(smmfgNo)
					&& selectedSalesMonthlyMembershipFeePaymentDto.getSmmfpNo().equals(smmfpNo)
					&& selectedSalesMonthlyMembershipFeePaymentDto.getRegistKbn().equals(registKbn)) {
				ret = "itemGoodsSelected";
			}
		}

		if ((salesMonthlyMembershipFeePaymentDtoIndex + 1) % 2 == 0) {

			return ret;
		} else {

			return ret + " even-row";
		}
	}

	/**
	 * コースの選択オンクリック
	 */
	public String getticketRowOnclick() {

		return "linkSubmit('hmma02822Form:salesMonthlyMembershipFeePaymentDtoItems:"
				+ salesMonthlyMembershipFeePaymentDtoIndex + ":doSelectTicket');";
	}

	/**
	 * コース詳細の選択オンクリック
	 */
	public String getticketDetailRowOnclick() {

		return "linkSubmit('hmma02822Form:salesMonthlyMembershipFeeTicketsDtoItems:"
				+ salesMonthlyMembershipFeeTicketsDtoIndex + ":doSelectTicketDetail');";
	}

	/**
	 * チケットの使用、未使用
	 */
	public boolean isUsedTicket() {

		Integer usedKbn = salesMonthlyMembershipFeeTicketsDtoItems.get(salesMonthlyMembershipFeeTicketsDtoIndex)
				.getUsedKbn();
		String usdKbn = String.valueOf(usedKbn);
		if ("0".equals(usdKbn)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 予約済み
	 *
	 * @return
	 */
	public boolean isReserved() {

		Integer ticketReserveOfficeCd = salesMonthlyMembershipFeeTicketsDtoItems
				.get(salesMonthlyMembershipFeeTicketsDtoIndex).getReserveOfficeCd();
		String ticketReserveTermId = salesMonthlyMembershipFeeTicketsDtoItems
				.get(salesMonthlyMembershipFeeTicketsDtoIndex).getReserveTermId();
		Long ticketReservationCd = salesMonthlyMembershipFeeTicketsDtoItems
				.get(salesMonthlyMembershipFeeTicketsDtoIndex).getReservationCd();

		if (ticketReserveOfficeCd != null && ticketReserveTermId != null && ticketReservationCd != null) {

			// 新規予約ならば予約済み
			if (Hmma02804Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)) {
				return true;
			}

			// 編集中の予約ならば許可

			if (ticketReserveOfficeCd.equals(this.rsvOfficeCd) && ticketReserveTermId.equals(this.rsvTermId)
					&& ticketReservationCd.equals(this.rsvReservationCd)) {
				return false;
			} else {
				return true;
			}

		} else {
			return false;
		}
	}

	/**
	 * チケット詳細の行クラス
	 *
	 * @return
	 */
	public String getticketDetailRowStyleClass() {

		if (isUsedTicket()) {

			return "courseTicketUsed";

		} else if (isReserved()) {

			return "courseTicketReserve";

		} else {

			// 未選択
			if (indexSelectedTicketDetail(
					salesMonthlyMembershipFeeTicketsDtoItems.get(salesMonthlyMembershipFeeTicketsDtoIndex)) == null) {

				return "courseTicketOK";
			} else {

				return "courseTicketUse";
			}
		}
	}

	/**
	 * 今回使用する
	 *
	 * @return
	 */
	public boolean isUse() {

		return false;
	}

	/**
	 * 施術時間
	 *
	 * @return
	 */
	public int getWorkingMinsDsp() {

		return salesMonthlyMembershipFeeTicketsDtoItems.get(salesMonthlyMembershipFeeTicketsDtoIndex).getWorkingMins();
	}

	/**
	 * チケット所有者の有無
	 * @return
	 */
	public boolean isExistsTicketOwnerName() {

		if (GrStr.isBlank(ticketOwnerName)) {
			return false;
		} else {
			return true;
		}
	}
}
