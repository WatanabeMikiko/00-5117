/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 来店動機分析 グラフ出力
 * @author ootsubo
 *
 */
public class Hmma02252GraphPage extends Hmma022Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02252GraphLogic hmma02252GraphLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02252Graph";

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndPara;

	/**
	 * 年代種別コード
	 */
	@SubapplicationScope
	public String generationKbn;

	/**
	 * 商品ID（保持用）
	 */
	@SubapplicationScope
	public String mcGoodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 顧客性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 数値表示フラグ
	 */
	@SubapplicationScope
	public boolean numberDspFlg;

	/**
	 * 表示来店動機（初回、会計時）
	 *
	 * 0:会計時来店動機のみ
	 * 1:初回来店動機のみ
	 * 2:初回と会計時の来店動機
	 */
	@PageScope
	public String doukiSelectKbn;
/*----------------------------------------------*/
/* グラフ項目									*/
/*----------------------------------------------*/
	/**
	 * グラフ画像パス
	 */
	@PageScope
	public String graphImgPath;

	/**
	 * 指定期間内の売上の有無
	 */
	@PageScope
	public boolean termSalesFlg;

	/**
	 * 分析開始日の曜日
	 */
	@PageScope
	public String stratWeekCd;

	/**
	 * 分析終了日の曜日
	 */
	@PageScope
	public String endWeekCd;

	/**
	 * グラフ名
	 */
	@PageScope
	private String chartMapName;

	/**
	 * ツールチップマップタグ
	 */
	@PageScope
	public String orderCntChartMap;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<Hmma02252GraphPage> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		// 数字表示フラグ
		this.numberDspFlg = true;

		// グラフ作成
		//this.create();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 * @throws IOException
	 */
	public Class<Hmma02252GraphPage> prerender() throws IOException, ParseException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// グラフ作成
		this.create();

		return null;
	}

	/**
	 * 画面権限チェック
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * グラフ画像格納 一時フォルダ設定
	 * @param page
	 * @return
	 * @throws IOException
	 */
	private String setTmpFolder( final String nowDate, final String randStr ) throws IOException {

		// チャートtempフォルダの作成
		String tmpFolder =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			HmConst.RAITEN_DOUKI_CHART_FOLDER_NAME +
			File.separator +
			"temp" +
			File.separator +
			nowDate + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			randStr;

		// tmpフォルダの削除
		GrFile.del( tmpFolder );

		return tmpFolder;
	}

/*----------------------------------------------*/
/* 画面操作イベントメソッド						*/
/*----------------------------------------------*/
	/**
	 * グラフ作成メソッド
	 * @return
	 * @throws ParseException
	 */
	@SuppressWarnings("unchecked")
	private Class<Hmma02252GraphPage> create() throws IOException, ParseException {

		// 選択された年代を取得
		if( GrStr.isBlank( this.generationKbn ) == true ) {
			this.generationKbn = null;
		}

		// 選択された商品情報を取得
		if( GrStr.isBlank( this.mcGoodsId ) == true ) {
			this.mcGoodsId = null;
		}

		// 店舗グループ区分を取得する
		TenpoGroupDto dtoTenpoGroup = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf( this.schTenpoGroup ));

		// 選択店舗グループ名取得
		if(null != dtoTenpoGroup)
			this.selectTenpoGroupName = dtoTenpoGroup.getTenpoGroupName();

		// 指定期間表示用 曜日取得
		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);
		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		List<Object> ret = null;
		// 店舗グループまたは全店
		if(null == dtoTenpoGroup.getTenpoGroupKbn()
				|| HmConst.TENPO_GROUP_KBN_ALL.equals(dtoTenpoGroup.getTenpoGroupKbn())) {

			// 指定条件における売上データの有無
			this.termSalesFlg = this.hmma02252GraphLogic.isTermSalesTenpoGroup( this );
			if( this.termSalesFlg == false ) {
				return null;
			}

			// 来店動機集計取得
			ret = this.hmma02252GraphLogic.getDoukiDataListByTenpoGroup( this);
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo( Integer.valueOf( this.schTenpoGroup ) );

			// 指定条件における売上データの有無
			this.termSalesFlg = this.hmma02252GraphLogic.isTermSales( this, officeCd );
			if( this.termSalesFlg == false ) {
				return null;
			}

			// 来店動機集計取得
			ret = this.hmma02252GraphLogic.getDoukiDataList( this, officeCd );
		}

		// 選択されている性別の集計データを取得
		List<CHanyouMastDto> dataTotalItems = (List<CHanyouMastDto>)ret.get(0);

		// グラフ画像格納パス生成
		String nowDate = GrDate.getSysDateTimeStr( "yyMMddHHmmssSSS" );
		String randStr = GrStr.getRandomStr();
		String tmpFolder = this.setTmpFolder( nowDate, randStr );

		// グラフ作成
		String fileName = this.hmma02252GraphLogic.createSimpleChartJpeg( this, dataTotalItems, tmpFolder );

		this.chartMapName = this.hmma02252GraphLogic.getChartMapName();
		this.orderCntChartMap = this.hmma02252GraphLogic.getChartMapTag();

		// グラフ格納tempフォルダの作成
		this.graphImgPath =
			HmConst.RAITEN_DOUKI_CHART_FOLDER_NAME +
			"/" +
			"temp" +
			"/" +
			nowDate + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			randStr + "/" +
			fileName;

		return null;
	}

	/**
	 * 性別[男性]のみのグラフ表示
	 * @return
	 * @throws ParseException
	 * @throws Exception
	 */
	public Class<Hmma02252GraphPage> doMan() throws IOException, ParseException {

		// 性別設定
		this.kyaSex = "1";


		//prerender()で実行する
		// グラフ作成
		//this.create();

		return null;
	}

	/**
	 * 性別[女性]のみのグラフ表示
	 * @return
	 * @throws ParseException
	 * @throws Exception
	 */
	public Class<Hmma02252GraphPage> doWoman() throws IOException, ParseException {

		// 性別設定
		this.kyaSex = "2";


		//prerender()で実行する
		// グラフ作成
		//this.create();

		return null;
	}

	/**
	 * 性別[その他]のみのグラフ表示
	 * @return
	 * @throws ParseException
	 * @throws Exception
	 */
	public Class<Hmma02252GraphPage> doOther() throws IOException, ParseException {

		// 性別設定
		this.kyaSex = "9";


		//prerender()で実行する
		// グラフ作成
		//this.create();

		return null;
	}

	/**
	 * 性別[全体]のグラフ表示
	 * @return
	 * @throws ParseException
	 * @throws Exception
	 */
	public Class<Hmma02252GraphPage> doAll() throws IOException, ParseException {

		// 性別設定
		this.kyaSex = null;


		//prerender()で実行する
		// グラフ作成
		//this.create();

		return null;
	}

	/**
	 * 数値表示切り換え
	 * @return
	 * @throws IOException
	 */
	public Class<Hmma02252GraphPage> doNumber() throws Exception{

		if( this.numberDspFlg == true ) {
			// 数値非表示
			this.numberDspFlg = false;
		}else{
			// 数値表示
			this.numberDspFlg = true;
		}


		//prerender()で実行する
		// グラフ作成
		//this.create();

		return null;

	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 男性ボタン class
	 */
	public String getmanBtnStyleClass() {
		return this.kyaSex != null && this.kyaSex.equals("1") ? "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}

	/**
	 * 女性ボタン class
	 */
	public String getwomanBtnStyleClass() {
		return this.kyaSex != null && this.kyaSex.equals("2") ? "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}

	/**
	 * その他ボタン class
	 */
	public String getotherBtnStyleClass() {
		return this.kyaSex != null && this.kyaSex.equals("9") ? "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}

	/**
	 * 全体ボタン class
	 */
	public String getallBtnStyleClass() {
		return this.kyaSex == null ? "btn_s btn_6c_s_disabled " :"btn_s btn_6c_s";
	}

	/**
	 * 数値ボタンの表示名
	 */
	public String getNumberDspName(){
		return this.numberDspFlg ? "数字の非表示" : "数字の表示" ;
	}

	/**
	 * グラフ画像URL
	 * @return
	 */
	public String getGraphImgPathSrc() {

		return "hmma02299.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.graphImgPath;
	}

	/**
	 * Usemap設定
	 * @return
	 * @throws IOException
	 */
	public String getGraphImgPathUsemap() {

		return "#" + this.chartMapName;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * 商品の絞込みの有無
	 */
	public boolean isGoodsSelected() {

		if( GrStr.isBlank( this.mcGoodsId ) == true ) {
			return false;
		} else {
			return true;
		}
	}
}
