package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;

/**
 * PC用会員ページ － 同行者設定
 * @author shirokawa
 */
public class Hmml01015Page extends Hmml010Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * サービス
	 */
	@PageScope
	public List<ReservationDetailsDto> serviceItems;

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
	 * 画面ロジック（Hmml01001）
	 */
	public transient Hmml01001Logic hmml01001Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<? extends HmmlPage> initialize() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			return Hmml01000Page.class;
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		if (this.ticketsSelectedFlg == false && this.monthlyMembershipFeePaymentSelectedFlg == false) {
			this.serviceItems = hmml01001Logic.getServiceItemListIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		} else if (this.monthlyMembershipFeePaymentSelectedFlg == false) {
			this.serviceItems = hmml01001Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		} else if(this.ticketsSelectedFlg == false) {
			this.serviceItems = hmml01001Logic.getServiceItemListIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		}else if(this.ticketsSelectedFlg == true && this.monthlyMembershipFeePaymentSelectedFlg == true) {
			this.serviceItems = hmml01001Logic.getServiceItemList(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvCourseTicketItems);
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);
		}

		String lmGoodsDispTaxKbn = hmml01001Logic.getLmGoodsPriceTaxKbn(this.sOfficeCd);
		// 選択されたサービスの合計料金
		this.serviceTotalPrice = hmml01001Logic.getServiceTotalPriceIncledeMitei(this.sCompanyCd, this.sOfficeCd, this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		// 選択されたサービスの合計料金（総額表示）
		this.serviceTotalPriceIncludeTax = hmml01001Logic.getServiceTotalPriceMiteiIncludeTax(this.sCompanyCd, this.sOfficeCd, this.rsvMiteiItems, this.rsvGoodsGroupDtoItems, lmGoodsDispTaxKbn);

		List<String> goodsIdList = new ArrayList<String>();
		if(this.serviceItems != null) {
			for (ReservationDetailsDto rdDto : this.serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}

		//サービスリストのコースチケット利用には商品IDが入っていない(回目が入っている)ので選択したチケット詳細から商品IDを追加
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto sctdDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				goodsIdList.add(sctdDto.getGoodsId());
			}
		}

		//Add the product ID from the selected ticket details because the product ID is not included in the monthly membership ticket use in the service list (the number of times is included)
		if(this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for(SalesMonthlyMembershipFeeTicketsDto smmfp : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				goodsIdList.add(smmfp.getGoodsId());
			}
		}

		// PC LiveMembers画面デザインを変更する会社コード取得
		Integer customizeCompanyCd = null;
		try {
			customizeCompanyCd = this.hmProp.rPropInt(HmmlPage.HMML_CUSTOMIZE_COMPANY_PROPKEY);
		} catch(Exception e) {
			customizeCompanyCd = null;
		}
		if(null != customizeCompanyCd && customizeCompanyCd.equals(this.sCompanyCd)) {
			this.customizeCompany = true;	// デザイン変更対応
		} else {
			this.customizeCompany = false;	// デザイン変更なし
		}

		return null;
	}

	public Class<? extends HmmlPage> prerender() throws IOException {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			return Hmml01000Page.class;
		}

		// HMML共通データ設定
		if(null == this.hmmlDataDto)
			this.hmmlDataDto = new HmmlDataDto();

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reserve");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示
		List<String> goodsNameList = new ArrayList<String>();
		List<String> goodsIdList = new ArrayList<String>();
		if(this.serviceItems != null) {
			for(ReservationDetailsDto detail : this.serviceItems) {
				goodsNameList.add(detail.getGoodsName());
				goodsIdList.add(detail.getGoodsId());
			}
		}

		this.hmmlDataDto.setGoodsGroupList(null);				// 商品グループリスト
		this.hmmlDataDto.setGoodsNameList(goodsNameList);		// 商品名リスト
		this.hmmlDataDto.setGoodsIdList(goodsIdList);			// 商品ID
		this.hmmlDataDto.setRsvTantouId(null);					// 担当スタッフID
		this.hmmlDataDto.setRsvStaffName(null);					// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffNameFurigana(null);					// 担当スタッフ名 ふりがな
		this.hmmlDataDto.setRsvStaffImagePath(null);			// 担当スタッフ画像

		if(this.serviceTotalTime != null) {
			// 予約 施術合計時間 設定
			this.hmmlDataDto.setRsvWorkTimeHour(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "H"));
			this.hmmlDataDto.setRsvWorkTimeMinute(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "m"));
		}

		// 予約 合計料金 設定
		this.hmmlDataDto.setServiceTotalPrice(this.serviceTotalPrice);
		// 予約 合計料金（総額表示） 設定
		this.hmmlDataDto.setServiceTotalPriceIncludeTax(this.serviceTotalPriceIncludeTax);

		// 予約日付 時間設定
		this.hmmlDataDto.setRsvYy(null);
		this.hmmlDataDto.setRsvMm(null);
		this.hmmlDataDto.setRsvDd(null);
		this.hmmlDataDto.setRsvWeekDay(null);
		this.hmmlDataDto.setRsvStart(null);
		this.hmmlDataDto.setRsvEnd(null);

		return null;
	}

	/**
	 * 予約サービス選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doBack() {
		return Hmml01000Page.class;
	}

	/**
	 * 同行者登録を行わない
	 * @return Class
	 */
	public Class<? extends HmmlPage> doNoAccompany() {

		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus){
			return null;
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		this.accompanyFlag = false;

		//予約担当選択画面へ
		return Hmml01001Page.class;
	}

	/**
	 * 同行者登録を行う
	 * @return Class
	 */
	public Class<? extends HmmlPage> doAccompany() {

		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus){
			return null;
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		this.accompanyFlag = true;

		//同行者登録画面へ
		return Hmml01016Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
