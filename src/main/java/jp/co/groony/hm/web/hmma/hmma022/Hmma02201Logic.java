/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.FlCostBaseDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FlCostDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.util.Rotation;
import org.seasar.framework.exception.SRuntimeException;


/**
 * FLコストの算出 ロジック
 * @author shimajiri
 *
 */
public class Hmma02201Logic extends Hmma022Logic {
	

	/**
	 * 
	 */
	public final BigDecimal PARCENT = new BigDecimal(100);
	/**
	 * 
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * 
	 */
	public OfficeDao officeDao;
	/**
	 * 
	 */
	public FlCostBaseDao flCostBaseDao;
	/**
	 * チャートサイズ（横）
	 */
	private int chartWidth = 700;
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
	 * ツールチップタグ
	 */
	private String baseChartMapTag;
	
	/**
	 * ツールチップタグ名
	 */
	private String baseChartMapName;
	/**
	 * 期間付き売上高合計をselect
	 */
	public BigDecimal selectSales(Hmma02201Page page){
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		
		return this.salesDao.selectTotalByTermDate(page.getHansokuUserDto().getCompanyCd(), page.analyzeSta, page.analyzeEnd,officeCd, isDbVerUnder9());
	}
	
	/**
	 * 計算メソッド
	 */
	public void calculate(Hmma02201Page page){
		
		//エラー判断
		this.validate(page);
		
		//計算
		page.sumSalesMaterialsCost = page.materialsCost.multiply(this.PARCENT).divide(page.sumSales,BigDecimal.ROUND_DOWN);
		page.sumSalesPersonnelExpenses = page.personnelExpenses.multiply(this.PARCENT).divide(page.sumSales,BigDecimal.ROUND_DOWN);
		page.flCost = (page.materialsCost.add(page.personnelExpenses)).multiply(this.PARCENT).divide(page.sumSales,BigDecimal.ROUND_DOWN);
		
		//アドバイスの表示判断
		BigDecimal flCostOk = new BigDecimal(52);
		BigDecimal flCostOut = new BigDecimal(66);
		if(page.flCost.compareTo(flCostOk) == -1 & page.flCost.compareTo(flCostOut) == -1){
			page.flCostOKAuthFlg = true;
			page.flCostAuthFlg = false;
			page.flCostOUTAuthFlg = false;
		}
		if(page.flCost.compareTo(flCostOk) >= 0 & page.flCost.compareTo(flCostOut) < 0){
			page.flCostOKAuthFlg = false;
			page.flCostAuthFlg = true;
			page.flCostOUTAuthFlg = false;
		}
		if(page.flCost.compareTo(flCostOk) == 1 & page.flCost.compareTo(flCostOut) >= 0){
			page.flCostOKAuthFlg = false;
			page.flCostAuthFlg = false;
			page.flCostOUTAuthFlg = true;
		}
		
	}
	/**
	 * 
	 * FLコストグラフ
	 * グラフタイプ：円グラフ
	 * @param page
	 * @param title
	 * @param materialCostName
	 * @param personnelExpensesName
	 * @return
	 * @throws IOException
	 */
	public String createSimpleChart	(Hmma02201Page page, String title ,String materialCostName,String personnelExpensesName) throws IOException {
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
		DefaultPieDataset values= new DefaultPieDataset();
		values.setValue(materialCostName + ":" + page.sumSalesMaterialsCost + "％", page.sumSalesMaterialsCost);
		values.setValue(personnelExpensesName + ":" + page.sumSalesPersonnelExpenses + "％", page.sumSalesPersonnelExpenses);
		BigDecimal sum = new BigDecimal(100).subtract(page.flCost);
		values.setValue("総売り上げ-\n（原材料費＋\n人件費）" + ":" + sum + "％", sum);
		
		JFreeChart chart = 
        	ChartFactory.createPieChart(
        			title,
        			values, 
        			false, 
        			false, 
        			false);

        chart.getTitle().setFont( new Font( "MSGothic", Font.BOLD, 20) ); 
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelFont(new Font("MSGothic", Font.PLAIN, 15));
        plot.setBackgroundPaint(Color.WHITE);
//        plot.setCircular(false);						//斜めにする
        
        String imgFile = tmpFolder + File.separator + fileName;
	    
        // イメージを生成
        ChartRenderingInfo cri = new ChartRenderingInfo( new StandardEntityCollection() );
        ChartUtilities.saveChartAsJPEG( new File( imgFile ), chart, chartWidth, chartHeight, cri );
        this.chartMapName = "materialGraphMap";
        this.chartMapTag = ChartUtilities.getImageMap( this.chartMapName, cri );
		page.flCostGraphChartMap = this.chartMapTag;
        return tmpName+	File.separator + fileName;
	}
	
	/**
	 * 基準コストグラフ
	 * グラフタイプ：円グラフ
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createSimpleBaseChart	(Hmma02201Page page) throws IOException {
		
		FlCostDto costDto = this.flCostBaseDao.selectItemCd(Integer.parseInt(page.selectCategory));
		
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
		DefaultPieDataset values= new DefaultPieDataset();
		values.setValue("原材料" + ":" + costDto.getMaterialCost() + "％", costDto.getMaterialCost());
		values.setValue("人件費" + ":" + costDto.getPersonnelExpenses() + "％", costDto.getPersonnelExpenses());
		Integer sum = 100 - costDto.getMaterialCost() - costDto.getPersonnelExpenses();
		values.setValue("総売り上げ-（原材料費＋人件費）" + ":" + sum + "％", sum);
		
		JFreeChart chart = 
			ChartFactory.createPieChart("参考適正値",
					values,
					false,
					false,
					false);
		
		chart.getTitle().setFont( new Font( "MSGothic", Font.BOLD, 20) );
		PiePlot plot = (PiePlot) chart.getPlot();
		plot.setLabelFont(new Font("MSGothic", Font.PLAIN, 15));
        plot.setDirection ( Rotation.CLOCKWISE ) ; 
        plot.setNoDataMessage ( "No data to display" ) ; 
        
		plot.setBackgroundPaint(Color.WHITE);
//		plot.setCircular(false);						//斜めにする

        String imgFile = tmpFolder + File.separator + fileName;
	    
        // イメージを生成
        ChartRenderingInfo cri = new ChartRenderingInfo( new StandardEntityCollection() );
        ChartUtilities.saveChartAsJPEG( new File( imgFile ), chart, chartWidth, chartHeight, cri );
        this.baseChartMapName = "materialGraphMap";
        this.baseChartMapTag = ChartUtilities.getImageMap( this.chartMapName, cri );
		page.baseFlCostGraphChartMap = this.baseChartMapTag;
        return tmpName+	File.separator + fileName;
	}
	
	/**
	 * エラー判断
	 * @param page
	 */
	public void validate(Hmma02201Page page){
		if(page.sumSales == null || page.sumSales.equals(new BigDecimal(0))){
			throw new SRuntimeException("Eapp1225");
		}
		if(page.materialsCost == null){
			List<Object> olist = new ArrayList<Object>();
			olist.add("原材料費");
			throw new SRuntimeException("Eapp1223", olist.toArray());
		}
		if(page.personnelExpenses == null){
			List<Object> olist = new ArrayList<Object>();
			olist.add("人件費");
			throw new SRuntimeException("Eapp1223", olist.toArray());
		}
	}

	/**
	 * 業種リストをフォーム用リストで作成
	 * @author shimajiri
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getSelCategoryFormList() throws ParseException {
	
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		//初回売上データ取得
		List<HanyouMastDto> categoryList = this.hanyouMastDao.selectByHanyouCd(HmConst.FL_COST_CD);
		for( int category = 0 ; category < categoryList.size(); category ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(categoryList.get(category).getItemName(), categoryList.get(category).getItemCd());
    		formList.add(fldto);
    		    		
	     }
			
		return formList;
	}
//	/**
//	 * 年リストをフォーム用リストで作成
//	 * @author matuda
//	 * @param companyCd ：会社コード(必須）
//	 * @return フォーム用リスト
//	 */
//	public List<FormListDto> getSelOffiseFormList(Integer companyCd) throws ParseException {
//		
//		//フォーム用リスト生成
//		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
//		
//		//初回売上データ取得
//		List<OfficeDto> offiseList = this.officeDao.selectByCompanyCd(companyCd);
//		for( int offise = 0 ; offise < offiseList.size(); offise ++ ){
//			//初回～現年までの年リスト取得
//    		final FormListDto fldto = new FormListDto(offiseList.get(offise).getOfName(), offiseList.get(offise).getOfficeCd().toString());
//    		formList.add(fldto);
//    		    		
//	     }
//			
//		return formList;
//	}

	
	/**
	 * オフィス取得
	 * @return OfficeDto
	 */
	public OfficeDto selectOffice(Integer officeCd){
		return this.officeDao.selectById(officeCd);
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
	public String getBaseChartMapName() {
		return this.baseChartMapName;
	}
}
