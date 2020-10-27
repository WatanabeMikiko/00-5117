/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.util.List;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.AxisLocation;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.RectangleEdge;

import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;



/**
 * 商品グループ別購買層分析グラフ ロジック
 * @author shirokawa
 *
 */
public class Hmma02226GraphLogic extends HmmaLogic {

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
	 * 商品グループ指定のチャート画像作成
	 * @author shirokawa;2010/07/02
	 * @param tmpFolder
	 * @param ggItems
	 * @param ggcaItems
	 * @param ggIndex
	 * @return
	 * @throws IOException
	 */
	public String createGoodsGroupChartJpeg(final String tmpFolder, final List<GoodsGroupDto> ggItems, final List<GoodsGroupConsumerAnalyzeDto> ggcaItems,final Integer ggIndex)throws IOException{

		DefaultCategoryDataset values = new DefaultCategoryDataset();

		//データ設定
		for(GoodsGroupConsumerAnalyzeDto ggcaDto : ggcaItems){
			// 2018/7/19 変更
			// values.addValue(Double.valueOf(ggcaDto.getGgcaGoodsGroupTotalItems().get(ggIndex)),ggItems.get(ggIndex).getGoodsGroupName(),ggcaDto.getGgcaConsumerKbnName());
			values.addValue(Double.valueOf(ggcaDto.getGgcaGoodsGroupTotalItems().get(ggIndex).getGgcaGoodsGroupTotal()),ggItems.get(ggIndex).getGoodsGroupName(),ggcaDto.getGgcaConsumerKbnName());
		}

		//チャート画像作成
		return this.createChart("商品グループ別購買層分析グラフ（" + ggItems.get(ggIndex).getGoodsGroupName() + "）","消費者種別", values, tmpFolder);
	}

	/**
	 * 商品グループ合計のチャート画像作成
	 * @author shirokawa;2010/07/02
	 * @param tmpFolder
	 * @param ggcaItems
	 * @return
	 * @throws IOException
	 */
	public String createGoodsGroupTotalChartJpeg(final String tmpFolder, final List<GoodsGroupConsumerAnalyzeDto> ggcaItems)throws IOException{

		DefaultCategoryDataset values = new DefaultCategoryDataset();

		//データ設定
		for(GoodsGroupConsumerAnalyzeDto ggcaDto : ggcaItems){
			values.addValue(Double.valueOf(ggcaDto.getGgcaTotal()),"商品グループ合計",ggcaDto.getGgcaConsumerKbnName());
		}

		//チャート画像作成
		return this.createChart("商品グループ別購買層分析グラフ（商品グループ合計）","消費者種別", values, tmpFolder);
	}

	/**
	 * 消費者種別指定のチャート画像作成
	 * @author shirokawa;2010/07/02
	 * @param tmpFolder
	 * @param ggItems
	 * @param ggcaItems
	 * @param ggIndex
	 * @return
	 * @throws IOException
	 */
	public String createConsumerChartJpeg(final String tmpFolder, final List<GoodsGroupDto> ggItems, final List<GoodsGroupConsumerAnalyzeDto> ggcaItems,final Integer ggcaIndex)throws IOException{

		GoodsGroupConsumerAnalyzeDto ggcaDto = ggcaItems.get(ggcaIndex);

		DefaultCategoryDataset values = new DefaultCategoryDataset();

		//データ設定
		for(Integer ggIndex = 0 ; ggIndex < ggItems.size() ; ggIndex++){
			// 2018/7/19 変更
			// values.addValue(Double.valueOf(ggcaDto.getGgcaGoodsGroupTotalItems().get(ggIndex)),ggcaDto.getGgcaConsumerKbnName(),ggItems.get(ggIndex).getGoodsGroupName());
			values.addValue(Double.valueOf(ggcaDto.getGgcaGoodsGroupTotalItems().get(ggIndex).getGgcaGoodsGroupTotal()),ggcaDto.getGgcaConsumerKbnName(),ggItems.get(ggIndex).getGoodsGroupName());
		}

		//チャート画像作成
		return this.createChart("商品グループ別購買層分析グラフ（" + ggcaDto.getGgcaConsumerKbnName() + "）","商品グループ", values, tmpFolder);
	}

	/**
	 * 消費者種別合計のチャート画像作成
	 * @author shirokawa;2010/07/02
	 * @param tmpFolder
	 * @param ggItems
	 * @param ggcaItems
	 * @param ggIndex
	 * @return
	 * @throws IOException
	 */
	// 2018/7/24 変更
	// public String createConsumerTotalChartJpeg(final String tmpFolder,final List<GoodsGroupDto> ggItems,final List<Integer> totalGgcaGoodsGroupTotalItems)throws IOException{
	public String createConsumerTotalChartJpeg(final String tmpFolder,final List<GoodsGroupDto> ggItems,final List<GoodsGroupConsumerAnalyzeInternalDto> totalGgcaGoodsGroupTotalItems)throws IOException{
		DefaultCategoryDataset values = new DefaultCategoryDataset();

		//データ設定
		for(Integer ggIndex = 0 ; ggIndex < ggItems.size() ; ggIndex++){
			// 2018/7/24 変更
			// values.addValue(Double.valueOf(totalGgcaGoodsGroupTotalItems.get(ggIndex)),"消費者種別合計",ggItems.get(ggIndex).getGoodsGroupName());
			values.addValue(Double.valueOf(totalGgcaGoodsGroupTotalItems.get(ggIndex).getGgcaGoodsGroupTotal()),"消費者種別合計",ggItems.get(ggIndex).getGoodsGroupName());
		}

		//チャート画像作成
		return this.createChart("商品グループ別購買層分析グラフ（消費者種別合計）","商品グループ", values, tmpFolder);
	}

	/**
	 * 全体のチャート画像作成
	 * @author shirokawa;2010/07/02
	 * @param tmpFolder
	 * @param ggItems
	 * @param ggcaItems
	 * @return
	 * @throws IOException
	 */
	public String createAllChartJpeg(final String tmpFolder, final List<GoodsGroupDto> ggItems, final List<GoodsGroupConsumerAnalyzeDto> ggcaItems) throws IOException {

		DefaultCategoryDataset values = new DefaultCategoryDataset();

		//データ設定
		for(GoodsGroupConsumerAnalyzeDto ggcaDto : ggcaItems){
			for(Integer index = 0 ; index < ggItems.size() ; index++){
				// 2018/7/19 変更
				// values.addValue(Double.valueOf(ggcaDto.getGgcaGoodsGroupTotalItems().get(index)),ggcaDto.getGgcaConsumerKbnName(),ggItems.get(index).getGoodsGroupName());
				values.addValue(Double.valueOf(ggcaDto.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupTotal()),ggcaDto.getGgcaConsumerKbnName(),ggItems.get(index).getGoodsGroupName());
			}
		}

		//チャート画像作成
		return this.createChart("商品グループ別購買層分析グラフ","商品グループ", values, tmpFolder);

	}

	/**
	 * チャート画像作成処理
	 * @author shirokawa;2010/07/02
	 * @param createName
	 * @param categoryName
	 * @param values
	 * @param tmpFolder
	 * @return
	 * @throws IOException
	 */
	private String createChart(final String createName,final String categoryName,final DefaultCategoryDataset values,final String tmpFolder)throws IOException{

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		JFreeChart chart = ChartFactory.createBarChart(
				createName,
				categoryName,
				"売上金額（円）",
				values,
				PlotOrientation.HORIZONTAL,
				false,
				true,
				false);  						// URLs

		chart.getTitle().setFont( new Font( "MSGothic", Font.PLAIN, 18) );
		final CategoryPlot plot = chart.getCategoryPlot();

		plot.setRangeAxisLocation(AxisLocation.BOTTOM_OR_LEFT);

		final CategoryAxis cAxis = plot.getDomainAxis();
		cAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		cAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		final ValueAxis vAxis = plot.getRangeAxis();
		vAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());//目盛の整数表示
		vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );

		final CategoryAxis domainAxis = plot.getDomainAxis();
		domainAxis.setCategoryLabelPositions(CategoryLabelPositions.STANDARD);

		//凡例セット
		LegendTitle legend = new LegendTitle(chart.getPlot());
		chart.addLegend(legend);
		//凡例書式
		legend.setItemFont(new Font("MSGothic", Font.PLAIN, 15));
		legend.setPosition(RectangleEdge.BOTTOM);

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
