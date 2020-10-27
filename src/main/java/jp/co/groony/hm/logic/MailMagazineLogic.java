/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MailRejectionKokyakuDao;
import jp.co.groony.hm.dao.MgExceptionDao;
import jp.co.groony.hm.dao.MgKariKokyakuDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dao.SendMgControlExpDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailRejectionKokyakuDto;
import jp.co.groony.hm.dto.MgKariKokyakuDto;
import jp.co.groony.hm.dto.MgReaderByformDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.dto.SendMgControlExpDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * メルマガ共通ロジック
 * @author T.Anzawa
 *
 */
public class MailMagazineLogic{

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * メルマガTBL DAO
	 */
	public MailMagazineDao mailMagazineDao;
	/**
	 * メルマガテンプレートTBL DAO
	 */
	public MgTemplateDao mgTemplateDao;
	/**
	 * 配信メルマガTBL DAO
	 */
	public SendMailMagazineDao sendMailMagazineDao;
	/**
	 * メルマガ配信除外顧客TBL DAO
	 */
	public MgExceptionDao mgExceptionDao;
	/**
	 * メルマガ購読顧客TBL DAO
	 */
	public MgReaderByformDao mgReaderByformDao;
	/**
	 * メルマガ購読フォーム仮顧客TBL DAO
	 */
	public MgKariKokyakuDao mgKariKokyakuDao;
	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;
	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * 配信メルマガ送信管理TBLの拡張DAO
	 */
	public SendMgControlExpDao sendMgControlExpDao;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;
	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;
	/**
	 * 購入サービス
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * メルマガ解除顧客
	 */
	public MailRejectionKokyakuDao mailRejectionKokyakuDao;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * ステップメールTBL DAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * メルマガ情報取得(KEY)
	 * @param 会社コード
	 * @param メルマガ番号
	 * @return
	 */
	public MailMagazineDto selMailMagazineById(final Integer companyCd, final Integer mgNo) {

		//メルマガ情報をDBより取得
		return this.mailMagazineDao.selectById(companyCd, mgNo);
	}

	/**
	 * メルマガテンプレート情報取得(KEY)
	 * @param
	 * @return
	 * @throws IOException
	 */
	public MgTemplateDto selMgTemplateById(Integer mgtNo)
	throws IOException{

		HmProp hmProp = new HmProp();
		//メルマガテンプレート情報をDBより取得
		return this.mgTemplateDao.selectById(mgtNo, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
	}

	/**
	 * 配信メルマガ情報取得
	 * @param smgNo
	 * @return
	 * @throws IOException
	 */
	public SendMailMagazineDto selSmgById(final Integer companyCd, final Integer smgNo) throws IOException {

		HmProp hmProp = new HmProp();
		//配信メルマガ情報をDBより取得
		return this.sendMailMagazineDao.selectById(companyCd, smgNo, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
	}

	/**
	 * ステップメール情報取得
	 * @param stmgNo
	 * @return
	 * @throws IOException
	 */
	public StepSendMailMagazineDto selStmgById(final Integer companyCd, final Integer stmgNo) throws IOException {

		return this.stepSendMailMagazineDao.selectById(companyCd, stmgNo);
	}

	/**
	 * メルマガのフォーム用リスト
	 * @author T.Anzawa
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getMgFormList(final Integer companyCd) {

		//引数チェック
		if(null == companyCd){
			throw new SRuntimeException("Eapp0003");
		}

		//メルマガ一覧取得
		final List<MailMagazineDto> mgList = this.mailMagazineDao.selectByCompanyCd(companyCd);

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
        for(MailMagazineDto mgdto : (List<MailMagazineDto>) mgList)
        {
    		final FormListDto fldto = new FormListDto(mgdto.getMgName(), mgdto.getMgNo().toString());
    		formList.add(fldto);
        }

		return formList;
	}

	/**
	 * メルマガのフォーム用リスト（削除フラグ=trueを除く）
	 * @author T.Anzawa
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getMgFormList2(final Integer companyCd) {

		//引数チェック
		if(null == companyCd){
			throw new SRuntimeException("Eapp0003");
		}

		//メルマガ一覧取得
		final List<MailMagazineDto> mgList = this.mailMagazineDao.selectByCompanyCd2(companyCd);

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

        for(MailMagazineDto mgdto : (List<MailMagazineDto>) mgList)
        {
    		final FormListDto fldto = new FormListDto(mgdto.getMgName(), mgdto.getMgNo().toString());
    		formList.add(fldto);
        }

		return formList;
	}

	/**
	 * メルマガのフォーム用リスト（配信先区分=「購読登録フォームからの登録者のみに配信する」のみ）
	 * @author T.Anzawa
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getMgFormList3(final Integer companyCd) {

		//引数チェック
		if(null == companyCd){
			throw new SRuntimeException("Eapp0003");
		}

		//メルマガ一覧取得（配信先区分=「購読登録フォームからの登録者のみに配信する」のみ）
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		final List<MailMagazineDto> mgList = this.mailMagazineDao.selectByTargetkbn(companyCd, tkbnList);

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
        for(MailMagazineDto mgdto : (List<MailMagazineDto>) mgList)
        {
    		final FormListDto fldto = new FormListDto(mgdto.getMgName(), mgdto.getMgNo().toString());
    		formList.add(fldto);
        }

		return formList;
	}

	/**
	 * メルマガ名存在チェック
	 * @return
	 */
	public boolean chkMgName(final Integer companyCd, final String chkMgName){

		//未実装
		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkMgName)){
			throw new SRuntimeException("Eapp0003");
		}

		//メルマガ名で検索
		int ret = this.mailMagazineDao.selCntByMgName(companyCd, chkMgName);

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * メルマガテンプレート名存在チェック
	 * @return
	 */
	public boolean chkMgtName(final Integer companyCd, final String chkMgtName){

		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkMgtName)){
			throw new SRuntimeException("Eapp0003");
		}

		//テンプレート名で検索
		int ret = this.mgTemplateDao.selCntByMgtName(companyCd, chkMgtName);

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 配信メルマガタイトル名存在チェック
	 * @return
	 */
	public boolean chkSmgTitle(final Integer companyCd, final String chkSmgTitle){

		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkSmgTitle)){
			throw new SRuntimeException("Eapp0003");
		}

		//配信メルマガタイトルで検索
		int ret = this.sendMailMagazineDao.selCntBySmgTitle(companyCd, chkSmgTitle);

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 会社単位のメルマガ総配信済件数取得
	 * @return
	 */
	public int getAllSendCnt(final Integer companyCd) {

		CompanyDto cDto = this.companyDao.selectById(companyCd);
		return cDto.getCoMgTotalSendcnt();
	}

	/**
	 * 会社単位のメルマガ最大配信可能件数取得
	 * @return
	 */
	public int getMaxSendCnt(final Integer companyCd) {

		int retCnt = 0;

		Integer initCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "mg.init.purchase.cnt");

		CompanyDto coDto = this.companyDao.selectById(companyCd);
		if(0 == coDto.getCoMgKounyuCnt().intValue()){
			//【メルマガ契約時に与えられる初期配信可能件数】
			retCnt = initCnt.intValue();
		}else{
			//【メルマガ契約時に与えられる初期配信可能件数】 + (【メルマガ配信数追加購入の総購入数】*【メルマガ配信数追加購入の1購入あたりの追加配信数】)
			Integer addCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "mg.adda.purchase.cnt");
			retCnt = initCnt.intValue() + (coDto.getCoMgKounyuCnt().intValue() * addCnt.intValue());
		}

		//オプションで毎月の配信件数を追加している場合
		//毎月の配信数を加える
		if (coDto.getCoMgMonthlyAddCnt() != null && coDto.getCoMgMonthlyAddCnt() > 0) {
			retCnt += (this.hmCommonLogic.getIntegerParam(null, null, "mg.add.monthly.purchase.cnt") * coDto.getCoMgMonthlyAddCnt());
		}
		return retCnt;
	}

	/**
	 * メルマガ配信除外顧客の件数取得
	 * @return
	 */
	public int selCntMgExceptKokyaku(final Integer companyCd, final Integer mgNo ){

		return this.mgExceptionDao.selCntByMgNo(companyCd, mgNo);
	}

	/**
	 * メルマガ個別指定配信顧客件数
	 * @param boolean maddNullExceptFlg[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schMgFlg[任意] : メルマガ購読フラグ（NULL or "true" or "false"）
	 * @return
	 */
	public int selMgIndividualKokyakuCnt(final Integer companyCd, final Integer mgNo, final boolean maddNullExceptFlg, final String schMgFlg){

		return this.kokyakuDao.selMgIndividualKokyakuCnt(companyCd, mgNo, maddNullExceptFlg, schMgFlg);
	}

	/**
	 * メルマガ個別指定配信顧客検索
	 * @param boolean maddNullExceptFlg[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schMgFlg[任意] : メルマガ購読フラグ（NULL or "true" or "false"）
	 * @param addDspSize[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	public List<KokyakuDto> selMgIndividualKokyaku(final int dispCntFrom, final int dispCntTo, final Integer companyCd, final Integer mgNo, final boolean maddNullExceptFlg, final String schMgFlg, final Integer addDspSize, final String sortType){

		Integer dispCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "mg.individual.kokyaku.limit");

		int paddDspSize = 0;
		if(null == addDspSize){
			paddDspSize = 10000;
		}else{
			paddDspSize = addDspSize.intValue();
		}

		//検索キーの設定
		return this.kokyakuDao.selMgIndividualKokyaku(companyCd, mgNo, maddNullExceptFlg, schMgFlg, paddDspSize, sortType, (dispCntFrom-1),(dispCntTo-dispCntFrom+1));
	}



	/**
	 * メルアド仮購読登録済みか
	 * @return
	 */
	public boolean isMgKariRegist(final Integer companyCd, final Integer mgNo, final String maddress){

		//仮購読登録チェック
		if(null != this.mgKariKokyakuDao.selectById(companyCd, mgNo, maddress)){
			return true;
		}

		return false;
	}

	/**
	 * メルアド本購読登録済みか
	 * @return
	 */
	public boolean isMgHonRegist(final Integer companyCd, final Integer mgNo, final String maddress){

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//購読フォームからの登録を配信に含む
		if(mgDto != null && mgDto.isMgSubscribeFlg()){
			//配信先区分が[購読登録フォームからの登録者のみに配信する]の場合
			if(!this.isMgKariRegist(companyCd, mgNo, maddress) && 0 < this.mgReaderByformDao.selCntByMadd(companyCd, mgNo, maddress)){
				//メルマガ購読仮顧客TBLに登録が無く、メルマガ購読顧客TBLに登録がある。
				return true;
			}else{
				return false;
			}
		}else{
			//データ論理エラー
			//2009/09/05 ikemoto メルマガ解除画面hmmb00609でエラーになったのでexceptionは出さないように変更
			//throw new SRuntimeException("Eapp0015");
			return false;
		}
	}

	/**
	 * メルマガ配信履歴
	 * @param cutSmgTitleSize[任意]：メルマガタイトル文字カット数（指定しない場合は0）
	 * @param kokyakuCd[必須]：顧客コード
	 * @param sortType[任意]：ソート順（していない場合配信日付降順）
	 * @param limit[任意]：表示件数（指定しない場合は0）
	 * @return
	 */
	public List<SendMgControlExpDto> sendMgRireki(Integer companyCd, int cutSmgTitleSize, Integer kokyakuCd, String sortType, int limit){

		return this.sendMgControlExpDao.selSendRireki(companyCd, cutSmgTitleSize,kokyakuCd, sortType, limit);

	}

	/**
	 * メルマガ配信履歴件数
	 * @param companyCd[必須]：顧客コード
	 * @param kokyakuCd[必須]：顧客コード
	 * @return
	 */
	public int sendMgRirekiCnt(Integer companyCd, Integer kokyakuCd){

		return this.sendMgControlExpDao.selSendRirekiCnt(companyCd, kokyakuCd);

	}

	/**
	 * 認証用メール送信
	 * @param
	 *  mgNo	 	: 対象メルマガ番号
	 *  maddress 	: 送信先アドレス
	 *  makKbn	 	: アドレス区分（PC or モバイル）
	 * @throws IOException
	 */
	public void sendAuthenticationMail(final Integer companyCd, final Integer mgNo, final String maddress, final String makKbn) throws IOException{

		HmProp hmProp = new HmProp();

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//メルマガ購読フォーム仮顧客情報取得
		MgKariKokyakuDto mkkDto = this.mgKariKokyakuDao.selectById(companyCd, mgNo, maddress);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(maddress);

		//タイトル設定
		String title = "【" + mgDto.getMgName() + "】のメルマガ読者登録認証";

		//認証URLの設定
		String authUrl = "";
		if(HmConst.MAK_KBN_PC.equals(makKbn)){
			//PCアドレスの場合
			//HmProp hmProp = new HmProp();
			//authUrl = hmProp.rPropStr("hmma.webapp.view.url") +
			//				"hmma/hmma006/hmma00604.html?mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";
			authUrl = hmProp.rPropStr("hm.login.root") + "melmaga/touroku/pc/?companyCd=" + mkkDto.getCompanyCd() + "&mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";
		}else if(HmConst.MAK_KBN_MB.equals(makKbn)){
			//モバイルアドレスの場合
			//HmProp hmProp = new HmProp();
			//authUrl = hmProp.rPropStr("hmmb.webapp.view.url") +
			//				"hmmb/hmmb006/hmmb00605.html?mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";
			authUrl = hmProp.rPropStr("hm.login.root") + "melmaga/touroku/mobile/?companyCd=" + mkkDto.getCompanyCd() + "&mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";
		}

		//メルマガサイトURL
		String mgPcwebUrl = "なし";
		if(null != mgDto.getMgPcwebUrl()){
			mgPcwebUrl = mgDto.getMgPcwebUrl();
		}
		String mgMbwebUrl = "なし";
		if(null != mgDto.getMgMbwebUrl()){
			mgMbwebUrl = mgDto.getMgMbwebUrl();
		}

		//本文設定
		String text = "";
		if(HmConst.MAK_KBN_PC.equals(makKbn)){
			//PCアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.auth.mail.text.pc"),
									maddress, authUrl, maddress, mgDto.getMgName());
		}else if(HmConst.MAK_KBN_MB.equals(makKbn)){
			//モバイルアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.auth.mail.text.mb"),
					maddress, authUrl, maddress, mgDto.getMgName());
		}

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_MAGAZINE_COMP_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);

		//送信
		this.hmMailSender.send();

	}

	/**
	 * 個人情報登録請求用メール送信
	 * @param
	 *  mgNo	 	: 対象メルマガ番号
	 *  maddress 	: 送信先アドレス
	 *  makKbn	 	: アドレス区分（PC or モバイル）
	 * @throws IOException
	 */
	public void sendInputFormMail(final Integer companyCd, final Integer mgNo, final String maddress) throws IOException{

		HmProp hmProp = new HmProp();

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//メルマガ購読フォーム仮顧客情報取得
		MgKariKokyakuDto mkkDto = this.mgKariKokyakuDao.selectById(companyCd, mgNo, maddress);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(maddress);

		//タイトル設定
		String title = "【" + mgDto.getMgName() + "】のメルマガ読者登録認証";

		//認証URLの設定
		String authUrl = "";
		//HmProp hmProp = new HmProp();
		//authUrl = hmProp.rPropStr("hmmb.webapp.view.url") +
		//				"hmmb/hmmb006/hmmb00607.html?mgNo=" + mgNo + "&mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";
		authUrl = hmProp.rPropStr("hm.login.root") + "melmaga/form/?companyCd=" + mgDto.getCompanyCd() + "&mgNo=" + mgNo + "&mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";


		//本文設定
		String text = "";
		text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.auth.mail.emp.text.mb"),
				maddress, authUrl, maddress, mgDto.getMgName());

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_MAGAZINE_COMP_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);

		//送信
		this.hmMailSender.send();

	}

	/**
	 * 購読解除メール送信
	 * @param
	 *  mgNo	 : 対象メルマガ番号
	 *  maddress : 送信先アドレス
	 */
	public void sendRegistCancelMail(final Integer companyCd, final Integer mgNo, final String maddress){

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(maddress);

		//タイトル設定
		String title = "【" + mgDto.getMgName() + "】のメルマガ読者解除完了";

		//メルマガサイトURL
		String mgPcwebUrl = "なし";
		if(null != mgDto.getMgPcwebUrl()){
			mgPcwebUrl = mgDto.getMgPcwebUrl();
		}
		String mgMbwebUrl = "なし";
		if(null != mgDto.getMgMbwebUrl()){
			mgMbwebUrl = mgDto.getMgMbwebUrl();
		}

		//メールアドレスから購読解除対象顧客情報を取得する
		KokyakuDto kyaDto = this.kokyakuLogic.selectByKyaMailAddress(mgDto.getCompanyCd(), maddress);

		String text = "";
		if(HmConst.MAK_KBN_PC.equals(kyaDto.getMakKbn())){
			//PCアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.cancel.mail.text.pc"),
									maddress, maddress, mgDto.getMgName());

		} else {
			//モバイルアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.cancel.mail.text.mb"),
					maddress, maddress, mgDto.getMgName());
		}

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_MAGAZINE_COMP_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);

		//送信
		this.hmMailSender.send();

	}

	/**
	 * 購読登録完了メール送信
	 * @param
	 *  mgNo	 : 対象メルマガ番号
	 *  maddress : 送信先アドレス
	 */
	public void sendRegistCompleteMail(final Integer companyCd, final Integer mgNo,
			final String maddress, final String makKbn, final String couponSerialNo){

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(maddress);

		//タイトル設定
		String title = "【" + mgDto.getMgName() + "】のメルマガ読者登録完了";

		//メルマガサイトURL
		String mgPcwebUrl = "なし";
		if(null != mgDto.getMgPcwebUrl()){
			mgPcwebUrl = mgDto.getMgPcwebUrl();
		}
		String mgMbwebUrl = "なし";
		if(null != mgDto.getMgMbwebUrl()){
			mgMbwebUrl = mgDto.getMgMbwebUrl();
		}

		String text = "";
		if(HmConst.MAK_KBN_PC.equals(makKbn)){
			//PCアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.regcomp.mail.text.pc"),
									maddress, maddress, mgDto.getMgName());
		} else {
			//モバイルアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.regcomp.mail.text.mb"),
					maddress, maddress, mgDto.getMgName());
		}

		//クーポンがあればメール本文にURLを追加
		if (!GrStr.isBlank(couponSerialNo)) {
			text += "\n\n";
			//クーポンURL
			text += String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.coupon.link.text"),
					mgDto.getCompanyCd(), couponSerialNo);
		}

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_MAGAZINE_COMP_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);

		//送信
		this.hmMailSender.send();

	}

	/**
	 * 既に本登録済メール送信
	 * @param
	 *  mgNo	 : 対象メルマガ番号
	 *  maddress : 送信先アドレス
	 */
	public void sendAlreadyRegistedMail(final Integer companyCd, final Integer mgNo,
			final String maddress, final String makKbn){

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(maddress);

		//タイトル設定
		String title = "【" + mgDto.getMgName() + "】のメルマガ読者登録";
		/*
		//メルマガサイトURL
		String mgPcwebUrl = "なし";
		if(null != mgDto.getMgPcwebUrl()){
			mgPcwebUrl = mgDto.getMgPcwebUrl();
		}
		String mgMbwebUrl = "なし";
		if(null != mgDto.getMgMbwebUrl()){
			mgMbwebUrl = mgDto.getMgMbwebUrl();
		}
		*/
		String text = "";
		if(HmConst.MAK_KBN_PC.equals(makKbn)){
			//PCアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.already.honreg.mail.text.pc"),
									maddress, maddress, mgDto.getMgName());
		} else {
			//モバイルアドレスの場合
			text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.already.honreg.mail.text.mb"),
					maddress, maddress, mgDto.getMgName());
		}

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_MAGAZINE_COMP_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);

		//送信
		this.hmMailSender.send();

	}

	/**
	 * 既に仮登録されている場合、個人情報登録請求用メール送信
	 * @param
	 *  mgNo	 	: 対象メルマガ番号
	 *  maddress 	: 送信先アドレス
	 *  makKbn	 	: アドレス区分（PC or モバイル）
	 * @throws IOException
	 */
	public void sendAlreadyInputFormMail(final Integer companyCd, final Integer mgNo, final String maddress) throws IOException{

		HmProp hmProp = new HmProp();

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//メルマガ購読フォーム仮顧客情報取得
		MgKariKokyakuDto mkkDto = this.mgKariKokyakuDao.selectById(companyCd, mgNo, maddress);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(maddress);

		//タイトル設定
		String title = "【" + mgDto.getMgName() + "】のメルマガ読者登録認証";

		//認証URLの設定
		String authUrl = "";
		//HmProp hmProp = new HmProp();
		//authUrl = hmProp.rPropStr("hmmb.webapp.view.url") +
		//				"hmmb/hmmb006/hmmb00607.html?mgNo=" + mgNo + "&mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";
		authUrl = hmProp.rPropStr("hm.login.root") + "melmaga/form/?companyCd=" + mgDto.getCompanyCd() + "&mgNo=" + mgNo + "&mkkRandomKey=" + mkkDto.getMkkRandomKey() + "&newwindow=true";


		//本文設定
		String text = "";
		text = String.format(this.hmCommonLogic.getStrParam(mgDto.getCompanyCd(), null, "mg.already.auth.mail.emp.text.mb"),
				maddress, authUrl, maddress, mgDto.getMgName());

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_MAGAZINE_COMP_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);

		//送信
		this.hmMailSender.send();

	}


	/**
	 * 仮登録情報のランダムキーからメルマガ情報を取得
	 */
	public MailMagazineDto getMgFromRandomKey(final Integer companyCd, final String mkkRandomKey){

		//仮登録情報の取得 ※論理的には1レコードしか存在しない。
		List<MgKariKokyakuDto> mkkDtoList = this.mgKariKokyakuDao.selectByRandomkey(companyCd, mkkRandomKey);
		if(0 == mkkDtoList.size()){
			//論理エラー
			throw new SRuntimeException("Eapp1062");
		}else if(1 != mkkDtoList.size()){
			//論理エラー
			throw new SRuntimeException("Eapp1063");
		}

		MgKariKokyakuDto mkkDto = mkkDtoList.get(0);

		return this.selMailMagazineById(companyCd, mkkDto.getMgNo());
	}

	/**
	 * 仮登録情報のランダムキーから顧客情報を取得
	 */
	public MgKariKokyakuDto getKyakuInfoFromRandomKey(final Integer companyCd, final String mkkRandomKey){

		//仮登録情報の取得 ※論理的には1レコードしか存在しない。
		List<MgKariKokyakuDto> mkkDtoList = this.mgKariKokyakuDao.selectByRandomkey(companyCd, mkkRandomKey);
		if(0 == mkkDtoList.size()){
			//論理エラー
			throw new SRuntimeException("Eapp1062");
		}else if(1 != mkkDtoList.size()){
			//論理エラー
			throw new SRuntimeException("Eapp1063");
		}

		MgKariKokyakuDto mkkDto = mkkDtoList.get(0);

		return mkkDto;
	}

	/**
	 * メルマガ購読解除
	 * ※顧客情報自体は削除しません。
	 */
	public void mgRegistCancel(final Integer companyCd, final Integer mgNo, final String maddress){

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mgNo);

		//該当メルアドの顧客情報を取得
		KokyakuDto kyaDto = this.kokyakuLogic.selectByKyaMailAddress(mgDto.getCompanyCd(), maddress);

		//メルマガ購読顧客TBLの該当レコードを削除
		this.mgReaderByformDao.deleteById(companyCd, mgNo, kyaDto.getKokyakuCd());

		//メルマガ解除顧客にデータがない場合は登録する
		MailRejectionKokyakuDto mRejkDto = mailRejectionKokyakuDao.selectById(companyCd, mgNo, kyaDto.getKokyakuCd());
		if (mRejkDto == null) {
			this.regMailRejectionKokyaku(companyCd, mgNo, kyaDto.getKokyakuCd());
		}

	}

	/**
	 * メルマガ購読本登録
	 * @return 登録したメールアドレス
	 */
	public String mgHonRegist(final Integer companyCd, final String mkkRandomKey) throws IOException {

		//仮登録情報の取得 ※論理的には1レコードしか存在しない。
		List<MgKariKokyakuDto> mkkDtoList = this.mgKariKokyakuDao.selectByRandomkey(companyCd, mkkRandomKey);
		if(0 == mkkDtoList.size()){
			//論理エラー
			throw new SRuntimeException("Eapp1062");
		}else if(1 != mkkDtoList.size()){
			//論理エラー
			throw new SRuntimeException("Eapp1063");
		}
		MgKariKokyakuDto mkkDto = mkkDtoList.get(0);

		//メルマガ情報取得
		MailMagazineDto mgDto = this.selMailMagazineById(companyCd, mkkDto.getMgNo());

		//顧客情報の取得
		KokyakuDto kokyakuDto = this.kokyakuLogic.selectByKyaMailAddress(mkkDto.getCompanyCd(), mkkDto.getMkkMailAddress());
		MgReaderByformDto mgrDto = new MgReaderByformDto();
		if(null == kokyakuDto){
			//顧客TBL登録
			KokyakuDto kyaDto = new KokyakuDto();
			kyaDto.setDataFromMkk(mkkDto);

			//会員番号
			kyaDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());

			this.kokyakuDao.insert(kyaDto);
			Integer kokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
			kyaDto.setKokyakuCd(kokyakuCd);

			//メルマガ購読顧客TBL登録
			mgrDto.setMgNo(mkkDto.getMgNo());
			mgrDto.setKokyakuCd(kokyakuCd);
			mgrDto.setCompanyCd(mkkDto.getCompanyCd());
    		//クーポンが適用され、有効期限が過ぎていなければ
    		//発行時シリアルNoを登録
    		if (mgDto.isMgCouponUse() &&
    				(mgDto.isMgCouponNoLimit() || GrDate.checkLimit(mgDto.getMgCouponLimitDateFrom(), mgDto.getMgCouponLimitDateTo()))) {
    			//発行時シリアルNo
    			mgrDto.setMgrbCouponSerialNo(mkkDto.getMgNo().toString() + "-" +kokyakuCd.toString()+ "-" + GrStr.getRandomStr());
    		}
			mgrDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(),
					HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
			this.mgReaderByformDao.insert(mgrDto);

		}else{
			//顧客TBLレコードを更新
			kokyakuDto.setDataFromMkk(mkkDto);
			this.kokyakuDao.update(kokyakuDto);

//			//メルマガ配信除外顧客TBLの該当レコードを削除
//			this.mgExceptionDao.deleteById(mkkDto.getMgNo(), kokyakuDto.getKokyakuCd());

			//メルマガ購読顧客TBL登録
			mgrDto.setMgNo(mkkDto.getMgNo());
			mgrDto.setKokyakuCd(kokyakuDto.getKokyakuCd());
			mgrDto.setCompanyCd(mkkDto.getCompanyCd());
    		//クーポンが適用され、有効期限が過ぎていなければ
    		//発行時シリアルNoを登録
    		if (mgDto.isMgCouponUse() &&
    				(mgDto.isMgCouponNoLimit() || GrDate.checkLimit(mgDto.getMgCouponLimitDateFrom(), mgDto.getMgCouponLimitDateTo()))) {
    			//既に顧客登録されている読者には送信しない
    			if (!mgDto.isMgCostmCouponSend()) {
        			//発行時シリアルNo
        			mgrDto.setMgrbCouponSerialNo(mkkDto.getMgNo().toString() + "-" +kokyakuDto.getKokyakuCd().toString() + "-" +GrStr.getRandomStr());
    			}
    		}
			mgrDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(),
					HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
			this.mgReaderByformDao.insert(mgrDto);

    		//メルマガ解除顧客にデータがある場合は削除する
    		MailRejectionKokyakuDto mRejkDto = mailRejectionKokyakuDao.selectById(companyCd, mkkDto.getMgNo(), kokyakuDto.getKokyakuCd());
    		if (mRejkDto != null) {
    			mailRejectionKokyakuDao.delete(mRejkDto);
    		}
		}

		//仮登録情報削除
		this.mgKariKokyakuDao.delete(mkkDto);


		//登録完了メール送信
		this.sendRegistCompleteMail(companyCd, mkkDto.getMgNo(), mkkDto.getMkkMailAddress(), mkkDto.getMkkMakKbn(), mgrDto.getMgrbCouponSerialNo());


		return mkkDto.getMkkMailAddress();
	}

	/**
	 * メルマガテンプレートのフォーム用リスト
	 * @author T.Anzawa
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getMgtFormList(final Integer companyCd) {

		//メルマガテンプレート一覧取得
		final List<MgTemplateDto> mgtList = this.mgTemplateDao.selByCompany(companyCd);

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
        for(MgTemplateDto mgtdto : (List<MgTemplateDto>) mgtList)
        {
    		final FormListDto fldto = new FormListDto(mgtdto.getMgtName(), mgtdto.getMgtNo().toString());
    		formList.add(fldto);
        }

		return formList;
	}

	/**
	 * メルマガテンプレートのフォーム用リスト
	 * @author ikemoto
	 *
	 * @param mgtName
	 * @return フォーム用リスト
	 */
	public int getMgTemplateDtoListCnt(final Integer companyCd, String mgtName) {

		//メルマガテンプレート一覧取得
		return this.mgTemplateDao.cntByCompanyAndNM(companyCd, "%"+GrStr.trim(mgtName)+"%");

	}

	/**
	 * メルマガテンプレートのフォーム用リスト
	 * @author ikemoto
	 *
	 * @param mgtName
	 * @return フォーム用リスト
	 */
	public List<MgTemplateDto> getMgTemplateDtoList(final Integer companyCd, String mgtName, int dispCntFrom, int dispCnt) {

		//メルマガテンプレート一覧取得
		return this.mgTemplateDao.selByCompanyAndNM(companyCd, "%"+GrStr.trim(mgtName)+"%", dispCntFrom, dispCnt);

	}

	/**
	 * 契約日を考慮したメルマガ配信年月の取得
	 * @author ikemoto
	 * @return 配信月(YYYYMM)
	 */
	public String getSendMonth(final Integer companyCd, Timestamp senddate) {

		return GrDate.timestampToStr(senddate, "yyyyMM");

	}

	/**
	 * 期間内での配信予定の配信メルマガの配信対象顧客数の合計を取得
	 */
	public int getTotalCntForSendExpectedMg(final Integer companyCd, Timestamp senddate, boolean isLimitedDisplayKokyaku1, String haUserId) throws IOException {

		Date sDate = new Date(senddate.getTime());
		String fromDate = GrDate.dateToStr(sDate, "yyyyMM")+"01";
		String toDate = GrDate.dateToStr(sDate, "yyyyMM")+GrDate.monthEndDayByDate(sDate);
		//配信予定の配信メルマガリストを取得　
		List<SendMailMagazineDto> smgDtoList =
			this.sendMailMagazineDao.selPageBySchKey(companyCd, null, null, HmConst.SMG_SEND_STATUS_EXPECTED,
					GrDate.strToTimestamp(fromDate, "yyyyMMdd"), GrDate.strToTimestamp(toDate, "yyyyMMdd"), isLimitedDisplayKokyaku1, haUserId,
					null, 0, 0);

		//配信対象顧客数の合計を計算
		int cnt = 0;
        for(SendMailMagazineDto smgDto : (List<SendMailMagazineDto>) smgDtoList){
        	cnt = cnt + this.selMgKokyakuCount(companyCd, smgDto.getMgNo());
        }
		return cnt;
	}

	/**
	 * メルマガ解除顧客を取得する
	 * @param mgNo
	 * @param kokyakuCd
	 * @return
	 */
	public MailRejectionKokyakuDto getMailRejectionKokyaku(Integer companyCd, Integer mgNo, Integer kokyakuCd) {
		return mailRejectionKokyakuDao.selectById(companyCd, mgNo, kokyakuCd);
	}

	/**
	 * メルマガ解除顧客の登録
	 * @param companyCd
	 * @param mgNo
	 * @param kokyakuCd
	 */
	public int regMailRejectionKokyaku(Integer companyCd, Integer mgNo, Integer kokyakuCd) {
		MailRejectionKokyakuDto dto = new MailRejectionKokyakuDto();
		dto.setCompanyCd(companyCd);
		dto.setMgNo(mgNo);
		dto.setKokyakuCd(kokyakuCd);
		dto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		dto.setTimestamp(GrDate.getSysTimestamp());
		return mailRejectionKokyakuDao.insert(dto);
	}

	/**
	 * クーポンテンプレート適用時のファイルコピー
	 * @param companyCd
	 * @param mgNo
	 * @param mgtNo
	 * @throws IOException
	 */
	public void copyCouponTenplateFile(final Integer companyCd, final Integer mgNo, final Integer ctNo) throws IOException {

		HmProp hmProp = new HmProp();

		//画像ファイルのコピー
		String companyDirPath = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator + companyCd;
		String ctDirPath = companyDirPath + File.separator + HmConst.CT_FOLDER_NAME + File.separator + ctNo + File.separator + HmConst.IMAGE_FOLDER__NAME;
		String mgDirPath = companyDirPath + File.separator + HmConst.MG_FOLDER_NAME + File.separator + mgNo + File.separator + HmConst.MG_COUPON_FOLDER_NAME;

		try{
			GrFile.copyDirectory(ctDirPath, mgDirPath);
		} catch (Exception e) {
			//20100221 ikemoto
			//java.io.FileNotFoundException: C:\apache-tomcat\webapps\hm_data\company\93\enq\260\senq\Thumbs.db (アクセスが拒否されました。)
			//が出たけどローカルの開発環境のみなので無視
		}
	}

	/**
	 * 本文中に含まれるURLを書き換える（クーポン用）
	 * @param enqNo
	 * @param str
	 * @return
	 */
	public String reWriteUrlCoupon(final Integer mgNo, String str) {

		//HTML本文のURL変更
		String mgtRegex = ".*company/[0-9]+/"+HmConst.CT_FOLDER_NAME+"/[0-9]+/"+HmConst.IMAGE_FOLDER__NAME+".*";
		if (str.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.CT_FOLDER_NAME + "/[0-9]+/" + HmConst.IMAGE_FOLDER__NAME;
    		String destStr = HmConst.MG_FOLDER_NAME + "/" + mgNo + "/" + HmConst.MG_COUPON_FOLDER_NAME;
    		return str.replaceAll(srcStr, destStr);
		} else {
			return str;
		}
	}

	/**
	 * 会社情報の取得
	 *
	 * @param companyCd
	 * @return
	 */
    public CompanyDto getCompanyDto(Integer companyCd) {

		return this.companyDao.selectById(companyCd);
    }


    /**
     * 配信月のメルマガ総配信数を取得
     *
     * @param companyCd
     * @param sendMonth
     * @return
     */
    public MgsmSendCountDto getMonthlyMailSendedCnt(Integer companyCd, String sendMonth) {

		return mgsmSendCountDao.selectById(companyCd, sendMonth);
    }

	/**
	 * メルマガ解除した顧客件数
	 *
	 * @param companyCd
	 * @return
	 */
    public int getRejectionKokyakuCnt(Integer companyCd, Integer mgNo) {

		return this.mailRejectionKokyakuDao.selectRejectionKokyakuCnt(companyCd, mgNo);
    }

	/**
	 * メルマガ解除した顧客
	 *
	 * @param companyCd
	 * @return
	 */
    public List<MailRejectionKokyakuDto> getRejectionKokyaku(Integer companyCd, Integer mgNo, String sortType, int dispCntFrom, int dispCnt) {

		return this.mailRejectionKokyakuDao.selectRejectionKokyaku(companyCd, mgNo, sortType, dispCntFrom, dispCnt);
    }

    /**
     * メルマガ登録画面の共通初期処理
     */
    public void regMailMagazineInit(Integer companyCd, String userId, String sessionId, HmProp hmProp) throws IOException {

		//ユーザテンポラリフォルダの削除
		String smgtmpDir =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + userId;
		GrFile.del(smgtmpDir);

    	//テンポラリ配信リストの削除
    	delTmpIndividualBySessionId(sessionId);
    }
	/**
	 * テンポラリ配信リストの削除
	 *
	 * @param sessionId
	 * @return
	 */
    public void delTmpIndividualBySessionId(String sessionId) {

		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
    }

	/**
	 * テンポラリ配信リストから1件削除
	 *
	 * @param sessionId
	 * @return
	 */
    public MgTmpIndividualDto delTmpIndividualByKokyakuCd(String sessionId, Integer kokyakuCd) {
    	MgTmpIndividualDto dto = this.selTmpIndividualByKokyakuCd(sessionId, kokyakuCd);
		this.mgTmpIndividualDao.delete(dto);
		return dto;
    }

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {

		return this.mgTmpIndividualDao.selectCountBySessionIdMailNotNull(sessionId);
    }

	/**
	 * テンポラリ配信リストの取得
	 *
	 * @param sessionId
	 * @return
	 */
    public List<MgTmpIndividualDto> selTmpIndividualBySessionId(String sessionId, int dispCntFrom, int dispCnt) {

		return this.mgTmpIndividualDao.selectBySessionIdMailNotNull(sessionId, dispCntFrom, dispCnt);
    }

	/**
	 * テンポラリ配信リストの取得
	 *
	 * @param sessionId
	 * @return
	 */
    public List<MgTmpIndividualDto> selTmpIndividualBySessionIdAndCompanyCd(String sessionId, int dispCntFrom, int dispCnt, int companyCd, String sortType) {

		// 売上データの多い会社では顧客毎の累計売上金額を非表示(一律「0」にする）
		String retParam = hmCommonLogic.getStrParam(companyCd, null, HmConst.SALES_DATA_HIDE);
		if (retParam != null && retParam.equals(HmConst.HM_CUSTOMIZE_ON)) {
			return this.mgTmpIndividualDao.selectBySessionIdAndCompanyCdNoSales(sessionId, dispCntFrom, dispCnt, companyCd, sortType);
		} else { // それ以外はこれまで通りの表示
			return this.mgTmpIndividualDao.selectBySessionIdAndCompanyCd(sessionId, dispCntFrom, dispCnt, companyCd, sortType);
		}
    }

	/**
	 * テンポラリ配信リストから1件取得
	 *
	 * @param sessionId
	 * @return
	 */
    public MgTmpIndividualDto selTmpIndividualByKokyakuCd(String sessionId, Integer kokyakuCd) {

		return this.mgTmpIndividualDao.selectBySessionIdKokyakuNo(sessionId, kokyakuCd);
    }

	/**
	 * テンポラリ配信リストに1件登録
	 *
	 * @param sessionId
	 * @return
	 */
    public void insTmpIndividualBySessionId(final String sessionId, final Integer kokyakuCd, final String userId) {

		MgTmpIndividualDto dto = new MgTmpIndividualDto();
		dto.setSessionId(sessionId);
		dto.setKokyakuCd(kokyakuCd);
		dto.setSysInfo(userId, GrDate.getSysTimestamp(), userId, GrDate.getSysTimestamp());
		this.mgTmpIndividualDao.insert(dto);
    }

	/**
	 * 配信対象の顧客数（登録フォームの顧客含む）
	 *
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
    public int selMgKokyakuCount(int companyCd, int mgNo) {
    	return this.kokyakuDao.selectCountByMailMagazine(companyCd, mgNo);
    }

	/**
	 * 配信対象の顧客数（登録フォームの顧客含む）メール無効分も含む
	 *
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
    public int selMgKokyakuCountWithMailAddressInvalid(int companyCd, int mgNo) {
    	return this.kokyakuDao.selectCountByMailMagazineWithMailAddressInvalid(companyCd, mgNo);
    }

	/**
	 * 配信対象の顧客リスト（登録フォームの顧客含む）
	 *
	 * @param companyCd
	 * @param mgNo
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
    public List<KokyakuDto> selMgKokyakuList(int companyCd, int mgNo, String sortType, int dispCntFrom, int dispCnt) {
    	return this.kokyakuDao.selectByMailMagazine(companyCd, mgNo, sortType, dispCntFrom, dispCnt);
    }

	/**
	 * 配信対象の顧客リスト（登録フォームの顧客含む）メール無効分も含む
	 *
	 * @param companyCd
	 * @param mgNo
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
    public List<KokyakuDto> selMgKokyakuListWithMailAddressInvalid(int companyCd, int mgNo, String sortType, int dispCntFrom, int dispCnt) {
    	return this.kokyakuDao.selectByMailMagazineWithMailAddressInvalid(companyCd, mgNo, sortType, dispCntFrom, dispCnt);
    }

	/**
	 * POSを契約しているか判別
	 * @param companyCd
	 * @return
	 */
	public boolean isPosUse(Integer companyCd) {
		Integer intResult = kounyuServiceDao.selectCntByGetPos(companyCd);
		if (intResult > 0) {
			return true;
		} else {
			return false;
		}
	}

}
