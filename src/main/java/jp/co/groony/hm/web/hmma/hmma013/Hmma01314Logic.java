/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.EnqTestReciverDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dao.SendEnqKokyakuDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dao.SenqExceptionDao;
import jp.co.groony.hm.dto.EnqTestReciverDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * アンケート－通知メール配信（編集確定）
 * @author T.Anzawa
 *
 */
public class Hmma01314Logic extends Hmma013Logic {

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
	 * アンケートテスト配信TBL DAO
	 */
	public EnqTestReciverDao enqTestReciverDao;

	/**
	 * 配信登録変更
	 * @throws IOException
	 */
	public void updateSendEnquete(final Hmma01314Page page) throws IOException{

		//現行のアンケートメール配信タスク（日時指定起動）をキャンセル
		try{
			//2010/05/20 ikemoto 配信済の場合はメールの編集、再配信ができるように変更
			//ステータスが配信済の場合はタスクのキャンセルはしない
			//アンケートウイザードを途中で終了して後日メール配信を登録する場合もキャンセルしない（ステータスがnull）
			if (page.senqDtoForUpd.getSenqSendStatus() != null
					&& !HmConst.SENQ_SEND_STS_END.equals(page.senqDtoForUpd.getSenqSendStatus())
					&& !HmConst.SENQ_SEND_STS_ERREND.equals(page.senqDtoForUpd.getSenqSendStatus())) {

				this.hmDynamicTaskLogic.cancelDTask(page.senqDtoForUpd.getSenqDtaskId());

			}
		}catch(SRuntimeException e){
			//ダイナミックタスクデータなし例外は処理継続。それ以外は例外返却する。
			if(!"Eapp0004".equals(e.getMessageCode())) throw e;
		}
		//アンケートメール配信タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.senqDtoForUpd.getEnqNo().toString());	//アンケート番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		Integer senqDTaskId = null;	//タスクID
		if(HmConst.SENQ_SEND_KBN_NONDELAY.equals(page.senqDtoForUpd.getSenqSendKbn())){
			//即時起動
			senqDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
							DTASK_SENQ_FID, page.getHansokuUserDto().getCompanyCd(),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());

		}else if(HmConst.SENQ_SEND_KBN_TIMER.equals(page.senqDtoForUpd.getSenqSendKbn())){
			//日時指定起動
			senqDTaskId = this.hmDynamicTaskLogic.registTimerBootDTask(
							DTASK_SENQ_FID, page.getHansokuUserDto().getCompanyCd(),
							GrDate.timestampToStr(page.senqDtoForUpd.getSenqSendDatetime(), "yyyy/MM/dd HH:mm"),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());
		}else{
			throw new SRuntimeException("Eapp0003");
		}

		//画像パス変換セット
		page.senqDtoForUpd.setSenqText(page.senqText);
		page.senqDtoForUpd.setSenqFooter(page.senqFooter);
		//アンケート通知メール配信TBLを更新
		SendEnqueteDto senqDto = this.setSenqDtoForUpd(page, senqDTaskId);
		try{
			//2010/05/20 ikemoto アンケートウイザードを途中でやめて、後でメール配信を登録した場合はinsertする
			if (page.senqDtoForUpd.getSenqSendStatus() == null) {
				senqDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				senqDto.setRegDate(GrDate.getSysTimestamp());
				senqDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				senqDto.setTimestamp(GrDate.getSysTimestamp());

				this.sendEnqueteDao.insert(senqDto);
			} else {
				this.sendEnqueteDao.update(senqDto);
			}
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他警告
			throw new SRuntimeException("Wapp0001");
		}

		if( HmConst.SENQ_TARGETKBN_INDIVIDUAL.equals(senqDto.getSenqTargetKbn()))
		{
			//個別指定配信顧客を削除
			this.sendEnqKokyakuDao.deleteByEnqNo(page.getHansokuUserDto().getCompanyCd(), senqDto.getEnqNo());

			//個別指定配信顧客の登録
			this.sendEnqKokyakuDao.insertSenqIndividualByTmp(senqDto.getEnqNo(), page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), page.request.getRequestedSessionId());
		}

		//アンケートフォームの更新
		this.enqueteDao.updateEnqueteForm(
				page.getHansokuUserDto().getCompanyCd(), page.senqDtoForUpd.getEnqNo(), page.enqOpenType, page.enqSendClient, page.bgcolfield, page.fontcolfield, page.bdcolfield, null, page.getHansokuUserDto().getHaUserId() );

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

		return;
	}

	/**
	 * アンケート通知メール配信情報を設定する
	 */
	private SendEnqueteDto setSenqDtoForUpd(final Hmma01314Page page, final Integer senqDTaskId){

		//詳細画面～編集画面から引き継いだ配信メルマガ情報（更新用）をクローン
		SendEnqueteDto senqDto = page.senqDtoForUpd.clone();

		//配信日時
		if(HmConst.SENQ_SEND_KBN_NONDELAY.equals(senqDto.getSenqSendKbn())){
			senqDto.setSenqSendDatetime(null);	//配信バッチ側で設定する
		}else if(HmConst.SENQ_SEND_KBN_TIMER.equals(senqDto.getSenqSendKbn())){
			senqDto.setSenqSendDatetime(senqDto.getSenqSendDatetime());
		}else{
			throw new SRuntimeException("Eapp0003");
		}
		//ダイナミックタスクID
		senqDto.setSenqDtaskId(senqDTaskId);
		//2010/05/20 ikemoto 配信後のメール編集、再配信を可能に変更したため、タスクの登録時にステータスを配信予定に変更
		senqDto.setSenqSendStatus(HmConst.SENQ_SEND_STS_EXPECTED);

		//更新ユーザ
		senqDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		return senqDto;
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public void sendTestMail(final Hmma01314Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

//		本システムのSMTPサーバ情報を設定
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

//		置換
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

		//送信先アドレスを履歴に保存
		EnqTestReciverDto sTestDto = enqTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.sendTestMadd);
		if (sTestDto == null) {
			sTestDto = new EnqTestReciverDto();
			sTestDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sTestDto.setEnqtrMailAddress(page.sendTestMadd);
			sTestDto.setRegDate(GrDate.getSysTimestamp());
			sTestDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sTestDto.setTimestamp(GrDate.getSysTimestamp());
			sTestDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			enqTestReciverDao.insert(sTestDto);
		}

	}
}
