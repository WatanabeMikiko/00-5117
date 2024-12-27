package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LiveMembers店舗追加認証
 * @author shirokawa
 */
public class Hmms08512Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08512Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08512Logic hmms08512Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08512Page> prerender() throws Exception {

		try{
			// 顧客LiveMembersアプリ登録情報追加
			this.addKokyakuLmappRegistration();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 顧客LiveMembersアプリ登録情報追加
	 */
	private void addKokyakuLmappRegistration() throws Exception {

		Integer retCd = RET_OK;

		String appPassword = null;

		//オリーブスパカスタマイズ用
		String prefectures = null;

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
			// requestパラメータより、本人認証を取得。
			String authentication = this.request.getParameter( "authentication" );
			// requestパラメータより、パスワードを取得。(新規LM登録用)
			String kyaPassword = this.request.getParameter( "kyaPassword" );
			// requestパラメータより、Firebase Cloud Messagingの登録トークンを取得。
			String fcmToken = this.request.getParameter( "fcmToken" );
			// requestパラメータより、端末機種情報を取得。
			String modelInfo = this.request.getParameter( "modelInfo" );

			//入力チェック
			OfficeDto office = this.hmms08512Logic.getOffice(companyCd, officeCd);
			if(office == null) {
				throw new Exception("該当店舗なし companyCd:" + companyCd + " officeCd:" + officeCd);
			}
			KokyakuDto kokyaku = this.hmms08512Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08512Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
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
			if(!this.hmms08512Logic.authenticationConfirmation(kokyaku, authentication)) {
				throw new AuthFailException("本人認証失敗 companyCd:" + companyCd + " officeCd:" + officeCd + " kokyakuCd:" + kokyakuCd + " authentication:" + authentication);
			}

			//データインサート
			KokyakuLmappRegistrationDto kokyakuLmappRegistration =
					this.hmms08512Logic.addKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, fcmToken, modelInfo);

			appPassword = kokyakuLmappRegistration.getAppPassword();

			if(this.isCustomizeOlivespa(companyCd)) {
				prefectures = GrStr.convNull(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, office.getOfAddCd()), "東京都");
			}

			//LM未登録の場合パスワードを設定する。
			if(updateKyaPassFlag) {
				this.hmms08512Logic.updateKyaPass(companyCd, kokyakuCd, kyaPassword, Integer.valueOf(kokyakuCd).toString());
			}

			//マイ店舗未設定の場合登録店舗で設定する。
			if(kokyaku.getKyaMyTenpo() == null) {
				this.hmms08512Logic.updateKyaMyTenpo(companyCd, kokyakuCd, officeCd, Integer.valueOf(kokyakuCd).toString());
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
		if(appPassword != null)map.put("appPassword", appPassword);
		if(prefectures != null)map.put("prefectures", prefectures);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}

}
