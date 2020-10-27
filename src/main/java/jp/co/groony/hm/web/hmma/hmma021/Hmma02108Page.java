/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 会計別売上－年別－グラフ
 * @author matuda
 */
public class Hmma02108Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ						*/
/*----------------------------------------------*/

	/**
	 * 内訳選択表示会計期間
	 */
	@PageScope
	public String selAccountingPeriodDsp;

	/**
	 * 内訳選択会計期間
	 */
	@PageScope
	public Integer selApNo;

	//------戻る対応START----------
	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/**
	 * 内訳選択区分[1:基準年 2:前年 ]
	 */
	@SubapplicationScope
	public String selYearKbn;
	//------戻る対応END----------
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
	public transient Hmma02108Logic hmma02108Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02108";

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
		if(null == this.selApNo
			|| null == this.schTenpoGroup){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//会計期間名設定
		this.selAccountingPeriodDsp = this.hmma02108Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.selApNo);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//グラフの幅指定
		this.salesTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(400);

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

//		this.salChartImg = this.salesTotalChartLogic.createMonthChartJpeg(
//				this.hmma02108Logic.getAnalyzeDataInfoYear(this.getHansokuUserDto().getCompanyCd(), officeCd, this.selApNo, isPosKbn(), this.dispZeinuki),
//				tmpFolder,isPosKbn(), this.dispZeinuki);
		this.salChartImg = this.salesTotalChartLogic.createMonthChartJpeg(
				this.outputRangeSelected ? this.hmma02108Logic.getAnalyzeDataInfoYear2(this.getHansokuUserDto().getCompanyCd(), officeCd, GrDate.timestampToDate(this.outputStartMonth), GrDate.timestampToDate(this.outputEndMonth), isPosKbn(), this.dispZeinuki) : this.hmma02108Logic.getAnalyzeDataInfoYear(this.getHansokuUserDto().getCompanyCd(), officeCd, this.selApNo, isPosKbn(), this.dispZeinuki),
				tmpFolder,isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		// グラフタイトル(対象月or範囲部分)
		this.selAccountingPeriodDsp = this.outputRangeSelected ? GrDate.timestampToStr(this.outputStartMonth, HmConst.FORMAT_YYYYMM) + "～" + GrDate.timestampToStr(this.outputEndMonth, HmConst.FORMAT_YYYYMM) : this.selAccountingPeriodDsp;

		return null;
	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	public Class doHmma02107() {
//
//		//一覧画面に遷移
//		return Hmma02107Page.class;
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
