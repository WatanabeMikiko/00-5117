package jp.co.groony.hm.web.hmms.hmms081;

import org.apache.log4j.Logger;


/**
 * android POS 公開商品コード発行 ページクラス
 * @author shirokawa
 */
public class Hmms08101Page extends Hmms081Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08101Page.class);
	
/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08101Logic hmms08101Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08101Page> prerender() throws Exception {
		
		try{
			// POS端末データ反映処理
			this.syncPosData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * POS端末データ反映処理
	 */
	private void syncPosData() throws Exception {
		
		//requestパラメータのpを取得
		String parameter = this.request.getParameter("p");
		
		String response = this.hmms08101Logic.parameterToResponse(parameter);
		
		//処理結果出力
		this.responseWrite(response);
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
	
}
