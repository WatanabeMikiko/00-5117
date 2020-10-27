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
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メールテンプレート詳細
 * @author ootsubo
 *
 */
public class Hmma01621Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01611Logic hmma01611Logic;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@PageScope
	public String mptName;
	
	/**
	 * メールカテゴリNo
	 */
	@PageScope
	public String mptCategoryNo;
	
	/**
	 * メールカテゴリ名称(メールアプリ名)
	 */
	@PageScope
	public String mptCategoryName;
	
	/**
	 * タイトル
	 */
	@PageScope
	public String mptTitle;
	
	/**
	 * 添付ファイル名
	 * 画面表示用
	 */
	@PageScope
	public String refAttachFileName;
	
	/**
	 * 添付ファイル名リストインデックス
	 */
	public int refAttachFileNameIndex;
	
	/**
	 * 添付ファイル名リスト
	 * 画面表示用
	 */
	@SubapplicationScope
	public List<String> refAttachFileNameItems;
	
	/**
	 * 本文
	 */
	@PageScope
	public String mptText;
	
	/**
	 * フッタ
	 */
	@PageScope
	public String mptFooter;
	
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ番号
	 * ※一覧画面からGETで受け取る
	 */
	@SubapplicationScope
	public Integer mptNo;
	
	/**
	 * 参照対象のテンプレDTO
	 */
	@SubapplicationScope
	public MailProTemplateDto mptDto;
	
	/**
	 * 選択された添付ファイルのインデックス
	 * GETで受け取る
	 */
	@SubapplicationScope
	public Integer selAttachIdx;
	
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
		
		// テンプレ情報取得
		this.mptDto = 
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
//		super.prerender();
		this.clearMessages();
		
		return null;
	}
	
	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {
		
		this.selAttachIdx = this.refAttachFileNameIndex;
		
		if( null == this.refAttachFileNameItems ||
				0 >= this.refAttachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		if( null == this.mptDto ) {
			this.mptDto = 
				this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		}
		if( null == this.mptDto ) {
			throw new SRuntimeException( "Iapp1168" );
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
			this.mptDto.getMptNo();
		
		// ファイル名
		String fileName = this.refAttachFileNameItems.get( this.selAttachIdx );
		if( true == GrFile.isExistFile( attachFilePath + File.separator + URLEncoder.encode( fileName, "utf-8" ) ) ) {
			fileName = URLEncoder.encode( fileName, "utf-8" );
		}
		try {
			this.makeDlFileStream( attachFilePath, fileName );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma01621Page.class;
	}
	
	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo() throws IOException {
		
		this.mptName = this.mptDto.getMptName();
		if( null != this.mptDto.getMptCategoryNo() ) {
			this.mptCategoryNo = this.mptDto.getMptCategoryNo().toString();
		} else {
			this.mptCategoryNo = null;
		}
		this.mptCategoryName = this.mptDto.getMptCategoryName();
		this.mptTitle = this.mptDto.getMptTitle();
		if( null != this.mptDto.getMptImage() ) {
			
			List<String> attachList = 
				Arrays.asList( this.mptDto.getMptImage().split(",") );
			this.refAttachFileNameItems = new ArrayList<String>();
			for( String fileName : attachList ) {
				this.refAttachFileNameItems.add( fileName );
			}
		} else {
			this.refAttachFileNameItems = null;
		}
		this.mptText = this.mptDto.getMptText();
		this.mptFooter = this.mptDto.getMptFooter();
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移ボタン
	 * @return
	 */
	public Class goHmma01620If() {
		
		return Hmma01620IfPage.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('hmma01621Form:refAttachFileNameItems:" + this.refAttachFileNameIndex + ":doAttachProc');";
	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return null;
	}
	
	/**
	 * メール形式 text を示す 
	 */
	public boolean isTextMail() {
		
		if( null == this.mptDto ) {
			this.mptDto = 
				this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		}
		
		if( null == this.mptDto ) {
			return true;
		}
		
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.mptDto.getMptMailFormat() ) ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * メール形式 html を示す 
	 */
	public boolean isHtmlMail() {
		
		if( null == this.mptDto ) {
			this.mptDto = 
				this.hmma01611Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		}
		
		if( null == this.mptDto ) {
			return false;
		}
		
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.mptDto.getMptMailFormat() ) ) {
			return false;
		} else {
			return true;
		}
	}
}
