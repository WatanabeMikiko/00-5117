/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSelectTempDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品追加
 * @author kubota
 *
 */
public class Hmma0244BPage extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧画面の検索キー（商品名）
	 */
	@PageScope
	public String schGoodsName0244B;

	/**
	 * 商品入出庫入力一時テーブルリスト
	 */
	@PageScope
	public List<GoodsSelectTempDto> goodsSelectTempItems;

	/**
	 * 商品入出庫入力一時テーブルインデックス
	 */
	@PageScope
	public Integer goodsSelectTempIndex;

	/**
	 * 商品コード
	 */
	@PageScope
	public String goodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;

	/**
	 * 追加対象選択有無
	 */
	@PageScope
	public Boolean goodsSelectTarget;

	/**
	 * 一覧画面の検索キー（仕入先コードリスト）
	 */
	@PageScope
	public List<FormListDto> schSupplierCd0244BItems;
	/**
	 * 一覧画面の検索キー（仕入先コード）
	 */
	@PageScope
	public Integer schSupplierCd0244B;

	/**
	 * 一覧画面の検索キー（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroup0244BItems;
	/**
	 * 一覧画面の検索キー（商品グループ）
	 */
	@PageScope
	public String schGoodsGroup0244B;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit0244BItems;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit0244BIndex;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;
	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;
	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;
	/**
	 * 選択中商品区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab0244B;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page0244B;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg0244B;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum0244B;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg0244B;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg0244B;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma0244BLogic hmma0244BLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma0244B";
	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	/**
	 * 商品区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL 	= "salesKbnTabAll";
	/**
	 * 商品区分タブ名「店販」
	 */
	public static final String SALES_KBN_TAB_SELL	= "salesKbnTabSell";
	/**
	 * 商品区分タブ名「業務」
	 */
	public static final String SALES_KBN_TAB_WORK	= "salesKbnTabWork";
	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma0244BPage.class);

	/**
	 * 呼び出し元に伴った戻るボタン制御
	 */
	private Boolean orderFlg	= true ;
	private Boolean inGoodsFlg	= false ;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//仕入先リストの取得
		this.schSupplierCd0244BItems =
				this.hmma0244BLogic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		// 商品グループ名の取得
		this.schGoodsGroup0244BItems =
				this.hmma0244BLogic.getGoodsGroupList(this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd());

		//店舗グループセット
		this.initTenpoGroup(false);

		//選択中商品区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab0244B == null) {
			this.selectSalesKbnTab0244B = SALES_KBN_TAB_ALL;
		}

		if(GrStr.isBlank(this.sortType0244B)){
			//デフォルトソートは商品名の昇順
			this.sortType0244B = HmConst.SORT_GOODSNAME_ASC;
		}

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 全件数取得
		this.allDataCnt = this.hmma0244BLogic.selectCntInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab0244B, this.schGoodsName0244B, this.schSupplierCd0244B, this.schGoodsGroup0244B);
		if (0 == this.allDataCnt) {
			//商品選択リストの一時データを作成する
			this.hmma0244BLogic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd);
		}

		//検索
		this.serch(true);

		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02447.html") ){
			this.orderFlg	= true ;
			this.inGoodsFlg	= false ;
		} else if ( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02449.html") ) {
			this.orderFlg	= false ;
			this.inGoodsFlg	= true ;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit0244BItems){
				this.pageLimit0244BItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
		}

		return null;
	}

	/**
	 * 商品入出庫入力一時テーブルリスト取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma0244BLogic.selectCntInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab0244B, this.schGoodsName0244B, this.schSupplierCd0244B, this.schGoodsGroup0244B);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsSelectTempItems = this.hmma0244BLogic.selectInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab0244B, this.schGoodsName0244B, this.schSupplierCd0244B, this.schGoodsGroup0244B, this.sortType0244B, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
	}

	/**
	 * 商品区分タブ選択
	 * @return
	 */
	public Class<?> doSelectSalesKbnTab(){
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());

		//検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());

		FormListDto formListDto =
			this.pageLimit0244BItems.get( this.pageLimit0244BIndex );

		this.pageLimit0244B = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate(){
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());

		return null;
	}

	/**
	 * 商品一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {
		return Hmma02400Page.class;
	}

	public Class<?> doHmma02447(){
		return Hmma02447Page.class;
	}

	public Class<?> doAddGoods2OrderList(){
		if(GrStr.isBlank(this.pageLimit02447))this.pageLimit02447 = Integer.valueOf(this.getIniPageLimit()).toString();
		this.invokerObject02447 = "Hmma0244BPage" ;
		this.doUpdate();
		return Hmma02447Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum0244B = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum0244B;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit0244B;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit0244B = pageLimit;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.serch(true);
		return null;
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());
		// データ検索
		this.sortType0244B = true == HmConst.SORT_GOODSID_ASC.equals( this.sortType0244B ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType0244B = HmConst.SORT_GOODSNAME_ASC.equals(this.sortType0244B) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 仕入先名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSupplierNameSort() {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType0244B = HmConst.SORT_SUPPLIERNAME_ASC.equals(this.sortType0244B) ? HmConst.SORT_SUPPLIERNAME_DESC : HmConst.SORT_SUPPLIERNAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 仕入先名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsGroupNameSort() {
		//変更されているデータを保存する
		this.hmma0244BLogic.updateInputList(this.goodsSelectTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType0244B = HmConst.SORT_GOODS_GROUP_NAME_ASC.equals(this.sortType0244B) ? HmConst.SORT_GOODS_GROUP_NAME_DESC : HmConst.SORT_GOODS_GROUP_NAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page0244B == null ? 0 : this.page0244B;
		this.clkPrevFlg = this.clkPrevFlg0244B == null ? false : this.clkPrevFlg0244B;
		this.clkNextFlg = this.clkNextFlg0244B == null ? false : this.clkNextFlg0244B;
		this.clkLastFlg = this.clkLastFlg0244B == null ? false : this.clkLastFlg0244B;
		this.lastPageNum = this.lastPageNum0244B == null ? 0 : this.lastPageNum0244B;

		this.page0244B = null;
		this.clkPrevFlg0244B = null;
		this.clkNextFlg0244B = null;
		this.clkLastFlg0244B = null;
		this.lastPageNum0244B = null;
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

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
	}

	/**
	 * オフィスコード取得
	 * @return
	 */
	private Integer getOfficeCd(){
		//選択中の単独店舗グループコードから店舗コード取得
		return this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean isTenpoGroup(){
		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 商品区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab0244B.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 商品区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab0244B.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 商品区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab0244B.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}

	/**
	 * 対象商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsSelectTempItemsZero(){
		if(this.goodsSelectTempItems == null || this.goodsSelectTempItems.size() == 0)return true;
		return false;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsSelectTempRowStyleClass() {
		return (this.goodsSelectTempIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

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
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('0244B','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('0244B','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('0244B','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('0244B','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma0244BForm:pageLimit0244BItems:" + this.pageLimit0244BIndex + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit0244BItems.get( this.pageLimit0244BIndex );

		if( null == this.pageLimit0244B ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit0244B ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 商品区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab0244B.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 商品区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab0244B.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 商品区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(this.selectSalesKbnTab0244B.equals(SALES_KBN_TAB_WORK)) return "stay";
		else return "";
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 商品グループのアイコンのクラス指定
	 * @return
	 */
	public String getGoodsGroupSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "icoItemGroup";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSelectTempItems.get(this.goodsSelectTempIndex).getGoodsSalesKbn())){
			return "icoItemGroupUses";
		}
		return "";
	}

	/**
	 * 商品IDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortAscStyle(){
		return true == HmConst.SORT_GOODSID_ASC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品IDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortDescStyle(){
		return true == HmConst.SORT_GOODSID_DESC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){
		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){
		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 仕入先名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSupplierNameSortAscStyle(){
		return true == HmConst.SORT_SUPPLIERNAME_ASC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 仕入先名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSupplierNameSortDescStyle(){
		return true == HmConst.SORT_SUPPLIERNAME_DESC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品グループ名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsGroupNameSortAscStyle(){
		return true == HmConst.SORT_GOODS_GROUP_NAME_ASC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品グループ名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsGroupNameSortDescStyle(){
		return true == HmConst.SORT_GOODS_GROUP_NAME_DESC.equals( this.sortType0244B ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 注文管理画面戻るボタンのの有効無効化
	 * @return
	 */
	public boolean isOrderFlg(){
		return this.orderFlg ;
	}

	/**
	 * 入庫管理画面戻るボタンのの有効無効化
	 * @return
	 */
	public boolean isInGoodsFlg(){
		return this.inGoodsFlg ;
	}

}
