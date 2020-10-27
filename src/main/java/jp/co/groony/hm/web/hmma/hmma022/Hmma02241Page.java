/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * テンプレート一覧
 * @author kakuta
 *
 */
public class Hmma02241Page extends Hmma022Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02241;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02241;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02241;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02241;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02241;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート一覧のIndex
	 */
	@PageScope
	public int afmtIndex;
	/**
	 * テンプレート一覧
	 */
	@PageScope
	public List<AfterFollowMailTemplateDto> afmtItems;
	/**
	 * テンプレート一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * テンプレート一覧項目（メルマガテンプレート名）
	 */
	@PageScope
	public String afmtName;
	/**
	 * テンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit02241Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02241Index;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm:ss")
	public Timestamp timestamp;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * メルマガテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer afmtNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02241Logic hmma02241Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02241";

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
		this.pageLimit02241Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType02241)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType02241 = HmConst.SORT_AFMTNAME_ASC;
		}

		this.serch(false);

		//アフターフォロー分析で選択した顧客をクリア
		this.hmma02241Logic.allSelectOff(this.request.getRequestedSessionId());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	public Class doHmma02242() {

		return Hmma02242Page.class;
	}


	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class doRegDateSort() {

		// データ検索
		this.sortType02241 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02241 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.serch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）表示・非表示
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02241 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）表示・非表示
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType02241 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソートボタン処理
	 * @return
	 */
	public Class doMgtNameSort() {

		//データ検索
		this.sortType02241 = true == HmConst.SORT_MGTNAME_ASC.equals( this.sortType02241 ) ? HmConst.SORT_MGTNAME_DESC : HmConst.SORT_MGTNAME_ASC;
		this.serch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * テンプレート名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgtNameSortAscStyle(){

		return true == HmConst.SORT_MGTNAME_ASC.equals( this.sortType02241 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgtNameSortDescStyle(){

		return true == HmConst.SORT_MGTNAME_DESC.equals( this.sortType02241 ) ? "display:inline;" : "display:none;";
	}
	/**
	 * メルマガテンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void serch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02241Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma02241Logic.selectAfmtListCnt(this.hansokuUserDto.getCompanyCd(), this.schAfmtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//テンプレート名一覧の取得（ページ単位）
		this.afmtItems = this.hmma02241Logic.selectAfmtList(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma02241Logic.deleteAfmt(this.afmtItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02241 == null ? 0 : this.page02241;
		this.clkPrevFlg = this.clkPrevFlg02241 == null ? false : this.clkPrevFlg02241;
		this.clkNextFlg = this.clkNextFlg02241 == null ? false : this.clkNextFlg02241;
		this.clkLastFlg = this.clkLastFlg02241 == null ? false : this.clkLastFlg02241;
		this.lastPageNum = this.lastPageNum02241 == null ? 0 : this.lastPageNum02241;

		this.page02241 = null;
		this.clkPrevFlg02241 = null;
		this.clkNextFlg02241 = null;
		this.clkLastFlg02241 = null;
		this.lastPageNum02241 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02241 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02241;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02241;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02241 = pageLimit;
	}

	/**
	 * テンプレートを登録するボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoHmma00701Disabled(){

		return false;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02241Items.get( this.pageLimit02241Index );

		this.pageLimit02241 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02241Form:pageLimit02241Items:" + this.pageLimit02241Index + ":doSelectPageLimit');";
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02241Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02241','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage022('02241','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02241Items.get( this.pageLimit02241Index );

		if( null == this.pageLimit02241 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02241 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMgtrowStyleClass() {
		return (afmtIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
