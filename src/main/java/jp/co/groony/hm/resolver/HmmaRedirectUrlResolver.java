/**
 *
 */
package jp.co.groony.hm.resolver;

import java.io.IOException;
import java.net.URL;

import javax.faces.FacesException;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesConfigOptions;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.seasar.framework.exception.IORuntimeException;
import org.seasar.framework.util.AssertionUtil;
import org.seasar.framework.util.StringUtil;
import org.seasar.teeda.core.util.DefaultRedirectUrlResolverImpl;
import org.seasar.teeda.extension.html.RedirectDesc;



/**
 * RedirectUrlResolverカスタム
 * @author ootsubo
 *
 */
public class HmmaRedirectUrlResolver extends DefaultRedirectUrlResolverImpl {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * パラメータ付加フラグ
	 */
    protected boolean addParameter;

    /**
     * 会社コード パラメータ名
     */
    protected String companyCdParameterName;

    /**
     * uniqueKey パラメータ名
     */
    protected String uniqueKeyParameterName;
    
//    /**
//     * Logger
//     */
//    private static Logger clog = Logger.getLogger(HmmaRedirectUrlResolver.class);

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	public HmmaRedirectUrlResolver()
    {
        addParameter = true;
        companyCdParameterName = "companyCd";
        uniqueKeyParameterName = "te-uniquekey";
    }

    public void setAddUniqueKeyParameter(boolean addCompanyCdParameter)
    {
        this.addParameter = addCompanyCdParameter;
    }

    public void setUniqueKeyParameterName(String companyCdParameterName)
    {
        this.companyCdParameterName = companyCdParameterName;
    }
    
//    public String resolveUrl(String contextPath, FacesContext context, HttpServletRequest request, HttpServletResponse response)
//    throws FacesException
//	{
//    	context.getExternalContext();
//    	
//	    AssertionUtil.assertNotNull("contextPath", contextPath);
//	    String redirectUrl = FacesConfigOptions.getRedirectUrl();
//	    
//	    if(StringUtil.isEmpty(redirectUrl)) {
//	        return contextPath;
//	    }
//	    
//	    String[] paths = contextPath.split("/");
//		StringBuilder sb = new StringBuilder();
//		for( int i=0; i<paths.length; i++ ) {
//			
//			if( 1 < i ) {
//				if( i == 2 ) {
//					sb.append( paths[i] );
//				} else {
//					sb.append( "/" + paths[i] );
//				}
//			}
//		}
//		
//		request.getRequestURL();
//		request.getSession().getAttribute("HMMA_COMPANY_CD_SESSION_KEY");
//		
////		EncodeUrlCustomizer a = new EncodeUrlCustomizer();
////		ExternalContext b = new ExternalContext();
//	    
//	    if(redirectUrl.endsWith("/") && contextPath.startsWith("/")) {
//	//        return redirectUrl + contextPath.substring(1);
//	    	
//	    	return redirectUrl + sb.toString();
//	    } else {
//	//        return redirectUrl + contextPath;
//	    	return redirectUrl + sb.toString();
//	    }
//	}

//    public String resolveUrl(String contextPath, FacesContext context, HttpServletRequest request, HttpServletResponse response)
//        throws FacesException
//    {
//    	Integer companyCd = (Integer)request.getSession().getAttribute( HmConst.HMMA_COMPANY_CD_SESSION_KEY );
//
//        AssertionUtil.assertNotNull("contextPath", contextPath);
//        RedirectDesc redirectDesc = RedirectUtil.getRedirectDesc();
//        String redirectUrl;
//        if(redirectDesc != null) {
//            redirectUrl = buildRedirectUrl(contextPath, request, redirectDesc);
//        } else {
//            redirectUrl = super.resolveUrl(contextPath, context, request, response);
//        }
//        
////        // 実際にrequestされたURLをログに出力
////        clog.info( "requestを出したURL = " + redirectUrl );
//        
//        if(!addParameter) {
//            return redirectUrl;
//        }
//        int pos = redirectUrl.lastIndexOf('?');
//        if(pos == -1) {
//            return redirectUrl + "?" + companyCdParameterName + "=" + companyCd + "&" + uniqueKeyParameterName + Long.toHexString(System.currentTimeMillis());
//        }
//        pos = redirectUrl.indexOf(companyCdParameterName + "=", pos + 1);
//        if(pos == -1) {
//            return redirectUrl + "&" + companyCdParameterName + "=" + companyCd + "&" + uniqueKeyParameterName + Long.toHexString(System.currentTimeMillis());
//        } else {
//            pos += companyCdParameterName.length() + 1;
//            int pos2 = redirectUrl.indexOf('&', pos);
//            pos2 = pos2 != -1 ? pos2 : redirectUrl.length();
//            return redirectUrl.substring(0, pos) + Long.toHexString(System.currentTimeMillis()) + redirectUrl.substring(pos2);
//        }
//    }
    
    public String resolveUrl(String contextPath, FacesContext context, HttpServletRequest request, HttpServletResponse response)
    throws FacesException
    {
//    	System.out.println( "jsessionid：" + request.getRequestedSessionId() );
//    	
//    	Cookie cookieCompanyCd =
//		    	new Cookie( "RESOLVER_TEST", "resolver_test" );
//	    cookieCompanyCd.setMaxAge( 60 * 60 * 24 * 3650 );
//	    // クッキーを発行
//    	cookie.setPath( "/" );
//	    response.addCookie( cookieCompanyCd );
    	
	    AssertionUtil.assertNotNull("contextPath", contextPath);
	    String redirectUrl = FacesConfigOptions.getRedirectUrl();
	    if(StringUtil.isEmpty(redirectUrl))
	        return contextPath;
	    if(redirectUrl.endsWith("/") && contextPath.startsWith("/"))
	        return redirectUrl + contextPath.substring(1);
	    else
	        return redirectUrl + contextPath;
	}

    protected String buildRedirectUrl(String contextPath, HttpServletRequest request, RedirectDesc redirectDesc)
    {
        try
        {
            URL currentUrl = new URL(new String(request.getRequestURL()));
            URL redirectUrl = new URL(redirectDesc.getProtocol(), currentUrl.getHost(), redirectDesc.getPort(), contextPath);
            return redirectUrl.toExternalForm();
        }
        catch(IOException e)
        {
            throw new IORuntimeException(e);
        }
    }

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

}
