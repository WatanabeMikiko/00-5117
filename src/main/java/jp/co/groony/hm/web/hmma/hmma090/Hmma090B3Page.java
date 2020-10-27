/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * メディア容量管理
 * ダウンロード用
 *
 * @author ikemoto
 */
public class Hmma090B3Page extends Hmma090Page{

	/**
	 * ファイルパス
	 */
	@PageScope
	public String filePath;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期
	 * @return
	 */
	public Class initialize() throws IOException {

		String fileName = GrFile.getFileName(filePath);
		String attachFilePath = GrFile.getFolderPath(filePath);


		this.dlFile( fileName, attachFilePath );

		return null;
	}

}
