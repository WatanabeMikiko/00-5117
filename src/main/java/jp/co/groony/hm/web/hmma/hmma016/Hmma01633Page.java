/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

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
public class Hmma01633Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public transient Hmma01633Logic hmma01633Logic;
	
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
				
				Integer mdNo = this.mailNo;
				
				Integer mailNoTemp = (Integer)this.session.getAttribute( MAIL_NO_SAVE_01600 );
				if( null != mailNoTemp ) {
					mdNo = mailNoTemp;
				}
				String[] strs = this.dataPath.split( "/" );
				try {
					mdNo = Integer.valueOf( strs[6] );
				} catch( Exception e ) {
					
				}
				
				String realPath = this.dataPath;
				if( 0 <= this.dataPath.indexOf( HmConst.RECV_MAIL_FOLDER_NAME ) ) {
					
					MailDataDto mdDto = 
						this.hmma01633Logic.getMailData( 
								this.hansokuUserDto.getCompanyCd(), mdNo, false );
					
					realPath = "";
					
					realPath =
						HmConst.COMPANY_FOLDER_NAME +
						"/" +
						mdDto.getCompanyCd() +
						"/" + 
						HmConst.MAIL_FOLDER_NAME +
						"/" +
						mdDto.getMpaNo() +
						"/" +
						mdDto.getMpfNo() +
			    		"/" +
			    		( mdDto.getStorageFolderName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() ) +
			    		"/" +
			    		mdDto.getMdNo() +
			    		"/" +
			    		HmConst.MAIL_HTML_IMG_FOLDER_NAME + 
			    		"/" +
			    		strs[strs.length-1];
					
				} else if( 0 <= this.dataPath.indexOf( HmConst.SEND_MAIL_FOLDER_NAME ) ) {
					
					MailDataDto mdDto = 
						this.hmma01633Logic.getMailData( 
								this.hansokuUserDto.getCompanyCd(), mdNo, true );
					
					realPath = "";
					
					realPath =
						HmConst.COMPANY_FOLDER_NAME +
						"/" +
						mdDto.getCompanyCd() +
						"/" + 
						HmConst.MAIL_FOLDER_NAME +
						"/" +
						mdDto.getMpaNo() +
						"/" +
						mdDto.getMpfNo() +
			    		"/" +
			    		( mdDto.getStorageFolderName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() ) +
			    		"/" +
			    		mdDto.getMdNo() +
			    		"/" +
			    		HmConst.MAIL_HTML_IMG_FOLDER_NAME + 
			    		"/" +
			    		strs[strs.length-1];
				}
				
				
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
