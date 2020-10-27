/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmml.hmml001;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * PC用会員ページ － 会員規約 画面
 *
 *  @author abe
 *
 */
public class Hmml00100Page extends Hmml001Page {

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

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;



	/**
	 * 画面ロジック
	 */
	public transient Hmml00100Logic hmml00100Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		try{
			// p1を復号化して一時会員予約番号に設定
			this.tempRegistNum = Integer.valueOf(this.hmml00100Logic.decrypt(this.p1));
		} catch(Exception e){
			// URLのパラメータを復号化できなければエラーにする
			FacesMessageUtil.addErrorMessage("Eapp5001");
			return null;
		}

		// 一時予約が登録されているかチェック
		int cnt = this.hmml00100Logic.selectTempReservCount(this.tempRegistNum);
		if(0 == cnt){
			//一時予約登録されていないためエラー
			FacesMessageUtil.addErrorMessage("Eapp5001");
			return null;
		}

		// 一時予約取得
		this.tempReservDto = hmml00100Logic.selectTempReserv(this.tempRegistNum);
		this.sCompanyCd = tempReservDto.getCompanyCd();
		this.sOfficeCd = tempReservDto.getOfficeCd();

		// メールアドレスの重複チェック
		if(this.hmml00100Logic.isNotUniqueMailAddress(this.tempReservDto.getCompanyCd(), this.tempReservDto.getKyaMailAddress())) {
			// メールアドレス重複エラー
			FacesMessageUtil.addInfoMessage("Eapp5011");
			return null;
		}

		// 一時予約詳細取得
		this.tempReservDetailsDto = hmml00100Logic.selectTempReservDetails(this.tempRegistNum);

		// 会社名設定
		CompanyDto companyDto = this.hmml00100Logic.selectCompany(this.sCompanyCd);
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();
		try {
			this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);
		} catch (IOException e) {
			this.kaiinSyaLogoImagePath = null;
		}

		// HMML共通データ設定
		// スタイル指定
		this.hmmlDataDto.setStyleColor("signup");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		this.hmmlDataDto.setSyaMei(companyDto.getCoKaiinSyaMei());	// 社名
		this.hmmlDataDto.setCompanyCd(this.sCompanyCd);				// 会社コード
		this.hmmlDataDto.setSyaLogoImagePath(companyDto.getCoLogoImage());	// 会社ロゴイメージ
		this.hmmlDataDto.setCompanyUrl(null);		// 会社 URL

		OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);
		this.hmmlDataDto.setOfficeCd(this.sOfficeCd);			// オフィスコード
		this.hmmlDataDto.setOfName(officeDto.getOfName());		// 店舗名
		this.hmmlDataDto.setOfKname(officeDto.getOfKname());		// オフィス名カナ
		this.hmmlDataDto.setOfPosNo1(officeDto.getOfPostNo1());	// 郵便番号
		this.hmmlDataDto.setOfTel1(officeDto.getOfTel1());		// 電話番号
		String ofAddr = GrStr.nullChanged(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
					GrStr.nullChanged(officeDto.getOfAddress1(), "") +
					GrStr.nullChanged(officeDto.getOfAddress2(), "") +
					GrStr.nullChanged(officeDto.getOfAddress3(), "");
		this.hmmlDataDto.setOfAddressDisp(ofAddr);				// 住所
		this.hmmlDataDto.setOfficeUrl(null);		// 店舗 URL
		this.hmmlDataDto.setOfLogoImagePath(officeDto.getOfficeLogoImage());	// 店舗ロゴイメージ

		List<OfficeDto> ofList = officeDao.selectByCoCd(this.sCompanyCd);
		this.hmmlDataDto.setOfficeCount(ofList.size());	// 店舗数

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示
		this.hmmlDataDto.setGoodsGroupList(null);	// 商品グループIDリスト
		this.hmmlDataDto.setGoodsNameList(null);		// 商品グループ名称リスト
		this.hmmlDataDto.setRsvStaffName(null);			// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffImagePath(null);	// 担当スタッフ画像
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
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() {

		this.hasMessages = FacesMessageUtil.hasMessages();


		if(null != this.hmmlDataDto) {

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

			this.ofLogoImagePath =this.hmmlDataDto.getOfLogoImagePath();
			if(GrStr.isBlank(this.ofLogoImagePath)){
				this.displayOfLogoImage = false;	// 店舗ロゴ  非表示
			}else{
				this.displayLogoImage = true;
				this.displayOfLogoImage = true;
			}
		}

		//トラッキングタグ
		ReservationTextManagementDto reservationTextManagementDto = this.hmml00100Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
		} else {
			this.truckingHeadTag = "";
		}

		return null;
	}




	/**
	 * メール送信
	 * @throws IOException
	 */

	@TakeOver(type=TakeOverType.INCLUDE, properties="チェックボックスの状態")
	public Class tempAction(){


		//チェックボックスの状態を保存して終了

		return Hmml00100Page.class;
	}


	/**
	 * 同意する
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml00101() {
		return Hmml00101Page.class;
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
}

