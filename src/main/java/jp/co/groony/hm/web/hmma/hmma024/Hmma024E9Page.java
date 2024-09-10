package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;

public class Hmma024E9Page extends Hmma024Page {
	
	/**
	 * 顧客コード
	 */
	@PageScope
	public String searchKaiinNo;
	
	/**
	 * 顧客名
	 */
	@PageScope
	public String searchKyaName;
	
	/**
	 * 決済方法 
	 */
	@PageScope
	public Integer searchPaymentMethod024E9;
	
	/**
	 * 売上店舗名
	 */
	@PageScope
	public String ofName;
	
	/**
	 * 	商品名
	 */
	@PageScope
	public String searchGoodsName024E9;
	
	/**
	 * 	利用開始日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchSalesPostingStartDate;
	
	/**
	 * 	利用終了日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchSalesPostingEndDate;
	
	/**
	 * label for sales posting start date
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp labelSalesPostingDateStart;
	
	/**
	 * label for sales posting end date
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp labelSalesPostingDateEnd;
	
	/**
	 * Search condition item (payment method group list)
	 */
	@PageScope
	public List<FormListDto> searchPaymentMethod024E9Items;
	
	/**
	 * 売上計上日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date salesPostingDate;
	
	/**
	 * effectiveStartDate
	 */
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@PageScope
	public Date effectiveStartDate;
	
	/**
	 * expirationDate
	 */
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@PageScope
	public Date expirationDate;
	
	/**
	 * kaainNo
	 */	
	@PageScope
	public String kaiinNo;
	
	/**
	 * kyaName
	 */
	@PageScope
	public String kyaName;
	
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;
	
	/**
	 * 計上時ステータス
	 */
	@PageScope
	public String accountingStatus;
	
	/**
	 * paymentMethodName
	 */
	@PageScope
	public String paymentMethodName;
	
	/**
	 * 取消処理日
	 */
	@PageScope
	public Date cancelProcDate;
	
	/**
	 * 削除フラグ true:削除済、false:未削除
	 */
	@PageScope
	public boolean deleteFlg;
	
	/**
	 * schofficeCd
	 */
	@PageScope
	public Integer searchSalesStores024E9;
	
	/**
	 * 検索条件項目（店舗リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> searchSalesStores024E9Items;
	
	/**
	 * Items list for 購入済月会費商品履歴
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentItems;
	
	@PageScope
	public int salesMonthlyMembershipFeePaymentIndex;
	
	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E9;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E9;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E9;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E9;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E9;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E9;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E9;

	/**
	 * SalesMonthlyMembershipFeeGoodsHistory Items Sorting
	 */
	@SubapplicationScope
	public String sortType024E9;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E9Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E9Index;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma024E9Logic hmma024E9Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E9";

	/**
	 * 画面ボタンID
	 */
	private static final String DO_CANCEL_TICKET = "doCancelTicket";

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
		
		// populate Drop down for paymentMethod
		if(null == this.searchPaymentMethod024E9Items) {
			this.searchPaymentMethod024E9Items = this.getPaymentList();
		}
		
		// populate Drop down for sales Store Name
		if(null == this.searchSalesStores024E9Items){
			this.searchSalesStores024E9Items = hmma024E9Logic.getSalesStoresNames(this); 
		}
		this.sortType024E9 = HmConst.SORT_SALES_POSTING_DATE_DESC;
		if (null == this.salesMonthlyMembershipFeePaymentItems) {
			// salesMonthlyMembershipFeePayment Items search
			this.serch(false);
		} else {
			this.serch(true);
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

		//レイアウト情報設定
		this.setInfoForLayout();
		
		// １ページのデータ件数リストの設定
		if (null == this.pageLimit024E9Items) {
			this.pageLimit024E9Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		return null;
	}
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {

		//データ検索
		this.serch(true);

		return null;
	}
	
	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma024E9Logic.selectSalesMonthlyMembershipFeePaymentCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.salesMonthlyMembershipFeePaymentItems = this.hmma024E9Logic.selectSalesMonthlyMemebershipFeePayment(this);
		
		//label for salesPosting Start and End date
		if(this.searchSalesPostingStartDate != null && this.searchSalesPostingEndDate != null) {
			this.labelSalesPostingDateStart = this.searchSalesPostingStartDate;
			this.labelSalesPostingDateEnd = this.searchSalesPostingEndDate;
		}else {
			this.labelSalesPostingDateStart = null;
			this.labelSalesPostingDateEnd = null;
		}

	}
	
	/**
	 * 
	 * Sales Posting Date (ascending/descending) button processing
	 */
	public Class<?> doSalesPostingDateSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_SALES_POSTING_DATE_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_SALES_POSTING_DATE_DESC : HmConst.SORT_SALES_POSTING_DATE_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Effective Start Date (ascending/descending) button processing
	 */
	public Class<?> doEffectiveStartDateSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_EFFECTIVE_START_DATE_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_EFFECTIVE_START_DATE_DESC : HmConst.SORT_EFFECTIVE_START_DATE_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Expiration Date (ascending/descending) button processing
	 */
	public Class<?> doExpirationDateSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_EXPIRATION_DATE_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_EXPIRATION_DATE_DESC : HmConst.SORT_EXPIRATION_DATE_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * KaiinNo (ascending/descending) button processing
	 */
	public Class<?> doKaiinNoSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_KAIIN_NO_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_KAIIN_NO_DESC : HmConst.SORT_KAIIN_NO_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Kya Name (ascending/descending) button processing
	 */
	public Class<?> doKyaNameSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_KYANAME_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Goods Name (ascending/descending) button processing
	 */
	public Class<?> doGoodsNameSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_GOODSNAME_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Sale Proceeds (ascending/descending) button processing
	 */
	public Class<?> doSaleProceedsSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_SALE_PROCEEDS_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_SALE_PROCEEDS_DESC : HmConst.SORT_SALE_PROCEEDS_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Accounting Status (ascending/descending) button processing
	 */
	public Class<?> doAccountingStatusSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_ACCOUNTING_STATUS_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_ACCOUNTING_STATUS_DESC : HmConst.SORT_ACCOUNTING_STATUS_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Cancel Proc Date (ascending/descending) button processing
	 */
	public Class<?> doCancelProcDateSort() {
		
		// データ検索
		this.sortType024E9 = HmConst.SORT_CANCEL_PROC_DATE_ASC.equals(this.sortType024E9 ) ? HmConst.SORT_CANCEL_PROC_DATE_DESC : HmConst.SORT_CANCEL_PROC_DATE_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * Dynamic properties of the Sales Posting Date button
	 * @return
	 */
	public String getdoSalesPostingDateSortLinkStyleClass() {
		if(HmConst.SORT_SALES_POSTING_DATE_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SALES_POSTING_DATE_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the Effective Start Date button
	 * @return
	 */
	public String getdoEffectiveStartDateSortLinkStyleClass() {
		if(HmConst.SORT_EFFECTIVE_START_DATE_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_EFFECTIVE_START_DATE_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the Expiration Date button
	 * @return
	 */
	public String getdoExpirationDateSortLinkStyleClass() {
		if(HmConst.SORT_EXPIRATION_DATE_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_EXPIRATION_DATE_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the KaiinNo button
	 * @return
	 */
	public String getdoKaiinNoSortLinkStyleClass() {
		if(HmConst.SORT_KAIIN_NO_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_KAIIN_NO_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the Kya Name button
	 * @return
	 */
	public String getdoKyaNameSortLinkStyleClass() {
		if(HmConst.SORT_KYANAME_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_KYANAME_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the Goods Name button
	 * @return
	 */
	public String getdoGoodsNameSortLinkStyleClass() {
		if(HmConst.SORT_GOODSNAME_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODSNAME_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	
	
	/**
	 * Dynamic properties of the Sale Proceeds button
	 * @return
	 */
	public String getdoSaleProceedsSortLinkStyleClass() {
		if(HmConst.SORT_SALE_PROCEEDS_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SALE_PROCEEDS_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the Accounting Status button
	 * @return
	 */
	public String getdoAccountingStatusSortLinkStyleClass() {
		if(HmConst.SORT_ACCOUNTING_STATUS_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_ACCOUNTING_STATUS_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the Cancel Proc Date button
	 * @return
	 */
	public String getdoCancelProcDateSortLinkStyleClass() {
		if(HmConst.SORT_CANCEL_PROC_DATE_ASC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_CANCEL_PROC_DATE_DESC.equals(this.sortType024E9)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}


	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class doMoveSelfPage() {
		this.serch(false);
		return null;
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024E9 == null ? 0 : this.page024E9;
		this.clkPrevFlg = this.clkPrevFlg024E9 == null ? false : this.clkPrevFlg024E9;
		this.clkNextFlg = this.clkNextFlg024E9 == null ? false : this.clkNextFlg024E9;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E9 == null ? false : this.clkPrevBlockFlg024E9;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E9 == null ? false : this.clkNextBlockFlg024E9;
		this.clkLastFlg = this.clkLastFlg024E9 == null ? false : this.clkLastFlg024E9;
		this.lastPageNum = this.lastPageNum024E9 == null ? 0 : this.lastPageNum024E9;

		this.page024E9 = null;
		this.clkPrevFlg024E9 = null;
		this.clkNextFlg024E9 = null;
		this.clkPrevBlockFlg024E9 = null;
		this.clkNextBlockFlg024E9 = null;
		this.clkLastFlg024E9 = null;
		this.lastPageNum024E9 = null;
	}
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E9 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E9;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E9;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E9 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E9','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E9','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E9Items.get(this.pageLimit024E9Index);

		if (null == this.pageLimit024E9) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E9) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E9','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E9','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}
	/**
	 * 売上計上日の表示
	 * 
	 * @return
	 */
	public String getsalesDateDspStyle() {

		if (isExistsSalesPostingDate()) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 売上計上日の選択有無
	 *
	 * @return
	 */
	public boolean isExistsSalesPostingDate() {

		if (searchSalesPostingStartDate==null || searchSalesPostingEndDate ==null) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E9','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E9','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * 
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma024E9Form:pageLimit024E9Items:" + this.pageLimit024E9Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E9Items.get(this.pageLimit024E9Index);

		this.pageLimit024E9 = formListDto.getValue();

		// 再検索
		this.serch(true);

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (salesMonthlyMembershipFeePaymentIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	
	/**
	 * 中止ボタン
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCancel() throws Exception {
		
		int cnt = this.hmma024E9Logic.updateMonthlyMembership(this.salesMonthlyMembershipFeePaymentItems, this);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0017", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);
		return null;
	}
	
	/**
	 * 商品一覧
	 * 
	 * @return
	 */
	public Class<?> doHmma024E5() {
		return Hmma024E5Page.class;
	}
	
	/**
	 * 月会費制一売上還元
	 * 
	 * @return
	 */
	public Class<?> doHmma024E9() {
		return Hmma024E9Page.class;
	}
	
	/**
	 * true if 0 items, otherwise false
	 * @return
	 */
	public boolean isSalesMonthlyMembershipFeePaymentItemsZero(){
		if(this.salesMonthlyMembershipFeePaymentItems == null || this.salesMonthlyMembershipFeePaymentItems.size() == 0) return true;
		return false;
	}

	/**
	 * 削除チェックボックスのdisabledダイナミックプロパティ
	 * 
	 * @return
	 * @throws IOException
	 */
	public boolean getDeleteFlgDisabled() {

		// レシートが0で登録されているものはチケット管理で登録したものなので削除可能
		if (this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).isDeleteFlg()) {
			return true;
		}

		if (this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).isUseRsvFlg()) {
			return true;
		}

		if (HmConst.REG_KBN_LMPC.equals(this.salesMonthlyMembershipFeePaymentItems
				.get(this.salesMonthlyMembershipFeePaymentIndex).getRegistKbn())) {
			return true;
		}

		return false;
	}

	/**
	 * 画面権限のチェック
	 *
	 * @return
	 */
	public boolean isCancelDsp() {

		if (this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, DO_CANCEL_TICKET)) {
			return true;
		} else {
			return false;
		}
	}
}
