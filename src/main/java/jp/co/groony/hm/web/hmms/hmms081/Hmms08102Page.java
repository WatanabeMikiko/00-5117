package jp.co.groony.hm.web.hmms.hmms081;

import org.apache.log4j.Logger;


/**
 * android POS 契約内容送信の受信 ページクラス
 * @author shirokawa
 */
public class Hmms08102Page extends Hmms081Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08102Page.class);
	
/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08102Logic hmms08102Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08102Page> prerender() throws Exception {
		
		try{
			//POS端末からの契約内容受信処理
			this.receiveData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * POS端末からの契約内容受信処理
	 */
	private void receiveData() throws Exception {
		
		//requestパラメータのpを取得
		String parameter = this.request.getParameter("p");
		
		String response = this.hmms08102Logic.parameterToResponse(parameter);
		
		//処理結果出力
		this.responseWrite(response);
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
	
}
