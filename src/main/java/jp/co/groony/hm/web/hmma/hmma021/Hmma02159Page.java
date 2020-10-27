/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 商品別売上－会計年別－商品グラフ
 * @author matuda
 */
public class Hmma02159Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ								*/
/*----------------------------------------------*/

	/**
	 * 選択会計期間
	 */
	@PageScope
	public Integer selectApNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 内訳選択表示会計期間
	 */
	@PageScope
	public String selAccountingPeriodDsp;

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
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 比較グラフ
	 */
	@PageScope
	public List<SalesExpDto> hikakuGraphItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数										*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02159Logic hmma02159Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02159";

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
		if(null == this.hansokuUserDto.getCompanyCd()
				|| null == this.selectApNo
				|| null == this.schGoodsGroup ){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//会計期間名設定
		this.selAccountingPeriodDsp = this.hmma02159Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.selectApNo);

		//商品グループ名取得
		if( HmConst.GOSGROUP_OLD_VALUE.equals(this.schGoodsGroup) ){
			//過去の商品グループ名取得
			this.goodsGroupName = HmConst.GOSGROUP_OLD_LABEL;
		}else{
			//汎用マスター（会社用）TBLから商品グループ名取得
			this.goodsGroupName = this.hmma02159Logic.getCompanyItemText( this.hansokuUserDto.getCompanyCd(), HmConst.HCD_GOODS_GROUP, this.schGoodsGroup);
		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//比較表グラフデータ
		this.hikakuGraphItemsSet();

		//グラフの幅指定
		this.salesTotalChartLogic.setChartWidth(600);

		int h = 700;
		if( 35 < this.hikakuGraphItems.size() )h = this.hikakuGraphItems.size() * 20;
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(h);
		this.salChartImg = this.salesTotalChartLogic.createHikakuChartJpeg(this.hikakuGraphItems, tmpFolder, "商品名", true, false, false, this.isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		return null;
	}

	/**
	 * 比較グラフ取得
	 */
	private void hikakuGraphItemsSet(){

		//会計期間を取得
		AccountingPeriodDto apDto = this.hmma02159Logic.getAccountingPeriod(this.hansokuUserDto.getCompanyCd(),this.selectApNo);

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd =
			this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		/*
		SalesSKey skey = new SalesSKey();
		//検索キーセット
		skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd());	//会社コード
		skey.setSchOfficeCd(officeCd);								//オフィスコード
		skey.setStartOpenDate(apDto.getBeginning());//検索開始売上営業日（会計期間 期首）
		skey.setEndOpenDate(apDto.getEnding());//検索終了開始（会計期間 期末）
		skey.setSchGoodsGroup( this.schGoodsGroup == "" ? null : this.schGoodsGroup );//検索商品グループ
		this.hikakuGraphItems = this.hmma02159Logic.goodsHikakuListDataGraphSet(skey);
		*/

		String startTargetMonth = GrDate.dateToStr(apDto.getBeginning(), "yyyyMM");
		String endTargetMonth = GrDate.dateToStr(apDto.getEnding(), "yyyyMM");
		this.hikakuGraphItems = hmma02159Logic.goodsHikakuListDataGraphSet(
				hansokuUserDto.getCompanyCd(), officeCd, schGoodsGroup, startTargetMonth, endTargetMonth, this.dispZeinuki);
	}


//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02155() {
//
//		//一覧画面に遷移
//		return Hmma02155Page.class;
//	}


	/**
	 * @return
	 */
	public String getSalChartImgSrc() {

		return 	"hmma02190.html" +
		"?printType=" + HmConst.PRINT_TYPE_BINARY +
		"&dataPath=" + this.salChartImg;
		//return this.salChartImg;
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
