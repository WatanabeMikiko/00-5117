package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.SalesDailySummaryLogic;
import jp.co.groony.hm.logic.SalesMonthlySummaryLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

/**
 * 売上集計バッチ
 * @author shirokawa
 */
public abstract class Hmma02102STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02102STask.class);

    /**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 売上集計(パーティショニング)作成ロジック
	 */
	public SalesDailySummaryLogic salesDailySummaryLogic;

	/**
	 * 月別 売上集計(パーティショニング)作成ロジック
	 */
	public SalesMonthlySummaryLogic salesMonthlySummaryLogic;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * 対象日
	 */
	private String todayStr;

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■売上集計バッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "sales.summary.wbootfile.path" );

   		// 売上集計バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "売上集計バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■売上集計バッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		//初期化
		boolean exceptionFlg = false;

		try {

    		//今日
    		this.todayStr = GrDate.getSysDateTimeStr("yyyyMMdd");

			//売上集計(パーティショニング)作成
			this.createSalesDailySummary();

		} catch (Exception e) {
			clog.error("[executeTask]予期しない例外発生");
			this.exceptionPrint(e);
			exceptionFlg = true;
		} finally {

			if( exceptionFlg ) {
				clog.error("[executeTask]売上集計バッチを終了します。(予期しない例外)");
			} else {
				clog.info("[executeTask]売上集計バッチを終了します。(停止指示により正常終了)");
			}

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * 売上集計作成
	 */
	public void createSalesDailySummary() throws Exception {

		clog.info("■■■■■売上集計作成START■■■■■");

		//全店舗取得
		List<OfficeDto> officeList = this.officeDao.selectAll();

		//会社ごとエクスパンド判断
		Map<Integer, Boolean> isExpandMap = new HashMap<Integer, Boolean>();


		//全店舗分今日の未処理データを作成する
		for(OfficeDto office : officeList){

			int cnt = this.salesDailySummaryLogic.insertSalesDailySummaryTask(office.getCompanyCd(), office.getOfficeCd(), this.todayStr, this.todayStr, HmConst.BATCH_SYSTEM_USERID);
			clog.debug("売上集計" +
					"会社:" + Integer.valueOf(office.getCompanyCd()).toString() + " " +
					"店舗:" + Integer.valueOf(office.getOfficeCd()).toString() + " " +
					"インサート:" + Integer.valueOf(cnt).toString() + "件");

			if (isExpandMap.get(office.getCompanyCd()) == null) {

				String hmmaCustomizeExpand = this.hmCommonLogic.getStrParam(office.getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_EXPAND);
				if (hmmaCustomizeExpand != null && HmConst.PARAM_ON.equals(hmmaCustomizeExpand)) {
					isExpandMap.put(office.getCompanyCd(), true);
				} else {
					isExpandMap.put(office.getCompanyCd(), false);
				}
			}

			//エクスパンドのみ実行
			if(isExpandMap.get(office.getCompanyCd())){

				int cnt2 = this.salesMonthlySummaryLogic.insertSalesMonthlySummaryTask(office.getCompanyCd(), office.getOfficeCd(), this.todayStr, this.todayStr, HmConst.BATCH_SYSTEM_USERID);
				clog.debug("売上集計" +
						"会社:" + Integer.valueOf(office.getCompanyCd()).toString() + " " +
						"店舗:" + Integer.valueOf(office.getOfficeCd()).toString() + " " +
						"インサート:" + Integer.valueOf(cnt2).toString() + "件");
			}
		}
		isExpandMap.clear();
		isExpandMap = null;

		//最大処理件数
		Integer limit = null;
		try {
			limit = hmCommonLogic.getIntegerParam(null, null, HmConst.HMMA02102STASK_LMIT);
		} catch (Exception e) {
			//Exceptionは回避する
		}
		//最大処理件数が取得できない場合
		if (limit == null) limit = 200;

		//未処理データ分の集計データを作成する（会社指定無し、店舗指定無し、期間指定無し →環境全ての未処理データ分作成する）
		List<Exception> exceptionList = this.salesDailySummaryLogic.create(null, null, null, null, HmConst.BATCH_SYSTEM_USERID, limit);

		//未処理データ分の月別 集計データを作成する（会社指定無し、店舗指定無し、期間指定無し →環境全ての未処理データ分作成する）
		//この処理はエクスパンドのみ実行される（テーブル[sales_monthly_summary_task]はエクスパンド帳票と、Hmma02102STaskでエクスパンドの売上のみ対象で登録される）
		exceptionList = this.salesMonthlySummaryLogic.create(null, null, null, null, HmConst.BATCH_SYSTEM_USERID, limit);

		//エラーログ
		for(Exception exception : exceptionList){
			this.exceptionPrint(exception);
		}

		clog.info("■■■■■売上集計作成END■■■■■");
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
					elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}
}
