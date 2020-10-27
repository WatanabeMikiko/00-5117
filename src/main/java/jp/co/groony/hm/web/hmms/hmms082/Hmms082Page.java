package jp.co.groony.hm.web.hmms.hmms082;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.hm.web.hmms.HmmsPage;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;




/**
 * 電子カルテ ページ スーパークラス
 * @author shirokawa
 */
public abstract class Hmms082Page extends HmmsPage{
	
	/**
	 * レスポンス結果出力
	 */
	protected void responseWrite( Object ret ) throws Exception {
		// 処理結果出力。
		PrintWriter printWriter = this.response.getWriter();
		printWriter.print( ret );
	}
	
	/**
	 * レスポンス出力完了通知
	 */
	protected void responseComplete() {
		// レスポンス出力が完了したことを通知する。
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
	}
	/**
	 * レスポンス ファイル出力
	 * @throws IOException
	 */
	protected void responseFile(String path) throws IOException{

		if(!GrStr.isBlank(path) && GrFile.isExistFile(path)){
			HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
			hmDynamicResponse.setHmProp(this.hmProp);
			hmDynamicResponse.setRequest(this.request);
			hmDynamicResponse.setResponse(this.response);
			hmDynamicResponse.outBinaryData( path );
		}else{
			this.response.sendError(HttpServletResponse.SC_NOT_FOUND);
			this.responseComplete();
		}

	}
	
	/**
	 * ログ出力エラー情報取得
	 * @param e
	 * @return
	 */
	protected String getErrorInfo(Exception e, Integer companyCd, Integer officeCd, String termId) {
		
		String ret = "";
		ret += this.getErrorTermInfo( companyCd, officeCd, termId ) + "\n";
		ret += this.getStackTrace( e );
		return ret;
	}
	
	/**
	 * エラー発生端末情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @return
	 */
	protected String getErrorTermInfo( Integer companyCd, Integer officeCd, String termId ) {
		
		String ret = "";
		ret += "会社コード：" + companyCd + "、" + "オフィスコード：" + officeCd + "、" + "端末番号：" + termId;
		return ret;
	}

	/**
	 * スタックトレース文字列取得
	 * @param e
	 * @return
	 */
	private String getStackTrace(Exception e) {
		StackTraceElement[] list = e.getStackTrace();
		String ret = e.getClass() + ":" + e.getMessage() + "\n";
		for( StackTraceElement StackTraceElement : list ) {
			ret += StackTraceElement.toString() + "\n";
		}
		return ret;
	}
	
	/**
	 * 全パラメータをログ出力用にStringにする
	 * @return
	 */
	protected String getParameterLog(){
		
		String log = "request parameter\n";
		
		Map map = this.request.getParameterMap();
		Iterator iterator = map.keySet().iterator();
		while(iterator.hasNext()){
			String name = (String)iterator.next();
			log += name + ":";
			String[] valArray = (String[])map.get(name);
			for(String val : valArray){
				log += val + ",";
			}
			log += "\n";
		}
		
		return log;
	}
}
