/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ニュースレターテンプレート変更画面
 * @author shirokawa
 *
 */
public class Hmma02623Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
	/**
	 * ニュースレター情報（更新用）
	 */
	@SubapplicationScope
	public List<NewsLetterTemplateDto> nltDtoForUpdItems;
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String nltName;
	/**
	 * ニュースレタータイトル
	 */
	@PageScope
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String nltTitle;
	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * 画像削除チェック
	 */
	@PageScope
	public boolean delOption;
	/**
	 * ニュースレター本文
	 */
	@PageScope
	@Length(maximum=18000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String nltText;
	/**
	 * ニュースレター署名
	 */
	@PageScope
	@Length(maximum=4000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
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
	@Required(target="doUpdate")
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
	 * 一時署名内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nltSignText;
	
	/**
	 * 一時署名内容（書式HTML用）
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
	
	/**
	 * ニュースレターテンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer nltNoSelected;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレター画像
	 */
	@PageScope
	public String nltImage;
	/**
	 * ニュースレター画像URL
	 */
	@PageScope
	public String imageUrl;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート名（更新前）
	 */
	@PageScope
	public String nltNameOld;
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
	 * 画像の有無
	 */
	@PageScope
	public boolean nltImageFlg;
	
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
	public transient Hmma02623Logic hmma02623Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02623";
	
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
		
		//画面入力パラメータチェック
		if(null == this.nltDtoForUpdItems) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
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
		
		//画面情報の初期設定
		if(GrStr.isBlank(this.nltName)){
    		
    		this.setInitPageInfo();
		}
		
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
	 * ニュースレターテンプレートの更新
	 * @throws IOException
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schNltName,pageNum02620,sortType02620,pageLimit02620")
	public Class doUpdate() 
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
		
		
		if (GrStr.isBlank(this.nltText)) { this.nltText = ""; }
		if (GrStr.isBlank(this.nltSign)) { this.nltSign = ""; }
		
		this.nltText = this.nltText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nltText = this.nltText.replace("\\", "/");
		this.nltSign = this.nltSign.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nltSign = this.nltSign.replace("\\", "/");
		
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr =
			HmConst.NLT_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nltTempDir + "/";
		String destStr =
			HmConst.NLT_FOLDER_NAME + "/" +
			this.nltDtoForUpdItems.get(0).getNltNo() + "/";
		this.nltText = this.nltText.replace(srcStr, destStr);
		this.nltSign = this.nltSign.replace(srcStr, destStr);
		
		this.nltDtoForUpdItems.get(0).setNltText(this.nltText);
		this.nltDtoForUpdItems.get(0).setNltSign(this.nltSign);
		this.nltDtoForUpdItems.get(0).setNltTextFormat(this.nltTxtFormat);
		
		//更新
		this.hmma02623Logic.doUpdate(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma02623Logic.moveNlttmp(this.getHansokuUserDto().getCompanyCd(), this.nltTempDir, this.nltDtoForUpdItems.get(0).getNltNo());
		
		//イメージフォルダのパス
		String imagePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + 
			HmConst.NLT_FOLDER_NAME + File.separator +
			this.nltDtoForUpdItems.get(0).getNltNo() + File.separator + 
			HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
		
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.nltText + this.nltSign, imagePath);
		
		//一覧画面に遷移
		return Hmma02620Page.class;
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
	 * ニュースレターテンプレート内容遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schNltName,pageNum02620,sortType02620,pageLimit02620,nltNoSelected")
	public Class doHmma02622() {

		//ニュースレターテンプレート内容に遷移
		return Hmma02622Page.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {
		
		//フォルダがなければ生成
		if (GrStr.isBlank(this.nltTempDir)) {
			this.nltTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		//ニュースレターテンプレートフォルダから、ニュースレターテンプレート一時フォルダに画像コピー
		this.hmma02623Logic.copyNltImage2Nlttmp(this.getHansokuUserDto().getCompanyCd(),this.nltTempDir,this.nltDtoForUpdItems.get(0).getNltNo());
		
		//画面情報の初期設定
		this.nltName = this.nltDtoForUpdItems.get(0).getNltName();
		
		this.nltTitle = this.nltDtoForUpdItems.get(0).getNltTitle();	
		this.nltText = this.nltDtoForUpdItems.get(0).getNltText();
		this.nltSign = this.nltDtoForUpdItems.get(0).getNltSign();
		this.regDate = this.nltDtoForUpdItems.get(0).getRegDate();
		this.nltTxtFormat = this.nltDtoForUpdItems.get(0).getNltTextFormat();
		
		//本文のsrcで使用しているURLを正規フォルダから一時フォルダへ書き換える
		String srcStr = 
			HmConst.NLT_FOLDER_NAME + "/" +
			this.nltDtoForUpdItems.get(0).getNltNo() + "/";
		String destStr = 
			HmConst.NLT_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nltTempDir + "/";
		this.nltText = this.nltText.replace(srcStr, destStr);
		this.nltSign = this.nltSign.replace(srcStr, destStr);
		
		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nltTxtFormat)) {
    		this.nltTextText = this.nltText;	
    		this.nltSignText = this.nltSign;
		} else {
        	this.nltTextHtml = this.nltText;
        	this.nltSignHtml = this.nltSign;
		}
		
		//添付ファイルの参照
		if ("true".equals(this.nltDtoForUpdItems.get(0).getNltImage()) && this.attachFileNameItems == null) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			this.nltDtoForUpdItems.get(0).getNltNo().toString() + File.separator +
    			HmConst.NL_IMG_FOLDER_NAME + File.separator;
			
			// ファイル名
			String fileName = "";
			
			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			if (dList != null) {
				for(File mgDir : (List<File>) dList){
					//フォルダ内のファイルを取得
					List<File> fList = GrFile.getFileListInDir( td + File.separator + mgDir.getName());
					for(File nltFile : (List<File>) fList){
						fileName = nltFile.getName();
	        			// 画面表示用のファイル名リスト
	        			this.attachFileNameItems.add( fileName );
	        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
	        			this.attachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
					}
	    			// リストの連番
	    			this.attachIdx = new Integer(mgDir.getName());
				}
			}
		}
		
		//HTML画像ファイルの参照
		if(null == this.attachFileHtmlImgNameItems && HmConst.SMG_SEND_FORMAT_HTML.equals(this.nltTxtFormat)){
			
			this.attachFileHtmlImgNameItems = new ArrayList<String>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			this.nltDtoForUpdItems.get(0).getNltNo().toString() + File.separator +
				HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
			
			//フォルダ内のファイルを取得
			List<File> fList = GrFile.getFileListInDir( td );
			if (fList != null) {
				for(File nltFile : (List<File>) fList){
	        		// 画面表示用のファイル名リスト
	        		this.attachFileHtmlImgNameItems.add( nltFile.getName() );
				}
			}
		}
		
		//画面制御情報の設定
		this.nltImageFlg = this.nltDtoForUpdItems.get(0).isNltImageFlg();
		
		//画面保持情報の設定
		this.nltNameOld = this.nltDtoForUpdItems.get(0).getNltName();

	}
	
	/**
	 * 画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getImageUrlHref(){
		return this.imageUrl;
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
			
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.hmma02623Logic.uploadImage2Nlttmp(this.attachFile, this.hansokuUserDto, this.attachIdx, this.nltTempDir, newName);
		}
		
		this.attachFile = null;
	}
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02623Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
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
		
		return Hmma02623Page.class;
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
			
			//ニュースレター添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma02623Logic.uploadHtmlImage2Nlttmp(this.attachFileHtmlImg, this.nltTempDir, this.hansokuUserDto, this.expandRate, newName);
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
    			Object[] args = { "メルマガ本文", limSizeStr };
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
		boolean ret = this.hmma02623Logic.chkNltName(this.hansokuUserDto.getCompanyCd(), this.chkNltName);
		
		return ret;
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma02623.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}	
}
