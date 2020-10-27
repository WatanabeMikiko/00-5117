/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 会計別売上－月別－グラフ
 * @author matuda
 */
public class Hmma02106Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ								*/
/*----------------------------------------------*/
	/**
	 * 内訳選択表示月('yyyy-MM')
	 */
	@PageScope
	public String selMonthlyDsp;

	/**
	 * 売上日別リスト（親画面ページ遷移ない為リスト使用）
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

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
	 * 内訳選択区分[1:基準月 2:前月 3:前年月 ]
	 */
	@SubapplicationScope
	public String selMonthlyKbn;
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
/* メンバ変数										*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02104Logic hmma02104Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02106";

/*----------------------------------------------*/
/* メソッド											*/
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
//		if(null == this.saleDayItems){
		if(null == this.selMonthlyDsp
			|| null == this.schTenpoGroup){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}
		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		//売上日別リスト取得
		this.saleDataSet();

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
		this.salChartImg = this.salesTotalChartLogic.createDayChartJpeg(this.salesAddItems, this.tmpFolder, isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		// グラフタイトル(対象月or範囲部分)
		this.selMonthlyDsp = this.outputRangeSelected ? GrDate.timestampToStr(this.outputStartDate, "yyyy/MM/dd") + "～" + GrDate.timestampToStr(this.outputEndDate, "yyyy/MM/dd") : this.selMonthlyDsp;

		return null;
	}

	/**
	 * 売上日別リスト取得
	 */
	public void saleDataSet()throws ParseException{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02104Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				null,
//				GrDate.strToDate3( this.selMonthlyDsp + "/01", "yyyy/MM/dd"),
//				GrDate.strToDate3( this.selMonthlyDsp + "/" + GrDate.monthEndDayByString(this.selMonthlyDsp ), "yyyy/MM/dd"),
				outputRangeSelected ? GrDate.timestampToDate(outputStartDate) : GrDate.strToDate3( this.selMonthlyDsp + "/01", "yyyy/MM/dd"),
				outputRangeSelected ? GrDate.timestampToDate(outputEndDate) : GrDate.strToDate3( this.selMonthlyDsp + "/" + GrDate.monthEndDayByString(this.selMonthlyDsp ), "yyyy/MM/dd"),
				true, false, this.dispZeinuki);

		//集計
		this.salesAddItems = this.hmma02104Logic.getSalesAdd(skey);

	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02105() {
//
//		//一覧画面に遷移
//		return Hmma02105Page.class;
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
