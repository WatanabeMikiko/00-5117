/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.Hashtable;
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
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * メール送信(確認画面)
 * @author ootsubo
 *
 */
public class Hmma01624Page extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01624";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01624Logic hmma01624Logic;

	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * FROMアプリ名称(確認画面で表示する)
	 */
	@PageScope
	public String fromNameDisp;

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
	 * 署名
	 */
	@SubapplicationScope
	public String signature;

	/**
	 * 本文(署名を付加したもの)
	 */
	@SubapplicationScope
	public String smdTextSend;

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
	 * 返信時に送信画面で使用する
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
	 * 一覧 状況番号
	 */
	@SubapplicationScope
	public String mpsNo;

	/**
	 * 一覧 販促ユーザ(担当者)ID
	 */
	@SubapplicationScope
	public String haUserId;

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
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * 選択署名No
	 * 01606 01620 01624 01626
	 */
	@SubapplicationScope
	public String selSignature;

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

		//アプリの選択が無ければログアウト
		if (this.selMpaNo == null) {
			throw new Exception();
		}

		// FROM名称
		this.fromNameDisp =
			this.hmma01624Logic.fromName( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		this.initSendMpaNo = null;

		// 本文と署名を結合する
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			this.smdTextSend = this.smdText + "\n\n\n" + ( this.signature == null ? "" : this.signature );
		} else {
			this.smdTextSend = this.smdText + "<br/><br/><br/>" + ( this.signature == null ? "" : this.signature );
			this.smdTextSend = this.smdTextSend.replace( "<br/>", "<br />" );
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
		super.prerender();

		return null;
	}

	/**
	 * メール送信
	 * @return
	 */
	@TakeOver
	(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mailSendErrorMsgNo")
	public Class doSendMail() throws IOException, SQLException, InterruptedException, ClassNotFoundException, Exception {

		// 本文と署名を結合する
		// 10/08/04 ootsubo spanやhiddenとして1度出力してしまうと、
		// 山括弧等のエスケープシーケンスが普通の文字になって返ってきてしまう為、
		// hiddenの代わりにdisplay:none;で置いたテキストボックスの値を使って送信前に改めて送信本文内容を作る。
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
//			this.smdTextSend = this.smdText + "\n\n\n" + ( this.signature == null ? "" : this.signature );
		} else {
			this.smdTextSend = ( this.smdText == null ? "" : this.smdText ) + "<br/><br/><br/>" + ( this.signature == null ? "" : this.signature );
			this.smdTextSend = this.smdTextSend.replace( "<br/>", "<br />" );
		}

		// 送信
		this.mailSendErrorMsgNo = this.hmma01624Logic.mailSend( this, this.hansokuUserDto );

		// 下書きメールを送信した場合
		if( null != this.ssmNo ) {
			// 下書きメール削除
			this.hmma01624Logic.deleteSaveMail( this, this.hansokuUserDto );
		}

		if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( this.selMpfName ) ) {
			return Hmma01625Page.class;
		} else {
			return Hmma01600Page.class;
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

		return Hmma01624Page.class;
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
				"pageNum01615,pageLimit01615,sortType01615," +					// グループ一覧のページ情報
				"pageNum01618,pageLimit01618,sortType01618," +					// アドレス一覧のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress,mtCcAddress,mtBccAddress," +				// 送信画面の情報
				"subject,smdText,signature,attachFileNameItems,attachFileNameHt,attachIdx,selfSendFlg,confirmOpenFlg,selSignature," +
				"refMptDto,refMptNo,prevSendPageId,fwFlg,reFlg,reMailStatusChangeFlg,initSendMpaNo,ssmNo," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"smdTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smdBodyText,smdBodyHtml,signatureText,signatureHtml,smdHtmlTempDir,attachFileHtmlImgName," +
				"kyaNameCond01618,kyaMailAddressCond01618")						// アドレス一覧検索条件
	public Class doHmma01606() throws IOException {

		return Hmma01606Page.class;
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
						return 	"selectMpf('hmma01624Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01624Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01624Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01624Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}

	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01624Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * メール形式 text を示す
	 */
	public boolean isTextMail() {

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * メール形式 html を示す
	 */
	public boolean isHtmlMail() {

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			return false;
		} else {
			return true;
		}
	}

}