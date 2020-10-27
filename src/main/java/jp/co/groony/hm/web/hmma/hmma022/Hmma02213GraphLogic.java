/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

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
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.TextAnchor;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * クーポン別利用率 グラフ
 * @author shirokawa
 *
 */
public class Hmma02213GraphLogic extends Hmma022Logic {

	/**
	 * 発行クーポン一覧　区分別値 DAO
	 */
	public CouponListValueDao couponListValueDao;

	/**
	 * 発行クーポン一覧 DAO
	 */
	public CouponListDao couponListDao;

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
	 * 消費者種別別発行数利用数利用率のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createChartJpegConsumer(final String tmpFolder, final List<CouponListDto> clList, final List<CouponListValueDto> clvList, final String consumerName) throws IOException {

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		//------------------------------------------------------

		//％用フォーマット
		DecimalFormat df = new DecimalFormat("0.#%");

		DefaultCategoryDataset values = new DefaultCategoryDataset();
		int clCnt = 1;

		List<CategoryTextAnnotation> ctaList = new ArrayList<CategoryTextAnnotation>();

		//最大値
		int maxValue = 0;

		for(CouponListDto clDto : (List<CouponListDto>) clList){

			//タイトルの設定
			String couponName;
			if(clDto.getPctCouponKbn().equals(HmConst.MC_COUPON_KBN_MANUAL)){
				couponName = clCnt + "." + clDto.getPctTitle();
			}else{
				couponName = clCnt + ".自動クーポン";
			}

			//該当する消費者種別・クーポンの使用回数を内容の値に加算する
			int pCoupon = 0;
			int uCoupon = 0;
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

				if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto)){
					pCoupon += clvDto.getClvValue1();
					uCoupon += clvDto.getClvValue2();
				}

			}

			values.addValue(pCoupon, "発行数", couponName );
			values.addValue(uCoupon, "利用数", couponName );

			//最大値設定
			if(pCoupon > maxValue)maxValue = pCoupon;
			if(uCoupon > maxValue)maxValue = uCoupon;

			//発行数と利用数の大きいほうの値を設定
			int max;
			if(pCoupon < uCoupon){
				max = uCoupon;
			}else{
				max = pCoupon;
			}

			if(pCoupon != 0){
				ctaList.add(new CategoryTextAnnotation(df.format(Integer.valueOf(uCoupon).floatValue()/Integer.valueOf(pCoupon).floatValue()),couponName,Double.valueOf(max) ));
			}else if(uCoupon == 0){
				ctaList.add(new CategoryTextAnnotation("0%",couponName,Double.valueOf(max) ) );
			}else{
				ctaList.add(new CategoryTextAnnotation("発行無し",couponName,Double.valueOf(max) ) );
			}

			clCnt++;
		}

		//利用率表示位置の追加分と表の縦軸の表示量を設定
		Double ctaAdd = Double.valueOf(maxValue) * 0.07D;
		Double valueRange = Double.valueOf(maxValue) * 1.2D;

        JFreeChart chart = ChartFactory.createBarChart(
        		"消費者種別別利用率（" + consumerName + "）　グラフ",
	        	"クーポン",
	        	"発行数・利用数",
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

        vAxis.setRange(0,valueRange);


        final CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));

        //数値表示設定
        //棒グラフオプション
        final BarRenderer renderer = (BarRenderer)plot.getRenderer();
        /*グラフ上部に数値の表示*/
        //グラフバー上部に数字を出力する方法
        renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ));
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setBaseItemLabelsVisible(true);

        /*文字表示位置*/
        ItemLabelPosition p2 = new ItemLabelPosition(ItemLabelAnchor.OUTSIDE12,TextAnchor.BASELINE_LEFT,TextAnchor.BASELINE_LEFT,0);
        renderer.setBasePositiveItemLabelPosition(p2);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

    	//利用率表示
        for(CategoryTextAnnotation cta : ctaList){

        	cta.setValue(cta.getValue() + ctaAdd);

        	cta.setCategoryAnchor(CategoryAnchor.MIDDLE);
        	cta.setFont(new Font("MSGothic", Font.PLAIN, 10));
        	cta.setTextAnchor(TextAnchor.BOTTOM_CENTER/*TextAnchor.BASELINE_CENTER*/);

        	plot.addAnnotation(cta);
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
	 * クーポン別発行数利用数利用率のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createChartJpegCoupon(final String tmpFolder, final List<ConsumerKbnDto> hmList, final List<CouponListValueDto> clvList, final String couponName, final String couponTitle) throws IOException {

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		//------------------------------------------------------

		//％用フォーマット
		DecimalFormat df = new DecimalFormat("0.#%");

		DefaultCategoryDataset values = new DefaultCategoryDataset();

		List<CategoryTextAnnotation> ctaList = new ArrayList<CategoryTextAnnotation>();

		//最大値
		int maxValue = 0;

		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){

			//タイトルの設定
			String consumerName = hmDto.getItemName();

			//該当する消費者種別・クーポンの使用回数を内容の値に加算する
			int pCoupon = 0;
			int uCoupon = 0;
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

				if(this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(), hmDto.getItemCd())){
					pCoupon += clvDto.getClvValue1();
					uCoupon += clvDto.getClvValue2();
				}
			}

			values.addValue(pCoupon, "発行数", consumerName );
			values.addValue(uCoupon, "利用数", consumerName );

			//最大値設定
			if(pCoupon > maxValue)maxValue = pCoupon;
			if(uCoupon > maxValue)maxValue = uCoupon;

			//発行数と利用数の大きいほうの値を設定
			int max;
			if(pCoupon < uCoupon){
				max = uCoupon;
			}else{
				max = pCoupon;
			}

			if(pCoupon != 0){
				ctaList.add(new CategoryTextAnnotation(df.format(Integer.valueOf(uCoupon).floatValue()/Integer.valueOf(pCoupon).floatValue()),consumerName,Double.valueOf(max) ) );
			}else if(uCoupon == 0){
				ctaList.add(new CategoryTextAnnotation("0%",consumerName,Double.valueOf(max) ) );
			}else{
				ctaList.add(new CategoryTextAnnotation("発行無し",consumerName,Double.valueOf(max) ) );
			}
		}

		//利用率表示位置の追加分と表の縦軸の表示量を設定
		Double ctaAdd = Double.valueOf(maxValue) * 0.07D;
		Double valueRange = Double.valueOf(maxValue) * 1.2D;

        JFreeChart chart = ChartFactory.createBarChart(
        		"クーポン別利用率（" + couponTitle + "）　グラフ",
	        	"消費者種別",
	        	"発行数・利用数",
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

        vAxis.setRange(0,valueRange);

        final CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));

        //数値表示設定
        //棒グラフオプション
        final BarRenderer renderer = (BarRenderer)plot.getRenderer();
        /*グラフ上部に数値の表示*/
        //グラフバー上部に数字を出力する方法
        renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ));
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setBaseItemLabelsVisible(true);

        /*文字表示位置*/
        ItemLabelPosition p2 = new ItemLabelPosition(ItemLabelAnchor.OUTSIDE12,TextAnchor.BASELINE_LEFT,TextAnchor.BASELINE_LEFT,0);
        renderer.setBasePositiveItemLabelPosition(p2);

        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        legend.setPosition(RectangleEdge.BOTTOM);

    	//利用率表示
        for(CategoryTextAnnotation cta : ctaList){

        	cta.setValue(cta.getValue() + ctaAdd);

        	cta.setCategoryAnchor(CategoryAnchor.MIDDLE);
        	cta.setFont(new Font("MSGothic", Font.PLAIN, 10));
        	cta.setTextAnchor(TextAnchor.BASELINE_CENTER);

        	plot.addAnnotation(cta);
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
	 * 消費者種別別　クーポン発行数・使用数取得
	 */
	public List<CouponListValueDto> selectConsumerKbnCountConsumer(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo, final String consumerKbn){

		this.validata(staTime, endTime);

		if("99".equals(consumerKbn)){
			//合計
			return this.couponListValueDao.selectConsumerKbnCount(companyCd, staTime, endTime, schTenpoGroupNo, false, null, null);
		}else{
			//合計以外
			return this.couponListValueDao.selectConsumerKbnCount(companyCd, staTime, endTime, schTenpoGroupNo, true, consumerKbn, null);
		}

	}

	/**
	 * クーポン別　クーポン発行数・使用数取得
	 */
	public List<CouponListValueDto> selectConsumerKbnCountCoupon(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo, final String couponNo){

		this.validata(staTime, endTime);

		String[] couponNoSplit = couponNo.split("-");

		if(couponNoSplit[1].equals("SUM") && couponNoSplit[2].equals("SUM") && couponNoSplit[3].equals("SUM")){
			//合計
			return this.couponListValueDao.selectConsumerKbnCount(companyCd, staTime, endTime, schTenpoGroupNo, false, null, null);
		}else{
			//合計以外
			CouponListDto clDto = this.couponListDao.selectById(Integer.valueOf(couponNoSplit[0]), Integer.valueOf(couponNoSplit[1]), couponNoSplit[2], Integer.valueOf(couponNoSplit[3]));
			return this.couponListValueDao.selectConsumerKbnCount(companyCd,staTime,endTime,schTenpoGroupNo, false, null, clDto);
		}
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
