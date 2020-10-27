/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;


/**
 * メール内容の表示画面 (送信履歴から選択されたメール内容)
 * @author ootsubo
 *
 */
public class Hmma01608Page extends Hmma016MailDetailPage {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma016_hmma01608";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
		
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ajaxパラメータ								*/
/*----------------------------------------------*/
	/**
	 * 一覧内のメールインデックス
	 */
	public Integer selSmdHistIndexAjaxParam;
	
	/**
	 * 一覧の1ページ内表示件数
	 */
	public String pageLimit01604AjaxParam;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 画面権限チェック
	 *
	 */
	protected void checkAuthority() throws Exception {
		
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ){
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}
	}
	
	/**
	 * 画面遷移制御項目設定
	 */
	protected void setDispInfo() {
		
		// [前のメール]・[次のメール]リンク表示設定
		if( 0 == this.selSmdHistIndex ) {
			this.prevDispFlg = true;
		} else {
			this.prevDispFlg = false;
		}
		if( this.selSmdHistIndex + 1 == this.smdHistAllCnt ) {
			this.nextDispFlg = true;
		} else {
			this.nextDispFlg = false;
		}
	}
	
	/**
	 * 表示対象のメール番号取得
	 * @return
	 */
	protected boolean getMailNo() {
		
		if( null == this.smdNo ) {
//			throw new NullPointerException();
			return false;
		}
		
		this.mailNo = this.smdNo;
		
		return true;
	}
	
	/**
	 * 更新処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailAddressDisp," +										// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"errorMsgNo")
	public Class doUpdate() throws Exception {
		
		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}
		
		// 更新
		int ret = this.hmma016MailDetailLogic.updMailData( this, this.hansokuUserDto );
		if( -100 == ret ) {
			this.errorMsgNo = "Wapp0001";
			return null;
		}
		
		// 送信履歴画面に遷移
		return Hmma01604Page.class;
	}
	
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailAddressDisp," +										// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"errorMsgNo")
	public Class doUpdateStat() throws Exception {
		
		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}
		
		// 更新
		int ret = this.hmma016MailDetailLogic.updMailDataStat( this, this.hansokuUserDto );
		if( -100 == ret ) {
			this.errorMsgNo = "Wapp0001";
			return null;
		}
		
		// 一覧画面に遷移
		return Hmma01604Page.class;
	}
	
	/**
	 * メール送信画面での送信者の初期値を設定する
	 *
	 */
	protected void setInitSendMpaNo() {
		
		this.initSendMpaNo = this.selMpaNo;
	}
	
	/**
	 * メール削除
	 *
	 */
	public Class doDelete() throws Exception {
		
		// データ削除
		int cnt = this.hmma016MailDetailLogic.deleteMailData( this, this.hansokuUserDto ); 
		if( -100 == cnt ) {
			this.errorMsgNo = "Wapp0001";
			return null;
		}
		
		if( true == this.hmma016MailDetailLogic.isMoveDustBox() ) {
			this.messageId = "Iapp1165";
		} else {
			this.messageId = "Iapp0001";
		}
		
		// 削除後の処理
		Class ret = this.afterDelete();
		
		return ret;
	}
	
	/**
	 * 削除後の処理
	 *
	 */
	private Class afterDelete() throws IOException {
		
		if( 0 == this.smdHistAllCnt ) {
			this.messageId = null;
			return Hmma01604Page.class;
		}
		
		MailDataDto smdDto = new MailDataDto();
		
		if( this.selSmdHistIndex < this.smdHistAllCnt ) {
			
			MailStdDataDto msdDto = 
				this.hmma016MailDetailLogic.selectMailDataByInputCond( this, this.hansokuUserDto.getCompanyCd(), this.selSmdHistIndex );
			if( null == msdDto ) {
				return Hmma01600Page.class;
			}
			smdDto = 
				this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), msdDto.getMdNo(), msdDto.isSmdFlg() );
			if( null == mdDto ) {
				return Hmma01600Page.class;
			}
		} else {
			this.messageId = null;
			return Hmma01604Page.class;
		}
		
		this.smdFlg = true;
		this.smdNo = smdDto.getMdNo();
		
		// 一覧画面遷移時のページ番号設定
		if( this.selRmdHistIndex >= ( Integer.parseInt( this.pageLimit01604 ) * this.pageNum01604 ) ) {
			this.pageNum01604++;
		}
		
		return Hmma01608Page.class;
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {
		
		this.selAttacheFileNameIndex = this.attachFileNameIndex;
		
		if( null == this.attachFileNameItems
				|| 1 > this.attachFileNameItems.size() ) {
//			throw new SRuntimeException( "Iapp1168" );
			this.errorMsgNo = "Iapp1168";
			return null;
		}
		
		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}
		
		String attachFilePath = 
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.mdDto.getMpaNo() +
			File.separator +
			this.mdDto.getMpfNo() +
			File.separator +
			this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo +
    		File.separator +
    		HmConst.ATTACH_FOLDER_NAME;
		
		// ファイル名
		String fileName = this.attachFileNameItems.get( this.selAttacheFileNameIndex );
		if( true == GrFile.isExistFile( attachFilePath + File.separator + URLEncoder.encode( fileName, "utf-8" ) ) ) {
			fileName = URLEncoder.encode( fileName, "utf-8" );
		}
		try {
			this.makeDlFileStream( attachFilePath, fileName );
		} catch( FileNotFoundException e ) {
//			throw new SRuntimeException( "Iapp1168" );
			this.errorMsgNo = "Iapp1168";
			return null;
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma01608Page.class;
	}
	
	/**
	 * 本文格納テキストファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doDownloadBodyTextFile() throws IOException {
		
		// ファイル名
//		String extention = this.dispHtmlMail == true ? ".html" : ".txt";
		String extention = ".txt";
		String fileName = this.mailNo + extention;
		
		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}
		
		String filePath = 
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.mdDto.getMpaNo() +
			File.separator +
			this.mdDto.getMpfNo() +
			File.separator +
			this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo;
		
		try {
			File fileToDownload = new File( filePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
//			throw new SRuntimeException( "Iapp1168" );
			this.errorMsgNo = "Iapp1168";
			return null;
		}
		
		this.dlFile( fileName, filePath );
		
		return Hmma01608Page.class;
	}
	
	/**
	 * 参照しているメールの行番号をセッションに保持
	 * @return
	 */
	public void ajaxSetListSelectIdx() throws IOException {
		
		try {
			int num = this.selSmdHistIndexAjaxParam / ( Integer.parseInt( this.pageLimit01604AjaxParam ) );
			int ret = this.selSmdHistIndexAjaxParam - ( ( Integer.parseInt( this.pageLimit01604AjaxParam ) * num ) );
			this.session.setAttribute( LIST_SELECT_IDX_01604, ret );
		} catch( Exception e ) {
			this.session.setAttribute( LIST_SELECT_IDX_01604, null );
		}
		
		return;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 前のメール内容表示ボタン(画面上部)処理
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevMailTop() throws IOException {
		
		this.setPrevMail();
		
		return Hmma01608Page.class;
	}
	
	/**
	 * 次のメール内容表示ボタン(画面上部)処理
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doNextMailTop() throws IOException {
		
		this.setNextMail();
		
		return Hmma01608Page.class;
	}
	
	/**
	 * 前のメール内容表示ボタン(画面下部)処理
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevMailBottom() throws IOException {
		
		this.setPrevMail();
		
		return Hmma01608Page.class;
	}
	
	/**
	 * 次のメール内容表示ボタン(画面下部)処理
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doNextMailBottom() throws IOException {
		
		this.setNextMail();
		
		return Hmma01608Page.class;
	}
	
	/**
	 * 前のメール内容設定
	 *
	 */
	public void setPrevMail() throws IOException {
		
		MailDataDto smdDto = new MailDataDto();
		
		this.selSmdHistIndex = this.selSmdHistIndex - 1;
		
		if( 0 <= this.selSmdHistIndex
				&& this.selSmdHistIndex < this.smdHistAllCnt ) {
			
			MailStdDataDto msdDto = 
				this.hmma016MailDetailLogic.selectSmdByInputCond( this, this.hansokuUserDto.getCompanyCd() );
			if( null == msdDto ) {
				return;
			}
			smdDto = 
				this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), msdDto.getMdNo(), msdDto.isSmdFlg() );
			if( null == smdDto ) {
				return;
			}
		}
		
		this.smdFlg = true;
		this.smdNo = smdDto.getMdNo();
		
		// 一覧画面遷移時のページ番号設定
		if( this.selSmdHistIndex < ( Integer.parseInt( this.pageLimit01604 ) * ( this.pageNum01604 -1 ) ) ) {
			if( 2 <= this.pageNum01604 ) {
				this.pageNum01604--;
			}
		}
	}
	
	/**
	 * 次のメール内容設定
	 *
	 */
	public void setNextMail() throws IOException {
		
		MailDataDto smdDto = new MailDataDto();
		
		this.selSmdHistIndex = this.selSmdHistIndex + 1;
		
		if( this.selSmdHistIndex < this.smdHistAllCnt ) {
			
			MailStdDataDto msdDto = 
				this.hmma016MailDetailLogic.selectSmdByInputCond( this, this.hansokuUserDto.getCompanyCd() );
			if( null == msdDto ) {
				return;
			}
			smdDto = 
				this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), msdDto.getMdNo(), msdDto.isSmdFlg() );
			if( null == smdDto ) {
				return;
			}
		}
		
		this.smdFlg = true;
		this.smdNo = smdDto.getMdNo();
		
		// 一覧画面遷移時のページ番号設定
		if( this.selSmdHistIndex >= ( Integer.parseInt( this.pageLimit01604 ) * this.pageNum01604 ) ) {
			this.pageNum01604++;
		}
	}
	
	/**
	 * [送信履歴へ]ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevPage() {
		
		return Hmma01604Page.class;
	}
	
	/**
	 * アドレス帳登録画面遷移
	 *
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"errorMsgNo")
	public Class doHmma01603() {
		
		if( true == GrStr.isBlank( this.histDispAddress ) ) {
//			throw new SRuntimeException( "Wapp1167" );
			this.errorMsgNo = "Wapp1167";
			return null;
		}
		boolean ret = this.hmma016MailDetailLogic.validateAddressIns( this.hansokuUserDto, this.histDispAddress );
		if( true == ret ) {
			this.errorMsgNo = "Wapp1168";
			return null;
		}
		this.mailAddressDisp = this.histDispAddress;
		
		return Hmma01603Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * フォルダクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpfLinksOnclick() {
		
//		return 	"selectMpf('hmma01608Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
		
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
						return 	"selectMpf('hmma01608Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01608Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01608Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"outStream('includeChildBody:hmma01608Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}
	
	/**
	 * 本文ファイルダウンロードリンクのオンクリックイベント
	 * @return
	 */
	public String getbodyFileLinksOnclick() {
		return 	"linkSubmit('doDownloadBodyTextFile');";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01608Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}
}
