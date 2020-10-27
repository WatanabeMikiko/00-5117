/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dao.MgExceptionDao;
import jp.co.groony.hm.dao.MgIndividualDao;
import jp.co.groony.hm.dao.MgTestReciverDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.dto.MgTestReciverDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 配信メルマガ編集画面
 * @author T.Anzawa
 *
 */
public class Hmma00505Logic extends Hmma005Logic {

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
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 配信メルマガ情報更新
	 * @throws IOException
	 */
	public void updSendMailMagazine(final Hmma00505Page page) throws IOException{

		//メルマガ番号取得
		Integer currentMgNo = new Integer(0);
		//メルマガ削除フラグ（顧客への配信から読者グループへの配信に変更した場合にtrue。更新前のメルマガTBLを削除）
		boolean delMgFlg = false;

		//回数券を使用した場合は会社TBLの回数券利用回数を更新
		if (page.coDtoItems == null) {
			page.coDtoItems = new ArrayList<CompanyDto>();
			page.coDtoItems.add(companyDao.selectById(page.getHansokuUserDto().getCompanyCd()));
		}
		this.companyDao.update(page.coDtoItems.get(0));

		//更新前が読者グループへの配信、更新後が顧客への配信の場合はメルマガTBLを新規登録
		if (HmConst.MG_TARGETKBN_FORMREGIST.equals(page.preMgTargetKbn) &&
				!HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)) {

    		//画面のメルマガ情報をテーブルDTOにセット
    		final MailMagazineDto dto = setTableDtoIns(page);

    		//メルマガ情報登録
    		this.mailMagazineDao.insert(dto);
    		//メルマガ番号取得
    		currentMgNo = this.mailMagazineDao.getCurrvalMgNoSeq();
			//配信メルマガのメルマガ番号を変更
    		page.smgDtoForUpdItems.get(0).setMgNo(currentMgNo);

		//更新前、更新後ともに読者グループへの配信の場合はメルマガTBLの登録は無し
		} else if (HmConst.MG_TARGETKBN_FORMREGIST.equals(page.preMgTargetKbn) &&
				HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)) {

		//更新前が顧客への配信、更新後が読者グループへの配信の場合はメルマガTBLの削除
		} else if (!HmConst.MG_TARGETKBN_FORMREGIST.equals(page.preMgTargetKbn) &&
				HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)) {

    		//配信メルマガの更新後に削除するためのフラグ
			delMgFlg = true;

		//更新前、更新後ともに顧客への配信の場合はメルマガTBLを更新
		} else if (!HmConst.MG_TARGETKBN_FORMREGIST.equals(page.preMgTargetKbn) &&
				!HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)) {

    		//画面のメルマガ情報をテーブルDTOにセット
    		final MailMagazineDto dto = setTableDtoUpd(page);

    		//メルマガ情報登録
    		this.mailMagazineDao.update(dto);
    		//メルマガ番号取得
    		currentMgNo = dto.getMgNo();
		}

		if(HmConst.MG_TARGETKBN_INDIVIDUAL.equals(page.mgTargetKbn)){

			//個別指定配信顧客を削除
			this.mgIndividualDao.deleteByMgNo(page.getHansokuUserDto().getCompanyCd(), currentMgNo);

			//個別指定配信顧客の登録
			this.mgIndividualDao.insertMgIndividualByTmp(currentMgNo, page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), page.request.getRequestedSessionId());
		}

		//現行のメルマガ配信タスク（日時指定起動）を削除
		try{
			this.hmDynamicTaskLogic.cancelDTask(page.smgDtoForUpdItems.get(0).getSmgDtaskId());
		}catch(SRuntimeException e){
			//ダイナミックタスクデータなし例外は処理継続。それ以外は例外返却する。
			if(!"Eapp0004".equals(e.getMessageCode())) throw e;
		}
		//メルマガ配信タスクを登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.smgDtoForUpdItems.get(0).getSmgNo().toString());	//配信メルマガ番号
		dtParamList.add(page.smgDtoForUpdItems.get(0).getCompanyCd().toString());	//会社コード
		Integer smgDTaskId = null;	//タスクID
		if(HmConst.SMG_SEND_DATETIME_NONDELAY.equals(page.smgDtoForUpdItems.get(0).getSmgSendKbn())){
			//即時起動
			smgDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
							DTASK_SMG_FID, page.getHansokuUserDto().getCompanyCd(),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());

		}else if(HmConst.SMG_SEND_DATETIME_TIMER.equals(page.smgDtoForUpdItems.get(0).getSmgSendKbn())){
			//日時指定起動
			smgDTaskId = this.hmDynamicTaskLogic.registTimerBootDTask(
							DTASK_SMG_FID, page.getHansokuUserDto().getCompanyCd(),
							GrDate.timestampToStr(page.smgDtoForUpdItems.get(0).getSmgSendDatetime(), "yyyy/MM/dd HH:mm"),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());
		}else{
			throw new SRuntimeException("Eapp0015");
		}

		//配信メルマガTBL更新
		SendMailMagazineDto smgDto = this.setSmgDtoForUpd(page, smgDTaskId);
		try{
			this.sendMailMagazineDao.update(smgDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		if (delMgFlg) {
    		this.mailMagazineDao.delete(page.preMgDtoItems.get(0));
		}


		//添付画像があれば、配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダにコピーする
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			this.copySmgTmpImage2Smg(smgDto.getSmgNo(), page.getHansokuUserDto());
		} else {
			//添付画像の削除
			this.deleteSmgTmpImage2Smg(page.smgDtoForUpdItems.get(0).getSmgNo(), page.getHansokuUserDto());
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

		return;
	}

	/**
	 * 更新用の配信メルマガ情報を設定する
	 */
	private SendMailMagazineDto setSmgDtoForUpd(final Hmma00505Page page, final Integer smgDTaskId){

		//詳細画面～編集画面から引き継いだ配信メルマガ情報（更新用）をクローン
		SendMailMagazineDto smgDto = page.smgDtoForUpdItems.get(0).clone();

		//配信日時
		if(HmConst.SMG_SEND_DATETIME_NONDELAY.equals(smgDto.getSmgSendKbn())){
			smgDto.setSmgSendDatetime(null);	//配信バッチ側で設定する
		}else if(HmConst.SMG_SEND_DATETIME_TIMER.equals(smgDto.getSmgSendKbn())){
			smgDto.setSmgSendDatetime(smgDto.getSmgSendDatetime());
		}else{
			throw new SRuntimeException("Eapp0003");
		}
		//メルマガテンプレート番号（現在未使用のためNULL）
		smgDto.setMmtNo(null);
		//2009/03/25 ikemoto 複数ファイル対応のため、ファイルがあった場合は文字列trueを登録
		//フォルダのパスは登録時に生成される配信番号が必要なため無理だった
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			smgDto.setSmgImage("true");
		} else {
			smgDto.setSmgImage(null);
		}
		//ダイナミックタスクID
		smgDto.setSmgDtaskId(smgDTaskId);
		//更新ユーザ
		smgDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		return smgDto;
	}

	/**
	 * メルマガテスト送信
	 * @throws IOException
	 */
	public void sendTestMailMagazine(final Hmma00505Page page) throws IOException{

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
	 * 画面情報をテーブルDTOに設定（新規登録用）
	 * @param  ページクラス
	 * @return 登録件数
	 */

	private MailMagazineDto setTableDtoIns(final Hmma00505Page page){
		MailMagazineDto mailMagazineDto = new MailMagazineDto();

		mailMagazineDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		mailMagazineDto.setMgName(this.toString());
		//mailMagazineDto.setMgFromMadd(page.mgFromMadd);
		//mailMagazineDto.setMgFromName(page.mgFromName);
		//mailMagazineDto.setMgPcwebUrl(page.mgPcwebUrl);
		//mailMagazineDto.setMgMbwebUrl(page.mgMbwebUrl);
		mailMagazineDto.setMgTargetKbn(page.mgTargetKbn);

		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)){
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			mailMagazineDto.setMgTargetKokbn(page.mgTargetKokbn);
			mailMagazineDto.setMgTargetSex(page.mgTargetSex);
			mailMagazineDto.setMgTargetArea(page.mgTargetArea);
			mailMagazineDto.setMgTargetJob(page.mgTargetJob);
			mailMagazineDto.setMgTargetGene(page.mgTargetGene);
			mailMagazineDto.setMgKyaKanriGrpCd(page.kyaKanriGrpCd);

			mailMagazineDto.setMgTargetKeywordAndOr(page.schAndor);
			mailMagazineDto.setMgTargetKeyword(page.schKyaKeyWord);

		}else if(HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)){
			//mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			/*
			if(page.readerSetupFlg){
				mailMagazineDto.setMgRdSetupSts(HmConst.MG_SETUP_STATUS_INIT);
			}
			*/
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
	 * 画面情報をテーブルDTOに設定（更新用）
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private MailMagazineDto setTableDtoUpd(final Hmma00505Page page){

		MailMagazineDto mailMagazineDto = new MailMagazineDto();

		mailMagazineDto.setCompanyCd(page.mgDtoItems.get(0).getCompanyCd());
		mailMagazineDto.setMgNo(page.mgDtoItems.get(0).getMgNo());
		mailMagazineDto.setMgName(page.mgDtoItems.get(0).getMgName());
		//mailMagazineDto.setMgFromMadd(page.mgFromMadd);
		//mailMagazineDto.setMgFromName(page.mgFromName);
		//mailMagazineDto.setMgPcwebUrl(page.mgPcwebUrl);
		//mailMagazineDto.setMgMbwebUrl(page.mgMbwebUrl);
		mailMagazineDto.setMgTargetKbn(page.mgTargetKbn);

		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)){
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			mailMagazineDto.setMgTargetKokbn(page.mgTargetKokbn);
			mailMagazineDto.setMgTargetSex(page.mgTargetSex);
			mailMagazineDto.setMgTargetArea(page.mgTargetArea);
			mailMagazineDto.setMgTargetJob(page.mgTargetJob);
			mailMagazineDto.setMgTargetGene(page.mgTargetGene);
			mailMagazineDto.setMgKyaKanriGrpCd(page.kyaKanriGrpCd);

			mailMagazineDto.setMgTargetKeywordAndOr(page.schAndor);
			mailMagazineDto.setMgTargetKeyword(page.schKyaKeyWord);
		}else {
			mailMagazineDto.setMgTargetTadd(null);
			mailMagazineDto.setMgTargetKokbn(null);
			mailMagazineDto.setMgTargetSex(null);
			mailMagazineDto.setMgTargetArea(null);
			mailMagazineDto.setMgTargetJob(null);
			mailMagazineDto.setMgTargetGene(null);
			mailMagazineDto.setMgKyaKanriGrpCd(null);

			mailMagazineDto.setMgTargetKeywordAndOr("AND");
			mailMagazineDto.setMgTargetKeyword(null);
		}
		//mailMagazineDto.setMgNote(page.mgNote);
		mailMagazineDto.setMgAllSendCnt(new Integer(0));
		mailMagazineDto.setMgDelflg(false);
		mailMagazineDto.setMgSendGrp(false);
		mailMagazineDto.setMgSubscribeFlg(false);
		mailMagazineDto.setSysInfo(
				page.mgDtoItems.get(0).getRegUser(), page.mgDtoItems.get(0).getRegDate(), page.getHansokuUserDto().getHaUserId(), page.mgDtoItems.get(0).getTimestamp());

		return mailMagazineDto;
	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveSmgtmp(final Hmma00505Page page) throws IOException{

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
			page.smgDtoForUpdItems.get(0).getSmgNo() + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);

	}

}
