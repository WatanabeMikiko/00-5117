/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.math.BigDecimal;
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

/**
 * 来店動機分析
 *
 * @author ootsubo
 *
 */
public class Hmma02252Logic extends Hmma022Logic {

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
	public List<FormListDto> getGenerationKbnList( Integer companyCd ) {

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
	 * 来店動機集計データ取得
	 *
	 * @param page
	 * @param officeCd
	 * @return List<RaitenDoukiAnalyzeDto>
	 * @throws ParseException
	 */
	public List<Object> getDoukiDataList( Hmma02252Page page, Integer officeCd ) throws ParseException {
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String strAnalyzeSta = GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" );
		String strAnalyzeEnd = GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" );

		// 指定期間の日付情報取得
		List<RaitenDoukiAnalyzeDto> raitenDoukiAnalyzeDtoList = this.raitenDoukiAnalyzeDao.selectDays( companyCd, officeCd, strAnalyzeSta, strAnalyzeEnd );

//		//所属店舗顧客検索機能を利用していれば店舗別検索
//		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);

		List<RaitenDoukiAnalyzeDto> mensDataList = null;
		List<RaitenDoukiAnalyzeDto> womensDataList = null;
		List<RaitenDoukiAnalyzeDto> othersDataList = null;
		List<RaitenDoukiAnalyzeDto> allDataList = null;

		//初回動機、売上時来店動機どれを出力するか
		String selectKbn = getSelectKbn(companyCd, page.doukiSelectKbn);

		//「初回来店動機のみ」を選択したが、複数店舗の登録があり、「所属店舗顧客検索機能」を利用してない
		if ("3".equals(selectKbn)) {
			mensDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
			womensDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
			othersDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
			allDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
		} else {

			try {

				//テンポラリテーブル作成
				this.salesDailySummaryDao.createHmma02103STaskSalesTemp(page.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToStr(page.analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(page.analyzeEnd, "yyyyMMdd"));
				this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();

//				//初回来店営業日登録
//			//	this.firstVisitOpenDateDao.deleteOpenDateReturned(
//			//			companyCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.insertOpenDateRange(
//						companyCd, officeCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.deleteOpenDateRange(
//						companyCd, officeCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
//				this.firstVisitOpenDateDao.updateOpenDateRange(
//						companyCd, officeCd, GrDate.timestampToDate(page.analyzeSta), GrDate.timestampToDate(page.analyzeEnd));
				boolean singleOffice = isSingleOffice(companyCd);
				// 指定期間の来店動機データを性別ごとに取得
				mensDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiData( companyCd, officeCd, strAnalyzeSta, strAnalyzeEnd, "1", page.generationKbn, page.mcGoodsId, selectKbn, singleOffice );
				womensDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiData( companyCd, officeCd, strAnalyzeSta, strAnalyzeEnd, "2", page.generationKbn, page.mcGoodsId, selectKbn, singleOffice );
				othersDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiData( companyCd, officeCd, strAnalyzeSta, strAnalyzeEnd, "9", page.generationKbn, page.mcGoodsId, selectKbn, singleOffice );
				allDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiData( companyCd, officeCd, strAnalyzeSta, strAnalyzeEnd, null, page.generationKbn, page.mcGoodsId, selectKbn, singleOffice );

			} finally {

				//テンポラリテーブル削除
				this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
			}
		}

		List<Object> ret = setRaitenDoukiData(
				companyCd, raitenDoukiAnalyzeDtoList, mensDataList, womensDataList, othersDataList, allDataList, false, officeCd);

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
	 * 来店動機集計データ取得(店舗グループ)
	 *
	 * @param page
	 * @param officeCd
	 * @return List<RaitenDoukiAnalyzeDto>
	 * @throws ParseException
	 */
	public List<Object> getDoukiDataTenpoGroupList( Hmma02252Page page ) throws ParseException {
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		Integer tenpoGroup = Integer.valueOf( page.schTenpoGroup );
		String strAnalyzeSta = GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" );
		String strAnalyzeEnd = GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" );

		List<RaitenDoukiAnalyzeDto> raitenDoukiAnalyzeDtoList = new ArrayList<RaitenDoukiAnalyzeDto>();
		// 店舗リストを取得する
		List<OfficeDto> OfficeDto = officeDao.selectByTenpoGroupNo(companyCd, tenpoGroup);

//		//所属店舗顧客検索機能を利用していれば店舗別検索
//		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);
		// 指定期間の来店動機データを性別ごとに取得
		List<RaitenDoukiAnalyzeDto> mensDataList = null;
		List<RaitenDoukiAnalyzeDto> womensDataList = null;
		List<RaitenDoukiAnalyzeDto> othersDataList = null;
		List<RaitenDoukiAnalyzeDto> allDataList = null;

		RaitenDoukiAnalyzeDto raitenDoukiAnalyzeDto = null;
		for(OfficeDto mapping : OfficeDto) {
			raitenDoukiAnalyzeDto = new RaitenDoukiAnalyzeDto();
			raitenDoukiAnalyzeDto.setOfficeCd(mapping.getOfficeCd());
			raitenDoukiAnalyzeDto.setOfName(mapping.getOfNameShort() != null ? mapping.getOfNameShort() : mapping.getOfName());
			raitenDoukiAnalyzeDtoList.add(raitenDoukiAnalyzeDto);
		}

		//初回動機、売上時来店動機どれを出力するか
		String selectKbn = getSelectKbn(companyCd, page.doukiSelectKbn);

		//「初回来店動機のみ」を選択したが、複数店舗の登録があり、「所属店舗顧客検索機能」を利用してない
		if ("3".equals(selectKbn)) {
			mensDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
			womensDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
			othersDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
			allDataList = new ArrayList<RaitenDoukiAnalyzeDto>();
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

			mensDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiDataByTenpoGroup(
					companyCd, tenpoGroup, strAnalyzeSta, strAnalyzeEnd, "1", page.generationKbn, page.mcGoodsId, selectKbn, singleOffice, singleOfficeCd );
			womensDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiDataByTenpoGroup(
					companyCd, tenpoGroup, strAnalyzeSta, strAnalyzeEnd, "2", page.generationKbn, page.mcGoodsId, selectKbn, singleOffice, singleOfficeCd );
			othersDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiDataByTenpoGroup(
					companyCd, tenpoGroup, strAnalyzeSta, strAnalyzeEnd, "9", page.generationKbn, page.mcGoodsId, selectKbn, singleOffice, singleOfficeCd );
			allDataList = this.raitenDoukiAnalyzeDao.selectRaitenDoukiDataByTenpoGroup(
					companyCd, tenpoGroup, strAnalyzeSta, strAnalyzeEnd, null, page.generationKbn, page.mcGoodsId, selectKbn, singleOffice, singleOfficeCd );
		}

		List<Object> ret = setRaitenDoukiData(
				companyCd, raitenDoukiAnalyzeDtoList, mensDataList, womensDataList, othersDataList, allDataList, true, null);

		return ret;
	}

	/**
	 * 来店動機データを設定する
	 * @param companyCd
	 * @param raitenDoukiAnalyzeDtoList
	 * @param mensDataList
	 * @param womensDataList
	 * @param othersDataList
	 * @param allDataList
	 * @param isTenpoGroup
	 * @return
	 */
	private List<Object> setRaitenDoukiData(Integer companyCd
			,List<RaitenDoukiAnalyzeDto> raitenDoukiAnalyzeDtoList
			,List<RaitenDoukiAnalyzeDto> mensDataList
			,List<RaitenDoukiAnalyzeDto> womensDataList
			,List<RaitenDoukiAnalyzeDto> othersDataList
			,List<RaitenDoukiAnalyzeDto> allDataList
			,boolean isTenpoGroup
			,Integer officeCd) {

		// 来店動機マスタデータリスト取得
		List<CHanyouMastDto> doukiItems = null;
		if(isTenpoGroup) {
			doukiItems = this.getDoukiList( companyCd );
		} else {
			doukiItems = this.getOfficeDoukiList(companyCd, officeCd);
		}
		// マスタデータリストの最後尾に、来店動機 "未設定" 用のDTOを追加
		CHanyouMastDto tempDto = new CHanyouMastDto();
		tempDto.setItemCd( NOT_SET_DOUKI_CD );
		doukiItems.add( tempDto );

		// 性別ごとの期間合計値格納マップ
		LinkedHashMap<String, Integer> mensTotalMap = new LinkedHashMap<String, Integer>( this.getTotalMapObject( doukiItems ) );
		LinkedHashMap<String, Integer> womensTotalMap = new LinkedHashMap<String, Integer>( this.getTotalMapObject( doukiItems ) );
		LinkedHashMap<String, Integer> othersTotalMap = new LinkedHashMap<String, Integer>( this.getTotalMapObject( doukiItems ) );
		LinkedHashMap<String, Integer> allTotalMap = new LinkedHashMap<String, Integer>( this.getTotalMapObject( doukiItems ) );

		// 指定期間の日付リスト単位でループ
		for( RaitenDoukiAnalyzeDto raitenDoukiAnalyzeDto : raitenDoukiAnalyzeDtoList ) {

			// 男性の来店動機ごとの件数を 画面表示オブジェクトに格納
			raitenDoukiAnalyzeDto.setMensDataItems( this.setData(
					raitenDoukiAnalyzeDto, doukiItems, mensDataList, mensTotalMap, isTenpoGroup ) );

			// 女性の来店動機ごとの件数を 画面表示オブジェクトに格納
			raitenDoukiAnalyzeDto.setWomensDataItems( this.setData(
					raitenDoukiAnalyzeDto, doukiItems, womensDataList, womensTotalMap, isTenpoGroup ) );

			// その他の来店動機ごとの件数を 画面表示オブジェクトに格納
			raitenDoukiAnalyzeDto.setOthersDataItems( this.setData(
					raitenDoukiAnalyzeDto, doukiItems, othersDataList, othersTotalMap, isTenpoGroup ) );

			// 全体の来店動機ごとの件数を 画面表示オブジェクトに格納
			raitenDoukiAnalyzeDto.setAllDataItems( this.setData(
					raitenDoukiAnalyzeDto, doukiItems, allDataList, allTotalMap, isTenpoGroup ) );
		}

		// 性別ごとの期間合計値を マップからリストに代入
		List<CHanyouMastDto> mensDataTotalItems = this.setTotalList( mensTotalMap );
		List<CHanyouMastDto> womensDataTotalItems = this.setTotalList( womensTotalMap );
		List<CHanyouMastDto> othersDataTotalItems = this.setTotalList( othersTotalMap );
		List<CHanyouMastDto> allDataTotalItems = this.setTotalList( allTotalMap );

		// 性別ごとの期間平均値を算出
		int term = raitenDoukiAnalyzeDtoList.size();
		List<BigDecimal> mensDataAvgItems = this.setAvgList( term, mensDataTotalItems );
		List<BigDecimal> womensDataAvgItems = this.setAvgList( term, womensDataTotalItems );
		List<BigDecimal> othersDataAvgItems = this.setAvgList( term, othersDataTotalItems );
		List<BigDecimal> allDataAvgItems = this.setAvgList( term, allDataTotalItems );

		// 戻り値格納
		List<Object> ret = new ArrayList<Object>();
		ret.add( raitenDoukiAnalyzeDtoList );
		ret.add( mensDataTotalItems );
		ret.add( womensDataTotalItems );
		ret.add( othersDataTotalItems );
		ret.add( allDataTotalItems );
		ret.add( mensDataAvgItems );
		ret.add( womensDataAvgItems );
		ret.add( othersDataAvgItems );
		ret.add( allDataAvgItems );

		return ret;
	}

	/**
	 * 動機リスト ディープコピー
	 * @param doukiItems
	 * @return
	 */
	private List<CHanyouMastDto> cloneDoukiList( final List<CHanyouMastDto> doukiItems ) {

		List<CHanyouMastDto> copyList = new ArrayList<CHanyouMastDto>();

        for( CHanyouMastDto cHanyouMastDto : doukiItems ) {
        	copyList.add(cHanyouMastDto.clone());
		}

        return copyList;
	}

	/**
	 * 来店動機ごとの件数をリストに格納
	 *
	 * @return
	 */
	private List<CHanyouMastDto> setData( RaitenDoukiAnalyzeDto raitenDoukiAnalyzeDto,
			List<CHanyouMastDto> doukiItems, List<RaitenDoukiAnalyzeDto> dataList,
			LinkedHashMap<String, Integer> totalMap , boolean isTenpoGroup) {

		List<CHanyouMastDto> dataItems = new ArrayList<CHanyouMastDto>( this.cloneDoukiList( doukiItems ) );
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
//				if( !raitenDoukiAnalyzeDto.getOfficeCd().equals(data.getOfficeCd())) {
//					break;
//				}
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

		    Map.Entry<String, Integer> entry = iterator.next();
		    CHanyouMastDto cHanyouMastDto = new CHanyouMastDto();
		    cHanyouMastDto.setItemCd( entry.getKey() );
		    cHanyouMastDto.setCount( entry.getValue() );
		    totalItems.add( cHanyouMastDto );
		}

		return totalItems;
	}

	/**
	 * 期間平均リスト作成
	 * @param term
	 * @param totalItems
	 * @return
	 */
	private List<BigDecimal> setAvgList( int term, List<CHanyouMastDto> totalItems ) {

		List<BigDecimal> avgItems = new ArrayList<BigDecimal>();

		for( CHanyouMastDto cHanyouMastDto : totalItems ) {

			BigDecimal avg = new BigDecimal( (float)cHanyouMastDto.getCount() / (float)term );
			avgItems.add( avg.setScale( 1, BigDecimal.ROUND_HALF_UP ) );
		}

		return avgItems;
	}
}
