/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * クーポン別利用時間帯 詳細グラフ
 * @author shirokawa
 *
 */
public class Hmma02215Graph2Page extends Hmma022Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma022_hmma02215Graph2";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02215Graph2Logic hmma02215Graph2Logic;

	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;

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
	 * グラフタイトル
	 */
	@PageScope
	public String graphTitle;

	/**
	 * 時間帯
	 */
	@PageScope
	public String time;

	/**
	 * クーポン番号
	 */
	@PageScope
	public String couponNo;

	/**
	 * クーポンタイトル
	 */
	@PageScope
	public String couponTitle;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 指定期間内のクーポンの有無
	 */
	@PageScope
	public boolean termCouponFlg;

	/**
	 * グラフ名
	 */
	private String chartMapName;

/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@PageScope
	public String schTenpoGroup;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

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

		//タイトル作成
		if(this.time.equals("99")){
			this.graphTitle = this.couponTitle + "（合計）";
		}else{
			this.graphTitle = this.couponTitle + "（" + this.time + "時台）";
		}

		//グラフ作成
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
	 *
	 */
	private void makeGraph() throws IOException {

		//消費者種別取得
		/* Change start n.shinki 年代マスタの設定 */
//		List<HanyouMastDto> hmList = this.couponAnalyzeLogic.selectConsumerKbn();
		List<ConsumerKbnDto> hmList = this.couponAnalyzeLogic.selectConsumerKbn(this.getHansokuUserDto().getCompanyCd());
		/* Change end n.shinki 年代マスタの設定 */

		//消費者種別別 発行クーポン使用回数取得
		List<CouponCountDto> ccList = this.hmma02215Graph2Logic.selectCouponCount(this.getHansokuUserDto().getCompanyCd(),this.analyzeSta,this.analyzeEnd,this.couponNo,this.time,Integer.valueOf(this.schTenpoGroup));

		// 指定期間内に使用されたクーポン情報が存在するかを判断する。
		// (存在しない場合はグラフの生成・表示を行わない)
		if(ccList.size() == 0) {
			this.termCouponFlg = false;
			return;
		}else{
			this.termCouponFlg = true;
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
		int width = 700;
		int height = 400;

		this.hmma02215Graph2Logic.setChartWidth( width );
		this.hmma02215Graph2Logic.setChartHeight( height );

		final String fileName =
			this.hmma02215Graph2Logic.createChartJpegCoupon(tmpFolder, hmList, ccList, this.graphTitle);

		this.chartMapName = this.hmma02215Graph2Logic.getChartMapName();
		this.unitPriceChartMap = this.hmma02215Graph2Logic.getChartMapTag();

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
