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
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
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
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.ValueMarker;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.ui.Layer;
import org.jfree.ui.TextAnchor;



/**
 * 天候分析　　グラフ
 * @author matuda
 *
 */
public class Hmma02204GraphLogic extends Hmma022Logic {

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * DAO
	 */
	public SalesCustomerDao salesCustomerDao;

	/**
	 * 商品Dao
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品グループDao
	 * @author shimajiri;2010/10/14
	 */
	public GoodsGroupDao goodsGroupDao;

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
	 * 時間帯をString 変換
	 * @return　String hh24で返す
	 */
	private String timelyStr( Integer timely ){

		//null処理
		if( null == timely ) return null;

		//時間帯String生成
		if( timely <= 9 ){
			return "0" + Integer.toString(timely);
		}else{
			return Integer.toString(timely);
		}
	}


	/**
	 * 時間帯データ取得
	 * @param page
	 */
	public void dataSet( final Hmma02204GraphPage page ){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		//商品別販売数取得
		List<GoodsDto> goodsLis =
			this.goodsDao.selectByGgrpNameCut(
					page.getHansokuUserDto().getCompanyCd(),
					officeCd,
					page.schGoodsGroup,
					page.cutGdsGoodsNameSize );
		if( GrStr.isBlank( page.schGoodsGroup ) || HmConst.GOSGROUP_OLD_VALUE.equals( page.schGoodsGroup ) ){
			//過去の商品リスト取得(全グループOR過去の商品選択)
			goodsLis.addAll(this.goodsDao.selectByGgrpNameCutByOld(page.getHansokuUserDto().getCompanyCd(), officeCd ,page.cutGdsGoodsNameSize));
		}
		//データリストの追加
		page.salGoodsItems = new ArrayList<SalesCustomerDto>();
		//合計
		Long max = 0L;
		SalesCustomerDto dto;
		//商品毎に時間帯販売数取得
		Integer cnt = 1;
		for( GoodsDto goodsDto : goodsLis ){
			if( null == page.timely ){
				dto = this.salesCustomerDao.selectAmountByAllTimely( page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather, goodsDto.getGdsGoodsId() + " " + goodsDto.getGdsGoodsName(), goodsDto.getGdsCutGoodsNameDsp(), goodsDto.getGdsGoodsId(), "個", "個" );
				//商品毎の時間帯別販売個数セット
				page.salGoodsItems.add(dto);
				//合計に加算
				max += dto.getKbnTotal();
			}else{
				dto = this.salesCustomerDao.selectAmountByTimely( page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather,  goodsDto.getGdsGoodsId() + " " + goodsDto.getGdsGoodsName(), goodsDto.getGdsCutGoodsNameDsp(), goodsDto.getGdsGoodsId(), "個", "個", this.timelyStr( page.timely ));
				//商品毎の時間帯別販売個数セット
				page.salGoodsItems.add( dto );
				//合計に加算
				max += dto.getKbnTotal();
			}
			cnt++;
		}

		if( null != goodsLis  ){
			//平均値取得　合計/商品数
			page.ave = new BigDecimal(max).divide(new BigDecimal(goodsLis.size()),1,BigDecimal.ROUND_HALF_UP);
			//平均値表示位置
			page.aveDspColumn = goodsLis.get(0).getGdsGoodsName();
		}
	}


	/**
	 * チャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createSimpleChartJpeg
	( final List<SalesCustomerDto> adList, final String title, final String tmpFolder, final Integer companyCd ,boolean chartFlg, BigDecimal ave, String aveDspColumn) throws IOException {

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		JFreeChart chart = this.createSimpleChart( adList, title, companyCd, chartFlg, ave, aveDspColumn);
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
	 * 集計のチャート作成
	 *
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createSimpleChart
	( final List<SalesCustomerDto> list, final String title, Integer companyCd,boolean chartFlg, BigDecimal ave, String aveDspColumn) throws IOException {

        DefaultKeyedValues values = new DefaultKeyedValues();
        for( SalesCustomerDto dto : list ) {
			values.addValue( dto.getKbnName(), dto.getKbnTotal() );
		}

        final  CategoryDataset categoryData = DatasetUtilities.createCategoryDataset( "販売個数", values );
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
	        chart = ChartFactory.createLineChart3D(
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

        if(ave != null){
        	//平均ラインセット
        	ValueMarker marker = new ValueMarker(ave.doubleValue() , new Color(200, 200, 255),
        			new BasicStroke(1.0f), new Color(200, 200, 255),
        			new BasicStroke(1.0f), 1.0f);
        	plot.addRangeMarker(marker, Layer.BACKGROUND);

        	//平均ライン項目表示
        	CategoryTextAnnotation a = new CategoryTextAnnotation( "期間内平均" + ave.doubleValue()+"個",aveDspColumn ,ave.doubleValue() );
        	a.setCategoryAnchor(CategoryAnchor.START);
        	a.setFont(new Font("MSGothic", Font.PLAIN, 15));
        	a.setTextAnchor(TextAnchor.BOTTOM_LEFT);
        	plot.addAnnotation(a);
        }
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
