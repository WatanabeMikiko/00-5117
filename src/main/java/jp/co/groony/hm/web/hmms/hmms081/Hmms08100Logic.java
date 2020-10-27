package jp.co.groony.hm.web.hmms.hmms081;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Arrays;

import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrDes;

/**
 * android POS 公開会員番号発行 ロジッククラス
 * @author shirokawa
 */
public class Hmms08100Logic extends Hmms081Logic {
	
	/**
	 * リターンコード：正常
	 */
	private static final Integer RETURN_CODE_NORMAL = 0;
	/**
	 * リターンコード：パラメータエラー
	 */
	private static final Integer RETURN_CODE_PARAM_ERROR = 1;
	/**
	 * リターンコード：シーケンスの現在値の桁数超え
	 */
	private static final Integer RETURN_CODE_DIGIT_OVER = 2;
	/**
	 * リターンコード：その他エラー（サーバ側）
	 */
	private static final Integer RETURN_CODE_OTHER_ERROR = 3;
	
	/**
	 * 公開会員番号ロジック
	 */
	public PublicKaiinNoLogic publicKaiinNoLogic;
	
	/**
	 * パラメータから会員番号を発行しPOSに返す形にする
	 * @param parameter
	 * @return
	 * @throws Exception
	 */
	public String parameterToResponse(String parameter) throws Exception{
		
		//リターンコード（レスポンスに使用する）
		Integer returnCode = RETURN_CODE_NORMAL;
		//公開会員番号（レスポンスに使用する）
		String kyaPublicKaiinNo = "";
		
		//会社コード（パラメータから取り出す）
		Integer companyCd = null;
		//オフィスコード（パラメータから取り出す）
		Integer officeCd = null;
		//ユーザID（パラメータから取り出す）
		String haUserId = null;
		
		//パラメータを複合化する
		try{
			//パラメータの値を複合化する
			String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
			byte[] pdata = GrDes.strToByteArray(parameter);
			byte[] decryptData = GrDes.decrypt(pdata, key);
			
			//バイト配列から各値を切り分ける
			companyCd = GrDes.byteToInt(Arrays.copyOfRange(decryptData, 0, 4));
			officeCd = GrDes.byteToInt(Arrays.copyOfRange(decryptData, 4, 8));
			haUserId = new String(Arrays.copyOfRange(decryptData, 8, decryptData.length));
		}catch(Exception e){
			//パラメータエラー
			returnCode = RETURN_CODE_PARAM_ERROR;
		}
		
		//公開会員番号の発行
		if(returnCode == RETURN_CODE_NORMAL){
			try{
				//公開会員番号を発行する
				kyaPublicKaiinNo = this.publicKaiinNoLogic.getNewPublicKaiinNo(companyCd, officeCd, haUserId);
			}catch(PublicKaiinNoLogic.PublicKaiinNoLogicException e){
				int exceptionCode = e.getExceptionCode();
				if(exceptionCode == PublicKaiinNoLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
					//桁数超え
					returnCode = RETURN_CODE_DIGIT_OVER;
				}else{
					//桁数以外のエラー
					returnCode = RETURN_CODE_OTHER_ERROR;
				}
			}
		}
		
		//POSに返す値を暗号化する
		//リターンコードと発行された公開会員番号をバイト配列化する
		ByteArrayOutputStream baos = new ByteArrayOutputStream ();
		DataOutputStream dos = new DataOutputStream (baos);
		dos.writeInt(returnCode);
		dos.writeBytes(kyaPublicKaiinNo);
		byte[] byteData = baos.toByteArray();
		dos.close();
		baos.close();
		
		//バイト配列を暗号化する
		String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
		byte[] encryptData = GrDes.encrypt(byteData, key);
		
		return GrDes.byteArrayToStr(encryptData);
		
	}
	
}
