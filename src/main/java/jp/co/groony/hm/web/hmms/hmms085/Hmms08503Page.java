package jp.co.groony.hm.web.hmms.hmms085;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * LiveMembersアプリ用 パスワードリマインダ
 *
 * @author ikemoto
 */
public class Hmms08503Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08503Page.class);

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08503Logic hmms08503Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08503Page> prerender() throws Exception {

		if (kokyakuCd == null) {
			logger.error("LiveMembersアプリ用 パスワードリマインダ：顧客コード無し");
			return null;
		}

		try{

			//パスワード送信
			String response = this.hmms08503Logic.reminde(this.kokyakuCd, this.officeCd);

			//処理結果出力
			this.responseWrite(response);

			// レスポンス出力が完了したことを通知する。
			this.responseComplete();

		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

}
