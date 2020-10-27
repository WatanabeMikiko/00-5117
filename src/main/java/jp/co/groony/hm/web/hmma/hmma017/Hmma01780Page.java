/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuKanriGroupSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 顧客グループ一覧
 * @author kakuta
 *
 */
public class Hmma01780Page extends Hmma017Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01780";
	/**
	 * 検索(全件)
	 */
	public final String SEARCH_ALL = "全件";
	/**
	 * 検索(顧客グループ名)
	 */
	public final String SEARCH_NAME = "あいまい";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01780Logic hmma01780Logic;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;


	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01780Index;


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01780;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01780;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01780;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01780;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01780;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 顧客情報編集権限フラグ
	 */
	@PageScope
	public boolean authKokyakuEdit;

/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客グループ一覧リストインデックス
	 */
	public int kokyakuKanriGroupIndex;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer dspOrder;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 顧客グループコード
	 */
	@PageScope
	public Integer kokyakuGroupCode;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean checkFlag;

	/**
	 * 顧客グループ項目の編集有効（ECサイトの契約）
	 */
	@PageScope
	public boolean itemAble;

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

		// １ページのデータ件数リストの設定
		this.pageLimit01780Items =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_LISTNUM_CD );

		//初期検索時の条件
		if(GrStr.isBlank(this.serchType)){
			//顧客名nullの場合に全件検索セット
			this.serchType = this.SEARCH_ALL;
		}

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01780 ) ) {
			// デフォルトソートは表示順序の昇順
			this.sortType01780 = HmConst.SORT_KOKYAKU_GROUP_DISPORDER_ASC;
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01780Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		this.listSelected = true;

		//顧客グループ項目の編集権限（とりあえずはFEJのみで利用可、最終的には全ての会社で使う
		this.itemAble = this.hmma01780Logic.isItemAble(this.hansokuUserDto.getCompanyCd());

		//顧客一覧での顧客グループ項目検索の条件をクリア
    	schKokyakuKanriGroupDtoItems = null;
    	schKokyakuGroupItemDtoItems = null;
    	schKokyakuGroupItemOptionDtoItems = null;
    	schNoticeKgiItemCd = null;
    	schKgiNoticeFlg = false;
        schKokyakuGroupCode = null;

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//権限設定
		this.setAuthority();

		// 顧客管理グループデータ検索
		if( true == this.listSelected ) {
			this.searchKokyakuKanriGroup(false);
		}
		this.listSelected = false;

		this.authKokyakuEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 顧客グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchKokyakuKanriGroup( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		if(this.SEARCH_ALL.equals(this.serchType)) {

			// 全件数取得
			this.allDataCnt =
				this.hmma01780Logic.selectKokyakuGroupCnt( this.hansokuUserDto.getCompanyCd() );

			// ページ遷移情報を設定
			this.setPageMoveInfo( initPageFlg );

			// メールデータ一覧の取得（ページ単位）
			this.kokyakuKanriGroupItems =
				this.hmma01780Logic.selectKokyakuKanriGroup(this, this.hansokuUserDto.getCompanyCd());

		} else if(this.SEARCH_NAME.equals(this.serchType)) {

			KokyakuKanriGroupSKey skey = new KokyakuKanriGroupSKey();

			skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd());
			skey.setSchKokyakuGroupName(this.kokyakuGroupNameCond);

			// 全件数取得
			this.allDataCnt =
				this.hmma01780Logic.cntBySkey(skey);

			// ページ遷移情報を設定
			this.setPageMoveInfo( initPageFlg );

			// 顧客一覧の取得（ページ単位）
			this.kokyakuKanriGroupItems =
				this.hmma01780Logic.selectBySkey(this, skey);
		}

	}

	/**
	 * 顧客グループ削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doDelete() {

		int cnt = 0;

		if( null == this.kokyakuKanriGroupItems.get( kokyakuKanriGroupIndex ) ) {
			return null;
		}

		KokyakuKanriGroupDto kokyakuKanriGroupDto =
			this.kokyakuKanriGroupItems.get( kokyakuKanriGroupIndex );

		// 削除
		//cnt = this.hmma01780Logic.doDelete( kokyakuKanriGroupDto );
		cnt = this.hmma01780Logic.doDelete( kokyakuKanriGroupItems );


		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.searchKokyakuKanriGroup(true);

		return null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class doSerchBykokyakuGroupName() {
		// データ検索
		this.serchByKokyakuGroupName( true );

		return null;
	}

	/**
	 * 検索キーセット
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void serchByKokyakuGroupName( final boolean initPageFlg ){

		//基本検索項目
		if(GrStr.isBlank(this.kokyakuGroupNameCond)){
			//顧客名nullの場合に全件検索セット
			this.serchType = this.SEARCH_ALL;
		}else{
			//顧客名検索セット
			this.serchType = this.SEARCH_NAME;
		}

		//検索一覧取得
		this.searchKokyakuKanriGroup(initPageFlg);
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01780Form:pageLimit01780Items:" + this.pageLimit01780Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01780Items.get( this.pageLimit01780Index );

		this.pageLimit01780 = formListDto.getValue();

		//再検索
		this.searchKokyakuKanriGroup(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01780Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01780','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01780','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01780 == null ? 0 : this.page01780;
		this.clkPrevFlg = this.clkPrevFlg01780 == null ? false : this.clkPrevFlg01780;
		this.clkNextFlg = this.clkNextFlg01780 == null ? false : this.clkNextFlg01780;
		this.clkLastFlg = this.clkLastFlg01780 == null ? false : this.clkLastFlg01780;
		this.lastPageNum = this.lastPageNum01780 == null ? 0 : this.lastPageNum01780;

		this.page01780 = null;
		this.clkPrevFlg01780 = null;
		this.clkNextFlg01780 = null;
		this.clkLastFlg01780 = null;
		this.lastPageNum01780 = null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ編集
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_0178 + "," + TAKE_OVER_PROPERTIES_017)
	public Class doHmma01782() {

		if( null == this.kokyakuKanriGroupItems.get( kokyakuKanriGroupIndex ) ) {
			return null;
		}
		KokyakuKanriGroupDto kokyakuKanriGroupDto =
			this.kokyakuKanriGroupItems.get( kokyakuKanriGroupIndex );

		this.selKokyakuGroupCode = kokyakuKanriGroupDto.getKokyakuGroupCode();

		return Hmma01782Page.class;
	}

	/**
	 * 顧客グループ項目編集
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_0178 + "," + TAKE_OVER_PROPERTIES_017)
	public Class doHmma01791() {

		if( null == this.kokyakuKanriGroupItems.get( kokyakuKanriGroupIndex ) ) {
			return null;
		}
		KokyakuKanriGroupDto kokyakuKanriGroupDto =
			this.kokyakuKanriGroupItems.get( kokyakuKanriGroupIndex );

		this.selKokyakuGroupCode = kokyakuKanriGroupDto.getKokyakuGroupCode();

		return Hmma01791Page.class;
	}

/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * 表示順序ソートボタン処理
	 * @return
	 */
	public Class doDspOrderSort() {

		// データ検索
		this.sortType01780 = true == HmConst.SORT_KOKYAKU_GROUP_DISPORDER_ASC.equals( this.sortType01780 ) ? HmConst.SORT_KOKYAKU_GROUP_DISPORDER_DESC : HmConst.SORT_KOKYAKU_GROUP_DISPORDER_ASC;
		this.searchKokyakuKanriGroup( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 表示順序ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDspOrderSortAscStyle(){

		return true == HmConst.SORT_KOKYAKU_GROUP_DISPORDER_ASC.equals( this.sortType01780 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 表示順序ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDspOrderSortDescStyle(){

		return true == HmConst.SORT_KOKYAKU_GROUP_DISPORDER_DESC.equals( this.sortType01780 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 顧客グループ名称ソートボタン処理
	 * @return
	 */
	public Class doKokyakuGroupNameSort() {

		// データ検索
		this.sortType01780 = true == HmConst.SORT_KOKYAKU_GROUP_NAME_ASC.equals( this.sortType01780 ) ? HmConst.SORT_KOKYAKU_GROUP_NAME_DESC : HmConst.SORT_KOKYAKU_GROUP_NAME_ASC;
		this.searchKokyakuKanriGroup( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客グループ名称ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getKokyakuGroupNameSortAscStyle(){

		return true == HmConst.SORT_KOKYAKU_GROUP_NAME_ASC.equals( this.sortType01780 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客グループ名称ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getKokyakuGroupNameSortDescStyle(){

		return true == HmConst.SORT_KOKYAKU_GROUP_NAME_DESC.equals( this.sortType01780 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客グループコードソートボタン処理
	 * @return
	 */
	public Class doKokyakuGroupCodeSort() {

		// データ検索
		this.sortType01780 = true == HmConst.SORT_KOKYAKU_GROUP_CD_ASC.equals( this.sortType01780 ) ? HmConst.SORT_KOKYAKU_GROUP_CD_DESC : HmConst.SORT_KOKYAKU_GROUP_CD_ASC;
		this.searchKokyakuKanriGroup( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客グループコードソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getKokyakuGroupCodeSortAscStyle(){

		return true == HmConst.SORT_KOKYAKU_GROUP_CD_ASC.equals( this.sortType01780 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客グループコードソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getKokyakuGroupCodeSortDescStyle(){

		return true == HmConst.SORT_KOKYAKU_GROUP_CD_DESC.equals( this.sortType01780 ) ? "display:inline;" : "display:none;";
	}




	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getdoHmma01782LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01780Form:kokyakuKanriGroupItems:" + this.kokyakuKanriGroupIndex + ":doHmma01782');";
	}
	/**
	 * 項目編集ボタンオンクリックイベント
	 * @return
	 */
	public String getdoHmma01791LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01780Form:kokyakuKanriGroupItems:" + this.kokyakuKanriGroupIndex + ":doHmma01791');";
	}
	/**
	 * 項目削除ボタンオンクリックイベント
	 * @return
	 */
	public String getdoItemDeleteLinkOnclick() {
		return 	"itemDeleteConfirm('includeChildBody:hmma01780Form:kokyakuKanriGroupItems:" + this.kokyakuKanriGroupIndex + ":doItemDelete');";
	}
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ項目が登録されているか否か
	 */
	public boolean isRegItem() {

		if (kokyakuKanriGroupItems.get(kokyakuKanriGroupIndex).getItemRowCnt() > 0) {
    		return true;
		} else {
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKokyakuKanriGroupRowStyleClass() {
		return (this.kokyakuKanriGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客一覧ボタン 活性・不活性化
	 * オーバーライド
	 * @return
	 */
	public boolean getDoHmma01700Disabled() {

		return false;
	}


	/**
	 * 顧客グループを追加するボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01781Disabled() {

		return false;
	}

	/**
	 * 編集するボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01782Disabled() {

		return false;
	}

	/**
	 * 編集するボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01782LinkDisabled() {

		return false;
	}


	/**
	 * 削除するボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoDeleteDisabled() {

		return false;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01780Items.get( this.pageLimit01780Index );

		if( null == this.pageLimit01780 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01780 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ECサイトから登録された顧客の所属グループか否か
	 */
	public boolean isEcNewKokyakuAttacheFlg() {

		if (kokyakuKanriGroupItems.get(kokyakuKanriGroupIndex).isEcNewKokyakuAttacheFlg()) {
    		return true;
		} else {
			return false;
		}
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01780 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01780;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit01780;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01780 = pageLimit;
	}
}
