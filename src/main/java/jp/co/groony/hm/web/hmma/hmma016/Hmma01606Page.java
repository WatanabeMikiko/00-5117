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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailSignatureDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * メール送信
 * @author ootsubo
 *
 */
public class Hmma01606Page extends Hmma016Page {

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
	public transient Hmma01606Logic hmma01606Logic;

/*----------------------------------------------*/
/* 入力項目										*/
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
	@Required(target="doHmma01624")
	@Length(maximum=1000, target="doHmma01624")
	public String subject;

	/**
	 * 件名（01600からの遷移時のみ取得）
	 */
	@RedirectScope
	public String subjectReFw;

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
	 * 選択署名No
	 * 01606 01620 01624 01626
	 */
	@SubapplicationScope
	public String selSignature;

	/**
	 * 署名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> selSignatureItems;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールテンプレートDTO
	 * ※テンプレ参照画面で設定する
	 */
	@SubapplicationScope
	public MailProTemplateDto refMptDto;

	/**
	 * メールテンプレート番号
	 */
	@SubapplicationScope
	public Integer refMptNo;

	/**
	 * メールテンプレート番号
	 * 選択画面から受け取る
	 */
	@PageScope
	public Integer selMptNo;

	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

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
	 * 下書きメールの添付ファイル有無
	 */
	@SubapplicationScope
	public boolean saveAppendFlg;

	/**
	 * 返信対象のメールを[処理済み]に設定するフラグ
	 */
	@SubapplicationScope
	public boolean reMailStatusChangeFlg;

/*----------------------------------------------*/
/* ajax処理制御									*/
/*----------------------------------------------*/
//	/**
//	 * 画面で選択されたアプリ番号
//	 * (ajax処理で使用する)
//	 */
//	public Integer ajaxMpaNo;

	/**
	 * 画面で選択された署名番号
	 * (ajax処理で使用する)
	 */
	public String ajaxSelSignature;

/*----------------------------------------------*/
/* アドレス選択画面項目(01614If)				*/
/*----------------------------------------------*/
	/**
	 * TO
	 */
	@SubapplicationScope
	public String mtToAddressAdd;

	/**
	 * CC
	 */
	@SubapplicationScope
	public String mtCcAddressAdd;

	/**
	 * Bcc
	 */
	@SubapplicationScope
	public String mtBccAddressAdd;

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
		this.isHaveAuthority();

		// 遷移前の画面ID取得
		this.getPrevPageId();

		//アプリの選択が無ければログアウト
		if (this.selMpaNo == null) {
			throw new Exception();
		}

		// 添付ファイルテンポラリフォルダの削除
		// (アドレス参照・テンプレ参照・署名選択・内容確認画面からの遷移時では削除しない)
		boolean backFromRefPage = false;
		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01614If_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01620If_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01624_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01626_VIEWID )) {
				this.hmma01606Logic.delSmdFileTmpDir( this.hansokuUserDto );
				if( true == this.reFlg && false == this.smdFlg ) {
					this.reMailStatusChangeFlg = true;
				}
		} else {
			backFromRefPage = true;
		}

		// 転送時、添付ファイルがあればアップロード
		if( true == this.fwFlg ) {
			this.setFwAttachFile();
		}
		this.fwFlg = false;

		// 下書きメール処理時、添付ファイルがあればアップロード
		if( true == this.saveAppendFlg ) {
			this.setSaveAttachFile();
		}

		if( false == backFromRefPage ) {
			// 署名設定
			if( false == this.saveAppendFlg ) {
				this.setSignature();
			}
		}

		this.initSendMpaNo = null;
		this.saveAppendFlg = false;

		// 書式区分の初期設定
		if( null == this.smdTxtFormat ) {
			this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;	//テキスト
		}

		if( false == GrStr.isBlank( this.subjectReFw ) ) {
			this.subject = this.subjectReFw;
		}

		return null;
	}

	/**
	 * 画面権限のチェック
	 * @throws Exception
	 */
	private void isHaveAuthority() throws Exception {

		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
	}

	/**
	 * 遷移前の画面ID取得
	 *
	 */
	private void getPrevPageId() throws IOException {

		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01606_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01609_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01614If_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01620If_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01624_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01626_VIEWID ) ) {
			this.prevSendPageId = GrFile.getFnameFromUrl( this.previousViewId );
		}
	}

	/**
	 * 署名設定
	 *
	 */
	private void setSignature() {

		if( null == this.selMpaNo ) {
			return;
		}

		//保存された署名を取得
		SaveSendMailDto	saveSendMailDto = null;
		if (ssmNo != null) {
			saveSendMailDto	= hmma01606Logic.getSaveSendMailDto(hansokuUserDto.getCompanyCd(), selMpaNo, ssmNo);
		}

		//保存された署名が有れば使用
		if (saveSendMailDto != null && !GrStr.isBlank(saveSendMailDto.getSsmSignature())) {
			signature = saveSendMailDto.getSsmSignature();
    		this.signatureText = this.signature;
   			this.signatureHtml = this.signature;
		} else {

    		SendMailSignatureDto smsDto =
    			this.hmma01606Logic.setSignature( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

    		if( null == smsDto ) {
    			this.signature = null;
    		} else {
    			this.signature = smsDto.getSmsText();

    			if( true == GrStr.isBlank( this.selSignature ) ) {
    				this.selSignature = smsDto.getSmsNo().toString();
    			}
    		}

    		this.signatureText = this.signature;
    		if( false == GrStr.isBlank( this.signature ) ) {
    			String sigStr = this.signature.replace( "<", "&lt;"  );
    			sigStr = sigStr.replace( ">", "&gt;" );
    			sigStr = sigStr.replace( "\r\n", "<br/>" );
    			this.signatureHtml = sigStr;
    		} else {
    			this.signatureHtml = this.signature;
    		}
		}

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

		if( null != this.refMptDto ) {
			this.setMptInfo();
		}

		this.selSignatureItems =
			this.hmma01606Logic.selectSignatureFormList( this.hansokuUserDto.getCompanyCd() );

		return null;
	}

	/**
	 * 添付ファイル追加
	 * @return
	 */
	public void doAddAttachFile() throws IOException {

		List<Object> ret =
			super.doAddAttachFile( this.attachFile, this.attachFileNameItems, this.attachFileNameHt, this.attachIdx, HmConst.SMD_TEMP_FOLDER_NAME );

		this.attachFile = (UploadedFile)ret.get(0);
		this.attachFileNameItems = (List<String>)ret.get(1);
		this.attachFileNameHt = (Hashtable<String, Integer>)ret.get(2);
		this.attachIdx = (Integer)ret.get(3);
	}

	/**
	 * 添付ファイルアップロード
	 */
	protected void uploadAttachFileTmp
	( final String haUserTmpDir, final UploadedFile attachFile, final String encodedFileName ) throws IOException {
		this.hmma01606Logic.uploadAttachFileTmp( haUserTmpDir, this.attachFile, encodedFileName );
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
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {

		this.selAttachIdx = this.attachFileNameIndex;

		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		if( null == this.attachFileNameHt || 0 == this.attachFileNameHt.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		String encodedFileName = URLEncoder.encode( this.attachFileNameItems.get( this.selAttachIdx ), "utf-8" );

		Integer idx = this.attachFileNameHt.get( encodedFileName );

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

		// ファイル名
		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		if( true == GrFile.isExistFile( attachFilePath + File.separator + encodedFileName ) ) {
			fileName = encodedFileName;
		}
		try {
			this.makeDlFileStream( attachFilePath, fileName );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		this.dlFile( fileName, attachFilePath );

		return Hmma01606Page.class;
	}

	/**
	 * テンプレート挿入処理
	 *
	 */
	private void setMptInfo() throws IOException {

		// テンプレ番号
		this.refMptNo = this.refMptDto.getMptNo();

		// 件名
		this.subject = GrStr.isBlank( this.refMptDto.getMptTitle() ) == true ? "" : this.refMptDto.getMptTitle();
		// 本文
		this.smdText = GrStr.isBlank( this.refMptDto.getMptText() ) == true ? "" : this.refMptDto.getMptText();

		// メール形式毎の設定
		this.smdTxtFormat = this.refMptDto.getMptMailFormat();
		// テキストの画面表示
		if( true == HmConst.SMG_SEND_FORMAT_TEXT.equals( this.smdTxtFormat) ) {
			if( false == this.refMptDto.isSaveAlreadyInputBody() ) {
				this.smdBodyText = this.smdText;
			} else {
				String body = true == GrStr.isBlank( this.smdBodyText ) ? "" : this.smdBodyText;
				this.smdBodyText = this.smdText + "\r\n\r\n" + body;
			}
		} else {
			if( false == this.refMptDto.isSaveAlreadyInputBody() ) {
				this.smdBodyHtml = this.smdText;
			} else {
				String body = true == GrStr.isBlank( this.smdBodyHtml ) ? "" : this.smdBodyHtml;
				this.smdBodyHtml = this.smdText + "<br/><br/>" + body;
			}
		}

		// 添付ファイル
		String mptAttachPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +			// company
			hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MAIL_FOLDER_NAME + File.separator +				// mail
			HmConst.MPT_FOLDER_NAME + File.separator +				// mpt
			this.refMptDto.getMptNo() + File.separator;
		if( null != this.refMptDto.getMptImage() ) {
			List<String> attachList =
				Arrays.asList( this.refMptDto.getMptImage().split(",") );
			this.setAttachFile( mptAttachPath, attachList );
		}

		this.refMptDto = null;
	}

	/**
	 * 添付ファイル設定
	 * 転送・テンプレート挿入・下書きメール編集時に実行される。
	 */
	private void setAttachFile( final String mptAttachPath, final List<String> attachList ) throws IOException {

		this.attachFileNameItems = new ArrayList<String>();
		this.attachFileNameHt = new Hashtable<String, Integer>();
		for( String fileName : attachList ) {
			this.attachFileNameItems.add( fileName );
			// リストの連番
			this.attachIdx++;

			// メール送信添付ファイルテンポラリフォルダ
			String smdAttachFileTmpDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getCompanyCd() + File.separator +
				HmConst.USER_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getHaUserDataDir() + File.separator +
				HmConst.SMD_TEMP_FOLDER_NAME + File.separator +
				this.attachIdx;
			GrFile.del(smdAttachFileTmpDir);
			GrFile.makeDirectory(smdAttachFileTmpDir);

			String tmpFilename = fileName.toString();
			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( URLEncoder.encode( tmpFilename, "utf-8" ), this.attachIdx );
			if( true == GrFile.isExistFile( mptAttachPath + File.separator + URLEncoder.encode( tmpFilename, "utf-8" ) ) ) {
				tmpFilename = URLEncoder.encode( fileName, "utf-8" );
			}

			// コピー元（送信メール添付ファイルフォルダの画像）
			String mptAttachFile = mptAttachPath + tmpFilename;

			// コピー先（メール送信添付ファイルフォルダ）
			String haUserImage =
				smdAttachFileTmpDir + File.separator + tmpFilename;

			// コピー
			GrFile.copyFile(mptAttachFile, haUserImage);
		}
	}

	/**
	 * 転送する添付ファイル設定
	 *
	 */
	private void setFwAttachFile() throws IOException {

		String rsDir = "";
		if( false == this.smdFlg ) {
			rsDir = ( this.mdDto.getStorageFolderName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : this.mdDto.getStorageFolderName() );
		} else {
			rsDir = ( this.mdDto.getStorageFolderName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : this.mdDto.getStorageFolderName() );
		}
		String mptAttachPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +			// company
			hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MAIL_FOLDER_NAME + File.separator +				// mail
			this.mdDto.getMpaNo() + File.separator +				// アプリ
			this.mdDto.getMpfNo() + File.separator +				// フォルダ
			rsDir + File.separator +
			this.mdDto.getMdNo() + File.separator +
			HmConst.ATTACH_FOLDER_NAME + File.separator;
		if( null != this.attachFileNameItems ) {
			this.setAttachFile( mptAttachPath, this.attachFileNameItems );
		}
	}

	/**
	 * 下書きに保存されている添付ファイル設定
	 *
	 */
	private void setSaveAttachFile() throws IOException {

		String mptAttachPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 	// company
			File.separator +
			hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 		// mail
			File.separator +
			this.ssmMpaNo + 				// アプリ
			File.separator +
			HmConst.SAVE_MAIL_FOLDER_NAME +
			File.separator +
			this.ssmNo +
			File.separator +
			HmConst.ATTACH_FOLDER_NAME +
			File.separator;

		if( null != this.attachFileNameItems ) {
			this.setAttachFile( mptAttachPath, this.attachFileNameItems );
		}
	}

	/**
	 * メール保存
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doSaveMail() throws IOException {

//		// 10/07/06 ootsubo ext3 ディレクトリ上限対応
//		// 10/07/10 2次対応済み
//		this.hmma01606Logic.validateSaveMail( this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, "Wapp116a" );

		this.hmma01606Logic.saveMail( this, this.hansokuUserDto );

		if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( this.selMpfName ) ) {
			return Hmma01625Page.class;
		} else {
			return Hmma01600Page.class;
		}
	}

	/**
	 * 各アプリ毎の署名の設定
	 * @return
	 */
	public String ajaxSelectSignature() {


		SendMailSignatureDto smsDto =
			this.hmma01606Logic.setSelSignature( this.hansokuUserDto.getCompanyCd(), this.ajaxSelSignature );

		this.signature = null;
		if( null != smsDto ) {
			this.signature = smsDto.getSmsText();
		}

		return this.signature == null ? "" : this.signature;
	}

	/**
	 * テンプレ挿入（件名・メール形式・本文セット）
	 * @return
	 * @throws IOException
	 */
	public List<String> ajaxSetTemplateData() throws IOException {

		this.setMptInfo();

		List<String> retList = new ArrayList<String>();

		retList.add( this.subject );
		retList.add( this.smdTxtFormat );
		if( true == HmConst.SMG_SEND_FORMAT_TEXT.equals( this.smdTxtFormat) ) {
			retList.add( this.smdBodyText );
		} else {
			retList.add( this.smdBodyHtml );
		}

		return retList;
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
				this.hmma01606Logic.uploadHtmlImage2Smgtmp( this.attachFileHtmlImg, this.smdHtmlTempDir, this.hansokuUserDto );
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			this.attachFileHtmlImgName = GrFile.getFileName( this.attachFileHtmlImgUrl );
		}
		this.attachFile = null;
	}

	/**
	 * 空submit
	 * @return
	 */
	public Class doEmptySubmit() {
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
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01615,pageLimit01615,sortType01615," +					// 顧客グループ一覧のページ情報
				"pageNum01618,pageLimit01618,sortType01618," +					// メールアドレス一覧のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"pageNum01625,pageLimit01625,sortType01625," +					// 下書きメール一覧情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"kyaNameCond01618,kyaMailAddressCond01618")						// アドレス一覧検索条件
	public Class doHmma01600() throws IOException {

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
				HmConst.TEMP_FOLDER_NAME +
				File.separator +
				this.smdHtmlTempDir;

			// 一時フォルダの削除
			GrFile.del( srcDir );
		}

		if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01600_VIEWID ) ) {
			return Hmma01600Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01602_VIEWID ) ) {
			return Hmma01602Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01607_VIEWID ) ) {
			return Hmma01607Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01608_VIEWID ) ) {
			return Hmma01608Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01618_VIEWID ) ) {
			return Hmma01618Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01625_VIEWID ) ) {
			return Hmma01625Page.class;
		} else {
			return Hmma01600Page.class;
		}
	}

	/**
	 * 確認画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01615,pageLimit01615,sortType01615," +					// グループ一覧のページ情報
				"pageNum01618,pageLimit01618,sortType01618," +					// アドレス一覧のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress,mtCcAddress,mtBccAddress," +				// 送信画面の情報
				"subject,smdText,signature,attachFileNameItems,attachFileNameHt,attachIdx,selfSendFlg,confirmOpenFlg,selSignature," +
				"refMptNo,prevSendPageId,fwFlg,reFlg,reMailStatusChangeFlg,initSendMpaNo,ssmNo,ssmMpaNo," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"smdTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smdBodyText,smdBodyHtml,signatureText,signatureHtml,smdHtmlTempDir,attachFileHtmlImgName," +
				"kyaNameCond01618,kyaMailAddressCond01618")						// アドレス一覧検索条件
	public Class doHmma01624() throws IOException {

		// 入力値チェック
		this.hmma01606Logic.validateInputData( this );

		this.smdText = this.smdText == null ? "" : this.smdText;

//		this.ssmNo = this.hmma01606Logic.saveMail( this, this.hansokuUserDto );

		return Hmma01624Page.class;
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
						return 	"selectMpf('hmma01606Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01606Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01606Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01606Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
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

			return 	"hmma01633.html" +
					"?printType=" + HmConst.PRINT_TYPE_BINARY +
					"&dataPath=" + smdHtmlTempDir;
//			return this.attachFileHtmlImgUrl;
		}
	}

	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01606Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

	/**
	 * 書式選択ボタン(テキスト)のクラス
	 * @return
	 */
	public String getTextFormatClass() {

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			return "btn_open btn_open6Stay fleft";
		} else {
			return "btn_open btn_open6 fleft";
		}
	}

	/**
	 * 書式選択ボタン(html)のクラス
	 * @return
	 */
	public String getHtmlFormatClass() {

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			return "btn_open btn_open6 fleft";
		} else {
			return "btn_open btn_open6Stay fleft";
		}
	}

	/**
	 * 書式選択ボタン(テキスト)のtabindex
	 * @return
	 */
	public String getTextFormatTabindex() {

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			return "";
		} else {
			return "a";
		}
	}

	/**
	 * 書式選択ボタン(html)のtabindex
	 * @return
	 */
	public String getHtmlFormatTabindex() {

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			return "a";
		} else {
			return "";
		}
	}

	/**
	 * BCC追加ボタン表示・非表示
	 * @return
	 */
	public String getAddBccStyle() {

		if( true == GrStr.isBlank( this.mtBccAddress ) ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * BCC入力オブジェクト表示・非表示
	 * @return
	 */
	public String getBccInputRowStyle() {

		if( true == GrStr.isBlank( this.mtBccAddress ) ) {
			return "display:none;";
		} else {
			return "display:'';";
		}
	}

	/**
	 * 添付ファイル削除ボタンクリックイベント
	 * @return
	 */
	public String getDoDelAttachLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01606Form:attachFileNameItems:" + this.attachFileNameIndex + ":doDelAttach');";
	}

	/**
	 * 添付ファイル表示テーブル行 表示・非表示
	 * @return
	 */
	public String getAttachFileListDispTrStyle() {

		if( null == this.attachFileNameItems ||
				0 == this.attachFileNameItems.size()) {

			return "display:none;";

		} else {

			return "display:inline;";
		}
	}
}