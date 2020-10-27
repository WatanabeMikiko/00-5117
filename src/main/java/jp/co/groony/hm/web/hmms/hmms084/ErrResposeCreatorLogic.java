package jp.co.groony.hm.web.hmms.hmms084;

import javax.servlet.http.HttpServletRequest;

/**
 * エラーレスポンス生成ロジッククラス
 * @author k.sekihara
 *
 */
public class ErrResposeCreatorLogic extends ResponseCreatorLogic {
	/**
	 * 結果コード
	 */
	private int resultcode;
	/**
	 * メッセージ
	 */
	private String message;
	/**
	 * 結果
	 */
	private String result;

	

	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		return createResponse(resultcode, message, result);
	}
	
	/**
	 * resultcodeをセットする
	 * @param resultcode
	 */
	public void setResultcode(int resultcode) {
		this.resultcode = resultcode;
	}

	/**
	 * messageをセットする
	 * @param message
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * resultをセットする
	 * @param result
	 */
	public void setResult(String result) {
		this.result = result;
	}

	

}
