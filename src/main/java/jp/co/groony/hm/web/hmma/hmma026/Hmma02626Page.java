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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレターテンプレート詳細画面ページクラス
 * @author shirokawa
 *
 */
public class Hmma02626Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer nltNo;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * ニュースレターテンプレートDTO
	 */
	@SubapplicationScope
	public NewsLetterTemplateDto nltDto;
	
	/**
	 * ニュースレターテンプレート名
	 */
	@PageScope
	public String nltName;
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
	 * ニュースレタータイトル
	 */
	@PageScope
	public String nltTitle;
	/**
	 * ニュースレター本文
	 */
	@SubapplicationScope
	public String nltText;
	/**
	 * ニュースレター署名
	 */
	@PageScope
	public String nltSign;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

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
	 * ニュースレターテンプレート一覧のIndex
	 */
	@PageScope
	public int nlTemplateIndex;
	/**
	 * ニュースレターテンプレート一覧
	 */
	@PageScope
	public List<NewsLetterTemplateDto> nlTemplateItems;	
	
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nlTempDir;	
	
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String nlTitle;
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String nlText;
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String nlSign;
	
	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String nlTextFormat;	
	
	/**
	 * 一時本文内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nlTextText;
	/**
	 * 一時本文内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nlTextHtml;
	/**
	 * 一時署名内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nlSignText;	
	
	/**
	 * 一時署名内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nlSignHtml;	
	
	/**
	 * メール画像名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileHtmlImgNameItems;	
	
	@SubapplicationScope
	public String strNextPage;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目	Hmma02625						*/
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
	public int pageNum02625If;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02625If;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02625If;
	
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
	
	/**
	 * メール本文のPREタグ表示有無フラグ
	 * 書式がテキストならば改行を表示するためPREタグを表示する
	 */
	@PageScope
	public boolean preFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	

	/**
	 * 画面ロジック
	 */
	public transient Hmma02626Logic hmma02626Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02626";

	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES = 
		"rfgCd,hmma02602Flg,hmma02603Flg,hmma02604Flg,hmma02608Flg," +
		"nlTextMethod,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat," +
		"nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir," +
		"attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl," +
		"attachFileNameItems,attachFileNameHt,attachIdx," +
		"schTenpoGroup,selectTenpoGroupName";
		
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
		if(null == this.nltNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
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
		
		
		//ニュースレターテンプレート情報の取得
		this.nltDto = this.hmma02626Logic.selectNewsLetterTemplate(this.nltNo);
		
		//ページにセット
		this.setInitPageInfo();
		
		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nltDto.getNltTextFormat())) {
			this.preFlg = true;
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
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {
		
		//画面情報の初期設定
		this.nltName = this.nltDto.getNltName();
		
		this.nltImage = this.nltDto.getNltImage();
		this.nltTitle = this.nltDto.getNltTitle();
		this.nltText = this.nltDto.getNltText();
		this.nltSign = this.nltDto.getNltSign();
		this.regDate = this.nltDto.getRegDate();
		
		//添付ファイルの参照
		if ("true".equals(this.nltImage)) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = 
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			this.nltNo.toString() + File.separator + 
    			HmConst.NL_IMG_FOLDER_NAME;
			
			
			// ファイル名
			String fileName = "";
			
			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			if (dList != null) {
				for(File nlDir : (List<File>) dList){
					//フォルダ内のファイルを取得
					List<File> fList = GrFile.getFileListInDir( td + File.separator + nlDir.getName());
					for(File nlFile : (List<File>) fList){
						fileName = nlFile.getName();
		    			// 画面表示用のファイル名リスト
		    			this.attachFileNameItems.add( fileName );
		    			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
		    			this.attachFileNameHt.put( fileName, new Integer(nlDir.getName()) );
					}
					// リストの連番
					this.attachIdx = new Integer(nlDir.getName());
				}
			}
			
		}
		//画面制御情報の設定
		this.nltImageFlg = this.nltDto.isNltImageFlg();
	}

	/**
	 * 添付ファイル参照ボタン
	 * @return
	 * @throws IOException 
	 */
	public Class doRefAttachFile() throws IOException{
		
		//物理パスの生成
		String filePath = 
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator + 
			HmConst.NLT_FOLDER_NAME + File.separator +
			this.nltDto.getNltNo() + File.separator +
			this.nltDto.getNltImage();
		
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );
		
		return null;
	}
	
	
	/**
	 * ニュースレターテンプレート一覧ページ遷移
	 * @return
	 */
	public Class doHmma02625If() {
		return Hmma02625IfPage.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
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
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			this.nltNo.toString() + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx;
		
		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma02626Page.class;
	}
	
	
	public Class doHmma02606() throws IOException {
		
		return Hmma02606Page.class;
	}
	
	public Class doHmma02609() throws IOException {
		
		return Hmma02609Page.class;
	}
	
	public Class doNext() {
		return Hmma02606Page.class;
	}
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02626Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma02626.html?nltNo=" + this.nltNo + "&attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}		
	
	public Class doHmma02624() {
		return Hmma02624Page.class;
	}
	
	
	
	/**
	 * この画面が新規画面の場合true
	 */
	public boolean getnewWindow(){
		return (this.previousViewId == null );
	}
	
	/**
	 * 前画面がHmma02625の場合true
	 */
	public boolean getpreviousViewIdHmma02625(){
		return (this.previousViewId != null && this.previousViewId.indexOf("hmma02625") > 0 );
	}
	
}
