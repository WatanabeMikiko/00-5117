package jp.co.groony.hm.web.hmms.hmms081;

import org.apache.log4j.Logger;


/**
 * android POS 売掛金同期済み判定 ページクラス
 * @author kakuta
 */
public class Hmms08103Page extends Hmms081Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08103Page.class);
	
/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08103Logic hmms08103Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08103Page> prerender() throws Exception {
		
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
		
		String response = this.hmms08103Logic.parameterToResponse(parameter);

		logger.info("response:" + response);
		
		//処理結果出力
		this.responseWrite(response);
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
	
}
