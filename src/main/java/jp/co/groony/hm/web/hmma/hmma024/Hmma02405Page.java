/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.PageMoveDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品エクスポート（データ検索）
 *
 * @author ootsubo
 *
 */
public class Hmma02405Page extends Hmma024Page{
	public Hmma02401Logic hmma02401Logic;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗グループコード
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;

	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧のIndex
	 */
	@PageScope
	public int goodsDetailsIndex;
	/**
	 * 商品一覧
	 */
	@PageScope
	public List<GoodsDetailsDto> goodsDetailsItems;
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
	/**
	 * 商品一覧項目（金額）
	 */
	@NumberConverter(pattern="\\#,##0")
	@PageScope
	public Integer gddGoodsPrice;
	/**
	 * 商品一覧項目（原価）
	 */
	@NumberConverter(pattern="\\#,##0")
	@PageScope
	public Integer gddGoodsCost;
	/**
	 * 商品一覧項目（ポイント区分名称）
	 */
	@PageScope
	public String gddPointKbnName;
	/**
	 * 商品一覧項目（ポイント）
	 */
	@PageScope
	public Integer gdsManualPoint;

	/**
	 * 商品一覧項目（店舗グループ名称）
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 商品一覧項目（店舗名称）
	 */
	@PageScope
	public String ofName;

	/**
	 * 商品一覧項目（表示用店舗名称）
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * ポイントシステム商品単位利用有無
	 */
	@PageScope
	public boolean pointSystemGoods;

	/**
	 * 商品一覧項目（消費税率）
	 */
	@PageScope
	public String goodsTaxName;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02405;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02405;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02405;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02405;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02405;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02405;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02405;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02405;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02405;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02405;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02405Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit02405Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@SubapplicationScope
	public String value;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02405Logic hmma02405Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02405";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

//		//データ検索
//		this.goodsSerch(true);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		if(this.isTenpo()){

			//店舗グループリスト取得
			this.schTenpoGroupItems =
				this.tenpoGroupLogic.getTenpoGroupShortNameLis(
						this.getHansokuUserDto().getCompanyCd(),	//会社コード
						this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
						true,										//所属権限グループ表示
						true,										//権限内店舗グループ表示
						true);										//権限内単独店舗表示

			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02405Items){
				this.pageLimit02405Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}

//			if(GrStr.isBlank(this.sortType02405)){
//				//デフォルトソートは商品名の昇順
//				this.sortType02405 = HmConst.SORT_GOODSNAME_ASC;
//			}

			if(null == this.goodsDetailsItems){
				//商品検索
				this.goodsSerch(false);
			}
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02405 == null ? 0 : this.page02405;
		this.clkPrevFlg = this.clkPrevFlg02405 == null ? false : this.clkPrevFlg02405;
		this.clkNextFlg = this.clkNextFlg02405 == null ? false : this.clkNextFlg02405;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02405 == null ? false : this.clkPrevBlockFlg02405;
		this.clkNextBlockFlg = this.clkNextBlockFlg02405 == null ? false : this.clkNextBlockFlg02405;
		this.clkLastFlg = this.clkLastFlg02405 == null ? false : this.clkLastFlg02405;
		this.lastPageNum = this.lastPageNum02405 == null ? 0 : this.lastPageNum02405;

		this.page02405 = null;
		this.clkPrevFlg02405 = null;
		this.clkNextFlg02405 = null;
		this.clkPrevBlockFlg02405 = null;
		this.clkNextBlockFlg02405 = null;
		this.clkLastFlg02405 = null;
		this.lastPageNum02405 = null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSearch() {

		//データ検索
		this.goodsSerch(true);

		return null;
	}

/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {

		// データ検索
		this.sortType02405 = true == HmConst.SORT_GOODSID_ASC.equals( this.sortType02405 ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {

		// データ検索
		this.sortType02405 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02405 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsPriceSort() {

		// データ検索
		this.sortType02405 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02405 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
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
		this.allDataCnt = this.hmma02405Logic.selectGoodsCnt(this, this.hansokuUserDto);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsDetailsItems = this.hmma02405Logic.selectGoodsBySkey(this, this.hansokuUserDto);

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02405Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 商品インポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02404Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02404")){
			return true;
		}
		return false;
	}

	/**
	 * 商品エクスポートのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02405Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02405")){
			return true;
		}
		return false;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ（ソート）				*/
/*----------------------------------------------*/
	/**
	 * 商品IDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortAscStyle(){

		return true == HmConst.SORT_GOODSID_ASC.equals( this.sortType02405 ) ? "display:inline;" : "display:none;";
	}
	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortDescStyle(){

		return true == HmConst.SORT_GOODSID_DESC.equals( this.sortType02405 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02405 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02405 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02405 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType02405 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsrowStyleClass() {
		return (goodsDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02405 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02405;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02405;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02405 = pageLimit;
	}

	/**
	 * 商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsItemsZero(){
		if(this.goodsDetailsItems == null || this.goodsDetailsItems.size() == 0)return true;
		return false;
	}

	/**
	 * ポイント付与対象判定
	 */
	public boolean isTargetPoint(){
		GoodsDetailsDto gDto = this.goodsDetailsItems.get(goodsDetailsIndex);
		return HmConst.GOODS_POINTKBN_AUTO.equals( gDto.getGddPointKbn() );
	}

	/**
	 * ポイント手動判定
	 */
	public boolean isManualPoint(){
		GoodsDetailsDto gDto = this.goodsDetailsItems.get(goodsDetailsIndex);
		return HmConst.GOODS_POINTKBN_MANUAL.equals( gDto.getGddPointKbn() );
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02405','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02405','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02405','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02405','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02405','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02405','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02405Form:pageLimit02405Items:" + this.pageLimit02405Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02405Items.get( this.pageLimit02405Index );

		this.pageLimit02405 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02405Items.get( this.pageLimit02405Index );

		if( null == this.pageLimit02405 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02405 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02402LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02405Form:goodsItems:" + this.goodsDetailsIndex + ":doHmma02402');";

	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02450LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02405Form:goodsItems:" + this.goodsDetailsIndex + ":doHmma02450');";

	}

	/**
	 * インポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02404LinkClass() {

		if (this.getDoHmma02404Disabled()) {
			return "btn btn_10c_disabled mr2 fleft";
		} else {
			return "btn btn_10c mr2 fleft";
		}
	}

	/**
	 * エクスポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02405LinkClass() {

		if (this.getDoHmma02405Disabled()) {
			return "btn btn_10c_disabled fleft ie6hackFloat";
		} else {
			return "btn btn_10c fleft ie6hackFloat";
		}
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn())){
			return "icoItemTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 店舗グループ区分が単独店舗の判定
	 */
	public boolean isTenpoGroupKbnOne(){
		GoodsDetailsDto gDto = this.goodsDetailsItems.get(goodsDetailsIndex);
		return HmConst.TENPO_GROUP_KBN_ONE.equals( gDto.getTenpoGroupKbn() );
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02410Onclick() {

		GoodsDetailsDto gDto =  goodsDetailsItems.get(this.goodsDetailsIndex);

		return "callHmma02410('" + gDto.getGdsGoodsId() + "'," + gDto.getTenpoGroupNo() + ");";
	}

	/**
	 * ポイント詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02411Onclick() {

		GoodsDetailsDto gDto =  goodsDetailsItems.get(this.goodsDetailsIndex);

		return "callHmma02411('" + gDto.getGdsGoodsId() + "'," + gDto.getTenpoGroupNo() + ");";
	}

	/**
	 * 商品個別消費税コードの有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsTaxCd() {

		if (this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsGoodsTaxCd() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}
}

