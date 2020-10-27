package jp.co.groony.hm.util.exception;


/**
 * 
 * セッション切れによりログイン情報が
 * 失われた際に発生させるエラー
 * @author ootsubo
 *
 */
public class HmmhSessionTimeoutException extends RuntimeException {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3871235973068078476L;
}
