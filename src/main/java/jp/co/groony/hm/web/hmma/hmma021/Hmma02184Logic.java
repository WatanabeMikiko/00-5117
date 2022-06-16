/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsGroupExpDao;
import jp.co.groony.hm.dao.GoodsSectionExpDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dao.SalesResultsDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupExpDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsSectionExpDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 会計別予算実績－月別 ロジック
 *
 * @author shirokawa
 *
 */
public class Hmma02184Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	private static Logger clog = Logger.getLogger(Hmma02184Logic.class);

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
	 * 日付時刻フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";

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
		List<SalesResultsDto> srItems = new ArrayList<SalesResultsDto>();
		if (GrStr.compareString(hmCommonLogic.getStrParam(companyCd, null, HmConst.C_PARAM_REPORT_DATA_MODE), HmConst.C_PARAM_DELAY)) {
			srItems = this.salesResultsDao.selectSalesResultsYearDelay(companyCd, tenpoGroupNo, apDto.getBeginning(), apDto.getEnding(), isZeinuki);
		} else {
			srItems = this.salesResultsDao.selectSalesResultsYear(companyCd, tenpoGroupNo, apDto.getBeginning(), apDto.getEnding(), isZeinuki);
		}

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
		List<GoodsGroupExpDto> ggeItems = new ArrayList<GoodsGroupExpDto>();
		if (GrStr.compareString(hmCommonLogic.getStrParam(companyCd, null, HmConst.C_PARAM_REPORT_DATA_MODE), HmConst.C_PARAM_DELAY)) {
			ggeItems = this.goodsGroupExpDao.selectGoodsGroupSalesYearDelay(companyCd, tenpoGroupNo, apDto.getBeginning(), apDto.getEnding(), isZeinuki);
		} else {
			ggeItems = this.goodsGroupExpDao.selectGoodsGroupSalesYear(companyCd, tenpoGroupNo, apDto.getBeginning(), apDto.getEnding(), isZeinuki);
		}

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
		SalesResultsHikakuDto srhDto = new SalesResultsHikakuDto();
		if (GrStr.compareString(hmCommonLogic.getStrParam(companyCd, null, HmConst.C_PARAM_REPORT_DATA_MODE), HmConst.C_PARAM_DELAY)) {
			srhDto = this.salesResultsHikakuDao.selectSalesResultsYearlyDelay(companyCd, tenpoGroupNo, schApNo, isZeinuki);
		} else {
			srhDto = this.salesResultsHikakuDao.selectSalesResultsYearly(companyCd, tenpoGroupNo, schApNo, isZeinuki);
		}

		return srhDto;

	}

	/**
	 * 売上実績読み込み
	 */
	public List<SalesResultsDto> readYearlySalesResults(Integer companyCd, String filePath, List<GoodsGroupDto> ggItems,
			List<GoodsSectionDto> gsItems) {
		List<SalesResultsDto> srItems = new ArrayList<SalesResultsDto>();
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			clog.error("ファイル読み込みエラー", e);
			return srItems;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {
			rowCnt++;
			// 最初の2行は読み飛ばす
			if (rowCnt <= 2) {
				continue;
			}

			SalesResultsDto srDto = new SalesResultsDto();
			int colIdx = 0;

			// 1行の各カラムデータの読み込み
			// 月カラムに文字列"合計"が入っている場合は日付変換を行わない
			if (!"合計".equals(csvline[colIdx])) {
				srDto.setSrOpenDate(GrDate.strToTimestamp(csvline[colIdx], "yyyy/MM")); // 月
			}
			colIdx++;
			srDto.setSrSalTotal(strToLong(csvline[colIdx++])); // 売上実績
			srDto.setSrSalTotalCumulative(strToLong(csvline[colIdx++])); // 売上実績累計
			srDto.setChargeTicketsUsed(strToLong(csvline[colIdx++])); // チャージチケット利用
			srDto.setSrDiscount(strToInteger(csvline[colIdx++])); // 割引額
			srDto.setSrObjectivesProceeds(strToLong(csvline[colIdx++])); // 目標
			// srDto.setSrAchievement(strToBigDecimal(csvline[colIdx++])); //
			// 達成度
			// 達成度を○○%から小数点に変換し、少数第4位で四捨五入する
			BigDecimal srAchievement = divide(strToBigDecimal(csvline[colIdx++]), new BigDecimal(100), 3,
					BigDecimal.ROUND_HALF_UP);
			srDto.setSrAchievement(srAchievement == BigDecimal.ZERO ? null : srAchievement);// 達成度
			srDto.setSrHeadCount(strToInteger(csvline[colIdx++])); // 客数
			srDto.setSrHeadCountCumulative(strToInteger(csvline[colIdx++])); // 客数累計
			srDto.setSrFirstHeadCount(strToInteger(csvline[colIdx++])); // 新規
			srDto.setSrRepeaterHeadCount(strToInteger(csvline[colIdx++])); // リピート
			srDto.setSrSalTotalPerHeadCnt(strToBigDecimal(csvline[colIdx++])); // 客単価
			srDto.setSalSaleProceedsCash(strToLong(csvline[colIdx++])); // 現金売上
			srDto.setSalSaleProceedsCredit(strToLong(csvline[colIdx++])); // クレジット売上
			srDto.setSalSaleProceedsTicket(strToLong(csvline[colIdx++])); // 商品券売上
			srDto.setSalSaleProceedsReceivable(strToLong(csvline[colIdx++])); // 売掛売上
			srDto.setSalSaleProceedsCashCumulative(strToLong(csvline[colIdx++])); // 現金売上累計
			srDto.setSalSaleProceedsCreditCumulative(strToLong(csvline[colIdx++])); // クレジット売上累計
			srDto.setSalSaleProceedsTicketCumulative(strToLong(csvline[colIdx++])); // 商品券売上累計
			srDto.setSalSaleProceedsReceivableCumulative(strToLong(csvline[colIdx++])); // 売掛売上累計
			srDto.setReceivablePayment(strToLong(csvline[colIdx++])); // 売掛入金
			srDto.setReceivablePaymentCumulative(strToLong(csvline[colIdx++])); // 売掛入金累計

			srDto.setSrSalTotalPerGroupCnt(BigDecimal.ZERO);

			// 部門別売上
			if (gsItems != null) {
				List<Integer> srGoodsSectionSalesItems = new ArrayList<Integer>();
				for (int i = 0; i < gsItems.size(); i++) {
					srGoodsSectionSalesItems.add(strToInteger(csvline[colIdx++])); // 部門別売上(可変データ)
				}
				srDto.setSrGoodsSectionSalesItems(srGoodsSectionSalesItems);
			}

			// 商品グループ別売上実績
			if (ggItems != null) {
				List<GoodsGroupExpDto> srGoodsGroupSalesItems = new ArrayList<GoodsGroupExpDto>();
				GoodsGroupExpDto ggeDto = null;
				for (int i = 0; i < ggItems.size(); i++) {
					ggeDto = new GoodsGroupExpDto();
					ggeDto.setGgeSalTotal(strToInteger(csvline[colIdx++]));						//売上
					ggeDto.setGoodsGroupChargeTicketsUsed(strToLong(csvline[colIdx++]));		//チャージチケット利用
					srGoodsGroupSalesItems.add(ggeDto); // 商品グループ別売上実績(可変データ)
				}
				srDto.setSrGoodsGroupSalesItems(srGoodsGroupSalesItems);
			}

			if (csvline.length > colIdx) {
				srDto.setSalPostage(strToLong(csvline[colIdx++])); // 送料
				srDto.setSalSettlementFee(strToLong(csvline[colIdx++])); // 手数料
			} else {
				srDto.setSalPostage(0L); // 送料
				srDto.setSalSettlementFee(0L); // 手数料
			}

			srItems.add(srDto);
		}

		return srItems;

	}

	// /**
	// * 商品グループ情報読み込み
	// */
	// public List<GoodsGroupDto> readGoodsGroup(Integer companyCd, String
	// filePath) {
	// List<GoodsGroupDto> ggItems = new ArrayList<GoodsGroupDto>();
	// CSVReader csvReader = null;
	// List<String[]> csvLines = null;
	// try {
	// csvReader = new CSVReader(new InputStreamReader(new
	// FileInputStream(filePath ), "windows-31J") );
	// csvLines = csvReader.readAll();
	// csvReader.close();
	// } catch (IOException e) {
	// clog.error("ファイル読み込みエラー", e);
	// return ggItems;
	// }
	//
	// int rowCnt = 0;
	// for( String[] csvline : csvLines ) {
	// rowCnt++;
	// //最初の1行は読み飛ばす
	// if (rowCnt <= 1) {
	// continue;
	// }
	//
	// GoodsGroupDto dto = new GoodsGroupDto();
	// int colIdx = 0;
	//
	//
	// // 会社コード
	// dto.setCompanyCd(strToInteger(csvline[colIdx++]));
	//
	// // 商品グループ
	// dto.setGoodsGroup(csvline[colIdx++]);
	//
	// // 店舗グループ
	// dto.setTenpoGroupNo(strToInteger(csvline[colIdx++]));
	//
	// // 商品グループ名
	// dto.setGoodsGroupName(csvline[colIdx++]);
	//
	// // 表示順序
	// dto.setDspOrder(strToInteger(csvline[colIdx++]));
	//
	// // 作業時間
	// dto.setWorkingHours(GrDate.strToTimestamp(csvline[colIdx++],
	// FORMAT_YYYYMMDDHHMM));
	//
	// // 売上分類CD
	// dto.setSalesGroupingCd(csvline[colIdx++]);
	//
	// // 領収書区分CD
	// dto.setReceiptGroupingCd(csvline[colIdx++]);
	//
	// // 登録ユーザー
	// dto.setRegUser(csvline[colIdx++]);
	//
	// // 登録日付
	// dto.setRegDate(GrDate.strToTimestamp(csvline[colIdx++],
	// FORMAT_YYYYMMDDHHMM));
	//
	// // 更新ユーザー
	// dto.setUpdUser(csvline[colIdx++]);
	//
	// // 更新日付
	// dto.setTimestamp(GrDate.strToTimestamp(csvline[colIdx++],
	// FORMAT_YYYYMMDDHHMM));
	//
	// // 部門コード
	// dto.setSectionCd(strToInteger(csvline[colIdx++]));
	//
	// // 店舗グループネーム
	// dto.setTenpoGroupName(csvline[colIdx++]);
	//
	// // 表示用店舗グループ名
	// dto.setTenpoGroupNameDisp(csvline[colIdx++]);
	//
	// // 部門名
	// dto.setSectionName(csvline[colIdx++]);
	//
	// ggItems.add(dto);
	// }
	//
	// return ggItems;
	//
	// }

	/**
	 * 部門情報読み込み
	 */
	public List<GoodsSectionDto> readGoodsSection(Integer companyCd, String filePath) {
		List<GoodsSectionDto> gsItems = new ArrayList<GoodsSectionDto>();
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			clog.error("ファイル読み込みエラー", e);
			return gsItems;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {
			rowCnt++;
			// 最初の1行は読み飛ばす
			if (rowCnt <= 1) {
				continue;
			}

			GoodsSectionDto dto = new GoodsSectionDto();
			int colIdx = 0;

			// 部門コード
			dto.setSectionCd(strToInteger(csvline[colIdx++]));

			// 会社コード
			dto.setCompanyCd(strToInteger(csvline[colIdx++]));

			// 部門名
			dto.setSectionName(csvline[colIdx++]);

			// 略称名
			dto.setSectionNameShort(csvline[colIdx++]);

			// 表示順序
			dto.setDspOrder(strToInteger(csvline[colIdx++]));

			// 同期日時
			dto.setSyncKeyDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 登録ユーザー
			dto.setRegUser(csvline[colIdx++]);

			// 登録日付
			dto.setRegDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 更新ユーザー
			dto.setUpdUser(csvline[colIdx++]);

			// 更新日付
			dto.setUpdDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			gsItems.add(dto);
		}

		return gsItems;

	}

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private Long strToLong(String str) {
	//
	// if (GrStr.isBlank(str) || !GrStr.isNumeric(str)) {
	// return null;
	// } else {
	// return new Long(str);
	// }
	// }

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private Integer strToInteger(String str) {
	//
	// if (GrStr.isBlank(str) || !GrStr.isNumeric(str)) {
	// return 0;
	// } else {
	// return new Integer(str);
	// }
	// }

	/**
	 *
	 * @param str
	 * @return
	 */
	private BigDecimal strToBigDecimal(String str) {

		if (GrStr.isBlank(str) || GrStr.isBlank(str.replace(",", "").replace("%", "").replace("-", ""))) {
			return null;
		} else {
			return new BigDecimal(str.replace(",", "").replace("%", ""));
		}
	}

	private BigDecimal divide(BigDecimal bd1, BigDecimal bd2, int scale, int roundingMode) {
		BigDecimal result = BigDecimal.ZERO;
		if (bd1 != null && bd2 != null) {
			if (bd2.compareTo(BigDecimal.ZERO) != 0) {
				result = bd1.divide(bd2, scale, roundingMode);
			}
		}
		return result;
	}

	/**
	 * 同時期合計取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param srItems
	 * @param apNo
	 * @param isZeinuki
	 * @return
	 * @throws ParseException
	 * @throws IOException
	 */
	public SalesResultsDto getDouzikiTotal(Integer companyCd, Integer tenpoGroupNo, List<SalesResultsDto> srItems, Integer apNo, boolean isZeinuki) throws ParseException, IOException{

		if(apNo == null)return null;

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd, apNo);

		//同時期の終了日
		Date douzikiEndOpenDate = this.getAccountingPeriodDouzikiEndDate(companyCd, apDto);

		//日ごとに読み込む開始日
		Date dailyStartOpenDate = this.getAccountingPeriodDouzikiDailyStartOpenDate(companyCd, douzikiEndOpenDate);

		//月ごとのデータから読み込む終了日
		Date monthlyEndOpenDate;
		if(dailyStartOpenDate != null){
			monthlyEndOpenDate = GrDate.addDate(dailyStartOpenDate, -1);
		}else{
			monthlyEndOpenDate = douzikiEndOpenDate;
		}

		//月ごとのデータから集計（monthlyEndOpenDateまでを集計）
		String strEndOpenDate = GrDate.dateToStr(monthlyEndOpenDate, "yyyyMMdd");
		Long srSalTotal = 0l;
		Integer srHeadCount = 0;
		Integer srGroupCount = 0;
		for(SalesResultsDto sr : srItems){
			if(GrDate.timestampToStr(sr.getSrOpenDate(), "yyyyMMdd").compareTo(strEndOpenDate) > 0)break;
			if(sr.getSrSalTotal() != null)srSalTotal += sr.getSrSalTotal();
			if(sr.getSrHeadCount() != null)srHeadCount += sr.getSrHeadCount();
			if(sr.getSrGroupCount() != null)srGroupCount += sr.getSrGroupCount();
		}

		//日ごとのデータから集計（dailyStartOpenDateからdouzikiEndOpenDateまでを集計）
		if(dailyStartOpenDate != null){

			if(this.isHmma02180CSV(companyCd)){
				//CSVから読み込み
				Calendar calDailyStartOpenDate = Calendar.getInstance();
				calDailyStartOpenDate.setTime(dailyStartOpenDate);

				List<SalesResultsDto> srDailyItems =
						this.readHmma02180CSVFile(companyCd, tenpoGroupNo,
								calDailyStartOpenDate.get(Calendar.YEAR), calDailyStartOpenDate.get(Calendar.MONTH) + 1, isZeinuki);

				strEndOpenDate = GrDate.dateToStr(douzikiEndOpenDate, "yyyyMMdd");

				for(SalesResultsDto sr : srDailyItems){
					if(GrDate.timestampToStr(sr.getSrOpenDate(), "yyyyMMdd").compareTo(strEndOpenDate) > 0)break;
					if(sr.getSrSalTotal() != null)srSalTotal += sr.getSrSalTotal();
					if(sr.getSrHeadCount() != null)srHeadCount += sr.getSrHeadCount();
					if(sr.getSrGroupCount() != null)srGroupCount += sr.getSrGroupCount();
				}

			}else{
				//SQLで集計
				SalesResultsDto dailySr = this.salesResultsDao.selectSalesResultsHikaku(companyCd, tenpoGroupNo,
						GrDate.dateToTimestamp(dailyStartOpenDate), GrDate.dateToTimestamp(douzikiEndOpenDate), isZeinuki);
				if(dailySr.getSrSalTotal() != null)srSalTotal += dailySr.getSrSalTotal();
				if(dailySr.getSrHeadCount() != null)srHeadCount += dailySr.getSrHeadCount();
				if(dailySr.getSrGroupCount() != null)srGroupCount += dailySr.getSrGroupCount();
			}

		}

		SalesResultsDto douzikiTotalSr = new SalesResultsDto();

		douzikiTotalSr.setSrSalTotal(srSalTotal);
		douzikiTotalSr.setSrHeadCount(srHeadCount);
		douzikiTotalSr.setSrGroupCount(srGroupCount);

		// 返品(負数)対応
		if (0 < douzikiTotalSr.getSrSalTotal() && 0 < douzikiTotalSr.getSrHeadCount()) {
			douzikiTotalSr.setSrSalTotalPerHeadCnt(new BigDecimal(douzikiTotalSr.getSrSalTotal())
					.divide(new BigDecimal(douzikiTotalSr.getSrHeadCount()), 2, BigDecimal.ROUND_HALF_UP));
		} else {
			douzikiTotalSr.setSrSalTotalPerHeadCnt(BigDecimal.ZERO);
		}
		// 組単価 = 売上実績(srSalTotal) / 組数(srGroupCount)
		if (douzikiTotalSr.getSrGroupCount() != 0) {
			douzikiTotalSr.setSrSalTotalPerGroupCnt(new BigDecimal(douzikiTotalSr.getSrSalTotal())
					.divide(new BigDecimal(douzikiTotalSr.getSrGroupCount()), 2, BigDecimal.ROUND_HALF_UP));
		} else {
			douzikiTotalSr.setSrSalTotalPerGroupCnt(new BigDecimal(0));
		}

		return douzikiTotalSr;
	}

	/**
	 * 会計別予算実績－日別をCSVの内容で表示する判定
	 *
	 * @return
	 */
	public boolean isHmma02180CSV(Integer companyCd) {

		String hmma021CustomizeImagine = this.hmCommonLogic.getStrParam(companyCd, null,
				"Hmma02180STask");

		if (!GrStr.isBlank(hmma021CustomizeImagine) && HmConst.PARAM_ON.equals(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
	}

	/**
	 * 会計別予算実績－日別csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<SalesResultsDto> readHmma02180CSVFile(Integer companyCd, Integer tenpoGroupNo, Integer year, Integer month, boolean isZeinuki) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + companyCd + File.separator
				+ "Hmma02180STask" + File.separator + tenpoGroupNo;

		String filePath = dir + File.separator + "expdata_" + String.valueOf(year)
				+ GrStr.fixStr(String.valueOf(month), 2, "0") + "_" + (isZeinuki ? "zeinuki" : "zeikomi")
				+ ".csv";

		List<SalesResultsDto> srItems = new ArrayList<SalesResultsDto>();
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			if (!new File(filePath).exists()) {
				return null;
			}
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			clog.error("ファイル読み込みエラー", e);
			return srItems;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {
			rowCnt++;
			// 最初の2行は読み飛ばす
			if (rowCnt <= 2) {
				continue;
			}

			SalesResultsDto srDto = new SalesResultsDto();
			int colIdx = 0;

			// 1行の各カラムデータの読み込み
			// 月カラムに文字列"合計"が入っている場合は日付変換を行わない
			if (!"合計".equals(csvline[colIdx])) {
				if (csvline[colIdx] != null) {
					srDto.setSrOpenDate(GrDate.strToTimestamp(csvline[colIdx].replace(" ", ""), "yyyy/MM/dd")); // 日
					srDto.setSrWeekCd(String.valueOf(GrDate.getDayOfWeekInt(srDto.getSrOpenDate()))); // 曜日コード
					srDto.setSrWeekText(GrDate.getDayOfWeek(srDto.getSrOpenDate())); // 曜日文字列
				}
			}
			colIdx++;
			String tenpoCnt = csvline[colIdx++]; // 営業店舗数/店舗数
			if (tenpoCnt != null) {
				String[] tenpoCntArray = tenpoCnt.split("/");
				if (tenpoCntArray.length == 2) {
					srDto.setSrOpenTenpoCnt(strToInteger(tenpoCntArray[0].replace(" ", ""))); // 営業店舗数
					srDto.setSrTenpoCnt(strToInteger(tenpoCntArray[1])); // 店舗数
				}
			}
			srDto.setSrSalTotal(strToLong(csvline[colIdx++])); // 売上実績
			srDto.setSrSalTotalCumulative(strToLong(csvline[colIdx++])); // 売上実績累計
			srDto.setChargeTicketsUsed(strToLong(csvline[colIdx++])); // チャージチケット利用
			srDto.setSrDiscount(strToInteger(csvline[colIdx++])); // 割引額
			srDto.setSrObjectivesProceeds(strToLong(csvline[colIdx++])); // 目標
			BigDecimal srAchievement = divide(strToBigDecimal(csvline[colIdx++]), new BigDecimal(100), 3,
					BigDecimal.ROUND_HALF_UP);
			srDto.setSrAchievement(srAchievement == BigDecimal.ZERO ? null : srAchievement);// 達成度
			srDto.setSrHeadCount(strToInteger(csvline[colIdx++])); // 客数
			srDto.setSrHeadCountCumulative(strToInteger(csvline[colIdx++])); // 客数累計
			srDto.setSrFirstHeadCount(strToInteger(csvline[colIdx++])); // 新規
			srDto.setSrRepeaterHeadCount(strToInteger(csvline[colIdx++])); // リピート
			srDto.setSrSalTotalPerHeadCnt(strToBigDecimal(csvline[colIdx++])); // 客単価
			srDto.setSalSaleProceedsCash(strToLong(csvline[colIdx++])); // 現金売上
			srDto.setSalSaleProceedsCredit(strToLong(csvline[colIdx++])); // クレジット売上
			srDto.setSalSaleProceedsTicket(strToLong(csvline[colIdx++])); // 商品券売上
			srDto.setSalSaleProceedsReceivable(strToLong(csvline[colIdx++])); // 売掛売上
			srDto.setSalSaleProceedsCashCumulative(strToLong(csvline[colIdx++])); // 現金売上累計
			srDto.setSalSaleProceedsCreditCumulative(strToLong(csvline[colIdx++])); // クレジット売上累計
			srDto.setSalSaleProceedsTicketCumulative(strToLong(csvline[colIdx++])); // 商品券売上累計
			srDto.setSalSaleProceedsReceivableCumulative(strToLong(csvline[colIdx++])); // 売掛売上累計
			srDto.setReceivablePayment(strToLong(csvline[colIdx++])); // 売掛入金
			srDto.setReceivablePaymentCumulative(strToLong(csvline[colIdx++])); // 売掛入金累計

			srDto.setSrSalTotalPerGroupCnt(BigDecimal.ZERO);

//			// 部門別売上
//			if (gsItems != null) {
//				List<Integer> srGoodsSectionSalesItems = new ArrayList<Integer>();
//				for (int i = 0; i < gsItems.size(); i++) {
//					srGoodsSectionSalesItems.add(strToInteger(csvline[colIdx++])); // 部門別売上(可変データ)
//				}
//				srDto.setSrGoodsSectionSalesItems(srGoodsSectionSalesItems);
//			}
//
//			// 商品グループ別売上実績
//			if (ggItems != null) {
//				List<GoodsGroupExpDto> srGoodsGroupSalesItems = new ArrayList<GoodsGroupExpDto>();
//				GoodsGroupExpDto ggeDto = null;
//				for (int i = 0; i < ggItems.size(); i++) {
//					ggeDto = new GoodsGroupExpDto();
//					ggeDto.setGgeSalTotal(strToInteger(csvline[colIdx++]));						//売上
//					ggeDto.setGoodsGroupChargeTicketsUsed(strToLong(csvline[colIdx++]));		//チャージチケット利用
//					srGoodsGroupSalesItems.add(ggeDto); // 商品グループ別売上実績(可変データ)
//				}
//				srDto.setSrGoodsGroupSalesItems(srGoodsGroupSalesItems);
//			}

			if (csvline.length > colIdx) {
				srDto.setSalPostage(strToLong(csvline[colIdx++])); // 送料
				srDto.setSalSettlementFee(strToLong(csvline[colIdx++])); // 手数料
			} else {
				srDto.setSalPostage(0L); // 送料
				srDto.setSalSettlementFee(0L); // 手数料
			}

			srItems.add(srDto);
		}

		return srItems;

	}

	/**
	 * 同時期の比較表用の売上実績データ取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param isZeinuki
	 * @param apNo
	 * @return
	 * @throws ParseException
	 */
	public SalesResultsDto getSalesResultsHikakuDouziki(Integer companyCd, Integer tenpoGroupNo, Boolean isZeinuki, Integer apNo) throws ParseException{

		if(apNo == null)return null;

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd, apNo);

		Timestamp startOpenDate = GrDate.dateToTimestamp(apDto.getBeginning());
		Timestamp endOpenDate = GrDate.dateToTimestamp(this.getAccountingPeriodDouzikiEndDate(companyCd, apDto));

		return this.salesResultsDao.selectSalesResultsHikaku(companyCd, tenpoGroupNo, startOpenDate, endOpenDate, isZeinuki);

	}

}
