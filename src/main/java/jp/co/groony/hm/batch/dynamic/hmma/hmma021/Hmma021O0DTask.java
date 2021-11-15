package jp.co.groony.hm.batch.dynamic.hmma.hmma021;

import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.logic.SeikyuToukeiSummaryLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 請求統計集計タスク
 * @author y.matsuura
 *
 */
public class Hmma021O0DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma021O0DTask.class);

	/**
	 * 会社コード（パラメータ）
	 */
	private Integer pCompanyCd;

	/**
	 * オフィスコード（パラメータ）
	 */
	private Integer pOfficeCd;

	/**
	 * 営業日（パラメータ）
	 */
	private String pOpenDate;

	/**
	 * オフィスDAO
	 */
	private OfficeDao officeDao;

	/**
	 * 請求統計表集計 ロジック
	 */
	private SeikyuToukeiSummaryLogic seikyuToukeiSummaryLogic;

	/**
	 * キャンセル有無
	 */
	private boolean cancelFlg;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;


	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma021O0DTask(String name) {

		// スレッド名称を設定
		super(name);
	}



	/**
	 * タスクメイン処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTas請求統計集計タスクスクを開始します。---------------------------------------------");

		try {

			// タスク初期処理
			if( true == this.initProc() ) {
				if(8 == this.pOpenDate.length()) {
					this.seikyuToukeiSummaryLogic.insertSeikyuToukeiSummaryTask(this.pCompanyCd, this.pOfficeCd, this.pOpenDate, this.pOpenDate, HmConst.WEB_SYSTEM_USERID);
				}else if(6 == this.pOpenDate.length()){
					this.seikyuToukeiSummaryLogic.insertSeikyuToukeiMonthlySummaryTask(this.pCompanyCd, this.pOfficeCd, this.pOpenDate, this.pOpenDate, HmConst.WEB_SYSTEM_USERID);
				}

				//集計データを作成する
				List<Exception> exceptionList = this.seikyuToukeiSummaryLogic.create(this.pCompanyCd, this.pOfficeCd, this.pOpenDate, this.pOpenDate, HmConst.WEB_SYSTEM_USERID);
				//エラーログ
				for(Exception exception : exceptionList){
					this.exceptionPrint(exception);
					this.exceptionFlg = true;
				}
			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {

			this.exceptionPrint( e );
			clog.error("[executeTas請求統計集計タスクスク 予期しない例外発生 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
			this.exceptionFlg = true;

		} finally {

			if( this.exceptionFlg ) {
				clog.error("[executeTas請求統計集計タスクスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				clog.warn("[executeTas請求統計集計タスクスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTas請求統計集計タスクスクを終了します。（正常）-------------------------------------");
			}

		}

		return true;
	}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（のため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException{

		// タスクパラメータを設定
		this.pCompanyCd = this.getDtParamInteger(1);
		this.pOfficeCd = this.getDtParamInteger(2);
		this.pOpenDate = this.getDtParamString(3);

		//タスクパラメータチェック
		if(this.pCompanyCd == null || this.pOfficeCd == null || GrStr.isBlank(this.pOpenDate)){
			clog.error("[initPro請求統計集計タスクスク タスクパラメータ不正 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
			return false;
		}

		if(this.officeDao.selectByCompanyCdOfficeCd(this.pCompanyCd, this.pOfficeCd) == null){
			clog.error("[initPro請求統計集計タスクスク 店舗のデータが存在しない 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
			return false;
		}

		if(!GrDate.isParseDate(this.pOpenDate, "yyyyMMdd")){
			if(!GrDate.isParseDate(this.pOpenDate, "yyyyMM")){
				clog.error("[initPro請求統計集計タスクスク 営業日が日付型に変換できない 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
				return false;
			}
		}

		clog.info("[initPr請求統計集計タスククスク 初期処理完了 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);

		return true;
	}

	/**
	 * @return officeDao
	 */
	public OfficeDao getOfficeDao() {
		return officeDao;
	}

	/**
	 * @param officeDao セットする officeDao
	 */
	public void setOfficeDao(OfficeDao officeDao) {
		this.officeDao = officeDao;
	}

	/**
	 * @return salesDailySummaryLogic
	 */
	public SeikyuToukeiSummaryLogic getSeikyuToukeiSummaryLogic() {
		return seikyuToukeiSummaryLogic;
	}

	/**
	 * @param salesDailySummaryLogic セットする salesDailySummaryLogic
	 */
	public void setSeikyuToukeiSummaryLogic(SeikyuToukeiSummaryLogic seikyuToukeiSummaryLogic) {
		this.seikyuToukeiSummaryLogic = seikyuToukeiSummaryLogic;
	}

}
