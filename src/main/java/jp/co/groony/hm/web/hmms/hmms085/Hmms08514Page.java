package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembers店舗削除
 * @author shirokawa
 */
public class Hmms08514Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08514Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08514Logic hmms08514Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08514Page> prerender() throws Exception {

		try{
			// 店舗削除
			this.deleteKokyakuLmappRegistration();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 店舗削除
	 */
	private void deleteKokyakuLmappRegistration() throws Exception {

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

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08514Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			//存在しない場合はサーバにすでにないのでOKにする
			//存在する場合のみDeleteフラグをtrueに更新
			if(kokyakuLmappRegistration != null) {
				//顧客LiveMembersアプリ登録情報削除
				this.hmms08514Logic.deleteKokyakuLmappRegistration(kokyakuLmappRegistration, Integer.valueOf(kokyakuCd).toString());
			}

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
