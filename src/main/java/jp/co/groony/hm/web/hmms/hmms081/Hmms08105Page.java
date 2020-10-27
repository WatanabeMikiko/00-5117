package jp.co.groony.hm.web.hmms.hmms081;

import org.apache.log4j.Logger;


/**
 * android POS 売掛入金取消金額を取得 ページクラス
 * @author kakuta
 */
public class Hmms08105Page extends Hmms081Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08105Page.class);
	
/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08105Logic hmms08105Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08105Page> prerender() throws Exception {
		
		try{
			//POS端末からの受信処理
			this.receiveData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * POS端末からの受信処理
	 */
	private void receiveData() throws Exception {
		
		//requestパラメータのpを取得
		String parameter = this.request.getParameter("p");

		logger.info("parameter:" + parameter);
		
		String response = this.hmms08105Logic.parameterToResponse(parameter);

		logger.info("response:" + response);
		
		//処理結果出力
		this.responseWrite(response);
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
	
}
