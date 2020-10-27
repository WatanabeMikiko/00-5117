/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;



/**
 * メールテンプレート参照
 * @author ootsubo
 *
 */
public class Hmma01620IfPage extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01606";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01620IfLogic hmma01620IfLogic;
	
	/**
	 * テンプレが選択されたことを示すフラグ
	 */
	@PageScope
	public boolean selectedFlg;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ一覧リストインデックス
	 */
	public int mptRefIndex;

	/**
	 * メールテンプレ一覧リスト
	 */
	@PageScope
	public List<MailProTemplateDto> mptRefItems;
	
	/**
	 * メールテンプレート名
	 */
	@PageScope
	public String mptName;
	
	/**
	 * メールテンプレート名(文字数制限)
	 */
	@PageScope
	public String mptNameCut;
	
	/**
	 * メールカテゴリ名称(メールアプリ名)
	 */
	@PageScope
	public String mptCategoryName;
	
	/**
	 * メールテンプレートDTO
	 * ※親画面に返す
	 */
	@SubapplicationScope
	public MailProTemplateDto refMptDto;
	
/*----------------------------------------------*/
/* 保持項目(送信画面01606の情報)				*/
/*----------------------------------------------*/
	/**
	 * TO
	 */
	@SubapplicationScope
	public String mtToAddress;
	
	/**
	 * CC
	 */
	@SubapplicationScope
	public String mtCcAddress;
	
	/**
	 * Bcc
	 */
	@SubapplicationScope
	public String mtBccAddress;
	
	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subject;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;
	
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signature;
	
	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;
	
	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;
	
	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;
	
	/**
	 * CCで自分にメールを送信するかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean selfSendFlg;
	
	/**
	 * 開封確認要求フラグ
	 */
	@SubapplicationScope
	public boolean confirmOpenFlg;
	
	/**
	 * メールテンプレート番号
	 */
	@SubapplicationScope
	public Integer refMptNo;
	
	/**
	 * 転送フラグ
	 */
	@SubapplicationScope
	public boolean fwFlg;
	
	/**
	 * 返信フラグ
	 */
	@SubapplicationScope
	public boolean reFlg;
	
	/**
	 * 送信者のアプリNO
	 * 内容表示画面で設定される
	 */
	@SubapplicationScope
	public Integer initSendMpaNo;
	
	/**
	 * 下書きメールアプリ番号
	 */
	@SubapplicationScope
	public Integer ssmMpaNo;
	
	/**
	 * 下書きメール番号
	 */
	@SubapplicationScope
	public Integer ssmNo;
	
	/**
	 * 返信対象のメールを[処理済み]に設定するフラグ
	 */
	@SubapplicationScope
	public boolean reMailStatusChangeFlg;
	
	/**
	 * 選択署名No
	 * 01606 01620 01624 01626
	 */
	@SubapplicationScope
	public String selSignature;
	
/*----------------------------------------------*/
/* 保持項目(その他)								*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ番号
	 * ※詳細画面(01621)へ渡す
	 */
	@SubapplicationScope
	public Integer mptNo;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01620If;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01620If;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01620If;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01620If;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01620If;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.selListMpaNoItems = 
				this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), null, null );
		}
		
		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01621_VIEWID ) ) {
			this.saveAlreadyInputBody = true;
		}
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
//		super.prerender();
		this.clearMessages();
		
		// メールカテゴリリスト
		this.mptCatNoCondItems = 
			this.hmMailProAppLogic.getMpaFormList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );
		
		// メールテンプレートデータ検索
		this.searchMailTemplate( false );
		
		return null;
	}
	
	/**
	 * メールテンプレートデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailTemplate( final boolean initPageFlg ) {

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01620If ) ) {
			// デフォルトソートはテンプレ名称の昇順
			this.sortType01620If = HmConst.SORT_MPT_NAME_ASC;
		}
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma01620IfLogic.selectMptCnt( this.hansokuUserDto.getCompanyCd(), this.mptNameCond, this.mptCatNoCond );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.mptRefItems = 
			this.hmma01620IfLogic.selectMpt( this, this.hansokuUserDto.getCompanyCd() );
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01620If == null ? 0 : this.page01620If;
		this.clkPrevFlg = this.clkPrevFlg01620If == null ? false : this.clkPrevFlg01620If;
		this.clkNextFlg = this.clkNextFlg01620If == null ? false : this.clkNextFlg01620If;
		this.clkLastFlg = this.clkLastFlg01620If == null ? false : this.clkLastFlg01620If;
		this.lastPageNum = this.lastPageNum01620If == null ? 0 : this.lastPageNum01620If;
		
		this.page01620If = null;
		this.clkPrevFlg01620If = null;
		this.clkNextFlg01620If = null;
		this.clkLastFlg01620If = null;
		this.lastPageNum01620If = null;
	}
	
	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {
		
		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchMailTemplate(true);
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 親画面に渡すメンバを設定する
	 * @author Administrator
	 *
	 */
	public Class doSelMpt() {
		
		if( null == this.mptRefItems 
				|| 1 > this.mptRefItems.size() ) {
			return null;
		}
		
		MailProTemplateDto mptDto = 
			this.mptRefItems.get( this.mptRefIndex );
		
		mptDto.setSaveAlreadyInputBody( this.saveAlreadyInputBody );
		
		this.refMptDto = mptDto;
		
		this.selectedFlg = true;
		
		return null;
	}
	
	/**
	 * キャンセル
	 * @return
	 */
	public Class doCancel() {
		
		this.refMptDto = null;
		
		this.selectedFlg = true;
		
		return null;
	}
	
	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 */
	public Class doHmma01621() {
		
		MailProTemplateDto mptDto = this.mptRefItems.get( mptRefIndex );
		
		this.mptNo = mptDto.getMptNo();
		
		return Hmma01621Page.class;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01620IfPage.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMptRefrowStyleClass() {
		
		return (this.mptRefIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * テンプレート名クリック時 オンクリックイベント
	 */
	public String getmptNameLinksOnclick() {
		
		return "linkSubmit('hmma01620IfForm:mptRefItems:" + this.mptRefIndex + ":doHmma01621')";
	}
	
	/**
	 * ページ遷移リンク ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01620If','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01620If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksOnclick() {
		
		return "movePage016('01620If','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * 選択ボタン オンクリックイベント
	 * @return
	 */
	public String getdecideOnclick() {
		return "returnSelTemplate(" + this.mptRefIndex + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01620If','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01620If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * 選択ボタン押下時イベント設定
	 * @return
	 */
	public String getDoSelMptLinksOnclick() {
		
		return 	"linkSubmit('hmma01620IfForm:mptRefItems:" + this.mptRefIndex + ":doSelMpt');";
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return null;
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01620If = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01620If;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit01620If;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01620If = pageLimit;
    }
    
	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getPageBlockLimit(){
		
		//パラメータ取得
		Integer integerParam = 
			this.hmCommonLogic.getIntegerParam(
					null, 
					null, 
					"mt.ref.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		//パラメータ取得
		Integer integerParam = 
			this.hmCommonLogic.getIntegerParam(
					null, 
					null, 
					"mt.ref.page.limit");
		return integerParam.intValue();
	}
}
