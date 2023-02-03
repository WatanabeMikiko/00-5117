/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 会計別売上－年別
 * @author matuda
 */
public class Hmma02107Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）				*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 子画面との連携項目							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02107";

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
	public int accountingPeriodItemIndex;
	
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

	// ↓↓↓↓↓↓↓↓比較表↓↓↓↓↓↓↓↓
	//------基準年-----
	/**
	 * 基準会計期間
	 */
	@PageScope
	public Integer kijyunnen;
	/**
	 * 基準会計期間（表示用）
	 */
	@PageScope
	public String kijyunnenDsp;
	/**
	 * 基準年売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalTotalSum;
	/**
	 * 基準月入店組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long kijyunSalGroupCountSum;
	/**
	 * 基準月入店数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalHeadCountSum;
	/**
	 * 基準日新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalFirstHeadCountSum;
	/**
	 * 基準日リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalRepeaterHeadCountSum;
	/**
	 * 基準日客単価
	 */
	@PageScope
	public BigDecimal kijyunSalTotalPerHeadCnt;
	/**
	 * 基準日客単価（表示用）
	 */
	@PageScope
	public String kijyunSalTotalPerHeadCntDisp;

	//------前年-----
	/**
	 * 前期会計期間
	 */
	@PageScope
	public Integer zennen;
	/**
	 * 前期会計期間（表示用）
	 */
	@PageScope
	public String zennenDsp;
	/**
	 * 前年売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenSalTotalSum;
	/**
	 * 前年売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenSalTotalPer;
	/**
	 * 前年入店組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenSalGroupCountSum;
	/**
	 * 前年入店組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenSalGroupCountPer;
	/**
	 * 前年入店人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenSalHeadCountSum;
	/**
	 * 前年入店人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenSalHeadCountPer;
	/**
	 * 前年新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenSalFirstHeadCountSum;
	/**
	 * 前年新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zennenSalFirstHeadCountPer;
	/**
	 * 前年リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenSalRepeaterHeadCountSum;
	/**
	 * 前年リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zennenSalRepeaterHeadCountPer;
	/**
	 * 前年客単価
	 */
	@PageScope
	public BigDecimal zennenSalTotalPerHeadCnt;
	/**
	 * 前年客単価（表示用）
	 */
	@PageScope
	public String zennenSalTotalPerHeadCntDisp;
	/**
	 * 前年客単価割合
	 */
	@PageScope
	public Integer zennenSalTotalPerHeadCntPer;

	//------前年同時期-----
//	/**
//	 * 前期会計期間
//	 */
//	@PageScope
//	public Integer zennen;
	/**
	 * 前期会計期間（表示用）
	 */
	@PageScope
	public String zennenDouzikiDsp;
	/**
	 * 前年売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalTotalSum;
	/**
	 * 前年売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenDouzikiSalTotalPer;
	/**
	 * 前年入店組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalGroupCountSum;
	/**
	 * 前年入店組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenDouzikiSalGroupCountPer;
	/**
	 * 前年入店人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalHeadCountSum;
	/**
	 * 前年入店人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenDouzikiSalHeadCountPer;
	/**
	 * 前年新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalFirstHeadCountSum;
	/**
	 * 前年新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zennenDouzikiSalFirstHeadCountPer;
	/**
	 * 前年リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalRepeaterHeadCountSum;
	/**
	 * 前年リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zennenDouzikiSalRepeaterHeadCountPer;
	/**
	 * 前年客単価
	 */
	@PageScope
	public BigDecimal zennenDouzikiSalTotalPerHeadCnt;
	/**
	 * 前年客単価（表示用）
	 */
	@PageScope
	public String zennenDouzikiSalTotalPerHeadCntDisp;
	/**
	 * 前年客単価割合
	 */
	@PageScope
	public Integer zennenDouzikiSalTotalPerHeadCntPer;

	// ↑↑↑↑↑↑↑↑比較表↑↑↑↑↑↑↑↑


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 月別のIndex
	 */
	@PageScope
	public int saleMonthIndex;

	/**
	 * 会計月別リスト
	 */
	@PageScope
	public List<AnalyzeDataDto> saleMonthItems;

	/**
	 * 会計月
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM")
	public Timestamp upSalesDate;
	/**
	 * 営業月
	 */
	@PageScope
	public String openMonthly;
	/**
	 * 来店組数(小計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long sumSalGroupCount;

	/**
	 * 来店人数(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalHeadCount;

	/**
	 * 新規(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalFirstHeadCount;
	/**
	 * リピート(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalRepeaterHeadCount;
	/**
	 * 客単価(小計)
	 */
	@PageScope
	public String sumSalTotalPerHeadCntDisp;

	/**
	 * 購入金額(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalTotal;
	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 来店組数(年間計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long totalSalGroupCount;
	/**
	 * 来店人数(年間計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalHeadCount;

	/**
	 * 新規(年間計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalFirstHeadCount;
	/**
	 * リピート(年間計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalRepeaterHeadCount;
	/**
	 * 客単価(年間計)
	 */
	@PageScope
	public BigDecimal totalSalTotalPerHeadCnt;
	/**
	 * 客単価(年間計)表示用
	 */
	@PageScope
	public String totalSalTotalPerHeadCntDisp;

	/**
	 * 購入金額(年間計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalTotal;

	// ↑↑↑↑↑↑↑内訳合計↑↑↑↑↑↑↑
	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 内訳選択区分[1:基準年 2:前年 ]
	 */
	@SubapplicationScope
	public String selYearKbn;

	/**
	 * 内訳基準年選択フラグ
	 */
	@PageScope
	public boolean kijyunFlg;

	/**
	 * 内訳前年選択フラグ
	 */
	@PageScope
	public boolean zennenFlg;

	/**
	 * 同時期フラグ
	 */
	@PageScope
	public boolean douzikiFlag;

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
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 売上TBL
	 */
	@PageScope
	public SalesSKey skey;
	/**
	 * 年間リスト選択した事を示すフラグ（年リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02107Logic hmma02107Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//年リスト取得
		this.accountingPeriodItemsItems = this.hmma02107Logic.getAccountingPeriodFormList(this.hansokuUserDto.getCompanyCd());
		//初期会計期間取得(今期)
		if( null == this.accountingPeriod )this.accountingPeriod = this.hmma02107Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd());
		//内訳表示月初期値セット
		if( GrStr.isBlank(this.selYearKbn) ){
			this.selYearKbn = "1";
		}
		//店舗グループセット
		this.initTenpoGroup(false);
		//比較表項目セット
		this.hikakuSet();
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//検索
		this.serch();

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

		setInitRage();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		try {
			// 出力期間チェック
			monthRangeValidation(outputStartMonth, outputEndMonth);
		} catch(SRuntimeException e) {
			outputRangeSelected = false;
		}

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			//基準日の詳細表示に設定
			this.selYearKbn = "1";
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
			outputRangeSelected = false;
			setInitRage();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
			outputRangeSelected = false;
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		if (outputRangeSelected) {
			this.doRangeSearch();
		}

		this.monthlySelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	private void setInitRage() {
		// 出力期間初期値設定
		AccountingPeriodDto apDto = this.hmma02107Logic.getAccountingPeriod(this.hansokuUserDto.getCompanyCd(), this.accountingPeriod);
		if (null != apDto) {
			// 出力期間(FROM)を設定
			this.outputStartMonth = GrDate.dateToTimestamp(apDto.getBeginning());
			// 出力期間(TO)を設定
			this.outputEndMonth = GrDate.dateToTimestamp(apDto.getEnding());
		}
	}

	/**
	 * 比較一覧をセット
	 * @throws ParseException
	 */
	private void hikakuSet() throws ParseException{

		//現在の会計期間選択時は同時期フラグtrue
		this.douzikiFlag = this.accountingPeriod.equals(this.hmma02107Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd()));

		SalesExpDto sumDto = new SalesExpDto();
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

	//---------基準年----------
		//会計期間セット
		this.kijyunnen = this.accountingPeriod;
		//会計期間が有る場合のみ設定、無い場合は初期化
		if(this.kijyunnen != null){
			//表示用会計期間セット
			this.kijyunnenDsp = this.hmma02107Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(), this.kijyunnen);
			//集計
			sumDto = this.hmma02107Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunnen,this.dispZeinuki);
			setKijunData(sumDto);
		}else{
			//表示用会計期間セット
			this.kijyunnenDsp = null;
			//売上高
			this.kijyunSalTotalSum = null;
			//入店組数合計
			this.kijyunSalGroupCountSum = null;
			//入店人数合計
			this.kijyunSalHeadCountSum = null;
			//新規
			this.kijyunSalFirstHeadCountSum = null;
			//リピート
			this.kijyunSalRepeaterHeadCountSum = null;
			//客単価
			this.kijyunSalTotalPerHeadCnt = null;
			this.kijyunSalTotalPerHeadCntDisp = null;
		}
	//---------前年-----------
		//会計期間セット
		this.zennen = this.hmma02107Logic.getPrecedingPeriod(this.hansokuUserDto.getCompanyCd(), this.kijyunnen);
		//会計期間が有る場合のみ設定、無い場合は初期化
		if(this.zennen != null){
			//表示用会計期間セット
			this.zennenDsp = this.hmma02107Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(), this.zennen);
			//初期化
			sumDto = new SalesExpDto();
			//集計
			sumDto = this.hmma02107Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zennen,this.dispZeinuki);
			setPreviousYearData(sumDto);

		}else{
			//表示用会計期間セット
			this.zennenDsp = null;
			//売上高
			this.zennenSalTotalSum = null;
			//売上比較
			this.zennenSalTotalPer = null;
			//入店組数合計
			this.zennenSalGroupCountSum = null;
			//入店人比較
			this.zennenSalGroupCountPer = null;
			//入店人数合計
			this.zennenSalHeadCountSum = null;
			//入店人数比較
			this.zennenSalHeadCountPer = null;
			//新規
			this.zennenSalFirstHeadCountSum = null;
			//新規比較
			this.zennenSalFirstHeadCountPer = null;
			//リピート
			this.zennenSalRepeaterHeadCountSum = null;
			//リピート比較
			this.zennenSalRepeaterHeadCountPer = null;
			//客単価
			this.zennenSalTotalPerHeadCnt = null;
			this.zennenSalTotalPerHeadCntDisp = null;
			//客単価比較
			this.zennenSalTotalPerHeadCntPer = null;
		}

	//---------前年同時期-----------
		//会計期間が有る場合のみ設定、無い場合は初期化
		if(this.zennen != null){
			//表示用会計期間セット
			this.zennenDouzikiDsp = this.hmma02107Logic.getAccountingPeriodDouzikiDsp(this.hansokuUserDto.getCompanyCd(),this.zennen);
			//初期化
			sumDto = new SalesExpDto();
			//集計
			sumDto = this.hmma02107Logic.getSumDtoDouziki(this.hansokuUserDto.getCompanyCd(),officeCd,this.zennen,this.dispZeinuki);
			setPreviousPeriodData(sumDto);

		}else{
//			//表示用会計期間セット
//			this.zennenDouzikiDsp = null;
			//売上高
			this.zennenDouzikiSalTotalSum = null;
			//売上比較
			this.zennenDouzikiSalTotalPer = null;
			//入店組数合計
			this.zennenDouzikiSalGroupCountSum = null;
			//入店人比較
			this.zennenDouzikiSalGroupCountPer = null;
			//入店人数合計
			this.zennenDouzikiSalHeadCountSum = null;
			//入店人数比較
			this.zennenDouzikiSalHeadCountPer = null;
			//新規
			this.zennenDouzikiSalFirstHeadCountSum = null;
			//新規比較
			this.zennenDouzikiSalFirstHeadCountPer = null;
			//リピート
			this.zennenDouzikiSalRepeaterHeadCountSum = null;
			//リピート比較
			this.zennenDouzikiSalRepeaterHeadCountPer = null;
			//客単価
			this.zennenDouzikiSalTotalPerHeadCnt = null;
			this.zennenDouzikiSalTotalPerHeadCntDisp = null;
			//客単価比較
			this.zennenDouzikiSalTotalPerHeadCntPer = null;
		}

	}

	/**
	 * 画面データ設定(基準年)
	 * @param sumDto
	 */
	private void setKijunData(SalesExpDto sumDto) {
		//売上高
		this.kijyunSalTotalSum = null == sumDto.getSalTotalSum() ? 0L : sumDto.getSalTotalSum().longValue();
		//入店組数合計
		this.kijyunSalGroupCountSum = null == sumDto.getSalGroupCountSum() ? 0L : sumDto.getSalGroupCountSum();
		//入店人数合計
		this.kijyunSalHeadCountSum = null == sumDto.getSalHeadCountSum() ? 0L : sumDto.getSalHeadCountSum();
		//新規
		this.kijyunSalFirstHeadCountSum = null == sumDto.getSalFirstHeadCountSum() ? 0L : sumDto.getSalFirstHeadCountSum();
		//リピート
		this.kijyunSalRepeaterHeadCountSum = null == sumDto.getSalRepeaterHeadCountSum() ? 0L : sumDto.getSalRepeaterHeadCountSum();
		//客単価
		this.kijyunSalTotalPerHeadCnt = null == sumDto.getSalTotalPerHeadCnt() ? new BigDecimal(0) : sumDto.getSalTotalPerHeadCnt();

		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.kijyunSalHeadCountSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.kijyunSalHeadCountSum) {
			this.kijyunSalTotalPerHeadCnt = BigDecimal.ZERO;
		}

		this.kijyunSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.kijyunSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
	}

	/**
	 * 画面データ設定(前年)
	 * @param sumDto
	 */
	private void setPreviousYearData(SalesExpDto sumDto) {
		//売上高
		this.zennenSalTotalSum = null == sumDto.getSalTotalSum() ? 0L : sumDto.getSalTotalSum();
		//売上比較
		this.zennenSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zennenSalTotalSum ) ;
		//入店組数合計
		this.zennenSalGroupCountSum = null == sumDto.getSalGroupCountSum() ? 0L : sumDto.getSalGroupCountSum();
		//入店人比較
		this.zennenSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum, this.zennenSalGroupCountSum );
		//入店人数合計
		this.zennenSalHeadCountSum = null == sumDto.getSalHeadCountSum() ? 0L : sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zennenSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zennenSalHeadCountSum );
		//新規
		this.zennenSalFirstHeadCountSum = null == sumDto.getSalFirstHeadCountSum() ? 0L : sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zennenSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zennenSalFirstHeadCountSum);
		//リピート
		this.zennenSalRepeaterHeadCountSum = null == sumDto.getSalRepeaterHeadCountSum() ? 0L : sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zennenSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zennenSalRepeaterHeadCountSum);
		//客単価
		this.zennenSalTotalPerHeadCnt = null == sumDto.getSalTotalPerHeadCnt() ? new BigDecimal(0) : sumDto.getSalTotalPerHeadCnt();

		// 返品(負数)対応
		if(null == this.zennenSalTotalSum || null == this.zennenSalHeadCountSum
				|| 0 > this.zennenSalTotalSum || 0 > this.zennenSalHeadCountSum) {
			this.zennenSalTotalPerHeadCnt = BigDecimal.ZERO;
		}

		this.zennenSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zennenSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		//客単価比較
		this.zennenSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zennenSalTotalPerHeadCnt.longValue());
	}

	/**
	 * 画面データ設定(前年同時期)
	 * @param sumDto
	 */
	private void setPreviousPeriodData(SalesExpDto sumDto) {
		//売上高
		this.zennenDouzikiSalTotalSum = null == sumDto.getSalTotalSum() ? 0L : sumDto.getSalTotalSum();
		//売上比較
		this.zennenDouzikiSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zennenDouzikiSalTotalSum ) ;
		//入店組数合計
		this.zennenDouzikiSalGroupCountSum = null == sumDto.getSalGroupCountSum() ? 0L : sumDto.getSalGroupCountSum();
		//入店人比較
		this.zennenDouzikiSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum, this.zennenDouzikiSalGroupCountSum );
		//入店人数合計
		this.zennenDouzikiSalHeadCountSum = null == sumDto.getSalHeadCountSum() ? 0L : sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zennenDouzikiSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zennenDouzikiSalHeadCountSum );
		//新規
		this.zennenDouzikiSalFirstHeadCountSum = null == sumDto.getSalFirstHeadCountSum() ? 0L : sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zennenDouzikiSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zennenDouzikiSalFirstHeadCountSum);
		//リピート
		this.zennenDouzikiSalRepeaterHeadCountSum = null == sumDto.getSalRepeaterHeadCountSum() ? 0L : sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zennenDouzikiSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zennenDouzikiSalRepeaterHeadCountSum);
		//客単価
		this.zennenDouzikiSalTotalPerHeadCnt = null == sumDto.getSalTotalPerHeadCnt() ? new BigDecimal(0) : sumDto.getSalTotalPerHeadCnt();

		// 返品(負数)対応
		if(null == this.zennenDouzikiSalTotalSum || null == this.zennenDouzikiSalHeadCountSum
				|| 0 > this.zennenDouzikiSalTotalSum || 0 > this.zennenDouzikiSalHeadCountSum) {
			this.zennenDouzikiSalTotalPerHeadCnt = BigDecimal.ZERO;
		}

		this.zennenDouzikiSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zennenDouzikiSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		//客単価比較
		this.zennenDouzikiSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zennenDouzikiSalTotalPerHeadCnt.longValue());
	}

	/**
	 * 再表示ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doSerch() throws ParseException {

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//比較表項目セット
		this.hikakuSet();
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//購入履歴取得
		this.serch();

		return null;
	}

	/**
	 * 比較値取得
	 */
	private Integer percent( Long kijyun, Long hikaku ){

		//比較値ない場合null返す
		if( null == kijyun && null == hikaku )return null;

		//null対応
		if( null == kijyun )kijyun = 0L;
		if( null == hikaku || 0 == hikaku )return null;

		Long per = Math.round( ( kijyun /  (double)hikaku ) * 100 );

		return per == 0 ? null: Math.round(per);

	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch(){
		//会計期間が有る場合に処理を行う
		if(this.selApNo != null){
			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			//選択月表示
			this.saleMonthItems = this.hmma02107Logic.getAnalyzeDataInfoYear(this.getHansokuUserDto().getCompanyCd(), officeCd, this.selApNo, this.dispZeinuki);

			//最大値セット
			this.max1 = this.hmma02107Logic.getMax1();

			setTotal();

		}else{
			//会計期間が無い場合はメッセージを設定
			FacesMessageUtil.addInfoMessage("Iapp1213");
		}
	}

	/**
	 * 合計行設定
	 */
	private void setTotal() {
		//基準年選択
		if( "1".equals(this.selYearKbn) ){
			//年間来店組数
			this.totalSalGroupCount = this.kijyunSalGroupCountSum;
			//年間来店人数
			this.totalSalHeadCount = this.kijyunSalHeadCountSum;
			//年間売上
			this.totalSalTotal = this.kijyunSalTotalSum;
			//年間新規来店人数
			this.totalSalFirstHeadCount = this.kijyunSalFirstHeadCountSum;
			//年間リピーター来店人数
			this.totalSalRepeaterHeadCount = this.kijyunSalRepeaterHeadCountSum;
			//年間客単価
			this.totalSalTotalPerHeadCnt = this.kijyunSalTotalPerHeadCnt;
			this.totalSalTotalPerHeadCntDisp = this.kijyunSalTotalPerHeadCntDisp;
		}
		//前年選択
		if( "2".equals(this.selYearKbn) ){
			//年間来店組数
			this.totalSalGroupCount = this.zennenSalGroupCountSum;
			//年間来店人数
			this.totalSalHeadCount = this.zennenSalHeadCountSum;
			//年間売上
			this.totalSalTotal = this.zennenSalTotalSum;
			//年間新規来店人数
			this.totalSalFirstHeadCount = this.zennenSalFirstHeadCountSum;
			//年間リピーター来店人数
			this.totalSalRepeaterHeadCount = this.zennenSalRepeaterHeadCountSum;
			//年間客単価
			this.totalSalTotalPerHeadCnt = this.zennenSalTotalPerHeadCnt;
			this.totalSalTotalPerHeadCntDisp = this.zennenSalTotalPerHeadCntDisp;
		}
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		//ブラウザー戻るボタンでnullの場合再度検索
		if( null == this.max1)this.doSerch();

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);
		//pdfに最大値セット
		this.hmma02107Logic.setMax1(this.max1);

		//pdfデータ生成
		this.hmma02107Logic.createPdf( this.hansokuUserDto.getHaUserName() ,tmpFolder, this.selectTenpoGroupName, "会計別売上集計 " + (this.outputRangeSelected ? "(" + GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM) + ")" : this.selAccountingPeriodDsp) + "\n会計月別一覧（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" , saleMonthItems, totalSalGroupCount, totalSalHeadCount, totalSalFirstHeadCount, totalSalRepeaterHeadCount, totalSalTotalPerHeadCnt, totalSalTotal, isPosKbn());

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * グラフ画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE)
	public Class<?> doHmma02108() {

		return Hmma02108Page.class;
	}

	/**
	 * 月別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02105() {

		return Hmma02105Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02107() {

		return Hmma02107Page.class;
	}

	/**
	 * 時間帯別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02101() {

		return Hmma02101Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02109() {

		return Hmma02109Page.class;
	}

	/**
	 * 内訳表示日付セット
	 */
	private void dateFlgSet(){

		//基準年選択
		if( "1".equals(this.selYearKbn) ){
			this.selAccountingPeriodDsp = this.hmma02107Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.kijyunnen);
			this.selApNo = this.kijyunnen;
			this.kijyunFlg = true;
			this.zennenFlg = false;
		}
		//前年選択
		if( "2".equals(this.selYearKbn) ){
			this.selAccountingPeriodDsp = this.hmma02107Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.zennen);
			this.selApNo = this.zennen;
			this.kijyunFlg = false;
			this.zennenFlg = true;
		}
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

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/


	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02147Onclick(){

		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02147('" + this.openMonthly + "'," + this.sumSalGroupCount + "," + this.sumSalHeadCount + "," + this.sumSalFirstHeadCount + "," + this.sumSalRepeaterHeadCount + "," + this.sumSalTotal + ")";

	}

	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public boolean getGraphLink(){

		if (saleMonthItems == null) {
			return false;
		}

		for (AnalyzeDataDto adDto: this.saleMonthItems) {
			if (adDto.isDetailDispFlg()) {
				return true;
			}

		}

		return false;
	}

	/**
	 * 詳細画面遷移
	 * @return 売上がある場合表示
	 */
	public boolean getDoHmma02147Disp(){

		return  this.detailDispFlg;

	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleMonthrowStyleClass() {

		String ret = "";

		//最大値
		if( !new Long( 0 ).equals( this.max1 ) && this.sumSalTotal.equals(this.max1) )ret += HmConst.CLASS_TR_MAX;
		//偶数行
		else if(( this.saleMonthIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;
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
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 比較表の当日行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getkijyunrowStyleClass() {
		String ret = "";
		if(this.kijyunFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		return ret;
	}

	/**
	 * 比較表の前年行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getzennenrowStyleClass() {
		String ret = "";
		if(this.zennenFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		else ret += HmConst.CLASS_TABLE_ALT;
		return ret;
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
		return "selectAccountingPeriodCalendar1('hmma02107Form'," + this.apNo + "," + this.period + ","
				+ this.apItemIndex + "," + this.apListNo + ")";
	}

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "3";
		return "2";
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
		this.monthlySelected = true;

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
		this.monthlySelected = true;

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

		// 基準年を設定
		this.selYearKbn = "1";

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

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//比較表項目セット
		this.hikakuSet(startDate, endDate, officeCd);

		//内訳選択日付フラグセット
		this.dateFlgSet();

		// 期間表示
		this.selAccountingPeriodDsp = GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM);

		// 購入履歴取得
		this.search(startDate, endDate, officeCd);

		return null;
	}

	/**
	 * 比較表の設定
	 * @param startDate
	 * @param endDate
	 * @param officeCd
	 * @throws ParseException
	 */
	private void hikakuSet(Date startDate, Date endDate, Integer officeCd) throws ParseException {
		//表示用会計期間セット(算出期間)
		this.kijyunnenDsp = GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM);
		//集計
//		SalesExpDto sumDto = this.hmma02107Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunnen,this.dispZeinuki);
		SalesExpDto sumDto = this.hmma02107Logic.getSumDtoRange(this.hansokuUserDto.getCompanyCd(), officeCd, startDate, endDate, this.dispZeinuki);
		// 算出期間データ設定
		setKijunData(sumDto);

		//表示用会計期間セット(前年同期間)
		Date previousStartDate = GrDate.timestampToDate(GrDate.addMonthTs(this.outputStartMonth, -12));
		Date previousEndDate = GrDate.timestampToDate(GrDate.addMonthTs(this.outputEndMonth, -12));
		this.zennenDsp = GrDate.dateToStr(previousStartDate, HmConst.FORMAT_YYYYMM) + "～" + GrDate.dateToStr(previousEndDate, HmConst.FORMAT_YYYYMM);
		//集計
//		sumDto = this.hmma02107Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zennen,this.dispZeinuki);
		sumDto = this.hmma02107Logic.getSumDtoRange(this.hansokuUserDto.getCompanyCd(), officeCd, previousStartDate, previousEndDate, this.dispZeinuki);
		// 前年同期間データ設定
		setPreviousYearData(sumDto);
	}

	/**
	 * 一覧部の設定
	 * @param startDate
	 * @param endDate
	 * @param officeCd
	 */
	private void search(Date startDate, Date endDate, Integer officeCd) {
		// 選択月表示
		this.saleMonthItems = this.hmma02107Logic.getAnalyzeDataInfoYear2(this.getHansokuUserDto().getCompanyCd(), officeCd, startDate, endDate, this.dispZeinuki);

		//最大値セット
		this.max1 = this.hmma02107Logic.getMax1();

		// 合計行設定
		setTotal();
	}

}
