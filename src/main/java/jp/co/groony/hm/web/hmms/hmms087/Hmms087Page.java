package jp.co.groony.hm.web.hmms.hmms087;

import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.web.hmms.HmmsPage;

/**
 * メール購読解除 ページ スーパークラス
 *
 * @author m.sano
 *
 */
public abstract class Hmms087Page extends HmmsPage {

	/**
	 * 全パラメータをログ出力用にStringにする
	 *
	 * @return パラメータ文字列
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

	/**
	 * レスポンス出力完了通知
	 */
	protected void responseComplete() {
		// レスポンス出力が完了したことを通知する。
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
	}

	/**
	 * レスポンス結果出力
	 */
	protected void responseWrite( Object ret ) throws Exception {
		// 処理結果出力。
		PrintWriter printWriter = this.response.getWriter();
		printWriter.print( ret );
	}
}
