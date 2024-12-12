package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.transaction.Status;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersオリーブスパ用アプリ新規登録
 * @author shirokawa
 */
public class Hmms08553Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08553Page.class);

	/**
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08553Logic hmms08553Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08553Page> prerender() throws Exception {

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
		Integer retCompanyCd = null;
		Integer retKokyakuCd = null;

		try {

			//会社チェック
			Integer companyCd = this.hmms08553Logic.getOlivespaCompanyCd();
			if(companyCd == null) {
				throw new Exception("オリーブパ会社コードのパラメータなし");
			}
			CompanyDto company = this.hmms08553Logic.getCompany(companyCd);
			if(company == null) {
				throw new Exception("オリーブパ該当会社なし companyCd:" + companyCd);
			}
			if(!this.isCustomizeOlivespa(companyCd)) {
				throw new Exception("オリーブスパカスタマイズが無効 companyCd:" + companyCd);
			}

			// requestパラメータより、顧客名 姓を取得。
			String kyaNameSei = this.request.getParameter( "kyaNameSei" );
			// requestパラメータより、顧客名 名を取得。
			String kyaNameMei = this.request.getParameter( "kyaNameMei" );
			// requestパラメータより、顧客名 フリガナを取得。
			String kyaFurigana = this.request.getParameter( "kyaFurigana" );
			// requestパラメータより、メールアドレスを取得。
			String kyaMailAddress = this.request.getParameter( "kyaMailAddress" );
			// requestパラメータより、パスワードを取得。
			String kyaPassword = this.request.getParameter( "kyaPassword" );
			// requestパラメータより、携帯番号を取得。
			String kyaMTel = this.request.getParameter( "kyaMTel" );
			// requestパラメータより、性別を取得。
			String kyaSex = this.request.getParameter( "kyaSex" );
			// requestパラメータより、Firebase Cloud Messagingの登録トークンを取得。
			String fcmToken = this.request.getParameter( "fcmToken" );
			// requestパラメータより、端末機種情報を取得。
			String modelInfo = this.request.getParameter( "modelInfo" );

			//入力チェック（必須）
			if(GrStr.isBlank(kyaNameSei)){
				throw new Exception("パラメータ不足 kyaNameSei:" + kyaNameSei);
			}
			if(GrStr.isBlank(kyaFurigana)) {
				throw new Exception("パラメータ不足 kyaFurigana:" + kyaFurigana);
			}
			if(GrStr.isBlank(kyaMailAddress)) {
				throw new Exception("パラメータ不足 kyaMailAddress:" + kyaMailAddress);
			}
			if(GrStr.isBlank(kyaPassword)) {
				throw new Exception("パラメータ不足 kyaPassword:" + kyaPassword);
			}
			if(GrStr.isBlank(fcmToken)) {
				throw new Exception("パラメータ不足 fcmToken:" + fcmToken);
			}
			if(GrStr.isBlank(modelInfo)) {
				throw new Exception("パラメータ不足 modelInfo:" + modelInfo);
			}

			//入力チェック（文字数）
			if(GrStr.isLengthOver(kyaNameSei, 50)) {
				throw new Exception("文字数オーバー kyaNameSei:" + kyaNameSei);
			}
			if(GrStr.isLengthOver(kyaNameMei, 50)) {
				throw new Exception("文字数オーバー kyaNameMei:" + kyaNameMei);
			}
			if(GrStr.isLengthOver(kyaFurigana, 100)) {
				throw new Exception("文字数オーバー kyaFurigana:" + kyaFurigana);
			}
			if(GrStr.isLengthOver(kyaMailAddress, 100)) {
				throw new Exception("文字数オーバー kyaMailAddress:" + kyaMailAddress);
			}
			if(GrStr.isLengthOver(kyaPassword, 30)) {
				throw new Exception("文字数オーバー kyaPassword:" + kyaPassword);
			}
			if(GrStr.isLengthOver(kyaMTel, 30)) {
				throw new Exception("文字数オーバー kyaMTel:" + kyaMTel);
			}

			//入力チェック（パターン）
			if(!GrStr.isMatchRegularExpression(kyaFurigana, HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO)) {
				throw new Exception("パターン不適合 kyaFurigana:" + kyaFurigana);
			}
			if(!GrStr.isMatchRegularExpression(kyaMailAddress, HmConst.EMAIL_VALIDATOR_PATTERN_CHECK)) {
				throw new Exception("パターン不適合 kyaMailAddress:" + kyaMailAddress);
			}
			if(!GrStr.isMatchRegularExpression(kyaPassword, HmConst.PATTERN_HNKAKU_EISUJI)) {
				throw new Exception("パターン不適合 kyaPassword:" + kyaPassword);
			}
			if(!GrStr.isMatchRegularExpression(kyaMTel, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)) {
				throw new Exception("パターン不適合 kyaMTel:" + kyaMTel);
			}

			//性別チェック（未設定、1(男)、2(女)の場合OK）
			if(!GrStr.isBlank(kyaSex) && !HmConst.SEX_MAN.equals(kyaSex) && !HmConst.SEX_WOMAN.equals(kyaSex)) {
				throw new Exception("性別不適合 kyaSex:" + kyaSex);
			}

			//メールアドレス登録済み
			if(this.hmms08553Logic.isExistsKyaMailAddress(companyCd, kyaMailAddress)) {
				throw new MailRegisteredException("メールアドレスが登録済み kyaMailAddress:" + kyaMailAddress);
			}

			//問題発生時ロールバックできるようにトランザクションを開始する
			if(Status.STATUS_ACTIVE != this.userTransaction.getStatus()){
				this.userTransaction.begin();
			}

			//データインサート（顧客）
			KokyakuDto kokyaku = this.hmms08553Logic.addKokyaku(companyCd, kyaNameSei, kyaNameMei, kyaFurigana, kyaMailAddress, kyaPassword, kyaMTel, kyaSex);

			//データインサート（顧客LiveMembersアプリ登録情報）
			registrationMapList = this.hmms08553Logic.addKokyakuLmappRegistrationAllOffice(companyCd, kokyaku.getKokyakuCd(), fcmToken, modelInfo);

			retCompanyCd = companyCd;
			retKokyakuCd = kokyaku.getKokyakuCd();

			//コミット
			this.userTransaction.commit();

		}catch(MailRegisteredException e) {
			//トランザクション開始以降にスローされないためロールバック処理は省略
			//その他エラー
			retCd = RET_WARN1;
			//サーバ側の処理としては正常なのでinfoでログ出力する
			logger.info(e.getMessage());
		}catch(Exception e) {
			//ロールバック
			if(Status.STATUS_ACTIVE == this.userTransaction.getStatus()){
				this.userTransaction.rollback();
			}
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(retCompanyCd != null)map.put("companyCd", retCompanyCd);
		if(retKokyakuCd != null)map.put("kokyakuCd", retKokyakuCd);
		if(registrationMapList != null)map.put("registrationList", registrationMapList);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}

}
