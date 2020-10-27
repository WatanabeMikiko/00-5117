/**
 *
 */
package jp.co.groony.hm.web.hmmk;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.validator.EmailValidator;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ページクラスのサブシステム階層スーパークラス
 * [Hmmkサブシステム]
 * @author fukuie
 *
 */
public abstract class HmmkPage extends HmPage {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	// hm.hm.properties PC LiveMembers画面デザインを変更する会社コードKEY
	public static final String HMMK_CUSTOMIZE_COMPANY_PROPKEY = "hmmk.customize.company";

	/**
	 * 販売促進ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	protected HansokuUserDto hansokuUserDto;

	/**
	 * モバイルログインユーザ
	 */
	protected KokyakuLoginDto kokyakuLoginDto;

	/**
	 * 会社コード(セッションタイムアウト用)
	 */
	@RedirectScope
	public Integer sessionCompanyCd;

	/**
	 * 顧客コード(セッションタイムアウト用)
	 */
	@RedirectScope
	public Integer sessionKokyakuCd;

	/**
	 * HttpSession
	 * @author shimajiri
	 */
	public HttpSession session;

	/**
	 * HttpServletResponse
	 * @author shimajiri
	 */
	public HttpServletResponse response;

	/**
	 * HttpServletRequest
	 * @author shimajiri
	 */
	public HttpServletRequest request;

	/**
	 * ログインフラグ
	 */
	@SubapplicationScope
	public boolean loginFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * ポイントシステム利用フラグ
	 */
	@PageScope
	public boolean pointActiveFlg;

	/**
	 * コンストラクタ
	 */
	public HmmkPage() {
		super();
	}

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * replaceUrlRedirectメソッドでリダイレクトするときに「true」になるフラグ
	 */
	@PageScope
	public boolean replaceUrlRedirectFlg = false;

	/**
	 *  Mobile LiveMembers画面デザインを変更する会社対応フラグ
	 */
	@PageScope
	public boolean customizeCompany;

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
	 * CMCカスタマイズフラグ
	 */
	@SubapplicationScope
	public boolean customizeCMCFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * URLにパラメータを追加
	 */
	protected void addUrlParam() {

		String reqURL = request.getRequestURL().toString();
		String paramCd = this.request.getQueryString();
		List<String> paramList = new ArrayList<String>();
		boolean redirectFlag = false;

		if (paramCd != null) {
			// パラメータを分ける
			String[] paramArr = paramCd.split("&");
			for (String param : paramArr) {
				paramList.add(param);
			}
		}

		if (paramCd != null && paramCd.indexOf("sessionCompanyCd=") == -1) {
			paramList.add("sessionCompanyCd=" + this.kokyakuLoginDto.getCompanyCd().toString());
			redirectFlag = true;
		}

		if (paramCd != null && paramCd.indexOf("sessionKokyakuCd=") == -1) {
			paramList.add("sessionKokyakuCd=" + this.kokyakuLoginDto.getKokyakuCd().toString());
			redirectFlag = true;
		}

		// auキャッシュ対策
		paramList.add("ts=" + GrDate.getSysDateTimeStr("yyyyMMddHHmmss"));

		// 「jsessionid」が付いていない場合は付与する。
		// 149行目の処理で「?」を付けるときに付与していたが2重で付くことがあるので別で付与するように変更しました。
		if (this.request.getRequestedSessionId() != null && reqURL.indexOf(";jsessionid=") == -1)
			reqURL += ";jsessionid=" + this.request.getRequestedSessionId();

		for (int i = 0; i < paramList.size(); i++) {
			String param = paramList.get(i);
			reqURL += (i == 0 ? "?" : "&") + param;
		}

		if (exception == null && redirectFlag) {
			try {
				response.sendRedirect(reqURL);
				this.facesContext.responseComplete();
			} catch (IOException e) {
				// TODO 自動生成された catch ブロック
				e.printStackTrace();
			}
		}
	}

	/**
	 * URLにパラメータを追加
	 * @throws IOException
	 *
	 */
	protected String getUrlParam() {

		return ";jsessionid=" + this.request.getRequestedSessionId() +
		"?sessionCompanyCd=" + this.kokyakuLoginDto.getCompanyCd() +
		"&sessionKokyakuCd=" + this.kokyakuLoginDto.getKokyakuCd() +
		"&ts=" + GrDate.getSysDateTimeStr("yyyyMMddHHmmss");
	}

	/**
	 * リクエストURLに「hm.webapp.root.https」が含まれていない場合は「true」を返します。
	 * 含まれている場合は「false」を返します。
	 * ただし、リクエストURLに「hm.webapp.root.https.ignore」が含まれている場合は「false」を返します。
	 * ※「hm.webapp.root.https」と「hm.webapp.root.https.ignore」は、hm.propertiesの値です。
	 * @throws IOException
	 */
	protected boolean isUrlRedirect() throws IOException {

		if (request.getRequestURL().indexOf(this.getHmWebappRootPropkeyHttpsIgnore()) != -1) {
			return false;
		}

		if (request.getRequestURL().indexOf(hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY_HTTPS)) == -1) {
			return true;
		}
		return false;
	}

	/**
	 * コンテキストパスの手前までを「hm.webapp.root.https」に置換えます。その後、リダイレクトします。
	 * ※「hm.webapp.root」と「hm.webapp.root.https」は、hm.propertiesの値です。
	 * @throws IOException
	 */
	protected void replaceUrlRedirect() throws IOException {
		String reqURL = request.getRequestURL().toString();
		reqURL = reqURL.replace(reqURL.substring(0, reqURL.indexOf(request.getContextPath())), hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY_HTTPS));

		// 「jsessionid」が付いていない場合は付与する。
		if (this.request.getRequestedSessionId() != null && reqURL.indexOf(";jsessionid=") == -1)
			reqURL += ";jsessionid=" + this.request.getRequestedSessionId();

		// URLにパラメータを追加する。
		if (this.request.getQueryString() != null) reqURL += "?" + this.request.getQueryString();

		// 「sessionCompanyCd」が付いていない場合に付与する。
		// セッションタイムアウトでログイン画面に戻るときにリダイレクトスコープに「sessionCompanyCd」を入れている。
		// リダイレクトスコープはreplaceUrlRedirectメソッドのリダイレクト先には引き継がれないのでURLのパラメータに追加する。
		if (reqURL.indexOf("sessionCompanyCd=") == -1 && this.sessionCompanyCd != null) {
			reqURL += (this.request.getQueryString() == null ? "?" : "&") + "sessionCompanyCd=" + this.sessionCompanyCd;
		}

		// 「sessionKokyakuCd」が付いていない場合に付与する。
		// セッションタイムアウトでログイン画面に戻るときにリダイレクトスコープに「sessionKokyakuCd」を入れている。
		// リダイレクトスコープはreplaceUrlRedirectメソッドのリダイレクト先には引き継がれないのでURLのパラメータに追加する。
		if (reqURL.indexOf("sessionKokyakuCd=") == -1 && this.sessionKokyakuCd != null) {
			reqURL += (this.request.getQueryString() == null ? "?" : "&") + "sessionKokyakuCd=" + this.sessionKokyakuCd;
		}

		response.sendRedirect(reqURL);
		facesContext.renderResponse();
		this.replaceUrlRedirectFlg = true;
	}

	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "defalt.page.limit");
		return integerParam.intValue();
	}

	public HansokuUserDto getHansokuUserDto() {
		return hansokuUserDto;
	}

	public void setHansokuUserDto(HansokuUserDto hansokuUserDto) {
		this.hansokuUserDto = hansokuUserDto;
	}

	public KokyakuLoginDto getKokyakuLoginDto() {
		return kokyakuLoginDto;
	}

	public void setKokyakuLoginDto(KokyakuLoginDto kokyakuLoginDto) {
		this.kokyakuLoginDto = kokyakuLoginDto;
	}

	public String getTs() {
		return GrDate.getSysDateTimeStr("yyyyMMddHHmmss");
	}

	/**
	 * 会社のロゴイメージパス取得
	 * 画像が無い時はNULL
	 * @param companyDto
	 * @return
	 */
	protected String getCompanyLogoImagePath(CompanyDto companyDto)throws IOException{
		//画像の存在チェック
		if(GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyDto.getCompanyCd() +
				File.separator +
				HmConst.COMPANY_LOGO_FOLDER_NAME +
				File.separator +
				companyDto.getCoLogoImage())){
			//ダウンロードパスを設定
			return
				HmConst.COMPANY_FOLDER_NAME +
				"/" +
				companyDto.getCompanyCd() +
				"/" +
				HmConst.COMPANY_LOGO_FOLDER_NAME +
				"/" +
				companyDto.getCoLogoImage();
		}else{
			return null;
		}
	}

	/**
	 * 店舗のロゴイメージパス取得
	 * 画像が無い時はNULL
	 * @param officeDto
	 * @return
	 */
	protected String getOfficeLogoImagePath(OfficeDto officeDto)throws IOException{
		if(null == officeDto){
			return null;
		}

		//画像の存在チェック
		if(GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				officeDto.getCompanyCd() +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				officeDto.getOfficeCd() +
				File.separator +
				HmConst.OFFICE_LOGO_FOLDER_NAME +
				File.separator +
				officeDto.getOfficeLogoImage())){
			//ダウンロードパスを設定
			return
				HmConst.COMPANY_FOLDER_NAME +
				"/" +
				officeDto.getCompanyCd() +
				"/" +
				HmConst.OFFICE_FOLDER_NAME +
				"/" +
				officeDto.getOfficeCd() +
				"/" +
				HmConst.OFFICE_LOGO_FOLDER_NAME +
				"/" +
				officeDto.getOfficeLogoImage();
		}else{
			return null;
		}
	}

	/**
	 * URL に Subjectを追加
	 * （ブックマークされた URL からアクセスされた場合への対処）
	 * @param sabject
	 * @param encode
	 */
	protected void addData(String sabject, String encode) {

		String reqURL = request.getRequestURL().toString();
		String paramCd = this.request.getQueryString();

		if (paramCd != null && paramCd.indexOf("sabject=") == -1) {
			try {
				if (sabject != null) {
					reqURL += "?sabject=" + URLEncoder.encode(sabject, encode);
				}
				response.sendRedirect(reqURL);
				this.facesContext.responseComplete();
			} catch (UnsupportedEncodingException uee) {
				uee.printStackTrace();
			} catch (IOException ioe) {
				ioe.printStackTrace();
			}
		}
	}

	/**
	 * Mobile LiveMembers画面デザインを変更する会社対応フラグを設定
	 */
	protected void JudgmentCustomizeCompany() {

		// Mobile LiveMembers画面デザインを変更する会社コード取得
		Integer customizeCompanyCd = null;
		try {
			customizeCompanyCd = this.hmProp.rPropInt(HmmkPage.HMMK_CUSTOMIZE_COMPANY_PROPKEY);
		} catch(Exception e) {
			customizeCompanyCd = null;
		}
		if(null != customizeCompanyCd && customizeCompanyCd.intValue() == this.sessionCompanyCd) {
			this.customizeCompany = true;	// デザイン変更対応
		} else {
			this.customizeCompany = false;	// デザイン変更なし
		}
	}

	/**
	 * 予約受付カスタマイズ(OMG)判定
	 * @return
	 */
	public boolean isCustomizeOMG() {

		Integer companyCd = null;

		if(null != this.kokyakuLoginDto && null != this.kokyakuLoginDto.getCompanyCd()) {
			companyCd = this.kokyakuLoginDto.getCompanyCd();
		} else {
			companyCd = this.sessionCompanyCd;
		}
		if(null != companyCd){
			String hmmkCustomizeOMG =
				this.hmCommonLogic.getStrParam( companyCd, null, HmConst.HMMK_CUSTOMIZE_OMG);

			if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeOMG)) {
				return true;
			}
		}

		return false;

	}

	/**
	 * 予約受付カスタマイズ(ホットヨガ)判定
	 * @return
	 */
	public boolean isCustomizeHotyoga() {

		String hmmkCustomizeHotyoga =
			this.hmCommonLogic.getStrParam(this.kokyakuLoginDto.getCompanyCd(), null, HmConst.HMMK_CUSTOMIZE_HOTYOGA);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeHotyoga)) {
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
			this.hmCommonLogic.getStrParam(this.kokyakuLoginDto.getCompanyCd(), null, "livemembers.rsv_bikou.disabled");

		if ("on".equals(val)) {
			return true;
		}

		return false;
	}

	/**
	 * メールアドレスのバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getRequiredEMailValidator(String target, int maximum, String pattern) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	EmailValidator emailValidator = new EmailValidator();
    	emailValidator.setTarget(target);
    	emailValidator.setPattern(pattern);
        chain.add(emailValidator);

        return chain;

	}

	/**
	 * 必須文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getRequiredStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

        if (0 < maximum) {
        	TLengthValidator tLengthValidator = new TLengthValidator();
        	tLengthValidator.setTarget(target);
        	tLengthValidator.setMaximum(maximum);
        	chain.add(tLengthValidator);
		}

        if (null != pattern) {
        	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
        	tRegularExpressionValidator.setTarget(target);
        	tRegularExpressionValidator.setMessageId(messageId);
        	tRegularExpressionValidator.setPattern(pattern);
        	chain.add(tRegularExpressionValidator);
		}

        return chain;

	}

	/**
	 * 文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	if (0 < maximum) {
    		TLengthValidator tLengthValidator = new TLengthValidator();
    		tLengthValidator.setTarget(target);
    		tLengthValidator.setMaximum(maximum);
    		chain.add(tLengthValidator);
		}

        if (null != pattern) {
        	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
        	tRegularExpressionValidator.setTarget(target);
        	if (messageId != null) {
        		tRegularExpressionValidator.setMessageId(messageId);
        	}
        	tRegularExpressionValidator.setPattern(pattern);
        	chain.add(tRegularExpressionValidator);
        }

        return chain;

	}

	/**
	 * メールアドレスのバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getNotRequiredEMailValidator(String target, int maximum, String pattern) {

		ValidatorChain chain = new ValidatorChain();

		TLengthValidator tLengthValidator = new TLengthValidator();
		tLengthValidator.setTarget(target);
		tLengthValidator.setMaximum(maximum);
		chain.add(tLengthValidator);

		EmailValidator emailValidator = new EmailValidator();
		emailValidator.setTarget(target);
		emailValidator.setPattern(pattern);
		chain.add(emailValidator);

		return chain;

	}

	/**
	 * 必須文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getNotRequiredStringValidator(String target, int maximum, String pattern, String messageId) {

		ValidatorChain chain = new ValidatorChain();

		if (0 < maximum) {
			TLengthValidator tLengthValidator = new TLengthValidator();
			tLengthValidator.setTarget(target);
			tLengthValidator.setMaximum(maximum);
			chain.add(tLengthValidator);
		}

		if (null != pattern) {
			TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
			tRegularExpressionValidator.setTarget(target);
			tRegularExpressionValidator.setMessageId(messageId);
			tRegularExpressionValidator.setPattern(pattern);
			chain.add(tRegularExpressionValidator);
		}

		return chain;

	}

	/**
	 * 文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getNotStringValidator(String target, int maximum, String pattern, String messageId) {

		ValidatorChain chain = new ValidatorChain();

		if (0 < maximum) {
			TLengthValidator tLengthValidator = new TLengthValidator();
			tLengthValidator.setTarget(target);
			tLengthValidator.setMaximum(maximum);
			chain.add(tLengthValidator);
		}

		if (null != pattern) {
			TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
			tRegularExpressionValidator.setTarget(target);
			if (messageId != null) {
				tRegularExpressionValidator.setMessageId(messageId);
			}
			tRegularExpressionValidator.setPattern(pattern);
			chain.add(tRegularExpressionValidator);
		}

		return chain;

	}

	/**
	 * 会員ランクカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeMemberRank() {

		Integer companyCd = null;

		if(null != this.kokyakuLoginDto && null != this.kokyakuLoginDto.getCompanyCd()) {
			companyCd = this.kokyakuLoginDto.getCompanyCd();
		} else {
			companyCd = this.sessionCompanyCd;
		}

		String customizeMemberRank =
			this.hmCommonLogic.getStrParam(companyCd, null, HmConst.CUSTOMIZE_MEMBER_RANK);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeMemberRank)) {
			return true;
		}

		return false;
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
}
