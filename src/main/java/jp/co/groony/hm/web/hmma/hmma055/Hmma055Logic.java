/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ML　スーパークラス
 * @author shimajiri
 *
 */
public class Hmma055Logic extends HmmaLogic {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 
	 * @author shimajiri;2010/06/06
	 */
	protected final int BUFFER_SIZE = 4096;

/*----------------------------------------------*/
/* メンバ										*/
/*----------------------------------------------*/
	/**
	 * 
	 * @author shimajiri;2010/06/09
	 */
	public HaUserMlChkDao haUserMlChkDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * InputStreamをStringに変換
	 * @author shimajiri;2010/06/09
	 * @param in
	 * @return
	 * @throws IOException
	 */
	// read InputStream and return output as String
	public String streamToString(InputStream in) throws IOException {

		byte[] buf = new byte[BUFFER_SIZE];

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		int len;

		while ((len = in.read(buf, 0, BUFFER_SIZE))>0){
			out.write(buf, 0, len);
		}

		return out.toString( "euc-jp" );
	}
	
	
	/**
	 * 送信メール添付ファイルテンポラリフォルダにファイルをアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadSmdFileTmp( final UploadedFile uploadedFile, final Integer companyCd, final String haUserDir, final Integer idx ) throws IOException {
		
		// メールテンプレ添付ファイルテンポラリフォルダ
		String haUserTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			haUserDir + 
			File.separator +
			HmConst.SMD_TEMP_FOLDER_NAME + 
			File.separator +
			idx;
		GrFile.del(haUserTmpDir);
		GrFile.makeDirectory(haUserTmpDir);

		// アップロード先パス（書き込み先）
		String wFilePath = haUserTmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
	}

}
