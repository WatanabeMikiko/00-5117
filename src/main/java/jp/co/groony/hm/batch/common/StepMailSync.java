/**
 *
 */
package jp.co.groony.hm.batch.common;

/**
 *
 * ステップメール送信スレッドと同期
 *
 * @author h.ikemoto
 *
 */
public interface StepMailSync {


	/**
	 * メール一件ごとの送信エラー時に子スレッドから実行される
	 */
	public void setSendErrFlg(String domainName);

	/**
	 * メール一件ごとの例外発生時に子スレッドから実行される
	 */
	public void setExceptionFlg(String domainName);

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public void addTotalSendEndCnt(String domainName);

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public void addTotalSendErrCnt(String domainName);

	/**
	 * 子スレッドの生成時に実行される
	 *
	 */
	public void addSync(String domainName);

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public void delSync(String domainName);

	/**
	 * 子スレッドの終了まで待機する
	 *
	 */
	public void waitSync();
}
