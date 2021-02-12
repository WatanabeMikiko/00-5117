/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 未払い顧客一覧
 * @author t.minamikawa
 *
 */
public class Hmma017A1Page extends Hmma017Page{
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma017_hmma017A1";

	/**
	 * DAO
	 */
	public HirePurchaseDao hirePurchaseDao;
	/**
	 * DTO
	 */
	public HirePurchaseDto hirePurchaseDto;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧
	 */
	@PageScope
	public List<HirePurchaseDto> hirePurchaseItems;
	/**
	 * 顧客一覧のIndex
	 */
	public int hirePurchaseIndex;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * 顧客ふりがな
	 */
	@PageScope
	public String kyaFurigana;
	/**
	 * 売掛金残高合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer  totalAccountsReceivableBalance;

	/**
	 * 一覧表示項目（購入店舗名)
	 */
	@SubapplicationScope
	public String ofName;
	/**
	 * 一覧表示項目（商品ID)
	 */
	@SubapplicationScope
	public String goodsId;
	/**
	 * 一覧表示項目（公開商品コード)
	 */
	@SubapplicationScope
	public String publicGoodsCd;
	/**
	 * 一覧表示項目（商品名)
	 */
	@SubapplicationScope
	public String goodsName;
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
	 * 一覧表示項目（合計金額）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer total;

	/**
	 * 一覧表示項目（初回支払日）頭金支払日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp handselDate;
	/**
	 * 一覧表示項目（頭金）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handsel;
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
	public Integer dspPaidTotal;
	/**
	 * 一覧表示項目（売掛金残高）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivable;
	/**
	 * 一覧表示項目（前回入金日）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableLastUpdate;
	/**
	 * 一覧表示項目（前回入金日）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp titleReceivableLastUpdate;

	/**
	 * 購入日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date sadOpenDate;

	/**
	 * 契約担当
	 */
	@SubapplicationScope
	public String salesGoodsTantouName;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017A1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017A1Index;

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
	public String sortType017A1;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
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
	 * 頭金（現金）
	 */
	@SubapplicationScope
	public Integer handselCash;
	/**
	 * 頭金（クレジット）
	 */
	@SubapplicationScope
	public Integer handselCredit;
	/**
	 * 頭金（金券）
	 */
	@SubapplicationScope
	public Integer handselTicket;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 売掛インポートNO
	 */
	@SubapplicationScope
	public Integer hirePurchaseImportNo;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017A1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017A1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017A1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017A1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017A1;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit017A1;

	/**
	 * 全店以外所属フラグ
	 */
	@PageScope
	public Boolean affiliationNotAllOffice;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma017A1Logic hmma017A1Logic;

	@SubapplicationScope
	public int pageNum017A1;

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * CSV tempフォルダ(エクスポート)
	 */
	@PageScope
	public String tmpFolder = "";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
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

		//1ページのデータ件数リストの設定
		this.pageLimit017A1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		this.kokyakuSerchByMultiple(false);

		// POSを契約しているかどうか
//		this.doPosUseFlg = this.hmma017A1Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //デフォルトソート
		if(GrStr.isBlank(this.sortType017A1)){
			this.sortType017A1= HmConst.SORT_GOODSNAME_ASC;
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

		//権限設定
		this.setAuthority();

		//クレジットカード消込 表示判定
		this.crDspFlg = this.hmma017A1Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		//ブラウザで一覧表示完了前に別画面に遷移するとpageLimit017A1がnullになる
		//pageLimit017A1は必須なのでエラーになるからデフォルトで10入れとく
		if (GrStr.isBlank(this.pageLimit017A1)) {
			this.pageLimit017A1 = "10";
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page017A1 == null ? 0 : this.page017A1;
		this.clkPrevFlg = this.clkPrevFlg017A1 == null ? false : this.clkPrevFlg017A1;
		this.clkNextFlg = this.clkNextFlg017A1 == null ? false : this.clkNextFlg017A1;
		this.clkLastFlg = this.clkLastFlg017A1 == null ? false : this.clkLastFlg017A1;
		this.lastPageNum = this.lastPageNum017A1 == null ? 0 : this.lastPageNum017A1;

		this.page017A1 = null;
		this.clkPrevFlg017A1 = null;
		this.clkNextFlg017A1 = null;
		this.clkLastFlg017A1 = null;
		this.lastPageNum017A1 = null;
	}


	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {

		// データ検索
		this.kokyakuSerchByMultiple( true );

		return null;
	}

	/**
	 * 検索キーセット(複数検索条件検索)
	 * @return
	 */
	private void kokyakuSerchByMultiple( final boolean initPageFlg ){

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

		Integer officeCd = null;
		if (this.schKokyakuOfficeCd != null) officeCd = Integer.parseInt(this.schKokyakuOfficeCd);

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma017A1Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		// 全件数取得
		this.allDataCnt =
			this.hirePurchaseDao.selectAcountsReceivableKokyakuCountByKaiinNo(
					hansokuUserDto.getCompanyCd()
					, this.kaiinNo
					, officeCd
					, this.schZandakaZeroFlg017A1
					, this.hansokuUserDto.getHaUserId()
					, this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice	//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
					);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//顧客情報を会員番号から取得
		KokyakuDto kDto;
		kDto = this.hmma017A1Logic.getKyaNameByKyaNo(hansokuUserDto.getCompanyCd(),this.kaiinNo);
		this.kyaName = kDto.getKyaName();
		this.kyaFurigana = kDto.getKyaFurigana();
		this.totalAccountsReceivableBalance = this.hmma017A1Logic.getTotalAccountsReceivableBalanceByKyaNo(hansokuUserDto.getCompanyCd(),this.kaiinNo);

		// 会員NOから未払い商品一覧の取得（ページ単位）
		this.hirePurchaseItems =
			this.hmma017A1Logic.selectListReceivable(
					  hansokuUserDto.getCompanyCd()
					, this.kaiinNo
					, officeCd
					, this.dispCntFrom
					, this.dispCntTo
					, this.schZandakaZeroFlg017A1
					, this.hansokuUserDto.getHaUserId()
					, this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice	//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
					);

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

//	/**
//	 * 検索タイプ分析(ソート・ページ遷移・削除)
//	 *
//	 */
//	private void sortSearchType( final boolean initPageFlg ) throws Exception {
//
//			//ソートタイプ初期化
//			this.sortType017A1 = null;
//			//初期表示
//			this.initialize();
//
//	}

//	/**
//	 * 商品名ソートボタン処理
//	 * @return
//	 */
//	public Class doKyaNameSort() throws Exception {
//
//		// データ検索
//		this.sortType017A1 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType017A1 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
//		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
//
//		return null;
//	}
//
//	/**
//	 * 商品名ソート（昇順）ボタンのダイナミックプロパティ
//	 * @return
//	 */
//	public String getKyaNameSortAscStyle(){
//
//		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType017A1 ) ? "display:inline;" : "display:none;";
//
//	}
//
//	/**
//	 * 商品名ソート（降順）ボタンのダイナミックプロパティ
//	 * @return
//	 */
//	public String getKyaNameSortDescStyle(){
//
//		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType017A1 ) ? "display:inline;" : "display:none;";
//
//	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		//初期表示100件にSET
//		this.setPageLimit("100");

		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);
		return Hmma017A1Page.class;
	}
	/**
	 * 未払個人一覧ページ遷移
	 * @return
	 */
	public Class<?> doHmma017A0() {
		//初期表示100件にSET
//		this.setPageLimit("100");

		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);
		return Hmma017A0Page.class;
	}
	/**
	 * 支払履歴ページ遷移
	 * @return
	 */
	public Class<?> doHmma017A2() {

		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);

		this.companyCd = hansokuUserDto.getCompanyCd();
		this.officeCd = this.hirePurchaseItems.get(this.hirePurchaseIndex).getOfficeCd();
		this.termId = this.hirePurchaseItems.get(this.hirePurchaseIndex).getTermId();
		this.salesNo = this.hirePurchaseItems.get(this.hirePurchaseIndex).getSalesNo();
		this.salesDetailsNo = this.hirePurchaseItems.get(this.hirePurchaseIndex).getSalesDetailsNo();
		this.kaiinNo = this.hirePurchaseItems.get(this.hirePurchaseIndex).getKaiinNo();
		this.publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.companyCd, this.kaiinNo);
		this.kyaName = this.hirePurchaseItems.get(this.hirePurchaseIndex).getKyaName();
		this.kyaFurigana = this.hirePurchaseItems.get(this.hirePurchaseIndex).getKyaFurigana();
		this.goodsId = this.hirePurchaseItems.get(this.hirePurchaseIndex).getGoodsId();
		this.publicGoodsCd = this.goodsLogic.getPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), this.hirePurchaseItems.get(this.hirePurchaseIndex).getGoodsId());
		this.goodsName = this.hirePurchaseItems.get(this.hirePurchaseIndex).getGoodsName();
		this.handselDate = this.hirePurchaseItems.get(this.hirePurchaseIndex).getHandselDate();
		this.total = this.hirePurchaseItems.get(this.hirePurchaseIndex).getTotal();
		this.handsel = this.hirePurchaseItems.get(this.hirePurchaseIndex).getHandsel();
		this.handselCash = this.hirePurchaseItems.get(this.hirePurchaseIndex).getHandselCash();
		this.handselCredit = this.hirePurchaseItems.get(this.hirePurchaseIndex).getHandselCredit();
		this.handselTicket = this.hirePurchaseItems.get(this.hirePurchaseIndex).getHandselTicket();
		this.receivable = this.hirePurchaseItems.get(this.hirePurchaseIndex).getReceivable();
		this.receivableLastUpdate = this.hirePurchaseItems.get(this.hirePurchaseIndex).getReceivableLastUpdate();
		this.hirePurchaseImportNo = this.hirePurchaseItems.get(this.hirePurchaseIndex).getHirePurchaseImportNo();
		this.salesGoodsTantouName = this.hirePurchaseItems.get(this.hirePurchaseIndex).getSalesGoodsTantouName();

		return Hmma017A2Page.class;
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
		this.pageNum017A1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum017A1;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit017A1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit017A1 = pageLimit;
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
		if(( this.hirePurchaseIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
			return "movePage017('017A1','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A1','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('017A1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('017A1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A1Form:pageLimit017A1Items:" + this.pageLimit017A1Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit017A1Items.get( this.pageLimit017A1Index );

		this.pageLimit017A1 = formListDto.getValue();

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
			this.pageLimit017A1Items.get( this.pageLimit017A1Index );

		if( null == this.pageLimit017A1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017A1 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isKyaNameEmpty() {
		if (GrStr.isBlank(this.hirePurchaseItems.get(this.hirePurchaseIndex).getKyaName())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 日付のリンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma017A2LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A1Form:hirePurchaseItems:" + this.hirePurchaseIndex + ":doHmma017A2');";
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
    		return 	"linkSubmit('includeChildBody:hmma017A1Form:schKokyakuKanriGroupDtoItems:" + this.schKokyakuKanriGroupDtoIndex + ":doKokyakuGrpOpenSearch');";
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
		kDto = this.hmma017A1Logic.getKyaNameByKyaNo(companyCd,kaiinNo);
		kokyakuCd = kDto.getKokyakuCd();
		return kokyakuCd;

	}

	/**
	 * 公開商品コード
	 * @return
	 */
	public String getPublicGoodsCd1(){
		return this.goodsLogic.getPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), this.hirePurchaseItems.get(this.hirePurchaseIndex).getGoodsId()) ;
	}

	/**
	 * レシート番号
	 * @return
	 */
	public String getReceiptNo() {

		String receiptNo;
		if(this.termId != null && this.salesNo != null) {
			try {
				Integer salesNo = this.hmma017A1Logic.getReceiptNo(this.companyCd, this.officeCd, this.termId, this.salesNo);
				receiptNo = this.officeCd.toString() + "-" + this.termId + "-" + salesNo.toString();
			} catch (Exception e) {
				receiptNo = "";
			}
		}else {
			receiptNo = "";
		}
		return receiptNo;
	}

	/**
	 * 売掛入金画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A9() {
		return Hmma017A9Page.class;
	}

	/**
	 *  売掛金残高なし変更
	 * @return
	 */
	public Class<?> doSerch() {

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		Integer officeCd = null;
		if (this.schKokyakuOfficeCd != null) officeCd = Integer.parseInt(this.schKokyakuOfficeCd);

		int max = hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "hmma017A1.csv.limit");

		// 全件数取得
		int cnt = this.hirePurchaseDao.selectAcountsReceivableKokyakuCountByKaiinNo(
				hansokuUserDto.getCompanyCd()
				,this.kaiinNo
				,officeCd
				,this.schZandakaZeroFlg017A1
				,this.hansokuUserDto.getHaUserId()
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice	//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
				);

		if (cnt > max) {
			String args[] = {String.valueOf(max)};
			throw new SRuntimeException("Eapp117r",args);
		}

		// 全件取得
		List<HirePurchaseDto> exList =
			this.hmma017A1Logic.selectListReceivable(
					 hansokuUserDto.getCompanyCd()
					,this.kaiinNo
					,officeCd
					,0
					,0
					,this.schZandakaZeroFlg017A1
					,this.hansokuUserDto.getHaUserId()
					,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice	//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
					);

		this.exportCSV(this.tmpFolder, exList);
	}

	/**
	 * CSVを生成する
	 * @param tmpFolder
	 * @param srthItems
	 */
	private void exportCSV(String tmpFolder, List<HirePurchaseDto> srthItems) throws IOException {
		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		// データ書き込み
		this.createCsvFile(tmpFolder, srthItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * CSVファイルにデータを書き込む
	 * @param tmpFolder
	 * @param srthItems
	 * @throws IOException
	 */
	private void createCsvFile(String tmpFolder, List<HirePurchaseDto> srthItems) throws IOException {
		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////
		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("購入店舗名");
		ttmpLine.add("商品コード");
		ttmpLine.add("商品名");
		ttmpLine.add("金額");
		ttmpLine.add("数量");
		ttmpLine.add("合計金額");
		ttmpLine.add("購入日");
		ttmpLine.add("頭金");
		ttmpLine.add("売掛金");
		ttmpLine.add("初回入金日");
		ttmpLine.add("売掛入金済回数");
		ttmpLine.add("入金合計");
		ttmpLine.add("最終入金日");
		ttmpLine.add("売掛金残高");
		ttmpLine.add("契約担当");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;
		for(HirePurchaseDto item : srthItems) {
			tmpLine = new ArrayList<String>();	//1行

			//購入店舗名
			tmpLine.add(item.getOfName());
			// 商品コード
//			String publicGoodsCd = this.goodsLogic.getPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), item.getGoodsId());
//			tmpLine.add(publicGoodsCd);
			tmpLine.add(item.getGdsPublicGoodsCd());
			// 商品名
			tmpLine.add(item.getGoodsName());
			// 金額
			tmpLine.add(String.valueOf(item.getGoodsPrice()));
			// 数量
			tmpLine.add(String.valueOf(item.getAmount()));
			// 合計金額
			tmpLine.add(String.valueOf(item.getTotal()));
			// 購入日
			tmpLine.add(GrDate.dateToStr(item.getSadOpenDate(), "yyyy/MM/dd"));
			// 頭金
			tmpLine.add(String.valueOf(item.getHandsel()));
			// 売掛金
			tmpLine.add(String.valueOf(item.getAccountsReceivable()));
			// 初回入金日
			tmpLine.add(GrDate.timestampToStr(item.getHandselDate(), "yyyy/MM/dd"));
			// 売掛入金済回数
			tmpLine.add(String.valueOf(item.getPaidCount()));
			// 入金合計
			tmpLine.add(String.valueOf(item.getDspPaidTotal()));
			// 最終入金日
			tmpLine.add(GrDate.timestampToStr(item.getReceivableLastUpdate(), "yyyy/MM/dd"));
			// 売掛金残高
			tmpLine.add(String.valueOf(item.getReceivable()));
			// 契約担当
			tmpLine.add(item.getSalesGoodsTantouName());

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}

	}

}