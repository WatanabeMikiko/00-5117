package jp.co.groony.hm.web.hmms.hmms087;

import org.apache.log4j.Logger;

/**
 * マーケティングメール ワンクリック購読解除 ページクラス
 * @author m.sano
 */
public class Hmms08700Page extends Hmms087Page {

	/*----------------------------------------------*/
	/* 変数		    								*/
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08700Page.class);

	/*----------------------------------------------*/
	/* ロジック	    								*/
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08700Logic hmms08700Logic;

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08700Page> prerender() throws Exception {

		try {
			// マーケティングメール購読解除
			this.unsubscribeMarketingMail();
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
		}

		return null;
	}

	/**
	 * マーケティングメール購読解除
	 * @throws Exception
	 */
	private void unsubscribeMarketingMail() throws Exception {
		try {
			String param = this.request.getParameter("ckm");
			this.hmms08700Logic.unsubscribeMarketingMail(param);
		} catch(Exception e) {
			throw(e);
		} finally {
			//処理結果出力
			this.responseWrite("unsubscribed.");

			// レスポンス出力が完了したことを通知する。
			this.responseComplete();
		}
	}
}
