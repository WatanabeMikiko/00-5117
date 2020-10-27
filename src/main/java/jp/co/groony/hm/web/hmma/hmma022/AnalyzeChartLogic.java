/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.SalesTrendTotalDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.annotations.CategoryTextAnnotation;
import org.jfree.chart.axis.CategoryAnchor;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.labels.ItemLabelAnchor;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.ValueMarker;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.ui.Layer;
import org.jfree.ui.TextAnchor;


/**
 * 営業分析グラフ作成ロジック
 * @author ootsubo
 *
 */
public class AnalyzeChartLogic extends HmmaLogic {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 分析区分[一人当たり単価]
	 */
	protected final String ANA_KBN_UNIT_PRICE = "1";
	/**
	 * 分析区分[一人当たり注文商品数]
	 */
	protected final String ANA_KBN_ORDER_CNT = "2";
	/**
	 * 分析区分[客席回転数]
	 */
	protected final String ANA_KBN_SEAT_CNT = "3";
	/**
	 * 分析区分[平均入客数]
	 */
	protected final String ANA_KBN_HEAD_COUNT_AVG = "4";
	/**
	 * 分析区分[平均売上高]
	 */
	protected final String ANA_KBN_SALES_TOTAL = "5";
	/**
	 * 分析区分[一組当たり単価]
	 */
	protected final String ANA_KBN_UNIT_PRICE_GROUP = "6";
	/**
	 * 分析区分[一組当たり注文商品数]
	 */
	protected final String ANA_KBN_ORDER_CNT_GROUP = "7";

	/*---新規客---*/
	/**
	 * 分析区分[客数]
	 */
	protected final String ANA_KBN_NEW_HEAD_COUNT = "8";
	/**
	 * 分析区分[売上]
	 */
	protected final String ANA_KBN_NEW_TOTAL = "9";
	/**
	 * 分析区分[単価]
	 */
	protected final String ANA_KBN_NEW_UNIT_TOTAL = "10";
	/**
	 * 分析区分[注文数]
	 */
	protected final String ANA_KBN_NEW_ORDER = "11";

	/*---リピート客---*/
	/**
	 * 分析区分[客数]
	 */
	protected final String ANA_KBN_REPEAT_HEAD_CNT = "12";
	/**
	 * 分析区分[売上]
	 */
	protected final String ANA_KBN_REPEAT_TOTAL = "13";
	/**
	 * 分析区分[単価]
	 */
	protected final String ANA_KBN_REPEAT_UNIT_TOTAL = "14";
	/**
	 * 分析区分[注文数]
	 */
	protected final String ANA_KBN_REPEAT_ORDER_CNT = "15";

	/**
	 * チャートサイズ（横）
	 */
	private int chartWidth = 800;
	/**
	 * チャートサイズ（縦）
	 */
	private int chartHeight = 600;

	/**
	 * 汎用マスタTBL DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 *
	 */
	public PosSystemManageDao posSystemManageDao;
	/**
	 * ツールチップタグ
	 */
	private String chartMapTag;

	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;

	/**
	 * 単純集計のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createSimpleChartJpeg
	( final List<SalesTrendTotalDto> saList, final String title, final String tmpFolder, final String analyzeKbn, final Integer companyCd ,String date,String avgTitle,BigDecimal avg,boolean chartFlg, boolean numberDspFlg,boolean vAxisIntegerFlg) throws IOException {

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		JFreeChart chart = this.createSimpleChart( saList, title, analyzeKbn, companyCd,date,avgTitle,avg,chartFlg,numberDspFlg,vAxisIntegerFlg);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = tmpFolder + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo cri = new ChartRenderingInfo( new StandardEntityCollection() );
        ChartUtilities.saveChartAsJPEG( new File( imgFile ), chart, chartWidth, chartHeight, cri );
        this.chartMapName = "unit_price";
        this.chartMapTag = ChartUtilities.getImageMap( this.chartMapName, cri );

    	return fileName;

	}


	/**
	 * 単純集計のチャート作成
	 *
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createSimpleChart
	( final List<SalesTrendTotalDto> saList, final String title, final String analyzeKbn ,
			Integer companyCd,String date,String avgTitle,BigDecimal avg,boolean chartFlg,boolean numberDspFlg,boolean vAxisIntegerFlg) throws IOException {

        DefaultKeyedValues values = new DefaultKeyedValues();
        String dateStr = null;
        String tagLavel = null;
        for( SalesTrendTotalDto saDto : saList ) {

			dateStr = GrDate.dateToStr( saDto.getOpenDate(), "MM/dd(" + GrDate.getDayOfWeek(saDto.getOpenDate()) + ")");
			BigDecimal data = null;
			if( true == ANA_KBN_UNIT_PRICE.equals( analyzeKbn ) ) {
				tagLavel = "単価";
				data = new BigDecimal(saDto.getSalTotalPerHeadCnt()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_ORDER_CNT.equals( analyzeKbn ) ) {
				tagLavel = "注文商品数";
				data = new BigDecimal(saDto.getSadAmountPerHeadCnt()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_SEAT_CNT.equals( analyzeKbn ) ) {
				tagLavel = "回転数";
				data =  new BigDecimal(saDto.getHeadCntPerSeatCnt()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_HEAD_COUNT_AVG.equals( analyzeKbn ) ) {
				tagLavel = "客数";
				data = new BigDecimal(saDto.getSumSalHeadCount()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_SALES_TOTAL.equals( analyzeKbn ) ) {
				tagLavel = "売上高";
				data = new BigDecimal(saDto.getSumSalTotal()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_UNIT_PRICE_GROUP.equals( analyzeKbn ) ) {
				tagLavel = "単価";
				data = new BigDecimal(saDto.getSalTotalPerGroupCnt()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_ORDER_CNT_GROUP.equals( analyzeKbn ) ) {
				tagLavel = "注文商品数";
				data = new BigDecimal(saDto.getSadAmountPerGroupCnt()).setScale(1,BigDecimal.ROUND_HALF_UP);

				// 文言
			} else if( true == ANA_KBN_NEW_HEAD_COUNT.equals( analyzeKbn ) ) {
				tagLavel = "新規客 - 客数";
				data = new BigDecimal(saDto.getSrFirstHeadCount()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_NEW_TOTAL.equals( analyzeKbn ) ) {
				tagLavel = "新規客 - 売上";
				data = new BigDecimal(saDto.getSrSalFirstTotal()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_NEW_UNIT_TOTAL.equals( analyzeKbn ) ) {
				tagLavel = "新規客 - 単価";
				data = new BigDecimal(saDto.getSrFirstUnitTotal()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_NEW_ORDER.equals( analyzeKbn ) ) {
				tagLavel = "新規客 - 注文数";
				data = new BigDecimal(saDto.getSrFirstAmount()).setScale(1,BigDecimal.ROUND_HALF_UP);

			} else if( true == ANA_KBN_REPEAT_HEAD_CNT.equals( analyzeKbn ) ) {
				tagLavel = "リピート客 - 客数";
				data = new BigDecimal(saDto.getSrRepeaterHeadCount()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_REPEAT_TOTAL.equals( analyzeKbn ) ) {
				tagLavel = "リピート客 - 売上";
				data = new BigDecimal(saDto.getSrSalRepeaterTotal()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_REPEAT_UNIT_TOTAL.equals( analyzeKbn ) ) {
				tagLavel = "リピート客 - 単価";
				data = new BigDecimal(saDto.getSrRepeaterUnitTotal()).setScale(1,BigDecimal.ROUND_HALF_UP);
			} else if( true == ANA_KBN_REPEAT_ORDER_CNT.equals( analyzeKbn ) ) {
				tagLavel = "リピート客 - 注文数";
				data = new BigDecimal(saDto.getSrRepeaterAmount()).setScale(1,BigDecimal.ROUND_HALF_UP);


			}

			values.addValue( dateStr, data );
		}

        final  CategoryDataset categoryData = DatasetUtilities.createCategoryDataset( tagLavel, values );
        JFreeChart chart =null;
        if(chartFlg){
	        // 3D
	        chart = ChartFactory.createBarChart3D(
	        		title,								// タイトル
	                "",     							// categoryAxisLabel（縦軸、Y軸のラベル）
	                "",       							// valueAxisLabel（横軸、X軸のラベル）
	                categoryData,
	                PlotOrientation.VERTICAL,
	                false,	      						// legend
	                true,								// Tooltips
	                false );     						// URLs

        }else {
	        //3D
	        chart = ChartFactory.createLineChart(
	        		title,
	        		"",
	        		"",
	        		categoryData,
	        		PlotOrientation.VERTICAL,
	        		false,
	        		true,
	        		false	);  						// URLs

        }
        chart.getTitle().setFont( new Font( "MSGothic", Font.PLAIN, 18) );
        final CategoryPlot plot = chart.getCategoryPlot();
        final CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        cAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        final ValueAxis vAxis = plot.getRangeAxis();
        if(vAxisIntegerFlg)vAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());//目盛の整数表示
        vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        final CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));
        if(!chartFlg){
        	//レンダラを取得
        	LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();

        	// マーカーの外枠
        	renderer.setDrawOutlines(true);
        	// マーカーの中の色
        	renderer.setUseFillPaint(true);
        	// １つ目の系列の線種。太く。
        	renderer.setSeriesStroke(0, new BasicStroke(3.0f));
        	// １つ目の系列のマーカーの線種。少し太く。
        	renderer.setSeriesOutlineStroke(0, new BasicStroke(2.0f));

        	// １つ目の系列のマーカーの形を指定
        	renderer.setBaseShapesVisible(true);
        	renderer.setSeriesShape(0, new Rectangle2D.Double(-5.0, -5.0, 10.0, 10.0));
		}
        if(avg != null){
        	//平均ラインセット
        	ValueMarker marker = new ValueMarker(avg.setScale(1,BigDecimal.ROUND_HALF_UP).doubleValue() , Color.GREEN,
        			new BasicStroke(1.0f), new Color(200, 200, 255),
        			new BasicStroke(1.0f), 1.0f);
        	plot.addRangeMarker(marker, Layer.BACKGROUND);

        	//平均ライン項目表示
        	CategoryTextAnnotation a = new CategoryTextAnnotation(avgTitle,date ,avg.setScale(1,BigDecimal.ROUND_HALF_UP).doubleValue() );
        	a.setCategoryAnchor(CategoryAnchor.START);
        	a.setFont(new Font("MSGothic", Font.PLAIN, 15));
        	a.setTextAnchor(TextAnchor.BOTTOM_LEFT);
        	plot.addAnnotation(a);
        }
        if( numberDspFlg ){
            //数値表示設定
    	        if( chartFlg ){
    	        	//棒グラフオプション
    	            final BarRenderer renderer = (BarRenderer)plot.getRenderer();
    	            /*グラフ上部に数値の表示*/
    	            // グラフバー上部に数字を出力する方法
    	            renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.PLAIN, 12 ));
    	            renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
    	            renderer.setBaseItemLabelsVisible(true);

    	            /*文字表示位置*/
    	            ItemLabelPosition p2 = new ItemLabelPosition(
    	            		ItemLabelAnchor.OUTSIDE12,				//
    	            		TextAnchor.BASELINE_LEFT,				//
    	            		TextAnchor.BASELINE_LEFT,				//
    	            		0
    	            		);
    	            renderer.setBasePositiveItemLabelPosition(p2);


    	        }else{
    	        	//折れ線グラフオプション
    	            final LineAndShapeRenderer renderer = (LineAndShapeRenderer)plot.getRenderer();
    	            /*グラフ上部に数値の表示*/
    	            // グラフバー上部に数字を出力する方法
    	            renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.PLAIN, 12 ));
    	            renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
    	            renderer.setBaseItemLabelsVisible(true);

    	            /*文字表示位置*/
    	            ItemLabelPosition p2 = new ItemLabelPosition(
    	            		ItemLabelAnchor.OUTSIDE12,				//
    	            		TextAnchor.BASELINE_LEFT,				//
    	            		TextAnchor.BASELINE_LEFT,				//
    	            		0
    	            		);
    	            renderer.setBasePositiveItemLabelPosition(p2);

    	        }
            }

        return chart;
//	        xyChart.getTitle().setFont( new Font( "MSGothic", Font.PLAIN, 18) );
//
//	        final CategoryPlot xyPlot = xyChart.getCategoryPlot();
//	        final CategoryAxis cAxis = xyPlot.getDomainAxis();
//	        cAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
//	        cAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
//	        final ValueAxis vAxis = xyPlot.getRangeAxis();
//	        vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
//	        vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
//	        final CategoryAxis domainAxis = xyPlot.getDomainAxis();
//	        domainAxis.setCategoryLabelPositions(
//	        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));
//	      	//レンダラを取得
//	        LineAndShapeRenderer renderer = (LineAndShapeRenderer) xyPlot.getRenderer();
//
//	        // マーカーの外枠
//	        renderer.setDrawOutlines(true);
//	        // マーカーの中の色
//	        renderer.setUseFillPaint(true);
//	        // １つ目の系列の線種。太く。
//	        renderer.setSeriesStroke(0, new BasicStroke(3.0f));
//	        // １つ目の系列のマーカーの線種。少し太く。
//	        renderer.setSeriesOutlineStroke(0, new BasicStroke(2.0f));
//
//
//	    	// １つ目の系列のマーカーの形を指定
//	        renderer.setShapesVisible(true);
//	    	renderer.setSeriesShape(0, new Rectangle2D.Double(-5.0, -5.0, 10.0, 10.0));
//	        if(avg != null){
//	        	//平均ラインセット
//		        ValueMarker marker = new ValueMarker(avg.doubleValue() , new Color(200, 200, 255),
//		                new BasicStroke(1.0f), new Color(200, 200, 255),
//		                new BasicStroke(1.0f), 1.0f);
//		        xyPlot.addRangeMarker(marker, Layer.BACKGROUND);
//
//		        //平均ライン項目表示
//		        CategoryTextAnnotation a = new CategoryTextAnnotation(avgTitle,date ,avg.doubleValue() );
//		        a.setCategoryAnchor(CategoryAnchor.START);
//		        a.setFont(new Font("MSGothic", Font.PLAIN, 15));
//		        a.setTextAnchor(TextAnchor.BOTTOM_LEFT);
//		        xyPlot.addAnnotation(a);
//	        }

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
