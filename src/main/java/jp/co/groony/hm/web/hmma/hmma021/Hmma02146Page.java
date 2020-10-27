/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 売上分析(曜日別)
 * @author matuda
 */
public class Hmma02146Page extends Hmma021Page {

/*----------------------------------------------*/
/* 親画面からのパラメータ						*/
/*----------------------------------------------*/


	/**
	 * 選択中顧客担当コード(販促ユーザーID)
	 */
	@PageScope
	public String selectHaUserId;

	/**
	 * 選択中消費者種別コード（汎用マスター　アイテムコード）
	 */
	@SubapplicationScope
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
	 * ～
	 */
	@PageScope
	public String kara = "～";

	/**
	 * 売上日別リスト
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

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
	public transient Hmma02146Logic hmma02146Logic;

	/**
	 * 売上集計ロジック
	 */
	public transient SalesTotalChartLogic salesTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02146";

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
				|| null == this.weekCd
			//	|| null == this.weekText
				|| null == this.schTenpoGroup
				){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択曜日取得
		this.weekText = this.hmma02146Logic.getWeekText( Integer.valueOf( this.weekCd ));

		//選択販促ユーザをDBから取得
		if( !GrStr.isBlank(this.selectHaUserId) )this.selectName = this.hmma02146Logic.getHansokuUserDto(this.hansokuUserDto.getCompanyCd(), this.selectHaUserId).getHaUserName();
		//選択消費者種別取得
		/* Change start n.shinki 年代マスタの設定 */
//		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmCommonLogic.getItemName(HmConst.HCD_CONSUMER_KBN, this.selectSalConsumerKbn );
		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmma02146Logic.getConsumerKbnName( this.hansokuUserDto.getCompanyCd(), this.selectSalConsumerKbn);
		/* Change end n.shinki 年代マスタの設定 */

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//売上日別リスト取得
		this.saleDayItemsSet();
		//グラフの幅指定
		this.salesTotalChartLogic.setChartWidth(800);
		//グラフの縦指定
		this.salesTotalChartLogic.setChartHeight(400);
		this.salChartImg = this.salesTotalChartLogic.createWeeklyDayChartJpeg(salesAddItems, tmpFolder, false, isPosKbn(), this.dispZeinuki);
		this.salChartMap = this.salesTotalChartLogic.getChartMapTag();
		this.salChartMapName = this.salesTotalChartLogic.getChartMapName();

		return null;
	}

	/**
	 * 売上日別リスト生成
	 */
	private void saleDayItemsSet(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02146Logic.setSkeyByWeek(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				this.weekCd,
				this.kijyunDateStart,
				this.kijyunDateEnd,
				true,
				true,
				this.dispZeinuki);
		skey.setSchSalKyaTantouCd( GrStr.isBlank( this.selectHaUserId ) ? null : this.selectHaUserId );
		skey.setSchSalConsumerKbn( GrStr.isBlank( this.selectSalConsumerKbn ) ? null : this.selectSalConsumerKbn );

		//集計
		this.salesAddItems = this.hmma02146Logic.getSalesAdd(skey);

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

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * 選択項目名表示制御
	 * @return 選択項目が有る場合表示（担当者別・客層別からリンク）
	 */
	public String getSelectNameDspStyle(){

		if( !GrStr.isBlank(this.selectName ) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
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

}
