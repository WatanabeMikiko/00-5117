/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 オプションサービスの選択 ページクラス
 *
 * @author nishiki
 *
 */
public class Hmmk01022Page extends Hmmk010Page {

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
//	@PageScope
//	public int rsvGoodsGroupDtoIndex;			// Teedaが設定

	@PageScope
	public Integer optGoodsGroupDtoIndex;		// Teedaが設定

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
	 * 予約商品インデックス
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

	/**
	 * 料金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0円")
	public int goodsPrice;						// Teedaが設定

	/**
	 * 税込・税抜表示
	 */
	@PageScope
	public String goodsPriceTax;				// Teedaが設定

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

	@PageScope
	public boolean customizeOMG;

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
	public transient Hmmk01022Logic hmmk01022Logic;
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
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01022Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
				this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
				this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		// 通常商品のトータル時間を格納
		//this.rsvGoodsGroupDtoItems = null;
//		Calendar cal = hmml01001Logic.getServiceTotalTime(this.copyGoodsGroupDtoItems);
//		this.rsvTime = 60 * cal.get(Calendar.HOUR) + cal.get(Calendar.MINUTE);
//
//		// 通常商品の料金を格納
//		// this.rsvGoodsGroupDtoItems = null;
//		this.rsvPrice = hmml01001Logic.getServiceTotalPrice(this.copyGoodsGroupDtoItems);

		return null;
	}


	/**
	 * 「ご予約 担当者の選択」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01015() {

		List<RsvGoodsGroupDto>  tmpList = new ArrayList<RsvGoodsGroupDto>();
		if(null != this.copyGoodsGroupDtoItems)
		{
			tmpList.addAll(this.hmmk01022Logic.getRsvGoodsGroupDtoCopy(this.copyGoodsGroupDtoItems));
		}
		if(null != this.optGoodsGroupDtoItems)
		{
			tmpList.addAll(this.hmmk01022Logic.getRsvGoodsGroupDtoCopy(this.optGoodsGroupDtoItems));
		}
		this.rsvGoodsGroupDtoItems = tmpList;

		// 選択されたサービス(商品)
		this.serviceItems = this.hmmk01014Logic.getServiceItemList(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);

		// 選択されたサービスに要する時間
		this.serviceTotalTime = this.hmmk01014Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);

		// 選択されたサービスの合計金額
		this.serviceTotalPrice = this.hmmk01014Logic.getServiceTotalPrice(this.rsvGoodsGroupDtoItems);

		return Hmmk01015Page.class; // 担当者選択へ
	}

	public Class<?> doHmmk01026() {


		return Hmmk01026Page.class;
	}


	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * true 最終予約可能時間の設定無し
	 * @return
	 */
	public boolean isNullGddLastReservationTime() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if (rsvGdsDto.getGddLastReservationTime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * 商品グループ背景色
	 * @return
	 */
	public String getgoodsGroupBackgroundColorStyle() {

		RsvGoodsGroupDto rsvGoodsGroupDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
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

		RsvGoodsGroupDto rsvGoodsGroupDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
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
