/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailDataTransitionDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メールデータインポート
 * @author ootsubo
 *
 */
public class Hmma01627Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01627Logic hmma01627Logic;
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 文字コード
	 */
	@PageScope
	@Required(target="doImport")
	public String impCharset;
	/**
	 * 文字コードリスト
	 */
	@SubapplicationScope
	public List<FormListDto> impCharsetItems;
//	/**
//	 * インポートタイプ
//	 */
//	@PageScope
//	@Required(target="doImport")
//	public String impType;
//	/**
//	 * インポートタイプリスト
//	 */
//	@PageScope
//	public List<FormListDto> impTypeItems;
	/**
	 * 受信・送信どちらのメールを
	 * インポートするのか判断する値
	 * 1：受信
	 * 2：送信
	 */
	@PageScope
	public String impMailFormat;
	/**
	 * インポート先メールアプリ
	 */
	@PageScope
	@Required(target="doImport")
	public String impMpaNo;
	/**
	 * インポート先メールアプリリスト
	 */
	@SubapplicationScope
	public List<FormListDto> impMpaNoItems;
	/**
	 * インポート先メールフォルダ
	 */
	@PageScope
	@Required(target="doImport")
	public String impMpfNo;
	/**
	 * インポート先メールフォルダリスト
	 */
	@SubapplicationScope
	public List<FormListDto> impMpfNoItems;
	/**
	 * アップロードファイル
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * インポートデータファイル形式
	 */
	@PageScope
	@Required(target="doImport")
	public String importDataFormat;
	/**
	 * インポートデータファイル形式リスト
	 */
	@SubapplicationScope
	public List<FormListDto> importDataFormatItems;
	/**
	 * 状況コード
	 */
	@PageScope
	@Required(target="doImport")
	public String impMpsNo;
	/**
	 * 状況リスト
	 */
	@SubapplicationScope
	public List<FormListDto> impMpsNoItems;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 最終インポートファイル名
	 */
	@PageScope
	public String importFile;
	/**
	 * インポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp importDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String importStatusName;
	/**
	 * インポート処理結果
	 */
	@PageScope
	public String importResult;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean impProgressDspFlg;
	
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
		
		// 入力項目設定
		this.settingInputList();
		
		return null;
	}
	
	/**
	 * 入力項目設定
	 *
	 */
	private void settingInputList() {
		
		// 文字コードリストを取得
		this.impCharsetItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_IMPORT_CHARSET );
		// インポート先のアプリリストを取得
		this.impMpaNoItems = 
			this.hmMailProAppLogic.getMpaFormList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );
		// 受信・送信設定の初期値(受信)
		this.impMailFormat = RECEIVE_DATA;
		// インポート先メールアプリの初期値(ジョイントメールで選択されているアプリ)
		if( null != this.selMpaNo ) {
			this.impMpaNo = this.selMpaNo.toString();
		}
		// インポートデータファイル形式リストを取得
		this.importDataFormatItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_IMPORT_DATA_OUT_MAILER );
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// メール状況リスト取得
		Integer targetMpa = 
			this.impMpaNo == null ? Integer.valueOf( this.impMpaNoItems.get( 0 ).getValue() ) : Integer.valueOf( this.impMpaNo ) ;
		this.impMpsNoItems =
			this.hmMailProStatLogic.getMpsList( this.hansokuUserDto.getCompanyCd(), targetMpa, null );
//		this.impMpsNoItems.set( 0, new FormListDto( "設定しない", "NOT_SET" ) );
		this.impMpsNoItems.add( 0, new FormListDto( "設定しない", "NOT_SET" ) );
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		// インポート先フォルダリスト
		if( null != this.impMpaNoItems && 0 < this.impMpaNoItems.size() ) {
			// インポート先のフォルダリストの初期値を設定
			this.impMpfNoItems = 
				this.hmMailProFolderLogic.getMpfList( 
						this.hansokuUserDto.getCompanyCd(), 
						this.impMpaNo != null ? Integer.valueOf( this.impMpaNo ) : Integer.valueOf( this.impMpaNoItems.get(0).getValue() ), 
						true == RECEIVE_DATA.equals( this.impMailFormat ) ? HmConst.MP_STD_FOLDER_SEND : HmConst.MP_STD_FOLDER_REC );
		}
		
		//画面表示項目を設定
		MailDataTransitionDto mailDataTransitionDto = 
			this.hmMailDataIOLogic.selectMailDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.importStatusName = 
			true == GrStr.isBlank( mailDataTransitionDto.getMailImportStatusName() ) ? "" : mailDataTransitionDto.getMailImportStatusName();
		this.importFile = mailDataTransitionDto.getMailImportFile();
		this.importDatetime = mailDataTransitionDto.getMailImportDatetime();
		this.importResult = mailDataTransitionDto.getMailImportResult();
		
		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != mailDataTransitionDto 
				&& (HmConst.MAIL_IMPEXP_STS_IN.equals( mailDataTransitionDto.getMailImportStatus() )
						|| HmConst.MAIL_IMPEXP_STS_INDICATE.equals( mailDataTransitionDto.getMailImportStatus() ) ) ) {
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}
		
		return null;
	}
	
	/**
	 * インポート
	 * @throws IOException 
	 */
	public Class doImport() throws IOException {
		
		this.hmma01627Logic.mailImport( this );
		
		return null;
	}
	
	/**
	 * 選択されたアプリに対するフォルダリストの設定
	 * @return
	 */
	public List<FormListDto> ajaxCreateMpfList() {
		
		// フォルダリスト取得
		this.impMpfNoItems = 
				this.hmMailProFolderLogic.getMpfList( 
						this.hansokuUserDto.getCompanyCd(), 
						Integer.valueOf( this.impMpaNo ), 
						true == RECEIVE_DATA.equals( this.impMailFormat ) ? HmConst.MP_STD_FOLDER_SEND : HmConst.MP_STD_FOLDER_REC );
		
		return this.impMpfNoItems;
	}
	
	/**
	 * 選択されたアプリに対する状態リストの設定
	 * @return
	 */
	public List<FormListDto> ajaxCreateMpsList() {
		
		// フォルダリスト取得
		this.impMpsNoItems = 
				this.hmMailProStatLogic.getMpsList( this.hansokuUserDto.getCompanyCd(), Integer.valueOf( this.impMpaNo ), null );
		
		this.impMpsNoItems.set( 0, new FormListDto( "設定しない", "NOT_SET" ) );
		
		return this.impMpsNoItems;
	}
	
	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException 
	 */
	public MailDataTransitionDto ajaxGetProgress() throws IOException{
		
		MailDataTransitionDto dto = this.hmMailDataIOLogic.selectMailDataTransition( this.getHansokuUserDto().getCompanyCd() );
		
		return dto;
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
	
/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/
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
						return 	"selectMpf('hmma01627Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01627Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01627Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01627Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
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
}
