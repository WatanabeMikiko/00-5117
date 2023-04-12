/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 サービスの選択 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01014Page extends Hmmk010Page {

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
	public int rsvGoodsGroupDtoIndex;			// Teedaが設定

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
	 * 商品説明文
	 */
	@PageScope
	public String gdsSdGoodsText;				// Teedaが設定

	/**
	 * 商品チェック
	 */
	@PageScope
	public Boolean goodsCheck;					// Teedaが設定

	// 2018/10/16 追加
	/*
	 * 同一グループの商品を予約画面で不可設定
	 */
	@PageScope
	public Boolean goodsGroupDoubleNoFlg;		// Teedaが設定

	/**
	 * 商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int goodsPrice;

	/**
	 * 金額を会計時に入力
	 */
	@PageScope
	public boolean gddPriceInputFlg;

	/**
	 * 最終予約可能時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp gddLastReservationTime;

	/**
	 * 総額表示（税込み価格）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int goodsPriceIncludeTaxDisp;



	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	// 2018/10/8 追加
	/*
	 * 同一グループの商品を予約画面で不可設定
	 * 'on' = 不可、設定なし = 可能
	 */
	public String reservationGoodsGroupNotDouble;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01014Logic hmmk01014Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01014Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
				this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
				this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		// コースチケット OR Monthly Membership
		if ((null != this.selectedSalesCourseTicketsDetailsDtoItems
				&& 0 != this.selectedSalesCourseTicketsDetailsDtoItems.size())
				|| (null != this.selectedSalesMonthlyMembershipFeeTicketsDtoItems
						&& 0 != this.selectedSalesMonthlyMembershipFeeTicketsDtoItems.size())) {
			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01014Logic.getServiceItemListTickets(this.rsvCourseTicketItems,
					this.rsvMonthlyMembershipFeePaymentItems);
			this.serviceTotalTime = this.hmmk01014Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, null);
		}

		// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ
		if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.kokyakuLoginDto.getCompanyCd(), null, "hmml01001.skip"), HmConst.PARAM_ON)) {
			this.hmml01001SkipFlg = true;
		} else {
			this.hmml01001SkipFlg = false;
		}

		// CMCカスタマイズ
		this.customizeCMCFlg = this.hmCommonLogic.isCustomizeCMC(this.kokyakuLoginDto.getCompanyCd());

		// 2018/10/8 追加 (start)
		// on または OfficeCDをコンマ区切り = 同一グループの商品選択不可
		if(hmmk01014Logic.getReservationGoodsDoubleFlg(this.kokyakuLoginDto.getCompanyCd(), this.officeCd)){
			this.reservationGoodsGroupNotDouble = "on";
		} else {
			this.reservationGoodsGroupNotDouble = "off";
		}
		// 2018/10/8 追加 (end)

		this.lmGoodsDispTaxKbn = this.hmmk01014Logic.getLmGoodsPriceTaxKbn(this.officeCd);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		//選択商品IDリスト
		List<ReservationDetailsDto> selectedGoodsIdList = new ArrayList<ReservationDetailsDto>();
		if(this.rsvGoodsGroupDtoItems != null){
			selectedGoodsIdList = this.hmmk01014Logic.getServiceItemList(null, null, this.rsvGoodsGroupDtoItems); // 選択商品IDリスト取得
		}

		this.rsvGoodsGroupDtoItems = this.hmmk01014Logic.getGoodsGroupIdList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);

		//選択済み商品があれば、取得した商品グループ単位の商品リストの同商品を選択済みにする。
		if(selectedGoodsIdList != null && this.rsvGoodsGroupDtoItems != null){
			//選択された商品IDリストを基に合致する商品を探査
			for(ReservationDetailsDto selectedRdDto :selectedGoodsIdList){
				breakPoint : for(RsvGoodsGroupDto rGdsGrpDto : this.rsvGoodsGroupDtoItems){
					List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
					for(RsvGoodsDto rGdsDto : rGdsItems){
						// 商品リストで選択済みの商品
						if(rGdsDto.getGoodsId().equals(selectedRdDto.getGoodsId())) {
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
	 * 「ご予約 担当者の選択」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01015() {

		/* Add start n.shinki 予約の排他制御の修正 */
		// セッションから会員番号を取得
		if (this.kokyakuLoginDto == null) {
			this.kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY);
		}

		// 予約可能数のチェック
		if (!hmmk01014Logic.isReservationOK(this.kokyakuLoginDto.getCompanyCd(),this.reservationDto.getOfficeCd(),this.kokyakuLoginDto.getKyaKaiinNo())) {

			Integer count = hmmk01014Logic.getReservationPossibleCount();

			//予約不可能の場合、メッセージ表示
			List<Object> obj = new ArrayList<Object>();
			obj.add(count.toString());
			FacesMessageUtil.addWarnMessage("Wapp5006", obj.toArray());
			return null;
		}
		/* Add end n.shinki 予約の排他制御の修正 */

		// 商品を選択またはチケットを選択
		// 2018/10/8 変更（下記１行）
		// if (this.ticketsSelectedFlg || this.hmmk01014Logic.validate(this, this.kokyakuLoginDto)) {
		if (this.ticketsSelectedFlg || this.monthlyMembershipFeePaymentSelectedFlg || hmmk01014Logic.validate(this, this.kokyakuLoginDto, this.reservationGoodsGroupNotDouble)) {

			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01014Logic.getServiceItemList(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);

			// 選択されたサービスに要する時間
			this.serviceTotalTime = this.hmmk01014Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);

			// 選択されたサービスの合計金額
			this.serviceTotalPrice = this.hmmk01014Logic.getServiceTotalTaxPrice(this.kokyakuLoginDto.getCompanyCd(), this.reservationDto.getOfficeCd(), this.rsvGoodsGroupDtoItems);

			// 選択されたサービスの合計料金（総額表示）
			this.serviceTotalPriceIncludeTax = this.hmmk01014Logic.getServiceTotalPriceIncludeTax(this.kokyakuLoginDto.getCompanyCd(), this.reservationDto.getOfficeCd(), this.rsvGoodsGroupDtoItems, this.lmGoodsDispTaxKbn);
						
			// 担当者未定モード
			if (this.hmml01001SkipFlg) {

				// 担当者と次画面の設定
				this.tantouId = null;
				this.tantouName = "指名なし";
				return Hmmk01020Page.class;
			}
		} else {

//			// 選択されたサービス(商品)
//			this.serviceItems = this.hmmk01014Logic.getServiceItemListUndecided();
//
//			// 選択されたサービスに要する時間
//			this.serviceTotalTime = this.hmmk01014Logic.getServiceTotalTimeUndecided();

			throw new SRuntimeException("Eapp4109");
		}

		return Hmmk01015Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * true 最終予約可能時間の設定無し
	 * @return
	 */
	public boolean isNullGddLastReservationTime() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if (rsvGdsDto.getGddLastReservationTime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinuteTickets() {

		int h = 0;
		int m = 0;

		if (this.serviceTotalTime != null) {

			Timestamp ts = GrDate.calendarToTimestamp(this.serviceTotalTime);

			h = Integer.parseInt(GrDate.timestampToStr(ts, "H"));
			m = Integer.parseInt(GrDate.timestampToStr(ts, "m"));

		}

		return h*60 + m;
	}
	
	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}


	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 商品グループ背景色
	 * @return
	 */
	public String getgoodsGroupBackgroundColorStyle() {

		RsvGoodsGroupDto rsvGoodsGroupDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmBackgroundColor())) {
			return "background-color:" + rsvGoodsGroupDto.getLmBackgroundColor() + ";";
		} else {
			return "";
		}
	}

	/**
	 * 商品グループ文字色
	 * @return
	 */
	private String getgoodsGroupFontColor() {

		RsvGoodsGroupDto rsvGoodsGroupDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmFontColor())) {
			return "color:" + rsvGoodsGroupDto.getLmFontColor() + ";";
		} else {
			return "";
		}
	}
	public String getgoodsGroupNameStyle() {
		return getgoodsGroupFontColor();
	}

}
