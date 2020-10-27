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
 * 消化チケット（営業日報、営業月報）
 * @author ikemoto
 *
 */
public class Hmma02189Page extends Hmma021Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード
	 */
	@SubapplicationScope
	public String schTenpoGroup2189;

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTs2189;
	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp endTs2189;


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
	public List<FormListDto> pageLimit02189Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02189Index;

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
	public int pageNum02189;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02189;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02189;
	/**
	 * 検索キー（チケット名）
	 */
	@SubapplicationScope
	public String schUseTicketName02189;
	/**
	 * 検索キー（本日利用されたチケットのみ）
	 */
	@SubapplicationScope
	public boolean schUseOnlyFlg02189;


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
	public Integer page02189;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02189;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02189;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02189;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02189;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02189;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02189;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02189Logic hmma02189Logic;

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

		if (this.sortType02189 == null) {
			this.pageNum02189 = 1;
			this.sortType02189 = HmConst.SORT_GOODSNAME_ASC;
			this.schUseOnlyFlg02189 = true;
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
		if(null == this.pageLimit02189Items){
			this.pageLimit02189Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		if(GrStr.isBlank(this.sortType02189)){
			//デフォルトソートは商品名の昇順
			this.sortType02189 = HmConst.SORT_GOODSNAME_ASC;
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

		this.page = this.page02189 == null ? 0 : this.page02189;
		this.clkPrevFlg = this.clkPrevFlg02189 == null ? false : this.clkPrevFlg02189;
		this.clkNextFlg = this.clkNextFlg02189 == null ? false : this.clkNextFlg02189;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02189 == null ? false : this.clkPrevBlockFlg02189;
		this.clkNextBlockFlg = this.clkNextBlockFlg02189 == null ? false : this.clkNextBlockFlg02189;
		this.clkLastFlg = this.clkLastFlg02189 == null ? false : this.clkLastFlg02189;
		this.lastPageNum = this.lastPageNum02189 == null ? 0 : this.lastPageNum02189;

		this.page02189 = null;
		this.clkPrevFlg02189 = null;
		this.clkNextFlg02189 = null;
		this.clkPrevBlockFlg02189 = null;
		this.clkNextBlockFlg02189 = null;
		this.clkLastFlg02189 = null;
		this.lastPageNum02189 = null;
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
	 * 消化チケットソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doGoodsNameSort() throws InterruptedException {

		// データ検索
		this.sortType02189 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02189 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 本日利用件数ソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doVisitCountSort() throws InterruptedException {

		// データ検索
		this.sortType02189 = true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType02189 ) ? HmConst.SORT_VISIT_COUNT_DESC : HmConst.SORT_VISIT_COUNT_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 本日利用額ソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doUsedAvailablePriceSort() throws InterruptedException {

		// データ検索
		this.sortType02189 = true == HmConst.SORT_USED_AVAILABLE_PRICE_ASC.equals( this.sortType02189 ) ? HmConst.SORT_USED_AVAILABLE_PRICE_DESC : HmConst.SORT_USED_AVAILABLE_PRICE_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 未消化残高ソート（昇順・降順）ボタン処理
	 * @throws InterruptedException
	 */
	public Class doRestcntSort() throws InterruptedException {

		// データ検索
		this.sortType02189 = true == HmConst.SORT_RESTCNT_ASC.equals( this.sortType02189 ) ? HmConst.SORT_RESTCNT_DESC : HmConst.SORT_RESTCNT_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02189Items.get( this.pageLimit02189Index );

		if( null == this.pageLimit02189 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02189 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup2189));

		// 全件数取得
		this.allDataCnt = this.hmma02189Logic.selectCntTicketSalesDetailsDtoList(
				this.getHansokuUserDto().getCompanyCd(), officeCd, this.startTs2189, this.endTs2189, this.schUseTicketName02189, this.schUseOnlyFlg02189);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.tickectItems = this.hmma02189Logic.selectTicketSalesDetailsDtoList(
				this.getHansokuUserDto().getCompanyCd(), officeCd, this.startTs2189, this.endTs2189, this.schUseTicketName02189, this.schUseOnlyFlg02189,
				this.sortType02189, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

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
		this.pageNum02189 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02189;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02189;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02189 = pageLimit;
	}

	/**
	 * 消化チケットソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 消化チケットソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 本日利用件数ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getvisitCountSortAscStyle(){

		return true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 本日利用件数ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getvisitCountSortDescStyle(){

		return true == HmConst.SORT_VISIT_COUNT_DESC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 本日利用額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getusedAvailablePriceSortAscStyle(){

		return true == HmConst.SORT_USED_AVAILABLE_PRICE_ASC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 本日利用額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getusedAvailablePriceSortDescStyle(){

		return true == HmConst.SORT_USED_AVAILABLE_PRICE_DESC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 未消化残高ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getrestcntSortAscStyle(){

		return true == HmConst.SORT_RESTCNT_ASC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 未消化残高ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getrestcntSortDescStyle(){

		return true == HmConst.SORT_RESTCNT_DESC.equals( this.sortType02189 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02189','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02189','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02189Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		//return 	"linkPage('" + this.pageLimit02189Index + "');";
		return 	"linkSubmit('hmma02189Form:pageLimit02189Items:" + this.pageLimit02189Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws InterruptedException
	 *
	 */
	public Class doSelectPageLimit() throws IOException, InterruptedException {

		FormListDto formListDto =
			this.pageLimit02189Items.get( this.pageLimit02189Index );

		this.pageLimit02189 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * チケット名
	 *
	 * @return
	 */
	public String getUseTicketName() {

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
	 * 本日利用件数
	 *
	 * @return
	 */
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public int getUsedTicketCount() {

		int sellTicketSales = 0;

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("usedcount") != null) {
				sellTicketSales = (Integer)map.get("usedcount");
			}
		}

		return sellTicketSales;
	}

	/**
	 * 本日利用額
	 *
	 * @return
	 */
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public int getUsedTicketPrice() {

		int sellTicketTax = 0;

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("usesaleproceeds") != null) {
				sellTicketTax = (Integer)map.get("usesaleproceeds");
			}
		}

		return sellTicketTax;
	}

	/**
	 * 未消化残高
	 *
	 * @return
	 */
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public int getUsedTicketReceivable() {

		int sellTicketTax = 0;

		if (this.tickectItems != null) {
			Map<String, Object> map = this.tickectItems.get(this.tickectIndex);
			if (map.get("balancesaleproceeds") != null) {
				sellTicketTax = (Integer)map.get("balancesaleproceeds");
			}
		}

		return sellTicketTax;
	}
}

