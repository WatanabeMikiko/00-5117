/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.sql.Date;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 客層別売上－日別－グラフ
 * （商品別売上－日別・担当別売上－日別の詳細画面兼用）
 * @author matuda
 */
public class Hmma02134Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ(リンク)				*/
/*----------------------------------------------*/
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
	/**
	 * 区分コード（商品コード）
	 */
	@PageScope
	public String kbnCd;
	/**
	 * 区分名（客層）
	 */
	@PageScope
	public String kbnName;

	/**
	 *  基準１列目（来店組数）
	 */
	@PageScope
	public Long groupCount1;

	/**
	 *  基準１列目（来店人数）
	 */
	@PageScope
	public Long headCount1;

	/**
	 * 基準１列目（新規）
	 */
	@PageScope
	public Long firstHeadCount1;
	/**
	 * 基準１列目（リピート）
	 */
	@PageScope
	public Long repeaterHeadCount1;
	/**
	 * 基準１列目（指名数）
	 */
	@PageScope
	public Long nominateCount1;

	/**
	 * 基準１列目（販売数）
	 */
	@PageScope
	public Long salCnt1;

	/**
	 * 基準１列目（売上合計）
	 */
	@PageScope
	public Long salTotal1;

	/**
	 * ２列目（来店組数）
	 */
	@PageScope
	public Long groupCount2;

	/**
	 * ２列目（来店人数）
	 */
	@PageScope
	public Long headCount2;

	/**
	 * ２列目（新規）
	 */
	@PageScope
	public Long firstHeadCount2;
	/**
	 * ２列目（リピート）
	 */
	@PageScope
	public Long repeaterHeadCount2;
	/**
	 * ２列目（指名数）
	 */
	@PageScope
	public Long nominateCount2;

	/**
	 * ２列目（販売数）
	 */
	@PageScope
	public Long salCnt2;

	/**
	 * ２列目（売上合計）
	 */
	@PageScope
	public Long salTotal2;

	/**
	 * ２列目（比較割合）
	 */
	@PageScope
	public Long salPercent2;

	/**
	 * ３列目（来店組数）
	 */
	@PageScope
	public Long groupCount3;

	/**
	 * ３列目（来店人数）
	 */
	@PageScope
	public Long headCount3;

	/**
	 * ３列目（新規）
	 */
	@PageScope
	public Long firstHeadCount3;
	/**
	 * ３列目（リピート）
	 */
	@PageScope
	public Long repeaterHeadCount3;
	/**
	 * ３列目（指名数）
	 */
	@PageScope
	public Long nominateCount3;

	/**
	 * ３列目（販売数）
	 */
	@PageScope
	public Long salCnt3;

	/**
	 * ３列目（売上合計）
	 */
	@PageScope
	public Long salTotal3;

	/**
	 * ３列目（比較割合）
	 */
	@PageScope
	public Long salPercent3;

//	/**
//	 * ４列目（来店組数））
//	 */
//	@PageScope
//	public Long GroupCount4;
//
//	/**
//	 * ４列目（来店人数））
//	 */
//	@PageScope
//	public Long headCount4;
//
//	/**
//	 * ４列目（新規）
//	 */
//	@PageScope
//	public Long firstHeadCount4;
//	/**
//	 * ４列目（リピート）
//	 */
//	@PageScope
//	public Long repeaterHeadCount4;
//	/**
//	 * ４列目（指名数）
//	 */
//	@PageScope
//	public Long nominateCount4;
//
//	/**
//	 * ４列目（販売数）
//	 */
//	@PageScope
//	public Long salCnt4;
//
//	/**
//	 * ４列目（売上合計）
//	 */
//	@PageScope
//	public Long salTotal4;
//
//	/**
//	 * ４列目（比較割合）
//	 */
//	@PageScope
//	public Long salPercent4;

	/**
	 * ５列目（来店組数）
	 */
	@PageScope
	public Long groupCount5;

	/**
	 * ５列目（来店数）
	 */
	@PageScope
	public Long headCount5;

	/**
	 * 基準５列目（新規）
	 */
	@PageScope
	public Long firstHeadCount5;
	/**
	 * 基準５列目（リピート）
	 */
	@PageScope
	public Long repeaterHeadCount5;
	/**
	 * 基準５列目（指名数）
	 */
	@PageScope
	public Long nominateCount5;

	/**
	 * ５列目（販売数）
	 */
	@PageScope
	public Long salCnt5;

	/**
	 * ５列目（売上合計）
	 */
	@PageScope
	public Long salTotal5;

	/**
	 * ５列目（比較割合）
	 */
	@PageScope
	public Long salPercent5;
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
	public transient Hmma02134Logic hmma02134Logic;

	/**
	 * 商品別売上ロジック
	 */
	public transient GoodsTotalChartLogic goodsTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02134";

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
		if( null == this.kbnCd ){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//客層別名の取得
		if( GrStr.isBlank(this.kbnCd) ){
			//年齢未登録会員
			this.kbnName = this.hmCommonLogic.getStrParam( null, null, "hmma021.null.consumerKbn");
		}else{
			//消費者種別名取得
			/* Change start n.shinki 年代マスタの設定 */
//			this.kbnName = hmCommonLogic.getItemName( HmConst.HCD_CONSUMER_KBN, this.kbnCd );
			this.kbnName = this.hmma02134Logic.getConsumerKbnName( this.hansokuUserDto.getCompanyCd(), this.kbnCd );
			/* Change end n.shinki 年代マスタの設定 */
		}
		//商品別売上詳細の商品名取得
		if( this.goodsFlg )this.beforeKbnName = this.hmma02134Logic.getGoodsDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getGdsGoodsName();
		//担当別売上詳細の担当者名取得
		if( this.tantouFlg ){
			if( GrStr.isBlank(this.beforeKbnCd) ){
				this.beforeKbnName = this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null");
			}else{
				this.beforeKbnName = this.hmma02134Logic.getHansokuUserDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getHaUserName();
			}
		}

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
		//this.salChartImg = this.goodsTotalChartLogic.create02134ChartJpeg( this );

		this.salChartImg = this.goodsTotalChartLogic.hikakuCreateChartJpeg(
				"会計日",
				this.tmpFolder,
				this.salTotal1,
				this.groupCount1,
				this.headCount1,
				this.firstHeadCount1,
				this.repeaterHeadCount1,
				this.nominateCount1,
				GrDate.dateToStr(this.hikakuDate1, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate1 ) + ")",
				this.salTotal2,
				this.groupCount2,
				this.headCount2,
				this.firstHeadCount2,
				this.repeaterHeadCount2,
				this.nominateCount2,
				GrDate.dateToStr(this.hikakuDate2, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate2 ) + ")",
				this.salTotal3,
				this.groupCount3,
				this.headCount3,
				this.firstHeadCount3,
				this.repeaterHeadCount3,
				this.nominateCount3,
				GrDate.dateToStr(this.hikakuDate3, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate3 ) + ")",
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				this.salTotal5,
				this.groupCount5,
				this.headCount5,
				this.firstHeadCount5,
				this.repeaterHeadCount5,
				this.nominateCount5,
				GrDate.dateToStr(this.hikakuDate5, "yy/MM/dd") + "(" + GrDate.getDayOfWeek( this.hikakuDate5 ) + ")",
				"前日",
				"前週",
				"前月",
				"前年",
				this.salCnt1,
				this.salCnt2,
				this.salCnt3,
				null,
				this.salCnt5,
				this.goodsFlg,
				this.tantouFlg,
				this.isPosKbn(),
				this.dispZeinuki);
		this.salChartMap = this.goodsTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.goodsTotalChartLogic.getChartMapName();

		return null;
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
