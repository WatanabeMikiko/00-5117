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
 * 売上管理－商品別売上－会計日別
 *
 * @author matuda
 */
public class Hmma02155Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） */
	/*----------------------------------------------*/

	/**
	 * 時間帯　時間別
	 */
	@PageScope
	public Integer timely;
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

	/**
	 * 曜日コード(詳細画面へのパラメータ) 曜日別
	 */
	@PageScope
	public String weekCd;

	/**
	 * 曜日テキスト 曜日別
	 */
	@PageScope
	public String weekText;

	/*----------------------------------------------*/
	/* 子画面との連携項目 */
	/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage2;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02155";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 日別のIndex
	 */
	@PageScope
	public int salesAddIndex;

//	/**
//	 * 売上日別リスト
//	 */
//	@SubapplicationScope
//	public List<AnalyzeDataDto> saleDayItems;
//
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
	 * 休業日
	 */
	public String holliday;

	/**
	 * 休業日項目名
	 */
	@PageScope
	public String holidayColumnName;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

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
	public transient Hmma02155Logic hmma02155Logic;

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
				|| null == this.weekCd
//				|| null == this.weekText
				|| null == this.sumSadAmount
				|| null == this.sumSalTotal)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//商品名取得
		this.selectGoodsName = this.hmma02155Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.selectGoodsId).getGdsGoodsName();
		//選択曜日取得
		this.weekText = this.hmma02155Logic.getWeekText( Integer.valueOf( this.weekCd ));

		// 戻り値セット
		this.windowRetPage2 = Hmma02155Page.class;
		//休業日表示項目取得
		this.holliday = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");
		//親画面からのパラメータセット（内訳リスト同一変数名対応）
		this.totalSadAmount = this.sumSadAmount.longValue();
		this.totalSalTotal = this.sumSalTotal.longValue();
		// 検索
		this.serch();

		//休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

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

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() {

		// 購入履歴取得
		this.serch();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 *
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch() {

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd =
			this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

//		//指定期間分の日付をリストに格納
//		this.saleDayItems = this.hmma02155Logic.setAnalyzeTermDateByWeek(
//				this.hansokuUserDto.getCompanyCd(),
//				GrDate.dateToTimestamp(this.kijyunDateStart),
//				GrDate.dateToTimestamp(this.kijyunDateEnd),
//				this.weekCd );
//
//		//集計
//		this.saleDayItems = this.hmma02155Logic.analyzeTargetDataByWeeklyGoods(
//				this.hansokuUserDto.getCompanyCd(),
//				officeCd,
//				this.selectGoodsId,
//				this.weekCd,
//				this.saleDayItems);
//
//		//最大売上高セット
//		this.max1 = this.hmma02155Logic.getMax1();

		//検索条件セット
		SalesSKey skey = this.hmma02155Logic.setSkeyByWeek(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				this.weekCd,
				this.kijyunDateStart,
				this.kijyunDateEnd,
				false,
				false,
				this.dispZeinuki);

		//集計
		this.salesAddItems = this.hmma02155Logic.getSalesAddByWeek(skey, this.selectGoodsId);

		//売上高最大値セット
		this.max1 = this.hmma02155Logic.getSalesAddMaxByWeek(skey, this.selectGoodsId).getSumSalTotal();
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
		this.hmma02155Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02155Logic.setTotalSalTotal(this.sumSalTotal);
		this.hmma02155Logic.setTotalSadAmount(this.sumSadAmount);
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
		this.holliday = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		this.hmma02155Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				this.holliday,
				tmpFolder,
				selectNameTitle + this.weekText +  "曜日売上集計詳細一覧"  + kikan + "（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" ,
				salesAddItems,
				8,
				3,
				table_width);
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * グラフ画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE)
	public Class<?> doHmma02156() {

		return Hmma02156Page.class;
	}



	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02152Onclick(){

		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_GOODS_SALES_DAY +
			"('" + GrDate.dateToStr( this.salesAddItems.get(this.salesAddIndex).getOpenDate(), "yyyy/MM/dd" ) +
			"'," + this.timely + ")";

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
			return "display:none";
		}

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleDayrowStyleClass() {

		String ret = "";

		//最大値取得
//		if( null != this.max1 && this.salesAddItems.get(this.salesAddIndex).getSumSadAmount().equals(this.max1) )
//			return HmConst.CLASS_MAX;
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

	/**
	 *
	 */
	public String getCellDisprowStyle(){

		return this.holidayFlg == true ? "display:none" : "display:inline";
	}

	/**
	 *
	 */
	public String getSadAmountrowStyle(){
		return this.holidayFlg != true ? "display:none" : "display:inline";
	}


	/**
	 *
	 */
	public String gethollidayColColspan(){

		return this.holidayFlg == true ? "2" : "1";
	}
	/**
	 *
	 */
	public String getHollidayColStyle(){
		return this.holidayFlg == true ?  "text-align: center" :null;
	}
	/**
	 *
	 */
	public String getHollidayStyle(){
		return this.holidayFlg == true ?  "display:inline" :"display:none";
	}
	/**
	 *
	 * @return
	 */
	public String getSumSadAmountStyle(){
		return this.holidayFlg != true ?  "display:inline" :"display:none";
	}
	/**
	 *
	 * @return
	 */
	public String getShouDispStyle(){
		return this.holidayFlg != true ?  "text-align: center, display:inline" :"text-align: center,display:none";
	}
	/**
	 *
	 * @return
	 */
	public String getSalesDispStyle(){
		return this.holidayFlg != true ?  "text-align: right ,display:inline" :"display:none";
	}
	/**
	 *
	 * @return
	 */
	public String getMojiFlgStyle(){
		return this.holidayFlg != true ?  "display:inline" :"display:none";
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
