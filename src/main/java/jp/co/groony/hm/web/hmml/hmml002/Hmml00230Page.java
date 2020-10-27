/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * ログアウト画面
 */
package jp.co.groony.hm.web.hmml.hmml002;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *  PC用会員ページ － ログアウト画面
 *
 * @author abe
 *
 */
public class Hmml00230Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 社名
	 */
	@PageScope
	public String syaMei;

	/*
	 * 会社ロゴ画像のパス
	 */
	@PageScope
	public String syaLogoImagePath;

	/**
	 * 店舗ロゴ画像のパス
	 */
	@PageScope
	public String ofLogoImagePath;

	/*
	 * 会社ロゴ画像 表示有無
	 */
	@PageScope
	public boolean displayLogoImage;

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
	public String ofSiteUrl;

	/**
	 * 店舗 URL 表示有無
	 */
	@PageScope
	public boolean displayOfSiteUrl;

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
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 会社Dao
	 */
	public transient CompanyDao companyDao;

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmml00230Logic hmml00230Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		// 表示データ取得
		// 会社データ
		CompanyDto companyDto = companyDao.selectById(this.sCompanyCd);
		this.syaMei = companyDto.getCoKaiinSyaMei();	// 社名
		this.syaLogoImagePath = companyDto.getCoLogoImage();	// 会社ロゴイメージ
		if(GrStr.isBlank(this.syaLogoImagePath))
			this.displayLogoImage = false;	// 会社ロゴ  非表示
		else
			this.displayLogoImage = true;

//		if(this.isCustomizeOMG()){
			this.ofLogoImagePath =this.hmmlDataDto.getOfLogoImagePath();
			if(GrStr.isBlank(this.ofLogoImagePath)){
				this.displayOfLogoImage = false;	// 店舗ロゴ  非表示
			}else{
				this.displayLogoImage = true;
				this.displayOfLogoImage = true;
			}
//		}


		List<OfficeDto> ofList = officeDao.selectByCoCd(this.sCompanyCd);
		this.officeCount = ofList.size();	// 店舗数
		if(null != this.officeCount && 1 < this.officeCount)
			this.displayOfficeSelect = true;	// 店舗選択 表示
		else
			this.displayOfficeSelect = false;	// 店舗選択 非表示

		OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);

		this.ofName = officeDto.getOfName();		// 店舗名
		this.ofPosNo1 = officeDto.getOfPostNo1();	// 郵便番号
		if(GrStr.isBlank(this.ofPosNo1))
			this.displayOfPosNo = false;	// 郵便番号 非表示
		else
			this.displayOfPosNo = true;		// 郵便番号 表示

		this.ofTel1 = officeDto.getOfTel1();		// 電話番号
		this.ofAddressDisp = GrStr.nullChanged(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
					GrStr.nullChanged(officeDto.getOfAddress1(), "") +
					GrStr.nullChanged(officeDto.getOfAddress2(), "") +
					GrStr.nullChanged(officeDto.getOfAddress3(), "");
		this.ofSiteUrl = officeDto.getOfSiteUrl();		// 店舗 URL
		if(GrStr.isBlank(this.ofSiteUrl))
			this.displayOfSiteUrl = false;	// 店舗 URL 非表示
		else
			this.displayOfSiteUrl = true;	// 店舗 URL 表示

		this.ofLogoImagePath = officeDto.getOfficeLogoImage();	// 店舗ロゴイメージ
		if(GrStr.isBlank(this.ofLogoImagePath)){
			this.displayOfLogoImage = false;	// 店舗ロゴ  非表示
		}else{
			this.displayLogoImage = true;
			this.displayOfLogoImage = true;
		}

		// ログアウト処理
		this.session.setAttribute( HmConst.LOGOUT_STATUS, true );
		this.logoutStatus = true;
		clearKokyakuLoginDto();
		clearHmmlDataDto();

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

        //TOPログインフラグ
        this.topLoginFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.hmml00230Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.topLoginFlg = reservationTextManagementDto.isTopLoginFlg();
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<?> prerender() {
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * Sessinの顧客ログイン情報をクリア
	 */
	@RemoveSession(name="HMML_LOGIN_USER_SESSION_KEY")
	public void clearKokyakuLoginDto() {
		this.kokyakuLoginDto = null;
	}

	/**
	 * SessinのHMML共通データをクリア
	 */
	@RemoveSession(name="HMML_COMMON_DATA_SESSION_KEY")
	public void clearHmmlDataDto() {
		this.hmmlDataDto = null;
	}

	/**
	 * 会社ロゴ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getcompanyLogoImageSrc() throws IOException {
//		//OMGカスタマイズ
//		if(this.isCustomizeOMG()){
			if(this.displayOfLogoImage){
				String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator +
										HmConst.OFFICE_FOLDER_NAME + File.separator +this.sOfficeCd + File.separator + HmConst.OFFICE_LOGO_FOLDER_NAME
				+ File.separator + this.ofLogoImagePath;
				// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
				return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
			}
//		}

		String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.COMPANY_LOGO_FOLDER_NAME
								+ File.separator + this.syaLogoImagePath;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
	}

	/**
	 * ログイン リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoLoginHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01090.html" + this.getUrlParam();
	}

	/**
	 * 予約TOPページ リンク
	 *  TOPページへのリンクはなぜかリンク毎にメソッドを作成しないと動作しない
	 * @return String
	 * @throws IOException
	 */
	public String getgoTopPageHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * 予約TOPページ リンク２
	 *  TOPページへのリンクはなぜかリンク毎にメソッドを作成しないと動作しない
	 * @return String
	 * @throws IOException
	 */
	public String getgoHomeHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * 予約TOPページ リンク３
	 *  TOPページへのリンクはなぜかリンク毎にメソッドを作成しないと動作しない
	 * @return String
	 * @throws IOException
	 */
	public String getgoReservTopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * 店舗変更 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoChangeShopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml002/hmml00210.html" + this.getUrlParam();
	}

	/**
	 * プライバシーポリシー リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoPrivacyHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml002/hmml00200.html" + this.getUrlParam();
	}

	/**
	 * 店舗ページ リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoShopHomeHref() throws IOException {
		return this.ofSiteUrl;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * ログインが必要
	 * @return
	 */
	public boolean isRequiredLogin() {

		return this.customizeMemberRankFlg || this.topLoginFlg;
	}
}
