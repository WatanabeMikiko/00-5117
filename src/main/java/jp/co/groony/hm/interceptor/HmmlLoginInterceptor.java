/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * ログインインターセプター
 */
package jp.co.groony.hm.interceptor;

import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.util.GrFile;

/**
 * HMML ログインインターセプター
 * @author abe
 *
 */
public class HmmlLoginInterceptor extends AbstractInterceptor {

	/*----------------------------------------------*/
	/* 定数		    								*/
	/*----------------------------------------------*/
	/**
	 * シリアル・バージョンID
	 */
	private static final long serialVersionUID = 7505586621979714561L;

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

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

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

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus || true == logoutStatus ) {
			if(this.isLiveMembersApp()){
				if(this.isLmappMultiLogin()) {
					//未ログインはエラー
					return Hmml02000Page.class;
				}else {
					//LiveMembersアプリ ホームへ
					HmmlPage hmmlPage = (HmmlPage)invocation.getThis();
					if(null != hmmlPage.sKokyakuCd) {
						this.session.setAttribute(HmmlPage.SESSION_KOKYAKU_CD_NAME, hmmlPage.sKokyakuCd);
					}
					return Hmml02003Page.class;
				}
			}else{
				// TOP画面へ
				HmmlPage hmmlPage = (HmmlPage)invocation.getThis();
				if(null != hmmlPage.sCompanyCd && null != hmmlPage.sOfficeCd) {
					this.session.setAttribute(HmmlPage.SESSION_COMPANY_CD_NAME, hmmlPage.sCompanyCd);
					this.session.setAttribute(HmmlPage.SESSION_OFFICE_CD_NAME, hmmlPage.sOfficeCd);
				}
				return Hmml01000Page.class;
			}
		}

		// チェーン内の次のインターセプタへ
		return invocation.proceed();
	}

	/**
	 * LiveMembersアプリか？
	 *  hmml02 hmml03ならLiveMembersアプリ
	 * @return
	 */
	private boolean isLiveMembersApp(){
		String html = GrFile.getFnameFromUrl(this.request.getServletPath());
		return Pattern.compile("^hmml0[2-3].{3,}\\.html$").matcher(html).find();
	}

	/**
	 * LiveMembersアプリ マルチログイン対応
	 *  true:対応済
	 *  false:未対応
	 * @return
	 */
	private boolean isLmappMultiLogin() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_LMAPP_MULTI_LOGIN));
	}

}
