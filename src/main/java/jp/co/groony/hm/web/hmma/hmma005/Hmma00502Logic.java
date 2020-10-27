/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dao.MgExceptionDao;
import jp.co.groony.hm.dao.MgIndividualDao;
import jp.co.groony.hm.dao.MgTestReciverDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.dto.MgTestReciverDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 配信メルマガ作成画面
 * @author T.Anzawa
 *
 */

public class Hmma00502Logic extends Hmma005Logic {
	/**
	 * 配信除外顧客TBL DAO
	 */
	public MgExceptionDao mgExceptionDao;
	/**
	 * 個別指定配信顧客TBL DAO
	 */
	public MgIndividualDao mgIndividualDao;
	/**
	 * 配信メルマガTBL DAO
	 */
	public SendMailMagazineDao sendMailMagazineDao;
	/**
	 * 送信元履歴TBL DAO
	 */
	public MailSenderDao mailSenderDao;

	/**
	 * メルマガテスト配信TBL DAO
	 */
	public MgTestReciverDao mgTestReciverDao;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 配信メルマガ登録
	 * @return 配信メルマガNo
	 * @throws IOException
	 */
	public int registSendMailMagazine(final Hmma00502Page page) throws IOException{

		//メルマガ番号取得
		Integer currentMgNo = new Integer(0);

		//回数券を使用した場合は会社TBLの回数券利用回数を更新
		if (page.coDtoItems == null) {
			page.coDtoItems = new ArrayList<CompanyDto>();
			page.coDtoItems.add(companyDao.selectById(page.getHansokuUserDto().getCompanyCd()));
		}
		this.companyDao.update(page.coDtoItems.get(0));

		//顧客への配信の場合はメルマガTBL登録
		if (HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)
				|| HmConst.MG_TARGETKBN_INDIVIDUAL.equals(page.mgTargetKbn)) {

    		//画面のメルマガ情報をテーブルDTOにセット
    		final MailMagazineDto dto = setTableDto(page);

    		//メルマガ情報登録
    		this.mailMagazineDao.insert(dto);
    		//メルマガ番号取得
    		currentMgNo = this.mailMagazineDao.getCurrvalMgNoSeq();

    		if (HmConst.MG_TARGETKBN_INDIVIDUAL.equals(page.mgTargetKbn))
    		{
    			//個別指定配信顧客の登録
    			this.mgIndividualDao.insertMgIndividualByTmp(currentMgNo, page.getHansokuUserDto().getCompanyCd(),
    					page.getHansokuUserDto().getHaUserId(), page.request.getRequestedSessionId());
    		}
		}

		//配信メルマガTBL登録
		SendMailMagazineDto smgDto = this.setSmgDtoForIns(page);
		//顧客への配信の場合は上で登録したメルマガ番号を設定
		if (HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)
				|| HmConst.MG_TARGETKBN_INDIVIDUAL.equals(page.mgTargetKbn)) {
			smgDto.setMgNo(currentMgNo);

		}
		this.sendMailMagazineDao.insert(smgDto);

		//配信メルマガ番号取得
		Integer currentSmgNo = this.sendMailMagazineDao.getCurrvalSmgNoSeq();

		//メルマガ配信タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(currentSmgNo.toString());	//配信メルマガ番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		Integer smgDTaskId = null;	//タスクID
		if(HmConst.SMG_SEND_DATETIME_NONDELAY.equals(page.smgSendKbn)){
			//即時起動
			smgDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
							DTASK_SMG_FID, page.getHansokuUserDto().getCompanyCd(),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());

		}else if(HmConst.SMG_SEND_DATETIME_TIMER.equals(page.smgSendKbn)){
			//日時指定起動
			smgDTaskId = this.hmDynamicTaskLogic.registTimerBootDTask(
							DTASK_SMG_FID, page.getHansokuUserDto().getCompanyCd(),
							GrDate.timestampToStr(smgDto.getSmgSendDatetime(), "yyyy/MM/dd HH:mm"),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());
		}else{
			throw new SRuntimeException("Eapp0003");
		}

		//配信メルマガTBLにダイナミックタスクIDを登録
		this.sendMailMagazineDao.updateSmgDTaskId(page.getHansokuUserDto().getCompanyCd(), currentSmgNo, smgDTaskId, page.getHansokuUserDto().getHaUserId());

		//添付画像があれば、配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダにコピーする
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			this.copySmgTmpImage2Smg(currentSmgNo, page.getHansokuUserDto());
		}

		//送信元アドレスを履歴テーブルに保存する
		//入力項目と一致するデータがなければ登録
		List<MailSenderDto> senderList = mailSenderDao.selectByAddressAndName(
				page.getHansokuUserDto().getCompanyCd(), page.mgFromMadd, page.mgFromName);
		if (senderList == null || senderList.size() == 0) {
			MailSenderDto senderDto = new MailSenderDto();
			senderDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			senderDto.setMsMailAddress(page.mgFromMadd);
			senderDto.setMsSenderName(page.mgFromName);
			senderDto.setRegDate(GrDate.getSysTimestamp());
			senderDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			senderDto.setTimestamp(GrDate.getSysTimestamp());
			senderDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mailSenderDao.insert(senderDto);
		}

		return this.sendMailMagazineDao.getCurrvalSmgNoSeq();
	}

	/**
	 * 配信メルマガ情報を設定する
	 */
	private SendMailMagazineDto setSmgDtoForIns(final Hmma00502Page page){

		SendMailMagazineDto smgDto = new SendMailMagazineDto();
		smgDto.setMgNo(page.mgNoPd);
		smgDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		smgDto.setSmgTitle(page.smgTitle);
		smgDto.setSmgTextFormat(page.smgTxtFormat);
		smgDto.setSmgText(page.smgText);
		//2009/03/25 ikemoto 複数ファイル対応のため、ファイルがあった場合は文字列trueを登録
		//フォルダのパスは登録時に生成される配信番号が必要なため無理だった
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			smgDto.setSmgImage("true");
		}
		smgDto.setSmgFooter(page.smgFooter);
		smgDto.setSmgSendKbn(page.smgSendKbn);
		if(HmConst.SMG_SEND_DATETIME_NONDELAY.equals(page.smgSendKbn)){
			smgDto.setSmgSendDatetime(GrDate.getSysTimestamp());
		}else if(HmConst.SMG_SEND_DATETIME_TIMER.equals(page.smgSendKbn)){
			Timestamp smgSendDateTime = combineSmgDateTime(page.smgSendDate, page.smgSendTime);
			smgDto.setSmgSendDatetime(smgSendDateTime);
		}else{
			throw new SRuntimeException("Eapp0003");
		}
		smgDto.setSmgSendStatus(HmConst.SMG_SEND_STATUS_EXPECTED);	//「配信予定」を設定
		smgDto.setSmgSendAllcnt(0);
		smgDto.setSmgSendCnt(0);
		smgDto.setSmgSendErrcnt(0);
//		smgDto.setMmtNo(page.mgtNoPd);	//未使用。適用テンプレートは保持しない。
		smgDto.setSmgDtaskId(null);	//この段階ではNULLにしておく
		smgDto.setSmgDelflg(false);
		smgDto.setSmgNote(null);	//とりあえず未使用
		smgDto.setSmgQuitLink(page.smgQuitLink);	//解除リンク有無
		smgDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		//2009/04/03 ikemoto 構成変更のため送信元アドレスを配信メルマガTBLに持つ
		smgDto.setMgFromMadd(page.mgFromMadd);
		smgDto.setMgFromName(page.mgFromName);
		smgDto.setMmtNo(page.mgtNoPd);

		return smgDto;
	}

	/**
	 * メルマガテスト送信
	 * @throws IOException
	 */
	public void sendTestMailMagazine(final Hmma00502Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {

			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();
		} else {
			//HTMLメール
    		this.hmMailSender.setSmtpSvrInfo(
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.address"),	// SMTPサーバアドレス
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.id"),				// サーバ認証ID
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.pass"),			// サーバ認証パスワード
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "mail.encode"),		// 文字エンコード
        		// 10/01/28 ootsubo ↓変更
        		this.hmCommonLogic.getStrParam(null, null, "smtp.auth"),			// 認証必要の有無
        		"false",															// デバッグの有無
        		HmConst.CONTENT_TYPE_HTML, this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.port"), true);
		}

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(page.sendTestMadd);

		//本文にテスト顧客名埋め込み
		String smgText = page.smgText.replace( HmConst.MG_REPLACE_NAME, "テスト顧客名" );
		smgText = smgText.replace( HmConst.MG_REPLACE_MLM_URL, "LiveMembers 携帯版 ログインURL" );
		if(null != page.smgFooter){
			if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {
				smgText = smgText + HmConst.NEW_LINE + page.smgFooter;
			} else {
				smgText = smgText + HmConst.HTML_BR_TAG + page.smgFooter;
			}
		}

		//添付画像ファイルのパス（配信メルマガ添付画像テンポラリフォルダの画像ファイル）
		List<String> attachFileList = null;
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			String attachFile =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.SMG_FOLDER_NAME + File.separator +
				HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + page.getHansokuUserDto().getHaUserId();

    		//添付ファイルリスト設定
   			attachFileList = new ArrayList<String>();

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListInDir( attachFile );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
					attachFileList.add(attachFile + File.separator + mgDir.getName() + File.separator + fileName);
				}
			}

		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(page.smgTxtFormat)) {
			smgText = smgText.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		smgText = smgText.replace("<span style=\"font-size: ", "<font size=\"");
    		smgText = smgText.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {
			smgText = smgText + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			smgText = smgText + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.smgTitle, smgText, sendToList, page.mgFromMadd, page.mgFromName, attachFileList, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();

		//送信先アドレスを履歴に保存
		MgTestReciverDto sTestDto = mgTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.sendTestMadd);
		if (sTestDto == null) {
			sTestDto = new MgTestReciverDto();
			sTestDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sTestDto.setMgtrMailAddress(page.sendTestMadd);
			sTestDto.setRegDate(GrDate.getSysTimestamp());
			sTestDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sTestDto.setTimestamp(GrDate.getSysTimestamp());
			sTestDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mgTestReciverDao.insert(sTestDto);
		}

	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private MailMagazineDto setTableDto(final Hmma00502Page page){

		MailMagazineDto mailMagazineDto = new MailMagazineDto();

		mailMagazineDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		mailMagazineDto.setMgName(this.toString());
		//mailMagazineDto.setMgFromMadd(page.mgFromMadd);
		//mailMagazineDto.setMgFromName(page.mgFromName);
		//mailMagazineDto.setMgPcwebUrl(page.mgPcwebUrl);
		//mailMagazineDto.setMgMbwebUrl(page.mgMbwebUrl);
		mailMagazineDto.setMgTargetKbn(page.mgTargetKbn);
		mailMagazineDto.setMgTargetKeywordAndOr(page.schAndor);
		mailMagazineDto.setMgTargetKeyword(page.schKyaKeyWord);


		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)){
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			mailMagazineDto.setMgTargetKokbn(page.mgTargetKokbn);
			mailMagazineDto.setMgTargetSex(page.mgTargetSex);
			mailMagazineDto.setMgTargetArea(page.mgTargetArea);
			mailMagazineDto.setMgTargetJob(page.mgTargetJob);
			mailMagazineDto.setMgTargetGene(page.mgTargetGene);
			mailMagazineDto.setMgKyaKanriGrpCd(page.kyaKanriGrpCd);
		}
		//mailMagazineDto.setMgNote(page.mgNote);
		mailMagazineDto.setMgAllSendCnt(new Integer(0));
		mailMagazineDto.setMgDelflg(false);
		mailMagazineDto.setMgSendGrp(false);
		mailMagazineDto.setMgSubscribeFlg(false);
		mailMagazineDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return mailMagazineDto;
	}

	/**
	 * 配信メルマガ情報更新
	 * @throws IOException
	 */
	public void updSendMailMagazine(final Hmma00502Page page) throws IOException{

		this.sendMailMagazineDao.updateTextAndFooter(page.getHansokuUserDto().getCompanyCd(), page.smgMgNo, page.smgText, page.smgFooter);

	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveSmgtmp(final Hmma00502Page page) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.smgTempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator +
			page.smgMgNo + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);

	}

	/**
	 * 指定されたメルマガについて、メルマガを送信した場合にメルマガ配信数が上限を超えないかチェックする。
	 */
	public boolean isOverMaxMgSendCnt(Hmma00502Page page) throws IOException {

		boolean ret = false;

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null, "mg.init.purchase.cnt");
		//毎月の配信数を加える
		CompanyDto coDto = companyDao.selectById(page.getHansokuUserDto().getCompanyCd());
		if (coDto.getCoMgMonthlyAddCnt() != null && coDto.getCoMgMonthlyAddCnt() > 0) {
			monthlyCnt += (this.hmCommonLogic.getIntegerParam(null, null, "mg.add.monthly.purchase.cnt") * coDto.getCoMgMonthlyAddCnt());
		}

		//配信月のメルマガ総配信数を取得
		int allMgSendCnt = 0;
		MgsmSendCountDto mgsmSendCountDto = mgsmSendCountDao.selectById(page.getHansokuUserDto().getCompanyCd(),
				mailMagazineLogic.getSendMonth(page.getHansokuUserDto().getCompanyCd(), page.smgSendDate));
		if (mgsmSendCountDto != null) {
			allMgSendCnt = mgsmSendCountDto.getMgsmCount();
		}

		//今回配信分の配信対象顧客数を取得
		MailMagazineDto mgDto = new MailMagazineDto();
        mgDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        mgDto.setMgNo(page.mgNoPd);
        mgDto.setMgTargetTadd(page.mgTargetTadd);
        mgDto.setMgTargetKbn(page.mgTargetKbn);
        mgDto.setMgTargetKokbn(page.mgTargetKokbn);
        mgDto.setMgTargetSex(page.mgTargetSex);
        mgDto.setMgTargetArea(page.mgTargetArea);
        mgDto.setMgTargetJob(page.mgTargetJob);
        mgDto.setMgTargetGene(page.mgTargetGene);

		int kokyakuCnt1 = this.mailMagazineLogic.selCntTmpIndividualBySessionId(page.request.getRequestedSessionId());

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				page.getHansokuUserDto().getCompanyCd(), page.smgSendDate, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId());

		if (page.coDtoItems == null) {
			page.coDtoItems = new ArrayList<CompanyDto>();
			page.coDtoItems.add(companyDao.selectById(page.getHansokuUserDto().getCompanyCd()));
		}
		//月300件を超えている場合は回数券を利用
		if (monthlyCnt < allMgSendCnt + kokyakuCnt1 + kokyakuCnt2) {
			//回数券を購入していない場合はエラー
			if (page.coDtoItems.get(0).getCoMgKounyuCnt() == null || page.coDtoItems.get(0).getCoMgKounyuCnt() <= 0) {
				ret = true;
			} else {
				//今回の回数件利用数
				int useCnt = 0;
				//配信済み、予定で300件までに達していない場合
				if (monthlyCnt >= allMgSendCnt + kokyakuCnt2) {
					useCnt = monthlyCnt - (allMgSendCnt + kokyakuCnt2);
					useCnt = kokyakuCnt1 - useCnt;
				} else {
				//配信済み、予定で300件以上配信している場合
					useCnt = kokyakuCnt1;
				}

				//回数券の利用回数から回数券の残数を取得
        		Integer addCnt = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null, "mg.adda.purchase.cnt");
        		addCnt = page.coDtoItems.get(0).getCoMgKounyuCnt().intValue() * addCnt.intValue();
        		if (page.coDtoItems.get(0).getCoMgKounyuCntUse() == null) {
        			page.coDtoItems.get(0).setCoMgKounyuCntUse(0);
        		}
				Integer kaisuuZan = addCnt - page.coDtoItems.get(0).getCoMgKounyuCntUse();
				//回数券が足りない場合はエラー
				if (kaisuuZan < useCnt) {
					ret = true;
				} else {
					//回数券の利用回数を更新する
					page.coDtoItems.get(0).setCoMgKounyuCntUse(page.coDtoItems.get(0).getCoMgKounyuCntUse()+useCnt);
					ret = false;
				}
			}
		} else {
			ret = false;
		}

		return ret;
	}
}




