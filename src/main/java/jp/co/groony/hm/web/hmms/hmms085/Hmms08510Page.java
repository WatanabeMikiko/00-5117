package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dto.KokyakuDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembers移行処理
 * @author shirokawa
 */
public class Hmms08510Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08510Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08510Logic hmms08510Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08510Page> prerender() throws Exception {

		try{
			// 移行処理
			this.migration();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 移行処理
	 */
	private void migration() throws Exception {

		Integer retCd = 0;

		ArrayList<HashMap<String, Object>> registrationList = null;

		try {

			if(!this.isLmappMultiLogin()) {
				throw new Exception("LiveMembersアプリ リリース前");
			}

			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
			// requestパラメータより、パスワードを取得。
			String kyaPassword = this.request.getParameter( "kyaPassword" );
			// requestパラメータより、本人認証を取得。
			String authentication = this.request.getParameter( "authentication" );
			// requestパラメータより、Firebase Cloud Messagingの登録トークンを取得。
			String fcmToken = this.request.getParameter( "fcmToken" );
			// requestパラメータより、端末機種情報を取得。
			String modelInfo = this.request.getParameter( "modelInfo" );

			Integer companyCd = this.hmms08510Logic.getCompanyCdByKokyakuCd(kokyakuCd);
			if(companyCd == null) {
				throw new Exception("移行処理 顧客コードから会社コード取得不可 kokyakuCd:" + kokyakuCd);
			}

			KokyakuDto kokyaku = this.hmms08510Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08510Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new UnusableException("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08510Logic.authentication(kokyaku, kyaPassword, authentication)) {
				throw new AuthFailException("認証失敗 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " kyaPassword:" + kyaPassword + " authentication:" + authentication);
			}

			registrationList = this.hmms08510Logic.migrationRegistration(kokyaku, kyaPassword, authentication, fcmToken, modelInfo);

		}catch(UnusableException e) {
			//アプリ利用不可
			retCd = RET_WARN1;
			//サーバ側の処理としては正常なのでinfoでログ出力する
			logger.info(e.getMessage());
		}catch(AuthFailException e) {
			//認証失敗
			retCd = RET_WARN2;
			//サーバ側の処理としては正常なのでinfoでログ出力する
			logger.info(e.getMessage());
		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(registrationList != null)map.put("registrationList", registrationList);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}
}
