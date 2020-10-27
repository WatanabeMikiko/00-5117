/**
 * 
 */
package jp.co.groony.hm.interceptor;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.util.exception.HmmbSessionTimeoutException;
import jp.co.groony.hm.web.hmmb.HmmbPage;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

/**
 * HMMBログインインターセプター
 * @author shimajiri
 *
 */
public class HmmbLoginInterceptor extends AbstractInterceptor{

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -214529727774585848L;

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
	 * @author shimajiri
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {

		if( null != this.session.getAttribute( "LOGOUT_STATUS" ) ) {
			boolean flg = (Boolean)this.session.getAttribute( "LOGOUT_STATUS" );
			if( true == flg ) {
				this.hansokuUserDto = null;
			}
		}
		
		// 20110204 shimajiri 操作法によってログアウト後も中が見れてしまうためコメントアウト
//		this.session.setAttribute( "LOGOUT_STATUS", false );
		
		//ログインのチェック
		if( null == this.hansokuUserDto || 
				null == this.hansokuUserDto.getHaUserId() ) {
			
			//セッションから取得
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMB_LOGIN_USER_SESSION_KEY);
			if ( null == this.hansokuUserDto || null == this.hansokuUserDto.getHaUserId()) {
				// タイムアウト時会社コードをセッション内に保存
				this.getCompanyCd(invocation);
				
				throw new HmmbSessionTimeoutException();
//				return Hmmb00000Page.class;
			}
			
			//[ログイン中]→インターセプトしたメソッドの実行
			return invocation.proceed();
		}else{

			//[ログイン中]→インターセプトしたメソッドの実行
			return invocation.proceed();
		}
	}
	/**
	 * セッション内に会社コードを保存
	 * @author shimajiri;2010/05/03
	 * @param invocation
	 */
	private void getCompanyCd(MethodInvocation invocation){
		
		// サブミットボタンのとき
		HmmbPage hmmbPage = (HmmbPage)invocation.getThis();
		// リンクのとき、リンクパラメータから取得
		String paramCd = this.request.getQueryString();
		Integer companyCd = null;
		if(paramCd == null){
			// サブミットボタン
			companyCd = hmmbPage.sessionCompanyCd;
		}else{
			/* リンクパラメータ */
			
			// パラメータを分ける
			String[] para = paramCd.split("&");
			// パラメータの個数分繰り返し
			for(int cnt = 0;cnt<para.length;cnt++){
				// パラメータの中から会社コード検索
				if(para[cnt].matches("sessionCompanyCd=.*")){
					String company = para[cnt].split("=")[1];
					companyCd = Integer.parseInt(company);
					break;
				}
			}
		}
		// sessionにセット
		this.session.setAttribute(HmConst.SESSION_TIMEOUT_COMPANY_CD, companyCd);
		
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
