package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersオリーブスパ用店舗一覧取得
 * @author shirokawa
 */
public class Hmms08551Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08551Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08551Logic hmms08551Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08551Page> prerender() throws Exception {

		try{
			// 店舗一覧取得
			this.officeList();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 店舗一覧取得
	 */
	private void officeList() throws Exception {

		Integer retCd = RET_OK;

		List<Integer> officeCdList = null;

		try {

			// requestパラメータより、会社コードを取得。
			Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
			// requestパラメータより、アプリ用パスワードを取得。
			String appPassword = this.request.getParameter( "appPassword" );

			//入力チェック
			OfficeDto office = this.hmms08551Logic.getOffice(companyCd, officeCd);
			if(office == null) {
				throw new Exception("該当店舗なし companyCd:" + companyCd + " officeCd:" + officeCd);
			}
			if(!this.isCustomizeOlivespa(companyCd)) {
				throw new Exception("オリーブスパカスタマイズが無効");
			}
			KokyakuDto kokyaku = this.hmms08551Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08551Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new Exception("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08551Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			if(!HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				throw new Exception("アプリ状態区分 利用中以外 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " appStatusKbn:" + kokyakuLmappRegistration.getAppStatusKbn());
			}

			officeCdList = this.hmms08551Logic.getOfficeCdList(companyCd);

		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(officeCdList != null)map.put("officeCdList", officeCdList);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}

}
