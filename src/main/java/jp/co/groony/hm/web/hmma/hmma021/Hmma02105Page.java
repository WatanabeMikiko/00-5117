/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 会計別売上－月別
 * @author matuda
 */
public class Hmma02105Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 子画面との連携項目								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02105";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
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
	 * 内訳選択表示月('yyyy-MM')
	 */
	@PageScope
	public String selMonthlyDsp;
	// ↓↓↓↓↓↓↓↓比較表↓↓↓↓↓↓↓↓
	//------基準月-----
	/**
	 * 基準月('yyyy-MM')
	 */
	@PageScope
	public String kijyuntuki;
	/**
	 * 基準月売上合計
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
	 * 基準月入店人数合計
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

	//------前月-----
	/**
	 * 前月('yyyy-MM')
	 */
	@PageScope
	public String zentuki;
	/**
	 * 前月売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalTotalSum;
	/**
	 * 前月売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiSalTotalPer;
	/**
	 * 前月入店組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalGroupCountSum;
	/**
	 * 前月入店組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiSalGroupCountPer;
	/**
	 * 前月入店人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalHeadCountSum;
	/**
	 * 前月入店人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiSalHeadCountPer;
	/**
	 * 前月新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalFirstHeadCountSum;
	/**
	 * 前月新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zentukiSalFirstHeadCountPer;
	/**
	 * 前月リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalRepeaterHeadCountSum;
	/**
	 * 前月リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zentukiSalRepeaterHeadCountPer;
	/**
	 * 前月客単価
	 */
	@PageScope
	public BigDecimal zentukiSalTotalPerHeadCnt;
	/**
	 * 前月客単価（表示用）
	 */
	@PageScope
	public String zentukiSalTotalPerHeadCntDisp;
	/**
	 * 前月客単価割合
	 */
	@PageScope
	public Integer zentukiSalTotalPerHeadCntPer;

	//------前月同時期-----
	/**
	 * 前月同時期（表示用）
	 */
	@PageScope
	public String zentukiDouzikiDsp;
	/**
	 * 前月同時期売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiDouzikiSalTotalSum;
	/**
	 * 前月同時期売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiDouzikiSalTotalPer;
	/**
	 * 前月同時期入店組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiDouzikiSalGroupCountSum;
	/**
	 * 前月同時期入店組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiDouzikiSalGroupCountPer;
	/**
	 * 前月同時期入店人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiDouzikiSalHeadCountSum;
	/**
	 * 前月同時期入店人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiDouzikiSalHeadCountPer;
	/**
	 * 前月同時期新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiDouzikiSalFirstHeadCountSum;
	/**
	 * 前月同時期新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zentukiDouzikiSalFirstHeadCountPer;
	/**
	 * 前月同時期リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiDouzikiSalRepeaterHeadCountSum;
	/**
	 * 前月同時期リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zentukiDouzikiSalRepeaterHeadCountPer;
	/**
	 * 前月同時期客単価
	 */
	@PageScope
	public BigDecimal zentukiDouzikiSalTotalPerHeadCnt;
	/**
	 * 前月同時期客単価（表示用）
	 */
	@PageScope
	public String zentukiDouzikiSalTotalPerHeadCntDisp;
	/**
	 * 前月同時期客単価割合
	 */
	@PageScope
	public Integer zentukiDouzikiSalTotalPerHeadCntPer;

	//------前年-----
	/**
	 * 前年('yyyy-MM')
	 */
	@PageScope
	public String zennen;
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
	@NumberConverter(pattern="#,##0")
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
	/**
	 * 前年同時期（表示用）
	 */
	@PageScope
	public String zennenDouzikiDsp;
	/**
	 * 前年同時期売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalTotalSum;
	/**
	 * 前年同時期売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenDouzikiSalTotalPer;
	/**
	 * 前年同時期入店組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long zennenDouzikiSalGroupCountSum;
	/**
	 * 前年同時期入店組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenDouzikiSalGroupCountPer;
	/**
	 * 前年同時期入店人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalHeadCountSum;
	/**
	 * 前年同時期入店人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zennenDouzikiSalHeadCountPer;
	/**
	 * 前年同時期新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalFirstHeadCountSum;
	/**
	 * 前年同時期新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zennenDouzikiSalFirstHeadCountPer;
	/**
	 * 前年同時期リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zennenDouzikiSalRepeaterHeadCountSum;
	/**
	 * 前年同時期リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zennenDouzikiSalRepeaterHeadCountPer;
	/**
	 * 前年同時期客単価
	 */
	@PageScope
	public BigDecimal zennenDouzikiSalTotalPerHeadCnt;
	/**
	 * 前年同時期客単価（表示用）
	 */
	@PageScope
	public String zennenDouzikiSalTotalPerHeadCntDisp;
	/**
	 * 前年同時期客単価割合
	 */
	@PageScope
	public Integer zennenDouzikiSalTotalPerHeadCntPer;

	// ↑↑↑↑↑↑↑↑比較表↑↑↑↑↑↑↑↑


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 日別のIndex
	 */
	@PageScope
	public int salesAddIndex;

	/**
	 * 売上日別リスト
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

	/**
	 * 売上営業日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date openDate;

	/**
	 * 売上曜日
	 */
	@PageScope
	public String weekText;

	/**
	 * 売上曜日コード
	 */
	@PageScope
	public String weekCd;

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

	/**
	 * 休日フラグ
	 */
	@PageScope
	public boolean holidayFlg;

	/**
	 * 詳細表示フラグ
	 */
	@SubapplicationScope
	public boolean detailDispFlg;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 来店組数(合計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long totalSalGroupCount;
	/**
	 * 来店人数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalHeadCount;
	/**
	 * 新規(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalFirstHeadCount;
	/**
	 * リピート(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalRepeaterHeadCount;
	/**
	 * 客単価(合計)
	 */
	@PageScope
	public BigDecimal totalSalTotalPerHeadCnt;
	/**
	 * 客単価(合計)表示用
	 */
	@PageScope
	public String totalSalTotalPerHeadCntDisp;
	/**
	 * 購入金額(合計)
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

	/**
	 * 休業日項目名
	 */
	@PageScope
	public String holidayColumnName;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 内訳選択区分[1:基準月 2:前月 3:前年月 ]
	 */
	@SubapplicationScope
	public String selMonthlyKbn;

	/**
	 * 内訳基準月選択フラグ
	 */
	@SubapplicationScope
	public boolean kijyunFlg;

	/**
	 * 内訳前月選択フラグ
	 */
	@SubapplicationScope
	public boolean zentukiFlg;

	/**
	 * 内訳前年月選択フラグ
	 */
	@SubapplicationScope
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
	 * 売上TBL 検索キー(売上集計で使用の為@SubapplicationScope)
	 */
	@SubapplicationScope
	public SalesSKey skey;
	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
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
	public transient Hmma02105Logic hmma02105Logic;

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
		this.yearItems = this.hmma02105Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
//		//月間リスト取得
//		this.monthItems = this.hmma02105Logic.getMonthFormList();
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));
		//内訳表示月初期値セット
		if( GrStr.isBlank(this.selMonthlyKbn) ){
			this.selMonthlyKbn = "1";
		}
		//店舗グループセット
		this.initTenpoGroup(false);
		//比較表項目セット
		this.hikakuSet();
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//検索
		this.serch();
		//休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

//		// 出力期間初期値設定
//		Calendar cal = Calendar.getInstance();
//		// 前日
//		cal.add(Calendar.DATE, -1);
//		// 出力期間(TO)を設定
//		this.outputEndDate = GrDate.calendarToTimestamp(cal);
//		cal.set(Calendar.DATE, 1);
//		// 出力期間(FROM)を設定
//		this.outputStartDate = GrDate.calendarToTimestamp(cal);
//		this.outputStartDate = GrDate.getSysTimestamp();
//		this.outputEndDate = GrDate.getSysTimestamp();

		setInitRage();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> prerender() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		try {
			// 出力期間チェック
			dateRangeValidation(outputStartDate, outputEndDate);
		} catch(SRuntimeException e) {
			outputRangeSelected = false;
		}

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			//基準日の詳細表示に設定
			this.selMonthlyKbn = "1";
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
		if( true == this.dispZeinukiChanged && !outputRangeSelected){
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
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.YEAR, this.year);
		cal.set(Calendar.MONTH, this.month - 1);
		cal.set(Calendar.DATE, 1);
		// 出力期間(FROM)を設定
		this.outputStartDate = GrDate.calendarToTimestamp(cal);
		cal.set(Calendar.YEAR, this.year);
		cal.set(Calendar.MONTH, this.month - 1);
		cal.set(Calendar.DATE, GrDate.getManthEnd(this.year, this.month));
		// 出力期間(TO)を設定
		this.outputEndDate = GrDate.calendarToTimestamp(cal);
	}

	/**
	 * 比較一覧をセット
	 * @throws ParseException
	 */
	private void hikakuSet() throws ParseException{

		//今月選択時は同時期フラグtrue
		this.douzikiFlag = (this.year == GrDate.getNowYear() && this.month == GrDate.getNowMonth());

//		SalesExpDto sumDto = new SalesExpDto();
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

	//---------基準月----------
		//年リスト+月リストから基準月セット
		if( this.month <= 9 ){
			this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		}else{
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}

		// 比較データ検索
		hikakuSearch(officeCd);

	}

	private void hikakuSearch(Integer officeCd) throws ParseException {
		//集計
		SalesExpDto sumDto = this.hmma02105Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyuntuki,this.dispZeinuki);
		if (outputRangeSelected) {
			sumDto = this.hmma02105Logic.getSumDtoRange(this.hansokuUserDto.getCompanyCd(),officeCd, GrDate.timestampToDate(this.outputStartDate), GrDate.timestampToDate(this.outputEndDate), this.dispZeinuki);
		}
		//売上高
		this.kijyunSalTotalSum = sumDto.getSalTotalSum();
		//入店組数合計
		this.kijyunSalGroupCountSum = sumDto.getSalGroupCountSum();
		//入店人数合計
		this.kijyunSalHeadCountSum = sumDto.getSalHeadCountSum();
		//新規
		this.kijyunSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//リピート
		this.kijyunSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//客単価
		this.kijyunSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		if (this.kijyunSalTotalPerHeadCnt == null) {
			this.kijyunSalTotalPerHeadCnt = new BigDecimal(0);
		}


		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.kijyunSalHeadCountSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.kijyunSalHeadCountSum) {
			this.kijyunSalTotalPerHeadCnt = BigDecimal.ZERO;
		}


		this.kijyunSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.kijyunSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);

	//---------前月-----------
		//日付取得
		this.zentuki = this.hmma02105Logic.addMonthly(this.kijyuntuki, -1 );
		//初期化
		sumDto = new SalesExpDto();
		//集計
		sumDto = this.hmma02105Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zentuki,this.dispZeinuki);
		//売上高
		this.zentukiSalTotalSum = sumDto.getSalTotalSum();
		//売上比較
		this.zentukiSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zentukiSalTotalSum) ;
		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.zentukiSalTotalSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.zentukiSalTotalSum) {
			this.zentukiSalTotalPer = null;
		}

		//入店組数合計
		this.zentukiSalGroupCountSum = sumDto.getSalGroupCountSum();
		//入店組数比較
		this.zentukiSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum, this.zentukiSalGroupCountSum );
		// 返品(負数)対応
		if(null == this.kijyunSalGroupCountSum || null == this.zentukiSalGroupCountSum
				|| 0 > this.kijyunSalGroupCountSum || 0 > this.zentukiSalGroupCountSum) {
			this.zentukiSalGroupCountPer = null;
		}

		//入店人数合計
		this.zentukiSalHeadCountSum = sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zentukiSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zentukiSalHeadCountSum );
		// 返品(負数)対応
		if(null == this.kijyunSalHeadCountSum || null == this.zentukiSalHeadCountSum
				|| 0 > this.kijyunSalHeadCountSum || 0 > this.zentukiSalHeadCountSum) {
			this.zentukiSalHeadCountPer = null;
		}

		//新規
		this.zentukiSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zentukiSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zentukiSalFirstHeadCountSum);
		// 返品(負数)対応
		if(null == this.kijyunSalFirstHeadCountSum || null == this.zentukiSalFirstHeadCountSum
				|| 0 > this.kijyunSalFirstHeadCountSum || 0 > this.zentukiSalFirstHeadCountSum) {
			this.zentukiSalFirstHeadCountPer = null;
		}

		//リピート
		this.zentukiSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zentukiSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zentukiSalRepeaterHeadCountSum);
		// 返品(負数)対応
		if(null == this.kijyunSalRepeaterHeadCountSum || null == this.zentukiSalRepeaterHeadCountSum
				|| 0 > this.kijyunSalRepeaterHeadCountSum || 0 > this.zentukiSalRepeaterHeadCountSum) {
			this.zentukiSalRepeaterHeadCountPer = null;
		}

		//客単価
		this.zentukiSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		if (this.zentukiSalTotalPerHeadCnt == null) {
			this.zentukiSalTotalPerHeadCnt = new BigDecimal(0);
		}
		// 返品(負数)対応
		if(null == this.zentukiSalTotalSum || null == this.zentukiSalHeadCountSum
				|| 0 > this.zentukiSalTotalSum || 0 > this.zentukiSalHeadCountSum) {
			this.zentukiSalTotalPerHeadCnt = BigDecimal.ZERO;
		}
		this.zentukiSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zentukiSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);

		//客単価比較
		this.zentukiSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zentukiSalTotalPerHeadCnt.longValue());
		// 返品(負数)対応
		if(null == this.kijyunSalTotalPerHeadCnt || null == this.zentukiSalTotalPerHeadCnt
				|| 0 > this.kijyunSalTotalPerHeadCnt.longValue() || 0 > this.zentukiSalTotalPerHeadCnt.longValue()) {
			this.zentukiSalTotalPerHeadCntPer = null;
		}

	//---------前月同時期-----------
		if(this.douzikiFlag){
			//前月同時期の表示
			this.zentukiDouzikiDsp = this.hmma02105Logic.getMonthlyDouzikiDsp(this.zentuki);
			//初期化
			sumDto = new SalesExpDto();
			//集計
			sumDto = this.hmma02105Logic.getSumDtoDouziki(this.hansokuUserDto.getCompanyCd(),officeCd,this.zentuki,this.dispZeinuki);
			//売上高
			this.zentukiDouzikiSalTotalSum = sumDto.getSalTotalSum();
			//売上比較
			this.zentukiDouzikiSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zentukiDouzikiSalTotalSum) ;
			// 返品(負数)対応
			if(null == this.kijyunSalTotalSum || null == this.zentukiDouzikiSalTotalSum
					|| 0 > this.kijyunSalTotalSum || 0 > this.zentukiDouzikiSalTotalSum) {
				this.zentukiDouzikiSalTotalPer = null;
			}

			//入店組数合計
			this.zentukiDouzikiSalGroupCountSum = sumDto.getSalGroupCountSum();
			//入店組数比較
			this.zentukiDouzikiSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum, this.zentukiDouzikiSalGroupCountSum );
			// 返品(負数)対応
			if(null == this.kijyunSalGroupCountSum || null == this.zentukiDouzikiSalGroupCountSum
					|| 0 > this.kijyunSalGroupCountSum || 0 > this.zentukiDouzikiSalGroupCountSum) {
				this.zentukiDouzikiSalGroupCountPer = null;
			}

			//入店人数合計
			this.zentukiDouzikiSalHeadCountSum = sumDto.getSalHeadCountSum();
			//入店人数比較
			this.zentukiDouzikiSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zentukiDouzikiSalHeadCountSum );
			// 返品(負数)対応
			if(null == this.kijyunSalHeadCountSum || null == this.zentukiDouzikiSalHeadCountSum
					|| 0 > this.kijyunSalHeadCountSum || 0 > this.zentukiDouzikiSalHeadCountSum) {
				this.zentukiDouzikiSalHeadCountPer = null;
			}

			//新規
			this.zentukiDouzikiSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
			//新規比較
			this.zentukiDouzikiSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zentukiDouzikiSalFirstHeadCountSum);
			// 返品(負数)対応
			if(null == this.kijyunSalFirstHeadCountSum || null == this.zentukiDouzikiSalFirstHeadCountSum
					|| 0 > this.kijyunSalFirstHeadCountSum || 0 > this.zentukiDouzikiSalFirstHeadCountSum) {
				this.zentukiDouzikiSalFirstHeadCountPer = null;
			}

			//リピート
			this.zentukiDouzikiSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
			//リピート比較
			this.zentukiDouzikiSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zentukiDouzikiSalRepeaterHeadCountSum);
			// 返品(負数)対応
			if(null == this.kijyunSalRepeaterHeadCountSum || null == this.zentukiDouzikiSalRepeaterHeadCountSum
					|| 0 > this.kijyunSalRepeaterHeadCountSum || 0 > this.zentukiDouzikiSalRepeaterHeadCountSum) {
				this.zentukiDouzikiSalRepeaterHeadCountPer = null;
			}

			//客単価
			this.zentukiDouzikiSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
			if (this.zentukiDouzikiSalTotalPerHeadCnt == null) {
				this.zentukiDouzikiSalTotalPerHeadCnt = new BigDecimal(0);
			}
			// 返品(負数)対応
			if(null == this.zentukiDouzikiSalTotalSum || null == this.zentukiDouzikiSalHeadCountSum
					|| 0 > this.zentukiDouzikiSalTotalSum || 0 > this.zentukiDouzikiSalHeadCountSum) {
				this.zentukiDouzikiSalTotalPerHeadCnt = BigDecimal.ZERO;
			}
			this.zentukiDouzikiSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zentukiDouzikiSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);

			//客単価比較
			this.zentukiDouzikiSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zentukiDouzikiSalTotalPerHeadCnt.longValue());
			// 返品(負数)対応
			if(null == this.kijyunSalTotalPerHeadCnt || null == this.zentukiDouzikiSalTotalPerHeadCnt
					|| 0 > this.kijyunSalTotalPerHeadCnt.longValue() || 0 > this.zentukiDouzikiSalTotalPerHeadCnt.longValue()) {
				this.zentukiDouzikiSalTotalPerHeadCntPer = null;
			}
		}

	//---------前年-----------
		//日付取得
		this.zennen = this.hmma02105Logic.addMonthly(this.kijyuntuki, -12 );
		//初期化
		sumDto = new SalesExpDto();
		//集計
		sumDto = this.hmma02105Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zennen,this.dispZeinuki);
		//売上高
		this.zennenSalTotalSum =sumDto.getSalTotalSum();
		//売上比較
		this.zennenSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zennenSalTotalSum ) ;
		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.zennenSalTotalSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.zennenSalTotalSum) {
			this.zennenSalTotalPer = null;
		}

		//入店組数合計
		this.zennenSalGroupCountSum = sumDto.getSalHeadCountSum();
		//入店組数比較
		this.zennenSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum, this.zennenSalGroupCountSum );
		// 返品(負数)対応
		if(null == this.kijyunSalGroupCountSum || null == this.zennenSalGroupCountSum
				|| 0 > this.kijyunSalGroupCountSum || 0 > this.zennenSalGroupCountSum) {
			this.zennenSalGroupCountPer = null;
		}

		//入店人数合計
		this.zennenSalHeadCountSum = sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zennenSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zennenSalHeadCountSum );
		// 返品(負数)対応
		if( null == this.kijyunSalHeadCountSum || null == this.zennenSalHeadCountSum
				|| 0 > this.kijyunSalHeadCountSum || 0 > this.zennenSalHeadCountSum) {
			this.zennenSalHeadCountPer = null;
		}

		//新規
		this.zennenSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zennenSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zennenSalFirstHeadCountSum);
		// 返品(負数)対応
		if(null == this.kijyunSalFirstHeadCountSum || null == this.zennenSalFirstHeadCountSum
				|| 0 > this.kijyunSalFirstHeadCountSum || 0 > this.zennenSalFirstHeadCountSum) {
			this.zennenSalFirstHeadCountPer = null;
		}

		//リピート
		this.zennenSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zennenSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zennenSalRepeaterHeadCountSum);
		// 返品(負数)対応
		if(null == this.kijyunSalRepeaterHeadCountSum || null == this.zennenSalRepeaterHeadCountSum
				|| 0 > this.kijyunSalRepeaterHeadCountSum || 0 > this.zennenSalRepeaterHeadCountSum) {
			this.zennenSalRepeaterHeadCountPer = null;
		}

		//客単価
		this.zennenSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		if (this.zennenSalTotalPerHeadCnt == null) {
			this.zennenSalTotalPerHeadCnt = new BigDecimal(0);
		}
		// 返品(負数)対応
		if(null == this.zennenSalTotalSum || null == this.zennenSalHeadCountSum
				|| 0 > this.zennenSalTotalSum || 0 > this.zennenSalHeadCountSum) {
			this.zennenSalTotalPerHeadCnt = BigDecimal.ZERO;
		}
		this.zennenSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zennenSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);

		//客単価比較
		this.zennenSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zennenSalTotalPerHeadCnt.longValue());
		// 返品(負数)対応
		if(null == this.kijyunSalTotalPerHeadCnt || null == this.zennenSalTotalPerHeadCnt
				|| 0 > this.kijyunSalTotalPerHeadCnt.longValue() || 0 > this.zennenSalTotalPerHeadCnt.longValue()) {
			this.zennenSalTotalPerHeadCntPer = null;
		}

		//---------前年同時期-----------
		if(this.douzikiFlag || this.outputRangeSelected){
			//前年同時期の表示
			this.zennenDouzikiDsp = this.hmma02105Logic.getMonthlyDouzikiDsp(this.zennen);
			//初期化
			sumDto = new SalesExpDto();
			//集計
			sumDto = this.hmma02105Logic.getSumDtoDouziki(this.hansokuUserDto.getCompanyCd(),officeCd,this.zennen,this.dispZeinuki);
			if (this.outputRangeSelected) {
				Timestamp startTs = GrDate.addMonthTs(this.outputStartDate, -12);
				Timestamp endTs = GrDate.addMonthTs(this.outputEndDate, -12);
				this.zennenDouzikiDsp = GrDate.dateToStr(startTs, HmConst.FORMAT_YYYYMMDD) + "～" + GrDate.dateToStr(endTs, HmConst.FORMAT_YYYYMMDD);
				sumDto = this.hmma02105Logic.getSumDtoRange(this.hansokuUserDto.getCompanyCd(),officeCd, GrDate.timestampToDate(startTs), GrDate.timestampToDate(endTs), this.dispZeinuki);
			}
			//売上高
			this.zennenDouzikiSalTotalSum =sumDto.getSalTotalSum();
			//売上比較
			this.zennenDouzikiSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zennenDouzikiSalTotalSum ) ;
			// 返品(負数)対応
			if(null == this.kijyunSalTotalSum || null == this.zennenDouzikiSalTotalSum
					|| 0 > this.kijyunSalTotalSum || 0 > this.zennenDouzikiSalTotalSum) {
				this.zennenDouzikiSalTotalPer = null;
			}

			//入店組数合計
			this.zennenDouzikiSalGroupCountSum = sumDto.getSalHeadCountSum();
			//入店組数比較
			this.zennenDouzikiSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum, this.zennenDouzikiSalGroupCountSum );
			// 返品(負数)対応
			if(null == this.kijyunSalGroupCountSum || null == this.zennenDouzikiSalGroupCountSum
					|| 0 > this.kijyunSalGroupCountSum || 0 > this.zennenDouzikiSalGroupCountSum) {
				this.zennenDouzikiSalGroupCountPer = null;
			}

			//入店人数合計
			this.zennenDouzikiSalHeadCountSum = sumDto.getSalHeadCountSum();
			//入店人数比較
			this.zennenDouzikiSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zennenDouzikiSalHeadCountSum );
			// 返品(負数)対応
			if( null == this.kijyunSalHeadCountSum || null == this.zennenDouzikiSalHeadCountSum
					|| 0 > this.kijyunSalHeadCountSum || 0 > this.zennenDouzikiSalHeadCountSum) {
				this.zennenDouzikiSalHeadCountPer = null;
			}

			//新規
			this.zennenDouzikiSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
			//新規比較
			this.zennenDouzikiSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zennenDouzikiSalFirstHeadCountSum);
			// 返品(負数)対応
			if(null == this.kijyunSalFirstHeadCountSum || null == this.zennenDouzikiSalFirstHeadCountSum
					|| 0 > this.kijyunSalFirstHeadCountSum || 0 > this.zennenDouzikiSalFirstHeadCountSum) {
				this.zennenDouzikiSalFirstHeadCountPer = null;
			}

			//リピート
			this.zennenDouzikiSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
			//リピート比較
			this.zennenDouzikiSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zennenDouzikiSalRepeaterHeadCountSum);
			// 返品(負数)対応
			if(null == this.kijyunSalRepeaterHeadCountSum || null == this.zennenDouzikiSalRepeaterHeadCountSum
					|| 0 > this.kijyunSalRepeaterHeadCountSum || 0 > this.zennenDouzikiSalRepeaterHeadCountSum) {
				this.zennenDouzikiSalRepeaterHeadCountPer = null;
			}

			//客単価
			this.zennenDouzikiSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
			if (this.zennenDouzikiSalTotalPerHeadCnt == null) {
				this.zennenDouzikiSalTotalPerHeadCnt = new BigDecimal(0);
			}
			// 返品(負数)対応
			if(null == this.zennenDouzikiSalTotalSum || null == this.zennenDouzikiSalHeadCountSum
					|| 0 > this.zennenDouzikiSalTotalSum || 0 > this.zennenDouzikiSalHeadCountSum) {
				this.zennenDouzikiSalTotalPerHeadCnt = BigDecimal.ZERO;
			}
			this.zennenDouzikiSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zennenDouzikiSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);

			//客単価比較
			this.zennenDouzikiSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zennenDouzikiSalTotalPerHeadCnt.longValue());
			// 返品(負数)対応
			if(null == this.kijyunSalTotalPerHeadCnt || null == this.zennenDouzikiSalTotalPerHeadCnt
					|| 0 > this.kijyunSalTotalPerHeadCnt.longValue() || 0 > this.zennenDouzikiSalTotalPerHeadCnt.longValue()) {
				this.zennenDouzikiSalTotalPerHeadCntPer = null;
			}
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
		this.hmma02105Logic.setMax1((this.max1 != null) ? this.max1 : 0);
		//pdfデータ生成
		hmma02105Logic.createPdf( this.hansokuUserDto.getHaUserName(), this.holidayColumnName , this.selectTenpoGroupName, tmpFolder, "会計別売上集計（" + (this.outputRangeSelected ? GrDate.timestampToStr(this.outputStartDate, HmConst.FORMAT_YYYYMMDD) + "～" + GrDate.timestampToStr(this.outputEndDate, HmConst.FORMAT_YYYYMMDD) : this.selMonthlyDsp) + "）\n会計日別一覧（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" , salesAddItems, totalSalGroupCount, totalSalHeadCount, totalSalFirstHeadCount, totalSalRepeaterHeadCount, totalSalTotalPerHeadCnt, totalSalTotal,isPosKbn());

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() throws ParseException{

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		//休業日表示項目取得　ﾌﾞﾗｳｻﾞｰ戻る対応
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");
		//比較表項目セット
		this.hikakuSet();
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//１ページ目表示フラグセット
//		this.initPageFlg = true;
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
		if( null == kijyun )kijyun = 0L ;
		if( null == hikaku || 0 == hikaku )return null;

		Long per = Math.round( ( kijyun /  (double)hikaku ) * 100 );

		return per == 0 ? null: Math.round(per);

	}


	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch()throws ParseException{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02105Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				null,
				GrDate.strToDate3( this.selMonthlyDsp + "/01", "yyyy/MM/dd"),
				GrDate.strToDate3( this.selMonthlyDsp + "/" + GrDate.monthEndDayByString(this.selMonthlyDsp ), "yyyy/MM/dd"),
				true, false,
				this.dispZeinuki);

		// 一覧レコード検索
		dataSearch(skey);

	}

	private void dataSearch(SalesSKey skey) {
		//集計
		this.salesAddItems = this.hmma02105Logic.getSalesAdd(skey);


		// 返品(負数)対応
		for(SalesAddDto salAddDto : this.salesAddItems) {
			if(0 > salAddDto.getSumSalHeadCount() || 0 > salAddDto.getSumSalTotal()) {
				// 客数、売上高が 0 未満の場合 客単価 を 0 とする
				salAddDto.setSumSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
		}


		//合計
		SalesAddDto sumSalesAddDto = this.hmma02105Logic.getSalesAddSum(skey);


		//売上データある場合グラフ表示
		if(new Long(0).compareTo(sumSalesAddDto.getSumSalHeadCount()) != 0){
			this.totalSalGroupCount = sumSalesAddDto.getSumSalGroupCount();
			this.totalSalHeadCount = sumSalesAddDto.getSumSalHeadCount();
			this.totalSalTotal = sumSalesAddDto.getSumSalTotal();
			this.totalSalFirstHeadCount = sumSalesAddDto.getSumSalFirstHeadCount();
			this.totalSalRepeaterHeadCount = sumSalesAddDto.getSumSalRepeaterHeadCount();
			this.totalSalTotalPerHeadCnt = sumSalesAddDto.getSumSalTotalPerHeadCnt();
			this.totalSalTotalPerHeadCntDisp = sumSalesAddDto.getSumSalTotalPerHeadCntDisp();
			this.max1 =  this.hmma02105Logic.getSalesAddMax(skey).getSumSalTotal();

			// 返品(負数)対応
			if(0 > sumSalesAddDto.getSumSalTotal() || 0 > sumSalesAddDto.getSumSalHeadCount()) {
				this.totalSalTotalPerHeadCnt = BigDecimal.ZERO;
				this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace("0", 1, "&nbsp;", true);
			}

		}else{
			this.totalSalGroupCount = 0L;
			this.totalSalHeadCount = 0L;
			this.totalSalTotal = 0L;
			this.totalSalFirstHeadCount = 0L;
			this.totalSalRepeaterHeadCount = 0L;
			this.totalSalTotalPerHeadCnt = new BigDecimal(0);
			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace("0", 1, "&nbsp;", true);
		}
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
//	@TakeOver(type=TakeOverType.NEVER)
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

		//基準月選択
		if( "1".equals(this.selMonthlyKbn) ){
			this.selMonthlyDsp = this.kijyuntuki;
			this.kijyunFlg = true;
			this.zennenFlg = false;
			this.zentukiFlg = false;
		}
		//前月選択
		if( "2".equals(this.selMonthlyKbn) ){
			this.selMonthlyDsp = this.zentuki;
			this.kijyunFlg = false;
			this.zennenFlg = false;
			this.zentukiFlg = true;
		}
		//前年選択
		if( "3".equals(this.selMonthlyKbn) ){
			this.selMonthlyDsp = this.zennen;
			this.kijyunFlg = false;
			this.zennenFlg = true;
			this.zentukiFlg = false;
		}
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

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/


	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02142Onclick(){

		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_SALES_DAY + "('" + GrDate.dateToStr(this.openDate, "yyyy/MM/dd" ) + "')";

	}



	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public boolean getGraphLink(){

		if (salesAddItems == null) {
			return false;
		}

		for (SalesAddDto saDto: this.salesAddItems) {
			if (saDto.isDetailDispFlg()) {
				return true;
			}

		}

		return false;
	}
	/**
	 * 詳細画面遷移
	 * @return 売上がある場合表示
	 */
	public boolean getDoHmma02142Disp(){

		return this.detailDispFlg;

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleAddrowStyleClass() {

		String ret = "";

		//休日
		if(this.holidayFlg)ret += HmConst.CLASS_TABLE_HOLIDAY;
		//最大値
		else if(null != this.max1 && this.sumSalTotal.compareTo(this.max1) == 0 )ret += HmConst.CLASS_TR_MAX;
		//土曜日
		else if(this.weekCd.endsWith(HmConst.WEEK_SATURDAY))ret += HmConst.CLASS_TABLE_SAT;
		//日曜日
		else if(this.weekCd.endsWith(HmConst.WEEK_SUNDAY))ret += HmConst.CLASS_TABLE_SUN;
		//偶数行
		else if((salesAddIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		if(!this.holidayFlg)ret += HmConst.CLASS_CELL_RIGHT;

		return ret;
	}

	/**
	 * 休日のColspan数設定（組数分の調整）
	 * @return
	 */
	public Integer getholidayColumnColspan(){
		return isPosKbn() ? 7 : 6;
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
	 * 比較表の当月行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getkijyunrowStyleClass() {
		String ret = "";
		if(this.kijyunFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		else ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * 比較表の前月行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getzentukirowStyleClass() {
		String ret = "";
		if(this.zentukiFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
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
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02105Form'," + this.label + ",12)";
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

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0){
			return false;
		}else{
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
		dateRangeValidation(outputStartDate, outputEndDate);

		// 出力ボタン押下
		outputRangeSelected = true;

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		//休業日表示項目取得　ﾌﾞﾗｳｻﾞｰ戻る対応
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//今月選択時は同時期フラグtrue
		this.douzikiFlag = (Integer.parseInt(GrDate.timestampToStr(outputStartDate, "yyyy")) == GrDate.getNowYear() && Integer.parseInt(GrDate.timestampToStr(outputStartDate, "MM")) == GrDate.getNowMonth());

//		this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		this.kijyuntuki = GrDate.timestampToStr(outputStartDate, "yyyy/MM");

		//比較表項目セット
//		this.hikakuSet();
		this.hikakuSearch(officeCd);
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//１ページ目表示フラグセット
//		this.initPageFlg = true;

		//検索条件セット
		SalesSKey skey = this.hmma02105Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				null,
//				GrDate.strToDate3( this.selMonthlyDsp + "/01", "yyyy/MM/dd"),
//				GrDate.strToDate3( this.selMonthlyDsp + "/" + GrDate.monthEndDayByString(this.selMonthlyDsp ), "yyyy/MM/dd"),
				GrDate.timestampToDate(outputStartDate),
				GrDate.timestampToDate(outputEndDate),
				true, false,
				this.dispZeinuki);

		//購入履歴取得
//		this.serch();
		this.dataSearch(skey);

		return null;
	}

}
