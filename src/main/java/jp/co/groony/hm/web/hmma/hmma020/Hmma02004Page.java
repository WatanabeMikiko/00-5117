/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendMailSignatureDto;
import jp.co.groony.hm.web.hmma.hmma001.Hmma00100Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00200Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00221Page;
import jp.co.groony.hm.web.hmma.hmma003.Hmma00300Page;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 署名一覧
 * @author ootsubo
 *
 */
public class Hmma02004Page extends Hmma020Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02004Logic hmma02004Logic;
	
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02004Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02004Index;
	
	/**
	 * 編集対象メールアプリ一覧
	 */
	@SubapplicationScope
	public List<MailProAppExpDto> mpaEditTarItems;
	
	/**
	 * 残り登録可能アプリ数
	 */
	@SubapplicationScope
	public Integer balanceAppCnt;
	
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
	public List<SendMailSignatureDto> signatureItems;

	/**
	 * 署名名称
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String smsName;
	
	/**
	 * 署名内容
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=4000, target="doUpdate")
	public String smsText;
	
	/**
	 * 画面入力用削除フラグ
	 */
	@PageScope
	public boolean chkFlgInput;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02004;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02004;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02004;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02004;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02004;
		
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
		
		if( true == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma02000.html" ) ) {
			this.pageLimit02004 = null;
		}

		this.smsSerch(false);
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//１ページのデータ件数リストの設定
		this.pageLimit02004Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_MAIL_LISTNUM_CD);
		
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
		
		if(GrStr.isBlank(this.sortType02004)){
			//デフォルトソートは署名名称の昇順
			this.sortType02004 = HmConst.SORT_SMS_NAME_ASC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma02004Logic.selectSignatureAllCnt( this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 署名一覧の取得（ページ単位）
		this.signatureItems = this.hmma02004Logic.selectSignature( this );
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02004 == null ? 0 : this.page02004;
		this.clkPrevFlg = this.clkPrevFlg02004 == null ? false : this.clkPrevFlg02004;
		this.clkNextFlg = this.clkNextFlg02004 == null ? false : this.clkNextFlg02004;
		this.clkLastFlg = this.clkLastFlg02004 == null ? false : this.clkLastFlg02004;
		this.lastPageNum = this.lastPageNum02004 == null ? 0 : this.lastPageNum02004;
		
		this.page02004 = null;
		this.clkPrevFlg02004 = null;
		this.clkNextFlg02004 = null;
		this.clkLastFlg02004 = null;
		this.lastPageNum02004 = null;
	}
	
	/**
	 * 検索ボタン処理
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smsSerch(true);
		
		return null;
	}
	
	/**
	 * 新規追加
	 * @return
	 */
	public Class doAdd() {
		
		this.signatureItems.add( 0, new SendMailSignatureDto() );
		
		return null;
	}
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {
		
		// 更新
		int cnt = this.hmma02004Logic.doUpdate( this );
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
		int cnt = this.hmma02004Logic.doDelete( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		
		// 再検索
		this.smsSerch( false );
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit02004Items.get( this.pageLimit02004Index );
		
		this.pageLimit02004 = formListDto.getValue();
		
		this.doSearch();
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ユーザ登録・編集への遷移
	 * @return
	 */
	public Class doFinishHmma00100() {
		return Hmma00100Page.class;
	}
	
	/**
	 * 各種設定画面への遷移
	 * @return
	 */
	public Class doFinishHmma00200() {
		return Hmma00200Page.class;
	}
	
	/**
	 * 表示の設定画面遷移への処理
	 * @return
	 */
	public Class doFinishHmma00300() {
		return Hmma00300Page.class;
	}
	
	/**
	 * 自社情報の編集画面への遷移
	 * @return
	 */
	public Class doFinishHmma00221() {
		return Hmma00221Page.class;
	}
	
	/**
	 * 戻る
	 */
	public Class doHmma02000() {
		
		return Hmma02000Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02004Page.class;
	}
	
/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * 署名名称ソートボタン処理
	 * @return
	 */
	public Class doSmsNameSort() {
		
		// データ検索
		this.sortType02004 = 
			true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType02004 ) ? HmConst.SORT_SMS_NAME_DESC : HmConst.SORT_SMS_NAME_ASC;
		this.smsSerch(true);	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 署名名称ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getSmsNameSortAscStyle() {

		return true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType02004 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 署名名称ソート（降順）表示・非表示
	 * @return
	 */
	public String getSmsNameSortDescStyle() {

		return true == HmConst.SORT_SMS_NAME_DESC.equals( this.sortType02004 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsignaturerowStyleClass() {
		return (this.signatureIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * 選択チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getchkFlgInputDisabled(){

		SendMailSignatureDto smsDto = 
			this.signatureItems.get( this.signatureIndex );
		
		if( false == smsDto.isOldDataFLg() ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage020('02004','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage020('02004','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage020('02004','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage020('02004','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage020('02004','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage020('02004','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit02004Items.get( this.pageLimit02004Index );
		
		if( Integer.parseInt( this.pageLimit02004 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSearchLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02004Form:pageLimit02004Items:" + this.pageLimit02004Index + ":doSelectPageLimit');";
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
		this.pageNum02004 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02004;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit02004;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02004 = pageLimit;
	}
    
    /**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma016.mail.default.page.limit");
		return integerParam.intValue();
	}
}
