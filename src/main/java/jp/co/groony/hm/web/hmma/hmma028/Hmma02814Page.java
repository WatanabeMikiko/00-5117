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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TentativeReservationDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-コースチケット選択
 *
 * @author ikemoto
 *
 */
public class Hmma02814Page extends Hmma028Page {


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 販売済みコースチケット
	 */
	@PageScope
	public List<SalesCourseTicketsDto> salesCourseTicketsDtoItems;
	@PageScope
	public int salesCourseTicketsDtoIndex;

	/**
	 * コースチケット名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 販売済みコースチケット明細
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;
	@PageScope
	public int salesCourseTicketsDetailsDtoIndex;

	/**
	 * 回数
	 */
	@PageScope
	public Integer salesRoundNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 利用金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer availablePrice;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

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
	 * メイン担当者ID
	 * 商品の選択時にhmma02811から呼ばれるjavascript「doAddGoodsSelectGoodsProcessSubmit()」でセットされる
	 */
	@PageScope
	public String tantouId;

	/**
	 * メイン担当者名
	 * 商品の選択時にhmma02811から呼ばれるjavascript「doAddGoodsSelectGoodsProcessSubmit()」でセットされる
	 */
	@PageScope
	public String tantouName;

	/**
	 * 選択したチケット
	 */
	@PageScope
	public SalesCourseTicketsDto selectedSalesCourseTicketsDto;

	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	/**
	 * 選択したチケット詳細（戻る用）
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItemsBackUp;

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
	 * コースチケットの選択で加算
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
	 * sales_course_tickets、sales_course_tickets_detailsのoffice_cdによりthis.officeCdが上書きされるので別変数で保持
	 */
	@PageScope
	public Integer rsvOfficeCd;

	/**
	 * reservationテーブルのterm_id
	 * sales_course_tickets、sales_course_tickets_detailsのterm_idによりthis.termIdが上書きされるので別変数で保持
	 */
	@PageScope
	public String rsvTermId;

	/**
	 * reservationテーブルのreservation_cd
	 * sales_course_tickets、sales_course_tickets_detailsのreservation_cdによりthis.reservationCdが上書きされるので別変数で保持
	 */
	@PageScope
	public Long rsvReservationCd;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02814Logic hmma02814Logic;

	/**
	 * 商品管理共通ロジック
	 */
	public GoodsLogic goodsLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {


		//sales_course_tickets、sales_course_tickets_detailsのoffice_cdによりthis.officeCdが上書きされるので別変数で保持
    	rsvOfficeCd = officeCd;
    	rsvTermId = termId;
    	rsvReservationCd = reservationCd;

		//戻る用のリスト
		if (selectedSalesCourseTicketsDetailsDtoItems != null && selectedSalesCourseTicketsDetailsDtoItems.size() > 0) {

			selectedSalesCourseTicketsDetailsDtoItemsBackUp = new ArrayList<SalesCourseTicketsDetailsDto>();
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
				selectedSalesCourseTicketsDetailsDtoItemsBackUp.add(salesCourseTicketsDetailsDto.clone());
			}

		} else if (null != selectedSalesCourseTicketsDetailsDtoItems && selectedSalesCourseTicketsDetailsDtoItems.isEmpty()) {
			// selectedSalesCourseTicketsDetailsDtoItemsが空リストだった場合は空のバックアップを保持する
			selectedSalesCourseTicketsDetailsDtoItemsBackUp = new ArrayList<SalesCourseTicketsDetailsDto>();
		}

		//チケットIDによる検索
		if (schTicketsNoRemarks != null && GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02815.html")) {

			//チケットIDが未入力
			if ("".equals(schTicketsNoRemarks)) {
				salesCourseTicketsDtoItems = null;
			} else {
				TenpoGroupDto dto = this.tenpoGroupDao.selectSyozokuTenpoGroup(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
				boolean isLimitedDisplayKokyaku1 = this.isLimitedDisplayKokyaku1() && (dto == null || !"0".equals(dto.getTenpoGroupKbn()));
            	salesCourseTicketsDtoItems = hmma02814Logic.getSalesCourseTicketsDtoListByTicketsNoRemarks(this.getHansokuUserDto().getCompanyCd(), schTicketsNoRemarks, this.getHansokuUserDto().getHaUserId(), isLimitedDisplayKokyaku1);
			}

		//顧客が所有するコースチケットの取得
		} else if (kaiinNo != null) {
			salesCourseTicketsDtoItems = hmma02814Logic.getSalesCourseTicketsDtoListByKaiinNo(this.getHansokuUserDto().getCompanyCd(), kaiinNo);

		}

		//チケット詳細
		if (salesCourseTicketsDtoItems != null && salesCourseTicketsDtoItems.size() > 0) {

			//先頭行を選択
			selectedSalesCourseTicketsDto = salesCourseTicketsDtoItems.get(0);

			salesCourseTicketsDetailsDtoItems = hmma02814Logic.getSalesCourseTicketsDetailsDtoList(
				selectedSalesCourseTicketsDto.getCompanyCd(),
				selectedSalesCourseTicketsDto.getOfficeCd(), selectedSalesCourseTicketsDto.getTermId(), salesCourseTicketsDtoItems.get(0).getSalesCourseTicketsNo());

			//チケット詳細に有効期限情報追加
			Timestamp limitDate = selectedSalesCourseTicketsDto.getLimitDate();
			if(limitDate != null) {
				for(SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
					sctdDto.setLimitDate(limitDate);
				}
			}

			//チケットの所有者名
			ticketOwnerName = selectedSalesCourseTicketsDto.getKyaName();

		} else {

			//チケットの所有者名
			ticketOwnerName = kyaName;

			salesCourseTicketsDetailsDtoItems = null;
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


		//戻る用のリスト
		if (selectedSalesCourseTicketsDetailsDtoItemsBackUp != null && selectedSalesCourseTicketsDetailsDtoItemsBackUp.size() > 0) {

			if (selectedSalesCourseTicketsDetailsDtoItems != null) {
				selectedSalesCourseTicketsDetailsDtoItems.clear();
				selectedSalesCourseTicketsDetailsDtoItems = null;
			}
			selectedSalesCourseTicketsDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItemsBackUp) {
				selectedSalesCourseTicketsDetailsDtoItems.add(salesCourseTicketsDetailsDto.clone());
			}

		} else if (null != selectedSalesCourseTicketsDetailsDtoItemsBackUp && selectedSalesCourseTicketsDetailsDtoItemsBackUp.isEmpty()) {

			// selectedSalesCourseTicketsDetailsDtoItemsが空リストだった場合は空リストを復元する
			if (null != selectedSalesCourseTicketsDetailsDtoItems) {
				selectedSalesCourseTicketsDetailsDtoItems.clear();
		} else {
				selectedSalesCourseTicketsDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();
			}

		} else {

			if (selectedSalesCourseTicketsDetailsDtoItems != null) {
				selectedSalesCourseTicketsDetailsDtoItems.clear();
				selectedSalesCourseTicketsDetailsDtoItems = null;
			}
		}

		if(this.tentativeFlg) {
    		// 仮予約
    		return Hmma02817Page.class;
    	} else {
    		return Hmma02804Page.class;
    	}
	}

	/**
	 * チケット検索
	 *
	 * @return
	 */
	public Class<?> doHmma02815() {
		return Hmma02815Page.class;
	}

	/**
	 * チケット選択
	 *
	 * @return
	 */
	public Class<?> doSelectTicket() {

		selectedSalesCourseTicketsDto = salesCourseTicketsDtoItems.get(salesCourseTicketsDtoIndex);

		salesCourseTicketsDetailsDtoItems = hmma02814Logic.getSalesCourseTicketsDetailsDtoList(
			selectedSalesCourseTicketsDto.getCompanyCd(),
			selectedSalesCourseTicketsDto.getOfficeCd(), selectedSalesCourseTicketsDto.getTermId(), selectedSalesCourseTicketsDto.getSalesCourseTicketsNo());

		//チケット詳細に有効期限情報追加
		Timestamp limitDate = selectedSalesCourseTicketsDto.getLimitDate();
		if(limitDate != null) {
			for(SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
				sctdDto.setLimitDate(limitDate);
			}
		}
		//チケットの所有者名（チケットIDでの検索で所有者が変わることがあるので）
		ticketOwnerName = selectedSalesCourseTicketsDto.getKyaName();

		return null;
	}

	/**
	 * チケット明細選択
	 *
	 * @return
	 */
	public Class<?> doSelectTicketDetail() {

		//使用可、かつ予約済み以外の場合のみ
		if (!isUsedTicket() && !isReserved()) {

			Integer idx = indexSelectedTicketDetail(salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex));

			//予約終了時間を保持
			if (this.tmpReservationEndTime == null) {
				this.tmpReservationEndTime = this.reservationEndTime;
			}

			//未選択
			if (idx == null) {

				if (selectedSalesCourseTicketsDetailsDtoItems == null) {
					selectedSalesCourseTicketsDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();
				}
				SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex);
				List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoList = null;

				//特定機材の使用終了時間
        		//サービスの施術時間合計を求める
        		int min = GrDate.TimestampToMinute(salesCourseTicketsDetailsDto.getWorkingMins());
        		//予約開始時間＋施術時間合計＝デフォルトの予約終了時間を求める
        		Timestamp endTime = GrDate.addMinuteTimestamp(this.reservationStartTime, min);

				ReservationDto reservationDto = null;
				TentativeReservationDto tentativeReservationDto = null;
				List<HansokuUserExpReservationDto> huerList = null;
				boolean mflg = false;
				if (this.tentativeFlg) {
					tentativeReservationDto = this.hmma02814Logic.selectTentativeReservation(this.reservationCd);

					if (tentativeReservationDto != null) {
						huerList = this.hmma02814Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(),
								this.officeCd, null, null, tentativeReservationDto.getReservationDate());
						if (tentativeReservationDto.getTantouId() != null) {
							for (HansokuUserExpReservationDto huerDto : huerList) {
								if (tentativeReservationDto.getTantouId().equals(huerDto.getHaUserId())) {
									mflg = true;
									break;
								}
							}
							// 対応可能人数「0」・過去の担当者の場合
							if (!mflg) {
								tentativeReservationDto.setTantouId(null);
							}
							mflg = false;
							if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
								for (HansokuUserExpReservationDto huerDto : huerList) {
									if (salesCourseTicketsDetailsDto.getSalesGoodsTantouId()
											.equals(huerDto.getHaUserId())) {
										mflg = true;
										break;
									}
								}
								// 対応可能人数「0」・過去の担当者の場合
								if (!mflg) {
									salesCourseTicketsDetailsDto.setSalesGoodsTantouId(null);
									salesCourseTicketsDetailsDto.setSalesGoodsTantouName(null);
								}
							}
						}
					}
				} else {
					reservationDto = this.hmma02814Logic.selectReservation(this.getHansokuUserDto().getCompanyCd(),
							this.officeCd, this.termId, this.reservationCd);

					// 予約から商品を取得
					if (reservationDto != null) {
						huerList = this.hmma02814Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(),
								this.officeCd, null, null, reservationDto.getReservationDate());
						if (reservationDto.getTantouId() != null) {
							for (HansokuUserExpReservationDto huerDto : huerList) {
								if (reservationDto.getTantouId().equals(huerDto.getHaUserId())) {
									mflg = true;
									break;
								}
							}
							// 対応可能人数「0」・過去の担当者の場合
							if (!mflg) {
								reservationDto.setTantouId(null);
								reservationDto.setTantouName(null);
							}
						}
						mflg = false;
						if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
							for (HansokuUserExpReservationDto huerDto : huerList) {
								if (salesCourseTicketsDetailsDto.getSalesGoodsTantouId()
										.equals(huerDto.getHaUserId())) {
									mflg = true;
									break;
								}
							}
							// 対応可能人数「0」・過去の担当者の場合
							if (!mflg) {
								salesCourseTicketsDetailsDto.setSalesGoodsTantouId(null);
								salesCourseTicketsDetailsDto.setSalesGoodsTantouName(null);
							}
						}
					}
				}

				// 商品担当者がない場合はメイン担当者を設定
				if (this.tentativeFlg) {
					if (null != tentativeReservationDto && !GrStr.isBlank(tentativeReservationDto.getTantouId())) {
						if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
							salesCourseTicketsDetailsDto.setSalesGoodsTantouId(tentativeReservationDto.getTantouId());
							salesCourseTicketsDetailsDto.setSalesGoodsTantouName(
									hmma02814Logic.getReservatedStuffName(this.getHansokuUserDto().getCompanyCd(),
											salesCourseTicketsDetailsDto.getSalesGoodsTantouId(), this.openDate));
						}
					}
				} else {
					if (reservationDto != null && !GrStr.isBlank(reservationDto.getTantouId())) {
						if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
							salesCourseTicketsDetailsDto.setSalesGoodsTantouId(reservationDto.getTantouId());
							salesCourseTicketsDetailsDto.setSalesGoodsTantouName(reservationDto.getTantouName());
						}
					}
				}
				// 商品担当者の初期値をメイン担当者
				if (!GrStr.isBlank(rsvTantouId) && GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
					salesCourseTicketsDetailsDto.setSalesGoodsTantouId(rsvTantouId);
					salesCourseTicketsDetailsDto.setSalesGoodsTantouName(rsvTantouName);
				}

				// 予約特定機材リスト
				salesCourseTicketsDetailsDto.setReservationSpecificEquipmentDtoItems(
						hmma02814Logic.getGoodsSpecific(salesCourseTicketsDetailsDto.getCompanyCd(),
								salesCourseTicketsDetailsDto.getOfficeCd(), salesCourseTicketsDetailsDto.getGoodsId(),
								salesCourseTicketsDetailsDto.getSalesRoundNo(), this.reservationStartTime, endTime));

				// 商品工程担当者の取得
				reservationCourseTicketProcessChargeDtoList = this.hmma02814Logic
						.getReservationCourseTicketProcessChargeList(salesCourseTicketsDetailsDto.getCompanyCd(),
								//this.rsvOfficeCd,
								salesCourseTicketsDetailsDto.getOfficeCd(),
								salesCourseTicketsDetailsDto.getGoodsId(),
								salesCourseTicketsDetailsDto.getSalesRoundNo());

				// 商品工程測定施術時間の取得
				if (reservationCourseTicketProcessChargeDtoList != null
						&& reservationCourseTicketProcessChargeDtoList.size() > 0) {
					for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeDtoList) {
						reservationCourseTicketProcessChargeDto
								.setTreatmentTimeCourseTicketProcessDto(this.hmma02814Logic
										.getTreatmentTimeCourseTicketProcess(reservationCourseTicketProcessChargeDto));
						if (reservationCourseTicketProcessChargeDto.getTreatmentTimeCourseTicketProcessDto() == null) {
							reservationCourseTicketProcessChargeDto
									.setTreatmentTimeCourseTicketProcessDto(new TreatmentTimeCourseTicketProcessDto());
						}
					}
				}

				if (0 < reservationCourseTicketProcessChargeDtoList.size()) {
					// 税区分が税抜のとき売上時商品価格に消費税を加算
					if (HmConst.TAX_KBN_ZEINUKI.equals(goodsLogic.getTaxKbn(salesCourseTicketsDetailsDto.getCompanyCd(),
							salesCourseTicketsDetailsDto.getGoodsId(), salesCourseTicketsDetailsDto.getOfficeCd()))) {

						Integer sumCharge = 0;
						Integer price = null;
						// 金額分配率区分:円で外税の場合、金額分配率(金額)に消費税追加
						for (ReservationCourseTicketProcessChargeDto rctpcDto : reservationCourseTicketProcessChargeDtoList) {
							if (null == rctpcDto.getRpcSaleProceeds()
									|| !HmConst.MONEY_DIVISION_PRICE.equals(rctpcDto.getRpcMasterMoneyDivisionKbn()))
								continue;
							price = goodsLogic.getTaxIn(rctpcDto.getCompanyCd(), rctpcDto.getGoodsId(),
									rctpcDto.getOfficeCd(), rctpcDto.getRpcMasterMoneyDivision());
							rctpcDto.setRpcSaleProceeds(price);
							sumCharge += price;
						}

						// 按分する
						if (0 != sumCharge) {
							Integer diff = salesCourseTicketsDetailsDto.getAvailablePrice() - sumCharge;
							int pos = 0;
							while (diff != 0) {
								int plus = 1;
								if (diff < 0)
									plus = -1;
								ReservationCourseTicketProcessChargeDto rgpcDto = reservationCourseTicketProcessChargeDtoList
										.get(pos);
								rgpcDto.setRpcSaleProceeds(rgpcDto.getRpcSaleProceeds() + plus);
								diff -= plus;
								pos++;
								if (reservationCourseTicketProcessChargeDtoList.size() <= pos)
									pos = 0;
							}
						}
					}
				}

				// 予約終了時間を作業時間から算出してるので、作業時間が無い場合は再設定
				if (salesCourseTicketsDetailsDto.getWorkingHours() == null) {
					GoodsDetailsDto goodsDetailsDto = this.hmma02814Logic.getGoodsDetailsDto(
							salesCourseTicketsDetailsDto.getCompanyCd(), salesCourseTicketsDetailsDto.getOfficeCd(),
							salesCourseTicketsDetailsDto.getGoodsId());
					if (goodsDetailsDto != null) {
						// 作業時間
						if (goodsDetailsDto.getWorkingHours() != null) {
							salesCourseTicketsDetailsDto.setWorkingHours(goodsDetailsDto.getWorkingHours());
						} else {
							salesCourseTicketsDetailsDto.setWorkingHours(goodsDetailsDto.getGroupWorkingHours());
						}
					}
					goodsDetailsDto = null;
				}

				// 工程
				huerList = null;
				mflg = false;
				ProcessRoundDto processRoundDto = new ProcessRoundDto();
				huerList = this.hmma02814Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(),
						this.officeCd, null, null, reservationDate);
				salesCourseTicketsDetailsDto.setProcessRoundDtoItems(new ArrayList<ProcessRoundDto>());
				if (reservationCourseTicketProcessChargeDtoList != null
						&& !reservationCourseTicketProcessChargeDtoList.isEmpty()) {
					Integer preProcessId = null;
					for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeDtoList) {
						// 工程を作成

						if (!reservationCourseTicketProcessChargeDto.getProcessId().equals(preProcessId)) {
							if (reservationCourseTicketProcessChargeDto.getProcessHaUserId() != null) {
								mflg = false;
								for (HansokuUserExpReservationDto huerDto : huerList) {
									if (reservationCourseTicketProcessChargeDto.getProcessHaUserId()
											.equals(huerDto.getHaUserId())) {
										mflg = true;
										break;
									}
								}
								// 対応可能人数「0」・過去の担当者の場合
								if (!mflg) {
									reservationCourseTicketProcessChargeDto.setProcessHaUserId(null);
									reservationCourseTicketProcessChargeDto.setProcessHaUserName(null);
								}
							}

							processRoundDto = new ProcessRoundDto();
							processRoundDto.setCompanyCd(reservationCourseTicketProcessChargeDto.getCompanyCd());
							processRoundDto.setOfficeCd(reservationCourseTicketProcessChargeDto.getOfficeCd());
							processRoundDto.setPrcGoodsId(reservationCourseTicketProcessChargeDto.getGoodsId());
							processRoundDto.setPrcRoundNo(reservationCourseTicketProcessChargeDto.getSalesRoundNo());
							processRoundDto.setProcessId(reservationCourseTicketProcessChargeDto.getProcessId());
							processRoundDto
									.setDispOrder(reservationCourseTicketProcessChargeDto.getRpcMasterDispOrder());
							processRoundDto.setMoneyDivision(
									reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivision());
							processRoundDto
									.setWorkPoint(reservationCourseTicketProcessChargeDto.getRpcMasterWorkPoint());
							processRoundDto.setMoneyDivisionKbn(
									reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivisionKbn());
							processRoundDto.setProcessName(reservationCourseTicketProcessChargeDto.getProcessName());
							processRoundDto.setReservationCourseTicketProcessChargeDtoItems(
									new ArrayList<ReservationCourseTicketProcessChargeDto>());
							salesCourseTicketsDetailsDto.getProcessRoundDtoItems().add(processRoundDto);
						}
						// 商品工程担当者を追加
						processRoundDto.getReservationCourseTicketProcessChargeDtoItems()
								.add(reservationCourseTicketProcessChargeDto);
						preProcessId = reservationCourseTicketProcessChargeDto.getProcessId();
					}
				}

				// 測定施術時間取得
				salesCourseTicketsDetailsDto.setTreatmentTimeSalesCourseTicketDto(
						hmma02814Logic.getTreatmentTimeSalesCourseTicket(salesCourseTicketsDetailsDto));
				if (salesCourseTicketsDetailsDto.getTreatmentTimeSalesCourseTicketDto() == null) {
					salesCourseTicketsDetailsDto
							.setTreatmentTimeSalesCourseTicketDto(new TreatmentTimeSalesCourseTicketDto());
				}

				//予約終了時間
				//選択サービスが無ければ
				if (!this.existsService()) {

            		//施術時間を予約開始時間に加算
            		this.calculateReservationEndTime(this.reservationStartTime, min);
				} else {

            		//施術時間を予約終了時間に加算
            		this.calculateReservationEndTime(this.tmpReservationEndTime, min);
				}

				selectedSalesCourseTicketsDetailsDtoItems.add(salesCourseTicketsDetailsDto);

			} else {

				SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex);

        		//施術時間を予約終了時間から減算
        		int min = GrDate.TimestampToMinute(salesCourseTicketsDetailsDto.getWorkingMins());
        		this.calculateReservationEndTime(this.tmpReservationEndTime, min*-1);

                selectedSalesCourseTicketsDetailsDtoItems.remove(idx.intValue());	//removeにidxを渡すと動かない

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

		//施術時間を予約開始時間に加算
		this.tmpReservationEndTime = GrDate.addMinuteTimestamp(srcTime, min);

		//開始と終了が同じなら開始から30分後を終了とする
		if (this.tmpReservationEndTime.compareTo(this.reservationStartTime) == 0) {

			this.tmpReservationEndTime = GrDate.addMinuteTimestamp(this.reservationStartTime, 30);
		}
	}

	/**
	 * 選択サービス有りならtrue
	 * @return
	 */
	private boolean existsService() {

		//予約コースチケット有り
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null && this.selectedSalesCourseTicketsDetailsDtoItems.size() > 0) {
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
	 * 選択済みリストに含まれている場合、インデックスを返す
	 * 含まれていない場合はnull
	 * @param salesCourseTicketsDetailsDto
	 * @return
	 */
	private Integer indexSelectedTicketDetail(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto) {

		if (selectedSalesCourseTicketsDetailsDtoItems == null || selectedSalesCourseTicketsDetailsDtoItems.size() == 0) {
			return null;
		}

		//選択済みリストに含まれていない
		for (int i = 0; i < selectedSalesCourseTicketsDetailsDtoItems.size(); i++) {
			SalesCourseTicketsDetailsDto selectedDto = selectedSalesCourseTicketsDetailsDtoItems.get(i);

			if (salesCourseTicketsDetailsDto.getCompanyCd().equals(selectedDto.getCompanyCd()) &&
					salesCourseTicketsDetailsDto.getOfficeCd().equals(selectedDto.getOfficeCd()) &&
					salesCourseTicketsDetailsDto.getTermId().equals(selectedDto.getTermId()) &&
					salesCourseTicketsDetailsDto.getSalesCourseTicketsNo().equals(selectedDto.getSalesCourseTicketsNo()) &&
					salesCourseTicketsDetailsDto.getSalesRoundNo().equals(selectedDto.getSalesRoundNo())) {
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
	 * @return　cssのクラス名
	 */
	public String getticketRowStyleClass() {

		String ret = "";

		if (selectedSalesCourseTicketsDto != null) {

    		//選択チケット
    		Integer companyCd = salesCourseTicketsDtoItems.get(salesCourseTicketsDtoIndex).getCompanyCd();
    		Integer sctOfficeCd = salesCourseTicketsDtoItems.get(salesCourseTicketsDtoIndex).getOfficeCd();
    		String sctTermId = salesCourseTicketsDtoItems.get(salesCourseTicketsDtoIndex).getTermId();
    		Integer salesCourseTicketsNo = salesCourseTicketsDtoItems.get(salesCourseTicketsDtoIndex).getSalesCourseTicketsNo();
    		if (selectedSalesCourseTicketsDto.getCompanyCd().equals(companyCd) && selectedSalesCourseTicketsDto.getOfficeCd().equals(sctOfficeCd) &&
    				selectedSalesCourseTicketsDto.getTermId().equals(sctTermId) && selectedSalesCourseTicketsDto.getSalesCourseTicketsNo().equals(salesCourseTicketsNo)) {
    			ret = "itemGoodsSelected";
    		}
		}

		if ((salesCourseTicketsDtoIndex + 1) % 2 == 0) {

			return ret;
		} else {

			return ret + " even-row";
		}
	}

	/**
	 * コースの選択オンクリック
	 */
	public String getticketRowOnclick() {

		return 	"linkSubmit('hmma02814Form:salesCourseTicketsDtoItems:" + salesCourseTicketsDtoIndex + ":doSelectTicket');";
	}

	/**
	 * コース詳細の選択オンクリック
	 */
	public String getticketDetailRowOnclick() {

		return 	"linkSubmit('hmma02814Form:salesCourseTicketsDetailsDtoItems:" + salesCourseTicketsDetailsDtoIndex + ":doSelectTicketDetail');";
	}

	/**
	 * チケットの使用、未使用
	 */
	public boolean isUsedTicket() {

		if ("0".equals(salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex).getUsedKbn())) {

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

		Integer ticketReserveOfficeCd = salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex).getReserveOfficeCd();
		String ticketReserveTermId = salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex).getReserveTermId();
		Long ticketReservationCd = salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex).getReservationCd();

		if (ticketReserveOfficeCd != null && ticketReserveTermId != null && ticketReservationCd != null) {

			//新規予約ならば予約済み
    		if(Hmma02804Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)){
    			return true;
			}

			//編集中の予約ならば許可
			if (ticketReserveOfficeCd.equals(this.rsvOfficeCd) && ticketReserveTermId.equals(this.rsvTermId) && ticketReservationCd.equals(this.rsvReservationCd)) {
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

			//未選択
			if (indexSelectedTicketDetail(salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex)) == null) {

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

		return GrDate.TimestampToMinute(salesCourseTicketsDetailsDtoItems.get(salesCourseTicketsDetailsDtoIndex).getWorkingMins());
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
