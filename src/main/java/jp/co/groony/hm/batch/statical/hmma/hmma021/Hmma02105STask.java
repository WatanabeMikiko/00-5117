package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021G1.Hmma021G1Logic;
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021G1.TenpoRaitenDto;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗来店集計表をcsv出力
 *
 * @author ikemoto
 */
public abstract class Hmma02105STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02105STask.class);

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
	public Hmma021G1Logic hmma021G1Logic;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■店舗来店集計表CSVバッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = "/var/www/default/hm-batch/hm-hmtl/stask/Hmma02105STaskWBoot.ctl";

   		// 店舗売上来店総括表CSVバッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "店舗来店集計表CSVバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■店舗来店集計表CSVバッチEND■■■■■");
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

			clog.info("■■■■■店舗来店集計表をcsv出力 START■■■■■");

			//バッチの実行時刻は早朝。前日分の売上に対して処理を実行する
			Timestamp yesterday = GrDate.addDate(GrDate.getSysTimestamp(), -1);
    		Integer year = new Integer(GrDate.timestampToStr(yesterday, "yyyy"));
    		Integer month = new Integer(GrDate.timestampToStr(yesterday, "MM"));

			List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd("Hmma02104STask");
			if (cParamMastDtoList != null) {
				TenpoGroupDto tenpoGroupDto = null;
				List<GoodsGroupDto> goodsGroupDtoItems = null;
				List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems = null;
				for (CParamMastDto cParamMastDto : cParamMastDtoList) {
					if (!GrStr.isBlank(cParamMastDto.getParamValue())) {

						//全店
						tenpoGroupDto = null;
						tenpoGroupDto = this.tenpoGroupDao.selectWholeOfficeGroup(cParamMastDto.getCompanyCd());
						goodsGroupDtoItems = null;
						groupHeaderDetailItems = null;
						if(this.hmma021G1Logic.isCustomizeKeiz(cParamMastDto.getCompanyCd())){
							// 助成・生保・労災商品グループリスト取得
							goodsGroupDtoItems = this.hmma021G1Logic.selectTenpoGroupInSubsidyEtc(cParamMastDto.getCompanyCd());
						} else {
                			//集計グループ詳細名の取得
                			groupHeaderDetailItems = this.hmma021G1Logic.selectGroupHeaderDetail(cParamMastDto.getCompanyCd());
						}

						//当月分
						clog.info("■■■■■店舗来店集計表をcsv出力 " + year + "/" + month + " 会社コード：" + cParamMastDto.getCompanyCd() + " ■■■■■");

                		List<TenpoRaitenDto> tjItem = this.hmma021G1Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), year, month, goodsGroupDtoItems, groupHeaderDetailItems);

                		String tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma021G1STask";
                		this.exportTenpoRaitenCSV(cParamMastDto.getCompanyCd(), tmpFolder,tjItem, year, month, goodsGroupDtoItems, groupHeaderDetailItems);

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

                					clog.info("■■■■■店舗来店集計表をcsv出力 " + pastYear + "/" + pastMonth+ " 会社コード：" + cParamMastDto.getCompanyCd() + " ■■■■■");

                    				List<TenpoRaitenDto> tjPastItem = this.hmma021G1Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), pastYear, pastMonth, goodsGroupDtoItems, groupHeaderDetailItems);

                    				tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma021G1STask";
                    				this.exportTenpoRaitenCSV(cParamMastDto.getCompanyCd(), tmpFolder,tjPastItem, pastYear, pastMonth, goodsGroupDtoItems, groupHeaderDetailItems);

                    			//YYYYMM-YYYYMMの指定
                				} else if (dateAry.length == 2) {

                					String currentMonth = "";
                					Timestamp currentTimestamp = GrDate.strToTimestamp(dateAry[0] + "01", "yyyyMMdd");
                					do {

                						currentMonth = GrDate.timestampToStr(currentTimestamp, "yyyyMM");

                        				pastYear = new Integer(currentMonth.substring(0, 4));
                        				pastMonth = new Integer(currentMonth.substring(4, 6));

                    					clog.info("■■■■■店舗来店集計表をcsv出力 " + pastYear + "/" + pastMonth+ " 会社コード：" + cParamMastDto.getCompanyCd() + " ■■■■■");

                        				List<TenpoRaitenDto> tjPastItem = this.hmma021G1Logic.selectJisseki(cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo(), pastYear, pastMonth, goodsGroupDtoItems, groupHeaderDetailItems);

                        				tmpFolder = cParamMastDto.getCompanyCd() + File.separator + "Hmma021G1STask";
                        				this.exportTenpoRaitenCSV(cParamMastDto.getCompanyCd(), tmpFolder,tjPastItem, pastYear, pastMonth, goodsGroupDtoItems, groupHeaderDetailItems);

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

    		clog.info("■■■■■店舗来店集計表をcsv出力 END■■■■■");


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
	 * @param tjItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected String exportTenpoRaitenCSV(Integer companyCd, String tmpFolder, List<TenpoRaitenDto> tjItem, Integer year, Integer month, List<GoodsGroupDto> goodsGroupDtoItems, List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems) throws IOException {

		if (tjItem == null || tjItem.size() <= 0) {
			return null;
		}

		try{
			Thread.sleep(300);
        }catch(InterruptedException e){}

		return this.createExportFile(companyCd, tmpFolder, tjItem, year, month, goodsGroupDtoItems, groupHeaderDetailItems);

	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @throws IOException
	 */
	private String createExportFile(Integer companyCd, String tmpFolder,  List<TenpoRaitenDto> tjItem, Integer year, Integer month, List<GoodsGroupDto> goodsGroupDtoItems, List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems) throws IOException {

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
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add(HmConst.CSV_CELL_TITLE_RANKINGNO);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TH_TENPO_GROUP_NAME);
		if(this.hmma021G1Logic.isCustomizeKeiz(companyCd)){
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_SINKAN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_SAISIN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_SAIRAI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_GOUKEI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SINKAN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SAISIN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SAIRAI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_GOUKEI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SINKAN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SAISIN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SAIRAI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_GOUKEI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_SINKAN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_SAISIN_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_SAIRAI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_CHUUSI_KYAKUSU);
    		ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_GOUKEI_KYAKUSU);

    		// 助成・生保・労災
    		for(GoodsGroupDto gg : goodsGroupDtoItems){
    			ttmpLine.add(gg.getGoodsGroupName());
    		}
		} else {
			for(RepHmma021g0SummaryGroupDto subItems : groupHeaderDetailItems){
				ttmpLine.add(String.format("%s(%s)", subItems.getGroupName(), subItems.getDetailKbnName()));
			}
		}
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TH_HEAD_COUNT);

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( TenpoRaitenDto dto : tjItem ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			if(this.hmma021G1Logic.isCustomizeKeiz(companyCd)){
    			// 柔整保険(新患)
    			tmpLine.add(String.valueOf(dto.getJuseiSinkanKyakusu()));
    			// 柔整保険(再診)
    			tmpLine.add(String.valueOf(dto.getJuseiSaisinKyakusu()));
    			// 柔整保険(再来)
    			tmpLine.add(String.valueOf(dto.getJuseiSairaiKyakusu()));
    			// 柔整保険(合計)
    			tmpLine.add(String.valueOf(dto.getJuseiGoukeiKyakusu()));

    			// 鍼灸院内(新患)
    			tmpLine.add(String.valueOf(dto.getSinkyuInnaiSinkanKyakusu()));
    			// 鍼灸院内(再診)
    			tmpLine.add(String.valueOf(dto.getSinkyuInnaiSaisinKyakusu()));
    			// 鍼灸院内(再来)
    			tmpLine.add(String.valueOf(dto.getSinkyuInnaiSairaiKyakusu()));
    			// 鍼灸院内(合計)
    			tmpLine.add(String.valueOf(dto.getSinkyuInnaiGoukeiKyakusu()));

    			// 鍼灸訪問(新患)
    			tmpLine.add(String.valueOf(dto.getSinkyuHoumonSinkanKyakusu()));
    			// 鍼灸訪問(再診)
    			tmpLine.add(String.valueOf(dto.getSinkyuHoumonSaisinKyakusu()));
    			// 鍼灸訪問(再来)
    			tmpLine.add(String.valueOf(dto.getSinkyuHoumonSairaiKyakusu()));
    			// 鍼灸訪問(合計)
    			tmpLine.add(String.valueOf(dto.getSinkyuHoumonGoukeiKyakusu()));

    			// 交通事故
    			// 交通事故(新患)
    			tmpLine.add(String.valueOf(dto.getJikoSinkanKyakusu()));
    			// 交通事故(再診)
    			tmpLine.add(String.valueOf(dto.getJikoSaisinKyakusu()));
    			// 交通事故(再来)
    			tmpLine.add(String.valueOf(dto.getJikoSairaiKyakusu()));
    			// 交通事故(中止)
    			tmpLine.add(String.valueOf(dto.getJikoChuusiKyakusu()));
    			// 交通事故(合計)
    			tmpLine.add(String.valueOf(dto.getJikoGoukeiKyakusu()));

    			// 助成・生保・労災
    			for(GoodsGroupForKeizDto gg : dto.getSubsidyEtcItems()){
    				tmpLine.add(String.valueOf(gg.getHeadCount()));
    			}
			} else {
				for(GoodsGroupForKeizDto subItems : dto.getSubsidyEtcItems()){
					tmpLine.add(String.valueOf(subItems.getHeadCount()));
				}
			}

			// 総来店数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));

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
