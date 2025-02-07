/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 携帯用は HMMK
 */
package jp.co.groony.hm.web.hmml;

import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.hmml000.Hmml00000Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01000Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01001Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01002Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01003Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01004Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01005Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01006Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01015Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01016Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01030Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01090Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03000Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03001Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03002Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03003Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03004Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03005Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03006Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03015Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03016Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03030Page;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ページクラスの抽象クラス
 *
 * @author abe
 *
 */
public abstract class HmmlPage extends HmPage {

	@SubapplicationScope
	public HmPreView preViewStatus;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	public static final String SESSION_COMPANY_CD_NAME = "sCompanyCd";
	public static final String SESSION_OFFICE_CD_NAME = "sOfficeCd";

	public static final String SESSION_KOKYAKU_CD_NAME = "sKokyakuCd";

	/**
	 * 戻り先画面クラス名
	 */
	public static final String SESSION_APP_BACK_PAGE_CLASS_NAME = "appBackPageClassName";

	// hm.hm.properties PC LiveMembers画面デザインを変更する会社コードKEY
	public static final String HMML_CUSTOMIZE_COMPANY_PROPKEY = "hmml.customize.company";

	/**
	 * HttpServletRequest
	 */
	public transient HttpServletRequest request;

	/**
	 * HttpSession
	 */
	public transient HttpSession session;

	/**
	 * HttpServletResponse
	 */
	public transient HttpServletResponse response;

	/**
	 * 予約機能使用可能判定結果(trueで利用可能)
	 */
	@SubapplicationScope
	public boolean availableReservation;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer sCompanyCd;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer sOfficeCd;

	/**
	 * ログアウト状態
	 */
	@SubapplicationScope
	public Boolean logoutStatus;

	/**
	 * エラーメッセージ有無フラグ
	 */
	@PageScope
	public boolean hasMessages;

	/**
	 * 顧客ログイン情報 Dto (Session毎にInstance生成と保存)
	 * InstanceType.SESSION
	 */
	protected KokyakuLoginDto kokyakuLoginDto;

	/**
	 * HMML共通データ Dto (Session毎にInstance生成と保存)
	 * InstanceType.SESSION
	 */
	public HmmlDataDto hmmlDataDto;

	/**
	 * ポイントシステム利用フラグ
	 */
	@PageScope
	public boolean pointActiveFlg;

	/**
	 *  Mobile LiveMembers画面デザインを変更する会社対応フラグ
	 */
	@PageScope
	public boolean customizeCompany;

	/**
	 * 画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00800;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00800;

	/**
	 * 会社コード(セッションタイムアウト用)
	 */
	@RedirectScope
	public Integer sessionCompanyCd;

	/**
	 * true:Livemembers予約画面に施術目安時間を表示
	 */
	@PageScope
	public boolean displayServiceTimeFlg = false;

	/**
	 * true:Livemembers予約画面に料金を表示
	 */
	@PageScope
	public boolean displayServicePriceFlg = false;

	/**
	 * 予約キャンセル締切期限
	 */
	@PageScope
	public Integer cancelLimitTimeHour;

	/**
	 * true:OMG
	 *
	 * isNormalMode()でカスタマイズ有無の判断に使用
	 */
	@PageScope
	public boolean customizeOMGFlg;

	/**
	 * true:ホットヨガ
	 *
	 * isNormalMode()でカスタマイズ有無の判断に使用
	 */
	@PageScope
	public boolean customizeHotyogaFlg;

	/**
	 * true:LiveMembers 予約確認画面 要望欄非表示
	 */
	@PageScope
	public boolean rsvBikouDisabledFlg;

	/**
	 * true:スマホ版（ユーザエージェントから判断）
	 *
	 * isNormalMode()でカスタマイズ有無の判断に使用
	 */
	@PageScope
	public boolean spFlg;

	/**
	 * CMCカスタマイズフラグ
	 */
	@SubapplicationScope
	public boolean customizeCMCFlg;

	/**
	 * 顧客コード
	 *  LiveMembersアプリ用ページで使用
	 */
	@SubapplicationScope
	public Integer sKokyakuCd;

	/**
	 * LiveMembersアプリ共通 顧客名
	 */
	@PageScope
	public String appCommonKyaName;
	/**
	 * LiveMembersアプリ共通 顧客名（姓）
	 */
	@PageScope
	public String appCommonKyaNameSei;
	/**
	 * LiveMembersアプリ共通 累計ポイント
	 */
	@PageScope
	public String appCommonKyaPoint;

	/**
	 * LiveMembersアプリ共通 オフィス名
	 */
	@PageScope
	public String appCommonOfName;
	/**
	 * LiveMembersアプリ共通 オフィス名フリガナ
	 */
	@PageScope
	public String appCommonOfKname;
	/**
	 * LiveMembersアプリ共通 店舗ロゴのファイルがあるか
	 */
	@PageScope
	public boolean appCommonExistOfficeLogoImage;
	/**
	 * LiveMembersアプリ共通 店舗ロゴパス
	 */
	@PageScope
	public String appCommonOfficeLogoImagePath;

	/**
	 * LiveMembersアプリ共通 ページバックアップデータ
	 */
	@RedirectScope
	public HashMap<String, Object> appPageBackupData;

	/**
	 * LiveMembersアプリ共通 ページレストアデータ
	 */
	@PageScope
	public HashMap<String, Object> appPageRestoreData;

	/**
	 * トラッキングタグ（LM全ページに出力）
	 */
	@PageScope
	public String truckingHeadTag;

	/**
	 * コンストラクタ
	 */
	public HmmlPage() {
		super();

	}

	/**
	 * 顧客ログイン情報 Dto 取得
	 * InstanceType.SESSION
	 * @return 顧客ログイン情報 Dto
	 */
	public KokyakuLoginDto getKokyakuLoginDto() {
		return this.kokyakuLoginDto;
	}

	/**
	 * 顧客ログイン情報 Dto 設定
	 * InstanceType.SESSION
	 * @param kokyakuLoginDto 顧客ログイン情報 Dto
	 */
	public void setKokyakuLoginDto(KokyakuLoginDto kokyakuLoginDto) {
		this.kokyakuLoginDto = kokyakuLoginDto;
	}

	/**
	 * HMML共通データ Dto 取得
	 * InstanceType.SESSION
	 * @return HMML共通データ Dto
	 */
	public HmmlDataDto getHmmlDataDto() {
		return this.hmmlDataDto;
	}

	/**
	 * HMML共通データ Dto 設定
	 * InstanceType.SESSION
	 * @param kokyakuLoginDto HMML共通データ Dto
	 */
	public void setHmmlDataDto(HmmlDataDto hmmlDataDto) {
		this.hmmlDataDto = hmmlDataDto;
	}

	/**
	 * URLパラメータを生成
	 * @return パラメータ文字列
	 */
	protected String getUrlParam() {

		StringBuilder urlParam = new StringBuilder();
		urlParam.append("?sCompanyCd=");
		urlParam.append(this.sCompanyCd);
		urlParam.append("&sOfficeCd=");
		urlParam.append(this.sOfficeCd);
		urlParam.append("&logoutStatus=");
		urlParam.append(this.logoutStatus);

		return urlParam.toString();
	}

	/**
	 * URLパラメータを生成（LiveMembersアプリ用）
	 * @return パラメータ文字列
	 */
	protected String getUrlParamForApp() {

		StringBuilder urlParam = new StringBuilder();
		urlParam.append("?sCompanyCd=");
		urlParam.append(this.sCompanyCd);
		urlParam.append("&sKokyakuCd=");
		urlParam.append(this.sKokyakuCd);
		if(this.sOfficeCd != null){
			urlParam.append("&sOfficeCd=");
			urlParam.append(this.sOfficeCd);
		}

		return urlParam.toString();
	}

	/**
	 * allMessagesの表示/非表示スタイルを取得
	 * @return スタイル文字列
	 */
	public String getallMessagesDispStyle(){

		if(this.hasMessages) {
			return "";		// 表示
		} else {
			return "display:none;";	// 非表示
		}
	}

	/**
	 * PC版 LiveMembers画面デザインを変更する会社対応フラグを設定
	 */
	protected void JudgmentCustomizeCompany() {

		// PC版 LiveMembers画面デザインを変更する会社コード取得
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
	}

	/**
	 * 予約受付カスタマイズ(OMG)判定を設定
	 * @return
	 */
	public boolean isCustomizeOMG() {
		String hmmlCustomizeOMG =
			this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMML_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeOMG)) {
			return true;
		}
		//return true;
		return false;
	}

	/**
	 * 予約受付カスタマイズ(ホットヨガ)判定
	 * @return
	 */
	public boolean isCustomizeHotyoga() {

		String hmmlCustomizeHotyoga =
			this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMML_CUSTOMIZE_HOTYOGA);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeHotyoga)) {
			return true;
		}

		return false;
	}

	/**
	 * LiveMembers 予約確認画面 要望欄非表示
	 * @return
	 */
	public boolean isRsvBikouDisabled() {

		String val =
			this.hmCommonLogic.getStrParam(this.sCompanyCd, null, "livemembers.rsv_bikou.disabled");

		if ("on".equals(val)) {
			return true;
		}

		return false;
	}


	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit(){
		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.sessionCompanyCd, null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}

	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){
		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.sessionCompanyCd, null, "defalt.page.limit");
		return integerParam.intValue();
	}

	/**
	 * WEB版のクラスをアプリ版クラスに置き換える
	 * @param webClass
	 * @return
	 */
	protected static Class<? extends HmmlPage> webClassToLmappClass(Class<? extends HmmlPage> webClass){

		if(webClass == null)return null;

		if(Hmml01000Page.class.equals(webClass)){
			return Hmml03000Page.class;
		}else if(Hmml01001Page.class.equals(webClass)){
			return Hmml03001Page.class;
		}else if(Hmml01002Page.class.equals(webClass)){
			return Hmml03002Page.class;
		}else if(Hmml01003Page.class.equals(webClass)){
			return Hmml03003Page.class;
		}else if(Hmml01004Page.class.equals(webClass)){
			return Hmml03004Page.class;
		}else if(Hmml01005Page.class.equals(webClass)){
			return Hmml03005Page.class;
		}else if(Hmml01006Page.class.equals(webClass)){
			return Hmml03006Page.class;
		}else if(Hmml01015Page.class.equals(webClass)){
			return Hmml03015Page.class;
		}else if(Hmml01016Page.class.equals(webClass)){
			return Hmml03016Page.class;
		}else if(Hmml01030Page.class.equals(webClass)){
			return Hmml03030Page.class;
		}else if(Hmml01090Page.class.equals(webClass)){
			return Hmml03090Page.class;
		}else if(Hmml00000Page.class.equals(webClass)){
			return Hmml02000Page.class;
		}

		return webClass;
	}

	/**
	 * LiveMembersアプリ用 必要項目の設定等を行う
	 * @param officeFlag
	 * @param hmmlLogic
	 * @throws IOException
	 */
	protected void lmappSetSessionStatus(boolean officeFlag, HmmlAppLogic hmmlAppLogic) throws IOException{

		if(this.sKokyakuCd == null){
			this.sKokyakuCd = (Integer)this.session.getAttribute(SESSION_KOKYAKU_CD_NAME);
		}
		if(this.sCompanyCd == null){
			this.sCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
		}
		if(officeFlag){
			if(this.sOfficeCd == null){
				this.sOfficeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
			}
		}

		//タイムアウト対策（SubapplicationScopeの内容でセッション情報に書き込む）
		if(this.sKokyakuCd != null){
			this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);
		}
		if(this.sCompanyCd != null){
			this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);
		}
		if(officeFlag){
			if(this.sOfficeCd != null){
				this.session.setAttribute(SESSION_OFFICE_CD_NAME, this.sOfficeCd);
			}
		}

		this.pointActiveFlg = hmmlAppLogic.getPointActiveFlg(this.sCompanyCd);

		this.logoutStatus = (Boolean)this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == this.logoutStatus )
			this.logoutStatus = true;
		if(false == this.logoutStatus) {
			this.appCommonKyaName = this.kokyakuLoginDto.getKyaName();
			this.appCommonKyaNameSei = this.kokyakuLoginDto.getKyaNameSei();
			Integer tmpVal = this.kokyakuLoginDto.getKyaPoint();
			if(null == tmpVal)
				this.appCommonKyaPoint = "0";
			else {
				NumberFormat format = NumberFormat.getNumberInstance();
				this.appCommonKyaPoint = format.format(this.kokyakuLoginDto.getKyaPoint());
			}
		}

		if(officeFlag){
			OfficeDto office = hmmlAppLogic.getOffice(this.sCompanyCd, this.sOfficeCd);
			if (office != null) {
				this.appCommonOfName = office.getOfName();
				this.appCommonOfKname = office.getOfKname();
				this.appCommonExistOfficeLogoImage =
						GrFile.isExistFile(
								this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
								HmConst.COMPANY_FOLDER_NAME +
								File.separator +
								this.sCompanyCd +
								File.separator +
								HmConst.OFFICE_FOLDER_NAME +
								File.separator +
								this.sOfficeCd +
								File.separator +
								HmConst.OFFICE_LOGO_FOLDER_NAME +
								File.separator +
								office.getOfficeLogoImage());
				if(this.appCommonExistOfficeLogoImage){
					String path =
							HmConst.COMPANY_FOLDER_NAME +
							"/" +
							this.sCompanyCd +
							"/" +
							HmConst.OFFICE_FOLDER_NAME +
							"/" +
							this.sOfficeCd +
							"/" +
							HmConst.OFFICE_LOGO_FOLDER_NAME +
							"/" +
							office.getOfficeLogoImage();
					this.appCommonOfficeLogoImagePath =
//							this.hmCommonLogic.getViewUrl() + "hmml/hmml009/hmml00900.html?dataPath=" + path + "&newwindow=true";
							this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + "/" + path;
				}else{
					this.appCommonOfficeLogoImagePath = null;
				}
			}
		}

	}

	/**
	 * LiveMembersアプリ用 必要項目の復元を行う
	 */
	protected void lmappSessionStatusRecovery(){
		Integer kokyakuCd = (Integer)this.session.getAttribute(SESSION_KOKYAKU_CD_NAME);
		if(kokyakuCd == null && this.sKokyakuCd != null){
			this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);
		}
		Integer companyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
		if(companyCd == null && this.sCompanyCd != null){
			this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);
		}
		Integer officeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
		if(officeCd == null && this.sOfficeCd != null){
			this.session.setAttribute(SESSION_OFFICE_CD_NAME, this.sOfficeCd);
		}
	}

	/**
	 * LiveMembersアプリ用 店舗ロゴ
	 * @return
	 */
	public String getAppCommonOfficeLogoImageImgSrc(){
		return this.appCommonOfficeLogoImagePath;
	}

	/**
	 * 会員ランクカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeMemberRank() {

		String customizeMemberRank =
			this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.CUSTOMIZE_MEMBER_RANK);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeMemberRank)) {
			return true;
		}

		return false;
	}

	/**
	 * カスタマイズ時にかけるクラス
	 * @return
	 */
	public String getCustomizeprojectStyleClass() {
		if(this.isCustomizeOMG()) {
			return "customizeproject_omg";
		}
		return "";
	}

	/**
	 * sCompanyCdとsOfficeCdのチェック
	 * @return
	 */
	public boolean isCheckCompanyCdOfficeCd() {
		if(this.sCompanyCd == null || this.sOfficeCd == null) {
			//sCompanyCdとsOfficeCdが入っていない場合はNG
			return false;
		}

		KokyakuLoginDto kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY);
		if(kokyakuLoginDto != null) {
			if(!this.sCompanyCd.equals(kokyakuLoginDto.getCompanyCd())) {
				//会社コードが違う場合はログアウト処理
				this.session.setAttribute( HmConst.LOGOUT_STATUS, true );
				this.logoutStatus = true;
				this.clearKokyakuLoginDto();
				this.clearHmmlDataDto();
				return false;
			}
		}

		if(!this.sCompanyCd.equals(this.hmmlDataDto.getCompanyCd()) || !this.sOfficeCd.equals(this.hmmlDataDto.getOfficeCd())) {
			return false;
		}

		return true;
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
	 * ユーザエージェントを返す
	 * @param allLength
	 * 		   false:100文字目までを返す
	 * 　　　　true :全lengthで返す
	 * @return
	 */
	protected String getUserAgent( final boolean allLength ){
		String agent = request.getHeader("user-agent");

		if (!GrStr.isBlank(agent)) {

			if( true == allLength ) {
				return agent;
			} else {
				if (agent.length() > 100) {
					return agent.substring(0, 100);
				} else {
					return agent;
				}
			}
		} else {
			return "";
		}
	}

	/**
	 * 他社レセコン連携の種別
	 *
	 * @param companyCd
	 * @return
	 */
	public String getOutsideRezeptCd(Integer companyCd) {
		CompanyDto companyDto = hmCommonLogic.companyDao.selectById(companyCd);
		if (companyDto != null) {
			return companyDto.getOutsideRezeptCd();
		} else {
			return null;
		}
	}

	/**
	 * LiveMembersアプリ マルチログイン対応
	 *  true:対応済
	 *  false:未対応
	 * @return
	 */
	public boolean isLmappMultiLogin() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_LMAPP_MULTI_LOGIN));
	}

	/**
	 * LiveMembers文言変更カスタマイズ 「担当」表記を「店舗」表記へ切替
	 * @return
	 */
	public boolean isShopMessageConvert() {

		if(HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.LM_CUSTOMIZE_SHOP_MESSAGE_CONVERT))){
			return true;
		} else {
			return false;
		}
	}

}
