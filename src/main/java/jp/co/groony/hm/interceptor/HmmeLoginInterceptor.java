package jp.co.groony.hm.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcKokyakuLoginDto;
import jp.co.groony.hm.util.exception.HmmaSessionTimeoutException;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;
import jp.co.groony.util.GrFile;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

/**
 * HMME ログインインターセプター
 * @author ikemoto
 *
 */
public class HmmeLoginInterceptor extends AbstractInterceptor {

	/**
	 *
	 */
	private static final long serialVersionUID = 4239482099460186278L;

	/*----------------------------------------------*/
	/* 定数		    								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 販売促進ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	private EcKokyakuLoginDto ecKokyakuLoginDto;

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
	 * invoke 実装
	 * ログイン情報のチェックとセッション情報を設定するインターセプター
	 *
	 * @see org.aopalliance.intercept.MethodInterceptor#invoke(org.aopalliance.intercept.MethodInvocation)
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {

		//プレビュー
		Boolean previewLayoutFlg = (Boolean) this.session.getAttribute( HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME );
		if (previewLayoutFlg != null && previewLayoutFlg) {

    		// チェーン内の次のインターセプタへ
    		return invocation.proceed();
		}
		// TODO 一見様許可判定
		if (session.getAttribute(HmmePage.SESSION_ECP_NOT_REGULAR_CUSTOMER) == null) {

    		//注文完了の場合は処理続行。それ以外ならばログイン認証
    		if( true == GrFile.getFnameFromUrl( this.request.getServletPath() ).equals( "hmme00110.html" ) ) {

    			// チェーン内の次のインターセプタへ
    			return invocation.proceed();
    		}

		} else if ((Boolean) session.getAttribute(HmmePage.SESSION_ECP_NOT_REGULAR_CUSTOMER)) {

			// チェーン内の次のインターセプタへ
			return invocation.proceed();
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS_EC );

		if (null == logoutStatus) {
			throw new HmmaSessionTimeoutException();
		}

		//ログアウト
		if( true == logoutStatus ) {

			return Hmme00000Page.class;
		} else {

			if(ecKokyakuLoginDto == null || ecKokyakuLoginDto.getKokyakuCd() == null) {

    			//セッションから取得
    			this.ecKokyakuLoginDto = (EcKokyakuLoginDto)session.getAttribute(HmConst.HMME_LOGIN_USER_SESSION_KEY);
    			if(ecKokyakuLoginDto == null || ecKokyakuLoginDto.getKokyakuCd() == null) {

    				throw new HmmaSessionTimeoutException();
    			}
			}
		}

		// チェーン内の次のインターセプタへ
		return invocation.proceed();
	}

}
