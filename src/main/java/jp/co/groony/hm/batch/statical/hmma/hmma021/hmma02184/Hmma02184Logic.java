/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma02184;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsGroupExpDao;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.GoodsSectionExpDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dao.SalesResultsDao;
import jp.co.groony.hm.dao.SalesResultsHikakuDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupExpDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsSectionExpDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.hm.dto.SalesResultsHikakuDto;
import jp.co.groony.util.GrDate;

/**
 * 会計別予算実績－月別 ロジック
 * 
 * @author shirokawa
 *
 */
public class Hmma02184Logic {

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

	/**
	 * 売上目標（月単位）Dto
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;

	/**
	 * 会計期間DAO
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/**
	 * 購入サービスTBL DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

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
	public List<SalesResultsDto> selectYearlySalesResults(Integer companyCd, Integer tenpoGroupNo, Integer apNo,
			List<GoodsGroupDto> ggItems, boolean isZeinuki, List<GoodsSectionDto> gsItems) throws ParseException {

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

		// 会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd, apNo);

		// 売上実績取得
		List<SalesResultsDto> srItems = this.salesResultsDao.selectSalesResultsYear(companyCd, tenpoGroupNo,
				apDto.getBeginning(), apDto.getEnding(), isZeinuki);

		// 返品(負数)対応
		for (SalesResultsDto salRsltDto : srItems) {
			if (0 > salRsltDto.getSrHeadCount() || 0 > salRsltDto.getSrSalTotal()) {
				// 客数、売上高が 0 未満の場合 客単価 を 0 とする
				salRsltDto.setSrSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			if (null != salRsltDto.getSrObjectivesProceeds()
					&& (0 > salRsltDto.getSrSalTotal() || 0 > salRsltDto.getSrObjectivesProceeds())) {
				// 達成度なし
				salRsltDto.setSrAchievement(BigDecimal.ZERO);
			}

			// ECサイトの売上を出力する際、割引前売上が商品の合計金額なので金額が合わない
			// なので、割引前売上に送料と手数料を加算する（ECを使ってない場合、送料、手数料は0円なので影響無し）
			salRsltDto.setSrSalGoodsSubtotal(
					salRsltDto.getSrSalGoodsSubtotal() + salRsltDto.getSalSettlementFee() + salRsltDto.getSalPostage());
		}

		// 商品グループ別売上取得
		List<GoodsGroupExpDto> ggeItems = this.goodsGroupExpDao.selectGoodsGroupSalesYear(companyCd, tenpoGroupNo,
				apDto.getBeginning(), apDto.getEnding(), isZeinuki);
		// 商品グループ別売上インデックス
		int ggeItemsIndex = 0;

		// 部門別売上取得
		List<GoodsSectionExpDto> gseItems = this.goodsSectionExpDao.selectGoodsSectionSalesYear(companyCd, tenpoGroupNo,
				apDto.getBeginning(), apDto.getEnding(), isZeinuki);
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
			// 目標
			if (srDto.getSrObjectivesProceeds() != null)
				totalDto.setSrObjectivesProceeds(
						(totalDto.getSrObjectivesProceeds() != null ? totalDto.getSrObjectivesProceeds() : 0)
								+ srDto.getSrObjectivesProceeds());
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
				if (GrDate.timestampToStr(srDto.getSrOpenDate(), "yyyyMMdd")
						.equals(GrDate.timestampToStr(ggeItems.get(ggeItemsIndex).getGgeOpenDate(), "yyyyMMdd"))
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
				if (GrDate.timestampToStr(srDto.getSrOpenDate(), "yyyyMMdd")
						.equals(GrDate.timestampToStr(gseItems.get(gseItemsIndex).getGseOpenDate(), "yyyyMMdd"))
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

		// 合計用Dtoの個別設定が必要な項目の設定
		// 達成度 = 売上実績(srSalTotal) / 目標(srObjectivesProceeds)
		// if(totalDto.getSrObjectivesProceeds() != null &&
		// totalDto.getSrObjectivesProceeds() != 0){
		// totalDto.setSrAchievement(new
		// BigDecimal(totalDto.getSrSalTotal()).divide(new
		// BigDecimal(totalDto.getSrObjectivesProceeds()),4,BigDecimal.ROUND_HALF_UP));
		// }else{
		// totalDto.setSrAchievement(null);
		// }
		// 返品(負数)対応
		if (totalDto.getSrObjectivesProceeds() != null && 0 < totalDto.getSrObjectivesProceeds()
				&& 0 < totalDto.getSrSalTotal()) {
			totalDto.setSrAchievement(new BigDecimal(totalDto.getSrSalTotal())
					.divide(new BigDecimal(totalDto.getSrObjectivesProceeds()), 4, BigDecimal.ROUND_HALF_UP));
		} else {
			totalDto.setSrAchievement(BigDecimal.ZERO);
		}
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
	 * 年間比較表取得
	 */
	public SalesResultsHikakuDto selectYearlyHikaku(Integer companyCd, Integer tenpoGroupNo, Integer schApNo,
			boolean isZeinuki) throws ParseException {

		// 年間比較表取得
		SalesResultsHikakuDto srhDto = this.salesResultsHikakuDao.selectSalesResultsYearly(companyCd, tenpoGroupNo,
				schApNo, isZeinuki);

		return srhDto;

	}

	/**
	 * 日付から会計期間NOを取得
	 * 
	 * @author shirokawa
	 * @param companyCd
	 * @param date
	 * @return
	 */
	public Integer getAccountingPeriodByDate(final Integer companyCd, final Date date) {
		if (null == companyCd)
			return null;
		if (null == date)
			return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, date);
		return apDto != null ? apDto.getApNo() : null;
	}

	/**
	 * ECサイトの契約有無
	 * 
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd, String serviceCd) {
		KounyuServiceDto kounyuServiceDto = this.kounyuServiceDao.selectById(companyCd, serviceCd);
		if (kounyuServiceDto != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品部門取得
	 */
	public List<GoodsSectionDto> selectGoodsSection(Integer companyCd) {
		return this.goodsSectionDao.selectListByExistGoodsGroup(companyCd);
	}

}
