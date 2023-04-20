package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090A3Page;
import jp.co.groony.util.GrStr;

public class Hmma024E6Page extends Hmma024Page {
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * Items List to display SalesMonthlyMembershipFeeGoodsDetails
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoDispItems;

	/**
	 * Items List Index to display SalesMonthlyMembershipFeeGoodsDetails
	 */
	@PageScope
	public Integer smmfgdDtoDispIndex;

	@PageScope
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoItemsBackup;

	/**
	 * goodsId passed from E5 screen
	 */
	@SubapplicationScope
	public String goodId4Param;

	/**
	 * 回目
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 回目(ポップアップ画面パラメータ用) passed from e5 screen
	 */
	@PageScope
	public Integer roundNoParam;

	/**
	 * 施術名称
	 */
	@PageScope
	public String smmfgName;

	/**
	 * 施術工程略称
	 */
	@PageScope
	public String abbreviateSmmfgname;

	/**
	 * 施術時間
	 */
	@PageScope
	@Required(target = "doSetting")
	@LongRange(minimum = 0, maximum = 1440, target = "doSetting")
	public Integer workingMins;

	/**
	 * 利用金額
	 */
	@PageScope
	@Required(target = "doSetting")
	@LongRange(minimum = 0, maximum = 999999, target = "doSetting")
	public Integer saleProceeds;

	/**
	 * 店舗コード(ポップアップ画面パラメータ用)
	 */
	@PageScope
	public Integer officeCd4Param;

	/**
	 * 端末ID (ポップアップ画面パラメータ用)
	 */
	@PageScope
	public String termId4Param;

	/**
	 * 月会費No (ポップアップ画面パラメータ用)
	 */
	@PageScope
	public Integer smmfgNo4Param;

	/**
	 * 新規登録フラグ
	 */
	@PageScope
	public Boolean newRegistFlg;

	/**
	 * subscriptionUsageCountFlag passed from E5 screen
	 */
	@SubapplicationScope
	public boolean subscriptionUsageCountFlag4Param;

	/**
	 * MonthlyMembershipFeeGoods Sorting
	 */
	@SubapplicationScope
	public String sortType024E6;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E6Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E6Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E6;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E6;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E6;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E6;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E6;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024E6;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024E6;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E6;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum024E6;

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E6Logic hmma024E6Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E6";

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// passed from hmma-月会費制-購入一覧-登録
		this.goodsId = this.goodId4Param;

		if (this.goodsId == null) {
			this.roundNo = 0;
		}

		this.roundNo = roundNoParam;
		// Remove deleted rounds
		if (this.salesMonthlyMembershipFeeGoodsDetailsDtoItems != null
				&& this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.size() > 0) {
			// Create a list iterator that starts at the end of the list
			ListIterator<SalesMonthlyMembershipFeeGoodsDetailsDto> li = this.salesMonthlyMembershipFeeGoodsDetailsDtoItems
					.listIterator(this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.size());
			// Iterate through the list in reverse order
			while (li.hasPrevious()) {
				li.previous();
				// Remove the last x items from the list
				if (li.nextIndex() >= this.roundNo) {
					li.remove();
				}
			}
		}

		if (this.targetSalesMonthlyMembershipFeeGoodsDto != null) {
			officeCd4Param = this.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd();
			termId4Param = this.targetSalesMonthlyMembershipFeeGoodsDto.getTermId();
			smmfgNo4Param = this.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo();
			newRegistFlg = false;
		} else {
			newRegistFlg = true;
		}

		if (GrStr.isBlank(this.sortType024E6)) {
			// デフォルトソートは商品名の昇順
			this.sortType024E6 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC;
		}

		if (null != this.salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
			// バックアップ
			this.smmfgdDtoItemsBackup = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();
			for (SalesMonthlyMembershipFeeGoodsDetailsDto salesMonthlyMembershipFeeGoodsDetailsDto : this.salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
				this.smmfgdDtoItemsBackup.add(salesMonthlyMembershipFeeGoodsDetailsDto.clone());
			}

			if (this.targetSalesMonthlyMembershipFeeGoodsDto != null) {
				this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = this.hmma024E6Logic
						.getSalesMonthlyMemebershipFeeGoodsDetails(this);
			} else {
				this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = this.hmma024E6Logic
						.getMonthlyMemebershipFeeGoodsDetails(this);
			}

			// Copy backup
			this.copyData(this.smmfgdDtoItemsBackup, this.salesMonthlyMembershipFeeGoodsDetailsDtoItems);
		} else {
			// バックアップ
			this.smmfgdDtoItemsBackup = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();
			this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();

			if (this.targetSalesMonthlyMembershipFeeGoodsDto != null) {
				this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = this.hmma024E6Logic
						.getSalesMonthlyMemebershipFeeGoodsDetails(this);
			} else {
				this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = this.hmma024E6Logic
						.getMonthlyMemebershipFeeGoodsDetails(this);
			}
		}
		if (null == this.smmfgdDtoDispItems) {
			this.loadData(false);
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
		if (null == this.pageLimit024E6Items) {
			this.pageLimit024E6Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		return null;
	}

	// this function will load all the necessary data from old variable or from the
	// db
	private void loadData(final boolean initPageFlg) {
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = roundNo;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if (this.targetSalesMonthlyMembershipFeeGoodsDto != null) {
			// Modification
			this.smmfgdDtoDispItems = this.hmma024E6Logic.dispSalesMonthlyMemebershipFeeGoodsDetails(this);

			if (this.salesMonthlyMembershipFeeGoodsDetailsDtoItems != null
					&& this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.size() > 0) {
				// Copy saved data to display
				this.copyData(this.salesMonthlyMembershipFeeGoodsDetailsDtoItems, this.smmfgdDtoDispItems);
			}
		} else {
			// New Registration
			// fetch the values from the database
			this.smmfgdDtoDispItems = this.hmma024E6Logic.dispMonthlyMemebershipFeeGoodsDetails(this);
			// Copy saved data to display
			this.copyData(this.salesMonthlyMembershipFeeGoodsDetailsDtoItems, this.smmfgdDtoDispItems);
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	private List<SalesMonthlyMembershipFeeGoodsDetailsDto> getCurrentPageData(
			List<SalesMonthlyMembershipFeeGoodsDetailsDto> savedItems) {
		List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoList = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();
		List<SalesMonthlyMembershipFeeGoodsDetailsDto> tmpSMMFGDList = savedItems;
		if (sortType024E6.equals(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC)) {
			Collections.sort(tmpSMMFGDList, new RoundComparator(true));
		} else if (sortType024E6.equals(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC)) {
			Collections.sort(tmpSMMFGDList, new RoundComparator(false));
		}

		for (int i = dispCntFrom - 1; i <= (dispCntTo - 1) && i < tmpSMMFGDList.size() && i < this.roundNo; i++) {
			smmfgdDtoList.add(tmpSMMFGDList.get(i));
		}

		SalesMonthlyMembershipFeeGoodsDetailsDto lastRow = null;
		if (this.roundNo > tmpSMMFGDList.size() && smmfgdDtoList.size() < (dispCntTo - dispCntFrom - 1)) {
			if (tmpSMMFGDList.size() <= 0) {
				lastRow = this.hmma024E6Logic.fetchLastRowSMMFGD(this);
			} else {
				lastRow = tmpSMMFGDList.get(tmpSMMFGDList.size() - 1);
			}

			int from = 0, to = 0;
			if (sortType024E6.equals(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC)) {
				from = dispCntFrom + smmfgdDtoList.size();
				to = dispCntTo;

				for (int i = from; i <= to; i++) {
					SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();
					smmfgdDto.setCompanyCd(lastRow.getCompanyCd());
					smmfgdDto.setOfficeCd(lastRow.getOfficeCd());
					smmfgdDto.setTermId(lastRow.getTermId());
					smmfgdDto.setSmmfgNo(lastRow.getSmmfgNo());
					smmfgdDto.setRoundNo(i);
					smmfgdDto.setSmmfgName(lastRow.getSmmfgName());
					smmfgdDto.setAbbreviateSmmfgName(lastRow.getAbbreviateSmmfgName());
					smmfgdDto.setWorkingMins(lastRow.getWorkingMins());
					smmfgdDto.setSaleProceeds(lastRow.getSaleProceeds());
					smmfgdDto.setRegUser(lastRow.getRegUser());
					smmfgdDto.setRegDate(lastRow.getRegDate());
					smmfgdDto.setUpdUser(lastRow.getUpdUser());
					smmfgdDto.setTimestamp(lastRow.getTimestamp());
					smmfgdDtoList.add(smmfgdDto);

					this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.add(smmfgdDto);
				}
			} else if (sortType024E6.equals(HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC)) {
				from = dispCntTo;
				to = dispCntFrom - smmfgdDtoList.size();

				for (int i = from; i >= to; i--) {
					SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();
					smmfgdDto.setCompanyCd(lastRow.getCompanyCd());
					smmfgdDto.setOfficeCd(lastRow.getOfficeCd());
					smmfgdDto.setTermId(lastRow.getTermId());
					smmfgdDto.setSmmfgNo(lastRow.getSmmfgNo());
					smmfgdDto.setRoundNo(i);
					smmfgdDto.setSmmfgName(lastRow.getSmmfgName());
					smmfgdDto.setAbbreviateSmmfgName(lastRow.getAbbreviateSmmfgName());
					smmfgdDto.setWorkingMins(lastRow.getWorkingMins());
					smmfgdDto.setSaleProceeds(lastRow.getSaleProceeds());
					smmfgdDto.setRegUser(lastRow.getRegUser());
					smmfgdDto.setRegDate(lastRow.getRegDate());
					smmfgdDto.setUpdUser(lastRow.getUpdUser());
					smmfgdDto.setTimestamp(lastRow.getTimestamp());
					smmfgdDtoList.add(smmfgdDto);

					this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.add(smmfgdDto);
				}
			}
		}

		return smmfgdDtoList;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {
		this.pageNum024E6 = 1;
		this.roundNoParam = null;
		this.goodId4Param = null;
		this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = null;
		this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = this.smmfgdDtoItemsBackup;
		this.sortType024E6 = HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC;
		return Hmma024F1Page.class;
	}

	/**
	 * 商品一覧
	 *
	 * @return
	 */
	public Class<?> doHmma02400() {
		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 *
	 * @return
	 */
	public Class<?> doHmma02420() {
		return Hmma02420Page.class;
	}

	/**
	 * 原材料グループ
	 *
	 * @return
	 */
	public Class<?> doHmma02421() {
		return Hmma02421Page.class;
	}

	/**
	 * 原材料
	 *
	 * @return
	 */
	public Class<?> doHmma02422() {
		return Hmma02422Page.class;
	}

	/**
	 * 在庫管理
	 *
	 * @return
	 */
	public Class<?> doHmma02440() {
		return Hmma02440Page.class;
	}

	/**
	 * チケット管理
	 *
	 * @return
	 */
	public Class<?> doHmma02474() {
		return Hmma02474Page.class;
	}

	/**
	 * 特定機材管理
	 *
	 * @return
	 */
	public Class<?> doHmma02495() {
		return Hmma02495Page.class;
	}

	/**
	 * 商品工程設定画面 遷移
	 *
	 * @return
	 */
	public Class<?> doHmma090A3() {
		return Hmma090A3Page.class;
	}

	/**
	 * 商品インポート画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02404() {
		return Hmma02404Page.class;
	}

	/**
	 * 商品エクスポート画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02405() {
		return Hmma02405Page.class;
	}

	public Class<?> doSetting() {
		this.pageNum024E6 = 1;
		this.copyData(this.smmfgdDtoDispItems, this.salesMonthlyMembershipFeeGoodsDetailsDtoItems);

		return Hmma024F1Page.class;
	}

	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getDoHmma024E6A1Onclick() {

		// 会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_MONTHLY_MEMBERSHIP + "('" + this.officeCd4Param + ", " + this.termId4Param + ","
				+ this.smmfgNo4Param + "')";

	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.copyData(this.smmfgdDtoDispItems, this.salesMonthlyMembershipFeeGoodsDetailsDtoItems);

		this.loadData(false);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024E6 == null ? 0 : this.page024E6;
		this.clkPrevFlg = this.clkPrevFlg024E6 == null ? false : this.clkPrevFlg024E6;
		this.clkNextFlg = this.clkNextFlg024E6 == null ? false : this.clkNextFlg024E6;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024E6 == null ? false : this.clkPrevBlockFlg024E6;
		this.clkNextBlockFlg = this.clkNextBlockFlg024E6 == null ? false : this.clkNextBlockFlg024E6;
		this.clkLastFlg = this.clkLastFlg024E6 == null ? false : this.clkLastFlg024E6;
		this.lastPageNum = this.lastPageNum024E6 == null ? 0 : this.lastPageNum024E6;

		this.page024E6 = null;
		this.clkPrevFlg024E6 = null;
		this.clkNextFlg024E6 = null;
		this.clkPrevBlockFlg024E6 = null;
		this.clkNextBlockFlg024E6 = null;
		this.clkLastFlg024E6 = null;
		this.lastPageNum024E6 = null;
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
	 * 回目（昇順・降順）ボタン処理
	 */
	public Class<?> doRoundIdSort() {

		// データ検索
		this.sortType024E6 = true == HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC
				.equals(this.sortType024E6) ? HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC
						: HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC;
		this.loadData(true);

		return null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E6 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E6;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E6;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E6 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E6','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E6','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E6Items.get(this.pageLimit024E6Index);

		if (null == this.pageLimit024E6) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E6) == Integer.parseInt(formListDto.getValue())) {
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
			return "movePage024('024E6','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E6','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E6','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E6','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma024E6Form:pageLimit024E6Items:" + this.pageLimit024E6Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E6Items.get(this.pageLimit024E6Index);

		this.pageLimit024E6 = formListDto.getValue();

		this.copyData(this.smmfgdDtoDispItems, this.salesMonthlyMembershipFeeGoodsDetailsDtoItems);
		// 再検索
		this.loadData(true);

		return null;
	}

	/**
	 * Disabled dynamic property of roundId sort (ascending) button
	 *
	 * @return
	 */
	public String getRoundIdSortAscStyle() {
		return true == HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC.equals(this.sortType024E6)
				? "display:inline;"
				: "display:none;";
	}

	/**
	 * Disabled dynamic property of roundId sort (descending) button
	 *
	 * @return
	 */
	public String getRoundIdSortDescStyle() {

		return true == HmConst.SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC.equals(this.sortType024E6)
				? "display:inline;"
				: "display:none;";

	}

	/**
	 *
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (smmfgdDtoDispIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * Copy the values from fromList to toList
	 *
	 * @return void
	 */
	private void copyData(List<SalesMonthlyMembershipFeeGoodsDetailsDto> fromList,
			List<SalesMonthlyMembershipFeeGoodsDetailsDto> toList) {
		for (SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdFromDto : fromList) {
			for (SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdToDto : toList) {
				if (smmfgdFromDto.getCompanyCd().equals(smmfgdToDto.getCompanyCd())
						&& smmfgdFromDto.getRoundNo().equals(smmfgdToDto.getRoundNo())) {
					smmfgdToDto.setSmmfgName(smmfgdFromDto.getSmmfgName());
					smmfgdToDto.setAbbreviateSmmfgName(smmfgdFromDto.getAbbreviateSmmfgName());
					smmfgdToDto.setWorkingMins(smmfgdFromDto.getWorkingMins());
					smmfgdToDto.setSaleProceeds(smmfgdFromDto.getSaleProceeds());
					break;
				}
			}
		}
	}

	public class RoundComparator implements Comparator<SalesMonthlyMembershipFeeGoodsDetailsDto> {
		boolean sortOrder = true;

		public RoundComparator(boolean sortOrder) {
			this.sortOrder = sortOrder;
		}

		@Override
		public int compare(SalesMonthlyMembershipFeeGoodsDetailsDto o1, SalesMonthlyMembershipFeeGoodsDetailsDto o2) {
			if (this.sortOrder) {
				return o1.getRoundNo().compareTo(o2.getRoundNo());
			} else {
				return o2.getRoundNo().compareTo(o1.getRoundNo());
			}

		}
	}
}
