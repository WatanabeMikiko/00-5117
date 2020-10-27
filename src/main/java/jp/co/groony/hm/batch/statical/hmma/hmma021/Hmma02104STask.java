package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma02104.Hmma021J0Logic;
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma02104.TenpoSummaryDto;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 店舗売上来店総括表をcsv出力
 *
 * @author ikemoto
 */
public abstract class Hmma02104STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02104STask.class);

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ロジック
	 */
	public Hmma021J0Logic hmma021J0Logic;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■店舗売上来店総括表CSVバッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = "/var/www/default/hm-batch/hm-hmtl/stask/Hmma02104STaskWBoot.ctl";

   		// 店舗売上来店総括表CSVバッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "店舗売上来店総括表CSVバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■店舗売上来店総括表CSVバッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			clog.info("■■■■■店舗売上来店総括表をcsv出力 START■■■■■");

			//バッチの実行時刻は早朝。前日分の売上に対して処理を実行する
			Timestamp yesterday = GrDate.addDate(GrDate.getSysTimestamp(), -1);
    		Integer year = new Integer(GrDate.timestampToStr(yesterday, "yyyy"));
    		Integer month = new Integer(GrDate.timestampToStr(yesterday, "MM"));

			List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd("Hmma02104STask");
			if (cParamMastDtoList != null) {
				for (CParamMastDto cParamMastDto : cParamMastDtoList) {
					if (!GrStr.isBlank(cParamMastDto.getParamValue())) {

						//当月分
						List<TenpoGroupDto> tenpoGroupDtoList = this.tenpoGroupDao.selectExceptSingle(cParamMastDto.getCompanyCd());
						for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

    						clog.info("■■■■■店舗売上来店総括表をcsv出力 " + year + "/" + month + " 会社コード：" + cParamMastDto.getCompanyCd() + " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo() + " ■■■■■");

                    		List<TenpoSummaryDto> tsItem = this.hmma021J0Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), year, month);

                    		String tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma02104STask" + File.separator + tenpoGroupDto.getTenpoGroupNo();
                    		this.exportTenpoSuikeiCSV(tmpFolder,tsItem, year, month);
						}

                		//過去帳票
                		CParamMastDto pastDateDto = cParamMastDao.selectById(cParamMastDto.getCompanyCd(), "Hmma02104STask_past");
                		if (pastDateDto != null && !GrStr.isBlank(pastDateDto.getParamValue())) {
                			try {

                				Integer pastYear = null;
                				Integer pastMonth = null;
                				String[] dateAry = pastDateDto.getParamValue().split("-");

                				//YYYYMMのみ指定
                				if (dateAry.length == 1) {

                    				pastYear = new Integer(dateAry[0].substring(0, 4));
                    				pastMonth = new Integer(dateAry[0].substring(4, 6));

                    				for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

                    					clog.info("■■■■■店舗売上来店総括表をcsv出力 " + pastYear + "/" + pastMonth+ " 会社コード：" + cParamMastDto.getCompanyCd() + " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo() + " ■■■■■");

                        				List<TenpoSummaryDto> tsPastItem = this.hmma021J0Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), pastYear, pastMonth);

                        				String tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma02104STask" + File.separator + tenpoGroupDto.getTenpoGroupNo();
                        				this.exportTenpoSuikeiCSV(tmpFolder,tsPastItem, pastYear, pastMonth);
                    				}

                    			//YYYYMM-YYYYMMの指定
                				} else if (dateAry.length == 2) {

                					String currentMonth = "";
                					Timestamp currentTimestamp = GrDate.strToTimestamp(dateAry[0] + "01", "yyyyMMdd");
                					do {

                						currentMonth = GrDate.timestampToStr(currentTimestamp, "yyyyMM");

                        				pastYear = new Integer(currentMonth.substring(0, 4));
                        				pastMonth = new Integer(currentMonth.substring(4, 6));


                        				for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

                        					clog.info("■■■■■店舗売上来店総括表をcsv出力 " + pastYear + "/" + pastMonth+ " 会社コード：" + cParamMastDto.getCompanyCd() + " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo() + " ■■■■■");

                            				List<TenpoSummaryDto> tsPastItem = this.hmma021J0Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), pastYear, pastMonth);

                            				String tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma02104STask" + File.separator + tenpoGroupDto.getTenpoGroupNo();
                            				this.exportTenpoSuikeiCSV(tmpFolder,tsPastItem, pastYear, pastMonth);
                        				}

                						currentTimestamp = GrDate.addMonthTs(currentTimestamp, 1);

                					}while (!dateAry[1].equals(currentMonth));

                				}

                			} catch (Exception e) {
                				this.exceptionPrint(e);
                			}
                		}

					}
				}
			}

    		clog.info("■■■■■店舗売上来店総括表をcsv出力 END■■■■■");


		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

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
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":"
					+ elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}

	/**
	 * CSVエクスポート
	 * @author m.nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected String exportTenpoSuikeiCSV(String tmpFolder, List<TenpoSummaryDto> tsItem, Integer year, Integer month) throws IOException {

		if (tsItem == null || tsItem.size() <= 0) {
			return null;
		}

		try{
			Thread.sleep(300);
        }catch(InterruptedException e){}

		return this.createExportFile(tmpFolder, tsItem, year, month);

	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @throws IOException
	 */
	private String createExportFile(String tmpFolder,  List<TenpoSummaryDto> tsItem, Integer year, Integer month) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + "expdata_" + String.format("%1$04d", year) + String.format("%1$02d", month) + ".csv";
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計開始日");
		//ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		String startDate = year+ "/" + month + "/01";
		ttmpLine.add(startDate);

		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		//ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		//ttmpLine.add(GrDate.dateToStr(this.todayDate, "yyyy/MM/dd"));
		ttmpLine.add(this.getYesterdayStr());

		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TENPO_GROUP_NAME);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_ROW_TITLE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SALES_TARGET);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_PROMPT_SALES_REPORT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SALES_TARGET_DIFF);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TARGET_GROWTH_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_EXPECTED_LANDING);

		//ttmpLine.add(HmConst.CSV_CELL_TITLE_WORK_TIME);
		//ttmpLine.add(HmConst.CSV_CELL_TITLE_MAN_TIME);
		//窓口金額
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SALES_PROCEEDS_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SALES_PROCEEDS);
		//来院
		ttmpLine.add(HmConst.CSV_CELL_TITLE_VISITORS_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_VISITORS_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_VISITORS_COUNT);
		//新患
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SHINKAN_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SHINKAN_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SHINKAN_COUNT);
		//再診
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SAISHIN_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SAISHIN_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SAISHIN_COUNT);
		//再来
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SAIRAI_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SAIRAI_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SAIRAI_COUNT);
		//鍼灸保険
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SHINKYU_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SHINKYU_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SHINKYU_COUNT);

		ttmpLine.add(HmConst.CSV_CELL_TITLE_FIRST_RECURRING_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SECOND_RECURRING_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_FIFTH_RECURRING_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_FREE_PASS_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_VISIT_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TRAFFIC_PATIENT_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT);


		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		for(TenpoSummaryDto ts : tsItem) {
			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			List<String> tmpLine = new ArrayList<String>();	//1行

			tmpLine.add(String.valueOf(ts.getThTenpoGroupName() == null?"":ts.getThTenpoGroupName()));										// 院名
			tmpLine.add("今月");															// 比較月
			tmpLine.add(String.valueOf(ts.getThisMonth_SalesTarget() == null?"":ts.getThisMonth_SalesTarget()));							// 売上目標
			tmpLine.add(String.valueOf(ts.getThisMonth_PromptSalesReport() == null?"":ts.getThisMonth_PromptSalesReport()));				// 売上速報
			tmpLine.add(String.valueOf(ts.getThisMonth_SalesTargetDiff() == null?"":ts.getThisMonth_SalesTargetDiff()));					// 目標差異
			tmpLine.add(String.valueOf(ts.getThisMonth_TargetGrowthRate() == null?"":ts.getThisMonth_TargetGrowthRate()));					// 目標達成率
			tmpLine.add(String.valueOf(ts.getThisMonth_ExpectedLanding() == null?"":ts.getThisMonth_ExpectedLanding()));					// 月末着地予測

			//tmpLine.add("");																// 総労働時間
			//tmpLine.add("");																// 人時

			tmpLine.add(String.valueOf(ts.getThisMonth_SalesProceedsToday() == null?"":ts.getThisMonth_SalesProceedsToday()));				// 当日窓口金額
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeSalesProceeds() == null?"":ts.getThisMonth_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageSalesProceeds() == null?"":ts.getThisMonth_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine.add(String.valueOf(ts.getThisMonth_VisitorsCountToday() == null?"":ts.getThisMonth_VisitorsCountToday()));				// 当日総来院数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeVisitorsCount() == null?"":ts.getThisMonth_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageVisitorsCount() == null?"":ts.getThisMonth_AverageVisitorsCount()));			// 総来院数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_ShinkanCountToday() == null?"":ts.getThisMonth_ShinkanCountToday()));				// 当日新患数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeShinkanCount() == null?"":ts.getThisMonth_CumulativeShinkanCount()));		// 累計新患数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageShinkanCount() == null?"":ts.getThisMonth_AverageShinkanCount()));			// 新患数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_SaishinCountToday() == null?"":ts.getThisMonth_SaishinCountToday()));				// 当日再診数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeSaishinCount() == null?"":ts.getThisMonth_CumulativeSaishinCount()));		// 累計再診数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageSaishinCount() == null?"":ts.getThisMonth_AverageSaishinCount()));			// 再診数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_SairaiCountToday() == null?"":ts.getThisMonth_SairaiCountToday()));					// 当日再来数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeSairaiCount() == null?"":ts.getThisMonth_CumulativeSairaiCount()));		// 累計再来数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageSairaiCount() == null?"":ts.getThisMonth_AverageSairaiCount()));				// 再来数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_ShinkyuCountToday() == null?"":ts.getThisMonth_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeShinkyuCount() == null?"":ts.getThisMonth_CumulativeShinkyuCount()));		// 累計鍼灸保険数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageShinkyuCount() == null?"":ts.getThisMonth_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine.add(String.valueOf(ts.getThisMonth_FirstRecurringRate() == null?"":ts.getThisMonth_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine.add(String.valueOf(ts.getThisMonth_SecondRecurringRate() == null?"":ts.getThisMonth_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine.add(String.valueOf(ts.getThisMonth_FifthRecurringRate() == null?"":ts.getThisMonth_FifthRecurringRate()));				// 新患５回目戻り率
			tmpLine.add(String.valueOf(ts.getThisMonth_FreePassCount() == null?"":ts.getThisMonth_FreePassCount()));						// フリーパス購入本数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageVisitCount() == null?"":ts.getThisMonth_AverageVisitCount()));				// 月中来院数
			tmpLine.add(String.valueOf(ts.getThisMonth_TrafficPatientCount() == null?"":ts.getThisMonth_TrafficPatientCount()));			// 交通事故患者様数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageTrafficPatientVisitCount() == null?"":ts.getThisMonth_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			//当日総来院数、累計総来院数、総来院数平均の選択店舗平均
			if (ts.isTotalLineFlg()) {

    			tmpLine.clear();
    			tmpLine.add("");										// 院名
    			tmpLine.add("");															// 比較月
    			tmpLine.add("");							// 売上目標
    			tmpLine.add("");				// 売上速報
    			tmpLine.add("");					// 目標差異
    			tmpLine.add("");					// 目標達成率
				tmpLine.add("");					// 月末着地予測

    			//tmpLine.add("");																// 総労働時間
    			//tmpLine.add("");																// 人時

    			tmpLine.add("");				// 当日窓口金額
    			tmpLine.add("");	// 累計窓口金額
    			tmpLine.add("");			// 窓口金額平均
    			tmpLine.add(String.valueOf(ts.getThisMonth_VisitorsCountTodayOfficeAvg() == null?"":"平均 " + ts.getThisMonth_VisitorsCountTodayOfficeAvg() + "人"));				// 当日総来院数
    			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeVisitorsCountOfficeAvg() == null?"":"平均 " + ts.getThisMonth_CumulativeVisitorsCountOfficeAvg() + "人"));	// 累計総来院数
    			tmpLine.add(String.valueOf(ts.getThisMonth_AverageVisitorsCountOfficeAvg() == null?"":"平均 " + ts.getThisMonth_AverageVisitorsCountOfficeAvg() + "人"));			// 総来院数平均
    			tmpLine.add("");				// 当日新患数
    			tmpLine.add("");		// 累計新患数
    			tmpLine.add("");			// 新患数平均
    			tmpLine.add("");				// 当日再診数
    			tmpLine.add("");		// 累計再診数
    			tmpLine.add("");			// 再診数平均
    			tmpLine.add("");					// 当日再来数
    			tmpLine.add("");		// 累計再来数
    			tmpLine.add("");				// 再来数平均
    			tmpLine.add("");				// 当日鍼灸保険数
    			tmpLine.add("");		// 累計鍼灸保険数
    			tmpLine.add("");			// 鍼灸保険数平均

    			tmpLine.add("");				// お試し新患戻り率
    			tmpLine.add("");			// 新患２回目戻り率
    			tmpLine.add("");				// 新患５回目戻り率
    			tmpLine.add("");						// フリーパス購入本数
    			tmpLine.add("");				// 月中来院数
    			tmpLine.add("");			// 交通事故患者様数
    			tmpLine.add("");	// 交通事故月中来院数

    			// CSV出力
    			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
			}

			tmpLine.clear();
			tmpLine.add("");										// 院名
			tmpLine.add("前日時点");															// 比較月
			tmpLine.add(String.valueOf(ts.getCurrent_SalesTarget() == null?"":ts.getCurrent_SalesTarget()));							// 売上目標
			tmpLine.add(String.valueOf(ts.getThisMonth_PromptSalesReport() == null?"":ts.getThisMonth_PromptSalesReport()));				// 売上速報
			tmpLine.add(String.valueOf(ts.getCurrent_SalesTargetDiff() == null?"":ts.getCurrent_SalesTargetDiff()));					// 目標差異
			tmpLine.add(String.valueOf(ts.getCurrent_TargetGrowthRate() == null?"":ts.getCurrent_TargetGrowthRate()));					// 目標達成率
			tmpLine.add("");					// 月末着地予測

			//tmpLine.add("");																// 総労働時間
			//tmpLine.add("");																// 人時

			tmpLine.add("");				// 当日窓口金額
			tmpLine.add("");	// 累計窓口金額
			tmpLine.add("");			// 窓口金額平均
			tmpLine.add("");				// 当日総来院数
			tmpLine.add("");	// 累計総来院数
			tmpLine.add("");			// 総来院数平均
			tmpLine.add("");				// 当日新患数
			tmpLine.add("");		// 累計新患数
			tmpLine.add("");			// 新患数平均
			tmpLine.add("");				// 当日再診数
			tmpLine.add("");		// 累計再診数
			tmpLine.add("");			// 再診数平均
			tmpLine.add("");					// 当日再来数
			tmpLine.add("");		// 累計再来数
			tmpLine.add("");				// 再来数平均
			tmpLine.add("");				// 当日鍼灸保険数
			tmpLine.add("");		// 累計鍼灸保険数
			tmpLine.add("");			// 鍼灸保険数平均

			tmpLine.add("");				// お試し新患戻り率
			tmpLine.add("");			// 新患２回目戻り率
			tmpLine.add("");				// 新患５回目戻り率
			tmpLine.add("");						// フリーパス購入本数
			tmpLine.add("");				// 月中来院数
			tmpLine.add("");			// 交通事故患者様数
			tmpLine.add("");	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			// 2行目
			List<String> tmpLine2 = new ArrayList<String>();

			tmpLine2.add("");																// 院名
			tmpLine2.add("先々週（月～日曜日）");											// 比較月
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SalesTarget() == null?"":ts.getBeforeLastWeek_SalesTarget()));							// 売上目標
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_PromptSalesReport() == null?"":ts.getBeforeLastWeek_PromptSalesReport()));				// 売上速報
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SalesTargetDiff() == null?"":ts.getBeforeLastWeek_SalesTargetDiff()));					// 目標差異
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_TargetGrowthRate() == null?"":ts.getBeforeLastWeek_TargetGrowthRate()));				// 目標達成率
			tmpLine2.add("");					// 月末着地予測

			//tmpLine2.add("");																// 総労働時間
			//tmpLine2.add("");																// 人時

			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SalesProceedsToday() == null?"":ts.getBeforeLastWeek_SalesProceedsToday()));			// 当日窓口金額
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeSalesProceeds() == null?"":ts.getBeforeLastWeek_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageSalesProceeds() == null?"":ts.getBeforeLastWeek_AverageSalesProceeds()));		// 窓口金額平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_VisitorsCountToday() == null?"":ts.getBeforeLastWeek_VisitorsCountToday()));			// 当日総来院数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeVisitorsCount() == null?"":ts.getBeforeLastWeek_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageVisitorsCount() == null?"":ts.getBeforeLastWeek_AverageVisitorsCount()));		// 総来院数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_ShinkanCountToday() == null?"":ts.getBeforeLastWeek_ShinkanCountToday()));				// 当日新患数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeShinkanCount() == null?"":ts.getBeforeLastWeek_CumulativeShinkanCount()));	// 累計新患数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageShinkanCount() == null?"":ts.getBeforeLastWeek_AverageShinkanCount()));			// 新患数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SaishinCountToday() == null?"":ts.getBeforeLastWeek_SaishinCountToday()));				// 当日再診数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeSaishinCount() == null?"":ts.getBeforeLastWeek_CumulativeSaishinCount()));	// 累計再診数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageSaishinCount() == null?"":ts.getBeforeLastWeek_AverageSaishinCount()));			// 再診数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SairaiCountToday() == null?"":ts.getBeforeLastWeek_SairaiCountToday()));				// 当日再来数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeSairaiCount() == null?"":ts.getBeforeLastWeek_CumulativeSairaiCount()));		// 累計再来数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageSairaiCount() == null?"":ts.getBeforeLastWeek_AverageSairaiCount()));			// 再来数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_ShinkyuCountToday() == null?"":ts.getBeforeLastWeek_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeShinkyuCount() == null?"":ts.getBeforeLastWeek_CumulativeShinkyuCount()));	// 累計鍼灸保険数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageShinkyuCount() == null?"":ts.getBeforeLastWeek_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_FirstRecurringRate() == null?"":ts.getBeforeLastWeek_FirstRecurringRate()));			// お試し新患戻り率
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SecondRecurringRate() == null?"":ts.getBeforeLastWeek_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_FifthRecurringRate() == null?"":ts.getBeforeLastWeek_FifthRecurringRate()));			// 新患５回目戻り率
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_FreePassCount() == null?"":ts.getBeforeLastWeek_FreePassCount()));						// フリーパス購入本数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageVisitCount() == null?"":ts.getBeforeLastWeek_AverageVisitCount()));				// 月中来院数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_TrafficPatientCount() == null?"":ts.getBeforeLastWeek_TrafficPatientCount()));			// 交通事故患者様数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageTrafficPatientVisitCount() == null?"":ts.getBeforeLastWeek_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine2.toArray( new String[0] ) );


			// 3行目
			List<String> tmpLine3 = new ArrayList<String>();

			tmpLine3.add("");																// 院名
			tmpLine3.add("先週（月～日曜日）");												// 比較月
			tmpLine3.add(String.valueOf(ts.getLastWeek_SalesTarget() == null?"":ts.getLastWeek_SalesTarget()));							// 売上目標
			tmpLine3.add(String.valueOf(ts.getLastWeek_PromptSalesReport() == null?"":ts.getLastWeek_PromptSalesReport()));				// 売上速報
			tmpLine3.add(String.valueOf(ts.getLastWeek_SalesTargetDiff() == null?"":ts.getLastWeek_SalesTargetDiff()));					// 目標差異
			tmpLine3.add(String.valueOf(ts.getLastWeek_TargetGrowthRate() == null?"":ts.getLastWeek_TargetGrowthRate()));				// 目標達成率
			tmpLine3.add("");					// 月末着地予測

			//tmpLine3.add("");																// 総労働時間
			//tmpLine3.add("");																// 人時

			tmpLine3.add(String.valueOf(ts.getLastWeek_SalesProceedsToday() == null?"":ts.getLastWeek_SalesProceedsToday()));			// 当日窓口金額
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeSalesProceeds() == null?"":ts.getLastWeek_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageSalesProceeds() == null?"":ts.getLastWeek_AverageSalesProceeds()));		// 窓口金額平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_VisitorsCountToday() == null?"":ts.getLastWeek_VisitorsCountToday()));			// 当日総来院数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeVisitorsCount() == null?"":ts.getLastWeek_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageVisitorsCount() == null?"":ts.getLastWeek_AverageVisitorsCount()));		// 総来院数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_ShinkanCountToday() == null?"":ts.getLastWeek_ShinkanCountToday()));				// 当日新患数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeShinkanCount() == null?"":ts.getLastWeek_CumulativeShinkanCount()));	// 累計新患数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageShinkanCount() == null?"":ts.getLastWeek_AverageShinkanCount()));			// 新患数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_SaishinCountToday() == null?"":ts.getLastWeek_SaishinCountToday()));				// 当日再診数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeSaishinCount() == null?"":ts.getLastWeek_CumulativeSaishinCount()));	// 累計再診数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageSaishinCount() == null?"":ts.getLastWeek_AverageSaishinCount()));			// 再診数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_SairaiCountToday() == null?"":ts.getLastWeek_SairaiCountToday()));				// 当日再来数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeSairaiCount() == null?"":ts.getLastWeek_CumulativeSairaiCount()));		// 累計再来数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageSairaiCount() == null?"":ts.getLastWeek_AverageSairaiCount()));			// 再来数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_ShinkyuCountToday() == null?"":ts.getLastWeek_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeShinkyuCount() == null?"":ts.getLastWeek_CumulativeShinkyuCount()));	// 累計鍼灸保険数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageShinkyuCount() == null?"":ts.getLastWeek_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine3.add(String.valueOf(ts.getLastWeek_FirstRecurringRate() == null?"":ts.getLastWeek_FirstRecurringRate()));			// お試し新患戻り率
			tmpLine3.add(String.valueOf(ts.getLastWeek_SecondRecurringRate() == null?"":ts.getLastWeek_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine3.add(String.valueOf(ts.getLastWeek_FifthRecurringRate() == null?"":ts.getLastWeek_FifthRecurringRate()));			// 新患５回目戻り率
			tmpLine3.add(String.valueOf(ts.getLastWeek_FreePassCount() == null?"":ts.getLastWeek_FreePassCount()));						// フリーパス購入本数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageVisitCount() == null?"":ts.getLastWeek_AverageVisitCount()));				// 月中来院数
			tmpLine3.add(String.valueOf(ts.getLastWeek_TrafficPatientCount() == null?"":ts.getLastWeek_TrafficPatientCount()));			// 交通事故患者様数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageTrafficPatientVisitCount() == null?"":ts.getLastWeek_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine3.toArray( new String[0] ) );


			// 4行目
			List<String> tmpLine4 = new ArrayList<String>();

			tmpLine4.add("");																// 院名
			tmpLine4.add("前月");															// 比較月
			tmpLine4.add(String.valueOf(ts.getLastMonth_SalesTarget() == null?"":ts.getLastMonth_SalesTarget()));							// 売上目標
			tmpLine4.add(String.valueOf(ts.getLastMonth_PromptSalesReport() == null?"":ts.getLastMonth_PromptSalesReport()));				// 売上速報
			tmpLine4.add(String.valueOf(ts.getLastMonth_SalesTargetDiff() == null?"":ts.getLastMonth_SalesTargetDiff()));					// 目標差異
			tmpLine4.add(String.valueOf(ts.getLastMonth_TargetGrowthRate() == null?"":ts.getLastMonth_TargetGrowthRate()));					// 目標達成率
			tmpLine4.add("");					// 月末着地予測

			//tmpLine4.add("");																// 総労働時間
			//tmpLine4.add("");																// 人時

			tmpLine4.add(String.valueOf(ts.getLastMonth_SalesProceedsToday() == null?"":ts.getLastMonth_SalesProceedsToday()));				// 当日窓口金額
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeSalesProceeds() == null?"":ts.getLastMonth_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageSalesProceeds() == null?"":ts.getLastMonth_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_VisitorsCountToday() == null?"":ts.getLastMonth_VisitorsCountToday()));				// 当日総来院数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeVisitorsCount() == null?"":ts.getLastMonth_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageVisitorsCount() == null?"":ts.getLastMonth_AverageVisitorsCount()));			// 総来院数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_ShinkanCountToday() == null?"":ts.getLastMonth_ShinkanCountToday()));				// 当日新患数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeShinkanCount() == null?"":ts.getLastMonth_CumulativeShinkanCount()));		// 累計新患数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageShinkanCount() == null?"":ts.getLastMonth_AverageShinkanCount()));			// 新患数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_SaishinCountToday() == null?"":ts.getLastMonth_SaishinCountToday()));				// 当日再診数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeSaishinCount() == null?"":ts.getLastMonth_CumulativeSaishinCount()));		// 累計再診数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageSaishinCount() == null?"":ts.getLastMonth_AverageSaishinCount()));			// 再診数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_SairaiCountToday() == null?"":ts.getLastMonth_SairaiCountToday()));					// 当日再来数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeSairaiCount() == null?"":ts.getLastMonth_CumulativeSairaiCount()));		// 累計再来数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageSairaiCount() == null?"":ts.getLastMonth_AverageSairaiCount()));				// 再来数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_ShinkyuCountToday() == null?"":ts.getLastMonth_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeShinkyuCount() == null?"":ts.getLastMonth_CumulativeShinkyuCount()));		// 累計鍼灸保険数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageShinkyuCount() == null?"":ts.getLastMonth_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine4.add(String.valueOf(ts.getLastMonth_FirstRecurringRate() == null?"":ts.getLastMonth_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine4.add(String.valueOf(ts.getLastMonth_SecondRecurringRate() == null?"":ts.getLastMonth_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine4.add(String.valueOf(ts.getLastMonth_FifthRecurringRate() == null?"":ts.getLastMonth_FifthRecurringRate()));				// 新患５回目戻り率
			tmpLine4.add(String.valueOf(ts.getLastMonth_FreePassCount() == null?"":ts.getLastMonth_FreePassCount()));						// フリーパス購入本数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageVisitCount() == null?"":ts.getLastMonth_AverageVisitCount()));				// 月中来院数
			tmpLine4.add(String.valueOf(ts.getLastMonth_TrafficPatientCount() == null?"":ts.getLastMonth_TrafficPatientCount()));			// 交通事故患者様数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageTrafficPatientVisitCount() == null?"":ts.getLastMonth_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine4.toArray( new String[0] ) );


			// 5行目
			List<String> tmpLine5 = new ArrayList<String>();

			tmpLine5.add("");																// 院名
			tmpLine5.add("前月比");															// 比較月
			tmpLine5.add(String.valueOf(ts.getMom_SalesTarget() == null?"":ts.getMom_SalesTarget()));							// 売上目標
			tmpLine5.add(String.valueOf(ts.getMom_PromptSalesReport() == null?"":ts.getMom_PromptSalesReport()));				// 売上速報
			tmpLine5.add(String.valueOf(ts.getMom_SalesTargetDiff() == null?"":ts.getMom_SalesTargetDiff()));					// 目標差異
			tmpLine5.add(String.valueOf(ts.getMom_TargetGrowthRate() == null?"":ts.getMom_TargetGrowthRate()));					// 目標達成率
			tmpLine5.add("");					// 月末着地予測

			//tmpLine5.add("");																// 総労働時間
			//tmpLine5.add("");																// 人時

			tmpLine5.add(String.valueOf(ts.getMom_SalesProceedsToday() == null?"":ts.getMom_SalesProceedsToday()));				// 当日窓口金額
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeSalesProceeds() == null?"":ts.getMom_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine5.add(String.valueOf(ts.getMom_AverageSalesProceeds() == null?"":ts.getMom_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine5.add(String.valueOf(ts.getMom_VisitorsCountToday() == null?"":ts.getMom_VisitorsCountToday()));				// 当日総来院数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeVisitorsCount() == null?"":ts.getMom_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine5.add(String.valueOf(ts.getMom_AverageVisitorsCount() == null?"":ts.getMom_AverageVisitorsCount()));			// 総来院数平均
			tmpLine5.add(String.valueOf(ts.getMom_ShinkanCountToday() == null?"":ts.getMom_ShinkanCountToday()));				// 当日新患数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeShinkanCount() == null?"":ts.getMom_CumulativeShinkanCount()));		// 累計新患数
			tmpLine5.add(String.valueOf(ts.getMom_AverageShinkanCount() == null?"":ts.getMom_AverageShinkanCount()));			// 新患数平均
			tmpLine5.add(String.valueOf(ts.getMom_SaishinCountToday() == null?"":ts.getMom_SaishinCountToday()));				// 当日再診数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeSaishinCount() == null?"":ts.getMom_CumulativeSaishinCount()));		// 累計再診数
			tmpLine5.add(String.valueOf(ts.getMom_AverageSaishinCount() == null?"":ts.getMom_AverageSaishinCount()));			// 再診数平均
			tmpLine5.add(String.valueOf(ts.getMom_SairaiCountToday() == null?"":ts.getMom_SairaiCountToday()));					// 当日再来数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeSairaiCount() == null?"":ts.getMom_CumulativeSairaiCount()));		// 累計再来数
			tmpLine5.add(String.valueOf(ts.getMom_AverageSairaiCount() == null?"":ts.getMom_AverageSairaiCount()));				// 再来数平均
			tmpLine5.add(String.valueOf(ts.getMom_ShinkyuCountToday() == null?"":ts.getMom_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeShinkyuCount() == null?"":ts.getMom_CumulativeShinkyuCount()));		// 累計鍼灸保険数
			tmpLine5.add(String.valueOf(ts.getMom_AverageShinkyuCount() == null?"":ts.getMom_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine5.add(String.valueOf(ts.getMom_FirstRecurringRate() == null?"":ts.getMom_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine5.add(String.valueOf(ts.getMom_SecondRecurringRate() == null?"":ts.getMom_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine5.add(String.valueOf(ts.getMom_FifthRecurringRate() == null?"":ts.getMom_FifthRecurringRate()));				// 新患５回目戻り率
			tmpLine5.add(String.valueOf(ts.getMom_FreePassCount() == null?"":ts.getMom_FreePassCount()));						// フリーパス購入本数
			tmpLine5.add(String.valueOf(ts.getMom_AverageVisitCount() == null?"":ts.getMom_AverageVisitCount()));				// 月中来院数
			tmpLine5.add(String.valueOf(ts.getMom_TrafficPatientCount() == null?"":ts.getMom_TrafficPatientCount()));			// 交通事故患者様数
			tmpLine5.add(String.valueOf(ts.getMom_AverageTrafficPatientVisitCount() == null?"":ts.getMom_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine5.toArray( new String[0] ) );

			tmpLine5.clear();

			tmpLine5.add("");																// 院名
			tmpLine5.add("前月営業日対比");															// 比較月
			tmpLine5.add("");							// 売上目標
			tmpLine5.add(String.valueOf(ts.getMomSame_PromptSalesReport() == null?"":ts.getMomSame_PromptSalesReport()));				// 売上速報
			tmpLine5.add("");					// 目標差異
			tmpLine5.add("");					// 目標達成率
			tmpLine5.add("");					// 月末着地予測

			//tmpLine5.add("");																// 総労働時間
			//tmpLine5.add("");																// 人時

			tmpLine5.add("");				// 当日窓口金額
			tmpLine5.add("");	// 累計窓口金額
			tmpLine5.add("");			// 窓口金額平均
			tmpLine5.add("");				// 当日総来院数
			tmpLine5.add("");	// 累計総来院数
			tmpLine5.add("");			// 総来院数平均
			tmpLine5.add("");				// 当日新患数
			tmpLine5.add("");		// 累計新患数
			tmpLine5.add("");			// 新患数平均
			tmpLine5.add("");				// 当日再診数
			tmpLine5.add("");		// 累計再診数
			tmpLine5.add("");			// 再診数平均
			tmpLine5.add("");					// 当日再来数
			tmpLine5.add("");		// 累計再来数
			tmpLine5.add("");				// 再来数平均
			tmpLine5.add("");				// 当日鍼灸保険数
			tmpLine5.add("");		// 累計鍼灸保険数
			tmpLine5.add("");			// 鍼灸保険数平均

			tmpLine5.add("");				// お試し新患戻り率
			tmpLine5.add("");			// 新患２回目戻り率
			tmpLine5.add("");				// 新患５回目戻り率
			tmpLine5.add("");						// フリーパス購入本数
			tmpLine5.add("");				// 月中来院数
			tmpLine5.add("");			// 交通事故患者様数
			tmpLine5.add("");	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine5.toArray( new String[0] ) );


			// 6行目
			List<String> tmpLine6 = new ArrayList<String>();

			tmpLine6.add("");																// 院名
			tmpLine6.add("前年同月");														// 比較月
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SalesTarget() == null?"":ts.getYearAgoMonth_SalesTarget()));							// 売上目標
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_PromptSalesReport() == null?"":ts.getYearAgoMonth_PromptSalesReport()));				// 売上速報
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SalesTargetDiff() == null?"":ts.getYearAgoMonth_SalesTargetDiff()));					// 目標差異
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_TargetGrowthRate() == null?"":ts.getYearAgoMonth_TargetGrowthRate()));				// 目標達成率
			tmpLine6.add("");					// 月末着地予測

			//tmpLine6.add("");																// 総労働時間
			//tmpLine6.add("");																// 人時

			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SalesProceedsToday() == null?"":ts.getYearAgoMonth_SalesProceedsToday()));			// 当日窓口金額
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeSalesProceeds() == null?"":ts.getYearAgoMonth_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageSalesProceeds() == null?"":ts.getYearAgoMonth_AverageSalesProceeds()));		// 窓口金額平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_VisitorsCountToday() == null?"":ts.getYearAgoMonth_VisitorsCountToday()));			// 当日総来院数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeVisitorsCount() == null?"":ts.getYearAgoMonth_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageVisitorsCount() == null?"":ts.getYearAgoMonth_AverageVisitorsCount()));		// 総来院数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_ShinkanCountToday() == null?"":ts.getYearAgoMonth_ShinkanCountToday()));				// 当日新患数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeShinkanCount() == null?"":ts.getYearAgoMonth_CumulativeShinkanCount()));	// 累計新患数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageShinkanCount() == null?"":ts.getYearAgoMonth_AverageShinkanCount()));			// 新患数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SaishinCountToday() == null?"":ts.getYearAgoMonth_SaishinCountToday()));				// 当日再診数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeSaishinCount() == null?"":ts.getYearAgoMonth_CumulativeSaishinCount()));	// 累計再診数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageSaishinCount() == null?"":ts.getYearAgoMonth_AverageSaishinCount()));			// 再診数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SairaiCountToday() == null?"":ts.getYearAgoMonth_SairaiCountToday()));				// 当日再来数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeSairaiCount() == null?"":ts.getYearAgoMonth_CumulativeSairaiCount()));		// 累計再来数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageSairaiCount() == null?"":ts.getYearAgoMonth_AverageSairaiCount()));			// 再来数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_ShinkyuCountToday() == null?"":ts.getYearAgoMonth_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeShinkyuCount() == null?"":ts.getYearAgoMonth_CumulativeShinkyuCount()));	// 累計鍼灸保険数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageShinkyuCount() == null?"":ts.getYearAgoMonth_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_FirstRecurringRate() == null?"":ts.getYearAgoMonth_FirstRecurringRate()));			// お試し新患戻り率
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SecondRecurringRate() == null?"":ts.getYearAgoMonth_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_FifthRecurringRate() == null?"":ts.getYearAgoMonth_FifthRecurringRate()));			// 新患５回目戻り率
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_FreePassCount() == null?"":ts.getYearAgoMonth_FreePassCount()));						// フリーパス購入本数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageVisitCount() == null?"":ts.getYearAgoMonth_AverageVisitCount()));				// 月中来院数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_TrafficPatientCount() == null?"":ts.getYearAgoMonth_TrafficPatientCount()));			// 交通事故患者様数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageTrafficPatientVisitCount() == null?"":ts.getYearAgoMonth_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine6.toArray( new String[0] ) );


			// 7行目
			List<String> tmpLine7 = new ArrayList<String>();

			tmpLine7.add("");																// 院名
			tmpLine7.add("前年同月比");														// 比較月
			tmpLine7.add(String.valueOf(ts.getYem_SalesTarget() == null?"":ts.getYem_SalesTarget()));							// 売上目標
			tmpLine7.add(String.valueOf(ts.getYem_PromptSalesReport() == null?"":ts.getYem_PromptSalesReport()));				// 売上速報
			tmpLine7.add(String.valueOf(ts.getYem_SalesTargetDiff() == null?"":ts.getYem_SalesTargetDiff()));					// 目標差異
			tmpLine7.add(String.valueOf(ts.getYem_TargetGrowthRate() == null?"":ts.getYem_TargetGrowthRate()));					// 目標達成率
			tmpLine7.add("");					// 月末着地予測

			//tmpLine7.add("");																// 総労働時間
			//tmpLine7.add("");																// 人時

			tmpLine7.add(String.valueOf(ts.getYem_SalesProceedsToday() == null?"":ts.getYem_SalesProceedsToday()));				// 当日窓口金額
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeSalesProceeds() == null?"":ts.getYem_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine7.add(String.valueOf(ts.getYem_AverageSalesProceeds() == null?"":ts.getYem_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine7.add(String.valueOf(ts.getYem_VisitorsCountToday() == null?"":ts.getYem_VisitorsCountToday()));				// 当日総来院数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeVisitorsCount() == null?"":ts.getYem_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine7.add(String.valueOf(ts.getYem_AverageVisitorsCount() == null?"":ts.getYem_AverageVisitorsCount()));			// 総来院数平均
			tmpLine7.add(String.valueOf(ts.getYem_ShinkanCountToday() == null?"":ts.getYem_ShinkanCountToday()));				// 当日新患数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeShinkanCount() == null?"":ts.getYem_CumulativeShinkanCount()));		// 累計新患数
			tmpLine7.add(String.valueOf(ts.getYem_AverageShinkanCount() == null?"":ts.getYem_AverageShinkanCount()));			// 新患数平均
			tmpLine7.add(String.valueOf(ts.getYem_SaishinCountToday() == null?"":ts.getYem_SaishinCountToday()));				// 当日再診数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeSaishinCount() == null?"":ts.getYem_CumulativeSaishinCount()));		// 累計再診数
			tmpLine7.add(String.valueOf(ts.getYem_AverageSaishinCount() == null?"":ts.getYem_AverageSaishinCount()));			// 再診数平均
			tmpLine7.add(String.valueOf(ts.getYem_SairaiCountToday() == null?"":ts.getYem_SairaiCountToday()));					// 当日再来数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeSairaiCount() == null?"":ts.getYem_CumulativeSairaiCount()));		// 累計再来数
			tmpLine7.add(String.valueOf(ts.getYem_AverageSairaiCount() == null?"":ts.getYem_AverageSairaiCount()));				// 再来数平均
			tmpLine7.add(String.valueOf(ts.getYem_ShinkyuCountToday() == null?"":ts.getYem_ShinkyuCountToday()));				// 当日鍼灸保険数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeShinkyuCount() == null?"":ts.getYem_CumulativeShinkyuCount()));		// 累計鍼灸保険数
			tmpLine7.add(String.valueOf(ts.getYem_AverageShinkyuCount() == null?"":ts.getYem_AverageShinkyuCount()));			// 鍼灸保険数平均

			tmpLine7.add(String.valueOf(ts.getYem_FirstRecurringRate() == null?"":ts.getYem_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine7.add(String.valueOf(ts.getYem_SecondRecurringRate() == null?"":ts.getYem_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine7.add(String.valueOf(ts.getYem_FifthRecurringRate() == null?"":ts.getYem_FifthRecurringRate()));				// 新患５回目戻り率
			tmpLine7.add(String.valueOf(ts.getYem_FreePassCount() == null?"":ts.getYem_FreePassCount()));						// フリーパス購入本数
			tmpLine7.add(String.valueOf(ts.getYem_AverageVisitCount() == null?"":ts.getYem_AverageVisitCount()));	// 月中来院数
			tmpLine7.add(String.valueOf(ts.getYem_TrafficPatientCount() == null?"":ts.getYem_TrafficPatientCount()));// 交通事故患者様数
			tmpLine7.add(String.valueOf(ts.getYem_AverageTrafficPatientVisitCount() == null?"":ts.getYem_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine7.toArray( new String[0] ) );

		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}

		return filename;

	}

	/**
	 * 昨日の日付を"yyyy/MM/dd"のフォーマットの文字列で返す
	 * @return
	 */
	public String getYesterdayStr(){
		return GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyy/MM/dd");
	}
}
