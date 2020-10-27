/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.sql.Date;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 商品別売上－日別－グラフ
 * @author matuda
 */
public class Hmma02114Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ(@SubapplicationScope)	*/
/*----------------------------------------------*/

	// ↓↓↓↓↓↓↓↓比較表日付↓↓↓↓↓↓↓↓
	/**
	 * 基準日
	 */
	@PageScope
	public Date hikakuDate1;
	/**
	 * 前日
	 */
	@PageScope
	public Date hikakuDate2;
	/**
	 * 前週
	 */
	@PageScope
	public Date hikakuDate3;
	/**
	 * 前月
	 */
	@PageScope
	public Date hikakuDate4;
	/**
	 * 前年
	 */
	@PageScope
	public Date hikakuDate5;
	// ↑↑↑↑↑↑↑↑比較表日付↑↑↑↑↑↑↑↑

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
	/**
	 * 基準４列目（販売数)
	 */
	@PageScope
	public Long salCnt4;
	/**
	 * 基準４列目（売上合計）
	 */
	@PageScope
	public Long salTotal4;
	/**
	 * 基準５列目（販売数)
	 */
	@PageScope
	public Long salCnt5;
	/**
	 * 基準５列目（売上合計）
	 */
	@PageScope
	public Long salTotal5;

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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02114Logic hmma02114Logic;

	/**
	 * 商品別売上ロジック
	 */
	public transient GoodsTotalChartLogic goodsTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02114";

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
		this.kbnName =
			this.hmma02114Logic.getGoodsDto(
					this.hansokuUserDto.getCompanyCd(),
					this.kbnCd ).getGdsGoodsName();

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
				GrDate.dateToStr(this.hikakuDate1, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate1 ) + ")",
				this.salTotal2,
				this.salCnt2,
				GrDate.dateToStr(this.hikakuDate2, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate2 ) + ")",
				this.salTotal3,
				this.salCnt3,
				GrDate.dateToStr(this.hikakuDate3, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate3 ) + ")",
				null,
				null,
				null,
				this.salTotal5,
				this.salCnt5,
				GrDate.dateToStr(this.hikakuDate5, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate5 ) + ")",
				"前日",
				"前週",
				"前月",
				"前年",
				true,
				this.dispZeinuki);
		this.salChartMap = this.goodsTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.goodsTotalChartLogic.getChartMapName();

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE )
	public Class doHmma02113() {

		//一覧画面に遷移
		return Hmma02113Page.class;
	}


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
