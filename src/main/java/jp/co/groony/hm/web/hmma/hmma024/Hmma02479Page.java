/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * チケット商品検索
 * @author ikemoto
 *
 */
public class Hmma02479Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 親画面から渡されるチケット区分
	 */
	@SubapplicationScope
	public String schGdsTicketKbn02479;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧のIndex
	 */
	@PageScope
	public int goodsIndex;
	/**
	 * 商品一覧
	 */
	@PageScope
	public List<GoodsDto> goodsItems;
//	/**
//	 * 商品一覧項目（商品ID）
//	 */
//	@PageScope
//	public String gdsGoodsId;
	/**
	 * 商品一覧項目（公開商品コード）
	 */
	@PageScope
	public String gdsPublicGoodsCd;
	/**
	 * 商品一覧項目（商品名）
	 */
	@PageScope
	public String gdsGoodsName;
	/**
	 * 商品一覧項目（商品グループ名称）
	 */
	@PageScope
	public String gdsGoodsGroupName;
//	/**
//	 * 商品一覧項目（金額）
//	 */
//	@NumberConverter(pattern="\\#,##0")
//	@PageScope
//	public Integer gdsGoodsPrice;

	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	@PageScope
	public String gdsGoodsPriceFlg;

	/**
	 * 商品金額
	 */
	@PageScope
	public Integer gddGoodsPrice;
	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;


	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroup02479Items;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02479Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02479Index;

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
	public int pageNum02479;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02479;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02479;
	/**
	 * 商品一覧画面の検索キー（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02479;
	/**
	 * 商品一覧画面の検索キー（商品名）
	 */
	@SubapplicationScope
	public String schGoodsName02479;
	/**
	 * 商品一覧画面の検索キー（頭文字 ※正規表現）
	 */
	@SubapplicationScope
	public String schKashira02479;
	/**
	 * 商品一覧画面の絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup02479;
	/**
	 * 商品一覧画面の検索タイプ名称
	 */
	@SubapplicationScope
	public String searchTypeName02479;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 初期化フラグ（画面が呼ばれたときtrue）
	 */
	@PageScope
	public boolean initFlg;
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02479;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02479;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02479;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02479;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02479;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02479;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02479;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02479Logic hmma02479Logic;
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02479";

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

		this.blnInitFlg = true;

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//初期値
		if (initFlg) {

			pageNum02479 = 1;
			this.sortType02479 = HmConst.SORT_GOODSNAME_ASC;

        	schGoodsId02479 = null;
        	schGoodsName02479 = null;
        	schGoodsGroup02479 = null;
        	schKashira02479 = null;
		}
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit02479Items){
			this.pageLimit02479Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		//チケットの商品グループ取得取得
		this.schGoodsGroup02479Items = hmma02479Logic.getTicketsGoodsGroupDtoList(this.getHansokuUserDto().getCompanyCd(), schGdsTicketKbn02479);

		if(GrStr.isBlank(this.sortType02479)){
			//デフォルトソートは商品名の昇順
			this.sortType02479 = HmConst.SORT_GOODSNAME_ASC;
		}
		if(GrStr.isBlank(this.searchTypeName02479)){
			this.searchTypeName02479 = "通常検索結果をさらに絞り込む";
		}
		if(null == this.goodsItems){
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

		this.page = this.page02479 == null ? 0 : this.page02479;
		this.clkPrevFlg = this.clkPrevFlg02479 == null ? false : this.clkPrevFlg02479;
		this.clkNextFlg = this.clkNextFlg02479 == null ? false : this.clkNextFlg02479;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02479 == null ? false : this.clkPrevBlockFlg02479;
		this.clkNextBlockFlg = this.clkNextBlockFlg02479 == null ? false : this.clkNextBlockFlg02479;
		this.clkLastFlg = this.clkLastFlg02479 == null ? false : this.clkLastFlg02479;
		this.lastPageNum = this.lastPageNum02479 == null ? 0 : this.lastPageNum02479;

		this.page02479 = null;
		this.clkPrevFlg02479 = null;
		this.clkNextFlg02479 = null;
		this.clkPrevBlockFlg02479 = null;
		this.clkNextBlockFlg02479 = null;
		this.clkLastFlg02479 = null;
		this.lastPageNum02479 = null;
	}

	/**
	 * 絞込みボタン処理
	 */
	public Class doSerchByMultiple() {

		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsNameSort() {

		// データ検索
		this.sortType02479 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02479 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsPriceSort() {

		// データ検索
		this.sortType02479 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02479 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02479Items.get( this.pageLimit02479Index );

		if( null == this.pageLimit02479 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02479 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void goodsSerch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02479Logic.selectGoodsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma02479Logic.selectGoodsBySkey(this);

	}


	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsNameSortAscDisabled(){

		if(HmConst.SORT_GOODSNAME_ASC.equals(this.sortType02479)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsNameSortDescDisabled(){

		if(HmConst.SORT_GOODSNAME_DESC.equals(this.sortType02479)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsPriceSortAscDisabled(){

		if(HmConst.SORT_GOODSPRICE_ASC.equals(this.sortType02479)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsPriceSortDescDisabled(){

		if(HmConst.SORT_GOODSPRICE_DESC.equals(this.sortType02479)){
			return true;
		}else{
			return false;
		}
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
		if((goodsIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02479 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02479;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02479;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02479 = pageLimit;
	}

	/**
	 * 商品リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoodsLink1Onclick() throws IOException{
		return "returnGoods('" + this.goodsItems.get(this.goodsIndex).getGdsGoodsId() + "')";
	}
	/**
	 * 商品リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoodsLink2Onclick() throws IOException{
		return "returnGoods('" + this.goodsItems.get(this.goodsIndex).getGdsGoodsId() + "')";
	}
	/**
	 * 商品リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoodsLink3Onclick() throws IOException{
		return "returnGoods('" + this.goodsItems.get(this.goodsIndex).getGdsGoodsId() + "')";
	}
	/**
	 * 商品リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoodsLink4Onclick() throws IOException{
		return "returnGoods('" + this.goodsItems.get(this.goodsIndex).getGdsGoodsId() + "')";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02479 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02479 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02479 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType02479 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品金額登録一括
	 */
	public boolean isGoodsPriceAll(){

		return HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg);
	}

	/**
	 * 商品金額店舗ごと登録
	 */
	public boolean isGoodsPriceUnit(){

		return HmConst.REGISTER_UNIT.equals(this.gdsGoodsPriceFlg);
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02479','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02479','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02479Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		//return 	"linkPage('" + this.pageLimit02479Index + "');";
		return 	"linkSubmit('hmma02479Form:pageLimit02479Items:" + this.pageLimit02479Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02479Items.get( this.pageLimit02479Index );

		this.pageLimit02479 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 親画面から渡されるチケット区分がコースチケット(1)の場合、「True」を戻す。以外は「False」を戻す。
	 * @return
	 */
	public boolean isCourseTicket() {
		
		return HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.schGdsTicketKbn02479);
	}
	
	/**
	 * 親画面から渡されるチケット区分がチャージチケット(2)の場合、「True」を戻す。以外は「False」を戻す。
	 * @return
	 */
	public boolean isChargeTicket() {
		
		return HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(this.schGdsTicketKbn02479);
	}
	
	/**
	 * true if 0 items, otherwise false
	 * @return
	 */
	public boolean isGoodsItemsZero(){
		if(this.goodsItems == null || this.goodsItems.size() == 0) return true;
		return false;
	}
}

