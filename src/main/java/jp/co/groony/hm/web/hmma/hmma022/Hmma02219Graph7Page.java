/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesTrendTotalDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 一人当たり単価 グラフ
 * @author ootsubo
 *
 */
public class Hmma02219Graph7Page extends Hmma022Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma022_hmma02219Graph7";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02219Graph7Logic hmma02219Graph7Logic;

	/**
	 * 営業分析グラフ作成ロジック
	 */
	public transient AnalyzeChartLogic analyzeChartLogic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy年MM月dd日")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy年MM月dd日")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始日の曜日
	 */
	@PageScope
	public String stratWeekCd;

	/**
	 * 分析終了日の曜日
	 */
	@PageScope
	public String endWeekCd;

	/**
	 * グラフ画像パス
	 */
	@PageScope
	public String graphImgPath;

	/**
	 * ツールチップマップタグ
	 */
	@SubapplicationScope
	public String unitPriceChartMap;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 一人当たり平均単価情報リスト
	 */
	@SubapplicationScope
	public List<SalesTrendTotalDto> salesAddItems;

	/**
	 * 指定期間内の売上の有無
	 */
	@PageScope
	public boolean termSalesFlg;

	/**
	 * グラフ名
	 */
	private String chartMapName;
	/**
	 * 数値表示フラグ
	 */
	@SubapplicationScope
	public boolean numberDspFlg;

	/**
	 * 棒グラフフラグ
	 */
	@SubapplicationScope
	public boolean barChartFlg;
	/**
	 * 棒グラフフラグ
	 */
	@SubapplicationScope
	public String customerKbn;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//棒グラフ初期表示
		this.barChartFlg = true;

		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		return null;
	}

	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * グラフ作成
	 *
	 */
	private void makeGraph() throws Exception {

		this.hmma02219Graph7Logic.validata(this.analyzeSta, this.analyzeEnd);

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02219Graph7Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				GrDate.timestampToDate(this.analyzeSta),
				GrDate.timestampToDate(this.analyzeEnd));
		// 顧客区分
/* Change start n.shinki 年代マスタの設定 */
//		String[] condition = this.hmma02219Graph7Logic.getList(this.customerKbn) ;
		String[] condition = this.hmma02219Graph7Logic.getList(this.customerKbn,this.hansokuUserDto.getCompanyCd()) ;
/* Change end n.shinki 年代マスタの設定 */

		//集計
		this.salesAddItems = this.hmma02219Graph7Logic.getSalesAdd(skey,condition,this.customerKbn);

		//平均値
		//平均値
		BigDecimal avg = BigDecimal.valueOf(this.hmma02219Graph7Logic.getAvg(skey,condition,this.customerKbn));

		// 指定期間内に売上情報が存在するかを判断する。
		// (存在しない場合はグラフの生成・表示を行わない)
		this.termSalesFlg = this.validation();
		if( false == this.termSalesFlg ) {
			return;
		}

		String nowDate = GrDate.getSysDateTimeStr( "yyMMddHHmmssSSS" );
		String randStr = GrStr.getRandomStr();

		// チャートtempフォルダの作成
		String tmpFolder =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			HmConst.ANALYZE_CHART_FOLDER_NAME +
			File.separator +
			"temp" +
			File.separator +
			nowDate + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			randStr;
		// tmpフォルダの削除
		GrFile.del( tmpFolder );

		// グラフの作成
		int width = 100;
//		for( int i=10; i<this.unitPriceItems.size(); i+=10 ) {
//			width += 400;
//		}
		int height = 400;

		width += (this.salesAddItems.size() - 1) * 30;

		this.analyzeChartLogic.setChartWidth( width );
		this.analyzeChartLogic.setChartHeight( height );

		String avgTitle = "この期間の平均値 "+ avg.setScale(1,BigDecimal.ROUND_HALF_UP).toString() + "円";
		String date = GrDate.timestampToStr(this.analyzeSta,"MM/dd") + "("+ GrDate.getDayOfWeek(this.analyzeSta) +")";
		final String fileName =
			this.analyzeChartLogic.createSimpleChartJpeg(
				this.salesAddItems,
				"リピート客 - 単価",
				tmpFolder,
				ANA_KBN_REPEAT_UNIT_TOTAL,
				this.getHansokuUserDto().getCompanyCd(),
				date,
				avgTitle,
				avg,
				this.barChartFlg,
				this.numberDspFlg,
				false);
		this.chartMapName = this.analyzeChartLogic.getChartMapName();
		this.unitPriceChartMap = this.analyzeChartLogic.getChartMapTag();

		// チャートtempフォルダの作成
		this.graphImgPath =
			HmConst.ANALYZE_CHART_FOLDER_NAME +
			"/" +
			"temp" +
			"/" +
			nowDate + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			randStr + "/" +
			fileName;
	}

	/**
	 * 指定期間内に売上情報が存在するかを判断する。
	 * (存在しない場合はグラフの生成・表示を行わない)
	 * @return
	 */
	private boolean validation() {
		for( SalesTrendTotalDto upDto : this.salesAddItems ) {
			if(upDto.isSalFlg()) return true;
		}
		return false;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}
	/**
	 * 折れ線グラフ
	 * @return
	 */
	public Class doLineChart() throws Exception {
		//棒グラフセット
		this.barChartFlg = false;
		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 棒グラフ
	 * @return
	 */
	public Class doBerChart() throws Exception {
		//棒グラフセット
		this.barChartFlg = true;
		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}
	/**
	 * 折れ線グラフ
	 * @return
	 */
	public Class doMan() throws Exception {
		//棒グラフセット
		this.customerKbn = "1";
		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 折れ線グラフ
	 * @return
	 */
	public Class doWeman() throws Exception {
		//棒グラフセット
		this.customerKbn = "2";
		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}
	/**
	 * 折れ線グラフ
	 * @return
	 */
	public Class doOther() throws Exception {
		//棒グラフセット
		this.customerKbn = "9";
		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}
	/**
	 * 折れ線グラフ
	 * @return
	 */
	public Class doAll() throws Exception {
		//棒グラフセット
		this.customerKbn = null;
		// グラフ作成
		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}



	/**
	 * 数値表示切り換え
	 * @return
	 * @throws IOException
	 */
	public Class doNumber() throws Exception{

		if( this.numberDspFlg ){
			//数値非表示
			this.numberDspFlg = false;
		}else{
			//数値表示
			this.numberDspFlg = true;
		}

		// グラフ作成
		this.makeGraph();
		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);
		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;

	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * グラフ画像パス設定
	 * @return
	 */
	public String getgraphImgPathSrc() {

//		return this.graphImgPath;
		return 	"hmma02299.html" +
		"?printType=" + HmConst.PRINT_TYPE_BINARY +
		"&dataPath=" + this.graphImgPath;
	}

	/**
	 * Usemap設定
	 * @return
	 * @throws IOException
	 */
	public String getgraphImgPathUsemap() {

		return "#" + this.chartMapName;
	}

	/**
	 * 棒グラフタブ選択状態
	 * @return
	 */
	public String getbarChartStyleClass(){
		return this.barChartFlg ? HmConst.CLASS_STAY : "";
	}

	/**
	 * 折れ線グラフタブ選択状態
	 * @return
	 */
	public String getlineChartStyleClass(){
		return !this.barChartFlg ? HmConst.CLASS_STAY : "";
	}

	/**
	 * 数値ボタンの表示名
	 * @return
	 */
	public String getnumberDspName(){
		return this.numberDspFlg ? "数字の非表示" : "数字の表示" ;
	}

	/**
	 * 女性ボタン
	 * @author shimajiri;2011/01/11
	 * @return
	 */
	public String getwemanBtnStyleClass(){
		if(this.customerKbn == null) return "btn_s btn_6c_s";
		return this.customerKbn.equals("2") ?  "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}
	/**
	 * 男性ボタン
	 * @author shimajiri;2011/01/11
	 * @return
	 */
	public String getmanBtnStyleClass(){
		if(this.customerKbn == null) return "btn_s btn_6c_s";
		return this.customerKbn.equals("1") ?  "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}
	/**
	 * その他ボタン
	 * @author shimajiri;2011/01/11
	 * @return
	 */
	public String getotherBtnStyleClass(){
		if(this.customerKbn == null) return "btn_s btn_6c_s";
		return this.customerKbn.equals("9") ?  "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}
	/**
	 * 全体ボタン
	 * @author shimajiri;2011/01/11
	 * @return
	 */
	public String getallBtnStyleClass(){
		return this.customerKbn == null ?  "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}
}
