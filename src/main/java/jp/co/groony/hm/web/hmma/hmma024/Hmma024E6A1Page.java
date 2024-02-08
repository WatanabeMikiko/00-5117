package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsHistoryDto;
import jp.co.groony.util.GrStr;

public class Hmma024E6A1Page extends Hmma024Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E6A1Logic hmma024E6A1Logic;

	/**
	 * Items List to display SalesMonthlyMembershipFeeGoodsDetailsHistory
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeGoodsDetailsHistoryDto> salesMonthlyMembershipFeeGoodsDetailsHistoryItems;
	
	/**
	 * Items index for SalesMonthlyMembershipFeeGoodsDetailsHistory
	 */
	@PageScope
	public int salesMonthlyMembershipFeeGoodsDetailsHistoryIndex;

	/**
	 * 更新日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp timestamp;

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
	 * 回目
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public Integer smmfgNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String smmfgName;

	/**
	 * 施術時間
	 */
	@PageScope
	public Integer workingMins;

	/**
	 * 売上金額
	 */
	@PageScope
	public Integer saleProceeds;
	
	/**
	 * 最低施術間隔（日数）
	 */
	@PageScope
	public Integer medicalIntervalDays;

	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUser;
	
	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E6A1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E6A1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E6A1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E6A1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E6A1;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E6A1;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E6A1;

	/**
	 * SalesMonthlyMembershipFeeGoods Sorting
	 */
	@SubapplicationScope
	public String sortType024E6A1;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E6A1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E6A1Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * updUserName
	 */
	@PageScope
	public String updUserName;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E6A1";

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd() || null == this.officeCd || null == this.termId
				|| null == this.smmfgNo)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if (GrStr.isBlank(this.sortType024E6A1)) {
			// デフォルトソートは商品名の昇順
			this.sortType024E6A1 = HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC;
		}
		
		if (null == this.salesMonthlyMembershipFeeGoodsDetailsHistoryItems) {
			// SalesMonthlyMembershipFeeGoodsDetails search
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
		if (null == this.pageLimit024E6A1Items) {
			this.pageLimit024E6A1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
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
		this.allDataCnt = this.hmma024E6A1Logic.selectSalesMonthlyMembershipFeeGoodssDetailsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		// fetching SalesMonthlyMemebershipFeeGoodsDetailsHistory list (by Page)
		this.salesMonthlyMembershipFeeGoodsDetailsHistoryItems = this.hmma024E6A1Logic.selectSalesMonthlyMemebershipFeeGoodsDetails(this);
		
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

		this.page = this.page024E6A1 == null ? 0 : this.page024E6A1;
		this.clkPrevFlg = this.clkPrevFlg024E6A1 == null ? false : this.clkPrevFlg024E6A1;
		this.clkNextFlg = this.clkNextFlg024E6A1 == null ? false : this.clkNextFlg024E6A1;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E6A1 == null ? false : this.clkPrevBlockFlg024E6A1;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E6A1 == null ? false : this.clkNextBlockFlg024E6A1;
		this.clkLastFlg = this.clkLastFlg024E6A1 == null ? false : this.clkLastFlg024E6A1;
		this.lastPageNum = this.lastPageNum024E6A1 == null ? 0 : this.lastPageNum024E6A1;

		this.page024E6A1 = null;
		this.clkPrevFlg024E6A1 = null;
		this.clkNextFlg024E6A1 = null;
		this.clkPrevBlockFlg024E6A1 = null;
		this.clkNextBlockFlg024E6A1 = null;
		this.clkLastFlg024E6A1 = null;
		this.lastPageNum024E6A1 = null;
	}
	
	/**
	 * 更新日付 （昇順・降順）ボタン処理
	 */
	public Class<?> doUpdDateSort() {

		// データ検索
		this.sortType024E6A1 = true == HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC.equals(this.sortType024E6A1)
				? HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_ASC
				: HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC;
		this.serch(true);

		return null;
	}
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E6A1 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E6A1;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E6A1;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E6A1 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E6A1','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E6A1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E6A1Items.get(this.pageLimit024E6A1Index);

		if (null == this.pageLimit024E6A1) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E6A1) == Integer.parseInt(formListDto.getValue())) {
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
			return "movePage024('024E6A1','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E6A1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E6A1','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E6A1','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * 
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('hmma024E6A1Form:pageLimit024E6A1Items:" + this.pageLimit024E6A1Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E6A1Items.get(this.pageLimit024E6A1Index);

		this.pageLimit024E6A1 = formListDto.getValue();

		// 再検索
		this.serch(true);

		return null;
	}
	
	/**
	 * Disabled dynamic property of updDate sort (ascending) button
	 * @return
	 */
	public String getUpdDateSortAscStyle(){

		return true == HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_ASC.equals( this.sortType024E6A1 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * Disabled dynamic property of updDate sort (descending) button
	 * @return
	 */
	public String getUpdDateSortDescStyle(){

		return true == HmConst.SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC.equals( this.sortType024E6A1 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * true if 0 items, otherwise false
	 * @return
	 */
	public boolean isSalesMonthlyMembershipFeeGoodsDetailsHistoryItemsZero(){
		if(this.salesMonthlyMembershipFeeGoodsDetailsHistoryItems == null || this.salesMonthlyMembershipFeeGoodsDetailsHistoryItems.size() == 0) return true;
		return false;
	}

	/**
	 * 
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (salesMonthlyMembershipFeeGoodsDetailsHistoryIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}
	
}
