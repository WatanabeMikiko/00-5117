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
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * オプションの変更画面
 * @author ikemoto
 *
 */
public class Hmma00219Logic extends HmmaLogic {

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
	 * メール送信
	 * （オプション出力あり）
	 */
	public void mailSend(Hmma00219Page page) throws IOException {

		String str1 = "";
		String str2 = "";
		String mailTxt = "";

		//会社情報
		CompanyDto cDto = this.companyDao.selectById(page.getHansokuUserDto().getCompanyCd());

        //利用アカウント数
		str1 = GrStr.trim(page.coAppAccuntStr);
		//9人以下
		if (cDto.getCoAppAccunt() <= 9) {
			str2 = this.hmCommonLogic.getItemName(HmConst.HCD_APP_ACCUNT, cDto.getCoAppAccunt().toString());
		} else {
		//10人以上
			str2 = cDto.getCoAppAccunt() + "人";
		}
		//変更された場合メールの本文に追加
		if (!str1.equals(str2)) {
			mailTxt += "■利用アカウント数：" + str2 + " → " + str1 + "\n";
		}

        //顧客管理レコード数
		str2 = this.hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_RECORD_CNT, cDto.getCoKokyakuRecordCnt().toString());
		if (!str2.equals(page.coKokyakuRecordCntStr)) {
			mailTxt += "■顧客管理レコード数：" + str2 + " → " + page.coKokyakuRecordCntStr + "\n";
		}
        //グループ企業用統合アプリケーション
		if (cDto.isCoAppGroup() != page.coAppGroup) {
			if (cDto.isCoAppGroup()) {
				mailTxt += "■グループ企業用統合アプリケーション：有 → 無\n";
			} else {
				mailTxt += "■グループ企業用統合アプリケーション：無 → 有\n";
			}
		}

		if (page.isMailProOwn()) {
            //メールBOXサイズ
			str2 = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_BOX_SIZE, cDto.getCoMailBoxSize().toString());
			if (!str2.equals(page.coMailBoxSizeStr)) {
				mailTxt += "■メールBOXサイズ：" + str2 + " → " + page.coMailBoxSizeStr + "\n";
			}
            //メールアプリケーション数
			str2 = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_APP_CNT, cDto.getCoMailAppCnt().toString());
			if (!str2.equals(page.coMailAppCntStr)) {
				mailTxt += "■メールアプリケーション数：" + str2 + " → " + page.coMailAppCntStr + "\n";
			}
            //メールフォルダ数
			//2010/09/02 ikemoto メールフォルダー数の削除
			/*
			str2 = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_FOLDER_CNT, cDto.getCoMailFolderCnt().toString());
			if (!str2.equals(page.coMailFolderCntStr)) {
				mailTxt += "メールフォルダ数：" + str2 + "→" + page.coMailFolderCntStr + "\n";
			}
			*/
		}
		if (page.isMailMagazineOwn()) {
			//メルマガ配信数追加購入数
			/* 2009/10/01 ikemoto 毎月の追加に変更
			if (page.coMgKounyuCnt != null && page.coMgKounyuCnt > 0) {
				mailTxt += "メルマガ配信数追加購入数：" + page.coMgKounyuCnt + "\n（" + page.coMgKounyuCnt + "×" + page.mgAddaPurchaseCnt + "通のメルマガ配信が追加になります。）\n";
			}
			*/

			//変更の有無
			boolean changeFlg = false;
			if( null == cDto.getCoMgMonthlyAddCnt() || cDto.getCoMgMonthlyAddCnt() == 0) {
				if( null != page.coMgAddMonthlyCnt ) {
					changeFlg = true;
				}
			} else {
				str2 = cDto.getCoMgMonthlyAddCnt().toString();
				if( null != page.coMgAddMonthlyCnt ) {
					if (!str2.equals(page.coMgAddMonthlyCnt.toString())) {
						changeFlg = true;
					}
				} else {
					changeFlg = true;
				}
			}
			if (changeFlg) {
				String preCnt = "";
    			if( null == cDto.getCoMgMonthlyAddCnt() || cDto.getCoMgMonthlyAddCnt() == 0) {
					preCnt = "なし";
				} else {
					preCnt = cDto.getCoMgMonthlyAddCnt().toString();
				}
    			if (page.coMgAddMonthlyCnt != null && page.coMgAddMonthlyCnt > 0) {
    				mailTxt += "メルマガ配信数追加購入数：" + preCnt + " → " + page.coMgAddMonthlyCnt +
    					"\n（" + page.coMgAddMonthlyCnt + "×" + page.mgAddMonthlyPurchaseCnt + "通のメルマガ配信が毎月追加になります。）\n";
    			} else {
    				mailTxt += "メルマガ配信数追加購入数：" +  preCnt + " → なし\n";
    			}
			}
		}

		//店舗ごとのファイル容量制限サイズ
		String fileSizeTxt = "";
		for (KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto : page.kounyuOfficeFileSizeLimitDtoItems) {
			if (!kounyuOfficeFileSizeLimitDto.getSizeLimit().equals(kounyuOfficeFileSizeLimitDto.getPreSizeLimit())) {
				fileSizeTxt += "     " + kounyuOfficeFileSizeLimitDto.getOfName() + "(店舗コード[" + kounyuOfficeFileSizeLimitDto.getOfficeCd() + "]): " +
					GrFile.byteLengthToStr(kounyuOfficeFileSizeLimitDto.getPreSizeLimit()) + " → " + GrFile.byteLengthToStr(kounyuOfficeFileSizeLimitDto.getSizeLimit()) + "\n";
			}
		}
		if (!GrStr.isBlank(fileSizeTxt)) {
			mailTxt += "■メディア容量\n";
			mailTxt += fileSizeTxt;
		}

		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();

		//利用会社担当者への送信
		List<String> mailRecList = new ArrayList<String>();
		//宛先
		mailRecList.add(page.getHansokuUserDto().getHaUserMail());
		// 本文設定
		String text =
			String.format(
					this.hmCommonLogic.getStrParam(null, null, "hmma00219.opt.kakunin.mail.text"));
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, "hmma00219.opt.kakunin.mail.subject"),	// 件名
				text + "\n" + mailTxt,																				// 内容
				mailRecList, 																		// 宛先
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
				this.hmCommonLogic.getStrParam(null, null, "hmma00219.opt.kakunin.mail.sender"), 	// 送信者名
				null,																				// 添付ファイル
				null, null);
		// 送信
		//2010/07/21 ikemoto クライアントへの送信をやめる
		//this.hmMailSender.send();


		//groony側への送信
		this.hmMailSender.setSmtpSvrInfo();
		//会社名の取得
		CompanyDto companyDto = companyDao.selectById(page.getHansokuUserDto().getCompanyCd());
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
		//MailProAppDto proAppDto = mailProAppDao.selectById(HmConst.GROONY_COMPANY_CD, HmConst.MAIL_PRO_UPD_OPTION_APP_NO);
		//if (proAppDto != null) {
    		mailRecList = new ArrayList<String>();
    		//宛先
    		//mailRecList.add(proAppDto.getMpaMailAddress());
    		mailRecList.add(this.hmCommonLogic.getStrParam(null, null, "hmEditOption.address"));
    		// 本文設定
    		text =
    			String.format(
    					this.hmCommonLogic.getStrParam(null, null, "hmma00219.opt.request.mail.text"),
    					companyDto.getCoSyaMei(), tel, page.getHansokuUserDto().getHaUserName());
    		// 送信情報を設定
    		this.hmMailSender.setSendMailInfo(
    				this.hmCommonLogic.getStrParam(null, null, "hmma00219.opt.request.mail.subject"),	// 件名
    				text + "\n" + mailTxt,																				// 内容
    				mailRecList, 																		// 宛先
    				hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
    				companyDto.getCoSyaMei() + "-" + page.getHansokuUserDto().getHaUserName(), 	// 送信者名
    				null,																				// 添付ファイル
    				null, null);
    		// 送信
    		this.hmMailSender.send();
		}
	//}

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
			appStr += "／オプション＜メールBOXサイズ：" + coMailBoxSizeStr +
				"、メールアプリケーション数：" + coMailAppCntStr +
				"、メールフォルダ数：" + coMailFolderCntStr + "＞";
		//メールマガジンオプション表示
		} else if (HmConst.SERVICE_CD_MM.equals(preCatCd)) {
			appStr += "／オプション＜メルマガ配信数:" + mgInitPurchaseCnt + "件";
				if (coMgKounyuCnt == null || coMgKounyuCnt == 0) {
					appStr += "＞";
				} else {
					appStr += "＋" + mgAddaPurchaseCnt + "×" + coMgKounyuCnt + "件＞";
				}
		}

		return appStr;

	}
}
