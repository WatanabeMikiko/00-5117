/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.util.GrFile;




/**
 * android POS 同期処理（アプリケーションログ アップロード） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08004Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * アプリケーションログ アップロード
	 */
	public void appLogUpload( final String companyCd, final String officeCd, final String termId, final String dateStr, final String log ) throws Exception {
		
		// 格納先ディレクトリパス
		String dirPath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmSyncConst.DIR_NAME_LOG_ANDROID_POS;
		
		// 格納先ディレクトリが存在しない場合 作成。
		GrFile.makeDirectory( dirPath );
		
		// ファイル名
		String fileName = "POS-" + companyCd + "-" + officeCd + "-" + termId + "-" + dateStr + ".log";
		
		// 格納先ファイルパス
		String filePath = 
			dirPath + 
			File.separator +
			fileName;
		
		// ログ書き込み
		Writer fw = new OutputStreamWriter( new FileOutputStream( filePath, true ), "utf-8" );
	    fw.write( log );
		fw.close();
	}
	
}
