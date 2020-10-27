package jp.co.groony.hm.web.hmml.hmml020;

import java.util.Arrays;

import jp.co.groony.hm.web.hmml.HmmlAppLogic;
import jp.co.groony.util.GrDes;

/**
 * LiveMembersアプリ QRコード ロジック
 * @author shirokawa
 */
public class Hmml02013Logic extends HmmlAppLogic {

	/**
	 * 会員登録(16進)データの複合化
	 * @param pData
	 * @return
	 * @throws Exception
	 */
	public Integer[] decryptHex(String pData)throws Exception{

		byte[] data = this.decryptByteArray(this.strToByteArray(pData));

		byte[] byteCompanyCd = Arrays.copyOfRange(data, 0, 4);
		byte[] byteOfficeCd = Arrays.copyOfRange(data, 4, 8);
		byte[] byteKokyakuCd = Arrays.copyOfRange(data, 8, 12);

		Integer[] ret = new Integer[3];

		ret[0] = GrDes.byteToInt(byteCompanyCd);
		ret[1] = GrDes.byteToInt(byteOfficeCd);
		ret[2] = GrDes.byteToInt(byteKokyakuCd);

		return ret;
	}

	/**
	 * 16進数の文字列をバイト配列に変換
	 * @param hex
	 * @return
	 */
	public byte[] strToByteArray(String hex){
		byte[] bytes = new byte[hex.length() / 2];
		for(int index = 0; index < bytes.length; index++){
			bytes[index] = (byte) Integer.parseInt(hex.substring(index * 2, (index + 1) * 2), 16);
		}
		return bytes;
	}

	/**
	 * byte配列を複合化
	 * @param desData
	 * @return
	 * @throws Exception
	 */
	public byte[] decryptByteArray(byte[] desData) throws Exception{
		String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
		return GrDes.decrypt(desData, key);
	}

}
