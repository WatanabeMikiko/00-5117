/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 客層別売上－会計月別－比較表グラフ
 * @author matuda
 */
public class Hmma02178Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ								*/
/*----------------------------------------------*/

	/**
	 *　選択月
	 */
	@PageScope
	public String selectMonth;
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
	public transient Hmma02178Logic hmma02178Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02178";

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
				|| null == this.selectMonth){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//商品別売上詳細の商品名取得
		if( this.goodsFlg )this.beforeKbnName = this.hmma02178Logic.getGoodsDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getGdsGoodsName();
		//担当別売上詳細の担当者名取得
		if( this.tantouFlg ){
			if( GrStr.isBlank(this.beforeKbnCd) ){
				this.beforeKbnName = this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null");
			}else{
				this.beforeKbnName = this.hmma02178Logic.getHansokuUserDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getHaUserName();
			}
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
		this.salesTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(400);
		this.salChartImg = this.salesTotalChartLogic.createHikakuChartJpeg(this.hikakuGraphItems, tmpFolder, "消費者種別", this.goodsFlg, !this.goodsFlg & this.tantouFlg, !this.goodsFlg & this.tantouFlg, this.isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		return null;
	}

	/**
	 * 比較グラフ取得
	 */
	private void hikakuGraphItemsSet(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		SalesSKey skey = new SalesSKey();
		//検索キーセット
		skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd());			//会社コード
		skey.setSchOfficeCd(officeCd);										//オフィスコード
		skey.setSchOpenMonth(this.selectMonth);								//検索営業月
		skey.setFormat(HmConst.FORMAT_YYYYMM);								//検索月フォーマット
		if( this.goodsFlg )skey.setSchSadGoodsId(this.beforeKbnCd);			//検索商品ＩＤ
		if( this.tantouFlg )skey.setSchSalKyaTantouCd(this.beforeKbnCd);	//検索顧客担当ＩＤ

		skey.setFirstAndRepeaterFlg(!this.goodsFlg & this.tantouFlg);		//新規・リピート取得フラグ（担当別の場合true）
		skey.setNominateFlg(!this.goodsFlg & this.tantouFlg);				//指名取得フラグ（担当別の場合true）
		skey.setIsZeinuki(this.dispZeinuki);								//税抜フラグ

		//比較グラフリスト取得
		this.hikakuGraphItems = this.hmma02178Logic.consumerKbnHikakuLisDataGraphSet( skey, this.goodsFlg );
	}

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
	/**
	 * 継承元の選択項目名
	 * @return
	 */
	public String getBeforeKbnDspStyle(){

		if( this.goodsFlg || this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

}
