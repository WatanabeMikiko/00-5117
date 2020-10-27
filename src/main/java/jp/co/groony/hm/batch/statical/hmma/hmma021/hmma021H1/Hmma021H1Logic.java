/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021H1;


import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.hmma.hmma021.GoodsGroupForKeizDto;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;



/**
 * 月別売上推計表 ロジック
 * @author nishiki
 *
 */
public class Hmma021H1Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗来店集計表Dao
	 */
	public TenpoSuikeiDao tenpoSuikeiDao;
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 店舗グループマッピングDao
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

    /**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 月別店舗売上推計取得
	 */
	public List<TenpoSuikeiDto> selectJisseki(Integer companyCd, Integer schTenpoGroup, Integer year, Integer month, List<GoodsGroupDto> ggItems)throws ParseException{

		//集計月作成（1日）
		Timestamp firstDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
	    cal.set(year,month-1,last);
	    Timestamp lastDate = new Timestamp(cal.getTimeInMillis());
		Timestamp tmpLastDate = lastDate;

	    // 集計月が当月の場合
	    Timestamp currentDate = new Timestamp(System.currentTimeMillis());
	    if(currentDate.getTime() < lastDate.getTime()){
	    	tmpLastDate = currentDate;
	    }

		//売上テンポラリ作成
		this.tenpoSuikeiDao.createSalesTemp(companyCd, null, true, firstDate, lastDate);
		this.tenpoSuikeiDao.createSalesTempPkey();
		this.tenpoSuikeiDao.createIdxSalesTemp1();

		//商品テンポラリ作成
		this.tenpoSuikeiDao.createGoodsOfPeriodTemp(companyCd);
		this.tenpoSuikeiDao.createGoodsOfPeriodTempPkey();

		//売上明細テンポラリ作成
		this.tenpoSuikeiDao.createSalesDetailsTemp(companyCd);
		this.tenpoSuikeiDao.createSalesDetailsTempPkey();
		this.tenpoSuikeiDao.createIdxSalesDetailsTemp1();

		//店舗テンポラリ作成
		this.tenpoSuikeiDao.createTenpoTemp(companyCd, Integer.valueOf(schTenpoGroup), 0, 0, true, firstDate, tmpLastDate );
		this.tenpoSuikeiDao.createTenpoTempPkey();


		// 月別店舗売上推計表取得
		List<TenpoSuikeiDto> tsItems = this.tenpoSuikeiDao.selectTenpoSuikeiBase(companyCd, Integer.valueOf(schTenpoGroup), true);
		List<GoodsGroupForKeizDto> ggfkItems = this.tenpoSuikeiDao.selectTenpoSuikeiTemp(companyCd, Integer.valueOf(schTenpoGroup));

		// テンポラリテーブル削除
		this.tenpoSuikeiDao.deleteSalesTemp();
		this.tenpoSuikeiDao.deleteGoodsOfPeriodTemp();
		this.tenpoSuikeiDao.deleteSalesDetailsTemp();
		this.tenpoSuikeiDao.deleteTenpoTemp();


		// 期間内の総日数算出
	    long dateTimeFrom = firstDate.getTime();
	    long dateTimeTo = tmpLastDate.getTime();

	    //long dayDiff = ( dateTimeTo - dateTimeFrom  ) / (1000 * 60 * 60 * 24 );
	    long dayDiff;

		for (TenpoSuikeiDto ts : tsItems) {
			// 商品グループ名, 商品グループID, グループ毎売上(推計)を初期化

			// 格納用データ
			List<GoodsGroupForKeizDto> tempGoodsGroupItems = new ArrayList<GoodsGroupForKeizDto>();

			// 初期化
			for(GoodsGroupDto gg :ggItems){
				GoodsGroupForKeizDto tempGoodsGroup = new GoodsGroupForKeizDto();
				tempGoodsGroup.setGoodsGroupNo(gg.getGoodsGroup());
				tempGoodsGroup.setThOfficeCd(ts.getThOfficeCd());
				// 途中に物販を設定
				if(gg.getDspOrder().equals(-1)) {
					tempGoodsGroup.setSuikeiUriage(ts.getTenpanUriage());
				} else {
					tempGoodsGroup.setSuikeiUriage(0L);
				}
				//tempGoodsGroup.setGoodsGroupName(gg.getGoodsGroupCutName());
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
			ts.setUriageStartDate(firstDate);
			ts.setUriageEndDate(lastDate);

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
							dto.setSuikeiUriage(ggfk.getSuikeiUriage());
							dto.setGoodsGroupName(ggfk.getGoodsGroupName()); // デバッグ用
							break;
						}
					}
				}
			}
		}

		//1店舗のみ選択の場合は、選択合計行を付加しない
		Integer allDataCnt = this.tenpoGroupMappingDao.selectTenpoCount(companyCd, schTenpoGroup);
		if (allDataCnt == 1) {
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
		} else {
			tsSum.setThSuikeiTanka(0L);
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

	/**
	 * 今月か？
	 *  今月:true
	 *  今月以外:false
	 * @return
	 */
	protected boolean isThisMonth(Integer year, Integer month){
		if(year == null)return false;
		if(month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == year && GrDate.getNowMonth() == month;
	}

	/**
	 * ケイズ版じゃない、且つ、柔整版か判定
	 * @return
	 */
	public boolean isCustomizeNotKeizAndJyusei(Integer companyCd) {

		String hmmaCustomizeKEIZ =
			this.hmCommonLogic.getStrParam(companyCd, null, HmConst.POS_CUSTOMIZE_KEIZ);

		CompanyDto companyDto = this.hmCommonLogic.companyDao.selectById(companyCd);

		String gyousyuCd = (companyDto != null) ? companyDto.getCoGyousyuCd() : "";

		if (!HmConst.HM_CUSTOMIZE_ON.equals(hmmaCustomizeKEIZ) && HmConst.GYOUSYU_CD_JYUSEI.equals(gyousyuCd)) {
			return true;
		}

		return false;
	}
}
