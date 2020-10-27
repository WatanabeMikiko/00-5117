/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.util.List;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.DatasetRenderingOrder;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 売上集計ロジック
 * @author matuda
 */
public class SalesTotalChartLogic extends Hmma021Logic {

	/**
	 * チャートサイズ（横）
	 */
	private int chartWidth = 800;
	/**
	 * チャートサイズ（縦）
	 */
	private int chartHeight = 300;

	/**
	 * ツールチップタグ
	 */
	private String chartMapTag;

	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;

	/**
	 *
	 */
	private int plusWidth;
	/**
	 *
	 */
	private int plusHeight;

	/**
	 * 月別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createMonthChartJpeg( List<AnalyzeDataDto> saleMonthItems, String tmpFolder, boolean posKbn, boolean isZeinuki) throws IOException {

		this.plusHeight = 0;
		this.plusWidth = 0;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.createMonthChart( saleMonthItems, posKbn, isZeinuki);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);

		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;

	}

	/**
	 * 月別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createMonthChart( List<AnalyzeDataDto> saleMonthItems, boolean posKbn, boolean isZeinuki) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		//売上データの処理
		for(AnalyzeDataDto anaDto : (List<AnalyzeDataDto>) saleMonthItems){


			// 2010/10/25 hamada add
			// setZeroDataの書式がMなのに対して、MMでセットしているため書式の不一致
			// ただしsetZeroDataは他のグラフ（時間など）でも呼ばれているため
			// 影響度を少なくするためhmma2108からだけ呼ばれているこちらの月の書式をMMからMに変更
			//処理中の月付(String)
//			String monthStr = GrDate.timestampToStr(anaDto.getUpSalesDate(), "MM");
//			String monthStr = GrDate.timestampToStr(anaDto.getUpSalesDate(), "M");
			String monthStr = GrDate.timestampToStr(anaDto.getUpSalesDate(), "yyyy/MM");

			//本データセット
			values.addValue(anaDto.getSumSalTotal() != null ? anaDto.getSumSalTotal() : 0 ,"売上高", monthStr);
			if(posKbn)dataset.addValue(anaDto.getSumSalGroupCount() != null ? anaDto.getSumSalGroupCount() : 0 , "組数", monthStr);
			dataset.addValue(anaDto.getSumSalHeadCount() != null ? anaDto.getSumSalHeadCount() : 0 , "客数", monthStr);
			dataset.addValue(anaDto.getSumSalFirstHeadCount() != null ? anaDto.getSumSalFirstHeadCount() : 0 , "新規", monthStr);
			dataset.addValue(anaDto.getSumSalRepeaterHeadCount() != null ? anaDto.getSumSalRepeaterHeadCount() : 0 , "リピート", monthStr);

//			this.plusWidth += 20;
			this.plusWidth += 30;
		}

        // 複合の見やすさ考慮し3D解除（売上）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
                "月間",     		//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis((posKbn ? "組数・" : "") + "客数・新規・リピート");
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする
    	NumberAxis rangeAxis = (NumberAxis) axis2;
    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 10;
//        int itemSize = saleDayItems.size();
//        itemFontSize -= itemSize/2;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setCategoryLabelPositions(CategoryLabelPositions.DOWN_45);
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}

	/**
	 * 日別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createDayChartJpeg( List<SalesAddDto> salesAddItems, String tmpFolder, boolean posKbn, boolean isZeinuki) throws IOException {

		this.plusHeight = 0;
		this.plusWidth = 0;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.createDayChart( salesAddItems ,posKbn, isZeinuki);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 日別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createDayChart( List<SalesAddDto> salesAddItems, boolean posKbn, boolean isZeinuki ) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();



		//売上データの処理
		for(SalesAddDto saDto : (List<SalesAddDto>) salesAddItems){

			//処理中の日付(String)
//			String dayStr = GrDate.dateToStr(saDto.getOpenDate(), "d");
			String dayStr = GrDate.dateToStr(saDto.getOpenDate(), "yyyy/MM/dd");

			//本データセット
			values.addValue(saDto.getSumSalTotal() != null ? saDto.getSumSalTotal() : 0 ,"売上高", dayStr);
			if(posKbn)dataset.addValue(saDto.getSumSalGroupCount() != null ? saDto.getSumSalGroupCount() : 0 , "組数", dayStr);
			dataset.addValue(saDto.getSumSalHeadCount() != null ? saDto.getSumSalHeadCount() : 0 , "客数", dayStr);
			dataset.addValue(saDto.getSumSalFirstHeadCount() != null ? saDto.getSumSalFirstHeadCount() : 0 , "新規", dayStr);
			dataset.addValue(saDto.getSumSalRepeaterHeadCount() != null ? saDto.getSumSalRepeaterHeadCount() : 0 , "リピート", dayStr);
//			this.plusWidth += 20;
			this.plusWidth += 30;

		}

        // 複合の見やすさ考慮し3D解除（売上高）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
                "日付",     		//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis((posKbn ? "組数・" : "") + "客数・新規・リピート");
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする
    	NumberAxis rangeAxis = (NumberAxis) axis2;
    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 10;
//        int itemSize = saleDayItems.size();
//        itemFontSize -= itemSize/2;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setCategoryLabelPositions(CategoryLabelPositions.DOWN_45);
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}

	/**
	 * 曜日別売上グラフ
	 * @param weeklyItems
	 * @param tmpFolder
	 * @param goodsFlg
	 * @param firstAndRepeaterFlg	新規・リピート表示フラグ
	 * @param nominateFlg			指名数表示フラグ
	 * @param posKbn				POS区分
	 * @param isZeinuki				税抜フラグ
	 * @return
	 * @throws IOException
	 */
	public String createWeeklyChartJpeg(
			List<AnalyzeDataDto> weeklyItems,
			String tmpFolder,
			boolean goodsFlg,
			boolean firstAndRepeaterFlg,
			boolean nominateFlg,
			boolean posKbn,
			boolean isZeinuki) throws IOException {

		this.plusHeight = 0;
		this.plusWidth = 0;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.createWeeklyChart( weeklyItems, goodsFlg, firstAndRepeaterFlg, nominateFlg, posKbn, isZeinuki);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart,  chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 曜日別別売上グラフ
	 * @param weeklyItems
	 * @return JFreeChart
	 * @throws IOException
	 */
	public JFreeChart createWeeklyChart(
			List<AnalyzeDataDto> weeklyItems,
			boolean goodsFlg,
			boolean firstAndRepeaterFlg,
			boolean nominateFlg,
			boolean posKbn,
			boolean isZeinuki) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		//売上データの処理
		for(AnalyzeDataDto anaDto : (List<AnalyzeDataDto>) weeklyItems){

			//本データセット
			values.addValue(anaDto.getAveSalTotal(),"売上高", anaDto.getWeekText() );
			if( goodsFlg ){
				//商品別
				dataset.addValue(anaDto.getAveSadAmount(), "販売数", anaDto.getWeekText() );
			}else{
				//会計別
				if(posKbn)dataset.addValue(anaDto.getAveSalGroupCount(), "組数", anaDto.getWeekText()  );
				//会計別
				dataset.addValue(anaDto.getAveSalHeadCount(), "客数", anaDto.getWeekText()  );
				if(firstAndRepeaterFlg) {
					dataset.addValue(anaDto.getAveSalFirstHeadCount(), "新規", anaDto.getWeekText() );
					dataset.addValue(anaDto.getAveSalRepeaterHeadCount(), "リピート", anaDto.getWeekText() );
				}
				if(nominateFlg)dataset.addValue( anaDto.getAveSalNominateCount(), "指名数", anaDto.getWeekText() );
			}
			this.plusWidth += 5;
		}

        // 複合の見やすさ考慮し3D解除（売上）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
                "曜日",     	//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis( goodsFlg ? "販売数" : ((posKbn ? "組数・" : "") + "客数" + (firstAndRepeaterFlg ? "・新規・リピート" : "")) );
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする09-11-16平均値参照の為整数表示削除
//    	NumberAxis rangeAxis = (NumberAxis) axis2;
//    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 10;
//        int itemSize = saleDayItems.size();
//        itemFontSize -= itemSize/2;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}


	/**
	 * 時間帯別売上グラフ
	 * @param goodsFlg	true:販売数　false:来店組数・人数
	 * @param aveFlg	true:平均値　false:小計
	 * @param firstAndRepeaterFlg	新規・リピート表示フラグ
	 * @param nominateFlg			指名数表示フラグ
	 * @param posKbn				POS区分
	 * @param isZeinuki				税抜フラグ
	 * @return
	 * @throws IOException
	 */
	public String createTimelyChartJpeg(
			List<AnalyzeDataDto> timelyItems,
			String tmpFolder, boolean goodsFlg,
			boolean aveFlg,
			boolean firstAndRepeaterFlg,
			boolean nominateFlg,
			boolean posKbn,
			boolean isZeinuki) throws IOException {

		this.plusHeight = 0;
		this.plusWidth = 0;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);
		JFreeChart chart = this.createTimelyChart( timelyItems, goodsFlg, aveFlg, firstAndRepeaterFlg, nominateFlg, posKbn, isZeinuki );
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 時間帯別別売上グラフ
	 * @param saleTimelyItems
	 * @param goodsFlg				true:販売数　false:来店組数・人数
	 * @param aveFlg				true:平均値　false:小計
	 * @param firstAndRepeaterFlg	新規・リピート表示フラグ
	 * @param nominateFlg			指名数表示フラグ
	 * @param posKbn				POS区分
	 * @param isZeinuki				税抜フラグ
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createTimelyChart(
			List<AnalyzeDataDto> saleTimelyItems,
			boolean goodsFlg,
			boolean aveFlg,
			boolean firstAndRepeaterFlg,
			boolean nominateFlg,
			boolean posKbn,
			boolean isZeinuki) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		//売上データの処理
		for(AnalyzeDataDto anaDto : (List<AnalyzeDataDto>) saleTimelyItems){

			//本データセット
			values.addValue( aveFlg ? anaDto.getAveSalTotal(): anaDto.getSumSalTotal(),"売上高", anaDto.getTimely() );
			if( goodsFlg ){
				//商品別
				dataset.addValue( aveFlg ? anaDto.getAveSadAmount(): anaDto.getSumSadAmount(), "販売数", anaDto.getTimely() );
			}else{
				//会計別
				if(posKbn)dataset.addValue( aveFlg ? anaDto.getAveSalGroupCount(): anaDto.getSumSalGroupCount(), "組数", anaDto.getTimely() );
				dataset.addValue( aveFlg ? anaDto.getAveSalHeadCount(): anaDto.getSumSalHeadCount(), "客数", anaDto.getTimely() );
				if(firstAndRepeaterFlg){
					dataset.addValue( aveFlg ? anaDto.getAveSalFirstHeadCount() : anaDto.getSumSalFirstHeadCount(), "新規", anaDto.getTimely() );
					dataset.addValue( aveFlg ? anaDto.getAveSalRepeaterHeadCount() : anaDto.getSumSalRepeaterHeadCount(), "リピート", anaDto.getTimely() );
				}
				if(nominateFlg)dataset.addValue( aveFlg ? anaDto.getAveSalNominateCount() : anaDto.getSumSalNominateCount(), "指名数", anaDto.getTimely() );
			}
			this.plusWidth += 5;
		}

        // 複合の見やすさ考慮し3D解除（売上）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
                "時間帯",     		//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 =
        	new NumberAxis( goodsFlg ? "販売数" : ((posKbn ? "組数・" : "") + "客数" + (firstAndRepeaterFlg ? "・新規・リピート" : "") + (nominateFlg ? "・指名数" : "")));
        plot.setRangeAxis(1, axis2);

        if( !aveFlg ){
        	// 追加Ｙ軸を整数表示にする
	    	NumberAxis rangeAxis = (NumberAxis) axis2;
	    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());
        }

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 10;
//        int itemSize = saleDayItems.size();
//        itemFontSize -= itemSize/2;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}


	/**
	 * 営業日時間帯別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createTimelyDayChartJpeg(
			List<SalesAddDto> timelyItems,
			String tmpFolder,
			boolean goodsFlg,
			boolean posKbn,
			boolean isZeinuki) throws IOException {

		this.plusHeight = 0;
		this.plusWidth = 0;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.createTimelyDayChart( timelyItems , goodsFlg , posKbn , isZeinuki );
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 営業日時間帯別別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createTimelyDayChart( List<SalesAddDto> saleTimelyItems ,boolean goodsFlg ,boolean posKbn, boolean isZeinuki) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		//売上データの処理
		for(SalesAddDto saDto : (List<SalesAddDto>) saleTimelyItems){
				//処理中の日付(String)
				String dayStr = GrDate.dateToStr(saDto.getOpenDate(), "d");
				//本データセット
				values.addValue(saDto.getSumSalTotal(),"売上高", dayStr );
				if( goodsFlg ){
					dataset.addValue(saDto.getSumSadAmount(), "販売数", dayStr );
				}else{
					if(posKbn)dataset.addValue(saDto.getSumSalGroupCount(), "組数", dayStr );
					dataset.addValue(saDto.getSumSalHeadCount(), "客数", dayStr );
					dataset.addValue(saDto.getSumSalFirstHeadCount(), "新規", dayStr );
					dataset.addValue(saDto.getSumSalRepeaterHeadCount(), "リピート", dayStr );
					dataset.addValue(saDto.getSumSalNominateCount(), "指名数", dayStr );
				}
				this.plusWidth += 5;

		}

        // 複合の見やすさ考慮し3D解除（売上）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
                "日付",     		//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis( goodsFlg ? "販売数" : ((posKbn ? "組数・" : "") + "客数・新規・リピート・指名数" ) );
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする
    	NumberAxis rangeAxis = (NumberAxis) axis2;
    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 10;
//        int itemSize = saleTimelyItems.size();
//        itemFontSize -= itemSize/3;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        //ｘ軸の名称表示を傾ける
//        cAxis.setCategoryLabelPositions(
//            CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 6.0));


        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));




		return chart;
	}



	/**
	 * 営業日曜日別別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createWeeklyDayChartJpeg( List<SalesAddDto> weeklyItems, String tmpFolder, boolean goodsFlg, boolean posKbn, boolean isZeinuki) throws IOException {

		this.plusHeight = 0;
		this.plusWidth = 0;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.createWeeklyDayChart( weeklyItems, goodsFlg, posKbn, isZeinuki);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 営業日曜日別別売上グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createWeeklyDayChart( List<SalesAddDto> saleWeeklyItems, boolean goodsFlg, boolean posKbn, boolean isZeinuki) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		//売上データの処理
		for(SalesAddDto anaDto : (List<SalesAddDto>) saleWeeklyItems){
				//処理中の日付(String)
				String dayStr = GrDate.dateToStr(anaDto.getOpenDate(), "M/d");
				//本データセット
				values.addValue(anaDto.getSumSalTotal(),"売上高", dayStr );
				if( goodsFlg ){
					dataset.addValue(anaDto.getSumSadAmount(), "販売数", dayStr );
				}else{
					if(posKbn)dataset.addValue(anaDto.getSumSalGroupCount(), "組数", dayStr );
					dataset.addValue(anaDto.getSumSalHeadCount(), "客数", dayStr );
					dataset.addValue(anaDto.getSumSalFirstHeadCount(), "新規", dayStr );
					dataset.addValue(anaDto.getSumSalRepeaterHeadCount(), "リピート", dayStr );
				}
				this.plusWidth += 20;

		}

        // 複合の見やすさ考慮し3D解除（売上）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
                "日付",     		//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis( goodsFlg ? "販売数" : ((posKbn ? "組数・" : "") + "客数・新規・リピート" ) );
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする
    	NumberAxis rangeAxis = (NumberAxis) axis2;
    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 10;
//        int itemSize = saleTimelyItems.size();
//        itemFontSize -= itemSize/3;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        //ｘ軸の名称表示を傾ける
        cAxis.setCategoryLabelPositions(
        CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 3.0));


        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}

//	/**
//	 * 時間別売上グラフ
//	 *
//	 * @param companyCd
//	 * @param enqqNo
//	 * @return
//	 * @throws IOException
//	 */
//	public String createSimpleChartJpeg(Integer companyCd, List<SalesExpDto>saleLis, Date selDateDsp, String tmpFolder, boolean httpPathFlg) throws IOException {
//
//		this.plusHeight = 0;
//		this.plusWidth = 0;
//
//		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
//
//		//ディレクトリの作成
//		GrFile.makeDirectory(dir);
//
//		JFreeChart chart = this.createSimpleChart(companyCd, saleLis, selDateDsp);
//		String fileName = GrStr.getRandomStr() + ".jpg";
//		String imgFile = dir + File.separator + fileName;
//
//		// イメージを生成
//		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
//        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
//        this.chartMapName = "map_price";
//        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);
//
//        if (httpPathFlg) {
//    		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//    			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
//        } else {
//        	return imgFile;
//        }
//	}

//	/**
//	 * 時間別売上グラフ
//	 *
//	 * @param companyCd
//	 * @param enqqNo
//	 * @return
//	 * @throws IOException
//	 */
//	public JFreeChart createSimpleChart(Integer companyCd, List<SalesExpDto>saleLis, Date selDateDsp) throws IOException {
//
//		DefaultCategoryDataset values = new DefaultCategoryDataset();
//		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
//		ChangeDateTimeDto chDto = this.changeDateTimeDao.selectById( companyCd, this.getWeekCd( GrDate.dateToTimestamp(selDateDsp) ) );
//
//		//営業開始時間
//		String hsStr = GrDate.timeToStr(chDto.getCdtStartTime(), "HH");
//		String heStr = GrDate.timeToStr(chDto.getCdtEndTime(), "HH");
//
//		//営業開始時間
//		int hsInt = Integer.parseInt(hsStr);
//		//営業終了時間
//		int heInt = Integer.parseInt(heStr);
//		//参照時間(初期値営業時間)
//		int hInt = hsInt;
//
//		//売上データの処理
//		for(SalesExpDto salsDto : (List<SalesExpDto>) saleLis){
//
//			//売上最終時間前に売上登録のない時間帯に空データセット
//			if( Integer.parseInt(salsDto.getHour()) != hInt){
//				//選択中データ
//				if( hsInt < heInt){
//					//日付を超えない営業時間
//					for( int i = hInt ; hsInt <= i && heInt <= i  && Integer.parseInt(salsDto.getHour()) != i ; i = addI(i) ) {
//						//空データセット
//						this.setZeroData(values, dataset, i, hInt);
//					}
//				}else{
//					//日付を超える営業時間
//					for( int i = hInt ; ( hsInt <= i || heInt >= i ) && 24 >= i && Integer.parseInt(salsDto.getHour()) != i ; i = addI(i) ) {
//						//空データセット
//						this.setZeroData(values, dataset, i, hInt);
//					}
//				}
//			}
//			//本データセット
//			values.addValue(salsDto.getSalTotalSum(),"売上高", salsDto.getHour());
//			dataset.addValue(salsDto.getSalHeadCountSum(), "人数", salsDto.getHour());
//			//選択中日付追加
//			hInt = Integer.parseInt(salsDto.getHour()) + 1;
//		}
//
//		// 売上データ～営業終了までの処理
//		if (hsInt < heInt) {
//			// 日付を超えない営業時間
//			for (int i = hInt; hsInt <= i && heInt <= i; i = addI(i)) {
//				// 空データセット
//				this.setZeroData(values, dataset, i, hInt);
//			}
//		} else {
//			// 日付を超える営業時間
//			for (int i = hInt; (hsInt <= i || heInt >= i) && 24 >= i; i = addI(i)) {
//				// 空データセット
//				this.setZeroData(values, dataset, i, hInt);
//			}
//		}
//
//
//        // 複合グラフの見やすさ考慮し3D解除
//        JFreeChart chart = ChartFactory.createBarChart(
//        		"",		//タイトル
//                "時間",     //categoryAxisLabel （縦軸、Y軸のラベル）
//                "売上高（円）",       //valueAxisLabel（横軸、X軸のラベル）
//                values,
//                PlotOrientation.VERTICAL,
//                false,      // legend
//                true,		//Tooltips
//                false);     //URLs
//
//        // 追加する折れ線グラフのデータセットを追加
//        CategoryPlot plot = chart.getCategoryPlot();
//        plot.setDataset(1, dataset);
//        plot.mapDatasetToRangeAxis(1, 1);
//
//        // 追加グラフのＹ軸
//        ValueAxis axis2 = new NumberAxis("人数");
//        plot.setRangeAxis(1, axis2);
//    	// 追加Ｙ軸を整数表示にする
//    	NumberAxis rangeAxis = (NumberAxis) axis2;
//    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());
//
//        // 追加する折れ線グラフの表示設定
//        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
//        plot.setRenderer(1, renderer);
//        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);
//
//        //凡例セット
//        LegendTitle legend = new LegendTitle(chart.getPlot());
//        chart.addLegend(legend);
//        //凡例書式
//        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
//        legend.setPosition(RectangleEdge.BOTTOM);
//
//         //横軸のフォントサイズを横軸の項目数により決定
//        int itemFontSize = 15;
//        int itemSize = saleLis.size();
//        itemFontSize -= itemSize/2;
//
//        CategoryAxis cAxis = plot.getDomainAxis();
//        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
//        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
//
//        ValueAxis vAxis = plot.getRangeAxis();
//        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
//        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));
//
//		return chart;
//	}

//	/**
//	 * 時間別空データセット
//	 * @param values
//	 * @param dataset
//	 * @param i
//	 * @param hInt
//	 */
//	public void setZeroData(final DefaultCategoryDataset values ,final DefaultCategoryDataset dataset , int i, int hInt ){
//		String hStr =String.valueOf(i);
////		if( i < 10 ){
////			hStr = "0" + String.valueOf(i);
////		}else{
////			hStr = String.valueOf(i);
////		}
//		values.addValue(0, "売上高", hStr);
//		dataset.addValue(0, "組数", hStr);
//		dataset.addValue(0, "人数", hStr);
//		//選択中日付追加
//		hInt ++;
//	}

	/**
	 *　比較グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createHikakuChartJpeg( List<SalesExpDto> hikakuGraphItems, String tmpFolder, String xLabel, boolean goodsFlg, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean posKbn, boolean isZeinuki ) throws IOException {
		this.plusHeight = 0;
		this.plusWidth = 0;
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.createHikakuChart( hikakuGraphItems, xLabel, goodsFlg, firstAndRepeaterFlg, nominateFlg, posKbn, isZeinuki );
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth + this.plusWidth, chartHeight + this.plusHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 比較表グラフ項目名文字数カット
	 * @param kbnName
	 * @return
	 */
	private String getCutKbnName( String kbnName ){

		if( GrStr.isBlank(kbnName) )return "";

		int Cnt = Integer.valueOf( this.hmCommonLogic.getParam("hmma021.kbnname.cutcount").getParamValue() );

		if( kbnName.length() > Cnt ){
			kbnName = kbnName.substring( 0 ,Cnt ).concat("…");
		}
		return kbnName;

	}

	/**
	 * 比較グラフ
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createHikakuChart( List<SalesExpDto> hikakuGraphItems, String xLabel, boolean goodsFlg,boolean firstAndRepeaterFlg, boolean nominateFlg, boolean posKbn, boolean isZeinuki ) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		//売上データの処理
		Integer cnt = 1;
		for( SalesExpDto salExDto : (List<SalesExpDto>) hikakuGraphItems){
			//本データセット
			if(!xLabel.equals("消費者種別")){
				if(!xLabel.equals("担当名")){

					values.addValue( null == salExDto.getSalTotalSum() ? 0 : salExDto.getSalTotalSum() ,"売上高", this.getCutKbnName( salExDto.getKbnCd() + " " + salExDto.getKbnName() ) );
				}else{
					values.addValue( null == salExDto.getSalTotalSum() ? 0 : salExDto.getSalTotalSum() ,"売上高", this.getCutKbnName( cnt + " " + salExDto.getKbnName() ) );
				}
				if( goodsFlg ){
					dataset.addValue( null == salExDto.getSadAmountSum() ? 0 : salExDto.getSadAmountSum(), "販売数", this.getCutKbnName( salExDto.getKbnCd() + " " + salExDto.getKbnName() ) );
				}else{
					if (posKbn) dataset.addValue( null == salExDto.getSalGroupCountSum() ? 0 : salExDto.getSalGroupCountSum(), "組数", this.getCutKbnName( cnt + " " + salExDto.getKbnName() ) );
					dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalHeadCountSum(), "客数", this.getCutKbnName( cnt + " " + salExDto.getKbnName() ) );
					if(firstAndRepeaterFlg){
						dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalFirstHeadCountSum(), "新規", this.getCutKbnName( cnt + " " + salExDto.getKbnName() ) );
						dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalRepeaterHeadCountSum(), "リピート", this.getCutKbnName( cnt + " " + salExDto.getKbnName() ) );
					}
					if(nominateFlg)dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalNominateCountSum(), "指名数", this.getCutKbnName( cnt + " " + salExDto.getKbnName() ) );

				}
			}else{
				// 消費者種別
				values.addValue( null == salExDto.getSalTotalSum() ? 0 : salExDto.getSalTotalSum() ,"売上高", this.getCutKbnName( salExDto.getKbnName() ) );
				if( goodsFlg ){

					dataset.addValue( null == salExDto.getSadAmountSum() ? 0 : salExDto.getSadAmountSum(), "販売数", this.getCutKbnName( salExDto.getKbnName() ) );
				}else{
					if (posKbn) dataset.addValue( null == salExDto.getSalGroupCountSum() ? 0 : salExDto.getSalGroupCountSum(), "組数", this.getCutKbnName( salExDto.getKbnName() ) );
					dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalHeadCountSum(), "客数", this.getCutKbnName( salExDto.getKbnName() ) );
					if(firstAndRepeaterFlg){
						dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalFirstHeadCountSum(), "新規", this.getCutKbnName( salExDto.getKbnName() ) );
						dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalRepeaterHeadCountSum(), "リピート", this.getCutKbnName( salExDto.getKbnName() ) );
					}
					if(nominateFlg)dataset.addValue( null == salExDto.getSalHeadCountSum() ? 0 : salExDto.getSalNominateCountSum(), "指名数", this.getCutKbnName( salExDto.getKbnName() ) );

				}

			}
			this.plusWidth += 15;
			this.plusHeight -= 5 ;
			cnt++;
		}

        // 複合の見やすさ考慮し3D解除（売上）
        JFreeChart chart = ChartFactory.createBarChart(
        		"",					//タイトル
        		xLabel,     		//（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",       //（縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加（人数）
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis( goodsFlg ? "販売数" : (posKbn ? "組数・" : "")  + "客数");
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする
    	NumberAxis rangeAxis = (NumberAxis) axis2;
    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 12;
//        int itemSize = saleTimelyItems.size();
//        itemFontSize -= itemSize/3;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        //ｘ軸の名称表示を傾ける
        cAxis.setCategoryLabelPositions(
        CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));

        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}


	/**
	 * 比較表グラフ
	 * @param tmpFolder		［必須］グラフ添付フォルダー名
	 * @param xLabel		［必須］横軸、X軸のラベル
	 * @param salTotal1		［必須］比較1売上高
	 * @param groupCount1	［必須］比較1組数
	 * @param headCount1	［必須］比較1来店人数
	 * @param firstHeadCount1		［必須］比較1新規
	 * @param repeaterHeadCount1	［必須］比較1リピート
	 * @param nominateCount1		［必須］比較1指名数
	 * @param hikakuDate1	［必須］比較1期間
	 * @param salTotal2		［任意］比較2売上高
	 * @param groupCount2	［任意］比較2組数
	 * @param headCount2	［任意］比較2来店人数　nullで比較2項目非表示
	 * @param firstHeadCount2		［任意］比較2新規
	 * @param repeaterHeadCount2	［任意］比較2リピート
	 * @param nominateCount2		［任意］比較2指名数
	 * @param hikakuDate2	［任意］比較2期間
	 * @param salTotal3		［任意］比較3売上高
	 * @param groupCount3	［任意］比較3組数
	 * @param headCount3	［任意］比較3来店人数　nullで比較3項目非表示
	 * @param hikakuDate3	［任意］比較3期間
	 * @param firstHeadCount3		［任意］比較3新規
	 * @param repeaterHeadCount3	［任意］比較3リピート
	 * @param nominateCount3		［任意］比較3指名数
	 * @param salTotal4		［任意］比較4売上高
	 * @param groupCount4	［任意］比較4組数
	 * @param headCount4	［任意］比較4来店人数　nullで比較4項目非表示
	 * @param hikakuDate4	［任意］比較4期間
	 * @param firstHeadCount4		［任意］比較4新規
	 * @param repeaterHeadCount4	［任意］比較4リピート
	 * @param nominateCount4		［任意］比較4指名数
	 * @param salTotal5		［任意］比較5売上高
	 * @param groupCount5	［任意］比較5組数
	 * @param headCount5	［任意］比較5来店人数　nullで比較5項目非表示
	 * @param hikakuDate5	［任意］比較5期間
	 * @param firstHeadCount5		［任意］比較5新規
	 * @param repeaterHeadCount5	［任意］比較5リピート
	 * @param nominateCount5		［任意］比較5指名数
	 * @param hikakuName2	［任意］比較2Ⅹ軸項目名補足
	 * @param hikakuName3	［任意］比較3Ⅹ軸項目名補足
	 * @param hikakuName4	［任意］比較4Ⅹ軸項目名補足
	 * @param hikakuName5	［任意］比較5Ⅹ軸項目名補足
	 * @param hikakuName5	［任意］比較5Ⅹ軸項目名補足
	 * @param posKbn		［必須］POS区分
	 * @throws IOException
	 */
	public String hikakuCreateChartJpeg(
			String xLabel,
			String tmpFolder,
			Long salTotal1,
			Long groupCount1,
			Long headCount1,
			Long firstHeadCount1,
			Long repeaterHeadCount1,
			Long nominateCount1,
			String hikakuDate1,
			Long salTotal2,
			Long groupCount2,
			Long headCount2,
			Long firstHeadCount2,
			Long repeaterHeadCount2,
			Long nominateCount2,
			String hikakuDate2,
			Long salTotal3,
			Long groupCount3,
			Long headCount3,
			Long firstHeadCount3,
			Long repeaterHeadCount3,
			Long nominateCount3,
			String hikakuDate3,
			Long salTotal4,
			Long groupCount4,
			Long headCount4,
			Long firstHeadCount4,
			Long repeaterHeadCount4,
			Long nominateCount4,
			String hikakuDate4,
			Long salTotal5,
			Long groupCount5,
			Long headCount5,
			Long firstHeadCount5,
			Long repeaterHeadCount5,
			Long nominateCount5,
			String hikakuDate5,
			String hikakuName2,
			String hikakuName3,
			String hikakuName4,
			String hikakuName5,
			boolean posKbn) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.hikakuCreateChart(xLabel,
				salTotal1, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, hikakuDate1,
				salTotal2, groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, hikakuDate2,
				salTotal3, groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, hikakuDate3,
				salTotal4, groupCount4, headCount4, firstHeadCount4, repeaterHeadCount4, nominateCount4, hikakuDate4,
				salTotal5, groupCount5, headCount5, firstHeadCount5, repeaterHeadCount5, nominateCount5, hikakuDate5,
				hikakuName2, hikakuName3, hikakuName4, hikakuName5, posKbn);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight, objCri);
        this.chartMapName = "map_price";
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);


		return //this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
	}

	/**
	 * 比較表グラフ
	 */
	public JFreeChart hikakuCreateChart(
			String xLabel,
			Long salTotal1,
			Long groupCount1,
			Long salCnt1,
			Long firstHeadCount1,
			Long repeaterHeadCount1,
			Long nominateCount1,
			String hikakuDate1,
			Long salTotal2,
			Long groupCount2,
			Long salCnt2,
			Long firstHeadCount2,
			Long repeaterHeadCount2,
			Long nominateCount2,
			String hikakuDate2,
			Long salTotal3,
			Long groupCount3,
			Long salCnt3,
			Long firstHeadCount3,
			Long repeaterHeadCount3,
			Long nominateCount3,
			String hikakuDate3,
			Long salTotal4,
			Long groupCount4,
			Long salCnt4,
			Long firstHeadCount4,
			Long repeaterHeadCount4,
			Long nominateCount4,
			String hikakuDate4,
			Long salTotal5,
			Long groupCount5,
			Long salCnt5,
			Long firstHeadCount5,
			Long repeaterHeadCount5,
			Long nominateCount5,
			String hikakuDate5,
			String hikakuName2,
			String hikakuName3,
			String hikakuName4,
			String hikakuName5,
			boolean posKbn
	) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();


		//比較5データセット
		if( null != salCnt5 ){
			values.addValue(salTotal5, "売上高", hikakuName5 + hikakuDate5);	//棒グラフ
			if(posKbn)dataset.addValue(groupCount5, "組数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
			dataset.addValue(salCnt5, "客数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
			dataset.addValue(firstHeadCount5, "新規", hikakuName5 + hikakuDate5 );	//折れ線グラフ
			dataset.addValue(repeaterHeadCount5, "リピート", hikakuName5 + hikakuDate5 );	//折れ線グラフ
			dataset.addValue(nominateCount5, "指名数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
		}

		//比較4データセット
		if( null != salCnt4 ){
			values.addValue(salTotal4, "売上高", hikakuName4 + hikakuDate4);	//棒グラフ
			if(posKbn)dataset.addValue(groupCount4, "組数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
			dataset.addValue(salCnt4, "客数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
			dataset.addValue(firstHeadCount4, "新規", hikakuName4 + hikakuDate4 );	//折れ線グラフ
			dataset.addValue(repeaterHeadCount4, "リピート", hikakuName4 + hikakuDate4 );	//折れ線グラフ
			dataset.addValue(nominateCount4, "指名数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
		}

		//比較3データセット
		if( null != salCnt3 ){
			values.addValue(salTotal3, "売上高", hikakuName3 + hikakuDate3);	//棒グラフ
			if(posKbn)dataset.addValue(groupCount3, "組数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
			dataset.addValue(salCnt3, "客数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
			dataset.addValue(firstHeadCount3, "新規", hikakuName3 + hikakuDate3 );	//折れ線グラフ
			dataset.addValue(repeaterHeadCount3, "リピート", hikakuName3 + hikakuDate3 );	//折れ線グラフ
			dataset.addValue(nominateCount3, "指名数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
		}

		//比較2データセット
		if( null != salCnt2 ){
			values.addValue(salTotal2, "売上高", hikakuName2 + hikakuDate2);	//棒グラフ
			if(posKbn)dataset.addValue(groupCount2, "組数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
			dataset.addValue(salCnt2, "客数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
			dataset.addValue(firstHeadCount2, "新規", hikakuName2 + hikakuDate2 );	//折れ線グラフ
			dataset.addValue(repeaterHeadCount2, "リピート", hikakuName2 + hikakuDate2 );	//折れ線グラフ
			dataset.addValue(nominateCount2, "指名数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
		}

		//比較1（基準）データセット
		values.addValue(salTotal1, "売上高", hikakuDate1);	//棒グラフ
		if(posKbn)dataset.addValue(groupCount1, "組数", hikakuDate1 );	//折れ線グラフ
		dataset.addValue(salCnt1, "客数", hikakuDate1 );	//折れ線グラフ
		dataset.addValue(firstHeadCount1, "新規", hikakuDate1 );	//折れ線グラフ
		dataset.addValue(repeaterHeadCount1, "リピート", hikakuDate1 );	//折れ線グラフ
		dataset.addValue(nominateCount1, "指名数", hikakuDate1 );	//折れ線グラフ

        // 複合グラフの見やすさ考慮し3D解除
        JFreeChart chart = ChartFactory.createBarChart(
        		"",				//タイトル
        		xLabel,     	//categoryAxisLabel（横軸、X軸のラベル）
                "売上高（円）",   //valueAxisLabel  （縦軸、Y軸のラベル）
                values,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        // 追加する折れ線グラフのデータセットを追加
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setDataset(1, dataset);
        plot.mapDatasetToRangeAxis(1, 1);

        // 追加グラフのＹ軸
        ValueAxis axis2 = new NumberAxis( (posKbn ? "組数・" : "") + "客数・新規・リピート・指名数");
        plot.setRangeAxis(1, axis2);
    	// 追加Ｙ軸を整数表示にする
    	NumberAxis rangeAxis = (NumberAxis) axis2;
    	rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        // 追加する折れ線グラフの表示設定
        LineAndShapeRenderer renderer = new LineAndShapeRenderer();
        plot.setRenderer(1, renderer);
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

         //横軸のフォントサイズ固定
        int itemFontSize = 15;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

		return chart;
	}


	/**
	 * @return chartMapTag
	 */
	public String getChartMapTag() {
		return chartMapTag;
	}

	/**
	 * @return chartMapName
	 */
	public String getChartMapName() {
		return chartMapName;
	}

	/**
	 * @param chartHeight 設定する chartHeight
	 */
	public void setChartHeight(int chartHeight) {
		this.chartHeight = chartHeight;
	}

	/**
	 * @param chartWidth 設定する chartWidth
	 */
	public void setChartWidth(int chartWidth) {
		this.chartWidth = chartWidth;
	}

	/**
	 * @return chartHeight
	 */
	public int getChartHeight() {
		return chartHeight;
	}

	/**
	 * @return chartWidth
	 */
	public int getChartWidth() {
		return chartWidth;
	}
}
