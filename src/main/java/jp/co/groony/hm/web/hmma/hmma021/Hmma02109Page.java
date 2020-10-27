/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会計別売上－曜日別
 * @author matuda
 */
public class Hmma02109Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 各参照期間（パラメータ）								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 子画面との連携項目							*/
	/*----------------------------------------------*/
	/**
	 * レシートＮｏ（購入商品詳細画面・ポイント詳細画面）
	 */
	@PageScope
	public Integer salesNo;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02109";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

	//------基準日-----
	/**
	 * 基準日(start)
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDateStart;
	/**
	 * 基準日曜日（start）
	 */
	@PageScope
	public String weekTextStart;
	/**
	 * 基準日(end)
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDateEnd;
	/**
	 * 基準日曜日（end）
	 */
	@PageScope
	public String weekTextEnd;
	/**
	 * 曜日リスト
	 */
	@PageScope
	public List<FormListDto> weekItems;

	/**
	 * 曜日(内訳リスト表示順)
	 */
	@SubapplicationScope
	@Required
	public Integer week;


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 売上時間別のIndex
	 */
	@PageScope
	public Integer weeklyIndex;

	/**
	 * 売上時間別リスト
	 */
	@PageScope
	public List<AnalyzeDataDto> weeklyItems;

	/**
	 * 曜日コード(詳細画面へのパラメータ)
	 */
	@PageScope
	public String weekCd;

	/**
	 * 曜日テキスト
	 */
	@PageScope
	public String weekText;

	/**
	 * 対象曜日数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer weekCount;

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
	 * 購入金額(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalTotal;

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
	 * 来店組数(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float aveSalGroupCount;

	/**
	 * 来店人数(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float aveSalHeadCount;

	/**
	 * 購入金額(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float aveSalTotal;

	/**
	 * 新規(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float aveSalFirstHeadCount;
	/**
	 * リピート(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float aveSalRepeaterHeadCount;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 来店組数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float totalAveSalGroupCount;

	/**
	 * 来店人数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float totalAveSalHeadCount;

	/**
	 * 購入金額(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float totalAveSalTotal;

	/**
	 * 新規(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float totalAveSalFirstHeadCount;
	/**
	 * リピート(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float totalAveSalRepeaterHeadCount;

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
	 * 購入金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalTotal;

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

	// ↑↑↑↑↑↑↑内訳合計↑↑↑↑↑↑↑
	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 内訳詳細リンク制御日数
	 */
	@PageScope
	public Integer daysLimit;

	/**
	 * 内訳詳細画面遷移制御
	 * true リンク許可
	 * false リンク制御
	 */
	@PageScope
	public boolean nextDataFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 売上TBL 検索キー
	 */
	@PageScope
	public SalesSKey skey;

	// ---------スタートカレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ（共通）
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;
	/**
	 * 曜日条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean weekSelected;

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
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02109Logic hmma02109Logic;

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
//		//戻り値セット
//		this.windowRetPage3 = Hmma02109Page.class;
		//基準日(start)初期値セット
		if( null == this.kijyunDateStart )this.kijyunDateStart = GrDate.getSysDate();
		//基準日(end)初期値セット
		if( null == this.kijyunDateEnd )this.kijyunDateEnd = GrDate.getSysDate();
		//曜日リスト取得
		this.weekItems = this.hmma02109Logic.getWeekFormList();
		//初期曜日コードセット
		if( null == this.week )this.week = 1;
		//店舗グループセット
		this.initTenpoGroup(false);
		//検索
		this.serch();
		//カレンダーセット
		this.calendarSet();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * カレンダーセット
	 */
	private void calendarSet(){

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		//選択期間曜日取得
		this.weekTextStart = GrDate.getDayOfWeek(this.kijyunDateStart);
		this.weekTextEnd = GrDate.getDayOfWeek(this.kijyunDateEnd);

	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//カレンダー日付選択時処理
		if( true == this.calendarSelected ) {
			//基準日の詳細表示に設定
			this.doSerch();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doSerch();
		}
		//曜日リスト選択処理
		if( true == this.weekSelected ){
			//曜日別売上取得
			this.doSerch();
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.doSerch();
		}
		this.calendarSelected = false;
		this.listSelected = false;
		this.weekSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() {

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//購入履歴取得
		this.serch();
		//カレンダーセット
		this.calendarSet();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//週リスト一覧取得
		this.weeklyItems =
			this.hmma02109Logic.getAnalyzeTermWeekly(this.hansokuUserDto.getCompanyCd(), officeCd, this.kijyunDateStart, this.kijyunDateEnd, this.week, null, null, true, false, this.dispZeinuki);

		//売上データの有無
		if( weeklyItems != null && weeklyItems.size() > 0 ){
			this.totalSalGroupCount = this.hmma02109Logic.getTotalSalGroupCount();
			this.totalSalHeadCount = this.hmma02109Logic.getTotalSalHeadCount();
			this.totalSalFirstHeadCount = this.hmma02109Logic.getTotalSalFirstHeadCount();
			this.totalSalRepeaterHeadCount = this.hmma02109Logic.getTotalSalRepeaterHeadCount();
			this.totalSalTotalPerHeadCnt = this.hmma02109Logic.getTotalSalTotalPerHeadCnt();

			// 返品(負数)対応
			if(0 > this.hmma02109Logic.getTotalSalTotal() || 0 > this.hmma02109Logic.getTotalSalHeadCount())
				this.totalSalTotalPerHeadCnt = BigDecimal.ZERO;

			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			this.totalSalTotal = this.hmma02109Logic.getTotalSalTotal();
			this.totalAveSalGroupCount = this.hmma02109Logic.getTotalAveSalGroupCount();
			this.totalAveSalHeadCount = this.hmma02109Logic.getTotalAveSalHeadCount();
			this.totalAveSalFirstHeadCount = this.hmma02109Logic.getTotalAveSalFirstHeadCount();
			this.totalAveSalRepeaterHeadCount = this.hmma02109Logic.getTotalAveSalRepeaterHeadCount();
			this.totalAveSalTotal = this.hmma02109Logic.getTotalAveSalTotal();

			//内訳詳細リンクリミット取得
			daysLimit = this.hmCommonLogic.getIntegerParam(null, null,"hmma02109.dsys.limit");

			//参照期間を取得
			long days = ( (this.kijyunDateEnd.getTime() - this.kijyunDateStart.getTime()) / 86400000 ) + 1 ;

			if ( days > daysLimit) {
				//詳細リンク制御
				this.nextDataFlg = false;
			} else {
				//詳細リンク許可
				this.nextDataFlg = true;
			}

		}else{
			this.totalSalGroupCount = 0L;
			this.totalSalHeadCount = 0L;
			this.totalSalFirstHeadCount = 0L;
			this.totalSalRepeaterHeadCount = 0L;
			this.totalSalTotalPerHeadCnt = new BigDecimal(0);
			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			this.totalSalTotal = 0L;
			this.totalAveSalGroupCount = 0F;
			this.totalAveSalHeadCount = 0F;
			this.totalAveSalFirstHeadCount = 0F;
			this.totalAveSalRepeaterHeadCount = 0F;
			this.totalAveSalTotal = 0F;
		}
		this.max1 = this.hmma02109Logic.getMax1();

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
		this.hmma02109Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02109Logic.setTotalSalGroupCount(this.totalSalGroupCount);
		this.hmma02109Logic.setTotalSalHeadCount(this.totalSalHeadCount);
		this.hmma02109Logic.setTotalSalFirstHeadCount(this.totalSalFirstHeadCount);
		this.hmma02109Logic.setTotalSalRepeaterHeadCount(this.totalSalRepeaterHeadCount);
		this.hmma02109Logic.setTotalSalTotalPerHeadCnt(this.totalSalTotalPerHeadCnt);
		this.hmma02109Logic.setTotalSalTotal(this.totalSalTotal);
		this.hmma02109Logic.setTotalAveSalGroupCount(this.totalAveSalGroupCount);
		this.hmma02109Logic.setTotalAveSalHeadCount(this.totalAveSalHeadCount);
		this.hmma02109Logic.setTotalAveSalFirstHeadCount(this.totalAveSalFirstHeadCount);
		this.hmma02109Logic.setTotalAveSalRepeaterHeadCount(this.totalAveSalRepeaterHeadCount);
		this.hmma02109Logic.setTotalAveSalTotal(this.totalAveSalTotal);
		//pdfデータ生成
		int table_width7[] = {14,14,14,14,14,14,16};
		int table_width6[] = {16,16,16,16,16,20};
		//タイトル用期間
		String kikan = GrDate.dateToStr(this.kijyunDateStart, "yyyy/MM/dd") + "～" + GrDate.dateToStr(this.kijyunDateEnd, "yyyy/MM/dd");
		this.hmma02109Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				tmpFolder,
				"売上集計会計曜日別一覧"  + kikan + "（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" ,
				weeklyItems,
				8,
				isPosKbn() ? 7 : 6,
				isPosKbn() ? table_width7 : table_width6,
				isPosKbn());
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * グラフ画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE)
	public Class<?> doHmma02110() {

		return Hmma02110Page.class;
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
	@TakeOver(type=TakeOverType.EXCLUDE )
	public Class<?> doHmma02101() {

		return Hmma02101Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02109() {

		return Hmma02109Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 会計別＞曜日集計onclickのダイナミックプロパティ
	 * @return
	 */

	public String getDoHmma02145Onclick(){
		AnalyzeDataDto weekDto = this.weeklyItems.get(this.weeklyIndex);
		//会計別＞曜日集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_SALES_WEEKLY + "(" + weekDto.getWeekCd() + ")";

	}

	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public boolean getGraphLink(){

		if (weeklyItems == null) {
			return false;
		}

		for (AnalyzeDataDto adDto: this.weeklyItems) {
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
	public boolean getDoHmma02145Disp(){

		return  this.detailDispFlg;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getWeeklyrowStyleClass() {

		String ret = "";

		//最大値
		if( !new Long( 0 ).equals( this.max1 ) && this.sumSalTotal.equals(this.max1) )ret += HmConst.CLASS_TR_MAX;
		//奇数行
		else if(( this.weeklyIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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

		this.kijyunDateStart = GrDate.addDate(this.kijyunDateStart, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDateStart = GrDate.addDate(this.kijyunDateStart, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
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

		if(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate2() throws Exception {

		this.kijyunDateEnd = GrDate.addDate(this.kijyunDateEnd, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate2() throws Exception {

		this.kijyunDateEnd = GrDate.addDate(this.kijyunDateEnd, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate2(){

		if(this.kijyunDateStart == null || GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD)) <= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate2(){

		if(GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}

}
