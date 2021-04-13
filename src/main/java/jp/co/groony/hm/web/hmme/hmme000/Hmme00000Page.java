/**
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmme.hmme000;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.servlet.http.Cookie;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EcPropertyDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Logic.GoToPage;
import jp.co.groony.hm.web.hmme.hmme001.Hmme00100Page;
import jp.co.groony.hm.web.hmme.hmme001.Hmme00101Page;
import jp.co.groony.hm.web.hmme.hmme001.Hmme00114Page;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SQLRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.core.context.servlet.ServletFacesContextImpl;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.exception.DoubleSubmittedException;
import org.seasar.teeda.extension.exception.HtmlNotFoundRuntimeExcpetion;
import org.seasar.teeda.extension.exception.JspRuntimeException;


/**
 * PC用会員ページ － ログイン画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00000Page extends HmmePage {

	public transient KokyakuLoginDao kokyakuLoginDao;

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * ユーザ新規登録有効フラグ
	 */
	@PageScope
	public boolean ecpUserRegAbleFlg;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	@Required(target="doLogin")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doLogin")
	public String kyaMailAddress;

	/**
	 * パスワード
	 */
	@PageScope
	@Required(target="doLogin")
	public String kyaPassword;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00000Logic hmme00000Logic;


	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * メールアドレス
	 */
	@PageScope
	public boolean kyaMailAddressFlag;

	/**
	 * パスワード
	 */
	@PageScope
	public boolean kyaPasswordFlag;

	/**
	 * ECサイト用属性データDAO
	 */
	public EcPropertyDao ecPropertyDao;

	/**
	 * Exception
	 */
	@RedirectScope
	public Exception exception;
	/**
	 * エラーメッセージ表示関連
	 */
	private static final String SERVLET_NAME = "javax.faces.webapp.FacesServlet";
	public FacesContext context;
	@PageScope
	public String stackTrace;
	@PageScope
	public String stackTrace2;
	@PageScope
	public String errmes;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

		if (eCompanyCd == null) {
			eCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
		}
		if (eOfficeCd == null) {
			eOfficeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
		}

		//プレビュー変数
		if (this.previewLayoutFlg == null) {
			if ((Boolean)this.session.getAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME) != null) {
				this.previewLayoutFlg = (Boolean)this.session.getAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME);
			} else {
				this.previewLayoutFlg = false;
			}
		}
		if (this.previewLayoutNo == null) {
    		this.previewLayoutNo = (Integer)this.session.getAttribute(SESSION_PREVIEW_LAYOUT_NO_NAME);
		}
		if (this.previewLayoutTmpDir == null) {
    		this.previewLayoutTmpDir = (String)this.session.getAttribute(SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME);
		}
		if (this.previewLayoutCssFile == null) {
    		this.previewLayoutCssFile = (String)this.session.getAttribute(SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME);
		}
		if (this.previewLayoutUserCssFlg == null) {
    		this.previewLayoutUserCssFlg = (Boolean)this.session.getAttribute(SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME);
		}
		if (this.previewImageTmpDir == null) {
    		this.previewImageTmpDir = (String)this.session.getAttribute(SESSION_PREVIEW_IMAGE_TMP_DIR_NAME);
		}

		//会社コードが無ければクッキーから取得
		if (eCompanyCd == null) {
			String cookieVal = getCookieValue(COOKIE_COMPANY_CD);
			if (!GrStr.isBlank(cookieVal)) {
				eCompanyCd = Integer.valueOf(cookieVal);
			}
		}
		//店舗コードが無ければクッキーから取得
		if (eOfficeCd == null) {
			String cookieVal = getCookieValue(COOKIE_OFFICE_CD);
			if (!GrStr.isBlank(cookieVal)) {
				eOfficeCd = Integer.valueOf(cookieVal);
			}
		}

		if (this.previewLayoutFlg == null) {
			this.previewLayoutFlg = false;
		}

		if (eCompanyCd == null || eOfficeCd == null) {
			/*
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "見つかりません");
			return null;
			*/
			return Hmme00001Page.class;
		}

//    	//ECサイトの契約有無
//    	if (!hmme00000Logic.isEcSiteAble(eCompanyCd)) {
//    		/*
//			response.sendError(HttpServletResponse.SC_NOT_FOUND, "見つかりません");
//			return null;
//			*/
//			return Hmme00001Page.class;
//    	}

    	//ECサイトの契約有無
		if (! hmme00000Logic.isEcSiteAble(eCompanyCd, HmConst.SERVICE_CD_EC)) {

			return Hmme00001Page.class;
    	}

    	//ECサイト用店舗か否か
		if (!hmme00000Logic.isEcSiteOffice(eOfficeCd)) {
			/*
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "見つかりません");
			return null;
			*/
			//プレビュー以外
			if (!this.previewLayoutFlg) {
				return Hmme00001Page.class;
			}
		}

		officeName = hmme00000Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "ログイン│" + officeName;

    	//画像の取得
    	hmme00000Logic.setEcProperty(this);

    	//レイアウト番号を保持
   		this.session.setAttribute(SESSION_ECP_LAYOUT_NO_NAME, this.ecpLayoutNo);
   		//ユーザ登録cssファイルを保持
   		//this.session.setAttribute(SESSION_LAYOUT_USER_CSS_FILE, this.layoutUserCssFile);

    	//プレビュー変数の保持
    	if (this.previewLayoutFlg) {
    		this.session.setAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME, true);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_NO_NAME, this.previewLayoutNo);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME, this.previewLayoutTmpDir);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME, this.previewLayoutCssFile);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME, this.previewLayoutUserCssFlg);
    	} else {
    		this.session.setAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME, false);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_NO_NAME, null);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME, null);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME, null);
    		this.session.setAttribute(SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME, false);
    	}

    	//遷移先ページ判定
		ecpNotRegularCustomer = hmme00000Logic.isEcpNotRegularCustomer(eCompanyCd, eOfficeCd);
		session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER, ecpNotRegularCustomer);

		autoLoginOn = setAutoLoginOn();
		if(autoLoginOn) {
			return doLogin();
		}

//		Boolean logined = (Boolean) session.getAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED);
//    	logined = logined == null ? false : logined;
		Boolean logined = isEcLogined();

    	GoToPage gotoPage = hmme00000Logic.isGotoPage(ecpNotRegularCustomer, logined, this.getEcKokyakuLoginDto());
    	session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED, false);
    	if(gotoPage == GoToPage.TOP) {
    		session.setAttribute(SESSION_COMPANY_CD_NAME, eCompanyCd);
    		session.setAttribute(SESSION_OFFICE_CD_NAME, eOfficeCd);
    		return Hmme00101Page.class;
    	}

    	//ユーザ登録が有効か否か
    	ecpUserRegAbleFlg = hmme00000Logic.isEcpUserRegAble(eCompanyCd, eOfficeCd);
    	if (this.previewLayoutFlg) {
    		ecpUserRegAbleFlg = true;
    	}

    	if (this.session.getAttribute(SESSION_NOT_UNIQUE_MAIL_ADDRESS) != null) {
    		kyaMailAddress = (String)this.session.getAttribute(SESSION_NOT_UNIQUE_MAIL_ADDRESS);
    		this.session.setAttribute(SESSION_NOT_UNIQUE_MAIL_ADDRESS, null);

			// メールアドレス重複エラー
			FacesMessageUtil.addInfoMessage("Eapp5011");
    	}
		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() {

		FacesContext context = FacesContext.getCurrentInstance();

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		// 各画面項目のエラー判定
		// メールアドレス
		this.kyaMailAddressFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmme00000Form:kyaMailAddress");
		// パスワード
		this.kyaPasswordFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmme00000Form:kyaPassword");

		if(false == this.kyaMailAddressFlag && false == this.kyaPasswordFlag)
			this.hasMessages = FacesMessageUtil.hasMessages();
		else {
			// 入力項目エラーが存在する場合は非表示(エラーが発生しているはずがない)
			this.hasMessages = false;
		}

		if( null != this.exception ) {

    		//表示用エラーメッセージ
    		this.errmes = this.exception.getMessage();
    		this.stackTrace += hmCommonLogic.buildStackTrace( this.exception );
    		this.stackTrace2 = "<!-- \n";
    		this.stackTrace2 += hmCommonLogic.buildStackTrace2( this.exception );
    		this.stackTrace2 += " -->";

    		String errorMsgId = "Eapp0001";
    		if( true == NullPointerException.class.equals( this.exception.getClass() )
    				|| ( null != this.exception.getCause() && true == "java.lang.NullPointerException".equals( this.exception.getCause().toString() ) ) ) {
    			errorMsgId = "Eapp0033";
    //			} else if( null == this.hansokuUserDto ) {
    		} else if( null == this.ecKokyakuLoginDto || null == this.ecKokyakuLoginDto.getKokyakuCd() ) {
    			errorMsgId = "Eapp0033";
    			//エラーメッセージを表示
    			this.hasMessages = true;
    		} else if( true == DoubleSubmittedException.class.equals( this.exception.getClass() ) ) {
    			errorMsgId = "Eapp0036";
    		} else if( true == HtmlNotFoundRuntimeExcpetion.class.equals( this.exception.getClass() ) ) {
    			errorMsgId = "Eapp0039";
    		} else if( true == JspRuntimeException.class.equals( this.exception.getClass() ) ) {
    			return null;
    		} else if( true == SQLRuntimeException.class.equals( this.exception.getClass() ) ) {
    			if( 0 <= this.exception.getMessage().indexOf( "too many clients already" ) ) {
    				this.clearMessages();
    				errorMsgId = "Wapp0014" ;
    			}
    		}

    		this.clearMessages();
    		FacesMessageUtil.addInfoMessage( errorMsgId );
		}

		return null;
	}

	/**
	 * 各画面でエラー発生後にログイン画面に自動遷移する際、
	 * エラーの内容に関わらず、メッセージ文言を統一して出力する。
	 *
	 */
	protected void clearMessages() {

		try {

			ServletFacesContextImpl context = (ServletFacesContextImpl)this.facesContext;

			Field f = context.getClass().getDeclaredField( "messages" );
			f.setAccessible( true );
			List messages = (List)f.get( context );
			messages.clear();

			Field declaredField = context.getClass().getDeclaredField( "messageClientIds" );
			declaredField.setAccessible( true );
			List messageClientIds = (List)declaredField.get( context );
			messageClientIds.clear();
		} catch( Exception e ) {

		}
	}

	/**
	 * ログイン処理
	 * @return
	 */
	public Class<? extends HmmePage> doLogin() {

		KokyakuLoginDto kyaDto = null;

		//ユーザ確認
		try {
			kyaDto = this.hmme00000Logic.loginProc(this.eCompanyCd, this.kyaMailAddress, this.kyaPassword);
		} catch(SRuntimeException e) {
			FacesMessageUtil.addInfoMessage(e.getMessageCode());
			return null;
		}

    	//ログイン処理
    	this.userLogin(kyaDto);

		// 次回オートログイン有効設定
		this.hmme00000Logic.insertEcSessionManagementForDB(kyaDto, this);
		this.hmme00000Logic.setEcSessionManagementForCookie(this);

		//トップへ
		return Hmme00101Page.class;
	}

	/**
	 * パスワードを忘れた方
	 * @return
	 */
	public Class<?> doHmme00100() {

		if (eCompanyCd != null) {
    		this.session.setAttribute(SESSION_COMPANY_CD_NAME, eCompanyCd);
		}
		if (eOfficeCd != null) {
			this.session.setAttribute(SESSION_OFFICE_CD_NAME, eOfficeCd);
		}

		return Hmme00100Page.class;
	}

	/**
	 * ユーザ登録
	 * @return
	 */
	public Class<?> doHmme00114() {

		if (eCompanyCd != null) {
    		this.session.setAttribute(SESSION_COMPANY_CD_NAME, eCompanyCd);
		}
		if (eOfficeCd != null) {
			this.session.setAttribute(SESSION_OFFICE_CD_NAME, eOfficeCd);
		}

		return Hmme00114Page.class;
	}


	/**
	 * cookie取得
	 *
	 */
	private String getCookieValue(String key) {

		Cookie[] cookies = this.request.getCookies();
		// 目的のクッキーを保存するためのクッキーオブジェクト
	    if( null != cookies ) {
	    	for(int i=0; i<cookies.length; i++ ) {
	    		if( true == cookies[i].getName().equals( key ) ) {
	    			// 該当するクッキーを取得
	    			return cookies[i].getValue();
		        }
	    	}
	    }
	    return null;
	}
	/**
	 * オートログインの判定を行う
	 * @return
	 */
	private boolean setAutoLoginOn() {
		String ec_session_id = getCookieValue(COOKIE_SESSION_MANAGEMENT);
		return this.hmme00000Logic.setAutoLoginOn(this, ec_session_id);
	}
}

