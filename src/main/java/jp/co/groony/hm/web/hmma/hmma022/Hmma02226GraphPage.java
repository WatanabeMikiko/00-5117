/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品グループ別購買層分析 グラフ
 * @author shirokawa
 *
 */
public class Hmma02226GraphPage extends Hmma022Page {
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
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
//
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

	/**
	 * 商品グループ別（商品別）購買層分析リスト
	 */
	@SubapplicationScope
	public List<GoodsGroupConsumerAnalyzeDto> ggcaItems;

	/**
	 * 商品グループリスト
	 */
	@SubapplicationScope
	public List<GoodsGroupDto> ggItems;

	/**
	 * 商品グループ別（商品別）売上リスト
	 */
	@SubapplicationScope
	// 2018/7/24 変更
	// public List<Integer> totalGgcaGoodsGroupTotalItems;
	public List<GoodsGroupConsumerAnalyzeInternalDto> totalGgcaGoodsGroupTotalItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 表示グラフ種類
	 */
	@SubapplicationScope
	public String graphMode;

	/**
	 * 表示グラフの商品グループ又は消費者種別のインデックス
	 */
	@SubapplicationScope
	public Integer graphIndex;

	/**
	 * グラフ名
	 */
	private String chartMapName;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 自画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma022_hmma02226Graph";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02226GraphLogic hmma02226GraphLogic;

	/**
	 * 表示グラフ種類（全体）
	 */
	public static final String GRAPH_MODE_ALL = "ALL";

	/**
	 * 表示グラフ種類（消費者種別）
	 */
	public static final String GRAPH_MODE_CONSUMER = "CONSUMER";

	/**
	 * 表示グラフ種類（消費者種別合計）
	 */
	public static final String GRAPH_MODE_CONSUMER_TOTAL = "CONSUMER_TOTAL";

	/**
	 * 表示グラフ種類（商品グループ）
	 */
	public static final String GRAPH_MODE_GOODS_GROUP = "GOODS_GROUP";

	/**
	 * 表示グラフ種類（商品グループ合計）
	 */
	public static final String GRAPH_MODE_GOODS_GROUP_TOTAL = "GOODS_GROUP_TOTAL";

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

		//必要項目がnullの場合エラーにする
		if(this.graphMode == null || this.schTenpoGroup == null || this.ggcaItems == null || this.ggItems == null || this.totalGgcaGoodsGroupTotalItems == null)throw new SRuntimeException("Eapp0001");

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		this.makeGraph();

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		return null;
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
	private void makeGraph() throws Exception{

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
		int width = 700;
		int height = 600;

		this.hmma02226GraphLogic.setChartWidth( width );
		this.hmma02226GraphLogic.setChartHeight( height );

		//表示するグラフの種類により処理を分ける
		String fileName = "";
		if(GRAPH_MODE_GOODS_GROUP.equals(this.graphMode)){
			//商品グループ
			fileName = this.hmma02226GraphLogic.createGoodsGroupChartJpeg(tmpFolder,this.ggItems,this.ggcaItems,this.graphIndex);
		}else if(GRAPH_MODE_GOODS_GROUP_TOTAL.equals(this.graphMode)){
			//商品グループ合計
			fileName = this.hmma02226GraphLogic.createGoodsGroupTotalChartJpeg(tmpFolder,this.ggcaItems);
		}else if(GRAPH_MODE_CONSUMER.equals(this.graphMode)){
			//消費者種別
			fileName = this.hmma02226GraphLogic.createConsumerChartJpeg(tmpFolder,this.ggItems,this.ggcaItems,this.graphIndex);
		}else if(GRAPH_MODE_CONSUMER_TOTAL.equals(this.graphMode)){
			//消費者種別合計
			// 2018/7/24 変更
			// fileName = this.hmma02226GraphLogic.createConsumerTotalChartJpeg(tmpFolder,this.ggItems,this.totalGgcaGoodsGroupTotalItems);
			fileName = this.hmma02226GraphLogic.createConsumerTotalChartJpeg(tmpFolder,this.ggItems,this.totalGgcaGoodsGroupTotalItems);
		}else if(GRAPH_MODE_ALL.equals(this.graphMode)){
			//全体のグラフを作成
			fileName = this.hmma02226GraphLogic.createAllChartJpeg(tmpFolder,this.ggItems,this.ggcaItems);
		}else{
			//エラー
			throw new SRuntimeException("Eapp0001");
		}

		this.chartMapName = this.hmma02226GraphLogic.getChartMapName();
		this.unitPriceChartMap = this.hmma02226GraphLogic.getChartMapTag();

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

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * グラフ画像パス設定
	 * @return
	 */
	public String getgraphImgPathSrc() {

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

}
