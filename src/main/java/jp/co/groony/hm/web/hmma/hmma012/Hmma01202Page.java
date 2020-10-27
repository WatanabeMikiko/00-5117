/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma012;



import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GyousyaSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * 業者一覧画面
 * @author ikemoto
 *
 */
public class Hmma01202Page extends Hmma012Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 業者名検索GySyaMei
	 */
	public final int SEARCH_SYA_MAI = 1;
	/**
	 * 複数条件検索Multiple
	 */
	public final int SEARCH_MULTIPLE = 2;
	/**
	 * 頭文字検索一覧取得処理KashiraMoji
	 */
	public final int SEARCH_KASHIRA_MOJI = 3;
	/**
	 * 基本検索名(全業者)
	 */
	public final String SEARCH_NAME_ALL = "全業者";
	/**
	 * 基本検索名(業者名)
	 */
	public final String SEARCH_NAME_SYA_MAI = "業者名";
	/**
	 * 基本検索名(頭文字)
	 */
	public final String SEARCH_NAME_KASHIRA_MOJI = "五十音";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件項目（都道府県リスト）
	 */
	@PageScope
	public List<FormListDto> gyAddCdCondItems;
	/**
	 * 検索条件項目（業者用業種リスト）
	 */
	@PageScope
	public List<FormListDto> gyGyousyuCdCondItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 業者一覧のIndex
	 */
	public int gyousyaIndex;
	/**
	 * 業者一覧
	 */
	@PageScope
	public List<GyousyaDto> gyousyaItems;
	/**
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 一覧表示項目(業者名)
	 */
	@PageScope
	public String gySyaMei;
	/**
	 * 一覧表示項目(業者住所)
	 */
	@PageScope
	public String gyAddress;
	/**
	 * 一覧表示項目(業者電話番号)
	 */
	@PageScope
	public String gyTel;
	/**
	 * 一覧表示項目(業者メールアドレス)
	 */
	@SubapplicationScope
	public String gyMailAddress;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01202Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧項目（業者コード）
	 */
	@SubapplicationScope
	public String gyousyaCd;

	/**
	 * 業者TBL 検索キー
	 */
	@PageScope
	public GyousyaSKey skey;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01202;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01202;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01202;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01202;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01202;


	/**
	 * 顧客(システム利用者)一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01202;

	/**
	 * 顧客(システム利用者)一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01202;

	/**
	 * DM差出人一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01202;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01202Index;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01200Logic hmma01200Logic;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma012_hmma01202";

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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit01202Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		//都道府県リストを取得
		this.gyAddCdCondItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//業種リストの取得
		this.gyGyousyuCdCondItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GY_GYOUSYU_CD);

		//業者TBL 検索キー初期化
		this.skey = new GyousyaSKey();

		//初期検索
		if(GrStr.isBlank(this.sortType01202)){
			//デフォルトソート担当営業者名の昇順
			this.sortType01202 = HmConst.SORT_GY_SYAMEI_ASC;
			//基本検索項目(全業者)
			this.kihonSerchName = this.SEARCH_NAME_ALL;
			//複数検索
			this.doSerchByMultiple();
		}else{
			//リンクによるページ表示
			this.sortSearchType(false);
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority(PAGE_ID);

		return null;
	}

	/**
	 * 業者名検索ボタン処理
	 */
	public Class doSerchByGySyaMei() {

		// データ検索
		this.serchByGySyaMei( true );

		return null;
	}


	/**
	 * 業者名 頭文字検索ボタン処理(あ行)
	 */
	public Class doSerchByKashiraMojiA() {

		//検索頭文字セット
		this.kashiraMoji = "[あいうえお]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(か行)
	 */
	public Class doSerchByKashiraMojiKa() {

		//検索頭文字セット
		this.kashiraMoji = "[かきくけこがぎぐげご]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(さ行)
	 */
	public Class doSerchByKashiraMojiSa() {

		//検索頭文字セット
		this.kashiraMoji = "[さしすせそざじずぜぞ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(た行)
	 */
	public Class doSerchByKashiraMojiTa() {

		//検索頭文字セット
		this.kashiraMoji = "[たちつてとだぢづでど]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(な行)
	 */
	public Class doSerchByKashiraMojiNa() {

		//検索頭文字セット
		this.kashiraMoji = "[なにぬねの]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(は行)
	 */
	public Class doSerchByKashiraMojiHa() {

		//検索頭文字セット
		this.kashiraMoji = "[はひふへほばびぶべぼぱぴぷぺぽ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(ま行)
	 */
	public Class doSerchByKashiraMojiMa() {

		//検索頭文字セット
		this.kashiraMoji = "[まみむめも]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(や行)
	 */
	public Class doSerchByKashiraMojiYa() {

		//検索頭文字セット
		this.kashiraMoji = "[やゆよ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(ら行)
	 */
	public Class doSerchByKashiraMojiRa() {

		//検索頭文字セット
		this.kashiraMoji = "[らりるれろ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 業者名 頭文字検索ボタン処理(わ行)
	 */
	public Class doSerchByKashiraMojiWa() {

		//検索頭文字セット
		this.kashiraMoji = "[わをん]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 複数条件による検索ボタン処理（絞込）
	 */
	public Class doSerchByMultiple() {

		if( !this.SEARCH_NAME_SYA_MAI.equals(this.kihonSerchName) ){
			//業者名検索実行無く絞込した場合、業種名検索解除
			this.gySyaMeiCond = null;
		}else{
			//業者名nullの場合に全業者検索
			if(GrStr.isBlank(this.gySyaMeiCond))this.kihonSerchName = this.SEARCH_NAME_ALL;
		}
		// データ検索
		this.serchByMultiple( true );

		return null;
	}

	/**
	 * 業者名検索一覧取得処理
	 * @return
	 */
	protected void serchByGySyaMei( final boolean initPageFlg ){

		//検索タイプセット
		this.searchType = this.SEARCH_SYA_MAI;

		//基本検索項目
		if(GrStr.isBlank(this.gySyaMeiCond)){
			//業者名nullの場合に全業者検索セット
			this.kihonSerchName = this.SEARCH_NAME_ALL;;
		}else{
			//業者名検索セット
			this.kihonSerchName = this.SEARCH_NAME_SYA_MAI;
		}

		//頭文字検索解除
		this.kashiraMoji = null;
		//絞込検索解除（都道府県コード）
		this.gyAddCdCond = null;
		//絞込検索解除（業種コード）
		this.gyGyousyuCdCond = null;

		//検索一覧取得
		this.serch(initPageFlg);
	}

	/**
	 * 頭文字検索一覧取得処理
	 * @return
	 */
	protected void serchByKashiraMoji( final boolean initPageFlg){

		//検索タイプセット
		this.searchType = this.SEARCH_KASHIRA_MOJI;

		//業者名検索解除
		this.gySyaMeiCond = null;
		//絞込検索解除（都道府県コード）
		this.gyAddCdCond = null;
		//絞込検索解除（業種コード）
		this.gyGyousyuCdCond = null;

		//検索一覧取得
		this.serch(initPageFlg);
	}


	/**
	 * 複数条件検索一覧取得処理
	 * @return
	 */
	protected void serchByMultiple( final boolean initPageFlg ){

		//検索タイプセット
		this.searchType = this.SEARCH_MULTIPLE;
		//検索一覧取得
		this.serch(initPageFlg);
	}


	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	protected void serch( final boolean initPageFlg ){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		//顧客TBL 検索キー
		//業者名セット
		skey.setSchGySyamei(this.gySyaMeiCond);
		//頭文字セット
		this.skey.setSchGyKashira(this.kashiraMoji);
		//絞込条件（都道府県コード）セット
		this.skey.setSchGyAddCd(this.gyAddCdCond);
		//絞込条件（業種コード）セット
		this.skey.setSchGyGyousyuCd(this.gyGyousyuCdCond);
		//絞込条件（住所）セット
		this.skey.setSchAddress(this.gyAddressCond);

		// 全件数取得
		this.allDataCnt =
			this.hmma01200Logic.cntBySkey(skey);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.gyousyaItems =
			this.hmma01200Logic.selectBySkey(
					skey,
					this.sortType01202,
					this.dispCntFrom-1,
					this.dispCntTo-this.dispCntFrom+1);

	}


	/**
	 * 業者名ソートボタン処理
	 * @return
	 */
	public Class doGySyaMeiSort() {

		// データ検索
		this.sortType01202 = true == HmConst.SORT_GY_SYAMEI_ASC.equals( this.sortType01202 ) ? HmConst.SORT_GY_SYAMEI_DESC : HmConst.SORT_GY_SYAMEI_ASC;
		this.serch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 住所ソートボタン処理
	 * @return
	 */
	public Class doGyAddressSort() {

		// データ検索
		this.sortType01202 = true == HmConst.SORT_GY_ADDRESS_ASC.equals( this.sortType01202 ) ? HmConst.SORT_GY_ADDRESS_DESC : HmConst.SORT_GY_ADDRESS_ASC;
		this.serch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 業者名ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getdoGySyaMeiSortAscStyle(){

		return true == HmConst.SORT_GY_SYAMEI_ASC.equals( this.sortType01202 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 業者名ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getdoGySyaMeiSortDescStyle(){

		return true == HmConst.SORT_GY_SYAMEI_DESC.equals( this.sortType01202 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 住所ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getdoGyAddressSortAscStyle(){

		return true == HmConst.SORT_GY_ADDRESS_ASC.equals( this.sortType01202 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 住所ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getdoGyAddressSortDescStyle(){

		return true == HmConst.SORT_GY_ADDRESS_DESC.equals( this.sortType01202 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 業者名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doGySyaMeiSortAsc() throws Exception {

		//データ検索
		this.sortType01202 = HmConst.SORT_GY_SYAMEI_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 業者名ソートボタン▼処理
	 * @return
	 */
	public Class doGySyaMeiSortDesc() throws Exception {

		//データ検索
		this.sortType01202 = HmConst.SORT_GY_SYAMEI_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 業者住所ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doGyAddressSortAsc()  throws Exception {

		//データ検索
		this.sortType01202 = HmConst.SORT_GY_ADDRESS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 業者住所ソートボタン▼処理
	 * @return
	 */
	public Class doGyAddressSortDesc() throws Exception {

		//データ検索
		this.sortType01202 = HmConst.SORT_GY_ADDRESS_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 検索タイプ分析(ソート・ページ遷移・削除)
	 *
	 */
	protected void sortSearchType( final boolean initPageFlg ) throws Exception {

		switch (this.searchType) {// searchTypeの値によって検索タイプを分岐します

		case 1:
			//業者名検索
			this.serchByGySyaMei( initPageFlg );

			break;

		case 2:
			//複数条件検索
			this.serchByMultiple( initPageFlg );

			break;

		case 3:
			//頭文字検索
			this.serchByKashiraMoji( initPageFlg );

			break;

		default:
			//ソートタイプ初期化
			this.sortType01202 = null;
			//初期表示
			this.initialize();

			break;
		}


	}



	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01202Page.class;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01202Items.get( this.pageLimit01202Index );

		if( null == this.pageLimit01202 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01202 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01202Form:pageLimit01202Items:" + this.pageLimit01202Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01202Items.get( this.pageLimit01202Index );

		this.pageLimit01202 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01202 == null ? 0 : this.page01202;
		this.clkPrevFlg = this.clkPrevFlg01202 == null ? false : this.clkPrevFlg01202;
		this.clkNextFlg = this.clkNextFlg01202 == null ? false : this.clkNextFlg01202;
		this.clkLastFlg = this.clkLastFlg01202 == null ? false : this.clkLastFlg01202;
		this.lastPageNum = this.lastPageNum01202 == null ? 0 : this.lastPageNum01202;

		this.page01202 = null;
		this.clkPrevFlg01202 = null;
		this.clkNextFlg01202 = null;
		this.clkLastFlg01202 = null;
		this.lastPageNum01202 = null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage012('01202','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage012('01202','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01202 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01202;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01202;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01202 = pageLimit;
	}
	/**
	 * 業者名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGySyaMeiSortAscDisabled(){

		if(HmConst.SORT_GY_SYAMEI_ASC.equals(this.sortType01202)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 業者名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGySyaMeiSortDescDisabled(){

		if(HmConst.SORT_GY_SYAMEI_DESC.equals(this.sortType01202)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 業者住所ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGyAddressSortAscDisabled(){

		if(HmConst.SORT_GY_ADDRESS_ASC.equals(this.sortType01202)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 業者住所ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGyAddressSortDescDisabled(){

		if(HmConst.SORT_GY_ADDRESS_DESC.equals(this.sortType01202)){
			return true;
		}else{
			return false;
		}
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGyousyarowStyleClass() {
		return (gyousyaIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
