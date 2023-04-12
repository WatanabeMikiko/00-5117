/**
 *
 */
package jp.co.groony.hm.web.layout.hmmk;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.hm.web.hmmk.hmmk001.Hmmk00100Page;
import jp.co.groony.hm.web.hmmk.hmmk001.Hmmk00102Page;
import jp.co.groony.util.GrStr;

/**
 * Hmmk layout
 * @author fukuie
 *
 */
public class HmmkLayoutPage extends HmmkPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 社名
	 */
	@SubapplicationScope
	public String syaMei;

	/**
	 * 会社のロゴ画像のパス
	 */
	public String syaLogoImagePath;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 住所（表示）
	 */
	@SubapplicationScope
	public String ofAddressDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String ofTel1;


	/**
	 * 店舗ロゴ画像のパス
	 */
	@SubapplicationScope
	public String ofLogoImagePath;

	/**
	 * 店舗ロゴ画像 表示有無
	 */
	@SubapplicationScope
	public boolean displayOfLogoImage;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	/**
	 * LiveMembersID
	 */
	@SubapplicationScope
	public String liveMembersId;

	/**
	 * 店舗ID
	 */
	@PageScope
	public String tenpoId;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付フラグ（true：有効、false：無効）
	 */
	@PageScope
	public Boolean kaiinPageReservationFlag;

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
	 * HmmkLayoutLogicクラス
	 */
	public transient HmmkLayoutLogic hmmkLayoutLogic;

	/**
	 * メニューページ名
	 */
	private static final String MENU_PAGE = "hmmk00101.html";

	/**
	 * 販売済みコースチケット DAO
	 */
	public transient SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みチャージチケット DAO
	 */
	public transient SalesChargeTicketsDao salesChargeTicketsDao;

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ログアウトフラグ
	 */
	public boolean logoutFlag = false;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//Eサロン
		this.customizeESALON = hmCommonLogic.isCustomizeESALON(this.sessionCompanyCd);

		if (this.logoutFlag) return this.doHmmk00100();
		if (this.kokyakuLoginDto.isKyaKaiinFirstLoginFlg()) return Hmmk00102Page.class;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException{

		this.logoutFlag = false;

		this.createIco(this.request);

		CompanyDto companyDto = companyDao.selectById(this.kokyakuLoginDto.getCompanyCd());
		this.syaMei = companyDto.getCoKaiinSyaMei();

		this.syaLogoImagePath = this.getCompanyLogoImagePath(companyDto);

		//LM有効の店舗が存在すれば、有効とする
		this.kaiinPageReservationFlag = this.hmmkLayoutLogic.getkaiinPageReservationFlagByCompanyCd(this.kokyakuLoginDto.getCompanyCd());

		this.liveMembersId = this.hmmkLayoutLogic.getLiveMembersId(this.kokyakuLoginDto.getKokyakuCd());

		if (this.kokyakuLoginDto.getCompanyCd() != null && this.kokyakuLoginDto.getKyaMyTenpo() != null) {

			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());

			this.ofName = officeDto.getOfName();

			this.ofAddressDisp =
				GrStr.nullChanged(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
				GrStr.nullChanged(officeDto.getOfAddress1(), "") +
				GrStr.nullChanged(officeDto.getOfAddress2(), "") +
				GrStr.nullChanged(officeDto.getOfAddress3(), "");

			this.ofTel1 = officeDto.getOfTel1();


//			if(this.isCustomizeOMG()){
				// 店舗ロゴ
				this.ofLogoImagePath = this.getOfficeLogoImagePath(officeDto);
				if(null != this.ofLogoImagePath){
					this.displayOfLogoImage = true;
				}else{
					this.displayOfLogoImage = false;
				}
//			}

			this.tenpoId = this.hmmkLayoutLogic.getTenpoId(officeDto.getCompanyCd(), officeDto.getOfficeCd(), this.kokyakuLoginDto.getKokyakuCd());
		}
		else {
			this.tenpoId = null;
		}

		return null;
	}

	/**
	 * ログアウト
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="sessionCompanyCd,sessionKokyakuCd")
	public Class doHmmk00100(){

		this.sessionCompanyCd = this.kokyakuLoginDto.getCompanyCd();
		this.sessionKokyakuCd = this.kokyakuLoginDto.getKokyakuCd();
		this.kokyakuLoginDto = null;

		this.session.setAttribute( "LOGOUT_STATUS", true );

		return Hmmk00100Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像
	 * @return
	 */
	public String getsyaLogoImageSrc()throws IOException{
		String tmpStr = this.syaLogoImagePath;
//		if(this.isCustomizeOMG()){
			if(this.displayOfLogoImage)
			// 店舗ロゴが設定されていれば店舗ロゴ表示
			tmpStr = this.ofLogoImagePath;
//		}
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk009/hmmk00900.html?dataPath=" + tmpStr + "&newwindow=true";
	}

	/**
	 * 来店履歴リンク
	 * @return
	 */
	public String getdoHmmk00300Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk003/hmmk00300.html" + this.getUrlParam();
	}

	/**
	 * 会員情報リンク
	 * @return
	 */
	public String getdoHmmk00400Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk004/hmmk00400.html" + this.getUrlParam();
	}

	/**
	 * ご意見・ご要望リンク
	 * @return
	 */
	public String getdoHmmk00500Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk005/hmmk00500.html" + this.getUrlParam();
	}

	/**
	 * 簡単ﾛｸﾞｲﾝ設定リンク
	 * @return
	 */
	public String getdoHmmk00600Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk006/hmmk00600.html" + this.getUrlParam();
	}

	/**
	 * 予約受付リンク
	 * @return
	 */
	public String getdoHmmk01013Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk010/hmmk01013.html" + this.getUrlParam();
	}

	/**
	 * メニュー画面リンク
	 * @return
	 */
	public String getdoHmmk00101Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk001/hmmk00101.html" + this.getUrlParam();
	}

	/**
	 * ログアウトリンク
	 * @return
	 */
	public String getGoSimpleLoginHref()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk001/hmmk00101.html" + this.getUrlParam() + "&logoutFlag=true";
	}

	/**
	 * 電話番号リンク
	 * @return
	 */
	public String getSendTell1Href()throws IOException {
		// リンク先ページID
		return "tel:" + ((this.ofTel1 != null) ? this.ofTel1.replace("-", "") : "");
	}

	/**
	 * 電話で予約するリンク
	 * @return
	 */
	public String getSendTell2Href()throws IOException {
		// リンク先ページID
		return "tel:" + ((this.ofTel1 != null) ? this.ofTel1.replace("-", "") : "");
	}

	/**
	 * 未使用コースチケット・回数券 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoCourseTicketsHref() throws IOException {
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk012/hmmk01200.html" + this.getUrlParam();
	}
	
	/**
	 * 未使用月会費 ・回数券 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoMonthlyTicketsHref() throws IOException {
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk012/hmmk01202.html" + this.getUrlParam();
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
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk012/hmmk01201.html" + this.getUrlParam();
	}

	/**
	 * チャージ・プリペイド・金券残高 リンク 表示・非表示判定
	 * @return
	 */
	public boolean isDispChargeTickets() {
		int cnt = this.salesChargeTicketsDao.selectCntAvailableByKaiinNo( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo() );
		return cnt > 0 ? true : false;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像表示可否
	 * @return
	 */
	public boolean isSyaLogoImageDisp(){
//		//OMGカスタマイズ
//		if(this.isCustomizeOMG()){
			boolean ret = !GrStr.isBlank(this.ofLogoImagePath);
			if(ret){
				return ret;
			}
			// 店舗ロゴが設定されていなけらば会社ロゴ表示
//		}

		return !GrStr.isBlank(this.syaLogoImagePath);
	}

	/**
	 * 店名表示可否
	 * @return
	 */
	public boolean isOfNameNotBlank(){
		return !GrStr.isBlank(this.ofName);
	}

	/**
	 * 住所表示可否
	 * @return
	 */
	public boolean isOfAddressDispNotBlank(){
		return !GrStr.isBlank(this.ofAddressDisp);
	}

	/**
	 * 電話番号表示可否
	 * @return
	 */
	public boolean isOfTel1NotBlank(){
		return !GrStr.isBlank(this.ofTel1);
	}

	/**
	 * 客の名前
	 * @return
	 */
	public String getKyaName(){
		return this.kokyakuLoginDto.getKyaName();
	}

	/**
	 * 客の会員番号
	 * @return
	 */
	public String getKyaKaiinNo(){
		return this.kokyakuLoginDto.getKyaKaiinNo();
	}

	/**
	 * 客の公開会員番号
	 * @return
	 */
	public String getKyaPublicKaiinNo(){
		return this.kokyakuLoginDto.getKyaPublicKaiinNo();
	}

	/**
	 * MENUページ判定
	 * @return
	 */
	public boolean isMenuPage(){
		String[] splitUrl = this.request.getRequestURI().split("/");
		return MENU_PAGE.equals(splitUrl[splitUrl.length -1]);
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
	public boolean isExistTenpoId() {
		return !GrStr.isBlank(this.tenpoId);
	}

	/**
	 * マイ店舗の有無
	 * @return
	 */
	public boolean isExistKyaMyTenpo() {
		return this.kokyakuLoginDto.getKyaMyTenpo() != null;
	}

}
