package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsHistoryDto;

public class Hmma024F2Page extends Hmma024Page {
	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024F2;

	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUserName;

	/**
	 * 更新日時
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd HH:mm:ss")
	public Timestamp timestamp;

	/**
	 * 売上店舗
	 */
	@PageScope
	public String ofName;

	/**
	 * ステータス (0:継続、1:売掛、2:休会、3:退会、4:停止)
	 */

	@PageScope
	public String accountingStatus;

	/**
	 * 利用開始日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date useStartDate;

	/**
	 * 次回売上計上日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date nextSalesPostingDate;

	/**
	 * 更新ユーザ
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date expirationDate;

	/**
	 * 利用回数/月間(月会費 0:無制限)
	 */
	@PageScope
	public Integer usageFrequency;

	/**
	 * 退会日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date withdrawalDate;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;

	/**
	 * 売上計上日
	 */
	@PageScope
	public Integer salesPostingDay;

	/**
	 * 期限日
	 */
	@PageScope
	public Integer deadline;

	/**
	 * 決済方法
	 */
	@PageScope
	public String paymentMethodName;

	/**
	 * 更新ユーザ
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp updDate;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024F2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024F2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024F2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024F2;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024F2;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024F2;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024F2Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024F2Index;

	@PageScope
	public int salesMonthlyMembershipFeeGoodsHistoryIndex;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 月会費No
	 */
	@PageScope
	public Integer smmfgNo;
	/**
	 * 端末ID
	 */
	@PageScope
	public String termId;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * SalesMonthlyMembershipFeeGoodsHistoryItems
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeGoodsHistoryDto> salesMonthlyMembershipFeeGoodsHistoryItems;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024F2";

	/**
	 * 画面ロジック
	 */
	public transient Hmma024F2Logic hmma024F2Logic;

	/**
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

		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd() || null == this.officeCd || null == this.termId
				|| null == this.smmfgNo)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		this.filterSearch(true);

		if (null == this.salesMonthlyMembershipFeeGoodsHistoryItems) {
			// SalesMonthlyMembershipFeeGoodsDetails search
			this.filterSearch(false);
		}

		return null;
	}

	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
				
		// １ページのデータ件数リストの設定
		if (null == this.pageLimit024F2Items) {
			this.pageLimit024F2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		return null;
	}

	private void filterSearch(final boolean initPageFlg) {
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		/* 全件数取得 */
		this.allDataCnt = this.hmma024F2Logic.getTotalRecordsCount(this.getHansokuUserDto().getCompanyCd(),
				this.officeCd, this.termId, this.smmfgNo);
		this.setPageMoveInfo(initPageFlg);

		this.salesMonthlyMembershipFeeGoodsHistoryItems = this.hmma024F2Logic.getFeeGoodsHistory(
				this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.smmfgNo, this);
	}

	@Override
	public String getPageLimit() {
		return this.pageLimit024F2;
	}

	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024F2 = pageLimit;
	}

	public Class<?> doMoveSelfPage() {
		this.filterSearch(false);
		return null;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024F2','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024F2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024F2','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024F2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024F2','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024F2','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('hmma024F2Form:pageLimit024F2Items:" + this.pageLimit024F2Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024F2Items.get(this.pageLimit024F2Index);

		this.pageLimit024F2 = formListDto.getValue();

		/* 再検索 */
		this.filterSearch(true);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024F2 == null ? 0 : this.page024F2;
		this.clkPrevFlg = this.clkPrevFlg024F2 == null ? false : this.clkPrevFlg024F2;
		this.clkNextFlg = this.clkNextFlg024F2 == null ? false : this.clkNextFlg024F2;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024F2 == null ? false : this.clkPrevBlockFlg024F2;
		this.clkNextBlockFlg = this.clkNextBlockFlg024F2 == null ? false : this.clkNextBlockFlg024F2;
		this.clkLastFlg = this.clkLastFlg024F2 == null ? false : this.clkLastFlg024F2;
		this.lastPageNum = this.lastPageNum024F2 == null ? 0 : this.lastPageNum024F2;

		this.page024F2 = null;
		this.clkPrevFlg024F2 = null;
		this.clkNextFlg024F2 = null;
		this.clkPrevBlockFlg024F2 = null;
		this.clkNextBlockFlg024F2 = null;
		this.clkLastFlg024F2 = null;
		this.lastPageNum024F2 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024F2 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024F2;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024F2Items.get(this.pageLimit024F2Index);

		if (null == this.pageLimit024F2) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024F2) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getSalesHistoryrowStyleClass() {
		return (salesMonthlyMembershipFeeGoodsHistoryIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	
 
}
