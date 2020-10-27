/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;



/**
 * 未送信メール一覧
 * @author ootsubo
 *
 */
public class Hmma01625Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01625";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01625Logic hmma01625Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01625Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01625Index;
		
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * 下書きメール一覧リストインデックス
	 */
	public int saveMailDataIndex;

	/**
	 * 下書きメール一覧リスト
	 */
	@PageScope
	public List<SaveSendMailDto> saveMailDataItems;
	
	/**
	 * 画面入力用削除フラグ
	 */
	@PageScope
	public boolean chkFlgInput;
	
	/**
	 * 日時(文字列)
	 */
	@PageScope
	public String regDateStr;
	
	/**
	 * 添付ファイル有無フラグ
	 */
	@PageScope
	public boolean ssmAppendFlg;
	
	/**
	 * 件名
	 */
	@PageScope
	public String ssmSubject;
	
	/**
	 * 件名有無フラグ
	 */
	@PageScope
	public boolean subjectFlg;
	
	/**
	 * 宛先名
	 */
	@PageScope
	public String smtName;
	
	/**
	 * 宛先メールアドレス
	 */
	@PageScope
	public String smtAddress;
	
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 送信画面に渡す項目(01606)					*/
/*----------------------------------------------*/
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
	 * 下書きメールの添付ファイル有無
	 */
	@SubapplicationScope
	public boolean saveAppendFlg;
	
	/**
	 * FROMアプリ番号
	 */
	@SubapplicationScope
	public String fromMpaNo;
	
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
	@Required(target="doSendMail")
	public String subject;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;
	
	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;
	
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
	 * 署名
	 */
	@SubapplicationScope
	public String signature;
	
	/**
	 * 返信フラグ
	 */
	@SubapplicationScope
	public boolean reFlg;
	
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
	public Integer page01625;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01625;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01625;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01625;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01625;
		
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
		
		// １ページのデータ件数リストの設定
		this.pageLimit01625Items = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );
		
		// 下書きデータ検索
		this.searchDraftData( false );
		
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
		super.prerender();
		
		// フォルダデータ取得
		this.mpfRowItems = 
			this.hmma01625Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		
		// メール送信に失敗した際のメッセージ表示
		if( false == GrStr.isBlank( this.mailSendErrorMsgNo ) ) {
			FacesMessageUtil.addInfoMessage( this.mailSendErrorMsgNo );
			this.mailSendErrorMsgNo = null;
		}
		
		return null;
	}
	
	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {
		
		this.searchDraftData( true );
		
		return null;
	}
	
	/**
	 * メール下書き一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchDraftData( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01625 ) ) {
			// デフォルトソートはテ登録日付の降順
			this.sortType01625 = HmConst.SORT_MP_DATE_DESC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma01625Logic.selectDraftCnt( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.saveMailDataItems = 
			this.hmma01625Logic.selectDraft( this, this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01625 == null ? 0 : this.page01625;
		this.clkPrevFlg = this.clkPrevFlg01625 == null ? false : this.clkPrevFlg01625;
		this.clkNextFlg = this.clkNextFlg01625 == null ? false : this.clkNextFlg01625;
		this.clkLastFlg = this.clkLastFlg01625 == null ? false : this.clkLastFlg01625;
		this.lastPageNum = this.lastPageNum01625 == null ? 0 : this.lastPageNum01625;
		
		this.page01625 = null;
		this.clkPrevFlg01625 = null;
		this.clkNextFlg01625 = null;
		this.clkLastFlg01625 = null;
		this.lastPageNum01625 = null;
	}
	
	/**
	 * 削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +												// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +													// 一覧検索条件
				"mpfRowItems,mpfColItems," +										// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +		// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +		// メール一覧のページ情報
				"pageNum01625,pageLimit01625,sortType01625," +						// 下書き一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doDelete() throws Exception {
		
		// データ削除
		int cnt = this.hmma01625Logic.doDelete( 
				this.hansokuUserDto.getCompanyCd(), 
				this.saveMailDataItems );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );
		
		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.searchDraftData( false );
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit01625Items.get( this.pageLimit01625Index );
		
		this.pageLimit01625 = formListDto.getValue();
		
		this.doSearch();
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01600() throws IOException {
		
		return Hmma01600Page.class;
	}
	
	/**
	 * メール送信ページへの遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// メール一覧のページ情報
				"pageNum01625,pageLimit01625,sortType01625," +								// 下書きメール一覧のページ情報
				"ssmMpaNo,ssmNo,saveAppendFlg," +											// 以下、送信画面に渡す値
				"fromMpaNo,mtToAddress,mtCcAddress,mtBccAddress," +
				"subject,smdText,attachFileNameItems,selfSendFlg,signature,reFlg,smdFlg,reMailStatusChangeFlg,mdNo," +
				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")				
	public Class doHmma01606() throws IOException {
		
		if( null == this.saveMailDataItems.get( this.saveMailDataIndex ) ) {
			return null;
		}
		SaveSendMailDto ssmDto = 
			this.saveMailDataItems.get( this.saveMailDataIndex );
		
	   	// メール情報格納ディレクトリパス
    	String saveMailDir = 
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			ssmDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			ssmDto.getMpaNo() +
    		File.separator +
    		HmConst.SAVE_MAIL_FOLDER_NAME +
    		File.separator + 
    		ssmDto.getSsmNo();
		// メール情報格納xmlファイルからメール情報を取得
    	if( false == GrFile.isExistFile( saveMailDir + File.separator + ssmDto.getSsmNo() + ".xml" ) ) {
    		throw new SRuntimeException( "Iapp1168" );
    	}
		MailInfoDto miDto = 
			(MailInfoDto)GrFile.deserialize( saveMailDir + File.separator + ssmDto.getSsmNo() + ".xml" );
		
		// 送信画面に渡す情報設定
		this.ssmMpaNo = ssmDto.getMpaNo();
		this.ssmNo = ssmDto.getSsmNo();
		this.saveAppendFlg = ssmDto.isSsmAppendFlg();
		this.fromMpaNo = ssmDto.getMpaNo().toString();
		this.mtToAddress = miDto.getSaveMailTo();
		this.mtCcAddress = miDto.getSaveMailCc();
		this.mtBccAddress = miDto.getSaveMailBcc();
		this.subject = ssmDto.getSsmSubject();
//		this.smdText = miDto.getBody();
//		this.signature = ssmDto.getSsmSignature();
//		if( true == SMD_SEND_FORMAT_TEXT.equals( ssmDto.getSsmMailFormat() ) ) {
//			this.smdBodyText = miDto.getBody();
//			this.signatureText = ssmDto.getSsmSignature();
//		} else {
//			this.smdBodyHtml = miDto.getBody();
//			this.signatureHtml = ssmDto.getSsmSignature();
//		}
    	// 本文内容取得
		String bodyTextFilePath = saveMailDir + File.separator + ssmDto.getSsmNo() + ".txt";
		boolean isTextFile = GrFile.isExistFile( bodyTextFilePath );
		if( true == isTextFile ) {
			this.smdBodyText = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
			this.signatureText = ssmDto.getSsmSignature();
		}
		String bodyHtmlFilePath = saveMailDir + File.separator + ssmDto.getSsmNo() + ".html";
		boolean isHtmlFile = GrFile.isExistFile( bodyHtmlFilePath );
		if( true == isHtmlFile ) {
			this.smdBodyHtml = GrFile.getTextFile( bodyHtmlFilePath, "utf-8" );
			this.signatureHtml = ssmDto.getSsmSignature();
		}
		if( false == isTextFile && false == isHtmlFile ) {
			if( true == SMD_SEND_FORMAT_TEXT.equals( ssmDto.getSsmMailFormat() ) ) {
				this.smdBodyText = miDto.getBody();
				this.signatureText = ssmDto.getSsmSignature();
			} else {
				this.smdBodyHtml = miDto.getBody();
				this.signatureHtml = ssmDto.getSsmSignature();
			}
		}
		
		this.selfSendFlg = ssmDto.isSelfSendFlg();
		this.reFlg = ssmDto.isReFlg();
		this.smdFlg = ssmDto.isSmdFlg();
		this.reMailStatusChangeFlg = ssmDto.isReMailStatusChangeFlg();
		this.mdNo = ssmDto.getReMdNo();
		this.smdTxtFormat = ssmDto.getSsmMailFormat();
		
		// 添付ファイル
		this.attachFileNameItems = 
			GrFile.getFileNameListInDir( saveMailDir + File.separator + HmConst.ATTACH_FOLDER_NAME );
		
		return Hmma01606Page.class;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01625Page.class;
	}
	
/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * 日時ソートボタン処理
	 * @return
	 */
	public Class doMailDateSort() {
		
		// データ検索
		this.sortType01625 = 
			true == HmConst.SORT_MP_DATE_ASC.equals( this.sortType01625 ) ? HmConst.SORT_MP_DATE_DESC : HmConst.SORT_MP_DATE_ASC;
		this.searchDraftData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 件名ソートボタン処理
	 * @return
	 */
	public Class doSubjectSort() {
		
		// データ検索
		this.sortType01625 = 
			true == HmConst.SORT_MP_SUBJECT_ASC.equals( this.sortType01625 ) ? HmConst.SORT_MP_SUBJECT_DESC : HmConst.SORT_MP_SUBJECT_ASC;
		this.searchDraftData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 宛先ソートボタン処理
	 * @return
	 */
	public Class doNameSort() {
		
		// データ検索
		this.sortType01625 = 
			true == HmConst.SORT_MP_NAME_ASC.equals( this.sortType01625 ) ? HmConst.SORT_MP_NAME_DESC : HmConst.SORT_MP_NAME_ASC;
		this.searchDraftData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsaveMailDatarowStyleClass() {
		return (this.saveMailDataIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * 日時ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getmailDateSortAscStyle() {

		return true == HmConst.SORT_MP_DATE_ASC.equals( this.sortType01625 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 日時ソート（降順）表示・非表示
	 * @return
	 */
	public String getmailDateSortDescStyle() {

		return true == HmConst.SORT_MP_DATE_DESC.equals( this.sortType01625 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 件名ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getsubjectSortAscStyle() {

		return true == HmConst.SORT_MP_SUBJECT_ASC.equals( this.sortType01625 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 件名ソート（降順）表示・非表示
	 * @return
	 */
	public String getsubjectSortDescStyle() {

		return true == HmConst.SORT_MP_SUBJECT_DESC.equals( this.sortType01625 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 宛先アドレスソート（昇順）表示・非表示 
	 * @return
	 */
	public String getnameSortAscStyle() {

		return true == HmConst.SORT_MP_NAME_ASC.equals( this.sortType01625 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 *宛先アドレスソート（降順）表示・非表示
	 * @return
	 */
	public String getnameSortDescStyle() {

		return true == HmConst.SORT_MP_NAME_DESC.equals( this.sortType01625 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * フォルダクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpfLinksOnclick() {
		
		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {
			
			MailProFolderRowDto mpfRowDto = 
				this.mpfRowItems.get( this.mpfRowIndex );
			
			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {
				
				MailProFolderDto mpfColDto = 
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );
				
				if( null != mpfColDto ) {
					
					if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mpfColDto.getMpfName() ) ) {
						return 	"selectYetSendFolder();";
					} else {
						return 	"selectMpf('hmma01625Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01625Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01625Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01625','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01625','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01625','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01625','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage016('01625','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage016('01625','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01625Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit01625Items.get( this.pageLimit01625Index );
		
		if( Integer.parseInt( this.pageLimit01625 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01625Form:pageLimit01625Items:" + this.pageLimit01625Index + ":doSelectPageLimit');";
	}
	
	/**
	 * 編集するボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma01606LinksOnclick() {
		
		return "linkSubmit('includeChildBody:hmma01625Form:saveMailDataItems:" + this.saveMailDataIndex + ":doHmma01606');";
	}
	
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01625 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01625;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit01625;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01625 = pageLimit;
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
