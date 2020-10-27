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
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 特定機材並び替え 店舗一覧 画面
 *
 * @author ikemoto
 *
 */
public class Hmma024A3Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024A3Logic hmma024A3Logic;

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
	@PageScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@PageScope
	public String ofNameDisp;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * オフィスコード（パラメータ用）
	 */
	@SubapplicationScope
	public Integer officeCd4Param;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType024A3;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024A3;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024A3;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024A3Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024A3Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024A3;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024A3;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024A3;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024A3;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024A3;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024A3;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024A3;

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

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// １ページのデータ件数リストの設定
		this.pageLimit024A3Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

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

		if(GrStr.isBlank(this.sortType024A3)){
			// デフォルトソートはオフィス名カナ（昇順）
			this.sortType024A3 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt = this.hmma024A3Logic.selectCntByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.officeItems = this.hmma024A3Logic.selectOfficeItemsByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo(), this.sortType024A3, this.dispCntFrom, this.dispCntTo);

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
		this.sortType024A3 = true == HmConst.SORT_OF_KNAME_ASC.equals( this.sortType024A3 ) ? HmConst.SORT_OF_KNAME_DESC : HmConst.SORT_OF_KNAME_ASC;
		this.searchOfficeItems( true );

		return null;
	}

	/**
	 * 店舗名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return スタイル文字列
	 */
	public String getOfficeNameSortAscStyle(){

		return true == HmConst.SORT_OF_KNAME_ASC.equals( this.sortType024A3 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return スタイル文字列
	 */
	public String getOfficeNameSortDescStyle(){

		return true == HmConst.SORT_OF_KNAME_DESC.equals( this.sortType024A3 ) ? "display:inline;" : "display:none;";
	}


	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/

	/**
	 * 並び替え画面
	 * @return Class
	 */
	public Class<?> doHmma024A4(){

		this.officeCd4Param = this.officeItems.get(this.officeIndex).getOfficeCd();
		this.ofName = this.officeItems.get(this.officeIndex).getOfName();

		return Hmma024A4Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		return Hmma02495Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 設定ボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoHmma024A4LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024A3Form:officeItems:" + this.officeIndex + ":doHmma024A4');";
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

		this.page = this.page024A3 == null ? 0 : this.page024A3;
		this.clkPrevFlg = this.clkPrevFlg024A3 == null ? false : this.clkPrevFlg024A3;
		this.clkNextFlg = this.clkNextFlg024A3 == null ? false : this.clkNextFlg024A3;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024A3 == null ? false : this.clkPrevBlockFlg024A3;
		this.clkNextBlockFlg = this.clkNextBlockFlg024A3 == null ? false : this.clkNextBlockFlg024A3;
		this.clkLastFlg = this.clkLastFlg024A3 == null ? false : this.clkLastFlg024A3;
		this.lastPageNum = this.lastPageNum024A3 == null ? 0 : this.lastPageNum024A3;

		this.page024A3 = null;
		this.clkPrevFlg024A3 = null;
		this.clkNextFlg024A3 = null;
		this.clkPrevBlockFlg024A3 = null;
		this.clkNextBlockFlg024A3 = null;
		this.clkLastFlg024A3 = null;
		this.lastPageNum024A3 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma024A3Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum024A3 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024A3;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024A3;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024A3 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('024A3','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get( this.pageIndex );

		return "movePage024('024A3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit024A3Items.get( this.pageLimit024A3Index );

		if( null == this.pageLimit024A3 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024A3 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return  "linkSubmit('includeChildBody:hmma024A3Form:pageLimit024A3Items:" + this.pageLimit024A3Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024A3Items.get( this.pageLimit024A3Index );

		this.pageLimit024A3 = formListDto.getValue();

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
