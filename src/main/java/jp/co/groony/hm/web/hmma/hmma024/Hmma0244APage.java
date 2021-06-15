/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsInOutHistoryDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.hmma005.Hmma005Logic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 在庫管理（商品入庫管理）
 * @author kubota
 *
 */
public class Hmma0244APage extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧画面の検索キー（商品名）
	 */
	@PageScope
	public String schGoodsName0244A;

	/**
	 * 商品入庫管理テーブルリスト
	 */
	@PageScope
	public List<GoodsInOutHistoryDto> goodsInOutHistoryItems;

	/**
	 * 商品入庫管理テーブルインデックス
	 */
	@PageScope
	public Integer goodsInOutHistoryIndex;


	/**
	 * 商品コード
	 */
	@PageScope
	public String publicGoodsCd;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 個数
	 */
	@PageScope
	public Integer goodsInOutCnt;

	/**
	 * 作業内容
	 */
	@PageScope
	public String goodsInOutOpeText;

	/**
	 * 作業内容
	 */
	@PageScope
	public String goodsInOutOpeNote;

	/**
	 * 移動元店舗名
	 */
	@PageScope
	public String fromShopName;


	/**
	 * 店舗名
	 */
	@PageScope
	public String shop;

	/**
	 * 移動先店舗名
	 */
	@PageScope
	public String toShopName;

	/**
	 * 作業日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp goodsInOutDate;

    /**
     * 仕入先名
     */
    @PageScope
    public String supplierName;

    /**
     * 仕入先
     */
    @PageScope
    public String supplierCd;

    /**
     * 原価(注文時)
     */
    @PageScope
    @NumberConverter(pattern="#,###.##")
    public Double orderGoodsCost;

    /**
     * 原価合計(注文時)
     */
    @PageScope
    @NumberConverter(pattern="#,###.##")
    public Double totalOrderGoodsCost;

    /**
     * 仕入先名 リスト
     */
    @SubapplicationScope
    public List<FormListDto> supplierCdItems;

	/**
	 * 一覧画面の検索キー（商品名）複数
	 */
	@PageScope
	public String[] schGoodsNameMulti0244A;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit0244AItems;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit0244AIndex;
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
	@PageScope
	public String selectSalesKbnTab0244A;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page0244A;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg0244A;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum0244A;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg0244A;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg0244A;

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
	/**
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma0244ALogic hmma0244ALogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma0244A";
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
	@SuppressWarnings("unused")
	private static Logger clog = Logger.getLogger(Hmma0244APage.class);

	/**
	 * product Id
	 */
	@PageScope
	public String productId;

	/**
	 * product Name
	 */
	@PageScope
	public String productName;

	/**
	 * Shop Name
	 */
	@PageScope
	public String[] shopName;

	/**
	 * VIEW by Shop list for selecting shop
	 */
	@PageScope
	public List<FormListDto> shopNameItems;

	/**
	 * Indicates the work start time
	 */
	@PageScope
	@LongRange(target = "serch,doSerchNormal")
	@TimestampConverter(pattern="HH:mm", target = "serch,doSerchNormal")
	public Timestamp workStartTime;

	/**
	 * Indicates the work start date
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp workStartDate;

	/**
	 * Indicates the work end time
	 */
	@PageScope
	@LongRange(target = "serch,doSerchNormal")
	@TimestampConverter(pattern="HH:mm", target = "serch,doSerchNormal")
	public Timestamp workEndTime;

	/**
	 * Indicates the work end date
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp workEndDate;

	/**
	 * Indicates the work start date and time
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp workStartTimestamp;

	/**
	 * Indicates the work end date and time
	 */
	@PageScope

	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp workEndTimestamp;

	/**
	 * VIEW by work category list to select work category
	 */
	@PageScope
	public List<FormListDto> workCategoryItems;

	/**
	 * Creating array for selected work category
	 */
	@PageScope
	public Integer[] workCategory;

	/**
	 * List for selected work category list
	 */
	public List<Integer> categoryList;

	/**
	 * sales categories of pos machine 12 and 21
	 */
	public List<Integer> salesCategoryList;

	/**
	 * Inventory cost (total)
	 */
	@NumberConverter(pattern="#,##0.00")
	@PageScope
	public Integer goodsFinalPrice;

	/**
	 * Inventory cost (total)
	 */
	@NumberConverter(pattern="#,##0.00")
	@PageScope
	public Long goodsFinalRate;

	/**
	 * Inventory cost per unit
	 */
	@NumberConverter(pattern="#,##0.00")
	@PageScope
	public Integer goodsRate;

	/**
	 * Inventory cost per unit total
	 */
	@NumberConverter(pattern="#,##0.00")
	@PageScope
	public Integer goodsPrice;



	/**
	 * goods out count from shop
	 */
	@PageScope
	public int goodsOutCnt;
	public Hmma005Logic hmma005Logic;

	/**
	 * work category list order selection
	 */
    @PageScope
	public boolean isOrder;

    /**
     * work category list return selection
     */
    @PageScope
	public boolean isReturns;

    /**
     * work category list Goods Receipt Between Stores selection
     */
    @PageScope
	public boolean isGoodsReceiptBetweenStores;

    /**
     * work category list Goods Receipt Between Compartment selection
     */
    @PageScope
	public boolean isGoodsReceiptBetweenCompartments;

    /**
     *  work category list sale selection
     */
    @PageScope
	public boolean isSale;

    /**
     *  work category Consumption selection
     */
    @PageScope
	public boolean isConsumption;

    /**
     * work category Adjustment selection
     */
    @PageScope
	public boolean isAdjustment;

    /**
     * work category Issue Between Stores selection
     */
    @PageScope
	public boolean isIssueBetweenStores;

    /**
     * work category Goods Issue Between Compartments selection
     */
    @PageScope
	public boolean isGoodsIssueBetweenCompartments;

    /**
     * work category for returned goods
     */
    @PageScope
    public boolean isGoodsReturn;

    /**
     * stores operation code for work category
     * for goods return/Sales (work category -12 or 21)
     */
    @PageScope
    public Integer[]goodsSalesAndReturnCategory;

    /**
     * String used as flag to join union query
     */
    @PageScope
    String salesFlg = null;

    /**
     * Dynamic display of category filters for search
     * and content filtering when param_cd is set to off
     */
    @PageScope
    public boolean isDisplayAllCategory;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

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

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + this.getHansokuUserDto().getCompanyCd() + "_" + this.getHansokuUserDto().getHaUserId() + "_" + GrStr.getRandomStr();
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//選択中商品区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab0244A == null) {
			this.selectSalesKbnTab0244A = SALES_KBN_TAB_ALL;
		}

		if(GrStr.isBlank(this.sortType0244A)){
			//デフォルトソートは作成日時の昇順
			this.sortType0244A = HmConst.SORT_SALES_DATE_DESC;
		}

		//仕入先リストの所得
		this.supplierCdItems = this.hmma0244ALogic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		isDisplayAllCategory = HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(),null,HmConst.HMMA_CUSTOMIZE_GOODS_IN_OUT_HISTORY));

		//検索
		this.serch(true);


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
			if(null == this.pageLimit0244AItems){
				this.pageLimit0244AItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
		}
		if(null == this.shopNameItems){
			//店舗の取得
			List<OfficeDto> oList = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
			this.shopNameItems = new ArrayList<FormListDto>();
			for (OfficeDto oDto : oList) {
				this.shopNameItems.add(new FormListDto(oDto.getOfNameDisp(), String.valueOf(oDto.getOfficeCd())));
			}
		}


		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 店舗グループ選択
	 * @return
	 */
	public Class<?> doSelectTenpoGroup(){
		//店舗グループセット
		this.initTenpoGroup(true);	// 全店を対象に含めるためfalseをtrueに変更する(2014.3.17 kubota)

		//商品区分タブにすべてを設定
		this.selectSalesKbnTab0244A = SALES_KBN_TAB_ALL;

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 商品区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab0244A.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 商品区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab0244A.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 商品区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab0244A.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		//検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {
		FormListDto formListDto =
			this.pageLimit0244AItems.get( this.pageLimit0244AIndex );

		this.pageLimit0244A = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 在庫管理表（ＰＤＦ形式）の印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPdfPrint() throws Exception{
		this.pdfPrintFlg = false;
		this.pdfPrintFlg = true;

		return null;
	}

	/**
	 * 在庫管理表（ＣＳＶ形式）の印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCsvPrint() throws Exception{
		this.pdfPrintFlg = false;
		this.pdfPrintFlg = true;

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

	/**
	 * 棚卸画面遷移
	 * @return
	 */
	public Class<?> doHmma02441(){
		return Hmma02441Page.class;
	}

	/**
	 * 棚卸画面遷移
	 * @return
	 */
	public Class<?> doHmma02442(){
		if(GrStr.isBlank(this.pageLimit02442))this.pageLimit02442 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02442Page.class;
	}

	/**
	 * 過去の棚卸一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma02443(){
		if(GrStr.isBlank(this.pageLimit02443))this.pageLimit02443 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02443Page.class;
	}

	/**
	 * 適正在庫設定画面遷移
	 * @return
	 */
	public Class<?> doHmma02445(){
		if(GrStr.isBlank(this.pageLimit02445))this.pageLimit02445 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02445Page.class;
	}

	/**
	 * 注文リスト一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma02446(){
		if(GrStr.isBlank(this.pageLimit02446))this.pageLimit02446 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02446Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum0244A = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum0244A;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit0244A;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit0244A = pageLimit;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal(){

		this.setStartAndEndDatesForSearch();
		//データ検索
		this.serch(true);
		return null;
	}

	/**
	 * 商品入出庫入力一時テーブルリスト取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		// ページ遷移操作情報セット
		this.settingPageNumInfo();


		validateWorkCategory();

		//商品複数選択のプロパティ設定
		if(schGoodsName0244A != null && schGoodsName0244A.contains(",")) {
			this.schGoodsNameMulti0244A = schGoodsName0244A.split(",",0);
		} else {
			//クリア
			this.schGoodsNameMulti0244A = null;
		}

		// 全件数取得
		this.allDataCnt = this.hmma0244ALogic.getCntGoodsInOutHistory(this.getHansokuUserDto().getCompanyCd(), officeCd,
				this.selectSalesKbnTab0244A, this.schGoodsName0244A,productId,workStartTimestamp,workEndTimestamp,shopName,this.workCategory,salesFlg,goodsSalesAndReturnCategory,supplierCd,this.schGoodsNameMulti0244A);


		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);



		// 商品一覧の取得（ページ単位）
		this.goodsInOutHistoryItems = this.hmma0244ALogic.getItemsGoodsInOutHistory(this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab0244A, this.schGoodsName0244A, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1,
				productId,workStartTimestamp,workEndTimestamp,shopName,this.workCategory,this.sortType0244A,salesFlg,goodsSalesAndReturnCategory,supplierCd, this.schGoodsNameMulti0244A);

		this.goodsFinalPrice= this.hmma0244ALogic.getCntGoodsInOutHistorPrice(this.getHansokuUserDto().getCompanyCd(), officeCd,
				this.selectSalesKbnTab0244A, this.schGoodsName0244A,productId,workStartTimestamp,workEndTimestamp,shopName,this.workCategory,salesFlg,goodsSalesAndReturnCategory,supplierCd, this.schGoodsNameMulti0244A);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page0244A == null ? 0 : this.page0244A;
		this.clkPrevFlg = this.clkPrevFlg0244A == null ? false : this.clkPrevFlg0244A;
		this.clkNextFlg = this.clkNextFlg0244A == null ? false : this.clkNextFlg0244A;
		this.clkLastFlg = this.clkLastFlg0244A == null ? false : this.clkLastFlg0244A;
		this.lastPageNum = this.lastPageNum0244A == null ? 0 : this.lastPageNum0244A;

		this.page0244A = null;
		this.clkPrevFlg0244A = null;
		this.clkNextFlg0244A = null;
		this.clkLastFlg0244A = null;
		this.lastPageNum0244A = null;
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
	 * 商品区分タブ選択
	 * @return
	 */
	public Class<?> doSelectSalesKbnTab(){
		//再検索
		this.serch(true);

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
	 * 対象商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsInOutHistoryItemsZero(){
		if(this.goodsInOutHistoryItems == null || this.goodsInOutHistoryItems.size() == 0)return true;
		return false;
	}

	public boolean isGoodsMoveSell2Work(){
		return false;
	}
	public boolean isGoodsMoveWork2Sell(){
		return false;
	}
	public boolean isGoodsMoveShop2Shop(){
		return false;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsInOutHistoryRowStyleClass() {
		return (this.goodsInOutHistoryIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 印刷オンクリック
	 * @return
	 */
	public String getDoPdfPrintLinkOnclick(){
		return 	"linkSubmit('includeChildBody:hmma0244AForm:orderListItems:" + 0 + ":doPdfPrint');";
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
			return "movePage024('0244A','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('0244A','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('0244A','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('0244A','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma0244AForm:pageLimit0244AItems:" + this.pageLimit0244AIndex + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit0244AItems.get( this.pageLimit0244AIndex );

		if( null == this.pageLimit0244A ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit0244A ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		if(this.selectSalesKbnTab0244A.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 商品区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab0244A.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 商品区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(this.selectSalesKbnTab0244A.equals(SALES_KBN_TAB_WORK)) return "stay";
		else return "";
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}



	/**
	 * doCsvPrintEntryOrExitHistory()  download products into csv format
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCsvPrintEntryOrExitHistory() throws Exception {
		try {

			List<String[]> csv = new ArrayList<String[]>();

			String[] array = new String[9];
			int cnt = 0;
			if(this.authBrowseCost) {
				array[cnt++] = "商品コード";
				array[cnt++] = "商品名";
				array[cnt++] = "作業内容";
				array[cnt++] = "店舗名";
				array[cnt++] = "作業日時";
				array[cnt++] = "個数";
				array[cnt++] = "原価";
				array[cnt++] = "原価合計";

				csv.add(array);
			}else {
				array[cnt++] = "商品コード";
				array[cnt++] = "商品名";
				array[cnt++] = "作業内容";
				array[cnt++] = "店舗名";
				array[cnt++] = "作業日時";
				array[cnt++] = "個数";

				csv.add(array);
			}
			Integer officeCd = this.getOfficeCd();

			this.setStartAndEndDatesForSearch();

			validateWorkCategory();
			// Get Product List(per page)
				List<GoodsInOutHistoryDto> goodsInOutHistoryItems = this.hmma0244ALogic.getItemsGoodsInOutHistory(this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab0244A, this.schGoodsName0244A,0, this.allDataCnt,
					productId,workStartTimestamp,workEndTimestamp,shopName,this.workCategory,this.sortType0244A,salesFlg,goodsSalesAndReturnCategory,supplierCd,this.schGoodsNameMulti0244A);

			if (goodsInOutHistoryItems != null) {
				for (int i = 0; i < goodsInOutHistoryItems.size(); i++) {
					GoodsInOutHistoryDto data = goodsInOutHistoryItems.get(i);

					if(this.authBrowseCost) {
						array = new String[9];
						cnt = 0;
						array[cnt++] = data.getPublicGoodsCd();
						array[cnt++] = data.getGoodsName();
						array[cnt++] = data.getGoodsInOutOpeText();
						array[cnt++] = data.getShop();

						array[cnt++] = GrDate.timestampToStr(data.getGoodsInOutDate(), "yyyy/MM/dd HH:mm");
						array[cnt++] = String.valueOf(data.getGoodsInOutCnt());

						if(data.getOrderGoodsCost() == null) {
							array[cnt++] = String.valueOf(data.getGoodsRate());
							array[cnt++] = String.valueOf(data.getGoodsPrice());
						}else {
							array[cnt++] = String.valueOf(data.getOrderGoodsCost());
							array[cnt++] = String.valueOf(data.getTotalOrderGoodsCost());
						}
					csv.add(array);
					} else {
						array = new String[9];
						cnt = 0;
						array[cnt++] = data.getPublicGoodsCd();
						array[cnt++] = data.getGoodsName();
						array[cnt++] = data.getGoodsInOutOpeText();
						array[cnt++] = data.getShop();

						array[cnt++] = GrDate.timestampToStr(data.getGoodsInOutDate(), "yyyy/MM/dd HH:mm");
						array[cnt++] = String.valueOf(data.getGoodsInOutCnt());
						csv.add(array);
					}
				}
				OutputStream out = response.getOutputStream();
				Writer writer = new OutputStreamWriter(out, "Shift_JIS");
				CSVWriter csvWriter = new CSVWriter(writer);

				// HTTP header setting
				this.response.setContentType("binary/octet-stream");
				this.response.setHeader("content-disposition", "attachment; filename=\"" + "goods_in_out_history_table_"
						+ GrDate.getSysDateTimeStr("yyyyMMddHms") + ".csv" + "\"");
				// CSV data output
				csvWriter.writeAll(csv);
				facesContext.responseComplete();

				// Close
				csvWriter.close();
				writer.close();
				out.close();
			}
		} catch (FileNotFoundException e) {
			// Exception catch when creating File object
			e.printStackTrace();
		} catch (IOException e) {
			// Exception catch when closing BufferedWriter object
			e.printStackTrace();
		}

		this.serch(false);
		return null;
}



	/**
	 * 商品IDソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsIdSortLinkStyleClass(){
		if(HmConst.SORT_GOODSID_ASC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODSID_DESC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsNameSortLinkStyleClass(){
		if(HmConst.SORT_GOODSNAME_ASC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODSNAME_DESC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {

		// データ検索
		this.sortType0244A = HmConst.SORT_GOODSID_ASC.equals( this.sortType0244A ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {

		//データ検索
		this.sortType0244A = HmConst.SORT_GOODSNAME_ASC.equals(this.sortType0244A) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsPriceSortLinkStyleClass(){
		if(HmConst.SORT_GOODS_PRICE_ASC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODS_PRICE_DESC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsRateSortLinkStyleClass(){
		if(HmConst.SORT_GOODS_RATE_ASC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODS_RATE_DESC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsQuantitySortLinkStyleClass(){
		if(HmConst.SORT_GOODS_QUANTITY_ASC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODS_QUANTITY_DESC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsWorkTimeSortLinkStyleClass(){
		if(HmConst.SORT_SALES_DATE_ASC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SALES_DATE_DESC.equals( this.sortType0244A)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsPriceSort() {

		// データ検索
		this.sortType0244A = HmConst.SORT_GOODS_PRICE_ASC.equals( this.sortType0244A ) ? HmConst.SORT_GOODS_PRICE_DESC : HmConst.SORT_GOODS_PRICE_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsRateSort() {

		// データ検索
		this.sortType0244A = HmConst.SORT_GOODS_RATE_ASC.equals( this.sortType0244A ) ? HmConst.SORT_GOODS_RATE_DESC : HmConst.SORT_GOODS_RATE_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsQuantitySort() {

		// データ検索
		this.sortType0244A = HmConst.SORT_GOODS_QUANTITY_ASC.equals( this.sortType0244A ) ? HmConst.SORT_GOODS_QUANTITY_DESC : HmConst.SORT_GOODS_QUANTITY_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsWorkTimeSort() {

		// データ検索
		this.sortType0244A = HmConst.SORT_SALES_DATE_ASC.equals( this.sortType0244A ) ? HmConst.SORT_SALES_DATE_DESC : HmConst.SORT_SALES_DATE_ASC;
		this.serch(true);
		return null;
	}



	public void setStartAndEndDatesForSearch() {
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, 00);
	    cal.set(Calendar.MINUTE, 00);
	    cal.set(Calendar.SECOND, 00);

		Calendar cal2 = Calendar.getInstance();
		cal2.set(Calendar.HOUR_OF_DAY, 23);
	    cal2.set(Calendar.MINUTE, 59);
	    cal2.set(Calendar.SECOND, 00);

	    this.workStartTimestamp = this.workStartTime == null ? new Timestamp(cal.getTime().getTime())  : this.workStartTime;
	    this.workEndTimestamp = this.workEndTime == null ? new Timestamp(cal2.getTime().getTime()) : this.workEndTime;

		if(workStartDate != null) {
			this.workStartTimestamp = hmma0244ALogic.combineDateTime(workStartDate,workStartTimestamp);

		} else {
			this.workStartTimestamp=null;
		}

		if(workEndDate != null) {
			this.workEndTimestamp =  hmma0244ALogic.combineDateTime(workEndDate,workEndTimestamp);

		} else {
			this.workEndTimestamp=null;
		}
	}

//	/**
//	 * 明細行が業務商品か否か
//	 * @return
//	 */
//	public boolean isGoodsWork(){
//		if(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsPrice()==null ||this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getGoodsPrice()<=0){
//			return true;
//		}else{
//			return false;
//		}
//	}

	/**
	 * Added to determine the work category choosed
	 * and to set sales flag accordingly
	 */
	public void validateWorkCategory(){

		if(workCategory == null || workCategory.length==0)
		  {
			  workCategory = null;
		  }

		if(goodsSalesAndReturnCategory == null || goodsSalesAndReturnCategory.length == 0) {
			goodsSalesAndReturnCategory = null;
		}
		categoryList = new ArrayList<Integer>();
		salesCategoryList =   new ArrayList<Integer>();

		if(isOrder == true ) {
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER);
		}if(isGoodsReceiptBetweenStores == true) {
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE);
		}if(isGoodsReceiptBetweenCompartments == true) {
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES);
		}

		/*
		 * When operation type 21 is one among the work category filter
		 * Then salesFlg is not null, Hence values from in-out table for 21 are fetched
		 */
		if(isSale == true && this.isDisplayAllCategory) {
			salesFlg ="sales";
			salesCategoryList.add(HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES);
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES);

		}

		if(isAdjustment == true) {
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL);
		}if(isIssueBetweenStores == true) {
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE);
		}if(isGoodsIssueBetweenCompartments == true) {
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES);
		}
		if(isGoodsReturn && isDisplayAllCategory){
			salesCategoryList.add(HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN) ;
			categoryList.add(HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN);
			salesFlg = "sales";
		}
		 workCategory = new Integer[categoryList.size()];
		 workCategory = categoryList.toArray(workCategory);

		 if(categoryList.size() == 0 && this.isDisplayAllCategory) {
			 salesFlg = "sales";
			 salesCategoryList.add(HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN) ;
			 salesCategoryList.add(HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES);
		 }

		 goodsSalesAndReturnCategory = this.isDisplayAllCategory ? new Integer[salesCategoryList.size()] :null;
		 if(goodsSalesAndReturnCategory != null ) {
			 goodsSalesAndReturnCategory = salesCategoryList.toArray(goodsSalesAndReturnCategory);
		}


	}

	/**
	 * Rendering work category string of 21 for sales tab
	 * @return
	 */
	public boolean isSalesTabName() {
		return this.selectSalesKbnTab0244A.equalsIgnoreCase(Hmma0244APage.SALES_KBN_TAB_SELL);
	}

	/**
	 * Rendering work category string of 21 for other tabs
	 * @return
	 */
	public boolean isOtherTabName() {
		return !this.selectSalesKbnTab0244A.equalsIgnoreCase(Hmma0244APage.SALES_KBN_TAB_SELL);
	}

	public boolean isDisplayCategory() {
		return HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(),null,HmConst.HMMA_CUSTOMIZE_GOODS_IN_OUT_HISTORY));
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 注文原価の有無
	 * @return
	 */
	public boolean isDispGoodsCost(){
		if(this.goodsInOutHistoryItems.get(this.goodsInOutHistoryIndex).getOrderGoodsCost() == null){
			return true;
		}else{
			return false;
		}
	}
}
