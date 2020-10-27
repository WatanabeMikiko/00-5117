/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrFile;

/**
 * 商品別売上－月別－グラフ
 * @author matuda
 */
public class Hmma02116Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ(@SubapplicationScope)	*/
/*----------------------------------------------*/

	// ↓↓↓↓↓↓↓↓比較表期間↓↓↓↓↓↓↓↓
	/**
	 * 基準期間
	 */
	@PageScope
	public String hikakuDate1;
	/**
	 * 比較期間2
	 */
	@PageScope
	public String hikakuDate2;
	/**
	 * 比較期間3
	 */
	@PageScope
	public String hikakuDate3;
	// ↑↑↑↑↑↑↑↑比較表期間↑↑↑↑↑↑↑↑

/*----------------------------------------------*/
/* 親画面からのパラメータ(リンク)				*/
/*----------------------------------------------*/
	/**
	 * 区分コード（商品コード）
	 */
	@PageScope
	public String kbnCd;
	/**
	 * 基準１列目（販売数)
	 */
	@PageScope
	public Long salCnt1;
	/**
	 * 基準１列目（売上合計）
	 */
	@PageScope
	public Long salTotal1;
	/**
	 * 基準２列目（販売数)
	 */
	@PageScope
	public Long salCnt2;
	/**
	 * 基準２列目（売上合計）
	 */
	@PageScope
	public Long salTotal2;
	/**
	 * 基準３列目（販売数)
	 */
	@PageScope
	public Long salCnt3;
	/**
	 * 基準３列目（売上合計）
	 */
	@PageScope
	public Long salTotal3;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 区分名（商品名）
	 */
	@PageScope
	public String kbnName;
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

	//------save data start
//	/**
//	 * 一覧絞込みキー（商品グループ）　商品別
//	 */
//	@SubapplicationScope
//	public String schGoodsGroup;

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
	//------save data end

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02116Logic hmma02116Logic;

	/**
	 * 商品別売上ロジック
	 */
	public transient GoodsTotalChartLogic goodsTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02116";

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
		if(null == this.kbnCd){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//商品名の取得
		this.kbnName = this.hmma02116Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.kbnCd ).getGdsGoodsName();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//グラフの幅指定
		this.goodsTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.goodsTotalChartLogic.setChartHeight(400);
		this.salChartImg = this.goodsTotalChartLogic.goodsCreateChartJpeg(
				"期間",
				this.tmpFolder,
				this.salTotal1,
				this.salCnt1,
				this.hikakuDate1,
				this.salTotal2,
				this.salCnt2,
				this.hikakuDate2,
				this.salTotal3,
				this.salCnt3,
				this.hikakuDate3,
				null,
				null,
				null,
				null,
				null,
				null,
				"前月",
				"前年",
				null,
				null,
				true,
				this.dispZeinuki);
		this.salChartMap = this.goodsTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.goodsTotalChartLogic.getChartMapName();

		return null;
	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE )
//	public Class doHmma02115() {
//
//		//一覧画面に遷移
//		return Hmma02115Page.class;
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
