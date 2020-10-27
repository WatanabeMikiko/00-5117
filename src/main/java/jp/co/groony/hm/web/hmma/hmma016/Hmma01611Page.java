/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メールテンプレート詳細
 * @author ootsubo
 *
 */
public class Hmma01611Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01611";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01611Logic hmma01611Logic;
	
	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@SubapplicationScope
	public String mptName;
	
	/**
	 * メールカテゴリNo
	 */
	@SubapplicationScope
	public String mptCategoryNo;
	
	/**
	 * メールカテゴリ名称(メールアプリ名)
	 */
	@SubapplicationScope
	public String mptCategoryName;
	
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String mptTitle;
	
	/**
	 * アップロードテンポラリフォルダにファイルが蓄積されているか
	 */
	@SubapplicationScope
	public boolean mptImageFlg;
	
	/**
	 * 添付ファイル名
	 * 画面表示用
	 */
	@PageScope
	public String attachFileName;
	
	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;
	
	/**
	 * 添付ファイル名リスト
	 * 画面表示用
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String mptText;
	
	/**
	 * フッタ
	 */
	@SubapplicationScope
	public String mptFooter;
	
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ番号
	 * ※一覧画面から受け取る
	 */
	@SubapplicationScope
	public Integer mptNo;
	
	/**
	 * 編集対象のテンプレDTO
	 * ※編集画面で使用する
	 */
	@SubapplicationScope
	public MailProTemplateDto mptDtoEdit;
	
	/**
	 * 選択された添付ファイルのインデックス
	 * GETで受け取る
	 */
	@PageScope
	public Integer selAttachIdx;
	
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
		
		// テンプレ情報取得
		this.mptDtoEdit = 
			this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		
		// ページにセット
		this.setPageInfo();
		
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
		
		return null;
	}
	
	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {
		
		this.selAttachIdx = this.attachFileNameIndex;
		
		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		if( null == this.mptDtoEdit ) {
			this.mptDtoEdit = 
				this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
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
			HmConst.MPT_FOLDER_NAME +
			File.separator +
			this.mptDtoEdit.getMptNo();
		
		// ファイル名
		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		if( true == GrFile.isExistFile( attachFilePath + File.separator + URLEncoder.encode( fileName, "utf-8" ) ) ) {
			fileName = URLEncoder.encode( fileName, "utf-8" );
		}
		try {
			this.makeDlFileStream( attachFilePath, fileName );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma01611Page.class;
	}
	
	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo() throws IOException {
		
		this.mptName = this.mptDtoEdit.getMptName();
		if( null != this.mptDtoEdit.getMptCategoryNo() ) {
			this.mptCategoryNo = this.mptDtoEdit.getMptCategoryNo().toString();
		} else {
			this.mptCategoryNo = null;
		}
		this.mptCategoryName = this.mptDtoEdit.getMptCategoryName();
		this.mptTitle = this.mptDtoEdit.getMptTitle();
		if( null != this.mptDtoEdit.getMptImage() ) {
			this.mptImageFlg = true;
			
			List<String> attachList = 
				Arrays.asList( this.mptDtoEdit.getMptImage().split(",") );
			this.attachFileNameItems = new ArrayList<String>();
			for( String fileName : attachList ) {
				this.attachFileNameItems.add( fileName );
			}
			
		} else {
			this.mptImageFlg = false;
		}
		this.mptText = this.mptDtoEdit.getMptText();
		this.mptFooter = this.mptDtoEdit.getMptFooter();
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 編集画面遷移ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +													// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +														// 一覧検索条件
				"mpfRowItems,mpfColItems," +											// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +			// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +			// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +							// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +							// 受信履歴のページ情報
				"pageNum01609,pageLimit01609,sortType01609," +							// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +								// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
				"mptName,mptCategoryNo,mptCategoryName,mptTitle," +						// 編集項目
				"mptImageFlg,attachFileNameItems,mptText,mptFooter,mptNo,mptDtoEdit," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +		// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +		// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01612() {
		return Hmma01612Page.class;
	}
	
	/**
	 * テンプレート一覧画面への遷移
	 * オーバーライド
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
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01609,pageLimit01609,sortType01609," +					// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01609() throws IOException {
		
		// html画像一時ディレクトリを削除
		if( null != this.smdHtmlTempDir ) {
			// テンポラリフォルダ
			String srcDir =
				this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
				File.separator +
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				this.getHansokuUserDto().getCompanyCd() + 
				File.separator + 
				HmConst.MAIL_FOLDER_NAME + 
				File.separator + 
				HmConst.MPT_FOLDER_NAME + 
				File.separator + 
				HmConst.TEMP_FOLDER_NAME + 
				File.separator + 
				this.smdHtmlTempDir;
			
			// 一時フォルダの削除
			GrFile.del( srcDir );
		}
		
		return Hmma01609Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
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
						return 	"selectMpf('hmma01611Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01611Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01611Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma01611.html?attachProcFlg=true&selAttachIdx=" + this.attachFileNameIndex;
	}
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01611Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01611Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * メール形式 text を示す 
	 */
	public boolean isTextMail() {
		
		if( null == this.mptDtoEdit ) {
			this.mptDtoEdit = 
				this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		}
		
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.mptDtoEdit.getMptMailFormat() ) ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * メール形式 html を示す 
	 */
	public boolean isHtmlMail() {
		
		if( null == this.mptDtoEdit ) {
			this.mptDtoEdit = 
				this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		}
		
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.mptDtoEdit.getMptMailFormat() ) ) {
			return false;
		} else {
			return true;
		}
	}
}
