/**
 *
 */
package jp.co.groony.hm.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



/**
 * Filterカスタム
 * @author ootsubo
 *
 */
public class HmmaFilter implements Filter {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	public HttpServletRequest httpServletRequest;

	public HttpServletResponse httpServletResponse;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	public HmmaFilter() {
		System.out.println("コンストラクタ");
	}

	public void init(FilterConfig config) throws ServletException {
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

		HttpServletRequest httpRequest = (HttpServletRequest)request;
        HttpServletResponse httpResponse = (HttpServletResponse)response;

//        Integer companyCd = (Integer)httpRequest.getSession().getAttribute( HmConst.HMMA_COMPANY_CD_SESSION_KEY );
//
//        System.out.println(httpRequest.getRequestURI().toString());
//
//        if( null == httpRequest.getParameter("companyCd") ) {
//        	httpResponse.setStatus(HttpServletResponse.SC_MOVED_TEMPORARILY);
//        	httpResponse.setHeader("Location", httpRequest.getRequestURI().toString() + "?companyCd=" + companyCd);
//
////        	RequestDispatcher dispatch = request.getRequestDispatcher("/index.jsp");
////            dispatch.forward(httpRequest, httpResponse);
//
//        }
        
        httpRequest.getContextPath();

	    chain.doFilter(httpRequest, httpResponse);
	}

	public void destroy() {
    }

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

}
