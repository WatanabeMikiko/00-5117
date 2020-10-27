/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Font;
import java.io.File;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsMaterialAmountDao;
import jp.co.groony.hm.dao.GoodsMaterialDao;
import jp.co.groony.hm.dao.MaterialDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsMaterialAmountDto;
import jp.co.groony.hm.dto.MaterialDto;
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
import org.jfree.chart.labels.ItemLabelAnchor;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.TextAnchor;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 原材料分析ロジック
 * @author shimajiri
 *
 */
public class Hmma02205Logic extends Hmma022Logic {
	
	/**
	 * 原材料Dao
	 */
	public MaterialDao materialDao;
	
	/**
	 * 
	 */
	public GoodsMaterialDao goodsMaterialDao;
	
	/**
	 * 
	 */
	public GoodsMaterialAmountDao goodsMaterialAmountDao;

	/**
	 * 原材料分析用Dao
	 */
	public MaterialAnalyzeDao materialAnalyzeDao;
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
	private String materialGraphMapTag;
	
	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;
	
	/**
	 * 計算メソッド(棒グラフのオプション機能の記入あり。参考は169行目から202行目まで)
	 */
	public String culculate(Hmma02205Page page) throws Exception{
		String nowDate = GrDate.getSysDateTimeStr( "yyMMddHHmmssSSS" );
		String randStr = GrStr.getRandomStr();
		// チャートtempフォルダの作成
        String fileName = GrStr.getRandomStr() + ".jpg";
		String tmpName =
	        HmConst.SALES_COUNT_CHART_FOLDER_NAME + 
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
        Integer betDate = GrDate.getBetweenMonth(GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
        //月ループ
        for(int i = 0 ;i <= betDate;i++){
        	List<MaterialAnalyzeDataDto> mateAmoList = 
        		this.materialAnalyzeDao.selectGoodsAmount(
        				page.getHansokuUserDto().getCompanyCd(),GrDate.dateToStr(GrDate.addMonth(page.analyzeSta,i),"yyyy/MM"),GrDate.dateToStr(page.analyzeSta,"yyyy/MM/dd"), GrDate.dateToStr(page.analyzeEnd,"yyyy/MM/dd"), page.materialCd,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
        		//商品ループ
	        	for( int j = 0;j < mateAmoList.size();j++ ) {
	        		MaterialAnalyzeDataDto mateDto = mateAmoList.get(j);
	        		if(mateDto.getMonth()!=null){
			        	dateStr = mateDto.getMonth().toString();
	        		}else{
			        	dateStr = GrDate.dateToStr(GrDate.addMonth(page.analyzeSta,i),"yyyy/MM");
	        		}
		        	if(mateDto.getSumMaterialAmount()!=null){
//		        		if(){
//		        			data = mateDto.getSumMaterialAmount().multiply(page.goodsMaterialItems.get(j).getMaterialAmount()).intValue();
//		        		}else{
		        			data = mateDto.getSumMaterialAmount().intValue();
//		        		}
		        	}else{
		        		data = 0;
		        	}
		        	tagLavel = mateDto.getGoodsName();
		        	values.addValue(  data ,tagLavel,dateStr);
	        	}

        }
        CategoryDataset dataset = values;
        JFreeChart chart = 
        	ChartFactory.createBarChart3D(
        			"原材料分析",						// タイトル
        			"",     							// categoryAxisLabel（縦軸、Y軸のラベル）
	        		"販売数",       					// valueAxisLabel（横軸、X軸のラベル）
	        		dataset,
	        		PlotOrientation.VERTICAL,
	        		false,	      						// legend
	        		true,								// Tooltips
	        		false );     						// URLs
	        
        chart.getTitle().setFont( new Font( "MSGothic", Font.BOLD, 10) ); 
        final CategoryPlot plot = chart.getCategoryPlot();
        final CategoryAxis cAxis = plot.getDomainAxis(); 
        cAxis.setLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) ); 
        cAxis.setTickLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) ); 
        final ValueAxis vAxis = plot.getRangeAxis(); 
        vAxis.setLabelFont( new Font( "MSGothic", Font.BOLD, 20 ) );
        vAxis.setTickLabelFont( new Font( "MSGothic", Font.BOLD, 10 ) ); 

        final CategoryAxis domainAxis = plot.getDomainAxis();
//        domainAxis.setCategoryLabelPositions(
//        		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));
	  	domainAxis.setCategoryMargin(0.2);
        //凡例セット
        LegendTitle legend = new LegendTitle(chart.getPlot());
        chart.addLegend(legend);
        //凡例書式
        legend.setItemFont(new Font("MSGothic", Font.PLAIN, 20));
        legend.setPosition(RectangleEdge.BOTTOM);
        // OPTIONAL CUSTOMISATION COMPLETED.
        
        
	  	/*------------------------*/
	  	/*棒グラフのオプション機能*/
	  	/*------------------------*/
	  	/*使うときはインポートする*/
	  	/*------------------------*/
        final BarRenderer renderer = (BarRenderer)plot.getRenderer();
//	  	/*細くなる*/
//      renderer.setItemMargin(0.5);

        
        /*グラフ上部に数値の表示*/
        //グラフバー上部に数字を出力する方法
        renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.BOLD, 15 ));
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

//	  	/*棒の色*/
//	  	final CategoryItemRenderer renderer = plot.getRenderer();
//	  	for(int i = 0;i < color ;i++){
//	  		renderer.setSeriesPaint(0, new Color(0,255,0));
//	  	}

	  	/*------------------------*/
        /*↑ここまでオプション機能*/
	  	/*------------------------*/
        
        String imgFile = tmpFolder + File.separator + fileName;
	    
        // イメージを生成
        ChartRenderingInfo cri = new ChartRenderingInfo( new StandardEntityCollection() );
        ChartUtilities.saveChartAsJPEG( new File( imgFile ), chart, chartWidth, chartHeight, cri );
        this.chartMapName = "materialGraphMap";
        this.materialGraphMapTag = ChartUtilities.getImageMap( this.chartMapName, cri );
		page.materialGraphChartMap = this.materialGraphMapTag;
        return tmpName+	File.separator + fileName;
	}	

//	/**
//	 * 原材料使用量更新
//	 */
//	public void upDate(Hmma02205Page page){
//		for( MaterialAnalyzeDto mdDto : page.goodsMaterialItems ){
//			
//			GoodsMaterialDto gMateDto = 
//				this.goodsMaterialDao.selectById(page.getHansokuUserDto().getCompanyCd(),
//						mdDto.getGoodsId(), Integer.parseInt(page.material));
//			if(gMateDto != null){
//				gMateDto.setMaterialAmount(mdDto.getMaterialAmount());
//				gMateDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				try{
//					this.goodsMaterialDao.update(gMateDto);
//				}catch(NotSingleRowUpdatedRuntimeException e){
//					throw new SRuntimeException("Wapp0001");
//				}
//			}
//			
//		}
//		
//	}
	
	/**
	 * 原材料使用量更新
	 */
	public void upDate(Hmma02205Page page){
		for( MaterialAnalyzeDto mdDto : page.goodsMaterialItems ){
			
			GoodsMaterialAmountDto gMateAmDto = 
				this.goodsMaterialAmountDao.selectById(page.getHansokuUserDto().getCompanyCd(),
						mdDto.getGoodsId(), Integer.parseInt(page.material),page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
			
			if(gMateAmDto != null){
				gMateAmDto.setMaterialAmount(mdDto.getMaterialAmount().intValue());
				gMateAmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				try{
					this.goodsMaterialAmountDao.update(gMateAmDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					throw new SRuntimeException("Wapp0001");
				}
			}else{
				gMateAmDto = new GoodsMaterialAmountDto();
				
				gMateAmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				gMateAmDto.setOfficeCd(page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
				gMateAmDto.setGoodsId(mdDto.getGoodsId());
				gMateAmDto.setMaterialCd(Integer.parseInt(mdDto.getMaterialCd()));
				gMateAmDto.setMaterialAmount(mdDto.getMaterialAmount().intValue());
				
				gMateAmDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				gMateAmDto.setRegDate(GrDate.getSysTimestamp());
				gMateAmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				gMateAmDto.setTimestamp(GrDate.getSysTimestamp());

				this.goodsMaterialAmountDao.insert(gMateAmDto);

			}
		}
	}
	
	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getMaterialFormList(final Integer companyCd) throws ParseException {
		
		if( null == companyCd ){
			return null;
		}
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		//初回売上データ取得
		List<MaterialDto> materialList = this.materialDao.selectByCompanyCd(companyCd);
		for( int material = 0 ; material < materialList.size(); material ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(materialList.get(material).getMatMaterialName(), materialList.get(material).getMatMaterialCd().toString());
    		formList.add(fldto);
    		    		
	     }
			
		return formList;
	}

	/**
	 * 入出荷入力用表示
	 */
	public List<MonthReceivedDto> getMonthReceivedList(Hmma02205Page page)throws Exception{
		Integer monthSpan = GrDate.getBetweenMonth(GrDate.timestampToDate(page.analyzeSta),GrDate.timestampToDate(page.analyzeEnd));
		List<MonthReceivedDto> monthList = new ArrayList<MonthReceivedDto>();
		for(int i= 0;i <= monthSpan ;i++){
			MonthReceivedDto monthReceivedDto = new MonthReceivedDto();
			monthReceivedDto.setMonthly(GrDate.timestampToStr(GrDate.dateToTimestamp(GrDate.addMonth(page.analyzeSta, i)), "yyyy/MM"));
			monthReceivedDto.setMonthReceived(null);
			monthList.add(monthReceivedDto);
		}
		return monthList;
	}
	
	/**
	 * 仕入れ量の合計算出
	 * @param page
	 * @return
	 */
	public Integer getMonthReceived(Hmma02205Page page){
		Integer sum = 0;
		for(MonthReceivedDto receivedDto:page.monthReceivedItems){
			if(receivedDto.getMonthReceived()!=null){
				sum += receivedDto.getMonthReceived();
			}
		}
		return sum;
	}
	/**
	 * 原材料使用量の合計算出
	 * @param page
	 * @return
	 */
	public Integer getMarketingMaterial(Hmma02205Page page){
		Integer sum = 0;
		for(MaterialAnalyzeDataDto dataDto:page.monthMaterialAmountItems){
			if(dataDto.getSumMaterialAmount() != null){
				sum += dataDto.getSumMaterialAmount().intValue();
			}else{
				sum += 0;
			}
		}
		return sum;
	}
	/**
	 * 初期在庫算出
	 * @param page
	 * @return
	 */
	public Integer getFastStock(Hmma02205Page page){
		Integer sum = page.sumMonthReceived + page.goodsStockIns;
		Integer minus = sum - this.getMarketingMaterial(page);
		
		return minus;
	}
	/**
	 * 現在在庫算出
	 * @param page
	 * @return
	 */
	public Integer getNowStock(Hmma02205Page page){
		Integer sum = page.sumMonthReceived + page.goodsStockFastIns;
		Integer minus = sum - this.getMarketingMaterial(page);
		
		return minus;
	}
	
	/**
	 * 未入力仕入れ量算出
	 * @param page
	 * @return
	 */
	public Integer getReceived(Hmma02205Page page){
		Integer sum = page.sumMonthReceived + page.goodsStockFastIns + page.goodsStockIns;
		Integer minus = this.getMarketingMaterial(page) - sum;
		
		return minus;
	}
	
	/**
	 * @return chartMapName
	 */
	public String getChartMapName() {
		return chartMapName;
	}


}

