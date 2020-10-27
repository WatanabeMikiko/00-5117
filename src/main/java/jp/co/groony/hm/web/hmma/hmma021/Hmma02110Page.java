/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 会計別売上－曜日別－グラフ
 * @author matuda
 */
public class Hmma02110Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ						*/
/*----------------------------------------------*/

	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

	/**
	 * 会計曜日リスト（親画面ページ遷移ない為リスト使用）
	 */
	@PageScope
	public List<AnalyzeDataDto> weeklyItems;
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
/* メンバ変数										*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02110Logic hmma02110Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02110";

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


		// 画面入力パラメータチェック
		if (null == this.kijyunDateStart
				|| null == this.kijyunDateEnd
				|| null == this.week
				|| null == this.schTenpoGroup) {
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//基準日曜日セット
		this.weekTextStart = GrDate.getDayOfWeek( this.kijyunDateStart );
		this.weekTextEnd = GrDate.getDayOfWeek( this.kijyunDateEnd );

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//会計曜日リストセット
		this.weeklyItemsSet();

		//グラフの幅指定
		this.salesTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(400);
		this.salChartImg = this.salesTotalChartLogic.createWeeklyChartJpeg(weeklyItems, tmpFolder, false, false, true, isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		return null;
	}

	/**
	 * 会計曜日リストセット
	 */
	private void weeklyItemsSet(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.weeklyItems =
			this.hmma02110Logic.getAnalyzeTermWeekly(this.hansokuUserDto.getCompanyCd(), officeCd, this.kijyunDateStart, this.kijyunDateEnd, this.week, null, null ,true, false, this.dispZeinuki);

	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	public Class doHmma02109() {
//
//		//一覧画面に遷移
//		return Hmma02109Page.class;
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
