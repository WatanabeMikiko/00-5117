/**
 *
 */
package jp.co.groony.hm.batch.statical.hmmk.hmmk000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.mail.AuthenticationFailedException;
import javax.mail.Message;
import javax.mail.MessagingException;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KaiinMailRegisterDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PCouponTicketDto;
import jp.co.groony.hm.dto.PointAddAddDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrMailReceiver;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrStr;

/**
 * 会員登録空メール受信処理
 * @author shirokawa
 */
public class Hmmk000EmpKaiinMailReceiver extends GrMailReceiver {

	private static Logger clog = Logger.getLogger(Hmmk00004STask.class);

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * 会員メール登録Dao
	 */
	public KaiinMailRegisterDao kaiinMailRegisterDao;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * ポイント付与Dao
	 */
	public PointAddAddDao pointAddAddDao;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuLoginDao kokyakuLoginDao;

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 会社TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * 発行クーポン券DAO
	 */
	public PCouponTicketDao pCouponTicketDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 予約ページ設定DAO
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;

	public int cnt = 0;
	public boolean retryFlg = false;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public Hmmk000EmpKaiinMailReceiver() {
		super();

		// システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();
	}

	/**
	 * 初期処理
	 *
	 */
	public void init() {

		this.smtpHost = this.hmCommonLogic.getStrParam( null, null, "smtp.address" );		// SMTPサーバアドレス
		this.pop3Host = this.hmCommonLogic.getStrParam( null, null, "pop3.address" );		// POP3サーバアドレス
		this.pop3Port = this.hmCommonLogic.getStrParam( null, null, "pop3.port" );		// POP3ポート
		this.pop3Account = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMK000_EMP_KAIIN_MAIL_RECIVER_ACOUNT ); 										// POP3アカウント
		this.pop3Password = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMK000_EMP_KAIIN_MAIL_RECIVER_ACOUNT_PASS );									// POP3パスワード
		this.pop3ConnectionTimeout =
			this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" );		// POP3コネクションタイムアウト
		this.pop3Timeout = this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" );	// POP3タイムアウト
		this.authFlg = "true";																// 認証必要の有無
		this.rcvFolderName =
			this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" );			// POP3受信フォルダ名
		this.mailEncode = this.hmCommonLogic.getStrParam( null, null, "mail.encode" );	// 文字エンコード

		this.pop3sFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam( null, null, "pop3.using.pop3s"));	// POP3Sフラグ
		this.debugFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam( null, null, "Hmmk010HtbMailReceiver.debugflg" )) ? "true" : "false";	// デバッグの有無

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();
	}

	/**
	 *　メッセージ処理
	 *  ※業務子クラスで実装する。
	 *  (メッセージコンテンツ処理メソッド事足りるので必要ないと思われるメソッド)
	 */
	protected void messageProc( Message message )
	throws MessagingException, IOException {

		this.subjectInfo(message);
		String subj = this.getSubject();
		this.fromInfo(message);
		String fromAdd = this.getFromAdd();
		Integer kaiinMailRegisterNo;
		KaiinMailRegisterDto kmrDto;

		//会員メール登録番号取得
		try{
			String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
			kaiinMailRegisterNo = GrDes.byteToInt( GrDes.decrypt(GrBase64.decryptBASE64Url(subj), key) );
		}catch(Exception e){
			clog.warn("会員メール登録番号復号化失敗：件名［" + subj + "］差出人［" + fromAdd + "］");
			return;
		}

		//会員メール登録Dto取得
		try{
			kmrDto = this.kaiinMailRegisterDao.selectById(kaiinMailRegisterNo);
		}catch(Exception e){
			clog.error("会員メール登録取得失敗：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
			this.exceptionPrint( e );
			return;
		}

		try{
			//受付済みエントリでないか？（メールアドレスが入っていない）
			if(!GrStr.isBlank(kmrDto.getKyaMailAddress())){
				//受付済み
				clog.warn("登録受付済みメール受信：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
				return;
			}
			if(HmConst.KAIIN_MAIL_REGISTER_KBN_NEW.equals(kmrDto.getKaiinMailRegisterKbn())){
				//新規会員
				//登録済みでないか？
				int pointAddCnt = this.pointAddAddDao.selectCntBySubSalesNo(kmrDto.getCompanyCd(), kmrDto.getOfficeCd(), kmrDto.getSalTermId(), kmrDto.getSalesNo());
				if(pointAddCnt > 0){
					//登録済み
					clog.warn("会員登録済みメール受信（新規）：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
					return;
				}
				//メールアドレスを登録する
				kmrDto.setKyaMailAddress(fromAdd);
				kmrDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				this.kaiinMailRegisterDao.update(kmrDto);
				//会員登録処理
				this.newKaiinRegister(kmrDto);
			}
			else if(HmConst.KAIIN_MAIL_REGISTER_KBN_EXISTING.equals(kmrDto.getKaiinMailRegisterKbn())){
				//既存会員
				//会員番号が登録されているかチェックする
				int cnt = this.kokyakuDao.selectCntByKaiinNo(kmrDto.getCompanyCd(), kmrDto.getKyaKaiinNo());
				if(cnt == 0){
					//会員が登録されていないためエラー
					clog.warn("会員番号無し（既存）：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
					return;
				}else if(cnt > 1){
					//会員番号が重複しているためエラー
					clog.warn("会員番号重複（既存）：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
					return;
				}
				//パスワード入力済みチェック
				KokyakuDto kokyakuDto = this.kokyakuDao.selectByKaiinNo(kmrDto.getCompanyCd(),kmrDto.getKyaKaiinNo());
				if(!(kokyakuDto.getKyaPass() == null || "".equals(kokyakuDto.getKyaPass()))){
					//パスワード登録済み
					clog.warn("会員登録済みメール受信（既存）：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
					return;
				}
				//メールアドレスを登録する
				kmrDto.setKyaMailAddress(fromAdd);
				kmrDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				this.kaiinMailRegisterDao.update(kmrDto);
				//会員登録処理
				this.existingKaiinRegister(kmrDto);
			}
//			else if(HmConst.KAIIN_MAIL_REGISTER_KBN_MODIFY.equals(kmrDto.getKaiinMailRegisterKbn())){
//				return;
//			}
			else{
				clog.warn("会員メール登録区分エラー：会員メール登録区分［" + kmrDto.getKaiinMailRegisterKbn() + "］会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
				return;
			}
		}catch(Exception e){
			clog.error("会員メール登録処理エラー：会員メール番号［" + kaiinMailRegisterNo.toString() + "］件名［" + subj + "］差出人［" + fromAdd + "］");
			this.exceptionPrint( e );
			return;
		}

	}

	/**
	 * メールに表示する店舗名の設定により店舗名を返す
	 *
	 * @param companyDto
	 * @param officeDto
	 * @param reservationTextManagementDto
	 * @return
	 */
	private String getShopName(CompanyDto companyDto, OfficeDto officeDto, ReservationTextManagementDto reservationTextManagementDto) {

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		if (companyDto != null) {
			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(companyDto), "");
		}
		String ofName = "";
		if (officeDto != null) {
			ofName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		shopName = ofName;
		switch (mailTenpoNameKbn) {
		//店舗名のみ
		case 1:
			break;
		//会社名 店舗名
		case 2:
			shopName = coKaiinSyaMei + " " + ofName;
			break;
		//会社名のみ
		case 3:
			shopName = coKaiinSyaMei;
			break;
		}

		return shopName;
	}

	/**
	 * 新規会員登録
	 * @param kmrDto
	 * @throws IOException
	 */
	private void newKaiinRegister(KaiinMailRegisterDto kmrDto)throws IOException{

		CompanyDto companyDto = this.companyDao.selectById(kmrDto.getCompanyCd());
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(kmrDto.getCompanyCd(), kmrDto.getOfficeCd());

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(kmrDto.getCompanyCd(), kmrDto.getOfficeCd());

		//店舗名
		String shopName = this.getShopName(companyDto, officeDto, reservationTextManagementDto);

		//顧客追加
		KokyakuDto kokyakuDto = this.insertKokyaku(kmrDto);

		//ポイント付与追加
		this.insertPointAddAdd(kmrDto, kokyakuDto);

		//登録完了メール送信
		String sendMadd = kmrDto.getKyaMailAddress();
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス
		String fromName = shopName;													// 送信者表示名

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.subject");
		subject = this.replaceMessage(subject, companyDto, officeDto, null, null, shopName);

		// 本文
		String text = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.text");
		text = this.replaceMessage(text, companyDto, officeDto, kokyakuDto, null, shopName);

		//メール送信
		//テキストメール
		this.hmMailSender.setSmtpSvrInfo();
		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendMadd);
		//送信情報設定
		this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
		//送信
		this.hmMailSender.sendSimpleMail();

		//新規会員用クーポンが設定されている場合にはクーポンを発行する。
		try{
			this.createPCoupon(companyDto, officeDto, kokyakuDto, kmrDto);
		}catch(Exception e){
			clog.warn("新規会員用クーポン設定エラー：会員メール登録番号［" + kmrDto.getKaiinMailRegisterNo().toString() + "］");
			this.exceptionPrint( e );
		}
	}

	/**
	 * メッセージのキーワード置き換え
	 * @author kakuta
	 *
	 * @param message
	 * @param companyDto
	 * @param officeDto
	 * @param kokyakuDto
	 * @param posSystemManageDto
	 * @param shopName メールに表示する店舗名
	 * @return
	 * @throws IOException
	 */
	protected String replaceMessage(
			String message, CompanyDto companyDto, OfficeDto officeDto,
			KokyakuDto kokyakuDto, PCouponTicketDto pCouponTicketDto, String shopName) throws IOException {

		if (message == null) {
			return null;
		}

		message = message.replace("{shopName}", shopName);

		String reservationMessage = "";
		String pointActiveMessage = "";
		if (companyDto != null) {
			//message = message.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));

			if (companyDto.getCompanyCd() != null) {

				reservationMessage =
					this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.text.reservationMessage.false");

				if (officeDto.getOfficeCd() != null) {

    				//会員ページ予約の有効・無効によりメッセージを変更する。
    				if (this.reservationTextManagementDao.selectCountByKaiinPageReservationFlag(companyDto.getCompanyCd(), officeDto.getOfficeCd()) > 0) {
    					reservationMessage =
    						this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.text.reservationMessage.true");
    				}
				}

				//ポイントシステムの有効・無効によりメッセージを変更する。
				if (posSystemManageDao.selectPointActiveCount(companyDto.getCompanyCd()) > 0) {
					pointActiveMessage =
						this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.text.pointActiveMessage");
				}
			}
		}

		//会員ページ予約のメッセージ置き換え
		message = message.replace("{reservationMessage}", GrStr.nullChanged(reservationMessage, ""));
		//ポイントシステムのメッセージ置き換え
		message = message.replace("{pointActiveMessage}", GrStr.nullChanged(pointActiveMessage, ""));

		if (officeDto != null) {
			//message = message.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			message = message.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			message = message.replace("{ofAddName}",
					GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			message = message.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			message = message.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			message = message.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}

		if (kokyakuDto != null) {
			message = message.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
			String kloginUrl = null;

			// 2018/8/17 会員ランク機能判定用変数追加
			String customizeMemberRank = null;

			// if (kokyakuDto.getCompanyCd() != null && kokyakuDto.getCompanyCd() != null){ （変更前）
			if (kokyakuDto.getCompanyCd() != null){
				// 2018/8/17 会員ランク機能の有無分岐追加
				customizeMemberRank =
						this.hmCommonLogic.getStrParam(kokyakuDto.getCompanyCd(), null, HmConst.CUSTOMIZE_MEMBER_RANK);
				if(HmConst.HM_CUSTOMIZE_ON.equals(customizeMemberRank)){
					// 2018/8/17 追加
					if(officeDto.getOfficeCd() != null){
						// 会員ランク機能が有る場合はLiveMembersURLを設定する
						kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) +
							"llogin/" + kokyakuDto.getCompanyCd().toString() + "/" + officeDto.getOfficeCd().toString() + "/";
					}
				} else {
					if (kokyakuDto.getKokyakuCd() != null){
						// 従来通りの携帯側URL
						kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) +
										"klogin/" + kokyakuDto.getCompanyCd() + "/" + kokyakuDto.getKokyakuCd() + "/";
//						if (kokyakuDto.getCompanyCd() != null && kokyakuDto.getCompanyCd() != null)
//							kloginUrl =
//								HmConst.NEW_LINE + this.hmProp.rPropStr(HmConst.HMMK_WEBAPP_ROOT_PROPKEY) + HmConst.VIEW_FOLDER__NAME + "/" +
//								"hmmk/hmmk001/hmmk00100.html?" +
//								"sessionCompanyCd=" + kokyakuDto.getCompanyCd() + "&sessionKokyakuCd=" + kokyakuDto.getKokyakuCd();

					}
				}
			}
			message = message.replace("{kloginUrl}", GrStr.nullChanged(kloginUrl, ""));
		}

		if (pCouponTicketDto != null) {
			String pctLimit = null;
			if (pCouponTicketDto.isPctLimitFlg() != null && pCouponTicketDto.isPctLimitFlg())
				pctLimit = HmConst.NEW_LINE + "◆ｸｰﾎﾟﾝ期限" + HmConst.NEW_LINE + "{pctLimitDate}" + HmConst.NEW_LINE;
			message = message.replace("{pctLimit}", GrStr.nullChanged(pctLimit, ""));
			message = message.replace("{pctLimitDate}",
					GrStr.nullChanged(GrDate.dateToStr(pCouponTicketDto.getPctLimitDate(), "yyyy年MM月dd日まで"), ""));
			String kcouponUrl = null;
			if (pCouponTicketDto.getCompanyCd() != null && pCouponTicketDto.getOfficeCd() != null
					&& pCouponTicketDto.getTermId() != null && pCouponTicketDto.getPctCouponKey() != null
					&& pCouponTicketDao.getCurrvalPctPrintCouponNoSeq() != null )
				kcouponUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) +
					"kcoupon?couponKey=" + pCouponTicketDto.getCompanyCd() +
					"-" + pCouponTicketDto.getOfficeCd() + "-" + pCouponTicketDto.getTermId() +
					"-" + pCouponTicketDao.getCurrvalPctPrintCouponNoSeq() + "-" + pCouponTicketDto.getPctCouponKey();
//			if (pCouponTicketDto.getCompanyCd() != null && pCouponTicketDto.getOfficeCd() != null
//					&& pCouponTicketDto.getTermId() != null && pCouponTicketDto.getPctCouponKey() != null
//					&& pCouponTicketDao.getCurrvalPctPrintCouponNoSeq() != null )
//				kcouponUrl = this.hmProp.rPropStr(HmConst.HMMK_WEBAPP_ROOT_PROPKEY) + HmConst.VIEW_FOLDER__NAME +
//					"/hmmk/hmmk007/hmmk00700.html?couponKey=" + pCouponTicketDto.getCompanyCd() +
//					"-" + pCouponTicketDto.getOfficeCd() +
//					"-" + pCouponTicketDto.getTermId() +
//					"-" + pCouponTicketDao.getCurrvalPctPrintCouponNoSeq() +
//					"-" + pCouponTicketDto.getPctCouponKey();
			message = message.replace("{kcouponUrl}", GrStr.nullChanged(kcouponUrl, ""));
		}

		return message;
	}

	/**
	 * 既存会員の会員登録
	 * @param kmrDto
	 * @throws IOException
	 */
	private void existingKaiinRegister(KaiinMailRegisterDto kmrDto)throws IOException{

		CompanyDto companyDto = this.companyDao.selectById(kmrDto.getCompanyCd());
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(kmrDto.getCompanyCd(), kmrDto.getOfficeCd());

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(kmrDto.getCompanyCd(), kmrDto.getOfficeCd());

		//店舗名
		String shopName = this.getShopName(companyDto, officeDto, reservationTextManagementDto);

		//顧客情報更新
		KokyakuDto kokyakuDto = this.kokyakuDao.selectByKaiinNo(kmrDto.getCompanyCd(),kmrDto.getKyaKaiinNo());
		kokyakuDto.setKyaNameSei(kmrDto.getKyaNameSei());
		kokyakuDto.setKyaNameMei(kmrDto.getKyaNameMei());
		kokyakuDto.setKyaName(kmrDto.getKyaNameSei() + " " + kmrDto.getKyaNameMei());
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);
		kokyakuDto.setKyaFurigana(kmrDto.getKyaFurigana());
		kokyakuDto.setKyaMailAddress(kmrDto.getKyaMailAddress());
		kokyakuDto.setMakKbn(this.getMakKbn(kmrDto.getKyaMailAddress()));
		kokyakuDto.setMgFlg(true);														//メルマガ購読フラグ
		kokyakuDto.setAfmailFlg(true);													//アフターフォローメール購読フラグ
		kokyakuDto.setNlmailFlg(true);													//ニュースレター購読フラグ
		kokyakuDto.setEnqFlg(true);														//アンケート対象フラグ
		kokyakuDto.setKyaPass(kmrDto.getKyaPass());
		kokyakuDto.setKyaMyTenpo(kmrDto.getOfficeCd());
		kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuDto.setKyaKaiinFirstLoginFlg(true);
		// 性別
		kokyakuDto.setKyaSex(kmrDto.getKyaSex());
		// 生年月日
		kokyakuDto.setKyaBirthday(kmrDto.getKyaBirthday());
		// 電話番号
		kokyakuDto.setKyaTel1(kmrDto.getKyaTel1());
		// 携帯電話番号
		kokyakuDto.setKyaMTel1(kmrDto.getKyaMTel1());
		// 郵便番号
		kokyakuDto.setKyaPostNo1(kmrDto.getKyaPostNo1());
		// 都道府県
		kokyakuDto.setKyaAddCd(kmrDto.getKyaAddCd());
		// 住所１
		kokyakuDto.setKyaAddress1(kmrDto.getKyaAddress1());
		// 住所２
		kokyakuDto.setKyaAddress2(kmrDto.getKyaAddress2());
		// 住所３
		kokyakuDto.setKyaAddress3(kmrDto.getKyaAddress3());
		this.kokyakuDao.update(kokyakuDto);

		//登録完了メール送信
		String sendMadd = kmrDto.getKyaMailAddress();
		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");
		// 送信者表示名
		String fromName = shopName;

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.subject");
		subject = this.replaceMessage(subject, companyDto, officeDto, null, null, shopName);

		// 本文
		String text = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.mail.text");
		text = this.replaceMessage(text, companyDto, officeDto, kokyakuDto, null, shopName);

		//メール送信
		//テキストメール
		this.hmMailSender.setSmtpSvrInfo();
		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendMadd);
		//送信情報設定
		this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
		//送信
		this.hmMailSender.sendSimpleMail();

		//新規会員用クーポンが設定されている場合にはクーポンを発行する。
		try{
			this.createPCoupon(companyDto, officeDto, kokyakuDto, kmrDto);
		}catch(Exception e){
			clog.warn("新規会員用クーポン設定エラー：会員メール登録番号［" + kmrDto.getKaiinMailRegisterNo().toString() + "］");
			this.exceptionPrint( e );
		}
	}

	/**
	 * 顧客追加
	 * @param kmrDto
	 * @return
	 */
	private KokyakuDto insertKokyaku(KaiinMailRegisterDto kmrDto){
		//会員番号を作成
		String kaiinNo = kmrDto.getOfficeCd().toString() + "-0-" +  this.kokyakuLoginDao.getNextvalKyaKaiinNoSeq();

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(kmrDto.getCompanyCd());
		kokyakuDto.setKyaKaiinNo(kaiinNo);
		kokyakuDto.setKyaNameSei(kmrDto.getKyaNameSei());
		kokyakuDto.setKyaNameMei(GrStr.isBlank(kmrDto.getKyaNameMei()) ? "" : kmrDto.getKyaNameMei());
		if (GrStr.isBlank(kmrDto.getKyaNameMei())) {
			kokyakuDto.setKyaName(kmrDto.getKyaNameSei());
		} else {
			kokyakuDto.setKyaName(kmrDto.getKyaNameSei() + " " + kmrDto.getKyaNameMei());
		}
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);
		kokyakuDto.setKyaFurigana(kmrDto.getKyaFurigana());
		kokyakuDto.setKyaMailAddress(kmrDto.getKyaMailAddress());
		kokyakuDto.setMakKbn(this.getMakKbn(kmrDto.getKyaMailAddress()));
		kokyakuDto.setMgFlg(true);														//メルマガ購読フラグ
		kokyakuDto.setAfmailFlg(true);													//アフターフォローメール購読フラグ
		kokyakuDto.setNlmailFlg(true);													//ニュースレター購読フラグ
		kokyakuDto.setEnqFlg(true);														//アンケート対象フラグ
		kokyakuDto.setKyaPoint(0);
		kokyakuDto.setKyaPass(kmrDto.getKyaPass());
		kokyakuDto.setKyaMyTenpo(kmrDto.getOfficeCd());
		kokyakuDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());
		kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
		kokyakuDto.setKyaKaiinFirstLoginFlg(true);
		// 性別
		kokyakuDto.setKyaSex(kmrDto.getKyaSex());
		// 生年月日
		kokyakuDto.setKyaBirthday(kmrDto.getKyaBirthday());
		// 電話番号
		kokyakuDto.setKyaTel1(kmrDto.getKyaTel1());
		// 携帯電話番号
		kokyakuDto.setKyaMTel1(kmrDto.getKyaMTel1());
		// 郵便番号
		kokyakuDto.setKyaPostNo1(kmrDto.getKyaPostNo1());
		// 都道府県
		kokyakuDto.setKyaAddCd(kmrDto.getKyaAddCd());
		// 住所１
		kokyakuDto.setKyaAddress1(kmrDto.getKyaAddress1());
		// 住所２
		kokyakuDto.setKyaAddress2(kmrDto.getKyaAddress2());
		// 住所３
		kokyakuDto.setKyaAddress3(kmrDto.getKyaAddress3());
//		// メールアドレス
//		kokyakuDto.setKyaMailAddress(kmrDto.getKyaMailAddress());
//		// メールアドレス区分
//		kokyakuDto.setMakKbn(kmrDto.getMakKbn());

		this.kokyakuDao.insert(kokyakuDto);

		//追加した顧客テーブルを取得
		return this.kokyakuDao.selectByCoKyaNo(kmrDto.getCompanyCd(),kaiinNo);
	}

	/**
	 * ポイント付与追加
	 * @param kmrDto
	 * @param kyaDto
	 */
	private void insertPointAddAdd(KaiinMailRegisterDto kmrDto,KokyakuDto kyaDto){

		//ポイント付与テーブルに追加（サーバでの登録なので、店舗コード、端末ID、売上番号は代替で登録。これにしないとPOSと主キーがかぶる）
		PointAddAddDto point = new PointAddAddDto();
		point.setCompanyCd(kmrDto.getCompanyCd());
		point.setOfficeCd(kmrDto.getOfficeCd());
		point.setTermId(HmConst.POS_SERVER_TERM_ID);
		point.setSalesNo(0);
		point.setKokyakuCd(kyaDto.getKokyakuCd());
		point.setKyaKaiinNo(kyaDto.getKyaKaiinNo());
		point.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		point.setRegDate(GrDate.getSysTimestamp());
		point.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		point.setTimestamp(GrDate.getSysTimestamp());
		point.setKaiinMailRegisterFlg(true);
		point.setSubSalOfficeCd(kmrDto.getOfficeCd());
		point.setSubSalTermId(kmrDto.getSalTermId());
		point.setSubSalesNo(kmrDto.getSalesNo());
		this.pointAddAddDao.insert(point);

	}

	/**
	 * 新規会員用クーポンが設定されている場合にはクーポンを発行する。
	 * @param companyDto
	 * @param officeDto
	 * @param kokyakuDto
	 * @param kmrDto
	 * @return
	 * @throws IOException
	 */
	private void createPCoupon(CompanyDto companyDto, OfficeDto officeDto, KokyakuDto kokyakuDto, KaiinMailRegisterDto kmrDto) throws IOException {

		if (HmConst.REG_KBN_LMPC.equals(kokyakuDto.getRegKbn())) {
			clog.warn("PCサイトから登録したライブメンバーには新規会員用クーポンを発行しない：会員メール登録番号［" + kmrDto.getKaiinMailRegisterNo().toString() + "］");
			return;
		}

		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(kmrDto.getCompanyCd(),kmrDto.getOfficeCd());

		if (psmDto == null || !psmDto.isPsmKaiinRecruitKbn() || psmDto.getPsmKaiinCouponMastNo() == 0) return;

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(kmrDto.getCompanyCd(), kmrDto.getOfficeCd());

		//店舗名
		String shopName = this.getShopName(companyDto, officeDto, reservationTextManagementDto);

		//発行クーポン券追加
		MarketingCouponDto mcDto =
			this.marketingCouponDao.selectById(kmrDto.getCompanyCd(),psmDto.getPsmKaiinCouponMastNo());
		PCouponTicketDto pctDto = new PCouponTicketDto();
		pctDto.setCompanyCd(kmrDto.getCompanyCd());					//会社コード
		pctDto.setOfficeCd(kmrDto.getOfficeCd());					//オフィスコード
		pctDto.setTermId(HmConst.POS_SERVER_TERM_ID);				//端末ID
		pctDto.setPctCouponMastNo(mcDto.getMcCouponMastNo());		//クーポンマスタ番号
		pctDto.setTenpoGroupNo(mcDto.getTenpoGroupNo());			//店舗グループNO
		pctDto.setGoodsId(mcDto.getMcGoodsId());					//商品ID
		pctDto.setPctTitle(mcDto.getMcTitle());						//発行時タイトル
		pctDto.setPctCouponKbn(mcDto.getMcCouponKbn());				//クーポン区分
		pctDto.setPctLimitFlg(mcDto.isMcLimitFlg());				//発行時適応期限有無
		pctDto.setPctLimitDate(mcDto.getMcLimitDate());				//発行時適応期限
		pctDto.setPctWariSyu(mcDto.getMcWariSyu());					//発行時割引種別
		pctDto.setPctDiscountKbn(mcDto.getMcDiscountKbn());			//発行時割引区分
		pctDto.setPctDiscountPrice(mcDto.getMcDiscountPrice());		//発行時割引円
		pctDto.setPctDiscountPercent(mcDto.getMcDiscountPercent());	//発行時割引％引き
		pctDto.setPctNote(mcDto.getMcNote());						//発行時レシートに印字する備考
		pctDto.setPctIssueSalesNo(0);								//発行売上No
		pctDto.setPctCouponKey(GrStr.getRandomStr(5, 5));			//クーポンアクセスキー（ランダムな文字列）
		pctDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);				//登録ユーザ
		pctDto.setRegDate(GrDate.getSysTimestamp());				//登録日付
		pctDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);				//更新ユーザ
		pctDto.setTimestamp(GrDate.getSysTimestamp());				//更新日付
		this.pCouponTicketDao.insert(pctDto);

		//登録完了メール送信
		String sendMadd = kmrDto.getKyaMailAddress();
		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");
		// 送信者表示名
		String fromName = shopName;

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.coupon.subject");
		subject = this.replaceMessage(subject, companyDto, officeDto, null, null, shopName);

		// 本文
		String text = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.coupon.text");
		text = this.replaceMessage(text, companyDto, officeDto, kokyakuDto, pctDto, shopName);

		//メール送信
		//テキストメール
		this.hmMailSender.setSmtpSvrInfo();
		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendMadd);
		//送信情報設定
		this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
		//送信
		this.hmMailSender.sendSimpleMail();
	}

	/**
	 * アドレス区分取得
	 * @param mailAddress
	 * @return
	 */
	private String getMakKbn(String mailAddress){
		//メールドメイン取得
		String itemCd = mailAddress.substring(mailAddress.indexOf("@"));
		//汎用マスター携帯ドメイン一覧チェック
		String mobile = this.hanyouGetItemName(HmConst.HCD_MOBILE_MAIL, itemCd);
		if( GrStr.isBlank(mobile) ){
			return HmConst.MAK_KBN_PC;
		}else{
			return HmConst.MAK_KBN_MB;
		}
	}

	/**
	 * 汎用ネーム取得
	 * @param hanyouCd
	 * @param itemCd
	 */
	private String hanyouGetItemName( String hanyouCd, final String itemCd ){

		HanyouMastDto dto = this.hanyouMastDao.selectById(hanyouCd, itemCd);

		return null == dto ? null : dto.getItemName();
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		// メール受信失敗のときはエラーをださない
		if(e instanceof AuthenticationFailedException && cnt < 10) {
			clog.warn("会員登録空メールバッチ 認証エラー リトライ " + String.valueOf(cnt)  + "回目");
			this.retryFlg = true;
			return;
		}
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
				elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}

	/**
	 * 会社コードから会員向け会社名
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	public String getKaiinSyaMei(CompanyDto companyDto) {

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}
}
