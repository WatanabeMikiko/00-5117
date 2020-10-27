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
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレターテンプレート詳細画面ページクラス
 * @author shirokawa
 *
 */
public class Hmma02622Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer nltNoSelected;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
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
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<NewsLetterTemplateDto> nltDtoForUpdItems;
	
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
	public transient Hmma02622Logic hmma02622Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02622";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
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
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="nltDtoForUpdItems,schNltName,pageNum02620,sortType02620,pageLimit02620,nltNoSelected")
	public Class doHmma02623() {

		//変更画面に遷移
		return Hmma02623Page.class;
	}
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面入力パラメータチェック
		if(null == this.nltNoSelected) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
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
		this.nltDtoForUpdItems = new ArrayList<NewsLetterTemplateDto>();
		this.nltDtoForUpdItems.add(this.hmma02622Logic.selectNewsLetterTemplate(this.nltNoSelected));
		//ページにセット
		this.setInitPageInfo();
		
		//PREタグの表示有無
		if(HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nltDtoForUpdItems.get(0).getNltTextFormat())) {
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
		this.nltName = this.nltDtoForUpdItems.get(0).getNltName();
		
		this.nltImage = this.nltDtoForUpdItems.get(0).getNltImage();
		this.nltTitle = this.nltDtoForUpdItems.get(0).getNltTitle();
		this.nltText = this.nltDtoForUpdItems.get(0).getNltText();
		this.nltSign = this.nltDtoForUpdItems.get(0).getNltSign();
		this.regDate = this.nltDtoForUpdItems.get(0).getRegDate();
		
		//添付ファイルの参照
		if ("true".equals(this.nltImage)) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = 
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			this.nltNoSelected.toString() + File.separator + 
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
		this.nltImageFlg = this.nltDtoForUpdItems.get(0).isNltImageFlg();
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
			this.nltDtoForUpdItems.get(0).getNltNo() + File.separator +
			this.nltDtoForUpdItems.get(0).getNltImage();
		
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );
		
		return null;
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
			this.nltNoSelected.toString() + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx;
		
		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma02622Page.class;
	}
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02622Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma02622.html?nltNo=" + this.nltNoSelected + "&attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}	
}
