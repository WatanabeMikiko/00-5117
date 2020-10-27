/**
 *
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.Serializable;

/**
 *	イプシロンの戻り値DTO
 *
 */
public class ResultEpsilonDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7231777849608219098L;

	/**
	 * 結果
	 */
    private String result = null;
    /**
     * エラーコード
     */
    private String errCode = null;
    /**
     * エラー内容
     */
    private String errDetail = null;
    /**
     * メモ１
     */
    private String memo1 = null;
    /**
     * メモ２
     */
    private String memo2 = null;
    /**
     * 決済代行リダイレクトURL
     */
    private String redirect = null;
	/**
	 * @return result
	 */
	public String getResult() {
		return result;
	}
	/**
	 * @param result セットする result
	 */
	public void setResult(String result) {
		this.result = result;
	}
	/**
	 * @return errCode
	 */
	public String getErrCode() {
		return errCode;
	}
	/**
	 * @param errCode セットする errCode
	 */
	public void setErrCode(String errCode) {
		this.errCode = errCode;
	}
	/**
	 * @return errDetail
	 */
	public String getErrDetail() {
		return errDetail;
	}
	/**
	 * @param errDetail セットする errDetail
	 */
	public void setErrDetail(String errDetail) {
		this.errDetail = errDetail;
	}
	/**
	 * @return memo1
	 */
	public String getMemo1() {
		return memo1;
	}
	/**
	 * @param memo1 セットする memo1
	 */
	public void setMemo1(String memo1) {
		this.memo1 = memo1;
	}
	/**
	 * @return memo2
	 */
	public String getMemo2() {
		return memo2;
	}
	/**
	 * @param memo2 セットする memo2
	 */
	public void setMemo2(String memo2) {
		this.memo2 = memo2;
	}
	/**
	 * @return redirect
	 */
	public String getRedirect() {
		return redirect;
	}
	/**
	 * @param redirect セットする redirect
	 */
	public void setRedirect(String redirect) {
		this.redirect = redirect;
	}


}
