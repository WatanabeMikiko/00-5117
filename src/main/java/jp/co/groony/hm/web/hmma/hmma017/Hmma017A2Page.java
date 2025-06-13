/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.PosSyncDataArchiveLogic;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrStr;

/**
 * 売掛金支払履歴
 * @author t.minamikawa
 *
 */
public class Hmma017A2Page extends Hmma017Page{
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma017_hmma017A2";

	/**
	 * DAO
	 */
	public HirePurchaseDetailsDao hirePurchaseDetailsDao;
	/**
	 * DTO
	 */
	public HirePurchaseDetailsDto hirePurchaseDetailsDto;

	/**
	 * 同期処理 データ削除（アーカイブ） ロジック
	 */
	public PosSyncDataArchiveLogic posSyncDataArchiveLogic;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧
	 */
	@PageScope
	public List<HirePurchaseDetailsDto> hirePurchaseDetailsItems;
	/**
	 * 顧客一覧のIndex
	 */
	public int hirePurchaseDetailsIndex;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String publicKaiinNo;
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * 顧客ふりがな
	 */
	@SubapplicationScope
	public String kyaFurigana;
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId;
	/**
	 * 公開商品コード
	 */
	@SubapplicationScope
	public String publicGoodsCd;
	/**
	 * 商品名
	 */
	@SubapplicationScope
	public String goodsName;
	/**
	 * 頭金支払日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp handselDate;
	/**
	 * 合計金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer total;
	/**
	 * 頭金
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handsel;
	/**
	 * 頭金現金
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handselCash;
	/**
	 * 頭金クレジット
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handselCredit;
	/**
	 * 頭金金券
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handselTicket;
	/**
	 * 売掛金残高(当初) total - handsel
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer originalReceivable;
	/**
	 * 売掛金残高(現在)（hirePurchaseのReceivable）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer currentReceivable;
	/**
	 * 契約担当
	 */
	@SubapplicationScope
	public String salesGoodsTantouName;
	/**
	 * 前回入金日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableLastUpdate;

	/**
	 * 売掛インポートNO
	 */
	@SubapplicationScope
	public Integer hirePurchaseImportNo;

/**********************************************
 * 一覧項目
 **********************************************/

	/**
	 * 支払回
	 */
	@PageScope
	public Integer  hpRoundNo;
	/**
	 * 売掛金支払日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableDate;
	/**
	 * その時に残ってた売掛金 （hirePurchaseDetailsのReceivable）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivable;
	/**
	 * 支払金額 （hirePurchaseDetailsのCash+Credit+Ticket）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer paymentAmount;
	/**
	 * 支払金額 現金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableCash;
	/**
	 * 支払金額 クレジット
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableCredit;
	/**
	 * 支払金額 金券
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableTicket;
	/**
	 * 支払金額 送金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableRemittance;
	/**
	 * 支払金額 振込
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableTransfer;
	/**
	 * 支払金額 振替
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableChange;
	/**
	 * 売掛金 残高 （その時に残ってた売掛金 - 支払金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer accountsReceivableBalance;
	/**
	 * 担当者（売掛を消した担当者。Salesから取得）
	 */
	@PageScope
	public String  shopOperator;
	/**
	 * 売掛入金取消元フラグ
	 */
	@PageScope
	public boolean cancelFromReceivableFlag;
	/**
	 * 売掛入金取消先フラグ
	 */
	@PageScope
	public boolean cancelToReceivableFlag;
	/**
	 * 売掛入金取消元支払回
	 */
	@PageScope
	public Integer cancelFromRoundNo;
	/**
	 * 売掛入金取消ユーザ名
	 */
	@PageScope
	public String cancelOperator;
	/**
	 * 売掛入金取消日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp cancelDate;

	/**********************************************
	 * 画面外の項目
	 **********************************************/
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;
	/**
	 * 端末ID
	 */
	@SubapplicationScope
	public String termId;
	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public Integer salesNo;
	/**
	 * 売上明細NO
	 */
	@SubapplicationScope
	public Integer salesDetailsNo;



	/**
	 * 売掛金残高合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer  totalAccountsReceivableBalance;

	/**
	 * 一覧表示項目（単価）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer goodsPrice ;
	/**
	 * 一覧表示項目（数量）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer amount;

	/**
	 * 一覧表示項目（売掛金）合計金額 - 売掛金支払額合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer accountsReceivable;
	/**
	 * 一覧表示項目（支払済回数）
	 */
	@PageScope
	public Integer paidCount;
	/**
	 * 一覧表示項目（売掛金支払額合計）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer paidTotal;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017A2Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017A2Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaDspFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧項目（顧客コード）
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;
	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@SubapplicationScope
	public String sortType017A2;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 行の表示判断
	 */
	@PageScope
	public String isDspRirekiEmpty;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 売掛入金取消クレジットカード決済フラグ
	 */
	@PageScope
	public boolean cancelCreditFlag;

	/**
	 * 売掛入金取消クレジットカード決済フラグ
	 */
	@PageScope
	public boolean canceledTicketFlag;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017A2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017A2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017A2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017A2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017A2;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit017A2;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma017A2Logic hmma017A2Logic;

	@SubapplicationScope
	public int pageNum017A2;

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
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//1ページのデータ件数リストの設定
		this.pageLimit017A2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		this.rirekiSerch(false);
		this.currentReceivable = this.receivable; //@SubapplicationScopeの値を引き取り

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //売掛商品詳細の解約チケットフラグを取得
        if(this.hirePurchaseDetailsItems != null) {
        	this.canceledTicketFlag = hmma017A2Logic.getCancelledTicketFlag(this.companyCd,
					this.officeCd,
					this.termId,
					this.salesNo,
					this.salesDetailsNo);
        }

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

		//クレジットカード消込 表示判定
		this.crDspFlg = this.hmma017A2Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page017A2 == null ? 0 : this.page017A2;
		this.clkPrevFlg = this.clkPrevFlg017A2 == null ? false : this.clkPrevFlg017A2;
		this.clkNextFlg = this.clkNextFlg017A2 == null ? false : this.clkNextFlg017A2;
		this.clkLastFlg = this.clkLastFlg017A2 == null ? false : this.clkLastFlg017A2;
		this.lastPageNum = this.lastPageNum017A2 == null ? 0 : this.lastPageNum017A2;

		this.page017A2 = null;
		this.clkPrevFlg017A2 = null;
		this.clkNextFlg017A2 = null;
		this.clkLastFlg017A2 = null;
		this.lastPageNum017A2 = null;
	}


	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class doSerchByMultiple() {

		// データ検索
		this.rirekiSerch( true );

		return null;
	}

	/**
	 * 検索キーセット(複数検索条件検索)
	 * @return
	 */
	private void rirekiSerch( final boolean initPageFlg ){

		//検索一覧取得
		this.serch(initPageFlg);
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 履歴全件数取得
		if (this.hirePurchaseImportNo == null) {
			this.allDataCnt =
				this.hirePurchaseDetailsDao.selectAcountsReceivableGoodsPaymentCount(
						this.companyCd,
						this.officeCd,
						this.termId,
						this.salesNo,
						this.salesDetailsNo);
		} else {
			// インポート売掛金の場合
			this.allDataCnt =
				this.hirePurchaseDetailsDao.selectImportReceivableCount(
						this.companyCd,
						this.officeCd,
						this.hirePurchaseImportNo);
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//顧客情報を会員番号から取得
		KokyakuDto kDto;
		kDto = this.hmma017A2Logic.getKyaNameByKyaNo(hansokuUserDto.getCompanyCd(),this.kaiinNo);
		this.kyaName = kDto.getKyaName();
		this.kyaFurigana = kDto.getKyaFurigana();

		// 会員NOから履歴一覧の取得（ページ単位）
		if (this.hirePurchaseImportNo == null) {
			this.hirePurchaseDetailsItems =
				this.hirePurchaseDetailsDao.selectAcountsReceivableGoodsPaymentList(
					this.companyCd,
					this.officeCd,
					this.termId,
					this.salesNo,
					this.salesDetailsNo,
					this.dispCntFrom-1,
					this.dispCntTo - this.dispCntFrom + 1
				);
		} else {
			// インポート売掛金の場合
			this.hirePurchaseDetailsItems =
				this.hirePurchaseDetailsDao.selectImportReceivableList(
					this.companyCd,
					this.officeCd,
					this.hirePurchaseImportNo,
					this.dispCntFrom-1,
					this.dispCntTo - this.dispCntFrom + 1
				);
		}

		//計算項目
		if(this.hirePurchaseDetailsItems!=null && this.hirePurchaseDetailsItems.size()!=0 ) {
			this.receivableDate = this.hirePurchaseDetailsItems.get(this.hirePurchaseDetailsIndex).getReceivableDate();
			this.originalReceivable = this.total - this.handsel;
		}

		//フリガナ
		if(!GrStr.isBlank(this.kyaFurigana)){
			this.kyaFuriganaDspFlg = true;
		}else{
			this.kyaFuriganaDspFlg = false;
		}

		//ページ維持項目セット
		this.pageBackUp();

	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp(){

		//ページ維持項目ＤＴＯnull対策
		if( null == this.pageBackUpDto )this.pageBackUpDto = new PageBackUpDto();

		this.pageBackUpDto.setPageItems(this.pageItems);
		this.pageBackUpDto.setPage(this.page);
		this.pageBackUpDto.setNowPageFlg(this.nowPageFlg);
		this.pageBackUpDto.setClkLastFlg(this.clkLastFlg);
		this.pageBackUpDto.setLastPageNum(this.lastPageNum);
		this.pageBackUpDto.setClkPrevFlg(this.clkPrevFlg);
		this.pageBackUpDto.setClkNextFlg(this.clkNextFlg);
		this.pageBackUpDto.setClkPrevBlockFlg(this.clkPrevBlockFlg);
		this.pageBackUpDto.setClkNextBlockFlg(this.clkNextBlockFlg);
		this.pageBackUpDto.setDspPrevFlg(this.dspPrevFlg);
		this.pageBackUpDto.setDspNextFlg(this.dspNextFlg);
		this.pageBackUpDto.setDspPrevBlockFlg(this.dspPrevBlockFlg);
		this.pageBackUpDto.setDspNextBlockFlg(this.dspNextBlockFlg);
		this.pageBackUpDto.setAllDataCnt(this.allDataCnt);
		this.pageBackUpDto.setDispCntFrom(this.dispCntFrom);
		this.pageBackUpDto.setDispCntTo(this.dispCntTo);

	}

	/**
	 * 検索タイプ分析(ソート・ページ遷移・削除)
	 *
	 */
	private void sortSearchType( final boolean initPageFlg ) throws Exception {

			//ソートタイプ初期化
			this.sortType017A2 = null;
			//初期表示
			this.initialize();

	}

	/**
	 * 商品名ソートボタン処理
	 * @return
	 */
	public Class doKyaNameSort() throws Exception {

		// データ検索
		this.sortType017A2 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType017A2 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 商品名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType017A2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 商品名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType017A2 ) ? "display:inline;" : "display:none;";

	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);
		return Hmma017A2Page.class;
	}
	/**
	 * 未払商品一覧ページ遷移
	 * @return
	 */
	public Class doHmma017A1() {
		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);
		return Hmma017A1Page.class;
	}

	/**
	 * 売上管理Top
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100(){
		return Hmma02100Page.class;
	}

	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021E1() {
		return Hmma021E1Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum017A2 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum017A2;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit017A2;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit017A2 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 顧客グループ項目日付の通知
	 *
	 * @return　cssのクラス名
	 */
	public String getHirePurchaserowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.hirePurchaseDetailsIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A2','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A2','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('017A2','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('017A2','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A2Form:pageLimit017A2Items:" + this.pageLimit017A2Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit017A2Items.get( this.pageLimit017A2Index );

		this.pageLimit017A2 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit017A2Items.get( this.pageLimit017A2Index );

		if( null == this.pageLimit017A2 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017A2 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 日付のリンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma017A2LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A2Form:hirePurchaseItems:" + this.hirePurchaseDetailsIndex + ":doHmma017A2');";
	}


	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        	Integer tubKGrpCd = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		if (schKokyakuGroupCode != null && tubKGrpCd.compareTo(schKokyakuGroupCode) == 0) {
    			return "";
    		}
    		return 	"linkSubmit('includeChildBody:hmma017A2Form:schKokyakuKanriGroupDtoItems:" + this.schKokyakuKanriGroupDtoIndex + ":doKokyakuGrpOpenSearch');";
		}
		return "";
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(schKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}
	/*
	 * 顧客コード取得
	 */
	private Integer reGetkokyakuCd(Integer companyCd, String kaiinNo) {
		Integer kokyakuCd;
		KokyakuDto kDto;
		kDto = this.hmma017A2Logic.getKyaNameByKyaNo(companyCd,kaiinNo);
		kokyakuCd = kDto.getKokyakuCd();
		return kokyakuCd;

	}

//	/**
//	 * 売掛金支払日nullチェック
//	 * true:null以外、false:null
//	 * @return
//	 */
//	public boolean isDspRirekiEmpty() {
//		if( this.hirePurchaseDetailsItems.get(this.hirePurchaseDetailsIndex).getReceivableDate() == null) {
//			return false;
//		}
//		return true;
//	}

	/**
	 * 売掛入金画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A9() {
		return Hmma017A9Page.class;
	}

	/**
	 * 取消
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doCancel() throws ParseException {

		HirePurchaseDetailsDto hpdDto = this.hirePurchaseDetailsItems.get(this.hirePurchaseDetailsIndex);

		//データ更新
		Integer hpRoundNo = null;
		if(hpdDto.getSalesNo() == null || 0 == hpdDto.getSalesNo()) {
			// インポート売掛金
			hpRoundNo = this.hmma017A2Logic.hirePurchaseImportDetailsCancel(hpdDto, this.getHansokuUserDto());
		} else {
			// POSからの売掛金
			hpRoundNo = this.hmma017A2Logic.hirePurchaseDetailsCancel(hpdDto, this.getHansokuUserDto());
		}
		//売上データがアーカイブ（sync_kbn='9'）になっているか
		Boolean archiveFlag = this.posSyncDataArchiveLogic.isArchiveSales(hpdDto.getCompanyCd(), hpdDto.getOfficeCd(), hpdDto.getTermId(), hpdDto.getSalesNo());
		if(archiveFlag != null && Boolean.TRUE.equals(archiveFlag)) {
			//売上データをアーカイブから戻す
			this.posSyncDataArchiveLogic.unarchiveSales(hpdDto.getCompanyCd(), hpdDto.getOfficeCd(), hpdDto.getTermId(), hpdDto.getSalesNo());
		}

		//現金の場合は出納簿を作成
		if (hpdDto != null && hpdDto.getReceivableCash() != 0) {
			this.hmma017A2Logic.insertCashbook(hpdDto, hpRoundNo, this.getHansokuUserDto());
		}
		//商品券釣銭の出納簿を作成
		if (hpdDto != null && hpdDto.getReceivableTicket() != 0) {
			this.hmma017A2Logic.insertCashbookChange(hpdDto, this.getHansokuUserDto());
		}

		//取消メッセージを表示 「取消しました。」
		if (hpRoundNo != null) {
			this.cancelCreditFlag = this.hmma017A2Logic.isCreditSettlement(hpdDto.getCompanyCd(),
					hpdDto.getReceivableOfficeCd(), hpdDto.getReceivableTermId(), hpdDto.getReceivableSalesNo());
			FacesMessageUtil.addInfoMessage("Iapp000f");

			//再検索
			this.rirekiSerch(true);
			if (this.hirePurchaseDetailsItems != null && this.hirePurchaseDetailsItems.size() > 0) {
				this.currentReceivable = this.hirePurchaseDetailsItems.get(this.hirePurchaseDetailsItems.size() - 1).getAccountsReceivableBalance();
			} else {
				this.currentReceivable = 0;
			}
		}

		return null;
	}

	/**
	 * 取消オンクリックイベント
	 * @return
	 */
	public String getDoCancelLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma017A2Form:hirePurchaseDetailsItems:" + this.hirePurchaseDetailsIndex + ":doCancel');";
	}


	/**
	 * 売掛入金取消フラグ
	 * @return
	 */
	public boolean isCancelReceivableFlag() {
		if (this.cancelFromReceivableFlag || this.cancelToReceivableFlag) {
			return true;
		}
		return false;
	}

	/**
	 * レシート番号
	 * @return
	 */
	public String getReceiptNo() {

		String receiptNo;
		if(this.termId != null && this.salesNo != null) {
			try {
				Integer salesNo = this.hmma017A2Logic.getReceiptNo(this.companyCd, this.officeCd, this.termId, this.salesNo);
				receiptNo = this.officeCd.toString() + "-" + this.termId + "-" + salesNo.toString();
			} catch (Exception e) {
				receiptNo = "";
			}
		}else {
			receiptNo = "";
		}
		return receiptNo;
	}

}