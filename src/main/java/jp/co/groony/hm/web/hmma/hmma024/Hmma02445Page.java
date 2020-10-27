/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsProperStockTempDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 在庫管理（適正在庫設定）
 * @author shirokawa
 *
 */
public class Hmma02445Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 一覧画面の検索キー（商品名）
	 */
	@PageScope
	public String schGoodsName02445;
	
	/**
	 * 適正在庫一時テーブルリスト
	 */
	@PageScope
	public List<GoodsProperStockTempDto> goodsProperStockTempItems;
	/**
	 * 適正在庫一時テーブルインデックス
	 */
	@PageScope
	public Integer goodsProperStockTempIndex;
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 先月の出庫
	 */
	@PageScope
	public Integer lastMonthGoodsOutCnt;
	/**
	 * 先週の出庫
	 */
	@PageScope
	public Integer lastWeekGoodsOutCnt;
	/**
	 * 平均出庫（月）
	 */
	@PageScope
	public Integer monthlyAverageGoodsOutCnt;
	/**
	 * 平均出庫（週）
	 */
	@PageScope
	public Integer weeklyAverageGoodsOutCnt;
	/**
	 * 適正在庫
	 */
	@PageScope
	public Integer goodsProperStockCnt;
	/**
	 * 適正在庫（変更前の値）
	 */
	@PageScope
	public Integer goodsProperStockCntOld;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02445Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02445Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	
	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;
	
	/**
	 * 自分を除いた親店舗グループ格納リスト
	 */
	@PageScope
	public List<Integer> parentTenpoGroupList;

	/**
	 * 自分を含めた子店舗グループ格納リスト
	 */
	@PageScope
	public List<Integer> childTenpoGroupList;
	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;
//	/**
//	 * 検索条件店舗グループコード　［詳細（会計）以外］
//	 */
//	@SubapplicationScope
//	public String schTenpoGroup;
	
	/**
	 * 選択中売上区分タブ
	 */
	@PageScope
	public String selectSalesKbnTab;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page02445;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02445;
	
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02445;
	
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02445;
	
	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02445;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02445Logic hmma02445Logic;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02445";
	
	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	
	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;
	
	/**
	 * 売上区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL = "salesKbnTabAll";
	
	/**
	 * 売上区分タブ名「店販」
	 */
	public static final String SALES_KBN_TAB_SELL = "salesKbnTabSell";
	
	/**
	 * 売上区分タブ名「業務」
	 */
	public static final String SALES_KBN_TAB_WORK = "salesKbnTabWork";
	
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
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}
		
		//店舗グループNOが設定されていない場合はエラーにする
		if(this.schTenpoGroup == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		//店舗グループが取得できなかった場合はエラーにする
		if(tgDto == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗名取得
		this.selectTenpoGroupName = tgDto.getTenpoGroupName();
		
		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab == null)this.selectSalesKbnTab = SALES_KBN_TAB_ALL;
		
		if(GrStr.isBlank(this.sortType02445)){
			//デフォルトソートは商品名の昇順
			this.sortType02445 = HmConst.SORT_GOODSNAME_ASC;
		}
		
		//適正在庫一時テーブルを作成する
		this.hmma02445Logic.insertTempList(this.request.getRequestedSessionId(), this.getHansokuUserDto(), this.getOfficeCd());
		
		//検索
		this.serch(true);
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02445Items){
				this.pageLimit02445Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
			
			//オフィスコード取得
			Integer officeCd = this.getOfficeCd();
			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//適正在庫の一時データが存在しなかった場合、一時データを作成する
			if(!this.hmma02445Logic.isTempData(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd))
				this.hmma02445Logic.insertTempList(sessionId, this.getHansokuUserDto(), officeCd);
		}
		
		return null;
	}
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate(){
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		
		//全件取得する
		List<GoodsProperStockTempDto> gpstList =this.hmma02445Logic.selectTempList(this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd(), SALES_KBN_TAB_ALL, null, null,  0, 0);
		
		//適正在庫一時データを適正在庫に登録する
		this.hmma02445Logic.updateList(gpstList, this.getHansokuUserDto().getHaUserId());
		
		return Hmma02440Page.class;
	}
	
	/**
	 * 売上区分タブ選択
	 * @return
	 */
	public Class doSelectSalesKbnTab(){
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		
		//再検索
		this.serch(true);
		
		return null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		
		//検索
		this.serch(false);
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		
		FormListDto formListDto =
			this.pageLimit02445Items.get( this.pageLimit02445Index );
		
		this.pageLimit02445 = formListDto.getValue();
		
		//再検索
		this.serch(true);
		
		return null;
	}
	
	/**
	 * 商品一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class doHmma02400() {
		
		return Hmma02400Page.class;
	}
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02445 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02445;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02445;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02445 = pageLimit;
	}
	
	/**
	 * 通常検索ボタン処理
	 */
	public Class doSerchNormal() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.serch(true);
		return null;
	}
	
	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class doGoodsNameSort() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02445 = HmConst.SORT_GOODSNAME_ASC.equals(this.sortType02445) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.serch(true);
		return null;
	}
	
	/**
	 * 先週の出庫ソート（昇順・降順）ボタン処理
	 */
	public Class doLastWeekGoodsOutCntSort() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02445 = HmConst.SORT_LAST_WEEK_GOODS_OUT_CNT_ASC.equals(this.sortType02445) ? HmConst.SORT_LAST_WEEK_GOODS_OUT_CNT_DESC : HmConst.SORT_LAST_WEEK_GOODS_OUT_CNT_ASC;
		this.serch(true);
		return null;
	}
	
	/**
	 * 先月の出庫ソート（昇順・降順）ボタン処理
	 */
	public Class doLastMonthGoodsOutCntSort() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02445 = HmConst.SORT_LAST_MONTH_GOODS_OUT_CNT_ASC.equals(this.sortType02445) ? HmConst.SORT_LAST_MONTH_GOODS_OUT_CNT_DESC : HmConst.SORT_LAST_MONTH_GOODS_OUT_CNT_ASC;
		this.serch(true);
		return null;
	}
	
	/**
	 * 平均出庫（週）（昇順・降順）ボタン処理
	 */
	public Class doWeeklyAverageGoodsOutCntSort() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02445 = HmConst.SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_ASC.equals(this.sortType02445) ? HmConst.SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_DESC : HmConst.SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_ASC;
		this.serch(true);
		return null;
	}
	
	/**
	 * 平均出庫（月）（昇順・降順）ボタン処理
	 */
	public Class doMonthlyAverageGoodsOutCntSort() {
		//変更されているデータを保存する
		this.hmma02445Logic.updateTempList(this.goodsProperStockTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02445 = HmConst.SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_ASC.equals(this.sortType02445) ? HmConst.SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_DESC : HmConst.SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_ASC;
		this.serch(true);
		return null;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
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
		this.allDataCnt = this.hmma02445Logic.selectCntTempList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab, this.schGoodsName02445);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		//適正在庫一時データの取得（ページ単位）
		this.goodsProperStockTempItems = this.hmma02445Logic.selectTempList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab, this.schGoodsName02445, this.sortType02445, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page02445 == null ? 0 : this.page02445;
		this.clkPrevFlg = this.clkPrevFlg02445 == null ? false : this.clkPrevFlg02445;
		this.clkNextFlg = this.clkNextFlg02445 == null ? false : this.clkNextFlg02445;
//		this.clkPrevBlockFlg = this.clkPrevBlockFlg02445 == null ? false : this.clkPrevBlockFlg02445;
//		this.clkNextBlockFlg = this.clkNextBlockFlg02445 == null ? false : this.clkNextBlockFlg02445;
		this.clkLastFlg = this.clkLastFlg02445 == null ? false : this.clkLastFlg02445;
		this.lastPageNum = this.lastPageNum02445 == null ? 0 : this.lastPageNum02445;
		
		this.page02445 = null;
		this.clkPrevFlg02445 = null;
		this.clkNextFlg02445 = null;
//		this.clkPrevBlockFlg02445 = null;
//		this.clkNextBlockFlg02445 = null;
		this.clkLastFlg02445 = null;
		this.lastPageNum02445 = null;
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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 対象商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsProperStockTempItemsZero(){
		if(this.goodsProperStockTempItems == null || this.goodsProperStockTempItems.size() == 0)return true;
		return false;
	}
	
	/**
	 * 売上区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}
	
	/**
	 * 売上区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}
	
	/**
	 * 売上区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsProperStockTempRowStyleClass() {
		return (this.goodsProperStockTempIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02445','doMoveSelfPage',0,false,false,false,false,false,0);";
		}
		
		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );
		
		return "movePage024('02445','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02445','doMoveSelfPage',0,false,false,false,false,false,0);";
		}
		
		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );
		
		return "movePage024('02445','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02445Form:pageLimit02445Items:" + this.pageLimit02445Index + ":doSelectPageLimit');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto =
			this.pageLimit02445Items.get( this.pageLimit02445Index );
		
		if( null == this.pageLimit02445 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit02445 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
	
	/**
	 * 売上区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}
	
	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}
	
	/**
	 * 売上区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_WORK)) return "stay";
		else return "";
	}
	
	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsProperStockTempItems.get(this.goodsProperStockTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsProperStockTempItems.get(this.goodsProperStockTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsProperStockTempItems.get(this.goodsProperStockTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}
	
	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsProperStockTempItems.get(this.goodsProperStockTempIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsProperStockTempItems.get(this.goodsProperStockTempIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsProperStockTempItems.get(this.goodsProperStockTempIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}
	
	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 先週の出庫ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastWeekGoodsOutCntSortAscStyle(){

		return true == HmConst.SORT_LAST_WEEK_GOODS_OUT_CNT_ASC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 先週の出庫ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastWeekGoodsOutCntSortDescStyle(){

		return true == HmConst.SORT_LAST_WEEK_GOODS_OUT_CNT_DESC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 先月の出庫ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastMonthGoodsOutCntSortAscStyle(){

		return true == HmConst.SORT_LAST_MONTH_GOODS_OUT_CNT_ASC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 先月の出庫ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastMonthGoodsOutCntSortDescStyle(){

		return true == HmConst.SORT_LAST_MONTH_GOODS_OUT_CNT_DESC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 平均出庫（週）ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getWeeklyAverageGoodsOutCntSortAscStyle(){

		return true == HmConst.SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_ASC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 平均出庫（週）ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getWeeklyAverageGoodsOutCntSortDescStyle(){

		return true == HmConst.SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_DESC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 平均出庫（月）ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getMonthlyAverageGoodsOutCntSortAscStyle(){

		return true == HmConst.SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_ASC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 平均出庫（月）ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getMonthlyAverageGoodsOutCntSortDescStyle(){

		return true == HmConst.SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_DESC.equals( this.sortType02445 ) ? "display:inline;" : "display:none;";
	}
	
}
