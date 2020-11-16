/**
 *
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.Serializable;

/**
 * ベリトランスのpayment key取得戻り値Dto
 *
 * @author m.sano
 */
public class ResultVeritransDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6831322665528264261L;

	/**
	 * payment key
	 */
	private String paymentKey;

	/**
	 * 処理結果コード
	 * format: "R[0CTM][0-9]."
	 */
	private String resultCode;

	/**
	 * 処理のステータス
	 * "success" | "failure"
	 */
	private String status;

	/**
	 * 処理結果の詳細を表すメッセージ
	 */
	private String message;

	/**
	 * payment_keyの有効期限。(YYYYMMDDhhmmss 形式)
	 * エラー発生時は値は返らない
	 */
	private String paymentKeyExpiryTime;

	/**
	 * ベリトランスから返ったHTTPレスポンスコード
	 */
	private Integer httpResponceCode;

	/**
	 * @return paymentKey
	 */
	public String getPaymentKey() {
		return paymentKey;
	}

	/**
	 * @param paymentKey セットする paymentKey
	 */
	public void setPaymentKey(String paymentKey) {
		this.paymentKey = paymentKey;
	}

	/**
	 * @return resultCode
	 */
	public String getResultCode() {
		return resultCode;
	}

	/**
	 * @param resultCode セットする resultCode
	 */
	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}

	/**
	 * @return status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status セットする status
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message セットする message
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return paymentKeyExpiryTime
	 */
	public String getPaymentKeyExpiryTime() {
		return paymentKeyExpiryTime;
	}

	/**
	 * @param paymentKeyExpiryTime セットする paymentKeyExpiryTime
	 */
	public void setPaymentKeyExpiryTime(String paymentKeyExpiryTime) {
		this.paymentKeyExpiryTime = paymentKeyExpiryTime;
	}

	/**
	 * @return httpResponceCode
	 */
	public Integer getHttpResponceCode() {
		return httpResponceCode;
	}

	/**
	 * @param httpResponceCode セットする httpResponceCode
	 */
	public void setHttpResponceCode(Integer httpResponceCode) {
		this.httpResponceCode = httpResponceCode;
	}

	/**
	 * @return serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
