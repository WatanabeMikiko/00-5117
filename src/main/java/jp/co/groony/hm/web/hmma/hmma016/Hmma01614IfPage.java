/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.logic.KokyakuLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;



/**
 * アドレス選択
 * @author ootsubo
 *
 */
public class Hmma01614IfPage extends Hmma016Page {
	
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
	public transient Hmma01614IfLogic hmma01614IfLogic;
	
	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;
	
	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;
	
/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * TO
	 */
	@PageScope
	public String mtToAddressAdd;
	
	/**
	 * CC
	 */
	@PageScope
	public String mtCcAddressAdd;
	
	/**
	 * Bcc
	 */
	@PageScope
	public String mtBccAddressAdd;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaNameCond;
	
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddressCond;
	
	/**
	 * メールグループコード
	 */
	@SubapplicationScope
	public String kyaMailGrpCd;
	
	/**
	 * 顧客グループリスト
	 */
	@PageScope
	public List<FormListDto> kyaMailGrpCdItems;
	
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01614IfItems;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01614IfIndex;
	
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客リストインデックス
	 */
	public int kyaIndex;

	/**
	 * 顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> kyaItems;
	
	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;
	
	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;
	
/*----------------------------------------------*/
/* 保持項目(送信画面01606の情報)				*/
/*----------------------------------------------*/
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
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01614If;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01614If;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01614If;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01614If;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01614If;
	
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
		
		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// メールグループリスト
		this.kyaMailGrpCdItems = 
			this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );
		
		// １ページのデータ件数リストの設定
		this.pageLimit01614IfItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );
		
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
		
		// 顧客データ検索
		this.searchKokyaku( false );
		
		return null;
	}
	
	/**
	 * 顧客一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchKokyaku( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma01614IfLogic.selectKokyakuCnt( this, this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.kyaItems = 
			this.hmma01614IfLogic.selectKokyaku( this, this.hansokuUserDto.getCompanyCd() );
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01614If == null ? 0 : this.page01614If;
		this.clkPrevFlg = this.clkPrevFlg01614If == null ? false : this.clkPrevFlg01614If;
		this.clkNextFlg = this.clkNextFlg01614If == null ? false : this.clkNextFlg01614If;
		this.clkLastFlg = this.clkLastFlg01614If == null ? false : this.clkLastFlg01614If;
		this.lastPageNum = this.lastPageNum01614If == null ? 0 : this.lastPageNum01614If;
		
		this.page01614If = null;
		this.clkPrevFlg01614If = null;
		this.clkNextFlg01614If = null;
		this.clkLastFlg01614If = null;
		this.lastPageNum01614If = null;
	}
	
	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {
		
		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchKokyaku(true);
		
		return null;
	}
	
	/**
	 * 宛先(TO)追加ボタン処理
	 * @return
	 */
	public Class doAddTo() {
		
		if( null == kyaItems || 1 > kyaItems.size() ) {
			return null;
		}
		
		KokyakuDto kyaDto = 
			this.kyaItems.get( this.kyaIndex );
		
		String name = kyaDto.getKyaName();
		String address = "<" + kyaDto.getKyaMailAddress() + ">;";
		
		if( null == this.mtToAddressAdd ) {
			this.mtToAddressAdd = name + address;
		} else {
			this.mtToAddressAdd += name + address;
		}
		
		return null;
	}
	
	/**
	 * 宛先(CC)追加ボタン処理
	 * @return
	 */
	public Class doAddCc() {
		
		if( null == kyaItems || 1 > kyaItems.size() ) {
			return null;
		}
		
		KokyakuDto kyaDto = 
			this.kyaItems.get( this.kyaIndex );
		
		String name = kyaDto.getKyaName();
		String address = "<" + kyaDto.getKyaMailAddress() + ">;";
		
		if( null == this.mtCcAddressAdd ) {
			this.mtCcAddressAdd = name + address;
		} else {
			this.mtCcAddressAdd += name + address;
		}
		
		return null;
	}
	
	/**
	 * 宛先(BCC)追加ボタン処理
	 * @return
	 */
	public Class doAddBcc() {
		
		KokyakuDto kyaDto = 
			this.kyaItems.get( this.kyaIndex );
		
		String name = kyaDto.getKyaName();
		String address = "<" + kyaDto.getKyaMailAddress() + ">;";
		
		if( null == this.mtBccAddressAdd ) {
			this.mtBccAddressAdd = name + address;
		} else {
			this.mtBccAddressAdd += name + address;
		}
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit01614IfItems.get( this.pageLimit01614IfIndex );
		
		this.pageLimit01614If = formListDto.getValue();
		
		this.doSearch();
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01614IfPage.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getkyarowStyleClass() {
		return (this.kyaIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * ページ遷移リンク ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01614If','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01614If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksOnclick() {
		
		return "movePage016('01614If','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * To追加ボタンオンクリックイベント
	 * @return
	 */
	public String getDoAddToLinksOnclick() {
		
		return"linkSubmit('hmma01614IfForm:kyaItems:" + this.kyaIndex + ":doAddTo');";
	}
	
	/**
	 * Cc追加ボタンオンクリックイベント
	 * @return
	 */
	public String getDoAddCcLinksOnclick() {
		
		return"linkSubmit('hmma01614IfForm:kyaItems:" + this.kyaIndex + ":doAddCc');";
	}
	
	/**
	 * Bcc追加ボタンオンクリックイベント
	 * @return
	 */
	public String getDoAddBccLinksOnclick() {
		
		return"linkSubmit('hmma01614IfForm:kyaItems:" + this.kyaIndex + ":doAddBcc');";
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('hmma01614IfForm:pageLimit01614IfItems:" + this.pageLimit01614IfIndex + ":doSelectPageLimit');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit01614IfItems.get( this.pageLimit01614IfIndex );
		
		if( null == this.pageLimit01614If ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit01614If ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		
		return null;
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01614If = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01614If;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit01614If;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01614If = pageLimit;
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
					"address.ref.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		//パラメータ取得
//		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "address.ref.page.limit");
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma016.mail.default.page.limit");
		return integerParam.intValue();
	}
}
