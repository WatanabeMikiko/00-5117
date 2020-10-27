/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDepositSearchDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 売掛入金一覧
 * @author h.yamada
 *
 */
public class Hmma017A9Page extends Hmma017Page{
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma017_hmma017A9";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 最新支払日From（検索キー）
	 */
	@SubapplicationScope
	public String lastUpdateStartCond;

	/**
	 * 最新支払日To（検索キー）
	 */
	@SubapplicationScope
	public String lastUpdateEndCond;

	/**
	 * 商品名(検索キー)
	 */
	@SubapplicationScope
	public String goodsNameCond;

	/**
	 * 店舗（検索キー）
	 */
	public Integer officeCond;

	/**
	 * 店舗選択項目
	 */
	@SubapplicationScope
	public List<FormListDto> officeCondItems;

	/**
	 * 契約担当（検索キー）
	 */
	public String haUserCond;

	/**
	 * 契約担当選択項目
	 */
	@SubapplicationScope
	public List<FormListDto> haUserCondItems;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧
	 */
	@PageScope
	public List<RecievableDepositDto> hirePurchaseItems;

	/**
	 * 顧客一覧のIndex
	 */
	public int hirePurchaseIndex;

	/**
	 * 一覧表示項目（会員番号）
	 */
	@SubapplicationScope
	public String kaiinNo;
	/**
	 * 顧客名null排除（表示用）
	 */
	@PageScope
	public String kyaName;

	/**
	 * 売掛発生店舗
	 */
	@PageScope
	public String ofName;

	/**
	 * 商品コード
	 */
	@PageScope
	public String goodsId;

	/**
	 * 公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 購入日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date openDate;

	/**
	 * 購入金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer total;

	/**
	 * 契約担当
	 */
	@PageScope
	public String haUserName;

	/**
	 * 初回支払日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp handselDate;

	/**
	 * 初回支払額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handsel;

	/**
	 * 入金済額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer paidTotal;

	/**
	 * 最終支払日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableLastUpdate;

	/**
	 * 一覧表示項目（売掛金残高）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivable;

	/**
	 * 処理日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date processDate;

	/**
	 * 今回入金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer deposit;

	/**
	 * 入金種別
	 */
	@Required
	@PageScope
	public String depositKind;

	/**
	 * チェックフラグ
	 */
	@PageScope
	public boolean chkTarget;

	/**
	 * 入金種別選択要素
	 */
	@PageScope
	public List<FormListDto> depositKindItems;

	/**
	 * 顧客一覧の顧客区分個人フラグ
	 */
	@SubapplicationScope
	public boolean kojinFlg;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017A9Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017A9Index;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;
	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@SubapplicationScope
	public String sortType017A9;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 項目表示フラグ
	 */
	@SubapplicationScope
	public boolean delDispFlg;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 所属店舗リスト内の店舗が１件の場合は true
	 */
	@PageScope
	public Boolean singleOffice;

	/**
	 * 全店以外所属フラグ
	 */
	@PageScope
	public Boolean affiliationNotAllOffice;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017A9;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017A9;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017A9;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017A9;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017A9;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit017A9;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma017A9Logic hmma017A9Logic;

	@SubapplicationScope
	public int pageNum017A9;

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
		this.pageLimit017A9Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//デフォルトソート
		if(GrStr.isBlank(this.sortType017A9)){
			this.sortType017A9= HmConst.SORT_KYANAME_ASC;
		}

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma017A9Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		// 店舗選択
		this.officeCondItems = this.hmma017A9Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);

		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (officeCondItems.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		if (this.singleOffice) {
			this.officeCond = Integer.parseInt(officeCondItems.get(0).getValue());
			this.schOfficeName = officeCondItems.get(0).getLabel();
		}

		//初期検索
		this.search(false);

		// 契約担当
		this.haUserCondItems = this.hmma017A9Logic.selectListFormHaUser(this.hansokuUserDto.getCompanyCd());

		// 入金種別
		this.depositKindItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DEPOSIT_KIND);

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
		this.crDspFlg = this.hmma017A9Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		//ブラウザで一覧表示完了前に別画面に遷移するとpageLimit017A9がnullになる
		//pageLimit017A9は必須なのでエラーになるからデフォルトで10入れとく
		if (GrStr.isBlank(this.pageLimit017A9)) {
			this.pageLimit017A9 = "10";
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page017A9 == null ? 0 : this.page017A9;
		this.clkPrevFlg = this.clkPrevFlg017A9 == null ? false : this.clkPrevFlg017A9;
		this.clkNextFlg = this.clkNextFlg017A9 == null ? false : this.clkNextFlg017A9;
		this.clkLastFlg = this.clkLastFlg017A9 == null ? false : this.clkLastFlg017A9;
		this.lastPageNum = this.lastPageNum017A9 == null ? 0 : this.lastPageNum017A9;

		this.page017A9 = null;
		this.clkPrevFlg017A9 = null;
		this.clkNextFlg017A9 = null;
		this.clkLastFlg017A9 = null;
		this.lastPageNum017A9 = null;
	}


	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {

//		if( this.newVisiterFlg == true ) {
//			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
//				throw new SRuntimeException("Wapp1179");
//			}
//		}

		// データ検索
		this.search( true );

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void search( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		HirePurchaseDepositSearchDto params = new HirePurchaseDepositSearchDto();
		params.setCompanyCd(hansokuUserDto.getCompanyCd());
		params.setKyaName(this.kyaNameCond);
		params.setKaiinNo(this.schKyaKaiinNo);
		params.setLastPayDayStart(GrDate.strToTimestamp(this.lastUpdateStartCond, "yyyy/MM/dd"));
		Timestamp tmEnd = GrDate.strToTimestamp(this.lastUpdateEndCond, "yyyy/MM/dd");
		if(null != tmEnd) {
			tmEnd = GrDate.addDate(tmEnd, 1);
			params.setLastPayDayEnd(tmEnd);
		}
		params.setGoodsName(this.goodsNameCond);
		params.setHaUserId(this.haUserCond);
		params.setOfficeCd(this.officeCond);

		params.setLoginUserId(this.hansokuUserDto.getHaUserId());
		params.setLimitedDisplayKokyaku1(this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);

		// 全件数取得
		this.allDataCnt =
			this.hmma017A9Logic.getHirePurchaseCnt(params);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 売掛入金一覧の取得（ページ単位）
		this.hirePurchaseItems = this.hmma017A9Logic.selectListHirePurchase(
				  params
				, this.sortType017A9
				, this.dispCntFrom
				, this.dispCntTo);

		//売掛入金一覧リンク制御　09-06-22 個人フラグリスト取得時制御に変更
		if( !HmConst.KYA_KBN_KOJIN.equals(this.kyaKbn) ){
			this.kojinFlg = true;
		}else{
			this.kojinFlg = false;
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
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaNameSort() throws Exception {

		// データ検索
		this.sortType017A9 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType017A9 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType017A9 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 顧客名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType017A9 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma017A9Page.class;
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

	/**
	 * 売掛入金画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A9() {
		return Hmma017A9Page.class;
	}


	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum017A9 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum017A9;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit017A9;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit017A9 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 顧客グループ項目日付の通知
	 *
	 * @return　cssのクラス名
	 */
	public String gethirePurchaserowStyleClass() {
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
			return "movePage017('017A9','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A9','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A9','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A9','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('017A9','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('017A9','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A9Form:pageLimit017A9Items:" + this.pageLimit017A9Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit017A9Items.get( this.pageLimit017A9Index );

		this.pageLimit017A9 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit017A9Items.get( this.pageLimit017A9Index );

		if( null == this.pageLimit017A9 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017A9 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
	 * リンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma01703LinkOnclick() {

		String ret = null;

		//顧客情報取得
		HirePurchaseDto hirePurchaseDto = this.hirePurchaseItems.get(this.hirePurchaseIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(hirePurchaseDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + hirePurchaseDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + hirePurchaseDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}

		return ret;
	}

	/**
	 * 入金処理
	 * @return
	 */
	public Class<?> doDeposit(){

		//データ更新
		boolean result = this.hmma017A9Logic.submitDeposit(this);

		//更新メッセージを表示 「更新しました。」
		if (result) {

			FacesMessageUtil.addInfoMessage("Iapp000b");

			//再検索
			this.search(true);
		}

		return null;
	}
}
