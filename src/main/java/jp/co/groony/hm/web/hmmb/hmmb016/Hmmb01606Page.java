package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmDynamicResponse;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 動的レスポンス処理
 * @author ootsubo
 */
public class Hmmb01606Page extends Hmmb016Page {
	
	/**
	 * 出力元データのパス
	 */
	@SubapplicationScope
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
		
		
		try {
				
			String realPath = this.dataPath;
			
			this.dataPath = null;
			
			hmDynamicResponse.outBinaryData( realPath );
			
		} catch( Exception e ) {
			System.out.println( e );
		}
		
		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
		
		return null;
	}
}
