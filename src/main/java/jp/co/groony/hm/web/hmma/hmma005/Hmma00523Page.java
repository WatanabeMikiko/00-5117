/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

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
public class Hmma00523Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * アンケート署名一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00523;
	/**
	 * アンケート署名一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00523;
	/**
	 * アンケート署名一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00523;

	/**
	 * 画面ロジック
	 */
	public transient Hmma00523Logic hmma00523Logic;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00523Items;

	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma005_hmma00523";


	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00523Index;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00523;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00523;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00523;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00523;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00523;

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
		if(GrStr.isBlank(this.sortType00523)){
			//デフォルトソートは署名名称（昇順）
			this.sortType00523 = HmConst.SORT_SMS_NAME_ASC;
		}


		this.smsSerch(false);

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
		this.pageLimit00523Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		if(GrStr.isBlank(this.sortType00523)){
			//デフォルトソートは署名名称の昇順
			this.sortType00523 = HmConst.SORT_SMS_NAME_ASC;
		}

		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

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
			this.hmma00523Logic.selectSignatureAllCnt( this.hansokuUserDto.getCompanyCd() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 署名一覧の取得（ページ単位）
		this.signatureItems = this.hmma00523Logic.selectSignature( this );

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
		int cnt = this.hmma00523Logic.doUpdate( this );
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
		int cnt = this.hmma00523Logic.doDelete( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		// 再検索
		this.smsSerch( false );

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		//一覧画面に遷移
		return Hmma00500Page.class;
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

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00523 == null ? 0 : this.page00523;
		this.clkPrevFlg = this.clkPrevFlg00523 == null ? false : this.clkPrevFlg00523;
		this.clkNextFlg = this.clkNextFlg00523 == null ? false : this.clkNextFlg00523;
		this.clkLastFlg = this.clkLastFlg00523 == null ? false : this.clkLastFlg00523;
		this.lastPageNum = this.lastPageNum00523 == null ? 0 : this.lastPageNum00523;

		this.page00523 = null;
		this.clkPrevFlg00523 = null;
		this.clkNextFlg00523 = null;
		this.clkLastFlg00523 = null;
		this.lastPageNum00523 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00523Page.class;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00523Items.get( this.pageLimit00523Index );

		this.pageLimit00523 = formListDto.getValue();

		//再検索
		this.smsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma00523Form:pageLimit00523Items:" + this.pageLimit00523Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00523','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00523','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}




	/**
	 * メルマガタイトルソートボタン処理
	 * @return
	 */
	public Class doMmsTitleSort() {

		// データ検索
		this.sortType00523 = true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType00523 ) ? HmConst.SORT_SMS_NAME_DESC : HmConst.SORT_SMS_NAME_ASC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * メルマガタイトルソート（昇順）表示・非表示
	 * @return
	 */
	public String getMmsTitleSortAscStyle(){

		return true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType00523 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガタイトルソート（降順）表示・非表示
	 * @return
	 */
	public String getMmsTitleSortDescStyle(){

		return true == HmConst.SORT_SMS_NAME_DESC.equals( this.sortType00523 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * 署名名称ソートボタン▲（昇順）処理
	 * @return
	 */
	/*
	public Class doSmsNameSortAsc() {

		//データ検索
		this.sortType00523 = HmConst.SORT_SMS_NAME_ASC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}
	*/

	/**
	 * 署名名称ソートボタン▼（降順）処理
	 * @return
	 */
	/*
	public Class doSmsNameSortDesc() {

		//データ検索
		this.sortType00523 = HmConst.SORT_SMS_NAME_DESC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}
	*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/


	/**
	 * 署名名称ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
/*
	public boolean getdoSmsNameSortAscDisabled(){

		if(HmConst.SORT_SMS_NAME_ASC.equals(this.sortType00523)){
			return true;
		}else{
			return false;
		}
	}
*/

	/**
	 * 署名名称ソートボタン▼（降順）活性・不活性
	 * @return
	 */
/*
	public boolean getdoSmsNameSortDescDisabled(){

		if(HmConst.SORT_SMS_NAME_DESC.equals(this.sortType00523)){
			return true;
		}else{
			return false;
		}
	}
*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsignaturerowStyleClass() {
		return (this.signatureIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
//		return HmConst.CLASS_ODD;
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
			this.pageLimit00523Items.get( this.pageLimit00523Index );

		if( null == this.pageLimit00523 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00523 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum00523 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00523;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00523;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00523 = pageLimit;
	}
}
