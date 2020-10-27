/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PrintUserDto;
import jp.co.groony.hm.web.hmma.hmma001.Hmma00111Page;
import jp.co.groony.hm.web.hmma.hmma020.Hmma02000Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * DMユーザ定義用紙一覧
 * @author ikemoto
 *
 */
public class Hmma00208Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * DMユーザ定義用紙一覧のIndex
	 */
	public int userPaperIndex;

	/**
	 * DMユーザ定義用紙一覧
	 */
	@PageScope
	public List<PrintUserDto> userPaperItems;

	/**
	 * DMユーザ定義用紙一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * DMユーザ定義用紙一覧項目（用紙名）
	 */
	@PageScope
	public String puName;

	/**
	 * DMユーザ定義用紙一覧項目（用紙サイズ縦）
	 */
	@PageScope
	@NumberConverter(pattern="###")
	public double putFormY;

	/**
	 * DMユーザ定義用紙一覧項目（用紙サイズ横）
	 */
	@PageScope
	@NumberConverter(pattern="###")
	public double putFormX;

	/**
	 * DMユーザ定義用紙一覧項目（印刷方向）
	 */
	@PageScope
	public String putPrintDestStr;

	/**
	 * DMユーザ定義用紙一覧項目（テキスト方向）
	 */
	@PageScope
	public String putTextDestStr;

	/**
	 * DMユーザ定義用紙一覧項目（郵便番号枠）
	 */
	@PageScope
	public String putAddWakuStr;

	/**
	 * DMユーザ定義用紙一覧項目（切手スペース）
	 */
	@PageScope
	public String putPostSpStr;

	/**
	 * DMユーザ定義用紙一覧項目（差出人）
	 */
	@PageScope
	public String putAtesakiStr;

	/**
	 * DMユーザ定義用紙一覧項目（差出人）
	 */
	@PageScope
	public String putSashiStr;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00208Items;

	/**
	 * DMユーザ定義用紙一覧項目（用紙コード）
	 */
	@SubapplicationScope
	public Integer putNo;


//	/**
//	 * 一覧から呼び出された
//	 */
//	@SubapplicationScope
//	public boolean firstFlg = true;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00208Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 
	 * @author shimajiri;2011/02/07
	 */
	public String sheetSpeciation;
	public String sheetSpeciationName;
	public String labelCnt;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma00208Logic hmma00208Logic;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00208;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00208;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00208;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00208;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00208;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		this.firstFlg = true;
		//１ページのデータ件数リストの設定
		this.pageLimit00208Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType00208)){
			//デフォルトソートは用紙名の昇順
			this.sortType00208 = HmConst.SORT_PUT_NAME_ASC;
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

        this.putSerch(false);

		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.putSerch(true);

		return null;
	}

	/**
	 * DMユーザ定義用紙一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void putSerch(final boolean initPageFlg){

		//ページ遷移操作情報セット
		settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma00208Logic.selectPutDataCnt(this.hansokuUserDto.getCompanyCd());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//DMユーザ定義用紙一覧の取得（ページ単位）
		this.userPaperItems = this.hmma00208Logic.selectPutPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma00208Logic.deletePut(this.userPaperItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00208 == null ? 0 : this.page00208;
		this.clkPrevFlg = this.clkPrevFlg00208 == null ? false : this.clkPrevFlg00208;
		this.clkNextFlg = this.clkNextFlg00208 == null ? false : this.clkNextFlg00208;
		this.clkLastFlg = this.clkLastFlg00208 == null ? false : this.clkLastFlg00208;
		this.lastPageNum = this.lastPageNum00208 == null ? 0 : this.lastPageNum00208;

		this.page00208 = null;
		this.clkPrevFlg00208 = null;
		this.clkNextFlg00208 = null;
		this.clkLastFlg00208 = null;
		this.lastPageNum00208 = null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00208Items.get( this.pageLimit00208Index );

		if( null == this.pageLimit00208 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00208 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	public Class doHmma00208() {
		return Hmma00208Page.class;
	}

	public Class doHmma02000() {

		return Hmma02000Page.class;
	}

	public Class doHmma00111() {
		return Hmma00111Page.class;
	}

	public Class doHmma00202() {
		return Hmma00202Page.class;
	}

	public Class doHmma00218() {
		return Hmma00218Page.class;
	}

	public Class doHmma00204() {
		return Hmma00204Page.class;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00208Form:pageLimit00208Items:" + this.pageLimit00208Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00208Items.get( this.pageLimit00208Index );

		this.pageLimit00208 = formListDto.getValue();

		//再検索
		this.putSerch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00208Page.class;
	}

	/**
	 * 登録画面遷移
	 * @return
	 */
	public Class doHmma00225() {

		return Hmma00225Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage002('00208','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage002('00208','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 用紙名順序ソートボタン処理
	 * @return
	 */
	public Class doPaperNameSort() {

		// データ検索
		this.sortType00208 = true == HmConst.SORT_PUT_NAME_ASC.equals( this.sortType00208 ) ? HmConst.SORT_PUT_NAME_DESC : HmConst.SORT_PUT_NAME_ASC;
		this.putSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 用紙サイズ順序ソートボタン処理
	 * @return
	 */
	public Class doPaperSizeSort() {

		// データ検索
		this.sortType00208 = true == HmConst.SORT_PUT_SIZE_ASC.equals( this.sortType00208 ) ? HmConst.SORT_PUT_SIZE_DESC : HmConst.SORT_PUT_SIZE_ASC;
		this.putSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 印刷方向順序ソートボタン処理
	 * @return
	 */
	public Class doPaperDestSort() {

		// データ検索
		this.sortType00208 = true == HmConst.SORT_PRINT_DEST_ASC.equals( this.sortType00208 ) ? HmConst.SORT_PRINT_DEST_DESC : HmConst.SORT_PRINT_DEST_ASC;
		this.putSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * テキスト方向順序ソートボタン処理
	 * @return
	 */
	public Class doTextDestSort() {

		// データ検索
		this.sortType00208 = true == HmConst.SORT_TEXT_DEST_ASC.equals( this.sortType00208 ) ? HmConst.SORT_TEXT_DEST_DESC : HmConst.SORT_TEXT_DEST_ASC;
		this.putSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 用紙名（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperNameSortAscStyle(){

		return true == HmConst.SORT_PUT_NAME_ASC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 用紙名（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperNameSortDescStyle(){

		return true == HmConst.SORT_PUT_NAME_DESC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}


	/**
	 * 用紙サイズ（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperSizeSortAscStyle(){

		return true == HmConst.SORT_PUT_SIZE_ASC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 用紙サイズ（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getdoPaperSizeSortDescStyle(){

		return true == HmConst.SORT_PUT_SIZE_DESC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}


	/**
	 * 印刷方向（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperDestSortAscStyle(){

		return true == HmConst.SORT_PRINT_DEST_ASC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 印刷方向（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperDestSortDescStyle(){

		return true == HmConst.SORT_PRINT_DEST_DESC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}


	/**
	 * テキスト方向（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoTextDestSortAscStyle(){

		return true == HmConst.SORT_TEXT_DEST_ASC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * テキスト方向（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getdoTextDestSortDescStyle(){

		return true == HmConst.SORT_TEXT_DEST_DESC.equals( this.sortType00208 ) ? "display:inline;" : "display:none;";

	}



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
		this.pageNum00208 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00208;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00208;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00208 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getPutrowStyleClass() {
		return (userPaperIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 用紙種別
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public String getsheetSpeciationName(){
		String sheetSpeciation = this.userPaperItems.get(this.userPaperIndex).getSheetSpeciation();
		if(sheetSpeciation.equals("1")){
			
			return "宛名プリント";
		}
		return "シール";
	}
	/**
	 * 用紙サイズor枚数表示
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public boolean isputFormFlg(){
		String sheetSpeciation = this.userPaperItems.get(this.userPaperIndex).getSheetSpeciation();
		if(sheetSpeciation.equals("1")){
			
			return true;
		}
		return false;
	}
	
	/**
	 * リンク先変更(更新)
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public String getupdatePageHref(){
		String sheetSpeciation = this.userPaperItems.get(this.userPaperIndex).getSheetSpeciation();
		if(sheetSpeciation.equals("1")){
			return "hmma00211.html?firstFlg=true&putNo=" + this.userPaperItems.get(this.userPaperIndex).getPutNo();
		}
		return "hmma00227.html?firstFlg=true&putNo=" + this.userPaperItems.get(this.userPaperIndex).getPutNo();
	}
	
}
