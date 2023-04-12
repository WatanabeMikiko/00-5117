/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.util.GrStr;

/**
 * 顧客検索
 * @author ikemoto
 *
 */
public class Hmma00013Page extends Hmma0001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客一覧のIndex
	 */
	@PageScope
	public int kokyakuIndex;
	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;
	/**
	 * 一覧項目（顧客名）
	 */
	@PageScope
	public String kyaNameDsp;
	/**
	 * 一覧項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 一覧項目（メールアドレス）
	 */
	@PageScope
	public String kyaCutMailAddressDsp;
	/**
	 * 一覧表示項目(会員番号)
	 */
	@PageScope
	public String kyaKaiinNo;
	/**
	 * 一覧表示項目(公開会員番号)
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit00013Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00013Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00013;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00013;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00013;


	/**
	 * 一覧画面の検索キー（顧客名）
	 */
	@SubapplicationScope
	public String kyaNameCond00013;
	/**
	 * 一覧画面の検索キー（住所）
	 */
	@SubapplicationScope
	public String kyaAddressCond00013;
	/**
	 * 一覧画面の検索キー（頭文字 ※正規表現）
	 */
	@SubapplicationScope
	public String schKashira00013;
	/**
	 * 一覧画面の絞込みキー（メールアドレス）
	 */
	@SubapplicationScope
	public String kyaMailAddressCond00013;
	/**
	 * 一覧画面の絞込みキー（会員番号）
	 */
	@SubapplicationScope
	public String kyaKaiinNo00013;
	/**
	 * 一覧画面の検索タイプ名称
	 */
	@SubapplicationScope
	public String searchTypeName00013;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 初期化フラグ（画面が呼ばれたときtrue）
	 */
	@PageScope
	public boolean initFlg;

	/**
	 * 所属店舗コード（検索用）
	 */
	@PageScope
	public Integer schKokyakuOfficeCd;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00013;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00013;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00013;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00013;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00013;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg00013;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg00013;

	/**
	 * 全店以外所属フラグ
	 */
	@SubapplicationScope
	public Boolean affiliationNotAllOffice;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00013Logic hmma00013Logic;
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;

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

		//初期値
		if (initFlg) {

			pageNum00013 = 1;
			this.sortType00013 = HmConst.SORT_KYANAME_ASC;

        	kyaNameCond00013 = null;
        	kyaAddressCond00013 = null;
        	schKashira00013 = null;
        	kyaMailAddressCond00013 = null;
        	kyaKaiinNo00013 = null;
        	searchTypeName00013 = null;
		}

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma00013Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit00013Items){
			this.pageLimit00013Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		if(GrStr.isBlank(this.sortType00013)){
			//デフォルトソートは顧客名の昇順
			this.sortType00013 = HmConst.SORT_KYANAME_ASC;
		}
		if(GrStr.isBlank(this.searchTypeName00013)){
			this.searchTypeName00013 = "通常検索結果をさらに絞り込む";
		}
		if(null == this.kokyakuItems){
			//検索
			this.kokyakuSerch(false);
		}

		//レイアウト情報設定
		//this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00013 == null ? 0 : this.page00013;
		this.clkPrevFlg = this.clkPrevFlg00013 == null ? false : this.clkPrevFlg00013;
		this.clkNextFlg = this.clkNextFlg00013 == null ? false : this.clkNextFlg00013;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg00013 == null ? false : this.clkPrevBlockFlg00013;
		this.clkNextBlockFlg = this.clkNextBlockFlg00013 == null ? false : this.clkNextBlockFlg00013;
		this.clkLastFlg = this.clkLastFlg00013 == null ? false : this.clkLastFlg00013;
		this.lastPageNum = this.lastPageNum00013 == null ? 0 : this.lastPageNum00013;

		this.page00013 = null;
		this.clkPrevFlg00013 = null;
		this.clkNextFlg00013 = null;
		this.clkPrevBlockFlg00013 = null;
		this.clkNextBlockFlg00013 = null;
		this.clkLastFlg00013 = null;
		this.lastPageNum00013 = null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {

		//検索タイプ名称
		this.searchTypeName00013 = "通常検索結果をさらに絞り込む";

		//検索キー、絞込みキーの解除
		this.schKashira00013 = null;	//検索キー（頭文字）

		//データ検索
		this.kokyakuSerch(true);

		return null;
	}

	/**
	 * 絞込みボタン処理
	 */
	public Class<?> doSerchByMultiple() {

		// データ検索
		this.kokyakuSerch( true );

		return null;
	}

	/**
	 * 顧客名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doKyaNameSort() {

		// データ検索
		this.sortType00013 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType00013 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.kokyakuSerch( true );

		return null;
	}

	/**
	 * 住所ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doKyaAddressSort() {

		// データ検索
		this.sortType00013 = true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType00013 ) ? HmConst.SORT_KYA_ADDRESS_DESC : HmConst.SORT_KYA_ADDRESS_ASC;

		this.kokyakuSerch( true );

		return null;
	}

	/**
	 * 会員番号（昇順・降順）ボタン処理
	 */
	public Class<?> doKyaKaiinNoSort() {

		// データ検索
		this.sortType00013 = true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType00013 ) ? HmConst.SORT_KYA_KAIIN_NO_DESC : HmConst.SORT_KYA_KAIIN_NO_ASC;

		this.kokyakuSerch( true );

		return null;
	}

	/**
	 * Live Members 登録の有無 ソートボタン処理
	 * @return
	 */
	public Class<Hmma00013Page> doLiveMembersSort() throws Exception {

		//データ検索
		this.sortType00013 = true == HmConst.SORT_KYA_LIVE_MEMBERS_ASC.equals( this.sortType00013 ) ? HmConst.SORT_KYA_LIVE_MEMBERS_DESC : HmConst.SORT_KYA_LIVE_MEMBERS_ASC;
		//検索タイプ分析
		this.kokyakuSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00013Items.get( this.pageLimit00013Index );

		if( null == this.pageLimit00013 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00013 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void kokyakuSerch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma00013Logic.selectGoodsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.kokyakuItems = this.hmma00013Logic.selectGoodsBySkey(this);

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getkokyakurowStyleClass() {

		String ret ="";

		//奇数行
		if((kokyakuIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00013 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00013;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00013;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00013 = pageLimit;
	}

	/**
	 * 顧客リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getkokyakuLink1Onclick() throws IOException{
		return "returnKokyaku('" + this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + "', '"
		+ this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaKaiinNo() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaPublicKaiinNo() + "')";
	}
	/**
	 * 顧客リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getkokyakuLink2Onclick() throws IOException{
		return "returnKokyaku('" + this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + "', '"
		+ this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaKaiinNo() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaPublicKaiinNo() + "')";
	}
	/**
	 * 顧客リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getkokyakuLink3Onclick() throws IOException{
		return "returnKokyaku('" + this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + "', '"
		+ this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaKaiinNo() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaPublicKaiinNo() + "')";
	}
	/**
	 * 顧客リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getkokyakuLink4Onclick() throws IOException{
		return "returnKokyaku('" + this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + "', '"
		+ this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaKaiinNo() + "', '" + this.kokyakuItems.get(this.kokyakuIndex).getKyaPublicKaiinNo() + "')";
	}

	/**
	 * 顧客名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getkyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getkyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 住所ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getkyaAddressSortAscStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 住所ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getkyaAddressSortDescStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_DESC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員番号ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getkyaKaiinNoSortAscStyle(){

		return true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員番号ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getkyaKaiinNoSortDescStyle(){

		return true == HmConst.SORT_KYA_KAIIN_NO_DESC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * Live Members 登録の有無 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLiveMembersSortAscStyle(){

		return true == HmConst.SORT_KYA_LIVE_MEMBERS_ASC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * Live Members 登録の有無 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLiveMembersSortDescStyle(){

		return true == HmConst.SORT_KYA_LIVE_MEMBERS_DESC.equals( this.sortType00013 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage000('00013','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage000('00013','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00013Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		//return 	"linkPage('" + this.pageLimit00013Index + "');";
		return 	"linkSubmit('hmma00013Form:pageLimit00013Items:" + this.pageLimit00013Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00013Items.get( this.pageLimit00013Index );

		this.pageLimit00013 = formListDto.getValue();

		//再検索
		this.kokyakuSerch(true);

		return null;
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isKyaNameEmpty() {
		if (GrStr.isBlank(this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 個人か否か
	 * @return
	 */
	public boolean isKojin() {
		if (HmConst.KYA_KBN_KOJIN.equals(this.kokyakuItems.get(this.kokyakuIndex).getKyaKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * live members の登録有無
	 * @return
	 */
	public boolean isLiveMembers() {
		if( GrStr.isBlank( this.kokyakuItems.get( this.kokyakuIndex ).getKyaPass() ) == false ) {
			return true;
		} else {
			return false;
		}
	}
}

