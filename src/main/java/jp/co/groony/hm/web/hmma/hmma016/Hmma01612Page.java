/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.hm.logic.HmMailProUpdMailBoxUsedSizeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メールテンプレート編集
 * @author ootsubo
 *
 */
public class Hmma01612Page extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01612";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01612Logic hmma01612Logic;

	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;

	/**
	 * ディスク使用容量更新ロジック
	 */
	public transient HmMailProUpdMailBoxUsedSizeLogic hmMailProUpdMailBoxUsedSizeLogic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String mptName;

	/**
	 * メールカテゴリNo
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String mptCategoryNo;

	/**
	 * メールカテゴリNoリスト
	 */
	@SubapplicationScope
	public List<FormListDto> mptCategoryNoItems;

	/**
	 * タイトル
	 */
	@SubapplicationScope
	@Length(maximum=400, target="doUpdate")
	public String mptTitle;

	/**
	 * 添付ファイル
	 */
	@PageScope
	public UploadedFile attachFile;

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
	 * アップロードテンポラリフォルダにファイルが蓄積されているか
	 */
	@SubapplicationScope
	public boolean mptImageFlg;

	/**
	 * 本文
	 */
	@SubapplicationScope
	@Length(maximum=4000, target="doUpdate")
	public String mptText;

	/**
	 * フッタ
	 */
	@SubapplicationScope
	@Length(maximum=400, target="doUpdate")
	public String mptFooter;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * 編集対象のテンプレDTO
	 * ※詳細画面で設定する
	 */
	@SubapplicationScope
	public MailProTemplateDto mptDtoEdit;

	/**
	 * メールテンプレ番号
	 * ※一覧画面からGETで受け取り詳細画面で参照する
	 */
	@SubapplicationScope
	public Integer mptNo;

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

		// 添付用ファイルテンポラリフォルダの削除
		this.hmma01612Logic.delMptFileTmpDir( this.hansokuUserDto );

		// メールカテゴリリスト
		this.mptCategoryNoItems =
			this.hmMailProAppLogic.getMpaFormList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );
		FormListDto flDto = new FormListDto( "共通", "common" );
		this.mptCategoryNoItems.add( 0, flDto );

		if( null == this.mptDtoEdit ) {
			this.mptDtoEdit =
				this.hmma01612Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
		}

		// 添付用ファイル設定
		this.setAttachFile();

		// 書式区分の初期設定
		this.smdTxtFormat = this.mptDtoEdit.getMptMailFormat();

		// 本文を入力用変数に移す
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.mptDtoEdit.getMptMailFormat() ) ) {
			this.smdBodyText = this.mptText;
		} else {
			this.smdBodyHtml = this.mptText;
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
	 * 既登録の添付用ファイル設定
	 * @throws IOException
	 */
	private void setAttachFile() throws IOException {

		if( null == this.attachFileNameItems
				|| 1 > this.attachFileNameItems.size() ) {
			return;
		}

		// メールテンプレ添付ファイルテンポラリフォルダ
		String smdAttachFileTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getHaUserDataDir() +
			File.separator +
			HmConst.MPT_TEMP_FOLDER_NAME +
			File.separator;
		GrFile.del(smdAttachFileTmpDir);
		GrFile.makeDirectory(smdAttachFileTmpDir);

		for( String fileName : attachFileNameItems ) {
			// リストの連番
			this.attachIdx++;
			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			if( null == this.attachFileNameHt ) {
				this.attachFileNameHt = new Hashtable<String, Integer>();
			}

			// コピー元（メールテンプレ添付用ファイルフォルダのファイル）
			String mptAttachFilePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +			// company
				hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +				// mail
				HmConst.MPT_FOLDER_NAME +
				File.separator +				// mpt
				this.mptDtoEdit.getMptNo();

			String tmpFilename = fileName.toString();
			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( URLEncoder.encode( tmpFilename, "utf-8" ), this.attachIdx );
			if( true == GrFile.isExistFile( mptAttachFilePath + File.separator + URLEncoder.encode( tmpFilename, "utf-8" ) ) ) {
				tmpFilename = URLEncoder.encode( fileName, "utf-8" );
			}

			// コピー元（送信メール添付ファイルフォルダの画像）
			String mptAttachFile = mptAttachFilePath + File.separator +	tmpFilename;

			// コピー先（メールテンプレ添付ファイルフォルダ）
			String haUserMptTemp =
				smdAttachFileTmpDir + this.attachIdx + File.separator + fileName;

			// コピー
			GrFile.copyFile( mptAttachFile, haUserMptTemp );
		}
	}

	/**
	 * 更新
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
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doUpdate() throws IOException {

		// アップロードファイル設定
		this.setUploadFileInfo();

		if( true == SMD_SEND_FORMAT_HTML.equals( this.smdTxtFormat ) ) {

			this.mptText = GrStr.isBlank( this.mptText ) == true ? "" : this.mptText;

			// html上の画像ファイルの存在有無
			String bodyTemp =
				this.mptText.replace(
						"hmma01633.html?printType=2&amp;dataPath=",
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator );
			if( false == this.hmCommonLogic.isExistHtmlImg( bodyTemp ) ) {
				throw new SRuntimeException( "Eapp0041" );
			}

			// 本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			this.mptText = this.mptText.replace( HmConst.RITCH_TEXT_SLUSH, "/" );
			this.mptText = this.mptText.replace( "\\", "/" );
			String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.smdHtmlTempDir + "/";
			String destStr = this.mptNo + "/";
			this.mptText = this.mptText.replace( srcStr, destStr );

			if( null == this.mptDtoEdit ) {
				this.mptDtoEdit =
					this.hmma01612Logic.selectMpt( this.hansokuUserDto.getCompanyCd(), this.mptNo );
			}

			// 更新
			this.hmma01612Logic.doUpdate( this, this.hansokuUserDto );

			// 一時フォルダからメールテンプレフォルダへHTML画像を移動
			if( null != this.smdHtmlTempDir ) {
				this.hmma01612Logic.moveMptTmp( this );
			}

			// イメージフォルダのパス
			String imagePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.getHansokuUserDto().getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				HmConst.MPT_FOLDER_NAME +
				File.separator +
				this.mptNo +
				File.separator +
				HmConst.MAIL_HTML_IMG_FOLDER_NAME;

			// HTMLで未使用のファイルを削除
			this.hmCommonLogic.deleteNoUseHtmlImgFile( this.mptText, imagePath);
		} else {

			// 更新
			this.hmma01612Logic.doUpdate( this, this.hansokuUserDto );
		}

		// 一覧画面に遷移
		this.attachFileNameItems = null;
		this.attachFileNameHt = null;
		this.attachIdx = 0;

		//ディスク使用容量更新
		hmMailProUpdMailBoxUsedSizeLogic.setCompanyCd(this.hansokuUserDto.getCompanyCd());
		//バッチ（Hmma01698STask）では５分前だったけど画面では現在にした
		Timestamp timestamp = GrDate.getSysTimestamp();
		hmMailProUpdMailBoxUsedSizeLogic.updMailBoxUsedSize(timestamp);

		return Hmma01609Page.class;
	}

	/**
	 * アップロードファイル設定
	 */
	private void setUploadFileInfo() throws IOException {

		// メールテンプレート添付ファイルテンポラリフォルダのファイルの設定
		if( null != this.attachFileNameItems
				&& 0 < this.attachFileNameItems.size() ) {
			// ファイルあり
			this.mptImageFlg = true;

		} else {
			// ファイルなし
			this.mptImageFlg = false;
			this.attachFileNameItems = null;
		}
	}

	/**
	 * 添付ファイル追加
	 * @return
	 */
	public void doAddAttachFile() throws IOException {

		List<Object> ret =
			super.doAddAttachFile( this.attachFile, this.attachFileNameItems, this.attachFileNameHt, this.attachIdx, HmConst.MPT_TEMP_FOLDER_NAME );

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
		this.hmma01612Logic.uploadAttachFileTmp( haUserTmpDir, this.attachFile, encodedFileName );
	}

	/**
	 * 添付ファイル削除
	 *
	 */
	public void doDelAttach() {

		if( null != this.attachFileNameItems &&
				0 < this.attachFileNameItems.size() ) {

			// メール送信後に一時格納ディレクトリ内のファイルを全て削除するので、
			// ここではリストからの削除のみ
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

		Integer idx = this.attachFileNameHt.get( URLEncoder.encode( this.attachFileNameItems.get( this.selAttachIdx ), "utf-8" ) );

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
			HmConst.MPT_TEMP_FOLDER_NAME +
			File.separator +
			idx;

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

		return Hmma01612Page.class;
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
				this.hmma01612Logic.uploadHtmlImage2Smgtmp( this.attachFileHtmlImg, this.smdHtmlTempDir, this.hansokuUserDto );
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			this.attachFileHtmlImgName = GrFile.getFileName( this.attachFileHtmlImgUrl );
		}
		this.attachFile = null;
	}
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 詳細画面遷移ボタン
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
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
				"mptNo," +														// 一覧からGETで詳細画面に渡されるテンプレ番号
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01611() {

		return Hmma01611Page.class;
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
						return 	"selectMpf('hmma01612Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01612Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01612Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01612Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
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
				HmConst.MPT_FOLDER_NAME +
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
		}
	}

	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01612Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

	/**
	 * 添付ファイル削除ボタンクリックイベント
	 * @return
	 */
	public String getDoDelAttachLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01612Form:attachFileNameItems:" + this.attachFileNameIndex + ":doDelAttach');";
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
}
