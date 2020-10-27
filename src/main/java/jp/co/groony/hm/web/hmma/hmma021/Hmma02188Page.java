/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 販売チケット（営業日報、営業月報）
 * @author ikemoto
 *
 */
public class Hmma02188Page extends Hmma021Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード
	 */
	@SubapplicationScope
	public String schTenpoGroup2188;

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTs2188;
	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp endTs2188;

	/**
	 * 消費税率
	 */
	@SubapplicationScope
	public float consumptionTaxRate2188;

	/**
	 * 総売り上げ
	 */
	@SubapplicationScope
	public long totalSales2188;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧のIndex
	 */
	@PageScope
	public int tickectIndex;
	/**
	 * 一覧
	 */
	@PageScope
	public List<Map<String, Object>> tickectItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02188Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02188Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02188;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02188;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02188;
	/**
	 * 検索キー（チケット名）
	 */
	@SubapplicationScope
	public String schSellTicketName02188;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02188;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02188;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02188;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02188;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02188;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02188;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02188;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02188Logic hmma02188Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if (this.sortType02188 == null) {
			this.pageNum02188 = 1;
			this.sortType02188 = HmConst.SORT_GOODSNAME_ASC;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws InterruptedException
	 */
	public Class prerender() throws InterruptedException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit02188Items){
			this.pageLimit02188Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		if(GrStr.isBlank(this.sortType02188)){
			//デフォルトソートは商品名の昇順
			this.sortType02188 = HmConst.SORT_GOODSNAME_ASC;
		}

		if(null == this.tickectItems){
			//商品検索
			this.goodsSerch(false);
		}

		//レイアウト情報設定
		//this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02188 == null ? 0 : this.page02188;
		this.clkPrevFlg = this.clkPrevFlg02188 == null ? false : this.clkPrevFlg02188;
		this.clkNextFlg = this.clkNextFlg02188 == null ? false : this.clkNextFlg02188;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02188 == null ? false : this.clkPrevBlockFlg02188;
		this.clkNextBlockFlg = this.clkNextBlockFlg02188 == null ? false : this.clkNextBlockFlg02188;
		this.clkLastFlg = this.clkLastFlg02188 == null ? false : this.clkLastFlg02188;
		this.lastPageNum = this.lastPageNum02188 == null ? 0 : this.lastPageNum02188;

		this.page02188 = null;
		this.clkPrevFlg02188 = null;
		this.clkNextFlg02188 = null;
		this.clkPrevBlockFlg02188 = null;
		this.clkNextBlockFlg02188 = null;
		this.clkLastFlg02188 = null;
		this.lastPageNum02188 = null;
	}

	/**
	 * 絞込みボタン処理
	 * @throws InterruptedException
	 */
	public Class doSerchByMultiple() throws InterruptedException {

		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 販売チケットソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doGoodsNameSort() throws InterruptedException {

		// データ検索
		this.sortType02188 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02188 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 売上ソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doTotalSalesSort() throws InterruptedException {

		// データ検索
		this.sortType02188 = true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType02188 ) ? HmConst.SORT_TOTAL_SALES_DESC : HmConst.SORT_TOTAL_SALES_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 売上比率ソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doItemCdSort() throws InterruptedException {

		// データ検索
		this.sortType02188 = true == HmConst.SORT_ITEM_CD_ASC.equals( this.sortType02188 ) ? HmConst.SORT_ITEM_CD_DESC : HmConst.SORT_ITEM_CD_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02188Items.get( this.pageLimit02188Index );

		if( null == this.pageLimit02188 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02188 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 * @throws InterruptedException
	 */
	private void goodsSerch( final boolean initPageFlg) throws InterruptedException{

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup2188));

		// 全件数取得
		this.allDataCnt = this.hmma02188Logic.selectCntTicketSalesDetailsDtoList(
				this.getHansokuUserDto().getCompanyCd(), officeCd, this.startTs2188, this.endTs2188, this.consumptionTaxRate2188, this.totalSales2188, this.schSellTicketName02188);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.tickectItems = this.hmma02188Logic.selectTicketSalesDetailsDtoList(
				this.getHansokuUserDto().getCompanyCd(), officeCd, this.startTs2188, this.endTs2188, this.consumptionTaxRate2188, this.totalSales2188, this.schSellTicketName02188,
				this.sortType02188, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}



	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsrowStyleClass() {

		String ret ="";

		//奇数行
		if((tickectIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02188 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02188;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02188;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02188 = pageLimit;
	}

	/**
	 * 販売チケットソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02188 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 販売チケットソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02188 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 売上ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String gettotalSalesSortAscStyle(){

		return true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType02188 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 売上ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String gettotalSalesSortDescStyle(){

		return true == HmConst.SORT_TOTAL_SALES_DESC.equals( this.sortType02188 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 売上比率ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getitemCdSortAscStyle(){

		return true == HmConst.SORT_ITEM_CD_ASC.equals( this.sortType02188 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 売上比率ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getitemCdSortDescStyle(){

		return true == HmConst.SORT_ITEM_CD_DESC.equals( this.sortType02188 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02188','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02188','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02188Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		//return 	"linkPage('" + this.pageLimit02188Index + "');";
		return 	"linkSubmit('hmma02188Form:pageLimit02188Items:" + this.pageLimit02188Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws InterruptedException
	 *
	 */
	public Class doSelectPageLimit() throws IOException, InterruptedException {

		FormListDto formListDto =
			this.pageLimit02188Items.get( this.pageLimit02188Index );

		this.pageLimit02188 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * チケット名
	 *
	 * @return
	 */
	public String getSellTicketName() {

		String sellTicketName = "";

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("gdsgoodsname") != null) {
				sellTicketName = (String)map.get("gdsgoodsname");
			}
		}

		return sellTicketName;
	}

	/**
	 * 売上
	 *
	 * @return
	 */
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public long getSellTicketSales() {

		long sellTicketSales = 0L;

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("sadsaleproceeds") != null) {
				sellTicketSales = (Long)map.get("sadsaleproceeds");
			}
		}

		return sellTicketSales;
	}

	/**
	 * 内税
	 *
	 * @return
	 */
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public long getSellTicketTax() {

		long sellTicketTax = 0L;

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("selltickettax") != null) {
				sellTicketTax = (Long)map.get("selltickettax");
			}
		}

		return sellTicketTax;
	}

	/**
	 * 売上比率
	 *
	 * @return
	 */
	public String getSellTicketRate() {

		float sellTicketRate = 0L;

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("sellticketrate") != null) {
				sellTicketRate = (Float)map.get("sellticketrate");
			}
		}

		return this.hmma02188Logic.floatRoundHalfUp(sellTicketRate);
	}
}

