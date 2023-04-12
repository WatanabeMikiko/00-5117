/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 */
package jp.co.groony.hm.web.layout.hmml;

import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ レイアウト
 *
 * @author abe
 *
 */
public class HmmlLayoutPage extends HmmlPage {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 販売済みコースチケット DAO
	 */
	public transient SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みチャージチケット DAO
	 */
	public transient SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * 顧客 DAO
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 社名
	 */
	@PageScope
	public String syaMei;

	/**
	 * 会社ロゴ画像のパス
	 */
	@PageScope
	public String syaLogoImagePath;

	/**
	 * 会社ロゴ画像 表示有無
	 */
	@PageScope
	public boolean displayLogoImage;

	/**
	 * 店舗ロゴ画像のパス
	 */
	@PageScope
	public String ofLogoImagePath;

	/**
	 * 店舗ロゴ画像 表示有無
	 */
	@PageScope
	public boolean displayOfLogoImage;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer officeCount;

	/**
	 * 店舗選択 表示有無
	 */
	@PageScope
	public boolean displayOfficeSelect;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 住所（表示）
	 */
	@PageScope
	public String ofAddressDisp;

	/**
	 * 電話番号
	 */
	@PageScope
	public String ofTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String ofPosNo1;

	/**
	 * 郵便番号 表示有無
	 */
	@PageScope
	public boolean displayOfPosNo;

	/**
	 * 店舗 URL
	 */
	@PageScope
	private String officeUrl;

	/**
	 * 店舗 URL 表示有無
	 */
	@PageScope
	public boolean displayOfficeUrl;

	/**
	 * 顧客名称
	 */
	@PageScope
	public String kyaName;

	/**
	 * LiveMembersID
	 */
	@PageScope
	public String liveMembersId;

	/**
	 * 店舗ID
	 */
	@PageScope
	public String tenpoId;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public String kyaPoint;

	/**
	 * 金額会計時に入力商品有り
	 */
	@PageScope
	public boolean priceInputFlg;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * TOPログインフラグ
	 */
	@PageScope
	public boolean topLoginFlg;

	/**
	 * LiveMembersからの予約を許可（true:予約を許可）
	 */
	@PageScope
	public boolean memberRankReservationFlg;

	/**
	 * 会員ランク
	 * 店舗選択の表示
	 */
	@PageScope
	public boolean memberRankDisplayOfficeSelectFlg;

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
	@NumberConverter(pattern="#,##0円")
	public int serviceTotalPrice;

	/**
	 * サービス料金合計（総額表示）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPriceIncludeTax;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	/**
	 * 予約完了画面のheadタグ追加文字列（リマーケティングタグなど）
	 * 予約完了画面(Hmml01004Page)のみ表示
	 */
	@PageScope
	public String completionHeadTag;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient HmmlLayoutLogic hmmlLayoutLogic;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 * @throws Exception
	 */
	public Class<? extends HmmlPage> initialize() throws Exception {

		if (this.sCompanyCd == null) {
			if (this.kokyakuLoginDto != null && this.kokyakuLoginDto.getCompanyCd() != null) {
				this.sCompanyCd = this.kokyakuLoginDto.getCompanyCd();
			}
		}

		//Eサロン
		this.customizeESALON = hmCommonLogic.isCustomizeESALON(this.sCompanyCd);

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

        //新規予約フォーム有効フラグ
        this.topLoginFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.hmmlLayoutLogic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.topLoginFlg = reservationTextManagementDto.isTopLoginFlg();
		}

        //ログインが必要
        if (this.isRequiredLogin()) {

        	//ログアウトしても値が残るので削除
        	if (this.request != null && request.getRequestURI() != null && request.getRequestURI().indexOf("hmml00230") > 0) {
        		this.logoutStatus = true;
        		this.kokyakuLoginDto = null;
        	}
        }

        //会員ランク 予約登録の可否
        if (this.customizeMemberRankFlg) {

        	//ログイン済み
        	if((this.logoutStatus == null || false == this.logoutStatus) && this.kokyakuLoginDto != null && this.kokyakuLoginDto.getKokyakuCd() != null) {

				LoginKokyakuMemberRankDto loginKokyakuMemberRankDto =
					this.hmmlLayoutLogic.getLoginKokyakuMemberRankDto(this.sCompanyCd, this.kokyakuLoginDto.getKokyakuCd());
				if (loginKokyakuMemberRankDto != null) {

					this.memberRankReservationFlg = loginKokyakuMemberRankDto.isMemberRankReservationFlg();
				} else {
					//予約登録不可
					this.memberRankReservationFlg = false;
				}
        	} else {
				this.memberRankReservationFlg = false;
        	}
        	this.memberRankDisplayOfficeSelectFlg = this.memberRankReservationFlg;

        	//ログイン画面、パスワード送信画面、プライバシーポリシーなら予約登録不可
        	if (this.request != null && request.getRequestURI() != null
        			&& (request.getRequestURI().indexOf("hmml01090") > 0 || request.getRequestURI().indexOf("hmml00400") > 0 || request.getRequestURI().indexOf("hmml00401") > 0 || request.getRequestURI().indexOf("hmml00200") > 0)) {
				this.memberRankDisplayOfficeSelectFlg = false;
        	}

        }

        if (this.kokyakuLoginDto != null) {
			this.pointActiveFlg = this.hmmlLayoutLogic
					.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());
        } else {
        	this.pointActiveFlg = false;
        }

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException{

    	//OMG
    	this.customizeOMGFlg = this.isCustomizeOMG();
    	//ホットヨガ
    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		ReservationTextManagementDto reservationTextManagementDto = this.hmmlLayoutLogic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {

			//施術目安時間、料金の表示設定
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();

			String requestURI = request.getRequestURI();
			//予約完了画面のheadタグ追加文字列（リマーケティングタグなど）
			if (requestURI != null && requestURI.contains("hmml01004")) {
				this.completionHeadTag = reservationTextManagementDto.getCompletionHeadTag();
			} else {
				this.completionHeadTag = "";
			}

			//トラッキングタグ
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();

		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) {

			this.kyaName = preViewStatus.kyaName;
			this.kyaKaiinNo = preViewStatus.kyaKaiinNo;
			this.kyaPublicKaiinNo = preViewStatus.kyaPublicKaiinNo;

			// 会社 店舗 情報
			this.syaMei = preViewStatus.syaMei;
			this.ofName = preViewStatus.ofName;

			// 住所
			this.ofAddressDisp = preViewStatus.ofAddressDisp;
			// 郵便番号
			this.displayOfPosNo = true;
			this.ofPosNo1 = preViewStatus.ofPosNo1;

			// 電話番号
			this.ofTel1 = preViewStatus.ofTel1;

			// 予約情報
			this.displayReservation = true;
			this.rsvMm = preViewStatus.rsvMm;
			this.rsvDd = preViewStatus.rsvDd;
			this.rsvWeek = preViewStatus.rsvWeek;
			this.rsvStartTime = preViewStatus.rsvStartTime;
			this.rsvEndTime = preViewStatus.rsvEndTime;
			this.displayReservationDate = true;
			this.rsvServiceList = preViewStatus.rsvServiceList;
			this.rsvWorkTimeHour = preViewStatus.rsvWorkTimeHour;
			this.rsvWorkTimeMinute = preViewStatus.rsvWorkTimeMinute;
			this.displayWorkTime = true;

			return null;
		}

		this.logoutStatus = (Boolean)this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == this.logoutStatus )
			this.logoutStatus = true;
		if(false == this.logoutStatus) {
			this.kyaName = this.kokyakuLoginDto.getKyaName();
			this.liveMembersId = this.hmmlLayoutLogic.getLiveMembersId(this.kokyakuLoginDto.getKokyakuCd());
			this.tenpoId = this.hmmlLayoutLogic.getTenpoId(this.sCompanyCd, this.sOfficeCd, this.kokyakuLoginDto.getKokyakuCd());
			this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
			this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();

			Integer tmpVal = this.kokyakuLoginDto.getKyaPoint();
			if(null == tmpVal)
				this.kyaPoint = "0";
			else {
				NumberFormat format = NumberFormat.getNumberInstance();
				this.kyaPoint = format.format(this.kokyakuLoginDto.getKyaPoint());
			}
		}

		if(null != this.hmmlDataDto) {

			if(null == this.sCompanyCd || null == this.sOfficeCd) {
				// 新規会員登録(プライバシーポリシー)画面では sCompanyCd sOfficeCd は未設定であるため設定する
				this.sCompanyCd = this.hmmlDataDto.getCompanyCd();
				this.sOfficeCd = this.hmmlDataDto.getOfficeCd();
			}

			// 会社 店舗 情報
			this.syaMei = this.hmmlDataDto.getSyaMei();
			this.ofName = this.hmmlDataDto.getOfName();
			this.ofAddressDisp = this.hmmlDataDto.getOfAddressDisp();
			this.ofPosNo1 = this.hmmlDataDto.getOfPosNo1();
			if(GrStr.isBlank(this.ofPosNo1))
				this.displayOfPosNo = false;	// 郵便番号 非表示
			else
				this.displayOfPosNo = true;		// 郵便番号 表示
			this.ofTel1 = this.hmmlDataDto.getOfTel1();
			this.officeUrl = this.hmmlDataDto.getOfficeUrl();
			if(GrStr.isBlank(this.officeUrl))
				this.officeUrl = this.hmmlDataDto.getCompanyUrl();	// 店舗 URL が存在しない場合は 会社 URL

			if(GrStr.isBlank(this.officeUrl))
				this.displayOfficeUrl = false;	// URL  非表示
			else
				this.displayOfficeUrl = true;

			this.syaLogoImagePath =this.hmmlDataDto.getSyaLogoImagePath();
			if(GrStr.isBlank(this.syaLogoImagePath))
				this.displayLogoImage = false;	// 会社ロゴ  非表示
			else
				this.displayLogoImage = true;


//			if(this.customizeOMGFlg){
				this.ofLogoImagePath =this.hmmlDataDto.getOfLogoImagePath();
				if(GrStr.isBlank(this.ofLogoImagePath)){
					this.displayOfLogoImage = false;	// 店舗ロゴ  非表示
				}else{
					this.displayLogoImage = true;
					this.displayOfLogoImage = true;
				}
//			}

			this.officeCount = this.hmmlDataDto.getOfficeCount();
			if(null != this.officeCount && 1 < this.officeCount)
				this.displayOfficeSelect = true;	// 店舗選択 表示
			else
				this.displayOfficeSelect = false;	// 店舗選択 非表示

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

				this.serviceTotalPriceIncludeTax = this.hmmlDataDto.getServiceTotalPriceIncludeTax();

				if(GrStr.isBlank(this.rsvWorkTimeHour))
					this.displayWorkTime = false;		// 予約 施術時間合計 表示なし
				else
					this.displayWorkTime = true;

				this.rsvStaffName = this.hmmlDataDto.getRsvStaffName();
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
			}
		}

    	if (this.hmmlDataDto.getGoodsIdList() != null && this.hmmlDataDto.getGoodsIdList().size() > 0) {
    		this.priceInputFlg = this.hmmlLayoutLogic.isCountPriceInputFlg(this.hmmlDataDto.getCompanyCd(), this.hmmlDataDto.getOfficeCd(), this.hmmlDataDto.getGoodsIdList());
    	} else {
    		this.priceInputFlg = false;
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

	/**
	 * 全体のスタイルを適用
	 */
	public String getStyleItemStyleClass() {
		return this.hmmlDataDto.getStyleColor() + " " + this.hmmlDataDto.getStyleName();
	}

	/**
	 * 会社ロゴ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getcompanyLogoImageSrc() throws IOException {
//		//OMGカスタマイズ
//		if(this.customizeOMGFlg){
			if(this.displayOfLogoImage){
				String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator +
										HmConst.OFFICE_FOLDER_NAME + File.separator +this.sOfficeCd + File.separator + HmConst.OFFICE_LOGO_FOLDER_NAME
				+ File.separator + this.hmmlDataDto.getOfLogoImagePath();
				// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
				return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
			}
//		}

		String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.COMPANY_LOGO_FOLDER_NAME
								+ File.separator + this.hmmlDataDto.getSyaLogoImagePath();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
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

	/**
	 * 前回からの経過日数
	 * @return
	 */
	public String getElapsedDays(){
		if(HmPreView.ON == preViewStatus) return preViewStatus.elapsed;
		if(this.kokyakuLoginDto.getKyaLastPurchaseDate() == null){
			return "-";
		}else{
			return Integer.valueOf( GrDate.getBetweenDaysTS(
					this.kokyakuLoginDto.getKyaLastPurchaseDate(),
					GrDate.getSysTimestamp()) ).toString();
		}
	}


	/**
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoNewReservHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * ご予約確認 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoCheckReservHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml005/hmml00500.html" + this.getUrlParam();
	}

	/**
	 * 来店履歴 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoVisitHistoryHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml008/hmml00800.html" + this.getUrlParam();
	}
	/**
	 * ご意見ご要望 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoClientRequestHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml006/hmml00600.html" + this.getUrlParam();
	}
	/**
	 * Myプロフィール リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoMyProfileHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml010/hmml01070.html" + this.getUrlParam();
	}

	/**
	 * 未使用コースチケット・回数券 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoCourseTicketsHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01080.html" + this.getUrlParam();
	}
	
	/**
	 * 未使用月会費・回数券 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoMonthlyTicketsHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01082.html" + this.getUrlParam();
	}

	/**
	 * 未使用コースチケット・回数券 リンク 表示・非表示判定
	 * @return
	 */
	public boolean isDispCourseTickets() {
		int cnt = this.salesCourseTicketsDao.selectCntAvailableByKaiinNo( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo() );
		return cnt > 0 ? true : false;
	}

	/**
	 * チャージ・プリペイド・金券残高 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoChargeTicketsHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01081.html" + this.getUrlParam();
	}

	/**
	 * チャージ・プリペイド・金券残高 リンク 表示・非表示判定
	 * @return
	 */
	public boolean isDispChargeTickets() {
		int cnt = this.salesChargeTicketsDao.selectCntAvailableByKaiinNo( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo() );
		return cnt > 0 ? true : false;
	}

	/**
	 * 携帯から予約システム利用 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoMobileHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml003/hmml00300.html" + this.getUrlParam();
	}

	/**
	 * プライバシーポリシー リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoPrivacyHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml002/hmml00200.html" + this.getUrlParam();
	}

	/**
	 * 店舗変更 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoChangeShopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml002/hmml00210.html" + this.getUrlParam();
	}

	/**
	 * ログイン リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoLoginHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml010/hmml01090.html" + this.getUrlParam();
	}

	/**
	 * ログアウト リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoLogoutHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml002/hmml00230.html" + this.getUrlParam();
	}

	/**
	 * トップ リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoTopPageHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * 店舗ページ リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoShopHomeHref() throws IOException {
		return officeUrl;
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
	 * liveMembersIdの有無
	 *
	 * @return
	 */
	public boolean isExist_liveMembersId() {
		return !GrStr.isBlank(this.liveMembersId);
	}

	/**
	 * tenpoIdの有無
	 *
	 * @return
	 */
	public boolean isExist_tenpoId() {
		return !GrStr.isBlank(this.tenpoId);
	}

	/**
	 * ログインが必要
	 * @return
	 */
	public boolean isRequiredLogin() {

		return this.customizeMemberRankFlg || this.topLoginFlg;
	}

	/**
	 * 商品価格表示が税抜きならtrue
	 * @return
	 */
	public boolean isGoodsPriceTax() {
		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(this.sOfficeCd).getLmGoodsDispTaxKbn();
		if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)){
			return true;
		}else  {
			return false;
		}
	}
}
