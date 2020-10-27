/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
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
 * テンプレート管理－テンプレート登録
 * @author kakuta
 */
public class Hmma02242Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * テンプレート名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String afmtName;
	/**
	 * タイトル
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String afmtTitle;
	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * 本文
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=18000, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String afmtText;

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
	public String afmtTextFormat;
	
	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;
	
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
	public String afmtTextText;
	
	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String afmtTextHtml;
	
	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String afmtFooterText;
	
	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String afmtFooterHtml;
	
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String afmtTempDir;
	
	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@PageScope
	public Integer insAfmtNo;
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
	public transient Hmma02242Logic hmma02242Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02242";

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
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}
		
		//アフターフォローメール添付ファイルのテンポラリフォルダの削除
		this.hmma02242Logic.delAfmtTmpDir(this.hansokuUserDto);
		
		//書式区分の初期設定
		this.afmtTextFormat = HmConst.AFM_FORMAT_TEXT;	//テキスト
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * メルマガテンプレート登録トランザクション
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doInsert() 
	throws SRuntimeException, IOException {
		System.out.println();
		System.out.println(this.afmtText.getBytes().length);

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.AFM_FORMAT_HTML.equals(this.afmtTextFormat)) {
			if (!this.hmCommonLogic.isExistHtmlImg(this.afmtText)) {
				FacesMessageUtil.addInfoMessage("Eapp0041");
				return null;
			}
		}

		//登録
		this.hmma02242Logic.doInsert(this);
		this.insAfmtNo = this.hmma02242Logic.getInsMgtNo();

		if (GrStr.isBlank(this.afmtText)) { this.afmtText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.afmtText = this.afmtText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.afmtText = this.afmtText.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.afmtTempDir + "/";
		String destStr = insAfmtNo + "/";
		this.afmtText = this.afmtText.replace(srcStr, destStr);

		//更新
		this.hmma02242Logic.updAfmt(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma02242Logic.moveAfmttmp(this.afmtTempDir, this.getHansokuUserDto(), this.insAfmtNo);
		
		//イメージフォルダのパス
		String imagePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + 
			HmConst.AFMT_FOLDER_NAME + File.separator + this.insAfmtNo + File.separator + 
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;
		
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.afmtText, imagePath);
		
		
		//ファイルアップロード
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			this.hmma02242Logic.copyAfmtTmpImage2Afmt(this.hmma02242Logic.getInsMgtNo(), this.hansokuUserDto);
		}
		
		//一覧画面に遷移
		return Hmma02241Page.class;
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
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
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
			this.hmma02242Logic.uploadImage2Afmtmp(this.attachFile, this.hansokuUserDto, this.attachIdx);
			// ファイル名が変更されている場合は物理ファイルリネイム
			if( false == fileName.equals( newName ) ) {
				this.renameAttachFile( fileName, newName );
			}
		}
		
		this.attachFile = null;
	}
	
	/**
	 * ファイル名リネーム
	 * @param srcFileName
	 * @param destFileName
	 */
	private void renameAttachFile( final String srcFileName, final String destFileName ) 
	throws IOException {
		
		String filePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
			this.attachIdx + File.separator;

			GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma02242.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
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
    			HmConst.AFMT_FOLDER_NAME + File.separator +
    			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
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
	protected void attachProc() throws IOException {
		
		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			return;
		}
		
		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		Integer idx = this.attachFileNameHt.get( fileName );
		
		String attachFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
			idx;
			
		this.dlAttachFile( fileName, attachFilePath );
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
	 * メール画像アップロード
	 * @return
	 */
	public void doAddAttachFileHtmlImg() throws IOException, InterruptedException {
		
		if( null != this.attachFileHtmlImg ) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFileHtmlImg.getName(), false ) ) {
				Object[] args = { this.attachFileHtmlImg.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}
			
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.afmtTempDir)) {
				this.afmtTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//添付ファイルテンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = 
				this.hmma02242Logic.uploadHtmlImage2Afmttmp(
						this.attachFileHtmlImg, this.afmtTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			
    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.afmtText);
    		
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
    			Object[] args = { "本文", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}
		this.attachFile = null;
	}
	
}
