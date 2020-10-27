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
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 天候別分析 グラフ
 * @author matuda
 *
 */
public class Hmma02204GraphPage extends Hmma022Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma022_hmma02204Graph";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02204GraphLogic hmma02204GraphLogic;

//	/**
//	 * 営業分析グラフ作成ロジック
//	 */
//	public transient AnalyzeChartLogic analyzeChartLogic;

//	/*----------------------------------------------*/
//	/* save data 									*/
//	/*----------------------------------------------*/
//
//	/**
//	 * 検索条件店舗グループコード
//	 */
//	@SubapplicationScope
//	@Required
//	public String schTenpoGroup;
//	/*----------------------------------------------*/
//	/* 店舗グループ					*/
//	/*----------------------------------------------*/
//	/**
//	 * 検索条件項目（店舗グループリスト）
//	 */
//	@PageScope
//	public List<FormListDto> schTenpoGroupItems;
//	/**
//	 * 権限店舗グループ区分
//	 */
//	@PageScope
//	public String kengenTenpoGroupKbn;
//	/**
//	 * 選択店舗グループ名
//	 */
//	@PageScope
//	public String selectTenpoGroupName;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 時間帯
	 */
	@SubapplicationScope
	public Integer timely;
	/**
	 * 選択中時間帯名
	 */
	@SubapplicationScope
	public String timelyName;
	/**
	 * 一覧絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup;
	/**
	 * 選択中商品グループ名
	 */
	@SubapplicationScope
	public String goodsGroupName;
	/**
	 * 選択中の天候区分
	 */
	@SubapplicationScope
	public String schWeather;
	/**
	 * 選択中の天候区分名
	 */
	@SubapplicationScope
	public String schWeatherName;
	/**
	 * 商品名カットサイズ
	 */
	@PageScope
	public Integer cutGdsGoodsNameSize;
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
	 * アベレージ
	 */
	@SubapplicationScope
	public BigDecimal ave;

	/**
	 * アベレージ平均項目
	 */
	@SubapplicationScope
	public String aveDspColumn;

	/**
	 * グラフ画像パス
	 */
	@PageScope
	public String graphImgPath;

	/**
	 * ツールチップマップタグ
	 */
	@SubapplicationScope
	public String orderCntChartMap;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 選択天候商品売上表
	 */
	@SubapplicationScope
	public List<SalesCustomerDto> salGoodsItems;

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
	 * 棒グラフフラグ
	 */
	@SubapplicationScope
	public boolean barChartFlg;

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
		//平均リスト作成
		this.getAnalyzeDataInfo();

		// グラフ作成
		this.makeGraph(true);

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		//時間帯名セット
		if(null == this.timely){
			this.timelyName = "全時間帯";
		}else{
			this.timelyName = this.timely + "時台";
		}
		//天候区分名取得
		this.schWeatherName = this.hmCommonLogic.getItemName(HmConst.HCD_POS_WEATHER, this.schWeather );
		//商品グループ名取得
		if (GrStr.isBlank(this.schGoodsGroup)) {
			this.goodsGroupName = "指定無し";
		} else {
			this.goodsGroupName = this.hmma02204GraphLogic.goodsGroupDao.selectById(this.getHansokuUserDto().getCompanyCd(), this.schGoodsGroup).getGoodsGroupName();
		}

//		//選択店舗グループ名取得
//		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//棒グラフセット
		this.barChartFlg = true;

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
	 */
	private void makeGraph(boolean chartFlg) throws IOException {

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
			HmConst.SALES_AVERAGE_CHART_FOLDER_NAME +
			File.separator +
			"temp" +
			File.separator +
			nowDate + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			randStr;
		// tmpフォルダの削除
		GrFile.del( tmpFolder );

		// グラフの作成
		int width = 800;
		for( int i=1; i<this.salGoodsItems.size(); i++ ) {
			width += 30;
		}
		int height = 400;

		this.hmma02204GraphLogic.setChartWidth( width );
		this.hmma02204GraphLogic.setChartHeight( height );
		//グラフ作成メソッド呼び出し
		final String fileName =
			this.hmma02204GraphLogic.createSimpleChartJpeg(
					this.salGoodsItems , "販売数", tmpFolder, this.getHansokuUserDto().getCompanyCd(), chartFlg, this.ave, this.aveDspColumn );
		this.chartMapName = this.hmma02204GraphLogic.getChartMapName();
		this.orderCntChartMap = this.hmma02204GraphLogic.getChartMapTag();

		// チャートtempフォルダの作成
		this.graphImgPath =
			HmConst.SALES_AVERAGE_CHART_FOLDER_NAME +
			"/" +
			"temp" +
			"/" +
			nowDate + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			randStr + "/" +
			fileName;

	}

	/**
	 * 指定期間の一人当たり単価情報取得
	 *
	 */
	private void getAnalyzeDataInfo() {
		//商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02204.KbnName.cutsize");
		//商品別データセット
		this.hmma02204GraphLogic.dataSet(this);
	}

	/**
	 * 指定期間内に売上情報が存在するかを判断する。
	 * (存在しない場合はグラフの生成・表示を行わない)
	 * @return
	 */
	private boolean validation() {

		for( SalesCustomerDto dto : this.salGoodsItems ) {

			if( null == dto.getKbnTotal() ) {
				continue;
			}

			if( !dto.getKbnTotal().equals(0L) ) {
				return true;
			}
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
		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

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
		this.makeGraph(false);
		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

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
		this.makeGraph(true);
		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * グラフのURLを隠すダイナミックプロパティ
	 * @return
	 */
	public String getgraphImgPathSrc() {

		return "hmma02299.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.graphImgPath;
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

}
