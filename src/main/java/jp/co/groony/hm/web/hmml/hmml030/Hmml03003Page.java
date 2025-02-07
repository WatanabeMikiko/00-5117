package jp.co.groony.hm.web.hmml.hmml030;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * LMアプリ用会員ページ － 予約登録確認画面
 *
 *
 */

public class Hmml03003Page extends Hmml01003Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml03003Logic hmml03003Logic;

	/**
	 * 予約詳細リスト
	 */
	@PageScope
	public List<ReservationDetailsDto> rsvDetailsGoodsMiteiItems;
	/**
	 * 選択した商品(サービス)のリスト　インデックス
	 */
	public int rsvDetailsGoodsMiteiIndex;
	/**
	 * 金額表示 チケット購入済み
	 */
	public Boolean soldTicketFlg = false;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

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
	 * 価格(総額表示)
	 */
	@PageScope
	public Integer reservationGoodsPriceIncludeTax;

	//同行者
	/**
	 * 同行者名（姓）
	 */
	@PageScope
	public String ralNameSei;
	/**
	 * 同行者名（名）
	 */
	@PageScope
	public String ralNameMei;
	/**
	 * 同行者名フリガナ
	 */
	@PageScope
	public String ralFurigana;
	/**
	 * 性別
	 */
	@PageScope
	public String ralSex;

	//複数担当者
	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserName;
	/**
	 * ユーザ名 フリガナ
	 */
	@PageScope
	public String haUserFurigana;
	/**
	 * 画像ファイル
	 */
	@PageScope
	public String haUserImage;
	/**
	 * 販促ユーザデータ格納ディレクトリ名
	 */
	@PageScope
	public String haUserDataDir;
	/**
	 * 画像ファイル null 判定
	 */
	@PageScope
	public boolean nullHaUserImage;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	@Override
	public Class<? extends HmmlPage> initialize() {
		return webClassToLmappClass(super.initialize());
	}

	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {

		Class<? extends HmmlPage> ret = webClassToLmappClass(super.prerender());

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03003Logic);

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03003Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			if(this.isLmappMultiLogin()) {
				return Hmml02004Page.class;
			}else {
				return Hmml02003Page.class;
			}
		}

		// 選択されたサービス(商品)
		List<ReservationDetailsDto> serviceItems = null;
		List<ReservationDetailsDto> serviceMonthlyMembershipItems = null;
		if (this.ticketsSelectedFlg == false && this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01003Logic.getServiceItemListIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		} else if(this.monthlyMembershipFeePaymentSelectedFlg == false){
			serviceItems = hmml01003Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		} else if (this.ticketsSelectedFlg == false) {
			serviceMonthlyMembershipItems = hmml01003Logic.getServiceItemListIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		} else if(this.ticketsSelectedFlg == true && this.monthlyMembershipFeePaymentSelectedFlg == true) {
			serviceItems = hmml01003Logic.getServiceItemList(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);
		}

		//選択されたサービス(商品)の金額取得
		rsvDetailsGoodsMiteiItems = hmml03003Logic.getReservationGoodsPrice(serviceItems, serviceMonthlyMembershipItems, sCompanyCd , sOfficeCd);

		return ret;
	}

	@Override
	public Class<? extends HmmlPage> doHmml01002() {
		return webClassToLmappClass(super.doHmml01002());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01004() throws Exception {
		// 予約機能使用可能判定
		this.availableReservation = this.hmml03003Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			return null;
		}
		return webClassToLmappClass(super.doHmml01004());
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 店舗画像の有無
	 *
	 * @return
	 */
	public boolean isofLogoImage() {
		return (!GrStr.isBlank(this.ofLogoImagePath) && this.displayOfLogoImage);
	}

	/**
	 * 店舗画像
	 *
	 * @return
	 */
	public String getofLogoImageSrc() {

		String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator +
								HmConst.OFFICE_FOLDER_NAME + File.separator +this.sOfficeCd + File.separator + HmConst.OFFICE_LOGO_FOLDER_NAME
		+ File.separator + this.ofLogoImagePath;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
	}
	/**
	 * 担当スタッフ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	@Override
	public String getrsvStaffImageSrc() throws IOException {
		String imageFileName = this.hmmlDataDto.getRsvStaffImagePath();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.USER_FOLDER_NAME +"/"
				+ this.hmmlDataDto.getRsvStaffDataDir() + "/" + HmConst.USER_IMG_FOLDER_NAME + "/" + imageFileName;

		return imageUrl;
	}

	/**
	 * 目安時間
	 *
	 * @return
	 */
	public int getRsvMinute() {

		if (this.hmmlDataDto != null) {

    		int h = GrNumeric.n2z(this.hmmlDataDto.getRsvWorkTimeHour());
    		int m = GrNumeric.n2z(this.hmmlDataDto.getRsvWorkTimeMinute());

    		return h*60+m;

		} else {
			return 0;
		}
	}

	/**
	 * 会計時入力かどうか
	 *
	 * @return
	 */
	public boolean isPriceInputFlg(){
		ReservationDetailsDto reservationDetailsDto = rsvDetailsGoodsMiteiItems.get(rsvDetailsGoodsMiteiIndex);
		GoodsDetailsDto dtoGoods = null;
		dtoGoods = hmml03003Logic.goodsDetailsDao.selectById(sCompanyCd, reservationDetailsDto.getGoodsId(), sOfficeCd);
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
	 * 同行者の性別表示
	 * @return
	 */
	public String getRalSexDisp() {
		if(this.ralSex == null) {
			return "";
		}else {
			return "（" + this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, this.ralSex) + "）";
		}
	}

	/**
	 * 複数担当者か？
	 * @return
	 */
	public boolean isMultipleTantou() {
		return this.multipleTantouItems != null && this.multipleTantouItems.size() > 1;
	}

	/**
	 * スタッフ画像（複数担当）
	 * @return
	 * @throws IOException
	 */
	public String gethaUserImageSrc() throws IOException {
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.USER_FOLDER_NAME +"/"
				+ this.haUserDataDir + "/" + HmConst.USER_IMG_FOLDER_NAME + "/" + this.haUserImage;
		return imageUrl;
	}

}
