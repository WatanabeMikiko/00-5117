/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk000;

import java.io.IOException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.logic.HmMobileLogic;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * モバイル－会員情報入力完了画面　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00001Page extends HmmkPage {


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
	 * 店名
	 */
	@SubapplicationScope
	public String kaiinSyamei;

	/**
	 * 会社のロゴ画像のパス
	 */
	@SubapplicationScope
	public String kaiinSyaLogoImagePath;

	/**
	 * 会員メール登録番号
	 */
	@SubapplicationScope
	public Integer kaiinMailRegisterNo;

	/**
	 * 会員メール件名
	 */
	@PageScope
	public String sabject;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00001Logic hmmk00001Logic;

	/**
	 * 携帯用ロジック
	 */
	public transient HmMobileLogic hmMobileLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		if (this.sabject == null) {

			//件名に暗号化した会員メール登録番号
			String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
			this.sabject = GrBase64.encryptBASE64Url(GrDes.encrypt(GrDes.intToByte(this.kaiinMailRegisterNo), key));

			//本文
			//String body = URLEncoder.encode("そのまま送信してください。",encode) ;
		} else {
			//会員メール登録番号 取得
			try {
				String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
				this.kaiinMailRegisterNo = GrDes.byteToInt( GrDes.decrypt(GrBase64.decryptBASE64Url(this.sabject), key) );
			} catch(Exception e) {
				FacesMessageUtil.addInfoMessage("Eapp4001");
				return null;
			}
			KaiinMailRegisterDto kaiinMailRegisterDto = hmmk00001Logic.getKaiinMailRegisterDto(this.kaiinMailRegisterNo);

			//店名、ロゴ画像パス 取得
			CompanyDto companyDto = hmmk00001Logic.getCompanyDto(kaiinMailRegisterDto.getCompanyCd());
			this.kaiinSyamei = companyDto.getCoKaiinSyaMei();
			try {
				this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);
			} catch(Exception e) {
				this.kaiinSyaLogoImagePath = null;
			}
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//URLに情報を付加
		this.addData(this.sabject, "windows-31j");

		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * メール送信リンク
	 * @return
	 * @throws Exception
	 */
	public String getmailLinkHref()throws IOException,NoSuchAlgorithmException,BadPaddingException,IllegalBlockSizeException,InvalidKeyException,NoSuchPaddingException{

		//SoftBankの場合のみメールアドレスを UTF-8 でエンコードする。その他はSHIFT-JIS
		String encode = this.hmMobileLogic.getMobileCarrier(this.request).equals(HmMobileLogic.MOBILE_CARRIER_SOFTBANK) ? "utf-8" : "windows-31j";

		//送信先メールアドレス
		String mailAddresses = this.hmCommonLogic.getStrParam(null, null, "hmmk000.emp.kaiin.mail.reciver.address");

		return "mailto:" + mailAddresses + "?subject=" + URLEncoder.encode(sabject, encode);// + "&body=" + body;

	}

	/**
	 * 会社のロゴ画像
	 * @return
	 */
	public String getkaiinSyaLogoImageSrc()throws IOException{
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk009/hmmk00900.html?dataPath=" + this.kaiinSyaLogoImagePath + "&newwindow=true";
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像表示可否
	 * @return
	 */
	public boolean isKaiinSyaLogoImageDisp(){
		return !GrStr.isBlank(this.kaiinSyaLogoImagePath);
	}
}
