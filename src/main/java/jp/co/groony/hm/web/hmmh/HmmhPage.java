/**
 * 
 */
package jp.co.groony.hm.web.hmmh;

import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;

/**
 * ページクラスのサブシステム階層スーパークラス
 * [Hmmhサブシステム]
 * @author kakuta
 *
 */
public abstract class HmmhPage extends HmPage {
	
	/**
	 * HttpSession
	 */
	public HttpSession session;
	
	/**
	 * コンストラクタ
	 */
	public HmmhPage() {
		super();
		
	}

	/**
	 * レイアウト情報設定
	 *
	 */
	protected void setInfoForLayout(){

		// 不要なメッセージを消去
		this.clearMessages();
	}
	
	/**
	 * セッションの会社コード取得
	 *
	 */
	public Integer getSessionCompanyCd() {
		return (Integer)this.session.getAttribute(HmConst.HMMH_SESSION_COMPANY_CD);
	}

	/**
	 * セッションの会社コード設定
	 *
	 */
	public void setSessionCompanyCd(Integer companyCd) {
		this.session.setAttribute(HmConst.HMMH_SESSION_COMPANY_CD, companyCd);
	}
	
	/**
	 * セッションのオフィスコード取得
	 *
	 */
	public Integer getSessionOfficeCd() {
		return (Integer)this.session.getAttribute(HmConst.HMMH_SESSION_OFFICE_CD);
	}

	/**
	 * セッションのオフィスコード設定
	 *
	 */
	public void setSessionOfficeCd(Integer companyCd) {
		this.session.setAttribute(HmConst.HMMH_SESSION_OFFICE_CD, companyCd);
	}
	
	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit(){
		
		//パラメータ取得
		Integer integerParam = 
			this.hmCommonLogic.getIntegerParam(
					this.getSessionCompanyCd(), null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}
	
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		//パラメータ取得
		Integer integerParam = 
			this.hmCommonLogic.getIntegerParam(
					this.getSessionCompanyCd(), null, "defalt.page.limit");
		return integerParam.intValue();
	}
}
