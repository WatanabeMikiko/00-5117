/**
 * 
 */
package jp.co.groony.hm.web.hmmh;

import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmLogic;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.hm.logic.HmTantouEigyouLogic;

/**
 * 画面ロジッククラスのサブシステム階層スーパークラス
 * [Hmmnサブシステム]
 * @author ootsubo
 *
 */
public abstract class HmmhLogic extends HmLogic {

	/**
	 * HttpSession
	 */
	public HttpSession session;
	
	/**
	 * 担当営業処理共通ロジック
	 */
	public transient HmTantouEigyouLogic hmTantouEigyouLogic;
	
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;
	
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
	
}