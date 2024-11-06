package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersオリーブスパ用初回全店舗追加認証
 * @author shirokawa
 */
public class Hmms08550Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08550Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08550Logic hmms08550Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08550Page> prerender() throws Exception {

		try{
			// 顧客LiveMembersアプリ登録情報追加
			this.addKokyakuLmappRegistrationAllOffice();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 顧客LiveMembersアプリ登録情報全店舗追加
	 */
	private void addKokyakuLmappRegistrationAllOffice() throws Exception {

		Integer retCd = RET_OK;

		List<Map<String, Object>> registrationMapList = null;

		try {

			// requestパラメータより、会社コードを取得。
			Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
			// requestパラメータより、本人認証を取得。
			String authentication = this.request.getParameter( "authentication" );
			// requestパラメータより、パスワードを取得。(新規LM登録用)
			String kyaPassword = this.request.getParameter( "kyaPassword" );
			// requestパラメータより、Firebase Cloud Messagingの登録トークンを取得。
			String fcmToken = this.request.getParameter( "fcmToken" );
			// requestパラメータより、端末機種情報を取得。
			String modelInfo = this.request.getParameter( "modelInfo" );

			//入力チェック
			OfficeDto office = this.hmms08550Logic.getOffice(companyCd, officeCd);
			if(office == null) {
				throw new Exception("該当店舗なし companyCd:" + companyCd + " officeCd:" + officeCd);
			}
			if(!this.isCustomizeOlivespa(companyCd)) {
				throw new Exception("オリーブスパカスタマイズが無効 companyCd:" + companyCd);
			}
			KokyakuDto kokyaku = this.hmms08550Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08550Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new UnusableException("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			boolean updateKyaPassFlag = false;
			//LM登録済みか？（パスワードが設定されているか？）
			if(!GrStr.isBlank(kokyaku.getKyaPass())) {
				//LM登録済みの場合、パラメータの顧客パスワードは不要。
				if(!GrStr.isBlank(kyaPassword)) {
					throw new Exception("顧客パスワード設定済 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " kyaPassword:" + kyaPassword);
				}
			}else {
				//LM未登録の場合、パラメータの顧客パスワードは必須。
				if(GrStr.isBlank(kyaPassword)) {
					throw new Exception("顧客パスワード未設定 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " kyaPassword:" + kyaPassword);
				}else {
					updateKyaPassFlag = true;
				}
			}

			if(GrStr.isBlank(fcmToken)) {
				throw new Exception("FCMトークンなし companyCd:" + companyCd + " officeCd:" + officeCd + " kokyakuCd:" + kokyakuCd + " fcmToken:" + fcmToken);
			}
			if(GrStr.isBlank(modelInfo)) {
				throw new Exception("端末機種情報なし companyCd:" + companyCd + " officeCd:" + officeCd + " kokyakuCd:" + kokyakuCd + " modelInfo:" + modelInfo);
			}

			//本人認証
			if(!this.hmms08550Logic.authenticationConfirmation(kokyaku, authentication)) {
				throw new AuthFailException("本人認証失敗 companyCd:" + companyCd + " officeCd:" + officeCd + " kokyakuCd:" + kokyakuCd + " authentication:" + authentication);
			}

			//データインサート
			registrationMapList = this.hmms08550Logic.addKokyakuLmappRegistrationAllOffice(companyCd, kokyakuCd, fcmToken, modelInfo);

			//LM未登録の場合パスワードを設定する。
			if(updateKyaPassFlag) {
				this.hmms08550Logic.updateKyaPass(companyCd, kokyakuCd, kyaPassword, Integer.valueOf(kokyakuCd).toString());
			}

			//マイ店舗未設定の場合登録店舗で設定する。
			if(kokyaku.getKyaMyTenpo() == null) {
				this.hmms08550Logic.updateKyaMyTenpo(companyCd, kokyakuCd, officeCd, Integer.valueOf(kokyakuCd).toString());
			}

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
		if(registrationMapList != null)map.put("registrationList", registrationMapList);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}

}
