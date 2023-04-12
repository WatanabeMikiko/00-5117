/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 コースチケットの選択 ページクラス
 *
 * @author seo
 *
 */
public class Hmmk01027Page extends Hmmk010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 予約商品グループインデックス
	 */
	@PageScope
	public int rsvCourseTicketIndex;			// Teedaが設定

	/**
	 * Reserved product group index
	 */
	@PageScope
	public int rsvMonthlyMembershipFeePaymentIndex;		// Teedaが設定

	/**
	 * 予約商品グループDTO
	 */
	@PageScope
	public RsvGoodsGroupDto rsvGoodsGroupDto;	// Teedaが設定

	/**
	 * 予約商品グループ名
	 */
	@PageScope
	public String goodsGroupName;				// Teedaが設定

	/**
	 * 予約商品リスト
	 */
	@PageScope
	public List<RsvGoodsDto> rsvGoodsDtoItems;	// Teedaが設定


	/**
	 * 予約商品Dインデックス
	 */
	@PageScope
	public int rsvGoodsDtoIndex;				// Teedaが設定

	/**
	 * 予約商品DTO
	 */
	@PageScope
	public RsvGoodsDto rsvGoodsDto;				// Teedaが設定

	/**
	 * 商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 * バックエンドから作成時 オフィスコード=0 端末ID=0
	 */
	@PageScope
	public String goodsId;						// Teedaが設定

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;					// Teedaが設定

	/**
	 * 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp workingHours;				// Teedaが設定

	/**
	 * 商品チェック
	 */
	@PageScope
	public Boolean goodsCheck;					// Teedaが設定

	/**
	 * 有効開始日
	 */
	public Date effectiveStartDate;

	/**
	 * 有効期限
	 */
	public Date expirationDate;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01027Logic hmmk01027Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01027Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ
		if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.kokyakuLoginDto.getCompanyCd(), null, "hmml01001.skip"), HmConst.PARAM_ON)) {
			this.hmml01001SkipFlg = true;
		} else {
			this.hmml01001SkipFlg = false;
		}

		// CMCカスタマイズ
		this.customizeCMCFlg = this.hmCommonLogic.isCustomizeCMC(this.kokyakuLoginDto.getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		if (this.kaiinNo != null) {
			// 未使用コースチケット件数取得
			boolean rc = this.hmmk01027Logic.isDispCourseTickets(this.kokyakuLoginDto.getCompanyCd(), this.kaiinNo);
			if (rc) {
				//顧客が所有するコースチケットの取得
				salesCourseTicketsDtoItems = hmmk01027Logic.getSalesCourseTicketsDtoListByKaiinNo(this.kokyakuLoginDto.getCompanyCd(), this.kaiinNo);
				//チケット詳細の取得
				if (salesCourseTicketsDtoItems != null && salesCourseTicketsDtoItems.size() > 0 ) {
					salesCourseTicketsDetailsDtoItemsList = new ArrayList<List<SalesCourseTicketsDetailsDto>>();

					for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
						salesCourseTicketsDetailsDtoItems = hmmk01027Logic.getSalesCourseTicketsDetailsDtoList(
								sctDto.getCompanyCd(),sctDto.getOfficeCd(), sctDto.getTermId(), sctDto.getSalesCourseTicketsNo());

						salesCourseTicketsDetailsDtoItemsList.add(salesCourseTicketsDetailsDtoItems);
					}
				}
			}

			this.rsvCourseTicketItems = this.hmmk01027Logic.getCourseTicketList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd,
					salesCourseTicketsDtoItems, salesCourseTicketsDetailsDtoItemsList);

			// 予約可能期間を取得する
			int psmAvailableReserveTerm = hmmk01027Logic.getPsmAvailableReserveTerm(this.kokyakuLoginDto.getCompanyCd(), officeCd );

			// Get number of unused monthly membership ticket tickets
			boolean rmmfgt = this.hmmk01027Logic.isDispMonthlyMembershipTickets(this.kokyakuLoginDto.getCompanyCd(), this.kaiinNo, psmAvailableReserveTerm);

			if (rmmfgt) {
				//Get monthly membership Tickets Owned by Customer
				salesMonthlyMembershipFeePaymentDtoItems = hmmk01027Logic.getSalesMonthlyMembershipFeePaymentsDtoListByKaiinNo(this.kokyakuLoginDto.getCompanyCd(),  this.kaiinNo, psmAvailableReserveTerm);
				//Get ticket details
				if (salesMonthlyMembershipFeePaymentDtoItems != null && salesMonthlyMembershipFeePaymentDtoItems.size() > 0 ) {
					salesMonthlyMembershipFeeTicketsDtoItemsList = new ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>>();

					for (SalesMonthlyMembershipFeePaymentDto sctDto : salesMonthlyMembershipFeePaymentDtoItems) {
						salesMonthlyMembershipFeeTicketsDtoItems = hmmk01027Logic
								.getSalesMonthlyMembershipFeeTicketsDtoList(sctDto.getCompanyCd(),
										sctDto.getOfficeCd(), sctDto.getTermId(), sctDto.getSmmfgNo(), sctDto.getSmmfpNo(),sctDto.getRegistKbn());

						salesMonthlyMembershipFeeTicketsDtoItemsList
								.add(salesMonthlyMembershipFeeTicketsDtoItems);
					}
				}
			}
		}

		// fetch product list for each sales monthly membership payment
		this.rsvMonthlyMembershipFeePaymentItems = this.hmmk01027Logic.getMonthlyMembershipFeeList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd,
				salesMonthlyMembershipFeePaymentDtoItems, salesMonthlyMembershipFeeTicketsDtoItemsList);

		//選択済みコースチケットがあれば、取得したコースチケットリストの同コースチケットを選択済みにする。
		if(this.selectedSalesCourseTicketsDetailsDtoItems != null && this.rsvCourseTicketItems != null ){
			//選択されたコースチケットリストを基に合致するコースチケットを探査
			for(SalesCourseTicketsDetailsDto selectedSctdDto :this.selectedSalesCourseTicketsDetailsDtoItems){
				breakPoint : for(RsvGoodsGroupDto rGdsGrpDto : this.rsvCourseTicketItems){
					List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
					for(RsvGoodsDto rGdsDto : rGdsItems){
						// コースチケットリストで選択済みの商品
						if(selectedSctdDto.getSalesRoundNo().equals(rGdsDto.getSalesRoundId()) //rGdsDto.getGoodsId()にsalesRoundNoが格納されている
								&& selectedSctdDto.getSalesCourseTicketsNo().equals(rGdsDto.getSalesCourseTicketsNo())
								) {
							rGdsDto.setGoodsCheck(true);
							break breakPoint;
						}
					}
				}
			}
		}

		//If there is a selected monthly membership fee ticket, the same monthly membership fee ticket in the obtained monthly membership fee ticket list is selected.
		if(this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null && this.rsvMonthlyMembershipFeePaymentItems != null ){
			//Search for matching monthly membership fee tickets based on selected monthly membership fee ticket list
			for(SalesMonthlyMembershipFeeTicketsDto selectedMmftDto :this.selectedSalesMonthlyMembershipFeeTicketsDtoItems){
				breakPoint : for(RsvGoodsGroupDto rGdsGrpDto : this.rsvMonthlyMembershipFeePaymentItems){
					List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
					for(RsvGoodsDto rGdsDto : rGdsItems){
						// Product selected in monthly membership fee ticket ticket list
						if(selectedMmftDto.getRoundNo().equals(rGdsDto.getSalesRoundId())
								&& selectedMmftDto.getSmmftNo().equals(rGdsDto.getSalesCourseTicketsNo())
								) {
							rGdsDto.setGoodsCheck(true);
							break breakPoint;
						}
					}
				}
			}
		}

		return null;
	}

	/**
	 * 画面遷移
	 * @return
	 */
	public Class<?> doHmmkNext() {

		this.ticketsSelectedFlg = false;
		this.monthlyMembershipFeePaymentSelectedFlg = false;

		if (this.hmmk01027Logic.validate(this, this.kokyakuLoginDto)) {

			// 選択されたコースチケットをセッションに格納
			if (this.rsvCourseTicketItems != null) {
				this.selectedSalesCourseTicketsDetailsDtoItems =
					this.hmmk01027Logic.getSalesCourseTicketsDetailsDtoList(
							this.rsvCourseTicketItems, this.salesCourseTicketsDtoItems, this.salesCourseTicketsDetailsDtoItemsList);

				if(0 != selectedSalesCourseTicketsDetailsDtoItems.size()) this.ticketsSelectedFlg = true;
			}

			// Store selected monthly membership payment in session
			if(this.rsvMonthlyMembershipFeePaymentItems !=null)  {
				this.selectedSalesMonthlyMembershipFeeTicketsDtoItems = this.hmmk01027Logic.getSalesMonthlyMembershipFeeTicketList(
						this.rsvMonthlyMembershipFeePaymentItems, this.salesMonthlyMembershipFeePaymentDtoItems, this.salesMonthlyMembershipFeeTicketsDtoItemsList);
				if(0 != selectedSalesMonthlyMembershipFeeTicketsDtoItems.size()) {
					this.monthlyMembershipFeePaymentSelectedFlg = true;
				}
			}
		}

		if(this.customizeOMGFlg){
			return Hmmk01025Page.class;
		} else {
			return Hmmk01014Page.class;
		}

	}

	public boolean isOfficeOne() {

		if (this.kokyakuLoginDto != null && this.hmmk01027Logic.getOfficeCnt(this.kokyakuLoginDto.getCompanyCd()) == 1) {
			return true;
		}
		return false;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 作業時間を分単位で取得（コースチケット明細）
	 * @return 分
	 */
	public String getWorkingMinutesCourseTickets() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvCourseTicketItems.get(this.rsvCourseTicketIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * Get working hours in minutes (monthly membership ticket details)
	 * @return 分
	 */
	public String getWorkingMinutesMinutesMonthlyMembership() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvMonthlyMembershipFeePaymentItems.get(this.rsvMonthlyMembershipFeePaymentIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * Get working hours in minutes (monthly membership ticket details)
	 * @return 分
	 */
	public boolean isRsvMonthlyMembershipFeePayment() {
		if (this.rsvMonthlyMembershipFeePaymentItems != null
				&& this.rsvMonthlyMembershipFeePaymentItems.size() > 0) {
			return true;
		}
		return false;
	}

	/**
	 * Get working hours in minutes (monthly membership ticket details)
	 * @return 分
	 */
	public boolean isRsvCourseTicket() {
		if (this.rsvCourseTicketItems != null && this.rsvCourseTicketItems.size() > 0) {
			return true;
		}
		return false;
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
