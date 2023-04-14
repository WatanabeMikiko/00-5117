package jp.co.groony.hm.interceptor;


import java.lang.reflect.Method;
import java.net.InetAddress;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.aopalliance.intercept.MethodInvocation;
import org.apache.log4j.Logger;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * HMMAログインターセプター
 * @author shirokawa
 */
public class HmmaLogInterceptor extends AbstractInterceptor{

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -390573657986082570L;

	/**
	 * 項目名と値の区切り文字
	 */
	private static final String NAME_DELIMITER = ":";
	/**
	 * 値出力後の区切り文字
	 */
	private static final String VALUE_DELIMITER = "\t";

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

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(HmmaLogInterceptor.class);

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * invokeの実装
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {

		try {
			StringBuilder log = new StringBuilder();
			log.append("HmmaLog ");
			this.addLog(log, "date", GrDate.getSysDateTimeStr("yyyy-MM-dd HH:mm:ss.SSS"));
			Object page = invocation.getThis();
			if(page != null) {
				String simpleName = page.getClass().getSimpleName();
				if(simpleName.indexOf("$") > 0) {
					simpleName = simpleName.substring(0,simpleName.indexOf("$"));
				}
				this.addLog(log, "class", simpleName);
			}else {
				this.addLog(log, "class", "null");
			}
			Method method = invocation.getMethod();
			if(method != null) {
				this.addLog(log, "method", method.getName());
			}else {
				this.addLog(log, "method", "null");
			}
			if(this.hansokuUserDto != null) {
				this.addLog(log, "companyCd", this.hansokuUserDto.getCompanyCd());
				this.addLog(log, "haUserId", this.hansokuUserDto.getHaUserId());
			}else {
				this.addLog(log, "companyCd", "null");
				this.addLog(log, "haUserId", "null");
			}
			InetAddress local = InetAddress.getLocalHost();
			if(local != null) {
				this.addLog(log, "hostname", local.getHostName());
			}else {
				this.addLog(log, "hostname", "null");
			}
			if(this.request != null) {
				this.addLog(log, "remoteAddr", this.request.getRemoteAddr());
				this.addLog(log, "sessionId", this.request.getRequestedSessionId());
				this.addLog(log, "user-agent", this.request.getHeader("user-agent"));
				this.addLog(log, "referer", this.request.getHeader("referer"));
				this.addLog(log, "cookie", this.request.getHeader("cookie"));
				this.addLog(log, "requestMethod", this.request.getMethod());
				this.addLog(log, "contextPath", this.request.getContextPath());
				this.addLog(log, "requestURL", this.request.getRequestURL());
				this.addLog(log, "queryString", this.request.getQueryString());
				this.addLog(log, "session", this.request.getSession());
				this.addLog(log, "requestedSessionIdValid", this.request.isRequestedSessionIdValid());
				this.addLog(log, "requestedSessionIdFromCookie", this.request.isRequestedSessionIdFromCookie());
				this.addLog(log, "requestedSessionIdFromURL", this.request.isRequestedSessionIdFromURL());
			}else {
				this.addLog(log, "remoteAddr", "null");
				this.addLog(log, "sessionId", "null");
				this.addLog(log, "user-agent", "null");
				this.addLog(log, "referer", "null");
				this.addLog(log, "cookie", "null");
				this.addLog(log, "requestMethod", "null");
				this.addLog(log, "contextPath", "null");
				this.addLog(log, "requestURL", "null");
				this.addLog(log, "queryString", "null");
				this.addLog(log, "session", "null");
				this.addLog(log, "requestedSessionIdValid", "null");
				this.addLog(log, "requestedSessionIdFromCookie", "null");
				this.addLog(log, "requestedSessionIdFromURL", "null");
			}

			clog.info(log.toString());
		}catch(Exception e) {
			clog.warn("HmmaAccessLogInterceptorでException発生", e);
		}

		return invocation.proceed();

	}

	/**
	 * StringBuilderにログを追加
	 * @param log
	 * @param logName
	 * @param logValue
	 */
	private void addLog(StringBuilder log, String logName, Object logValue) {
		if(log == null)return;
		log.append(logName);
		log.append(NAME_DELIMITER);
		log.append(logValue);
		log.append(VALUE_DELIMITER);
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
