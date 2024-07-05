/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma006;

import java.io.IOException;
import java.util.List;

import javax.mail.Message;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MailRejectionKokyakuDao;
import jp.co.groony.hm.dao.MgKariKokyakuDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailRejectionKokyakuDto;
import jp.co.groony.hm.dto.MgKariKokyakuDto;
import jp.co.groony.hm.dto.MgReaderByformDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrMailReceiver;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * メール受信クラスのシステム階層スーパークラス
 * ※ジョイントメール機能での受信処理に特化しているので、他機能では使えません。
 * @author ootsubo
 *
 */
public class Hmma006EmpRegMailReceiver extends GrMailReceiver {

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * メルマガ購読顧客TBL DAO
	 */
	public MgReaderByformDao mgReaderByformDao;

	/**
	 * メルマガ解除顧客
	 */
	public MailRejectionKokyakuDao mailRejectionKokyakuDao;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;
	/**
	 *
	 */
	public MgKariKokyakuDao mgKariKokyakuDao;
	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public Hmma006EmpRegMailReceiver() {
		super();

		// システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

	}

	/**
	 * 初期処理
	 *
	 */
	public void init() throws IOException {

		this.smtpHost = this.hmCommonLogic.getStrParam( null, null, "smtp.address" );		// SMTPサーバアドレス
		this.pop3Host = this.hmCommonLogic.getStrParam( null, null, "pop3.address" );		// POP3サーバアドレス
		this.pop3Port = this.hmCommonLogic.getStrParam( null, null, "pop3.port" );		// POP3ポート
		this.pop3Account = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_REG_MAIL_RECIVER_ACOUNT); 										// POP3アカウント
		this.pop3Password = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_REG_MAIL_RECIVER_ACOUNT_PASS);									// POP3パスワード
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

		this.subjectInfo( message );
		String subj = this.getSubject();
		Integer companyCd;
		Integer mgNo;
		//InternetAddress userAddress;

		//会社コードの取得
		try {
			companyCd = Integer.parseInt(subj.substring(0, subj.indexOf("-")));
		}catch (Exception e) {
			return;
		}
		//メルマガＮｏの取得
		try {
			mgNo = Integer.parseInt(subj.substring(subj.indexOf("-")+1, subj.length()));
		}catch (Exception e) {
			return;
		}
		//メールアドレスの取得
	   	this.fromInfo( message );
	   	String rmdFromAdd = this.getFromAdd();

		//宛先メールアドレスが取れなければ終了
		if ("no address".equals(rmdFromAdd)) {
			return;
		}
		//メルマガ情報取得
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(companyCd, mgNo);
		if (mgDto == null) {
			return;
		}
		//メルアド登録チェック
		if(this.mailMagazineLogic.isMgKariRegist(companyCd, mgNo, rmdFromAdd)){
			//仮購読登録済み
			this.mailMagazineLogic.sendAlreadyInputFormMail(companyCd, mgNo, rmdFromAdd);
			return;
		}else if(this.mailMagazineLogic.isMgHonRegist(companyCd, mgNo, rmdFromAdd)){
			//本購読登録済み
			this.mailMagazineLogic.sendAlreadyRegistedMail(companyCd, mgNo, rmdFromAdd, mgDto.getMgTargetTadd());
			return;
		}

		//個人情報の入力がある場合は仮登録
        //名前、電話番号、携帯電話、生年月日、性別、郵便番号、都道府県、住所１、住所２、住所３、職業、備考のうちどれかが
		//入力項目として設定されている場合は仮登録
        if (mgDto != null && (mgDto.isMgIName() || mgDto.isMgITel() || mgDto.isMgICell_tel() || mgDto.isMgIBirthday() ||
        		mgDto.isMgISex() || mgDto.isMgIPostNo()|| mgDto.isMgIAddCd() || mgDto.isMgIAdd1() || mgDto.isMgIAdd2() ||
        		mgDto.isMgIAdd3() || mgDto.isMgIJob() || mgDto.isMgINote())) {
        	//仮登録
        	this.kariTouroku(companyCd, mgNo, rmdFromAdd);
		} else {
			//本登録
			this.honTouroku(companyCd, mgNo, rmdFromAdd);
		}

	}

	/**
	 * メルマガ本登録
	 *
	 * @param companyCd
	 * @param mgNo
	 * @param userAddress
	 */
	private void honTouroku(Integer companyCd, Integer mgNo, String userAddress) throws IOException {

		//メルマガ情報取得
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(companyCd, mgNo);
		if (mgDto == null) {
			return;
		}
		//顧客登録されていない場合
		Integer kokyakuCd;
		List<KokyakuDto> kList = kokyakuDao.selectByKyaMailAddress(companyCd, userAddress);
		if (kList == null || kList.size() == 0) {
    		//顧客TBL登録
    		KokyakuDto kyaDto = new KokyakuDto();
    		kyaDto.setCompanyCd(companyCd);
    		kyaDto.setKyaMailAddress(userAddress);
    		kyaDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);
    		kyaDto.setMgFlg(true);
    		kyaDto.setAfmailFlg(true);
    		kyaDto.setNlmailFlg(true);
    		kyaDto.setEnqFlg(true);
    		kyaDto.setKyaBsyoDmFlg(false);
    		kyaDto.setKyaYakusyokuDmFlg(false);
    		kyaDto.setKyaKinmuSakiDmFlg(false);
    		kyaDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(),
    				HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
    		kyaDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());

    		this.kokyakuDao.insert(kyaDto);
    		kokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
    		kyaDto.setKokyakuCd(kokyakuCd);
    		//全文検索データ生成
    		//this.mailMagazineLogic.makeLuceneData(kyaDto);

		} else {
			kokyakuCd = kList.get(0).getKokyakuCd();
		}

		//メルマガ購読顧客TBL登録
		MgReaderByformDto mgrDto = new MgReaderByformDto();
		mgrDto.setMgNo(mgNo);
		mgrDto.setKokyakuCd(kokyakuCd);
		mgrDto.setCompanyCd(companyCd);
		//クーポンが適用され、有効期限が過ぎていなければ
		//発行時シリアルNoを登録
		if (mgDto.isMgCouponUse() &&
				(mgDto.isMgCouponNoLimit() || GrDate.checkLimit(mgDto.getMgCouponLimitDateFrom(), mgDto.getMgCouponLimitDateTo()))) {
			//既に顧客登録されている読者には送信しない
			if (mgDto.isMgCostmCouponSend() && (kList != null && kList.size() > 0)) {
			} else {
    			//発行時シリアルNo
    			mgrDto.setMgrbCouponSerialNo(mgNo.toString() + "-" +kokyakuCd.toString() + "-" + GrStr.getRandomStr());
			}
		}
		mgrDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(),
				HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
		this.mgReaderByformDao.insert(mgrDto);

		//メルマガ解除顧客にデータがある場合は削除する
		MailRejectionKokyakuDto mRejkDto = mailRejectionKokyakuDao.selectById(companyCd, mgNo, kokyakuCd);
		if (mRejkDto != null) {
			mailRejectionKokyakuDao.delete(mRejkDto);
		}

		//登録完了メール送信
		this.mailMagazineLogic.sendRegistCompleteMail(companyCd, mgNo, userAddress, mgDto.getMgTargetTadd(), mgrDto.getMgrbCouponSerialNo());
	}

	/**
	 * メルマガ仮登録
	 *
	 * @param companyCd
	 * @param mgNo
	 * @param userAddress
	 */
	private void kariTouroku(Integer companyCd, Integer mgNo, String userAddress) throws IOException {

		//メルマガ情報取得
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(companyCd, mgNo);
		if (mgDto == null) {
			return;
		}
		//認証用パラメータとして使用するランダムキーの生成
		String randomkey = null;
		int i = 0;
		while(true){
			i++;
			randomkey = GrStr.getRandomStr();
			if(0 == this.mgKariKokyakuDao.selectByRandomkey(companyCd, randomkey).size()){
				//未使用のランダムキーならOK
				break;
			}
			//10回やってもだめならとりあえずエラー表示。まずありえないが。
			if(i == 10) throw new SRuntimeException("Eapp1061");
		}
		//仮登録情報設定
		MgKariKokyakuDto mkkDto = new MgKariKokyakuDto();
		mkkDto.setMgNo(mgDto.getMgNo());
		mkkDto.setMkkMailAddress(userAddress);
		mkkDto.setMkkMakKbn(mgDto.getMgTargetTadd());	//メルマガ情報のアドレス区分
		mkkDto.setCompanyCd(mgDto.getCompanyCd());
		mkkDto.setMkkRandomKey(GrStr.getRandomStr());
		mkkDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(),
							HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());

		//登録
		this.mgKariKokyakuDao.insert(mkkDto);

		//個人情報登録要求メール送信
		this.mailMagazineLogic.sendInputFormMail(companyCd, mgNo, userAddress);

	}
}
