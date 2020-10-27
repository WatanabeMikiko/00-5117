package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import net.arnx.jsonic.JSON;

/**
 * LiveMembersプッシュ通知の顧客チェック
 * @author shirokawa
 */
public class Hmms08518Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08518Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08518Logic hmms08518Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08518Page> prerender() throws Exception {

		try{
			//プッシュ通知の顧客チェック
			this.checkPushKokyaku();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * プッシュ通知の顧客チェック
	 */
	private void checkPushKokyaku() throws Exception {

		Integer retCd = RET_OK;
		Integer kokyakuCd = null;

		try {

			if(!this.isLmappMultiLogin()) {
				throw new Exception("LiveMembersアプリ リリース前");
			}

			// requestパラメータより、会社コードを取得。
			Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、プッシュ通知から開くパラメータを取得。
			String openParam = this.request.getParameter( "openParam" );
			// requestパラメータより、顧客コード候補リストを取得。
			String kokyakuCdListString = this.request.getParameter( "kokyakuCdList" );

			List<Integer> kokyakuCdParamList = this.hmms08518Logic.splitKokyakuCd(kokyakuCdListString, logger);
			kokyakuCd = this.hmms08518Logic.getPushKokyakuCd(companyCd, officeCd, openParam, kokyakuCdParamList);
			if(kokyakuCd == null)retCd = RET_WARN1;
		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(kokyakuCd != null)map.put("kokyakuCd", kokyakuCd);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
}
