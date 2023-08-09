
package jp.co.groony.hm.web.hmms.hmms100;

import java.io.PrintWriter;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.web.hmms.HmmsPage;
import jp.co.groony.util.GrDate;

/**
 * HPBサーバーとPKS間の予約同期用APIとして使用します。
 *
 * @author Amit
 *
 */
public abstract class Hmms100Page extends HmmsPage {

	/**
	 * レスポンス結果出力
	 */
	protected void responseWrite(Object ret) throws Exception {
		// 処理結果出力。
		PrintWriter printWriter = this.response.getWriter();
		printWriter.print(ret);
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
	 * ログ出力エラー情報取得
	 * 
	 * @param e
	 * @return
	 */
	protected String getErrorInfo(Exception e, Integer companyCd, Integer officeCd, String termId) {

		String ret = "";
		ret += this.getErrorTermInfo(companyCd, officeCd, termId) + "\n";
		ret += this.getStackTrace(e);
		return ret;
	}

	/**
	 * ログ出力エラー情報取得
	 * 
	 * @param e
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param tableName
	 * @param syncKeyDate
	 * @param syncKeyDateEnd
	 * @return
	 */
	protected Object getErrorInfo(Exception e, Integer companyCd, Integer officeCd, String termId, String tableName,
			Timestamp syncKeyDate, Timestamp syncKeyDateEnd) {
		String ret = "";
		ret += this.getErrorTermInfo(companyCd, officeCd, termId) + "、" + "テーブル名：" + tableName + "、" + "同期日時（開始）："
				+ GrDate.timestampToStr(syncKeyDate, "yyyy/MM/dd HH:mm:ss") + "、" + "同期日時（終了）："
				+ GrDate.timestampToStr(syncKeyDateEnd, "yyyy/MM/dd HH:mm:ss") + "\n";
		ret += this.getStackTrace(e);
		return ret;
	}

	/**
	 * エラー発生端末情報取得
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @return
	 */
	protected String getErrorTermInfo(Integer companyCd, Integer officeCd, String termId) {

		String ret = "";
		ret += "会社コード：" + companyCd + "、" + "オフィスコード：" + officeCd + "、" + "端末番号：" + termId;
		return ret;
	}

	/**
	 * スタックトレース文字列取得
	 * 
	 * @param e
	 * @return
	 */
	private String getStackTrace(Exception e) {
		StackTraceElement[] list = e.getStackTrace();
		String ret = e.getClass() + ":" + e.getMessage() + "\n";
		for (StackTraceElement StackTraceElement : list) {
			ret += StackTraceElement.toString() + "\n";
		}
		return ret;
	}

	/**
	 * 全パラメータをログ出力用にStringにする
	 * 
	 * @return
	 */
	protected String getParameterLog() {

		String log = "request parameter\n";

		Map map = this.request.getParameterMap();
		Iterator iterator = map.keySet().iterator();
		while (iterator.hasNext()) {
			String name = (String) iterator.next();
			log += name + ":";
			String[] valArray = (String[]) map.get(name);
			for (String val : valArray) {
				log += val + ",";
			}
			log += "\n";
		}

		return log;
	}

	/**
	 * パラメータから得た値をnull判定してStringで返す
	 *
	 * @param keyword
	 * @return
	 */
	public String getParamString(String keyword) {
		String val = this.request.getParameter(keyword);
		if (val == null || val.isEmpty() || val.length() < 1) {
			return null;
		}
		return val;
	}
}
