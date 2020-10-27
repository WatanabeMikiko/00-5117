/**
 * 
 */
package jp.co.groony.hm.interceptor;


import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.hm.web.hmmk.hmmk001.Hmmk00100Page;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

/**
 * モバイル－顧客ログインインターセプター
 * @author fukuie
 *
 */
public class HmmkLoginInterceptor extends AbstractInterceptor{

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3479687236336931771L;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 顧客
	 * ※本コンポーネントはセッションスコープです。
	 */
	private KokyakuLoginDto kokyakuLoginDto;
	
	/**
	 * 販促ユーザTBL DAO
	 */
	public KokyakuLoginDao kokyakuLoginDao;
	
	/**
	 * HttpSession
	 */
	public HttpSession session;
	
	/**
	 * ServletContext
	 */
	public ServletContext context;
	
	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;
	
	/**
	 * HttpServletResponse
	 */
	public HttpServletResponse response;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * invokeの実装
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {
		
		this.session.setAttribute( HmConst.LOGOUT_STATUS, false );
		
		//遷移元チェック
		String referer = request.getHeader("Referer");
		HmmkPage HmmkPage = (HmmkPage)invocation.getThis();
//		//遷移元なし
//		if( referer == null ) {
//			this.getCoKyaCd(invocation);
//			return Hmmk00100Page.class;			
//		}
		//遷移元なし
		if( referer != null ) {
			//hmmk以外からの遷移
			String[] path = referer.split( "/" );
			if( -1 == path[5].indexOf( HmConst.HMMK_PREVIOUS_VIEWID_ERROR ) ) {
				this.getCoKyaCd(invocation);
				return Hmmk00100Page.class;
			}
			//ログイン画面からの遷移
			if( -1 != path[7].indexOf( HmConst.HMMK_LOGIN_PAGE )) {
				if( !HmmkPage.loginFlg ) {
					this.getCoKyaCd(invocation);
					return Hmmk00100Page.class;
				}
			} 
		}
		
		//ログインのチェック
		if( null == this.kokyakuLoginDto || 
				null == this.kokyakuLoginDto.getKokyakuCd() ) {
			
			//セッションから取得
			this.kokyakuLoginDto = (KokyakuLoginDto)session.getAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY);
			if ( null == this.kokyakuLoginDto || null == this.kokyakuLoginDto.getKokyakuCd()) {
				
				this.getCoKyaCd(invocation);
//				throw new HmmkSessionTimeoutException();
				return Hmmk00100Page.class;
			}
			
		}

		//[ログイン中]→インターセプトしたメソッドの実行
		return invocation.proceed();
	}
	
	/**
	 * セッション内に会社コードと顧客コードを保存
	 * @author fukuie
	 * @param invocation
	 */
	private void getCoKyaCd(MethodInvocation invocation){
		
		// サブミットボタンのとき
		HmmkPage hmmkPage = (HmmkPage)invocation.getThis();
		// リンクのとき、リンクパラメータから取得
		String paramCd = this.request.getQueryString();
		
		this.kokyakuLoginDto = new KokyakuLoginDto();
		
		if(paramCd == null){
			// サブミットボタン
			this.kokyakuLoginDto.setCompanyCd(hmmkPage.sessionCompanyCd);
			this.kokyakuLoginDto.setKokyakuCd(hmmkPage.sessionKokyakuCd);
		}else{
			/* リンクパラメータ */
			
			// パラメータを分ける
			String[] para = paramCd.split("&");
			Integer comCd = null;
			Integer kyaCd = null;
			Integer pramCount= 0;
			// パラメータの個数分繰り返し
			for(int cnt = 0;cnt<para.length;cnt++){
				// パラメータの中から会社コード検索
				if(para[cnt].matches("sessionCompanyCd=.*")){
					String company = para[cnt].split("=")[1];
					comCd = Integer.parseInt(company);
					pramCount++;
				}
				if(para[cnt].matches("sessionKokyakuCd=.*")){
					String kokyaku = para[cnt].split("=")[1];
					kyaCd = Integer.parseInt(kokyaku);
					pramCount++;
				}
				if (pramCount >= 2) break;
			}
			// Dtoにセット
			this.kokyakuLoginDto.setCompanyCd(comCd);
			this.kokyakuLoginDto.setKokyakuCd(kyaCd);
		}
		// sessionにセット
//		this.session.setAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);
		
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	public KokyakuLoginDto getKokyakuLoginDto() {
		return kokyakuLoginDto;
	}

	public void setKokyakuLoginDto(KokyakuLoginDto kokyakuLoginDto) {
		this.kokyakuLoginDto = kokyakuLoginDto;
	}

	/**
	 * @param session 設定する session
	 */
	public void setSession(HttpSession session) {
		this.session = session;
	}

}
