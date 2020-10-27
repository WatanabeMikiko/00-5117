/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesTechSellDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 技術・店販売上表 ページ
 * @author kakuta
 */
public class Hmma021B0Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 基準月
	 */
	@PageScope
	public String kijyuntuki;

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
	 * 技術・店販売上リスト
	 */
	@PageScope
	public List<SalesTechSellDto> salesTechSellItems;

	/**
	 * 技術・店販売上合計
	 */
	@PageScope
	public SalesTechSellDto salesTechSellTotal;

	/**
	 * 日時
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date salOpenDate;

	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salHeadCount;

	/**
	 * 技術：金種別：現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCashSum1;

	/**
	 * 技術：金種別：クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCreditSum1;

	/**
	 * 技術：金種別：金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTicketSum1;

	/**
	 * 技術：金種別：ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salUsePointSum1;

	/**
	 * 技術：金種別：売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositReceivableSum1;

	/**
	 * 技術：金種別：全体
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTotalSum1;

	/**
	 * 店販：金種別：現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCashSum2;

	/**
	 * 店販：金種別：クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCreditSum2;

	/**
	 * 店販：金種別：金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTicketSum2;

	/**
	 * 店販：金種別：ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salUsePointSum2;

	/**
	 * 店販：金種別：売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositReceivableSum2;

	/**
	 * 店販：金種別：全体
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTotalSum2;

	/**
	 * 合計：金種別：現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCashSum3;

	/**
	 * 合計：金種別：クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCreditSum3;

	/**
	 * 合計：金種別：金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTicketSum3;

	/**
	 * 合計：金種別：ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salUsePointSum3;

	/**
	 * 合計：金種別：売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositReceivableSum3;

	/**
	 * 合計：金種別：全体
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTotalSum3;

	/**
	 * 客数累計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salHeadCountCumulative;
	/**
	 * 技術累計：金種別：現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCashSumCumulative1;
	/**
	 * 技術累計：金種別：クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCreditSumCumulative1;
	/**
	 * 技術累計：金種別：金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTicketSumCumulative1;
	/**
	 * 技術累計：金種別：売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositReceivableSumCumulative1;
	/**
	 * 技術累計：金種別：全体
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTotalSumCumulative1;
	/**
	 * 店販累計：金種別：現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCashSumCumulative2;
	/**
	 * 店販累計：金種別：クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCreditSumCumulative2;
	/**
	 * 店販累計：金種別：金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTicketSumCumulative2;
	/**
	 * 店販累計：金種別：売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositReceivableSumCumulative2;
	/**
	 * 店販累計：金種別：全体
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTotalSumCumulative2;
	/**
	 * 合計累計：金種別：現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCashSumCumulative3;
	/**
	 * 合計累計：金種別：クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositCreditSumCumulative3;
	/**
	 * 合計累計：金種別：金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTicketSumCumulative3;
	/**
	 * 合計累計：金種別：売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositReceivableSumCumulative3;
	/**
	 * 合計累計：金種別：全体
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDepositTotalSumCumulative3;

	/**
	 * 客数：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salHeadCountTotal;

	/**
	 * 技術：現金：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellCashTotal1;

	/**
	 * 技術：クレジット：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellCreditTotal1;

	/**
	 * 技術：金券：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellTicketTotal1;

	/**
	 * 技術：売掛金：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellReceivableTotal1;

	/**
	 * 技術：全体：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellTotal1;

	/**
	 * 店販：現金：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellCashTotal2;

	/**
	 * 店販：クレジット：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellCreditTotal2;

	/**
	 * 店販：金券：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellTicketTotal2;

	/**
	 * 店販：売掛金：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellReceivableTotal2;

	/**
	 * 店販：全体：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellTotal2;

	/**
	 * 合計：現金：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellCashTotal3;

	/**
	 * 合計：クレジット：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellCreditTotal3;

	/**
	 * 合計：金券：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellTicketTotal3;

	/**
	 * 合計：売掛金：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellReceivableTotal3;

	/**
	 * 合計：全体：合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salesTechSellTotal3;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * 出力開始年月日
	 * 　datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp startTs;
	/**
	 * 出力終了年月日
	 * 　datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp endTs;

	/**
	 * 開始日
	 */
	@PageScope
	public Date startDate;
	/**
	 * 終了日
	 */
	@PageScope
	public Date endDate;

	/**
	 * 日付選択した事を示すフラグ（日付表示切替用）
	 */
	@PageScope
	public boolean dateSelectedFlag;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021B0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021B0Logic hmma021B0Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//年リスト取得
		this.yearItems = this.hmma021B0Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender(){

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if(this.pdfPrintFlg)return null;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		if(this.startDate == null || this.endDate == null){
			this.startDate = GrDate.changeDate(this.year, this.month, 1);
			this.endDate = GrDate.changeDate(this.year, this.month, GrDate.getManthEnd(this.year, this.month));
			this.dateSelectedFlag = false;
		}else{
			this.dateSelectedFlag = true;
		}
		this.startTs = GrDate.dateToTimestamp(this.startDate);
		this.endTs = GrDate.dateToTimestamp(this.endDate);

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		if( this.month <= 9 ){
			this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		}else{
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}

		//技術・店販別売上明細取得
		this.salesTechSellItems = this.hmma021B0Logic.getSalesTechSellList(this.hansokuUserDto.getCompanyCd(), officeCd, this.startDate, this.endDate);

		this.hmma021B0Logic.setCumulative(this.salesTechSellItems);

		//技術・店販別売上合計取得
		this.salesTechSellTotal = this.hmma021B0Logic.getSalesTechSellTotal(this.hansokuUserDto.getCompanyCd(), officeCd, this.startDate, this.endDate);

		//客数：合計
		this.salHeadCountTotal = salesTechSellTotal.getSalHeadCount();
		//技術：現金：合計
		this.salesTechSellCashTotal1 = salesTechSellTotal.getSalesTechCashAll();
		//技術：クレジット：合計
		this.salesTechSellCreditTotal1 = salesTechSellTotal.getSalesTechCreditAll();
		//技術：金券：合計
		this.salesTechSellTicketTotal1 = salesTechSellTotal.getSalesTechTicketAll();
		//技術：売掛金：合計
		this.salesTechSellReceivableTotal1 = salesTechSellTotal.getSalesTechReceivableAll();
		//技術：全体：合計
		this.salesTechSellTotal1 = salesTechSellTotal.getSalesTechAll();
		//店販：現金：合計
		this.salesTechSellCashTotal2 = salesTechSellTotal.getSalesSellCashAll();
		//店販：クレジット：合計
		this.salesTechSellCreditTotal2 = salesTechSellTotal.getSalesSellCreditAll();
		//店販：金券：合計
		this.salesTechSellTicketTotal2 = salesTechSellTotal.getSalesSellTicketAll();
		//店販：売掛金：合計
		this.salesTechSellReceivableTotal2 = salesTechSellTotal.getSalesSellReceivableAll();
		//店販：全体：合計
		this.salesTechSellTotal2 = salesTechSellTotal.getSalesSellAll();
		//合計：現金：合計
		this.salesTechSellCashTotal3 = salesTechSellTotal.getSalesTotalCashAll();
		//合計：クレジット：合計
		this.salesTechSellCreditTotal3 = salesTechSellTotal.getSalesTotalCreditAll();
		//合計：金券：合計
		this.salesTechSellTicketTotal3 = salesTechSellTotal.getSalesTotalTicketAll();
		//合計：売掛金：合計
		this.salesTechSellReceivableTotal3 = salesTechSellTotal.getSalesTotalReceivableAll();
		//合計：全体：合計
		this.salesTechSellTotal3 = salesTechSellTotal.getSalesTotalAll();

		this.startDate = null;
		this.endDate = null;

		return null;
	}

	/**
	 * 店舗グループのリンク処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="year,month,schTenpoGroup,kijyunDate")
	public Class<?> doSelectTenpoGroup() {

		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"yyyy"));

		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"MM"));

		return Hmma02181Page.class;
	}

	/**
	 * 出力日指定
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doDateSelect() throws ParseException{

		this.analyzeValidation(this.startTs, this.endTs);

		this.startDate = GrDate.timestampToDate(this.startTs);
		this.endDate = GrDate.timestampToDate(this.endTs);

		return null;

	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * PDF印刷
	 * @author kakuta
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfデータ生成
		int table_width5[] = {20,20,20,20,20,20,20,20,20,20};

		String titleDate;
		if(this.dateSelectedFlag){
			titleDate = GrDate.dateToStr(this.salesTechSellItems.get(0).getSalOpenDate(), HmConst.FORMAT_YYYYMMDD) + "～" + GrDate.dateToStr(this.salesTechSellItems.get(this.salesTechSellItems.size() - 1).getSalOpenDate(), HmConst.FORMAT_YYYYMMDD);
		}else{
			titleDate = Integer.toString(this.year) + "年" + Integer.toString(this.month) + "月";
		}

		//タイトル用期間
		this.hmma021B0Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				this.tmpFolder,
				"技術・店販別売上集計日別一覧\n\n" + titleDate,
				this.salesTechSellItems,
				this.salesTechSellTotal,
				8,
				10,
				table_width5);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * エクスポート
	 * @author kakuta
	 *
	 * @return
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		this.hmma021B0Logic.createExportFile(this.tmpFolder, this.salesTechSellItems);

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

//		// 終了日に当日又は未来日が入力された場合はエラー
//		final String nowtimeStr = GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyyMMdd" );
//		final long nowtimeLong = Long.valueOf( nowtimeStr );
//		if( endLong > nowtimeLong ) {
//			throw new SRuntimeException( "Iapp1220" );
//		}

		// param_mastのデータ検索
		int limitDays = 31;		// Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021B0.report.limit.days");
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

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021B0Form'," + this.label + ",12)";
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
//		this.monthlySelected = true;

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
//		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return true;
//		}else{
//			return false;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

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

}
