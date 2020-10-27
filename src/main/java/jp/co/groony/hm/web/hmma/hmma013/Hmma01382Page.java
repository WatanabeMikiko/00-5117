/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * クーポンテンプレート一覧
 * @author ikemoto
 *
 */
public class Hmma01382Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * クーポンテンプレート一覧のIndex
	 */
	@PageScope
	public int cTemplateIndex;
	/**
	 * クーポンテンプレート一覧
	 */
	@PageScope
	public List<CouponTemplateDto> cTemplateItems;
	/**
	 * クーポンテンプレート一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * クーポンテンプレート一覧項目（テンプレート名）
	 */
	@PageScope
	public String ctName;
	/**
	 * クーポンテンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01382Items;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp timestamp;


	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit01382Index;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * クーポン一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * クーポンテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer ctNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01382;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01382;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01382;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01382;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01382;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01382Logic hmma01382Logic;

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01382Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType01382)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType01382 = HmConst.SORT_CTNAME_ASC;
		}
		this.enqctSerch(false);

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

		return null;
	}


	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.enqctSerch(true);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01382 == null ? 0 : this.page01382;
		this.clkPrevFlg = this.clkPrevFlg01382 == null ? false : this.clkPrevFlg01382;
		this.clkNextFlg = this.clkNextFlg01382 == null ? false : this.clkNextFlg01382;
		this.clkLastFlg = this.clkLastFlg01382 == null ? false : this.clkLastFlg01382;
		this.lastPageNum = this.lastPageNum01382 == null ? 0 : this.lastPageNum01382;

		this.page01382 = null;
		this.clkPrevFlg01382 = null;
		this.clkNextFlg01382 = null;
		this.clkLastFlg01382 = null;
		this.lastPageNum01382 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01382Page.class;
	}


	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01382','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01382','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01382Items.get( this.pageLimit01382Index );

		this.pageLimit01382 = formListDto.getValue();

		//再検索
		this.enqctSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01382Form:pageLimit01382Items:" + this.pageLimit01382Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01382Items.get( this.pageLimit01382Index );

		if( null == this.pageLimit01382 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01382 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}



	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class doRegDateSort() {

		// データ検索
		this.sortType01382 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01382 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.enqctSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）表示・非表示
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01382 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）表示・非表示
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType01382 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソートボタン処理
	 * @return
	 */
	public Class doCtNameSort() {

		//データ検索
		this.sortType01382 = true == HmConst.SORT_CTNAME_ASC.equals( this.sortType01382 ) ? HmConst.SORT_CTNAME_DESC : HmConst.SORT_CTNAME_ASC;
		this.enqctSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * テンプレート名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getCtNameSortAscStyle(){

		return true == HmConst.SORT_CTNAME_ASC.equals( this.sortType01382 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソート（降順）表示・非表示
	 * @return
	 */
	public String getCtNameSortDescStyle(){

		return true == HmConst.SORT_CTNAME_DESC.equals( this.sortType01382 ) ? "display:inline;" : "display:none;";
	}
	/**
	 * クーポンテンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void enqctSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma01382Logic.selectCtDataCnt(this.hansokuUserDto.getCompanyCd(), this.schCtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//クーポンテンプレート名一覧の取得（ページ単位）
		this.cTemplateItems = this.hmma01382Logic.selectCtPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma01382Logic.deleteEnqct(this.cTemplateItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.enqctSerch(true);

		return null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01382 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01382;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01382;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01382 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCtrowStyleClass() {
		return (cTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
