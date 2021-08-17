package jp.co.groony.hm.web.hmml.hmml011;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 完了画面
 * @author shirokawa
 */
public class Hmml01110Page extends Hmml011Page {

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml01110Page.class);

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * LiveMemberアプリ登録 QRコードURL
	 */
	@PageScope
	public String lmAppRegQrUrl;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if (this.isCustomizeLmAppRegQrDisp()) {
			createLmAppRegQrCode();
		}

		return null;
	}

	/**
	 * LMアプリ登録QRコード生成
	 */
	private void createLmAppRegQrCode() {
		try {
			String lmAppRegUrl = this.getLiveMembersAppRegisterUrl(this.kokyakuDto.getCompanyCd(), this.officeCd, this.kokyakuDto.getKokyakuCd());
			String lmAppRegQrPath = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
					+ HmConst.COMPANY_FOLDER_NAME + File.separator
					+ this.kokyakuDto.getCompanyCd() + File.separator
					+ HmConst.LM_FOLDER_NAME + File.separator
					+ HmConst.LM_AP_REG_QR_FOLDER_NAME + File.separator;

			if (!GrFile.isExistDirectory(lmAppRegQrPath)) {
				GrFile.makeDirectory(lmAppRegQrPath);
			}

			lmAppRegQrPath = lmAppRegQrPath + this.kokyakuDto.getKokyakuCd().toString() + HmConst.LM_AP_REG_QR_FILE_NAME;

			if (GrFile.isExistFile(lmAppRegQrPath)) {
				GrFile.del(lmAppRegQrPath);
			}
			GrStr.createQRCode(lmAppRegUrl, lmAppRegQrPath);

			this.lmAppRegQrUrl = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY)
					+ HmConst.COMPANY_FOLDER_NAME + "/"
					+ this.kokyakuDto.getCompanyCd() + "/"
					+ HmConst.LM_FOLDER_NAME + "/"
					+ HmConst.LM_AP_REG_QR_FOLDER_NAME + "/"
					+ this.kokyakuDto.getKokyakuCd().toString() + HmConst.LM_AP_REG_QR_FILE_NAME;

		} catch (IOException e) {
			clog.error("LMアプリ登録QRコード作成でException発生", e);
		}
	}

	public Class<?> prerender() {

		return null;
	}

	/**
	 * LiveMembersアプリ 登録URLを取得
	 *
	 * @param companyCd	会社コード [必須]
	 * @param officeCd		店舗コード [必須]
	 * @param kokyakuCd	顧客コード [必須]
	 * @return LiveMembers ログインURL
	 */
	public String getLiveMembersAppRegisterUrl(final Integer companyCd, final Integer officeCd, final Integer kokyakuCd) {

		StringBuffer sbData = new StringBuffer();
		try {
			String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));

			ByteArrayOutputStream baos = new ByteArrayOutputStream ();
			DataOutputStream dos = new DataOutputStream (baos);
			dos.writeInt(companyCd);
			dos.writeInt(officeCd);
			dos.writeInt(kokyakuCd);
			byte[] byteData = baos.toByteArray();
			dos.close();
			baos.close();
			byte[] encryptData = GrDes.encrypt(byteData, key);
			for(byte d : encryptData){
				sbData.append(String.format("%02x", d));
			}
		} catch (Exception e) {
			return null;
		}

		String liveMembersRegisterUrl = null;
		try {
			liveMembersRegisterUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "reg3?p=" + sbData.toString();
		} catch (IOException e) {
			return null;
		}

		return liveMembersRegisterUrl;
	}

	/**
	 * QRコードURL（PCリンク）
	 * @return
	 */
	public String getLmAppRegQrUrlSrc(){

		if (this.lmAppRegQrUrl == null) {
			return "";
		}

		return this.lmAppRegQrUrl;
	}
}
