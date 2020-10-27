/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GyousyaSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 業者一覧画面
 * @author matuda
 *
 */
public class Hmmn00500Page extends Hmmn005Page {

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
	public List<FormListDto> pageLimit00500Items;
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
	/**
	 * 削除カウント
	 */
	@SubapplicationScope
	public Integer delCnt;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmn00500Logic hmmn00500Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit00500Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		//都道府県リストを取得
		this.gyAddCdCondItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//業種リストの取得
		this.gyGyousyuCdCondItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GY_GYOUSYU_CD);
		
		//業者TBL 検索キー初期化
		this.skey = new GyousyaSKey();
		
		//初期検索
		if(GrStr.isBlank(this.sortType00500)){
			//デフォルトソート担当営業者名の昇順
			this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
			//基本検索項目(全業者)
			this.kihonSerchName = this.SEARCH_NAME_ALL;
			//複数検索
			this.doSerchByMultiple();
		}else{
			//リンクによるページ表示
			this.sortSearchType(false);
		}
		//削除再描画の為削除メッセージ作成
		if( null != this.delCnt ){
			if( 9999 == this.delCnt ){
    			FacesMessageUtil.addInfoMessage("Wapp0001");
			}else{
				List<Object> olist = new ArrayList<Object>();
				olist.add(this.delCnt);
				FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
			}
		}
		
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();
		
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
		// 頭文字昇順
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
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
	private void serchByGySyaMei( final boolean initPageFlg ){
		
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
	private void serchByKashiraMoji( final boolean initPageFlg){
				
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
	private void serchByMultiple( final boolean initPageFlg ){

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
	private void serch( final boolean initPageFlg ){
		
		//業者TBL 検索キーNULL対応(ブラウザー戻るボタン対応)	
		if( null == this.skey )this.skey = new GyousyaSKey();
		//業者名セット
		this.skey.setSchGySyamei(this.gySyaMeiCond);
		//頭文字セット
		this.skey.setSchGyKashira(this.kashiraMoji);
		//絞込条件（都道府県コード）セット
		this.skey.setSchGyAddCd(this.gyAddCdCond);
		//絞込条件（業種コード）セット
		this.skey.setSchGyGyousyuCd(this.gyGyousyuCdCond);
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmn00500Logic.cntBySkey(skey);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.gyousyaItems = 
			this.hmmn00500Logic.selectBySkey(
					skey, 
					this.sortType00500, 
					this.dispCntFrom-1, 
					this.dispCntTo-this.dispCntFrom+1);
		
	}
	
	
	/**
	 * 業者名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doGySyaMeiSortAsc() {

		//データ検索
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	
	/**
	 * 業者名ソートボタン▼処理
	 * @return
	 */
	public Class doGySyaMeiSortDesc() {

		//データ検索
		this.sortType00500 = HmConst.SORT_GY_SYAMEI_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	
	/**
	 * 業者住所ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doGyAddressSortAsc() {

		//データ検索
		this.sortType00500 = HmConst.SORT_GY_ADDRESS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 業者住所ソートボタン▼処理
	 * @return
	 */
	public Class doGyAddressSortDesc() {

		//データ検索
		this.sortType00500 = HmConst.SORT_GY_ADDRESS_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	

	/**
	 * 検索タイプ分析(ソート・ページ遷移・削除)
	 *
	 */
	private void sortSearchType( final boolean initPageFlg ){
		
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
			this.sortType00500 = null;
			//初期表示
			this.initialize();
			
			break;
		}
		
		
	}
		
	/**
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_005)
	public Class doHmmn00501() {
		
		//一覧画面に遷移
		return Hmmn00501Page.class;
	}
	
	
	/**
	 * 削除ボタン処理
	 * @return
	@TakeOver(type=TakeOverType.NEVER)
	 */
	public Class doDelete()throws Exception {

		//データ削除
		this.delCnt = this.hmmn00500Logic.deleteCompany(this.gyousyaItems);
		
		//データ削除
//		int cnt = this.hmmn00500Logic.deleteCompany(this.gyousyaItems);
//		List<Object> olist = new ArrayList<Object>();
//		olist.add(cnt);
//		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		//検索タイプ分析(検索条件とソート維持)
		//this.sortSearchType(true);
		
		//initialize
		return Hmmn00500Page.class;
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00500 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00500;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit00500;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00500 = pageLimit;
	}
	/**
	 * 業者名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoGySyaMeiSortAscDisabled(){

		if(HmConst.SORT_GY_SYAMEI_ASC.equals(this.sortType00500)){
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

		if(HmConst.SORT_GY_SYAMEI_DESC.equals(this.sortType00500)){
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

		if(HmConst.SORT_GY_ADDRESS_ASC.equals(this.sortType00500)){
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

		if(HmConst.SORT_GY_ADDRESS_DESC.equals(this.sortType00500)){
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
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
}
