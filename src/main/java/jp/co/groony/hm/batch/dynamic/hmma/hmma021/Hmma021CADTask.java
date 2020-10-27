package jp.co.groony.hm.batch.dynamic.hmma.hmma021;

import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.logic.SalesDailySummaryLogic;
import jp.co.groony.hm.logic.SalesMonthlySummaryLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 売上集計(パーティショニング)タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author shirokawa
*/
public class Hmma021CADTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma021CADTask.class);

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
	 * 売上集計(パーティショニング)作成ロジック
	 */
	private SalesDailySummaryLogic salesDailySummaryLogic;

	/**
	 * 月別 売上集計(パーティショニング)作成ロジック
	 */
	private SalesMonthlySummaryLogic salesMonthlySummaryLogic;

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
	public Hmma021CADTask(String name) {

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

		clog.info("[executeTask]売上集計(パーティショニング)タスクを開始します。---------------------------------------------");

		try {

			// タスク初期処理
			if( true == this.initProc() ) {

				//未処理データ分の集計データを作成する
				List<Exception> exceptionList = this.salesDailySummaryLogic.create(this.pCompanyCd, this.pOfficeCd, this.pOpenDate, this.pOpenDate, HmConst.BATCH_SYSTEM_USERID);

				//エラーログ
				for(Exception exception : exceptionList){
					this.exceptionPrint(exception);
					this.exceptionFlg = true;
				}

				if(isCustomizeExpand(this.pCompanyCd)){
					//未処理データ分の月別集計データを作成する
					List<Exception> exceptionMonthList = this.salesMonthlySummaryLogic.create(this.pCompanyCd, this.pOfficeCd, this.pOpenDate, this.pOpenDate, HmConst.BATCH_SYSTEM_USERID);

					//エラーログ
					for(Exception exception : exceptionMonthList){
						this.exceptionPrint(exception);
						this.exceptionFlg = true;
					}
				}

			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {

			this.exceptionPrint( e );
			clog.error("[executeTask]売上集計(パーティショニング)タスク 予期しない例外発生 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
			this.exceptionFlg = true;

		} finally {

			if( this.exceptionFlg ) {
				clog.error("[executeTask]売上集計(パーティショニング)タスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				clog.warn("[executeTask]売上集計(パーティショニング)タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]売上集計(パーティショニング)タスクを終了します。（正常）-------------------------------------");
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
			clog.error("[initProc]売上集計(パーティショニング)タスク タスクパラメータ不正 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
			return false;
		}

		if(this.officeDao.selectByCompanyCdOfficeCd(this.pCompanyCd, this.pOfficeCd) == null){
			clog.error("[initProc]売上集計(パーティショニング)タスク 店舗のデータが存在しない 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
			return false;
		}

		if(!GrDate.isParseDate(this.pOpenDate, "yyyyMMdd")){
			if(!GrDate.isParseDate(this.pOpenDate, "yyyyMM")){
				clog.error("[initProc]売上集計(パーティショニング)タスク 営業日が日付型に変換できない 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);
				return false;
			}
		}

		clog.info("[initProc]売上集計(パーティショニング)タスク 初期処理完了 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 営業日:" + this.pOpenDate);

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
	public SalesDailySummaryLogic getSalesDailySummaryLogic() {
		return salesDailySummaryLogic;
	}

	/**
	 * @param salesDailySummaryLogic セットする salesDailySummaryLogic
	 */
	public void setSalesDailySummaryLogic(SalesDailySummaryLogic salesDailySummaryLogic) {
		this.salesDailySummaryLogic = salesDailySummaryLogic;
	}

	/**
	 * @return salesMonthlySummaryLogic
	 */
	public SalesMonthlySummaryLogic getSalesMonthlySummaryLogic() {
		return salesMonthlySummaryLogic;
	}

	/**
	 * @param salesMonthlySummaryLogic セットする salesMonthlySummaryLogic
	 */
	public void setSalesMonthlySummaryLogic(SalesMonthlySummaryLogic salesMonthlySummaryLogic) {
		this.salesMonthlySummaryLogic = salesMonthlySummaryLogic;
	}

}