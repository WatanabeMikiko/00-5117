/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmDynamicResponse;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 動的レスポンス処理
 * @author ootsubo
 *
 */
public class Hmma09099Page extends Hmma090Page {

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
