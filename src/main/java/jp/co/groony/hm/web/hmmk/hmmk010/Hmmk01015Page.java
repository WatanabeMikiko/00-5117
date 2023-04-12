/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.util.GrDate;

/**
 * ご予約 担当者の選択 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01015Page extends Hmmk010Page {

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
	 * 担当スタッフリスト
	 */
	@PageScope
	public List<StaffDto> staffDtoItems;

	/**
	 * 担当スタッフDTO
	 */
	@PageScope
	public StaffDto staffDto;

	/**
	 * 担当スタッフインデックス
	 */
	@PageScope
	public Integer staffDtoIndex;

	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 公開プロフィール
	 */
	@PageScope
	public String haUserProfile;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;					// Teedaが設定

	/**
	 * 予約 施術時間合計 時間
	 */
	@PageScope
	public String rsvWorkTimeHour;

	/**
	 * 予約 施術時間合計 分
	 */
	@PageScope
	public String rsvWorkTimeMinute;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 指名無し枠数
	 */
	private int scNotNominateCapacity = 0;
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01015Logic hmmk01015Logic;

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
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01015Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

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
		
		//サービス一覧の月額利用券にプロダクトIDが含まれていないため、選択したチケット詳細からプロダクトIDを追加（回数を含む）
		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for (SalesMonthlyMembershipFeeTicketsDto smmftDto : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				goodsIdList.add(smmftDto.getGoodsId());
			}
		}
		
		// 担当者リスト
		this.staffDtoItems = this.hmmk01015Logic.getHansokuUserDataList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, goodsIdList);

    	if (goodsIdList.size() > 0) {
    		this.priceInputFlg = this.hmmk01015Logic.isCountPriceInputFlg(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, goodsIdList);
    	} else {
    		this.priceInputFlg = false;
    	}
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		this.scNotNominateCapacity = this.hmmk01015Logic.getScNotNominateCapacity(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);

		return null;
	}

	/**
	 * 「ご予約 年月の選択」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01020() {

		StaffDto staffDto = this.staffDtoItems.get(this.staffDtoIndex);

		this.tantouId = staffDto.getHaUserId();
		this.tantouName = staffDto.getHaUserName();

		// 担当者ID/担当者名を設定
		this.reservationDto.setTantouId(this.tantouId);
		this.reservationDto.setTantouName(this.tantouName);

		// 商品を選択またはチケットを選択
		if (this.ticketsSelectedFlg || this.monthlyMembershipFeePaymentSelectedFlg || this.hmmk01015Logic.validate(this)) {
			// 選択されたサービスに要する時間
			this.serviceTotalTime = this.hmmk01015Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);
		}else{
			// 選択されたサービスに要する時間
			this.serviceTotalTime = this.hmmk01015Logic.getServiceTotalTimeUndecided();
		}

		if (this.tantouId != null) {
			if (this.ticketsSelectedFlg || this.monthlyMembershipFeePaymentSelectedFlg) {
				this.serviceTotalTime.add(Calendar.MINUTE, this.hmmk01015Logic.getAdjustmentTimeTotal(this.sessionCompanyCd, this.tantouId, this.serviceItems));
			}
		}

		if(this.customizeOMGFlg){
			return Hmmk01021Page.class; // 予約日時選択へ
		}

		return Hmmk01020Page.class;
	}

	/**
	 * 「ご予約 年月の選択」画面遷移 ※指名なしの場合
	 * @return
	 */
	public Class<?> doNoneStaff() {

		this.JudgmentCustomizeCompany();

		this.tantouId = null;
		if (!this.customizeCompany) {
			this.tantouName = Hmmk010Logic.NONE_STAFF_NAME;
		} else {
			this.tantouName = Hmmk010Logic.NONE_STAFF_NAME_CUSTOMIZE;
		}
		// 担当者ID/担当者名を設定
		this.reservationDto.setTantouId(this.tantouId);
		this.reservationDto.setTantouName(this.tantouName);


		if(this.customizeOMGFlg){
			return Hmmk01021Page.class; // 予約日時選択へ
		}

		return Hmmk01020Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * ユーザのプロフィールがnull以外は「true」、nullは「false」を戻します。
	 * @return
	 */
	public String getDoHmmk01020Value(){

		return this.haUserName;
	}

	/**
	 * 指名無し枠数が0以上なら「ture」、それ以外は「false」。
	 * @return
	 */
	public boolean isScNotNominateCapacity(){
		if (this.scNotNominateCapacity > 0) return true;
		return false;
	}

	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinute() {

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
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinuteMonthlyMembership() {

		int h = 0;
		int m = 0;

		if (this.serviceTotalTimeMMTickets != null) {

			Timestamp ts = GrDate.calendarToTimestamp(this.serviceTotalTimeMMTickets);

			h = Integer.parseInt(GrDate.timestampToStr(ts, "H"));
			m = Integer.parseInt(GrDate.timestampToStr(ts, "m"));

		}

		return h*60 + m;
	}

}
