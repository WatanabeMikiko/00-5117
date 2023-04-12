package jp.co.groony.hm.web.hmml.hmml025;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml005.Hmml00501Page;
import jp.co.groony.hm.web.hmml.hmml005.ReservationDataDto;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03004Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LMアプリ用会員ページ － 予約一覧画面
 *
 */
public class Hmml02501Page extends Hmml00501Page{

	/**
	 * 店舗名フリガナ
	 */
	public String rsvOfKname;

	/**
	 * 予約 年
	 */
	@PageScope
	public String rsvYy;						// Teedaが使用する変数

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 価格
	 */
	@PageScope
	public Integer reservationGoodsPrice;

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 */
	@PageScope
	public Integer kyaReservationMailDays;

	/**
	 * 備考
	 */
	@PageScope
	public String rsvBikou;

	/**
	 * 予約詳細リスト
	 */
	@PageScope
	public List<ReservationDetailsDto> rsvDetailsGoodsItems;

	/**
	 * 画面ロジック
	 */
	public transient Hmml02501Logic hmml02501Logic;
	/**
	 * 施術時間
	 */
	@PageScope
	public int workingMins;

	/**
	 * 予約キャンセル締切期限
	 */
	@PageScope
	public Integer cancelLimitTimeHour;

	/**
	 * 予約キャンセル締切 月
	 */
	@PageScope
	public String cancelLimitRsvMm;

	/**
	 * 予約キャンセル締切 日
	 */
	@PageScope
	public String cancelLimitRsvDd;

	/**
	 * 予約キャンセル締切 曜日
	 */
	@PageScope
	public String cancelLimitRsvWeekDay;

	/**
	 * 予約キャンセル締切 時刻
	 */
	@PageScope
	public String cancelLimitRsvTime;

	/**
	 * 予約キャンセル締切フラグ
	 */
	@PageScope
	public boolean cancelLimitOver;

	/**
	 * 担当者フリガナ
	 */
	@PageScope
	public String haUserFurigana;

	/**
	 * 電話番号１
	 */
	@PageScope
	public String ofTel1;

	/**
	 * 直接開くフラグ
	 */
	@SubapplicationScope
	public boolean openFlag;

	/**
	 * 予約した商品(サービス)のリスト　インデックス
	 */
	public int rsvDetailsGoodsIndex;

	/**
	 * 金額表示 チケット購入済み
	 */
	public Boolean soldTicketFlg = false;

	/**
	 * 価格(総額表示)
	 */
	@PageScope
	public Integer reservationGoodsPriceIncludeTax;


	/**
	 * 初期化メソッド
	 * @return Class
	 */
	@Override
	public Class<? extends HmmlPage> initialize() {
		super.initialize();

		ReservationDto reservationDto = hmml00501Logic.getReservationDto(this.sCompanyCd, this.rsvOfficeCd, this.termId, this.rsvCode);
    	//livemembersの設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmml00501Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		//目安の施術時間
		workingMins = GrDate.TimestampToMinute(reservationDto.getReservationEndTime()) - GrDate.TimestampToMinute(reservationDto.getReservationStartTime());
		//予約詳細取得
		List<ReservationDetailsDto> rsvDetailsDtoList = hmml00501Logic.getReservationDetailsList(reservationDto);
		//商品金額取得
		rsvDetailsGoodsItems = hmml02501Logic.getReservationGoodsPrice(rsvDetailsDtoList, reservationDto.getOfficeCd());
		//予約コースチケット追加
		List<SalesCourseTicketsDetailsDto> rsvCourseTickets = hmml02501Logic.getReservationCourseTickets(reservationDto);
		if(rsvCourseTickets != null) {
			for(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto:rsvCourseTickets){
				ReservationDetailsDto rsvDetailsDto = new ReservationDetailsDto();
				rsvDetailsDto.setGoodsName(salesCourseTicketsDetailsDto.getCtdName());
				rsvDetailsDto.setReservationCd(this.rsvCode);
				rsvDetailsGoodsItems.add(rsvDetailsDto);
			}
		}
		
		List<SalesMonthlyMembershipFeeTicketsDto> rsvMonthlyMembershipFeeTicket = hmml02501Logic.getReservationMonthlyMembershipFeeTickets(reservationDto);
		if(rsvMonthlyMembershipFeeTicket != null) {
			for(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketDto:rsvMonthlyMembershipFeeTicket){
				ReservationDetailsDto rsvDetailsDto = new ReservationDetailsDto();
				rsvDetailsDto.setGoodsName(salesMonthlyMembershipFeeTicketDto.getSmmfgName());
				rsvDetailsDto.setReservationCd(this.rsvCode);
				rsvDetailsGoodsItems.add(rsvDetailsDto);
			}
		}

		this.kokyakuLoginDto = this.hmml02501Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());
		this.kyaReservationMailDays = kokyakuLoginDto.getKyaReservationMaildays();
		//要望欄の取得
		this.rsvBikou = reservationDto.getReservBikou();
		//予約キャンセル締切期限の取得
		if (reservationTextManagementDto != null) {
			this.cancelLimitTimeHour = reservationTextManagementDto.getCancelLimitTimeHour();
		}
		//予約キャンセル締切の取得
		cancelLimitRsvMm = rsvDataDto.getCancelLimitRsvMm();
		cancelLimitRsvDd = rsvDataDto.getCancelLimitRsvDd();
		cancelLimitRsvWeekDay = rsvDataDto.getCancelLimitRsvWeekDay();
		cancelLimitRsvTime = rsvDataDto.getCancelLimitRsvTime();
		cancelLimitOver = rsvDataDto.getCancelLimitOver();

		//担当者フリガナ
        HansokuUserDto hansokuUserDto = this.hmml00501Logic.hansokuUserDao.selectById(this.sCompanyCd, rsvDataDto.getRsvTantouId());
		// 店舗名フリガナ
		this.rsvOfKname = rsvDataDto.getRsvOfKname();

        if(hansokuUserDto != null && hansokuUserDto.getHaUserFurigana() != null){
        	haUserFurigana = hansokuUserDto.getHaUserFurigana();
        }
        //電話番号取得
		OfficeDto office = this.hmml02501Logic.getOffice(this.sCompanyCd, this.rsvOfficeCd );
		this.ofTel1 = office.getOfTel1();







		return null;
	}


	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml02501Logic);

		// 予約機能使用可能判定
		this.availableReservation = this.hmml00501Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);

		super.prerender();

		return null;
	}

	/**
	 * 担当スタッフ画像 URL
	 * @return 画像URL
	 */
	@Override
	public String getRsvStaffImageSrc() throws IOException {
		ReservationDataDto rsvDataDto = this.reservationDataItems.get(this.reservationDataIndex);
		String imageFileName = rsvDataDto.getRsvStaffImagePath();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.USER_FOLDER_NAME +"/"
				+ rsvDataDto.getRsvStaffDataDir() + "/" + HmConst.USER_IMG_FOLDER_NAME + "/" + imageFileName;

		return imageUrl;
	}

	/**
	 * 予約日前メール通知
	 * @return
	 */
	public boolean isReservationMailDays(){
		if(kyaReservationMailDays != 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 要望
	 * @return
	 */
	public boolean isRsvBikouFlg(){
		if(!GrStr.isBlank(rsvBikou)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 取消し
	 * @return Class
	 */
	public Class<? extends HmmlPage> doCancelReservation() throws Exception {

		// 予約機能使用可能判定
		this.availableReservation = this.hmml00501Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			return null;
		}

		// 予約取消し
		try {
			hmml00501Logic.cancelReservation(this, this.kokyakuLoginDto);
			this.mailSendFailFlg = false;
		} catch (Exception ex) {
			// 予約取り消しメール送信NG時の処理をここに書く
			this.mailSendFailFlg = true;
			return Hmml03004Page.class;
		}

		if(this.openFlag){
			return Hmml02004Page.class;
		}else{
			return Hmml02500Page.class;
		}
	}

	/**
	 * キャンセル有効期限有無
	 * @return
	 */
	public boolean isCancelLimit() {

		if (this.cancelLimitTimeHour != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 電話番号のリンク1
	 * @return
	 */
	public String getOfTelLink1Href(){
		if (this.ofTel1 != null) {
			return "tel:" + this.ofTel1.replaceAll("[^0-9]","");
		} else {
			return "";
		}
	}

	/**
	 * 店舗トップへ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml02004(){
		this.sOfficeCd = this.rsvOfficeCd;
		this.session.setAttribute(SESSION_OFFICE_CD_NAME, this.sOfficeCd);
		return Hmml02004Page.class;
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doPrevious() {
		if(this.openFlag){
			if(this.sOfficeCd != null){
				return Hmml02004Page.class;
			}else{
				return Hmml02003Page.class;
			}
		}else{
			return Hmml02500Page.class;
		}
	}


	/**
	 * LMアプリ用のレイアウトHTML指定
	 * @return String
	 */
	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * ホームから遷移
	 * @return
	 */
	public boolean isFromHome(){
		//sOfficeCdが無いときはホームから遷移
		return this.sOfficeCd == null;
	}

	/**
	 * 会計時入力かどうか
	 *
	 * @return
	 */
	public boolean isPriceInputFlg(){
		ReservationDetailsDto reservationDetailsDto = rsvDetailsGoodsItems.get(rsvDetailsGoodsIndex);
		GoodsDetailsDto dtoGoods = null;
		dtoGoods = hmml02501Logic.goodsDetailsDao.selectById(sCompanyCd, reservationDetailsDto.getGoodsId(), sOfficeCd);
		if(dtoGoods == null){
			//コースチケット購入済み表示用
			soldTicketFlg = true;
			return false;
		}
		Boolean gddPriceInputFlg = dtoGoods.isGddPriceInputFlg();
		if (gddPriceInputFlg.equals(true)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 戻り先がホーム画面か？（マルチログイン対応後）
	 * @return
	 */
	public boolean isPreviousHome() {
		return this.isLmappMultiLogin() && this.openFlag;
	}

}
