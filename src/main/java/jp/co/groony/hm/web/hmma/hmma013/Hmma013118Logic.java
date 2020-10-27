/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.EnqOneqAnsitemDao;
import jp.co.groony.hm.dao.EnqQuestionDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dao.SendEnqKokyakuDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dao.SenqExceptionDao;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * アンケート－通知メール配信（入力確定）
 * @author T.Anzawa
 *
 */
public class Hmma013118Logic extends Hmma013Logic {

	/**
	 * アンケートTBL DAO
	 */
	public EnqueteDao enqueteDao;
	/**
	 * アンケート通知メール配信TBL DAO
	 */
	public SendEnqueteDao sendEnqueteDao;
	/**
	 * アンケート通知メール配信除外顧客 DAO
	 */
	public SenqExceptionDao senqExceptionDao;
	/**
	 * アンケート通知メール個別指定配信先 DAO
	 */
	public SendEnqKokyakuDao sendEnqKokyakuDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 送信元履歴TBL DAO
	 */
	public MailSenderDao mailSenderDao;

	/**
	 * アンケート設問TBL DAO
	 */
	public EnqQuestionDao enqQuestionDao;
	/**
	 * 回答項目TBL DAO
	 */
	public EnqOneqAnsitemDao enqOneqAnsitemDao;

	/**
	 * 配信登録
	 * @throws IOException
	 */
	public void registSendEnquete(final Hmma013118Page page) throws IOException{

		//戻るボタンなどで既に登録されている場合は終了
		if (sendEnqueteDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param) != null) {
			return;
		}

		// アンケート情報登録
		//page.enqNo4Param = this.enqInsert(page);

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		if (GrStr.isBlank(page.senqText)) {
			page.senqText = "";
		}
		if (GrStr.isBlank(page.senqTextHtml)) {
			page.senqTextHtml = "";
		}
		if (GrStr.isBlank(page.senqFooter)) {
			page.senqFooter = "";
		}
		if (GrStr.isBlank(page.senqFooterHtml)) {
			page.senqFooterHtml = "";
		}
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(page.senqTextFormat)) {
			page.senqText = page.senqTextHtml;
			page.senqFooter = page.senqFooterHtml;
		}
		page.senqText = page.senqText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		page.senqText = page.senqText.replace("\\", "/");
		page.senqFooter = page.senqFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		page.senqFooter = page.senqFooter.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.enqTempDir + "/";
		String destStr = page.enqNo4Param + "/";
		page.senqText = page.senqText.replace(srcStr, destStr);
		page.senqFooter = page.senqFooter.replace(srcStr, destStr);

		//イメージフォルダのパス
		String destDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
		page.enqNo4Param + File.separator +
		HmConst.ENQ_SENQ_FOLDER_NAME + File.separator;


		EnqueteDto enqueteDto = this.enqueteDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param );
		enqueteDto.setEnqOpenType( page.enqOpenType );
		enqueteDto.setEnqSendClient( page.enqSendClient );
		enqueteDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		this.enqueteDao.update( enqueteDto );

		//アンケート通知メール配信TBLに登録
		SendEnqueteDto senqDto = this.setSenqDtoForIns(page);
		this.sendEnqueteDao.insert(senqDto);

		if( HmConst.SENQ_TARGETKBN_INDIVIDUAL.equals(page.senqTargetKbn))
		{
			//個別指定配信顧客の登録
			this.sendEnqKokyakuDao.insertSenqIndividualByTmp(page.enqNo4Param, page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), page.request.getRequestedSessionId());

		}

		//アンケートメール配信タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.enqNo4Param.toString());	//アンケート番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		Integer senqDTaskId = null;	//タスクID
		if(HmConst.SENQ_SEND_KBN_NONDELAY.equals(page.senqSendKbn)){
			//即時起動
			senqDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
							DTASK_SENQ_FID, page.getHansokuUserDto().getCompanyCd(),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());

		}else if(HmConst.SENQ_SEND_KBN_TIMER.equals(page.senqSendKbn)){
			//日時指定起動
			senqDTaskId = this.hmDynamicTaskLogic.registTimerBootDTask(
							DTASK_SENQ_FID, page.getHansokuUserDto().getCompanyCd(),
							GrDate.timestampToStr(senqDto.getSenqSendDatetime(), "yyyy/MM/dd HH:mm"),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());
		}else{
			throw new SRuntimeException("Eapp0003");
		}

		//アンケート通知メール配信TBLにダイナミックタスクIDを登録
		this.sendEnqueteDao.updateSenqDTaskId(page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param, senqDTaskId, page.getHansokuUserDto().getHaUserId());

		/*
		//アンケートフォームの更新
		this.enqueteDao.updateEnqueteForm(
				page.enqNo4Param, page.enqOpenType, page.enqSendClient, page.bgcolfield, page.fontcolfield, page.bdcolfield, null, page.getHansokuUserDto().getHaUserId() );
		*/

		//送信元アドレスを履歴テーブルに保存する
		//入力項目と一致するデータがなければ登録
		List<MailSenderDto> senderList = mailSenderDao.selectByAddressAndName(
				page.getHansokuUserDto().getCompanyCd(), page.senqFromMadd, page.senqFromName);
		if (senderList == null || senderList.size() == 0) {
			MailSenderDto senderDto = new MailSenderDto();
			senderDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			senderDto.setMsMailAddress(page.senqFromMadd);
			senderDto.setMsSenderName(page.senqFromName);
			senderDto.setRegDate(GrDate.getSysTimestamp());
			senderDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			senderDto.setTimestamp(GrDate.getSysTimestamp());
			senderDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mailSenderDao.insert(senderDto);
		}

		if( !GrStr.isBlank(page.enqTempDir) ){
			String enqTempPath = page.enqTempPath(page.getHansokuUserDto().getCompanyCd(), page.enqTempDir );
			//フォルダ移動
			GrFile.moveDirectory(enqTempPath + File.separator +
					HmConst.ENQ_SENQ_FOLDER_NAME + File.separator, destDir);
			//一時添付フォルダー削除
			GrFile.del( enqTempPath );
		}

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(page.senqText + page.senqFooter, destDir);

		return;
	}

	/**
	 * アンケート通知メール配信を設定する
	 */
	private SendEnqueteDto setSenqDtoForIns(final Hmma013118Page page){

		SendEnqueteDto senqDto = new SendEnqueteDto();

		senqDto.setEnqNo(page.enqNo4Param);
		senqDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		senqDto.setSenqTargetKbn(page.senqTargetKbn);
		senqDto.setSenqTextFormat( page.senqTextFormat );
		if(HmConst.SENQ_TARGETKBN_KOKYAKU.equals(page.senqTargetKbn)){
			senqDto.setSenqTargetKokbn(page.senqTargetKokbn);
			senqDto.setSenqTargetTadd(page.senqTargetTadd);
			senqDto.setSenqTargetSex(page.senqTargetSex);
			senqDto.setSenqTargetArea(page.senqTargetArea);
			senqDto.setSenqTargetJob(page.senqTargetJob);
			senqDto.setSenqTargetGene(page.senqTargetGene);
			senqDto.setSenqTargetKyaKanriGrp( page.senqTargetKyaKanriGrp == null ? null : Integer.valueOf( page.senqTargetKyaKanriGrp ) );
			senqDto.setSenqTargetKeywordAndOr(page.schAndor);
			senqDto.setSenqTargetKeyword(page.schKyaKeyWord);
		}
		senqDto.setSenqSubject(page.senqSubject);
		senqDto.setSenqFooter(page.senqFooter);
		senqDto.setSenqFromMadd(page.senqFromMadd);
		senqDto.setSenqFromName(page.senqFromName);
		senqDto.setSenqText(page.senqText);
		senqDto.setSenqSendKbn(page.senqSendKbn);
		if(HmConst.SENQ_SEND_KBN_NONDELAY.equals(page.senqSendKbn)){
			senqDto.setSenqSendDatetime(null);	//配信バッチ側で設定する
		}else if(HmConst.SENQ_SEND_KBN_TIMER.equals(page.senqSendKbn)){
			senqDto.setSenqSendDatetime(GrDate.combineDateTime(page.senqSendDate, page.senqSendTime, "SECOND"));
		}
		senqDto.setSenqSendStatus(HmConst.SENQ_SEND_STS_EXPECTED);	//配信予定
		senqDto.setSenqSendAllcnt(0);
		senqDto.setSenqSendCnt(0);
		senqDto.setSenqSendErrcnt(0);
		senqDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return senqDto;
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public void sendTestMail(final Hmma013118Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.senqTextFormat)) {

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

		//置換
		String senqText = "";
		if( false == GrStr.isBlank( page.senqText ) ) {
			senqText = page.senqText.replace( HmConst.SENQ_REPLACE_NAME, "テスト顧客名" );
			senqText = senqText.replace( HmConst.SENQ_REPLACE_REPKEY, GrStr.getRandomStr() );
		}
		if(null != page.senqFooter){
			if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.senqTextFormat)) {
				senqText = senqText + HmConst.NEW_LINE + page.senqFooter;
			} else {
				senqText = senqText + HmConst.HTML_BR_TAG + page.senqFooter;
			}
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SENQ_SEND_FORMAT_HTML.equals(page.senqTextFormat)) {
			senqText = senqText.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
			senqText = senqText.replace("<span style=\"font-size: ", "<font size=\"");
			senqText = senqText.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.senqTextFormat)) {
			senqText = senqText + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			senqText = senqText + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.senqSubject, senqText, sendToList, page.senqFromMadd, page.senqFromName, null, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();
	}

	/**
	 * アンケート登録
	 * @param  ページクラス
	 */
	public Integer enqInsert(final Hmma013118Page page)
	{
		//アンケート情報登録
		final EnqueteDto enqDto4Ins = this.setEnqueteDto(page);
		int cnt = this.enqueteDao.insert(enqDto4Ins);
		//アンケート番号取得
		final Integer currentEnqNo = this.enqueteDao.getCurrvalEnqNoSeq();

        for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) page.enqQuestionItems){
    		//アンケート設問TBLの登録
        	final EnqQuestionDto enqqDto4Ins = this.setEnqQuestionDto(page, enqqDto, currentEnqNo);
        	this.enqQuestionDao.insert(enqqDto4Ins);
    		//アンケート設問番号取得
    		final Integer currentEnqqNo = this.enqQuestionDao.getCurrvalEnqqNoSeq();

    		if(null != enqqDto.getEnqOneAnsItems()){
	            for(EnqOneqAnsitemDto enqoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
	        		//回答項目TBLの登録
	            	final EnqOneqAnsitemDto enqoaDto4Ins = this.setEnqOneqAnsitemDto(page, enqoaDto, currentEnqNo, currentEnqqNo);
	            	this.enqOneqAnsitemDao.insert(enqoaDto4Ins);
	            }
    		}
        }

		this.enqueteDao.updateEnqueteForm(
				page.getHansokuUserDto().getCompanyCd(), currentEnqNo, page.enqOpenType, page.enqSendClient, page.bgcolfield, page.fontcolfield, page.bdcolfield, page.linktext, page.getHansokuUserDto().getHaUserId() );
		return currentEnqNo;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqueteDto setEnqueteDto(final Hmma013118Page page){

		EnqueteDto enqueteDto = new EnqueteDto();

		enqueteDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqueteDto.setEnqName(page.enqName);
		enqueteDto.setEnqNoTermLimit( page.enqNoTermLimit );
		enqueteDto.setEnqOpenDatetime(GrDate.combineDateTime(page.enqOpenDate, page.enqOpenTime, "SECOND"));
		if( false == page.enqNoTermLimit ) {
			enqueteDto.setEnqCloseDatetime(GrDate.combineDateTime(page.enqCloseDate, page.enqCloseTime, "SECOND"));
		} else {
			enqueteDto.setEnqCloseDatetime( GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:sss" ) );
		}
		enqueteDto.setEnqQnameFlg(page.nameflg);
		enqueteDto.setEnqQnickFlg(page.nickflg);
		enqueteDto.setEnqQtelFlg(page.telflg);
		enqueteDto.setEnqQageFlg(page.ageflg);
		enqueteDto.setEnqQsexFlg(page.sexflg);
		enqueteDto.setEnqQjobFlg(page.jobflg);
		enqueteDto.setEnqQmailFlg(page.maddflg);
		enqueteDto.setEnqQaddFlg(page.addcdflg);
		enqueteDto.setEnqQaddressFlg(page.addflg);
		enqueteDto.setEnqQincomeFlg(page.incomeflg);
		enqueteDto.setEnqQfamilyFlg(page.familyflg);
		enqueteDto.setEnqTotalingDatetime(null);
		enqueteDto.setEnqTotalingStatus(HmConst.ENQ_TOTALING_STS_YET);
		enqueteDto.setEnqDelflg(false);
		enqueteDto.setEnqNote(page.enqNote);
		enqueteDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return enqueteDto;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqQuestionDto setEnqQuestionDto(final Hmma013118Page page, final EnqQuestionDto pDto, final Integer currentEnqNo){

		EnqQuestionDto enqQuestionDto = new EnqQuestionDto();

		enqQuestionDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqQuestionDto.setEnqNo(currentEnqNo);
		enqQuestionDto.setEnqqText(pDto.getEnqqText());
		enqQuestionDto.setEnqqKbn(pDto.getEnqqKbn());
		enqQuestionDto.setEnqqDispOrder(pDto.getEnqqDispOrder());
		enqQuestionDto.setEnqqRequiredFlg(pDto.isEnqqRequiredFlg());
		enqQuestionDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return enqQuestionDto;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqOneqAnsitemDto setEnqOneqAnsitemDto(final Hmma013118Page page, final EnqOneqAnsitemDto pDto, final Integer currentEnqNo, final Integer currentEnqqNo){

		EnqOneqAnsitemDto enqOneqAnsitemDto = new EnqOneqAnsitemDto();

		enqOneqAnsitemDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqOneqAnsitemDto.setEnqNo(currentEnqNo);
		enqOneqAnsitemDto.setEnqqNo(currentEnqqNo);
		enqOneqAnsitemDto.setAitemText(pDto.getAitemText());
		enqOneqAnsitemDto.setAitemDispOrder(pDto.getAitemDispOrder());
		enqOneqAnsitemDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return enqOneqAnsitemDto;
	}
}
