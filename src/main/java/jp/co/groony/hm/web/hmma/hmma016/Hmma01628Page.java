/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailDataTransitionDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メールデータエクスポート
 * @author ootsubo
 *
 */
public class Hmma01628Page extends Hmma016Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * エクスポート項目フラグ（日時）
	 */
	@PageScope
	public boolean dateChk;
	/**
	 * エクスポート項目フラグ（差出人）
	 */
	@PageScope
	public boolean fromChk;
	/**
	 * エクスポート項目フラグ（宛先(TO)）
	 */
	@PageScope
	public boolean toChk;
	/**
	 * エクスポート項目フラグ（宛先(CC)）
	 */
	@PageScope
	public boolean ccChk;
	/**
	 * エクスポート項目フラグ（宛先(BCC)）
	 */
	@PageScope
	public boolean bccChk;
	/**
	 * エクスポート項目フラグ（件名）
	 */
	@PageScope
	public boolean subjectChk;
	/**
	 * エクスポート項目フラグ（本文）
	 */
	@PageScope
	public boolean bodyChk;
	/**
	 * エクスポート項目フラグ（担当者）
	 */
	@PageScope
	public boolean tantouChk;
	/**
	 * エクスポート項目フラグ（コメント）
	 */
	@PageScope
	public boolean commentChk;
	/**
	 * 受信・送信どちらのメールを
	 * インポートするのか判断する値
	 * 1：受信
	 * 2：送信
	 */
	@PageScope
	public String expMailFormat;
	/**
	 * エクスポート対象メールアプリ
	 */
	@PageScope
	@Required(target="doExport")
	public String expMpaNo;
	/**
	 * エクスポート対象メールアプリリスト
	 */
	@SubapplicationScope
	public List<FormListDto> expMpaNoItems;
	/**
	 * エクスポート対象メールフォルダ
	 */
	@PageScope
	@Required(target="doExport")
	public String expMpfNo;
	/**
	 * エクスポート対象メールフォルダリスト
	 */
	@SubapplicationScope
	public List<FormListDto> expMpfNoItems;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp exportDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String exportStatusName;
	/**
	 * エクスポート処理結果
	 */
	@PageScope
	public String exportResult;
	
	/**
	 * 最終エクスポートファイル名
	 */
	public String exportFileName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean expProgressDspFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma01628Logic hmma01628Logic;
	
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
		
		// 入力項目設定
		this.settingInputList();
		
		return null;
	}
	
	/**
	 * 入力項目設定
	 *
	 */
	private void settingInputList() {
		
		this.dateChk = true;
		this.fromChk = true;
		this.toChk = true;
		this.ccChk = true;
		this.bccChk = true;
		this.subjectChk = true;
		this.bodyChk = true;
		this.tantouChk = true;
		this.commentChk = true;
		
		// エクスポート対象のアプリリストを取得
		this.expMpaNoItems = 
			this.hmMailProAppLogic.getMpaFormList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );
		// 受信・送信設定の初期値(受信)
		this.expMailFormat = RECEIVE_DATA;
		// エクスポート先メールアプリの初期値(ジョイントメールで選択されているアプリ)
		if( null != this.selMpaNo ) {
			this.expMpaNo = this.selMpaNo.toString();
		}
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		// エクスポート元フォルダリスト
		if( null != this.expMpaNoItems && 0 < this.expMpaNoItems.size() ) {
			// エクスポート元のフォルダリストの初期値を設定
			this.expMpfNoItems = 
				this.hmMailProFolderLogic.getMpfList( 
						this.hansokuUserDto.getCompanyCd(), 
						this.expMpaNo != null ? Integer.valueOf( this.expMpaNo ) : Integer.valueOf( this.expMpaNoItems.get(0).getValue() ), 
						true == RECEIVE_DATA.equals( this.expMailFormat ) ? HmConst.MP_STD_FOLDER_SEND : HmConst.MP_STD_FOLDER_REC );
		}

		// 画面表示項目を設定
		MailDataTransitionDto mailDataTransitionDto = 
			this.hmMailDataIOLogic.selectMailDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.exportStatusName = mailDataTransitionDto.getMailExportStatusName();
		this.exportDatetime = mailDataTransitionDto.getMailExportDatetime();
		this.exportResult = mailDataTransitionDto.getMailExportResult();
		
		// プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if( null != mailDataTransitionDto 
				&& ( HmConst.MAIL_IMPEXP_STS_IN.equals( mailDataTransitionDto.getMailExportStatus() ) 
						|| HmConst.MAIL_IMPEXP_STS_INDICATE.equals( mailDataTransitionDto.getMailExportStatus() ) ) ) {
			// ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}
		
		// 過去にCSV出力を行ったかどうか(出力されたCSVファイルが存在するかどうか)
		boolean exsistsCsvFile = 
			this.hmMailDataIOLogic.isExistMailExportFile( this.getHansokuUserDto().getCompanyCd() );
		if( true == exsistsCsvFile ) {
			this.exportFileName = HmConst.MAIL_EXPORT_FNAME;
		}
		
		return null;
	}
	
	/**
	 * エクスポート
	 * @throws IOException 
	 */
	public Class doExport() throws IOException{
		
		this.hmma01628Logic.mailExport(this);
		
		return null;
	}
	
	/**
	 * エクスポートファイルのダウンロード
	 * @throws IOException 
	 * @throws IOException 
	 */
	public Class doDownload() throws IOException {
		
		// 物理パスの生成
		String filePath = 
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.getHansokuUserDto().getCompanyCd() + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_EXPORT_FNAME;
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );
		
		return null;
	}
	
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
	 * 選択されたアプリに対するフォルダリストの設定
	 * @return
	 */
	public List<FormListDto> ajaxCreateMpfList() {
		
		// フォルダリスト取得
		this.expMpfNoItems = 
				this.hmMailProFolderLogic.getMpfList( 
						this.hansokuUserDto.getCompanyCd(), 
						Integer.valueOf( this.expMpaNo ), 
						true == RECEIVE_DATA.equals( this.expMailFormat ) ? HmConst.MP_STD_FOLDER_SEND : HmConst.MP_STD_FOLDER_REC );
		
		return this.expMpfNoItems;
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
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ダウンロードボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException 
	 */
	public String getDoDownloadLinkClass() throws IOException {

		if( this.hmMailDataIOLogic.isExistMailExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
			// エクスポートファイルが存在する場合に有効。
			return "btn btn_6c";
		} else {
			return "btn btn_6c_disabled";
		}
	}
	
	/**
	 * ダウンロードボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoDownloadDisabled() throws IOException {

		if( this.hmMailDataIOLogic.isExistMailExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
			// エクスポートファイルが存在する場合に有効。
			return false;
		} else {
			return true;
		}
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
						return 	"selectMpf('hmma01628Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01628Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01628Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01628Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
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
