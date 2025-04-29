/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.faces.internal.FacesMessageUtil;
import javax.transaction.UserTransaction;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanySKey;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

/**
 * 顧客一覧画面(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00100Page extends Hmmn001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 社名検索CoSyaMei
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
	public final String SEARCH_NAME_ALL = "全会社";
	/**
	 * 基本検索名(会社名)
	 */
	public final String SEARCH_NAME_SYA_MAI = "会社名";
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
	public List<FormListDto> coAddCdCondItems;
	/**
	 * 検索条件項目（業種リスト）
	 */
	@PageScope
	public List<FormListDto> coGyousyuCdCondItems;
	/**
	 * 検索条件項目（担当者リスト）
	 */
	@PageScope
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
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 一覧項目（会社コード）
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * 一覧表示項目(社名)
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * 一覧表示項目(会社住所)
	 */
	@PageScope
	public String coAddress;
	/**
	 * 一覧表示項目(会社電話番号)
	 */
	@PageScope
	public String coTel;
	/**
	 * 一覧表示項目(会社担当営業役名)
	 */
	@PageScope
	public String coTanYakuMei;
	/**
	 * 一覧表示項目(会社担当営業)
	 */
	@PageScope
	public String coTaName;
	/**
	 * 一覧表示項目（契約区分名）
	 */
	@PageScope
	public String coKeiyakuKbnName;
	/**
	 * 一覧表示項目（備考）
	 */
	public String coBikou;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00100Items;
	/**
	 * 更新日付
	 */
	@PageScope
	public Timestamp timestamp;

	/**
	 * 最終ログイン日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp loginDate;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アプリ利用会社TBL 検索キー
	 */
	@PageScope
	public CompanySKey skey;
	/**
	 * 削除カウント
	 */
	@SubapplicationScope
	public Integer delCnt;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 項目表示フラグ
	 */
	@PageScope
	public boolean delDispFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmmn00100Logic hmmn00100Logic;

	/**
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {


		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit00100Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		if( true == GrStr.isBlank( this.pageLimit00100 ) ) {
			this.pageLimit00100 = "100";
		}
		//都道府県リストを取得
		this.coAddCdCondItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//業種リストの取得
		this.coGyousyuCdCondItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GYOUSYU_CD);
		//担当者リストの取得
		this.coTaEigyouCdCondItems =
			this.hmTantouEigyouLogic.getTaEigyouList(null);

		//システム利用会社TBL 検索キー初期化
		this.skey = new CompanySKey();

		//初期検索
		if(GrStr.isBlank(this.sortType00100)){
			//デフォルトソート担当営業者名の昇順
			// 09/12/23 ootsubo 会社コードの降順に変更。
			// 個人的に見やすいから。逆に見づらいと言う方がいたら言って下さい。
//			this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
			this.sortType00100 = HmConst.SORT_COMPANYCD_DESC;

			//基本検索項目(全業者)
			this.kihonSerchName = this.SEARCH_NAME_ALL;
			//複数条件による検索ボタン処理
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
	public Class<?> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 社名検索ボタン処理
	 */
	public Class<?> doSerchByCoSyaMei() {
		// データ検索
		this.serchByCoSyaMei( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(あ行)
	 */
	public Class<?> doSerchByKashiraMojiA() {

		//検索頭文字セット
		this.kashiraMoji = "[あいうえお]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(か行)
	 */
	public Class<?> doSerchByKashiraMojiKa() {

		//検索頭文字セット
		this.kashiraMoji = "[かきくけこがぎぐげご]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(さ行)
	 */
	public Class<?> doSerchByKashiraMojiSa() {

		//検索頭文字セット
		this.kashiraMoji = "[さしすせそざじずぜぞ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(た行)
	 */
	public Class<?> doSerchByKashiraMojiTa() {

		//検索頭文字セット
		this.kashiraMoji = "[たちつてとだぢづでど]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(な行)
	 */
	public Class<?> doSerchByKashiraMojiNa() {

		//検索頭文字セット
		this.kashiraMoji = "[なにぬねの]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(は行)
	 */
	public Class<?> doSerchByKashiraMojiHa() {

		//検索頭文字セット
		this.kashiraMoji = "[はひふへほばびぶべぼぱぴぷぺぽ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(ま行)
	 */
	public Class<?> doSerchByKashiraMojiMa() {

		//検索頭文字セット
		this.kashiraMoji = "[まみむめも]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(や行)
	 */
	public Class<?> doSerchByKashiraMojiYa() {

		//検索頭文字セット
		this.kashiraMoji = "[やゆよ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(ら行)
	 */
	public Class<?> doSerchByKashiraMojiRa() {

		//検索頭文字セット
		this.kashiraMoji = "[らりるれろ]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 会社名 頭文字検索ボタン処理(わ行)
	 */
	public Class<?> doSerchByKashiraMojiWa() {

		//検索頭文字セット
		this.kashiraMoji = "[わをん]";
		//基本検索項目
		this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		// 頭文字昇順
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		// データ検索
		this.serchByKashiraMoji( true );

		return null;
	}

	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {

		if( !this.SEARCH_NAME_SYA_MAI.equals(this.kihonSerchName) ){
			//会社名検索実行無く絞込した場合、会社名検索解除
			this.coSyaMeiCond = null;
		}else{
			//会社名nullの場合に全会社検索
			if(GrStr.isBlank(this.coSyaMeiCond))this.kihonSerchName = this.SEARCH_NAME_ALL;
		}
		// データ検索
		this.serchByMultiple( true );

		return null;
	}

	/**
	 * 会社名検索一覧取得処理
	 * @return
	 */
	private void serchByCoSyaMei( final boolean initPageFlg ){

		//検索タイプセット
		this.searchType = this.SEARCH_SYA_MAI;

		//基本検索項目
		if(GrStr.isBlank(this.coSyaMeiCond)){
			//会社名nullの場合に全会社検索セット
			this.kihonSerchName = this.SEARCH_NAME_ALL;;
		}else{
			//会社名検索セット
			this.kihonSerchName = this.SEARCH_NAME_SYA_MAI;
		}

		//頭文字検索解除
		this.kashiraMoji = null;
		//複数条件検索（絞込）解除
		this.hmmn00100Logic.newSerchMultiple(this);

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

		//会社名検索解除
		this.coSyaMeiCond = null;
		//複数条件検索（絞込）解除
		this.hmmn00100Logic.newSerchMultiple(this);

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

		if( null == this.skey )this.skey = new CompanySKey();

		//顧客TBL 検索キー
		//会社名セット
		this.skey.setSchCoSyaMei(this.coSyaMeiCond);
		//頭文字セット
		this.skey.setSchCoKashira(this.kashiraMoji);
		//絞込条件（都道府県コード）セット
		this.skey.setSchCoAddCd(this.coAddCdCond);
		//絞込条件（業種コード）セット
		this.skey.setSchCoGyousyuCd(this.coGyousyuCdCond);
		//絞込条件（担当営業コード）セット
		this.skey.setSchCoTaEigyouCd(this.coTaEigyouCdCond);
		//契約区分セット
		this.hmmn00100Logic.setKhKbnCondition(this);

		// 全件数取得
		this.allDataCnt =
			this.hmmn00100Logic.cntBySkey(skey);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.companyItems =
			this.hmmn00100Logic.selectBySkey(
					skey,
					this.sortType00100,
					this.dispCntFrom-1,
					this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * 会社コードソートボタン▲（昇順）処理
	 * @return
	 */
	public Class<?> doCompanyCdSortAsc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_COMPANYCD_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 会社コードソートボタン▼処理
	 * @return
	 */
	public Class<?> doCompanyCdSortDesc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_COMPANYCD_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class<?> doCoSyaMeiSortAsc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 社名ソートボタン▼処理
	 * @return
	 */
	public Class<?> doCoSyaMeiSortDesc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_CO_SYAMEI_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 会社住所ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class<?> doCoAddressSortAsc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_CO_ADDRESS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会社住所ソートボタン▼処理
	 * @return
	 */
	public Class<?> doCoAddressSortDesc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_CO_ADDRESS_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会社担当営業名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class<?> doCoTaNameSortAsc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_TA_NAME_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会社担当営業名ソートボタン▼処理
	 * @return
	 */
	public Class<?> doCoTaNameSortDesc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_TA_NAME_DESC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 更新日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class<?> doTimestampSortAsc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_COMPANY_TIMESTAMP_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 更新日付ソートボタン▼処理
	 * @return
	 */
	public Class<?> doTimestampSortDesc() {

		//データ検索
		this.sortType00100 = HmConst.SORT_COMPANY_TIMESTAMP_DESC;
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
			//社名検索
			this.serchByCoSyaMei( initPageFlg );

			break;

		case 2:
			//複数条件検索
			this.serchByMultiple( initPageFlg );

			break;

		case 3:
			//頭文字検索
			this.serchByKashiraMoji( initPageFlg );

			break;
		}


	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_001)
	public Class<?> doHmmn00101() {

		//一覧画面に遷移
		return Hmmn00101Page.class;
	}


	/**
	 * 削除ボタン処理
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doDelete()throws Exception {

		//店舗毎に削除対象の会社のレコードを削除
		this.hmmn00100Logic.deleteCompanyOfficeRec(this, this.companyItems);

		//会社ごとのパーティションテーブルを削除
		this.hmmn00100Logic.deleteCompanyPartTables(this.companyItems);

		//データ削除
		this.delCnt = this.hmmn00100Logic.deleteCompany(this.companyItems);
//		List<Object> olist = new ArrayList<Object>();
//		olist.add(cnt);
//		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
//		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
//		//検索タイプ分析(検索条件とソート維持)
//		this.sortSearchType(true);

		return Hmmn00100Page.class;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00100 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00100;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00100;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00100 = pageLimit;
	}


	/**
	 * 会社コードソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCompanyCdSortAscDisabled(){

		if(HmConst.SORT_COMPANYCD_ASC.equals(this.sortType00100)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 会社コードソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCompanyCdSortDescDisabled(){

		if(HmConst.SORT_COMPANYCD_DESC.equals(this.sortType00100)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortAscDisabled(){

		if(HmConst.SORT_CO_SYAMEI_ASC.equals(this.sortType00100)){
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

		if(HmConst.SORT_CO_SYAMEI_DESC.equals(this.sortType00100)){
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

		if(HmConst.SORT_CO_ADDRESS_ASC.equals(this.sortType00100)){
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

		if(HmConst.SORT_CO_ADDRESS_DESC.equals(this.sortType00100)){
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

		if(HmConst.SORT_TA_NAME_ASC.equals(this.sortType00100)){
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

		if(HmConst.SORT_TA_NAME_DESC.equals(this.sortType00100)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 更新日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoTimestampSortAscDisabled(){

		if(HmConst.SORT_COMPANY_TIMESTAMP_ASC.equals(this.sortType00100)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 更新日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoTimestampSortDescDisabled(){

		if(HmConst.SORT_COMPANY_TIMESTAMP_DESC.equals(this.sortType00100)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCompanyrowStyleClass() {
		return (companyIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}


	/**
     * ダイナミックプロパティdelflg
     * @return
     */
    public boolean getDelflgDisabled() {

    	if(this.delDispFlg){
    		 return false;
    	}else{
    		 return true;
    	}

    }

    /**
     * 顧客全文検索データ作成ボタン制御
     * @return　起動待ro起動中はボタン使用不可
     */
	public boolean getDoMakeLuceneDataDisabled(){

		//初期状態（バッチ起動待ち）
		boolean init = true;
		//起動中
		boolean boot = true;

		if( init || boot ){
			return true;
		}else{
			return false;
		}

	}

	/**
	 * ログインユーザがメンテナンスかどうかの判断
	 */
	public boolean isMainte() {

		return HmConst.TANTOU_ROLE_KBN_MAINTE.equals( this.tantouEigyouDto.getTaRole());
	}

}
