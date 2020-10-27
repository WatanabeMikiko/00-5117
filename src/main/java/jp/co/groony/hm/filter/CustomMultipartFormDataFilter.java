/**
 * マルチパート用カスタマイズフィルタ
 */
package jp.co.groony.hm.filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import org.seasar.teeda.extension.filter.MultipartFormDataFilter;

/**
 * @author k.nishikawa
 *
 */
public class CustomMultipartFormDataFilter extends MultipartFormDataFilter {

	/**
	 * HMMS084系機能
	 */
	private static final String HMMS084 = "hmms084";

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		String uri = req.getRequestURI();

		if (null != uri && uri.contains(HMMS084)) {
			chain.doFilter(request, response);
		} else {
			super.doFilter(request, response, chain);
		}

	}

}
