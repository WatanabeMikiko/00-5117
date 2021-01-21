/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.util.GrStr;

/**
 * 商品一覧
 * @author
 *
 */
public class Hmma0244DPage extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 商品移動数
	 */
	@PageScope
	public Integer moveGoodsCnt ;

	/**
	 * 商品移動種別
	 */
	@PageScope
	public String goodsMoveKind;

	/**
	 * 商品移動削除フラグ
	 */
	@PageScope
	public boolean moveGoodsDeleteFlag;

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
	public String goodsCd;
	/**
	 * 商品一覧項目（商品名）
	 */
	@PageScope
	public String goodsName;
	/**
	 * 商品一覧項目（商品グループ名称）
	 */
	@PageScope
	public String goodsGroupName;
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
	public List<FormListDto> pageLimit0244DItems;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit0244DIndex;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 選択店舗CDto文字列
	 */
	@PageScope
	public String selectedShopStr;

	/**
	 * 一括出庫用選択商品リスト
	 */
	@SubapplicationScope
	public List<GoodsInOutInputTempDto> selectedGdsInOutInputItems;
	/**
	 * 一括出庫用選択商品
	 */
	@PageScope
	public int selectedGdsInOutInputIndex;

	/**
	 * 移動先商品区分
	 */
	@Required
	@SubapplicationScope
	public String goodsKbn;

	/**
	 * 移動先商品区分リスト
	 */
	@SubapplicationScope
	public List <FormListDto> goodsKbnItems;

	public String movePlaceFlg ;	// 移動場所種別（商品区分間/店舗間）
	public String moveToPlace; //移動先選択店舗

	/**
	 * 選択店舗リスト
	 */
	@SubapplicationScope
	public List<String> selectedShopList;

	/**
	 * 選択店舗グループ名
	 */
	@SubapplicationScope
	public String selectTenpoGroupName;

	/**
	 * 表示選択店舗リスト
	 */
	@PageScope
	public List<TenpoGroupDto> dispSelectedShopItems;

	/**
	 * 表示選択店舗Index
	 */
	@PageScope
	public int dispSelectedShopIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 在庫数
	 */
	@PageScope
	public Integer goodsStockCnt;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum0244D;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType0244D;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit0244D;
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

	/**
	 * 再描画時の表示メッセージID
	 */
	@SubapplicationScope
	public String infoMessageId ;

	/**
	 * ｢店舗間｣ラジオボタンdisabledプロパティ
	 */
	@PageScope
	public String moveGoodsShopFlgDisabled;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 一括出庫の途中保存データ読み込み判別フラグ
	 * （true:途中保存を読み込んだ false;途中保存を読み込んでない）
	 */
	@SubapplicationScope
	public boolean hasGoodsOutListLoaded;

	/**
	 * 途中保存の削除機能を利用可能
	 */
	@SubapplicationScope
	public boolean deleteAvailable;


	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page0244D;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg0244D;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum0244D;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg0244D;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg0244D;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg0244D;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg0244D;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma0244DLogic hmma0244DLogic;
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma0244D";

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
/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/
		//店舗グループセット
		this.initTenpoGroup(false);

		//商品区分間移動先の設定
		this.goodsKbnItems =  new ArrayList<FormListDto>();
		goodsKbnItems.add(new FormListDto("店販", "2"));
		goodsKbnItems.add(new FormListDto("業務", "3"));
		if(this.goodsMoveKind ==null){
			this.goodsMoveKind = "goodsKbn";
		}

		//途中保存読み込みを判別
		if(this.hasGoodsOutListLoaded == true) {
			deleteAvailable = true;
			//リセット
			this.hasGoodsOutListLoaded = false;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit0244DItems){
			this.pageLimit0244DItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}
		//商品グループリストの設定
		if(null == this.schGoodsGroupItems){
			this.schGoodsGroupItems = this.hmma0244DLogic.selectGoodsGroup(this);
		}
		//原材料グループリストの設定
		if(null == this.schMaterialGroupItems){
			this.schMaterialGroupItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);
		}

		if(GrStr.isBlank(this.sortType0244D)){
			//デフォルトソートは商品名の昇順
			this.sortType0244D = HmConst.SORT_GOODSNAME_ASC;
		}
		if(GrStr.isBlank(this.searchTypeName)){
			this.searchTypeName = "通常検索結果をさらに絞り込む";
		}
		if(null == this.goodsItems){
			//商品検索
			this.goodsSerch(false);
		}

		//選択された移動先店舗の設定
		if(selectedShopStr != null){
			this.selectedShopList =  Arrays.asList(selectedShopStr.split(","));
			this.dispSelectedShopItems = this.hmma0244DLogic.getDispSelectedShop(this.getHansokuUserDto().getCompanyCd(), this.selectedShopList);
		} else if(selectedShopStr == null) {
			//未選択時はクリア
			this.selectedShopList = null;
			this.dispSelectedShopItems = null;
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

		this.page = this.page0244D == null ? 0 : this.page0244D;
		this.clkPrevFlg = this.clkPrevFlg0244D == null ? false : this.clkPrevFlg0244D;
		this.clkNextFlg = this.clkNextFlg0244D == null ? false : this.clkNextFlg0244D;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg0244D == null ? false : this.clkPrevBlockFlg0244D;
		this.clkNextBlockFlg = this.clkNextBlockFlg0244D == null ? false : this.clkNextBlockFlg0244D;
		this.clkLastFlg = this.clkLastFlg0244D == null ? false : this.clkLastFlg0244D;
		this.lastPageNum = this.lastPageNum0244D == null ? 0 : this.lastPageNum0244D;

		this.page0244D = null;
		this.clkPrevFlg0244D = null;
		this.clkNextFlg0244D = null;
		this.clkPrevBlockFlg0244D = null;
		this.clkNextBlockFlg0244D = null;
		this.clkLastFlg0244D = null;
		this.lastPageNum0244D = null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsNameSort() {

		// データ検索
		this.sortType0244D = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType0244D ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsPriceSort() {

		// データ検索
		this.sortType0244D = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType0244D ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit0244DItems.get( this.pageLimit0244DIndex );

		if( null == this.pageLimit0244D ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit0244D ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.allDataCnt = this.hmma0244DLogic.selectGoodsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma0244DLogic.selectGoodsBySkey(this);

	}


	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGoodsNameSortAscDisabled(){

		if(HmConst.SORT_GOODSNAME_ASC.equals(this.sortType0244D)){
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

		if(HmConst.SORT_GOODSNAME_DESC.equals(this.sortType0244D)){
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

		if(HmConst.SORT_GOODSPRICE_ASC.equals(this.sortType0244D)){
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

		if(HmConst.SORT_GOODSPRICE_DESC.equals(this.sortType0244D)){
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
		this.pageNum0244D = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum0244D;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit0244D;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit0244D = pageLimit;
	}

	/**
	 * 商品リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoodsLink1Onclick() throws IOException{
		return "returnGoods('" + this.goodsItems.get(this.goodsIndex).getGdsGoodsName() + "')";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType0244D ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType0244D ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType0244D ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType0244D ) ? "display:inline;" : "display:none;";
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
	public String getDoHmma02416Onclick() {

		GoodsDto gDto =  this.goodsItems.get(this.goodsIndex);

		if( GrStr.isBlank( this.schTenpoGroup ) == true ) {
			return "callHmma02410('" + gDto.getGdsGoodsId() + "');";
		} else {
			return "callHmma02616('" + gDto.getGdsGoodsId() + "'," + this.schTenpoGroup + ");";
		}
	}



	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getSelectPageLimitLinksOnclick() {

		return 	"linkPage('" + this.pageLimit0244DIndex + "');";
//		return 	"linkSubmit('includeChildBody:hmma0244DForm:pageLimit0244DItems:" + this.pageLimit0244DIndex + "');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit0244DItems.get( this.pageLimit0244DIndex );

		this.pageLimit0244D = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 出庫内容保存
	 * @return
	 */
	public Class<?> doSaveGoodsOutMove() {
		return Hmma02440Page.class;
	}

	/**
	 * 商品移動処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doMoveGoods() {

		int i = 0;
		//出庫処理ができない商品があればfalse
		boolean allCompleteFlag = true;
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();

		if(this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SHOP) && this.selectedShopList == null	){
			FacesMessageUtil.addInfoMessage("Eapp1932");
			return null;
		}

		//エラーチェック
		for(GoodsInOutInputTempDto gioiDto : selectedGdsInOutInputItems){

			//商品移動数チェック
			if ( null == gioiDto.getMoveGoodsCnt() || gioiDto.getMoveGoodsCnt() <= 0) {
				allCompleteFlag = false;
				facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1314");
				i++;
				continue;
			}

			if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SALES) ) {

				// 商品区分間商品移動
				if ( gioiDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) && this.goodsKbn.equals(HmConst.GOODS_SALES_KBN_WORK)) {
					// 店販から業務へ移動の場合
					int ret = this.hmma0244DLogic.moveGoodsSell2WorkCheck(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, gioiDto.getGoodsId(), gioiDto.getMoveGoodsCnt(), this.getHansokuUserDto().getHaUserId());
					if (1 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1287");
					} else if (2 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1287");
					} else if (3 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1288");
					} else if (4 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1288");
					} else if (5 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1298");
					} else if (0 == ret) {

					}
					//移動がされない商品があるとき
					if(ret != 0){
						allCompleteFlag = false;
					}
				} else if (gioiDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) && this.goodsKbn.equals(HmConst.GOODS_SALES_KBN_SELL)) {
					// 業務から店販へ移動の場合
					int ret = this.hmma0244DLogic.moveGoodsWork2SellCheck(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, gioiDto.getGoodsId(), gioiDto.getMoveGoodsCnt(), this.getHansokuUserDto().getHaUserId());
					if (1 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1287");
					} else if (2 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1287");
					} else if (3 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1288");
					} else if (4 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1288");
					} else if (5 == ret) {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1298");
					} else if (0 == ret) {

					}
					//移動がされない商品があるとき
					if(ret != 0){
						allCompleteFlag = false;
					}
				} else {
					//商品区分間商品移動の対象でない商品のとき
					if(gioiDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) && this.goodsKbn.equals(HmConst.GOODS_SALES_KBN_SELL)){
						//店販から店販へ移動の場合
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":goodsName","Eapp1315");
					} else if(gioiDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) && this.goodsKbn.equals(HmConst.GOODS_SALES_KBN_WORK)){
						//業務から業務へ移動の場合
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":goodsName","Eapp1315");
					} else {
						facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":goodsName","Eapp0001");
					}

					allCompleteFlag = false;
				}
			} else if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SHOP) ) {
				// 店舗間商品移動
				int ret = this.hmma0244DLogic.moveGoodsSelf2OtherCheck(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, gioiDto.getGoodsSalesKbn(), gioiDto.getGoodsId(), gioiDto.getMoveGoodsCnt(), this.schTenpoGroup, this.dispSelectedShopItems, this.getHansokuUserDto().getHaUserId());
				if (1 == ret) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp0001");
				} else if (2 == ret) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp0001");
				} else if (3 == ret) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1288");
				} else if (4 == ret) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1288");
				} else if (5 == ret) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":moveGoodsCnt","Eapp1289");
				} else if (6 == ret) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma0244DForm:selectedGdsInOutInputItems:"+ i +":goodsName","Eapp1317");
				} else if (0 == ret) {

				}
				//移動がされない商品があるとき
				if(ret != 0){
					allCompleteFlag = false;
				}
			}
			i++;
		}

		//1件でもエラーがあれば後続の出庫処理をしない
		if(allCompleteFlag == false){
			FacesMessageUtil.addInfoMessage("Eapp1316");
			return null;
		}

		//出庫処理
		for(GoodsInOutInputTempDto gioiDto : selectedGdsInOutInputItems) {

			if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SALES) ) {
				// 商品区分間商品移動
				if ( gioiDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) && this.goodsKbn.equals(HmConst.GOODS_SALES_KBN_WORK)) {
					// 店販から業務へ移動の場合
					this.hmma0244DLogic.moveGoodsSell2Work(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, gioiDto.getGoodsId(), gioiDto.getMoveGoodsCnt(), this.getHansokuUserDto().getHaUserId());

					//商品入出庫入力用の一時データを作成する
					this.hmma0244DLogic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);

				} else if (gioiDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) && this.goodsKbn.equals(HmConst.GOODS_SALES_KBN_SELL)) {
					// 業務から店販へ移動の場合
					this.hmma0244DLogic.moveGoodsWork2Sell(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, gioiDto.getGoodsId(), gioiDto.getMoveGoodsCnt(), this.getHansokuUserDto().getHaUserId());

					this.hmma0244DLogic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);

				}
			} else if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SHOP) ) {
				// 店舗間商品移動
				this.hmma0244DLogic.moveGoodsSelf2Other(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, gioiDto.getGoodsSalesKbn(), gioiDto.getGoodsId(), gioiDto.getMoveGoodsCnt(), this.schTenpoGroup, this.dispSelectedShopItems, this.getHansokuUserDto().getHaUserId());

				this.hmma0244DLogic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);
			}
		}
		//途中保存読み込みから出庫操作で途中保存データを削除
		if(deleteAvailable == true) {
			this.hmma0244DLogic.moveGoodsSaveDelete(this.getHansokuUserDto().getCompanyCd(), officeCd, this.getHansokuUserDto().getHaUserId());
		}

		//遷移ページ先描画時に表示する
		this.infoMessageId = "Iapp1254";
		return Hmma02440Page.class;
	}

	/**
	 * オフィスコード取得
	 * @return
	 */
	private Integer getOfficeCd(){
		//選択中の単独店舗グループコードから店舗コード取得
		return this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
	}

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	private void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

	}


	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.selectedGdsInOutInputItems.get(this.selectedGdsInOutInputIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.selectedGdsInOutInputItems.get(this.selectedGdsInOutInputIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.selectedGdsInOutInputItems.get(this.selectedGdsInOutInputIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}





	/**
	 * 表示用選択店舗リストがあるか
	 * @return
	 */
	public boolean isDispSelectedShopExistCheck(){
		if(!(this.dispSelectedShopItems == null || this.dispSelectedShopItems.size() == 0)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 一覧の商品を削除
	 * @return
	 */
	public Class<?> doDelete() {
		 List<GoodsInOutInputTempDto> newGoodsInOutInputTempDtoList = new ArrayList<GoodsInOutInputTempDto>();
		for(GoodsInOutInputTempDto goodsInOutInputTempDto : this.selectedGdsInOutInputItems){
			if(goodsInOutInputTempDto.isMoveGoodsDeleteFlag()){
				continue;
			}
			newGoodsInOutInputTempDtoList.add(goodsInOutInputTempDto);
		}
		this.selectedGdsInOutInputItems = newGoodsInOutInputTempDtoList;

		//全て削除された場合は在庫管理画面に戻す
		if(this.selectedGdsInOutInputItems.size() == 0) {
			this.infoMessageId = "Iapp1255";
			return Hmma02440Page.class;
		}

		return null;
	}

	/**
	 * 単独店舗所属ユーザは店舗間を非活性
	 * @return
	 */
	public boolean getMoveGoodsShopFlgDisabled(){
		if((HmConst.TENPO_GROUP_KBN_ONE.equals(kengenTenpoGroupKbn))){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品出庫リスト保存処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doMoveGoodsSave() {
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();
		//保存処理
		this.hmma0244DLogic.moveGoodsSave(this.getHansokuUserDto().getCompanyCd(), officeCd, this.getHansokuUserDto().getHaUserId(), selectedGdsInOutInputItems);
		this.infoMessageId = "Iapp1256";
		return Hmma02440Page.class;
	}

	/**
	 * 商品出庫リストの途中保存データの削除
	 * @return
	 */
	public Class<?> doMoveGoodsSaveDelete() {
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();
		//削除処理
		this.hmma0244DLogic.moveGoodsSaveDelete(this.getHansokuUserDto().getCompanyCd(), officeCd, this.getHansokuUserDto().getHaUserId());
		this.infoMessageId = "Iapp1257";
		return Hmma02440Page.class;
	}

	/**
	 * 商品出庫リストの途中保存データの存在の有無
	 * @return
	 */
	public boolean isMoveGoodsSaveExsist(){
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();
		if(hmma0244DLogic.moveGoodsSaveExsist(this.getHansokuUserDto().getCompanyCd(), officeCd) == true) {
			return true;
		}else {
			return false;
		}
	}

}

