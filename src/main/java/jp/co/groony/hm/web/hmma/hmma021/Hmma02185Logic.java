/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.SalesStaffGroupDailySummaryDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 日別担当別売上実績集計表(シザーズ) ロジック
 *
 * @author h.yamada
 *
 */
public class Hmma02185Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 担当別売上実績(シザーズ)Dao
	 */
	public SalesResultsTantouHikakuScissorsDao salesResultsTantouHikakuScissorsDao;

	// /**
	// * 店舗グループDAO
	// */
	// public TenpoGroupDao tenpoGroupDao;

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

	/*----------------------------------------------*/
	/* メソッド */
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
	public int selectDailyHikakuCnt(Integer companyCd, Integer tenpoGroupNo, Timestamp openDate, String haUserGrpCd,
			boolean capacity0NonDisplayFlg) {

		// 売上計上日
		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(openDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		int cnt = this.salesResultsTantouHikakuScissorsDao.selectSalesResultsTantouCnt(companyCd, tenpoGroupNo,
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
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public List<SalesResultsTantouHikakuScissorsDto> selectDailyHikaku(Integer companyCd, Integer tenpoGroupNo,
			Timestamp openDate, Integer cutHaUserNameSize, String haUserGrpCd, boolean capacity0NonDisplayFlg,
			String haUserId, Integer dispCntFrom, Integer dispCntTo, boolean isZeinuki) {

		// 売上計上日
		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(openDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		// 商品グループを取得する
		List<GoodsGroupDto> lstGoodsGroupDto = goodsGroupDao.selectByTenpoGroupNoWithAll(companyCd, tenpoGroupNo);

		// 売上集計表取得
		List<SalesResultsTantouHikakuScissorsDto> srthItems = null;

		// dispCntFromがnullのとき全件
		int from = 0;
		int to = 0;
		if (dispCntFrom != null) {
			from = dispCntFrom - 1;
			to = dispCntTo - dispCntFrom + 1;
		}

		// 売上集計作成
		// this.createSalesDailySummary(companyCd, null,
		// GrDate.timestampToStr(jissekiDate, "yyyyMMdd"),
		// GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), haUserId);

		srthItems = this.salesResultsTantouHikakuScissorsDao.selectSalesResultsTantouList(companyCd, tenpoGroupNo,
				cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(),
				GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), from,
				to, isZeinuki);

		for (SalesResultsTantouHikakuScissorsDto dtoItem : srthItems) {
			// 総売上単価
			dtoItem.setThSalUnitPrice(calcTanka(dtoItem.getThSalTotal(), dtoItem.getThHeadCount()));
			// 技術売上単価
			dtoItem.setGijutsuTanka(calcTanka(dtoItem.getGijutsuUriage(), dtoItem.getGijutsuKyakusu()));
			// 店販売上単価
			dtoItem.setTenpanTanka(calcTanka(dtoItem.getTenpanUriage(), dtoItem.getTenpanKyakusu()));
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

			// 売上実績計上日
			dtoItem.setUriageStartDate(jissekiDate);
			dtoItem.setUriageEndDate(jissekiDate);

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
				dtoSrthGroup.setGoodsGroupChargeTicketsUsed(0L);
				dtoSrthGroup.setGoodsGroupCourseTicketsUsed(0L);
				if (null != dtoSsgds) {
					// 売上
					dtoSrthGroup.setGoodsGroupUriage(dtoSsgds.getSellGroupSales());
					// 客数
					dtoSrthGroup.setGoodsGroupKyakusu(dtoSsgds.getSellGroupCount());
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
	public Integer selectTenpoCnt(Integer tenpoGroupNo) {
		return this.tenpoGroupDao.selectOneTenpoByTenpoGroup(tenpoGroupNo).size();
	}

	/**
	 * 休業店舗数を取得
	 */
	public Integer selectHolidayTenpoCnt(Integer companyCd, Integer tenpoGroupNo, Timestamp jissekiDate) {
		return this.holidayDao.selectHolidayTenpoCnt(companyCd, tenpoGroupNo, jissekiDate);

	}
}
