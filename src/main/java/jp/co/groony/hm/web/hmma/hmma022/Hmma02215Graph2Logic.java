/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.List;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.labels.StandardPieToolTipGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * クーポン別利用時間帯 詳細グラフ ロジック
 * @author shirokawa
 *
 */
public class Hmma02215Graph2Logic extends Hmma022Logic {

	/**
	 * 消費者種別別 発行クーポン使用回数 DAO
	 */
	public CouponCountDao couponCountDao;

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
	 * クーポン別発行数利用数利用率のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createChartJpegCoupon(final String tmpFolder, final List<ConsumerKbnDto> hmList, final List<CouponCountDto> ccList, final String title) throws IOException {

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		//------------------------------------------------------

		DefaultPieDataset values = new DefaultPieDataset();

		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){
			for(CouponCountDto ccDto : (List<CouponCountDto>) ccList){
				if( this.couponAnalyzeLogic.compareString(hmDto.getItemCd(),ccDto.getConsumerKbn()) ){
					values.setValue(hmDto.getItemName(), ccDto.getCouponCount());
				}
			}
		}

		JFreeChart chart = ChartFactory.createPieChart(
        			title,
        			values,
        			false,
        			true,
        			false);
        chart.getTitle().setFont( new Font( "MSGothic", Font.BOLD, 20) );
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelFont(new Font("MSGothic", Font.PLAIN, 12));
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));
        plot.setNoDataMessage("No data available");
        plot.setBackgroundPaint(Color.WHITE);
        plot.setToolTipGenerator(new StandardPieToolTipGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));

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
	 * クーポン別　クーポン発行数・使用数取得
	 */
	public List<CouponCountDto> selectCouponCount(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final String couponNo, final String time, final Integer schTenpoGroupNo){

		this.validata(staTime, endTime);

		String[] couponNoSplit = couponNo.split("-");

		if(couponNoSplit[1].equals("SUM") && couponNoSplit[2].equals("SUM") && couponNoSplit[3].equals("SUM")){
			if(time.equals("99")){
				//クーポン、時間帯の合計（表の右下の値）
				return this.couponCountDao.selectTimeCount(companyCd, staTime, endTime, null, null, schTenpoGroupNo);
			}else{
				//時間帯別、クーポンの合計（表の右の列の値）
				return this.couponCountDao.selectTimeCount(companyCd, staTime, endTime, null, time, schTenpoGroupNo);
			}
		}else{
			if(time.equals("99")){
				//クーポン別の合計（表の下の行の値）
				CouponListDto clDto = this.couponListDao.selectById(Integer.valueOf(couponNoSplit[0]), Integer.valueOf(couponNoSplit[1]), couponNoSplit[2], Integer.valueOf(couponNoSplit[3]));
				return this.couponCountDao.selectTimeCount(companyCd, staTime, endTime, clDto, null, schTenpoGroupNo);
			}else{
				//クーポン、時間帯別（表の普通の値）
				CouponListDto clDto = this.couponListDao.selectById(Integer.valueOf(couponNoSplit[0]), Integer.valueOf(couponNoSplit[1]), couponNoSplit[2], Integer.valueOf(couponNoSplit[3]));
				return this.couponCountDao.selectTimeCount(companyCd, staTime, endTime, clDto, time, schTenpoGroupNo);
			}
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
