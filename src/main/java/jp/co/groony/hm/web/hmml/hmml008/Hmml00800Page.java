/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml008;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;

/**
 * 来店履歴表示
 *
 */
public class Hmml00800Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 売上リストインデックス
	 */
	@PageScope
	public int salesIndex;
	/**
	 * 売上リスト
	 */
	@PageScope
	public List<SalesDto> salesItems;

	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp salSalesDate;

	/**
	 * 担当名（販促ユーザー名）
	 */
	@PageScope
	public String salHaUserName;

	/**
	 * 今回発生ポイント
	 */
	@PageScope
	public Integer salAccrualPoint;

	/**
	 * 売上合計
	 */
	@PageScope
	public Integer salTotal;

	/**
	 * 電子カルテイメージフラグ（画像が登録されている場合true 登録されていない場合false）
	 */
	@PageScope
	public boolean karteImageFlag;

	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;

	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="￥###0;-￥###0")
	public Integer salSaleProceeds;

	/*----------------------------------------------*/
	/* 画面入力パラメータ */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00800;

//	/**
//	 * 画面の１ページのデータ表示件数
//	 */
//	@PageScope
//	public String pageLimit00800;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00800;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00800;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00800;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00800;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg00800;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg00800;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00800Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit00800Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@SubapplicationScope
	public String salTermId;

	/**
	 * 売上No
	 */
	@SubapplicationScope
	public Integer salesNo;

	/**
	 * 一覧ソート順 true 売上日付の昇順
	 */
	@SubapplicationScope
	public boolean sort_sales_date_asc_flg;

	/**
	 * paramDisplayHistoryPriceFlg
	 */
	@SubapplicationScope
	public boolean paramDisplayHistoryPriceFlg;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 会員ランク 有効期間終了間近フラグ
	 */
	@PageScope
	public boolean memberRankLimitNoticeFlg;
	/**
	 * 会員ランク名
	 */
	@PageScope
	public String memberRankName;
	/**
	 * 会員ランク 期限切れまでの日数
	 */
	@PageScope
	public int memberRankLimitDay;
	/**
	 * 会員ランク 期間終了日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp rankLimitEndDate;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml00800Logic hmml00800Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		// 全件数取得
		this.allDataCnt = this.hmml00800Logic.selectSalesAllCnt(
				this.kokyakuLoginDto.getCompanyCd(),
				this.kokyakuLoginDto.getKyaKaiinNo());
		this.pointActiveFlg = this.hmml00800Logic
				.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());

		// ページ遷移情報を設定
		this.posUserGrpSerch(false);

		// １ページのデータ件数リストの設定
		this.pageLimit00800Items = this.hmCommonLogic.getFormList(null,
				HmConst.HCD_LISTNUM_CD);

		// スタイル指定
		this.hmmlDataDto.setStyleColor("history");
		this.hmmlDataDto.setStyleName("white");

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
		//会員ランク 有効期間間近のメッセージ
		if (this.customizeMemberRankFlg) {

			LoginKokyakuMemberRankDto loginKokyakuMemberRankDto = this.hmml00800Logic.getLoginKokyakuMemberRankDto(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKokyakuCd());
			if (loginKokyakuMemberRankDto != null) {
				//会員ランク 有効期間終了間近フラグ
				this.memberRankLimitNoticeFlg = loginKokyakuMemberRankDto.isMemberRankLimitNoticeFlg();
				//会員ランク名
				this.memberRankName = loginKokyakuMemberRankDto.getMemberRankName();
				//会員ランク 期限切れまでの日数
				this.memberRankLimitDay = loginKokyakuMemberRankDto.getMemberRankLimitDay();
				//会員ランク 期間終了日
				this.rankLimitEndDate = loginKokyakuMemberRankDto.getRankLimitEndDate();
			} else {
				this.memberRankLimitNoticeFlg = false;
				this.memberRankName = null;
				this.memberRankLimitDay = 0;
				this.rankLimitEndDate = null;
			}
		}


		return null;
	}

	/**
	 * @return
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {
		this.hasMessages = FacesMessageUtil.hasMessages();
		this.JudgmentCustomizeCompany();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit00800Items){
			this.pageLimit00800Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}



		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	protected void settingPageNumInfo() {
		this.page = this.page00800 == null ? 0 : this.page00800;
		this.clkPrevFlg = this.clkPrevFlg00800 == null ? false
				: this.clkPrevFlg00800;
		this.clkNextFlg = this.clkNextFlg00800 == null ? false
				: this.clkNextFlg00800;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg00800 == null ? false
				: this.clkPrevBlockFlg00800;
		this.clkNextBlockFlg = this.clkNextBlockFlg00800 == null ? false
				: this.clkNextBlockFlg00800;
		this.clkLastFlg = this.clkLastFlg00800 == null ? false
				: this.clkLastFlg00800;
		this.lastPageNum = this.lastPageNum00800 == null ? 0
				: this.lastPageNum00800;

		this.page00800 = null;
		this.clkPrevFlg00800 = null;
		this.clkNextFlg00800 = null;
		this.clkPrevBlockFlg00800 = null;
		this.clkNextBlockFlg00800 = null;
		this.clkLastFlg00800 = null;
		this.lastPageNum00800 = null;
	}

	/**
	 * 売上一覧取得処理
	 *
	 * @param initPageFlg
	 *            : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	protected void posUserGrpSerch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		this.salesItems = this.hmml00800Logic.getKoSales(
				this.kokyakuLoginDto.getCompanyCd(),
				this.kokyakuLoginDto.getKyaKaiinNo(), this);

	}

	/**
	 * 詳細画面遷移
	 *
	 * @return
	 */

	@TakeOver(type = TakeOverType.INCLUDE, properties = "sCompanyCd,sOfficeCd,pageNum00800,pageLimit00800,officeCd,salTermId,salesNo,paramDisplayHistoryPriceFlg")
	public Class<?> doHmml00801() {

		this.officeCd = this.salesItems.get(this.salesIndex).getOfficeCd();

		this.salTermId = this.salesItems.get(this.salesIndex).getSalTermId();

		this.salesNo = this.salesItems.get(this.salesIndex).getSalesNo();

		//paramDisplayHistoryPriceFlg
		this.paramDisplayHistoryPriceFlg = this.salesItems.get(this.salesIndex).getDisplayHistoryPriceFlg();
		
		return Hmml00801Page.class;
	}

	/**
	 * 「詳細へ」のJavaScript取得
	 *
	 * @return JavaScript文字列
	 */
	public String getdoHmml00801LinkOnclick() {
		return "linkSubmit('includeChildBody:hmml00800Form:salesItems:" + this.salesIndex + ":doHmml00801');";
	}

	/**
	 * 次ページリンク先設定(ページ遷移)
	 *
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getnextLinkHref() throws IOException {
		int nextPage = this.getPageNum() + 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmml/hmml008/hmml00800.html"
				+ this.getUrlParam() + "&page00800=" + nextPage;
	}

	/**
	 * 前ページリンク先設定(ページ遷移)
	 *
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getprevLinkHref() throws IOException {
		int prevPage = this.getPageNum() - 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmml/hmml008/hmml00800.html"
				+ this.getUrlParam() + "&page00800=" + prevPage;
	}

	/*----------------------------------------------*/
	/* プロパティ 　　 */
	/*----------------------------------------------*/

	/**
	 * HMML用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmml00800Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum00800 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum00800;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit00800;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00800 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage008('00800','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage008('00800','doMoveSelfPage'," + pageMoveDto.getPage()
				+ ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage008('00800','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage008('00800','doMoveSelfPage'," + pageMoveDto.getPage()
				+ ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage008('00800','doMoveSelfPage',0,false,false,true,"
				+ this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage008('00800','doMoveSelfPage',0,false,false,true,"
				+ this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmml00800Form:pageLimit00800Items:"
				+ this.pageLimit00800Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit00800Items
				.get(this.pageLimit00800Index);

		this.pageLimit00800 = formListDto.getValue();

		// 再検索
		this.posUserGrpSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit00800Items
				.get(this.pageLimit00800Index);

		if (null == this.pageLimit00800) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit00800) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * displayHistoryPriceFlg
	 *
	 * @return
	 */
	public boolean isDisplayHistoryPriceFlgEnable() {
		return this.salesItems.get(this.salesIndex).getDisplayHistoryPriceFlg();
	}
}
