/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import java.lang.reflect.Field;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.servlet.http.Cookie;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.core.context.servlet.ServletFacesContextImpl;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.exception.DoubleSubmittedException;
import org.seasar.teeda.extension.exception.HtmlNotFoundRuntimeExcpetion;
import org.seasar.teeda.extension.exception.JspRuntimeException;

/**
 * HMMAログインPage
 * @author T.Anzawa
 *
 * 当クラスはグループウェアのwindowsアプリから
 * ブラウザを開いてPKにアクセスする際の入り口となるクラス。
 *
 */
public class Hmma00001Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * ログインID
	 */
	@Required
	@PageScope
	public String loginId;
	/**
	 * パスワード
	 */
	@Required
	@PageScope
	public String password;

	/**
	 * 自動ログイン
	 */
	@PageScope
	public boolean autoLogin;

	/**
	 * ログイン状態保持フラグ
	 */
	@PageScope
	public boolean saveLoginStatFlg;

	/**
	 * Exception
	 */
	public Exception exception;
	/**
	 * エラーメッセージ表示関連
	 */
	private static final String SERVLET_NAME = "javax.faces.webapp.FacesServlet";
	public FacesContext context;
	@SubapplicationScope
	public String stackTrace;
	@SubapplicationScope
	public String stackTrace2;
	@SubapplicationScope
	public String errmes;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00001Logic hmma00001Logic;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * ログイン情報TBL DAO
	 */
	public UserConnectionDao userConnectionDao;

	/**
	 * ログイン後に最初に開く機能画面ID
	 * HmmaSuperPageに引き渡すために保持
	 */
	@SubapplicationScope
	public String initPageId;

	/**
	 * [ログアウト]ボタン押下を示すフラグ
	 */
	@SubapplicationScope
	public boolean logoutFlg;

//	/**
//	 * session invalidate実行フラグ
//	 */
//	public boolean invalidateFlg;

	@PageScope
	public Integer pcCompanyCd;

	@PageScope
	public String pcLoginId;

	@PageScope
	public String pcPassword;

	@PageScope
	public String pcTarget;

	@PageScope
	public String pcMdNo;

	@PageScope
	public String pcMpaNo;

	@PageScope
	public String pcMpfNo;

	@PageScope
	public String pcMpfRowId;

	@PageScope
	public String pcMpfColId;

	@PageScope
	public String pcmMilDataUpdDate;

	@PageScope
	public String pcDispHtmlMail;

	@PageScope
	public String pcSmdFlg;

	@PageScope
	public String pcPageLimit01600;

	@PageScope
	public String pcPageNum01600;

	@PageScope
	public String pcNowDateTime;

	@PageScope
	public String pcDirectAccessFlg;

	/**
	 * ログイン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="initPageId")
	public String doLogin() {

		// 10/02/04 ootsubo
		// テストAPPサーバによる本番DBデータを使用しての操作は、
		// POS系の機能の確認の為のみにしたい為、
		// それ以外の会社ではログイン出来ないよう修正中。→時間がないので、保留。
//		try {
//			HmProp hmProp = new HmProp();
//			String webappRoot = hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);
//			if( true == "https://192.168.2.224/hm-pcsv/".equals( webappRoot ) ) {
//
//			}
//		} catch( Exception e ) {
//
//		}

		if (this.companyCd == null &&
				(this.hansokuUserDto == null || this.hansokuUserDto.getCompanyCd() == null)) {
   			throw new SRuntimeException("Eapp0031");
		}
		if (this.companyCd == null &&
				(this.hansokuUserDto != null && this.hansokuUserDto.getCompanyCd() != null)) {
			this.companyCd = this.hansokuUserDto.getCompanyCd();
		}

		//ログイン処理　※ログイン不可の場合、SRuntimeExceptionをスローしてきます。
		HansokuUserDto huDto = null;
		try{
			huDto = this.hmma00001Logic.loginProc(this.companyCd, this.loginId, this.password);
		}catch(SRuntimeException e){
			FacesMessageUtil.addInfoMessage(e.getMessageCode());
			return null;
		}

		//販売促進ユーザ情報をセッションスコープのメンバに設定
		this.hansokuUserDto.setCompanyCd(huDto.getCompanyCd());
		this.hansokuUserDto.setHaUserId(huDto.getHaUserId());
		this.hansokuUserDto.setHaUserName(huDto.getHaUserName());
		this.hansokuUserDto.setHaPass(huDto.getHaPass());
		this.hansokuUserDto.setHaUserMail(huDto.getHaUserMail());
		this.hansokuUserDto.setHaUserImage(huDto.getHaUserImage());
		this.hansokuUserDto.setHaUserBikou(huDto.getHaUserBikou());
		this.hansokuUserDto.setRoleKbn(huDto.getRoleKbn());
		this.hansokuUserDto.setInitServiceCd(huDto.getInitServiceCd());
		this.hansokuUserDto.setInitPartId(huDto.getInitPartId());
		this.hansokuUserDto.setInitKokyakuYoutoKbn(huDto.getInitKokyakuYoutoKbn());
		this.hansokuUserDto.setRegUser(huDto.getRegUser());
		this.hansokuUserDto.setRegDate(huDto.getRegDate());
		this.hansokuUserDto.setUpdUser(huDto.getUpdUser());
		this.hansokuUserDto.setTimestamp(huDto.getTimestamp());
		this.hansokuUserDto.setInitMailApp( huDto.getInitMailApp() );
		this.hansokuUserDto.setInitMailFolder( huDto.getInitMailFolder() );
		this.hansokuUserDto.setGroonyAdminFlg( false );
		this.hansokuUserDto.setHaPassUpdDate(huDto.getHaPassUpdDate());
		this.hansokuUserDto.setHaAdminUserFlg(huDto.isHaAdminUserFlg());
		this.hansokuUserDto.setHaUserDataDir( huDto.getHaUserDataDir() );
		this.hansokuUserDto.setTenpoGroupNo( huDto.getTenpoGroupNo() );
		if (!hmCommonLogic.isReadOnlySite()) {
			this.hansokuUserDto.setHaLoginInfoCookieStr( huDto.getHaLoginInfoCookieStr() );
		}
		this.hansokuUserDto.setHaTodoTakeOverKbn( huDto.getHaTodoTakeOverKbn() );
		this.hansokuUserDto.setHaTodoAlertTime( huDto.getHaTodoAlertTime() );
		this.hansokuUserDto.setHaTodoTakeoverConfirmDate( huDto.getHaTodoTakeoverConfirmDate() );

		//ログイン後表示画面の取得
		String initPage = null;
		if (GrStr.nullChanged(this.pcTarget,"") != "") {
//			if (this.pcTarget.equals("05200")) {
//				initPage = "hmma_hmma052_hmma05200";
//			}
			initPage = this.pcTarget;
		} else {
			if(GrStr.isBlank(this.hansokuUserDto.getInitPartId())){
				//権限のある画面で画面IDが最少のものを取得
				RolePageMappingDto pageDto = hmma00001Logic.getDefaultUserPage(this.loginId, this.companyCd);
				if (pageDto != null) {
					initPage = pageDto.getPageId();
				} else {
	    			//権限が一つもない場合は顧客検索に遷移し権限エラーにする
	    			initPage = "hmma_hmma017_hmma01700";
				}
			}else{
				initPage = this.hansokuUserDto.getInitPartId();
			}

		}
		//初期表示画面未設定の場合
		if(GrStr.isBlank(initPage)){
			//メッセージを設定
			throw new SRuntimeException("Eapp0012");
		}

		this.initPageId = initPage;

		// 10/02/03 ootsubo
		// クライアントにログイン情報をクッキーとして保存する。
		this.addCookie();
		this.addLoginInfoCookie();

		String jmMailDirectAccess = (String)this.session.getAttribute( HmConst.HMMA_JM_MAIL_DIRECT_ACCSESS_URL );
		if( false == GrStr.isBlank( jmMailDirectAccess ) ) {
			this.session.setAttribute( HmConst.HMMA_JM_MAIL_DIRECT_ACCSESS_URL, null );
			return jmMailDirectAccess;
		}

		this.session.setAttribute( "LOGOUT_STATUS", false );

		// 10/04/23 ootsubo
		// ログイン時、ヘッダメニューの表示も再設定する為、
		// セッションで保持するメニュー情報を初期化する。
		this.session.setAttribute( HmConst.SESSION_DEFAULT_APP_MENU_KEY, null );
//		this.session.setAttribute( HmConst.SESSION_ETC_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_SALES_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_GROUP_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_POS_APP_MENU_KEY, null );

		// ログイン日時登録（ログインボタンが押下された場合のみ。）
		try {
			if( false == this.autoLogin ) {
				this.insertUserConnection();
			}
		} catch( Exception e ) {

		}

		return initPage;
	}

	/**
	 * ログイン日時登録
	 * 最新10件分のみを保持。
	 * 過去10件以前の情報は日時バッチによって削除する。
	 */
	private void insertUserConnection() {

		// 登録
		UserConnectionDto userConnectionDto = new UserConnectionDto();
		userConnectionDto.setCompanyCd( this.hansokuUserDto.getCompanyCd() );
		userConnectionDto.setLoginDate( GrDate.getSysTimestamp() );
		userConnectionDto.setHaUserId( this.hansokuUserDto.getHaUserId() );
		userConnectionDto.setUserAgent( this.request.getHeader( "user-agent" ) );
		this.userConnectionDao.insert( userConnectionDto );
	}

	/**
	 * 初期処理
	 * ※画面を最初に表示したとき、セッションからログイン者情報をremoveする。
	 * @return
	 */
	public String initialize() throws Exception {

		// cookieからログイン状態保持有無のチェックボックスの値を取得
		this.getCookieLoginSaveCheckFlg();

		// 10/02/03 ootsubo
		// クライアントからログイン情報に関するcookieが送られてきた場合、
		// 各ユーザの初期表示画面に遷移させるよう修正。
		// 何らかの例外でcookie取得に失敗した場合は、落とさず通常のログイン操作を行わせる。
		// ※セッションタイムアウトの場合のみ！！
//		if( ( null == this.exception && false == this.logoutFlg )
//				|| ( null != this.exception && true == HmmaSessionTimeoutException.class.equals( this.exception.getClass() ) ) ) {
		if( ( null == this.exception && false == this.logoutFlg )
				|| ( null != this.exception && ( null == this.hansokuUserDto || null == this.hansokuUserDto.getHaUserId() ) ) ) {
			try {
				this.getCookieLoginInfo();
			} catch( Exception e ) {
				this.autoLogin = false;
			}
		} else if( true == this.logoutFlg ) {

			this.autoLogin = false;
			// cookieの情報を削除
			if (!hmCommonLogic.isReadOnlySite()) {
				this.hmma00001Logic.hansokuUserDao.updateCookieSaveInfoByHaUserId(
						null,
						this.hansokuUserDto.getCompanyCd(),
						this.hansokuUserDto.getHaUserId() );
			} else {
				((UserConnectionDao) this.hmma00001Logic.hansokuUserDao).updateCookieSaveInfoByHaUserId(
						null,
						this.hansokuUserDto.getCompanyCd(),
						this.hansokuUserDto.getHaUserId() );
			}

		}
		this.logoutFlg = false;

		// 10/04/30 ootsubo cookieから会社コードを取得し、セッションに保持する。(セッション切れの場合のみ)
		if( null == this.companyCd ) {
			Cookie[] cookies = this.request.getCookies();
			Integer cookieCompanyCd = null;
		    // 目的のクッキーを保存するためのクッキーオブジェクト
		    if( null != cookies ) {
		    	for(int i=0; i<cookies.length; i++ ) {
		    		if( true == cookies[i].getName().equals( HmConst.POWERK_COMPANY_INFO ) ) {
		    			// 該当するクッキーを取得
		    			cookieCompanyCd = Integer.valueOf( cookies[i].getValue() );
		    			break;
			        }
		    	}
		    }
		    if( null != cookieCompanyCd ) {
		    	this.companyCd = cookieCompanyCd;
		    }
		}

		//自動ログインフラグがある場合はログイン処理の実行
		/**
		if (this.autoLogin) {
			return this.doLogin();
		} else {
			//セッションにあるユーザ情報を削除
			this.clearHansokuUserDto();
		}
		**/


		// パラメーターを変数に格納
		this.companyCd = this.pcCompanyCd;
		this.loginId = this.pcLoginId;
		this.password = this.pcPassword;


		return this.doLogin();
	}

	/**
	 * クライアントのブラウザにcookieを保存する。
	 * （[ログイン状態を保持する]チェックボックスの状態と会社コード）
	 */
	private void addCookie() {

		try {

			Cookie cookie =
		    	new Cookie( HmConst.POWERK_LOGIN_CHECK, String.valueOf( this.saveLoginStatFlg ) );
		    // クッキーの有効期間を設定(秒単位で指定)
			Integer termSecond = 60 * 60 * 24 * 3650;//315360000 10year
		    cookie.setMaxAge( termSecond );

		    // ドメイン設定
		    String domain = this.hmCommonLogic.getStrParam( null, null, "cookie_domain" );
		    if( false == GrStr.isBlank( domain ) ) {
		    	cookie.setDomain( domain );
		    }

		    // 暗号化された通信時のみcookieを使用するかどうかの設定
		    if( true == "true".equals( this.hmCommonLogic.getStrParam( null, null, "cookie_secure_flg" ) ) ) {
		    	cookie.setSecure( true );
		    } else {
		    	cookie.setSecure( false );
		    }

		    // パスの設定
		    cookie.setPath( "/" );

		    // クッキーを発行
		    this.response.addCookie( cookie );

		    // 10/04/30 ootsubo 会社コードをcookieに保持する
		    Cookie cookieCompanyCd =
		    	new Cookie( HmConst.POWERK_COMPANY_INFO, this.companyCd.toString() );
		    cookieCompanyCd.setMaxAge( termSecond );
		    // パスの設定
		    cookieCompanyCd.setPath( "/" );
		    // クッキーを発行
		    this.response.addCookie( cookieCompanyCd );

		} catch( Exception e ) {

		}
	}

	/**
	 * クライアントのブラウザにcookieを保存する。
	 * （ユーザ情報を引き当てる文字列）
	 */
	private void addLoginInfoCookie() {

		try {
			String randomStr = null;

			while( true ) {

				randomStr = GrStr.getRandomStr( 25, 25 );
				HansokuUserDto haUserDto =
					this.hansokuUserDao.selectByCookieSaveInfo( randomStr );
				if( null == haUserDto ) {
					break;
				}
			}

			Cookie cookie = new Cookie( HmConst.POWERK_LOGIN_INFO, randomStr );

		    // クッキーの有効期間を設定(秒単位で指定)
			Integer termSecond = this.hmCommonLogic.getIntegerParam( null, null, "cookie_save_term" );
			if( null == termSecond || 0 >= termSecond ) {
				termSecond = 60 * 60 * 2;//7200 2h
			}
		    cookie.setMaxAge( termSecond );
		    // ドメイン設定
		    String domain = this.hmCommonLogic.getStrParam( null, null, "cookie_domain" );
		    if( false == GrStr.isBlank( domain ) ) {
		    	cookie.setDomain( domain );
		    }
		    // 暗号化された通信時のみcookieを使用するかどうかの設定
		    if( true == "true".equals( this.hmCommonLogic.getStrParam( null, null, "cookie_secure_flg" ) ) ) {
		    	cookie.setSecure( true );
		    } else {
		    	cookie.setSecure( false );
		    }

		    // パスの設定
		    cookie.setPath( "/" );

		    // クッキーを発行
		    this.response.addCookie( cookie );

		    // 販促ユーザテーブル更新
		    if (!hmCommonLogic.isReadOnlySite()) {
			    this.hansokuUserDao.updateCookieSaveInfoByHaUserId(
			    		randomStr,
			    		this.hansokuUserDto.getCompanyCd(),
			    		this.hansokuUserDto.getHaUserId() );
		    } else {
			    ((UserConnectionDao) this.hansokuUserDao).updateCookieSaveInfoByHaUserId(
			    		randomStr,
			    		this.hansokuUserDto.getCompanyCd(),
			    		this.hansokuUserDto.getHaUserId() );
		    }

		} catch( Exception e ) {
		}
	}

	/**
	 * クライアントのブラウザに保存されているcookieを取得
	 * (ログイン状態保持チェックボックスのフラグ)
	 */
	private void getCookieLoginSaveCheckFlg() {

		Cookie[] cookies = this.request.getCookies();
		boolean loginInfo = false;
	    // 目的のクッキーを保存するためのクッキーオブジェクト
	    if( null != cookies ) {
	    	for(int i=0; i<cookies.length; i++ ) {

	    		if( true == cookies[i].getName().equals( HmConst.POWERK_LOGIN_CHECK ) ) {
		          // 該当するクッキーを取得
		        	loginInfo = Boolean.valueOf( cookies[i].getValue() );
		        	break;
		        }
	    	}
	    }

	    this.saveLoginStatFlg = loginInfo;
	}

	/**
	 * クライアントのブラウザに保存されているcookieを取得
	 * 10/02/03 ootsubo
	 */
	private void getCookieLoginInfo() {

		Cookie[] cookies = this.request.getCookies();
		String loginInfo = null;
	    // 目的のクッキーを保存するためのクッキーオブジェクト
	    if( null != cookies ) {
	    	for(int i=0; i<cookies.length; i++ ) {
		        // 名前が"message"のクッキーかどうかチェック
		        if( true == cookies[i].getName().equals( HmConst.POWERK_LOGIN_INFO ) ) {
		          // 該当するクッキーを取得
		        	loginInfo = cookies[i].getValue();
		        	break;
		        }
	    	}
	    }

	    if( null != loginInfo ) {

	    	HansokuUserDto haUserDto = this.hmma00001Logic.getAutoLoginHaUser( loginInfo );

	    	if( null != haUserDto ) {
	    		this.companyCd = haUserDto.getCompanyCd();
	    		this.loginId = haUserDto.getHaUserId();
	    		this.password = haUserDto.getHaPass();
	    		this.autoLogin = true;
	    	} else {
	    		this.loginId = null;
				this.password = null;
				this.autoLogin = false;
	    	}
	    }
	}

	/**
	 * セッションにあるユーザ情報を削除
	 */
	@RemoveSession(name={"HMMA_LOGIN_USER_SESSION_KEY"})
	public void clearHansokuUserDto() {

		if( null != this.hansokuUserDto ) {
			// cookie情報削除
			if (!hmCommonLogic.isReadOnlySite()) {
				this.hmma00001Logic.updateHaUserAutoLoginData( null, this.hansokuUserDto.getHaLoginInfoCookieStr() );
			} else {
				UserConnectionDto userConnectionDto = this.userConnectionDao.selectByCookieSaveInfo( companyCd, this.hansokuUserDto.getHaUserId() );
				this.hmma00001Logic.updateHaUserAutoLoginData( null, userConnectionDto.getHaLoginInfoCookieStr() );
			}
		}

//		this.session.removeAttribute( HmConst.HMMA_LOGIN_USER_SESSION_KEY );
//		this.session.invalidate();
//		this.session = null;
		this.hansokuUserDto = null;
		this.session.setAttribute( "LOGOUT_STATUS", true );
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public String prerender() {

//		//たまに取れないときがあるのでセッションオブジェクトの再設定
//		this.setSessionObjects();

		if( null != this.exception ) {
			//表示用エラーメッセージ
			this.errmes = this.exception.getMessage();
			this.stackTrace += this.buildStackTrace( this.exception );
			this.stackTrace2 = "<!-- \n";
			this.stackTrace2 += this.buildStackTrace2( this.exception );
			this.stackTrace2 += " -->";

			String errorMsgId = "Eapp0001";
			if( true == "画面権限がありません。".equals( this.exception.getMessage() ) ) {
				errorMsgId = "Eapp0034";
			} else if( true == NullPointerException.class.equals( this.exception.getClass() )
					|| ( null != this.exception.getCause() && true == "java.lang.NullPointerException".equals( this.exception.getCause().toString() ) ) ) {
				errorMsgId = "Eapp0033";
			//} else if( true == HmmaSessionTimeoutException.class.equals( this.exception.getClass() ) ) {
			} else if( null == this.hansokuUserDto || null == this.hansokuUserDto.getHaUserId() ) {
				errorMsgId = "Eapp0031";
			} else if( true == DoubleSubmittedException.class.equals( this.exception.getClass() ) ) {
				errorMsgId = "Eapp0036";
			} else if( true == HtmlNotFoundRuntimeExcpetion.class.equals( this.exception.getClass() ) ) {
				errorMsgId = "Eapp0039";
			}  else if( true == JspRuntimeException.class.equals( this.exception.getClass() ) ) {
				return null;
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
	 * エラー内容格納
	 * 画面に表示
	 * @param t
	 * @return
	 */
	private String buildStackTrace(Throwable t) {
		if (t == null) {
			return "";
		}
		final StringBuffer buf = new StringBuffer();
		buf.append("<div style=\"font-size: x-small;"
				+ " font-family: monospace;\">");

		Throwable current = t;
		do {
			buf.append("<span style=\"color: red;\">");
			buf.append(current.toString());
			buf.append("</span><br/>");
			final StackTraceElement[] traces = current.getStackTrace();
			for (int i = 0; i < traces.length; i++) {
				final StackTraceElement elm = traces[i];
				if (elm.getClassName().startsWith(SERVLET_NAME)) {
					// Servlet ���O�͕s�v
					break;
				}
				buf.append("&nbsp;&nbsp;at ");
				buf.append(elm.getClassName());
				buf.append("#");
				buf.append(elm.getMethodName());
				buf.append(" (");
				buf.append(elm.getFileName());
				buf.append(lineString(elm.getLineNumber()));
				buf.append(")<br/>");
			}
			buf.append("<br/>");
		} while ((current = current.getCause()) != null);
		buf.append("</div>");

		return buf.toString();
	}

	/**
	 * エラー内容格納
	 * 画面非表示(html内にコメントとして表示)
	 * @param t
	 * @return
	 */
	private String buildStackTrace2(Throwable t) {
		if (t == null) {
			return "";
		}
		final StringBuffer buf = new StringBuffer();

		Throwable current = t;
		do {
			buf.append(current.toString());
			buf.append("\n");
			final StackTraceElement[] traces = current.getStackTrace();
			for (int i = 0; i < traces.length; i++) {
				final StackTraceElement elm = traces[i];
				if (elm.getClassName().startsWith(SERVLET_NAME)) {
					// Servlet
					break;
				}
				buf.append("  at ");
				buf.append(elm.getClassName());
				buf.append("#");
				buf.append(elm.getMethodName());
				buf.append(" (");
				buf.append(elm.getFileName());
				buf.append(lineString(elm.getLineNumber()));
				buf.append(")\n");
			}
			buf.append("\n");
		} while ((current = current.getCause()) != null);

		return buf.toString();
	}

	protected String lineString(int lineNumber) {
		if (lineNumber >= 0) {
			return "#" + Integer.toString(lineNumber);
		}
		return "";
	}
}
