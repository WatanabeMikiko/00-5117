/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml006;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * モバイル－ご意見ご要望送信　ページ
 */
public class Hmml00601Page extends HmmlPage {


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smgText;
//	/**
//	 * 本文
//	 */
//	@SubapplicationScope
//	public String smgTextMessage;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
//
//	/**
//	 * セッションID
//	 */
//	@PageScope
//	public String sessionid;
//
//	/**
//	 * 画面ロジック
//	 */
//	public transient Hmml00601Logic hmml00601Logic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	public CompanyDao companyDao;
	public OfficeDao officeDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

//		this.addUrlParam();
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doPrevious() {
		return Hmml00600Page.class;
	}


	/**
	 * メール送信
	 * @throws IOException
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class doSmgSend() throws IOException{

		//送信
		this.sendMail(this);

		return Hmml00602Page.class;
	}

	/**
	 * メール修正
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgText")
	public Class doChange() throws IOException{

		return Hmml00600Page.class;
	}

	/**
	 * 改行コードを<BR/>に置換して表示
	 * @return
	 */
	public String getSmgTextDisp(){
		return GrStr.newlineToBrtag(this.smgText);
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * メール送信
	 * @throws IOException
	 */
	public void sendMail(final Hmml00601Page page) throws IOException{

		KokyakuLoginDto kLoginDto = page.getKokyakuLoginDto();

		//テキストメール
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
//		sendToList.add(this.hmCommonLogic.getStrParam(null, null, "hmmk00501.mail.address"));
		String sendToMailAddress = this.getSendToMailAddress(kLoginDto.getCompanyCd(), kLoginDto.getKyaMyTenpo());
		if (sendToMailAddress == null) throw new SRuntimeException("Eapp4051");
		sendToList.add(sendToMailAddress);

		//本文にテスト顧客名埋め込み
		String smgText = page.smgText;

		String smgTitle = this.hmCommonLogic.getStrParam(null, null, "hmmk00501.mail.subject");

		smgText = smgText +
					HmConst.NEW_LINE +
					HmConst.NEW_LINE +
					HmConst.NEW_LINE + page.getKokyakuLoginDto().getKokyakuCd() +
					HmConst.NEW_LINE + page.getKokyakuLoginDto().getKyaName() +
					HmConst.NEW_LINE + page.getKokyakuLoginDto().getKyaMailAddress();


		smgText = smgText + HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				smgTitle, smgText, sendToList, hmCommonLogic.getStrParam(null, null, "webmaster.address"), page.getKokyakuLoginDto().getKyaName(), null, null, null);

		//送信
		this.hmMailSender.sendSimpleMail();
	}
	/**
	 * 送信先アドレス取得
	 * @author kakuta
	 * @param companyCd		会社コード
	 * @param kyaMyTenpo	マイ店舗（オフィスコード）
	 * @return 送信先アドレス
	 */
	public String getSendToMailAddress(final Integer companyCd, final Integer kyaMyTenpo) {

		String sendToMailAddress = null;

		//会社コードがnullの場合はnullを戻す。
		if (companyCd == null) return sendToMailAddress;

		//マイ店舗が設定されていた場合、店舗のメールアドレスを取得する。
		if (sendToMailAddress == null && kyaMyTenpo != null) {
			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, kyaMyTenpo);
			if (officeDto != null) sendToMailAddress = officeDto.getOfMail();
		}

		//店舗からメールアドレスが取得できなかった場合、自社情報からメールアドレスを取得する。
		if (sendToMailAddress == null && companyCd != null) {
			CompanyDto companyDto = this.companyDao.selectById(companyCd);
			if (companyDto != null) sendToMailAddress = companyDto.getCoMailAddress();
		}

		return sendToMailAddress;
	}






}
