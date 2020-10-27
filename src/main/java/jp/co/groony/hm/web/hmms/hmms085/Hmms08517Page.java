package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembers要再認証からの再認証
 * @author shirokawa
 */
public class Hmms08517Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08517Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08517Logic hmms08517Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08517Page> prerender() throws Exception {

		try{
			// 再認証
			this.recertification();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 再認証
	 */
	private void recertification() throws Exception {

		Integer retCd = RET_OK;

		try {

			if(!this.isLmappMultiLogin()) {
				throw new Exception("LiveMembersアプリ リリース前");
			}

			// requestパラメータより、会社コードを取得。
			Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
			// requestパラメータより、アプリ用パスワードを取得。
			String appPassword = this.request.getParameter( "appPassword" );
			// requestパラメータより、本人認証を取得。
			String authentication = this.request.getParameter( "authentication" );

			if(!this.hmms08517Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new Exception("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			KokyakuDto kokyaku = this.hmms08517Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08517Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			if(!HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				throw new Exception("現在アプリ状態区分が要認証以外 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " appStatusKbn:" + kokyakuLmappRegistration.getAppStatusKbn());
			}

			//本人認証
			if(!this.hmms08517Logic.authenticationConfirmation(kokyaku, authentication)) {
				throw new AuthFailException("本人認証失敗 companyCd:" + companyCd + " officeCd:" + officeCd + " kokyakuCd:" + kokyakuCd + " authentication:" + authentication);
			}

			//顧客LiveMembersアプリ登録情報更新（要認証→利用中）
			this.hmms08517Logic.updateAppStatusKbn(kokyakuLmappRegistration, Integer.valueOf(kokyakuCd).toString());

		}catch(AuthFailException e) {
			//認証失敗
			retCd = RET_WARN1;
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

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
}
