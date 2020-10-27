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
import jp.co.groony.hm.dto.AfterFollowMailDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アフターフォローメール一覧
 * @author kakuta
 *
 */
public class Hmma02250Page extends Hmma022Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アフターフォローメール番号（任意）
	 */
	@PageScope
	public Integer afmNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アフターフォローメール一覧のIndex
	 */
	@PageScope
	public int afmIndex;

	/**
	 * アフターフォローメール一覧
	 */
	@PageScope
	public List<AfterFollowMailDto> afmItems;

	/**
	 * ステータス名称
	 */
	@PageScope
	public String sendStatusName;

	/**
	 * タイトル
	 */
	@PageScope
	public String afmTitle;

	/**
	 * 送信元アドレス
	 */
	@PageScope
	public String afmFromMadd;

	/**
	 * 送信者名
	 */
	@PageScope
	public String afmFromName;

	/**
	 * 送信日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp sendDatetime;

	/**
	 * 作成者
	 */
	@PageScope
	public String regUserName;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit02250Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02250Index;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;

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
	 * タイトル【検索キー】
	 */
	@SubapplicationScope
	public String schAfmTitle;
	/**
	 * 配信日FROM【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch")
	public Timestamp schAfmSendDatetimeFrom;
	/**
	 * 配信日TO【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch")
	public Timestamp schAfmSendDatetimeTo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType02250;
	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02250;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02250;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02250;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02250;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02250;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02250;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02250;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02250Logic hmma02250Logic;

	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma022_hmma02250";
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
		this.pageLimit02250Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType02250)){
			//デフォルトソートは配信日（降順）
			this.sortType02250 = HmConst.SORT_AFM_SENDDATE_DESC;
		}

		this.serch(false);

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
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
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
		return Hmma02250Page.class;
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

		this.page = this.page02250 == null ? 0 : this.page02250;
		this.clkPrevFlg = this.clkPrevFlg02250 == null ? false : this.clkPrevFlg02250;
		this.clkNextFlg = this.clkNextFlg02250 == null ? false : this.clkNextFlg02250;
		this.clkLastFlg = this.clkLastFlg02250 == null ? false : this.clkLastFlg02250;
		this.lastPageNum = this.lastPageNum02250 == null ? 0 : this.lastPageNum02250;

		this.page02250 = null;
		this.clkPrevFlg02250 = null;
		this.clkNextFlg02250 = null;
		this.clkLastFlg02250 = null;
		this.lastPageNum02250 = null;
	}

	/**
	 * 配信日ソートボタン処理
	 * @return
	 */
	public Class doSmgSendDatetimeSort() {

		// データ検索
		this.sortType02250 = true == HmConst.SORT_AFM_SENDDATE_ASC.equals( this.sortType02250 ) ? HmConst.SORT_AFM_SENDDATE_DESC : HmConst.SORT_AFM_SENDDATE_ASC;
		this.serch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 送信日ソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgSendDatetimeSortAscStyle(){

		return true == HmConst.SORT_AFM_SENDDATE_ASC.equals( this.sortType02250 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 送信日ソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgSendDatetimeSortDescStyle(){

		return true == HmConst.SORT_AFM_SENDDATE_DESC.equals( this.sortType02250 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * タイトルソートボタン処理
	 * @return
	 */
	public Class doSmgTitleSort() {

		// データ検索
		this.sortType02250 = true == HmConst.SORT_AFM_TITLE_ASC.equals( this.sortType02250 ) ? HmConst.SORT_AFM_TITLE_DESC : HmConst.SORT_AFM_TITLE_ASC;
		this.serch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * タイトルソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgTitleSortAscStyle(){

		return true == HmConst.SORT_AFM_TITLE_ASC.equals( this.sortType02250 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * タイトルソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgTitleSortDescStyle(){

		return true == HmConst.SORT_AFM_TITLE_DESC.equals( this.sortType02250 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void serch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02250Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma02250Logic.selectSmgDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.afmItems = this.hmma02250Logic.selectSmgPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDeleteAfm() throws IOException {

		//アフターフォローメール削除
		int delTrueCnt = this.hmma02250Logic.deleteAfm(this.afmItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02250Items.get( this.pageLimit02250Index );

		this.pageLimit02250 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02250Form:pageLimit02250Items:" + this.pageLimit02250Index + ":doSelectPageLimit');";
	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.afmItems.get(this.afmIndex).getSendStatus() + ".gif";

		return ret;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02250','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get( this.pageIndex );

		return "movePage022('02250','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02250Items.get( this.pageLimit02250Index );

		if( null == this.pageLimit02250 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02250 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02250 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02250;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02250;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02250 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (afmIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
