/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.SendEnqKokyakuDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dao.SenqExceptionDao;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SendEnqKokyakuDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.dto.SenqExceptionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * アンケート－通知メール配信（入力確定）
 * @author T.Anzawa
 *
 */
public class Hmma01311Logic extends Hmma013Logic {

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
	 * 配信登録
	 * @throws IOException
	 */
	public void registSendEnquete(final Hmma01311Page page) throws IOException{

		// アンケート情報登録
		EnqueteDto enqueteDto = this.enqueteDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param );
		enqueteDto.setEnqOpenType( page.enqOpenType );
		enqueteDto.setEnqSendClient( page.enqSendClient );
		enqueteDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		this.enqueteDao.update( enqueteDto );

		//アンケート通知メール配信TBLに登録
		SendEnqueteDto senqDto = this.setSenqDtoForIns(page);
		this.sendEnqueteDao.insert(senqDto);

		if( (HmConst.SENQ_TARGETKBN_KOKYAKU.equals(page.senqTargetKbn)) &&
				(null != page.senqExceptKokyakuItems && 0 != page.senqExceptKokyakuItems.size()) )
		{
			//配信除外顧客の登録
			List<SenqExceptionDto> senqeDtoList = new ArrayList<SenqExceptionDto>();
	        for(KokyakuDto koDto : (List<KokyakuDto>) page.senqExceptKokyakuItems){
	        	//配信除外顧客DTOに詰替え
	        	SenqExceptionDto senqeDto = new SenqExceptionDto();
	        	senqeDto.setEnqNo(page.enqNo4Param);
	        	senqeDto.setKokyakuCd(koDto.getKokyakuCd());
	        	senqeDto.setCompanyCd(koDto.getCompanyCd());
	        	senqeDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
	        			page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
	        	//配信除外顧客LISTにADD
	        	senqeDtoList.add(senqeDto);
	        }
	        //配信除外顧客TBLにバッチINSERT
	        this.senqExceptionDao.insertBatch(senqeDtoList);

		}else if( (HmConst.SENQ_TARGETKBN_INDIVIDUAL.equals(page.senqTargetKbn)) &&
					(null != page.senqIndividualKokyakuItems && 0 != page.senqIndividualKokyakuItems.size()) )
		{
			//個別指定顧客の登録
			List<SendEnqKokyakuDto> senqKoDtoList = new ArrayList<SendEnqKokyakuDto>();
	        for(KokyakuDto koDto : (List<KokyakuDto>) page.senqIndividualKokyakuItems){
	        	//個別指定顧客DTOに詰替え
	        	SendEnqKokyakuDto senqKoDto = new SendEnqKokyakuDto();
	        	senqKoDto.setEnqNo(page.enqNo4Param);
	        	senqKoDto.setKokyakuCd(koDto.getKokyakuCd());
	        	senqKoDto.setCompanyCd(koDto.getCompanyCd());
	        	senqKoDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
	        			page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
	        	//個別指定顧客LISTにADD
	        	senqKoDtoList.add(senqKoDto);
	        }
	        //個別指定顧客TBLにバッチINSERT
	        this.sendEnqKokyakuDao.insertBatch(senqKoDtoList);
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

		//アンケートフォームの更新
		this.enqueteDao.updateEnqueteForm(
				page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param, page.enqOpenType, page.enqSendClient, page.bgcolfield, page.fontcolfield, page.bdcolfield, null, page.getHansokuUserDto().getHaUserId() );


		//送信元アドレスを履歴テーブルに保存する
		//入力項目と一致するデータがなければ登録
		/*
		List<EnqMailSenderDto> senderList = enqMailSenderDao.selectByAddressAndName(
				page.getHansokuUserDto().getCompanyCd(), page.senqFromMadd, page.senqFromName);
		if (senderList == null || senderList.size() == 0) {
			EnqMailSenderDto senderDto = new EnqMailSenderDto();
			senderDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			senderDto.setEnqmsMailAddress(page.senqFromMadd);
			senderDto.setEnqmsSenderName(page.senqFromName);
			senderDto.setRegDate(GrDate.getSysTimestamp());
			senderDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			senderDto.setTimestamp(GrDate.getSysTimestamp());
			senderDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			enqMailSenderDao.insert(senderDto);
		}
		*/

		return;
	}

	/**
	 * アンケート通知メール配信を設定する
	 */
	private SendEnqueteDto setSenqDtoForIns(final Hmma01311Page page){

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
	public void sendTestMail(final Hmma01311Page page) throws IOException{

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

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.senqSubject, senqText, sendToList, page.senqFromMadd, page.senqFromName, null, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();
	}
}
