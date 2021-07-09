/**
 * 売上管理
 * 店舗-営業月報 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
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
import jp.co.groony.hm.dto.DailyRegistCountDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Create;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗-営業月報
 *
 * @author abe
 */
public class Hmma021C2Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021C2";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 出力開始年月日 ※analyzeStaが使用されていたため別に定義 datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTs;
	/**
	 * 出力終了年月日 ※analyzeEndが使用されていたため別に定義 datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp endTs;

	/**
	 * 出力開始年月日（保持用）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTsHid;
	/**
	 * 出力終了年月日（保持用）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp endTsHid;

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
	 * 出力対象月
	 */
	@PageScope
	public String outputMonth;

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
	 * 売上目標金額(月単位)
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
	 * 税金グループごとの売上 有無
	 */
	@PageScope
	public boolean existTaxGroupItems;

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
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 基準月
	 */
	@PageScope
	public String kijyuntuki;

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
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 店舗グループ選択フラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 日付選択した事を示すフラグ
	 */
	@PageScope
	public boolean dateSelected;
	/**
	 * 日付選択した事を示すフラグ（日付表示切替用）
	 */
	@PageScope
	public boolean dateSelectedFlag;
	/**
	 * 税率グループ表示フラグ
	 */
	@PageScope
	public boolean taxGroupViewFlag;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	@PageScope
	public boolean maeukeDispOn;

	/**
	 * 画面ロジック
	 */
	public transient Hmma021C1Logic hmma021C1Logic;
	public transient Hmma021C2Logic hmma021C2Logic;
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

		// 年リスト取得
		this.yearItems = this.hmma021C2Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		//出力期間のチェック
		if (this.analyzeSta == null)
			this.analyzeSta = GrDate.addDate(GrDate.getSysTimestamp(), -1);
		if (this.analyzeEnd == null)
			this.analyzeEnd = GrDate.addDate(GrDate.getSysTimestamp(), -1);

		// 当日は含めないので－1日する。(1日のとき前月にする為)
		if (GrDate.timestampToStr(this.analyzeSta, "yyyyMMdd").equals(GrDate.getSysDateTimeStr("yyyyMMdd"))) {
			this.analyzeSta = GrDate.addDate(this.analyzeSta, -1);
		}
		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));
		// // 出力年取得
		// if(this.year !=
		// Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"yyyy"))){
		// this.year =
		// Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"yyyy"));
		// }
		// // 出力月取得
		// if( this.month !=
		// Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM")))
		// this.month =
		// Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.addDate(GrDate.getSysDate(), -1);

		this.selMinDate = this.hmma021C2Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// ECサイトの契約有無
		this.ecSiteAble = this.hmma021C2Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		// データ検索処理
		this.doSerch(false);

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return Class
	 */
	public Class<?> prerender() throws Exception {

		// 前受表示
		maeukeDispOn = Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd()));

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.doSerch(false);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 日付選択時処理
		if (true == this.dateSelected) {
			this.doSerch(true);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 店舗切替時処理
		if (true == this.listSelected) {
			this.doSerch(this.dateSelectedFlag);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 売上集計(パーティショニング)タスク終了時
		if (this.salesDailySummaryDtaskProcessed) {
			this.doSerch(this.dateSelectedFlag);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.listSelected = false;
		this.monthlySelected = false;
		this.dateSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * データ検索処理
	 *
	 * @throws Exception
	 */
	private void doSerch(boolean dateSelectedFlag) throws Exception {

		if (dateSelectedFlag) {
			this.analyzeValidation(this.startTs, this.endTs);
		} else {
			// 検索対象月の日付を生成
			Calendar stCal = Calendar.getInstance();
			stCal.clear();
			stCal.set(this.year, this.month - 1, 1); // 当月始
			Calendar edCal = (Calendar) stCal.clone();
			if (this.isThisMonth()) {
				edCal.set(Calendar.DATE,
						Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
			} else {
				edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
			}

			this.startTs = GrDate.calendarToTimestamp(stCal);
			this.endTs = GrDate.calendarToTimestamp(edCal);
		}

		this.dateSelectedFlag = dateSelectedFlag;

		this.salesDailySummaryDtaskId = null;
		this.salesDailySummaryDtaskProcessing = false;

		// 税率グループ表示フラグの取得
		this.taxGroupViewFlag = this.hmma021C2Logic.isOverChangeDate(this.hansokuUserDto.getCompanyCd(), this.startTs);

		this.doSummarySerch();

		this.salesDailySummaryDtaskProcessed = false;

	}

	public class HmmaHeader {
		private int year;
		private int month;
		private String haUserName;
		private String tenpoGroupName;

		public Calendar stCal;
		public Calendar edCal;
		public String kijyuntuki;
		public Date kijyunDate;
		public String outputMonth;
		public String reportUserName;
		public Date reportDate;
		public String reportWeekDsp;
		public String tenpoName;

		public HmmaHeader(int year, int month, String haUserName, String tenpoGroupName) {
			this.year = year;
			this.month = month;
			this.tenpoGroupName = tenpoGroupName;
			this.haUserName = haUserName;
		}

		public HmmaHeader getHmmaHeader() throws ParseException {
			// 年リスト+月リストから基準月セット
			if (this.month <= 9) {
				this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
			} else {
				this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
			}

			// 出力対象月
			this.outputMonth = this.kijyuntuki;
			// 報告者名
			this.reportUserName = haUserName;
			// 作成日
			this.reportDate = GrDate.getSysDate();
			// 作成日の曜日
			this.reportWeekDsp = GrDate.getDayOfWeek(this.reportDate);
			// 店舗名
			this.tenpoName = tenpoGroupName;
			// 基準日算出
			getKijyunDate();
			return this;
		}

		private void getKijyunDate() throws ParseException {
			stCal = Calendar.getInstance();
			stCal.setTime(Hmma021C2Page.this.startTs);
			edCal = Calendar.getInstance();
			edCal.setTime(Hmma021C2Page.this.endTs);

			kijyunDate = GrDate.timestampToDate(GrDate.calendarToTimestamp(stCal));
			return;
		}
	}

	/**
	 * データ検索処理
	 *
	 * @return Class
	 * @throws ParseException
	 */
	private void doSummarySerch() throws ParseException {

		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup)) {
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
					.getTenpoGroupName();
		}

		// オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 前受機能
		Maeuke maeuke = Maeuke.getMaeukeValue(
				Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd())));
		salesReportDataTenpoDto.setMaeuke(maeuke);

		// 検索対象月の日付を生成
		HmmaHeader HmmaHeader = new HmmaHeader(this.year, this.month, this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName).getHmmaHeader();
		Beans.copy(HmmaHeader, this).execute();
		Beans.copy(HmmaHeader, salesReportDataTenpoDto).execute();

		// 検索条件VO作成
		Hmma21CommonDto inputVo = new Hmma21CommonDto(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.timestampToStr(GrDate.calendarToTimestamp(HmmaHeader.stCal), "yyyyMMdd"),
				GrDate.timestampToStr(GrDate.calendarToTimestamp(HmmaHeader.edCal), "yyyyMMdd"), this.kijyunDate,
				maeuke, this.hansokuUserDto.getHaUserName());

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
				// hmma21CommonLogic.createSalesDailySummary(
				// inputVo.companyCd,
				// officeCd,
				// inputVo.openDateStart,
				// inputVo.openDateEnd,
				// this.hansokuUserDto.getHaUserId());
			} else {
				// 集計実行しない場合は未集計データの有無を確認
				this.salesUnattended = this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd,
						inputVo.openDateStart, inputVo.openDateEnd, this.hansokuUserDto.getHaUserId());
			}
		}

		List<SalesDailySummaryDto> eigyohokoku = hmma21CommonLogic.salesDailySummarySelectById(inputVo.companyCd,
				Integer.valueOf(this.schTenpoGroup), inputVo.openDateStart, inputVo.openDateEnd, 0, 1);

		if (eigyohokoku == null || eigyohokoku.size() == 0) {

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
			// LiveMembers登録数
			salesDailySummary.setKokyakuRegistSummaryOfLm(0);
			// メール登録数
			salesDailySummary.setMailRegistCount(0);
			// メール登録数
			salesDailySummary.setMailRegistSummary(0);

			salesDailySummary.setMonthlyFlg(true);

			Create create = hmma21CommonLogic.create(inputVo, salesDailySummary).execute();

			// 画面表示プロパティ＆PDFプロパティに値セット
			salesReportDataTenpoMappingToPageAndPdf(create, this, salesReportDataTenpoDto);

			return;
		}

		// データ取得
		SalesDailySummaryDto salesDailySummary = eigyohokoku.get(0);

		salesDailySummary.setMonthlyFlg(true);

		Create create = hmma21CommonLogic.create(inputVo, salesDailySummary).execute();

		// 画面表示プロパティ＆PDFプロパティに値セット
		salesReportDataTenpoMappingToPageAndPdf(create, this, salesReportDataTenpoDto);

		// ↑の処理で入らないので入れる
		salesReportDataTenpoDto.setNominateTechSalesRate(create.proceedsItems.nominateTechRate);

		/*
		 * TODO:チケット消化欄が正常に出力されないため、リアル集計をかぶせる ここから開始
		 */

		// // 検索対象月の日付を生成
		// Calendar stCal = Calendar.getInstance();
		// stCal.clear();
		// stCal.set(this.year, this.month - 1, 1); // 当月始
		// Calendar edCal = (Calendar)stCal.clone();
		// if(this.isThisMonth()){
		// edCal.set(Calendar.DATE,
		// Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(),
		// -1), "dd")) ); //昨日
		// }else{
		// edCal.set(Calendar.DATE,
		// edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
		// }
		//
		// Timestamp startTs = GrDate.calendarToTimestamp(stCal);
		// Timestamp endTs = GrDate.calendarToTimestamp(edCal);

		// 基準日初期値セット
		if (null == this.kijyunDate) {
			if (this.isCustomizeDefaultToday()) {
				this.kijyunDate = GrDate.getSysDate();
			} else {
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
			}
		}

		// 出力開始日・終了日をセット
		if (this.analyzeSta == null) {
			if (this.analyzeSta_2 == null && this.analyzeEnd_3 == null) {
				if (this.kijyunDateStart != null) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				} else {
					if (this.month != Integer.valueOf(GrDate.timestampToStr(this.endTs, "MM"))) {
						this.analyzeSta = this.endTs;
						this.analyzeEnd = this.endTs;
					} else {
						this.analyzeSta = this.endTs;
						this.analyzeEnd = this.endTs;
					}
				}
			}
		}

		// 当月末日を表示するためセット
		if (dateSelectedFlag) {
			this.analyzeValidation(this.startTs, this.endTs);
			this.analyzeSta = this.endTs;
			this.analyzeSta_2 = this.endTs;
			this.analyzeSta_3 = this.endTs;
		} else {

			// 検索対象月の日付を生成
			Calendar stCal = Calendar.getInstance();
			stCal.clear();
			stCal.set(this.year, this.month - 1, 1); // 当月始
			Calendar edCal = (Calendar) stCal.clone();
			if (this.isThisMonth()) {
				edCal.set(Calendar.DATE,
						Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
			} else {
				edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
			}

			this.startTs = GrDate.calendarToTimestamp(stCal);
			this.endTs = GrDate.calendarToTimestamp(edCal);
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
			// 出力対象月
			this.outputMonth = this.kijyuntuki;

		}
		if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"))) {
			this.analyzeSta = this.endTs;
			this.analyzeSta_2 = this.endTs;
			this.analyzeSta_3 = this.endTs;
		}

		if (dateSelectedFlag) {
			this.analyzeValidation(this.startTs, this.endTs);
			this.analyzeEnd = this.endTs;
			this.analyzeEnd_2 = this.endTs;
			this.analyzeEnd_3 = this.endTs;
		} else {

			// 検索対象月の日付を生成
			Calendar stCal = Calendar.getInstance();
			stCal.clear();
			stCal.set(this.year, this.month - 1, 1); // 当月始
			Calendar edCal = (Calendar) stCal.clone();
			if (this.isThisMonth()) {
				edCal.set(Calendar.DATE,
						Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
			} else {
				edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
			}

			this.startTs = GrDate.calendarToTimestamp(stCal);
			this.endTs = GrDate.calendarToTimestamp(edCal);
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
			// 出力対象月
			this.outputMonth = this.kijyuntuki;

			if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd, "MM"))) {
				this.analyzeEnd = this.analyzeSta;
				this.analyzeEnd_2 = this.analyzeEnd;
				this.analyzeEnd_3 = this.analyzeEnd;
			} else {
				this.analyzeEnd_2 = this.analyzeSta;
				this.analyzeEnd_3 = this.analyzeSta;
			}
		}

		// 営業日の範囲の登録数（LiveMembers登録数、メール登録数）取得 途中から実装のため、データが取れない場合は従来の処理を行う
		DailyRegistCountDto dailyRegistCountDto = this.hmma021C2Logic
				.selectDailyRegistCountDto(this.hansokuUserDto.getCompanyCd(), officeCd, this.startTs, this.endTs);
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
			String prevMonthLastDay = GrDate
					.timestampToStr(GrDate.addDate(GrDate.calendarToTimestamp(HmmaHeader.stCal), -1), "yyyyMMdd");
			this.mailRegistCount = this.hmma021C2Logic.selectMailRegistCountRange(this.hansokuUserDto.getCompanyCd(),
					officeCd, prevMonthLastDay);
			this.salesReportDataTenpoDto.setMailRegistCount(this.mailRegistCount);

		}

		// ----- 売掛管理 -----
		// 売掛金(先月末日の残高)
		// 先月末日（レイヤー化テーブルに先月のデータが無い場合があるため、リアルタイム修正を実行
		Date endOfLastMonth = GrDate
				.timestampToDate(GrDate.endMonth(GrDate.dateToTimestamp(GrDate.addMonth(this.endTs, -1))));
		this.beforeReceivable = this.hmma021C2Logic.selectReceivableRemainingDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, endOfLastMonth);
		this.salesReportDataTenpoDto.setBeforeReceivable(this.beforeReceivable);
		// 売掛金(本日入金)
		this.paymentReceivable = this.hmma021C2Logic.selectReceivablePaymentRange(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		this.salesReportDataTenpoDto.setPaymentReceivable(this.paymentReceivable);
		// 売掛金(当月末日の残高)
		this.todayReceivable = this.hmma021C2Logic.selectReceivableRemainingDays(this.hansokuUserDto.getCompanyCd(),
				officeCd, GrDate.timestampToDate(this.endTs));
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
		this.receivableCash = this.hmma021C2Logic.selectReceivableCashMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setReceivableCash(this.receivableCash);
		this.salesReportDataTenpoDto.setReceivableCash(this.receivableCash);

		// 売掛金(現金）件数
		this.totalCashCount = this.hmma021C2Logic.selectTotalCashCountMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setTotalCashCount(this.totalCashCount);
		this.salesReportDataTenpoDto.setTotalCashCount(this.totalCashCount);

		// 売掛金(クレジット）
		this.receivableCredit = this.hmma021C2Logic.selectReceivableCreditMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setReceivableCredit(this.receivableCredit);
		this.salesReportDataTenpoDto.setReceivableCredit(this.receivableCredit);

		// 売掛金(クレジット）件数
		this.totalCreditCount = this.hmma021C2Logic.selectTotalCreditCountMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setTotalCreditCount(this.totalCreditCount);
		this.salesReportDataTenpoDto.setTotalCreditCount(this.totalCreditCount);

		// 売掛金(金券）
		this.receivableTicket = this.hmma021C2Logic.selectReceivableTicketMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setReceivableTicket(this.receivableTicket);
		this.salesReportDataTenpoDto.setReceivableTicket(this.receivableTicket);

		// 売掛金(金券）件数
		this.totalTicketCount = this.hmma021C2Logic.selectTotalTicketCountMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setTotalTicketCount(this.totalTicketCount);
		this.salesReportDataTenpoDto.setTotalTicketCount(this.totalTicketCount);

		// 売掛金(送金）
		this.receivableRemittance = this.hmma021C2Logic.selectReceivableRemittanceMonth(
				this.hansokuUserDto.getCompanyCd(), officeCd, this.startTs, this.endTs);
		receivable.setReceivableRemittance(this.receivableRemittance);
		this.salesReportDataTenpoDto.setReceivableRemittance(this.receivableRemittance);

		// 売掛金(送金）件数
		this.totalRemittanceCount = this.hmma021C2Logic.selectTotalRemittanceCountMonth(
				this.hansokuUserDto.getCompanyCd(), officeCd, this.startTs, this.endTs);
		receivable.setTotalRemittanceCount(this.totalRemittanceCount);
		this.salesReportDataTenpoDto.setTotalRemittanceCount(this.totalRemittanceCount);

		// 売掛金(振込）
		this.receivableTransfer = this.hmma021C2Logic.selectReceivableTransferMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setReceivableTransfer(this.receivableTransfer);
		this.salesReportDataTenpoDto.setReceivableTransfer(this.receivableTransfer);

		// 売掛金(振込）件数
		this.totalTransferCount = this.hmma021C2Logic.selectTotalTransferCountMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setTotalTransferCount(this.totalTransferCount);
		this.salesReportDataTenpoDto.setTotalTransferCount(this.totalTransferCount);

		// 売掛金(振替）
		this.receivableChange = this.hmma021C2Logic.selectReceivableChangeMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
		receivable.setReceivableChange(this.receivableChange);
		this.salesReportDataTenpoDto.setReceivableChange(this.receivableChange);

		// 売掛金(振替）件数
		this.totalChangeCount = this.hmma021C2Logic.selectTotalChangeCountMonth(this.hansokuUserDto.getCompanyCd(),
				officeCd, this.startTs, this.endTs);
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
		List<Map<String, Object>> ticketSalesDetailsDtoList = this.hmma021C2Logic.selectTicketSalesDetailsDtoList(
				this.hansokuUserDto.getCompanyCd(), officeCd, this.startTs, this.endTs, this.consumptionTaxRate, this.salesReportDataTenpoDto.getTotalSales());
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

		// 合計値算出
		this.usedTicketCountTotal = 0L;
		this.usedTicketPriceTotal = 0L;
		this.usedTicketReceivableTotal = 0L;

		// コースチケット 利用件数合計
		this.usedTicketCountTotal = this.hmma021C2Logic.selectCouseUsedCountRange(this.hansokuUserDto.getCompanyCd(), officeCd, null, this.startTs, this.endTs);
		// コースチケット 利用額合計
		this.usedTicketPriceTotal = this.hmma021C2Logic.selectCouseUsedSalesRange(this.hansokuUserDto.getCompanyCd(), officeCd, null, this.startTs, this.endTs);
		// コースチケット 残高合計
		this.usedTicketReceivableTotal = this.hmma021C2Logic.selectCouseRemainingDays(this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.timestampToDate(this.endTs), null);

		// チャージチケット 利用件数合計
		this.usedTicketCountTotal += this.hmma021C2Logic.selectChargeUsedCountRange(this.hansokuUserDto.getCompanyCd(), officeCd, null, this.startTs, this.endTs);
		// チャージチケット 利用額合計
		this.usedTicketPriceTotal += this.hmma021C2Logic.selectChargeUsedSalesRange(this.hansokuUserDto.getCompanyCd(), officeCd, null, this.startTs, this.endTs);
		// チャージチケット 残高合計
		this.usedTicketReceivableTotal += this.hmma021C2Logic.selectChargeRemainingRange(this.hansokuUserDto.getCompanyCd(), officeCd, this.endTs, null);

		this.salesReportDataTenpoDto.setUsedTicketCountTotal(this.usedTicketCountTotal);
		this.salesReportDataTenpoDto.setUsedTicketPriceTotal(this.usedTicketPriceTotal);
		this.salesReportDataTenpoDto.setUsedTicketReceivableTotal(this.usedTicketReceivableTotal);

		/*
		 * TODO:チケット消化欄が正常に出力されないため、リアル集計をかぶせる ここで終了
		 */

		//総売り上げの保持
		this.salesReportDataTotalSales = this.totalSales;
		//出力開始年月日の保持
		this.startTsHid = this.startTs;
		//出力終了年月日の保持
		this.endTsHid = this.endTs;

	}

	/**
	 * カレンダーの初期表示位置
	 *
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;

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

		String outputDate;
		if (this.dateSelectedFlag) {
			outputDate = GrDate.timestampToStr(this.startTs, "yyyy/MM/dd") + "～"
					+ GrDate.timestampToStr(this.endTs, "yyyy/MM/dd");
		} else {
			outputDate = this.outputMonth;
		}

		// pdfデータ生成
		this.hmma021C2Logic.createPdf("店舗売上報告－営業月報（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName,
				outputDate, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
				this.salesReportDataTenpoDto, this.ecSiteAble, this.taxGroupViewFlag);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 *
	 */
	protected void analyzeValidation(final Timestamp analyzeSta, final Timestamp analyzeEnd) {
		// 開始日入力チェック
		if (analyzeSta == null) {
			throw new SRuntimeException("Eapp1214");
		}

		// 終了日入力チェック
		if (analyzeEnd == null) {
			throw new SRuntimeException("Eapp1215");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr(analyzeSta, "yyyyMMdd");
		final long staLong = Long.valueOf(staStr);
		final String endStr = GrDate.timestampToStr(analyzeEnd, "yyyyMMdd");
		final long endLong = Long.valueOf(endStr);
		if (staLong > endLong) {
			throw new SRuntimeException("Iapp1215");
		}

		// 終了日に当日又は未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyyMMdd");
		final long nowtimeLong = Long.valueOf(nowtimeStr);
		if (endLong > nowtimeLong) {
			throw new SRuntimeException("Iapp1220");
		}

		// param_mastのデータ検索
		int limitDays = 31; // Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021C2.report.limit.days");
		if (null != daysValue) {
			limitDays = Integer.parseInt(daysValue);
		}

		// 開始日付から出力期間の限界の日付を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime(analyzeSta);
		staCal.add(Calendar.DATE, limitDays);
		java.util.Date limitDate = staCal.getTime();
		String limitDateStr = GrDate.dateToStr(limitDate, "yyyyMMdd");
		long limitDateLong = Long.valueOf(limitDateStr);
		// 出力最大期間を超過している場合は入力エラー
		if (limitDateLong <= endLong) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add(limitDays);
			throw new SRuntimeException("Iapp1217", li.toArray());
		}
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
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
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if (this.year.equals(Integer.valueOf(this.label)))
			return "titleNow";
		else
			return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021C2Form'," + this.label + ",12)";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return レイアウトファイル名
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	// /**
	// * 時間を分に変換
	// * @return 分
	// */
	// public String getDispMinute(String dbTime){
	//// TODO debug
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
	//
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
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
				.compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0) {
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

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}
	}

	/**
	 * ajax売上集計(パーティショニング)タスク終了確認
	 *
	 * @return
	 */
	public boolean ajaxIsEndSalesDailySummaryDTaskStatus() {

		return this.hmma021C2Logic.isEndSalesDailySummaryDTaskStatus(this.ajaxSalesDailySummaryDtaskId);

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

}
