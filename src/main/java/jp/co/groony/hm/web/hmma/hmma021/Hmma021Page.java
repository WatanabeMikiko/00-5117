/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.seasar.framework.beans.util.Beans;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CardReconciliationDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.CardReconciliationDto;
import jp.co.groony.hm.dto.CardReconciliationForExportDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.RaitenDoukiDailySummaryDto;
import jp.co.groony.hm.dto.RaitenDoukiMonthlySummaryDto;
import jp.co.groony.hm.dto.SalesDataSummaryDto;
import jp.co.groony.hm.dto.SalesGoodsWorkDailySummaryDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesResultsSummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummarySecondDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HaUserAttendanceLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma017.Hmma017A0Page;
import jp.co.groony.hm.web.hmma.hmma017.KokyakuDataIoDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Create;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 売上集計の機能階層スーパークラス
 * @author matuda
 *
 */
public abstract class Hmma021Page extends HmmaPage{

	/**
	 * 税抜表示判定
	 */
	@SubapplicationScope
	public boolean dispZeinuki;

	/**
	 * 税抜表示判定変更フラグ
	 */
	public boolean dispZeinukiChanged = false;

	/**
	 * 売上集計未処理フラグ
	 */
	@PageScope
	public boolean salesUnattended = false;

	/**
	 * tempフォルダー
	 */
	@PageScope
	public String tmpFolder = "";

	/**
	 * 出力開始年月日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp outputStartDate;
	/**
	 * 出力終了年月日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp outputEndDate;

	/**
	 * 出力開始年月
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM")
	public Timestamp outputStartMonth;
	/**
	 * 出力終了年月
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM")
	public Timestamp outputEndMonth;
	
	
	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;
	
	//for the csv export, data has to be sent from hmma021C9 to hmma021P0
	
	
	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public String targetSalesNo;
	
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeSta;
	
	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEnd;
	
	/**
	 * 売掛入金表示切替フラグ
	 */
	@SubapplicationScope
	public String showAccountReceivable = HmConst.DSP_KBN_ON;
	
	//for the csv export, data has to be sent from hmma021C9 to hmma021P0
	

	/**
	 * 出力期間を指定したことを示すフラグ(日、月兼用)
	 */
	@PageScope
	public boolean outputRangeSelected;

	/**
	 * 予約変更履歴有効
	 */
	@PageScope
	public boolean reservationChangeLogFlg;

	@SubapplicationScope
	public SalesReportTotalUpDataDto salesReportTotalUpDataDto;

	@SubapplicationScope
	public Integer companyCd;

	@SubapplicationScope
	public Integer officeCd;

	@SubapplicationScope
	public Integer salesNo;

	@SubapplicationScope
	public String salTermId;

	/**
	 * 会計期間リストのリスト
	 */
	@SubapplicationScope
	public List<List<AccountingPeriodDto>> accountingPeriodItemsItems;

	/**
	 * 会計期間リスト
	 */
	@SubapplicationScope
	public List<AccountingPeriodDto> accountingPeriodItems;

	/**
	 * 会計期間リストインデックス
	 */
	@SubapplicationScope
	public int accountingPeriodItemIndex;
	
	/**
	 * リスト番号
	 */
	@SubapplicationScope
	public Integer listNo;

	/**
	 * 会計期間(基準会計期間)
	 */
	@SubapplicationScope
	public Integer periodNo;

	/**
	 * 会計期間NO
	 */
	@SubapplicationScope
	public Integer apNo;

	/**
	 * 期
	 */
	@SubapplicationScope
	public Integer period;
	
	/**
	 * 会計期間リストインデックス
	 */
	@SubapplicationScope
	public Integer apItemIndex;

	/**
	 * Accounting Period List #
	 */
	@SubapplicationScope
	public Integer apListNo;


	/**
	 * 消込DAO
	 */
	public CardReconciliationDao cardReconciliationDao;

	public void salesReportDataTantoMappingToPageAndPdf(jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonTantoLogic.Create objFrom, Object objTo, SalesReportDataTantouDto salesReportDataTantoDto) {

		// ----- 売上集計 -----
		Beans.copy(objFrom.proceedsSummary, objTo).execute();
		Beans.copy(objFrom.proceedsSummary, salesReportDataTantouDto).execute();

		// ----- 部門別内訳 -----
		Beans.copy(objFrom.goodsSectionItems, objTo).execute();
		Beans.copy(objFrom.goodsSectionItems, salesReportDataTantouDto).execute();

		// ----- 商品グループ別内訳 -----
		Beans.copy(objFrom.goodsGroupItems, objTo).execute();
		Beans.copy(objFrom.goodsGroupItems, salesReportDataTantouDto).execute();

		// ----- アプローチ管理 -----
		Beans.copy(objFrom.approachItems, objTo).execute();
		Beans.copy(objFrom.approachItems, salesReportDataTantouDto).execute();

		// ----- 滞在時間管理 -----
		Beans.copy(objFrom.stayTime, objTo).execute();
		Beans.copy(objFrom.stayTime, salesReportDataTantouDto).execute();

		// ----- スコア -----
		Beans.copy(objFrom.score, objTo).execute();
		Beans.copy(objFrom.score, salesReportDataTantouDto).execute();

		// ----- 客数集計 -----
		Beans.copy(objFrom.customer, objTo).execute();
		Beans.copy(objFrom.customer, salesReportDataTantouDto).execute();

	}
	public void salesReportDataTenpoMappingToPageAndPdf(Create objFrom, Object objTo, SalesReportDataTenpoDto salesReportDataTenpoDto) {

		// ----- ヘッダー ------
		Beans.copy(objFrom.header, objTo).execute();
		Beans.copy(objFrom.header, salesReportDataTenpoDto).execute();

		// ----- 預かり消費税 -----
		Beans.copy(objFrom.depositTax, objTo).execute();
		Beans.copy(objFrom.depositTax, salesReportDataTenpoDto).execute();

		// ----- チケット別内訳 -----
		Beans.copy(objFrom.ticketItems, objTo).execute();
		Beans.copy(objFrom.ticketItems, salesReportDataTenpoDto).execute();

		// ----- 売上集計 -----
		Beans.copy(objFrom.proceedsSummary, objTo).execute();
		Beans.copy(objFrom.proceedsSummary, salesReportDataTenpoDto).execute();

		// ----- 売上項目別内訳 -----
		Beans.copy(objFrom.proceedsItems, objTo).execute();
		Beans.copy(objFrom.proceedsItems, salesReportDataTenpoDto).execute();

		// ----- 顧客項目別内訳 -----
		Beans.copy(objFrom.customerItems, objTo).execute();
		Beans.copy(objFrom.customerItems, salesReportDataTenpoDto).execute();

		// ----- 部門別内訳 -----
		Beans.copy(objFrom.goodsSectionItems, objTo).execute();
		Beans.copy(objFrom.goodsSectionItems, salesReportDataTenpoDto).execute();

		// ----- 商品グループ別内訳 -----
		Beans.copy(objFrom.goodsGroupItems, objTo).execute();
		Beans.copy(objFrom.goodsGroupItems, salesReportDataTenpoDto).execute();

		// ----- 税金グループ別内訳 -----
		Beans.copy(objFrom.taxGroupItems, objTo).execute();
		Beans.copy(objFrom.taxGroupItems, salesReportDataTenpoDto).execute();

		// ----- 社販 商品グループ別内訳 -----
		Beans.copy(objFrom.companySaleGoodsGroupItems, objTo).execute();
		Beans.copy(objFrom.companySaleGoodsGroupItems, salesReportDataTenpoDto).execute();

		// ----- 金種別内訳 -----
		Beans.copy(objFrom.denomination, objTo).execute();
		Beans.copy(objFrom.denomination, salesReportDataTenpoDto).execute();

		// ----- 売掛管理 -----
		Beans.copy(objFrom.chargeAccountDebit, objTo).execute();
		Beans.copy(objFrom.chargeAccountDebit, salesReportDataTenpoDto).execute();

		// ----- チケット利用管理 -----
		Beans.copy(objFrom.ticketUse, objTo).execute();
		Beans.copy(objFrom.ticketUse, salesReportDataTenpoDto).execute();

		// ----- 割引集計 -----
		Beans.copy(objFrom.discountSammary, objTo).execute();
		Beans.copy(objFrom.discountSammary, salesReportDataTenpoDto).execute();

		// ----- 客数集計 -----
		Beans.copy(objFrom.customer, objTo).execute();
		Beans.copy(objFrom.customer, salesReportDataTenpoDto).execute();

		// ----- アプローチ管理 -----
		Beans.copy(objFrom.approach, objTo).execute();
		Beans.copy(objFrom.approach, salesReportDataTenpoDto).execute();

		// ----- カード会社別売上 -----
		Beans.copy(objFrom.creditCompany, objTo).execute();
		Beans.copy(objFrom.creditCompany, salesReportDataTenpoDto).execute();

		// ----- 商品券別売上 -----
		Beans.copy(objFrom.ticketCertificate, objTo).execute();
		Beans.copy(objFrom.ticketCertificate, salesReportDataTenpoDto).execute();

		// ----- 滞在時間管理 -----
		Beans.copy(objFrom.stayTime, objTo).execute();
		Beans.copy(objFrom.stayTime, salesReportDataTenpoDto).execute();

		// ----- アゲイン・キャンセル数 -----
		Beans.copy(objFrom.againCancel, objTo).execute();
		Beans.copy(objFrom.againCancel, salesReportDataTenpoDto).execute();
	}
	/**
	 * 店舗ごと営業日報データ Dto
	 */
	@PageScope
	public SalesReportDataTenpoDto	salesReportDataTenpoDto;

	/**
	 * 担当者ごと営業日報データ Dto
	 */
	@PageScope
	public SalesReportDataTantouDto salesReportDataTantouDto;

/*----------------------------------------------*/
/* save data（詳細・グラフ以外はhidden設置）
 * ［グラフ・詳細画面条件］								*/
/*----------------------------------------------*/

//	hmma021*3
	/**
	 * 基準日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDate;
//hmma02103
	/**
	 * 内訳選択区分（1:基準日 2:前日 3:前週 4:前月）
	 */
	@SubapplicationScope
	public String selDateKbn;
//hmma021*5
	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;
//hmma02105
	/**
	 * 内訳選択区分（1:基準月 2:前月 3:前年月 ）
	 */
	@SubapplicationScope
	public String selMonthlyKbn;
//hmma021*5&hmma02107
	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;
//hmma02107
	/**
	 * 内訳選択区分（1:基準年 2:前年 ）
	 */
	@SubapplicationScope
	public String selYearKbn;
//hmma021*7
	/**
	 * 会計期間（基準会計期間）（会計期間NOが入ります）
	 */
	@SubapplicationScope
	public Integer accountingPeriod;
	/**
	 * 現在の会計期間NO
	 */
	@SubapplicationScope
	public Integer nowAccountingPeriodNo;
//hmma021*1&hmma021*9
	/**
	 * 基準日(start) ［時間別・曜日別］
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDateStart;
	/**
	 * 基準日(end) ［時間別・曜日別］
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDateEnd;
//hmma021*9
	/**
	 * 曜日(内訳リスト表示順)　［曜日別］
	 */
	@SubapplicationScope
	public Integer week;
//hmma0211*
	/**
	 * 一覧絞込みキー（商品グループ）　［商品別］
	 */
	@SubapplicationScope
	public String schGoodsGroup;
//hmma02111&hmma02119
	/**
	 * 選択中商品ＩＤ ［商品別］
	 */
	@SubapplicationScope
	public String selectGoodsId;
//hmma0212*
	/**
	 * 一覧絞込みキー（販促ユーザーグループ）　［担当別］
	 */
	@SubapplicationScope
	public String schHaUserGrpCd;
//hmma02121&hmma02129
	/**
	 * 選択中顧客担当コード(販促ユーザーID)
	 */
	@SubapplicationScope
	public String selectHaUserId;
//hmma02131&hmma02139
	/**
	 * 選択中消費者種別
	 */
	@SubapplicationScope
	public String selectSalConsumerKbn;
//hmma021*
	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
//	@Required	initializeでチェックつけたからコメントアウト：@shimajiri:2010/11/02
	public String schTenpoGroup;

	/**
	 * ECサイトの契約有無
	 */
	@SubapplicationScope
	public boolean ecSiteAble;

/*----------------------------------------------*/
/* グラフ・詳細画面専用	［グラフ・詳細画面条件］			*/
/*----------------------------------------------*/

//	/**
//	 * 基準日(start)　［時間別・曜日別］
//	 */
//	@SubapplicationScope
//	@DateTimeConverter(pattern="yyyy/MM/dd")
//	public Date kijyunDateStart;
	/**
	 * 基準日曜日（start）　［時間別・曜日別］
	 */
	@PageScope
	public String weekTextStart;
//	/**
//	 * 基準日(end)　［時間別・曜日別］
//	 */
//	@SubapplicationScope
//	@DateTimeConverter(pattern="yyyy/MM/dd")
//	public Date kijyunDateEnd;
	/**
	 * 基準日曜日（end）　［時間別・曜日別］
	 */
	@PageScope
	public String weekTextEnd;
	/**
	 * 時間帯　時間別
	 */
	@SubapplicationScope
	public Integer timely;
	/**
	 * 選択中商品名　商品別＞時間別・商品別＞曜日別
	 */
	@SubapplicationScope
	public String selectGoodsName;
//	/**
//	 * 選択中商品ＩＤ 商品別＞時間別・商品別＞曜日別
//	 */
//	@SubapplicationScope
//	public String selectGoodsId;

	/**
	 * 販売数(小計)　商品別＞時間別・商品別＞曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSadAmount;
	/**
	 * 来店組数(小計) 会計＞時間別・会計＞曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Long sumSalGroupCount;
	/**
	 * 来店人数(小計) 会計＞時間別・会計＞曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalHeadCount;
	/**
	 * 新規(小計) 会計＞時間別・会計＞曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalFirstHeadCount;
	/**
	 * リピート(小計) 会計＞時間別・会計＞曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalRepeaterHeadCount;
	/**
	 * 指名数(小計) 会計＞時間別・会計＞曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalNominateCount;
	/**
	 * 客単価(小計) 会計＞時間別・会計＞曜日別
	 */
	@SubapplicationScope
	public String sumSalTotalPerHeadCntDisp;
	/**
	 * 購入金額(小計)　時間別・曜日別
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalTotal;
	/**
	 * 詳細表示フラグ
	 */
	@SubapplicationScope
	public boolean detailDispFlg;

	/**
	 * 曜日コード(詳細画面へのパラメータ) 曜日別
	 */
	@SubapplicationScope
	public String weekCd;

	/**
	 * 曜日テキスト 曜日別
	 */
	@SubapplicationScope
	public String weekText;
	/**
	 * 商品別フラグ
	 */
	@SubapplicationScope
	public boolean goodsFlg;

	/**
	 * 担当別フラグ
	 */
	@SubapplicationScope
	public boolean tantouFlg;

	/**
	 * 継承元の区分コード（商品コード・販促ユーザーコード）
	 */
	@SubapplicationScope
	public String beforeKbnCd;

	/**
	 * 継承元区分名（商品名・担当名）
	 */
	@SubapplicationScope
	public String beforeKbnName;

/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/
	/**
	 * 検索条件項目（店舗グループリスト）
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;

	/**
	 * カレンダー開閉フラグ
	 */
	@PageScope
	public boolean calendarOpenFlag = false;

/*----------------------------------------------*/
/* 診療詳細区分									*/
/*----------------------------------------------*/
	/**
	 * 診療詳細区分①ラベル
	 */
	@PageScope
	public String medicalDetailKbnLabel1;

	/**
	 * 診療詳細区分②ラベル
	 */
	@PageScope
	public String medicalDetailKbnLabel2;

	/**
	 * 診療詳細区分③ラベル
	 */
	@PageScope
	public String medicalDetailKbnLabel3;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	/**
	 * 勤怠簿のDto(集計情報をセット)
	 */
	@PageScope
	public HaUserAttendanceDto haUserAttendanceDto;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
//	/**
//	 * 店舗グループ処理
//	 */
//	protected void tenpoGroup(){
//		//店舗グループリスト取得
//		this.schTenpoGroupItems =
//			this.tenpoGroupLogic.getTenpoGroupLis(
//					this.getHansokuUserDto().getCompanyCd(),	//会社コード
//					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
//					false,										//所属権限グループ表示
//					false, 										//権限内店舗グループ表示
//					true);										//権限内単独店舗表示
//		//店舗グループ初期値セット(リスト存在する場合)
//		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )
//			this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )
//			this.selectTenpoGroupName =
//				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//		//権限店舗グループ区分セット
//		if( this.schTenpoGroupItems.size() >= 1 )
//			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
//	}

//全画面initTenpoGroupへ変更済み
//	/**
//	 * 店舗グループ処理（グループ単位）
//	 */
//	protected void tenpoGroupGroup(){
//		//店舗グループリスト取得
//		this.schTenpoGroupItems =
//			this.tenpoGroupLogic.getTenpoGroupLis(
//					this.getHansokuUserDto().getCompanyCd(),	//会社コード
//					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
//					true,										//所属権限グループ表示
//					true, 										//権限内店舗グループ表示
//					true);										//権限内単独店舗表示
//		//店舗グループ初期値セット(リスト存在する場合)
//		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )
//			this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )
//			this.selectTenpoGroupName =
//				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//		//権限店舗グループ区分セット
//		if( this.schTenpoGroupItems.size() >= 1 )
//			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
//	}

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,									//所属権限グループ表示
					groupFlg, 									//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	protected void setTenpoGroupName(){
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}

	}

	/**
	 * CSVエクスポート
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	protected void exportCSV(String tmpFolder, List<TenpoJissekiDto> tjItem, boolean ecSiteAble, List<GoodsSectionDto> gsItems) throws IOException {


		if (tjItem == null || tjItem.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder, tjItem, ecSiteAble, gsItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @throws IOException
	 */
	private void createExportFile(String tmpFolder,  List<TenpoJissekiDto> tjItem, boolean ecSiteAble, List<GoodsSectionDto> gsItems) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績開始日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績終了日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		boolean isDispAgain = false;
		boolean isDispCancel = false;
		for( TenpoJissekiDto dto : tjItem ) {
			if(0 < dto.getAgainCount()) {
				isDispAgain = true;
				break;
			}
		}
		for( TenpoJissekiDto dto : tjItem ) {
			if(0 < dto.getCancelCount()) {
				isDispCancel = true;
				break;
			}
		}


		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("順位");
		ttmpLine.add("店舗名");
		ttmpLine.add("総売上");
		ttmpLine.add("総客数");
		ttmpLine.add("技術売上(チケット込み)");
		ttmpLine.add("技術客数(チケット込み)");
		ttmpLine.add("店販売上(社販込み)");
		ttmpLine.add("店販客数(社販込み)");
		ttmpLine.add("指名技術売上");
		ttmpLine.add("指名技術客数");
		ttmpLine.add("フリー技術売上");
		ttmpLine.add("フリー技術客数");
		ttmpLine.add("チケット売上");
		ttmpLine.add("チケット客数");
		if(isDispGijutsuTicketnuki()) {
			ttmpLine.add("技術売上(チケット抜き)");
			ttmpLine.add("技術客数(チケット抜き)");
		}
		ttmpLine.add("店販売上(社販抜き)");
		ttmpLine.add("店販客数(社販抜き)");
		ttmpLine.add("社販売上");
		ttmpLine.add("社販購入者数");
		ttmpLine.add("指名料金売上");
		ttmpLine.add("入会金売上");
		ttmpLine.add("解約料売上");

		//EC有り
		if (ecSiteAble) {
    		ttmpLine.add("送料");
    		ttmpLine.add("手数料");
		}
		if(isDispAgain) ttmpLine.add("アゲイン数");
		if(isDispCancel) ttmpLine.add("キャンセル数");

		if(isDispTicketUsed()) {
			ttmpLine.add("チケット利用");
		}
		for(GoodsSectionDto dtoSec : gsItems) {
			ttmpLine.add(dtoSec.getSectionName());
		}
		ttmpLine.add("全体客単価");
		ttmpLine.add("技術客単価");
		ttmpLine.add("店販客単価");
		ttmpLine.add("現金売上");
		ttmpLine.add("現金客数");
		ttmpLine.add("クレジット売上");
		ttmpLine.add("クレジット客数");
		ttmpLine.add("商品券売上");
		ttmpLine.add("商品券客数");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( TenpoJissekiDto dto : tjItem ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			// 総売上
			tmpLine.add(String.valueOf(dto.getThSalTotal()));
			// 総客数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));
			// 技術売上（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuUriage()));
			// 技術客数（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuKyakusu()));
			// 店販売上（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanUriage()));
			// 店販客数（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanKyakusu()));
			// 指名技術売上
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuUriage()));
			// 指名技術客数
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuKyakusu()));
			// フリー技術売上
			tmpLine.add(String.valueOf(dto.getFreeGijutsuUriage()));
			// フリー技術客数
			tmpLine.add(String.valueOf(dto.getFreeGijutsuKyakusu()));
			// チケット売上
			tmpLine.add(String.valueOf(dto.getTicketUriage()));
			// チケット客数
			tmpLine.add(String.valueOf(dto.getTicketKyakusu()));
			if(isDispGijutsuTicketnuki()) {
				// 技術売上（チケット抜き）
				tmpLine.add(String.valueOf(dto.getGijutsuTicketnukiUriage()));
				// 技術客数（チケット抜き）
				tmpLine.add(String.valueOf(dto.getGijutsuTicketnukiKyakusu()));
			}
			// 店販売上（社販抜き）
			tmpLine.add(String.valueOf(dto.getTenpanSyahannukiUriage()));
			// 店販売上（社販抜き）
			tmpLine.add(String.valueOf(dto.getTenpanSyahannukiKyakusu()));
			// 社販売上
			tmpLine.add(String.valueOf(dto.getSyahanUriage()));
			// 社販購入者数
			tmpLine.add(String.valueOf(dto.getSyahanKonyusyasu()));
			// 指名料金売上
			tmpLine.add(String.valueOf(dto.getShimeiryoukinUriage()));
			// 入会金売上
			tmpLine.add(String.valueOf(dto.getNyukaikinUriage()));
			// 解約料売上
			tmpLine.add(String.valueOf(dto.getCancellationFee()));

			if (ecSiteAble) {
    			// 送料
    			tmpLine.add(String.valueOf(dto.getSalPostage()));
    			// 手数料
    			tmpLine.add(String.valueOf(dto.getSalSettlementFee()));
			}
			if(isDispAgain) {
				// アゲイン数
				tmpLine.add(String.valueOf(dto.getAgainCount()));
			}
			if(isDispCancel) {
				// キャンセル数
				tmpLine.add(String.valueOf(dto.getCancelCount()));
			}
			if(isDispTicketUsed()) {
				tmpLine.add(String.valueOf(GrNumeric.n2z(dto.getTicketUsed())));
			}
			// 部門別売上
			for(Integer sales : dto.getGoodsSectionSalesItems()) {
				tmpLine.add(String.valueOf(sales));
			}
			// 全体客単価
			tmpLine.add(String.valueOf(dto.getThSalTotalPerHeadCnt()));
			// 技術客単価
			tmpLine.add(String.valueOf(dto.getGijutsuTanka()));
			// 店販客単価
			tmpLine.add(String.valueOf(dto.getTenpanTanka()));
			// 現金売上
			tmpLine.add(String.valueOf(dto.getSalesCash()));
			// 現金客数
			tmpLine.add(String.valueOf(dto.getSalesCashKyakusu()));
			// クレジット売上
			tmpLine.add(String.valueOf(dto.getSalesCredit()));
			// クレジット客数
			tmpLine.add(String.valueOf(dto.getSalesCreditKyakusu()));
			// 商品券売上
			tmpLine.add(String.valueOf(dto.getSalesTicket()));
			// 商品券客数
			tmpLine.add(String.valueOf(dto.getSalesTicketKyakusu()));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * CSVエクスポート
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	protected void exportCSVMock(String tmpFolder, List<TenpoJissekiDto> tjItem, boolean monthlyDataFlg) throws IOException {


		if (tjItem == null || tjItem.size() <= 0) {
			return;
		}

		this.createExportFileMock(tmpFolder, tjItem, monthlyDataFlg);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @throws IOException
	 */
	private void createExportFileMock(String tmpFolder,  List<TenpoJissekiDto> tjItem, boolean monthlyDataFlg) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績開始日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績終了日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("順位");
		ttmpLine.add("店舗名");
		ttmpLine.add("技術売上(チケット込み)");
		ttmpLine.add("店販売上(社販込み)");
		ttmpLine.add("総売上");
		ttmpLine.add("総客数");
		ttmpLine.add("技術客数(チケット込み)");
		ttmpLine.add("店販客数(社販込み)");
		ttmpLine.add("男性客数");
		ttmpLine.add("女性客数");
		ttmpLine.add("性別不明客数");
		ttmpLine.add("男性売上");
		ttmpLine.add("女性売上");
		ttmpLine.add("性別不明売上");
		ttmpLine.add("客単価");
		if (monthlyDataFlg) {
			ttmpLine.add("新規再来率");
			if (isCustomizeMockWord()) {
				ttmpLine.add("再来固定率");
				ttmpLine.add("固定再来率");
			} else {
				ttmpLine.add("2回目再来率");
				ttmpLine.add("リピーター再来率");
			}
			ttmpLine.add("総再来率");
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( TenpoJissekiDto dto : tjItem ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			// 技術売上（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuUriage()));
			// 店販売上（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanUriage()));
			// 総売上
			tmpLine.add(String.valueOf(dto.getThSalTotal()));
			// 総客数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));
			// 技術客数（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuKyakusu()));
			// 店販客数（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanKyakusu()));
			// 男性客数
			tmpLine.add(String.valueOf(dto.getSexManCount()));
			// 女性客数
			tmpLine.add(String.valueOf(dto.getSexFemaleCount()));
			// 性別不明客数
			tmpLine.add(String.valueOf(dto.getSexOtherCount()));
			// 男性売上
			tmpLine.add(String.valueOf(dto.getSexManCustomerSales()));
			// 女性売上
			tmpLine.add(String.valueOf(dto.getSexFemaleCustomerSales()));
			// 性別不明売上
			tmpLine.add(String.valueOf(dto.getSexOtherCustomerSales()));
			// 客単価
			tmpLine.add(String.valueOf(dto.getThSalTotalPerHeadCnt()));
			if (monthlyDataFlg) {
				// 新規再来率
				tmpLine.add(String.valueOf(dto.getVisitFirst3MonthDisp()));
				// 再来固定率
				tmpLine.add(String.valueOf(dto.getVisitSecond3MonthDisp()));
				// 再来固定率
				tmpLine.add(String.valueOf(dto.getVisitThird3MonthDisp()));
				// 総再来率
				tmpLine.add(String.valueOf(dto.getVisitTotal3MonthDisp()));
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * CSVエクスポート（担当別実績集計表）
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @param monthlyDataFlg 月別データフラグ
	 * @param dtGoodsTitleItems
	 * @param dtTotalTitleItems
	 * @param goodsGroupItems
	 * @throws IOException
	 */
	protected void exportTantouSalesCSV(String tmpFolder, List<SalesResultsTantouHikakuDto> srthItems, boolean monthlyDataFlg, List<DiscountTicketDto> dtGoodsTitleItems, List<DiscountTicketDto> dtTotalTitleItems, List<GoodsGroupDto> goodsGroupItems) throws IOException {

		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		this.createTantouSalesExportFile(tmpFolder, srthItems, monthlyDataFlg, dtGoodsTitleItems, dtTotalTitleItems, goodsGroupItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（担当別実績集計表）
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @param monthlyDataFlg 月別データフラグ
	 * @param dtGoodsTitleItems
	 * @param dtTotalTitleItems
	 * @param goodsGroupItems
	 * @throws IOException
	 */
	private void createTantouSalesExportFile(String tmpFolder,  List<SalesResultsTantouHikakuDto> srthItems, boolean monthlyDataFlg, List<DiscountTicketDto> dtGoodsTitleItems, List<DiscountTicketDto> dtTotalTitleItems, List<GoodsGroupDto> goodsGroupItems) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績開始日");
		ttmpLine.add(GrDate.timestampToStr(srthItems.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績終了日");
		ttmpLine.add(GrDate.timestampToStr(srthItems.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("順位");
		ttmpLine.add("店舗名");
		ttmpLine.add("スタッフ名");
		ttmpLine.add("総売上");
		ttmpLine.add("総客数");
		ttmpLine.add("主担当客数");
		ttmpLine.add("全体客単価");
		ttmpLine.add("技術売上(チケット込み)");
		ttmpLine.add("技術客数(チケット込み)");
		ttmpLine.add("技術客単価");
		ttmpLine.add("技術売上(チケット抜き)");
		ttmpLine.add("技術客数(チケット抜き)");
		ttmpLine.add("チケット売上");
		ttmpLine.add("チケット客数");
		ttmpLine.add("店販売上(社販込み)");
		ttmpLine.add("店販客数(社販込み)");
		ttmpLine.add("店販客単価");
		ttmpLine.add("店販売上(社販抜き)");
		ttmpLine.add("店販客数(社販抜き)");
		ttmpLine.add("社販売上");
		ttmpLine.add("社販購入回数");
		ttmpLine.add("指名技術売上");
		ttmpLine.add("指名技術客数");
		ttmpLine.add("指名売上(客単価)");
		ttmpLine.add("フリー技術売上");
		ttmpLine.add("フリー技術客数");
		ttmpLine.add("フリー売上（客単価）");
		ttmpLine.add("男性客売上（売上）");
		ttmpLine.add("男性客売上（客数）");
		ttmpLine.add("男性客売上（客単価）");
		ttmpLine.add("女性客売上（売上）");
		ttmpLine.add("女性客売上（客数）");
		ttmpLine.add("女性客売上（客単価）");
		ttmpLine.add("性別不明売上(売上)");
		ttmpLine.add("性別不明売上(客数)");
		ttmpLine.add("性別不明売上(客単価)");
		ttmpLine.add("指名料金売上");
		ttmpLine.add("入会金売上");
		ttmpLine.add("解約料売上");
		ttmpLine.add("チャージチケット利用");
		ttmpLine.add("コースチケット利用");
		// 商品割引(割引券)
		if (dtGoodsTitleItems != null) {
			for (DiscountTicketDto gti : dtGoodsTitleItems) {
				ttmpLine.add("割引(" + gti.getDiscountTicketTitle() + ")");
				ttmpLine.add("客数(" + gti.getDiscountTicketTitle() + ")");
			}
		}
		// 合計割引(割引券)
		if (dtTotalTitleItems != null) {
			for (DiscountTicketDto tti : dtTotalTitleItems) {
				ttmpLine.add("割引(" + tti.getDiscountTicketTitle() + ")");
				ttmpLine.add("客数(" + tti.getDiscountTicketTitle() + ")");
			}
		}
		// 商品グループ
		for(GoodsGroupDto dtoGoodsGrp : goodsGroupItems) {
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(売上)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(客数)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(客単価)");
			// 比率
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(比率)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(チャージチケット利用)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(コースチケット利用)");
		}
		if (monthlyDataFlg) {
			if (this.isCustomizeImagine()) {
				ttmpLine.add("新規売上");
				ttmpLine.add("再来売上");
				ttmpLine.add("固定売上");
				ttmpLine.add("再来+固定売上");
			} else {
				ttmpLine.add("新規客(売上)");
				ttmpLine.add("新規客(客数)");
				ttmpLine.add("新規客(客単価)");
				if (isCustomizeScissors()) {
					ttmpLine.add("再来客（売上）");
					ttmpLine.add("再来客（客数）");
					ttmpLine.add("再来客（客単価）");
					ttmpLine.add("固定客（売上）");
					ttmpLine.add("固定客（客数）");
					ttmpLine.add("固定客（客単価）");
					ttmpLine.add("ごぶさた客（売上）");
					ttmpLine.add("ごぶさた客（客数）");
					ttmpLine.add("ごぶさた客（客単価）");
				} else {
					ttmpLine.add("2回目客（売上）");
					ttmpLine.add("2回目客（客数）");
					ttmpLine.add("2回目客（客単価）");
					ttmpLine.add("3回以上客（売上）");
					ttmpLine.add("3回以上客（客数）");
					ttmpLine.add("3回以上客（客単価）");
					ttmpLine.add("来店間隔1年超客（売上）");
					ttmpLine.add("来店間隔1年超客（客数）");
					ttmpLine.add("来店間隔1年超客（客単価）");
					ttmpLine.add("新規客再来数");
					ttmpLine.add("新規客再来率");
					ttmpLine.add("2回目客再来数");
					ttmpLine.add("2回目客再来率");
					ttmpLine.add("3回目客再来数");
					ttmpLine.add("3回目客再来率");
					ttmpLine.add("固定客再来数");
					ttmpLine.add("固定客再来率");
					ttmpLine.add("総再来客数");
					ttmpLine.add("総再来率");
				}
			}
		}
		ttmpLine.add("スコア");
		//勤怠簿
		if (!monthlyDataFlg) {
			ttmpLine.add("出勤時間");
			ttmpLine.add("退勤時間");
		}
		ttmpLine.add("実働時間");
		ttmpLine.add("休憩時間");
		ttmpLine.add("残業時間");
		ttmpLine.add("折衝・その他時間");
		ttmpLine.add("施術時間");
		ttmpLine.add("スタッフ稼働率");
		ttmpLine.add("人時生産性");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesResultsTantouHikakuDto dto : srthItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			// スタッフ名
			tmpLine.add(String.valueOf(dto.getSrthHaUserCutNameDsp()));
			// 総売上
			tmpLine.add(String.valueOf(dto.getThSalTotal()));
			// 総客数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));
			// 主担当客数
			tmpLine.add(String.valueOf(dto.getMainTantouCount()));
			// 全体客単価
			tmpLine.add(String.valueOf(dto.getThSalTotalPerHeadCnt()));
			// 技術売上（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuUriage()));
			// 技術客数（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuKyakusu()));
			// 技術客単価
			tmpLine.add(String.valueOf(dto.getGijutsuTanka()));
			// 技術売上(チケット抜き)
			tmpLine.add(String.valueOf(dto.getGijutsuTicketnukiUriage()));
			// 技術客数(チケット抜き)
			tmpLine.add(String.valueOf(dto.getGijutsuTicketnukiKyakusu()));
			// チケット売上
			tmpLine.add(String.valueOf(dto.getTicketUriage()));
			// チケット客数
			tmpLine.add(String.valueOf(dto.getTicketKyakusu()));
			// 店販売上（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanUriage()));
			// 店販客数（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanKyakusu()));
			// 店販客単価
			tmpLine.add(String.valueOf(dto.getTenpanTanka()));
			// 店販売上（社販抜き）
			tmpLine.add(String.valueOf(dto.getTenpanSyahannukiUriage()));
			// 店販売上（社販抜き）
			tmpLine.add(String.valueOf(dto.getTenpanSyahannukiKyakusu()));
			// 社販売上
			tmpLine.add(String.valueOf(dto.getSyahanUriage()));
			// 社販購入回数
			tmpLine.add(String.valueOf(dto.getSyahanKonyusyasu()));
			// 指名技術売上
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuUriage()));
			// 指名技術客数
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuKyakusu()));
			// 指名技術客単価
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuTanka()));
			// フリー技術売上
			tmpLine.add(String.valueOf(dto.getFreeGijutsuUriage()));
			// フリー技術客数
			tmpLine.add(String.valueOf(dto.getFreeGijutsuKyakusu()));
			// フリー技術客単価
			tmpLine.add(String.valueOf(dto.getFreeGijutsuTanka()));
			// 男性売上
			tmpLine.add(String.valueOf(dto.getManUriage()));
			// 男性客数
			tmpLine.add(String.valueOf(dto.getManKyakusu()));
			// 男性客単価
			tmpLine.add(String.valueOf(dto.getManTanka()));
			// 女性売上
			tmpLine.add(String.valueOf(dto.getWomanUriage()));
			// 女性客数
			tmpLine.add(String.valueOf(dto.getWomanKyakusu()));
			// 女性客単価
			tmpLine.add(String.valueOf(dto.getWomanTanka()));
			// 性別不明売上
			tmpLine.add(String.valueOf(dto.getOtherManUriage()));
			// 性別不明客数
			tmpLine.add(String.valueOf(dto.getOtherManKyakusu()));
			// 性別不明客単価
			tmpLine.add(String.valueOf(dto.getOtherManTanka()));
			// 指名料金売上
			tmpLine.add(String.valueOf(dto.getShimeiryoukinUriage()));
			// 入会金売上
			tmpLine.add(String.valueOf(dto.getNyukaikinUriage()));
			// 解約料売上
			tmpLine.add(String.valueOf(dto.getCancellationFee()));
			// チャージチケット利用
			tmpLine.add(String.valueOf(dto.getChargeTicketsUsed()));
			// コースチケット利用
			tmpLine.add(String.valueOf(dto.getCourseTicketsUsed()));
			// 商品割引(割引券)
			if (dto.getDiscountTicketGoodsItems() != null) {
				for (SalesReportDiscountTicketGoodsDto dtgi : dto.getDiscountTicketGoodsItems()) {
					tmpLine.add(String.valueOf(dtgi.getDiscountTicketGoodsSumPrice()));
					tmpLine.add(String.valueOf(dtgi.getDiscountTicketGoodsSumCnt()));
				}
			}
			// 合計割引(割引券)
			if (dto.getDiscountTicketTotalItems() != null) {
				for (SalesReportDiscountTicketTotalDto dtti : dto.getDiscountTicketTotalItems()) {
					tmpLine.add(String.valueOf(dtti.getDiscountTicketTotalSumPrice()));
					tmpLine.add(String.valueOf(dtti.getDiscountTicketTotalSumCnt()));
				}
			}
			// 商品グループ
			for(SrthScissorsGoodsGroupDto dtoSrthGoodsGroup : dto.getGoodsGroupJissekiItems()) {
				// 売上
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupUriage()));
				// 客数
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupKyakusu()));
				// 単価
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupTanka()));
				// 比率
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupKyakusuRateDsp() + "%"));
				// チャージチケット利用
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupChargeTicketsUsed()));
				// コースチケット利用
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupCourseTicketsUsed()));
			}
			if (monthlyDataFlg) {
				if (this.isCustomizeImagine()) {
					// 新規売上
					tmpLine.add(String.valueOf(dto.getShinkiUriage()));
					// 再来売上
					tmpLine.add(String.valueOf(dto.getSairaiUriage()));
					// 固定売上
					tmpLine.add(String.valueOf(dto.getKoteiUriage()));
					// 再来+固定売上
					tmpLine.add(String.valueOf(dto.getSairaiKoteiUriage()));
				} else {
					// 新規売上
					tmpLine.add(String.valueOf(dto.getVisitFirstUriage()));
					// 新規客数
					tmpLine.add(String.valueOf(dto.getVisitFirstKyakusu()));
					// 新規客単価
					tmpLine.add(String.valueOf(dto.getVisitFirstTanka()));
					// 再来客売上
					tmpLine.add(String.valueOf(dto.getVisitSecondUriage()));
					// 再来客客数
					tmpLine.add(String.valueOf(dto.getVisitSecondKyakusu()));
					// 再来客客単価
					tmpLine.add(String.valueOf(dto.getVisitSecondTanka()));
					// 固定売上
					tmpLine.add(String.valueOf(dto.getVisitKoteiUriage()));
					// 固定客数
					tmpLine.add(String.valueOf(dto.getVisitKoteiKyakusu()));
					// 固定客単価
					tmpLine.add(String.valueOf(dto.getVisitKoteiTanka()));
					// ごぶさた客売上
					tmpLine.add(String.valueOf(dto.getVisitSilenceUriage()));
					// ごぶさた客客数
					tmpLine.add(String.valueOf(dto.getVisitSilenceKyakusu()));
					// ごぶさた客客単価
					tmpLine.add(String.valueOf(dto.getVisitSilenceTanka()));
					// 新規客再来数
					tmpLine.add(String.valueOf(dto.getVisitFirst3MonthKyakusu()));
					// 新規客再来率
					tmpLine.add(String.valueOf(dto.getVisitFirst3MonthDisp()));
					// 2回目客再来数
					tmpLine.add(String.valueOf(dto.getVisitSecond3MonthKyakusu()));
					// 2回目客再来率
					tmpLine.add(String.valueOf(dto.getVisitSecond3MonthDisp()));
					// 3回目客再来数
					tmpLine.add(String.valueOf(dto.getVisitThird3MonthKyakusu()));
					// 3回目客再来率
					tmpLine.add(String.valueOf(dto.getVisitThird3MonthDisp()));
					// 固定客再来数
					tmpLine.add(String.valueOf(dto.getVisitFourth3MonthKyakusu()));
					// 固定客再来率
					tmpLine.add(String.valueOf(dto.getVisitFourth3MonthDisp()));
					// 総再来客数
					tmpLine.add(String.valueOf(dto.getVisitTotal3MonthKyakusu()));
					// 総再来率
					tmpLine.add(String.valueOf(dto.getVisitTotal3MonthDisp()));
				}
			}
			// スコア
			tmpLine.add(String.valueOf(dto.getScore()));
			//勤怠簿
			String colon = ":";
			if (!monthlyDataFlg) {
				tmpLine.add(dto.getWorkStartTimeHourDisp()+colon+dto.getWorkStartTimeMinuteDisp()); //出勤時間
				tmpLine.add(dto.getWorkEndTimeHourDisp()+colon+dto.getWorkEndTimeMinuteDisp()); //退勤時間
			}
			tmpLine.add(dto.getWorkTimeHourDisp()+colon+dto.getWorkTimeMinuteDisp()); //実働時間
			tmpLine.add(dto.getRestTimeHourDisp()+colon+dto.getRestTimeMinuteDisp()); //休憩時間
			tmpLine.add(dto.getOvertimeWorkHourDisp()+colon+dto.getOvertimeWorkMinuteDisp()); //残業時間
			tmpLine.add(dto.getOtherTimeHourDisp()+colon+dto.getOtherTimeMinuteDisp()); //折衝・その他時間
			// 施術時間
			tmpLine.add(dto.getWorkingMinsHourDisp()+colon+dto.getWorkingMinsMinuteDisp());
			// スタッフ稼働率
			tmpLine.add(dto.getStaffOccupancyRate());
			// 人時生産性
			tmpLine.add(String.valueOf(dto.getSaleTotalParWorkTime().setScale(2, BigDecimal.ROUND_HALF_UP)));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * CSVエクスポート（担当別実績集計表）
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @param monthlyDataFlg 月別データフラグ
	 * @return
	 * @throws IOException
	 */
	protected void exportTantouSalesCSVMock(String tmpFolder, List<SalesResultsTantouHikakuDto> srthItems, boolean monthlyDataFlg) throws IOException {

		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		this.createTantouSalesExportFileMock(tmpFolder, srthItems, monthlyDataFlg);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（担当別実績集計表）
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @param monthlyDataFlg 月別データフラグ
	 * @throws IOException
	 */
	private void createTantouSalesExportFileMock(String tmpFolder,  List<SalesResultsTantouHikakuDto> srthItems, boolean monthlyDataFlg) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績開始日");
		ttmpLine.add(GrDate.timestampToStr(srthItems.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績終了日");
		ttmpLine.add(GrDate.timestampToStr(srthItems.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("順位");
		ttmpLine.add("店舗名");
		ttmpLine.add("スタッフ名");
		ttmpLine.add("技術売上(チケット込み)");
		ttmpLine.add("店販売上(社販込み)");
		ttmpLine.add("総売上");
		ttmpLine.add("主担当顧客数");
		ttmpLine.add("指名客数");
		ttmpLine.add("客単価");
		if (monthlyDataFlg) {
			ttmpLine.add("新規再来率");
			if (isCustomizeMockWord()) {
				ttmpLine.add("再来固定率");
				ttmpLine.add("固定再来率");
			} else {
				ttmpLine.add("2回目再来率");
				ttmpLine.add("リピーター再来率");
			}
			ttmpLine.add("総再来率");
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesResultsTantouHikakuDto dto : srthItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			// スタッフ名
			tmpLine.add(String.valueOf(dto.getSrthHaUserCutNameDsp()));
			// 技術売上（チケット込み）
			tmpLine.add(String.valueOf(dto.getGijutsuUriage()));
			// 店販売上（社販込み）
			tmpLine.add(String.valueOf(dto.getTenpanUriage()));
			// 総売上
			tmpLine.add(String.valueOf(dto.getThSalTotal()));
			// 主担当顧客数
			tmpLine.add(String.valueOf(dto.getMainTantouCount()));
			// 指名客数
			tmpLine.add(String.valueOf(dto.getNominateCount()));
			// 客単価
			tmpLine.add(String.valueOf(dto.getThSalTotalPerHeadCnt()));
			if (monthlyDataFlg) {
				// 新規再来率
				tmpLine.add(String.valueOf(dto.getVisitFirst3MonthDisp()));
				// 再来固定率
				tmpLine.add(String.valueOf(dto.getVisitSecond3MonthDisp()));
				// 再来固定率
				tmpLine.add(String.valueOf(dto.getVisitThird3MonthDisp()));
				// 総再来率
				tmpLine.add(String.valueOf(dto.getVisitTotal3MonthDisp()));
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * CSVエクスポート（クレジットカード消込一覧）
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	protected void exportCardReconciliationCSV(String tmpFolder, List<CardReconciliationForExportDto> exItems) throws IOException, ParseException {

		if (exItems == null || exItems.size() <= 0) {
			return;
		}

		this.createCardReconciliationExportFile(tmpFolder, exItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（クレジットカード消込一覧）
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @throws IOException
	 */
	private void createCardReconciliationExportFile(
			String tmpFolder,  List<CardReconciliationForExportDto> exItems) throws IOException, ParseException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("会員番号");
		ttmpLine.add("顧客名");
		ttmpLine.add("レシート番号");
		ttmpLine.add("カード利用日");
		ttmpLine.add("売上区分");
		ttmpLine.add("店舗名");
		ttmpLine.add("レジ担当");
		ttmpLine.add("カード会社");
		ttmpLine.add("利用金額");
		ttmpLine.add("入金額");
		ttmpLine.add("残高");
		ttmpLine.add("消込処理日");
		ttmpLine.add("備考");
		ttmpLine.add("作業者");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( CardReconciliationForExportDto dto : exItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			// 会員番号
			tmpLine.add(GrStr.trim(dto.getKaiinNo()));
			// 顧客名
			tmpLine.add(GrStr.trim(dto.getKyaName()));
			// レシート番号
			tmpLine.add(String.valueOf(
					dto.getOfficeCd().toString() + "-" +
					dto.getCrTermId().toString() + "-" +
					dto.getSalesNo().toString()));
			// カード利用日
            String cardUseDate=null;
            cardUseDate = this.timestampToDate(dto.getPaidDate());
			tmpLine.add(GrStr.trim(cardUseDate));
			// 売上区分
			String salesDiv = null;
			salesDiv = this.salesDivisionToString( dto );
			tmpLine.add(GrStr.trim(salesDiv));
			// 店舗名
			String shopName = dto.getOfName();
			tmpLine.add(GrStr.trim(null == shopName ? "該当店舗名なし" : shopName));
			// レジ担当
			tmpLine.add(GrStr.trim(String.valueOf(dto.getShopOperator())));
			// カード会社
			String cardName = dto.getCardName();
			tmpLine.add(GrStr.trim(cardName));
			// 利用金額
			tmpLine.add(String.valueOf(dto.getPaidAmount()));
			// 入金額
			tmpLine.add(String.valueOf(dto.getDepositAmount()));
			// 残高
			tmpLine.add(String.valueOf(dto.getRemainderAmount()));
			// 消込処理日
			String clearDate=null;
			if(dto.getReconciliationFlag() == false) { 						//未消込なら処理日は表示しない
				clearDate = null;
			} else {
				clearDate = this.timestampToDate(dto.getReconciliationDate());	//消込済の時だけ日付を取得
				clearDate = clearDate + "\n消込済み";
			}
			tmpLine.add(GrStr.trim(clearDate));
			// 備考
			tmpLine.add(GrStr.trim(dto.getNote()));
			// 作業者
			tmpLine.add(GrStr.trim(dto.getUpdUserName()));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 店舗名称取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getOfficeName(Integer companyCd, Integer officeCd){

		String ret = null;
		ret = this.cardReconciliationDao.getOfficeName( companyCd, officeCd );
		return ret;
	}

	/**
	 * カード名称取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public String getCardTypeName( Integer companyCd, Integer cardTypeCd ) {
		return this.cardReconciliationDao.getCardTypeName( companyCd, cardTypeCd );
	}

	/**
	 * タイムスタンプ型を日付型に変換する
	 * @param time
	 * @return
	 * @throws ParseException
	 */
	private String timestampToDate( Timestamp time )throws ParseException{

		if( time == null ){
			return null;
		}
		return GrDate.timestampToStr(time, "yyyy/MM/dd");
	}

	/**
	 * 売上区分文字列取得
	 * @return
	 */
	public String salesDivisionToString(CardReconciliationDto crDto) {

		Integer count=2;	//店舗名とレジ担当者の2行を追加
		String ret = null;

		if( crDto == null ) {
			return null;
		}

		boolean tf = crDto.getTechnicFlag();
		boolean ss = crDto.getStoreSalesFlag();
		boolean cot = crDto.getCourseTicketFlag();
		boolean cht = crDto.getChargeTicketFlag();

		StringBuffer str = new StringBuffer();
		if(tf){
			count ++;
			str.append("通常技術\n");
		}
		if(ss){
			count ++;
			str.append("店販\n");
		}
		if(cot){
			count ++;
			str.append("コースチケット\n");
		}
		if(cht){
			count ++;
			str.append("チャージチケット\n");
		}
		ret = str.toString();

		return ret;

	}

	/**
	 * 基準年月が今月か？
	 *  今月:true
	 *  今月以外:false
	 * @return
	 */
	public boolean isThisMonth(){
		if(this.year == null)return false;
		if(this.month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == this.year && GrDate.getNowMonth() == this.month;
	}

	/**
	 * 基準会計期間が今期か？
	 *  今期:true
	 *  今期以外:false
	 * @return
	 */
	public boolean isNowAccountingPeriod(){
		if(this.accountingPeriod == null)return false;
		if(this.nowAccountingPeriodNo == null)return false;
		//基準会計期間と現在の会計期間が同じ場合trueを返す それ以外falseを返す
		return this.accountingPeriod.equals(this.nowAccountingPeriodNo);
	}

	/**
	 * 昨日の日付を"yyyy/MM/dd"のフォーマットの文字列で返す
	 * @return
	 */
	public String getYesterdayStr(){
		return GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyy/MM/dd");
	}

	/**
	 * 会計別売上画面遷移
	 * @return
	 */
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}

	/**
	 * 商品別売上画面遷移
	 * @return
	 */
	public Class<?> doHmma02113() {

		return Hmma02113Page.class;
	}
//
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}

	/**
	 * 客層別売上画面遷移
	 * @return
	 */
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 売上実績会計別画面遷移
	 * @return
	 */
	public Class<?> doHmma02181() {

		return Hmma02181Page.class;
	}

	/**
	 * 担当別売上集計表－月別 画面遷移
	 * @return
	 */
	public Class<?> doHmma02182() {

		return Hmma02182Page.class;
	}

	/**
	 * 担当別売上集計表－日別 画面遷移
	 * @return
	 */
	public Class<?> doHmma02183() {

		if(isCustomizeScissors()) {
			return Hmma02185Page.class;
		} else {
			return Hmma02183Page.class;
		}
	}

	/**
	 * 店舗比較表画面遷移
	 * @return
	 */
	public Class<?> doHmma021A0() {
		return Hmma021A0Page.class;
	}

	/**
	 * 技術・店販売上表日別画面遷移
	 * @return
	 */
	public Class<?> doHmma021B0() {
		return Hmma021B0Page.class;
	}

	/**
	 * 技術・店販売上表月別画面遷移
	 * @return
	 */
	public Class<?> doHmma021B1() {
		return Hmma021B1Page.class;
	}

	/**
	 * 売上分配画面遷移
	 * @return
	 */
	public Class<?> doHmma02191() {
		return Hmma02191Page.class;
	}

	/**
	 * 予約変更履歴画面遷移
	 * @return
	 */
	public Class<?> doHmma02148() {
		return Hmma02148Page.class;
	}

	/**
	 * 売上管理Top
	 * @author shimajiri;2010/12/22
	 * @return
	 */
	public Class<?> doHmma02100(){
		return Hmma02100Page.class;
	}

	/**
	 * 売上管理－店舗別－営業日報
	 * @return Hmma021C1Page.class
	 */
	public Class<?> doHmma021C1() {
		return Hmma021C1Page.class;
	}

	/**
	 * 売上管理－店舗別－日別売上
	 * @return Hmma021C2Page.class
	 */
	public Class<?> doHmma021C2() {
		return Hmma021C2Page.class;
	}

	/**
	 * 売上管理－店舗別－金種別売上[現金]
	 * @return Hmma021C3Page.class
	 */
	public Class<?> doHmma021C3() {
		return Hmma021C3Page.class;
	}

	/**
	 * 売上管理－店舗別－割引
	 * @return Hmma021C4Page.class
	 */
	public Class<?> doHmma021C4() {
		return Hmma021C4Page.class;
	}

	/**
	 * 売上管理－店舗別－チケット利用
	 * @return Hmma021C5Page.class
	 */
	public Class<?> doHmma021C5() {
		return Hmma021C5Page.class;
	}

	/**
	 * 売上管理－店舗別－期限切れ
	 * @return Hmma021C6Page.class
	 */
	public Class<?> doHmma021C6() {
		return Hmma021C6Page.class;
	}


	/**
	 * 売上管理－店舗別－金種別売上[クレジット]
	 * @return Hmma021C7Page.class
	 */
	public Class<?> doHmma021C7() {
		return Hmma021C7Page.class;
	}


	/**
	 * 売上管理－店舗別－金種別売上[金券]
	 * @return Hmma021C8Page.class
	 */
	public Class<?> doHmma021C8() {
		return Hmma021C8Page.class;
	}

	/**
	 * 売上管理－店舗別－会計詳細
	 * @return HMMA021C9Page.class
	 */
	public Class<?> doHmma021C9() {
		return Hmma021C9Page.class;
	}

	/**
	 * 売上管理－担当別－報告
	 * @return Hmma021D1Page.class
	 */
	public Class<?> doHmma021D1() {
		return Hmma021D1Page.class;
	}

	/**
	 * 売上管理－担当別－日別売上
	 * @return Hmma021D2Page.class
	 */
	public Class<?> doHmma021D2() {
		return Hmma021D2Page.class;
	}

	/**
	 * 売上管理－担当別－金種別売上[現金]
	 * @return Hmma021D3Page.class
	 */
	public Class<?> doHmma021D3() {
		return Hmma021D3Page.class;
	}

	/**
	 * 売上管理－担当別－割引
	 * @return Hmma021D4Page.class
	 */
	public Class<?> doHmma021D4() {
		return Hmma021D4Page.class;
	}

	/**
	 * 売上管理－担当別－チケット利用
	 * @return Hmma021D5Page.class
	 */
	public Class<?> doHmma021D5() {
		return Hmma021D5Page.class;
	}

	/**
	 * 売上管理－担当別－金種別売上[クレジット]
	 * @return Hmma021D7Page.class
	 */
	public Class<?> doHmma021D7() {
		return Hmma021D7Page.class;
	}

	/**
	 * 売上管理－担当別－金種別売上[金券]
	 * @return Hmma021D8Page.class
	 */
	public Class<?> doHmma021D8() {
		return Hmma021D8Page.class;
	}

	/**
	 * 売上管理－担当別－会計詳細
	 * @return HMMA021D9Page.class
	 */
	public Class<?> doHmma021D9() {
		return Hmma021D9Page.class;
	}

	/**
	 * 全店　商品別売上画面遷移
	 * @return
	 */
	public Class<?> doHmma021F1() {

		return Hmma021F1Page.class;
	}

	/**
	 * 店舗売上集計表－日別[モック用]
	 * @return
	 */
	public Class<?> doHmma021K0() {

		return Hmma021K0Page.class;
	}
	/**
	 * 担当別売上集計表－日別[モック用]
	 * @return
	 */
	public Class<?> doHmma021L0() {

		return Hmma021L0Page.class;
	}

	/**
	 * 未払顧客一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A0() {
		//未払顧客一覧画面に遷移
		return Hmma017A0Page.class;
	}

//	/* Add start n.shinki 日本ビューティ対応 */
//	/**
//	 * 日次明細CSVエクスポート
//	 * @throws IOException
//	 */
//	public Class<?> doExport() throws IOException {
//
//		// 入力値（仮）
////		this.targetYMD = "20140701";
////		this.startNo = 200000;
//
////		List<HikakuJissekiDto> exList = this.hmma021F1Logic.selectDailyDetailInfo(
////				this.hansokuUserDto.getCompanyCd(),
////				targetYMD);
////
////		this.exportTantouSalesCSV(
////				this.tmpFolder,
////				exList);
//		return null;
//	}

	/**
	 * 店舗来店集計表画面遷移[日別] (KEIZカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma021G0() {
		return Hmma021G0Page.class;
	}

	/**
	 * 店舗来店集計表画面遷移[月別] (KEIZカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma021G1() {
		return Hmma021G1Page.class;
	}

	/**
	  * 勤怠管理サービスが登録されているか？
	  * @return
	  */
	public boolean isHaUserAttendanceEnable() {
		return this.hmmaCommonLogic.isOwn(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT);
	}

	/**
	 * 店舗売上推計表画面遷移[日別] (KEIZカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma021H0() {
		return Hmma021H0Page.class;
	}
	/**
	 * 店舗売上推計表画面遷移[月別] (KEIZカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma021H1() {
		return Hmma021H1Page.class;
	}

	/**
	 * 店舗売上推計表画面遷移[会計期間別] (KEIZカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma021H2() {
		return Hmma021H2Page.class;
	}

	/**
	 * 店舗売上来店総括表画面遷移 (KEIZカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma021J0() {
		return Hmma021J0Page.class;
	}

	/**
	 * スタッフ別入金ランキング画面遷移 (ビューティーサポートカスタマイズ)
	 * @return
	 */
	public Class<?> doHmma02187() {
		return Hmma02187Page.class;
	}

	/**
	 * 勤怠時間が取得できない時用のデフォルト時間をセット
	 */
	protected void setDefaultAttendanceTime() {
		this.haUserAttendanceDto = new HaUserAttendanceDto();
		this.haUserAttendanceDto.setWorkTime(0);
		this.haUserAttendanceDto.setRestTime(0);
		this.haUserAttendanceDto.setOtherTime(0);
		this.haUserAttendanceDto.setOvertimeWork(0);
	}

	/**
	 * XX分→Y時間ZZ分表記に変更
	 * @param integer
	 * @return
	 */
	protected String setDispAttendanceTime(Integer integer) {
		return HaUserAttendanceLogic.convertMinutesToTimeStrJP(integer);
	}

	/**
	 * 分から時間を抽出する
	 * @param integer 合計時間(分)
	 * @return
	 *   時間(分切捨て)
	 */
	protected Integer setDispAttendanceHourTime(Integer integer) {
		return HaUserAttendanceLogic.getMinutesToHour(integer);
	}

	/**
	 * 時間を抜いたを抽出する
	 * @param integer 合計時間(分)
	 *   分(時間分切捨て)
	 */
	protected Integer setDispAttendanceMinitusTime(Integer integer) {
		return HaUserAttendanceLogic.getMinutes(integer);
	}

	/**
	 * 税込表示
	 * @return
	 */
	public Class<?> doDispInTax() {
		this.dispZeinuki = false;
		this.dispZeinukiChanged = true;
		return null;
	}

	/**
	 * 税抜表示
	 * @return
	 */
	public Class<?> doDispExTax() {
		this.dispZeinuki = true;
		this.dispZeinukiChanged = true;
		return null;
	}

	/**
	 * デフォルト本日カスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeDefaultToday() {

		String hmma021CustomizeDefaultToday =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_DEFAULT_TODAY);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeDefaultToday)) {
			return true;
		}

		return false;
	}

	/**
	 * 技術チケット抜き表示判定
	 * @return
	 */
	public boolean isDispGijutsuTicketnuki() {

//		String hmma021CustomizeTicketnuki =
//			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_DSP_GIJUTSU_TICEKTNUKI);
//
//		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeTicketnuki)) {
//			return true;
//		}
//
//		return false;
//		パラメータ制御を廃止し、常時有効にする。
		return true;
	}

	/**
	 * チケット利用表示判定
	 * @return
	 */
	public boolean isDispTicketUsed() {

		String hmma021CustomizeTicketUsed =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_DSP_TICKET_USED);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeTicketUsed)) {
			return true;
		}

		return false;
	}

	/**
	 * 店舗売上来店総括表をCSVの内容で表示する判定
	 * @return
	 */
	public boolean isHmma02104CSV() {

		String hmma021CustomizeImagine =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "Hmma02104STask");

		if (!GrStr.isBlank(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
	}

	/**
	 * 専用帳票出力
	 * @return
	 */
	public Class<?> doHmma021M0() {

		return Hmma021M0Page.class;
	}

	/**
	 * 店舗別売上一覧－日別へ遷移
	 * @return
	 */
	public Class<?> doHmma021M1() {
		return Hmma021M1Page.class;
	}

	/**
	 * 店舗別売上一覧－月別へ遷移
	 */
	public Class<?> doHmma021M2() {
		return Hmma021M2Page.class;
	}

	/**
	 * スタッフ別売上一覧－日別へ遷移
	 * @return
	 */
	public Class<?> doHmma021M3() {
		return Hmma021M3Page.class;
	}

	/**
	 * スタッフ別売上一覧－月別へ遷移
	 * @return
	 */
	public Class<?> doHmma021M4() {
		return Hmma021M4Page.class;
	}

	/**
	 * 数値管理シートへ遷移
	 * @return
	 */
	public Class<?> doHmma021M5() {
		return Hmma021M5Page.class;
	}

	/**
	 * 売上データ画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M6() {
		return Hmma021M6Page.class;
	}

	/**
	 * 新規管理表画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M7() {
		return Hmma021M7Page.class;
	}

	/**
	 * 追加表画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M8() {
		return Hmma021M8Page.class;
	}

	/**
	 * 日報画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M9() {
		return Hmma021M9Page.class;
	}

	/**
	 * 月報画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021MA() {
		return Hmma021MAPage.class;
	}

	/**
	 * 集計表出力画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021MB() {
		return Hmma021MBPage.class;
	}

	/**
	 * テンポラリフォルダ(tmpFolder)にパスを設定
	 * @author kakuta
	 *
	 */
	protected void setTmpFolder() {

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}
	}

	/**
	 * CSVエクスポート（数値管理シート）
	 * @author a.satou
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesResultsSummaryItems エクスポートするデータ
	 * @param visitCountNewDiseaseTotalItems
	 * @param visitCountCaliOnewDiseaseTotalItems
	 * @param Hmma021M5Page
	 * @throws IOException
	 */
	protected void exportVisitCountNewDiseaseCSV(String tmpFolder, List<SalesResultsSummaryDto> salesResultsSummaryItems,
			List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseTotalItems,
			List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseTotalItems, final Hmma021M5Page page) throws IOException {

		if (salesResultsSummaryItems == null || salesResultsSummaryItems.size() <= 0) {
			return;
		}

		this.createVisitCountNewDiseaseExportFile(tmpFolder, salesResultsSummaryItems,
				visitCountNewDiseaseTotalItems, visitCountCaliOnewDiseaseTotalItems, page);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（数値管理シート）
	 * @author a.satou
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesResultsSummaryItems エクスポートするデータ
	 * @param visitCountNewDiseaseTotalItems
	 * @param visitCountCaliOnewDiseaseTotalItems
	 * @param Hmma021M5Page
	 * @throws IOException
	 */
	private void createVisitCountNewDiseaseExportFile(String tmpFolder, List<SalesResultsSummaryDto> salesResultsSummaryItems,
			List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseTotalItems,
			List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseTotalItems, final Hmma021M5Page page) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("営業日");
		ttmpLine.add("売上目標");
		ttmpLine.add("売上");
		ttmpLine.add("1人あたり生産性");
		ttmpLine.add("売上目標");
		ttmpLine.add("窓口");
		ttmpLine.add("矯正売上（現金）");
		ttmpLine.add("矯正売上（クレジット）");
		ttmpLine.add("物販（現金）)");
		ttmpLine.add("物販（クレジット）");
		ttmpLine.add("自費治療売上合計");
		ttmpLine.add("合計売上高");
		ttmpLine.add("（前年）合計売上高");
		ttmpLine.add("（前年）対比");
		ttmpLine.add("累積売上合計");
		ttmpLine.add("単月売上目標差異");
		ttmpLine.add("年間売上目標差異");
		ttmpLine.add("１ヶ月継続来院率");
		ttmpLine.add("２ヶ月継続来院率");
		ttmpLine.add("３ヶ月継続来院率");

		ttmpLine.add("延べ来院数(保険＋自由)");
		ttmpLine.add("延べ来院数（交通事故）");
		ttmpLine.add("稼働日数");
		ttmpLine.add("全患者様一日平均売上");
		ttmpLine.add("一般一日平均来院者数");
		ttmpLine.add("一般通院平均回数");
		ttmpLine.add("交通事故一日平均人数");
		ttmpLine.add("紹介率");
		ttmpLine.add("回数券購入率");
		ttmpLine.add("2回目リピート率");
		ttmpLine.add("3回目リピート率");
		ttmpLine.add("4回目リピート率");
		ttmpLine.add("5回目リピート率");
		ttmpLine.add("6回目リピート率");
		ttmpLine.add("7回目リピート率");
		ttmpLine.add("レセプト枚数");
		ttmpLine.add("窓口単価（円）");
		ttmpLine.add("自賠責枚数");
		ttmpLine.add("回数券購入単価");

		ttmpLine.add("新患比率");
		ttmpLine.add("新患総人数");
		ttmpLine.add("再診人数");
		ttmpLine.add("再患者２回目リピート率");
		ttmpLine.add("2回目数");
		ttmpLine.add("3回目数");
		ttmpLine.add("4回目数");
		ttmpLine.add("5回目数");
		ttmpLine.add("6回目数");
		ttmpLine.add("7回目数");
		// 新患数 来店動機
		if (salesResultsSummaryItems != null) {
			for (RaitenDoukiMonthlySummaryDto rdmsDto : page.visitCountNewDiseaseNameItems) {
				ttmpLine.add(rdmsDto.getItemName());
			}
		}

		ttmpLine.add("自賠責新患数合計");

		// 自賠責新規 来店動機
		if (visitCountCaliOnewDiseaseTotalItems != null) {
			for (RaitenDoukiMonthlySummaryDto rdmsOnewDto : page.visitCountCaliOnewDiseaseNameItems) {
				ttmpLine.add(rdmsOnewDto.getItemName());

			}
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesResultsSummaryDto srsListDto :  salesResultsSummaryItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			// 営業日
			tmpLine.add(String.valueOf(srsListDto.getOpenMonth()));
			// 売上目標
			tmpLine.add(String.valueOf(srsListDto.getAllObjectsProceeds()));
			// 売上
			tmpLine.add(String.valueOf(srsListDto.getAllMonthlySales()));
			// 1人あたり生産性
			BigDecimal allFecundity = srsListDto.getAllFecundity();
			tmpLine.add(String.valueOf(allFecundity.setScale(0, BigDecimal.ROUND_HALF_UP)));
			// 売上目標
			tmpLine.add(String.valueOf(srsListDto.getTenpoObjectsProceeds()));
			// 売上金額[保険]
			tmpLine.add(String.valueOf(srsListDto.getSalesAmountInsurance()));
			// 矯正売上（現金）
			tmpLine.add(String.valueOf(srsListDto.getTechSalesAmountFreeCash()));
			// 矯正売上（クレジット）
			tmpLine.add(String.valueOf(srsListDto.getTechSalesAmountFreeCredit()));
			// 物販（現金）
			tmpLine.add(String.valueOf(srsListDto.getStoreSellSalesAmountFreeCash()));
			// 物販（クレジット）
			tmpLine.add(String.valueOf(srsListDto.getStoreSellSalesAmountFreeCredit()));
			// 自費治療売上合計
			tmpLine.add(String.valueOf(srsListDto.getSelfCareSalesTotal()));
			// 合計売上高
			tmpLine.add(String.valueOf(srsListDto.getTenpoTotalSales()));
			// （前年）合計売上高
			tmpLine.add(String.valueOf(srsListDto.getZennenTenpoTotalSales()));
			// （前年）対比
			BigDecimal zennenContrastTotal = srsListDto.getZennenContrast();
			tmpLine.add(String.valueOf(zennenContrastTotal.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 累積売上合計
			tmpLine.add(String.valueOf(srsListDto.getCumulativeSalesTotal()));
			// 単月売上目標差異
			tmpLine.add(String.valueOf(srsListDto.getMonthlySalesObjectsProceeds()));
			// 年間売上目標差異
			tmpLine.add(String.valueOf(srsListDto.getYearSalesDifference()));
			// １ヶ月継続来院率
			BigDecimal oneMonthContinuous = srsListDto.getOneMonthContinuousVisitRate();
			tmpLine.add(String.valueOf(oneMonthContinuous.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// ２ヶ月継続来院率
			BigDecimal TwoMonthContinuous = srsListDto.getTwoMonthContinuousVisitRate();
			tmpLine.add(String.valueOf(TwoMonthContinuous.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// ３ヶ月継続来院率
			BigDecimal ThreeMonthContinuous = srsListDto.getThreeMonthContinuousVisitRate();
			tmpLine.add(String.valueOf(ThreeMonthContinuous.setScale(1, BigDecimal.ROUND_HALF_UP)));

			// ----- 客数 -----
			// 延べ来院数(保険＋自由)
			tmpLine.add(String.valueOf(srsListDto.getDailyVisitorCountCaliOther()));
			// 延べ来院数（交通事故）
			tmpLine.add(String.valueOf(srsListDto.getDailyVisitorCountCali()));
			// 稼働日数
			tmpLine.add(String.valueOf(srsListDto.getOperatingDate()));
			// 全患者様一日平均売上
			BigDecimal averageSalesAllPatients = srsListDto.getAverageSalesAllPatients();
			tmpLine.add(String.valueOf(averageSalesAllPatients.setScale(0, BigDecimal.ROUND_HALF_UP)));
			// 一般一日平均来院者数
			BigDecimal averageSalesDailyVisit = srsListDto.getAverageSalesDailyVisit();
			tmpLine.add(String.valueOf(averageSalesDailyVisit.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 一般通院平均回数
			BigDecimal averageSalesOutVisit = srsListDto.getAverageSalesOutVisit();
			tmpLine.add(String.valueOf(averageSalesOutVisit.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 交通事故一日平均人数
			BigDecimal accidentDailyAverage = srsListDto.getAccidentDailyAverage();
			tmpLine.add(String.valueOf(accidentDailyAverage.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 紹介率
			BigDecimal newDiseaseIntroductionRate = srsListDto.getNewDiseaseIntroductionRate();
			tmpLine.add(String.valueOf(newDiseaseIntroductionRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 回数券購入率
			BigDecimal newDiseaseCourseTicketsRate = srsListDto.getNewDiseaseCourseTicketsRate();
			tmpLine.add(String.valueOf(newDiseaseCourseTicketsRate.setScale(0, BigDecimal.ROUND_HALF_UP)));
			// 2回目リピート率
			BigDecimal secondRepeatRate = srsListDto.getSecondRepeatRate();
			tmpLine.add(String.valueOf(secondRepeatRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 3回目リピート率
			BigDecimal thirdRepeatRate = srsListDto.getThirdRepeatRate();
			tmpLine.add(String.valueOf(thirdRepeatRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 4回目リピート率
			BigDecimal fourthRepeatRate = srsListDto.getFourthRepeatRate();
			tmpLine.add(String.valueOf(fourthRepeatRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 5回目リピート率
			BigDecimal fifthRepeatRate = srsListDto.getFifthRepeatRate();
			tmpLine.add(String.valueOf(fifthRepeatRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 6回目リピート率
			BigDecimal sixthRepeatRate = srsListDto.getSixthRepeatRate();
			tmpLine.add(String.valueOf(sixthRepeatRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 7回目リピート率
			BigDecimal seventhRepeatRate = srsListDto.getSeventhRepeatRate();
			tmpLine.add(String.valueOf(seventhRepeatRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// レセプト枚数
			tmpLine.add(String.valueOf(srsListDto.getMonthlyVisitorCountFree()));
			// 窓口単価（円）
			tmpLine.add(String.valueOf(srsListDto.getSalesAmountInsurancePrice()));
			// 自賠責枚数
			tmpLine.add(String.valueOf(srsListDto.getMonthlyVisitorCountCali()));
			// 回数券購入単価
			BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets = srsListDto.getUnitPriceCaliOtherNewDiseaseCourseTickets();
			tmpLine.add(String.valueOf(unitPriceCaliOtherNewDiseaseCourseTickets.setScale(0, BigDecimal.ROUND_HALF_UP)));

			// ----- 新患数 -----
			// 新患比率
			BigDecimal visitorCountNewDiseaseRate =   new BigDecimal(Float.toString(srsListDto.getVisitorCountNewDiseaseRate()));
			tmpLine.add(String.valueOf(visitorCountNewDiseaseRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 新患総人数
			tmpLine.add(String.valueOf(srsListDto.getVisitorCountNewDisease()));
			// 再診人数
			tmpLine.add(String.valueOf(srsListDto.getVisitorCountRepeatedAgain()));
			// 再患者２回目リピート率
			BigDecimal secondCountRepeatedAgainRate =  new BigDecimal(Float.toString(srsListDto.getSecondCountRepeatedAgainRate()));
			tmpLine.add(String.valueOf(secondCountRepeatedAgainRate.setScale(1, BigDecimal.ROUND_HALF_UP)));
			// 2回目数
			tmpLine.add(String.valueOf(srsListDto.getSecondCountRepeatedAgain()));
			// 3回目数
			tmpLine.add(String.valueOf(srsListDto.getThirdCountRepeatedAgain()));
			// 4回目数
			tmpLine.add(String.valueOf(srsListDto.getFourthCountRepeatedAgain()));
			// 5回目数
			tmpLine.add(String.valueOf(srsListDto.getFifthCountRepeatedAgain()));
			// 6回目数
			tmpLine.add(String.valueOf(srsListDto.getSixthCountRepeatedAgain()));
			// 7回目数
			tmpLine.add(String.valueOf(srsListDto.getSeventhCountRepeatedAgain()));

			// 新患数 月別来店動機合計値算出
			if (srsListDto.getVisitCountNewDiseaseItems().size() != 0) {
				for(RaitenDoukiMonthlySummaryDto visitCountNewDiseaseDto : srsListDto.getVisitCountNewDiseaseItems()){
					tmpLine.add(String.valueOf(visitCountNewDiseaseDto.getVisitCountNewDisease()));
				}
			}

			//自賠責新患数合計
			tmpLine.add(String.valueOf(srsListDto.getVisitorCountCaliNewDisease()));

			//自賠責新規 月別来店動機
			if(srsListDto.getVisitCountCaliOnewDiseaseItems().size() != 0) {
				for(RaitenDoukiMonthlySummaryDto visitCountCaliOnewDiseaseDto : srsListDto.getVisitCountCaliOnewDiseaseItems()){
					tmpLine.add(String.valueOf(visitCountCaliOnewDiseaseDto.getVisitCountCaliOnewDisease()));
				}
			}
			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		tmpLine = new ArrayList<String>();	//1行
		tmpLine.add("合計");

		//売上目標金額(月単位)
		tmpLine.add(String.valueOf(page.allObjectsProceedsTotal));
		//売上
		tmpLine.add(String.valueOf(page.allMonthlySalesTotal));
		//1人あたりの生産性
		tmpLine.add(String.valueOf(page.allFecundityTotal.setScale(0, BigDecimal.ROUND_HALF_UP)));
		//店舗売上目標(月単位)
		tmpLine.add(String.valueOf(page.tenpoObjectsProceedsTotal));
		//売上金額[保険]
		tmpLine.add(String.valueOf(page.salesAmountInsuranceTotal));
		//矯正売上（現金）
		tmpLine.add(String.valueOf(page.techSalesAmountFreeCashTotal));
		//矯正売上（クレジット）
		tmpLine.add(String.valueOf(page.techSalesAmountFreeCreditTotal));
		//物販（現金）
		tmpLine.add(String.valueOf(page.storeSellSalesAmountFreeCashTotal));
		//物販（クレジット）
		tmpLine.add(String.valueOf(page.storeSellSalesAmountFreeCreditTotal));
		//自費治療売上合計
		tmpLine.add(String.valueOf(page.selfCareSalesTotalTotal));
		//合計売上高
		tmpLine.add(String.valueOf(page.tenpoTotalSalesTotal));
		//（前年）合計売上高
		tmpLine.add(String.valueOf(page.zennenTenpoTotalSalesTotal));
		//（前年）対比
		tmpLine.add(String.valueOf(page.zennenContrastTotal));
		//累積売上合計
		tmpLine.add(String.valueOf(page.cumulativeSalesTotalTotal));
		//単月売上目標差異
		tmpLine.add(String.valueOf(page.monthlySalesObjectsProceedsTotal));
		//年間売上目標差異
		tmpLine.add(String.valueOf(page.yearSalesDifferenceTotal));
		//１ヶ月継続来院率
		tmpLine.add(String.valueOf(page.oneMonthContinuousVisitRateTotal));
		//２ヶ月継続来院率
		tmpLine.add(String.valueOf(page.twoMonthContinuousVisitRateTotal));
		//３ヶ月継続来院率
		tmpLine.add(String.valueOf(page.threeMonthContinuousVisitRateTotal));

		// ----- 客数 -----
		//延べ来院数(保険＋自由)
		tmpLine.add(String.valueOf(page.dailyVisitorCountCaliOtherTotal));
		//延べ来院数（交通事故）
		tmpLine.add(String.valueOf(page.dailyVisitorCountCaliTotal));
		//稼働日数
		tmpLine.add(String.valueOf(page.operatingDateTotal));
		//全患者様一日平均売上
		tmpLine.add(String.valueOf(page.averageSalesAllPatientsTotal.setScale(0, BigDecimal.ROUND_HALF_UP)));
		//一般一日平均来院者数
		tmpLine.add(String.valueOf(page.averageSalesDailyVisitTotal));
		//一般通院平均回数
		tmpLine.add(String.valueOf(page.averageSalesOutVisitTotal));
		//交通事故一日平均人数
		tmpLine.add(String.valueOf(page.accidentDailyAverageTotal));
		//紹介率
		tmpLine.add(String.valueOf(page.newDiseaseIntroductionRateTotal));
		//回数券購入率
		tmpLine.add(String.valueOf(page.newDiseaseCourseTicketsRateTotal));
		//2回目リピート率
		tmpLine.add(String.valueOf(page.secondRepeatRateTotal));
		//3回目リピート率
		tmpLine.add(String.valueOf(page.thirdRepeatRateTotal));
		//4回目リピート率
		tmpLine.add(String.valueOf(page.fourthRepeatRateTotal));
		//5回目リピート率
		tmpLine.add(String.valueOf(page.fifthRepeatRateTotal));
		//6回目リピート率
		tmpLine.add(String.valueOf(page.sixthRepeatRateTotal));
		//7回目リピート率
		tmpLine.add(String.valueOf(page.seventhRepeatRateTotal));
		//レセプト枚数
		tmpLine.add(String.valueOf(page.monthlyVisitorCountFreeTotal));
		//窓口単価（円）
		tmpLine.add(String.valueOf(page.salesAmountInsurancePriceTotal));
		//自賠責枚数
		tmpLine.add(String.valueOf(page.monthlyVisitorCountCaliTotal));
		//回数券購入単価
		tmpLine.add(String.valueOf(page.unitPriceCaliOtherNewDiseaseCourseTicketsTotal));

		// ----- 新患数 -----
		//新患比率
		BigDecimal visitorCountNewDiseaseRateTotal =  new BigDecimal(Float.toString(page.visitorCountNewDiseaseRateTotal));
		tmpLine.add(String.valueOf(visitorCountNewDiseaseRateTotal.setScale(1, BigDecimal.ROUND_HALF_UP)));
		//新患総人数
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseTotal));
		//再診人数
		tmpLine.add(String.valueOf(page.visitorCountRepeatedAgainTotal));
		//再患者２回目リピート率
		BigDecimal secondCountRepeatedAgainRateTotal =  new BigDecimal(Float.toString(page.secondCountRepeatedAgainRateTotal));
		tmpLine.add(String.valueOf(secondCountRepeatedAgainRateTotal.setScale(1, BigDecimal.ROUND_HALF_UP)));
		//2回目数
		tmpLine.add(String.valueOf(page.secondCountRepeatedAgainTotal));
		//3回目数
		tmpLine.add(String.valueOf(page.thirdCountRepeatedAgainTotal));
		//4回目数
		tmpLine.add(String.valueOf(page.fourthCountRepeatedAgainTotal));
		//5回目数
		tmpLine.add(String.valueOf(page.fifthCountRepeatedAgainTotal));
		//6回目数
		tmpLine.add(String.valueOf(page.sixthCountRepeatedAgainTotal));
		//7回目数
		tmpLine.add(String.valueOf(page.seventhCountRepeatedAgainTotal));
		// 新患数 月別来店動機合計値
		for (RaitenDoukiMonthlySummaryDto rdmsDto : visitCountNewDiseaseTotalItems) {
			tmpLine.add(String.valueOf(rdmsDto.getValues()));
		}
		// 自賠責新患数合計
		tmpLine.add(String.valueOf(page.visitorCountCaliNewDiseaseTotal));

		// 自賠責新規 月別来店動機合計値
		for (RaitenDoukiMonthlySummaryDto rdmsOnewDto : visitCountCaliOnewDiseaseTotalItems) {
			tmpLine.add(String.valueOf(rdmsOnewDto.getValues2()));
		}

		// CSV出力
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * CSVエクスポート（売上データ）
	 * @author a.satou
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesDataSummaryItems エクスポートするデータ
	 * @param visitCountNewDiseaseTotalItems
	 * @param visitCountCaliOnewDiseaseTotalItems
	 * @param visitorCountNewDiseaseCourseTicketsMaxTotalItems
	 * @param salesStaffDailySummarySecondNewRepeatRateTotalItems
	 * @param salesStaffDailySummarySecondMaleTotalItems
	 * @param salesStaffDailySummarySecondFemaleTotalItems
	 * @param salesStaffDailySummarySecondRepeatAgainRateTotalItems
	 * @param salesGoodsWorkDailySummaryDtoListTotalItems
	 * @param salesStaffDailySummarySecondTotalItems
	 * @param Hmma021M6Page
	 * @throws IOException
	 */
	protected void exportsalesDataSummaryCSV(String tmpFolder,  List<SalesDataSummaryDto> salesDataSummaryItems,
			List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseTotalItems,
			List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseTotalItems,
			List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondNewRepeatRateTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatAgainRateTotalItems,
			List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondTotalItems,
			final Hmma021M6Page page) throws IOException {

		if (salesDataSummaryItems == null || salesDataSummaryItems.size() <= 0) {
			return;
		}

		this.createSalesDataSummaryExportFile(tmpFolder, salesDataSummaryItems,
				visitCountNewDiseaseTotalItems,
				visitCountCaliOnewDiseaseTotalItems,
				visitorCountNewDiseaseCourseTicketsMaxTotalItems,
				salesStaffDailySummarySecondNewRepeatRateTotalItems,
				salesStaffDailySummarySecondMaleTotalItems,
				salesStaffDailySummarySecondFemaleTotalItems,
				salesStaffDailySummarySecondRepeatAgainRateTotalItems,
				salesGoodsWorkDailySummaryDtoListTotalItems,
				salesStaffDailySummarySecondTotalItems, page);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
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
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（売上データ）
	 * @author a.satou
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesDataSummaryItems エクスポートするデータ
	 * @param visitCountNewDiseaseTotalItems
	 * @param visitCountCaliOnewDiseaseTotalItems
	 * @param visitorCountNewDiseaseCourseTicketsMaxTotalItems
	 * @param salesStaffDailySummarySecondNewRepeatRateTotalItems
	 * @param salesStaffDailySummarySecondMaleTotalItems
	 * @param salesStaffDailySummarySecondFemaleTotalItems
	 * @param salesStaffDailySummarySecondRepeatAgainRateTotalItems
	 * @param salesGoodsWorkDailySummaryDtoListTotalItems
	 * @param salesStaffDailySummarySecondTotalItems
	 * @param Hmma021M6Page
	 * @throws IOException
	 */
	private void createSalesDataSummaryExportFile(String tmpFolder,  List<SalesDataSummaryDto> salesDataSummaryItems,
			List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseTotalItems,
			List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseTotalItems,
			List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondNewRepeatRateTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatAgainRateTotalItems,
			List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListTotalItems,
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondTotalItems,
			final Hmma021M6Page page) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("営業日");
		ttmpLine.add("目標/月稼働日数");
		ttmpLine.add("自賠責を除いた1人あたりの総単価");
		ttmpLine.add("回数券購入単価");
		ttmpLine.add("売上目標当日");
		ttmpLine.add("売上目標延べ売上");
		ttmpLine.add("売上実績当日売上");
		ttmpLine.add("売上実績延べ売上");
		ttmpLine.add("達成率");
		ttmpLine.add("達成率 差");
		ttmpLine.add("回数券当日(新規)");
		ttmpLine.add("回数券延べ売上");
		ttmpLine.add("回数券当日(従来)");
		ttmpLine.add("回数券延べ売上");
		ttmpLine.add("回数券総延べ売上");
		ttmpLine.add("回数券（クレジット）当日(新規)");
		ttmpLine.add("回数券（クレジット）延べ売上");
		ttmpLine.add("回数券（クレジット）当日(従来)");
		ttmpLine.add("回数券（クレジット）延べ売上");
		ttmpLine.add("回数券（クレジット）総延べ売上");
		ttmpLine.add("回数券目標一日目標");
		ttmpLine.add("回数券目標一日達成率");
		ttmpLine.add("回数券目標延べ目標");
		ttmpLine.add("回数券目標延べ実績");
		ttmpLine.add("回数券目標延べ達成率");
		ttmpLine.add("回数券目標差");
		ttmpLine.add("窓口当日");
		ttmpLine.add("窓口延べ売上");
		ttmpLine.add("実費合計（現金）当日");
		ttmpLine.add("実費合計（現金）延べ売上");
		ttmpLine.add("初検料（現金）当日");
		ttmpLine.add("初検料（現金）延べ売上");
		ttmpLine.add("マッサージ（現金）当日");
		ttmpLine.add("マッサージ（現金）延べ売上");
		ttmpLine.add("MPF（現金）当日");
		ttmpLine.add("MPF（現金）延べ売上");
		ttmpLine.add("鍼灸（現金）当日");
		ttmpLine.add("鍼灸（現金）延べ売上");
		ttmpLine.add("円皮鍼当日");
		ttmpLine.add("円皮鍼延べ売上");
		ttmpLine.add("産後矯正（現金）当日");
		ttmpLine.add("産後矯正（現金）延べ売上");
		ttmpLine.add("マタニティー当日");
		ttmpLine.add("マタニティー延べ売上");
		ttmpLine.add("オスグット（現金）当日");
		ttmpLine.add("オスグット（現金）延べ売上");
		ttmpLine.add("楽トレ当日");
		ttmpLine.add("楽トレ延べ売上");
		ttmpLine.add("物販当日");
		ttmpLine.add("物販延べ売上");
		ttmpLine.add("アティーボハイソックス当日");
		ttmpLine.add("アティーボハイソックス延べ売上");
		ttmpLine.add("アティーボハイソックスクレジット");
		ttmpLine.add("ドレナージュスパッツ当日");
		ttmpLine.add("ドレナージュスパッツ延べ売上");
		ttmpLine.add("パンプ当日");
		ttmpLine.add("パンプ延べ売上");
		ttmpLine.add("その他（3つの商品以外）当日");
		ttmpLine.add("その他（3つの商品以外）延べ売上");
		ttmpLine.add("グラント以外当日");
		ttmpLine.add("グラント以外延べ売上");
		ttmpLine.add("枕当日");
		ttmpLine.add("枕延べ売上");
		ttmpLine.add("レセ数（保険・実費）");
		ttmpLine.add("レセ数（自賠責）");
		ttmpLine.add("計");
		ttmpLine.add("総患者当日");
		ttmpLine.add("総患者合計");
		ttmpLine.add("総患者平均");
		ttmpLine.add("新患内訳AM");
		ttmpLine.add("新患内訳PM");
		ttmpLine.add("新患当日");
		ttmpLine.add("新患合計");
		ttmpLine.add("再患当日");
		ttmpLine.add("再患合計");

		ttmpLine.add("回数券購入者当日");
		ttmpLine.add("回数券購入者延べ");

		// 保険来院経路 来店動機
		if (salesDataSummaryItems != null) {
			for (RaitenDoukiDailySummaryDto rdmsDto : page.visitCountNewDiseaseNameItems) {
				ttmpLine.add(rdmsDto.getItemName());
			}
		}
		ttmpLine.add("合計");

		ttmpLine.add("来院数当日");
		ttmpLine.add("来院数合計");
		ttmpLine.add("来院数平均");
		ttmpLine.add("新患当日");
		ttmpLine.add("新患合計");
		ttmpLine.add("再患当日");
		ttmpLine.add("再患合計");

		// 自賠責来院経路 来店動機
		if (visitCountCaliOnewDiseaseTotalItems != null) {
			for (RaitenDoukiDailySummaryDto rdmsOnewDto : page.visitCountCaliOnewDiseaseNameItems) {
				ttmpLine.add(rdmsOnewDto.getItemName());

			}
		}
		ttmpLine.add("合計");

		ttmpLine.add("院内回数券購入率");
		ttmpLine.add("院内回数券ＭＡＸ購入率");
		// 担当者名 院内回数券ＭＡＸ購入率
		if (salesDataSummaryItems != null) {
			for (SalesStaffDailySummarySecondDto ssdssDto : page.visitorCountNewDiseaseCourseTicketsMaxNameItems) {
				ttmpLine.add(ssdssDto.getHaUserName());
			}
		}
		ttmpLine.add("新規２回目リピート率");
		// 担当別 新規２回目リピート率（院）
		if (salesDataSummaryItems != null) {
			for (SalesStaffDailySummarySecondDto ssdssDto : page.salesStaffDailySummarySecondNewRepeatRateNameItems) {
				ttmpLine.add(ssdssDto.getHaUserName());
			}
		}

		ttmpLine.add("男性比率(院)");
		ttmpLine.add("女性比率(院)");
		// 担当別 男性比率
		if (salesDataSummaryItems != null) {
			for (SalesStaffDailySummarySecondDto ssdssDto : page.salesStaffDailySummarySecondMaleNameItems) {
				ttmpLine.add(ssdssDto.getHaUserName());
			}
		}

		// 担当別 女性比率
		if (salesDataSummaryItems != null) {
			for (SalesStaffDailySummarySecondDto ssdssDto : page.salesStaffDailySummarySecondFemaleNameItems) {
				ttmpLine.add(ssdssDto.getHaUserName());
			}
		}
		ttmpLine.add("再患２回目リピート率");
		// 担当別 再患２回目リピート率
		if (salesDataSummaryItems != null) {
			for (SalesStaffDailySummarySecondDto ssdssDto : page.salesStaffDailySummarySecondRepeatAgainRateNameItems) {
				ttmpLine.add(ssdssDto.getHaUserName());
			}
		}

		// 業務商品 日別業務商品集計
		if (salesDataSummaryItems != null) {
			for (SalesGoodsWorkDailySummaryDto sgwdsDto : page.salesGoodsWorkDailySummaryDtoListNameItems) {
				ttmpLine.add(sgwdsDto.getGoodsWorkName());
			}
		}

		// 治療時間 担当別治療時間
		if (salesDataSummaryItems != null) {
			for (SalesStaffDailySummarySecondDto ssdssDto : page.salesStaffDailySummarySecondNameItems) {
				ttmpLine.add(ssdssDto.getHaUserName());
			}
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesDataSummaryDto sdsListDto :  salesDataSummaryItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			// 営業日
			tmpLine.add(String.valueOf(sdsListDto.getOpenDate()));

			// 目標/9月稼働日数29.5日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOperatingDayAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 自賠責を除いた1人あたりの総単価
			if(!sdsListDto.isHolidayFlg()) {
				BigDecimal cailOtherAllFecundity = sdsListDto.getCailOtherAllFecundity();
				tmpLine.add(String.valueOf(cailOtherAllFecundity.setScale(0, BigDecimal.ROUND_HALF_UP)));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 回数券購入単価
			if(!sdsListDto.isHolidayFlg()) {
				BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets = sdsListDto.getUnitPriceCaliOtherNewDiseaseCourseTickets();
				tmpLine.add(String.valueOf(unitPriceCaliOtherNewDiseaseCourseTickets.setScale(0, BigDecimal.ROUND_HALF_UP)));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 売上目標 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getTenpoObjectsProceeds()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 売上目標 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getTenpoObjectsProceedsAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 売上実績 当日売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getTenpoTotalSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 売上実績 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getTenpoTotalSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 達成率
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAchievementRate()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 差
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAchievementRateDifference()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 当日(新規)
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 当日(従来)
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountCourseTicketsCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountRepeatedCourseTicketsCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 総延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getCourseTicketsCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 回数券(クレジット) -----
			// 当日(新規)
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCredit()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCreditAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 当日(従来)
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountCourseTicketsCredit()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountRepeatedCourseTicketsCreditAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 総延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getCourseTicketsCreditAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 回数券目標 -----
			// 一日目標
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getObjectsProceedsCourseTickets()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 一日達成率
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAchievementRateCourseTickets()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ目標
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getObjectsProceedsCourseTicketsAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ実績
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getCourseTicketsAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ達成率
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAchievementRateCourseTicketsAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 差
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAchievementRateCourseTicketsDifference()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 窓口 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountInsurance()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountInsuranceAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 実費合計（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getTotalActualExpensesCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getTotalActualExpensesCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 初検料（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesAmountCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- マッサージ（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getMassageCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getMassageCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- MPF（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getMpfCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getMpfCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 鍼灸（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAcupunctureMoxibustionCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAcupunctureMoxibustionCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 円皮鍼 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getCircularSkinAcupuncture()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getCircularSkinAcupunctureAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 産後矯正（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getPostpartumCorrectionCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getPostpartumCorrectionCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- マタニティー -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getMaternitySales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getMaternitySalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- オスグット（現金） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOsgutSalesCash()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOsgutSalesCashAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 楽トレ -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getRakuTrainSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getRakuTrainSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 物販 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getStoreSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getStoreSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- アティーボハイソックス -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAtiboHighSocksSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAtiboHighSocksSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// クレジット
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getAtiboHighSocksCredit()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- ドレナージュスパッツ -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getDrainageSpatsSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getDrainageSpatsSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- パンプ -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getPumpSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getPumpSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- その他（3つの商品以外） -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOtherNotThreeSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOtherNotThreeSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- グラント以外 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOtherGrantSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getOtherGrantSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 枕 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getPillowSales()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ売上
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getPillowSalesAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 患者内訳数 -----
			// レセ数（保険・実費）
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliOtherNewDisease()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// レセ数（自賠責）
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliNewDisease()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 総患者数 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSalesDailyVisitorCountUnique()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountUniqueTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 平均
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountUniqueAverage()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 新患内訳 -----
			// 新患AM
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseaseAm()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 新患PM
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseasePm()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 新患 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDisease()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseaseTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 再患 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountRepeatedAgain()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountRepeatedAgainTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 回数券購入者 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseaseCourseTickets()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 延べ
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseaseCourseTicketsAccumulation()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 保険来院経路 -----
			// 保険来院経路 日別来店動機リスト
			if (sdsListDto.getVisitCountNewDiseaseItems().size() != 0) {
				for(RaitenDoukiDailySummaryDto visitCountNewDiseaseDto : sdsListDto.getVisitCountNewDiseaseItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(visitCountNewDiseaseDto.getVisitCountCaliOther()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitCountNewDiseaseTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 交通事故・労災患者数 -----
			// 来院数当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccident()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 来院数合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccidentTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 来院数平均
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccidentAverage()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 新患 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccidentNewDisease()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccidentNewDiseaseTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 再患 -----
			// 当日
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccidentRepeatedAgain()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountCaliWorkersAccidentRepeatedAgainTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 自賠責来院経路 -----
			// 自賠責来院経路 日別来店動機リスト
			if(sdsListDto.getVisitCountCaliOnewDiseaseItems().size() != 0) {
				for(RaitenDoukiDailySummaryDto visitCountCaliOnewDiseaseDto : sdsListDto.getVisitCountCaliOnewDiseaseItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(visitCountCaliOnewDiseaseDto.getVisitCountCali()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// 合計
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitCountCaliOnewDiseaseTotal()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// ----- 院内回数券購入率 -----
			// 院内回数券購入率
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseaseCourseTicketsRate()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 院内回数券ＭＡＸ購入率
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getVisitorCountNewDiseaseCourseTicketsMaxRate()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 担当別 院内回数券ＭＡＸ購入率
			if(sdsListDto.getVisitorCountNewDiseaseCourseTicketsMaxItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : sdsListDto.getVisitorCountNewDiseaseCourseTicketsMaxItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getVisitorCountNewDiseaseCourseTicketsMaxRate_Tantou()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// ----- 新規２回目リピート率（院） -----
			// 新規２回目リピート率（院）
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getNewSecondRepeatRate_Hospital()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 担当別 新規２回目リピート率（院）リスト
			if(sdsListDto.getSalesStaffDailySummarySecondRepeatRateItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : sdsListDto.getSalesStaffDailySummarySecondRepeatRateItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getNewSecondRepeatRate_Tantou()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// 日別 男性比率(院)
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getDailyVisitorCountMale_rate()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 日別 女性比率(院)
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getDailyVisitorCountFemale_rate()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 担当別 男性比率リスト
			if(sdsListDto.getSalesStaffDailySummarySecondMaleItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : sdsListDto.getSalesStaffDailySummarySecondMaleItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getVisitorCountMaleRate()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// 担当別 女性比率リスト
			if(sdsListDto.getSalesStaffDailySummarySecondFemaleItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : sdsListDto.getSalesStaffDailySummarySecondFemaleItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getVisitorCountFemaleRate()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// ----- 再患２回目リピート率（院） -----
			// 再患２回目リピート率（院）
			if(!sdsListDto.isHolidayFlg()) {
				tmpLine.add(String.valueOf(sdsListDto.getSecondCountRepeatedAgainRate_Hospital()));
			} else {
				tmpLine.add(String.valueOf(""));
			}

			// 担当別 再患２回目リピート率（院）リスト
			if(sdsListDto.getSalesStaffDailySummarySecondRepeatRateItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : sdsListDto.getSalesStaffDailySummarySecondRepeatRateItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getSecondRepeatRate_Tantou()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// ----- 業務商品 -----
			// 業務商品 日別業務商品集計リスト
			if(sdsListDto.getSalesGoodsWorkDailySummaryDtoListItems().size() != 0) {
				for(SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto : sdsListDto.getSalesGoodsWorkDailySummaryDtoListItems()){
					if(salesGoodsWorkDailySummaryDto.isHeadCountFlag()){
						if(!sdsListDto.isHolidayFlg()) {
							tmpLine.add(String.valueOf(salesGoodsWorkDailySummaryDto.getHeadCount()));
						} else {
							tmpLine.add(String.valueOf(""));
						}
					} else {
						if(!sdsListDto.isHolidayFlg()) {
							tmpLine.add(String.valueOf(salesGoodsWorkDailySummaryDto.getGoodsOutCnt()));
						} else {
							tmpLine.add(String.valueOf(""));
						}
					}
				}
			}

			// ----- 治療時間 -----
			// 治療時間 担当別治療時間リスト
			if(sdsListDto.getSalesStaffDailySummarySecondItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto SalesStaffDailySummarySecondDto : sdsListDto.getSalesStaffDailySummarySecondItems()){
					if(!sdsListDto.isHolidayFlg()) {
						tmpLine.add(String.valueOf(SalesStaffDailySummarySecondDto.getTreatmentTime()));
					} else {
						tmpLine.add(String.valueOf(""));
					}
				}
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		tmpLine = new ArrayList<String>();	//1行
		tmpLine.add("合計");


		// 目標/9月稼働日数29.5日
		tmpLine.add(String.valueOf(""));
		// 自賠責を除いた1人あたりの総単価
		tmpLine.add(String.valueOf(page.cailOtherAllFecundityTotal.setScale(0, BigDecimal.ROUND_HALF_UP)));
		// 回数券購入単価
		tmpLine.add(String.valueOf(page.unitPriceCaliOtherNewDiseaseCourseTicketsTotal.setScale(0, BigDecimal.ROUND_HALF_UP)));
		// 売上目標 当日
		tmpLine.add(String.valueOf(page.tenpoObjectsProceedsTotal));
		// 売上目標 延べ売上
		tmpLine.add(String.valueOf(page.tenpoObjectsProceedsAccumulationTotal));
		// 売上実績 当日売上
		tmpLine.add(String.valueOf(page.tenpoTotalSalesTotal));
		// 売上実績 延べ売上
		tmpLine.add(String.valueOf(page.tenpoTotalSalesAccumulationTotal));
		// 達成率
		tmpLine.add(String.valueOf(page.achievementRateTotal));
		// 差
		tmpLine.add(String.valueOf(page.achievementRateDifferenceTotal));
		// 当日(新規)
		tmpLine.add(String.valueOf(page.salesAmountNewDiseaseCourseTicketsCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.salesAmountNewDiseaseCourseTicketsCashAccumulationTotal));
		// 当日(従来)
		tmpLine.add(String.valueOf(page.salesAmountCourseTicketsCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.salesAmountRepeatedCourseTicketsCashAccumulationTotal));
		// 総延べ売上
		tmpLine.add(String.valueOf(page.courseTicketsCashAccumulationTotal));
		// ----- 回数券(クレジット) -----
		// 当日(新規)
		tmpLine.add(String.valueOf(page.salesAmountNewDiseaseCourseTicketsCreditTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.salesAmountNewDiseaseCourseTicketsCreditAccumulationTotal));
		// 当日(従来)
		tmpLine.add(String.valueOf(page.salesAmountRepeatedCourseTicketsCreditTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.salesAmountRepeatedCourseTicketsCreditAccumulationTotal));
		// 総延べ売上
		tmpLine.add(String.valueOf(page.courseTicketsCreditAccumulationTotal));

		// ----- 回数券目標 -----
		// 一日目標
		tmpLine.add(String.valueOf(page.objectsProceedsCourseTicketsTotal));
		// 一日達成率
		tmpLine.add(String.valueOf(page.achievementRateCourseTicketsTotal));
		// 延べ目標
		tmpLine.add(String.valueOf(page.objectsProceedsCourseTicketsAccumulationTotal));
		// 延べ実績
		tmpLine.add(String.valueOf(page.courseTicketsAccumulationTotal));
		// 延べ達成率
		tmpLine.add(String.valueOf(page.achievementRateCourseTicketsAccumulationTotal));
		// 差
		tmpLine.add(String.valueOf(page.achievementRateCourseTicketsDifferenceTotal));
		// ----- 窓口 -----
		// 当日
		tmpLine.add(String.valueOf(page.salesAmountInsuranceTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.salesAmountInsuranceAccumulationTotal));
		// ----- 実費合計（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.totalActualExpensesCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.totalActualExpensesCashAccumulationTotal));
		// ----- 初検料（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.salesAmountCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.salesAmountCashAccumulationTotal));
		// ----- マッサージ（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.massageCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.massageCashAccumulationTotal));
		// ----- MPF（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.mpfCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.mpfCashAccumulationTotal));
		// ----- 鍼灸（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.acupunctureMoxibustionCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.acupunctureMoxibustionCashAccumulationTotal));
		// ----- 円皮鍼 -----
		// 当日
		tmpLine.add(String.valueOf(page.circularSkinAcupunctureTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.circularSkinAcupunctureAccumulationTotal));
		// ----- 産後矯正（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.postpartumCorrectionCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.postpartumCorrectionCashAccumulationTotal));
		// ----- マタニティー -----
		// 当日
		tmpLine.add(String.valueOf(page.maternitySalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.maternitySalesAccumulationTotal));
		// ----- オスグット（現金） -----
		// 当日
		tmpLine.add(String.valueOf(page.osgutSalesCashTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.osgutSalesCashAccumulationTotal));
		// ----- 楽トレ -----
		// 当日
		tmpLine.add(String.valueOf(page.rakuTrainSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.rakuTrainSalesAccumulationTotal));
		// ----- 物販 -----
		// 当日
		tmpLine.add(String.valueOf(page.storeSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.storeSalesAccumulationTotal));
		// ----- アティーボハイソックス -----
		// 当日
		tmpLine.add(String.valueOf(page.atiboHighSocksSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.atiboHighSocksSalesAccumulationTotal));
		// クレジット
		tmpLine.add(String.valueOf(page.atiboHighSocksCreditTotal));
		// ----- ドレナージュスパッツ -----
		// 当日
		tmpLine.add(String.valueOf(page.drainageSpatsSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.drainageSpatsSalesAccumulationTotal));
		// ----- パンプ -----
		// 当日
		tmpLine.add(String.valueOf(page.pumpSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.pumpSalesAccumulationTotal));
		// ----- その他（3つの商品以外） -----
		// 当日
		tmpLine.add(String.valueOf(page.otherNotThreeSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.otherNotThreeSalesAccumulationTotal));
		// ----- グラント以外 -----
		// 当日
		tmpLine.add(String.valueOf(page.otherGrantSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.otherGrantSalesAccumulationTotal));
		// ----- 枕 -----
		// 当日
		tmpLine.add(String.valueOf(page.pillowSalesTotal));
		// 延べ売上
		tmpLine.add(String.valueOf(page.pillowSalesAccumulationTotal));
		// ----- 患者内訳数 -----
		// レセ数（保険・実費）
		tmpLine.add(String.valueOf(page.visitorCountCaliOtherNewDiseaseTotal));
		// レセ数（自賠責）
		tmpLine.add(String.valueOf(page.totalVisitorCountCaliNewDisease));
		// 計
		tmpLine.add(String.valueOf(page.totalVisitorCountCaliTotal));
		// ----- 総患者数 -----
		// 当日
		tmpLine.add(String.valueOf(page.visitorCountUniqueAllTotal));
		// 合計
		tmpLine.add(String.valueOf(page.visitorCountUniqueTotal_Total));
		// 平均
		tmpLine.add(String.valueOf(page.visitorCountUniqueAverageTotal));
		// ----- 新患内訳 -----
		// 新患AM
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseAmTotal));
		// 新患PM
		tmpLine.add(String.valueOf(page.visitorCountNewDiseasePmTotal));
		// ----- 新患 -----
		// 当日
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseAllTotal));
		// 合計
		tmpLine.add(String.valueOf(page.totalisitorCountNewDiseaseTotal_Total));
		// ----- 再患 -----
		// 当日
		tmpLine.add(String.valueOf(page.visitorCountRepeatedAgainAllTotal));
		// 合計
		tmpLine.add(String.valueOf(page.visitorCountRepeatedAgainTotal_Total));
		// ----- 回数券購入者 -----
		// 当日
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseCourseTicketsTotal));
		// 延べ
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseCourseTicketsAccumulationTotal));
		// ----- 保険来院経路 -----
		// 保険来院経路 日別来店動機リスト
		if (page.visitCountNewDiseaseTotalItems.size() != 0) {
			for(RaitenDoukiDailySummaryDto visitCountNewDiseaseDto : page.visitCountNewDiseaseTotalItems){
				tmpLine.add(String.valueOf(visitCountNewDiseaseDto.getValues()));
			}
		}
		// 合計
		tmpLine.add(String.valueOf(page.visitCountNewDiseaseTotal_Total));
		// ----- 交通事故・労災患者数 -----
		// 来院数当日
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentAllTotal));
		// 来院数合計
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentTotal_Total));
		// 来院数平均
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentAverageTotal));
		// ----- 新患 -----
		// 当日
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentNewDiseaseAllTotal));
		// 合計
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentNewDiseaseTotal_Total));
		// ----- 再患 -----
		// 当日
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentRepeatedAgainAllTotal));
		// 合計
		tmpLine.add(String.valueOf(page.visitorCountCaliWorkersAccidentRepeatedAgainTotal_Total));
		// ----- 自賠責来院経路 -----
		// 自賠責来院経路 日別来店動機リスト
		if(page.visitCountCaliOnewDiseaseTotalItems.size() != 0) {
			for(RaitenDoukiDailySummaryDto visitCountCaliOnewDiseaseDto : page.visitCountCaliOnewDiseaseTotalItems){
				tmpLine.add(String.valueOf(visitCountCaliOnewDiseaseDto.getValues2()));
			}
		}
		// 合計
		tmpLine.add(String.valueOf(page.visitCountCaliOnewDiseaseTotal_Total));
		// ----- 院内回数券購入率 -----
		// 院内回数券購入率
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseCourseTicketsRateTotal));
		// 院内回数券ＭＡＸ購入率
		tmpLine.add(String.valueOf(page.visitorCountNewDiseaseCourseTicketsMaxRateTotal));
		// 担当別 院内回数券ＭＡＸ購入率
		if(page.visitorCountNewDiseaseCourseTicketsMaxTotalItems.size() != 0) {
			for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : page.visitorCountNewDiseaseCourseTicketsMaxTotalItems){
				tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getMaxValues()));
			}
		}
		// ----- 新規２回目リピート率（院） -----
		// 新規２回目リピート率（院）
		tmpLine.add(String.valueOf(page.newSecondRepeatRate_HospitalTotal));
		// 担当別 新規２回目リピート率（院）リスト
		if(page.salesStaffDailySummarySecondNewRepeatRateTotalItems.size() != 0) {
			for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : page.salesStaffDailySummarySecondNewRepeatRateTotalItems){
				tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getRepeatValues()));
			}
		}

		// 日別 男性比率(院)
		tmpLine.add(String.valueOf(page.dailyVisitorCountMaleTotal));
		// 日別 女性比率(院)
		tmpLine.add(String.valueOf(page.dailyVisitorCountFemaleTotal));
		// 担当別 男性比率リスト
		if(page.salesStaffDailySummarySecondMaleTotalItems.size() != 0) {
			for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : page.salesStaffDailySummarySecondMaleTotalItems){
				tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getMaleValues()));
			}
		}
		// 担当別 女性比率リスト
		if(page.salesStaffDailySummarySecondFemaleTotalItems.size() != 0) {
			for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : page.salesStaffDailySummarySecondFemaleTotalItems){
				tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getFemaleValues()));			}
		}

		// ----- 再患２回目リピート率（院） -----
		// 再患２回目リピート率（院）
		tmpLine.add(String.valueOf(page.secondCountRepeatedAgainRate_HospitalTotal));
		// 担当別 再患２回目リピート率（院）リスト
		if(page.salesStaffDailySummarySecondRepeatAgainRateTotalItems.size() != 0) {
			for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto : page.salesStaffDailySummarySecondRepeatAgainRateTotalItems){
				tmpLine.add(String.valueOf(salesStaffDailySummarySecondDto.getRepeatAgainValues()));
			}
		}
		// ----- 業務商品 -----
		// 業務商品 日別業務商品集計リスト
		if(page.salesGoodsWorkDailySummaryDtoListTotalItems.size() != 0) {
			for(SalesGoodsWorkDailySummaryDto SalesGoodsWorkDailySummaryDto : page.salesGoodsWorkDailySummaryDtoListTotalItems){
				tmpLine.add(String.valueOf(SalesGoodsWorkDailySummaryDto.getGoodsOutCntValues()));
			}
		}
		// ----- 治療時間 -----
		// 治療時間 担当別治療時間リスト
		if(page.salesStaffDailySummarySecondTotalItems.size() != 0) {
			for(SalesStaffDailySummarySecondDto SalesStaffDailySummarySecondDto : page.salesStaffDailySummarySecondTotalItems){
				tmpLine.add(String.valueOf(SalesStaffDailySummarySecondDto.getTreatmentTimeValues()));
			}
		}

		// CSV出力
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	// ----- 客数集計 -----
	/**
	 * 総来店客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastTotalVisitorCount;

	/**
	 * 売上客数(社販含まず)(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastSalesVisitorCount;

	/**
	 * 指名客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastNominateCount;
	/**
	 * 指名客数(比率)
	 */
	@PageScope
	public Float pastNominateCountRate;
	/**
	 * 指名客数(比率) 表示用
	 */
	@PageScope
	public String pastNominateCountRateDsp;

	/**
	 * フリー客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastFreeCount;

	/**
	 * フリー客数(比率)
	 */
	@PageScope
	public Float pastFreeCountRate;
	/**
	 * フリー客数(比率) 表示用
	 */
	@PageScope
	public String pastFreeCountRateDsp;

	/**
	 * 女性客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastFemaleCount;
	/**
	 * 女性客数(比率)
	 */
	@PageScope
	public Float pastFemaleCountRate;
	/**
	 * 女性客数(比率) 表示用
	 */
	@PageScope
	public String pastFemaleCountRateDsp;

	/**
	 * 男性客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastMaleCount;
	/**
	 * 男性客数(比率)
	 */
	@PageScope
	public Float pastMaleCountRate;
	/**
	 * 男性客数(比率) 表示用
	 */
	@PageScope
	public String pastMaleCountRateDsp;

	/**
	 * 不明客数(客数)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pastOtherCount;
	/**
	 * 不明客数(比率)
	 */
	@PageScope
	public Float pastOtherCountRate;
	/**
	 * 不明客数(比率) 表示用
	 */
	@PageScope
	public String pastOtherCountRateDsp;

	/**
	 * 客数集計情報設定
	 * @param companyCd
	 * @param officeCd
	 */
	protected void setCustomerCount(Integer companyCd, Integer officeCd, Map<String, Object> map, Hmma21CommonLogic hmma21CommonLogic) {
		// 総来店客数(客数)
		this.pastTotalVisitorCount = Long.parseLong(String.valueOf(map.get("totalvisitorcount")));

		// 売上客数(客数)
		this.pastSalesVisitorCount = Long.parseLong(String.valueOf(map.get("salesvisitorcount")));
		// 指名客数(客数)
		this.pastNominateCount =  Long.parseLong(String.valueOf(map.get("nominatecount")));
		// フリー客数(客数)
		this.pastFreeCount = this.pastSalesVisitorCount - this.pastNominateCount;

		// 女性客数(客数)
		this.pastFemaleCount = Long.parseLong(String.valueOf(map.get("womancount")));
		// 男性客数(客数)
		this.pastMaleCount = Long.parseLong(String.valueOf(map.get("mancount")));
		// 不明客数(客数)
		this.pastOtherCount = Long.parseLong(String.valueOf(map.get("othermancount")));

		// 指名客数(比率) 初期化
		this.pastNominateCountRate = 0f;
		// フリー客数(比率) 初期化
		this.pastFreeCountRate = 0f;

		// 女性客数(比率) 初期化
		this.pastFemaleCountRate = 0f;
		// 男性客数(比率) 初期化
		this.pastMaleCountRate = 0f;
		// 不明客数(比率) 初期化
		this.pastOtherCountRate = 0f;

		// 売上客数0判定(0除算回避用フラグ)
		boolean isNotZeroSalesVisitorCount = (null != this.pastSalesVisitorCount && 0 != this.pastSalesVisitorCount);

		if (isNotZeroSalesVisitorCount) {
			// 指名客数(比率)
			this.pastNominateCountRate = (float) this.pastNominateCount /
					(float) this.pastSalesVisitorCount * 100;
			// フリー客数(比率)
			this.pastFreeCountRate = (float) this.pastFreeCount /
					(float) this.pastSalesVisitorCount * 100;

			// 女性客数(比率)
			this.pastFemaleCountRate = (float) this.pastFemaleCount /
					(float) this.pastSalesVisitorCount * 100;
			// 男性客数(比率)
			this.pastMaleCountRate = (float) this.pastMaleCount /
					(float) this.pastSalesVisitorCount * 100;
			// 不明客数(比率)
			this.pastOtherCountRate = (float) this.pastOtherCount /
					(float) this.pastSalesVisitorCount * 100;
		}
		// 指名客数(比率) 表示用
		this.pastNominateCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(this.pastNominateCountRate);
		// フリー客数(比率) 表示用
		this.pastFreeCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(this.pastFreeCountRate);

		// 女性客数(比率) 表示用
		this.pastFemaleCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(this.pastFemaleCountRate);
		// 男性客数(比率) 表示用
		this.pastMaleCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(this.pastMaleCountRate);
		// 不明客数(比率) 表示用
		this.pastOtherCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(this.pastOtherCountRate);

		// PDF出力用オブジェクトの設定
		// 総来店客数
		this.salesReportDataTantouDto.setPastTotalVisitorCount(this.pastTotalVisitorCount);
		// 売上客
		this.salesReportDataTantouDto.setPastSalesVisitorCount(this.pastSalesVisitorCount);
		// 指名客
		this.salesReportDataTantouDto.setPastNominateCount(this.pastNominateCount);
		this.salesReportDataTantouDto.setPastNominateCountRate(this.pastNominateCountRate);
		this.salesReportDataTantouDto.setPastNominateCountRateDsp(this.pastNominateCountRateDsp);
		// フリー客
		this.salesReportDataTantouDto.setPastFreeCount(this.pastFreeCount);
		this.salesReportDataTantouDto.setPastFreeCountRate(this.pastFreeCountRate);
		this.salesReportDataTantouDto.setPastFreeCountRateDsp(this.pastFreeCountRateDsp);
		// 女性客
		this.salesReportDataTantouDto.setPastFemaleCount(this.pastFemaleCount);
		this.salesReportDataTantouDto.setPastFemaleCountRate(this.pastFemaleCountRate);
		this.salesReportDataTantouDto.setPastFemaleCountRateDsp(this.pastFemaleCountRateDsp);
		// 男性客
		this.salesReportDataTantouDto.setPastMaleCount(this.pastMaleCount);
		this.salesReportDataTantouDto.setPastMaleCountRate(this.pastMaleCountRate);
		this.salesReportDataTantouDto.setPastMaleCountRateDsp(this.pastMaleCountRateDsp);
		// 性別不明客
		this.salesReportDataTantouDto.setPastOtherCount(this.pastOtherCount);
		this.salesReportDataTantouDto.setPastOtherCountRate(this.pastOtherCountRate);
		this.salesReportDataTantouDto.setPastOtherCountRateDsp(this.pastOtherCountRateDsp);
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @throws ParseException
	 *
	 */
	protected void dateRangeValidation(final Timestamp startDate, final Timestamp endDate) throws ParseException {
		// 開始日入力チェック
		if (startDate == null) {
			throw new SRuntimeException("Eapp1214");
		}

		// 終了日入力チェック
		if (endDate == null) {
			throw new SRuntimeException("Eapp1215");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr(startDate, "yyyyMMdd");
		final long staLong = Long.valueOf(staStr);
		final String endStr = GrDate.timestampToStr(endDate, "yyyyMMdd");
		final long endLong = Long.valueOf(endStr);
		if (staLong > endLong) {
			throw new SRuntimeException("Iapp1215");
		}

//		// 終了日に当日又は未来日が入力された場合はエラー
//		final String nowtimeStr = GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyyMMdd");
//		final long nowtimeLong = Long.valueOf(nowtimeStr);
//		if (endLong > nowtimeLong) {
//			throw new SRuntimeException("Iapp1220");
//		}

		// param_mastのデータ検索
		String limitDaysStr = this.hmCommonLogic.getStrParam( null, null, "output.range.limit.days");
//		int limitDays = 31; // Defaultでは最大31日
		int limitDays = null == limitDaysStr ? 0 : Integer.parseInt(limitDaysStr); // Defaultでは最大365日

		// 抽出範囲にうるう年が存在する場合、1日プラスする
		limitDays += GrDate.getCntFebruary29(GrDate.timestampToDate(startDate), GrDate.timestampToDate(endDate));

//		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021C2.report.limit.days");
//		if (null != daysValue) {
//			limitDays = Integer.parseInt(daysValue);
//		}

		if (limitDays > 0) {
			// 開始日付から出力期間の限界の日付を取得
			final Calendar staCal = Calendar.getInstance();
			staCal.setTime(startDate);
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
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始年月
	 * @param 期間終了年月
	 *
	 */
	protected void monthRangeValidation(final Timestamp startMonth, final Timestamp endMonth) {
		// 開始年月入力チェック
		if (startMonth == null) {
			throw new SRuntimeException("Eapp1217");
		}

		// 終了年月入力チェック
		if (endMonth == null) {
			throw new SRuntimeException("Eapp1218");
		}

		// 開始年月が終了年月より未来月の場合は入力エラー
		final String staStr = GrDate.timestampToStr(startMonth, "yyyyMM");
		final long staLong = Long.valueOf(staStr);
		final String endStr = GrDate.timestampToStr(endMonth, "yyyyMM");
		final long endLong = Long.valueOf(endStr);
		if (staLong > endLong) {
			throw new SRuntimeException("Iapp1229");
		}

//		// 終了年月に当月又は未来月が入力された場合はエラー
//		final String nowtimeStr = GrDate.timestampToStr(GrDate.addMonthTs(GrDate.getSysTimestamp(), -1), "yyyyMM");
//		final long nowtimeLong = Long.valueOf(nowtimeStr);
//		if (endLong > nowtimeLong) {
//			throw new SRuntimeException("Iapp1230");
//		}

		// param_mastのデータ検索
		String limitMonthsStr = this.hmCommonLogic.getStrParam( null, null, "output.range.limit.months");
//		int limitDays = 31; // Defaultでは最大31日
		int limitMonths = null == limitMonthsStr ? 0 : Integer.parseInt(limitMonthsStr); // Defaultでは最大12ヶ月

//		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021C2.report.limit.days");
//		if (null != daysValue) {
//			limitDays = Integer.parseInt(daysValue);
//		}

		if (limitMonths > 0) {
			// 開始日付から出力期間の限界の日付を取得
			final Calendar staCal = Calendar.getInstance();
			staCal.setTime(startMonth);
			staCal.add(Calendar.MONTH, limitMonths);
			java.util.Date limitDate = staCal.getTime();
			String limitMonthStr = GrDate.dateToStr(limitDate, "yyyyMM");
			long limitMonthLong = Long.valueOf(limitMonthStr);
			// 出力最大期間を超過している場合は入力エラー
			if (limitMonthLong <= endLong) {
				final List<Integer> li = new ArrayList<Integer>();
				li.add(limitMonths);
				throw new SRuntimeException("Iapp1236", li.toArray());
			}
		}
	}

	/**
	 * 担当月報 再来店率データ非表示
	 * @return 非表示:true、表示:false
	 */
	public boolean isRestartRateDisable() {

		String hmma021RestartRateDisable =
				this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_RESTART_RATE_DISABLE);

		return HmConst.HM_CUSTOMIZE_ON.equals(hmma021RestartRateDisable);

	}

	/**
	 * 割引集計表
	 * @return
	 */
	public Class<?> doHmma021N0() {
		return Hmma021N0Page.class;
	}
	
	
	/**
	 * progress bar ajax request for accounting details sales export to csv
	 * ※Ajax関数
	 * @throws IOException
	 */
	public KokyakuDataIoDto ajaxGetProgressSales() throws IOException{
		CompanyDto comDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransitionSalesDetails( this.getHansokuUserDto().getCompanyCd() );
		KokyakuDataIoDto kokyakuDataIoDto =
			new KokyakuDataIoDto(
					comDto.getKokyakuExportStatusName(),
					comDto.getKokyakuExportResult(),
					comDto.isKokyakuExportExist(),
					comDto.getSalesExPercent(),
					comDto.getSalesExportDatetime()
					);
		return kokyakuDataIoDto;
	}	
}
