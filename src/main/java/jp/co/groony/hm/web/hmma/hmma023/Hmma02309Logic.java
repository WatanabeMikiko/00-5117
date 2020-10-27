/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.awt.Font;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;

/**
 *
 * 売上高別高低比較－曜日別売上高平均
 *
 * @author kakuta
 *
 */
public class Hmma02309Logic extends Hmma023Logic {

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 売上高別高低比較 DAO
	 */
	public SalesRankDao salesRankDao;

	/**
	 * チャートサイズ（横）
	 */
	private int chartWidth = 1000;

	/**
	 * チャートサイズ（縦）
	 */
	private int chartHeight = 600;

	/**
	 * ツールチップタグ
	 */
	private String materialGraphMapTag;

	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;

	/**
	 * 表データセット
	 * @param page
	 * @return
	 */
	public void calculate(Hmma02309Page page, Integer companyCd,Integer officeCd) throws Exception{

		//データ取得
		this.seList(page, companyCd,officeCd);
	}
	/**
	 * チャート作成
	 */
	public String createJfree(Hmma02309Page page) throws Exception{
		String nowDate = GrDate.getSysDateTimeStr( "yyMMddHHmmssSSS" );
		String randStr = GrStr.getRandomStr();
		// チャートtempフォルダの作成
        String fileName = GrStr.getRandomStr() + ".jpg";
		String tmpName =
	        HmConst.SALES_RANK_CHART_FOLDER_NAME +
			"/" +
			"temp" +
			"/" +
			nowDate + "_" +
			page.getHansokuUserDto().getCompanyCd() + "_" +
			randStr;

		String tmpFolder =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			tmpName;
		GrFile.makeDirectory( tmpFolder );
		//データセット
		DefaultCategoryDataset values = new DefaultCategoryDataset();
		String dateStr = null;
        String tagLavel = null;
        Integer data = null;
        List<SalesRankDto> salRankList = page.openTimeItems;
        for(SalesRankDto salRankDto:salRankList){
        	dateStr = salRankDto.getOpenTime();
        	if(salRankDto.getSalesUp() != null){
        		data = salRankDto.getSalesUp().intValue();
        	}else{
        		data = 0;
        	}
        	tagLavel = "上位20％";
        	values.addValue(  data ,tagLavel,dateStr);

        	dateStr = salRankDto.getOpenTime();
        	if(salRankDto.getSalesDwn() != null){
        		data = salRankDto.getSalesDwn().intValue();
        	}else{
        		data = 0;
        	}
        	tagLavel = "下位20％";
        	values.addValue(data ,tagLavel,dateStr);

        }

        CategoryDataset dataset = values;
        JFreeChart chart =
        	ChartFactory.createBarChart3D(
        			"曜日別売上高平均",					// タイトル
        			"",     							// categoryAxisLabel（縦軸、Y軸のラベル）
	        		"",       							// valueAxisLabel（横軸、X軸のラベル）
	        		dataset,
	        		PlotOrientation.VERTICAL,
	        		false,	      						// legend
	        		true,								// Tooltips
	        		false );     						// URLs

        chart.getTitle().setFont( new Font( "MSGothic", Font.BOLD, 20) );
        final CategoryPlot plot = chart.getCategoryPlot();
        final CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont( new Font( "MSGothic", Font.BOLD, 15 ) );
        cAxis.setTickLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) );
        final ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) );
        vAxis.setTickLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) );

        final CategoryAxis domainAxis = plot.getDomainAxis();
	  	domainAxis.setCategoryMargin(0.2);
        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 20));
        legend.setPosition(RectangleEdge.BOTTOM);

        String imgFile = tmpFolder + File.separator + fileName;

        // イメージを生成
        ChartRenderingInfo cri = new ChartRenderingInfo( new StandardEntityCollection() );
        ChartUtilities.saveChartAsJPEG( new File( imgFile ), chart, chartWidth, chartHeight, cri );
        this.chartMapName = "materialGraphMap";
        this.materialGraphMapTag = ChartUtilities.getImageMap( this.chartMapName, cri );
		page.salRankGraphChartMap = this.materialGraphMapTag;

		return tmpName+	File.separator + fileName;
	}

	/**
	 * データ取得
	 *
	 */
	public void seList(Hmma02309Page page, Integer companyCd,Integer officeCd) throws Exception{

		List<SalesRankDto> salRankList = new ArrayList<SalesRankDto>();

		//分析期間(開始)
		String sta = GrDate.timestampToStr(page.analyzeSta,"yyyy/MM/dd");

		//分析期間(終了)
		String end = GrDate.timestampToStr(page.analyzeEnd,"yyyy/MM/dd");

		//時間ループ(会社の営業時間)
		for(int i = 1;i <= 7;i++){
			BigDecimal salUp = null;
			BigDecimal salDwn = null;
			SalesRankDto salesRankDto = new SalesRankDto();

			//分析開始日から分析終了日までの曜日の日数（休日を含まない）
			int limit = this.salesRankDao.selectWeekCount(
					page.getHansokuUserDto().getCompanyCd(), Integer.valueOf(i-1), sta, end,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));

			//分析日数から２０％（切り上げ）の日数を算出する。
			limit = (int)Math.ceil(limit * 0.2);

			//下位２０％
			try{
				salDwn = this.salesRankDao.selectWeekDwn(
						page.getHansokuUserDto().getCompanyCd(), String.valueOf(i), sta, end,
						HmConst.POS_RETURNED_SAL,limit,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
			}catch(NullPointerException e){
				salDwn = new BigDecimal(0);
			}
			//上位２０％
			try{
				salUp = this.salesRankDao.selectWeekUp(
						page.getHansokuUserDto().getCompanyCd(), String.valueOf(i), sta, end,
						HmConst.POS_RETURNED_SAL,limit,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
			}catch (NullPointerException e) {
				salUp = new BigDecimal(0);
			}
			if(salDwn != null){
				salesRankDto.setSalesDwn(salDwn);
			}else{
				salesRankDto.setSalesDwn(new BigDecimal(0));
			}
			if(salUp != null){
				salesRankDto.setSalesUp(salUp);
			}else{
				salesRankDto.setSalesUp(new BigDecimal(0));
			}
		    switch (i) {
		      case Calendar.SUNDAY: salesRankDto.setOpenTime("日曜日"); break;
		      case Calendar.MONDAY: salesRankDto.setOpenTime("月曜日"); break;
		      case Calendar.TUESDAY: salesRankDto.setOpenTime("火曜日"); break;
		      case Calendar.WEDNESDAY: salesRankDto.setOpenTime("水曜日"); break;
		      case Calendar.THURSDAY: salesRankDto.setOpenTime("木曜日"); break;
		      case Calendar.FRIDAY: salesRankDto.setOpenTime("金曜日"); break;
		      case Calendar.SATURDAY: salesRankDto.setOpenTime("土曜日"); break;
		    }

			salesRankDto.setSalesDwnText(GrStr.fractionSpace(String.valueOf(salesRankDto.getSalesDwn().floatValue()),1,"&nbsp;",true));
			salesRankDto.setSalesUpText(GrStr.fractionSpace(String.valueOf(salesRankDto.getSalesUp().floatValue()),1,"&nbsp;",true));

			salRankList.add(salesRankDto);
		}

		page.openTimeItems = salRankList;
		page.salesDwnItems = page.openTimeItems;
		page.salesUpItems = page.openTimeItems;

	}
	/**
	 * @return chartMapName
	 */
	public String getChartMapName() {
		return chartMapName;
	}


}
