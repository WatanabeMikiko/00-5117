/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.SalesTechSellDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 技術・店販売上表 ページ
 * @author kakuta
 */
public class Hmma021B1Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 会計期間リストのリスト
	 */
	@PageScope
	public List<List<AccountingPeriodDto>> accountingPeriodItemsItems;

	/**
	 * 会計期間リスト
	 */
	@PageScope
	public List<AccountingPeriodDto> accountingPeriodItems;

	/**
	 * 会計期間リストインデックス
	 */
	@PageScope
	public Integer accountingPeriodItemIndex;
	
	/**
	 * リスト番号
	 */
	@PageScope
	public Integer listNo;

	/**
	 * 会計期間(基準会計期間)
	 */
	@PageScope
	public Integer periodNo;

	/**
	 * 会計期間NO
	 */
	@PageScope
	public Integer apNo;

	/**
	 * 期
	 */
	@PageScope
	public Integer period;
	
	/**
	 * 会計期間リストインデックス
	 */
	@PageScope
	public Integer apItemIndex;

	/**
	 * Accounting Period List #
	 */
	@PageScope
	public Integer apListNo;

	/**
	 * 期首
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMM)
	public Date beginning;

	/**
	 * 期末
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMM)
	public Date ending;

	/**
	 * 会計期間リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 会計期間(基準会計期間)
	 */
	@SubapplicationScope
	@Required
	public Integer accountingPeriod;

	/**
	 * 内訳選択表示会計期間
	 */
	@PageScope
	public String selAccountingPeriodDsp;

	/**
	 * 内訳選択会計期間
	 */
	@PageScope
	public Integer selApNo;

	/**
	 * 会計月別リスト
	 */
	@PageScope
	public List<AnalyzeDataDto> saleMonthItems;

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
	public String monthly;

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

	/**
	 * 年間リスト選択した事を示すフラグ（年リスト）
	 */
	@PageScope
	public boolean monthlySelected;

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021B1";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021B1Logic hmma021B1Logic;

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
		this.accountingPeriodItemsItems = this.hmma021B1Logic.getAccountingPeriodFormList(this.hansokuUserDto.getCompanyCd());
		//初期会計期間取得(今期)
		if( null == this.accountingPeriod )this.accountingPeriod = this.hmma021B1Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd());

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		this.listNo = this.accountingPeriodItemsItems.size() - 1;
		this.accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() - 1;
		if (this.accountingPeriodItemIndex >= 0) {
			this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
					.getPeriod();
		}
//		// 出力期間初期値設定
//		Calendar cal = Calendar.getInstance();
//		cal.add(Calendar.MONTH, -1);
//		// 月末を設定
//		cal.set(Calendar.DATE, GrDate.getManthEnd(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1));
//
//		// 出力期間(TO)を設定
//		this.outputEndMonth = GrDate.calendarToTimestamp(cal);
//		// 1月を設定
//		cal.set(Calendar.MONTH, 1 - 1);
//		// 1日を設定
//		cal.set(Calendar.DATE, 1);
//		// 出力期間(FROM)を設定
//		this.outputStartMonth = GrDate.calendarToTimestamp(cal);
//		// 出力期間初期値設定
//		this.outputStartMonth = GrDate.getSysTimestamp();
//		this.outputEndMonth = GrDate.getSysTimestamp();

		// 出力ボタン押下状態初期化
		this.outputRangeSelected = false;
		setInitRage();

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

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		if (this.monthlySelected || !this.outputRangeSelected) {

			setInitRage();

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

			this.selAccountingPeriodDsp = this.hmma021B1Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(), this.accountingPeriod);

			//技術・店販別売上明細取得
			this.salesTechSellItems = this.hmma021B1Logic.getSalesTechSellList(this.hansokuUserDto.getCompanyCd(), officeCd, this.accountingPeriod);

			this.hmma021B1Logic.setCumulative(this.salesTechSellItems);

			//技術・店販別売上合計取得
			this.salesTechSellTotal = this.hmma021B1Logic.getSalesTechSellTotal(this.hansokuUserDto.getCompanyCd(), officeCd, this.accountingPeriod);

			setTotal();

			this.outputRangeSelected = false;
		}

		this.monthlySelected = false;

		return null;
	}

	private void setInitRage() {
		// 出力期間初期値設定
		AccountingPeriodDto apDto = this.hmma021B1Logic.getAccountingPeriod(this.hansokuUserDto.getCompanyCd(), this.accountingPeriod);
		if (null != apDto) {
			// 出力期間(FROM)を設定
			this.outputStartMonth = GrDate.dateToTimestamp(apDto.getBeginning());
			// 出力期間(TO)を設定
			this.outputEndMonth = GrDate.dateToTimestamp(apDto.getEnding());
		}
	}

	/**
	 * 合計行設定
	 */
	private void setTotal() {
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
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.accountingPeriodItemsItems.size() <= 3){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.accountingPeriodItemsItems.size() ; index++){
			if(isSelectAccountingPeriod(accountingPeriodItemsItems.get(index))){
				Integer retIndex = index -1;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.accountingPeriodItemsItems.size() - 3){
					this.calendarDispIndex = this.accountingPeriodItemsItems.size() - 3;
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
	 * 会計期間リストに選択中の会計期間が含まれているか判定
	 * @param apItems
	 * @return
	 */
	private boolean isSelectAccountingPeriod(List<AccountingPeriodDto> apItems){
		for(AccountingPeriodDto apDto : apItems){
			if(apDto.getApNo().equals(this.accountingPeriod))return true;
		}
		return false;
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
		//タイトル用期間
		this.hmma021B1Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				this.tmpFolder,
//				"技術・店販別売上集計月別一覧\n\n" + this.selAccountingPeriodDsp,
				"技術・店販別売上集計月別一覧\n\n" + (this.outputRangeSelected ? "(" + GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM) + ")" : this.selAccountingPeriodDsp),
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

		this.hmma021B1Logic.createExportFile(this.tmpFolder, this.salesTechSellItems);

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
	 * カレンダーのマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarLiStyleClass() {
		String ret = "";
		if(this.apNo.equals(this.accountingPeriod)) ret += "nowday";
		else if(GrDate.getSysDate().compareTo(this.beginning) >= 0 && GrDate.getSysDate().compareTo(this.ending) <= 0) ret += "today";
		return ret;
	}

	/**
	 * カレンダーのオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAOnclick() {
		return "selectAccountingPeriodCalendar1('hmma021B1Form'," + this.apNo + "," + this.period + ","
		+ this.apItemIndex + "," + this.apListNo + ")";
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.accountingPeriodItemIndex -= 1;
		if (accountingPeriodItemIndex < 0) {
			this.listNo -= 1;
			accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() - 1;
		}

		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getApNo();
		this.monthlySelected = false;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.accountingPeriodItemIndex += 1;
		if (accountingPeriodItemIndex >= 5) {
			this.listNo += 1;
			accountingPeriodItemIndex = 0;
		}
		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getApNo();
		this.monthlySelected = false;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

		if (this.periodNo == null || this.periodNo <= this.accountingPeriodItemsItems.get(0).get(0).getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if (this.periodNo == null
				|| this.periodNo >= this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1)
						.get(this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1).size() - 1)
						.getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 出力ボタン押下時処理
	 *
	 * @return
	 */
	public Class<?> doRangeSearch() throws Exception {
		// 出力期間チェック
		monthRangeValidation(this.outputStartMonth, this.outputEndMonth);

		// 出力ボタン押下
		outputRangeSelected = true;

		// 月初を設定
		Calendar startCal = Calendar.getInstance();
		startCal.setTime(GrDate.timestampToDate(this.outputStartMonth));
		startCal.set(Calendar.DATE, 1);
		this.outputStartMonth = GrDate.calendarToTimestamp(startCal);
		Date startDate = GrDate.calendarToDate(startCal);

		// 月末を設定
		Calendar endCal = Calendar.getInstance();
		endCal.setTime(GrDate.timestampToDate(this.outputEndMonth));
		endCal.set(Calendar.DATE, GrDate.monthEndDayByDate(GrDate.timestampToDate(this.outputEndMonth)));
		this.outputEndMonth = GrDate.calendarToTimestamp(endCal);
		Date endDate = GrDate.calendarToDate(endCal);

		//技術・店販別売上明細取得
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.salesTechSellItems = this.hmma021B1Logic.getSalesTechSellListRange(this.hansokuUserDto.getCompanyCd(), officeCd, startDate, endDate);

		this.hmma021B1Logic.setCumulative(this.salesTechSellItems);

		//技術・店販別売上合計取得
		this.salesTechSellTotal = this.hmma021B1Logic.getSalesTechSellTotalRange(this.hansokuUserDto.getCompanyCd(), officeCd, startDate, endDate);

		// 合計行設定
		setTotal();

//		// TODO:期間表示
//		this.selAccountingPeriodDsp = GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM);
		this.selAccountingPeriodDsp = GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM);

		return null;
	}
}
