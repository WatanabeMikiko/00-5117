/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb000;

import java.lang.reflect.Field;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HuMobileInfoDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.web.hmmb.HmmbPage;
import jp.co.groony.hm.web.hmmb.hmmb016.Hmmb01600Page;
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

/**
 * HMMBログインPage
 * @author shimajiri
 * Date:2010/04/08
 */
public class Hmmb00000Page extends HmmbPage{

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
	@Required(target="doLogin")
	@PageScope
	public String loginId;
	/**
	 * パスワード
	 */
	@Required(target="doLogin")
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
	@SubapplicationScope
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
	public transient Hmmb00000Logic hmmb00000Logic;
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
	 * hmmbSuperPageに引き渡すために保持
	 */
	@SubapplicationScope
	public String initPageId;

	/**
	 * ログインURLに含まれる会社ログインキー
	 */
//	@SubapplicationScope
	public String companyKey;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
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

			Integer tmpCompanyCd = this.hmmb00000Logic.getCompanyCdByCompanyKey( this.companyKey );
			if( null != tmpCompanyCd ) {
				this.companyCd = tmpCompanyCd;
			}
		}


		if(this.logoutFlg){

			this.session.setAttribute( "LOGOUT_STATUS", true );
			this.clearHansokuUserDto();
		}


		// 10/12/03 ootsubo
		// URLからパラメータを除いてリダイレクトする。
		// 10/12/10 ootsubo
		// docomoのブラウザはステータスコード302を嫌う(または対応していない)ので、
		// 携帯ではGETパラメータの会社コード隠しはしない。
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

		// 会社コードセット
		if(this.companyCd == null){
			Integer companyCd= (Integer)this.session.getAttribute(HmConst.SESSION_TIMEOUT_COMPANY_CD);
			this.companyCd = companyCd;
		}
		if(this.companyCd == null && this.sessionCompanyCd != null){
			this.companyCd = this.sessionCompanyCd;
		}
		//
		if(null != this.exception){
			this.clearHansokuUserDto();
		}


		return null;
	}

//	/**
//	 * GETパラメータを除外してリダイレクトする。
//	 * 10/11/17 現在、companyCdのみを除去する。
//	 * POS端末からのアクセスURLに含まれるloginId・passwordは@PageScopeの為、
//	 * URLから除去してリダイレクトすると値が取れない為。後に暗号化で対応する。
//	 */
//	private boolean editRedirecUrl() throws IOException {
//
//		String str = (String)this.session.getAttribute( "ALREADY_REIDIRECT" );
//		if( null == str ) {
//
//			StringBuilder sb = new StringBuilder();
//			sb.append( "../../hmmb/hmmb000/hmmb00000.html" );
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
	 * 描画前処理
	 * @return
	 */
	public String prerender() {

//		//たまに取れないときがあるのでセッションオブジェクトの再設定
//		this.setSessionObjects();

		if( null != this.exception ) {

			this.clearHansokuUserDto();
//			// 顧客会員コンテンツでのエラーの場合は、 顧客会員ログイン画面に遷移する。
//			String[] path = this.previousViewId.split( "/" );
//			String id = path[3];
//			if( 0 <= id.indexOf( HmConst.KOKYAKU_LOGIN_ERROR ) ) {
//				try {
//					this.response.sendRedirect( this.hmCommonLogic.getViewUrl() + HmConst.KOKYAKU_LOGIN_PAGE);
//					return null;
//				} catch( Exception e ) {
//					throw new SRuntimeException( "Eapp0001" );
//				}
//			}
//
//			String id2 = path[4];
//			if( 	0 <= id2.indexOf( "hmmb00603" ) ||
//					0 <= id2.indexOf( "hmmb00605" ) ||
//					0 <= id2.indexOf( "hmmb00607" ) ||
//					0 <= id2.indexOf( "hmmb00608" ) ||
//					0 <= id2.indexOf( "hmmb00609" ) ||
//					0 <= id2.indexOf( "hmmb01300" ) ||
//					0 <= id2.indexOf( "hmmb01323" ) 	) {
//				try {
//
//					this.response.sendRedirect( this.hmCommonLogic.getViewUrl() + HmConst.USER_ERROR_PAGE);
//					return null;
//				} catch( Exception e ) {
//
//					throw new SRuntimeException( "Eapp0001" );
//				}
//			}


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
					|| ( null != this.exception.getCause()
							&& true == "java.lang.NullPointerException".equals( this.exception.getCause().toString() ) ) ) {
				errorMsgId = "Eapp0033";
//			} else if( true == HmmbSessionTimeoutException.class.equals( this.exception.getClass() ) ) {
			} else if( null == this.hansokuUserDto || null == this.hansokuUserDto.getHaUserId() ) {
				errorMsgId = "Eapp0031";
			} else if( true == DoubleSubmittedException.class.equals( this.exception.getClass() ) ) {
				errorMsgId = "Eapp0036";
			}

			this.clearMessages();
			FacesMessageUtil.addInfoMessage( errorMsgId );

		}
		return null;
	}
	/*----------------------------------------------*/
	/* ボタン処理（セッション関係）					*/
	/*----------------------------------------------*/
	/**
	 * ログイン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="initPageId")
	public String doLogin() {

		if (this.companyCd == null && this.sessionCompanyCd == null &&
				(this.hansokuUserDto == null || this.hansokuUserDto.getCompanyCd() == null)) {
			throw new SRuntimeException("Eapp0031");
		}

		if (this.companyCd == null && this.sessionCompanyCd != null &&
				(this.hansokuUserDto == null && this.hansokuUserDto.getCompanyCd() == null)) {
			this.companyCd = this.sessionCompanyCd;
		}
		if (this.companyCd == null && this.sessionCompanyCd == null &&
				(this.hansokuUserDto != null && this.hansokuUserDto.getCompanyCd() != null)) {
			this.companyCd = this.hansokuUserDto.getCompanyCd();
		}

		//ログイン処理　※ログイン不可の場合、SRuntimeExceptionをスローしてきます。
		HansokuUserDto huDto = null;
		try{
			huDto = this.hmmb00000Logic.loginProc(this.companyCd, this.loginId, this.password);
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
//		this.hansokuUserDto.setInitPartId(huDto.getInitPartId());	// 必ず決まったページへ遷移するのでコメントアウト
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

		this.session.setAttribute( HmConst.HMMB_LOGIN_USER_SESSION_KEY, this.hansokuUserDto );

		//ログイン後表示画面の取得
		String initPage = "hmmb_hmmb016_hmmb01600";

		//初期表示画面未設定の場合
		if(GrStr.isBlank(initPage)){
			//メッセージを設定
			throw new SRuntimeException("Eapp0012");
		}

		this.initPageId = initPage;

		// ログイン日時登録（ログインボタンが押下された場合のみ。）
		try {
			if( false == this.autoLogin ) {
				this.insertUserConnection();
			}
		} catch( Exception e ) {

		}
		this.logoutFlg = false;
		this.session.setAttribute( "LOGOUT_STATUS", false );
		return initPage;
	}

	/**
	 * セッションにあるユーザ情報を削除
	 */
//	@RemoveSession(name={HmConst.HMMB_LOGIN_USER_SESSION_KEY})
	@RemoveSession(name="hansokuUserDto")
	@TakeOver(type=TakeOverType.INCLUDE, properties="sessionCompanyCd")
	public void clearHansokuUserDto() {
//		this.session.removeAttribute( HmConst.HMMB_LOGIN_USER_SESSION_KEY );
//		this.session.invalidate();
//		this.session = null;

		this.hansokuUserDto = null;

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
	/**
	 * 簡単ログイン
	 * @author shimajiri
	 * @return
	 */
	public Class doSimpleLogin(){
		// 端末NO取得
		String mobileNo = this.hmmb00000Logic.getMobileSerialNo(this.request);
		// 端末NOで簡単ログイン設定の検索
		HuMobileInfoDto dto =
			this.hmmb00000Logic.getHuMobileInfoDto(mobileNo);
		// 簡単ログイン設定がされているとき
		if(dto != null){
			// 販促ユーザ情報
			HansokuUserDto huDto =
				this.hmmb00000Logic.hansokuUserDao.selectById(this.companyCd, dto.getHaUserId());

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

			this.session.setAttribute( HmConst.HMMB_LOGIN_USER_SESSION_KEY, this.hansokuUserDto );

			// ログイン日時登録（ログインボタンが押下された場合のみ。）
			try {
				if( false == this.autoLogin ) {
					this.insertUserConnection();
				}
			} catch( Exception e ) {

			}
			this.logoutFlg = false;
			this.session.setAttribute( "LOGOUT_STATUS", false );
			return Hmmb01600Page.class;
		}
		// 簡単ログイン設定がされていないとき
		else{
			this.clearMessages();
			this.exception = null;
			//ログイン不可
			FacesMessageUtil.addInfoMessage("Wapp0013");
			return null;
		}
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

}
