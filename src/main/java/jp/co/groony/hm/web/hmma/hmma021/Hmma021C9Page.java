/**
 * 売上管理
 * 集計帳票 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto.TaxGroupDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDto;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.framework.util.StringUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 集計帳票 店舗別 画面
 *
 * @author abe
 *
 */
public class Hmma021C9Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021C9";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021C9Logic hmma021C9Logic;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 検索条件を指定(変更)した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* 検索条件										*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループコード(Hmma021Page にて定義)
	 */
//	@SubapplicationScope
//	public String schTenpoGroup;

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta_2;

	/**
	 * 出力開始年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta_3;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 出力終了年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd_2;

	/**
	 * 出力終了年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd_3;

	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public String targetSalesNo;

	/**
	 * 出力開始日の曜日
	 */
	@PageScope
	public String stratWeekCd;

	/**
	 * 出力終了日の曜日
	 */
	@PageScope
	public String endWeekCd;

	/**
	 * 売掛入金表示切替フラグ
	 */
	@SubapplicationScope
	public String showAccountReceivable = HmConst.DSP_KBN_ON;

	/*----------------------------------------------*/
	/* PDF印刷										*/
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
	/* CSVエクスポート								*/
	/*----------------------------------------------*/
	/**
	 * CSVエクスポート時にtrue
	 */
	@PageScope
	public boolean csvExportFlg = false;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 集計データ
	 */
	@PageScope
	public List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems;

	/**
	 * 集計データインデックス
	 */
	@PageScope
	public Integer salReportTotalUpDtoIndex;

	/**
	 * 合計値
	 */
	@PageScope
	public SalesReportTotalUpDataDto totalReportDto;

	/**
	 * 合計値 施術時間
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalWorkingMins;
//	/**
//	 * 合計値 商品合計金額
//	 */
//	@PageScope
//	@NumberConverter(pattern="#,##0;▲#,##0")
//	public Long totalGoodsDiscountSubtotal;
	/**
	 * 合計値 小計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSubtotal;
	/**
	 * 合計値 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalPostage;
	/**
	 * 合計値 手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalSettlementFee;
	/**
	 * 合計値 会計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountAll;
	/**
	 * 合計値 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSaleProceeds;
	/**
	 * 合計値 消費税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalConsumptionTax;
	/**
	 * 合計値 コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCourseUsed;

	/**
	 * 合計値 非課税商品券売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalSaleProceedsTaxfree;
	/**
	 * 合計値 税率別データ
	 */
	@PageScope
	public List<TaxGroupDataDto> totalTaxGroupDataDtoItems;

	/*----------------------------------------------*/
	/* Teeda用変数									*/
	/*----------------------------------------------*/
//	/**
//	 * salReportTotalUpDto Index
//	 */
//	@PageScope
//	public Integer salReportTotalUpDtoIndex;
	/**
	 * salReportTotalUpDto
	 */
	@PageScope
	public SalesReportTotalUpDto salReportTotalUpDto;
	/**
	 * 店舗名
	 */
	@PageScope
	public String of_name;
	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp sal_sales_date;
	/**
	 * 売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date sal_open_date;
//	/**
//	 * 会員番号
//	 */
//	@PageScope
//	public String sal_kaiin_no;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kya_name;
//	/**
//	 * 社販
//	 */
//	@PageScope
//	public Boolean sal_company_sales_flag;
	/**
	 * 担当者
	 */
	@PageScope
	public String sal_ha_user_name;
//	/**
//	 * 指名フラグ
//	 */
//	@PageScope
//	public Boolean sal_nominate_flg;
	/**
	 * 施術時間
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_working_mins;
//	/**
//	 * 商品合計金額
//	 */
//	@PageScope
//	@NumberConverter(pattern="#,##0;▲#,##0")
//	public Long sal_goods_discount_subtotal;
	/**
	 * 小計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_subtotal;
	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salPostage;
	/**
	 * 手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salSettlementFee;
	/**
	 * 総割引額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_discount_all;
	/**
	 * 利用ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_use_point;
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds;
	/**
	 * 消費税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_consumption_tax;
	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_course_used;
	/**
	 * 税率別データ
	 */
	@PageScope
	public List<TaxGroupDataDto> taxGroupDataDtoItems;
	/**
	 * 税率別  税金名
	 */
	@PageScope
	public String taxName;
	/**
	 * 税率別  総売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salesProceeds;
	/**
	 * 税率別  総税金金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salesTax;
	/**
	 * 売上金額[現金]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_cash;
	/**
	 * 売上金額[クレジット]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_credit;
	/**
	 * 売上金額[金券]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_ticket;
	/**
	 * 利用チャージ
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_use_charge;
	/**
	 * 売上金額[非課税商品券売上]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_taxfree;
	/**
	 * 指名/フリー
	 */
	@PageScope
	public String sal_nominate_flg_name;
	/**
	 * レジ担当
	 */
	@PageScope
	public String reg_user_name;

	/**
	 * 商品 List
	 */
	@PageScope
	public List<SalesReportTotalUpGoodsDto> salReportTotalUpGoodsDtoItems;
	/**
	 * salReportTotalUpGoodsDto Index
	 */
	@PageScope
	public Integer salReportTotalUpGoodsDtoIndex;
	/**
	 * SalesReportTotalUpGoodsDto
	 */
	@PageScope
	public SalesReportTotalUpGoodsDto salReportTotalUpGoodsDto;
	/**
	 * 商品名
	 */
	@PageScope
	public String sad_goods_name;
	/**
	 * 回目 + ". " + 販売時施術名称
	 */
	@PageScope
	public String sales_round_no_ctd_name;
	/**
	 * 数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_amount;
	/**
	 * 価格
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_goods_price;
	/**
	 * 商品割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_discount_all;
	/**
	 * 商品合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_goods_total;
	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_course_used;
	/**
	 * 商品ごと施術時間(スタッフ売上 施術時間)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sad_working_mins;
	/**
	 * 商品ごと施術担当者名
	 */
	@PageScope
	public String sad_ha_user_name;


	/**
	 * 商品ごと技術/店販
	 */
	@PageScope
	public String gds_sales_kbn_name;
	/**
	 * 商品ごと指名/フリー
	 */
	@PageScope
	public String sad_nominate_flg_name;

	// 前受け機能対応にて追加（項目追加）

	/**
	 * 前受け金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sal_deposit;

	/**
	 * 商品ごと割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_discount;

	/**
	 * 商品ごと商品売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_proceeds;

	/**
	 * 売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_receivable;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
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

	/**
	 * 単独店舗判定フラグ(店舗グループはfalse)
	 */
	@PageScope
	public boolean shopJudgment;

	/**
	 * 組番号
	 */
	@PageScope
	public Integer salGroupNo;

	/**
	 * 軽減税率フラグ
	 */
	@PageScope
	public boolean vatReliefFlag;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021C9;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021C9;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021C9;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021C9;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021C9;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021C9;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021C9;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021C9Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021C9Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * ベンチャーバンク様CSVカスタマイズフラグ
	 */
	@PageScope
	public Boolean ventureBankHmma021c9Csv;

	/**
	 * シナジージャパン様CSVカスタマイズフラグ
	 */
	@PageScope
	public Boolean synergyJapanHmma021c9Csv;

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<?> initialize() throws IOException, Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			// role_item_mapping に画面データ 登録必須
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//売掛入力表示フラグ:初期値=「表示」
		if (StringUtil.isEmpty(this.showAccountReceivable)) this.showAccountReceivable = HmConst.DSP_KBN_ON;

		//店舗グループセット
		this.initTenpoGroup(true);

		// 日付引継ぎ処理
		if( this.month == Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd,"MM"))){
			this.analyzeEnd_3 = this.analyzeEnd_2;
		}

		if(this.analyzeEnd_3 != null){
			if(this.analyzeEnd_2 != this.analyzeEnd_3 && this.analyzeSta == this.analyzeEnd) {
				if(this.analyzeSta_2 != this.analyzeSta_3){
					this.analyzeEnd = this.analyzeEnd_2;
				}
				else if(this.analyzeSta_2 == this.analyzeSta && this.analyzeEnd_2 == this.analyzeEnd_3){
					this.analyzeEnd = this.analyzeSta;
				}
				else {
					this.analyzeEnd = this.analyzeEnd_3;
				}
			}
			else {
				this.analyzeEnd = this.analyzeEnd_3;
			}
		}
// 出力対象月の開始、終了日付のDefault値の取得はしないため削除
//		if(null == this.analyzeSta || null == this.analyzeEnd) {
//			// 出力対象月の開始、終了日付を生成 param_mastから Default値の取得
//			int startDayAgo = -6;	// Defaultは6日前
//			String daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021C9.report.start.day");
//			if(null != daysValue) {
//				startDayAgo = Integer.parseInt(daysValue);
//			}
//			int ouputDays = 6;	// Defaultは6日前から当日までの1週間
//			daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021C9.report.end.days" );
//			if(null != daysValue) {
//				ouputDays = Integer.parseInt(daysValue);
//			}
//			Calendar stCal = Calendar.getInstance();
//			stCal.add(Calendar.DATE, startDayAgo);	// 出力開始日
//			Calendar edCal = (Calendar)stCal.clone();
//			edCal.add(Calendar.DATE, ouputDays);	// 出力終了日 = 出力開始日 + 期間日数
//
//			this.analyzeSta = GrDate.rdownTimestamp(GrDate.calendarToTimestamp(stCal), "HOUR");
//			this.analyzeEnd = GrDate.rdownTimestamp(GrDate.calendarToTimestamp(edCal), "HOUR");
//		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//ECサイトの契約有無
		this.ecSiteAble = this.hmma021C9Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		// 日付引継ぎ処理
		this.analyzeEnd_3 = this.analyzeEnd;

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		// ベンチャーバンク様CSVカスタマイズ有無
		String param = this.hmCommonLogic.getStrParam( this.hansokuUserDto.getCompanyCd(), null, HmConst.CUSTOMIZE_VENTUREBANK_HMMA021C9_CSV);
		if (param == null || !param.equals(HmConst.PARAM_ON)) {
			this.ventureBankHmma021c9Csv = false;
		} else {
			this.ventureBankHmma021c9Csv = true;
		}

		// シナジージャパン様CSVカスタマイズ有無
		String sjparam = this.hmCommonLogic.getStrParam( this.hansokuUserDto.getCompanyCd(), null, HmConst.SYNERGYJAPAN_HMMA021C9_CUSTOM_CSV);
		if (sjparam == null || !sjparam.equals(HmConst.PARAM_ON)) {
			this.synergyJapanHmma021c9Csv = false;
		} else {
			this.synergyJapanHmma021c9Csv = true;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<?> prerender() {

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021C9Items)
			this.pageLimit021C9Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 店舗切替時処理
		if( true == this.listSelected ){
			this.doSearch(true);
		}
		else {
			// PDF印刷、CSVエクスポート以外(出力ボタン押下)
			if((true != this.pdfPrintFlg) && (true != this.csvExportFlg)) {
				this.doSearch(false);
			}
		}

		this.listSelected = false;

		// 日付引継ぎ処理
		if (this.analyzeSta != null) {
			this.kijyunDateStart = new Date(this.analyzeSta.getTime());
		}
		if (this.analyzeEnd != null) {
			this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
			this.analyzeEnd_3 = this.analyzeEnd;
			if(this.analyzeSta_2 == null && this.analyzeSta_3 == null) {
				this.analyzeEnd_2 = new Timestamp(this.kijyunDateEnd.getTime());
			}
			else {
				this.analyzeEnd_2 = new Timestamp(this.kijyunDateEnd.getTime());
			}
		}

		return null;

	}

	/**
	 * データ取得作成
	 * @return
	 */
	private void doSearch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma021C9Logic.selectCountSalesReportTotalUpData(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
					this.analyzeSta, this.analyzeEnd, this.showAccountReceivable, this.targetSalesNo);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		// 単独店舗判定
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn)) {
			this.shopJudgment = true;
		} else {
			this.shopJudgment = false;
		}

		// 報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		// 作成日
		this.reportDate = GrDate.getSysDate();
		// 作成日の曜日
		this.reportWeekDsp = GrDate.getDayOfWeek( this.reportDate );

		// 出力開始日の曜日
		stratWeekCd = GrDate.getDayOfWeek( this.analyzeSta );
		// 出力終了日の曜日
		endWeekCd = GrDate.getDayOfWeek( this.analyzeEnd );

		// 検索結果クリア
		this.salReportTotalUpDtoItems = null;
		this.totalReportDto = null;
		this.totalWorkingMins = 0L;				// 合計値 施術時間
//		this.totalGoodsDiscountSubtotal = 0L;	// 合計値 商品合計金額
		this.totalSubtotal = 0L;				// 合計値 小計
		this.totalDiscountAll = 0L;				// 合計値 会計割引
		this.totalSaleProceeds = 0L;			// 合計値 売上金額
		this.totalConsumptionTax = 0L;			// 合計値 消費税額
		this.totalCourseUsed = 0L;				// 合計値 コースチケット利用
		this.totalSalSaleProceedsTaxfree = 0L;	// 合計値 非課税商品券売上
		this.totalSalPostage = 0L;				// 合計値 送料
		this.totalSalSettlementFee = 0L;				// 合計値 手数料

		// 出力期間チェック
		if(this.targetSalesNo == null) {
			analyzeValidation(this.analyzeSta, this.analyzeEnd);
		}

		// 会社コード
		Integer companyCd = this.hansokuUserDto.getCompanyCd();
		this.salReportTotalUpDtoItems = this.hmma021C9Logic.selectSalesReportTotalUpData(
				companyCd, Integer.valueOf(this.schTenpoGroup), this.analyzeSta, this.analyzeEnd, this.dispCntFrom, this.dispCntTo, this.showAccountReceivable,
				this.targetSalesNo);

		this.totalReportDto = this.hmma021C9Logic.calcTotalUpData(this.salReportTotalUpDtoItems);

		// 合計値 施術時間
		this.totalWorkingMins = this.totalReportDto.getSal_working_mins();
//		// 合計値 商品合計金額
//		this.totalGoodsDiscountSubtotal = this.totalReportDto.getSal_goods_discount_subtotal();
		// 合計値 小計
		this.totalSubtotal = this.totalReportDto.getSal_subtotal();
		// 合計値 会計割引
		this.totalDiscountAll = this.totalReportDto.getSal_discount_all();
		// 合計値 売上金額
		this.totalSaleProceeds = this.totalReportDto.getSal_sale_proceeds();
		// 合計値 消費税額
		this.totalConsumptionTax = this.totalReportDto.getSal_consumption_tax();
		// 合計値 コースチケット利用
		this.totalCourseUsed = this.totalReportDto.getSal_course_used();
		// 合計値 非課税商品券売上
		this.totalSalSaleProceedsTaxfree = this.totalReportDto.getSal_sale_proceeds_taxfree();
		// 合計値 送料
		this.totalSalPostage = this.totalReportDto.getSalPostage();
		// 合計値 手数料
		this.totalSalSettlementFee = this.totalReportDto.getSalSettlementFee();

		// 合計値 税率別
		this.totalTaxGroupDataDtoItems = this.totalReportDto.getTaxGroupDataDtoItems();
	}

	/**
	 * PDF印刷
	 *
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		Integer limit = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma021C9.pdf_export.limit.count");
		if(limit == null)limit = 1000;

		if(this.allDataCnt > limit){
			final List<Object> li = new ArrayList<Object>();
			li.add(Integer.valueOf(limit + 1));
			li.add(limit);
			throw new SRuntimeException("Iapp1219", li.toArray());
		}

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.hmma021C9Logic.createPdf( "店舗売上報告－会計詳細（" + GrDate.dateToStr( this.analyzeSta, "yyyy/MM/dd") +  "～" + GrDate.dateToStr( this.analyzeEnd, "yyyy/MM/dd") + "）",
										this.tmpFolder,
										this.selectTenpoGroupName,
										GrDate.dateToStr( this.analyzeSta, "yyyy/MM/dd") + "(" + this.stratWeekCd + ") ～ " + GrDate.dateToStr( this.analyzeEnd, "yyyy/MM/dd") + "(" + this.endWeekCd + ")",
										this.reportUserName,
										GrDate.dateToStr( this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
										this.ecSiteAble,
										this.hansokuUserDto.getCompanyCd(),
										Integer.valueOf(this.schTenpoGroup),
										this.analyzeSta,
										this.analyzeEnd, this.showAccountReceivable, this.targetSalesNo);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		Integer limit = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma021C9.pdf_export.limit.count");
		if(limit == null)limit = 1000;

		if(this.allDataCnt > limit){
			final List<Object> li = new ArrayList<Object>();
			li.add(Integer.valueOf(limit + 1));
			li.add(limit);
			throw new SRuntimeException("Iapp1219", li.toArray());
		}

		this.csvExportFlg = false;

		this.hmma021C9Logic.createExportFile(this.tmpFolder, this.ecSiteAble, this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta, this.analyzeEnd, this.showAccountReceivable, this.targetSalesNo);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();

		this.csvExportFlg = true;
	}

	/**
	 * CSVデータのエクスポート(ベンチャーバンク版)
	 *
	 * @throws IOException
	 */
	public void doExportVentureBank() throws IOException {

		Integer limit = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma021C9.pdf_export.limit.count");
		if(limit == null)limit = 1000;

		if(this.allDataCnt > limit){
			final List<Object> li = new ArrayList<Object>();
			li.add(Integer.valueOf(limit + 1));
			li.add(limit);
			throw new SRuntimeException("Iapp1219", li.toArray());
		}

		this.csvExportFlg = false;

		this.hmma021C9Logic.createExportFileVentureBank(this.tmpFolder, this.ecSiteAble, this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta, this.analyzeEnd, this.showAccountReceivable, this.targetSalesNo);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();

		this.csvExportFlg = true;
	}

	/**
	 * CSVデータのエクスポート(サンパティックLTV対応版)
	 *
	 * note:画面からの起動ルートはない。Hmma021C9を表示させ、JavaScriptコンソールで以下を実行する。
	 * > linkSubmit('doExportLtv'); submitcount=0;
	 *
	 * @throws IOException
	 */
	public void doExportLtv() throws IOException {

		Integer limit = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma021C9.pdf_export.limit.count");
		if(limit == null)limit = 1000;

		if(this.allDataCnt > limit){
			final List<Object> li = new ArrayList<Object>();
			li.add(Integer.valueOf(limit + 1));
			li.add(limit);
			throw new SRuntimeException("Iapp1219", li.toArray());
		}

		this.csvExportFlg = false;

		this.hmma021C9Logic.createExportFileLtv(this.tmpFolder, this.ecSiteAble, this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta, this.analyzeEnd, this.showAccountReceivable, this.targetSalesNo);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();

		this.csvExportFlg = true;
	}

	/**
	 * CSVデータのエクスポート(シナジージャパンカスタマイズ)
	 *
	 * @throws IOException
	 */
	public void doExportSynergyJapan() throws IOException {

//		Integer limit = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma021C9.pdf_export.limit.count");
//		if(limit == null)limit = 1000;
//
//		if(this.allDataCnt > limit){
//			final List<Object> li = new ArrayList<Object>();
//			li.add(Integer.valueOf(limit + 1));
//			li.add(limit);
//			throw new SRuntimeException("Iapp1219", li.toArray());
//		}

		this.csvExportFlg = false;

		this.hmma021C9Logic.createExportFileSynergyJapan(this.tmpFolder, this.ecSiteAble, this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta, this.analyzeEnd, this.showAccountReceivable, this.targetSalesNo);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();

		this.csvExportFlg = true;
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 *
	 */
	protected void analyzeValidation(final Timestamp analyzeSta,final Timestamp analyzeEnd) {
		//開始日入力チェック
		if(analyzeSta == null){
			throw new SRuntimeException("Eapp1214");
		}

		//終了日入力チェック
		if(analyzeEnd == null){
			throw new SRuntimeException("Eapp1215");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
		final long staLong = Long.valueOf( staStr );
		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
		final long endLong = Long.valueOf( endStr );
		if( staLong > endLong ) {
			throw new SRuntimeException( "Iapp1215" );
		}

		// 終了日に未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		final long nowtimeLong = Long.valueOf( nowtimeStr );
		if( endLong > nowtimeLong ) {
			throw new SRuntimeException( "Iapp1216" );
		}

		// param_mastのデータ検索
		int limitDays = 31;		// Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021C9.report.limit.days");
		if( null != daysValue ) {
			limitDays = Integer.parseInt(daysValue);
		}

		// 開始日付から出力期間の限界の日付を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime( analyzeSta );
		staCal.add(Calendar.DATE, limitDays);
		java.util.Date limitDate = staCal.getTime();
		String limitDateStr = GrDate.dateToStr( limitDate, "yyyyMMdd" );
		long limitDateLong = Long.valueOf( limitDateStr );
		// 出力最大期間を超過している場合は入力エラー
		if( limitDateLong <= endLong ) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add( limitDays );
			throw new SRuntimeException( "Iapp1217", li.toArray() );
		}
	}

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}


	public boolean isChkKaikeiTitle() {
	    //最初の行なら<td>を表示する
	    if (salReportTotalUpGoodsDtoIndex == 0) {
	        return true;
	    }
	    return false;
	}
	public int getChkKaikeiTitleRowspan() {
		int cnt = salReportTotalUpGoodsDtoItems.size();
		return cnt;
	}


	public boolean isChkSejyutuTitle() {
	    //最初の行なら<td>を表示する
	    if (salReportTotalUpGoodsDtoIndex == 0) {
	        return true;
	    }
	    return false;
	}
	public int getChkSejyutuTitleRowspan() {
		int cnt = salReportTotalUpGoodsDtoItems.size();
		return cnt;
	}


	/**
	 * 前の行と売上明細NO・商品名・回目が違うかチェック
	 *
	 * @return 違う：true、同じ：false
	 */
	private boolean isCheckRowspan() {
	    //最初の行なら<td>を表示する
	    if (salReportTotalUpGoodsDtoIndex == 0) {
	        return true;
	    }
	    //現在の売上明細Noが直前の行と異なる場合は<td>を表示する
	    Integer beforeNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex-1).getSales_details_no();
	    Integer currentNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_details_no();
	    String beforeName = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex-1).getSad_goods_name();
	    String currentName = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSad_goods_name();
	    String beforeRoundNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex-1).getSales_round_no_ctd_name();
	    String currentRoundNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_round_no_ctd_name();

		//beforeNoがnull対策
		if (beforeNo == null) return true;
	    if(beforeNo.equals(currentNo) && GrStr.compareString(beforeName, currentName) && GrStr.compareString(beforeRoundNo, currentRoundNo))
	    	return false;

	    return true;
	}

	/**
	 * 前の行と売上明細NO・商品名・回目が連続する行数を返す
	 *
	 * @return 同じ行数
	 */
	private int getCheckRowspan() {
	    //現在の売上明細Noと同じカテゴリ名が連続する行数を返す
	    int rowspan = 1;
	    Integer beforeNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_details_no();
	    String beforeName = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSad_goods_name();
	    String beforeRoundNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_round_no_ctd_name();

		//beforeNoがnull対策
		if (beforeNo == null) return rowspan;
	    for (int i = salReportTotalUpGoodsDtoIndex + 1; i < salReportTotalUpGoodsDtoItems.size(); i++) {
		    Integer currentNo = salReportTotalUpGoodsDtoItems.get(i).getSales_details_no();
		    String currentName = salReportTotalUpGoodsDtoItems.get(i).getSad_goods_name();
		    String currentRoundNo = salReportTotalUpGoodsDtoItems.get(i).getSales_round_no_ctd_name();

		    if(!beforeNo.equals(currentNo) || !GrStr.compareString(beforeName, currentName) || !GrStr.compareString(beforeRoundNo, currentRoundNo))
		    	break;

	        ++rowspan;
	    }
	    return rowspan;
	}


	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	public boolean isChkSadGoodsName() {
		return isCheckRowspan();
	}
	public int getChkSadGoodsNameRowspan() {
		return getCheckRowspan();
	}

	public boolean isChkGdsSalesKbnName() {
		return isCheckRowspan();
	}
	public int getChkGdsSalesKbnNameRowspan() {
		return getCheckRowspan();
	}

	public boolean isChkSadGoodsPrice() {
		return isCheckRowspan();
	}
	public int getChkSadGoodsPriceRowspan() {
		return getCheckRowspan();
	}

	public boolean isChkSadAmount() {
		return isCheckRowspan();
	}
	public int getChkSadAmountRowspan() {
		return getCheckRowspan();
	}

	public boolean isChkSadGoodsTotal() {
		return isCheckRowspan();
	}
	public int getChkSadGoodsTotalRowspan() {
		return getCheckRowspan();
	}

	public boolean isChkSadCourseUsed() {
		return isCheckRowspan();
	}
	public int getChkSadCourseUsedRowspan() {
		return getCheckRowspan();
	}

	// 前受け機能対応にて追加（項目追加）
	public boolean isChkSadDiscount() {
		return isCheckRowspan();
	}
	public int getChkSadDiscountRowspan() {
		return getCheckRowspan();
	}
	public boolean isChkSadProceeds() {
		return isCheckRowspan();
	}
	public int getChkSadProceedsRowspan() {
		return getCheckRowspan();
	}

	public boolean isChkSalesRoundNoCtdName() {
		if (this.salReportTotalUpGoodsDtoItems.get(this.salReportTotalUpGoodsDtoIndex).getSales_round_no_ctd_name() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 店舗切り替えボタン表示可否判定
	 * @return true:表示、false:非表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			// 表示
			return true;
		}else{
			// 非表示
			return false;
		}

	}

	/**
	 * レシート番号
	 * @return
	 */
	public String getReceiptNo() {

		SalesReportTotalUpDataDto srtudDto = this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex);
		String receiptNo;
		try {
			if(srtudDto.getSal_group_sales_no() == null) {
				receiptNo = srtudDto.getOffice_cd().toString() + "-" + srtudDto.getSal_term_id() + "-" + srtudDto.getSales_no().toString();
			} else {
				receiptNo = srtudDto.getOffice_cd().toString() + "-" + srtudDto.getSal_term_id() + "-" + srtudDto.getSal_group_sales_no().toString();
			}
		} catch (Exception e) {
			receiptNo = "";
		}
		return receiptNo;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return レイアウトファイル名
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ページ遷移関連								*/
/*----------------------------------------------*/
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021C9 == null ? 0 : this.page021C9;
		this.clkPrevFlg = this.clkPrevFlg021C9 == null ? false : this.clkPrevFlg021C9;
		this.clkNextFlg = this.clkNextFlg021C9 == null ? false : this.clkNextFlg021C9;
		this.clkLastFlg = this.clkLastFlg021C9 == null ? false : this.clkLastFlg021C9;
		this.lastPageNum = this.lastPageNum021C9 == null ? 0 : this.lastPageNum021C9;

		this.page021C9 = null;
		this.clkPrevFlg021C9 = null;
		this.clkNextFlg021C9 = null;
		this.clkLastFlg021C9 = null;
		this.lastPageNum021C9 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum021C9 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum021C9;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit021C9;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021C9 = pageLimit;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021C9Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021C9','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021C9','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021C9Form:pageLimit021C9Items:" + this.pageLimit021C9Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit021C9Items.get( this.pageLimit021C9Index );

		this.pageLimit021C9 = formListDto.getValue();

		this.listSelected = true;

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021C9Items.get( this.pageLimit021C9Index );

		if( null == this.pageLimit021C9 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021C9 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 組客会計
	 * @return
	 */
	public boolean isSalesKumikyaku() {

		return this.hmma021C9Logic.isSalesKumikyaku(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));

	}

	/**
	 * 合算会計
	 *
	 * @return
	 */
	public boolean isSalesCombine() {

		return this.hmma021C9Logic.isSalesCombine(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));

	}

	/**
	 * 返品
	 *
	 * @param salReturnedResheetNo
	 * @return
	 */
	public boolean isReturnedSales() {

		return this.hmma021C9Logic.isReturnedSales(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * 返品レシート番号
	 *
	 * @return
	 */
	public String getReturnedSalesResheetNo() {

		return this.hmma021C9Logic.getReturnedSalesResheetNo(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * コースチケット解約
	 *
	 * @return
	 */
	public boolean isCancelCourseTicketsSales() {

		return this.hmma021C9Logic.isCancelCourseTicketsSales(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * チャージチケット解約
	 *
	 * @return
	 */
	public boolean isCancelChargeTicketsSales() {

		return this.hmma021C9Logic.isCancelChargeTicketsSales(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * 売掛金入金
	 *
	 * @return
	 */
	public boolean isAccountsReceivable() {

		return this.hmma021C9Logic.isAccountsReceivable(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * 売掛金レシート番号
	 * @return
	 */
	public String getAccountsReceivableResheetNo() {
		return this.hmma021C9Logic.getAccountsReceivableResheetNo(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * 売掛入力表示切替フラグ：表示のラジオボタンの値を取得する.
	 * @return
	 */
	public String getShowAccountReceivable1Value() {
		return HmConst.DSP_KBN_ON;
	}

	/**
	 * 売掛入力表示切替フラグ：非表示のラジオボタンの値を取得する.
	 * @return
	 */
	public String getShowAccountReceivable2Value() {
		return HmConst.DSP_KBN_OFF;
	}

	/**
	 * 売掛入金表示切替フラグを設定する.
	 * @param showAccountReceivable
	 */
	public void setShowAccountReceivable(String showAccountReceivable) {
		this.showAccountReceivable = showAccountReceivable;
	}

	/**
	 * 売掛入金表示切替フラグを取得する.
	 * @return
	 */
	public String getShowAccountReceivable() {
		return this.showAccountReceivable;
	}

	/**
	 * 出力期間表示判定
	 * @return true：表示、false：非表示
	 */
	public boolean isAnalyzeOutput() {
		if (this.analyzeSta != null && this.analyzeEnd != null) {
			return true;
		}
		return false;
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma021C10Onclick() {

		SalesReportTotalUpDataDto rdto  =  salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex);

		return "callHmma021C10('" + rdto.getSales_no()+ "'," + rdto.getCompany_cd() + " ," + rdto.getOffice_cd() + "," + rdto.getSal_term_id() + ");";
	}
}
