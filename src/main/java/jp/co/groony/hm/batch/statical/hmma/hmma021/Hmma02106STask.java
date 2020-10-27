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
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021H1.Hmma021H1Logic;
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021H1.TenpoSuikeiDto;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 店舗売上推計表をcsv出力
 *
 * @author ikemoto
 */
public abstract class Hmma02106STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02106STask.class);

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
	public Hmma021H1Logic hmma021H1Logic;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■店舗売上推計表CSVバッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = "/var/www/default/hm-batch/hm-hmtl/stask/Hmma02106STaskWBoot.ctl";

   		// 店舗売上来店総括表CSVバッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "店舗売上推計表CSVバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■店舗売上推計表CSVバッチEND■■■■■");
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

			clog.info("■■■■■店舗売上推計表をcsv出力 START■■■■■");

			//バッチの実行時刻は早朝。前日分の売上に対して処理を実行する
			Timestamp yesterday = GrDate.addDate(GrDate.getSysTimestamp(), -1);
    		Integer year = new Integer(GrDate.timestampToStr(yesterday, "yyyy"));
    		Integer month = new Integer(GrDate.timestampToStr(yesterday, "MM"));

			List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd("Hmma02104STask");
			if (cParamMastDtoList != null) {
				TenpoGroupDto tenpoGroupDto = null;
				List<GoodsGroupDto> ggItems = null;
				for (CParamMastDto cParamMastDto : cParamMastDtoList) {
					if (!GrStr.isBlank(cParamMastDto.getParamValue())) {

						//全店
						tenpoGroupDto = null;
						tenpoGroupDto = this.tenpoGroupDao.selectWholeOfficeGroup(cParamMastDto.getCompanyCd());

                		// 商品グループリスト取得
						ggItems = null;
                		ggItems = this.hmma021H1Logic.selectGoodsGroup(cParamMastDto.getCompanyCd(), Integer.valueOf(tenpoGroupDto.getTenpoGroupNo()));

                		//　物販を途中に挟む
                		GoodsGroupDto dtoTenpan = new GoodsGroupDto();
                		dtoTenpan.setGoodsGroupName("物販合計");
                		dtoTenpan.setDspOrder(-1);
                		dtoTenpan.setGoodsGroup("");
                		if(this.hmma021H1Logic.isCustomizeNotKeizAndJyusei(cParamMastDto.getCompanyCd())){
                			ggItems.add(dtoTenpan);
                		}else{
                			ggItems.add(18, dtoTenpan);
                		}

						//当月分
						clog.info("■■■■■店舗売上推計表をcsv出力 " + year + "/" + month + " 会社コード：" + cParamMastDto.getCompanyCd() + " ■■■■■");

                		List<TenpoSuikeiDto> tsItem = this.hmma021H1Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), year, month, ggItems);

                		String tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma021H1STask";
                		this.exportTenpoSuikeiCSV(tmpFolder,tsItem, year, month, ggItems);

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

                					clog.info("■■■■■店舗売上推計表をcsv出力 " + pastYear + "/" + pastMonth+ " 会社コード：" + cParamMastDto.getCompanyCd() + " ■■■■■");

                    				List<TenpoSuikeiDto> tjPastItem = this.hmma021H1Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), pastYear, pastMonth, ggItems);

                    				tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma021H1STask";
                    				this.exportTenpoSuikeiCSV(tmpFolder,tjPastItem, pastYear, pastMonth, ggItems);

                    			//YYYYMM-YYYYMMの指定
                				} else if (dateAry.length == 2) {

                					String currentMonth = "";
                					Timestamp currentTimestamp = GrDate.strToTimestamp(dateAry[0] + "01", "yyyyMMdd");
                					do {

                						currentMonth = GrDate.timestampToStr(currentTimestamp, "yyyyMM");

                        				pastYear = new Integer(currentMonth.substring(0, 4));
                        				pastMonth = new Integer(currentMonth.substring(4, 6));

                    					clog.info("■■■■■店舗売上推計表をcsv出力 " + pastYear + "/" + pastMonth+ " 会社コード：" + cParamMastDto.getCompanyCd() + " ■■■■■");

                        				List<TenpoSuikeiDto> tjPastItem = this.hmma021H1Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), pastYear, pastMonth, ggItems);

                        				tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma021H1STask";
                        				this.exportTenpoSuikeiCSV(tmpFolder,tjPastItem, pastYear, pastMonth, ggItems);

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

    		clog.info("■■■■■店舗売上推計表をcsv出力 END■■■■■");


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
	 protected String exportTenpoSuikeiCSV(String tmpFolder, List<TenpoSuikeiDto> tsItem, Integer year, Integer month, List<GoodsGroupDto> ggItems) throws IOException {

		if (tsItem == null || tsItem.size() <= 0) {
			return null;
		}

		try{
			Thread.sleep(300);
        }catch(InterruptedException e){}

		return this.createExportFile(tmpFolder, tsItem, year, month, ggItems);

	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @throws IOException
	 */
	private String createExportFile(String tmpFolder,  List<TenpoSuikeiDto> tsItem, Integer year, Integer month, List<GoodsGroupDto> ggItems) throws IOException {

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
		ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_RANKINGNO);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_TENPO_GROUP_NAME);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_OPERATING_DAYS);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_AVERAGE_SALES_PROCEEDS);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_SUIKEI_TOTAL);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_HEAD_COUNT);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_SUIKEI_TANKA);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_HEAD_COUNT_AVE);
		// 商品グループ毎 売上推計
		for(GoodsGroupDto gg : ggItems){
			ttmpLine.add(gg.getGoodsGroupName());
		}
		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		for(TenpoSuikeiDto ts : tsItem) {
			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			List<String> tmpLine = new ArrayList<String>();	//1行

			// 順位
			if(null == ts.getRankingNo() ) {
				tmpLine.add("");
			} else {
				tmpLine.add(String.valueOf(ts.getRankingNo()));
			}
			// 院名
			tmpLine.add(String.valueOf(ts.getThTenpoGroupName()));
			// 営業日数
			tmpLine.add(String.valueOf(ts.getOperatingDays()));
			// 累計窓口金額
			tmpLine.add(String.valueOf(ts.getCumulativeSalesProceeds()));
			// 累計窓口平均
			tmpLine.add(String.valueOf(ts.getAverageSalesProceeds()));
			// 売上合計
			tmpLine.add(String.valueOf(ts.getThSuikeiTotal()));
			// 来院数
			tmpLine.add(String.valueOf(ts.getThHeadCount()));
			// 仮売上客単価
			tmpLine.add(String.valueOf(ts.getThSuikeiTanka()));
			// 来院数Av
			tmpLine.add(String.valueOf(ts.getThHeadCountAve()));

			// 商品グループ毎 売上推計
			for( GoodsGroupForKeizDto gg : ts.getGroupSuikeiUriageItems() ) {
				tmpLine.add(String.valueOf(gg.getSuikeiUriage()));
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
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
