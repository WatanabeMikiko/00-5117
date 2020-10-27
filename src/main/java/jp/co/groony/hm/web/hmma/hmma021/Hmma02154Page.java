/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 商品別分析(時間帯別詳細)
 * @author matuda
 */
public class Hmma02154Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ						*/
/*----------------------------------------------*/

	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

	/**
	 * 時間帯OR曜日帯
	 */
	@PageScope
	public String groupName;

//	/**
//	 * 売上日別リスト（親画面ページ遷移ない為リスト使用）
//	 */
//	@PageScope
//	public List<AnalyzeDataDto> saleDayItems;

	/**
	 * 売上集計リスト
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * グラフ画像のパス
	 */
	@PageScope
	public String salChartImg;
	/**
	 * ツールチップマップタグ
	 */
	@PageScope
	public String salChartMap;

	/**
	 * ツールチップマップタグ名
	 */
	@PageScope
	public String salChartMapName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02154Logic hmma02154Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02154";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.hansokuUserDto.getCompanyCd()
				|| null == this.kijyunDateStart
				|| null == this.kijyunDateEnd
				|| null == this.selectGoodsId
				|| null == this.timely){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//基準日曜日セット
		this.weekTextStart = GrDate.getDayOfWeek( this.kijyunDateStart );
		this.weekTextEnd = GrDate.getDayOfWeek( this.kijyunDateEnd );
		//商品名取得
		this.selectGoodsName = this.hmma02154Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.selectGoodsId).getGdsGoodsName();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//時間帯別リスト
		this.saleDayItemsSet();

		//グラフの幅指定
		this.salesTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(400);
		this.salChartImg = this.salesTotalChartLogic.createTimelyDayChartJpeg(salesAddItems, tmpFolder, true,isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		return null;
	}

	private void saleDayItemsSet(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd =
			this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

//		//指定期間分の日付をリストに格納
//		this.saleDayItems = this.hmma02154Logic.setAnalyzeTermDate(
//				this.hansokuUserDto.getCompanyCd(),
//				GrDate.dateToTimestamp(this.kijyunDateStart),
//				GrDate.dateToTimestamp(this.kijyunDateEnd));
//
//		//集計
//		this.saleDayItems = this.hmma02154Logic.analyzeTargetDataByTimelyGoods(
//				this.hansokuUserDto.getCompanyCd(),
//				officeCd,
//				this.selectGoodsId,
//				this.timely,
//				this.saleDayItems);

		//検索条件セット
		SalesSKey skey = this.hmma02154Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				this.timely,
				this.kijyunDateStart,
				this.kijyunDateEnd,
				false,
				false,
				this.dispZeinuki);

		//集計
		this.salesAddItems = this.hmma02154Logic.getSalesAddByGoods(skey, this.selectGoodsId);
	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02153() {
//
//		//一覧画面に遷移
//		return Hmma02153Page.class;
//	}


	/**
	 * @return
	 */
	public String getSalChartImgSrc() {

		return 	"hmma02190.html" +
		"?printType=" + HmConst.PRINT_TYPE_BINARY +
		"&dataPath=" + this.salChartImg;
	}

	/**
	 * @return
	 */
	public String getSalChartImgUsemap() {

		return "#" + this.salChartMapName;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}
//
//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

}
