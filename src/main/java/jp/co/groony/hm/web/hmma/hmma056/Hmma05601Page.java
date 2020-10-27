/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 掲示板スレッド
 * @author hamada
 *
 */
public class Hmma05601Page extends Hmma056Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma056_hmma05601";	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05601Logic hmma05601Logic;
	

/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * ログインユーザー名（表示用）
	 */
	@PageScope
	public String userName;
	
	/**
	 * スレッドタイトル
	 */
	@PageScope
	public String threadTitle;
	
	/**
	 * レス内容表示用
	 */
	@PageScope
	public List<BbsWriteDataDto> resItems;	
	
	/**
	 *  レス番号
	 */
	@PageScope
	public Long bbsWriteDataCd;
	
	/**
	 * レス内容一覧
	 */
	@PageScope
	public String bbsWriteText;
	
	/**
	 * 書き込みユーザー（表示用）
	 */
	@PageScope
	public String haUserName;
	
	/**
	 * アップロード画像
	 */
	@PageScope
	public String bbsUploadImgPath;
	
	/**
	 * 画像レスポンス表示用
	 */
	@PageScope
	public String imgUrl;
	
	/**
	 * レス番号（表示用）
	 */
	@PageScope
	public Integer bbsWriteDataNo;
	
	/**
	 * 書き込み日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp timestamp;
	
	/**
	 * 添付ファイル
	 */
	@SubapplicationScope
	public String attachFileName;
	
	/**
	 * 添付ファイルリンク
	 */
	@PageScope
	public String openAttach;
	
/*----------------------------------------------*/
/* 作業タスク一覧表示項目 						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 検索項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 入力項目		 								*/
/*----------------------------------------------*/
	
	/**
	 * レス内容
	 */
	@PageScope
	public String resText;
	
	/**
	 * 掲示板画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;	
	
	/**
	 * 画像の一時フォルダ
	 */
	@SubapplicationScope
	public String imageTmpFolder;
		
		
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	/**
	 * 画面遷移時に表示するメッセージのID
	 */
	@PageScope
	public String messageId;
	
	/**
	 * レスが100になったら表示
	 */
	@PageScope
	public String messageOverLimit;
	
	/**
	 * 編集削除可能フラグ
	 */
	@PageScope
	public boolean autherFlg;
	
	/**
	 * 画像表示フラグ
	 */
	@PageScope
	public boolean displayImgFlg;	
	
	/**
	 * お気に入り情報DTO
	 */
	@PageScope
	public BbsFavoriteThreadDto bbsFavoriteDto;
	
	/**
	 * お気に入りに追加可能フラグ
	 */
	@PageScope
	public boolean addFlg;
	
	/**
	 * お気に入りから削除可能フラグ
	 */
	@PageScope
	public boolean deleteFlg;
	
	/**
	 * レスポンスデータ表示フラグ
	 */
	@PageScope
	public boolean downloadFileFlg;
	
	/**
	 * 書き込み可能フラグ
	 */
	@PageScope
	public boolean resDisabledFlg;
	
	/**
	 * ガジェットから呼び出された場合の引数
	 */
	@PageScope
	public Long gadgetCategoryCd;
	
	/**
	 * ガジェットから呼び出された場合の引数
	 */
	@PageScope
	public Long gadgetthreadCd;
	
	/**
	 * 書き込み編集フラグ
	 */
	@PageScope
	public boolean blnWriteFlg;
	
	/**
	 * 選択行
	 */
	@PageScope
	public Integer selectedIndex;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * 選択されたカテゴリコード
	 */
	@SubapplicationScope
	public Long selectedCateogryCd;
	
	/**
	 * 選択されたスレッドコード
	 */
	@SubapplicationScope
	public Long selectedThreadCd;
	
	/**
	 * 選択されたレス番号
	 */
	@PageScope
	public long selectedResCd;
	
	/**
	 * ログインユーザID
	 */
	@PageScope
	public String loginUserId;
	
	/**
	 * ログインユーザ名
	 */
	@PageScope
	public String loginUserName;	

	/**
	 * レス内容一覧Index
	 */
	@PageScope
	public Integer resIndex;
	
	/**
	 * 画像Path
	 */
	@PageScope
	public String imagePath;
	
	
	
/*----------------------------------------------*/
/* リダイレクトスコープ							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
    
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException  {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}		
		
		// 各初期値等設定
		this.settingInitData();

		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		// 画面に表示する情報を取得
		this.settingDispData();

		// 画像コピー
		this.setImageCopyToDisplay();
		
		return null;
	}		
	
	/**
	 * 各初期値等設定
	 *
	 */
	public void settingInitData() {
		
		 // ガジェットからの引数をセット
		if (this.gadgetCategoryCd != null) {
			this.selectedCateogryCd = this.gadgetCategoryCd;
		}
		
		 // ガジェットからの引数をセット
		if (this.gadgetthreadCd != null) {
			this.selectedThreadCd = this.gadgetthreadCd;
		}
		
		// ログインユーザID
		this.loginUserId =
			this.getHansokuUserDto().getHaUserId();
		// ログインユーザ名
		this.loginUserName = 
			this.getHansokuUserDto().getHaUserName();
		
		// ログインユーザー名（表示用）
		this.userName = "名前：" + this.loginUserName;
		
		// スレッドタイトル
		BbsThreadDto dto = this.hmma05601Logic.getThreadTitleInfo(this);
		this.threadTitle = dto.getBbsThreadName();
	
		this.imagePath = "";
		this.attachFileHtmlImg = null;
		this.attachFileName = null;
		
		this.messageId = "";		
	}
	
	/**
	 * 画像コピー
	 * @throws IOException
	 */
	public void setImageCopyToDisplay() throws IOException {
		this.hmma05601Logic.copySmgImage2Smgtmp(this.selectedCateogryCd , this.selectedThreadCd, this.hansokuUserDto);
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	public void settingDispData() {
		
		// ログインユーザID
		this.loginUserId =	this.getHansokuUserDto().getHaUserId();
		// ログインユーザ名
		this.loginUserName = this.getHansokuUserDto().getHaUserName();
		
		// ログインユーザー名（表示用）
		this.userName = "名前：" + this.loginUserName;		
		
		BbsThreadDto dto = this.hmma05601Logic.getThreadTitleInfo(this);
		this.threadTitle = dto.getBbsThreadName();		
		
		// レス内容
		this.resItems = this.hmma05601Logic.getThreadWriteData(this); 
	
		// お気に入り情報
		this.bbsFavoriteDto = this.hmma05601Logic.getFavoriteInfo(this);
		if (this.bbsFavoriteDto == null ) {
			this.addFlg = true;
			this.deleteFlg = false;
		} else {
			this.addFlg = false;
			this.deleteFlg = true;
		}
		this.resDisabledFlg =  this.hmma05601Logic.chkMaxResCount(this.hansokuUserDto.getCompanyCd(),this.selectedCateogryCd, this.selectedThreadCd );
		if (this.resDisabledFlg == true) {
			this.messageOverLimit = "このスレッドにはもう書き込めません。新しいスレッドを建ててください。";
		} else {
			this.messageOverLimit = "";
			
		}
	}	
	
	/**
	 * レス書き込み
	 * @return
	 * @throws Exception
	 */
	public Class doWriteRes() throws Exception {
		boolean blnVar = false;
		this.messageId = "";

		if (this.hansokuUserDto.getCompanyCd() == null) {
			return null;
		}

		if (this.selectedCateogryCd == null) {
			return null;
		}

		if (this.selectedThreadCd == null) {
			return null;
		}
		
		// 入力値チェック レス本文
		if (this.resText != null) {
			if (this.resText != "") {
				blnVar = true;
			}
		}
			
		// 入力値チェック 画像
		// 添付ファイルの種類にチェックはかけない
		/**
		if (this.attachFileHtmlImg != null) {
			String strVar = this.attachFileHtmlImg.getName();
			String strVarChk = strVar.substring(strVar.lastIndexOf(".")+1, strVar.length());
			if (strVarChk.compareToIgnoreCase("jpg") == 0 
					|| strVarChk.compareToIgnoreCase("jpeg") == 0
					|| strVarChk.compareToIgnoreCase("gif") == 0
					|| strVarChk.compareToIgnoreCase("png") == 0 
					|| strVarChk.compareToIgnoreCase("bmp") == 0) {
				blnVar = true;
				doAddAttachImage();
			} else {
				this.messageId	= "そのファイルは送信できません。";		
				return null;
			}			
		}
		**/
		// 添付ファイルチェックなし版
		if (this.attachFileName == null) { 
			if (this.attachFileHtmlImg != null) {
				blnVar = true;
				doAddAttachImage();
			}	
		} else {
			this.imagePath = this.attachFileName;
			blnVar= true;
		}
		
		if (blnVar == true) {
		// チェックOK	
			this.hmma05601Logic.insertResInfo(this);
			this.resText = null;
			this.attachFileHtmlImg = null;
			this.attachFileName = null;
			this.selectedIndex = null;
			this.blnWriteFlg = false;
		} else {
		// チェックNG
			this.messageId = "本文または添付ファイルを入力してください";
		}
		return null;
	}
	
	/**
	 * レス更新
	 * @return
	 * @throws Exception
	 */
	public Class doWriteUpdateRes() throws Exception {
		boolean blnVar = false;
		this.messageId = "";

		if (this.hansokuUserDto.getCompanyCd() == null) {
			return null;
		}

		if (this.selectedCateogryCd == null) {
			return null;
		}

		if (this.selectedThreadCd == null) {
			return null;
		}
		
		// 入力値チェック レス本文
		if (this.resText != null) {
			if (this.resText != "") {
				blnVar = true;
			}
		}
			
		// 入力値チェック 画像
		// 添付ファイルの種類にチェックはかけない
		/**
		if (this.attachFileHtmlImg != null) {
			String strVar = this.attachFileHtmlImg.getName();
			String strVarChk = strVar.substring(strVar.lastIndexOf(".")+1, strVar.length());
			if (strVarChk.compareToIgnoreCase("jpg") == 0 
					|| strVarChk.compareToIgnoreCase("jpeg") == 0
					|| strVarChk.compareToIgnoreCase("gif") == 0
					|| strVarChk.compareToIgnoreCase("png") == 0 
					|| strVarChk.compareToIgnoreCase("bmp") == 0) {
				blnVar = true;
				doAddAttachImage();
			} else {
				this.messageId	= "そのファイルは送信できません。";		
				return null;
			}			
		}
		**/
		// 添付ファイルチェックなし版
		if (this.attachFileName == null) {
			if (this.attachFileHtmlImg != null) {
				blnVar = true;
				doAddAttachImage();
			}		
		} else {
			this.imagePath = this.attachFileName;
			blnVar = true;
		}
		
		if (blnVar == true) {
		// チェックOK	
			this.hmma05601Logic.updateResInfo(this);
			this.resText = null;
			this.attachFileHtmlImg = null;
			this.attachFileName = null;
			this.selectedIndex = null;
			this.blnWriteFlg = false;
		} else {
		// チェックNG
			this.messageId = "本文または添付ファイルを入力してください";
		}
		return null;
	}
	
	/**
	 * 掲示板画像アップロード
	 * @return
	 */
	public void doAddAttachImage() throws Exception {
		//ファイルアップロード
		if(null != this.attachFileHtmlImg){
			if (GrStr.isBlank(this.imageTmpFolder)) {
				this.imageTmpFolder = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
				File.separator +
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				this.hansokuUserDto.getCompanyCd() + 
				File.separator +
				HmConst.USER_FOLDER_NAME + 
				File.separator +
				this.hansokuUserDto.getHaUserId()  +
				File.separator +
				HmConst.BBS_DATA_TEMP_FOLDER_NAME +
				File.separator +
				this.selectedCateogryCd +
				File.separator +
				this.selectedThreadCd;						
			}
			
			//ファイル名
			String upfn = "fn" + GrStr.getRandomStr() + "." + GrFile.getExtention(this.attachFileHtmlImg.getName());
			//アップロードパス生成
			String wFilePath = this.hmma05601Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);
			//アップロード
			this.hmCommonLogic.uploadFile(this.attachFileHtmlImg, wFilePath);
			// DBに入れるのはファイル名だけ
			this.imagePath = upfn;

		}		

		this.attachFileHtmlImg = null;
	}		
	
	/**
	 * 更新処理
	 * @return
	 * @throws Exception
	 */
	public Class doEditRes() throws Exception {
		this.messageId = "";
		this.selectedCateogryCd = this.resItems.get(this.resIndex).getBbsCategoryCd();
		this.selectedThreadCd = this.resItems.get(this.resIndex).getBbsThreadCd();
		this.selectedResCd = this.resItems.get(this.resIndex).getBbsWriteDataCd();

		this.resText = this.resItems.get(this.resIndex).getBbsWriteText();
		this.attachFileName = this.resItems.get(this.resIndex).getBbsUploadImgPath();
		this.attachFileHtmlImg = null;
		
		this.selectedIndex = this.resIndex;
		this.blnWriteFlg = true;
		
		return null;
	}
	
	/**
	 * ファイルダウンロード
	 * @throws IOException
	 */
	public void doDownload() throws IOException {
		
		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getHaUserId() + 
			File.separator +
			HmConst.BBS_DATA_TEMP_FOLDER_NAME +
			File.separator +
			HmConst.BBS_DATA_TEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() +									
			File.separator +
			this.resItems.get(this.resIndex).getBbsUploadImgPath() ;
		
		final File file = new File(filename);
		// 09/12/01 ootsubo 
		// "application/octet-stream"だとsafariはファイルの種類を判断できず、勝手に拡張子を付けてしまう。
//		this.response.setContentType( "application/octet-stream" );
		this.response.setContentType( "binary/octet-stream" );
		
		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//				System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}	
	
	
	/**
	 * ファイルダウンロード（編集）
	 * @throws IOException
	 */
	public void doDownloadAttach() throws IOException {
		
		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getHaUserId() + 
			File.separator +
			HmConst.BBS_DATA_TEMP_FOLDER_NAME +
			File.separator +
			HmConst.BBS_DATA_TEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() +									
			File.separator +
			this.attachFileName;
		
		final File file = new File(filename);
		// 09/12/01 ootsubo 
		// "application/octet-stream"だとsafariはファイルの種類を判断できず、勝手に拡張子を付けてしまう。
//		this.response.setContentType( "application/octet-stream" );
		this.response.setContentType( "binary/octet-stream" );
		
		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//				System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}		
	
	/**
	 * 削除処理
	 * @return
	 */
	public Class doDelRes() {
		this.selectedCateogryCd = this.resItems.get(this.resIndex).getBbsCategoryCd();
		this.selectedThreadCd = this.resItems.get(this.resIndex).getBbsThreadCd();
		this.selectedResCd = this.resItems.get(this.resIndex).getBbsWriteDataCd();
		this.messageId = "";
		this.hmma05601Logic.deleteResInfo(this);
		
		return null;
	}

	/**
	 * 画面初期化
	 */
	public Class doClearRes() {
		this.resText = null;
		this.imagePath = null;
		this.attachFileName = null;
		this.blnWriteFlg = false;
		this.attachFileHtmlImg = null;
		
		return null;
	}
	
	/**
	 * 画像削除
	 * @return
	 */
	public Class doDelAttach() {
		this.attachFileName = null;
		this.imagePath = null;
		return null;
	}
	
	/**
	 * お気に入り追加
	 * @return
	 */
	public Class doAddFavorite() {
		this.messageId = "";
		this.hmma05601Logic.insertFavoriteInfo(this);
		return null;
	}
	
	
	/**
	 * お気に入り削除
	 * @return
	 */
	public Class doDeleteFavorite() {
		this.messageId = "";
		this.hmma05601Logic.deleteFavoriteInfo(this);
		return null;
	}
	
	/**
	 * 
	 * @author shimajiri;2010/08/21
	 * @return
	 */
	public Class doDeleteThread(){
		try{
			this.hmma05601Logic.delThread(this.getHansokuUserDto().getCompanyCd(), this.selectedCateogryCd, this.selectedThreadCd);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}
		return Hmma05600Page.class;
	}
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 掲示板TOP画面ページ遷移
	 * @return
	 */
	public Class doHmma05600() {
		return Hmma05600Page.class;
	}
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 送信ボタン制御
	 * @return
	 */
	public boolean getdoWriteResLinkDisabled() {
		return this.resDisabledFlg;
	}
	
	/**
	 * 編集ボタン表示 
	 * @return　
	 */
	public boolean isabledautherFlg() {
		boolean blnVar = false;
		// 削除フラグが立っている
		if (this.resItems.get(this.resIndex).getBbsWriteDelFlg() == true) {
			return false;
		}
		
		if (this.resItems != null && this.resItems.size() > 0) {
        	if (this.resItems.get(this.resIndex).getHaUserId().equals(this.hansokuUserDto.getHaUserId())) {
            	blnVar = true;
        	}
        } else {
        	blnVar = false;
        }
		
        return blnVar;
	}
	
	/**
	 * 削除ボタン表示
	 * @return
	 */
	public boolean isabledResdeleteFlg() {
		boolean blnVar = false;
		// 削除フラグが立っている場合
		if (this.resItems.get(this.resIndex).getBbsWriteDelFlg() == true) {
			return false;
		}
		
		if (this.resItems != null && this.resItems.size() > 0) {
			if (this.resItems.get(this.resIndex).getHaUserId().equals(this.hansokuUserDto.getHaUserId())) {
				blnVar = true;
			}
		} else if (this.hansokuUserDto.getRoleKbn().equals("2")) {
			blnVar = true;
		} else {
			blnVar = false;
		}
		return blnVar;
	}
	
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getResrowStyleClass() {
		if (this.selectedIndex != null) {
			if (this.selectedIndex.equals(this.resIndex)) {
				return "table_selected";
			}
		}
		
		return (this.resIndex + 1) % 2 == 0 ? "table_alt" : "";
	}
	
	/**
	 * お気に入りに追加ボタン表示
	 * @return
	 */
	public boolean isabledaddFlg() {
		boolean blnVar = false;
		if (this.addFlg == true) {
			blnVar = true;
		}
		return blnVar;
	}
	
	/**
	 * 画像表示（編集）
	 * @return
	 */
	public boolean isattachFileFlg() {
		boolean blnVar = false;
		if (this.attachFileName != null) {
			blnVar = true;
		}
		return blnVar;
	}
	
	
	/**
	 * お気に入りから削除ボタン表示
	 * @return
	 */
	public boolean isableddeleteFlg() {
		boolean blnVar = false;
		if (this.deleteFlg == true) {
			blnVar = true;
		}
		return blnVar;
	}
	
	/**
	 * 画像表示フラグ
	 * @return
	 */
	public boolean isableddisplayImgFlg() {
		boolean blnVar = false;
		if (this.bbsUploadImgPath != null) {
			if (this.bbsUploadImgPath != "") {
				String strVar = this.bbsUploadImgPath.substring(this.bbsUploadImgPath.lastIndexOf(".")+1, this.bbsUploadImgPath.length()); 
				if (strVar.compareToIgnoreCase("jpg") == 0
					|| strVar.compareToIgnoreCase("jpeg") == 0
					|| strVar.compareToIgnoreCase("gif") == 0
					|| strVar.compareToIgnoreCase("png") == 0 )  {
					blnVar = true;
				}
			}
		}
		return blnVar;
	}
	
	/**
	 * レスポンス表示フラグ
	 * @return
	 */
	public boolean isableddownloadFileFlg() {
		boolean blnVar = false;
		if (this.bbsUploadImgPath != null) {
			if (this.bbsUploadImgPath != "") {
				String strVar = this.bbsUploadImgPath.substring(this.bbsUploadImgPath.lastIndexOf(".")+1, this.bbsUploadImgPath.length()); 
				if (strVar.compareToIgnoreCase("jpg") != 0
						&& strVar.compareToIgnoreCase("jpeg") != 0
						&& strVar.compareToIgnoreCase("gif") != 0
						&& strVar.compareToIgnoreCase("png") != 0 )  {				
					blnVar = true;
				}
			}
		}
		return blnVar;
	}
	
	/**
	 * 更新ボタン制御
	 * @return
	 */
	public boolean getdoWriteUpdateResLinkDisabled() {
		boolean blnVar = true;
		if (this.blnWriteFlg == true) {
			blnVar = false;
		}

		return blnVar;
	}
	
	/**
	 * 画像表示制御
	 * @return
	 * @throws IOException
	 */
	public String getbbsImgPathSrc() throws IOException {

		String strVar = "";
		if (this.resItems.get(this.resIndex).getBbsUploadImgPath() != null) {
			if (this.resItems.get(this.resIndex).getBbsUploadImgPath() != "") {
				String strVar2 = this.bbsUploadImgPath.substring(this.bbsUploadImgPath.lastIndexOf(".")+1, this.bbsUploadImgPath.length()); 
				if (strVar2.compareToIgnoreCase("jpg") == 0
					|| strVar2.compareToIgnoreCase("jpeg") == 0
					|| strVar2.compareToIgnoreCase("gif") == 0
					|| strVar2.compareToIgnoreCase("png") == 0)  {
					String smdHtmlTempDir =
						HmConst.COMPANY_FOLDER_NAME + 
						File.separator +
						this.hansokuUserDto.getCompanyCd() + 
						File.separator +
						HmConst.USER_FOLDER_NAME + 
						File.separator +
						this.hansokuUserDto.getHaUserId() + 
						File.separator +
						HmConst.BBS_DATA_TEMP_FOLDER_NAME +
						File.separator +
						HmConst.BBS_DATA_TEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() +									
						File.separator +
						this.bbsUploadImgPath;

					return 	"hmma05603.html" +
					"?printType=" + HmConst.PRINT_TYPE_BINARY +
					"&dataPath=" + smdHtmlTempDir;					
					
				}	
			}
		}
		return strVar;
	}
	
	/**
	 * 画像表示
	 * @return
	 * @throws IOException
	 */
	public String getiFrmBbsImgPathSrc() throws IOException {
		if( true == GrStr.isBlank( this.resItems.get(this.resIndex).getBbsUploadImgPath() ) ) {
			return "";
		} else  {
			String smdHtmlTempDir =
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				this.hansokuUserDto.getCompanyCd() + 
				File.separator +
				HmConst.USER_FOLDER_NAME + 
				File.separator +
				this.hansokuUserDto.getHaUserId() + 
				File.separator +
				HmConst.BBS_DATA_TEMP_FOLDER_NAME +
				File.separator +
				HmConst.BBS_DATA_TEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() +									
				File.separator +
				this.bbsUploadImgPath;

			return 	"hmma05603.html" +
			"?printType=" + HmConst.PRINT_TYPE_BINARY +
			"&dataPath=" + smdHtmlTempDir;
		}		
		
	}

	
	/**
	 * 画像アップロードDisabled制御
	 * @return
	 */
	public boolean getattachFileHtmlImgDisabled() {
		boolean blnVar = false;
		if (this.attachFileName != null) {
			blnVar = true;
		}		
		return blnVar;
	}
	
	/**
	 * アップロードhtml画像のソース
	 * @return
	 * @throws IOException 
	 */
	/***
	public String getimgUrlHref() throws IOException {
		if( true == GrStr.isBlank( this.resItems.get(this.resIndex).getBbsUploadImgPath() ) ) {
			return "";
		} else  {
			String strVar2 = this.bbsUploadImgPath.substring(this.bbsUploadImgPath.lastIndexOf(".")+1, this.bbsUploadImgPath.length()); 			
			if (strVar2.compareToIgnoreCase("bmp") == 0 ) {
			
				String smdHtmlTempDir =
					HmConst.COMPANY_FOLDER_NAME + 
					File.separator +
					this.hansokuUserDto.getCompanyCd() + 
					File.separator +
					HmConst.USER_FOLDER_NAME + 
					File.separator +
					this.hansokuUserDto.getHaUserId() + 
					File.separator +
					HmConst.BBS_DATA_TEMP_FOLDER_NAME +
					File.separator +
					HmConst.BBS_DATA_TEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() +									
					File.separator +
					this.bbsUploadImgPath;
				
				return 	"hmma05603.html" +
				"?printType=" + HmConst.PRINT_TYPE_BINARY +
				"&dataPath=" + smdHtmlTempDir;
			} else {
				return "";
			}
		}
	}
	***/		
	
	/**
	 *  選択番号表示
	 */
	public String getEditTargetDisplay() {
		String strVar = "";
		if (this.selectedIndex != null) {
			if (this.selectedIndex.equals(this.resIndex)) {	
				strVar = "書き込み番号：" + this.selectedResCd + "を編集中です。";
			}
		}
		return strVar;
	}
	
	/**
	 * レステキスト表示
	 * @return
	 */
	public boolean isableddisplayWriteTextFlg() {
		boolean blnVar = true;

		if (this.resItems.get(this.resIndex).getBbsWriteDelFlg() == true) {
			blnVar = false;
		} else {
			blnVar = true;
		}
			
		return blnVar;
	}
	/**
	 * 投稿が削除してある時ボタンセルの分を結合する
	 * @author shimajiri;2010/08/26
	 * @return
	 */
	public String getresTdrowColspan(){
		return this.resItems.get(this.resIndex).getBbsWriteDelFlg() ? "4" : "2" ;
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getdoEditResLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma05601Form:resItems:" + this.resIndex + ":doEditRes');";
	}	

	/**
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getdoDelResLikOnclick() {
		return "linkSubmit('includeChildBody:hmma05601Form:resItems:" + this.resIndex + ":doDelRes');";
	}	
	
	/**
	 * ダウンロードボタンオンクリックイベント
	 * @return
	 */
	public String getdoDownloadLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma05601Form:resItems:" + this.resIndex + ":doDownload');";
	}
}
