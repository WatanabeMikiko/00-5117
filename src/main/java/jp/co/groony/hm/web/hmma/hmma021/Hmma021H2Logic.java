/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;



/**
 * 年別売上実績集計表 ロジック
 * @author nishiki
 *
 */
public class Hmma021H2Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗来店集計表Dao
	 */
	public TenpoSuikeiDao tenpoSuikeiDao;
	public GoodsGroupDao goodsGroupDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 年別売上実績取得
	 */
	public List<TenpoSuikeiDto> selectJisseki(final Hmma021H2Page page, final HansokuUserDto huDto, boolean allFlg) throws ParseException{

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(huDto.getCompanyCd(),page.accountingPeriod);

		// 会計期間設定チェック
		if(null == apDto){
			// 会計期間設定エラー
			FacesMessageUtil.addWarnMessage("Iapp1213");
			return null;
		}

		Timestamp startDate = GrDate.dateToTimestamp(apDto.getBeginning());
		Timestamp endDate;
		int nowDateInt = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMMdd"));
		int apEndingInt = Integer.valueOf(GrDate.dateToStr(apDto.getEnding(), "yyyyMMdd"));
		if(apEndingInt < nowDateInt){
			endDate = GrDate.dateToTimestamp(apDto.getEnding());
		}else{
			endDate = GrDate.dateToTimestamp(GrDate.addDate(GrDate.getSysDate(), -1));
		}
		Timestamp tmpEndDate = endDate;

		// 集計期間が当日を含む場合
		Timestamp currentDate = new Timestamp(System.currentTimeMillis());
		if(currentDate.getTime() < endDate.getTime()){
			tmpEndDate = currentDate;
		}

		//売上テンポラリ作成
		this.tenpoSuikeiDao.createSalesTemp(huDto.getCompanyCd(), null, true, startDate, endDate);
		this.tenpoSuikeiDao.createSalesTempPkey();
		this.tenpoSuikeiDao.createIdxSalesTemp1();

		//商品テンポラリ作成
		this.tenpoSuikeiDao.createGoodsOfPeriodTemp(huDto.getCompanyCd());
		this.tenpoSuikeiDao.createGoodsOfPeriodTempPkey();

		//売上明細テンポラリ作成
		this.tenpoSuikeiDao.createSalesDetailsTemp(huDto.getCompanyCd());
		this.tenpoSuikeiDao.createSalesDetailsTempPkey();
		this.tenpoSuikeiDao.createIdxSalesDetailsTemp1();

		//店舗テンポラリ作成
		if(allFlg){
			this.tenpoSuikeiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), 0, 0, true, startDate, tmpEndDate );
		}else{
			this.tenpoSuikeiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1), true, startDate, tmpEndDate);
		}
		this.tenpoSuikeiDao.createTenpoTempPkey();

		// 会計期間別店舗売上推計取得
		List<TenpoSuikeiDto> tsItems = this.tenpoSuikeiDao.selectTenpoSuikeiBase(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), true);
		List<GoodsGroupForKeizDto> ggfkItems = this.tenpoSuikeiDao.selectTenpoSuikeiTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));

		// テンポラリテーブル削除
		this.tenpoSuikeiDao.deleteSalesTemp();
		this.tenpoSuikeiDao.deleteGoodsOfPeriodTemp();
		this.tenpoSuikeiDao.deleteSalesDetailsTemp();
		this.tenpoSuikeiDao.deleteTenpoTemp();

		// 期間内の総日数算出
	    long dateTimeFrom = startDate.getTime();
	    long dateTimeTo = tmpEndDate.getTime();

	    //long dayDiff = ( dateTimeTo - dateTimeFrom  ) / (1000 * 60 * 60 * 24 );
	    long dayDiff;

		for (TenpoSuikeiDto ts : tsItems) {
			// 商品グループ名, 商品グループID, グループ毎売上(推計)を初期化

			// 格納用データ
			List<GoodsGroupForKeizDto> tempGoodsGroupItems = new ArrayList<GoodsGroupForKeizDto>();

			// 初期化
			for(GoodsGroupDto gg :page.ggtItems){
				GoodsGroupForKeizDto tempGoodsGroup = new GoodsGroupForKeizDto();
				tempGoodsGroup.setGoodsGroupNo(gg.getGoodsGroup().toString());
				tempGoodsGroup.setThOfficeCd(ts.getThOfficeCd().intValue());
				//tempGoodsGroup.setGoodsGroupName(gg.getGoodsGroupCutName());

				// 途中に物販を設定
				if(gg.getDspOrder().equals(20)) {
					tempGoodsGroup.setSuikeiUriage(ts.getTenpanUriage());
				} else {
					tempGoodsGroup.setSuikeiUriage(0L);
				}

				tempGoodsGroupItems.add(tempGoodsGroup);
			}
			ts.setGroupSuikeiUriageItems(tempGoodsGroupItems);

			// 営業日数格納

			if(dateTimeFrom < ts.getThOfficeStartDate().getTime()){
				dayDiff = dateTimeTo -ts.getThOfficeStartDate().getTime();
			} else {
				dayDiff = dateTimeTo - dateTimeFrom;
			}

			dayDiff /= 1000 * 60 * 60 * 24 ; // ms ⇒ DAY
			ts.setOperatingDays(dayDiff - ts.getHolidayCount() + 1);


			if(0 >= ts.getOperatingDays()){
				ts.setOperatingDays(0L);
				ts.setThSuikeiTotalAve(0L);
				ts.setThHeadCountAve(0L);
			}else{
				// 売上推計平均
				ts.setThSuikeiTotalAve(ts.getThSuikeiTotal() / ts.getOperatingDays());
				// 来院数平均
				ts.setThHeadCountAve(ts.getThHeadCount() / ts.getOperatingDays());
			}

			// 売上実績計上日
			ts.setUriageStartDate(startDate);
			ts.setUriageEndDate(endDate);

			// 累計窓口金額
			ts.setCumulativeSalesProceeds(ts.getThSalTotal());
			// 窓口金額平均
			if(0 != ts.getOperatingDays()) {
				ts.setAverageSalesProceeds(
						(long)Math.round(ts.getCumulativeSalesProceeds().floatValue() / ts.getOperatingDays().floatValue()));
			} else {
				ts.setAverageSalesProceeds(0L);
			}

			if(0 != ts.getThHeadCount()) {
				ts.setThSuikeiTanka(
						(long)Math.round(ts.getThSuikeiTotal().floatValue() / ts.getThHeadCount().floatValue()));
			} else {
				ts.setThSuikeiTanka(0L);
			}
		}

		//
		for (GoodsGroupForKeizDto ggfk : ggfkItems) {
			for (TenpoSuikeiDto ts : tsItems) {
				if(ggfk.getThOfficeCd().equals(ts.getThOfficeCd())){
					for(GoodsGroupForKeizDto dto : ts.getGroupSuikeiUriageItems()){
						if(null != dto.getThOfficeCd()
								&& dto.getGoodsGroupNo().equals(ggfk.getGoodsGroupNo()))
						{
							dto.setSuikeiUriage(ggfk.getSuikeiUriage().longValue());
							dto.setGoodsGroupName(ggfk.getGoodsGroupName().toString()); // デバッグ用
							break;
						}
					}
				}
			}
		}

		//1店舗のみ選択の場合は、選択合計行を付加しない
		if (page.allDataCnt == 1) {
			return tsItems;
		}

		// 合計行を最初に追加
		TenpoSuikeiDto tsSum = new TenpoSuikeiDto();
		// 初期値
		tsSum.setRankingNo(null);
		tsSum.setThTenpoGroupName("合計");
		tsSum.setThSuikeiTotal(0L);
		tsSum.setThHeadCount(0L);
		tsSum.setTenpanUriage(0L);
		tsSum.setTotalLineFlg(true);
		tsSum.setCumulativeSalesProceeds(0L);
		tsSum.setAverageSalesProceeds(0L);
		List<GoodsGroupForKeizDto> lstSumGroupItems = new ArrayList<GoodsGroupForKeizDto>();
		List<GoodsGroupForKeizDto> lstTsGroupItems = tsItems.get(0).getGroupSuikeiUriageItems();
		for(GoodsGroupForKeizDto dtoItems : lstTsGroupItems) {
			GoodsGroupForKeizDto dtoAddItem = new GoodsGroupForKeizDto();
			dtoAddItem.setGoodsGroupName(dtoItems.getGoodsGroupName());
			dtoAddItem.setSuikeiUriage(0L);
			lstSumGroupItems.add(dtoAddItem);
		}
		tsSum.setGroupSuikeiUriageItems(lstSumGroupItems);

		// 加算
		tsSum.setOperatingDays(0L);
		for(TenpoSuikeiDto ts : tsItems) {
			tsSum.setThSuikeiTotal(tsSum.getThSuikeiTotal() + ts.getThSuikeiTotal());
			tsSum.setThHeadCount(tsSum.getThHeadCount() + ts.getThHeadCount());
			tsSum.setTenpanUriage(tsSum.getTenpanUriage() + ts.getTenpanUriage());
			if(ts.getOperatingDays() > tsSum.getOperatingDays()) {
				tsSum.setOperatingDays(ts.getOperatingDays());
			}
			tsSum.setCumulativeSalesProceeds(tsSum.getCumulativeSalesProceeds() + ts.getThSalTotal());

			lstTsGroupItems = ts.getGroupSuikeiUriageItems();
			int pos = 0;
			for(GoodsGroupForKeizDto dtoItems : lstTsGroupItems) {
				GoodsGroupForKeizDto dtoSum = tsSum.getGroupSuikeiUriageItems().get(pos);
				dtoSum.setSuikeiUriage(dtoSum.getSuikeiUriage() + dtoItems.getSuikeiUriage());
				pos++;
			}
		}

		if(0 >= tsSum.getOperatingDays()){
			tsSum.setOperatingDays(0L);
			tsSum.setThSuikeiTotalAve(0L);
			tsSum.setThHeadCountAve(0L);
		}else{
			// 売上推計平均
			tsSum.setThSuikeiTotalAve(tsSum.getThSuikeiTotal() / tsSum.getOperatingDays());
			// 来院数平均
			tsSum.setThHeadCountAve(tsSum.getThHeadCount() / tsSum.getOperatingDays());
			// 窓口金額平均
			tsSum.setAverageSalesProceeds(tsSum.getCumulativeSalesProceeds() / tsSum.getOperatingDays());
		}

		if(0 != tsSum.getThHeadCount()) {
			tsSum.setThSuikeiTanka(
					(long)Math.round(tsSum.getThSuikeiTotal().floatValue() / tsSum.getThHeadCount().floatValue()));
		}

		tsItems.add(0, tsSum);

		return tsItems;
	}

	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer tenpoGroupNo){
		return this.goodsGroupDao.selectRelatedTenpoGroup(companyCd, tenpoGroupNo);
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectJissekiCnt(Hmma021H2Page page, HansokuUserDto huDto) {

		return this.tenpoSuikeiDao.selectTenpoSuikeiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
	}
}
