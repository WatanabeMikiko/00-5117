/**
 * 売上管理
 * 店舗-営業日報 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.seasar.framework.beans.util.Beans;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChangeDto;
import jp.co.groony.hm.dto.DailyRegistCountDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Create;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗-営業日報
 *
 * @author abe
 */
public class Hmma021C1Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021C1";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeSta_2;

	/**
	 * 出力開始年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeSta_3;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 出力終了年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeEnd_2;

	/**
	 * 出力終了年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeEnd_3;

	/**
	 * 出力対象開始日
	 */
	@PageScope
	public Date outputDateStart;

	/**
	 * 出力対象日
	 */
	@PageScope
	public Date outputDate;

	/**
	 * 出力対象日の曜日
	 */
	@PageScope
	public String outputWeekDsp;

	/**
	 * 報告者名
	 */
	@PageScope
	public String reportUserName;

	/**
	 * 作成日(現在日付)
	 */
	@PageScope
	public Date reportDate;

	/**
	 * 作成日の曜日
	 */
	@PageScope
	public String reportWeekDsp;

	// ----- アゲイン・キャンセル数 -----
	/**
	 * アゲイン数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cancelCount;

	/**
	 * キャンセル数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long againCount;

	// ----- 預かり消費税 -----
	/**
	 * 消費税率
	 */
	@PageScope
	public Float consumptionTaxRate;

	/**
	 * 内税合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long inConsumptionTax;

	/**
	 * 外税合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long exConsumptionTax;

	/**
	 * 消費税額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long consumptionTax;

	// ----- 売上集計 -----
	/**
	 * 売上目標金額(日単位)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectsProceeds;

	/**
	 * 売上目標金額(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectsProceedsTax;

	/**
	 * 総売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSales;

	/**
	 * 総売上（保持用）
	 */
	@PageScope
	public Long salesReportDataTotalSales;

	/**
	 * 総売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalesTax;

	/**
	 * 差額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long difference;

	/**
	 * 差額(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long differenceTax;

	// ----- 売上項目別内訳 -----
	/**
	 * 指名技術売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long nominateTechSales;
	/**
	 * 指名技術売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long nominateTechSalesTax;
	/**
	 * 指名技術売上(売上比率)
	 */
	@PageScope
	public Float nominateTechRate;
	/**
	 * 指名技術売上(売上比率) 表示用
	 */
	@PageScope
	public String nominateTechRateDsp;

	/**
	 * 指名料金売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long nominateSales;
	/**
	 * 指名料金売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long nominateSalesTax;
	/**
	 * 指名料金売上(売上比率)
	 */
	@PageScope
	public Float nominateSalesRate;
	/**
	 * 指名料金売上(売上比率) 表示用
	 */
	@PageScope
	public String nominateSalesRateDsp;

	/**
	 * フリー技術売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeTechSales;
	/**
	 * フリー技術売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeTechSalesTax;
	/**
	 * フリー技術売上(売上比率)
	 */
	@PageScope
	public Float freeTechSalesRate;
	/**
	 * フリー技術売上(売上比率) 表示用
	 */
	@PageScope
	public String freeTechSalesRateDsp;

	/**
	 * 入会金売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long entrancePriceSales;
	/**
	 * 入会金売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long entrancePriceSalesTax;
	/**
	 * 入会金売上(売上比率)
	 */
	@PageScope
	public Float entrancePriceSalesRate;
	/**
	 * 入会金売上(売上比率) 表示用
	 */
	@PageScope
	public String entrancePriceSalesRateDsp;

	/**
	 * 解約料売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cancellationPriceSales;
	/**
	 * 解約料売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cancellationPriceSalesTax;
	/**
	 * 解約料売上(売上比率)
	 */
	@PageScope
	public Float cancellationPriceSalesRate;
	/**
	 * 解約料売上(売上比率) 表示用
	 */
	@PageScope
	public String cancellationPriceSalesRateDsp;

	/**
	 * 店販売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellSales;
	/**
	 * 店販売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellSalesTax;
	/**
	 * 店販売上(売上比率)
	 */
	@PageScope
	public Float storeSellSalesRate;
	/**
	 * 店販売上(売上比率) 表示用
	 */
	@PageScope
	public String storeSellSalesRateDsp;

	/**
	 * チケット販売売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketSales;
	/**
	 * チケット販売売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketSalesTax;
	/**
	 * チケット販売売上(売上比率)
	 */
	@PageScope
	public Float ticketSalesRate;
	/**
	 * チケット販売売上(売上比率) 表示用
	 */
	@PageScope
	public String ticketSalesRateDsp;

	/**
	 * 社販売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long companySales;
	/**
	 * 社販売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long companySalesTax;
	/**
	 * 社販売上(売上比率)
	 */
	@PageScope
	public Float companySalesRate;
	/**
	 * 社販売上(売上比率) 表示用
	 */
	@PageScope
	public String companySalesRateDsp;

	/**
	 * 決済手数料(EC売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSettlementFee;
	/**
	 * 決済手数料(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSettlementFeeTax;
	/**
	 * 決済手数料(売上比率)
	 */
	@PageScope
	public Float totalSettlementFeeRate;
	/**
	 * 決済手数料(売上比率) 表示用
	 */
	@PageScope
	public String totalSettlementFeeRateDsp;

	/**
	 * 送料(EC売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalPostage;
	/**
	 * 送料(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalPostageTax;
	/**
	 * 送料(売上比率)
	 */
	@PageScope
	public Float totalPostageRate;
	/**
	 * 送料(売上比率) 表示用
	 */
	@PageScope
	public String totalPostageRateDsp;

	// ----- 顧客項目別内訳 -----
	/**
	 * 新規客売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long newCustomertSales;
	/**
	 * 新規客売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long newCustomertSalesTax;
	/**
	 * 新規客売上(売上比率)
	 */
	@PageScope
	public Float newCustomertSalesRate;
	/**
	 * 新規客売上(売上比率) 表示用
	 */
	@PageScope
	public String newCustomertSalesRateDsp;

	/**
	 * リピート客売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long repeatCustomertSales;
	/**
	 * リピート客売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long repeatCustomertSalesTax;
	/**
	 * リピート客売上(売上比率)
	 */
	@PageScope
	public Float repeatCustomertSalesRate;
	/**
	 * リピート客売上(売上比率) 表示用
	 */
	@PageScope
	public String repeatCustomertSalesRateDsp;

	/**
	 * 女性客売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexFemaleCustomerSales;
	/**
	 * 女性客売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexFemaleCustomerSalesTax;
	/**
	 * 女性客売上(売上比率)
	 */
	@PageScope
	public Float sexFemaleCustomerSalesRate;
	/**
	 * 女性客売上(売上比率) 表示用
	 */
	@PageScope
	public String sexFemaleCustomerSalesRateDsp;

	/**
	 * 男性客売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexManCustomerSales;
	/**
	 * 男性客売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexManCustomerSalesTax;
	/**
	 * 男性客売上(売上比率)
	 */
	@PageScope
	public Float sexManCustomerSalesRate;
	/**
	 * 男性客売上(売上比率) 表示用
	 */
	@PageScope
	public String sexManCustomerSalesRateDsp;

	/**
	 * 不明客売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexOtherCustomerSales;
	/**
	 * 不明客売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexOtherCustomerSalesTax;
	/**
	 * 不明客売上(売上比率)
	 */
	@PageScope
	public Float sexOtherCustomerSalesRate;
	/**
	 * 不明客売上(売上比率) 表示用
	 */
	@PageScope
	public String sexOtherCustomerSalesRateDsp;

	// ----- 部門別内訳 -----
	@PageScope
	public List<SalesReportDataTenpoDto.GroupSectionSalesItem> goodsSectionItems;

	/**
	 * 部門ごとの売上 有無
	 */
	@PageScope
	public boolean existGoodsSectionItems;
	/*----------------------------------------------*/
	/* Teeda用(goodsSectionItemsメンバ) */
	/*----------------------------------------------*/
	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsSectionSales;
	/**
	 * 内税
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsSectionTax;
	/**
	 * 売上比率
	 */
	@PageScope
	public Float goodsSectionRate;
	/**
	 * 売上比率 表示用
	 */
	@PageScope
	public String goodsSectionRateDsp;

	// ----- 税金グループ別内訳 -----
	/**
	 * 税金グループごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.TaxGroupItem> taxGroupItems;
	/**
	 * 商品グループごとの売上クラス index
	 */
	@PageScope
	public int taxGroupIndex;

	// ----- 商品グループ別内訳 -----
	/**
	 * 商品グループごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.GroupSalesItem> goodsGroupItems;
	/**
	 * 商品グループごとの売上クラス index
	 */
	@PageScope
	public int goodsGroupIndex;

	/**
	 * 商品グループごとの売上 有無
	 */
	@PageScope
	public boolean existGoodsGroupItems;

	/**
	 * 税金グループごとの売上 有無
	 */
	@PageScope
	public boolean existTaxGroupItems;

	// ----- 社販 商品グループ別内訳 -----
	/**
	 * 社販 商品グループごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.GroupSalesItem> companyGoodsGroupItems;

	/*----------------------------------------------*/
	/* Teeda用(GroupSalesItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * (社販)商品グループ名
	 */
	@PageScope
	public String sellGroupName;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellGroupSales;
	/**
	 * 内税
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellGroupTax;
	/**
	 * 売上比率
	 */
	@PageScope
	public Float sellGroupRate;
	/**
	 * 売上比率 表示用
	 */
	@PageScope
	public String sellGroupRateDsp;
	/**
	 * 商品グループチャージチケット利用額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellGroupChargeTicketsUsed;

	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long customersCount;

	/**
	 * 客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long perCustomer;


	// ----- チケット別内訳 -----
	/**
	 * チケットごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.TicketSellItem> ticketSellItems;

	/**
	 * チケットごとの売上 有無
	 */
	@PageScope
	public boolean existTicketSellItems;

	/*----------------------------------------------*/
	/* Teeda用(TaxGroupItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * グループ名
	 */
	@PageScope
	public String taxRate;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long taxRateSales;

	/*----------------------------------------------*/
	/* Teeda用(TicketSellItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * チケット名
	 */
	@PageScope
	public String sellTicketName;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellTicketSales;
	/**
	 * 内税
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellTicketTax;
	/**
	 * 売上比率
	 */
	@PageScope
	public Float sellTicketRate;
	/**
	 * 売上比率 表示用
	 */
	@PageScope
	public String sellTicketRateDsp;

	/**
	 * 売上額合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellTicketSalesTotal;
	/**
	 * 内税合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellTicketTaxTotal;
	/**
	 * 売上比率合計
	 */
	@PageScope
	public Float sellTicketRateTotal;
	/**
	 * 売上比率合計 表示用
	 */
	@PageScope
	public String sellTicketRateDspTotal;

	// ----- 金種別内訳 -----
	/**
	 * 現金売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cashSales;
	/**
	 * 現金売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cashSalesTax;
	/**
	 * 現金売上(売上比率)
	 */
	@PageScope
	public Float cashSalesRate;
	/**
	 * 現金売上(売上比率) 表示用
	 */
	@PageScope
	public String cashSalesRateDsp;

	/**
	 * クレジット売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long creditSales;
	/**
	 * クレジット売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long creditSalesTax;
	/**
	 * クレジット売上(売上比率)
	 */
	@PageScope
	public Float creditSalesRate;
	/**
	 * クレジット売上(売上比率) 表示用
	 */
	@PageScope
	public String creditSalesRateDsp;

	/**
	 * 商品券売上(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketSellSales;
	/**
	 * 商品券売上(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketSellSalesTax;
	/**
	 * 商品券売上(売上比率)
	 */
	@PageScope
	public Float ticketSellSalesRate;

	/**
	 * 商品券売上(売上比率) 表示用
	 */
	@PageScope
	public String ticketSellSalesRateDsp;

	/**
	 * 売掛金(売上)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableSales;
	/**
	 * 売掛金(内税)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableSalesTax;
	/**
	 * 売掛金(売上比率)
	 */
	@PageScope
	public Float receivableSalesRate;

	/**
	 * 売掛金(売上比率) 表示用
	 */
	@PageScope
	public String receivableSalesRateDsp;

	/**
	 * 非課税商品券売上 表示用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long saleProceedsTaxfree;

	// ----- 売掛管理 -----
	/**
	 * 売掛金(前日残高)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long beforeReceivable;
	/**
	 * 売掛金(本日入金)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long paymentReceivable;
	/**
	 * 売掛金(本日残金)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long todayReceivable;

	// ----- 売掛金種内訳管理 -----
	/**
	 * 金種ごとの管理クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto> receivableItems;
	/**
	 * 入金金額 現金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableCash;
	/**
	 * 入金金額 クレジット
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableCredit;
	/**
	 * 入金金額 金券
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableTicket;
	/**
	 * 入金金額 送金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableRemittance;
	/**
	 * 入金金額 振込
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableTransfer;
	/**
	 * 入金金額 振替
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivableChange;

	/**
	 * 入金金額 現金件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalCashCount;
	/**
	 * 入金金額 クレジット件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalCreditCount;
	/**
	 * 入金金額 金券件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalTicketCount;
	/**
	 * 入金金額 送金件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalRemittanceCount;
	/**
	 * 入金金額 振込件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalTransferCount;
	/**
	 * 入金金額 振替件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalChangeCount;

	/**
	 * 端末ID
	 */
	@SubapplicationScope
	public String termId;
	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public Integer salesNo;
	/**
	 * 売上明細NO
	 */
	@SubapplicationScope
	public Integer salesDetailsNo;
	/**
	 * 売掛インポートNO
	 */
	@SubapplicationScope
	public Integer hirePurchaseImportNo;

	// ----- チケット利用管理 -----
	/**
	 * チケットごとの利用管理クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.TicketUsedItem> ticketUsedItems;

	/**
	 * チケットごとの利用 有無
	 */
	@PageScope
	public boolean existTicketUsedItems;

	/*----------------------------------------------*/
	/* Teeda用(TicketUsedItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * チケット名
	 */
	@PageScope
	public String usedTicketName;
	/**
	 * 利用件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketCount;
	/**
	 * 利用額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketPrice;
	/**
	 * 残高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketReceivable;

	/**
	 * 利用件数合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketCountTotal;
	/**
	 * 利用額合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketPriceTotal;
	/**
	 * 残高金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketReceivableTotal;

	// ----- 期限切れチケット管理 -----
	/**
	 * チケットごとの期限切れ管理クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.TicketLimitItem> ticketLimitItems;

	/**
	 * チケットごと期限切れ 有無
	 */
	@PageScope
	public boolean existTicketLimitItems;

	/*----------------------------------------------*/
	/* Teeda用(TicketLimitItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * チケット名
	 */
	@PageScope
	public String limitTicketName;
	/**
	 * 期限切れ件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long limitTicketCount;
	/**
	 * 期限切れ額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long limitTicketPrice;

	// ----- 割引集計 -----
	/**
	 * 割引集計クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.TotalDiscountItem> totalDiscountItems;

	/*----------------------------------------------*/
	/* Teeda用(TotalDiscountItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * 割引名
	 */
	@PageScope
	public String totalDiscountName;
	/**
	 * 割引件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalDiscountCount;
	/**
	 * 割引額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalDiscountPrice;

	// ----- 客数集計 -----
	/**
	 * 売上客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesVisitorCount;
	/**
	 * 売上客数(客単価)
	 */
	@PageScope
	public Float salesVisitorUnitPrice;
	/**
	 * 売上客数(客単価) 表示用
	 */
	@PageScope
	public String salesVisitorUnitPriceDsp;

	/**
	 * チケット利用客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long useTicketCount;
	/**
	 * チケット利用客数(客単価)
	 */
	@PageScope
	public Float useTicketUnitPrice;
	/**
	 * チケット利用客数(客単価) 表示用
	 */
	@PageScope
	public String useTicketUnitPriceDsp;

	/**
	 * 総来客数(客数) 売上客数 + チケット利用客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalVisitorCount;

	/**
	 * チケット販売客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketSalesCount;
	/**
	 * チケット販売客数(客単価)
	 */
	@PageScope
	public Float ticketSalesUnitPrice;
	/**
	 * チケット販売客数(客単価) 表示用
	 */
	@PageScope
	public String ticketSalesUnitPriceDsp;
	/**
	 * チケット販売客数(比率)
	 */
	@PageScope
	public Float ticketSalesCountRate;
	/**
	 * チケット販売客数(比率) 表示用
	 */
	@PageScope
	public String ticketSalesCountRateDsp;

	/**
	 * 指名技術客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long nominateTechCount;
	/**
	 * 指名技術客数(客単価)
	 */
	@PageScope
	public Float nominateTechUnitPrice;
	/**
	 * 指名技術客数(客単価) 表示用
	 */
	@PageScope
	public String nominateTechUnitPriceDsp;
	/**
	 * 指名技術客数(比率)
	 */
	@PageScope
	public Float nominateTechCountRate;
	/**
	 * 指名技術客数(比率) 表示用
	 */
	@PageScope
	public String nominateTechCountRateDsp;

	/**
	 * フリー技術客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeTechCount;
	/**
	 * フリー技術客数(客単価)
	 */
	@PageScope
	public Float freeTechUnitPrice;
	/**
	 * フリー技術客数(客単価) 表示用
	 */
	@PageScope
	public String freeTechUnitPriceDsp;
	/**
	 * フリー技術客数(比率)
	 */
	@PageScope
	public Float freeTechCountRate;
	/**
	 * フリー技術客数(比率) 表示用
	 */
	@PageScope
	public String freeTechCountRateDsp;

	/**
	 * 店販客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellCount;
	/**
	 * 店販客数(客単価)
	 */
	@PageScope
	public Float storeSellUnitPrice;
	/**
	 * 店販客数(客単価) 表示用
	 */
	@PageScope
	public String storeSellUnitPriceDsp;
	/**
	 * 店販客数(比率)
	 */
	@PageScope
	public Float storeSellCountRate;
	/**
	 * 店販客数(比率) 表示用
	 */
	@PageScope
	public String storeSellCountRateDsp;

	/**
	 * 社販客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long companySalesCount;
	/**
	 * 社販客数(客単価)
	 */
	@PageScope
	public Float companySalesUnitPrice;
	/**
	 * 社販客数(客単価) 表示用
	 */
	@PageScope
	public String companySalesUnitPriceDsp;
	/**
	 * 社販客数(比率)
	 */
	@PageScope
	public Float companySalesCountRate;
	/**
	 * 社販客数(比率) 表示用
	 */
	@PageScope
	public String companySalesCountRateDsp;

	/**
	 * 新規客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long newCustomertCount;
	/**
	 * 新規客数(客単価)
	 */
	@PageScope
	public Float newCustomertUnitPrice;
	/**
	 * 新規客数(客単価) 表示用
	 */
	@PageScope
	public String newCustomertUnitPriceDsp;
	/**
	 * 新規客数(比率)
	 */
	@PageScope
	public Float newCustomertCountRate;
	/**
	 * 新規客数(比率) 表示用
	 */
	@PageScope
	public String newCustomertCountRateDsp;

	/**
	 * リピート客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long repeatCustomertCount;
	/**
	 * リピート客数(客単価)
	 */
	@PageScope
	public Float repeatCustomertUnitPrice;
	/**
	 * リピート客数(客単価) 表示用
	 */
	@PageScope
	public String repeatCustomertUnitPriceDsp;
	/**
	 * リピート客数(比率)
	 */
	@PageScope
	public Float repeatCustomertCountRate;
	/**
	 * リピート客数(比率) 表示用
	 */
	@PageScope
	public String repeatCustomertCountRateDsp;

	/**
	 * 女性客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexFemaleCount;
	/**
	 * 女性客数(客単価)
	 */
	@PageScope
	public Float sexFemaleUnitPrice;
	/**
	 * 女性客数(客単価) 表示用
	 */
	@PageScope
	public String sexFemaleUnitPriceDsp;
	/**
	 * 女性客数(比率)
	 */
	@PageScope
	public Float sexFemaleCountRate;
	/**
	 * 女性客数(比率) 表示用
	 */
	@PageScope
	public String sexFemaleCountRateDsp;

	/**
	 * 男性客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexManCount;
	/**
	 * 男性客数(客単価)
	 */
	@PageScope
	public Float sexManUnitPrice;
	/**
	 * 男性客数(客単価) 表示用
	 */
	@PageScope
	public String sexManUnitPriceDsp;
	/**
	 * 男性客数(比率)
	 */
	@PageScope
	public Float sexManCountRate;
	/**
	 * 男性客数(比率) 表示用
	 */
	@PageScope
	public String sexManCountRateDsp;

	/**
	 * 不明客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sexOtherCount;
	/**
	 * 不明客数(客単価)
	 */
	@PageScope
	public Float sexOtherUnitPrice;
	/**
	 * 不明客数(客単価) 表示用
	 */
	@PageScope
	public String sexOtherUnitPriceDsp;
	/**
	 * 不明客数(比率)
	 */
	@PageScope
	public Float sexOtherCountRate;
	/**
	 * 不明客数(比率) 表示用
	 */
	@PageScope
	public String sexOtherCountRateDsp;

	/**
	 * LiveMembers登録数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer kokyakuRegistCountOfLm;
	/**
	 * LiveMembers登録数(累計客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer kokyakuRegistSummaryOfLm;
	/**
	 * メール登録数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer mailRegistCount;
	/**
	 * メール登録数(累計客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer mailRegistSummary;

	// ----------------------------
	// ----- 本日予約客数集計 -----
	// ----------------------------
	/**
	 * 来店予約客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long reservationVisitorCount;

	// /**
	// * 新規客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationNewCustomertCount;
	//
	// /**
	// * リピート客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationRepeatCustomertCount;
	//
	// /**
	// * 女性客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationSexFemaleCount;
	//
	// /**
	// * 男性客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationSexManCount;
	//
	// /**
	// * 性別不明客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationSexOtherCount;
	//
	// /**
	// * 指名技術客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationNominateTechCount;
	//
	// /**
	// * フリー技術客数
	// */
	// @PageScope
	// @NumberConverter(pattern="#,##0;▲#,##0")
	// public Long reservationFreeTechCount;

	// ----- アプローチ管理 -----
	/**
	 * アプローチ管理クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.ApproachItem> approachItems;

	/**
	 * アプローチ 有無
	 */
	@PageScope
	public boolean existApproachItems;

	/*----------------------------------------------*/
	/* Teeda用(ApproachItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * 商品名
	 */
	@PageScope
	public String approachGoodsName;
	/**
	 * 成約件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long approachContractCount;
	/**
	 * 未成約件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long approachNocontractCount;
	/**
	 * アプローチ件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long approachTotalCount;

	// ----- カード会社別売上 -----
	/**
	 * カード会社別売上クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.CardItem> cardItems;

	// ----- カード会社別売上 -----
	/**
	 * カード会社別売上クラス
	 */
	@PageScope
	public List<SalesReportDataTenpoDto.TicketItem> ticketItems;

	/**
	 * カード会社別売上 有無
	 */
	@PageScope
	public boolean existCardItems;

	/**
	 * 商品券別売上 有無
	 */
	@PageScope
	public boolean existTicketItems;

	/*----------------------------------------------*/
	/* Teeda用(CardItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * カード名
	 */
	@PageScope
	public String usedCardName;
	/**
	 * カード金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedCardPrice;
	/**
	 * カード利用件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedCardCount;

	// ----- 滞在時間管理 -----
	/**
	 * 滞在時間 有無
	 */
	@PageScope
	public boolean existStayTimeItems;

	/*----------------------------------------------*/
	/* Teeda用(StayTimeItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * お客様滞在時間合計
	 */
	@PageScope
	public String stayTimeTotal;
	/**
	 * 施術目安時間合計
	 */
	@PageScope
	public String stayTimeStandard;
	/**
	 * 滞在時間合計－施術目安時間合計
	 */
	@PageScope
	public String stayTimeDiff;

	// --ドロア内現金集計
	@PageScope
	public List<SalesReportDataTenpoDto.ChangeSalesItem> changeSalesItems;

	/**
	 * つり銭準備金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaStartMoneyCash;

	/**
	 * 現金売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSalesCash;

	/**
	 * 売掛入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer receivableIn;

	/**
	 * 小口現金入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer inMoneyCash;

	/**
	 * 商品券つり銭
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer changeTicket;

	/**
	 * 現金返金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalReturnedCash;

	/**
	 * 小口現金出金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer outMoneyCash;

	/**
	 * 入金合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer inSumChange;

	/**
	 * 出金合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer outSumChange;

	/**
	 * ドロア在高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaPreparationMoneyCash;

	/**
	 * 金種枚数(10000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash10000Cnt;

	/**
	 * 金種金額(10000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash10000Amount;

	/**
	 * 金種枚数(5000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash5000Cnt;

	/**
	 * 金種金額(5000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash5000Amount;

	/**
	 * 金種枚数(2000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash2000Cnt;

	/**
	 * 金種金額(2000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash2000Amount;

	/**
	 * 金種枚数(1000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash1000Cnt;

	/**
	 * 金種金額(1000)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash1000Amount;

	/**
	 * 金種枚数(500)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash500Cnt;

	/**
	 * 金種金額(500)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash500Amount;

	/**
	 * 金種枚数(100)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash100Cnt;

	/**
	 * 金種金額(100)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash100Amount;

	/**
	 * 金種枚数(50)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash50Cnt;

	/**
	 * 金種金額(50)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash50Amount;

	/**
	 * 金種枚数(10)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash10Cnt;

	/**
	 * 金種金額(10)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash10Amount;

	/**
	 * 金種枚数(5)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash5Cnt;

	/**
	 * 金種金額(5)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash5Amount;

	/**
	 * 金種枚数(1)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash1Cnt;

	/**
	 * 金種金額(1)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCash1Amount;

	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCashTotal;

	/**
	 * ドロア在高差額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaCashDiffAmount;

	/**
	 * レジ締め後出金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaOutMoneyCashClosed;

	/**
	 * 翌日つり銭準備金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer chaTommorowStartMoneyCash;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 売上集計(パーティショニング)タスク処理中
	 */
	@PageScope
	public boolean salesDailySummaryDtaskProcessing = false;
	/**
	 * 売上集計(パーティショニング)タスク終了
	 */
	@PageScope
	public boolean salesDailySummaryDtaskProcessed = false;
	/**
	 * 売上集計(パーティショニング)タスクのタスクID
	 */
	@PageScope
	public Integer salesDailySummaryDtaskId;

	/**
	 * ajax 売上集計(パーティショニング)タスクのタスクID
	 */
	@PageScope
	public Integer ajaxSalesDailySummaryDtaskId;

	/*----------------------------------------------*/
	/* PDF印刷 */
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonloadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 店舗グループ選択フラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 税率グループ表示フラグ
	 */
	@PageScope
	public boolean taxGroupViewFlag;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	@PageScope
	public boolean maeukeDispOn;

	/**
	 * 画面ロジック
	 */
	public transient Hmma021C1Logic hmma021C1Logic;
	public transient Hmma21CommonLogic hmma21CommonLogic;
	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 *
	 * @return Class
	 * @throws IOException,
	 *             Exception
	 */
	public Class<?> initialize() throws IOException, Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		// 基準日初期値セット
		if (null == this.kijyunDate) {
			if (this.isCustomizeDefaultToday()) {
				this.kijyunDate = GrDate.getSysDate();
			} else {
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
			}
		}

		// 出力開始日・終了日が変更時
		if (this.kijyunDateStart != null) {
			if (this.kijyunDateStart != this.kijyunDateEnd) {
				if (this.analyzeSta != this.analyzeEnd || this.analyzeSta == null || this.analyzeEnd == null) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
					this.analyzeEnd_3 = this.analyzeEnd;
					this.kijyunDate = new Date(this.analyzeSta.getTime());
				} else {
					this.kijyunDate = new Date(this.analyzeSta.getTime());
				}
			}
		}

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021C1Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// ECサイトの契約有無
		this.ecSiteAble = this.hmma021C1Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		// データ検索処理
		this.doSerch();

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return Class
	 * @throws InterruptedException
	 */
	public Class<?> prerender() throws ParseException, InterruptedException {

		// 前受表示
		maeukeDispOn = Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd()));

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if (this.analyzeEnd_3 == null) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());

		}
		// 日付引継ぎ処理
		if (null == this.analyzeSta || null == this.analyzeEnd) {
			if (this.analyzeSta_2 == null && this.analyzeEnd_3 == null) {
				if (this.kijyunDate == this.kijyunDateStart) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				} else {
					this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDate.getTime());

					if (this.analyzeEnd_2 == null) {
						if (this.kijyunDateEnd != null) {
							this.analyzeEnd_3 = new Timestamp(this.kijyunDateEnd.getTime());
						} else {
							this.analyzeEnd_3 = this.analyzeEnd;
						}
					}
				}
			} else {
				this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
				this.analyzeEnd = new Timestamp(this.kijyunDate.getTime());
			}
		}
		if (this.analyzeEnd_2 != this.analyzeEnd_3 && this.analyzeSta == this.analyzeEnd) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
			this.analyzeEnd_2 = this.analyzeEnd;
		} else if (this.analyzeEnd_2 == null) {
			this.analyzeEnd_2 = new Timestamp(this.kijyunDate.getTime());
		} else if (this.analyzeEnd_3 == this.analyzeEnd) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
		} else {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
		}
		// カレンダー日付選択時処理
		if (true == this.calendarSelected) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 店舗切替時処理
		if (true == this.listSelected) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 売上集計(パーティショニング)タスク終了時
		if (this.salesDailySummaryDtaskProcessed) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.calendarSelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * データ検索処理
	 * @throws InterruptedException
	 */
	private void doSerch() throws InterruptedException {

		this.salesDailySummaryDtaskId = null;
		this.salesDailySummaryDtaskProcessing = false;

		// 税率グループ表示フラグの取得
		this.taxGroupViewFlag = this.hmma021C1Logic.isOverChangeDate(this.hansokuUserDto.getCompanyCd(), this.kijyunDate);

		this.summarySerch();

		this.salesDailySummaryDtaskProcessed = false;

	}


	public class HmmaHeader {
		private Date kijyunDate;
		private String haUserName;
		public Date outputDate;
		public String outputWeekDsp;
		public String reportUserName;
		public Date reportDate;
		public String reportWeekDsp;
		public String tenpoName;

		public HmmaHeader(Date kijyunDate, String haUserName, String tenpoGroupName) {
			this.kijyunDate = kijyunDate;
			this.haUserName = haUserName;
			this.tenpoName = tenpoGroupName;
		}

		public HmmaHeader getHmmaHeader() {

			// 出力対象日
			this.outputDate = this.kijyunDate;
			// 出力対象日の曜日
			this.outputWeekDsp = GrDate.getDayOfWeek(this.outputDate);
			// 報告者名
			this.reportUserName = haUserName;
			// 作成日
			this.reportDate = GrDate.getSysDate();
			// 曜日取得
			this.reportWeekDsp = GrDate.getDayOfWeek(this.reportDate);
			return this;
		}
	}

	/**
	 * データ検索処理
	 *
	 * @return Class
	 * @throws InterruptedException
	 */
	private void summarySerch() throws InterruptedException {

		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup)) {
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
					.getTenpoGroupName();
		}

		// 日付変更無しの時のため出力開始年月日をセット
		this.analyzeSta_2 = this.analyzeSta;
		this.analyzeSta_3 = this.analyzeSta;

		// 出力対象開始日をセット
		if (this.analyzeSta == null) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = new Timestamp(this.kijyunDate.getTime());
		}
		if (this.analyzeSta != this.analyzeEnd) {
			if (this.analyzeEnd_3 != this.analyzeEnd) {
				this.analyzeEnd = this.analyzeSta;
			}
		} else if (this.analyzeEnd_3 != this.analyzeEnd_2) {
			this.analyzeEnd_3 = this.analyzeSta;
			this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
		} else if (this.analyzeEnd_3 != this.analyzeEnd) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
			this.analyzeEnd_3 = this.analyzeEnd;
			this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
		} else {
			this.kijyunDate = new Date(this.analyzeSta.getTime());
		}

		// オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 前受機能
		Maeuke maeuke = Maeuke.getMaeukeValue(
				Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd())));
		salesReportDataTenpoDto.setMaeuke(maeuke);

		// 検索対象月の日付を生成
		HmmaHeader HmmaHeader = new HmmaHeader(this.kijyunDate, this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName).getHmmaHeader();
		Beans.copy(HmmaHeader, this).execute();
		Beans.copy(HmmaHeader, salesReportDataTenpoDto).execute();

		// 検索条件VO作成
		Hmma21CommonDto inputVo = new Hmma21CommonDto(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"),
				this.kijyunDate, maeuke, this.hansokuUserDto.getHaUserName());

		// 集計実行
		if (!hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			if (!hmma21CommonLogic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {
				// 店舗が指定されていて、1営業日の場合のみ再集計する
				if (!this.salesDailySummaryDtaskProcessed && inputVo.companyCd != null && officeCd != null
						&& !GrStr.isBlank(inputVo.openDateStart) && !GrStr.isBlank(inputVo.openDateEnd)
						&& GrStr.compareString(inputVo.openDateStart, inputVo.openDateEnd)) {
					// 未処理データがある場合、集計する
					if (this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd, inputVo.openDateStart,
							inputVo.openDateEnd, this.hansokuUserDto.getHaUserId())) {
						this.salesDailySummaryDtaskId = this.hmma021C1Logic
								.registSalesDailySummaryDTask(inputVo.companyCd, officeCd, inputVo.openDateStart);
						this.salesDailySummaryDtaskProcessing = true;
						this.salesDailySummaryDtaskProcessed = false;
						return;
					}
				}
				// その場実行はやめる
				// hmma21CommonLogic.createSalesDailySummary(inputVo.companyCd,
				// officeCd, inputVo.openDateStart, inputVo.openDateEnd,
				// this.hansokuUserDto.getHaUserId());
			} else {
				// 集計実行しない場合は未集計データの有無を確認
				this.salesUnattended = this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd,
						inputVo.openDateStart, inputVo.openDateEnd, this.hansokuUserDto.getHaUserId());
			}
		}

		List<SalesDailySummaryDto> salesDailySummaryList = hmma21CommonLogic.salesDailySummarySelectById(
				inputVo.companyCd, Integer.valueOf(this.schTenpoGroup), inputVo.openDateStart, inputVo.openDateEnd, 0,
				1);

		if (salesDailySummaryList == null || salesDailySummaryList.size() == 0) {

			SalesDailySummaryDto salesDailySummary = new SalesDailySummaryDto();
			// 会社コード
			salesDailySummary.setCompanyCd(0);
			// 店舗コード
			salesDailySummary.setOfficeCd(0);
			// 営業日
			salesDailySummary.setOpenDate(null);
			// 総売上
			salesDailySummary.setTotalSales(0L);
			// 現金売上
			salesDailySummary.setCashSales(0L);
			// クレジット売上
			salesDailySummary.setCreditSales(0L);
			// 商品券売上
			salesDailySummary.setTicketSellSales(0L);
			// 指名技術売上(チケット別)
			salesDailySummary.setNominateTechSales(0L);
			// 指名技術現金売上(チケット別)
			salesDailySummary.setNominateTechCashSales(0L);
			// 指名技術クレジット売上(チケット別)
			salesDailySummary.setNominateTechCreditSales(0L);
			// 指名技術商品券売上(チケット別)
			salesDailySummary.setNominateTechTicketSellSales(0L);
			// フリー技術売上(チケット別)
			salesDailySummary.setFreeTechSales(0L);
			// フリー技術現金売上(チケット別)
			salesDailySummary.setFreeTechCashSales(0L);
			// フリー技術クレジット売上(チケット別)
			salesDailySummary.setFreeTechCreditSales(0L);
			// フリー技術商品券売上(チケット別)
			salesDailySummary.setFreeTechTicketSellSales(0L);
			// チケット販売売上
			salesDailySummary.setTicketSales(0L);
			// チケット販売現金売上
			salesDailySummary.setTicketCashSales(0L);
			// チケット販売クレジット売上
			salesDailySummary.setTicketCreditSales(0L);
			// チケット販売商品券売上
			salesDailySummary.setTicketTicketSellSales(0L);
			// チケット利用額
			salesDailySummary.setUseTicket(0L);
			// 店販売上
			salesDailySummary.setStoreSellSales(0L);
			// 店販現金売上
			salesDailySummary.setStoreSellCashSales(0L);
			// 店販クレジット売上
			salesDailySummary.setStoreSellCreditSales(0L);
			// 店販商品券売上
			salesDailySummary.setStoreSellTicketSellSales(0L);
			// 社販売上
			salesDailySummary.setCompanySales(0L);
			// 社販現金売上
			salesDailySummary.setCompanyCashSales(0L);
			// 社販クレジット売上
			salesDailySummary.setCompanyCreditSales(0L);
			// 社販商品券売上
			salesDailySummary.setCompanyTicketSellSales(0L);
			// 指名料金売上
			salesDailySummary.setNominateSales(0L);
			// 指名料金現金売上
			salesDailySummary.setNominateCashSales(0L);
			// 指名料金クレジット売上
			salesDailySummary.setNominateCreditSales(0L);
			// 指名料金商品券売上
			salesDailySummary.setNominateTicketSellSales(0L);
			// 入会金売上
			salesDailySummary.setEntrancePriceSales(0L);
			// 入会金現金売上
			salesDailySummary.setEntrancePriceCashSales(0L);
			// 入会金クレジット売上
			salesDailySummary.setEntrancePriceCreditSales(0L);
			// 入会金商品券売上
			salesDailySummary.setEntrancePriceTicketSellSales(0L);
			// 解約料売上
			salesDailySummary.setCancellationPriceSales(0L);
			// 解約料現金売上
			salesDailySummary.setCancellationPriceCashSales(0L);
			// 解約料クレジット売上
			salesDailySummary.setCancellationPriceCreditSales(0L);
			// 解約料商品券売上
			salesDailySummary.setCancellationPriceTicketSellSales(0L);
			// 送料
			salesDailySummary.setTotalPostage(0L);
			// 手数料
			salesDailySummary.setTotalSettlementFee(0L);
			// 新規客売上
			salesDailySummary.setNewCustomertSales(0L);
			// リピート客売上
			salesDailySummary.setRepeatCustomertSales(0L);
			// 女性客売上
			salesDailySummary.setSexFemaleCustomerSales(0L);
			// 男性客売上
			salesDailySummary.setSexManCustomerSales(0L);
			// 性別不明客売上
			salesDailySummary.setSexOtherCustomerSales(0L);
			// 売掛金前日残高
			salesDailySummary.setBeforeReceivable(0L);
			// 売掛金本日入金
			salesDailySummary.setPaymentReceivable(0L);
			// 総割引額
			salesDailySummary.setDiscountAll(0L);
			// 総割引客数
			salesDailySummary.setDiscountAllCount(0L);
			// 一般割引
			salesDailySummary.setDiscount(0L);
			// 一般技術割引(チケット別)
			salesDailySummary.setTechDiscount(0L);
			// 一般店販割引
			salesDailySummary.setStoreSellDiscount(0L);
			// 一般チケット割引
			salesDailySummary.setTicketDiscount(0L);
			// 一般割引(件数)
			salesDailySummary.setDiscountCount(0L);
			// POSクーポン割引
			salesDailySummary.setDiscountCoupon(0L);
			// POSクーポン技術割引(チケット別)
			salesDailySummary.setTechDiscountCoupon(0L);
			// POSクーポン店販割引
			salesDailySummary.setStoreSellDiscountCoupon(0L);
			// POSクーポン割引(件数)
			salesDailySummary.setTicketDiscountCoupon(0L);
			// POSクーポン割引(件数)
			salesDailySummary.setDiscountCouponCount(0L);
			// ポイント割引
			salesDailySummary.setDiscountPoint(0L);
			// ポイント割引(件数)
			salesDailySummary.setDiscountPointCount(0L);
			// 社販割引
			salesDailySummary.setDiscountCompany(0L);
			// 社販割引(件数)
			salesDailySummary.setDiscountCompanyCount(0L);
			// 預かり消費税率
			salesDailySummary.setConsumptionTaxRate(0F);
			// 預かり消費税額
			salesDailySummary.setConsumptionTax(0L);
			// 総来店客数
			salesDailySummary.setTotalVisitorCount(0L);
			// 売上客数
			salesDailySummary.setSalesVisitorCount(0L);
			// 新規客数(客数)
			salesDailySummary.setNewCustomertCount(0L);
			// リピート客数(客数)
			salesDailySummary.setRepeatCustomertCount(0L);
			// 女性客(客数)
			salesDailySummary.setSexFemaleCount(0L);
			// 男性客(客数)
			salesDailySummary.setSexManCount(0L);
			// 性別不明客(客数)
			salesDailySummary.setSexOtherCount(0L);
			// 指名技術客数(チケット別)(客数)
			salesDailySummary.setNominateTechCount(0L);
			// 指名技術現金客数(チケット別)(客数)
			salesDailySummary.setNominateTechCashCount(0L);
			// 指名技術クレジット客数(チケット別)(客数)
			salesDailySummary.setNominateTechCreditCount(0L);
			// 指名技術商品券客数(チケット別)(客数)
			salesDailySummary.setNominateTechTicketSellCount(0L);
			// フリー技術客数(チケット別)(客数)
			salesDailySummary.setFreeTechCount(0L);
			// フリー技術現金客数(チケット別)(客数)
			salesDailySummary.setFreeTechCashCount(0L);
			// フリー技術クレジット客数(チケット別)(客数)
			salesDailySummary.setFreeTechCreditCount(0L);
			// フリー技術商品券客数(チケット別)(客数)
			salesDailySummary.setFreeTechTicketSellCount(0L);
			// 店販客数(客数)
			salesDailySummary.setStoreSellCount(0L);
			// 店販現金客数(客数)
			salesDailySummary.setStoreSellCashCount(0L);
			// 店販クレジット客数(客数)
			salesDailySummary.setStoreSellCreditCount(0L);
			// 店販商品券客数(客数)
			salesDailySummary.setStoreSellTicketSellCount(0L);
			// 社販利用スタッフ数(客数)
			salesDailySummary.setCompanySalesCount(0L);
			// 社販現金利用スタッフ数(客数)
			salesDailySummary.setCompanySalesCashCount(0L);
			// 社販クレジット利用スタッフ数(客数)
			salesDailySummary.setCompanySalesCreditCount(0L);
			// 社販商品券利用スタッフ数(客数)
			salesDailySummary.setCompanySalesTicketSellCount(0L);
			// チケット販売客数(客数)
			salesDailySummary.setTicketSalesCount(0L);
			// チケット利用客数(客数)
			salesDailySummary.setUseTicketCount(0L);
			// 非課税商品券売上
			salesDailySummary.setSalesProceedsTaxfree(0L);
			// お客様滞在時間
			salesDailySummary.setStayTimeTotal(0);
			// 施術目安時間合計
			salesDailySummary.setStayTimeStandard(0);
			// 登録ユーザ
			salesDailySummary.setRegUser(null);
			// 登録日時
			salesDailySummary.setRegDate(null);
			// 更新ユーザ
			salesDailySummary.setUpdUser(null);
			// 更新日時
			salesDailySummary.setTimestamp(null);
			// 指名技術売上(チケット別)消費税
			salesDailySummary.setNominateTechSalesTax(0);
			// フリー技術売上(チケット別)消費税
			salesDailySummary.setFreeTechSalesTax(0);
			// チケット販売売上消費税
			salesDailySummary.setTicketSalesTax(0);
			// 店販売上消費税
			salesDailySummary.setStoreSellSalesTax(0);
			// 社販売上消費税
			salesDailySummary.setCompanySalesTax(0);
			// 指名料金売上消費税
			salesDailySummary.setNominateSalesTax(0);
			// 入会金売上消費税
			salesDailySummary.setEntrancePriceSalesTax(0);
			// 解約料売上消費税
			salesDailySummary.setCancellationPriceSalesTax(0);
			// 新規客売上消費税
			salesDailySummary.setNewCustomertSalesTax(0);
			// リピート客売上消費税
			salesDailySummary.setRepeatCustomertSalesTax(0);
			// 女性客売上消費税
			salesDailySummary.setSexFemaleCustomerSalesTax(0);
			// 男性客売上消費税
			salesDailySummary.setSexManCustomerSalesTax(0);
			// 性別不明客売上消費税
			salesDailySummary.setSexOtherCustomerSalesTax(0);
			// 内税額
			salesDailySummary.setInConsumptionTax(0);
			// 外税額
			salesDailySummary.setOutConsumptionTax(0);
			// マイレージ割引
			salesDailySummary.setDiscountKokyakuMileage(0L);
			// マイレージ割引(件数)
			salesDailySummary.setDiscountKokyakuMileageCount(0L);
			// 技術売上(チケット込み)(客数)
			salesDailySummary.setTechTicketSellCount(0L);
			// 現金売上消費税
			salesDailySummary.setCashSalesTax(0);
			// クレジット売上消費税
			salesDailySummary.setCreditSalesTax(0);
			// 商品券売上消費税
			salesDailySummary.setTicketSellSalesTax(0);
			// 売掛金消費税
			salesDailySummary.setPaymentReceivableTax(0);
			// 売掛金売上
			salesDailySummary.setReceivableSales(0L);
			// 売掛金売上消費税
			salesDailySummary.setReceivableSalesTax(0);
			// 月報フラグ
			salesDailySummary.setMonthlyFlg(false);
			// キャンセル数
			salesDailySummary.setCancelCount(0);
			// アゲイン数
			salesDailySummary.setAgainCount(0);
			// LiveMembers登録数
			salesDailySummary.setKokyakuRegistCountOfLm(0);
			// LiveMembers登録数(累計)
			salesDailySummary.setKokyakuRegistSummaryOfLm(0);
			// メール登録数
			salesDailySummary.setMailRegistCount(0);
			// メール登録数(累計)
			salesDailySummary.setMailRegistSummary(0);

			Create create = hmma21CommonLogic.create(inputVo, salesDailySummary).execute();

			// 画面表示プロパティ＆PDFプロパティに値セット
			salesReportDataTenpoMappingToPageAndPdf(create, this, salesReportDataTenpoDto);

			// ----- ドロア内現金集計 ----------
			setCashDrawerData(officeCd);

			return;
		}

		// データ取得
		SalesDailySummaryDto salesDailySummary = salesDailySummaryList.get(0);

		Create create = hmma21CommonLogic.create(inputVo, salesDailySummary).execute();

		// 画面表示プロパティ＆PDFプロパティに値セット
		salesReportDataTenpoMappingToPageAndPdf(create, this, salesReportDataTenpoDto);

		// ↑の処理で入らないので入れる
		salesReportDataTenpoDto.setNominateTechSalesRate(create.proceedsItems.nominateTechRate);

		// 売掛入金から処理日を過去にして入金処理したときに再集計されないのでリアルタイム集計に変更
		// //前日売掛金残高
		// this.beforeReceivable =
		// this.hmma021C1Logic.selectBeforeReceivable(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate);

		// 日別登録数（LiveMembers登録数、メール登録数）取得 途中から実装のため、データが取れない場合は従来の処理を行う
		DailyRegistCountDto dailyRegistCountDto = this.hmma021C1Logic
				.selectDailyRegistCountDto(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate);
		if (dailyRegistCountDto != null) {

			// LiveMembers登録数
			this.kokyakuRegistCountOfLm = dailyRegistCountDto.getKokyakuRegistCountOfLm();
			this.salesReportDataTenpoDto.setKokyakuRegistCountOfLm(this.kokyakuRegistCountOfLm);

			// LiveMembers登録数(累計)
			this.kokyakuRegistSummaryOfLm = dailyRegistCountDto.getKokyakuRegistSumOfLm();
			this.salesReportDataTenpoDto.setKokyakuRegistSummaryOfLm(this.kokyakuRegistSummaryOfLm);

			// メール登録数
			this.mailRegistCount = dailyRegistCountDto.getMailRegistCount();
			this.salesReportDataTenpoDto.setMailRegistCount(this.mailRegistCount);

			// メール登録数(累計)
			this.mailRegistSummary = dailyRegistCountDto.getMailRegistSummary();
			this.salesReportDataTenpoDto.setMailRegistSummary(this.mailRegistSummary);

		} else {

			// ----- 客数管理 -----
			// メール登録数(増減)
			this.mailRegistCount = this.hmma021C1Logic.selectMailRegistCount(this.hansokuUserDto.getCompanyCd(),
					officeCd, this.outputDate);
			this.salesReportDataTenpoDto.setMailRegistCount(this.mailRegistCount);

		}

		// ----- 売掛管理 -----
		// 売掛金(前日残高)
		// 先月末日（レイヤー化テーブルに前日のデータが無い場合があるため、リアルタイム修正を実行
		this.beforeReceivable = this.hmma021C1Logic.selectReceivableRemainingDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, GrDate.addDate(this.outputDate, -1));
		this.salesReportDataTenpoDto.setBeforeReceivable(this.beforeReceivable);
		// 売掛金(本日入金)
		this.paymentReceivable = this.hmma021C1Logic.selectReceivablePaymentDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		this.salesReportDataTenpoDto.setPaymentReceivable(this.paymentReceivable);
		// 売掛金(本日残金)
		this.todayReceivable = this.hmma021C1Logic.selectReceivableRemainingDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		this.salesReportDataTenpoDto.setTodayReceivable(this.todayReceivable);

		// ----- 売掛金入金 金種内訳 -----
		// 金種
		this.receivableCash = 0L;
		this.receivableCredit = 0L;
		this.receivableTicket = 0L;
		this.receivableRemittance = 0L;
		this.receivableTransfer = 0L;
		this.receivableChange = 0L;

		// 件数
		this.totalCashCount = 0L;
		this.totalCreditCount = 0L;
		this.totalTicketCount = 0L;
		this.totalRemittanceCount = 0L;
		this.totalTransferCount = 0L;
		this.totalChangeCount = 0L;

		List<SalesReportDataTenpoDto> receivablelist = new ArrayList<SalesReportDataTenpoDto>();
		SalesReportDataTenpoDto receivable = new SalesReportDataTenpoDto();

		// 売掛金(現金）
		this.receivableCash = this.hmma021C1Logic.selectReceivableCashDays(this.hansokuUserDto.getCompanyCd(), officeCd,
				this.outputDate);
		receivable.setReceivableCash(this.receivableCash);
		this.salesReportDataTenpoDto.setReceivableCash(this.receivableCash);

		// 売掛金(現金）件数
		this.totalCashCount = this.hmma021C1Logic.selectTotalCashCountDays(this.hansokuUserDto.getCompanyCd(), officeCd,
				this.outputDate);
		receivable.setTotalCashCount(this.totalCashCount);
		this.salesReportDataTenpoDto.setTotalCashCount(this.totalCashCount);

		// 売掛金(クレジット）
		this.receivableCredit = this.hmma021C1Logic.selectReceivableCreditDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setReceivableCredit(this.receivableCredit);
		this.salesReportDataTenpoDto.setReceivableCredit(this.receivableCredit);

		// 売掛金(クレジット）件数
		this.totalCreditCount = this.hmma021C1Logic.selectTotalCreditCountDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setTotalCreditCount(this.totalCreditCount);
		this.salesReportDataTenpoDto.setTotalCreditCount(this.totalCreditCount);

		// 売掛金(金券）
		this.receivableTicket = this.hmma021C1Logic.selectReceivableTicketDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setReceivableTicket(this.receivableTicket);
		this.salesReportDataTenpoDto.setReceivableTicket(this.receivableTicket);

		// 売掛金(金券）件数
		this.totalTicketCount = this.hmma021C1Logic.selectTotalTicketCountDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setTotalTicketCount(this.totalTicketCount);
		this.salesReportDataTenpoDto.setTotalTicketCount(this.totalTicketCount);

		// 売掛金(送金）
		this.receivableRemittance = this.hmma021C1Logic
				.selectReceivableRemittanceDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate);
		receivable.setReceivableRemittance(this.receivableRemittance);
		this.salesReportDataTenpoDto.setReceivableRemittance(this.receivableRemittance);

		// 売掛金(送金）件数
		this.totalRemittanceCount = this.hmma021C1Logic
				.selectTotalRemittanceCountDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate);
		receivable.setTotalRemittanceCount(this.totalRemittanceCount);
		this.salesReportDataTenpoDto.setTotalRemittanceCount(this.totalRemittanceCount);

		// 売掛金(振込）
		this.receivableTransfer = this.hmma021C1Logic.selectReceivableTransferDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setReceivableTransfer(this.receivableTransfer);
		this.salesReportDataTenpoDto.setReceivableTransfer(this.receivableTransfer);

		// 売掛金(振込）件数
		this.totalTransferCount = this.hmma021C1Logic.selectTotalTransferCountDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setTotalTransferCount(this.totalTransferCount);
		this.salesReportDataTenpoDto.setTotalTransferCount(this.totalTransferCount);

		// 売掛金(振替）
		this.receivableChange = this.hmma021C1Logic.selectReceivableChangeDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setReceivableChange(this.receivableChange);
		this.salesReportDataTenpoDto.setReceivableChange(this.receivableChange);

		// 売掛金(振替）件数
		this.totalChangeCount = this.hmma021C1Logic.selectTotalChangeCountDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);
		receivable.setTotalChangeCount(this.totalChangeCount);
		this.salesReportDataTenpoDto.setTotalChangeCount(this.totalChangeCount);

		receivablelist.add(receivable);

		this.receivableItems = receivablelist;

		// 合計値算出
		this.sellTicketSalesTotal = 0L;
		this.sellTicketTaxTotal = 0L;
		this.sellTicketRateTotal = 0F;
		this.sellTicketRateDspTotal = null;

		// チケットごと売上 取得
		List<Map<String, Object>> ticketSalesDetailsDtoList = this.hmma021C1Logic.selectTicketSalesDetailsDtoList(
				this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, this.consumptionTaxRate, this.salesReportDataTenpoDto.getTotalSales());
		if (ticketSalesDetailsDtoList != null) {
			for (Map<String, Object> map : ticketSalesDetailsDtoList) {

				// チケット 売上 合計
				this.sellTicketSalesTotal += (Long)map.get("sadsaleproceeds");
				// チケット 内税 合計
				this.sellTicketTaxTotal += (Long)map.get("selltickettax");
				// チケット売上比率 合計
				this.sellTicketRateTotal += (Float)map.get("sellticketrate");
			}

			// チケット売上比率 合計 表示用
			this.sellTicketRateDspTotal = this.hmma021C1Logic.floatRoundHalfUp(this.sellTicketRateTotal);
		}

		this.salesReportDataTenpoDto.setSellTicketSalesTotal(this.sellTicketSalesTotal);
		this.salesReportDataTenpoDto.setSellTicketTaxTotal(this.sellTicketTaxTotal);
		this.salesReportDataTenpoDto.setSellTicketRateTotal(this.sellTicketRateTotal);

		/*
		 * TODO:チケット消化欄が正常に出力されないため、リアル集計をかぶせる ここから開始
		 */


		// 合計値算出
		this.usedTicketCountTotal = 0L;
		this.usedTicketPriceTotal = 0L;
		this.usedTicketReceivableTotal = 0L;

		// コースチケット 利用件数合計
		this.usedTicketCountTotal = this.hmma021C1Logic.selectCouseUsedCountDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, null);
		// コースチケット 利用額合計
		this.usedTicketPriceTotal = this.hmma021C1Logic.selectCouseUsedSalesDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, null);
		// コースチケット 残高合計
		this.usedTicketReceivableTotal = this.hmma021C1Logic.selectCouseRemainingDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, null);


		// チャージチケット 利用件数合計
		this.usedTicketCountTotal += this.hmma021C1Logic.selectChargeUsedCountDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, null);
		// チャージチケット 利用額合計
		this.usedTicketPriceTotal += this.hmma021C1Logic.selectChargeUsedSalesDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, null);
		// チャージチケット 残高合計
		this.usedTicketReceivableTotal += this.hmma021C1Logic.selectChargeRemainingDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate, null);

		this.salesReportDataTenpoDto.setUsedTicketCountTotal(this.usedTicketCountTotal);
		this.salesReportDataTenpoDto.setUsedTicketPriceTotal(this.usedTicketPriceTotal);
		this.salesReportDataTenpoDto.setUsedTicketReceivableTotal(this.usedTicketReceivableTotal);

		// ----- ドロア内現金集計 ----------
		setCashDrawerData(officeCd);

		// ------------------------
		// ----- 予約客数集計 -----
		// ------------------------
		// 来店予約客数
		this.reservationVisitorCount = this.hmma021C1Logic
				.selectReservationVisitorCountDays(this.hansokuUserDto.getCompanyCd(), officeCd, this.outputDate);
		this.salesReportDataTenpoDto.setReservationVisitorCount(this.reservationVisitorCount);

		// // 予約客数(新規)
		// this.reservationNewCustomertCount =
		// this.hmma021C1Logic.selectReservationNewCustomertCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationNewCustomertCount(this.reservationNewCustomertCount);
		//
		// // 予約客数(リピート)
		// this.reservationRepeatCustomertCount =
		// this.hmma021C1Logic.selectReservationRepeatCustomertCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationRepeatCustomertCount(this.reservationRepeatCustomertCount);
		//
		// // 予約客数(女性客)
		// this.reservationSexFemaleCount =
		// this.hmma021C1Logic.selectReservationSexFemaleCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationSexFemaleCount(this.reservationSexFemaleCount);
		//
		// // 予約客数(男性客)
		// this.reservationSexManCount =
		// this.hmma021C1Logic.selectReservationSexManCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationSexManCount(this.reservationSexManCount);
		//
		// // 予約客数(性別不明客)
		// this.reservationSexOtherCount =
		// this.hmma021C1Logic.selectReservationSexOtherCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationSexOtherCount(this.reservationSexOtherCount);
		//
		// // 予約客数(指名技術)
		// this.reservationNominateTechCount =
		// this.hmma021C1Logic.selectReservationNominateTechCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationNominateTechCount(this.reservationNominateTechCount);
		//
		// // 予約客数(フリー技術)
		// this.reservationFreeTechCount =
		// this.hmma021C1Logic.selectReservationFreeTechCountDays(this.hansokuUserDto.getCompanyCd(),
		// officeCd, this.outputDate);
		// this.salesReportDataTenpoDto.setReservationFreeTechCount(this.reservationFreeTechCount);

		/*
		 * TODO:チケット消化欄が正常に出力されないため、リアル集計をかぶせる ここで終了
		 */


		//総売り上げの保持
		this.salesReportDataTotalSales = this.totalSales;
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.hmma021C1Logic.createPdf("店舗売上報告－営業日報（" + GrDate.dateToStr(this.outputDate, "yyyy/MM/dd") + "）",
				this.tmpFolder, this.selectTenpoGroupName,
				GrDate.dateToStr(this.outputDate, "yyyy/MM/dd") + "(" + this.outputWeekDsp + ")", this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
				this.salesReportDataTenpoDto, this.ecSiteAble, this.taxGroupViewFlag);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 店舗切り替えボタン表示可否判定
	 *
	 * @return true:表示、false:非表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return レイアウトファイル名
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * アゲイン・キャンセル集計表示非表示
	 *
	 * @return
	 */
	public boolean isDispAgainCancel() {
		if ((this.againCount == null || this.againCount == 0) && (this.cancelCount == null || this.cancelCount == 0))
			return false;
		return true;
	}

	/**
	 * ドロア内現金集計データを設定
	 *
	 * @param officeCd
	 */
	private void setCashDrawerData(Integer officeCd) {
		changeSalesItems = new ArrayList<SalesReportDataTenpoDto.ChangeSalesItem>();
		List<ChangeDto> lstChangeDto = this.hmma021C1Logic.selectChangeSales(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.outputDate);

		SalesReportDataTenpoDto.ChangeSalesItem changeSalesItem = null;
		for (ChangeDto changeDto : lstChangeDto) {
			changeSalesItem = new SalesReportDataTenpoDto().new ChangeSalesItem();
			Map<String, Integer> mapChange = this.hmma021C1Logic.getSumChangeInOutMoney(
					this.hansokuUserDto.getCompanyCd(), officeCd, changeDto.getChaStartDate(),
					changeDto.getChaEndDate(), changeDto.isCancelReceivableApplyFlag());
			// つり銭準備金
			changeSalesItem.setChaStartMoneyCash(changeDto.getChaStartMoneyCash());
			// 現金売上
			changeSalesItem.setTotalSalesCash(((Number) mapChange.get("totalsalescash")).intValue());
			// 売掛入金
			changeSalesItem.setReceivableIn(((Number) mapChange.get("receivable_cash")).intValue());
			// 小口現金入金
			changeSalesItem.setInMoneyCash(((Number) mapChange.get("in_money_cash")).intValue());
			// 商品券つり銭
			changeSalesItem.setChangeTicket(((Number) mapChange.get("changeticket")).intValue()
					+ ((Number) mapChange.get("returnedchangeticket")).intValue());
			// 現金返金
			changeSalesItem.setTotalReturnedCash(((Number) mapChange.get("totalreturnedcash")).intValue() * -1);
			// 小口現金出金
			changeSalesItem.setOutMoneyCash(((Number) mapChange.get("out_money_cash")).intValue());
			// 入金合計
			changeSalesItem.setInSumChange(changeSalesItem.getChaStartMoneyCash() + changeSalesItem.getTotalSalesCash()
					+ changeSalesItem.getReceivableIn() + changeSalesItem.getInMoneyCash());
			// 出金合計
			changeSalesItem.setOutSumChange(changeSalesItem.getChangeTicket() + changeSalesItem.getTotalReturnedCash()
					+ changeSalesItem.getOutMoneyCash());
			// ドロア在高
			changeSalesItem.setChaPreparationMoneyCash(changeDto.getChaPreparationMoneyCash());
			// 現金枚数(10000)
			changeSalesItem.setChaCash10000Cnt(changeDto.getChaCash10000Cnt());
			// 現金枚数(5000)
			changeSalesItem.setChaCash5000Cnt(changeDto.getChaCash5000Cnt());
			// 現金枚数(2000)
			changeSalesItem.setChaCash2000Cnt(changeDto.getChaCash2000Cnt());
			// 現金枚数(1000)
			changeSalesItem.setChaCash1000Cnt(changeDto.getChaCash1000Cnt());
			// 現金枚数(500)
			changeSalesItem.setChaCash500Cnt(changeDto.getChaCash500Cnt());
			// 現金枚数(100)
			changeSalesItem.setChaCash100Cnt(changeDto.getChaCash100Cnt());
			// 現金枚数(50)
			changeSalesItem.setChaCash50Cnt(changeDto.getChaCash50Cnt());
			// 現金枚数(10)
			changeSalesItem.setChaCash10Cnt(changeDto.getChaCash10Cnt());
			// 現金枚数(5)
			changeSalesItem.setChaCash5Cnt(changeDto.getChaCash5Cnt());
			// 現金枚数(1)
			changeSalesItem.setChaCash1Cnt(changeDto.getChaCash1Cnt());
			// 現金金額(10000)
			changeSalesItem.setChaCash10000Amount(changeSalesItem.getChaCash10000Cnt() * 10000);
			// 現金金額(5000)
			changeSalesItem.setChaCash5000Amount(changeSalesItem.getChaCash5000Cnt() * 5000);
			// 現金金額(2000)
			changeSalesItem.setChaCash2000Amount(changeSalesItem.getChaCash2000Cnt() * 2000);
			// 現金金額(1000)
			changeSalesItem.setChaCash1000Amount(changeSalesItem.getChaCash1000Cnt() * 1000);
			// 現金金額(500)
			changeSalesItem.setChaCash500Amount(changeSalesItem.getChaCash500Cnt() * 500);
			// 現金金額(100)
			changeSalesItem.setChaCash100Amount(changeSalesItem.getChaCash100Cnt() * 100);
			// 現金金額(50)
			changeSalesItem.setChaCash50Amount(changeSalesItem.getChaCash50Cnt() * 50);
			// 現金金額(10)
			changeSalesItem.setChaCash10Amount(changeSalesItem.getChaCash10Cnt() * 10);
			// 現金金額(5)
			changeSalesItem.setChaCash5Amount(changeSalesItem.getChaCash5Cnt() * 5);
			// 現金金額(1)
			changeSalesItem.setChaCash1Amount(changeSalesItem.getChaCash1Cnt() * 1);
			// 合計金額
			changeSalesItem.setChaCashTotal(changeDto.getChaCashTotal());
			// ドロア在高差額
			changeSalesItem.setChaCashDiffAmount(
					changeSalesItem.getChaCashTotal() - changeSalesItem.getChaPreparationMoneyCash());
			// レジ締め後出金
			changeSalesItem.setChaOutMoneyCashClosed(changeDto.getChaOutMoneyCashClosed());
			// 翌日つり銭準備金
			changeSalesItem.setChaTommorowStartMoneyCash(
					changeSalesItem.getChaPreparationMoneyCash() - changeSalesItem.getChaOutMoneyCashClosed());

			changeSalesItems.add(changeSalesItem);
		}
		this.salesReportDataTenpoDto.setChangeSalesItem(changeSalesItems);
	}

	// /**
	// * 時間を分に変換
	// * @return 分
	// */
	// public String getDispMinute(String dbTime){
	// String th[] =null;
	// Integer h = 0;
	// Integer m = 0;
	//
	// if(dbTime == null) return null;
	//
	// th = dbTime.split(":");
	// h = Integer.parseInt(th[0]);
	// m = Integer.parseInt(th[1]);
	// m += h * 60;
	//
	// return m.toString();
	// }

	// /**
	// * 滞在時間と目安時間の差分をを分に変換
	// * @return 差分時間
	// */
	// public String getDiffMinute(String taizai, String meyasu){
	//
	// String th[] =null;
	// String mh[] =null;
	// Integer h = 0;
	// Integer m = 0;
	//
	// if(taizai == null || meyasu == null ) return null;
	//
	// th = taizai.split(":");
	// mh = meyasu.split(":");
	// h = Integer.parseInt(th[0]) - Integer.parseInt(mh[0]);
	// m = Integer.parseInt(th[1]) - Integer.parseInt(mh[1]);
	// m += h * 60;
	//
	// return m.toString();
	// }

	/**
	 * ajax売上集計(パーティショニング)タスク終了確認
	 *
	 * @return
	 */
	public boolean ajaxIsEndSalesDailySummaryDTaskStatus() {

		return this.hmma021C1Logic.isEndSalesDailySummaryDTaskStatus(this.ajaxSalesDailySummaryDtaskId);

	}

	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		if (this.selMinDate == null || GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD)
				.compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isNextDate() {

		if (GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD)
				.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 商品グループ別売上リストの最後
	 * @return
	 */
	public boolean isGoodsGroupItemsLast() {
		if (this.goodsGroupItems != null && this.goodsGroupItems.size() > 0) {
    		if (this.goodsGroupIndex == this.goodsGroupItems.size()-1 ) {
    			return true;
    		} else {
    			return false;
    		}
		} else {
			return true;
		}
	}



	/**
	 * 税金グループ別売上リストの最後
	 * @return
	 */
	public boolean isTaxGroupItemsLast() {
		if (this.taxGroupItems != null && this.taxGroupItems.size() > 0) {
    		if (this.taxGroupIndex == this.taxGroupItems.size()-1 ) {
    			return true;
    		} else {
    			return false;
    		}
		} else {
			return true;
		}
	}

}
