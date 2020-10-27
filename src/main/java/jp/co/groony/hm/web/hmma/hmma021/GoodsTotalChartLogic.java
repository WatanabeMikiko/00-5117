/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.awt.Font;
import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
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


/**
 * 売上集計ロジック
 * @author matuda
 */
public class GoodsTotalChartLogic extends Hmma021Logic {

	/**
	 * チャートサイズ（横）
	 */
	private int chartWidth = 800;
	/**
	 * チャートサイズ（縦）
	 */
	private int chartHeight = 600;

	/**
	 * ツールチップタグ
	 */
	private String chartMapTag;

	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;


	/**
	 * 比較表グラフ
	 * @param tmpFolder		［必須］グラフ添付フォルダー名
	 * @param xLabel		［必須］横軸、X軸のラベル
	 * @param salTotal1		［必須］比較1売上
	 * @param salCnt1		［必須］比較1売上数
	 * @param hikakuDate1	［必須］比較1期間
	 * @param salTotal2		［任意］比較2売上
	 * @param salCnt2		［任意］比較2売上数　nullで比較2項目非表示
	 * @param hikakuDate2	［任意］比較2期間
	 * @param salTotal3		［任意］比較3売上
	 * @param salCnt3		［任意］比較3売上数　nullで比較3項目非表示
	 * @param hikakuDate3	［任意］比較3期間
	 * @param salTotal4		［任意］比較4売上
	 * @param salCnt4		［任意］比較4売上数　nullで比較4項目非表示
	 * @param hikakuDate4	［任意］比較4期間
	 * @param salTotal5		［任意］比較5売上
	 * @param salCnt5		［任意］比較5売上数　nullで比較5項目非表示
	 * @param hikakuDate5	［任意］比較5期間
	 * @param hikakuName2	［任意］比較2Ⅹ軸項目名補足
	 * @param hikakuName3	［任意］比較3Ⅹ軸項目名補足
	 * @param hikakuName4	［任意］比較4Ⅹ軸項目名補足
	 * @param hikakuName5	［任意］比較5Ⅹ軸項目名補足
	 * @param goodsFlg		［必須］商品別売上集計の場合tureで販売数を出力、falseで人数を出力　
	 * @param isZeinuki		［必須］税抜フラグ　
	 * @throws IOException
	 */
	public String goodsCreateChartJpeg(
			String xLabel,
			String tmpFolder,
			Long salTotal1,
			Long salCnt1,
			String hikakuDate1,
			Long salTotal2,
			Long salCnt2,
			String hikakuDate2,
			Long salTotal3,
			Long salCnt3,
			String hikakuDate3,
			Long salTotal4,
			Long salCnt4,
			String hikakuDate4,
			Long salTotal5,
			Long salCnt5,
			String hikakuDate5,
			String hikakuName2,
			String hikakuName3,
			String hikakuName4,
			String hikakuName5,
			boolean goodsFlg,
			boolean isZeinuki ) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		JFreeChart chart = this.goodsCreateChart( xLabel, salTotal1, salCnt1, hikakuDate1, salTotal2, salCnt2, hikakuDate2, salTotal3, salCnt3, hikakuDate3, salTotal4, salCnt4, hikakuDate4, salTotal5, salCnt5, hikakuDate5, hikakuName2, hikakuName3, hikakuName4, hikakuName5, goodsFlg, isZeinuki);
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
	public JFreeChart goodsCreateChart(
			String xLabel,
			Long salTotal1,
			Long salCnt1,
			String hikakuDate1,
			Long salTotal2,
			Long salCnt2,
			String hikakuDate2,
			Long salTotal3,
			Long salCnt3,
			String hikakuDate3,
			Long salTotal4,
			Long salCnt4,
			String hikakuDate4,
			Long salTotal5,
			Long salCnt5,
			String hikakuDate5,
			String hikakuName2,
			String hikakuName3,
			String hikakuName4,
			String hikakuName5,
			boolean goodsFlg,
			boolean isZeinuki

	) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();


		//比較5データセット
		if( null != salCnt5 ){
			values.addValue(salTotal5, "売上高", hikakuName5 + hikakuDate5);	//棒グラフ
			dataset.addValue(salCnt5, goodsFlg ? " 販売数" : "人数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
		}

		//比較4データセット
		if( null != salCnt4 ){
			values.addValue(salTotal4, "売上高", hikakuName4 + hikakuDate4);	//棒グラフ
			dataset.addValue(salCnt4, goodsFlg ? " 販売数" : "人数", hikakuName4 + hikakuDate4);	//折れ線グラフ
		}

		//比較3データセット
		if( null != salCnt3 ){
			values.addValue(salTotal3, "売上高", hikakuName3 + hikakuDate3);	//棒グラフ
			dataset.addValue(salCnt3, goodsFlg ? " 販売数" : "人数", hikakuName3 + hikakuDate3);	//折れ線グラフ
		}

		//比較2データセット
		if( null != salCnt2 ){
			values.addValue(salTotal2, "売上高", hikakuName2 + hikakuDate2);	//棒グラフ
			dataset.addValue(salCnt2, goodsFlg ? " 販売数" : "人数", hikakuName2 + hikakuDate2);	//折れ線グラフ
		}

		//比較1（基準）データセット
		values.addValue(salTotal1, "売上高", hikakuDate1);	//棒グラフ
		dataset.addValue(salCnt1, goodsFlg ? " 販売数" : "人数", hikakuDate1);	//折れ線グラフ

        // 複合グラフの見やすさ考慮し3D解除
        JFreeChart chart = ChartFactory.createBarChart(
        		"",				//タイトル
        		xLabel,     	//categoryAxisLabel（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",   //valueAxisLabel  （縦軸、Y軸のラベル）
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
        ValueAxis axis2 = new NumberAxis(goodsFlg ? " 販売数" : "人数");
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
	 * 比較表グラフ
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
			Long salCnt1,
			Long salCnt2,
			Long salCnt3,
			Long salCnt4,
			Long salCnt5,
			boolean goodsFlg,
			boolean tantouFlg,
			boolean posKbn,
			boolean isZeinuki
			) throws IOException {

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
				hikakuName2, hikakuName3, hikakuName4, hikakuName5,
				salCnt1, salCnt2, salCnt3, salCnt4, salCnt5,
				goodsFlg, tantouFlg, posKbn, isZeinuki);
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
			Long salCnt1,
			Long salCnt2,
			Long salCnt3,
			Long salCnt4,
			Long salCnt5,
			boolean goodsFlg,
			boolean tantouFlg,
			boolean posKbn,
			boolean isZeinuki

	) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();

		//比較5データセット
		if( null != headCount5 || null != salCnt5 ){
			values.addValue(salTotal5, "売上高", hikakuName5 + hikakuDate5);	//棒グラフ
			if( goodsFlg ){
				dataset.addValue(salCnt5, "販売数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
			}else{
				if (posKbn) dataset.addValue(groupCount5, "組数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
				dataset.addValue(headCount5, "客数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
				if(tantouFlg){
					dataset.addValue(firstHeadCount5, "新規", hikakuName5 + hikakuDate5 );	//折れ線グラフ
					dataset.addValue(repeaterHeadCount5, "リピート", hikakuName5 + hikakuDate5 );	//折れ線グラフ
					dataset.addValue(nominateCount5, "指名数", hikakuName5 + hikakuDate5 );	//折れ線グラフ
				}
			}
		}

		//比較4データセット
		if( null != headCount4 || null != salCnt4 ){
			values.addValue(salTotal4, "売上高", hikakuName4 + hikakuDate4);	//棒グラフ
			if( goodsFlg ){
				dataset.addValue(salCnt4, "販売数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
			}else{
				if (posKbn) dataset.addValue(groupCount4, "組数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
				dataset.addValue(headCount4, "客数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
				if(tantouFlg){
					dataset.addValue(firstHeadCount4, "新規", hikakuName4 + hikakuDate4 );	//折れ線グラフ
					dataset.addValue(repeaterHeadCount4, "リピート", hikakuName4 + hikakuDate4 );	//折れ線グラフ
					dataset.addValue(nominateCount4, "指名数", hikakuName4 + hikakuDate4 );	//折れ線グラフ
				}
			}
		}

		//比較3データセット
		if( null != headCount3 || null != salCnt3 ){
			values.addValue(salTotal3, "売上高", hikakuName3 + hikakuDate3);	//棒グラフ
			if( goodsFlg ){
				dataset.addValue(salCnt3, "販売数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
			}else{
				if (posKbn) dataset.addValue(groupCount3, "組数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
				dataset.addValue(headCount3, "客数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
				if(tantouFlg){
					dataset.addValue(firstHeadCount3, "新規", hikakuName3 + hikakuDate3 );	//折れ線グラフ
					dataset.addValue(repeaterHeadCount3, "リピート", hikakuName3 + hikakuDate3 );	//折れ線グラフ
					dataset.addValue(nominateCount3, "指名数", hikakuName3 + hikakuDate3 );	//折れ線グラフ
				}
			}
		}

		//比較2データセット
		if( null != headCount2 || null != salCnt2 ){
			values.addValue(salTotal2, "売上高", hikakuName2 + hikakuDate2);	//棒グラフ
			if( goodsFlg ){
				dataset.addValue(salCnt2, "販売数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
			}else{
				if (posKbn) dataset.addValue(groupCount2, "組数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
				dataset.addValue(headCount2, "客数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
				if(tantouFlg){
					dataset.addValue(firstHeadCount2, "新規", hikakuName2 + hikakuDate2 );	//折れ線グラフ
					dataset.addValue(repeaterHeadCount2, "リピート", hikakuName2 + hikakuDate2 );	//折れ線グラフ
					dataset.addValue(nominateCount2, "指名数", hikakuName2 + hikakuDate2 );	//折れ線グラフ
				}
			}
		}

		//比較1（基準）データセット
		values.addValue(salTotal1, "売上高", hikakuDate1);	//棒グラフ
		if( goodsFlg ){
			dataset.addValue(salCnt1, "販売数", hikakuDate1 );	//折れ線グラフ
		}else{
			if (posKbn) dataset.addValue(groupCount1, "組数", hikakuDate1 );	//折れ線グラフ
			dataset.addValue(headCount1, "客数", hikakuDate1 );	//折れ線グラフ
			if(tantouFlg){
				dataset.addValue(firstHeadCount1, "新規", hikakuDate1 );	//折れ線グラフ
				dataset.addValue(repeaterHeadCount1, "リピート", hikakuDate1 );	//折れ線グラフ
				dataset.addValue(nominateCount1, "指名数", hikakuDate1 );	//折れ線グラフ
			}
		}

        // 複合グラフの見やすさ考慮し3D解除
        JFreeChart chart = ChartFactory.createBarChart(
        		"",				//タイトル
        		xLabel,     	//categoryAxisLabel（横軸、X軸のラベル）
                "売上高（円（" + (isZeinuki ? "税抜" : "税込") + "））",   //valueAxisLabel  （縦軸、Y軸のラベル）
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
        ValueAxis axis2 = new NumberAxis( goodsFlg ? "販売数" : (posKbn ? "組数・" : "") + "客数");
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
