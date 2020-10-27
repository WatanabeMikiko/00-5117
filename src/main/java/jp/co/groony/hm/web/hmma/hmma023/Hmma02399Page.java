/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.io.File;
import java.io.IOException;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 動的レスポンス処理
 * @author ootsubo
 *
 */
public class Hmma02399Page extends Hmma023Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 出力するデータ種別
	 * １：テキスト
	 * ２：画像
	 */
	@PageScope
	public String printType;

	/**
	 * 出力元データのパス
	 */
	@PageScope
	public String dataPath;

	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
		hmDynamicResponse.setHmProp( this.hmProp );
		hmDynamicResponse.setRequest( this.request );
		hmDynamicResponse.setResponse( this.response );

//		String data =
//			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
//			File.separator  +
//			this.dataPath;
//		if(!GrFile.isExistFile(data)){
//			return null;
//		}


		if( HmConst.PRINT_TYPE_ASCII.equals( printType ) ) {
			hmDynamicResponse.outAsciiData( this.dataPath );
		} else {
			hmDynamicResponse.outBinaryData( this.dataPath );
		}

		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();


		/**
		 * @author shimajiri;2010/10/20 追加
		 */

		//画像パス
		String filePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
    		File.separator  +
    		this.dataPath;

		int lastSeparate = filePath.lastIndexOf(File.separator);
		String folderPath = filePath.substring(0, lastSeparate); //作成フォルダまでのフォルダパス取得
//		int tempSeparate = folderPath.lastIndexOf("/");
//		String tempFolderPath="";
//		if(tempSeparate != -1){
//			tempFolderPath = folderPath.substring(0, tempSeparate); //tempまでのフォルダパス取得
//		}

		String enqTempFolder = HmConst.SALES_RANK_CHART_FOLDER_NAME + "/" + HmConst.TEMP_FOLDER_NAME ;

		//dataPathの中に、enq_total\temp が含まれていたら
		if (this.dataPath.indexOf(enqTempFolder) != -1) {
			//ファイルの削除
			GrFile.del(filePath);
	    	// フォルダの削除
			// フォルダの中身が入っていると削除されない
			File delFile = new File(folderPath );
			delFile.delete();
		}

		return null;
	}
}
