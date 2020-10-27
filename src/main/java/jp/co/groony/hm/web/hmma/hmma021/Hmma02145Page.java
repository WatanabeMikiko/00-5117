/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 会計売上曜日別＞営業日詳細
 *
 * @author matuda
 */
public class Hmma02145Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） */
	/*----------------------------------------------*/

	/**
	 * 選択中顧客担当コード(販促ユーザーID)
	 */
	@SubapplicationScope
	public String selectHaUserId;

	/**
	 * 選択中消費者種別コード（汎用マスター　アイテムコード）
	 */
	@SubapplicationScope
	public String selectSalConsumerKbn;

	/*----------------------------------------------*/
	/* 子画面との連携項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02145";

	/*----------------------------------------------*/
	/* 画面表示項目 */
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


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 日別のIndex
	 */
	@PageScope
	public int salesAddIndex;

	/**
	 * 売上日別リスト
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date openDate;

	/**
	 * 休日フラグ
	 */
	@PageScope
	public boolean holidayFlg;


	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 来店人数(合計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long totalSalGroupCount;
	/**
	 * 来店人数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalHeadCount;

	/**
	 * 新規(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalFirstHeadCount;
	/**
	 * リピート(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalRepeaterHeadCount;
	/**
	 * 指名数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalNominateCount;
	/**
	 * 客単価(合計)
	 */
	@PageScope
	public BigDecimal totalSalTotalPerHeadCnt;
	/**
	 * 客単価(合計)表示用
	 */
	@PageScope
	public String totalSalTotalPerHeadCntDisp;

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
	 * 休業日項目名
	 */
	@PageScope
	public String holidayColumnName;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/
	/**
	 * グラフ表示フラグ
	 */
	@PageScope
	public boolean graphDspFlg;

	/*----------------------------------------------*/
	/* 画面保持項目 */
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
	public transient Hmma02145Logic hmma02145Logic;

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
				|| null == this.weekCd
//				|| null == this.weekText
//				|| null == this.sumSalGroupCount
//				|| null == this.sumSalHeadCount
//				|| null == this.sumSalTotal
				|| null == this.schTenpoGroup)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択曜日取得
		this.weekText = this.hmma02145Logic.getWeekText( Integer.valueOf( this.weekCd ));

		//選択販促ユーザをDBから取得
		if( !GrStr.isBlank(this.selectHaUserId) )this.selectName = this.hmma02145Logic.getHansokuUserDto(this.hansokuUserDto.getCompanyCd(), this.selectHaUserId).getHaUserName();
		//選択消費者種別取得
		/* Change start n.shinki 年代マスタの設定 */
//		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmCommonLogic.getItemName(HmConst.HCD_CONSUMER_KBN, this.selectSalConsumerKbn );
		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmma02145Logic.getConsumerKbnName( this.hansokuUserDto.getCompanyCd(), this.selectSalConsumerKbn);
		/* Change end n.shinki 年代マスタの設定 */

//		//親画面からのパラメータセット（内訳リスト同一変数名対応）
//		this.totalSalGroupCount = this.sumSalGroupCount;
//		this.totalSalHeadCount = this.sumSalHeadCount;
//		this.totalSalTotal = this.sumSalTotal;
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
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02145Logic.setSkeyByWeek(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				this.weekCd,
				this.kijyunDateStart,
				this.kijyunDateEnd,
				true,
				true,
				this.dispZeinuki);
		skey.setSchSalKyaTantouCd(this.selectHaUserId);
		skey.setSchSalConsumerKbn(this.selectSalConsumerKbn);

		//集計
		this.salesAddItems = this.hmma02145Logic.getSalesAdd(skey);

		// 返品(負数)対応
		for(SalesAddDto salAddDto : this.salesAddItems) {
			if(0 > salAddDto.getSumSalHeadCount() || 0 > salAddDto.getSumSalTotal()) {
				// 客数、売上高が 0 未満の場合 客単価 を 0 とする
				salAddDto.setSumSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
		}


		//合計
		SalesAddDto sumSalesAddDto = this.hmma02145Logic.getSalesAddSum(skey);

		// 返品(負数)対応
		if(0 > sumSalesAddDto.getSumSalHeadCount() || 0 > sumSalesAddDto.getSumSalTotal()) {
			// 客数、売上高が 0 未満の場合 客単価 を 0 とする
			sumSalesAddDto.setSumSalTotalPerHeadCnt(BigDecimal.ZERO);
		}


		//売上データある場合グラフ表示
		if(new Long(0).compareTo(sumSalesAddDto.getSumSalHeadCount()) != 0){
			this.totalSalGroupCount = sumSalesAddDto.getSumSalGroupCount();
			this.totalSalHeadCount = sumSalesAddDto.getSumSalHeadCount();
			this.totalSalFirstHeadCount = sumSalesAddDto.getSumSalFirstHeadCount();
			this.totalSalRepeaterHeadCount = sumSalesAddDto.getSumSalRepeaterHeadCount();
			this.totalSalTotalPerHeadCnt = sumSalesAddDto.getSumSalTotalPerHeadCnt();
			this.totalSalTotalPerHeadCntDisp = sumSalesAddDto.getSumSalTotalPerHeadCntDisp();
			this.totalSalNominateCount = sumSalesAddDto.getSumSalNominateCount();
			this.totalSalTotal = sumSalesAddDto.getSumSalTotal();
			this.max1 =  this.hmma02145Logic.getSalesAddMax(skey).getSumSalTotal();

		}else{
			this.totalSalGroupCount = 0L;
			this.totalSalHeadCount = 0L;
			this.totalSalFirstHeadCount = 0L;
			this.totalSalRepeaterHeadCount = 0L;
			this.totalSalTotalPerHeadCnt = new BigDecimal(0);
			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace("0", 1, "&nbsp;", true);
			this.totalSalNominateCount = 0L;
			this.totalSalTotal = 0L;
		}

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
		this.hmma02145Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02145Logic.setTotalSalGroupCount(this.totalSalGroupCount);
		this.hmma02145Logic.setTotalSalHeadCount(this.totalSalHeadCount);
		this.hmma02145Logic.setTotalSalFirstHeadCount(this.totalSalFirstHeadCount);
		this.hmma02145Logic.setTotalSalRepeaterHeadCount(this.totalSalRepeaterHeadCount);
		this.hmma02145Logic.setTotalSalTotalPerHeadCnt(this.totalSalTotalPerHeadCnt);
		this.hmma02145Logic.setTotalSalNominateCount(this.totalSalNominateCount);
		this.hmma02145Logic.setTotalSalTotal(this.totalSalTotal);
		//pdfデータ生成
		int table_width7[] = {12,12,12,12,12,12,12,16};
		int table_width6[] = {14,14,14,14,14,14,18};
		//タイトル用期間
		String kikan = GrDate.dateToStr(this.kijyunDateStart, "yyyy/MM/dd") + "～" + GrDate.dateToStr(this.kijyunDateEnd, "yyyy/MM/dd");
		//タイトル用選択中項目名
		String selectNameTitle;
		if(this.selectName != null){
			selectNameTitle = this.selectName + " ";
		}else{
			selectNameTitle = "";
		}
		this.hmma02145Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.holidayColumnName,
				this.selectTenpoGroupName,
				tmpFolder,
				selectNameTitle + this.weekText +  "曜日 会計日別一覧"  + kikan + "（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）" ,
				salesAddItems,
				8,
				isPosKbn()?8:7,
				isPosKbn()?table_width7:table_width6,
				isPosKbn());
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02142Onclick(){

		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_SALES_DAY + "ByHaUser('" + GrDate.dateToStr( this.salesAddItems.get(this.salesAddIndex).getOpenDate(), "yyyy/MM/dd" ) + "')";

	}

	/**
	 * 詳細画面遷移ボタン（時間帯売上リスト）
	 * @return
	 */
	public String getDoHmma02142Style(){

		if( this.salesAddItems.get(this.salesAddIndex).getSumSalHeadCount().longValue() != 0 ){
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
	public String getSalesAddrowStyleClass() {

		String ret = "";

		//最大値
		if( !new Long( 0 ).equals( this.max1 ) && this.salesAddItems.get(this.salesAddIndex).getSumSalTotal().equals(this.max1) )ret += HmConst.CLASS_TR_MAX;
		//奇数行
		else if(( this.salesAddIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

//		//売上高最大値の場合
//		if( !new Long( 0 ).equals( this.max1 ) && this.salesAddItems.get(this.salesAddIndex).getSumSalTotal().equals(this.max1) )return HmConst.CLASS_MAX;
//		if(this.holidayFlg){
//			return HmConst.CLASS_HOLIDAY;
//		}
//		return (salesAddIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN
//				: HmConst.CLASS_ODD;
	}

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
//	 * データ表示カラムのスタイル
//	 * @return
//	 */
//	public String getDataColumn1Style(){
//
//		if( this.holidayFlg ){
//			//休業日
//			return "text-align: center;";
//		}else{
//			return "";
//		}
//
//	}

//	/**
//	 * データ表示カラムのスタイル
//	 * @return
//	 */
//	public String getDataColumn1Colspan(){
//
//		if( this.holidayFlg ){
//			//休業日
//			return "4";
//		}else{
//			return "1";
//		}
//
//	}

//	/**
//	 * 休業日項目表示設定
//	 * @return
//	 */
//	public String getHolidayColumnNameStyle(){
//
//		if( this.holidayFlg ){
//			//表示
//			return "";
//		}else{
//			//非表示
//			return "display:none;";
//		}
//	}

//	/**
//	 * 組数表示設定
//	 * @return
//	 */
//	public String getSumSalGroupCountStyle(){
//
//		if( this.holidayFlg ){
//			//非表示
//			return "display:none;";
//		}else{
//			//表示
//			return "";
//		}
//	}

//	/**
//	 * 組数表示設定
//	 * @return
//	 */
//	public String getDataColumn2Style(){
//
//		if( this.holidayFlg ){
//			//非表示
//			return "display:none;";
//		}else{
//			//表示
//			return "";
//		}
//	}

//	/**
//	 * 客数表示設定
//	 * @return
//	 */
//	public String getDataColumn3Style(){
//
//		if( this.holidayFlg ){
//			//非表示
//			return "display:none;";
//		}else{
//			//表示
//			return " text-align: center;";
//		}
//	}

//	/**
//	 * 売上高表示設定
//	 * @return
//	 */
//	public String getDataColumn4Style(){
//
//		if( this.holidayFlg ){
//			//非表示
//			return "display:none;";
//		}else{
//			//表示
//			return "";
//		}
//	}

//	/**
//	 * 組表示設定
//	 */
//	public String getKumiStyle(){
//
//		if( this.holidayFlg ){
//			//非表示
//			return "display:none;";
//		}else{
//			//表示
//			return "";
//		}
//
//	}

	/**
	 * 休日のColspan数設定（組数分の調整）
	 * @return
	 */
	public Integer getholidayColumnColspan(){
		return isPosKbn() ? 8 : 7;
	}

}
