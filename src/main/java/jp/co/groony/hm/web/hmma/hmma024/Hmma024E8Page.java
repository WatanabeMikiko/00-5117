package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;

public class Hmma024E8Page extends Hmma024Page {

	/**
	 * 購入済月会費商品支払TBL DTO passed from parent Screen (hmma-月会費制-購入一覧-継続履歴)
	 */
	@SubapplicationScope
	public SalesMonthlyMembershipFeePaymentDto targetSalesMonthlyMembershipFeePaymentDto;

	/**
	 * Items index for 購入済月会費商品チケット
	 */
	@PageScope
	public int salesMonthlyMembershipFeeTicketsIndex;

	/**
	 * Items list for 購入済月会費商品チケット
	 */
	@PageScope
	public List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsItems;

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
	 * 月会費支払No
	 */
	@PageScope
	public Integer smmfpNo;

	/**
	 * 登録区分
	 */
	@PageScope
	public String registKbn;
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
	public String kyaKaiinNo;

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
	 * 決済方法
	 */
	@PageScope
	public String accountSettlementMethod;

	/**
	 * 決済方法
	 */
	@PageScope
	public String paymentMethod;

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
	 * 回目
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String smmfgName;

	/**
	 * 予約年月日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 使用店舗名
	 */
	@PageScope
	public String storeName;

	/**
	 * レシート番号
	 */
	@PageScope
	public String receiptNo;

	/**
	 * 利用回数/月間
	 */
	@PageScope
	public String numberOfUsesPerMonth;

	/**
	 * ステータス (0:継続、1:売掛、2:休会、3:退会、4:停止)
	 */
	@PageScope
	public String accountingStatus;

	/**
	 * 施術時間 (分)
	 */
	@PageScope
	public Integer workingMins;

	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;

	/**
	 * 最低施術間隔（日数）
	 */
	@PageScope
	public Integer medicalIntervalDays;

	/**
	 * 利用済み区分
	 */
	@PageScope
	public Integer usedKbn;

	/**
	 * 予約した端末ID
	 */
	@PageScope
	private String reservedTermId;

	/**
	 * 利用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp usedDate;

	/**
	 * 有効期限
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date usageStartDate;

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date effectiveStartDate;


	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date dateOfExpiry;


	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E8;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E8;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E8;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E8;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E8;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E8;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E8;

	/**
	 * SalesMonthlyMembershipFeeTickets Items Sorting
	 */
	@SubapplicationScope
	public String sortType024E8;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E8Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E8Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E8Logic hmma024E8Logic;

	@PageScope
	public String contractPersonnelName;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E8";

	/**
	 * 画面ボタンID
	 */
	private static final String DO_SET_VALUE = "doSetValue";

	/**
	 * 初期処理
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

		this.officeCd = targetSalesMonthlyMembershipFeePaymentDto.getOfficeCd();
		this.termId = targetSalesMonthlyMembershipFeePaymentDto.getTermId();
		this.smmfgNo = targetSalesMonthlyMembershipFeePaymentDto.getSmmfgNo();
		this.smmfpNo = targetSalesMonthlyMembershipFeePaymentDto.getSmmfpNo();
		this.registKbn = targetSalesMonthlyMembershipFeePaymentDto.getRegistKbn();
		this.receiptNo = targetSalesMonthlyMembershipFeePaymentDto.getReceiptNo();
		this.salesPostingDate = targetSalesMonthlyMembershipFeePaymentDto.getSalesPostingDate();
		this.effectiveStartDate = targetSalesMonthlyMembershipFeePaymentDto.getEffectiveStartDate();
		this.dateOfExpiry = targetSalesMonthlyMembershipFeePaymentDto.getDateOfExpiry();
		this.numberOfUsesPerMonth = targetSalesMonthlyMembershipFeePaymentDto.getNumberOfUsesPerMonth();
		this.accountingStatus = targetSalesMonthlyMembershipFeePaymentDto.getAccountingStatus();
		this.accountSettlementMethod = targetSalesMonthlyMembershipFeePaymentDto.getAccountSettlementMethod();

		this.contractDate = this.targetSalesMonthlyMembershipFeeGoodsDto.getContractDate();
		this.usageStartDate = this.targetSalesMonthlyMembershipFeeGoodsDto.getUseStartDate();
		this.contractPersonnelName = this.targetSalesMonthlyMembershipFeeGoodsDto.getContractPersonnelName();
		this.ofName = this.targetSalesMonthlyMembershipFeeGoodsDto.getOfName();
		this.kyaName = this.targetSalesMonthlyMembershipFeeGoodsDto.getKyaName();
		this.kyaPublicKaiinNo = this.targetSalesMonthlyMembershipFeeGoodsDto.getKyaPublicKaiinNo();
		this.goodsName = this.targetSalesMonthlyMembershipFeeGoodsDto.getGoodsName();
		this.salesAmount = this.targetSalesMonthlyMembershipFeeGoodsDto.getSaleProceeds();
		this.salesPostingDay = this.targetSalesMonthlyMembershipFeeGoodsDto.getSalesPostingDay();
		this.deadLine = this.targetSalesMonthlyMembershipFeeGoodsDto.getDeadline();
		this.paymentMethod = this.targetSalesMonthlyMembershipFeeGoodsDto.getAccountSettlementMethod();
		this.goodsId = this.targetSalesMonthlyMembershipFeeGoodsDto.getGoodsId();
		this.kyaKaiinNo = this.targetSalesMonthlyMembershipFeeGoodsDto.getKyaKaiinNo();

		if (null == this.salesMonthlyMembershipFeeTicketsItems) {
			// salesMonthlyMembershipFeeGoodsHistory search
			this.serch(false);
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// １ページのデータ件数リストの設定
		if (null == this.pageLimit024E8Items) {
			this.pageLimit024E8Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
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
 		this.allDataCnt = this.hmma024E8Logic.selectSalesMonthlyMembershipFeeTicketsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// fetching salesMonthlyMemebershipFeeTicket list (by Page)
		this.salesMonthlyMembershipFeeTicketsItems = this.hmma024E8Logic.selectSalesMonthlyMemebershipFeeTickets(this);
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
	 * チケット利用のオンクリックイベント
	 * @return
	 */
	public String getusedKbnLnkOnclick() {

		return 	"changeUsedKbn(" + this.salesMonthlyMembershipFeeTicketsIndex + ")";

	}

	/**
	 * 行単位の識別子
	 *
	 * @return
	 */
	public String getdetailsrowName() {

		return "detailsrow:" + salesMonthlyMembershipFeeTicketsIndex;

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

		this.page = this.page024E8 == null ? 0 : this.page024E8;
		this.clkPrevFlg = this.clkPrevFlg024E8 == null ? false : this.clkPrevFlg024E8;
		this.clkNextFlg = this.clkNextFlg024E8 == null ? false : this.clkNextFlg024E8;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E8 == null ? false : this.clkPrevBlockFlg024E8;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E8 == null ? false : this.clkNextBlockFlg024E8;
		this.clkLastFlg = this.clkLastFlg024E8 == null ? false : this.clkLastFlg024E8;
		this.lastPageNum = this.lastPageNum024E8 == null ? 0 : this.lastPageNum024E8;

		this.page024E8 = null;
		this.clkPrevFlg024E8 = null;
		this.clkNextFlg024E8 = null;
		this.clkPrevBlockFlg024E8 = null;
		this.clkNextBlockFlg024E8 = null;
		this.clkLastFlg024E8 = null;
		this.lastPageNum024E8 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E8 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E8;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E8;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E8 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E8','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E8','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E8Items.get(this.pageLimit024E8Index);

		if (null == this.pageLimit024E8) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E8) == Integer.parseInt(formListDto.getValue())) {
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
			return "movePage024('024E8','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E8','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E8','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E8','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma024E8Form:pageLimit024E8Items:" + this.pageLimit024E8Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E8Items.get(this.pageLimit024E8Index);

		this.pageLimit024E8 = formListDto.getValue();

		// 再検索
		this.serch(false);

		return null;
	}

	/**
	 * return to the previous screen
	 * @return
	 */
	public Class<?> doBack() {
		this.targetSalesMonthlyMembershipFeePaymentDto = null;
		this.pageNum024E8 = 1;
		return Hmma024E7Page.class;
	}

	/**
	 * 設定ボタン処理
	 * 
	 * @return throws ParseException
	 */
	public Class<?> doSetValue() throws ParseException {
		// The date of use of the used product is not entered
		for (SalesMonthlyMembershipFeeTicketsDto salesCourseTicketsDetailsDto : this.salesMonthlyMembershipFeeTicketsItems) {
			if (salesCourseTicketsDetailsDto.getUsedKbn() == 1 && salesCourseTicketsDetailsDto.getUsedDate() == null) {
				throw new SRuntimeException("Wapp1320");
			}
		}

		// Update SalesMonthlyMembershipFeeTickets Table
		hmma024E8Logic.updateSalesMonthlyMembershipFeeTickets(this);

		return Hmma024E8Page.class;
	}

	/**
	 * 画面権限のチェック
	 *
	 * @return
	 */
	public boolean isdoSetValueDsp() {

		if (this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, DO_SET_VALUE)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getdetailsrowStyleClass() {

		return (salesMonthlyMembershipFeeTicketsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}


	/**
	 * チケットが利用済みか否か
	 * @return
	 */
	public boolean isUsedTicket() {

		if ("1".equals(String.valueOf(this.salesMonthlyMembershipFeeTicketsItems.get(this.salesMonthlyMembershipFeeTicketsIndex).getUsedKbn()))) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケット利用の画像
	 * @return
	 */
	public boolean isTickestUsed() {

		//チケット利用済み
		if (isUsedTicket()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 利用レシート番号
	 * @return
	 */
	public boolean isExistsUsedReceiptNo() {

		if (this.salesMonthlyMembershipFeeTicketsItems.get(this.salesMonthlyMembershipFeeTicketsIndex).getReceiptNo() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * To check salesMonthlyMembershipFeeTicketsItems
	 * @return
	 */
	public boolean issalesMonthlyMembershipFeeTicketsItemsZero(){
		if(this.salesMonthlyMembershipFeeTicketsItems == null || this.salesMonthlyMembershipFeeTicketsItems.size() == 0) return true;
		return false;
	}

	/**
	 * To check for finite or infinite subscription
	 * @return
	 */
	public boolean isInfinite(){
		if(this.targetSalesMonthlyMembershipFeePaymentDto.getUsageFrequency() == 0) return true;
		return false;
	}

}
