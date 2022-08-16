/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.servlet.http.Cookie;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.framework.exception.SQLRuntimeException;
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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * HMMAログインPage
 * @author T.Anzawa
 *
 */
public class Hmma00000Page extends HmmaPage{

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

	/**
	 * ログイン失敗回数
	 */
	@PageScope
	public int loginMissCnt;

	/**
	 * FQDN
	 */
	@PageScope
	public String fqdn;

	/**
	 * メンテナンスメッセージ
	 */
	@PageScope
	public String maintenanceMsg;

	/**
	 * サポートデスクメッセージ
	 */
	@PageScope
	public String supportDeskMsg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00000Logic hmma00000Logic;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 容量制限
	 */
	public StorageLimitLogic storageLimitLogic;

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


	/**
	 * バックエンドのバージョン
	 */
	@SubapplicationScope
	public String bVersion;

//	/**
//	 * session invalidate実行フラグ
//	 */
//	public boolean invalidateFlg;

	/**
	 * ログインURLに含まれる会社ログインキー
	 */
//	@SubapplicationScope
	public String companyKey;

	/**
	 * 初期処理
	 * ※画面を最初に表示したとき、セッションからログイン者情報をremoveする。
	 * @return
	 */
	public String initialize() throws Exception {

		// 11/01/31 ootsubo 会社キーから会社コードを取得する。
		if( false == GrStr.isBlank( this.companyKey ) ) {

			// 末尾の"/"を削除。
			if( true == this.companyKey.endsWith( "/" ) ) {
				this.companyKey = this.companyKey.substring( 0, this.companyKey.length() - 1 );
			}

			Integer tmpCompanyCd = this.hmma00000Logic.getCompanyCdByCompanyKey( this.companyKey );
			if( null != tmpCompanyCd ) {
				this.companyCd = tmpCompanyCd;
			}
		}

//		// 10/11/17 ootsubo
//		// URLからパラメータを除いてリダイレクトする。
		// 11/02/01 ootsubo 実URLにリダイレクトしなくなった為、廃止。
		// 　ユーザに通知したログインURLがアドレスバーに表示される。（例：https://login.power-k.jp/groony）
//		try {
//			if( null == exception ) {
//				if( true == Boolean.valueOf( this.hmCommonLogic.getStrParam( null, null, "z.url.companyCd.delete.flg" ) ) ) {
//					if( true == this.editRedirecUrl() ) {
//						return null;
//					}
//				}
//			}
//		} catch( Exception e ) {
//			// 当処理でエラーが発生してもURL表示以外に影響しない為、何もしない。
//			// 画面を見て、動作の期待結果が確認出来る為、エラーログは出力しない。
//		}

		// cookieからログイン状態保持有無のチェックボックスの値を取得
		this.getCookieLoginSaveCheckFlg();

		// バックエンドのバージョンを取得
		this.bVersion = this.getBackendVersion();

		// メンテナンスメッセージ取得
		String mntMsgDispFlg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMAINTENANCEMESSAGE_DISP_FLG);
		if (HmConst.PARAM_ON.equals(mntMsgDispFlg)) {
			this.maintenanceMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA00000_MAINTENANCEMESSAGE);
		}

		// サポートデスクメッセージ取得
		if (HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.HMSUPPORTDESKMESSAGE_DISP_FLG))) {
		    this.supportDeskMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA00000_SUPPORTDESKMESSAGE);
		}

		if( false == this.autoLogin ) {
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
				boolean updFlg =
			    	this.hmma00000Logic.chkChangeCookieInfo(
			    			this.hansokuUserDto.getCompanyCd(),
			    			this.hansokuUserDto.getHaUserId(),
			    			null);
			    if( true == updFlg ) {
			    	if (!hmCommonLogic.isReadOnlySite()) {
						this.hmma00000Logic.hansokuUserDao.updateCookieSaveInfoByHaUserId(
								null,
								this.hansokuUserDto.getCompanyCd(),
								this.hansokuUserDto.getHaUserId() );
			    	} else {
			    		this.hmma00000Logic.userConnectionDao.updateCookieSaveInfoByHaUserId(
			    				null,
			    				this.hansokuUserDto.getCompanyCd(),
			    				this.hansokuUserDto.getHaUserId() );
			    	}
			    }
			}
		}

		this.logoutFlg = false;

		// 10/04/30 ootsubo cookieから会社コードを取得し、セッションに保持する。(セッション切れの場合のみ)
		if( true == GrStr.isBlank( this.companyKey ) ) {
			this.settingCompanyCdByCookie();
		}


		//自動ログインフラグがある場合はログイン処理の実行
		if (this.autoLogin) {
			return this.doLogin();
		} else {
			//セッションにあるユーザ情報を削除
			this.clearHansokuUserDto();
		}

		//2010/12/15 ikemoto 会社コードが取得できなければエラー画面へ遷移
		if (this.companyCd == null) {
//    		this.response.sendRedirect( "../../hmma/hmma000/hmma00003.html" );
//    		this.session.setAttribute( "ALREADY_REIDIRECT", "already_reidirect" );
			// 11/02/01 ootsubo pageクラスを用意し、そこに処理を返すよう修正。
			// ※sendRedirect()は不具合の元になりそうな為、なるべく使用しない。
			return "hmma_hmma000_hmma00003";
		}

		HmProp hmProp = new HmProp();
		this.fqdn = hmProp.rPropStr("hm.login.root");
		this.fqdn = this.fqdn.substring(this.fqdn.indexOf("://")+3, this.fqdn.length());
		this.fqdn = this.fqdn.substring(0, this.fqdn.length()-1);
		hmProp = null;

		return null;
	}

//	/**
//	 * GETパラメータを除外してリダイレクトする。
//	 * 10/11/17 現在、companyCdのみを除去する。
//	 * POS端末からのアクセスURLに含まれるloginId・passwordは@PageScopeの為、
//	 * URLから除去してリダイレクトすると値が取れない為。後に暗号化で対応する。
//	 *
//	 * 	11/02/01 ootsubo 実URLにリダイレクトしなくなった為、廃止。
//	 *	ユーザに通知したログインURLがアドレスバーに表示される。（例：https://login.power-k.jp/groony）
//	 */
//	private boolean editRedirecUrl() throws IOException {
//
//		String str = (String)this.session.getAttribute( "ALREADY_REIDIRECT" );
//		if( null == str ) {
//
//			StringBuilder sb = new StringBuilder();
//			sb.append( "../../hmma/hmma000/hmma00000.html" );
//
//			Enumeration paramNames = this.request.getParameterNames();
//			int cnt = 0;
//		    while( true == paramNames.hasMoreElements() ) {
//		    	String paramName = (String)paramNames.nextElement();
//		    	if( true == "companyCd".equals( paramName ) ) {
//		    		continue;
//		    	}
//		    	String paramValue = this.request.getParameter( paramName );
//
//		    	if( 0 == cnt ) {
//		    		sb.append( "?" + paramName + "=" + paramValue );
//		    	} else {
//		    		sb.append( "&" + paramName + "=" + paramValue );
//		    	}
//		    	cnt++;
//		    }
//
//			this.response.sendRedirect( sb.toString() );
//			this.session.setAttribute( "ALREADY_REIDIRECT", "already_reidirect" );
//			return true;
//
//		} else {
//			this.session.setAttribute( "ALREADY_REIDIRECT", null );
//			return false;
//		}
//	}

	/**
	 * cookieより会社コードを取得する。
	 *
	 */
	private void settingCompanyCdByCookie() {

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
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public String prerender() {

//		//たまに取れないときがあるのでセッションオブジェクトの再設定
//		this.setSessionObjects();

		// 10/04/30 ootsubo cookieから会社コードを取得し、セッションに保持する。(セッション切れの場合のみ)
		this.settingCompanyCdByCookie();

		if( null != this.exception ) {
			//表示用エラーメッセージ
			this.errmes = this.exception.getMessage();
			this.stackTrace += hmCommonLogic.buildStackTrace( this.exception );
			this.stackTrace2 = "<!-- \n";
			this.stackTrace2 += hmCommonLogic.buildStackTrace2( this.exception );
			this.stackTrace2 += " -->";

			String errorMsgId = "Eapp0001";
			if( true == "画面権限がありません。".equals( this.exception.getMessage() ) ) {
				errorMsgId = "Eapp0034";
			} else if( true == NullPointerException.class.equals( this.exception.getClass() )
					|| ( null != this.exception.getCause() && true == "java.lang.NullPointerException".equals( this.exception.getCause().toString() ) ) ) {
				errorMsgId = "Eapp0033";
//			} else if( null == this.hansokuUserDto ) {
			} else if( null == this.hansokuUserDto || null == this.hansokuUserDto.getHaUserId() ) {
				errorMsgId = "Eapp0031";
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
	 * ログインロック処理
	 * @return
	 */
	public String loginLock(HansokuUserDto huDto) {

		//担当者ユーザの場合は画面にメールアドレス入力欄を表示
		if (huDto.isHaAdminUserFlg()) {
			return "hmma_hmma000_hmma00002";
		} else {
		//一般ユーザの場合は画面にメッセージを表示
			HansokuUserDto adminUserDto = this.hmma00000Logic.getAdminUserDto( this.companyCd );
			Object[] args = { adminUserDto.getHaUserName() };
			FacesMessageUtil.addInfoMessage( "Iapp1001", args );
			return null;
		}
	}

	/**
	 * ログイン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="initPageId,companyCd,ctiTelNo")
	public String doLogin()
	throws BadPaddingException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, IOException {

		// 10/04/30 ootsubo cookieから会社コードを取得し、セッションに保持する。(セッション切れの場合のみ)
		this.settingCompanyCdByCookie();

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
			huDto = this.hmma00000Logic.loginProc(this.companyCd, this.loginId, this.password);
			/*
			//既にロックが掛かっている場合
			if (huDto != null && huDto.isHaLoginLockFlg()) {
   				//ログインロック
   				return this.loginLock(huDto);
			}
			*/
		}catch(SRuntimeException e){

//			//ログインミスカウントアップ
//			if (companyCd != null && !GrStr.isBlank(loginId)) {
//				huDto = this.hmma00000Logic.getUserDto(this.companyCd, this.loginId);
//				if (huDto != null) {
//					/*
//    				//既にロックが掛かっている場合
//    				if (huDto.isHaLoginLockFlg()) {
//           				//ログインロック
//           				return this.loginLock(huDto);
//    				}
//    				*/
//        			this.loginMissCnt++;
//            		Integer loginMissUpperLimit = this.hmCommonLogic.getIntegerParam(companyCd, null, "hmma00000.login.miss.upper.limit");
//            		//ログインミスが制限を超えた
//            		if (this.loginMissCnt > loginMissUpperLimit) {
//            			if (companyCd != null && !GrStr.isBlank(loginId)) {
//            				huDto = this.hmma00000Logic.getUserDto(this.companyCd, this.loginId);
//                			//ログインロックフラグをONにする
//                			this.hmma00000Logic.updateLoginLock(this.companyCd, this.loginId, true);
//                			//ログインロック
//                			return this.loginLock(huDto);
//            			}
//            		}
//				}
//			}
			this.clearMessages();
			if( 0 <= e.getSimpleMessage().indexOf( "too many clients already" ) ) {
				FacesMessageUtil.addInfoMessage( "Wapp0014" );
			} else {
				FacesMessageUtil.addInfoMessage(e.getMessageCode());
			}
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
		this.hansokuUserDto.setHaJmlistDispKbn( huDto.getHaJmlistDispKbn() );
		this.hansokuUserDto.setCoSyaMei( huDto.getCoSyaMei() );
		this.hansokuUserDto.setCompanyKey( huDto.getCompanyKey() );
		this.hansokuUserDto.setHaUserFurigana( huDto.getHaUserFurigana() );
		this.hansokuUserDto.setHaUserNameShort( huDto.getHaUserNameShort() );
		this.hansokuUserDto.setHaUserSex( huDto.getHaUserSex() );

		//容量制限を超えている店舗をログインDTOに保持
		this.storageLimitLogic.saveLimitSizeOverOfficeToLoginDto(this.hansokuUserDto);

		//ログイン後表示画面の取得
		String initPage = null;
		if(GrStr.isBlank(this.ctiTelNo)){
			if(GrStr.isBlank(this.hansokuUserDto.getInitPartId())){
				//権限のある画面で画面IDが最少のものを取得
				RolePageMappingDto pageDto = hmma00000Logic.getDefaultUserPage(this.loginId, this.companyCd);
				if (pageDto != null) {
					initPage = pageDto.getPageId();
				} else {
	    			//権限が一つもない場合は顧客検索に遷移し権限エラーにする
	    			initPage = "hmma_hmma017_hmma01700";
				}
			}else{
				initPage = this.hansokuUserDto.getInitPartId();
			}
		}else{
			//着信電話番号、顧客コードが設定されている場合は、予約管理画面へ遷移させる
			initPage = "hmma_hmma028_hmma02800";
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
		if( false == this.saveLoginStatFlg ){
			// cookieの情報を削除
			boolean updFlg =
		    	this.hmma00000Logic.chkChangeCookieInfo(
		    			this.hansokuUserDto.getCompanyCd(),
		    			this.hansokuUserDto.getHaUserId(),
		    			null);
		    if( true == updFlg ) {
				if (!hmCommonLogic.isReadOnlySite()) {
					this.hmma00000Logic.hansokuUserDao.updateCookieSaveInfoByHaUserId(
							null,
							this.hansokuUserDto.getCompanyCd(),
							this.hansokuUserDto.getHaUserId() );
				} else {
					this.hmma00000Logic.userConnectionDao.updateCookieSaveInfoByHaUserId(
							null,
							this.hansokuUserDto.getCompanyCd(),
							this.hansokuUserDto.getHaUserId() );
				}
		    }
		} else {
			this.addLoginInfoCookie();
		}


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
		this.session.setAttribute( HmConst.HMMA_COMPANY_CD_SESSION_KEY, this.hansokuUserDto.getCompanyCd() );
		this.session.setAttribute( HmConst.HMMA_CTI_TEL_NO_SESSION_KEY, this.ctiTelNo );
		this.session.setAttribute( HmConst.HMMA_CTI_KOKYAKU_CD_SESSION_KEY, this.ctiKokyakuCd );

		// ログイン日時登録（ログインボタンが押下された場合のみ。）
		try {
			if( false == this.autoLogin ) {
				this.insertUserConnection();
			}
		} catch( Exception e ) {

		}

		//権限が無ければ、権限の有る画面へ遷移
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,initPage, initPage)) {

			ServiceDto serviceDto = hmma00000Logic.getInitService(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
			if (serviceDto != null) {
				initPage = serviceDto.getSrvPageId();
			}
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

		    // 10/11/23 ootsubo 旧cookieを削除する。
//	    	String path = this.hmProp.rPropStr( HmConst.HMMA_LOGIN_COOKIE_PATH_KEY );
//		    cookie.setPath( path );
		    cookie.setPath( "/hm-hmma/view/hmma/hmma000/" );
		    cookie.setMaxAge( 0 );
		    this.response.addCookie( cookie );
		    cookie.setPath( "/hm-hmma1/view/hmma/hmma000/" );
		    cookie.setMaxAge( 0 );
		    this.response.addCookie( cookie );
		    cookie.setPath( "/hm-hmma2/view/hmma/hmma000/" );
		    cookie.setMaxAge( 0 );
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
//				termSecond = 60 * 60 * 2;//7200 2h
				termSecond = 60 * 60 * 8;//28800 8h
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

		    // 10/11/23 ootsubo 旧cookieを削除する。
//	    	String path = this.hmProp.rPropStr( HmConst.HMMA_LOGIN_COOKIE_PATH_KEY );
//		    cookie.setPath( path );
		    cookie.setPath( "/hm-hmma/view/hmma/hmma000/" );
		    cookie.setMaxAge( 0 );
		    this.response.addCookie( cookie );
		    cookie.setPath( "/hm-hmma1/view/hmma/hmma000/" );
		    cookie.setMaxAge( 0 );
		    this.response.addCookie( cookie );
		    cookie.setPath( "/hm-hmma2/view/hmma/hmma000/" );
		    cookie.setMaxAge( 0 );
		    this.response.addCookie( cookie );

		    // 販促ユーザテーブル更新
		    boolean updFlg =
		    	this.hmma00000Logic.chkChangeCookieInfo(
		    			this.hansokuUserDto.getCompanyCd(),
		    			this.hansokuUserDto.getHaUserId(),
		    			randomStr);
		    if( true == updFlg ) {
				if (!hmCommonLogic.isReadOnlySite()) {
				    this.hansokuUserDao.updateCookieSaveInfoByHaUserId(
				    		randomStr,
				    		this.hansokuUserDto.getCompanyCd(),
				    		this.hansokuUserDto.getHaUserId() );
				} else {
				    this.userConnectionDao.updateCookieSaveInfoByHaUserId(
				    		randomStr,
				    		this.hansokuUserDto.getCompanyCd(),
				    		this.hansokuUserDto.getHaUserId() );
				}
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
	 * バックエンド バージョンの取得
	 * @return String
	 * @throws Exception
	 */
	@SuppressWarnings("resource")
	public String getBackendVersion() throws Exception{

		String file = hmProp.rPropStr( "hmma.version.path" );
		String bVersion;

		try {
			BufferedReader bTag = new BufferedReader(new FileReader(file));

			if ((bVersion = bTag.readLine()) == null) {
				bVersion = "";
			}
		} catch (IOException e) {
			bVersion = "";
			return bVersion;
		}

		String back_end = "back_end";

		bVersion = bVersion.replace(back_end, "");	//back_endの文字を削除

		return bVersion;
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

	    	HansokuUserDto haUserDto = this.hmma00000Logic.getAutoLoginHaUser( loginInfo );

	    	if( null != haUserDto ) {
	    		// 10/12/01 ootsubo
	    		// GETで渡された会社コードとcookie情報の会社コードが違う場合は、自動ログインは行わない。
	    		if( null == this.companyCd || true == haUserDto.getCompanyCd().equals( this.companyCd ) ) {
		    		this.companyCd = haUserDto.getCompanyCd();
		    		this.loginId = haUserDto.getHaUserId();
		    		this.password = haUserDto.getHaPass();
		    		this.autoLogin = true;
	    		}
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
				this.hmma00000Logic.updateHaUserAutoLoginData( this.hansokuUserDto, null, this.hansokuUserDto.getHaLoginInfoCookieStr() );
			} else {
				UserConnectionDto userConnectionDto = this.userConnectionDao.selectByCookieSaveInfo( companyCd, loginId );
				if( null != userConnectionDto ) {
					this.hmma00000Logic.updateHaUserAutoLoginData( this.hansokuUserDto, null, userConnectionDto.getHaLoginInfoCookieStr() );
				}
			}
		}

//		this.session.removeAttribute( HmConst.HMMA_LOGIN_USER_SESSION_KEY );
//		this.session.invalidate();
//		this.session = null;
		this.hansokuUserDto = null;
		this.session.setAttribute( "LOGOUT_STATUS", true );
	}

	/**
	 * IE6の判定(否)
	 * @return
	 */
	public boolean isNotIE6() {
		if( 0 <= this.getUserAgent( true ).indexOf( "MSIE 6.0" ) ) {
			return false;
		} else {
			return true;
		}
	}

/*----------------------------------------------*/
/* 動的プロパティ							　　*/
/*----------------------------------------------*/

	/**
	 * すべての新機能をみる onclick
	 * @return
	 */
	public String getNewsListOnclick(){

		try {
			return "openwindowEx('" + this.hmCommonLogic.getViewUrl() + "hmma/hmma000/hmma00020.html', 840, 550); return false;";
		} catch (IOException e) {
			return "";
		}
	}

}
