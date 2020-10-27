/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;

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
 * 商品一覧
 * @author shirokawa
 *
 */
public class Hmma02615Page extends Hmma026Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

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
	public List<FormListDto> schGoodsGroupItems;
	/**
	 * 検索条件項目（原材料グループリスト）
	 */
	@PageScope
	public List<FormListDto> schMaterialGroupItems;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02615Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02615Index;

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
	public int pageNum02615;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02615;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02615;
	/**
	 * 商品一覧画面の検索キー（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId;
	/**
	 * 商品一覧画面の検索キー（商品名）
	 */
	@SubapplicationScope
	public String schGoodsName;
	/**
	 * 商品一覧画面の検索キー（頭文字 ※正規表現）
	 */
	@SubapplicationScope
	public String schKashira;
	/**
	 * 商品一覧画面の絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup;
	/**
	 * 商品一覧画面の絞込みキー（原材料グループ）
	 */
	@SubapplicationScope
	public String schMaterialGroup;
	/**
	 * 商品一覧画面の検索タイプ名称
	 */
	@SubapplicationScope
	public String searchTypeName;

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
	public Integer page02615;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02615;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02615;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02615;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02615;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02615;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02615;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02615Logic hmma02615Logic;
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02615";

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
/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/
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
		if(null == this.pageLimit02615Items){
			this.pageLimit02615Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}
		//商品グループリストの設定
		if(null == this.schGoodsGroupItems){
			this.schGoodsGroupItems = this.hmma02615Logic.selectGoodsGroup(this);
		}
		//原材料グループリストの設定
		if(null == this.schMaterialGroupItems){
			this.schMaterialGroupItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);
		}

		if(GrStr.isBlank(this.sortType02615)){
			//デフォルトソートは商品名の昇順
			this.sortType02615 = HmConst.SORT_GOODSNAME_ASC;
		}
		if(GrStr.isBlank(this.searchTypeName)){
			this.searchTypeName = "通常検索結果をさらに絞り込む";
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

		this.page = this.page02615 == null ? 0 : this.page02615;
		this.clkPrevFlg = this.clkPrevFlg02615 == null ? false : this.clkPrevFlg02615;
		this.clkNextFlg = this.clkNextFlg02615 == null ? false : this.clkNextFlg02615;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02615 == null ? false : this.clkPrevBlockFlg02615;
		this.clkNextBlockFlg = this.clkNextBlockFlg02615 == null ? false : this.clkNextBlockFlg02615;
		this.clkLastFlg = this.clkLastFlg02615 == null ? false : this.clkLastFlg02615;
		this.lastPageNum = this.lastPageNum02615 == null ? 0 : this.lastPageNum02615;

		this.page02615 = null;
		this.clkPrevFlg02615 = null;
		this.clkNextFlg02615 = null;
		this.clkPrevBlockFlg02615 = null;
		this.clkNextBlockFlg02615 = null;
		this.clkLastFlg02615 = null;
		this.lastPageNum02615 = null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class doSerchNormal() {

		//検索タイプ名称
		this.searchTypeName = "通常検索結果をさらに絞り込む";

		//検索キー、絞込みキーの解除
		this.schKashira = null;	//検索キー（頭文字）
		this.schGoodsGroup = null;	//絞込みキー（商品グループ）
		this.schMaterialGroup = null;	//絞込みキー（原材料グループ）

		//データ検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ア行)
	 */
	public Class doSerchByKashiraMojiA() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[あいうえおアイウエオ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「あ」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(カ行)
	 */
	public Class doSerchByKashiraMojiKa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[かきくけこがぎぐげごカキクケコガギグゲゴ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「か」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(サ行)
	 */
	public Class doSerchByKashiraMojiSa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[さしすせそざじずぜぞサシスセソザジズゼゾ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「さ」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(タ行)
	 */
	public Class doSerchByKashiraMojiTa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[たちつてとだぢづでどタチツテトダヂズデド]";
		//検索タイプ名称
		this.searchTypeName = "五十音「た」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ナ行)
	 */
	public Class doSerchByKashiraMojiNa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[なにぬねのナニヌネノ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「な」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ハ行)
	 */
	public Class doSerchByKashiraMojiHa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[はひふへほばびぶべぼぱぴぷぺぽハヒフヘホバビブベボパピプペポ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「は」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(マ行)
	 */
	public Class doSerchByKashiraMojiMa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[まみむめもマミムメモ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「ま」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ヤ行)
	 */
	public Class doSerchByKashiraMojiYa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[やゆよヤユヨ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「や」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ラ行)
	 */
	public Class doSerchByKashiraMojiRa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[らりるれろラリルレロ]";
		//検索タイプ名称
		this.searchTypeName = "五十音「ら」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ワ行)
	 */
	public Class doSerchByKashiraMojiWa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[わをんワヲン]";
		//検索タイプ名称
		this.searchTypeName = "五十音「わ」検索結果をさらに絞り込む";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索の共通設定処理
	 */
	private void settingSerchByKashira(){

		//検索キー、絞込みキーの解除
		this.schGoodsId = null;
		this.schGoodsName = null;
		this.schGoodsGroup = null;
		this.schMaterialGroup = null;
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
		this.sortType02615 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02615 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsPriceSort() {

		// データ検索
		this.sortType02615 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02615 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02615Items.get( this.pageLimit02615Index );

		if( null == this.pageLimit02615 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02615 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.allDataCnt = this.hmma02615Logic.selectGoodsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma02615Logic.selectGoodsBySkey(this);

	}


	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsNameSortAscDisabled(){

		if(HmConst.SORT_GOODSNAME_ASC.equals(this.sortType02615)){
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

		if(HmConst.SORT_GOODSNAME_DESC.equals(this.sortType02615)){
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

		if(HmConst.SORT_GOODSPRICE_ASC.equals(this.sortType02615)){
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

		if(HmConst.SORT_GOODSPRICE_DESC.equals(this.sortType02615)){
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
		this.pageNum02615 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02615;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02615;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02615 = pageLimit;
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

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02615 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02615 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02615 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType02615 ) ? "display:inline;" : "display:none;";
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
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		GoodsDto gDto =  this.goodsItems.get(this.goodsIndex);

		if( GrStr.isBlank( this.schTenpoGroup ) == true ) {
			return "callHmma02410('" + gDto.getGdsGoodsId() + "');";
		} else {
			return "callHmma02616('" + gDto.getGdsGoodsId() + "'," + this.schTenpoGroup + ");";
		}
	}


	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02615','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage026('02615','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02615Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getSelectPageLimitLinksOnclick() {

		return 	"linkPage('" + this.pageLimit02615Index + "');";
//		return 	"linkSubmit('includeChildBody:hmma02615Form:pageLimit02615Items:" + this.pageLimit02615Index + "');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02615Items.get( this.pageLimit02615Index );

		this.pageLimit02615 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

}

