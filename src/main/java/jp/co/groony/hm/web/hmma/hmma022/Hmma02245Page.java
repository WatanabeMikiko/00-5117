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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メルマガ署名一覧
 * @author ikemoto
 *
 */
public class Hmma02245Page extends Hmma022Page {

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 署名一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02245;
	/**
	 * 署名一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02245;
	/**
	 * 署名一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02245;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02245Logic hmma02245Logic;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02245Items;

	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma022_hmma02245";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02245Index;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02245;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02245;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02245;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02245;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02245;

/*----------------------------------------------*/
/* 一覧表示項目									*/
/*----------------------------------------------*/
	/**
	 * 署名一覧のインデックス
	 */
	public int signatureIndex;

	/**
	 * 署名一覧リスト
	 */
	@PageScope
	public List<MailSignatureDto> signatureItems;

	/**
	 * 署名名称
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String sigName;

	/**
	 * 署名内容
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=4000, target="doUpdate")
	public String sigText;

	/**
	 * 画面入力用削除フラグ
	 */
	@PageScope
	public boolean chkFlgInput;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//初期検索
		if(GrStr.isBlank(this.sortType02245)){
			//デフォルトソートは署名名称（昇順）
			this.sortType02245 = HmConst.SORT_SMS_NAME_ASC;
		}

		this.smsSerch(false);

		//アフターフォロー分析で選択した顧客をクリア
		this.hmma02245Logic.allSelectOff(this.request.getRequestedSessionId());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException  {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		this.pageLimit02245Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		if(GrStr.isBlank(this.sortType02245)){
			//デフォルトソートは署名名称の昇順
			this.sortType02245 = HmConst.SORT_SMS_NAME_ASC;
		}

		//権限設定
		this.setAuthority();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 署名一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smsSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma02245Logic.selectSignatureAllCnt( this.hansokuUserDto.getCompanyCd() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 署名一覧の取得（ページ単位）
		this.signatureItems = this.hmma02245Logic.selectSignature( this );

	}

	/**
	 * 新規追加
	 * @return
	 */
	public Class doAdd() {

		this.signatureItems.add( 0, new MailSignatureDto() );

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {
		// 更新
		int cnt = this.hmma02245Logic.doUpdate( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());

		// 再検索
		this.smsSerch( false );

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		// 削除
		int cnt = this.hmma02245Logic.doDelete( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		// 再検索
		this.smsSerch( false );

		return null;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smsSerch(true);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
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
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02245 == null ? 0 : this.page02245;
		this.clkPrevFlg = this.clkPrevFlg02245 == null ? false : this.clkPrevFlg02245;
		this.clkNextFlg = this.clkNextFlg02245 == null ? false : this.clkNextFlg02245;
		this.clkLastFlg = this.clkLastFlg02245 == null ? false : this.clkLastFlg02245;
		this.lastPageNum = this.lastPageNum02245 == null ? 0 : this.lastPageNum02245;

		this.page02245 = null;
		this.clkPrevFlg02245 = null;
		this.clkNextFlg02245 = null;
		this.clkLastFlg02245 = null;
		this.lastPageNum02245 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02245Page.class;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02245Items.get( this.pageLimit02245Index );

		this.pageLimit02245 = formListDto.getValue();

		//再検索
		this.smsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02245Form:pageLimit02245Items:" + this.pageLimit02245Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02245','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage022('02245','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * タイトルソートボタン処理
	 * @return
	 */
	public Class doMmsTitleSort() {

		// データ検索
		this.sortType02245 = true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType02245 ) ? HmConst.SORT_SMS_NAME_DESC : HmConst.SORT_SMS_NAME_ASC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * ソートタイプ－署名名称（昇順）表示・非表示
	 * @return
	 */
	public String getMmsTitleSortAscStyle(){

		return true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType02245 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ソートタイプ－署名名称（降順）表示・非表示
	 * @return
	 */
	public String getMmsTitleSortDescStyle(){

		return true == HmConst.SORT_SMS_NAME_DESC.equals( this.sortType02245 ) ? "display:inline;" : "display:none;";
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsignaturerowStyleClass() {
		return (this.signatureIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 選択チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getchkFlgInputDisabled(){

		MailSignatureDto mailSignatureDto =
			this.signatureItems.get( this.signatureIndex );

		if( false == mailSignatureDto.isOldDataFLg() ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02245Items.get( this.pageLimit02245Index );

		if( null == this.pageLimit02245 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02245 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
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
		this.pageNum02245 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02245;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02245;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02245 = pageLimit;
	}
}
