/**
 * 
 */
package jp.co.groony.hm.interceptor;

import jp.co.groony.hm.dto.TantouEigyouDto;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

/**
 * HMMNログインインターセプター
 * @author T.Anzawa
 *
 */
public class HmmnLoginInterceptor extends AbstractInterceptor{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6802966328623888735L;
	
	/**
	 * 担当営業ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	private TantouEigyouDto tantouEigyouDto;
	
	/**
	 * invokeの実装
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {

		//ログインのチェック
		if(null == this.tantouEigyouDto.getTaEigyoCd()){
			//[未ログイン]→ログイン画面に遷移
			//インターセプトされたメソッドの戻り値の型によって、ここで返す戻り値も変わる。
			if( "java.lang.String".equals((invocation.getMethod().getReturnType().getName())) ) {
				return "hmmn_hmmn000_Hmmn00000";
			} else {
				return jp.co.groony.hm.web.hmmn.hmmn000.Hmmn00000Page.class;
			}
		}else{
			//[ログイン中]→インターセプトしたメソッドの実行
			return invocation.proceed();
		}
	}

	public TantouEigyouDto getTantouEigyouDto() {
		return tantouEigyouDto;
	}

	public void setTantouEigyouDto(TantouEigyouDto tantouEigyouDto) {
		this.tantouEigyouDto = tantouEigyouDto;
	}



}
