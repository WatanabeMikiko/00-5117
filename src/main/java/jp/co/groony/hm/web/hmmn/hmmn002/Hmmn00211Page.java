/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 利用会社参照画面
 * @author ootsubo
 *
 */
public class Hmmn00211Page extends Hmmn002Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 検索タイプ[社名検索]
	 */
	public final int SEARCH_SYA_MEI = 1;
	/**
	 * 検索タイプ[複数条件検索]
	 */
	public final int SEARCH_MULTIPLE = 2;
	/**
	 * 検索タイプ[頭文字検索一覧取得処理]
	 */
	public final int SEARCH_KASHIRA_MOJI = 3;
	/**
	 * 検索タイプ
	 */
	@SubapplicationScope
	public int searchType;
	
	/**
	 * 画面ロジック
	 */
	public Hmmn00211Logic hmmn00211Logic;
	/**
	 * 利用会社参照画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00211;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	public String KashiraMoji;
		
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 検索条件項目（状態）
	 */
	@SubapplicationScope
	public String coSyaMeiCond;

	/**
	 * 検索条件項目（契約済み店舗）
	 */
	@SubapplicationScope
	public boolean keiyakuCompany;

	/**
	 * 検索条件項目（試用期間店舗）
	 */
	@SubapplicationScope
	public boolean trialCompany;

	/**
	 * 検索条件項目（解約済み店舗）
	 */
	@SubapplicationScope
	public boolean kaiyakuCompany;
	
	/**
	 * 検索条件項目（Groony社内利用会社）
	 */
	@SubapplicationScope
	public boolean groonyCompany;

	/**
	 * 検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String coAddCdCond;

	/**
	 * 検索条件項目（都道府県リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> coAddCdCondItems;

	/**
	 * 検索条件項目（業種）
	 */
	@SubapplicationScope
	public String coGyousyuCdCond;

	/**
	 * 検索条件項目（業種リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> coGyousyuCdCondItems;

	/**
	 * 検索条件項目（担当営業コード）
	 */
	@SubapplicationScope
	public String coTaEigyouCdCond;

	/**
	 * 検索条件項目（担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> coTaEigyouCdCondItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 利用会社一覧のIndex
	 */
	public int companyIndex;

	/**
	 * 利用会社一覧
	 */
	@PageScope
	public List<CompanyDto> companyItems;
	
	/**
	 * 一覧表示項目(会社コード)
	 */
	public Integer companyCd;
	
	/**
	 * 一覧表示項目(社名)
	 */
	public String coSyaMei;

	/**
	 * 一覧表示項目(会社住所)
	 */
	public String coAddress;
	
	/**
	 * 一覧表示項目(会社住所 文字数制限)
	 */
	public String coAddressCut;

	/**
	 * 一覧表示項目(会社電話番号)
	 */
	public String coTel;

	/**
	 * 一覧表示項目(会社担当営業)
	 */
	public String coTaName;
	
	/**
	 * 参照された会社DTO
	 */
	@SubapplicationScope
	public CompanyDto companyRefDto;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		// 検索条件の取得 //
		// 都道府県リストを取得
		this.coAddCdCondItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		// 業種リストの取得
		this.coGyousyuCdCondItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GYOUSYU_CD);
		// 担当者リストの取得
		this.coTaEigyouCdCondItems = 
			this.hmTantouEigyouLogic.getTaEigyouList(null);
		
		// 参照した会社情報を初期化
		this.companyRefDto = null;
		
		// ソート順を必ず頭文字の昇順にするようセット
		if( true == GrStr.isBlank( this.sortType00211 ) ) {
			this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		}
		
		// ページ遷移後の検索
		this.searchTypeSelect();
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		// 不要なメッセージを消去
		this.clearMessages();
		
		return null;
	}
	
	/**
	 * ページ遷移後の検索
	 *
	 */
	private void searchTypeSelect() {
		
		if( this.searchType > 0 ) {
			
			switch (this.searchType) {
			
			// 社名検索
			case 1:
				this.companySerchByCoSyaMei( false );	
				break;

			// 複数条件検索
			case 2:
				this.companySerchByMultiple( false );
				break;

			// 頭文字検索
			case 3:
				this.companySerchByKashiraMoji( false );
				break;
			}
		}
	}
	
	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getPageBlockLimit(){
		
		//パラメータ取得
		Integer integerParam = 
			this.hmCommonLogic.getIntegerParam(
					null, 
					null, 
					"company.ref.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		//パラメータ取得
		Integer integerParam = 
			this.hmCommonLogic.getIntegerParam(
					null, 
					null, 
					"company.ref.page.limit");
		return integerParam.intValue();
	}
	
	/**
	 * 社名検索ボタン処理
	 */
	public Class doSerchByCoSyaMei() {

		// データ検索
		this.companySerchByCoSyaMei( true );
		
		return null;
	}
	
	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class doSerchByMultiple() {

		// データ検索
		this.companySerchByMultiple( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(あ行)
	 */
	public Class doSerchByKashiraMojiA() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[あいうえお]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
			
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(か行)
	 */
	public Class doSerchByKashiraMojiKa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[かきくけこがぎぐげご]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(さ行)
	 */
	public Class doSerchByKashiraMojiSa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[さしすせそざじずぜぞ]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(た行)
	 */
	public Class doSerchByKashiraMojiTa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[たちつてとだぢづでど]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(な行)
	 */
	public Class doSerchByKashiraMojiNa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[なにぬねの]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(は行)
	 */
	public Class doSerchByKashiraMojiHa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[はひふへほばびぶべぼぱぴぷぺぽ]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(ま行)
	 */
	public Class doSerchByKashiraMojiMa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[まみむめも]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(や行)
	 */
	public Class doSerchByKashiraMojiYa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[やゆよ]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(ら行)
	 */
	public Class doSerchByKashiraMojiRa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[らりるれろ]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 社名 頭文字検索ボタン処理(わ行)
	 */
	public Class doSerchByKashiraMojiWa() {

		// 検索対象頭文字セット
		this.KashiraMoji = "[わをん]";
		
		// 頭文字昇順
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		
		// データ検索
		this.companySerchByKashiraMoji( true );
		
		return null;
	}
	
	/**
	 * 会社名検索一覧取得処理
	 * @return
	 */
	private void companySerchByCoSyaMei( final boolean initPageFlg ){
		
		// 検索方法をメンバに保持
		this.searchType = SEARCH_SYA_MEI;
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmn00211Logic.selectCntByCoSyaMei(this);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 利用会社一覧の取得（ページ単位）
		this.companyItems = 
			this.hmmn00211Logic.selectByCoSyaMei(this);
	}
	
	/**
	 * 複数条件検索一覧取得処理
	 * @return
	 */
	private void companySerchByMultiple( final boolean initPageFlg ){

		// 検索方法をメンバに保持
		this.searchType = SEARCH_MULTIPLE;
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmn00211Logic.selectCntByMultiple(this);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		// 利用会社一覧の取得（ページ単位）
		this.companyItems = 
			this.hmmn00211Logic.selectByMultiple(this);
	}
	
	/**
	 * 頭文字検索一覧取得処理
	 * @param str：頭文字
	 * @return
	 */
	private void companySerchByKashiraMoji( final boolean initPageFlg ){

		// 検索方法をメンバに保持
		this.searchType = SEARCH_KASHIRA_MOJI;
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmn00211Logic.selectCntByKashiraMoji( this.KashiraMoji );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		// 利用会社一覧の取得（ページ単位）
		this.companyItems = 
			this.hmmn00211Logic.selectByKashiraMoji( this, this.KashiraMoji );
	}

	/**
	 * 親画面に渡すメンバを設定する
	 * @author Administrator
	 *
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="companyRefDto")
	public Class doSelectCompany() {
		
		CompanyDto companyDto = this.companyItems.get( this.companyIndex );
		
		if( null == companyDto ) return Hmmn00201Page.class;
		
		this.companyRefDto = companyDto;
		
		companyDto.setSelected(true);
		
		return null;
	}
	
	/**
	 * 検索タイプ分析(ソート・ページ遷移・削除)
	 *
	 */
	private void sortSearchType( final boolean initPageFlg ){
		
		switch (this.searchType) {// searchTypeの値によって検索タイプを分岐します

		case 1:
			//社名検索
			this.companySerchByCoSyaMei( initPageFlg );	
			
			break;

		case 2:
			//複数条件検索
			this.companySerchByMultiple( initPageFlg );
			
			break;

		case 3:
			//頭文字検索
			this.companySerchByKashiraMoji( initPageFlg );
			
			break;
		}
		
		
	}
	
	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortAsc() {

		//データ検索
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	
	/**
	 * 社名ソートボタン▼処理
	 * @return
	 */
	public Class doCoSyaMeiSortDesc() {

		//データ検索
		this.sortType00211 = HmConst.SORT_CO_SYAMEI_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	
	/**
	 * 会社住所ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoAddressSortAsc() {

		//データ検索
		this.sortType00211 = HmConst.SORT_CO_ADDRESS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 会社住所ソートボタン▼処理
	 * @return
	 */
	public Class doCoAddressSortDesc() {

		//データ検索
		this.sortType00211 = HmConst.SORT_CO_ADDRESS_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 会社担当営業名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoTaNameSortAsc() {

		//データ検索
		this.sortType00211 = HmConst.SORT_TA_NAME_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * 会社担当営業名ソートボタン▼処理
	 * @return
	 */
	public Class doCoTaNameSortDesc() {

		//データ検索
		this.sortType00211 = HmConst.SORT_TA_NAME_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getcompanyrowStyleClass() {
		
		CompanyDto companyDto = this.companyItems.get(companyIndex);
		
		if( null == companyDto ) return HmConst.CLASS_WHITE;
		
		if( companyDto.isSelected() ) {
			companyDto.setSelected(false);
			return HmConst.CLASS_SELECT;
		} else {
			companyDto.setSelected(false);
			return HmConst.CLASS_WHITE;
		}
	}
	
	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortAscDisabled(){

		if(HmConst.SORT_CO_SYAMEI_ASC.equals(this.sortType00211)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortDescDisabled(){

		if(HmConst.SORT_CO_SYAMEI_DESC.equals(this.sortType00211)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 会社住所ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoAddressSortAscDisabled(){

		if(HmConst.SORT_CO_ADDRESS_ASC.equals(this.sortType00211)){
			return true;
		}else{
			return false;
		}
	}
    
	/**
	 * 会社住所ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoAddressSortDescDisabled(){

		if(HmConst.SORT_CO_ADDRESS_DESC.equals(this.sortType00211)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 会社担当営業者名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoTaNameSortAscDisabled(){

		if(HmConst.SORT_TA_NAME_ASC.equals(this.sortType00211)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 会社担当営業者名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoTaNameSortDescDisabled(){

		if(HmConst.SORT_TA_NAME_DESC.equals(this.sortType00211)){
			return true;
		}else{
			return false;
		}
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00211 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00211;
	}
	
}
