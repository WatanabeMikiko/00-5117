/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml009;

import java.io.IOException;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 動的レスポンス処理
 * @author ootsubo
 *
 */
public class Hmml00999Page extends HmmlPage {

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

		HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
		hmDynamicResponse.setHmProp( this.hmProp );
		hmDynamicResponse.setRequest( this.request );
		hmDynamicResponse.setResponse( this.response );

		if( HmConst.PRINT_TYPE_ASCII.equals( printType ) ) {
			hmDynamicResponse.outAsciiData( this.dataPath );
		} else if (HmConst.PRINT_TYPE_PDF.equals( printType )) {
			hmDynamicResponse.outPdfData( this.dataPath );
		} else {
			hmDynamicResponse.outBinaryData( this.dataPath );
		}

		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();

		return null;
	}
}
