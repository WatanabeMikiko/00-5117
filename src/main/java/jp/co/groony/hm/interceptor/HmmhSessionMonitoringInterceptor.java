/**
 * 
 */
package jp.co.groony.hm.interceptor;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.util.exception.HmmhSessionTimeoutException;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

/**
 * HMMHセッション監視インターセプター
 * @author kakuta
 *
 */
public class HmmhSessionMonitoringInterceptor extends AbstractInterceptor{

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5394106781542538392L;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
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
	 * @author kakuta
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {
		
		//ログインのチェック
		if( null == this.session.getAttribute(HmConst.HMMH_SESSION_COMPANY_CD) || 
				null == this.session.getAttribute(HmConst.HMMH_SESSION_OFFICE_CD) ) {
			
			throw new HmmhSessionTimeoutException();
			
		}else{
	
			//[ログイン中]→インターセプトしたメソッドの実行
			return invocation.proceed();
		}
	}
	
	/**
	 * @param session 設定する session
	 */
	public void setSession(HttpSession session) {
		this.session = session;
	}

}
