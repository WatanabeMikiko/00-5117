/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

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
public class Hmma05603Page extends Hmma056Page {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public transient Hmma05603Logic hmma05603Logic;
	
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
		
		
		try {
			if( HmConst.PRINT_TYPE_ASCII.equals( printType ) ) {
				hmDynamicResponse.outAsciiData( this.dataPath );
			} else {
				String realPath = this.dataPath;
				/**
				if( 0 < this.dataPath.indexOf( "recv" ) ) {
					
					String[] params = this.dataPath.split("/");
					String companyCd = params[1];
					String mpaNo = params[3];
					String mpfNo = params[4];
					String mailNo = params[6];
					
					realPath = "";
					String[] strs = this.dataPath.split( "/" );
					
					realPath =
						HmConst.COMPANY_FOLDER_NAME +
						"/" +
						companyCd +
						"/" + 
						HmConst.MAIL_FOLDER_NAME +
						"/" +
						mpaNo +
						"/" +
						mpfNo +
			    		"/" +
			    		HmConst.RECV_MAIL_FOLDER_NAME +
			    		"/" +
			    		mailNo +
			    		"/" +
			    		HmConst.MAIL_HTML_IMG_FOLDER_NAME + 
			    		"/" +
			    		strs[strs.length-1];
					
				} else if( 0 < this.dataPath.indexOf( "send" ) ) {
					
					String[] params = this.dataPath.split("/");
					String companyCd = params[1];
					String mpaNo = params[3];
					String mpfNo = params[4];
					String mailNo = params[6];
					
					realPath = "";
					String[] strs = this.dataPath.split( "/" );
					
					realPath =
						HmConst.COMPANY_FOLDER_NAME +
						"/" +
						companyCd +
						"/" + 
						HmConst.MAIL_FOLDER_NAME +
						"/" +
						mpaNo +
						"/" +
						mpfNo +
			    		"/" +
			    		HmConst.SEND_MAIL_FOLDER_NAME +
			    		"/" +
			    		mailNo +
			    		"/" +
			    		HmConst.MAIL_HTML_IMG_FOLDER_NAME + 
			    		"/" +
			    		strs[strs.length-1];
				}
				**/
				
				hmDynamicResponse.outBinaryData( realPath );
			}
		} catch( Exception e ) {
			System.out.println( e );
		}
		
		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
		
		return null;
	}
}
