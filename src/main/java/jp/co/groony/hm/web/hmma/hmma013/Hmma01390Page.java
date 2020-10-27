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
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アンケートメールテンプレート一覧
 * @author ikemoto
 *
 */
public class Hmma01390Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケートメールテンプレート一覧のIndex
	 */
	@PageScope
	public int enqTemplateIndex;
	/**
	 * アンケートメールテンプレート一覧
	 */
	@PageScope
	public List<EnqTemplateDto> enqTemplateItems;
	/**
	 * アンケートメールテンプレート一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * アンケートメールテンプレート一覧項目（タイトル）
	 */
	@PageScope
	public String enqtEnqName;
	/**
	 * アンケートメールテンプレート一覧項目（テンプレート名）
	 */
	@PageScope
	public String enqtName;
	/**
	 * アンケートメールテンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01390Items;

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
	public int pageLimit01390Index;



/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アンケートメール一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * アンケートメールテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer enqtNo;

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
	public Integer page01390;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01390;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01390;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01390;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01390;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01390Logic hmma01390Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01300";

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
		this.pageLimit01390Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType01390)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType01390 = HmConst.SORT_ENQTNAME_ASC;
		}
		this.enqtSerch(false);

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
		this.enqtSerch(true);

		return null;
	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01390 == null ? 0 : this.page01390;
		this.clkPrevFlg = this.clkPrevFlg01390 == null ? false : this.clkPrevFlg01390;
		this.clkNextFlg = this.clkNextFlg01390 == null ? false : this.clkNextFlg01390;
		this.clkLastFlg = this.clkLastFlg01390 == null ? false : this.clkLastFlg01390;
		this.lastPageNum = this.lastPageNum01390 == null ? 0 : this.lastPageNum01390;

		this.page01390 = null;
		this.clkPrevFlg01390 = null;
		this.clkNextFlg01390 = null;
		this.clkLastFlg01390 = null;
		this.lastPageNum01390 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01390Page.class;
	}


	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01390','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01390','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01390Items.get( this.pageLimit01390Index );

		this.pageLimit01390 = formListDto.getValue();

		//再検索
		this.enqtSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01390Form:pageLimit01390Items:" + this.pageLimit01390Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01390Items.get( this.pageLimit01390Index );

		if( null == this.pageLimit01390 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01390 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.sortType01390 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01390 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.enqtSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）表示・非表示
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01390 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）表示・非表示
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType01390 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソートボタン処理
	 * @return
	 */
	public Class doEnqtNameSort() {

		//データ検索
		this.sortType01390 = true == HmConst.SORT_ENQTNAME_ASC.equals( this.sortType01390 ) ? HmConst.SORT_ENQTNAME_DESC : HmConst.SORT_ENQTNAME_ASC;
		this.enqtSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}




	/**
	 * テンプレート名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getEnqtNameSortAscStyle(){

		return true == HmConst.SORT_ENQTNAME_ASC.equals( this.sortType01390 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソート（降順）表示・非表示
	 * @return
	 */
	public String getEnqtNameSortDescStyle(){

		return true == HmConst.SORT_ENQTNAME_DESC.equals( this.sortType01390 ) ? "display:inline;" : "display:none;";
	}
	/**
	 * アンケートメールテンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void enqtSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma01390Logic.selectEnqtDataCnt(this.hansokuUserDto.getCompanyCd(), this.schEnqtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//メルマガテンプレート名一覧の取得（ページ単位）
		this.enqTemplateItems = this.hmma01390Logic.selectEnqtPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma01390Logic.deleteEnqt(this.enqTemplateItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.enqtSerch(true);

		return null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01390 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01390;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01390;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01390 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqtrowStyleClass() {
		return (enqTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
