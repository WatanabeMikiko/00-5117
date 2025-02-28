package jp.co.groony.hm.web.hmms.hmms085;

import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmms.HmmsPage;

/**
 * LiveMembersアプリ用処理 ページ スーパークラス
 * @author shirokawa
 */
public abstract class Hmms085Page extends HmmsPage{

	/**
	 * リターンコード OK（マルチログインリリース後廃止予定）
	 */
	public static final String RETURN_CD_OK = "0";
	/**
	 * リターンコード NG（マルチログインリリース後廃止予定）
	 */
	public static final String RETURN_CD_NG = "1";

	/**
	 * リターンコード 正常
	 */
	public static final int RET_OK = 0;
	/**
	 * リターンコード インフォメーション1
	 */
	public static final int RET_INFO1 = 1;
	/**
	 * リターンコード インフォメーション2
	 */
	public static final int RET_INFO2 = 2;
	/**
	 * リターンコード インフォメーション3
	 */
	public static final int RET_INFO3 = 3;
	/**
	 * リターンコード インフォメーション4
	 */
	public static final int RET_INFO4 = 4;
	/**
	 * リターンコード ワーニング1
	 */
	public static final int RET_WARN1 = -1;
	/**
	 * リターンコード ワーニング2
	 */
	public static final int RET_WARN2 = -2;
	/**
	 * リターンコード エラー
	 */
	public static final int RET_ERR = -99;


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
	 * 全パラメータをログ出力用にStringにする
	 * @return
	 */
	@SuppressWarnings("rawtypes")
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
	 * LiveMembersアプリ マルチログイン
	 * @return
	 */
	public boolean isLmappMultiLogin() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_LMAPP_MULTI_LOGIN));
	}

	/**
	 * 利用不可Exception
	 * @author shirokawa
	 */
	protected class UnusableException extends Exception{
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 2077337289672994982L;
		/**
		 * コンストラクタ
		 * @param string
		 */
		public UnusableException(String string) {
			super(string);
		}
	}

	/**
	 * 認証失敗Exception
	 * @author shirokawa
	 */
	protected class AuthFailException extends Exception{
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 3515526360714835642L;
		/**
		 * コンストラクタ
		 * @param string
		 */
		public AuthFailException(String string) {
			super(string);
		}
	}

	/**
	 * 該当なしException
	 * @author shirokawa
	 */
	protected class NotExistException extends Exception{
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -155306293939900523L;
		/**
		 * コンストラクタ
		 * @param string
		 */
		public NotExistException(String string) {
			super(string);
		}
	}

	/**
	 * メールアドレス登録済みException
	 * @author shirokawa
	 */
	protected class MailRegisteredException extends Exception{
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -2658126263351824997L;
		/**
		 * コンストラクタ
		 * @param string
		 */
		public MailRegisteredException(String string) {
			super(string);
		}
	}

	/**
	 * オリーブスパカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeOlivespa(Integer companyCd) {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.CUSTOMIZE_OLIVESPA));
	}

	/**
	 * Hmma08552Log（LiveMembersオリーブスパ用現在予約可能）のログカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeHmma08552Log(Integer companyCd) {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.CUSTOMIZE_HMMS08552LOG));
	}

}
