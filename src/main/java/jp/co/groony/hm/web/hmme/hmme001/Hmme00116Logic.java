package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDes;

/**
 *  ECサイト － ユーザ登録プライバシーポリシー画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00116Logic extends HmmeLogic {

	/**
	 * 復号化
	 * @param b64DesStr DESで暗号化され、さらにBase64でエンコードされた文字列
	 * @return 複合化した文字列
	 * @throws IOException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException
	 */
	private String decrypt(String base64Str) throws IOException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

		String seedKey = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
		return new String(GrDes.decrypt(GrBase64.decryptBASE64(base64Str), seedKey));
	}


	/**
	 * 文字列(会社コード-店舗コード-メールアドレス区分-メールアドレス)を分割してページクラスの変数に入れる
	 * @param page
	 * @param urlparam
	 * @throws IOException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws InvalidKeyException
	 */
	public void setPageParam(Hmme00116Page page) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, IOException {

		String urlparam = decrypt(page.p1);

		//会社コード
		page.eCompanyCd = Integer.valueOf(urlparam.substring(0, urlparam.indexOf("-")));

		//店舗コード
		urlparam = urlparam.substring(urlparam.indexOf("-")+1, urlparam.length());
		page.eOfficeCd =  Integer.valueOf(urlparam.substring(0, urlparam.indexOf("-")));

		//メールアドレス区分
		urlparam = urlparam.substring(urlparam.indexOf("-")+1, urlparam.length());
		page.makKbn =  urlparam.substring(0, urlparam.indexOf("-"));

		//メールアドレス
		page.kyaMailAddress = urlparam.substring(urlparam.indexOf("-")+1, urlparam.length());

	}

}
