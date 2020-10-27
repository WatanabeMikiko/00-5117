/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.awt.Font;
import java.io.File;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.SeatCountDao;
import jp.co.groony.hm.web.hmma.HmmaLogic;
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
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 営業分析　スーパークラス
 * @author ootsubo
 *
 */
public class Hmma023Logic extends HmmaLogic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 売上高別高低比較Dao
	 */
	public SalesRankDao salesRankDao;
	/**
	 * 営業時間Dao
	 */
	public ChangeDateTimeDao changeDateTimeDao;
	
	/**
	 * 客席数Dao
	 */
	public SeatCountDao seatCountDao;

	/**
	 * 一週間で一番早い営業開始時間
	 */
	private Integer fastTime;
	/**
	 * 一週間で一番遅い営業終了時間
	 */
	private Integer endTime;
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
	private String rankGraphMapTag;
	
	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;

	/**
	 * 上位20％合計
	 */
	private BigDecimal sumUp;
	/**
	 * 下位20％合計
	 */
	private BigDecimal sumDwn;

	/**
	 * 売上高別高低比較リスト
	 */
	private List<SalesRankDto> salesRunkList;
	
	/*----------------------------------------------*/
	/* メンバ定数									*/
	/*----------------------------------------------*/
	/**
	 * 売上高(Hmma02301)
	 */
	final private int sales = 1;
	/**
	 * 入客数(Hmma02302)
	 */
	final private int headCount = 2;
	/**
	 * 客席回転数(Hmma02303)
	 */
	final private int headParSeat = 3;
	/**
	 * ひとり当たり単価（Hmma02304）
	 */
	final private int salesParHead = 4;
	/**
	 * 一人当たり注文数(Hmma02305)
	 */
	final private int amountParHead = 5;
	
	/**
	 * 割引利用率平均(Hmma02307)
	 */
	final private int discountParSales = 7;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	

	
	/**
	 * 日付エラーチェック
	 * @param anaSta
	 * @param anaEnd
	 */
	public void validata(Timestamp anaSta,Timestamp anaEnd){
		if(anaSta == null){
			throw new SRuntimeException("Eapp1231");
		}
		if(anaEnd == null){
			throw new SRuntimeException("Eapp1232");
		}
		if(GrDate.checkTime(anaSta, anaEnd)){
			throw new SRuntimeException("Eapp1233");
		}

	}
	
	/**
	 * 計算メソッド
	 * @param startTime
	 * @param endTime
	 * @param change
	 * @param upList
	 * @param dwnList
	 * @param limit
	 * @return salesRunkList
	 */
	public List<SalesRankDto> calculate(Integer companyCd,Timestamp startTime,Timestamp endTime,int change,Integer officeCd) throws Exception{
		
		//分析開始日から分析終了日までの休日を抜いた日数×20％(端数切り上げ)
		BigDecimal limit = new BigDecimal(
				this.salesRankDao.selectWeekCount(companyCd,
						null, GrDate.timestampToStr(startTime,"yyyy/MM/dd"),
						GrDate.timestampToStr(endTime,"yyyy/MM/dd"),officeCd) * 0.2).setScale(0, BigDecimal.ROUND_UP);
		//上位日20％
		List<String> upList = this.salesRankDao.selectSalesUp(
				companyCd,
				GrDate.timestampToStr(startTime,"yyyy/MM/dd"),
				GrDate.timestampToStr(endTime,"yyyy/MM/dd"),
				HmConst.POS_RETURNED_SAL,limit.intValue(),
				officeCd);
		//下位日20％
		List<String> dwnList = this.salesRankDao.selectSalesDwn(
				companyCd,
				GrDate.timestampToStr(startTime,"yyyy/MM/dd"),
				GrDate.timestampToStr(endTime,"yyyy/MM/dd"),
				HmConst.POS_RETURNED_SAL,limit.intValue(),
				officeCd);
		
		if( (upList == null || upList.size() == 0) || (dwnList == null || dwnList.size() == 0) ){
			//分析期間中に営業時間が存在しない
			FacesMessageUtil.addInfoMessage("Iapp1235");
			return null;
		}
		
		String[] upDate = (String[])upList.toArray(new String[]{});
		String[] dwnDate = (String[])dwnList.toArray(new String[]{});
		
		try{
			//最も早い営業開始時間
			this.fastTime = Integer.parseInt(GrDate.timeToStr(changeDateTimeDao.selFastOpenTimeByCompanyCdOfficeCd(companyCd,officeCd),"HH"));
			//最も遅い営業終了時間
			//this.endTime = Integer.parseInt(GrDate.timeToStr(changeDateTimeDao.selEndOpenTimeByCompanyCdOfficeCd(companyCd,officeCd),"HH"));
			//最も早い営業開始時間から24時間後を終了時間に設定
			this.endTime = (this.fastTime - 1 < 0) ? this.fastTime - 1 + 24 : this.fastTime - 1;
		}catch(NumberFormatException e){
			//営業時間未設定
			FacesMessageUtil.addInfoMessage("Iapp1234");
			return null;
		}
			
		//初期化
		this.sumUp = new BigDecimal(0);
		this.sumDwn = new BigDecimal(0);	
		/*------------*/
		/*-データ設定-*/
		/*------------*/
		this.salesRunkList = this.seList(companyCd, startTime, endTime,change,upDate,dwnDate,limit,officeCd);
		
		//売上高平均
		if(change == this.sales){
			//合計値上位
			this.sumUp = this.salesRankDao.selectByDayToSales(companyCd, upDate, null, HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
			//合計値下位
			this.sumDwn = this.salesRankDao.selectByDayToSales(companyCd, dwnDate, null, HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		}
		//入客数平均
		if(change == this.headCount){
			//合計値上位
			this.sumUp = this.salesRankDao.selectByDayToHead(companyCd,upDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
			//合計値下位
			this.sumDwn = this.salesRankDao.selectByDayToHead(companyCd,dwnDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		}
		//客席回転数平均
		if(change == this.headParSeat){
				//合計値上位
			this.sumUp = this.salesRankDao.selectByDayToHeadParSeat(companyCd,upDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
				//合計値下位
			this.sumDwn = this.salesRankDao.selectByDayToHeadParSeat(companyCd,dwnDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		}
		//一人当たり単価平均
		if(change == this.salesParHead){
			//合計値上位
			this.sumUp = this.salesRankDao.selectByDayToSalesParHead(companyCd, officeCd, upDate, null, HmConst.POS_RETURNED_SAL).divide(limit,1,BigDecimal.ROUND_HALF_UP);
			//合計値下位
			this.sumDwn = this.salesRankDao.selectByDayToSalesParHead(companyCd, officeCd, dwnDate, null, HmConst.POS_RETURNED_SAL).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		}
		//一人当たり注文商品数平均
		if(change == this.amountParHead){
			//合計値上位
			this.sumUp = this.salesRankDao.selectByDayToAmountParHead(companyCd, upDate, null, HmConst.POS_RETURNED_SAL, officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
			//合計値下位
			this.sumDwn = this.salesRankDao.selectByDayToAmountParHead(companyCd, dwnDate, null, HmConst.POS_RETURNED_SAL, officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		}
		
		//割引利用率平均
		if(change == this.discountParSales){
			//合計値上位
			this.sumUp = this.salesRankDao.selectDiscountPercent(companyCd, upDate, null, HmConst.POS_RETURNED_SAL, officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
			//合計値下位
			this.sumDwn = this.salesRankDao.selectDiscountPercent(companyCd, dwnDate, null, HmConst.POS_RETURNED_SAL, officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		}
		return this.salesRunkList;
	}

	/**
	 * データ取得(売上高、入客数、一人当たり単価、一人当たり注文商品数)
	 * @param companyCd
	 * @param startTime
	 * @param endTime
	 * @param change
	 * @param upList
	 * @param dwnList
	 * @param limit
	 * @return salRankList
	 * @throws Exception
	 */
	public List<SalesRankDto> seList(
			Integer companyCd,
			Timestamp startTime,
			Timestamp endTime,
			Integer change,
			String[] upDate,
			String[] dwnDate,
			BigDecimal limit,
			Integer officeCd) throws Exception{
		List<SalesRankDto> salRankList =new ArrayList<SalesRankDto>();
		
		DecimalFormat df = new DecimalFormat("00");
		
		int endOfTime = this.endTime;
		
		//営業開始時間が営業終了時間の値より大きい場合の対処
		if(this.fastTime > this.endTime)endOfTime = this.endTime+ 24 ;

		//時間ループ(会社の営業時間)
		for(Integer i = this.fastTime;i <= endOfTime;i++){
			//初期化
			BigDecimal up = new BigDecimal(0);
			BigDecimal dwn = new BigDecimal(0);
			SalesRankDto salesRankDto = new SalesRankDto();
			
			Integer time = i;
			
			if(time>=24)time -= 24;
			
			//売上高平均
			if(change == this.sales ){
				try{
					up = up.add(this.salesRankDao.selectByDayToSales(companyCd,upDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(NullPointerException e){
				}
				try{
					dwn = dwn.add(this.salesRankDao.selectByDayToSales(companyCd,dwnDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(NullPointerException e){
				}
			}
			//入客数平均
			if(change == this.headCount){
				try{
					up = up.add(this.salesRankDao.selectByDayToHead(companyCd,upDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(NullPointerException e){
				}
				try{
					dwn = dwn.add(this.salesRankDao.selectByDayToHead(companyCd,dwnDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(NullPointerException e){
				}
			}
			//客席回転数平均
			if(change == this.headParSeat){
				try{
					up = up.add(this.salesRankDao.selectByDayToHeadParSeat(companyCd,upDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(NullPointerException e){
				}
				try{
					dwn = dwn.add(this.salesRankDao.selectByDayToHeadParSeat(companyCd,dwnDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(NullPointerException e){
				}
			}
			//一人当たり単価
			if(change == this.salesParHead){
				try{
					up = up.add(this.salesRankDao.selectByDayToSalesParHead(companyCd, officeCd, upDate, df.format(time), HmConst.POS_RETURNED_SAL));
				}catch(Exception e){
				}
				try{
					dwn = dwn.add(this.salesRankDao.selectByDayToSalesParHead(companyCd, officeCd, dwnDate, df.format(time), HmConst.POS_RETURNED_SAL));
				}catch(Exception e){
				}
			}
			//一人当たり注文商品数
			if(change == this.amountParHead){
				try{
					up = up.add(this.salesRankDao.selectByDayToAmountParHead(companyCd,upDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(Exception e){
				}
				try{
					dwn = dwn.add(this.salesRankDao.selectByDayToAmountParHead(companyCd,dwnDate,df.format(time),HmConst.POS_RETURNED_SAL,officeCd));
				}catch(Exception e){
				}
			}
			//割引利用率平均
			if(change == this.discountParSales){
				try{
					up = up.add( this.salesRankDao.selectDiscountPercent(companyCd, upDate, df.format(time), HmConst.POS_RETURNED_SAL, officeCd));
				}catch(Exception e){
				}
				try{
					dwn = dwn.add( this.salesRankDao.selectDiscountPercent(companyCd, dwnDate, df.format(time), HmConst.POS_RETURNED_SAL, officeCd));
				}catch(Exception e){
				}
			}
			//抽出してきた値を日数で平均化
			up = up.divide(limit,1,BigDecimal.ROUND_HALF_UP);
			dwn = dwn.divide(limit,1,BigDecimal.ROUND_HALF_UP);
			//データセット
			salesRankDto.setSalesDwn(dwn);
			salesRankDto.setSalesUp(up);
			salesRankDto.setOpenTime( time.toString() );
			
			//表示用の値の設定（桁合わせと単位設定）
			salesRankDto.setSalesDwnText(GrStr.fractionSpace(String.valueOf(dwn.floatValue()),1,"&nbsp;",true));
			salesRankDto.setSalesUpText(GrStr.fractionSpace(String.valueOf(up.floatValue()),1,"&nbsp;",true));
			
			salRankList.add(salesRankDto);
			
		}
		return salRankList;
	}
	

	
	/**
	 * チャート作成
	 * @param companyCd
	 * @param salesRankList
	 * @param sumUp
	 * @param sumDwn
	 * @param title
	 * @return
	 * @throws Exception
	 */
	public String createJfree(Integer companyCd,List<SalesRankDto> salesRankList,BigDecimal sumUp,BigDecimal sumDwn,String title) throws Exception{
		
		String nowDate = GrDate.getSysDateTimeStr( "yyMMddHHmmssSSS" );
		String randStr = GrStr.getRandomStr();
		//ファイルの名前
		String fileName = GrStr.getRandomStr() + ".jpg";
		//tmpFolder + tmpNameでファイルの場所
		String tmpName =
			HmConst.SALES_RANK_CHART_FOLDER_NAME + 
			"/" +
			"temp" + 
			"/" +
			nowDate + "_" + 
			companyCd + "_" +
			randStr;
		String tmpFolder = 
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
			File.separator + 
			tmpName;
		// チャートtempフォルダの作成
		GrFile.makeDirectory( tmpFolder );
		//データセット
		DefaultCategoryDataset values = new DefaultCategoryDataset();
		String dateStr = null;						// X軸項目名
		String tagLavel = null;						// 上位or下位
		BigDecimal data = new BigDecimal(0);		// 実データ
		
		for(SalesRankDto salRankDto:salesRankList){
			//時間データ（X軸項目名）
			dateStr = salRankDto.getOpenTime();
			//上位20％
			data = new BigDecimal(0);
			if(salRankDto.getSalesUp() != null){
				data = salRankDto.getSalesUp().setScale(1, BigDecimal.ROUND_HALF_UP);
			}else{
				data = new BigDecimal(0);
			}
			tagLavel = "上位20％";
			values.addValue(  data ,tagLavel,dateStr);
			//下位20％
			data = new BigDecimal(0);
			if(salRankDto.getSalesDwn() != null){
				data = salRankDto.getSalesDwn().setScale(1, BigDecimal.ROUND_HALF_UP);
			}else{
				data = new BigDecimal(0);
			}
			tagLavel = "下位20％";
			values.addValue(  data ,tagLavel,dateStr);
			if(title.equals("客層別入客数平均"))	this.chartWidth += 15;
		}
    	//合計データセット
		//上位20％
		dateStr = "合計";
    	if(sumUp != null){
    		data = sumUp.setScale(1, BigDecimal.ROUND_HALF_UP);
    	}else{
    		data = new BigDecimal(0);
    	}

    	tagLavel = "上位20％";
    	values.addValue(  data ,tagLavel,dateStr);
    	
    	//下位20% 
    	if(sumDwn != null){
    		data = sumDwn.setScale(1, BigDecimal.ROUND_HALF_UP);
   		}else{
    		data = new BigDecimal(0);
    	}

    	tagLavel = "下位20％";
    	values.addValue(  data ,tagLavel,dateStr);

    	//グラフ作成
		JFreeChart chart = 
			ChartFactory.createBarChart3D(				// 3D棒グラフ
					title,								// タイトル
					"",     							// categoryAxisLabel（縦軸、Y軸のラベル）
					"",       							// valueAxisLabel（横軸、X軸のラベル）
					values,								// データ
					PlotOrientation.VERTICAL,			// 縦グラフor横グラフ
					false,	      						// legend
					true,								// Tooltips
					false );     						// URLs
			
		chart.getTitle().setFont( new Font( "MSGothic", Font.BOLD, 20) ); 
		final CategoryPlot plot = chart.getCategoryPlot();
		//X軸の設定
		final CategoryAxis cAxis = plot.getDomainAxis(); 
//		cAxis.setLabelFont( new Font( "MSGothic", Font.ITALIC, 30 ) );		//無くても害はない
		cAxis.setTickLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) ); 	//X軸の項目名のフォント設定
//		cAxis.setCategoryMargin(0.2);										//バーの太さ(数値を大きくすると細くなる)
		//Y軸の設定
		final ValueAxis vAxis = plot.getRangeAxis(); 
//		vAxis.setLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) );		//無くても害はない
		vAxis.setTickLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) );	//Y軸の項目名のフォント設定
		//凡例セット
		LegendTitle legend = new LegendTitle(chart.getPlot());
		chart.addLegend(legend);
		//凡例書式
		legend.setItemFont(new Font("MSGothic", Font.PLAIN, 20));	//字体：MSGothic、スタイル：基本、サイズ：20
		legend.setPosition(RectangleEdge.BOTTOM);					//凡例の場所設定
		//画像作成用
		String imgFile = tmpFolder + File.separator + fileName;
	    
		// イメージを生成
		ChartRenderingInfo cri = new ChartRenderingInfo( new StandardEntityCollection() );
		ChartUtilities.saveChartAsJPEG( new File( imgFile ), chart, chartWidth, chartHeight, cri );		//画像作成メソッドよびだし
		this.chartMapName = "materialGraphMap";
		this.rankGraphMapTag = ChartUtilities.getImageMap( this.chartMapName, cri );
		
		return tmpName+	File.separator + fileName;
	}	
	
	/*----------*/
	/*-ゲッター-*/
	/*----------*/
	/**
	 * 
	 */
	public String getRankGraphMapTag(){
		return this.rankGraphMapTag;
	}
	/**
	 * @return chartMapName
	 */
	public String getChartMapName() {
		return this.chartMapName;
	}
	/**
	 * @return chartMapName
	 */
	public BigDecimal getSumUp() {
		return this.sumUp;
	}
	/**
	 * @return chartMapName
	 */
	public BigDecimal getSumDwn() {
		return this.sumDwn;
	}

}
