package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.util.GrStr;

public class Hmma024E7Page extends Hmma024Page {

	/**
	 * Items index for 購入済月会費商品履歴
	 */
	@PageScope
	public int salesMonthlyMembershipFeePaymentIndex;

	/**
	 * Items list for 購入済月会費商品履歴
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentItems;

	/**
	 * SalesMonthlyMembershipFeePaymentDto DTO passed to
	 * hmma-月会費制-購入一覧-継続履歴-付与チケット詳細 screen
	 */
	@RedirectScope
	public SalesMonthlyMembershipFeePaymentDto targetSalesMonthlyMembershipFeePaymentDto;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@PageScope
	public String termId;

	/**
	 * 月会費No (0:サーバ登録)
	 */
	@PageScope
	public Integer smmfgNo;

	/**
	 * 登録区分
	 */
	@PageScope
	public String registKbn;

	/**
	 * 月会費支払No
	 */
	@PageScope
	public Integer smmfpNo;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date contractDate;

	/**
	 * 契約担当者
	 */
	@PageScope
	public String contractPersonnel;

	/**
	 * 利用回数/月間
	 */
	@PageScope
	public String numberOfUsesPerMonth;

	/**
	 * 売上店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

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
	public Integer salesAmount;

	/**
	 * 売上計上日
	 */
	@PageScope
	public Integer salesPostingDay;

	/**
	 * 売上計上日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date salesPostingDate;

	/**
	 * 決済方法
	 */
	@PageScope
	public String accountSettlementMethod;

	/**
	 * 期限日
	 */
	@PageScope
	public Integer deadLine;

	/**
	 * 利用開始日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date useStartDate;

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date dateOfExpiry;

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date effectiveStartDate;

	/**
	 * ステータス (0:継続、1:売掛、2:休会、3:退会、4:停止)
	 */
	@PageScope
	public String accountingStatus;

	/**
	 * ステータス (0:継続、1:売掛、2:休会、3:退会、4:停止)
	 */
	@PageScope
	public Integer status;

	/**
	 * レシート番号
	 */
	@PageScope
	public Integer salesNo;

	/**
	 * レシート番号
	 */
	@PageScope
	public String receiptNo;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E7;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E7;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E7;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E7;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E7;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E7;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E7;

	/**
	 * SalesMonthlyMembershipFeeGoodsHistory Items Sorting
	 */
	@SubapplicationScope
	public String sortType024E7;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E7Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E7Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E7Logic hmma024E7Logic;
    
	@PageScope
	public String contractPersonnelName;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E7";

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.officeCd = this.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd();
		this.termId = this.targetSalesMonthlyMembershipFeeGoodsDto.getTermId();
		this.smmfgNo = this.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo();

		/* dto to fetch salesMonthlyMembershipFeeGoods */
		this.salesMonthlyMembershipFeeGoodsDto = hmma024E7Logic.fetchSalesMonthlyMembershipDetails(this);

		if (salesMonthlyMembershipFeeGoodsDto != null) {
			this.contractDate = this.salesMonthlyMembershipFeeGoodsDto.getContractDate();
			this.effectiveStartDate = this.salesMonthlyMembershipFeeGoodsDto.getUseStartDate();
			this.contractPersonnelName = this.salesMonthlyMembershipFeeGoodsDto.getContractPersonnelName();
			this.ofName = this.salesMonthlyMembershipFeeGoodsDto.getOfName();
			this.kyaName = this.salesMonthlyMembershipFeeGoodsDto.getKyaName();
			this.kyaPublicKaiinNo = this.salesMonthlyMembershipFeeGoodsDto.getKyaPublicKaiinNo();
			this.goodsName = this.salesMonthlyMembershipFeeGoodsDto.getGoodsName();
			this.salesAmount = this.salesMonthlyMembershipFeeGoodsDto.getSaleProceeds();
			this.salesPostingDay = this.salesMonthlyMembershipFeeGoodsDto.getSalesPostingDay();
			this.deadLine = this.salesMonthlyMembershipFeeGoodsDto.getDeadline();
			this.accountSettlementMethod = this.salesMonthlyMembershipFeeGoodsDto.getAccountSettlementMethod();
		}

		if (GrStr.isBlank(this.sortType024E7)) {
			// Default sort is Descending order of sales posting day
			this.sortType024E7 = HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_DESC;
		}

		if (null == this.salesMonthlyMembershipFeePaymentItems) {
			// salesMonthlyMembershipFeeGoodsHistory search
			this.serch(false);
		} else {
			this.serch(true);
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// １ページのデータ件数リストの設定
		if (null == this.pageLimit024E7Items) {
			this.pageLimit024E7Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		return null;
	}

	/**
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma024E7Logic.selectSalesMonthlyMembershipFeePaymentCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// fetching salesMonthlyMemebershipFeeGoodsHistory list (by Page)
		this.salesMonthlyMembershipFeePaymentItems = this.hmma024E7Logic.selectSalesMonthlyMemebershipFeePayment(this);
	}

	/**
	 * 売上計上日（昇順・降順）ボタン処理
	 */
	public Class<?> doSalesPostingDaySort() {

		// データ検索
		this.sortType024E7 = true == HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_ASC
				.equals(this.sortType024E7) ? HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_DESC
						: HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_ASC;
		this.serch(false);

		return null;
	}
	
	/**
	 * 
	 * USE START DATE (ascending/descending) button processing
	 */
	public Class<?> doUseStartDateSort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_USE_START_DATE_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_USE_START_DATE_DESC : HmConst.SORT_USE_START_DATE_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * DATE OF EXPIRY (ascending/descending) button processing
	 */
	public Class<?> doDateOfExpirySort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_DATE_OF_EXPIRY_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_DATE_OF_EXPIRY_DESC : HmConst.SORT_DATE_OF_EXPIRY_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * SALES AMOUNT (ascending/descending) button processing
	 */
	public Class<?> doSalesAmountSort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_SALES_AMOUNT_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_SALES_AMOUNT_DESC : HmConst.SORT_SALES_AMOUNT_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * NUMBER OF USER PER MONTH (ascending/descending) button processing
	 */
	public Class<?> doNumberOfUsesPerMonthSort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_NUMBER_OF_USER_PER_MONTH_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_NUMBER_OF_USER_PER_MONTH_DESC : HmConst.SORT_NUMBER_OF_USER_PER_MONTH_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * ACCOUNT SETTLEMENT METHOD (ascending/descending) button processing
	 */
	public Class<?> doAccountSettlementMethodSort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_ACCOUNT_SETTLEMENT_METHOD_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_ACCOUNT_SETTLEMENT_METHOD_DESC : HmConst.SORT_ACCOUNT_SETTLEMENT_METHOD_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * ACCOUNTING STATUS (ascending/descending) button processing
	 */
	public Class<?> doAccountingStatusSort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_ACCOUNTING_STATUS_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_ACCOUNTING_STATUS_DESC : HmConst.SORT_ACCOUNTING_STATUS_ASC;
		this.serch( true );

		return null;
	}
	
	/**
	 * 
	 * Receipt No (ascending/descending) button processing
	 */
	public Class<?> doReceiptNoSort() {
		
		// データ検索
		this.sortType024E7 = HmConst.SORT_RECEIPT_NO_ASC.equals(this.sortType024E7 ) ? HmConst.SORT_RECEIPT_NO_DESC : HmConst.SORT_RECEIPT_NO_ASC;
		this.serch( true );

		return null;
	}

	/**
	 * Disabled dynamic property of salesPostingDay sort (ascending) button
	 *
	 * @return
	 */
	public String getSalesPostingDaySortAscStyle() {

		return true == HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_ASC
				.equals(this.sortType024E7) ? "display:inline;" : "display:none;";
	}

	/**
	 * Disabled dynamic property of salesPostingDay sort (descending) button
	 *
	 * @return
	 */
	public String getSalesPostingDaySortDescStyle() {

		return true == HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_DESC
				.equals(this.sortType024E7) ? "display:inline;" : "display:none;";

	}
	
	/**
	 * Dynamic properties of the USE START DATE button
	 * @return
	 */
	public String getdoUseStartDateSortLinkStyleClass() {
		if(HmConst.SORT_USE_START_DATE_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_USE_START_DATE_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the DATE OF EXPIRY button
	 * @return
	 */
	public String getdoDateOfExpirySortLinkStyleClass() {
		if(HmConst.SORT_DATE_OF_EXPIRY_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_DATE_OF_EXPIRY_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the SALES AMOUNT button
	 * @return
	 */
	public String getdoSalesAmountSortLinkStyleClass() {
		if(HmConst.SORT_SALES_AMOUNT_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SALES_AMOUNT_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the NUMBER OF USER PER MONTH button
	 * @return
	 */
	public String getdoNumberOfUsesPerMonthSortLinkStyleClass() {
		if(HmConst.SORT_NUMBER_OF_USER_PER_MONTH_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_NUMBER_OF_USER_PER_MONTH_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the ACCOUNT SETTLEMENT METHOD button
	 * @return
	 */
	public String getdoAccountSettlementMethodSortLinkStyleClass() {
		if(HmConst.SORT_ACCOUNT_SETTLEMENT_METHOD_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_ACCOUNT_SETTLEMENT_METHOD_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the ACCOUNTING STATUS button
	 * @return
	 */
	public String getdoAccountingStatusSortLinkStyleClass() {
		if(HmConst.SORT_ACCOUNTING_STATUS_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_ACCOUNTING_STATUS_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}
	
	/**
	 * Dynamic properties of the RECEIPT NO button
	 * @return
	 */
	public String getdoReceiptNoSortLinkStyleClass() {
		if(HmConst.SORT_RECEIPT_NO_ASC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_RECEIPT_NO_DESC.equals(this.sortType024E7)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<Hmma024E5Page> doBack() {
		this.salesMonthlyMembershipFeePaymentItems = null;
		this.pageNum024E7 = 1;
		return Hmma024E5Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.serch(false);
		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024E7 == null ? 0 : this.page024E7;
		this.clkPrevFlg = this.clkPrevFlg024E7 == null ? false : this.clkPrevFlg024E7;
		this.clkNextFlg = this.clkNextFlg024E7 == null ? false : this.clkNextFlg024E7;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E7 == null ? false : this.clkPrevBlockFlg024E7;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E7 == null ? false : this.clkNextBlockFlg024E7;
		this.clkLastFlg = this.clkLastFlg024E7 == null ? false : this.clkLastFlg024E7;
		this.lastPageNum = this.lastPageNum024E7 == null ? 0 : this.lastPageNum024E7;

		this.page024E7 = null;
		this.clkPrevFlg024E7 = null;
		this.clkNextFlg024E7 = null;
		this.clkPrevBlockFlg024E7 = null;
		this.clkNextBlockFlg024E7 = null;
		this.clkLastFlg024E7 = null;
		this.lastPageNum024E7 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E7 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E7;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E7;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E7 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E7','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E7','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E7Items.get(this.pageLimit024E7Index);

		if (null == this.pageLimit024E7) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E7) == Integer.parseInt(formListDto.getValue())) {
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
			return "movePage024('024E7','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E7','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E7','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E7','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma024E7Form:pageLimit024E7Items:" + this.pageLimit024E7Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E7Items.get(this.pageLimit024E7Index);

		this.pageLimit024E7 = formListDto.getValue();

		// 再検索
		this.serch(false);

		return null;
	}

	/**
	 *
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (salesMonthlyMembershipFeePaymentIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * css to show or hide 休会 button
	 *
	 * @return cssのクラス名
	 */
	public String getdoHmma024E8LinkStyle() {
		if (HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_ADJOURNMENT == this.status
				|| HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_WITHDRAWAL == this.status
				|| HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_SUSPEND == this.status) {
			return "display:none;";
		}

		return "";
	}

	/**
	 * onClick link for Hmma024E8Page
	 */
	public String getDoHmma024E8LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024E7Form:salesMonthlyMembershipFeePaymentItems:"
				+ this.salesMonthlyMembershipFeePaymentIndex + ":doHmma024E8');";
	}

	/**
	 * Go to Hmma024E8Page
	 */
	public Class<?> doHmma024E8() {

		this.targetSalesMonthlyMembershipFeeGoodsDto = this.salesMonthlyMembershipFeeGoodsDto;
		this.targetSalesMonthlyMembershipFeePaymentDto = this.salesMonthlyMembershipFeePaymentItems
				.get(salesMonthlyMembershipFeePaymentIndex);
		return Hmma024E8Page.class;
	}

	/**
	 * Presence or absence of useStartDate
	 * @return
	 */
	public boolean isExistsUseStartDate() {

		if (this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).getUseStartDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Presence or absence of dateOfExpiry
	 * @return
	 */
	public boolean isExistsDateOfExpiry() {

		if (this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).getDateOfExpiry() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Presence or absence of salesAmount
	 * @return
	 */
	public boolean isExistsSalesAmount() {

		if (GrStr.isBlank(this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).getSalesAmount())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * Presence or absence of numberOfUsesPerMonth
	 * @return
	 */
	public boolean isExistsNumberOfUsesPerMonth() {

		if (GrStr.isBlank(this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).getNumberOfUsesPerMonth())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * Presence or absence of accountSettlementMethod
	 * @return
	 */
	public boolean isExistsAccountSettlementMethod() {

		if (GrStr.isBlank(this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).getAccountSettlementMethod())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * Presence or absence of receiptNo
	 * @return
	 */
	public boolean isExistsReceiptNo() {

		if (GrStr.isBlank(this.salesMonthlyMembershipFeePaymentItems.get(this.salesMonthlyMembershipFeePaymentIndex).getReceiptNo())) {
			return false;
		} else {
			return true;
		}
	}
	
	/**
	 * To check salesMonthlyMembershipFeePaymentItems
	 * @return
	 */
	public boolean issalesMonthlyMembershipFeePaymentItemsZero(){
		if(this.salesMonthlyMembershipFeePaymentItems == null || this.salesMonthlyMembershipFeePaymentItems.size() == 0) return true;
		return false;
	}


}
