/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.labels.StandardPieToolTipGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.ui.RectangleInsets;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqCrossTotalDao;
import jp.co.groony.hm.dao.EnqOneqAnsitemDao;
import jp.co.groony.hm.dao.EnqSimpleTotalDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.ReplyAnswerDao;
import jp.co.groony.hm.dto.EnqCrossTotalDto;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqSimpleTotalDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * アンケート集計ロジック
 * @author ikemoto
 *
 */
public class EnqTotalChartLogic extends HmmaLogic {

	/**
	 * チャートサイズ（横）
	 */
	private int chartWidth = 700;
	/**
	 * チャートサイズ（縦）
	 */
	private int chartHeight = 400;

	/**
	 * アンケート単純集計TBL DAO
	 */
	public EnqSimpleTotalDao enqSimpleTotalDao;

	/**
	 * アンケートクロス集計TBL DAO
	 */
	public EnqCrossTotalDao enqCrossTotalDao;

	/**
	 * 汎用マスタTBL DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * アンケート返答内容TBL DAO
	 */
	public ReplyAnswerDao replyAnswerDao;

	/**
	 * アンケート回答TBL DAO
	 */
	public EnqOneqAnsitemDao enqOneqAnsitemDao;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * ツールチップタグ
	 */
	private String chartMapTag;

	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;

	/**
	 * 単純集計のデータ取得
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 */
	public List<EnqSimpleTotalDto> getSimpleData(Integer companyCd, Integer enqqNo) {


		return enqSimpleTotalDao.selectTotal(companyCd, enqqNo);
	}

	/**
	 * クロス集計のデータ取得
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @param enqBitemKbn
	 * @return
	 */
	public List<EnqCrossTotalTableDto> getCrossTableData(Integer companyCd, Integer enqqNo, String enqBitemKbn) {

		List<EnqCrossTotalTableDto> tableDataList = new ArrayList<EnqCrossTotalTableDto>();
		/*ヘッダ情報*/
		EnqCrossTotalTableDto headerDto = new EnqCrossTotalTableDto();
		List<FormListDto> headerRow = new ArrayList<FormListDto>();
        //基本項目名の出力
        String bItemNm = this.labelHelper.getLabelValue(enqBitemKbn);
        headerRow.add(new FormListDto(bItemNm, ""));
        //回答凡例
        List<EnqOneqAnsitemDto> aItems = enqOneqAnsitemDao.selByEnqqNo(companyCd, enqqNo);
        //回答凡例の出力
		for(EnqOneqAnsitemDto aItemDto : (List<EnqOneqAnsitemDto>) aItems){
			headerRow.add(new FormListDto(aItemDto.getAitemText(), ""));
		}
		headerDto.setEnqCrossTotalItems(headerRow);
		tableDataList.add(headerDto);
		/*ヘッダ情報*/

        NumberFormat exObject1 = NumberFormat.getNumberInstance();
        NumberFormat exObject2 = NumberFormat.getPercentInstance();
        //基本項目のリスト

		List<FormListDto> bItems;
		if (HmConst.HCD_GENERATION_KBN.equals(enqBitemKbn)) {
			bItems = this.generationLogic.getFormList(companyCd);
		}
		else {
			bItems = this.hmCommonLogic.getFormList(null, enqBitemKbn);
		}
		for(FormListDto fDto : (List<FormListDto>) bItems) {
    		EnqCrossTotalTableDto dataDto = new EnqCrossTotalTableDto();
    		List<FormListDto> dataRow = new ArrayList<FormListDto>();
			//縦軸項目
    		dataRow.add(new FormListDto(fDto.getLabel(), ""));
			//基本項目ごとの集計結果
			List<EnqCrossTotalDto> totalList = enqCrossTotalDao.selectTotal(companyCd, enqqNo, enqBitemKbn, fDto.getValue());
			for(EnqCrossTotalDto ctDto : (List<EnqCrossTotalDto>) totalList){
    			//％
                dataRow.add(
                		new FormListDto(exObject2.format(ctDto.getTotalRate()/100f) + " (" + exObject1.format(ctDto.getTotalCnt()) + "）", ""));
			}
			//集計結果が無い場合は０を出力
			if (totalList.size() == 0) {
				for(int i = 0; i < aItems.size(); i++){
        			//％
                    dataRow.add(new FormListDto(exObject2.format(0f) + " (0）", ""));
				}
			}
			dataDto.setEnqCrossTotalItems(dataRow);
			tableDataList.add(dataDto);
		}

		return tableDataList;
	}

	/**
	 * 回答数の取得
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 */
	public BigDecimal getAnswerCnt(Integer companyCd, Integer enqqNo) {

		return replyAnswerDao.selectCount(companyCd, enqqNo);
	}

	/**
	 * 単純集計のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createSimpleChartJpeg(Integer companyCd, Integer enqqNo, String title, String tmpFolder, boolean httpPathFlg) throws IOException {

// 20100326 Hamada Add Start
//		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		String tmpName = HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
//		GrFile.makeDirectory(dir);
		GrFile.makeDirectory(dir + tmpName);
// 20100326 Hamada Add End

		JFreeChart chart = this.createSimpleChart(companyCd, enqqNo, title);

		String fileName = GrStr.getRandomStr() + ".jpg";
// 20100326 Hamada Add Start
//		String imgFile = dir + File.separator + fileName;
		String imgFile = dir + tmpName + File.separator + fileName;
// 20100326 Hamada Add End

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
        ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight, objCri);
        this.chartMapName = "map_" + enqqNo;
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);

        if (httpPathFlg) {
//    		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//    			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
			return tmpName+	File.separator + fileName;
        } else {
        	return imgFile;
        }
	}

// 20100330 Hamada Add Start
	/**
	 * 引数を一文字ずつ分解し改行コードを入れる
	 * @param convChar
	 * @return
	 */
	public String convVticlChar(String convChar) {
		String str1 = "";
		String str2 = "";

		str1 = convChar ;
		for (Integer loopCount = 0; loopCount < str1.length(); loopCount++) {
			str2 = str2 + str1.substring(loopCount,loopCount+1) + "\r\n";
		}

		//2010/08/09 ikemoto 「ー」が有れば「｜」に変える
		str2 = str2.replaceAll("ー", "｜");

		return str2;
	}
// 20100330 Hamada Add End

	/**
	 * 単純集計のチャート作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createSimpleChart(Integer companyCd, Integer enqqNo, String title) throws IOException {

        DefaultKeyedValues values = new DefaultKeyedValues();

		List<EnqSimpleTotalDto> dtoList = this.getSimpleData(companyCd, enqqNo);
		for(EnqSimpleTotalDto totalDto : (List<EnqSimpleTotalDto>) dtoList){
//			values.addValue(new String(totalDto.getAitemText()), totalDto.getTotalCnt());
			values.addValue(new String(convVticlChar(totalDto.getAitemText())), totalDto.getTotalCnt());
		}

        CategoryDataset categoryData = DatasetUtilities.createCategoryDataset("", values);

        // 3D
        JFreeChart chart = ChartFactory.createBarChart3D(
                title,		//タイトル
                "",     //categoryAxisLabel （縦軸、Y軸のラベル）
                "",       //valueAxisLabel（横軸、X軸のラベル）
                categoryData,
                PlotOrientation.VERTICAL,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

        //chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        // 文字数によるフォントサイズ設定
        if (title.length() <= 30) {
            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        } else if (title.length() > 30 && title.length() <= 60 ) {
        	//2010/08/04 ikemoto タイトルが長くなると改行されるのでフォントを小さくする
        	/*
        	if ((int)(100/(title.length()*0.1)) > 25) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        	} else {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
        	}
        	*/
        	if ((int)(100/(title.length()*0.1)) > 20 && (int)(100/(title.length()*0.1)) < 40) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 20));
        	} else if ((int)(100/(title.length()*0.1)) > 40) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 15));
        	} else {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
        	}

        } else {
            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 13));
        }


        //LegendTitle lt = chart.getLegend();
        //lt.setItemFont(new Font("MSGothic", Font.PLAIN, 9));


        CategoryPlot plot = chart.getCategoryPlot();

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 15;
        int itemSize = dtoList.size();
        itemFontSize -= itemSize/2;

        CategoryAxis cAxis = plot.getDomainAxis();
        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

        // 1文字だと文字数ちょうどの場合と省略文字の高さが違うため2文字分多く設定し2文字隠す
        cAxis.setMaximumCategoryLabelLines(22);
        chart.setPadding(new RectangleInsets(5,5,-10,5));


        //cAxis.setCategoryLabelPositions(
        //		CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));
        //cAxis.setMaximumCategoryLabelWidthRatio(0.5f);


        ValueAxis vAxis = plot.getRangeAxis();
        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

        vAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());//目盛の整数表示

        /*
        final BarRenderer renderer = (BarRenderer)plot.getRenderer();
        // グラフバー内に数字を出力する方法
        renderer.setItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setItemLabelsVisible(true);
        renderer.setItemLabelPaint(Color.BLUE);
        //数値表示の設定（下図参照）
        renderer.setPositiveItemLabelPosition(
            new ItemLabelPosition(ItemLabelAnchor.OUTSIDE1, TextAnchor.BASELINE_RIGHT));
        //負の数の設定
        renderer.setNegativeItemLabelPosition(
            new ItemLabelPosition(ItemLabelAnchor.CENTER, TextAnchor.CENTER));
        */

		return chart;
	}

	/**
	 * クロス集計のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createCrossChartJpeg(Integer companyCd, Integer enqqNo,
			String enqBitemKbn, String title, String tmpFolder, boolean httpPathFlg) throws IOException {

// 20100329 Hamada Add Start
//		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;
		String tmpName = HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
//		GrFile.makeDirectory(dir);
		GrFile.makeDirectory(dir+tmpName);

//		 20100329 Hamada Add End

		JFreeChart chart = this.createCrossChart(companyCd, enqqNo, enqBitemKbn, title);
		String fileName = GrStr.getRandomStr() + ".jpg";
// 20100329 Hamada Add Start
//		String imgFile = dir + File.separator + fileName;
		String imgFile = dir + tmpName + File.separator + fileName;
// 20100329 Hamada Add End
		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());

		//都道府県別の場合は縦幅を長く
        if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)) {
        	ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight+450, objCri);
        } else {
        	ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight, objCri);
        }

        this.chartMapName = "map_" + enqqNo + "_" + enqBitemKbn;
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);

        if (httpPathFlg) {
// 20100329 Hamada Add Start
//    		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//    			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
    		return tmpName+	File.separator + fileName;
// 20100329 Hamada Add End
        } else {
        	return imgFile;
        }
	}

// 20100326 Hamada Add Start
	/**
	 * クロス集計の円グラフチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createCrossChartCircleJpeg(Integer companyCd, Integer enqqNo,
			String enqBitemKbn, String title, String tmpFolder, boolean httpPathFlg, String itemCd) throws IOException {

//		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;
		String tmpName = HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir + tmpName);

		JFreeChart chart = this.createCrossChartCircle(companyCd, enqqNo, enqBitemKbn, title, itemCd);
		String fileName = GrStr.getRandomStr() + ".jpg";
		String imgFile = dir + tmpName + File.separator + fileName;

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());

		//都道府県別の場合は縦幅を長く
//        if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)) {
//        	ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight+450, objCri);
//        } else {
//        	ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight, objCri);
//        }

    	ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight, objCri);


        this.chartMapName = "map_" + enqqNo + "_" + enqBitemKbn;
        this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);

        if (httpPathFlg) {
//    		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//    			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
    		return tmpName+	File.separator + fileName;
        } else {
        	return imgFile;
        }

	}
// 20100326 Hamada Add End


	/**
	 * クロス集計のチャート作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createCrossChart(Integer companyCd, Integer enqqNo, String enqBitemKbn, String title) throws IOException {

		DefaultCategoryDataset dataset  = new DefaultCategoryDataset();

        //基本項目名
        String bItemNm = this.labelHelper.getLabelValue(enqBitemKbn);

        //基本項目のリスト
		List<FormListDto> bItems;
		if (HmConst.HCD_GENERATION_KBN.equals(enqBitemKbn)) {
			bItems = this.generationLogic.getFormList(companyCd);
		}
		else {
			bItems = this.hmCommonLogic.getFormList(null, enqBitemKbn);
		}
		for(FormListDto fDto : (List<FormListDto>) bItems) {
			//縦軸項目
			String whname = fDto.getLabel();
			//基本項目ごとの集計結果
			List<EnqCrossTotalDto> totalList = enqCrossTotalDao.selectTotal(companyCd, enqqNo, enqBitemKbn, fDto.getValue());
			for(EnqCrossTotalDto ctDto : (List<EnqCrossTotalDto>) totalList){
                dataset.addValue(ctDto.getTotalRate(), ctDto.getAitemText(), whname);

			}

		}

		String strTitle = "";
		if (title != "") {
			strTitle = title + "\n（" + bItemNm + "別）";
		}


        JFreeChart chart = ChartFactory.createStackedBarChart3D(
        													strTitle,
                                                            "",
                                                            "",
                                                            dataset,
                                                            PlotOrientation.HORIZONTAL,
                                                            true,
                                                            true,
                                                            false);

           CategoryPlot plot = chart.getCategoryPlot();
           plot.setBackgroundPaint(new Color((int)200,(int)200,(int)255));
           //plot.setAxisOffset(new Spacer(Spacer.ABSOLUTE, 5.0, 5.0, 5.0, 5.0));


           CategoryAxis domainAxis = plot.getDomainAxis();
           ValueAxis    valueAxis  = plot.getRangeAxis();
           domainAxis.setLowerMargin(0.02);
           domainAxis.setUpperMargin(0.02);
           domainAxis.setCategoryMargin(0.2);
           valueAxis.setLowerMargin(0.5);
           /*
           BarRenderer3D renderer = new StackedBarRenderer3D();
           renderer.setBaseOutlinePaint(Color.BLACK);
           renderer.setWallPaint(Color.gray);
           renderer.setSeriesPaint(0, new Color((float)0, (float)0   ,(float)1, (float)1.0));
           renderer.setSeriesPaint(1, new Color((float)0, (float)1   ,(float)0, (float)1.0));
           renderer.setSeriesPaint(2, new Color((float)1, (float)0   ,(float)0, (float)1.0));
           renderer.setSeriesPaint(3, new Color((float)1, (float)1   ,(float)0, (float)1.0));
           plot.setRenderer(renderer);
           */
           chart.setBackgroundPaint(new GradientPaint(0,
                                                      0,
                                                      new Color((int)248,(int)248,(int)255),
                                                      400,
                                                      300,
                                                      new Color((int)200,(int)200,(int)255)));


//            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
            // 文字数によるフォントサイズ設定
            if (title.length() <= 30) {
                chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
            } else if (title.length() > 30 && title.length() <= 60 ) {
            	//2010/08/04 ikemoto タイトルが長くなると改行されるのでフォントを小さくする
            	/*
            	if ((int)(100/(title.length()*0.1)) > 25) {
            		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
            	} else {
            		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
            	}
            	*/
            	if ((int)(100/(title.length()*0.1)) > 20 && (int)(100/(title.length()*0.1)) < 40) {
            		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 20));
            	} else if ((int)(100/(title.length()*0.1)) > 40) {
            		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 15));
            	} else {
            		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
            	}

            } else {
                chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 13));
            }

            LegendTitle lt = chart.getLegend();
            lt.setItemFont(new Font("MSGothic", Font.PLAIN, 15));

            CategoryAxis cAxis = plot.getDomainAxis();
            cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 15));
            cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 15));

            ValueAxis vAxis = plot.getRangeAxis();
            vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 15));
            vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 15));

    		return chart;
	}

// 20100329 Hamada Add Start

	/**
	 *
	 */
	public List<FormListDto> setHanyouMast(String enqBitemKbn) {
		return this.hmCommonLogic.getFormList(null, enqBitemKbn);
	}



// 20100329 Hamada Add End

// 20100326 Hamada Add Start
	/**
	 * クロス集計のチャート作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createCrossChartCircle(Integer companyCd, Integer enqqNo, String enqBitemKbn, String title ,String itemCd) throws IOException {

		DefaultPieDataset values = new DefaultPieDataset();

        //基本項目名
        String bItemNm = this.labelHelper.getLabelValue(enqBitemKbn);


        //基本項目のリスト
		List<FormListDto> bItems;
		if (HmConst.HCD_GENERATION_KBN.equals(enqBitemKbn)) {
			bItems = this.generationLogic.getFormList(companyCd);
		}
		else {
			bItems = this.hmCommonLogic.getFormList(null, enqBitemKbn);
		}
//		for(HanyouMastDto bItemDto : (List<HanyouMastDto>) bItems){
			//縦軸項目
//			String whname = bItemDto.getItemName();
			//基本項目ごとの集計結果
			List<EnqCrossTotalDto> totalList = enqCrossTotalDao.selectTotal(companyCd, enqqNo, enqBitemKbn, itemCd);
			for(EnqCrossTotalDto ctDto : (List<EnqCrossTotalDto>) totalList){
				values.setValue(new String(ctDto.getAitemText()), ctDto.getTotalRate());
			}
//		}

		// グラフ生成
        JFreeChart chart = ChartFactory.createPieChart3D(
        									title,		//タイトル
        									values,
        									false,      // legend
        									true,		//Tooltips
        									false);     //URLs
        //chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        // 文字数によるフォントサイズ設定
        if (title.length() <= 30) {
            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        } else if (title.length() > 30 && title.length() <= 60 ) {
        	//2010/08/04 ikemoto タイトルが長くなると改行されるのでフォントを小さくする
        	/*
        	if ((int)(100/(title.length()*0.1)) > 25) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        	} else {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
        	}
        	*/
        	if ((int)(100/(title.length()*0.1)) > 20 && (int)(100/(title.length()*0.1)) < 40) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 20));
        	} else if ((int)(100/(title.length()*0.1)) > 40) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 15));
        	} else {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
        	}
        } else {
            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 13));
        }

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelFont(new Font("MSGothic", Font.PLAIN, 12));
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));
        plot.setNoDataMessage(HmConst.GRAPH_NO_DATA);
        plot.setBackgroundPaint(Color.WHITE);
        plot.setToolTipGenerator(new StandardPieToolTipGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));

//        CategoryPlot plot = chart.getCategoryPlot();

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 15;
        int itemSize = bItems.size() ;
        itemFontSize -= itemSize/2;

   		return chart;
	}
// 20100326 Hamada Add End

// 20100329 Hamada Add Start
	/**
	 * クロス集計のチャート作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createCrossChartCircleJpeg(String title, DefaultPieDataset values, Integer listSize) throws IOException {

		// グラフ生成
        JFreeChart chart = ChartFactory.createPieChart3D(
        									title,		//タイトル
        									values,
        									false,      // legend
        									true,		//Tooltips
        									false);     //URLs
        chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelFont(new Font("MSGothic", Font.PLAIN, 12));
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));
        plot.setNoDataMessage(HmConst.GRAPH_NO_DATA);
        plot.setBackgroundPaint(Color.WHITE);
        plot.setToolTipGenerator(new StandardPieToolTipGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));

//        CategoryPlot plot = chart.getCategoryPlot();

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 15;
        int itemSize = listSize;
        itemFontSize -= itemSize/2;

		return chart;
	}

// 20100329 Hamada Add End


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
	public String createSimpleChartCircleJpeg(Integer companyCd, Integer enqqNo, String title, String tmpFolder, boolean httpPathFlg) throws IOException {
// 20100326 Hamada Add Start
//		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//		HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		String tmpName = HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
//		GrFile.makeDirectory(dir);
		GrFile.makeDirectory(dir + tmpName);

// 20100326 Hamada Add End

		JFreeChart chart = this.createSimpleChartCircle(companyCd, enqqNo, title);
		String fileName = GrStr.getRandomStr() + ".jpg";
// 20100326 Hamada Add Start
//		String imgFile = dir + File.separator + fileName;
		String imgFile = dir + tmpName + File.separator + fileName;
// 20100326 Hamada Add End

		// イメージを生成
		ChartRenderingInfo objCri=new ChartRenderingInfo(new StandardEntityCollection());
		ChartUtilities.saveChartAsJPEG(new File(imgFile), chart, chartWidth, chartHeight, objCri);
		this.chartMapName = "map_" + enqqNo;

		this.chartMapTag = ChartUtilities.getImageMap(this.chartMapName,objCri);

		if (httpPathFlg) {
// 20100326 Hamada Add Start
//			return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//				HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + "/" + tmpFolder + "/" + fileName;
			return tmpName+	File.separator + fileName;
// 20100326 Hamada Add End
		} else {
			return imgFile;
		}
	}

	/**
	 * 単純集計のチャート作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createSimpleChartCircle(Integer companyCd, Integer enqqNo, String title) throws IOException {

// 20100326 Hamada Add Start
//        DefaultKeyedValues values = new DefaultKeyedValues();
		DefaultPieDataset values = new DefaultPieDataset();
// 20100326 Hamada Add End

		List<EnqSimpleTotalDto> dtoList = this.getSimpleData(companyCd, enqqNo);
		for(EnqSimpleTotalDto totalDto : (List<EnqSimpleTotalDto>) dtoList){
// 20100326 Hamada Add Start
//			values.addValue(new String(totalDto.getAitemText()), totalDto.getTotalCnt());
			values.setValue(new String(totalDto.getAitemText()), totalDto.getTotalCnt());
// 20100326 Hamada Add End
		}
// 20100326 Hamada Add Start
//        CategoryDataset categoryData = DatasetUtilities.createCategoryDataset("", values);

        // 3D
        JFreeChart chart = ChartFactory.createPieChart3D(
                title,		//タイトル
                values,
                false,      // legend
                true,		//Tooltips
                false);     //URLs

//        chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        // 文字数によるフォントサイズ設定
        if (title.length() <= 30) {
            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        } else if (title.length() > 30 && title.length() <= 60 )  {
        	//2010/08/04 ikemoto タイトルが長くなると改行されるのでフォントを小さくする
        	/*
        	if ((int)(100/(title.length()*0.1)) > 25) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 25));
        	} else {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
        	}
        	*/
        	if ((int)(100/(title.length()*0.1)) > 20 && (int)(100/(title.length()*0.1)) < 40) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 20));
        	} else if ((int)(100/(title.length()*0.1)) > 40) {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 15));
        	} else {
        		chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, (int)(100/(title.length()*0.1))));
        	}
        } else {
            chart.getTitle().setFont(new Font("MSGothic", Font.PLAIN, 13));
        }

        //LegendTitle lt = chart.getLegend();
        //lt.setItemFont(new Font("MSGothic", Font.PLAIN, 9));

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelFont(new Font("MSGothic", Font.PLAIN, 12));
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));
        plot.setNoDataMessage(HmConst.GRAPH_NO_DATA);
        plot.setBackgroundPaint(Color.WHITE);
        plot.setToolTipGenerator(new StandardPieToolTipGenerator("{0} : {1}",new DecimalFormat("0"),new DecimalFormat("0")));

//        CategoryPlot plot = chart.getCategoryPlot();

         //横軸のフォントサイズを横軸の項目数により決定
        int itemFontSize = 15;
        int itemSize = dtoList.size();
        itemFontSize -= itemSize/2;

//        CategoryAxis cAxis = plot.getDomainAxis();
//        cAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));
//        cAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, itemFontSize));

//        ValueAxis vAxis = plot.getRangeAxis();
//        vAxis.setLabelFont(new Font("MSGothic", Font.PLAIN, 10));
//        vAxis.setTickLabelFont(new Font("MSGothic", Font.PLAIN, 10));

//      20100326 Hamada Add End

        /*
        final BarRenderer renderer = (BarRenderer)plot.getRenderer();
        // グラフバー内に数字を出力する方法
        renderer.setItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setItemLabelsVisible(true);
        renderer.setItemLabelPaint(Color.BLUE);
        //数値表示の設定（下図参照）
        renderer.setPositiveItemLabelPosition(
            new ItemLabelPosition(ItemLabelAnchor.OUTSIDE1, TextAnchor.BASELINE_RIGHT));
        //負の数の設定
        renderer.setNegativeItemLabelPosition(
            new ItemLabelPosition(ItemLabelAnchor.CENTER, TextAnchor.CENTER));
        */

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
