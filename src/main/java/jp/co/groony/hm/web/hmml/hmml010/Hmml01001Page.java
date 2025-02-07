/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約担当選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * PC用会員ページ － 予約担当選択画面
 *
 * @author abe
 *
 */
public class Hmml01001Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * サービス
	 */
	@PageScope
	public List<ReservationDetailsDto> serviceItems;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<StaffRowDto> haUserItems;

	/**
	 * Teedaが使用する項目
	 */
	@SubapplicationScope
	public List<StaffRowDto> rowItems;
	@PageScope
	public StaffRowDto row;
	@SubapplicationScope
	public List<StaffColDto> colItems;
	@PageScope
	public StaffColDto col;
	@PageScope
	public Integer rowIndex;
	@PageScope
	public Integer colIndex;
	@PageScope
	public String haUserName;
	@PageScope
	public String haUserProfile;
	@PageScope
	public String haUserImage;
	@PageScope
	public boolean nullCompanyCd;
	@PageScope
	public boolean nullHaUserId;
	@PageScope
	public boolean nullHaUserImage;
	@PageScope
	public String haUserFurigana;
	@PageScope
	public boolean selectFlag;
	/**
	 * LiveMembers商品価格消費税区分
	 */
	@PageScope
	public String lmGoodsDispTaxKbn;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	// PC LiveMembers画面デザインを変更する会社対応
	@PageScope
	public boolean customizeCompany;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 指名無し枠数
	 */
	private int scNotNominateCapacity = 0;

	/**
	 * 同行者人数
	 */
	@PageScope
	public int accompanyCount;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01001Logic hmml01001Logic;

	/**
	 * 会社Dao
	 */
	public transient CompanyDao companyDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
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

    	//OMG
    	this.customizeOMGFlg = this.isCustomizeOMG();
    	//ホットヨガ
    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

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


		this.lmGoodsDispTaxKbn = hmml01001Logic.getLmGoodsPriceTaxKbn(this.sOfficeCd);
		// 選択されたサービスの合計料金
		this.serviceTotalPrice = hmml01001Logic.getServiceTotalPriceIncledeMitei(this.sCompanyCd, this.sOfficeCd, this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		// 選択されたサービスの合計料金（総額表示）
		this.serviceTotalPriceIncludeTax = hmml01001Logic.getServiceTotalPriceMiteiIncludeTax(this.sCompanyCd, this.sOfficeCd, this.rsvMiteiItems, this.rsvGoodsGroupDtoItems, this.lmGoodsDispTaxKbn);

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

		// 担当者リスト
		rowItems = this.hmml01001Logic.getHansokuUserDataList(this.sCompanyCd, this.sOfficeCd, goodsIdList, this.customizeCompany, this.multipleTantouItems);

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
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

		this.hasMessages = FacesMessageUtil.hasMessages();

		this.scNotNominateCapacity = this.hmml01001Logic.getScNotNominateCapacity(this.sCompanyCd, this.sOfficeCd);

		//同行者人数
		if(this.accompanyFlag && this.reservationAccompanyLmItems != null) {
			this.accompanyCount = this.reservationAccompanyLmItems.size();
		}else {
			this.accompanyCount = 0;
		}

		return null;
	}

	/**
	 * 予約サービス選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01000() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if(logoutStatus == false && this.isCustomizeReservationAccompanyInquiries()) {
			if(this.accompanyFlag) {
				return Hmml01016Page.class;
			}else {
				return Hmml01015Page.class;
			}
		}

		return Hmml01000Page.class;
	}

	/**
	 * 予約日時選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01002() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		this.row = this.rowItems.get(this.rowIndex);
		this.colItems = this.row.getColItems();
		this.col = this.colItems.get(this.colIndex);

		// 担当者ID/担当者名を設定
		this.tantouId = this.col.getHaUserId();
		this.tantouName = this.col.getHaUserName();
		this.tantouNameFurigana = this.col.getHaUserFurigana();
		this.tantouImagePath = this.col.getHaUserImage();
		this.tantouDataDir = this.col.getHaUserDataDir();

		if (this.tantouId != null) {
			this.serviceTotalTime.add(Calendar.MINUTE, this.hmml01001Logic.getAdjustmentTimeTotal(this.sCompanyCd, this.tantouId, this.serviceItems));

			// 予約 施術合計時間 設定
			this.hmmlDataDto.setRsvWorkTimeHour(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "H"));
			this.hmmlDataDto.setRsvWorkTimeMinute(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "m"));
		}

		if (this.customizeHotyogaFlg || this.customizeOMGFlg) {
			return Hmml01005Page.class;
		}

		return Hmml01002Page.class;
	}

	/**
	 * 同行者設定時の次へ
	 * @return
	 */
	public Class<? extends HmmlPage> doAccompanyNext(){

		this.multipleTantouItems = new ArrayList<StaffColDto>();
		StaffColDto notNominateTantou = null;
		StaffColDto nominateTantou = null;

		for(StaffRowDto row : this.rowItems) {
			for(StaffColDto col : row.getColItems()) {
				if(col.isSelectFlag()) {
					//TODO:上限処理一旦撤回
					//if(this.multipleTantouItems.size() < this.accompanyCount) {
						this.multipleTantouItems.add(col);
						if(notNominateTantou == null && GrStr.isBlank(col.getHaUserId())) {
							notNominateTantou = col;
						}else if(nominateTantou == null) {
							nominateTantou = col;
						}
					//}
				}
			}
		}

		if(this.multipleTantouItems.size() == 0) {
			FacesMessageUtil.addWarnMessage("Wapp5025");
			return null;
		}

		//表示等のために最初の1人の担当者ID/担当者名を設定
		if(nominateTantou != null) {
			this.tantouId = nominateTantou.getHaUserId();
			this.tantouName = nominateTantou.getHaUserName();
			this.tantouNameFurigana = nominateTantou.getHaUserFurigana();
			this.tantouImagePath = nominateTantou.getHaUserImage();
			this.tantouDataDir = nominateTantou.getHaUserDataDir();
		}else if(notNominateTantou != null) {
			this.tantouId = notNominateTantou.getHaUserId();
			this.tantouName = notNominateTantou.getHaUserName();
			this.tantouNameFurigana = notNominateTantou.getHaUserFurigana();
			this.tantouImagePath = notNominateTantou.getHaUserImage();
			this.tantouDataDir = notNominateTantou.getHaUserDataDir();
		}

		return Hmml01002Page.class;
	}

	/**
	 * 指名ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01002LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01001Form:rowItems:" + this.rowIndex + ":colItems:" + this.colIndex + ":doHmml01002');";
	}

	/**
	 * スタッフ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getdoHaUserImageStyle() throws IOException {

		StaffRowDto row = this.rowItems.get(this.rowIndex);
		List<StaffColDto> colItems = row.getColItems();
		StaffColDto col = colItems.get(this.colIndex);
		String imageFileName = col.getHaUserImage();
		String imagePath = HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.USER_FOLDER_NAME + File.separator
								+ col.getHaUserDataDir() + File.separator + HmConst.USER_IMG_FOLDER_NAME + File.separator + imageFileName;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		String imageUrl = "../../hmml/hmml009/hmml00910.html?dataPath=" + imagePath + "&newwindow=true";
		imageUrl = imageUrl.replace("\\", "\\\\");

		return "background:url(" + imageUrl + ") no-repeat;";
	}

	/**
	 * スタッフ画像クリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getdoHaUserImageOnclick(){
		if(this.accompanyFlag) {
			this.row = this.rowItems.get(this.rowIndex);
			this.colItems = this.row.getColItems();
			this.col = this.colItems.get(this.colIndex);
			if(this.col.isNullHaUserId()) {
				return "linkSubmit('includeChildBody:hmml01001Form:rowItems:" + this.rowIndex + ":colItems:" + this.colIndex + ":selectFlag-1');";
			}else if(this.col.isNullHaUserImage()) {
				return "linkSubmit('includeChildBody:hmml01001Form:rowItems:" + this.rowIndex + ":colItems:" + this.colIndex + ":selectFlag-2');";
			}else {
				return "linkSubmit('includeChildBody:hmml01001Form:rowItems:" + this.rowIndex + ":colItems:" + this.colIndex + ":selectFlag-3');";
			}
		}else {
			return "linkSubmit('includeChildBody:hmml01001Form:rowItems:" + this.rowIndex + ":colItems:" + this.colIndex + ":doHmml01002');";
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * 指名無し枠数が0以上なら「ture」、それ以外は「false」。
	 * @return
	 */
	public boolean isScNotNominateCapacity(){
		if (this.scNotNominateCapacity > 0) return true;
		return false;
	}
}
