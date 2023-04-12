package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.util.GrStr;

public class Hmma024E5Page extends Hmma024Page {
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024E5;
	/**
	 * 売上店舗名
	 */
	@SubapplicationScope
	public String ofName;
	/**
	 *
	 * 会員番号
	 */
	public String kyaPublicKaiinNo;
	/**
	 * 利用開始日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchUsageStartDate;
	/**
	 * 利用開始日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchUsageEndDate;

	/**
	 * 有効期限
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchValidFromDate;
	/**
	 * 有効期限
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchValidToDate;

	@PageScope
	public Integer officeCd;
	/**
	 * 経過日数
	 */
	@PageScope
	public Integer searchLastVisitDays;
	/**
	 * 商品名
	 */
	@PageScope
	public String searchGoodsName;

	/**
	 * SalesMonthlyMembershipFeeGoods Sorting
	 */
	@SubapplicationScope
	public String sortType024E5;

	/**
	 * 決済方法
	 */
	@PageScope
	public Integer searchPaymentMethod;
	/**
	 * 契約担当者名
	 */
	@PageScope
	public String searchContractInchrgeName;
	/**
	 * 売上店舗名
	 */
	@PageScope
	public Integer searchSalesStores;

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * 売上計上日
	 */
	@PageScope
	public Integer salesPostingDay;
	/**
	 * 有効期限
	 */
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date expirationDate;
	/**
	 * ステータス
	 */
	public String statusText;
	/**
	 * 顧客
	 */
	@PageScope
	public String searchMember;
	/**
	 * 会員番号
	 */
	@PageScope
	public String searchMemberID;
	/**
	 * 契約担当者
	 */
	@PageScope
	public String contracter;

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer searchKokyakuCd;
	/**
	 * 次回売上計上日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchNextSalesFromDate;
	/**
	 * 次回売上計上日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchNextSalesToDate;
	/**
	 * 顧客名
	 */
	@PageScope
	public String searchMemberName;
	/**
	 * 退会日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchWithdrawalFromDate;

	/**
	 * ステータス
	 */
	@PageScope
	public List<FormListDto> statusItems;
	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date contractDate;
	/**
	 * 契約担当者
	 */
	public String contractPersonnel;

	/**
	 * 退会日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp searchWithdrawalToDate;

	/**
	 * 決済方法
	 */
	@PageScope
	public List<FormListDto> searchPaymentMethodItems;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E5Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 売上計上日
	 */
	@PageScope
	public Integer searchSalesPostingDate;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E5;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E5;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E5;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E5;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E5;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E5;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E5;

	/**
	 * ステータス
	 */
	@PageScope
	public Integer status;
	/**
	 * ステータス
	 */
	@PageScope
	public List<FormListDto> searchStatusItems;
	/**
	 * 顧客マスタ dto
	 */

	public List<KokyakuDto> kokyakuDtoItems;
	/**
	 * 売上店舗
	 */
	@PageScope
	public List<FormListDto> searchSalesStoresItems;
	/**
	 * ステータス
	 */
	@PageScope
	public Integer searchStatus;

	/**
	 * 契約担当者
	 */
	@PageScope
	public List<FormListDto> searchContractInchrgeNameItems;

	/**
	 * 契約日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date searchContractFromDate;
	/**
	 * 契約日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date searchContractToDate;
	/**
	 * 月会費商品
	 */
	public List<MonthlyMembershipFeeGoodsDto> salesFeeGoodsDtoItems;

	/**
	 * 利用開始日
	 */
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date useStartDate;
	/**
	 * 次回売上計上日
	 */
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date nextSalesPostingDate;

	/**
	 * 決済方法
	 */
	public Integer paymentMethod;
	/**
	 * 決済方法
	 */
	@SubapplicationScope
	public String paymentMethodName;
	/**
	 * 退会日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target = "doUpdate")
	public Date withdrawalDate;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E5Items;

	/**
	 * 売上計上日
	 */
	@SubapplicationScope
	public List<FormListDto> searchSalesPostingDateItems;

	/**
	 * 顧客名
	 */
	public String kyaName;
	/**
	 * 商品名
	 */
	public String goodsName;

	/**
	 * 商品入出庫入力一時テーブルリスト
	 */
	public List<SalesMonthlyMembershipFeeGoodsDto> salesMonthlyMembershipFeeGoodsItems;

	@PageScope
	public int salesMonthlyMembershipFeeGoodsIndex;


	/**
	 * 画面ロジック
	 */
	public Hmma024E5Logic hmma024E5Logic;

	List<FormListDto> searchMemberNameItems;

	@SubapplicationScope
	@Required
	public String pageLimit024E5;

	/**
	 * 売上金額
	 */
	@NumberConverter(pattern = "#,###")
	@SubapplicationScope
	public Integer saleProceeds;
	/**
	 * 退会済み
	 */
	@PageScope
	public String statusCheck;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E5";

	/**
	 * 画面ボタンID
	 */
	private static final String DO_HMMA024F1 = "doHmma024F1Regist";

	/**
	 * 画面ボタンID
	 */
	private static final String DO_UPDATE = "doUpdate";

	/**
	 * 初期処理
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 画面項目を設定する
		this.setScreenItems();
		if (GrStr.isBlank(this.sortType024E5)) {
			// デフォルトソートは商品名の昇順
			this.sortType024E5 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_DESC;
		}
		// データ検索
		this.searchSalesMembershipGoods(true);

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// １ページのデータ件数リストの設定
		if (null == this.pageLimit024E5Items) {
			this.pageLimit024E5Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}
		return null;
	}

	/**
	 * 新商品金額登録画面遷移
	 *
	 * @return
	 */
	public Class<?> goHmma024F1() {

		return Hmma024F1Page.class;
	}

	/*
	 * 画面項目を設定する
	 */
	private void setScreenItems() {

		this.searchStatusItems = this.getStatusList();
		this.statusItems = this.getStatusList();
		this.searchContractInchrgeNameItems = hmma024E5Logic.getCustomers();
		this.searchSalesStoresItems = hmma024E5Logic.getSalesStoresNames();
		this.searchPaymentMethodItems = this.getPaymentList();

		this.salesFeeGoodsDtoItems = hmma024E5Logic.GetAllGoodsNames(this.getCompanyDto().getCompanyCd());

		// 値を設定する
		this.setValues();

	}

	/**
	 * 値を設定する
	 *
	 */
	public void setValues() {

		// 売上計上日1日～31日の間で選択可能
		searchSalesPostingDateItems = new ArrayList<FormListDto>(30);
		for (int i = 1; i <= 31; i++) {
			searchSalesPostingDateItems.add(new FormListDto("" + i, "" + i));
		}
		// null条件に対して
		if (this.statusCheck == null) {
			statusCheck = "1";
		}

	}

	/*
	 * 検索処理
	 */
	public Class<?> doSerchNormal() {
		// データ検索
		this.searchSalesMembershipGoods(true);
		return null;
	}

	/**
	 * 検索一覧取得処理
	 *
	 * @param initPageFlg
	 */
	private void searchSalesMembershipGoods(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma024E5Logic.getMonthlyTicketsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.salesMonthlyMembershipFeeGoodsItems = this.hmma024E5Logic.getMonthlyTicketsDtoList(this);

	}

	/**
	 * 保存ボタン処理
	 *
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class<?> doUpdate() throws SRuntimeException, IOException {

		if (salesMonthlyMembershipFeeGoodsItems != null) {
			for (SalesMonthlyMembershipFeeGoodsDto salesMonthlyMembershipFeeGoodsDto : this.salesMonthlyMembershipFeeGoodsItems) {

				hmma024E5Logic.updateStatus(salesMonthlyMembershipFeeGoodsDto, this.getHansokuUserDto());
			}
		}
		return Hmma024E5Page.class;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E5;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E5 = pageLimit;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.searchSalesMembershipGoods(false);
		return null;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E5','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E5','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E5','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E5','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma024E5Form:pageLimit024E5Items:" + this.pageLimit024E5Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E5Items.get(this.pageLimit024E5Index);

		this.pageLimit024E5 = formListDto.getValue();

		// 再検索
		this.searchSalesMembershipGoods(true);

		return null;
	}

	public String getPageLimit024E5() {
		return pageLimit024E5;
	}

	public void setPageLimit024E5(String pageLimit024E5) {
		this.pageLimit024E5 = pageLimit024E5;
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E5Items.get(this.pageLimit024E5Index);

		if (null == this.pageLimit024E5) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E5) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E5 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E5;

	}

	/**
	 * 変更ステータス
	 */
	public String getStatusOnchange() {
		return "enableDisablePauseDays(" + salesMonthlyMembershipFeeGoodsIndex + ")";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsalesMonthlyMembershipFeeGoodsrowStyleClass() {
		return (salesMonthlyMembershipFeeGoodsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	private void settingPageNumInfo() {
		this.page = this.page024E5 == null ? 0 : this.page024E5;
		this.clkPrevFlg = this.clkPrevFlg024E5 == null ? false : this.clkPrevFlg024E5;
		this.clkNextFlg = this.clkNextFlg024E5 == null ? false : this.clkNextFlg024E5;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E5 == null ? false : this.clkPrevBlockFlg024E5;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E5 == null ? false : this.clkNextBlockFlg024E5;
		this.clkLastFlg = this.clkLastFlg024E5 == null ? false : this.clkLastFlg024E5;
		this.lastPageNum = this.lastPageNum024E5 == null ? 0 : this.lastPageNum024E5;

		this.page024E5 = null;
		this.clkPrevFlg024E5 = null;
		this.clkNextFlg024E5 = null;
		this.clkPrevBlockFlg024E5 = null;
		this.clkNextBlockFlg024E5 = null;
		this.clkLastFlg024E5 = null;
		this.lastPageNum024E5 = null;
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
	 * onClick link for Hmma024E7Page
	 */
	public String getDoHmma024E7LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024E5Form:salesMonthlyMembershipFeeGoodsItems:"
				+ this.salesMonthlyMembershipFeeGoodsIndex + ":doHmma024E7');";
	}

	/**
	 * goto hmma-月会費制-購入一覧-継続履歴 screen
	 *
	 * @return
	 */
	public Class<?> doHmma024E7() {
		this.targetSalesMonthlyMembershipFeeGoodsDto = this.salesMonthlyMembershipFeeGoodsItems
				.get(salesMonthlyMembershipFeeGoodsIndex);
		return Hmma024E7Page.class;
	}

	/**
	 * onClick link for Hmma024F1Page
	 */
	public String getDoHmma024F1LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024E5Form:salesMonthlyMembershipFeeGoodsItems:"
				+ this.salesMonthlyMembershipFeeGoodsIndex + ":doHmma024F1');";
	}

	/**
	 * goto hmma-月会費制-購入一覧-編集 screen
	 *
	 * @return
	 */
	public Class<?> doHmma024F1() {
		this.targetSalesMonthlyMembershipFeeGoodsDto = this.salesMonthlyMembershipFeeGoodsItems
				.get(salesMonthlyMembershipFeeGoodsIndex);
		return Hmma024F1Page.class;
	}

	/**
	 * 契約日ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoContractDateSortLinkStyleClass() {
		if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_ASC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_DESC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 次回売上計上日ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoNextSalesDateSortLinkStyleClass() {
		if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_ASC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_DESC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 利用開始日ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoStartDateSortLinkStyleClass() {
		if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_ASC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_DESC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 有効期限ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoExpiryDateSortLinkStyleClass() {
		if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_ASC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_DESC.equals(this.sortType024E5)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}


	/**
	 *
	 * 契約日（昇順・降順）ボタン処理
	 */
	public Class<?> doContractDateSort() {

		// データ検索
		this.sortType024E5 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_ASC.equals(this.sortType024E5 ) ? HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_DESC : HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_ASC;
		this.searchSalesMembershipGoods( true );

		return null;
	}


	/**
	 * 次回売上計上日（昇順・降順）ボタン処理
	 */
	public Class<?> doNextSalesDateSort() {

		// データ検索
		this.sortType024E5 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_ASC.equals(this.sortType024E5 ) ? HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_DESC : HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_ASC;
		this.searchSalesMembershipGoods( true );

		return null;
	}

	/**
	 * 利用開始日（昇順・降順）ボタン処理
	 */
	public Class<?> doStartDateSort() {

		// データ検索
		this.sortType024E5 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_ASC.equals(this.sortType024E5 ) ? HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_DESC : HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_ASC;
		this.searchSalesMembershipGoods( true ) ;

		return null;
	}

	/**
	 * 有効期限（昇順・降順）ボタン処理
	 */
	public Class<?> doExpiryDateSort() {

		// データ検索
		this.sortType024E5 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_ASC.equals(this.sortType024E5 ) ? HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_DESC : HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_ASC;
		this.searchSalesMembershipGoods( true );

		return null;
	}
	/**
	 * goto hmma-月会費制-購入一覧-登録 screen
	 *
	 * @return
	 */
	public Class<?> doHmma024F1Regist() {
		this.targetSalesMonthlyMembershipFeeGoodsDto = null;

		return Hmma024F1Page.class;
	}

	/**
	 * 画面権限のチェック
	 *
	 * @return
	 */
	public boolean isHmma024F1RegistDsp() {

		if (this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, DO_HMMA024F1)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 画面権限のチェック
	 *
	 * @return
	 */
	public boolean isDoUpdateDsp() {

		if (this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, DO_UPDATE)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Get Status TEXT
	 *
	 * @return
	 */
	public String getstatusText() {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE, "継続");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE, "売掛");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_ADJOURNMENT, "休会");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_WITHDRAWAL, "退会");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_SUSPEND, "停止");

		return map.get(
				this.salesMonthlyMembershipFeeGoodsItems.get(this.salesMonthlyMembershipFeeGoodsIndex).getStatus());
	}

	/**
	 * To check salesMonthlyMembershipFeeGoodsItems
	 * @return
	 */
	public boolean isSalesMonthlyMembershipGoodsItemsZero(){
		if(this.salesMonthlyMembershipFeeGoodsItems == null || this.salesMonthlyMembershipFeeGoodsItems.size() == 0) return true;
		return false;
	}
}
