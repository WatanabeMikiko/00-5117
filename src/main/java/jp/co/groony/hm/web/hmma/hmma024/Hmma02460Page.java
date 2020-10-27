/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * よく使う商品 店舗一覧 画面
 *
 * @author abe
 *
 */
public class Hmma02460Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02460";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02460Logic hmma02460Logic;

	/**
	 * 店舗一覧のIndex
	 */
	@PageScope
	public int officeIndex;

	/**
	 * 店舗一覧
	 */
	@PageScope
	public List<OfficeDto> officeItems;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * よく使う商品名
	 */
	@PageScope
	public String officeLeft;

	/**
	 * よく使う商品数
	 */
	@PageScope
	public Integer ptCnt;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02460Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02460Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02460;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02460;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02460;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02460;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02460;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02460;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02460;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma02460Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		// １ページのデータ件数リストの設定
		this.pageLimit02460Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 有効機能の取得
		if (this.appFunctionCds == null) {
			this.appFunctionCds = hmma02460Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			// 検索
			this.searchOfficeItems(false);

		}

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param 初期ページフラグ
	 */
	private void searchOfficeItems(boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		if(GrStr.isBlank(this.sortType02460)){
			// デフォルトソートはオフィス表示順（昇順）
			this.sortType02460 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt = this.hmma02460Logic.selectCntByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.officeItems = this.hmma02460Logic.selectOfficeItemsByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo(), this.sortType02460, this.dispCntFrom, this.dispCntTo);

	}

	/*----------------------------------------------*/
	/* 店舗名ソート									*/
	/*----------------------------------------------*/
	/**
	 * 店舗名ソート（昇順・降順）ボタン処理
	 * @return Class
	 */
	public Class<?> doOfficeNameSort() {

		// データ検索
		this.sortType02460 = true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType02460 ) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.searchOfficeItems( true );

		return null;
	}

	/**
	 * 店舗名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return スタイル文字列
	 */
	public String getOfficeNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType02460 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return スタイル文字列
	 */
	public String getOfficeNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals( this.sortType02460 ) ? "display:inline;" : "display:none;";
	}


	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/
	/**
	 * 商品一覧
	 * @return Class
	 */
	public Class<?> doHmma02400() {
		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 * @return Class
	 */
	public Class<?> doHmma02420(){
		return Hmma02420Page.class;
	}

	/**
	 * よく使う商品 店舗一覧
	 * @return Class
	 */
	public Class<?> doHmma02460() {
		return Hmma02460Page.class;
	}

	/**
	 * よく使う商品 登録画面
	 * @return Class
	 */
	public Class<?> doHmma02461(){

		this.officeCd = this.officeItems.get(this.officeIndex).getOfficeCd();
		this.ofName = this.officeItems.get(this.officeIndex).getOfName();

		return Hmma02461Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 設定ボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoHmma02461LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02460Form:officeItems:" + this.officeIndex + ":doHmma02461');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getofficeRowColorStyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/
	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page02460 == null ? 0 : this.page02460;
		this.clkPrevFlg = this.clkPrevFlg02460 == null ? false : this.clkPrevFlg02460;
		this.clkNextFlg = this.clkNextFlg02460 == null ? false : this.clkNextFlg02460;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02460 == null ? false : this.clkPrevBlockFlg02460;
		this.clkNextBlockFlg = this.clkNextBlockFlg02460 == null ? false : this.clkNextBlockFlg02460;
		this.clkLastFlg = this.clkLastFlg02460 == null ? false : this.clkLastFlg02460;
		this.lastPageNum = this.lastPageNum02460 == null ? 0 : this.lastPageNum02460;

		this.page02460 = null;
		this.clkPrevFlg02460 = null;
		this.clkNextFlg02460 = null;
		this.clkPrevBlockFlg02460 = null;
		this.clkNextBlockFlg02460 = null;
		this.clkLastFlg02460 = null;
		this.lastPageNum02460 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02460Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02460 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02460;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02460;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02460 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02460','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get( this.pageIndex );

		return "movePage024('02460','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02460Items.get( this.pageLimit02460Index );

		if( null == this.pageLimit02460 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02460 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return  "linkSubmit('includeChildBody:hmma02460Form:pageLimit02460Items:" + this.pageLimit02460Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02460Items.get( this.pageLimit02460Index );

		this.pageLimit02460 = formListDto.getValue();

		// 再検索
		this.searchOfficeItems(true);

		return null;
	}


	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
