package jp.co.groony.hm.web.hmms.hmms084;

/**
 * アプリバージョンが強制アップデートになった場合のExceptionクラス
 * @author sekihara
 */
public class AppVersionException extends Exception {

	/**
	* serialVersionUID
	*/
	private static final long serialVersionUID = 7416412823584341699L;

	public AppVersionException() {

	}

	public AppVersionException(String message) {
		super(message);
	}

	public AppVersionException(Throwable cause) {
		super(cause);
	}

	public AppVersionException(String message, Throwable cause) {
		super(message, cause);
	}
}
