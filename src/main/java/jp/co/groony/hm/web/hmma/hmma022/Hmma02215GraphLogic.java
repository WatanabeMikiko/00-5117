/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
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
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.TextAnchor;

/**
 * クーポン別利用時間帯 グラフ
 * @author shirokawa
 *
 */
public class Hmma02215GraphLogic extends Hmma022Logic {
	
	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;
	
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
	 * クーポン別利用時間帯のチャート画像作成
	 * 
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createChartJpeg	(final String tmpFolder, final List<CouponListDto> clList, final List<Integer> timeList, final List<CouponListValueDto> clvList, boolean numberDspFlg) throws IOException {
		
		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		//------------------------------------------------------
		
		//時間帯変換用フォーマット
		DecimalFormat df = new DecimalFormat("00");
		
		DefaultCategoryDataset values = new DefaultCategoryDataset();
		int clCnt = 1;
		for(CouponListDto clDto : (List<CouponListDto>) clList){
			
			//タイトルの設定
			String couponName;
			if(clDto.getPctCouponKbn().equals(HmConst.MC_COUPON_KBN_MANUAL)){
				couponName = clCnt + "." + clDto.getPctTitle();
			}else{
				couponName = clCnt + ".自動クーポン";
			}
			
			for(Integer time : (List<Integer>) timeList){
				//該当する消費者種別・クーポンの使用回数を内容の値に加算する
				int cnt = 0;
				for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){
					
					if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto) &&
							this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(),df.format(time)))
					{
						cnt += clvDto.getClvValue1();
					}
				}
				values.addValue(cnt, couponName, Integer.toString(time) + "時台");
				
			}
			clCnt++;
		}
		
        JFreeChart chart = ChartFactory.createLineChart(
        		"クーポン別利用時間帯",
	        	"時間帯",
	        	"利用数",
	        	values,
	        	PlotOrientation.VERTICAL,
	        	false,
	        	true,
	        	false	);  						// URLs
	
        chart.getTitle().setFont( new Font( "MSGothic", Font.PLAIN, 18) ); 
        final CategoryPlot plot = chart.getCategoryPlot(); 
        final CategoryAxis cAxis = plot.getDomainAxis(); 
        cAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) ); 
        cAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) ); 
        final ValueAxis vAxis = plot.getRangeAxis(); 
        vAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());//目盛の整数表示
        vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) ); 
        vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) ); 
        final CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));
        
        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

        //レンダラを取得
        LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
	       	
        // マーカーの外枠
        renderer.setDrawOutlines(true);
        // マーカーの中の色
        renderer.setUseFillPaint(true);
        // マーカーの形を指定
        renderer.setBaseShapesVisible(true);
        
        for(int i=0 ; i < clList.size() ; i++){
            //i番目の系列の線種。太く。
            renderer.setSeriesStroke(i, new BasicStroke(3.0f));
            //i番目の系列のマーカーの線種。少し太く。
            renderer.setSeriesOutlineStroke(i, new BasicStroke(2.0f));
            //i番目の系列のマーカーの形を指定
            renderer.setSeriesShape(i, new Rectangle2D.Double(-5.0, -5.0, 10.0, 10.0));
        }
        
        if( numberDspFlg ){
        	/*グラフ上部に数値の表示*/
        	// グラフバー上部に数字を出力する方法
        	renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.PLAIN, 12 ));
        	renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        	renderer.setBaseItemLabelsVisible(true);
        	/*文字表示位置*/
        	ItemLabelPosition p2 = new ItemLabelPosition(
        			ItemLabelAnchor.OUTSIDE12,
        			TextAnchor.BASELINE_LEFT,
        			TextAnchor.BASELINE_LEFT,
        			0
        			);
        	renderer.setBasePositiveItemLabelPosition(p2);
        }

		
		//-------------------------------------------------------
		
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
