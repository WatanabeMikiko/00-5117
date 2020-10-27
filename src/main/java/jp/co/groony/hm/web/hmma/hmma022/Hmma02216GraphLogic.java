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
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.ui.TextAnchor;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * クーポン別返信期間 グラフ
 * @author shirokawa
 *
 */
public class Hmma02216GraphLogic extends Hmma022Logic {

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
	 * 消費者種別別返信期間のチャート画像作成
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

		//小数点の数値用フォーマット
		DecimalFormat df = new DecimalFormat("0.#");

		DefaultKeyedValues values = new DefaultKeyedValues();
		int clCnt = 1;

		List<CategoryTextAnnotation> ctaList = new ArrayList<CategoryTextAnnotation>();

		for(CouponListDto clDto : (List<CouponListDto>) clList){

			//タイトルの設定
			String couponName;
			if(clDto.getPctCouponKbn().equals(HmConst.MC_COUPON_KBN_MANUAL)){
				couponName = clCnt + "." + clDto.getPctTitle();
			}else{
				couponName = clCnt + ".自動クーポン";
			}

			//該当する消費者種別・クーポンの使用回数を内容の値に加算する
			int cnt = 0;
			int sum = 0;
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

				if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto))
					{
						cnt += clvDto.getClvValue1();
						sum += clvDto.getClvValue2();
					}
			}

			if(cnt != 0){
				double avg = Double.valueOf(df.format(Integer.valueOf(sum).floatValue() / Integer.valueOf(cnt).floatValue()));

				values.addValue(couponName, avg);

				ctaList.add(new CategoryTextAnnotation(df.format(avg) + "日",couponName,avg ) );
			}else{

				values.addValue(couponName, 0);

				ctaList.add(new CategoryTextAnnotation("利用なし",couponName,0 ) );
			}

			clCnt++;
		}

		final  CategoryDataset categoryData = DatasetUtilities.createCategoryDataset( "返信期間", values );

        JFreeChart chart = ChartFactory.createBarChart(
        		"消費者種別別返信期間（" + consumerName + "）　グラフ",
	        	"クーポン",
	        	"返信期間",
	        	categoryData,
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
        vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        final CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));

        //凡例セット
        //LegendTitle legend = new LegendTitle(chart.getPlot());
        //chart.addLegend(legend);
        //凡例書式
        //legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        //legend.setPosition(RectangleEdge.BOTTOM);

    	//返信期間日数表示
        for(CategoryTextAnnotation cta : ctaList){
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
	 * クーポン別返信期間のチャート画像作成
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

		//小数点の数値用フォーマット
		DecimalFormat df = new DecimalFormat("0.#");

		DefaultKeyedValues values = new DefaultKeyedValues();

		List<CategoryTextAnnotation> ctaList = new ArrayList<CategoryTextAnnotation>();

		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){

			//タイトルの設定
			String consumerName = hmDto.getItemName();

			//該当する消費者種別・クーポンの使用回数を内容の値に加算する
			int cnt = 0;
			int sum = 0;
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

				if(this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(), hmDto.getItemCd())){
					cnt += clvDto.getClvValue1();
					sum += clvDto.getClvValue2();
				}
			}

			if(cnt != 0){
				double avg = Double.valueOf(df.format(Integer.valueOf(sum).floatValue() / Integer.valueOf(cnt).floatValue()));

				values.addValue(consumerName, avg);

				ctaList.add(new CategoryTextAnnotation(df.format(avg) + "日",consumerName,avg ) );
			}else{

				values.addValue(consumerName, 0);

				ctaList.add(new CategoryTextAnnotation("利用なし",consumerName,0 ) );
			}

		}

		final  CategoryDataset categoryData = DatasetUtilities.createCategoryDataset( "返信期間", values );

        JFreeChart chart = ChartFactory.createBarChart(
        		"クーポン別返信期間（" + couponTitle + "）　グラフ",
	        	"消費者種別",
	        	"返信期間",
	        	categoryData,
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
        vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
        final CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));

        //凡例セット
        //LegendTitle legend = new LegendTitle(chart.getPlot());
        //chart.addLegend(legend);
        //凡例書式
        //legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
        //legend.setPosition(RectangleEdge.BOTTOM);

    	//返信期間日数表示
        for(CategoryTextAnnotation cta : ctaList){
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
	public List<CouponListValueDto> selectConsumerKbnReturnConsumer(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo, final String consumerKbn){

		this.validata(staTime, endTime);

		if("99".equals(consumerKbn)){
			//返信期間平均
			return this.couponListValueDao.selectConsumerKbnReturn(companyCd,staTime,endTime, schTenpoGroupNo, false, null, null);
		}else{
			//返信期間平均以外
			return this.couponListValueDao.selectConsumerKbnReturn(companyCd,staTime,endTime, schTenpoGroupNo, true, consumerKbn, null);
		}



	}

	/**
	 * クーポン別　クーポン発行数・使用数取得
	 */
	public List<CouponListValueDto> selectConsumerKbnReturnCoupon(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo, final String couponNo){

		this.validata(staTime, endTime);

		String[] couponNoSplit = couponNo.split("-");

		if(couponNoSplit[1].equals("AVG") && couponNoSplit[2].equals("AVG") && couponNoSplit[3].equals("AVG")){
			//合計
			return this.couponListValueDao.selectConsumerKbnReturn(companyCd,staTime,endTime, schTenpoGroupNo, false, null, null);
		}else{
			//合計以外
			CouponListDto clDto = this.couponListDao.selectById(Integer.valueOf(couponNoSplit[0]), Integer.valueOf(couponNoSplit[1]), couponNoSplit[2], Integer.valueOf(couponNoSplit[3]));
			return this.couponListValueDao.selectConsumerKbnReturn(companyCd,staTime,endTime, schTenpoGroupNo, false, null, clDto);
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
