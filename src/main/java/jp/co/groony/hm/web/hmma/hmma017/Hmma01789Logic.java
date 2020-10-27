/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 顧客データインポート ロジック
 * 
 * @author hamada
 * 
 */
public class Hmma01789Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * アップロードファイルのヴァリデーション
	 * @param page
	 * @throws SRuntimeException
	 */
	public void validateUploadFile(final UploadedFile uploadedFile) {
		
		if( null != uploadedFile ) {
			String upfileName = GrFile.getFileName( uploadedFile.getName() );
			// アップロードファイル名チェック
			if( true == GrFile.invalidName( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp0003", args );
			}
			// アップロードファイル種別チェック
			if( false == GrFile.isCSVFile( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp1173", args );
			}
		}
	}
	
}
