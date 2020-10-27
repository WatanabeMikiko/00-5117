/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk005;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;

import org.seasar.framework.exception.SRuntimeException;



/**
 *モバイル－ご意見ご要望送信　ロジック
 * @author fukuie
 *
 */
public class Hmmk00501Logic extends HmmkLogic {

	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * メール送信
	 * @throws IOException
	 */
	public void sendMail(final Hmmk00501Page page) throws IOException{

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
