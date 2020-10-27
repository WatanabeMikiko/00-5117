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
import jp.co.groony.hm.dto.PosSystemManageDto;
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
public class Hmma024E3Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 親画面から渡されるチケット区分
	 */
	@SubapplicationScope
	public String schGdsTicketKbn024E3;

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
	public List<FormListDto> schGoodsGroup024E3Items;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit024E3Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E3Index;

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
	public int pageNum024E3;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType024E3;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E3;
	/**
	 * 商品一覧画面の検索キー（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId024E3;
	/**
	 * 商品一覧画面の検索キー（商品名）
	 */
	@SubapplicationScope
	public String schGoodsName024E3;
	/**
	 * 商品一覧画面の検索キー（頭文字 ※正規表現）
	 */
	@SubapplicationScope
	public String schKashira024E3;
	/**
	 * 商品一覧画面の絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup024E3;
	/**
	 * 商品一覧画面の検索タイプ名称
	 */
	@SubapplicationScope
	public String searchTypeName024E3;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 特定コースチケットリスト
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * 特定コースチケットリストのインデックス
	 */
	public int posSystemManageIndex;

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
	public Integer page024E3;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E3;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E3;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E3;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E3;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E3;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E3;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024E3Logic hmma024E3Logic;
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E3";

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

			pageNum024E3 = 1;
			this.sortType024E3 = HmConst.SORT_GOODSNAME_ASC;

        	schGoodsId024E3 = null;
        	schGoodsName024E3 = null;
        	schGoodsGroup024E3 = null;
        	schKashira024E3 = null;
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
		if(null == this.pageLimit024E3Items){
			this.pageLimit024E3Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		//チケットの商品グループ取得取得
		this.schGoodsGroup024E3Items = hmma024E3Logic.getTicketsGoodsGroupDtoList(this.getHansokuUserDto().getCompanyCd(), schGdsTicketKbn024E3);

		if(GrStr.isBlank(this.sortType024E3)){
			//デフォルトソートは商品名の昇順
			this.sortType024E3 = HmConst.SORT_GOODSNAME_ASC;
		}
		if(GrStr.isBlank(this.searchTypeName024E3)){
			this.searchTypeName024E3 = "通常検索結果をさらに絞り込む";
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

		this.page = this.page024E3 == null ? 0 : this.page024E3;
		this.clkPrevFlg = this.clkPrevFlg024E3 == null ? false : this.clkPrevFlg024E3;
		this.clkNextFlg = this.clkNextFlg024E3 == null ? false : this.clkNextFlg024E3;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E3 == null ? false : this.clkPrevBlockFlg024E3;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E3 == null ? false : this.clkNextBlockFlg024E3;
		this.clkLastFlg = this.clkLastFlg024E3 == null ? false : this.clkLastFlg024E3;
		this.lastPageNum = this.lastPageNum024E3 == null ? 0 : this.lastPageNum024E3;

		this.page024E3 = null;
		this.clkPrevFlg024E3 = null;
		this.clkNextFlg024E3 = null;
		this.clkPrevBlockFlg024E3 = null;
		this.clkNextBlockFlg024E3 = null;
		this.clkLastFlg024E3 = null;
		this.lastPageNum024E3 = null;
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
		this.sortType024E3 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType024E3 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsPriceSort() {

		// データ検索
		this.sortType024E3 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType024E3 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit024E3Items.get( this.pageLimit024E3Index );

		if( null == this.pageLimit024E3 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024E3 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.allDataCnt = this.hmma024E3Logic.selectGoodsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma024E3Logic.selectGoodsBySkey(this);

	}


	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsNameSortAscDisabled(){

		if(HmConst.SORT_GOODSNAME_ASC.equals(this.sortType024E3)){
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

		if(HmConst.SORT_GOODSNAME_DESC.equals(this.sortType024E3)){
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

		if(HmConst.SORT_GOODSPRICE_ASC.equals(this.sortType024E3)){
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

		if(HmConst.SORT_GOODSPRICE_DESC.equals(this.sortType024E3)){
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
		this.pageNum024E3 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024E3;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024E3;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E3 = pageLimit;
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

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType024E3 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType024E3 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType024E3 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType024E3 ) ? "display:inline;" : "display:none;";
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
			return "movePage024('024E3','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024E3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma024E3Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		//return 	"linkPage('" + this.pageLimit024E3Index + "');";
		return 	"linkSubmit('hmma024E3Form:pageLimit024E3Items:" + this.pageLimit024E3Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024E3Items.get( this.pageLimit024E3Index );

		this.pageLimit024E3 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 親画面から渡されるチケット区分がコースチケット(1)の場合、「True」を戻す。以外は「False」を戻す。
	 * @return
	 */
	public boolean isCourseTicket() {

		return HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.schGdsTicketKbn024E3);
	}
}
