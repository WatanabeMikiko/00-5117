/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrStr;

/**
 * アプリケーション契約追加画面
 * @author ikemoto
 *
 */
public class Hmma00203Logic extends HmmaLogic {

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * メール送信処理クラス
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * メール送信処理クラス
	 */
	public CompanyDao companyDao;


	/**
	 * 追加されるアプリケーションのリストを返す
	 * @param addRequestService
	 * @return
	 */
	public List<RequestServiceDto> getRequestService(List<RequestServiceDto> addRequestService){

		String serviceCatCd = "";

		//追加アプリケーション
		List<RequestServiceDto> addRequestSrvItems = new ArrayList<RequestServiceDto>();
        for(RequestServiceDto rsDto : (List<RequestServiceDto>) addRequestService){
        	//選択されたもの
        	if (rsDto.isChecked()) {
        		addRequestSrvItems.add(rsDto);
        		serviceCatCd = rsDto.getServiceCatCd();
        	} else {
        		//チェックされたカテゴリが同じならばアプリケーションもチェックされたものとする
        		if (serviceCatCd.equals(rsDto.getServiceCatCd())) {
        			addRequestSrvItems.add(rsDto);
        		}
        	}
        }

        return addRequestSrvItems;
	}


	/**
	 * メール送信
	 * （オプション出力なし）
	 */
	public void mailSend( List<RequestServiceDto> addRequestSrvItems, HansokuUserDto userDto, String pageId, Integer mailProAppNo) throws IOException {
		mailSend( addRequestSrvItems, userDto, pageId, mailProAppNo, "", "", "", 0, 0, 0);
	}

	/**
	 * メール送信
	 * （オプション出力あり）
	 */
	public void mailSend(
			List<RequestServiceDto> addRequestSrvItems, HansokuUserDto userDto, String pageId, Integer mailProAppNo,
			String coMailBoxSizeStr, String coMailAppCntStr, String coMailFolderCntStr,
			Integer mgAddaPurchaseCnt, Integer mgInitPurchaseCnt, Integer coMgKounyuCnt) throws IOException {

		//アプリケーション文字列
		String appStr = "";
		String preCatName = "";
		String preCatCd = "";
        for(RequestServiceDto rsDto : (List<RequestServiceDto>) addRequestSrvItems){
        	//カテゴリが同じ
        	if (preCatName.equals(rsDto.getServiceCatName())) {
       			appStr += "、";
        		appStr += rsDto.getServiceName();
        	} else {
        	//カテゴリが変わった
        		if (!GrStr.isBlank(appStr)) {
        			appStr += "｝";
        			//オプション表示
        			appStr += this.addOption(preCatCd, coMailBoxSizeStr, coMailAppCntStr, coMailFolderCntStr,
        						mgInitPurchaseCnt, coMgKounyuCnt, mgAddaPurchaseCnt);
        			//改行
        			appStr += "\n";

        		}
        		appStr += "■" + rsDto.getServiceCatName();
       			appStr += "｛";
        		appStr += rsDto.getServiceName();
        	}
        	preCatName = rsDto.getServiceCatName();
        	preCatCd = rsDto.getServiceCatCd();
        }
        appStr += "｝";
		//オプション表示
		appStr += this.addOption(preCatCd, coMailBoxSizeStr, coMailAppCntStr, coMailFolderCntStr,
					mgInitPurchaseCnt, coMgKounyuCnt, mgAddaPurchaseCnt);

		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();

		//利用会社担当者への送信
		List<String> mailRecList = new ArrayList<String>();
		//宛先
		mailRecList.add(userDto.getHaUserMail());
		// 本文設定
		String text =
			String.format(
					this.hmCommonLogic.getStrParam(null, null, pageId+".add.kakunin.mail.text"));
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, pageId+".add.kakunin.mail.subject"),	// 件名
				text + "\n" + appStr,																				// 内容
				mailRecList, 																		// 宛先
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
				this.hmCommonLogic.getStrParam(null, null, pageId+".add.kakunin.mail.sender"), 	// 送信者名
				null,																				// 添付ファイル
				null, null);
		// 送信
		//2010/07/21 ikemoto クライアントへの送信をやめる
		//this.hmMailSender.send();


		//groony側への送信
		this.hmMailSender.setSmtpSvrInfo();
		//会社名の取得
		CompanyDto companyDto = companyDao.selectById(userDto.getCompanyCd());
		String tel = "";
		if (!GrStr.isBlank(companyDto.getCoTel1())) {
			tel = companyDto.getCoTel1();
		}
		if (!GrStr.isBlank(companyDto.getCoTel2())) {
			tel += "-" + companyDto.getCoTel2();
		}
		if (!GrStr.isBlank(companyDto.getCoTel3())) {
			tel += "-" + companyDto.getCoTel3();
		}

		//注文メールの宛先アドレスを取得
		//2010/07/20 ikemoto 送信先をパラメータから取得
		//MailProAppDto proAppDto = mailProAppDao.selectById(HmConst.GROONY_COMPANY_CD, mailProAppNo);
		//if (proAppDto != null) {
    		mailRecList = new ArrayList<String>();
    		//宛先
    		//mailRecList.add(proAppDto.getMpaMailAddress());
    		if ("hmma00205".equals(pageId)) {
    			//解約
    			mailRecList.add(this.hmCommonLogic.getStrParam(null, null, "hmKeiyakuCancel.address"));
    		} else {
    			//追加
    			mailRecList.add(this.hmCommonLogic.getStrParam(null, null, "hmKeiyakuAdd.address"));
    		}
    		// 本文設定
    		text =
    			String.format(
    					this.hmCommonLogic.getStrParam(null, null, pageId+".add.request.mail.text"),
    					companyDto.getCoSyaMei(), tel, userDto.getHaUserName());
    		// 送信情報を設定
    		this.hmMailSender.setSendMailInfo(
    				this.hmCommonLogic.getStrParam(null, null, pageId+".add.request.mail.subject"),	// 件名
    				text + "\n" + appStr,																				// 内容
    				mailRecList, 																		// 宛先
    				hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
    				companyDto.getCoSyaMei() + "-" + userDto.getHaUserName(), 	// 送信者名
    				null,																				// 添付ファイル
    				null, null);
    		// 送信
    		this.hmMailSender.send();
		//}

	}

	/**
	 * オプション文字列の出力
	 *
	 * @param appStr
	 * @param preCatCd
	 * @param coMailBoxSizeStr
	 * @param coMailAppCntStr
	 * @param coMailFolderCntStr
	 * @param mgInitPurchaseCnt
	 * @param coMgKounyuCnt
	 * @param mgAddaPurchaseCnt
	 * @return
	 */
	private String addOption (String preCatCd, String coMailBoxSizeStr, String coMailAppCntStr, String coMailFolderCntStr,
				Integer mgInitPurchaseCnt, Integer coMgKounyuCnt, Integer mgAddaPurchaseCnt) {

		String appStr = "";

		//ジョイントメールオプション表示
		if (HmConst.SERVICE_CD_PRO.equals(preCatCd)) {
			//解約の場合は出力しない
			if (GrStr.isBlank(coMailBoxSizeStr)) {
				return "";
			}
			appStr += "／オプション＜メールBOXサイズ：" + coMailBoxSizeStr +
				"、メールアプリケーション数：" + coMailAppCntStr +
				"、メールフォルダ数：" + coMailFolderCntStr + "＞";
		//メールマガジンオプション表示
		} else if (HmConst.SERVICE_CD_MM.equals(preCatCd)) {
			//解約の場合は出力しない
			if (mgInitPurchaseCnt == 0) {
				return "";
			}
			appStr += "／オプション＜メルマガ配信数:毎月　" + mgInitPurchaseCnt + "通";
				if (coMgKounyuCnt == null || coMgKounyuCnt == 0) {
					appStr += "＋" + mgAddaPurchaseCnt + "×0件＞";
				} else {
					appStr += "＋" + mgAddaPurchaseCnt + "×" + coMgKounyuCnt + "通＞";
				}
		}

		return appStr;

	}
}
