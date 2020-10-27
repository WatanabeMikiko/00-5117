package jp.co.groony.hm.web.hmml.hmml030;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01005Page;
import jp.co.groony.hm.web.hmml.hmml010.ReservationTimeDto;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrStr;

/**
 * LMアプリ用会員ページ － 予約日時選択画面 (ホットヨガ,OMG用)
 * @author shirokawa
 */
public class Hmml03005Page extends Hmml01005Page{

	/*----------------------------------------------*/
	/* Layout 予約									*/
	/*----------------------------------------------*/
	/**
	 * 予約の表示有無
	 */
	@PageScope
	public boolean displayReservation;
	/**
	 * 予約 月
	 */
	@PageScope
	public String rsvMm;
	/**
	 * 予約 日
	 */
	@PageScope
	public String rsvDd;
	/**
	 * 予約 曜日
	 */
	@PageScope
	public String rsvWeek;
	/**
	 * 予約 開始時刻
	 */
	@PageScope
	public String rsvStartTime;
	/**
	 * 予約 終了時刻
	 */
	@PageScope
	public String rsvEndTime;
	/**
	 * 予約 担当スタッフ名
	 */
	@PageScope
	public String rsvStaffName;
	/**
	 * 予約 担当スタッフ名 ふりがな
	 */
	@PageScope
	public String rsvStaffNameFurigana;
	/**
	 * 予約 選択サービス
	 */
	@PageScope
	public String rsvServiceList;

	/**
	 * 予約 日付表示有無
	 */
	@PageScope
	public boolean displayReservationDate;
	/**
	 * 予約 担当スタッフ表示有無
	 */
	@PageScope
	public boolean displayReservationStaff;
	/**
	 * 予約 担当スタッフ 未定
	 */
	@PageScope
	public boolean displayStaffPicNo;
	/**
	 * 予約 担当スタッフ 画像無し
	 */
	@PageScope
	public boolean displayStaffPicUnknown;

	/**
	 * 施術時間合計（目安）の表示有無
	 * 予約 日付表示なしの場合のみ有効
	 */
	@PageScope
	public boolean displayWorkTime;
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

	/**
	 * サービス料金合計(OMGカスタマイズ)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPrice;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	/**
	 * 金額会計時に入力商品有り
	 */
	@PageScope
	public boolean priceInputFlg;

	/**
	 * 予約サービス
	 */
	@PageScope
	public List<String> goodsNameItems;
	@PageScope
	public String goodsName;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml03002Logic hmml03002Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/


	@Override
	public Class<? extends HmmlPage> initialize() throws ParseException {

		if(this.appPageRestoreData != null) {
			this.hmml03002Logic.restorePage(Hmml03005Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		return webClassToLmappClass(super.initialize());
	}

	@Override
	public Class<? extends HmmlPage> prerender() throws ParseException, IOException  {

		Class<? extends HmmlPage> ret = webClassToLmappClass(super.prerender());

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03002Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03002Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			if(this.isLmappMultiLogin()) {
				return Hmml02004Page.class;
			}else {
				return Hmml02003Page.class;
			}
		}

		if(this.monthTitleItems != null && this.monthTitleItems.size() >= 1) {
			this.monthTitleItems.get(0).colsValue--;
			this.monthTitleItems.get(this.monthTitleItems.size() - 1).colsValue--;
		}

		//予約内容
		this.footer();
		//「前の週」ボタンの表示フラグ
		if(0< this.dspPageNo){
			this.dspPrevFlg =true;
			}else{
			this.dspPrevFlg =false;
		}
		//「次の週」ボタンの表示フラグ
		if(this.dispTermWeek != this.dspPageNo){
			this.dspNextFlg = true;
			}else{
			this.dspNextFlg = false;
		}

		return ret;


	}

	public Class<? extends HmmlPage> comHmml01003(ReservationTimeDto resrvTimeTbl) {
		return webClassToLmappClass(super.comHmml01003(resrvTimeTbl));
	}

	@Override
	public Class<? extends HmmlPage> doHmml01001() {
		return webClassToLmappClass(super.doHmml01001());
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml03002Logic.backupPage(Hmml03005Page.class, this);
		return Hmml03090Page.class;
	}

	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 予約内容など
	 * PC版 layoutからコピー
	 */
	private void footer() {

		if(null != this.hmmlDataDto) {

			if(null == this.sCompanyCd || null == this.sOfficeCd) {
				// 新規会員登録(プライバシーポリシー)画面では sCompanyCd sOfficeCd は未設定であるため設定する
				this.sCompanyCd = this.hmmlDataDto.getCompanyCd();
				this.sOfficeCd = this.hmmlDataDto.getOfficeCd();
			}

			this.displayReservation = this.hmmlDataDto.getDisplayReservation();	// 予約の表示

			if(this.displayReservation) {
				this.rsvMm = this.hmmlDataDto.getRsvMm();
				this.rsvDd = this.hmmlDataDto.getRsvDd();
				this.rsvWeek = this.hmmlDataDto.getRsvWeekDay();
				this.rsvStartTime = this.hmmlDataDto.getRsvStart();
				this.rsvEndTime = this.hmmlDataDto.getRsvEnd();
				if(GrStr.isBlank(this.rsvMm))
					this.displayReservationDate = false;	// 予約 日付表示なし
				else
					this.displayReservationDate = true;

				this.rsvWorkTimeHour = this.hmmlDataDto.getRsvWorkTimeHour();		// 予約 施術時間合計 時間
				this.rsvWorkTimeMinute = this.hmmlDataDto.getRsvWorkTimeMinute();	// 予約 施術時間合計 分

				// OMG
				this.serviceTotalPrice = this.hmmlDataDto.getServiceTotalPrice();

				if(GrStr.isBlank(this.rsvWorkTimeHour))
					this.displayWorkTime = false;		// 予約 施術時間合計 表示なし
				else
					this.displayWorkTime = true;

				this.rsvStaffName = this.hmmlDataDto.getRsvStaffName();
				this.rsvStaffNameFurigana = this.hmmlDataDto.getRsvStaffNameFurigana();
				if(GrStr.isBlank(this.rsvStaffName))
					this.displayReservationStaff = false;	// 予約 担当スタッフ表示無し
				else
					this.displayReservationStaff = true;

				if(null == this.hmmlDataDto.getRsvTantouId())
					this.displayStaffPicNo = true;			// 担当スタッフ 未定 のため画像無し
				else
					this.displayStaffPicNo = false;

				if(null == this.hmmlDataDto.getRsvStaffImagePath())
					this.displayStaffPicUnknown = true;		// 担当スタッフ画像未登録
				else
					this.displayStaffPicUnknown = false;

				this.goodsNameItems = this.hmmlDataDto.getGoodsNameList();
				/*
				List<String> goodsNameList = this.hmmlDataDto.getGoodsNameList();
				if(null != goodsNameList) {
					StringBuilder dspName = new StringBuilder();
					for(String goodsName : goodsNameList) {
						if(0 < dspName.length())
							dspName.append("　⁄　");

						//未定なら英訳追記
    					if (HmmlLogic.UNDECIDED_NAME.equals(goodsName)) {
    						dspName.append(goodsName + " [Pending]");
    					} else {
    						dspName.append(goodsName);
    					}
					}
					this.rsvServiceList = new String(dspName);
				}
				*/
			}

    		//施術目安時間、料金の表示設定
    		ReservationTextManagementDto reservationTextManagementDto = this.hmml03002Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
    		if (reservationTextManagementDto != null) {
    			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
    			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
    		} else {
    			this.displayServiceTimeFlg = false;
    			this.displayServicePriceFlg = false;
    		}
		}

    	if (this.hmmlDataDto.getGoodsIdList() != null && this.hmmlDataDto.getGoodsIdList().size() > 0) {
    		this.priceInputFlg = this.hmml03002Logic.isCountPriceInputFlg(this.hmmlDataDto.getCompanyCd(), this.hmmlDataDto.getOfficeCd(), this.hmmlDataDto.getGoodsIdList());
    	} else {
    		this.priceInputFlg = false;
    	}
	}

	/**
	 * 担当者の指名なし
	 *
	 * @return
	 */
	public boolean isNoName() {

		if (HmmlLogic.NONE_STAFF_NAME.equals(this.rsvStaffName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getWorkTimeMinute() {

		int h = 0;
		int m = 0;

		if (!GrStr.isBlank(this.rsvWorkTimeHour)) {
			h = Integer.parseInt(this.rsvWorkTimeHour);
		}
		if (!GrStr.isBlank(this.rsvWorkTimeMinute)) {
			m = Integer.parseInt(this.rsvWorkTimeMinute);
		}

		return h*60 + m;
	}

	/**
	 * 担当スタッフ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getrsvStaffImageSrc() throws IOException {
		String imageFileName = this.hmmlDataDto.getRsvStaffImagePath();
		String imagePath = HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.USER_FOLDER_NAME + File.separator
								+ this.hmmlDataDto.getRsvStaffDataDir() + File.separator + HmConst.USER_IMG_FOLDER_NAME + File.separator + imageFileName;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		String imageUrl = "../../hmml/hmml009/hmml00910.html?dataPath=" + imagePath + "&newwindow=true";

		return imageUrl;
	}

	@Override
	public String getAnchorIdOnClick(){
		return super.getAnchorIdOnClick().replaceAll("hmml01005Form", "hmml03005Form");
	}

	@Override
	public String getDateStrLinkOnClick(){
		return super.getDateStrLinkOnClick().replaceAll("hmml01005Form", "hmml03005Form");
	}

	/**
	 * 日のクラス
	 * @return
	 */
	public String getDateTitleThStyleClass() {

		String ret = "";

		if(this.weekStr.equals("(土)")){
			ret += "saturday ";
		}else if(this.weekStr.equals("(日)")){
			ret += "sunday ";
		}

		if (this.dateTitleItems.get(this.dateTitleIndex).rsvCnt == 0) {
			ret += "day_disable ";
		}
		if (this.reservationDate.equals(this.dateTitleItems.get(this.dateTitleIndex).dateTs)) {
			ret += "day_stay ";
		}

		return ret;
	}

}
