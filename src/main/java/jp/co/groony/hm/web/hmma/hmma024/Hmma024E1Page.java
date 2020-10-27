package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PosSystemManageDto;

/**
 * 特定コースチケット売上分析画面
 * @author a.satou
 *
 */
public class Hmma024E1Page extends Hmma024Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E1Logic hmma024E1Logic;

	/**
	 * 店舗グループマッピング Dao
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * コースチケット名
	 */
	@SubapplicationScope
	public String goodsName;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E1";

	/**
	 * 特定コースチケットリスト
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * 特定コースチケットリストのインデックス
	 */
	public int posSystemManageIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E1Index;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024E1;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType024E1;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit024E1;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E1;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma024E1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//１ページのデータ件数リストの設定
		this.pageLimit024E1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.posUserGrpSerch(false);

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma024E1Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//一括設定用フラグ
		this.allSetSW = false;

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
		this.setAuthority();

		return null;
	}

//	/**
//	 * 削除
//	 * @return
//	 */
//	public Class doDelete() {
//
//		this.hmma024E1Logic.delTicketsMaxGoodsId(this);
//		return Hmma024E1Page.class;
//	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 店舗グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void posUserGrpSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//店舗一覧取得
		this.posSystemManageItems = this.hmma024E1Logic.selectPsmTicketsMaxGoodsId( this );

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024E1 == null ? 0 : this.page024E1;
		this.clkPrevFlg = this.clkPrevFlg024E1 == null ? false : this.clkPrevFlg024E1;
		this.clkNextFlg = this.clkNextFlg024E1 == null ? false : this.clkNextFlg024E1;
		this.clkLastFlg = this.clkLastFlg024E1 == null ? false : this.clkLastFlg024E1;
		this.lastPageNum = this.lastPageNum024E1 == null ? 0 : this.lastPageNum024E1;

		this.page024E1 = null;
		this.clkPrevFlg024E1 = null;
		this.clkNextFlg024E1 = null;
		this.clkLastFlg024E1 = null;
		this.lastPageNum024E1 = null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * 特定コースチケット売上分析設定画面ページ遷移
	 * @return
	 */
	public Class doAllSelect() {

		this.allSetSW = true;
		return Hmma024E2Page.class;
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma024E2LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024E1Form:posSystemManageItems:" + this.posSystemManageIndex + ":doHmma024E2');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma024E1Page.class;
	}

	/**
	 * 使用回数算出-表示順の並び替え(店舗ごと)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties="posSystemManageItems, posSystemManageIndex")
	public Class<?> doHmma024E2() {

		//使用回数算出-表示順の並び替え画面に遷移
		return Hmma024E2Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getdelLinkOnclick(){
		return "linkDelRow('"+ this.posSystemManageIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getposUserGrprowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((posSystemManageIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('024E1','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024E1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('024E1','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024E1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024E1Form:pageLimit024E1Items:" + this.pageLimit024E1Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024E1Items.get( this.pageLimit024E1Index );

		this.pageLimit024E1 = formListDto.getValue();

		//再検索
		this.posUserGrpSerch(false);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit024E1Items.get( this.pageLimit024E1Index );

		if( null == this.pageLimit024E1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024E1 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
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
		this.pageNum024E1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024E1;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024E1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E1 = pageLimit;
	}

}