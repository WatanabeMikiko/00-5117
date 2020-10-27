/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 商品別売上時間帯＞営業日詳細
 *
 * @author matuda
 */
public class Hmma02153Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） 			*/
	/*----------------------------------------------*/

	/**
	 * 時間帯　時間別
	 */
	@PageScope
	public Integer timelyTemp;

	/**
	 * 選択中商品名　商品別＞時間別・商品別＞曜日別
	 */
	@PageScope
	public String selectGoodsName;
	/**
	 * 選択中商品ＩＤ 商品別＞時間別・商品別＞曜日別
	 */
	@PageScope
	public String selectGoodsId;
	/**
	 * 販売数(小計)　商品別＞時間別・商品別＞曜日別
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSadAmount;
	/**
	 * 購入金額(小計)　時間別・曜日別
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalTotal;

	/*----------------------------------------------*/
	/* 子画面との連携項目 */
	/*----------------------------------------------*/
//	/**
//	 * サブウインドウの戻り先
//	 */
//	@SubapplicationScope
//	public Class windowRetPage2;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02153";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

	/**
	 * 時間帯OR曜日帯
	 */
	@SubapplicationScope
	public String groupName;

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 日別のIndex
	 */
	@PageScope
	public int salesAddIndex;
//
//	/**
//	 * 売上日別リスト
//	 */
//	@SubapplicationScope
//	public List<AnalyzeDataDto> saleDayItems;

//	/**
//	 * 売上日時
//	 */
//	@SubapplicationScope
//	@TimestampConverter(pattern = "yyyy/MM/dd")
//	public Timestamp upSalesDate;

	/**
	 * 売上集計リスト
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

	/**
	 * 売上営業日
	 */
	public Date openDate;

	/**
	 * 休日フラグ
	 */
	@PageScope
	public boolean holidayFlg;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 販売数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSadAmount;

	/**
	 * 購入金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalTotal;

	// ↑↑↑↑↑↑↑内訳合計↑↑↑↑↑↑↑
	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;

	/**
	 *
	 */
	public String weekText;
	/**
	 *
	 */
	public String weekCd;
	/**
	 *
	 */
	public String holidayColumnName;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 検索条件をリスト内から選択した事を示すフラグ()
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02153Logic hmma02153Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		 // 画面権限のチェック
		 if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd()
				|| null == this.kijyunDateStart
				|| null == this.kijyunDateEnd
				|| null == this.selectGoodsId
				|| null == this.timely
				|| null == this.sumSadAmount
				|| null == this.sumSalTotal)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//基準日曜日セット
		this.weekTextStart = GrDate.getDayOfWeek( this.kijyunDateStart );
		this.weekTextEnd = GrDate.getDayOfWeek( this.kijyunDateEnd );

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//商品名取得
		this.selectGoodsName = this.hmma02153Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.selectGoodsId).getGdsGoodsName();
//		// 戻り値セット
//		this.windowRetPage2 = Hmma02153Page.class;

		//親画面からのパラメータセット（内訳リスト同一変数名対応）
		this.totalSadAmount = this.sumSadAmount;
		this.totalSalTotal = this.sumSalTotal;
		//休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");
		if( null != this.timely ){
			this.groupName = timely.toString() + "時台";
			//ダイナミックプロパティでNullになるので別に確保
			this.timelyTemp = this.timely;
		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// 検索
		this.serch();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 検索一覧取得処理
	 */
	private void serch() {

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd =
			this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

//		//指定期間分の日付をリストに格納
//		this.saleDayItems = this.hmma02153Logic.setAnalyzeTermDate(
//				this.hansokuUserDto.getCompanyCd(),
//				GrDate.strToDate3(this.kijyunDateStart),
//				GrDate.dateToTimestamp(this.kijyunDateEnd));
//
//		//集計
//		this.saleDayItems = this.hmma02153Logic.analyzeTargetDataByTimelyGoods(
//				this.hansokuUserDto.getCompanyCd(),
//				officeCd,
//				this.selectGoodsId,
//				this.timely,
//				this.saleDayItems);
//
//		//最大売上高セット
//		this.max1 = this.hmma02153Logic.getMax1();

		//検索条件セット
		SalesSKey skey = this.hmma02153Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				this.timely,
				this.kijyunDateStart,
				this.kijyunDateEnd,
				false,
				false,
				this.dispZeinuki);

		//集計
		this.salesAddItems = this.hmma02153Logic.getSalesAddByGoods(skey, this.selectGoodsId);

		//売上高最大値セット
		this.max1 = this.hmma02153Logic.getSalesAddMaxByGoods(skey, this.selectGoodsId).getSumSalTotal();
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfに最大値セット
		this.hmma02153Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02153Logic.setTotalSalTotal(this.sumSalTotal);
		this.hmma02153Logic.setTotalSadAmount(this.sumSadAmount);
		//pdfデータ生成
		int table_width[] = null;
		table_width = new int[]{25,25,25};
		//タイトル用期間
		String kikan = GrDate.dateToStr(this.kijyunDateStart, "yyyy/MM/dd") + this.kara + GrDate.dateToStr(this.kijyunDateEnd, "yyyy/MM/dd");
		//タイトル用選択中項目名
		String selectNameTitle;
		if(this.selectGoodsName != null){
			selectNameTitle = this.selectGoodsName + " ";
		}else{
			selectNameTitle = "";
		}
//		休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		this.hmma02153Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				this.holidayColumnName,
				tmpFolder,
				selectNameTitle + this.timely +  "時台 売上集計会計時間帯詳細一覧"  + kikan + "（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" ,
				this.salesAddItems ,
				8,
				3,
				table_width);
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * データ表示カラムのスタイル
	 * @return
	 */
	public String getDataColumn1Style(){

		if( this.holidayFlg ){
			//休業日
			return "text-align: center;";
		}else{
			return "";
		}

	}

	/**
	 * データ表示カラムのスタイル
	 * @return
	 */
	public String getDataColumn1Colspan(){

		if( this.holidayFlg ){
			//休業日
			return "3";
		}else{
			return "1";
		}

	}

	/**
	 * 休業日項目表示設定
	 * @return
	 */
	public String getHolidayColumnNameStyle(){

		if( this.holidayFlg ){
			//表示
			return "text-align: center;";
		}else{
			//非表示
			return "display:none;";
		}
	}
	/**
	 * 販売数表示設定
	 * @return
	 */
	public String getSumSadAmountStyle(){

		if( this.holidayFlg ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}
	}
	/**
	 * 詳細表示設定
	 * @return
	 */
	public String getDataColumn2Style(){

		if( this.holidayFlg ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "text-align: center;";
		}
	}
	/**
	 * 売上高表示設定
	 * @return
	 */
	public String getDataColumn3Style(){

		if( this.holidayFlg ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}
	}
	/**
	 * 会計別集計（商品別）onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02152Onclick(){

		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_GOODS_SALES_DAY +
			"('" + GrDate.dateToStr( this.salesAddItems.get(this.salesAddIndex).getOpenDate(), "yyyy/MM/dd" ) +
			"', '" + this.timelyTemp + "' )";

	}

	/**
	 * 詳細画面遷移ボタン（時間帯売上リスト）
	 * @return
	 */
	public String getDoHmma02152Style(){

		if( this.salesAddItems.get(this.salesAddIndex).getSumSadAmount().longValue() != 0 ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleDayrowStyleClass() {

		String ret = "";

		if(this.holidayFlg){
		return HmConst.CLASS_TABLE_HOLIDAY;
		}

		//最大値
		if( !new Long( 0 ).equals( this.max1 ) && this.salesAddItems.get(this.salesAddIndex).getSumSalTotal().equals(this.max1) )ret += HmConst.CLASS_TR_MAX;
		//奇数行
		else if(( this.salesAddIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;


//		//最大値取得
//		if( null != this.max1 && this.salesAddItems.get(this.salesAddIndex).getSumSadAmount().equals(this.max1) )return HmConst.CLASS_MAX;
//		if(this.holidayFlg){
//			return HmConst.CLASS_HOLIDAY;
//		}
//		return (salesAddIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN
//				: HmConst.CLASS_ODD;
	}
	/**
	 * 表示日付のカラー設定
	 * @return
	 */
	public String getSalDateFontStyleClass() {

		//休業日
		if( this.holidayFlg )return HmConst.CLASS_HOLIDAY;

		//土曜日
		if( this.weekCd.endsWith(HmConst.WEEK_SATURDAY) )return HmConst.CLASS_SATURDAY;

		//日曜日
		if( this.weekCd.endsWith(HmConst.WEEK_SUNDAY) )return HmConst.CLASS_SUNDAY;

		//営業日
		return "";
	}



//	/**
//	 * HMMN用のレイアウトHTML指定
//	 *
//	 * @return
//	 */
//	public String getLayout() {
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

}
