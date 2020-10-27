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
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 会計別売上－時間帯別
 * @author matuda
 */
public class Hmma02101Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 子画面との連携項目							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02101";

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

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 売上時間別のIndex
	 */
	@PageScope
	public int timelyIndex;

	/**
	 * 売上時間別リスト
	 */
	@PageScope
	public List<AnalyzeDataDto> timelyItems;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely;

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
	@NumberConverter(pattern = "#,###.#")
	public float aveSalGroupCount;

	/**
	 * 来店人数(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,###.#;▲#,###.#")
	public float aveSalHeadCount;

	/**
	 * 購入金額(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,###.#;▲#,###.#")
	public float aveSalTotal;

	/**
	 * 新規(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float aveSalFirstHeadCount;
	/**
	 * リピート(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float aveSalRepeaterHeadCount;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 来店組数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern = "#,###.#")
	public float totalAveSalGroupCount;

	/**
	 * 来店人数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,###.#;▲#,###.#")
	public float totalAveSalHeadCount;

	/**
	 * 購入金額(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,###.#;▲#,###.#")
	public float totalAveSalTotal;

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
	@NumberConverter(pattern="#,##0;▲#,##0")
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
	 * 売上TBL
	 */
	@PageScope
	public SalesSKey skey;

	// ---------カレンダー表示用--------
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
	public transient Hmma02101Logic hmma02101Logic;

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
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗グループセット
		this.initTenpoGroup(false);
//		//戻り値セット
//		this.windowRetPage3 = Hmma02101Page.class;
		//基準日(start)初期値セット
		if( null == this.kijyunDateStart )this.kijyunDateStart = GrDate.getSysDate();
		//基準日(end)初期値セット
		if( null == this.kijyunDateEnd )this.kijyunDateEnd = GrDate.getSysDate();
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
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.doSerch();
		}
		this.calendarSelected = false;
		this.listSelected = false;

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

		//店舗グループ仮2
		this.timelyItems =
			this.hmma02101Logic.getAnalyzeTermTimely(this.hansokuUserDto.getCompanyCd(), officeCd, this.kijyunDateStart, this.kijyunDateEnd, null, null,true, false, this.dispZeinuki);

		//売上データの有無
		if( timelyItems != null && timelyItems.size() > 0 ){
			this.totalSalGroupCount = this.hmma02101Logic.getTotalSalGroupCount();
			this.totalSalHeadCount = this.hmma02101Logic.getTotalSalHeadCount();
			this.totalSalFirstHeadCount = this.hmma02101Logic.getTotalSalFirstHeadCount();
			this.totalSalRepeaterHeadCount = this.hmma02101Logic.getTotalSalRepeaterHeadCount();
			this.totalSalTotalPerHeadCnt = this.hmma02101Logic.getTotalSalTotalPerHeadCnt();

			// 返品(負数)対応
			if(0 > this.hmma02101Logic.getTotalSalTotal() || 0 > this.hmma02101Logic.getTotalSalHeadCount())
				this.totalSalTotalPerHeadCnt = BigDecimal.ZERO;

			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			this.totalSalTotal = this.hmma02101Logic.getTotalSalTotal();
			this.totalAveSalGroupCount = this.hmma02101Logic.getTotalAveSalGroupCount();
			this.totalAveSalHeadCount = this.hmma02101Logic.getTotalAveSalHeadCount();
			this.totalAveSalFirstHeadCount = this.hmma02101Logic.getTotalAveSalFirstHeadCount();
			this.totalAveSalRepeaterHeadCount = this.hmma02101Logic.getTotalAveSalRepeaterHeadCount();
			this.totalAveSalTotal = this.hmma02101Logic.getTotalAveSalTotal();

			//内訳詳細リンクリミット取得
			daysLimit = this.hmCommonLogic.getIntegerParam(null, null,"hmma02101.dsys.limit");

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
		this.max1 = this.hmma02101Logic.getMax1();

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
		this.hmma02101Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02101Logic.setTotalSalGroupCount(this.totalSalGroupCount);
		this.hmma02101Logic.setTotalSalHeadCount(this.totalSalHeadCount);
		this.hmma02101Logic.setTotalSalFirstHeadCount(this.totalSalFirstHeadCount);
		this.hmma02101Logic.setTotalSalRepeaterHeadCount(this.totalSalRepeaterHeadCount);
		this.hmma02101Logic.setTotalSalTotalPerHeadCnt(this.totalSalTotalPerHeadCnt);
		this.hmma02101Logic.setTotalSalTotal(this.totalSalTotal);
		this.hmma02101Logic.setTotalAveSalGroupCount(this.totalAveSalGroupCount);
		this.hmma02101Logic.setTotalAveSalHeadCount(this.totalAveSalHeadCount);
		this.hmma02101Logic.setTotalAveSalFirstHeadCount(this.totalAveSalFirstHeadCount);
		this.hmma02101Logic.setTotalAveSalRepeaterHeadCount(this.totalAveSalRepeaterHeadCount);
		this.hmma02101Logic.setTotalAveSalTotal(this.totalAveSalTotal);
		//pdfデータ生成
		int table_width7[] = {14,14,14,14,14,14,16};
		int table_width6[] = {16,16,16,16,16,20};
		//タイトル用期間
		String kikan = GrDate.dateToStr(this.kijyunDateStart, "yyyy/MM/dd") + "～" + GrDate.dateToStr(this.kijyunDateEnd, "yyyy/MM/dd");
		this.hmma02101Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				tmpFolder,
				"売上集計会計時間帯一覧"  + kikan + "（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" ,
				timelyItems,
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
	public Class<?> doHmma02102() {

		return Hmma02102Page.class;
	}

//	/**
//	 * メニュー画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02100() {
//
//		//メニュー画面に遷移
//		return Hmma02100Page.class;
//	}
//	/**
//	 * 商品別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02113() {
//
//		//商品別日付売上
//		return Hmma02113Page.class;
//	}
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
//	/**
//	 * 客層別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02133() {
//
//		return Hmma02133Page.class;
//	}
//
//	/**
//	 * 日別画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02103() {
//
//		return Hmma02103Page.class;
//	}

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
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02101() {

		return Hmma02101Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE)
	public Class<?> doHmma02109() {

		return Hmma02109Page.class;
	}

//	/**
//	 * 売上実績画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
//	public Class doHmma02180() {
//		return Hmma02180Page.class;
//	}
//
//	/**
//	 * 店舗比較表画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma021A0() {
//		return Hmma021A0Page.class;
//	}

//	/**
//	 * 詳細画面遷移ボタン
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02143() {
//
//		AnalyzeDataDto dto = this.timelyItems.get(this.timelyIndex);
//
//		this.timely = dto.getTimely();
//		this.sumSalHeadCount = dto.getSumSalHeadCount();
//		this.sumSalTotal = dto.getSumSalTotal();
//
//		return Hmma02143Page.class;
//	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02143Onclick(){
		AnalyzeDataDto timeDto = this.timelyItems.get(this.timelyIndex);
		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_SALES_TIMLY + "(" + timeDto.getTimely() + ")";

	}

	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public boolean getGraphLink(){

		if (timelyItems == null) {
			return false;
		}

		for (AnalyzeDataDto adDto: this.timelyItems) {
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
	public boolean getDoHmma02143Disp(){

		return  this.detailDispFlg;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getTimelyrowStyleClass() {

		String ret = "";

		//最大値
		if( !new Long( 0 ).equals( this.max1 ) && this.sumSalTotal.equals(this.max1) )ret += HmConst.CLASS_TR_MAX;
		//偶数行
		else if(( this.timelyIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
