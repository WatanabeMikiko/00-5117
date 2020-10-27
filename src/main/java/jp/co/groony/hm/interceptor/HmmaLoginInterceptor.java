/**
 *
 */
package jp.co.groony.hm.interceptor;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.util.exception.HmmaSessionTimeoutException;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

/**
 * HMMAログインインターセプター
 * @author T.Anzawa
 *
 */
public class HmmaLoginInterceptor extends AbstractInterceptor{

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2902926819067824210L;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販売促進ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	private HansokuUserDto hansokuUserDto;

	/**
	 * 販促ユーザTBL DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * HttpSession
	 */
	public HttpSession session;

	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * invokeの実装
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {

		// 10/02/05 ootsubo
		// ジョイントメール メール内容表示画面に直接アクセスされた場合の処理
		this.mailDetailPageRedirect();

		if( null != this.session.getAttribute( "LOGOUT_STATUS" ) ) {
			boolean flg = (Boolean)this.session.getAttribute( "LOGOUT_STATUS" );
			if( true == flg ) {
				this.hansokuUserDto = null;
			}
		}
		this.session.setAttribute( "LOGOUT_STATUS", false );

		//ログインのチェック
		if( null == this.hansokuUserDto ||
				null == this.hansokuUserDto.getHaUserId() ) {

			//セッションから取得
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
			if ( null == this.hansokuUserDto || null == this.hansokuUserDto.getHaUserId()) {

				throw new HmmaSessionTimeoutException();
//				return Hmma00000Page.class;
			}

			//[ログイン中]→インターセプトしたメソッドの実行
			return invocation.proceed();
		}else{

			//[ログイン中]→インターセプトしたメソッドの実行
			return invocation.proceed();
		}
	}


	/**
	 * ジョイントメール メール内容表示画面に直接アクセスされた場合の処理
	 * 10/02/03 ootsubo
	 */
	private void mailDetailPageRedirect() {

		if( null != this.hansokuUserDto
				&& null != this.hansokuUserDto.getHaUserId() ) {
			this.session.setAttribute( HmConst.HMMA_JM_MAIL_DIRECT_ACCSESS_URL, null );
			return;
		}

		String path = null;
		if( true == GrFile.getFnameFromUrl( this.request.getServletPath() ).equals( "hmma01602.html" ) ) {
			path = "hmma_hmma016_hmma01602.html";
		} else if( true == GrFile.getFnameFromUrl( this.request.getServletPath() ).equals( "hmma01607.html" ) ) {
			path = "hmma_hmma016_hmma01607.html";
		} else if( true == GrFile.getFnameFromUrl( this.request.getServletPath() ).equals( "hmma01608.html" ) ) {
			path = "hmma_hmma016_hmma01608.html";
		}

		// メール内容表示画面へのアクセスの場合のみ処理
		if( false == GrStr.isBlank( path ) ) {

			// 必要な情報をクエリーで記述されたURLの場合のみ処理
			if( null != this.request.getQueryString() ) {

				String[] strArray = this.request.getQueryString().split( "&" );
				if( null != strArray && 0 < strArray.length ) {

					if( 0 <= strArray[0].indexOf( "mdNo" ) ) {
						// sessionにメール内容表示画面へアクセスされたことを示す値を保持する。
						this.session.setAttribute(
								HmConst.HMMA_JM_MAIL_DIRECT_ACCSESS_URL,
								path + "?" + this.request.getQueryString() + "&directAccessFlg=true" );
					}
				}
			}
		}
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	public HansokuUserDto getHansokuUserDto() {
		return hansokuUserDto;
	}

	public void setHansokuUserDto(HansokuUserDto hansokuUserDto) {
		this.hansokuUserDto = hansokuUserDto;
	}

	/**
	 * @param session 設定する session
	 */
	public void setSession(HttpSession session) {
		this.session = session;
	}

}
