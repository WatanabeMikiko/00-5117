/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesStaffGroupDailySummaryDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 担当別売上集計表－日別  ロジック
 * @author t.yasojima
 *
 */
public class Hmma02183Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 担当別売上実績Dao
//	 */
//	public SalesResultsTantouHikakuDao salesResultsTantouHikakuDao;

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 商品グループDao
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 日別担当別商品グループ売上集計DAO
	 */
	public SalesStaffGroupDailySummaryDao salesStaffGroupDailySummaryDao;

	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 日別担当別売上集計表件数取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param tenpoGroupNo
	 *            店舗グループコード
	 * @param openDate
	 *            売上計上日
	 * @param haUserGrpCd
	 *            販促ユーザグループコード
	 * @param capacity0NonDisplayFlg
	 *            対応可能人数0非表示フラグ
	 * @return
	 */
	public int selectDailyHikakuCnt(Integer companyCd,Integer tenpoGroupNo, Timestamp openDate, String haUserGrpCd,
			boolean capacity0NonDisplayFlg){

		// 売上計上日
		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(openDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		int cnt = this.salesResultsTantouHikakuDao.selectSalesResultsTantouCnt(companyCd, tenpoGroupNo,
				jissekiDate, false, null, null, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn());

		return cnt;

	}

	/**
	 * 日別担当別売上集計表取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param tenpoGroupNo
	 *            店舗グループコード
	 * @param openDate
	 *            売上計上日
	 * @param cutHaUserNameSize
	 *            販促ユーザ名サイズ
	 * @param haUserGrpCd
	 *            販促ユーザグループコード
	 * @param capacity0NonDisplayFlg
	 *            対応可能人数0非表示フラグ
	 * @param haUserId
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @param isZeinuki
	 * @return
	 */
	public List<SalesResultsTantouHikakuDto> selectDailyHikaku(Integer companyCd,Integer tenpoGroupNo,
			Timestamp openDate, Integer cutHaUserNameSize, String haUserGrpCd, boolean capacity0NonDisplayFlg,
			String haUserId, Integer dispCntFrom, Integer dispCntTo, boolean isZeinuki){

		// 売上計上日
		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(openDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		// 商品グループを取得する
		List<GoodsGroupDto> lstGoodsGroupDto = goodsGroupDao.selectByTenpoGroupNoWithAll(companyCd, tenpoGroupNo);

		// 売上集計表取得
		List<SalesResultsTantouHikakuDto> srthItems = null;
		/*
		if(realTimeSummaryFlg){
			this.salesResultsTantouHikakuDao.createSalesTemp(companyCd, jissekiDate, false, null, null);
			this.salesResultsTantouHikakuDao.createSalesTempPkey();
			this.salesResultsTantouHikakuDao.createIdxSalesTemp1();
			this.salesResultsTantouHikakuDao.createGoodsOfPeriodTemp(companyCd);
			this.salesResultsTantouHikakuDao.createGoodsOfPeriodTempPkey();
			this.salesResultsTantouHikakuDao.createSalesDetailsTemp();
			this.salesResultsTantouHikakuDao.createSalesDetailsTempPkey();
			this.salesResultsTantouHikakuDao.createIdxSalesDetailsTemp1();
			this.salesResultsTantouHikakuDao.createSalesStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesStaffTempPkey();
			this.salesResultsTantouHikakuDao.createReservationTemp();
			this.salesResultsTantouHikakuDao.createReservationTempPkey();
			this.salesResultsTantouHikakuDao.createReservationStaffTemp();
			this.salesResultsTantouHikakuDao.createReservationStaffTempPkey();
			this.salesResultsTantouHikakuDao.createIdxReservationStaffTemp1();
			this.salesResultsTantouHikakuDao.createSalesSalesDetailsSalesStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesSalesDetailsSalesStaffTempPkey();
			this.salesResultsTantouHikakuDao.createSalesDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesDetailsStaffTempPkey();
			this.salesResultsTantouHikakuDao.createSalesCourseTicketsDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesCourseTicketsDetailsStaffTempPkey();
			this.salesResultsTantouHikakuDao.createSdSalProceedsTemp();
			this.salesResultsTantouHikakuDao.createSdSalProceedsTempPkey();

			//dispCntFromがnullのとき全件
			if(dispCntFrom != null){
				this.salesResultsTantouHikakuDao.createSortSelectTemp(
						companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(),
						(dispCntFrom-1), (dispCntTo-dispCntFrom+1));
			}else{
				this.salesResultsTantouHikakuDao.createSortSelectTemp(
						companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(),
						0, 0);
			}
			this.salesResultsTantouHikakuDao.createHaUserAttendanceTemp(companyCd, jissekiDate, false, null, null);
			this.salesResultsTantouHikakuDao.createHaUserAttendanceTempPkey();
			this.salesResultsTantouHikakuDao.createTotalSalesFreeTemp();
			srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList();
			this.salesResultsTantouHikakuDao.deleteSalesTemp();
			this.salesResultsTantouHikakuDao.deleteGoodsOfPeriodTemp();
			this.salesResultsTantouHikakuDao.deleteSalesDetailsTemp();
			this.salesResultsTantouHikakuDao.deleteSalesStaffTemp();
			this.salesResultsTantouHikakuDao.deleteReservationTemp();
			this.salesResultsTantouHikakuDao.deleteReservationStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSalesSalesDetailsSalesStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSalesDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSalesCourseTicketsDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSdSalProceedsTemp();
			this.salesResultsTantouHikakuDao.deleteSortSelectTemp();
			this.salesResultsTantouHikakuDao.deleteTotalSalesFreeTemp();
			this.salesResultsTantouHikakuDao.deleteHaUserAttendanceTemp();
		}else{
*/
			//dispCntFromがnullのとき全件
			if(dispCntFrom != null){
				srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList2(
						companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"),
						(dispCntFrom-1), (dispCntTo-dispCntFrom+1), isZeinuki);
			}else{
				srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList2(
						companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"),
						0, 0, isZeinuki);
			}
//		}

//		Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);

		int cnt = 0;
		for (SalesResultsTantouHikakuDto dtoItem : srthItems) {
			// 総売上単価
			dtoItem.setThSalUnitPrice(calcTanka(dtoItem.getThSalTotal(), dtoItem.getThHeadCount()));
//			// 技術売上単価
//			dtoItem.setGijutsuTanka(calcTanka(dtoItem.getGijutsuUriage(), dtoItem.getGijutsuKyakusu()));
//			// 店販売上単価
//			dtoItem.setTenpanTanka(calcTanka(dtoItem.getTenpanUriage(), dtoItem.getTenpanKyakusu()));
			// 指名売上単価
			dtoItem.setShimeiGijutsuTanka(
					calcTanka(dtoItem.getShimeiGijutsuUriage(), dtoItem.getShimeiGijutsuKyakusu()));
			// フリー売上単価
			dtoItem.setFreeGijutsuTanka(calcTanka(dtoItem.getFreeGijutsuUriage(), dtoItem.getFreeGijutsuKyakusu()));
			// 男性客単価
			dtoItem.setManTanka(calcTanka(dtoItem.getManUriage(), dtoItem.getManKyakusu()));
			// 女性客単価
			dtoItem.setWomanTanka(calcTanka(dtoItem.getWomanUriage(), dtoItem.getWomanKyakusu()));
			// 性別不明客単価
			dtoItem.setOtherManTanka(calcTanka(dtoItem.getOtherManUriage(), dtoItem.getOtherManKyakusu()));
			// 新規客単価
			dtoItem.setVisitFirstTanka(calcTanka(dtoItem.getVisitFirstUriage(), dtoItem.getVisitFirstKyakusu()));
			// 再来客単価
			dtoItem.setVisitSecondTanka(calcTanka(dtoItem.getVisitSecondUriage(), dtoItem.getVisitSecondKyakusu()));
			// 固定客単価
			dtoItem.setVisitKoteiTanka(calcTanka(dtoItem.getVisitKoteiUriage(), dtoItem.getVisitKoteiKyakusu()));
			// ごぶさた客単価
			dtoItem.setVisitSilenceTanka(calcTanka(dtoItem.getVisitSilenceUriage(), dtoItem.getVisitSilenceKyakusu()));
			// 店販客数
			srthItems.get(cnt).setTenpanKyakusu(srthItems.get(cnt).getTenpanSyahannukiKyakusu() + srthItems.get(cnt).getSyahanKonyusyasu());
			// 技術単価
			if (dtoItem.getGijutsuUriage() > 0 && dtoItem.getGijutsuKyakusu() > 0) {
				srthItems.get(cnt).setGijutsuTanka(new BigDecimal(dtoItem.getGijutsuUriage() / dtoItem.getGijutsuKyakusu()));
			} else {
				srthItems.get(cnt).setGijutsuTanka(BigDecimal.ZERO);
			}
			// 店販単価
			if (dtoItem.getTenpanUriage() > 0 && dtoItem.getTenpanKyakusu() > 0) {
				srthItems.get(cnt).setTenpanTanka(new BigDecimal(dtoItem.getTenpanUriage() / dtoItem.getTenpanKyakusu()));
			} else {
				srthItems.get(cnt).setTenpanTanka(BigDecimal.ZERO);
			}
			// 全体単価
			if (dtoItem.getThSalTotal() > 0 && dtoItem.getThHeadCount() > 0) {
				srthItems.get(cnt).setThSalTotalPerHeadCnt(new BigDecimal(dtoItem.getThSalTotal() / dtoItem.getThHeadCount()));
			} else {
				srthItems.get(cnt).setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			srthItems.get(cnt).setUriageStartDate(jissekiDate);
			srthItems.get(cnt).setUriageEndDate(jissekiDate);

			// 担当別商品グループ集計を取得する
//			this.salesStaffGroupDailySummaryDao.createTableSalGroupCountTemp(companyCd,
//					GrDate.timestampToStr(jissekiDate, "yyyy-MM-dd"), GrDate.timestampToStr(jissekiDate, "yyyy-MM-dd"));
//			this.salesStaffGroupDailySummaryDao.createTableSalGroupCountTempPkey();
//			this.salesStaffGroupDailySummaryDao.deleteTableSalGroupCountTempReturnedDest();
//			this.salesStaffGroupDailySummaryDao.deleteTableSalGroupCountTempReturnedSrc();
//			this.salesStaffGroupDailySummaryDao.createTableSadGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.createTableSadGroupCountTempPkey();
//			this.salesStaffGroupDailySummaryDao.createTableSasGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.createTableSasGroupCountTempPkey();
			List<SalesStaffGroupDailySummaryDto> lstSsgdsDto = this.salesStaffGroupDailySummaryDao.selectByTenpoGroupNo(
					companyCd, tenpoGroupNo, GrDate.timestampToStr(jissekiDate, "yyyyMMdd"),
					GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), dtoItem.getSrthHaUserId(), isZeinuki);
//			this.salesStaffGroupDailySummaryDao.deleteTableSalGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.deleteTableSadGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.deleteTableSasGroupCountTemp();

			//TODO:暫定処理 集計テーブルに存在しないためここで値を設定する 集計テーブルに追加されたら消す
			//if(!realTimeSummaryFlg){
				// 主担当者数
				srthItems.get(cnt).setMainTantouCount(
						this.salesResultsTantouHikakuDao.selectMainTantouCount(
								companyCd,
								dtoItem.getSrthHaUserId(),
								jissekiDate,
								false,
								null,
								null));
			//}

			// 商品グループ
			List<SrthScissorsGoodsGroupDto> lstSrthGroup = new ArrayList<SrthScissorsGoodsGroupDto>();
			SrthScissorsGoodsGroupDto dtoSrthGroup = null;
			for (GoodsGroupDto dtoGg : lstGoodsGroupDto) {
				SalesStaffGroupDailySummaryDto dtoSsgds = null;
				// 同じ商品グループのレコードを特定する
				for (SalesStaffGroupDailySummaryDto dtoSrch : lstSsgdsDto) {
					if (dtoSrch.getGoodsGroup().equals(dtoGg.getGoodsGroup())) {
						dtoSsgds = dtoSrch;
						break;
					}
				}
				dtoSrthGroup = new SrthScissorsGoodsGroupDto();
				dtoSrthGroup.setGoodsGroupUriage(0L);
				dtoSrthGroup.setGoodsGroupKyakusu(0L);

				// 比率
				dtoSrthGroup.setGoodsGroupKyakusuRate(0.0f);
				dtoSrthGroup.setGoodsGroupKyakusuRateDsp("0.0");

				dtoSrthGroup.setGoodsGroupChargeTicketsUsed(0L);
				dtoSrthGroup.setGoodsGroupCourseTicketsUsed(0L);
				if (null != dtoSsgds) {
					// 売上
					dtoSrthGroup.setGoodsGroupUriage(dtoSsgds.getSellGroupSales());
					// 客数（客数を売上のヘッドカウントでなく、有効売上の売上グループ件数でカウントして組客時の客数を正常化）
					//dtoSrthGroup.setGoodsGroupKyakusu(dtoSsgds.getSellGroupCount());
					dtoSrthGroup.setGoodsGroupKyakusu(dtoSsgds.getSellGroupKumiCount());

					// 比率
					if (null != dtoItem.getMainTantouCount() && 0 < dtoItem.getMainTantouCount()) {
						dtoSrthGroup.setGoodsGroupKyakusuRate((float) dtoSrthGroup.getGoodsGroupKyakusu() / (float) dtoItem.getMainTantouCount() * 100);
						dtoSrthGroup.setGoodsGroupKyakusuRateDsp(floatRoundHalfUp(dtoSrthGroup.getGoodsGroupKyakusuRate()));
					}

					// チャージチケット利用
					dtoSrthGroup.setGoodsGroupChargeTicketsUsed(dtoSsgds.getSellGroupChargeTicketsUsed());
					// コースチケット利用
					dtoSrthGroup.setGoodsGroupCourseTicketsUsed(dtoSsgds.getSellGroupCourseTicketsUsed());
				}
				// 客単価
				dtoSrthGroup.setGoodsGroupTanka(
						calcTanka(dtoSrthGroup.getGoodsGroupUriage(), dtoSrthGroup.getGoodsGroupKyakusu()));
				lstSrthGroup.add(dtoSrthGroup);
			}
			dtoItem.setGoodsGroupJissekiItems(lstSrthGroup);

			// 技術売上(チケット抜き）
			dtoItem.setGijutsuTicketnukiUriage(dtoItem.getGijutsuUriage() - dtoItem.getTicketUriage());

			// 技術客数(チケット抜き）
			//dtoItem.setGijutsuTicketnukiKyakusu(dtoItem.getGijutsuKyakusu() - dtoItem.getTicketKyakusu());
			dtoItem.setGijutsuTicketnukiKyakusu(dtoItem.getShimeiGijutsuKyakusu() + dtoItem.getFreeGijutsuKyakusu());

			Float workTimeHour = Float.valueOf(srthItems.get(cnt).getWorkTimeHourDisp());
			Float workTimeMinute = Float.valueOf(srthItems.get(cnt).getWorkTimeMinuteDisp());

			if((workTimeHour + (workTimeMinute / 60)) == 0){
				dtoItem.setSaleTotalParWorkTime(BigDecimal.ZERO);
			}else{
				dtoItem.setSaleTotalParWorkTime(
						new BigDecimal(srthItems.get(cnt).getThSalTotal() / (workTimeHour + (workTimeMinute / 60))));
			}
			//施術回数
			dtoItem.setWorkingCountDisp(String.valueOf(dtoItem.getWorkingCount()));
			//平均施術時間
			dtoItem.calculateAverageTime();

			// バッチ集計時はsales_staff_daily_summaryからデータを取得済みのため、リアルタイム集計時のみ実施.
			/*
			if (realTimeSummaryFlg) {
				// 実働時間を算出.
				dtoItem.setWorkTime(workTimeHour.intValue() * 60 + workTimeMinute.intValue());

				// 施術時間を取得.
				dtoItem.setWorkingMins(this.selectStandardStayTimeRange(companyCd, dtoItem.getSrthHaUserId(), officeCd, jissekiDate, jissekiDate));
			}
			*/
			// スタッフ稼働率を計算.
			dtoItem.calculateStaffOccupancyRate(1);

			cnt++;
		}

		return srthItems;

	}

	/**
	 * 商品グループを取得する
	 *
	 * @param companyCd
	 * @param tenpoNo
	 * @return
	 */
	public List<GoodsGroupDto> selectGoodsGroupList(Integer companyCd, Integer tenpoNo) {
		return goodsGroupDao.selectByTenpoGroupNoWithAll(companyCd, tenpoNo);
	}

	/**
	 * 店舗数を取得
	 */
	public Integer selectTenpoCnt(Integer tenpoGroupNo){
		return this.tenpoGroupDao.selectOneTenpoByTenpoGroup(tenpoGroupNo).size();
	}

	/**
	 * 休業店舗数を取得
	 */
	public Integer selectHolidayTenpoCnt(Integer companyCd,Integer tenpoGroupNo,Timestamp jissekiDate){
		return this.holidayDao.selectHolidayTenpoCnt(companyCd, tenpoGroupNo, jissekiDate);

	}

    /**
     * 店舗グループNOから店舗の取得
     */
    public List<OfficeDto> getOfficeDtoList(int companyCd, int tenpoGroupNo) {
    	return this.officeDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo);
    }



    /**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp(Float val) {

		return val != null ? roundHalfUp(val.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String roundHalfUp(String val, int fraction) {

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction, BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}



}
