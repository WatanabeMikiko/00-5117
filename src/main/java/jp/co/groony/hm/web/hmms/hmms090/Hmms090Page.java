/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.web.hmms.HmmsPage;




/**
 * レセコン連携 ページ スーパークラス
 * 
 * @author s.takahashi
 *
 */
public abstract class Hmms090Page extends HmmsPage{
	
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
	 * レセコン連携情報取得
	 * @param e
	 * @return
	 */
	protected String getRezeptLinkInfo(String retCd, String count, String paramCompanyCd, String paramOfficeCd, String openDate, String remoteAddr) {

		String ret = "";
		ret += "要求元IPアドレス：" + remoteAddr + "\n";
		ret += "レセコン連携 " + "会社コード：" + paramCompanyCd + "、" + "オフィスコード：" + paramOfficeCd + "、" + "営業日：" + openDate + "、" +  "リターンコード：" + (retCd != null ? retCd : "0") + "、" + "データ件数：" + count;

		return ret;
	}

	/**
	 * ログ出力エラー情報取得
	 * @param e
	 * @return
	 */
	protected String getErrorInfo(Exception e, Integer companyCd, Integer officeCd, String openDate, String remoteAddr) {
		
		String ret = "";
		ret += this.getRemoteInfo( companyCd, officeCd, openDate, remoteAddr ) + "\n";
		ret += this.getStackTrace( e );
		return ret;
	}

	/**
	 * 要求元情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param remoteAddr
	 * @return
	 */
	protected String getRemoteInfo( Integer companyCd, Integer officeCd, String openDate, String remoteAddr ) {

		String ret = "";
		ret += "会社コード：" + companyCd + "、" + "オフィスコード：" + officeCd + "、" + "営業日：" + openDate + "、" +  "要求元IPアドレス：" + remoteAddr;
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
