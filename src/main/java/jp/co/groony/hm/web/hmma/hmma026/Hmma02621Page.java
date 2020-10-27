/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ニュースレターテンプレート新規登録画面
 * @author shirokawa
 *
 */
public class Hmma02621Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	public String nltName;
	/**
	 * ニュースレタータイトル
	 */
	@PageScope
	@Length(maximum=200, target="doInsert")
	public String nltTitle;
	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * ニュースレター本文
	 */
	@PageScope
	@Length(maximum=18000, target="doInsert")
	public String nltText;
	/**
	 * ニュースレター署名
	 */
	@PageScope
	@Length(maximum=4000, target="doInsert")
	public String nltSign;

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
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String nltTxtFormat;
	
	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;
	
	/**
	 * メール画像名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileHtmlImgNameItems;
	
	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;
	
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
	
	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nltTextText;
	
	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nltTextHtml;
	
	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nltSignText;
	
	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nltSignHtml;
	
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nltTempDir;
	
	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;
	
	/**
	 * 存在チェック用のテンプレート名（ajaxパラメータ）
	 */
	@PageScope
	public String chkNltName;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@PageScope
	public Integer insNltNo;
/*----------------------------------------------*/
/* 画面保持項目	Hmma02620						*/
/*----------------------------------------------*/		
	/**
	 * テンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schNltName;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02620;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02620;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02620;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;
	
	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma02621Logic hmma02621Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02621";
	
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
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.doAttachProc();
			this.attachProcFlg = false;
			return null;
		}
		
		//書式区分の初期設定
		this.nltTxtFormat = HmConst.SMG_SEND_FORMAT_TEXT;	//テキスト
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
		return null;
	}
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schNltName,pageNum02620,sortType02620,pageLimit02620")
	public Class doHmma02620() {

		//一覧画面に遷移
		return Hmma02620Page.class;
	}
	
	/**
	 * ニュースレターテンプレート登録トランザクション
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doInsert() 
	throws SRuntimeException, IOException {
		
		//データチェック
//		this.hmCommonLogic.validateUploadImg(this.uploadedFile);
		
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(nltTxtFormat)) {
			if (!this.hmCommonLogic.isExistHtmlImg(this.nltText)) {
				FacesMessageUtil.addInfoMessage("Eapp0041");
				return null;
		    }
		}
		
		//登録
		this.hmma02621Logic.doInsert(this);
		this.insNltNo = this.hmma02621Logic.getInsNltNo();
		
		if (GrStr.isBlank(this.nltSign)) { this.nltSign = ""; }
		if (GrStr.isBlank(this.nltText)) { this.nltText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.nltText = this.nltText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nltText = this.nltText.replace("\\", "/");
		this.nltSign = this.nltSign.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nltSign = this.nltSign.replace("\\", "/");
		
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.nltTempDir + "/";
		String destStr = insNltNo + "/";
		this.nltText = this.nltText.replace(srcStr, destStr);
		this.nltSign = this.nltSign.replace(srcStr, destStr);
		
		//更新
		this.hmma02621Logic.updNlTemplate(this);
		
		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma02621Logic.moveNlttmp(this.getHansokuUserDto().getCompanyCd(), this.nltTempDir, this.insNltNo);
		
		//イメージフォルダのパス
		String imagePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + 
			HmConst.NLT_FOLDER_NAME + File.separator +
			this.insNltNo + File.separator + 
			HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
		
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.nltText + this.nltSign, imagePath);
		
		//一覧画面に遷移
		return Hmma02620Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 添付ファイル追加
	 * @return
	 */
	public void doAddAttachFile() throws IOException {
		
		if( null != this.attachFile ) {
			
			if( null == this.attachFileNameItems ) {
				this.attachFileNameItems = new ArrayList<String>();
			}
			if( null == this.attachFileNameHt ) {
				this.attachFileNameHt = new Hashtable<String, Integer>();
			}
			
			// リストの連番
			this.attachIdx++;
			
			// ファイル名
			String fileName = GrFile.getFileName( this.attachFile.getName() );
			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
			String newName = this.getAttachFileName( fileName, this.attachFileNameItems );
			
			// 画面表示用のファイル名リスト
			this.attachFileNameItems.add( newName );
			
			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( newName, this.attachIdx );
			
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.nltTempDir)) {
				this.nltTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			
			//ニュースレターテンプレート添付画像テンポラリフォルダに画像をアップロード
			this.hmma02621Logic.uploadImage2Nlttmp(this.attachFile, this.hansokuUserDto, this.attachIdx, this.nltTempDir, newName);
			
		}
		
		this.attachFile = null;
	}
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma02621.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}	
	
	
	
	/**
	 * 添付ファイル削除
	 *
	 */
	public void doDelAttach() throws IOException {
		
		if( null != this.attachFileNameItems &&
				0 < this.attachFileNameItems.size() ) {
			
			Integer attachIdx = 
				this.attachFileNameHt.get( this.attachFileNameItems.get( this.attachFileNameIndex ) );
				
			String filePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getCompanyCd() + File.separator +
				HmConst.NLT_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + 
				this.nltTempDir + File.separator +
				HmConst.NL_IMG_FOLDER_NAME + File.separator +
				attachIdx + File.separator;
			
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
			throw new SRuntimeException( "Iapp1261" );
		}
		
		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		
		if( null == this.attachFileNameHt || 0 == this.attachFileNameHt.size() ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		Integer idx = this.attachFileNameHt.get( fileName );
		
		String attachFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + 
			this.nltTempDir + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx + File.separator;
		
		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma02621Page.class;
	}
	
	/**
	 * アップロード画像のソース
	 * @return
	 * @throws IOException 
	 */
	public String getAttachFileHtmlImgUrlSrc() throws IOException{
		if (GrStr.isBlank(this.attachFileHtmlImgUrl)) {
			return "";
		} else {
			return this.attachFileHtmlImgUrl;
		}
	}
	
	/**
	 * HTML画像アップロード
	 * @return
	 */
	public void doAddAttachFileHtmlImg() throws IOException, InterruptedException {
		
		if( null != this.attachFileHtmlImg ) {
			
			if( null == this.attachFileHtmlImgNameItems ) {
				this.attachFileHtmlImgNameItems = new ArrayList<String>();
			}
			
//			// アップロードファイル名チェック
//			if( true == GrFile.invalidName( GrFile.getFileName( this.attachFileHtmlImg.getName() ) ) ) {
//	    		Object[] args = { this.attachFileHtmlImg.getName() };
//	    		throw new SRuntimeException( "Wapp0003", args );
//			}
			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFileHtmlImg.getName(), false ) ) {
				Object[] args = { this.attachFileHtmlImg.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}
			
			// ファイル名
//			String fileName = GrFile.getFileName( this.attachFileHtmlImg.getName() );
//			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
//			String newName = this.getAttachFileName( fileName, this.attachFileHtmlImgNameItems );
			String newName = GrStr.getRandomStr(5,5) + "." + GrFile.getExtention(this.attachFileHtmlImg.getName());
			// ファイル名リスト
			this.attachFileHtmlImgNameItems.add( newName );
			
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.nltTempDir)) {
				this.nltTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			
			//ニュースレターHTML画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma02621Logic.uploadHtmlImage2Nlttmp(this.attachFileHtmlImg, this.nltTempDir, this.hansokuUserDto, this.expandRate, newName);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			
    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.nltText + this.nltSign);
    		
    		long fSize = 0;
        	for(String fpath : (List<String>) fList) {
        		File f = new File(fpath);
        		if (f != null) {
        			fSize += f.length();
        		}
        	}
    		if (fSize > limSizeNum) {
    			this.attachFileHtmlImgUrl = "";
    			this.attachFileHtmlImgFlg = false;
    			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
    			Object[] args = { "ニュースレター", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}
		this.attachFileHtmlImg = null;
	}
	
	/**
	 * ニュースレターテンプレート名存在チェック
	 * @return 
	 * 		true  : 同一のテンプレート名あり
	 * 		false : 同一のテンプレート名なし
	 */
	public boolean ajaxChkNltName(){
		
		if(null == this.chkNltName) throw new SRuntimeException("Eapp0001");
		
		//存在チェック
		boolean ret = this.hmma02621Logic.chkNltName(this.hansokuUserDto.getCompanyCd(), this.chkNltName);
		
		return ret;
	}
	
}
