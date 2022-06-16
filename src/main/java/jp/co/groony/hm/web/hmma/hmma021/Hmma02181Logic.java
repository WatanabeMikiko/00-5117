/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsGroupExpDao;
import jp.co.groony.hm.dao.GoodsSectionExpDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.SalesResultsDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupExpDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsSectionExpDto;
import jp.co.groony.hm.dto.SalesResultsDto;

/**
 * 会計別予算実績－時間別 ロジック
 *
 * @author shirokawa
 *
 */
public class Hmma02181Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 売上実績Dao
	 */
	public SalesResultsDao salesResultsDao;

	/**
	 * 売上実績比較表Dao
	 */
	public SalesResultsHikakuDao salesResultsHikakuDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 商品グループ 拡張DAO
	 */
	public GoodsGroupExpDao goodsGroupExpDao;

	/**
	 * 部門 拡張DAO
	 */
	public GoodsSectionExpDao goodsSectionExpDao;

	// /**
	// * 店舗グループDAO
	// */
	// public TenpoGroupDao tenpoGroupDao;

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer tenpoGroupNo) {
		return this.goodsGroupDao.selectRelatedTenpoGroup(companyCd, tenpoGroupNo);
	}

	/**
	 * 売上実績取得
	 */
	public List<SalesResultsDto> selectDailySalesResults(Integer companyCd, Integer tenpoGroupNo, Timestamp openDate,
			List<GoodsGroupDto> ggItems, boolean isZeinuki, List<GoodsSectionDto> gsItems) {

		// 合計用Dto
		SalesResultsDto totalDto = new SalesResultsDto();
		// ********************
		// 合計用Dto初期化
		// ********************
		// 割引前売上
		totalDto.setSrSalGoodsSubtotal(0L);
		// 割引額
		totalDto.setSrDiscount(0);
		// 売上実績
		totalDto.setSrSalTotal(0L);
		// チャージチケット利用
		totalDto.setChargeTicketsUsed(0L);
		// 客数
		totalDto.setSrHeadCount(0);
		// 組数
		totalDto.setSrGroupCount(0);
		// 新規客数
		totalDto.setSrFirstHeadCount(0);
		// リピート客数
		totalDto.setSrRepeaterHeadCount(0);
		// 送料
		totalDto.setSalPostage(0L);
		// 手数料
		totalDto.setSalSettlementFee(0L);
		// 現金売上
		totalDto.setSalSaleProceedsCash(0L);
		// クレジット売上
		totalDto.setSalSaleProceedsCredit(0L);
		// 商品券売上
		totalDto.setSalSaleProceedsTicket(0L);
		// 売掛売上
		totalDto.setSalSaleProceedsReceivable(0L);
		// 売掛入金
		totalDto.setReceivablePayment(0L);

		// 合計用部門別売上
		List<Integer> totalSrGoodsSectionSalesItems = new ArrayList<Integer>();
		for (int index = 0; index < gsItems.size(); index++)
			totalSrGoodsSectionSalesItems.add(0);

		// 合計用商品グループ別売上
		List<GoodsGroupExpDto> totalSrGoodsGroupSalesItems = new ArrayList<GoodsGroupExpDto>();
		GoodsGroupExpDto ggeDto = null;
		for (int index = 0; index < ggItems.size(); index++) {
			ggeDto = new GoodsGroupExpDto();
			ggeDto.setGgeSalTotal(0);						//売上
			ggeDto.setGoodsGroupChargeTicketsUsed(0L);		//チャージチケット利用
			totalSrGoodsGroupSalesItems.add(ggeDto);
		}

		// 売上実績取得
		Date todayDate = new Date(openDate.getTime());
		this.salesResultsDao.createSalesResultSal1Temp(companyCd, todayDate);
		this.salesResultsDao.createSalesResultSal1TempPkey();
		List<SalesResultsDto> srItems = this.salesResultsDao.selectSalesResultsDays(companyCd, tenpoGroupNo, openDate, isZeinuki);
		this.salesResultsDao.deleteSalesResultSal1Temp();

		// 返品(負数)対応
		for (SalesResultsDto salRsltDto : srItems) {
			if (0 > salRsltDto.getSrHeadCount() || 0 > salRsltDto.getSrSalTotal()) {
				// 客数、売上高が 0 未満の場合 客単価 を 0 とする
				salRsltDto.setSrSalTotalPerHeadCnt(BigDecimal.ZERO);
			}

			// ECサイトの売上を出力する際、割引前売上が商品の合計金額なので金額が合わない
			// なので、割引前売上に送料と手数料を加算する（ECを使ってない場合、送料、手数料は0円なので影響無し）
			salRsltDto.setSrSalGoodsSubtotal(
					salRsltDto.getSrSalGoodsSubtotal() + salRsltDto.getSalSettlementFee() + salRsltDto.getSalPostage());
		}

		// 売上実績が取得されなかった場合リターン
		if (srItems == null || srItems.size() == 0)
			return srItems;

		// 商品グループ別売上取得
		List<GoodsGroupExpDto> ggeItems = this.goodsGroupExpDao.selectGoodsGroupSalesDays(companyCd, tenpoGroupNo,
				openDate, isZeinuki);
		// 商品グループ別売上インデックス
		int ggeItemsIndex = 0;

		// 部門別売上取得
		List<GoodsSectionExpDto> gseItems = this.goodsSectionExpDao.selectGoodsSectionSalesDays(companyCd, tenpoGroupNo,
				openDate, isZeinuki);
		// 部門別売上インデックス
		int gseItemsIndex = 0;

		SalesResultsDto prevSrDto = new SalesResultsDto();
		// 売上実績のリストに商品グループ別売上を設定
		for (SalesResultsDto srDto : srItems) {
			// ********************
			// 累計設定
			// ********************
			// 売上実績累計
			srDto.setSrSalTotalCumulative(prevSrDto.getSrSalTotalCumulative() + srDto.getSrSalTotal());
			// 客数累計
			srDto.setSrHeadCountCumulative(prevSrDto.getSrHeadCountCumulative() + srDto.getSrHeadCount());
			// 現金売上累計
			srDto.setSalSaleProceedsCashCumulative(
					prevSrDto.getSalSaleProceedsCashCumulative() + srDto.getSalSaleProceedsCash());
			// クレジット売上累計
			srDto.setSalSaleProceedsCreditCumulative(
					prevSrDto.getSalSaleProceedsCreditCumulative() + srDto.getSalSaleProceedsCredit());
			// 商品券売上累計
			srDto.setSalSaleProceedsTicketCumulative(
					prevSrDto.getSalSaleProceedsTicketCumulative() + srDto.getSalSaleProceedsTicket());
			// 売掛金売上累計
			srDto.setSalSaleProceedsReceivableCumulative(
					prevSrDto.getSalSaleProceedsReceivableCumulative() + srDto.getSalSaleProceedsReceivable());
			// 売掛入金累計
			srDto.setReceivablePaymentCumulative(
					prevSrDto.getReceivablePaymentCumulative() + srDto.getReceivablePayment());

			prevSrDto = srDto;

			// ********************
			// 合計設定
			// ********************
			// 割引前売上
			totalDto.setSrSalGoodsSubtotal(totalDto.getSrSalGoodsSubtotal() + srDto.getSrSalGoodsSubtotal());
			// 割引額
			totalDto.setSrDiscount(totalDto.getSrDiscount() + srDto.getSrDiscount());
			// 売上実績
			totalDto.setSrSalTotal(totalDto.getSrSalTotal() + srDto.getSrSalTotal());
			// チャージチケット利用
			totalDto.setChargeTicketsUsed(totalDto.getChargeTicketsUsed() + srDto.getChargeTicketsUsed());
			// 客数
			totalDto.setSrHeadCount(totalDto.getSrHeadCount() + srDto.getSrHeadCount());
			// 組数
			totalDto.setSrGroupCount(totalDto.getSrGroupCount() + srDto.getSrGroupCount());
			// 新規客数
			totalDto.setSrFirstHeadCount(totalDto.getSrFirstHeadCount() + srDto.getSrFirstHeadCount());
			// リピート客数
			totalDto.setSrRepeaterHeadCount(totalDto.getSrRepeaterHeadCount() + srDto.getSrRepeaterHeadCount());
			// 送料
			totalDto.setSalPostage(totalDto.getSalPostage() + srDto.getSalPostage());
			// 手数料
			totalDto.setSalSettlementFee(totalDto.getSalSettlementFee() + srDto.getSalSettlementFee());
			// 現金売上
			totalDto.setSalSaleProceedsCash(totalDto.getSalSaleProceedsCash() + srDto.getSalSaleProceedsCash());
			// クレジット売上
			totalDto.setSalSaleProceedsCredit(totalDto.getSalSaleProceedsCredit() + srDto.getSalSaleProceedsCredit());
			// 商品券売上
			totalDto.setSalSaleProceedsTicket(totalDto.getSalSaleProceedsTicket() + srDto.getSalSaleProceedsTicket());
			// 売掛売上
			totalDto.setSalSaleProceedsReceivable(
					totalDto.getSalSaleProceedsReceivable() + srDto.getSalSaleProceedsReceivable());
			// 売掛入金
			totalDto.setReceivablePayment(totalDto.getReceivablePayment() + srDto.getReceivablePayment());

			// 商品グループ別売上設定
			List<GoodsGroupExpDto> srGoodsGroupSalesItems = new ArrayList<GoodsGroupExpDto>();
			for (int index = 0; index < ggItems.size(); index++) {
				if (srDto.getSrTimely().equals(ggeItems.get(ggeItemsIndex).getGgeTimely())
						&& ggItems.get(index).getGoodsGroup().equals(ggeItems.get(ggeItemsIndex).getGoodsGroup())) {
					// 商品グループ別売上設定
					srGoodsGroupSalesItems.add(ggeItems.get(ggeItemsIndex));
					// 商品グループ別売上合計設定
					totalSrGoodsGroupSalesItems.get(index)
							.setGgeSalTotal(totalSrGoodsGroupSalesItems.get(index).getGgeSalTotal()
									+ ggeItems.get(ggeItemsIndex).getGgeSalTotal());
					// 商品グループ別チャージチケット利用合計設定
					totalSrGoodsGroupSalesItems.get(index).setGoodsGroupChargeTicketsUsed(
							totalSrGoodsGroupSalesItems.get(index).getGoodsGroupChargeTicketsUsed()
									+ ggeItems.get(ggeItemsIndex).getGoodsGroupChargeTicketsUsed());
					ggeItemsIndex++;
				} else {
					// エラー
					throw new SRuntimeException("Eapp0001");
				}
			}
			srDto.setSrGoodsGroupSalesItems(srGoodsGroupSalesItems);

			List<Integer> srGoodsSectionSalesItems = new ArrayList<Integer>();
			for (int index = 0; index < gsItems.size(); index++) {
				if (srDto.getSrTimely().equals(gseItems.get(gseItemsIndex).getGseTimely())
						&& gsItems.get(index).getSectionCd().equals(gseItems.get(gseItemsIndex).getSectionCd())) {
					// 部門別売上設定
					srGoodsSectionSalesItems.add(gseItems.get(gseItemsIndex).getGseSalTotal());
					// 部門別売上合計設定
					totalSrGoodsSectionSalesItems.set(index,
							totalSrGoodsSectionSalesItems.get(index) + gseItems.get(gseItemsIndex).getGseSalTotal());
					gseItemsIndex++;
				} else {
					// エラー
					throw new SRuntimeException("Eapp0001");
				}
			}
			srDto.setSrGoodsSectionSalesItems(srGoodsSectionSalesItems);
		}

		// 合計用Dtoに商品グループ別売上合計を設定
		totalDto.setSrGoodsGroupSalesItems(totalSrGoodsGroupSalesItems);
		// 合計用Dtoに部門別売上合計を設定
		totalDto.setSrGoodsSectionSalesItems(totalSrGoodsSectionSalesItems);

		// 客単価 = 売上実績(srSalTotal) / 入客数(srHeadCount)
		// if(totalDto.getSrHeadCount() != 0){
		// totalDto.setSrSalTotalPerHeadCnt(new
		// BigDecimal(totalDto.getSrSalTotal()).divide(new
		// BigDecimal(totalDto.getSrHeadCount()),2,BigDecimal.ROUND_HALF_UP));
		// }else{
		// totalDto.setSrSalTotalPerHeadCnt(new BigDecimal(0));
		// }
		// 返品(負数)対応
		if (0 < totalDto.getSrSalTotal() && 0 < totalDto.getSrHeadCount()) {
			totalDto.setSrSalTotalPerHeadCnt(new BigDecimal(totalDto.getSrSalTotal())
					.divide(new BigDecimal(totalDto.getSrHeadCount()), 2, BigDecimal.ROUND_HALF_UP));
		} else {
			totalDto.setSrSalTotalPerHeadCnt(BigDecimal.ZERO);
		}
		// 組単価 = 売上実績(srSalTotal) / 組数(srGroupCount)
		if (totalDto.getSrGroupCount() != 0) {
			totalDto.setSrSalTotalPerGroupCnt(new BigDecimal(totalDto.getSrSalTotal())
					.divide(new BigDecimal(totalDto.getSrGroupCount()), 2, BigDecimal.ROUND_HALF_UP));
		} else {
			totalDto.setSrSalTotalPerGroupCnt(new BigDecimal(0));
		}
		// 合計用Dtoを追加
		srItems.add(totalDto);

		return srItems;
	}

	/**
	 * 売上実績合計取得
	 */
	public SalesResultsDto selectTotalDailySalesResults(Integer companyCd, Integer officeCd, Timestamp openDate,
			List<GoodsGroupDto> ggItems) {

		// 売上実績合計取得
		SalesResultsDto totalSrDto = this.salesResultsDao.selectTotalSalesResultsDays(companyCd, officeCd, openDate);

		// 商品グループ別売上取得
		List<GoodsGroupExpDto> ggeItems = this.goodsGroupExpDao.selectTotalGoodsGroupSalesDays(companyCd, officeCd,
				openDate);
		// 商品グループ別売上インデックス
		int ggeItemsIndex = 0;

		// 売上実績のリストに商品グループ別売上を設定
		List<GoodsGroupExpDto> srGoodsGroupSalesItems = new ArrayList<GoodsGroupExpDto>();
		for (GoodsGroupDto ggDto : ggItems) {
			if (ggDto.getGoodsGroup().equals(ggeItems.get(ggeItemsIndex).getGoodsGroup())) {
				srGoodsGroupSalesItems.add(ggeItems.get(ggeItemsIndex));
				ggeItemsIndex++;
			} else {
				// エラー
				throw new SRuntimeException("Eapp0001");
			}
		}
		totalSrDto.setSrGoodsGroupSalesItems(srGoodsGroupSalesItems);

		return totalSrDto;
	}

	/**
	 * 比較表取得
	 */
	public SalesResultsHikakuDto selectDailyHikaku(Integer companyCd, Integer tenpoGroupNo, Timestamp openDate, boolean isZeinuki) {

		// 比較表取得
		Calendar calendar = Calendar.getInstance();
		Date todayDate = new Date(openDate.getTime());
		this.salesResultsHikakuDao.createSalesResultSal1Temp(companyCd, todayDate);
		this.salesResultsHikakuDao.createSalesResultSal1TempPkey();
		calendar.setTime(todayDate);
		calendar.add(Calendar.DAY_OF_MONTH, -1);
		Date dayAgoate = new Date(calendar.getTimeInMillis());
		this.salesResultsHikakuDao.createSalesResultSal2Temp(companyCd, dayAgoate);
		this.salesResultsHikakuDao.createSalesResultSal2TempPkey();
		calendar.setTime(todayDate);
		calendar.add(Calendar.YEAR, -1);
		Date yearAgoate = new Date(calendar.getTimeInMillis());
		this.salesResultsHikakuDao.createSalesResultSal3Temp(companyCd, yearAgoate);
		this.salesResultsHikakuDao.createSalesResultSal3TempPkey();
		SalesResultsHikakuDto srhDto = this.salesResultsHikakuDao.selectSalesResultsDaily(companyCd, tenpoGroupNo, openDate, isZeinuki);
		this.salesResultsHikakuDao.deleteSalesResultSal1Temp();
		this.salesResultsHikakuDao.deleteSalesResultSal2Temp();
		this.salesResultsHikakuDao.deleteSalesResultSal3Temp();

		return srhDto;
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
	public Integer selectHolidayTenpoCnt(Integer companyCd, Integer tenpoGroupNo, Timestamp openDate) {
		return this.holidayDao.selectHolidayTenpoCnt(companyCd, tenpoGroupNo, openDate);
	}

}
