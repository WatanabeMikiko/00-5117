/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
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
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.ui.TextAnchor;


/**
 * 来店動機分析
 *
 * @author ootsubo
 *
 */
public class Hmma02252GraphLogic extends Hmma022Logic {

	/**
	 * チャートサイズ（横）
	 */
	private final int chartWidth = 800;
	/**
	 * チャートサイズ（縦）
	 */
	private final int chartHeight = 600;

	/**
	 * ツールチップタグ
	 */
	private String chartMapTag;

	/**
	 * ツールチップタグ名
	 */
	private String chartMapName;

	/**
	 * 動機が設定されていないデータのダミーの動機コード
	 */
	private final String NOT_SET_DOUKI_CD = "0";

	/**
	 * 汎用マスタ DAO
	 */
	public transient HanyouMastDao hanyouMastDao;

	/**
	 * 会社別汎用マスタ DAO
	 */
	public transient CHanyouMastDao cHanyouMastDao;

	/**
	 * 来店動機分析 DAO
	 */
	public transient RaitenDoukiAnalyzeDao raitenDoukiAnalyzeDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 商品 DAO
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 店舗DAO
	 */
	public transient OfficeDao officeDao;

	/**
	 * 初回来店営業日DAO
	 */
	public transient FirstVisitOpenDateDao firstVisitOpenDateDao;

	/**
	 * 日別売上集計
	 */
	public transient SalesDailySummaryDao salesDailySummaryDao;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * 年代リスト取得
	 * @return
	 */
	public List<FormListDto> getGenerationKbnList(Integer companyCd) {

		return this.generationLogic.getFormList(companyCd);
	}

	/**
	 * 来店動機リスト取得
	 *
	 * @param companyCd
	 * @return List<CHanyouMastDto>
	 */
	public List<CHanyouMastDto> getDoukiList( Integer companyCd ) {
		return this.cHanyouMastDao.selectByHanyouCd( companyCd, HmConst.HCD_RAITEN_CD );
	}

	/**
	 * 来店動機リスト(店舗ごと)取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return List<CHanyouMastDto>
	 */
	public List<CHanyouMastDto> getOfficeDoukiList( Integer companyCd, Integer officeCd ) {
		return this.cHanyouMastDao.selectRaitenDokiListByOfficeCd( companyCd, officeCd, HmConst.HCD_RAITEN_CD );
	}

	/**
	 * 商品情報取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoods(final Integer companyCd, final String goodsId){

		return this.goodsDao.selectById2( companyCd, goodsId );
	}

	/**
	 * 指定条件での売上件数の有無
	 * @param page
	 * @param officeCd
	 * @return
	 */
	public boolean isTermSales( Hmma02252GraphPage page, Integer officeCd ) {

		int cnt = this.raitenDoukiAnalyzeDao.selectSalesCount( page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" ), GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" ), page.kyaSex, page.generationKbn, page.mcGoodsId );
		return cnt == 0 ? false : true;
	}

	/**
	 * 指定条件での売上件数の有無
	 * @param page
	 * @return
	 */
	public boolean isTermSalesTenpoGroup( Hmma02252GraphPage page ) {

		int cnt = this.raitenDoukiAnalyzeDao.selectSalesCountByTenpoGroup(
				page.getHansokuUserDto().getCompanyCd(), Integer.valueOf( page.schTenpoGroup ), GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" ), GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" ), page.kyaSex, page.generationKbn, page.mcGoodsId );
		return cnt == 0 ? false : true;
	}

	/**
	 * 来店動機集計データ取得
	 *
	 * @param page
	 * @param officeCd
	 * @return List<RaitenDoukiAnalyzeDto>
	 * @throws ParseException
	 */
	public List<Object> getDoukiDataList( Hmma02252GraphPage page, Integer officeCd ) throws ParseException {

		// 指定期間の日付情報取得
		List<RaitenDoukiAnalyzeDto> raitenDoukiAnalyzeDtoList = this.raitenDoukiAnalyzeDao.selectDays( page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" ), GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" ) );

//		//所属店舗顧客検索機能を利用していれば店舗別検索
//		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(page.getHansokuUserDto().getCompanyCd());


		//初回動機、売上時来店動機どれを出力するか
		String selectKbn = getSelectKbn(page.getHansokuUserDto().getCompanyCd(), page.doukiSelectKbn);

		List<RaitenDoukiAnalyzeDto> dataList = null;
		//「初回来店動機のみ」を選択したが、複数店舗の登録があり、「所属店舗顧客検索機能」を利用してない
		if ("3".equals(selectKbn)) {
			dataList = new ArrayList<RaitenDoukiAnalyzeDto>();
		} else {

			try {

				//テンポラリテーブル作成
				this.salesDailySummaryDao.createHmma02103STaskSalesTemp(page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToStr(page.analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(page.analyzeEnd, "yyyyMMdd"));
				this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();

//				//初回来店営業日登録
//		//		this.firstVisitOpenDateDao.deleteOpenDateReturned(
//		//				page.getHansokuUserDto().getCompanyCd(), GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.insertOpenDateRange(
//						page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.deleteOpenDateRange(
//						page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.updateOpenDateRange(
//						page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
				boolean singleOffice = isSingleOffice(page.getHansokuUserDto().getCompanyCd());
				// 指定期間の来店動機データを取得
				dataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiData( page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" ), GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" ), page.kyaSex, page.generationKbn, page.mcGoodsId, selectKbn, singleOffice);

			} finally {

				//テンポラリテーブル削除
				this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
			}

		}

		// 来店動機マスタデータリスト取得
		List<CHanyouMastDto> doukiItems = this.getOfficeDoukiList( page.getHansokuUserDto().getCompanyCd(), officeCd );
		// マスタデータリストの最後尾に、来店動機 "未設定" 用のDTOを追加
		CHanyouMastDto tempDto = new CHanyouMastDto();
		tempDto.setItemCd( NOT_SET_DOUKI_CD );
		doukiItems.add( tempDto );

		// 期間合計値格納マップ
		LinkedHashMap<String, Integer> totalMap = new LinkedHashMap<String, Integer>( this.getTotalMapObject( doukiItems ) );

		// 指定期間の日付リスト単位でループ
		for( RaitenDoukiAnalyzeDto raitenDoukiAnalyzeDto : raitenDoukiAnalyzeDtoList ) {
			// 来店動機ごとの件数を 画面表示オブジェクトに格納
			raitenDoukiAnalyzeDto.setAllDataItems( this.setData( raitenDoukiAnalyzeDto, doukiItems, dataList, totalMap, false ) );
		}

		// 期間合計値を マップからリストに代入
		List<CHanyouMastDto> dataTotalItems = this.setTotalList( totalMap );

		// 戻り値格納
		List<Object> ret = new ArrayList<Object>();
		ret.add( dataTotalItems );

		return ret;
	}

	/**
	 * 店舗が１つでtrue
	 * @param companyCd
	 * @return
	 */
	private boolean isSingleOffice(Integer companyCd) {

		//店舗が１つ
		List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd(companyCd);
		if (officeDtoList.size() == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 画面の入力、所属店舗顧客検索設定、登録店舗数により以下を返す
	 * 0:会計時来店動機のみ
	 * 1:初回来店動機のみ
	 * 2:初回と会計時の来店動機
	 * 3:画面で「初回来店動機のみ」を選択したが、複数店舗の登録があり、「所属店舗顧客検索機能」を利用してない
	 *
	 * @param companyCd
	 * @param doukiSelect
	 * @return
	 */
	private String getSelectKbn(Integer companyCd, String doukiSelect) {

		//初回来店動機のみ、初回と会計時の来店動機
		if ("1".equals(doukiSelect) || "2".equals(doukiSelect)) {

    		//所属店舗顧客検索機能を利用
    		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);
    		if (psmcDto == null || !psmcDto.isKokyakuOfficeSearchFlag()) {

    			if (isSingleOffice(companyCd)) {
    				return doukiSelect;
    			} else {
    				if ("1".equals(doukiSelect)) {
    					return "3";
    				} else {
    					return "0";
    				}
    			}
    		} else {

   				return doukiSelect;
    		}

    	//会計時来店動機のみ
		} else {
			return doukiSelect;
		}
	}

	/**
	 * 来店動機集計データ取得
	 *
	 * @param page
	 * @return List<RaitenDoukiAnalyzeDto>
	 * @throws ParseException
	 */
	public List<Object> getDoukiDataListByTenpoGroup( Hmma02252GraphPage page) throws ParseException {
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		Integer tenpoGroup = Integer.valueOf( page.schTenpoGroup );

		// 店舗リストを取得する
		List<OfficeDto> OfficeDto = officeDao.selectByTenpoGroupNo(companyCd, tenpoGroup);

//		//所属店舗顧客検索機能を利用していれば店舗別検索
//		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(page.getHansokuUserDto().getCompanyCd());

		List<RaitenDoukiAnalyzeDto> raitenDoukiAnalyzeDtoList = new ArrayList<RaitenDoukiAnalyzeDto>();
		RaitenDoukiAnalyzeDto raitenDoukiAnalyzeDto = null;
		for(OfficeDto mapping : OfficeDto) {
			raitenDoukiAnalyzeDto = new RaitenDoukiAnalyzeDto();
			raitenDoukiAnalyzeDto.setOfficeCd(mapping.getOfficeCd());
			raitenDoukiAnalyzeDto.setOfName(mapping.getOfNameShort() != null ? mapping.getOfNameShort() : mapping.getOfName());
			raitenDoukiAnalyzeDtoList.add(raitenDoukiAnalyzeDto);
		}

		List<RaitenDoukiAnalyzeDto> dataList = null;

		//初回動機、売上時来店動機どれを出力するか
		String selectKbn = getSelectKbn(companyCd, page.doukiSelectKbn);

		//「初回来店動機のみ」を選択したが、複数店舗の登録があり、「所属店舗顧客検索機能」を利用してない
		if ("3".equals(selectKbn)) {
			dataList = new ArrayList<RaitenDoukiAnalyzeDto>();
		} else {

			try {

				//テンポラリテーブル作成
				this.salesDailySummaryDao.createHmma02103STaskSalesTemp(page.getHansokuUserDto().getCompanyCd(), null, GrDate.timestampToStr(page.analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(page.analyzeEnd, "yyyyMMdd"));
				this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();

//				//初回来店営業日登録
//			//	this.firstVisitOpenDateDao.deleteOpenDateReturned(
//			//			companyCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.insertOpenDateRange(
//						companyCd, null, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.deleteOpenDateRange(
//						companyCd, null, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.updateOpenDateRange(
//						companyCd, null, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));

			} finally {

				//テンポラリテーブル削除
				this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
			}

			boolean singleOffice = isSingleOffice(companyCd);
			Integer singleOfficeCd = null;
			if (singleOffice) {
				List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd(companyCd);
				singleOfficeCd = officeDtoList.get(0).getOfficeCd();
			}

			// 指定期間の来店動機データを取得
			dataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiDataByTenpoGroup(
					page.getHansokuUserDto().getCompanyCd(), tenpoGroup, GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" ), GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" ), page.kyaSex, page.generationKbn, page.mcGoodsId, selectKbn, singleOffice, singleOfficeCd);
		}

		// 来店動機マスタデータリスト取得
		List<CHanyouMastDto> doukiItems = this.getDoukiList( page.getHansokuUserDto().getCompanyCd() );
		// マスタデータリストの最後尾に、来店動機 "未設定" 用のDTOを追加
		CHanyouMastDto tempDto = new CHanyouMastDto();
		tempDto.setItemCd( NOT_SET_DOUKI_CD );
		doukiItems.add( tempDto );

		// 期間合計値格納マップ
		LinkedHashMap<String, Integer> totalMap = new LinkedHashMap<String, Integer>( this.getTotalMapObject( doukiItems ) );

		// 指定期間の日付リスト単位でループ
		for( RaitenDoukiAnalyzeDto dto : raitenDoukiAnalyzeDtoList ) {
			// 来店動機ごとの件数を 画面表示オブジェクトに格納
			raitenDoukiAnalyzeDto.setAllDataItems( this.setData( dto, doukiItems, dataList, totalMap, true ) );
		}

		// 期間合計値を マップからリストに代入
		List<CHanyouMastDto> dataTotalItems = this.setTotalList( totalMap );

		// 戻り値格納
		List<Object> ret = new ArrayList<Object>();
		ret.add( dataTotalItems );

		return ret;
	}

	/**
	 * 来店動機ごとの件数をリストに格納
	 *
	 * @return
	 */
	private List<CHanyouMastDto> setData(
			RaitenDoukiAnalyzeDto raitenDoukiAnalyzeDto, List<CHanyouMastDto> dataItems,
			List<RaitenDoukiAnalyzeDto> dataList, LinkedHashMap<String, Integer> totalMap, boolean isTenpoGroup ) {

		for( RaitenDoukiAnalyzeDto data : dataList ) {

			boolean isSetting = false;

			if(isTenpoGroup) {
				isSetting = raitenDoukiAnalyzeDto.getOfficeCd().equals(data.getOfficeCd());
			} else {
				isSetting = raitenDoukiAnalyzeDto.getSalesDate().equals( data.getSalesDate() );
			}

			if( isSetting ) {

				raitenDoukiAnalyzeDto.setSalFlg( true );

				for( CHanyouMastDto cHanyouMastDto : dataItems ) {

					if( cHanyouMastDto.getItemCd() != null && cHanyouMastDto.getItemCd().equals( data.getSalDouki() ) == true ) {
						cHanyouMastDto.setCount( data.getCount() );
						int total = totalMap.get( cHanyouMastDto.getItemCd() );
						totalMap.put( cHanyouMastDto.getItemCd(), total + data.getCount() );
						break;
					} else if( cHanyouMastDto.getItemCd() == null && data.getSalDouki() == null ) {
						cHanyouMastDto.setCount( data.getCount() );
						int total = totalMap.get( NOT_SET_DOUKI_CD );
						totalMap.put( NOT_SET_DOUKI_CD, total + data.getCount() );
						break;
					}
				}
			}

			if(isTenpoGroup) {
				if( !raitenDoukiAnalyzeDto.getOfficeCd().equals(data.getOfficeCd())) {
					break;
				}
			} else {
				if( raitenDoukiAnalyzeDto.getSalesDate().compareTo( data.getSalesDate() ) < 0 ) {
					break;
				}
			}
		}

		return dataItems;
	}

	/**
	 * 性別ごとの期間合計値を格納するマップ生成
	 * @param doukiItems
	 * @return
	 */
	private LinkedHashMap<String, Integer> getTotalMapObject( List<CHanyouMastDto> doukiItems ) {

		LinkedHashMap<String, Integer> totalMap = new LinkedHashMap<String, Integer>();

		for( CHanyouMastDto cHanyouMastDto : doukiItems ) {

			totalMap.put( cHanyouMastDto.getItemCd(), 0 );
		}

		return totalMap;
	}

	/**
	 * 期間合計リスト作成
	 * @param map
	 * @return
	 */
	private List<CHanyouMastDto> setTotalList( LinkedHashMap<String, Integer> map ) {

		List<CHanyouMastDto> totalItems = new ArrayList<CHanyouMastDto>();

		for(Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator(); iterator.hasNext();) {

		    Map.Entry<String, Integer> entry = (Map.Entry<String, Integer>)iterator.next();
		    CHanyouMastDto cHanyouMastDto = new CHanyouMastDto();
		    cHanyouMastDto.setItemCd( entry.getKey() );
		    cHanyouMastDto.setCount( entry.getValue() );
		    totalItems.add( cHanyouMastDto );
		}

		return totalItems;
	}

	/**
	 * 単純集計のチャート画像作成
	 *
	 * @param companyCd
	 * @param enqqNo
	 * @return
	 * @throws IOException
	 */
	public String createSimpleChartJpeg( final Hmma02252GraphPage page, final List<CHanyouMastDto> dataTotalItems, final String tmpFolder ) throws IOException {

		// ディレクトリの作成
		GrFile.makeDirectory( tmpFolder );

		JFreeChart chart = this.createSimpleChart( page, dataTotalItems, "来店動機別客数", page.numberDspFlg );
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
	 * 単純集計のチャート作成
	 *
	 * @return
	 * @throws IOException
	 */
	public JFreeChart createSimpleChart( final Hmma02252GraphPage page, final List<CHanyouMastDto> dataTotalItems, final String title, boolean numberDspFlg ) throws IOException {

		DefaultKeyedValues values = new DefaultKeyedValues();
		for( CHanyouMastDto cHanyouMastDto : dataTotalItems ) {
			CHanyouMastDto tempDto = this.cHanyouMastDao.selectById( page.getHansokuUserDto().getCompanyCd(), HmConst.HCD_RAITEN_CD, cHanyouMastDto.getItemCd() );
			String itemName = tempDto == null ? "未設定" : tempDto.getItemName();
			values.addValue( itemName, cHanyouMastDto.getCount() );
		}

		final  CategoryDataset categoryData = DatasetUtilities.createCategoryDataset( "客数", values );
		JFreeChart chart =
			ChartFactory.createBarChart3D(
				title,								// タイトル
				"",     							// categoryAxisLabel（縦軸、Y軸のラベル）
				"",       							// valueAxisLabel（横軸、X軸のラベル）
				categoryData,
				PlotOrientation.VERTICAL,
				false,	      						// legend
				true,								// Tooltips
				false								// URLs
				);

		chart.getTitle().setFont( new Font( "MSGothic", Font.PLAIN, 18) );
		final CategoryPlot plot = chart.getCategoryPlot();
		final CategoryAxis cAxis = plot.getDomainAxis();
		cAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		cAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		final ValueAxis vAxis = plot.getRangeAxis();
		vAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());//目盛の整数表示
		vAxis.setLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		vAxis.setTickLabelFont( new Font( "MSGothic", Font.PLAIN, 10 ) );
		final CategoryAxis domainAxis = plot.getDomainAxis();
		domainAxis.setCategoryLabelPositions(
				CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 2));

		if( numberDspFlg ){
			//数値表示設定
			//棒グラフオプション
			final BarRenderer renderer = (BarRenderer)plot.getRenderer();
			/*グラフ上部に数値の表示*/
			// グラフバー上部に数字を出力する方法
			renderer.setBaseItemLabelFont( new Font( "MSGothic", Font.PLAIN, 12 ));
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

		}

		return chart;

	}

	/**
	 * ツールチップタグ
	 * @return chartMapTag
	 */
	public String getChartMapTag() {
		return chartMapTag;
	}

	/**
	 * ツールチップタグ名
	 * @return chartMapName
	 */
	public String getChartMapName() {
		return chartMapName;
	}
}
