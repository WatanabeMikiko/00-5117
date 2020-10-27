/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 会計年別＞営業日詳細
 *
 * @author matuda
 */
public class Hmma02147Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） */
	/*----------------------------------------------*/
	/**
	 * 内訳選択表示月('yyyy/MM')
	 */
	@PageScope
	public String selMonthlyDsp;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma02147";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 選択中項目名
	 */
	@PageScope
	public String selectName;

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 売上集計のIndex
	 */
	@PageScope
	public int salesAddIndex;

	/**
	 * 売上集計リスト
	 */
	@PageScope
	public List<SalesAddDto> salesAddItems;

	/**
	 * 営業日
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
	 * 来店組数(合計)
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
//	/**
//	 * グラフ表示フラグ
//	 */
//	@PageScope
//	public boolean graphDspFlg;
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
	public transient Hmma02147Logic hmma02147Logic;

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
				|| null == this.selMonthlyDsp
				|| null == this.totalSalGroupCount
				|| null == this.totalSalHeadCount
				|| null == this.totalSalFirstHeadCount
				|| null == this.totalSalRepeaterHeadCount
				|| null == this.totalSalTotal
				|| null == this.schTenpoGroup
		)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//客単価設定
		this.totalSalTotalPerHeadCnt = new Long(0).equals(this.totalSalHeadCount) ? new BigDecimal(0) : new BigDecimal(this.totalSalTotal).divide(new BigDecimal(this.totalSalHeadCount),1,BigDecimal.ROUND_HALF_UP);

		// 返品(負数)対応
		if(0 > this.totalSalTotal || 0 > this.totalSalHeadCount)
			this.totalSalTotalPerHeadCnt = new BigDecimal(0);

		this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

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
	 * @throws ParseException
	 */
	public Class<?> doSerch() throws ParseException {

		// 購入履歴取得
		this.serch();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 *
	 * @param initPageFlg
	 * @param skey
	 * @throws ParseException
	 */
	private void serch() throws ParseException {

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02147Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				null,
				GrDate.strToDate3( this.selMonthlyDsp + "/01", "yyyy/MM/dd"),
				GrDate.strToDate3( this.selMonthlyDsp + "/" + GrDate.monthEndDayByString(this.selMonthlyDsp ), "yyyy/MM/dd"),
				true,
				false,
				this.dispZeinuki);

		//集計
		this.salesAddItems = this.hmma02147Logic.getSalesAdd(skey);


		// 返品(負数)対応
		for(SalesAddDto salAddDto : this.salesAddItems) {
			if(0 > salAddDto.getSumSalHeadCount() || 0 > salAddDto.getSumSalTotal()) {
				// 客数、売上高が 0 未満の場合 客単価 を 0 とする
				salAddDto.setSumSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
		}


		//売上高最大値セット
		this.max1 = this.hmma02147Logic.getSalesAddMax(skey).getSumSalTotal();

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
		this.hmma02147Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02147Logic.setTotalSalGroupCount(this.totalSalGroupCount);
		this.hmma02147Logic.setTotalSalHeadCount(this.totalSalHeadCount);
		this.hmma02147Logic.setTotalSalFirstHeadCount(this.totalSalFirstHeadCount);
		this.hmma02147Logic.setTotalSalRepeaterHeadCount(this.totalSalRepeaterHeadCount);
		this.hmma02147Logic.setTotalSalTotalPerHeadCnt(this.totalSalTotalPerHeadCnt);
		this.hmma02147Logic.setTotalSalTotal(this.totalSalTotal);
		//pdfデータ生成
		int table_width7[] = {14,14,14,14,14,14,16};
		int table_width6[] = {16,16,16,16,16,20};
		this.hmma02147Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.holidayColumnName,
				this.selectTenpoGroupName,
				tmpFolder,
				this.selMonthlyDsp +  "売上集計会計日一覧（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）"  ,
				salesAddItems,
				8,
				isPosKbn()?7:6,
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
		return HmConst.JS_CALL_SALES_DAY + "('" + GrDate.dateToStr( openDate,"yyyy/MM/dd" ) + "', null )";
	}

	/**
	 * 詳細画面遷移ボタン（時間帯売上リスト）
	 * @return
	 */
	public String getDoHmma02142Style(){

		if( this.salesAddItems.get(this.salesAddIndex).isDetailDispFlg() ){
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

		//売上高最大値の場合
//		if( null != this.max1 && this.salesAddItems.get(this.salesAddIndex).getSumSalTotal().equals(this.max1) )return HmConst.CLASS_MAX;
		if(this.holidayFlg){
			return HmConst.CLASS_TABLE_HOLIDAY;
		}

		String ret = "";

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
	 * 休日のColspan数設定（組数分の調整）
	 * @return
	 */
	public Integer getholidayColumnColspan(){
		return isPosKbn() ? 7 : 6;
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
