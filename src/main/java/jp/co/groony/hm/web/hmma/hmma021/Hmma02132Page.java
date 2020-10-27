/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 客層別売上－時間帯別－グラフ
 * @author matuda
 */
public class Hmma02132Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ						*/
/*----------------------------------------------*/

	/**
	 * 選択中消費者種別アイテムコード
	 */
	@PageScope
	public String selectSalConsumerKbn;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 選択中項目名
	 */
	@PageScope
	public String selectName;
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
	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/


	/**
	 * 売上時間別リスト（親画面ページ遷移ない為リスト使用）
	 */
	@PageScope
	public List<AnalyzeDataDto> timelyItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02132Logic hmma02132Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02132";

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
		if(null == this.kijyunDateStart ||
			null == this.kijyunDateEnd ||
			null == this.selectSalConsumerKbn ){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//基準日曜日セット
		this.weekTextStart = GrDate.getDayOfWeek( this.kijyunDateStart );
		this.weekTextEnd = GrDate.getDayOfWeek( this.kijyunDateEnd );
		//消費者区分取得
		/* Change start n.shinki 年代マスタの設定 */
//		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmCommonLogic.getItemName( HmConst.HCD_CONSUMER_KBN, this.selectSalConsumerKbn);
		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmma02132Logic.getConsumerKbnName( this.hansokuUserDto.getCompanyCd(), this.selectSalConsumerKbn);
		/* Change end n.shinki 年代マスタの設定 */

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//時間帯売上集計リストセット
		this.timelyItemsSet();

		//グラフの幅指定
		this.salesTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(400);
		this.salChartImg = this.salesTotalChartLogic.createTimelyChartJpeg(this.timelyItems, tmpFolder, false, true, false, false, isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		return null;
	}

	/**
	 * 時間帯売上リスト取得
	 */
	private void timelyItemsSet(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.timelyItems =
			this.hmma02132Logic.getAnalyzeTermTimely(
					this.hansokuUserDto.getCompanyCd(),
					officeCd,
					this.kijyunDateStart,
					this.kijyunDateEnd,
					null,
					this.selectSalConsumerKbn ,false, false, this.dispZeinuki);

	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	public Class doHmma02101() {
//
//		//一覧画面に遷移
//		return Hmma02101Page.class;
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

//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

}
