/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メール送信入力画面
 * @author shimajiri;2010/07/08
 *
 */
public class Hmma05505Page extends Hmma055Page {
	
	/*----------------------------------------------*/
	/* 画面遷移用変数								*/
	/*----------------------------------------------*/
	/**
	 * 新規ウィンドウパラメータ
	 * @author shimajiri;2010/07/09
	 */
	@SubapplicationScope
	public String newWinPara;
	
	/**
	 * メール返信＆送信先
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String goToAddress;
	
	/**
	 * 投稿日付
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String postingDate;

	/**
	 * 件名
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String subjectDisp;

	/**
	 * 本文
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String body;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 送信者
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String sendContributor;

	/**
	 * 送信先
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String mailSenderAdd;
	
	/**
	 * Cc
	 * @author shimajiri;2010/07/15
	 */
	@SubapplicationScope
	public String carbonCopyAdd;

	/**
	 * Bcc
	 * @author shimajiri;2010/07/15
	 */
	@SubapplicationScope
	public String brankCarbonCopyAdd;

	/**
	 * 画面遷移用送信先
	 * @author shimajiri;2010/07/10
	 */
	@SubapplicationScope
	public String mailSenderAddPara;
	/**
	 * 件名
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String sendSubject;

	/**
	 * 添付ファイル
	 */
	@PageScope
	public UploadedFile attachFile;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;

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
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

	/**
	 * 本文
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String smdBodyText;
	
	/*----------------------------------------------*/
	/* ＨＴＭＬ形式									*/
	/*----------------------------------------------*/
	/**
	 * 一時メール内容（書式HTML用）
	 * @author shimajiri;2010/07/14
	 */
	@SubapplicationScope
	public String smdBodyHtml;

	/**
	 * メール画像アップロードURL
	 * @author shimajiri;2010/07/14
	 */
	@PageScope
	public String attachFileHtmlImgUrl;
	
	/**
	 * HTML使用画像の一時フォルダ
	 * @author shimajiri;2010/07/14
	 */
	@SubapplicationScope
	public String smdHtmlTempDir;

	/**
	 * メール画像
	 * @author shimajiri;2010/07/14
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

	/**
	 * メール画像ファイル名
	 */
	@SubapplicationScope
	public String attachFileHtmlImgName;
	
	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;
	
	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/*----------------------------------------------*/
	/* 画面遷移用変数								*/
	/*----------------------------------------------*/
	/**
	 * 返信元のMessageId(複数になっている時あり\nで区切られている)
	 * @author shimajiri;2010/07/11
	 */
	@SubapplicationScope
	public String referencesId;
	
	/**
	 * 返信元のInReplyTo(必ず1個)
	 * @author shimajiri;2010/07/11
	 */
	@SubapplicationScope
	public String inReplyTo;

	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/07/11
	 */
	@SubapplicationScope
	public String mailListName;
	
	/**
	 * 年
	 * @author shimajiri;2010/07/11
	 */
	public String year;
	
	/**
	 * 月
	 * @author shimajiri;2010/07/11
	 */
	public String month;

	/**
	 * 送信形式パラメータ
	 * @author shimajiri;2010/07/14
	 */
	@SubapplicationScope
	public String bodyTypePara;
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/07/09
	 */
	public Hmma05505Logic hmma05505Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/07/08
	 * @return
	 */
	public Class initialize() {
		this.sendContributor = this.getHansokuUserDto().getHaUserMail();
		this.attachFileHtmlImgFlg = false;
		if(this.previousViewId.indexOf("a05504") >= 0 ){
			this.bodyTypePara = "1";
		}
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/07/08
	 * @return
	 */
	public Class prerender() {
		this.setSessionObjects();
		return null;
	}

	/**
	 * 送信
	 * @author shimajiri;2010/07/08
	 * @return
	 */
	public Class doSendingMail() {
		if(!this.newWinPara.equals("pos")){
			this.referencesId = this.hmma05505Logic.getReferences(this);
		}else{
			this.referencesId = null; 
			this.inReplyTo = null;
		}
		
		return Hmma05506Page.class;
	}

	/**
	 * 添付ファイル追加
	 * @author shimajiri;2010/07/09
	 * @throws IOException
	 * @return
	 */
	public Class doAddAttachFile() throws IOException {

		if( null != this.attachFile ) {

			if( null == this.attachFileNameItems ) {
				this.attachFileNameItems = new ArrayList<String>();
			}
			if( ( null == this.attachFileNameHt || 0 >= this.attachFileNameHt.size() ) ) {
				this.attachFileNameHt = new Hashtable<String, Integer>();
			}

			// リストの連番
			this.attachIdx++;

			// サイズチェック
			if( true == GrFile.isExistFile( this.attachFile.getOriginalName() ) ) {
				File file = new File( this.attachFile.getOriginalName() );
				long l  = file.length();
				// 約20MB
//				if( l >= 10485760L ) {
				if( l >= 20971520L ) {
					throw new SRuntimeException( "Eapp1164" );
				}
			}

			// ファイル名
			String fileName = GrFile.getFileName( this.attachFile.getName() );
			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
			String newName = this.getAttachFileName( fileName, this.attachFileNameItems );

			// 画面表示用のファイル名リスト
			this.attachFileNameItems.add( newName );

			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( newName, this.attachIdx );

			// 送信メール添付ファイルテンポラリフォルダにファイルをアップロード
			this.hmma05505Logic.uploadSmdFileTmp(
					this.attachFile, this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir(), this.attachIdx );

			// ファイル名が変更されている場合は物理ファイルリネイム
			if( false == fileName.equals( newName ) ) {
				this.renameAttachFile( fileName, newName );
			}
		}

		this.attachFile = null;
		return null;
	}


	/**
	 * ファイル名リネーム
	 * @author shimajiri;2010/07/09
	 * @param srcFileName
	 * @param destFileName
	 * @throws IOException
	 */
	private void renameAttachFile( final String srcFileName, final String destFileName ) throws IOException {

		String filePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getHaUserDataDir() + 
			File.separator +
			HmConst.SMD_TEMP_FOLDER_NAME + 
			File.separator +
			this.attachIdx +
			File.separator;

		GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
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

		String fileName = this.attachFileNameItems.get( this.selAttachIdx );

		if( null == this.attachFileNameHt || 0 == this.attachFileNameHt.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		Integer idx = this.attachFileNameHt.get( fileName );

		String attachFilePath = 
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getHaUserDataDir() + 
			File.separator +
			HmConst.SMD_TEMP_FOLDER_NAME + 
			File.separator +
			idx;

		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		this.dlFile( fileName, attachFilePath );

		return Hmma05505Page.class;
	}

	/**
	 * 添付ファイル削除
	 *
	 */
	public void doDelAttach() throws IOException {

		if( null != this.attachFileNameItems &&
				0 < this.attachFileNameItems.size() ) {

			if( null == this.attachFileNameHt || 0 == this.attachFileNameHt.size() ) {
				return;
			}

			Integer attachIdx = 
				this.attachFileNameHt.get( this.attachFileNameItems.get( this.attachFileNameIndex ) );

			String filePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				this.hansokuUserDto.getCompanyCd() + 
				File.separator +
				HmConst.USER_FOLDER_NAME + 
				File.separator +
				this.hansokuUserDto.getHaUserDataDir() + 
				File.separator +
				HmConst.SMD_TEMP_FOLDER_NAME + 
				File.separator +
				attachIdx;
			// ファイル削除
			GrFile.del( filePath );

			// リストからの削除
			this.attachFileNameItems.remove( this.attachFileNameIndex );
		}
	}
	
	/**
	 * htmlメール画像アップロード
	 * @return
	 */
	public void doAddAttachFileHtmlImg() throws IOException {
		
		if( null != this.attachFileHtmlImg ) {
			
			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFileHtmlImg.getName(), false ) ) {
				Object[] args = { this.attachFileHtmlImg.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}
			// アップロードファイル名チェック
			if( true == GrFile.invalidName( GrFile.getFileName( this.attachFileHtmlImg.getName() ) ) ) {
	    		Object[] args = { this.attachFileHtmlImg.getName() };
	    		throw new SRuntimeException( "Wapp0003", args );
			}
			
			// 添付フォルダがなければ生成
			if( true == GrStr.isBlank( this.smdHtmlTempDir ) ) {
				this.smdHtmlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			// html挿入画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = 
				this.hmma05505Logic.uploadHtmlImage2Smgtmp( this.attachFileHtmlImg, this.smdHtmlTempDir, this.hansokuUserDto );
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			this.attachFileHtmlImgName = GrFile.getFileName( this.attachFileHtmlImgUrl );
		}
		this.attachFile = null;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @author shimajiri;2010/07/09
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma05505Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}

	/**
	 * 添付ファイル削除ボタンクリックイベント
	 * @author shimajiri;2010/07/063
	 * @return
	 */
	public String getDoDelAttachLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma05505Form:attachFileNameItems:" + this.attachFileNameIndex + ":doDelAttach');";
	}
	
	/**
	 * アップロードhtml画像のソース
	 * @return
	 * @throws IOException 
	 */
	public String getAttachFileHtmlImgUrlSrc() throws IOException {
		
		if( true == GrStr.isBlank( this.attachFileHtmlImgUrl ) ) {
			return "";
		} else {
			String smdHtmlTempDir =
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				this.getHansokuUserDto().getCompanyCd() + 
				File.separator + 
				HmConst.MAIL_FOLDER_NAME + 
				File.separator + 
				HmConst.TEMP_FOLDER_NAME + 
				File.separator + 
				this.smdHtmlTempDir + 
				File.separator + 
				HmConst.MAIL_HTML_IMG_FOLDER_NAME +
				File.separator +
				this.attachFileHtmlImgName;
			
			String res = 	"hmma05599.html" +
			"?printType=" + HmConst.PRINT_TYPE_BINARY +
			"&dataPath=" + smdHtmlTempDir;
			
			return res;
		}
	}
	
	public String getTesTestSrc() {
		return "./aaa.jpg";
	}
	
	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
//		return null;
	}
}
