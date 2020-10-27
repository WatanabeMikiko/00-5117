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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.NewsLetterSignDto;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ニュースレター編集画面
 * @author shirokawa
 *
 */
public class Hmma02609Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
	/**
	 * ニュースレター番号
	 */
	@SubapplicationScope
	public Integer nlNo;
	/**
	 * タイトル
	 */
	@Required(target="doHmma02610")
	@Length(maximum=200, target="doHmma02610")
	@SubapplicationScope
	public String nlTitle;
	/**
	 * 本文
	 */
	@Required(target="doHmma02610")
	@Length(maximum=18000, target="doHmma02610")
	@SubapplicationScope
	public String nlText;
	/**
	 * 署名
	 */
	@Length(maximum=4000, target="doHmma02610")
	@SubapplicationScope
	public String nlSign;
	/**
	 * 配信日時-区分
	 */
	@Required
	@SubapplicationScope
	public String nlSendKbn;
	/**
	 * 配信日時-日
	 */
	@Required
	@SubapplicationScope
	public String nlSendDay;
	/**
	 * 配信日時-時
	 */
	@Required
	@SubapplicationScope
	public String nlSendHour;
	/**
	 * 配信日時-分
	 */
	@Required
	@SubapplicationScope
	public String nlSendMin;
	/**
	 * 送信元メールアドレス
	 */
	@Required(target="doHmma02610")
	@Email(target="doHmma02610", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma02610")
	@SubapplicationScope
	public String nlFromMadd;
	/**
	 * 送信者名
	 */
	@Required(target="doHmma02610")
	@Length(maximum=100, target="doHmma02610")
	@SubapplicationScope
	public String nlFromName;
	/**
	 * 有効
	 */
	@SubapplicationScope
	public boolean nlActive;
	/**
	 * 有効（ラジオボタン）
	 */
	@SubapplicationScope
	public String nlActiveRadio;
	/**
	 * 書式区分（ラジオボタン）
	 */
	@Required(target="doHmma02610")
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
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nlTempDir;
	
	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;
	
	/**
	 * ニュースレターリスト（値保存用）
	 */
	@SubapplicationScope
	public List<NewsLetterDto> nlDtoList;
	
	/**
	 * ニュースレターテンプレートNO
	 */
	@PageScope
	public Integer nltNo;
	
	/**
	 * 署名コード
	 */
	@PageScope
	public Integer nlSignCd;
	/**
	 * 署名リスト
	 */
	@PageScope
	public List<FormListDto> nlSignCdItems;	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 配信日時-区分リスト
	 */
	@PageScope
	public List<FormListDto> nlSendKbnItems;
	/**
	 * 配信日時-日リスト
	 */
	@PageScope
	public List<FormListDto> nlSendDayItems;
	/**
	 * 配信日時-時リスト
	 */
	@PageScope
	public List<FormListDto> nlSendHourItems;
	/**
	 * 配信日時-分リスト
	 */
	@PageScope
	public List<FormListDto> nlSendMinItems;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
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
	public transient Hmma02609Logic hmma02609Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02609";
	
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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//リストの設定
		this.nlSendKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_NEWS_LETTER_SEND_KBN);

		//リストの設定
		this.nlSendDayItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		
		//リストの設定
		this.nlSendHourItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		
		//リストの設定
		this.nlSendMinItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_MIN_CD);

		//画面情報の初期設定
		if(this.nlNo == null){
			this.setInitPageInfo();
		}
		
		// テンプレートの値を取得
		if (this.nltNo != null) {
			getTemplate();			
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

		// 署名のセレクトボックス
		this.nlSignCdItems =  hmma02609Logic.getNlSignDtoList(this.hansokuUserDto.getCompanyCd());
		
		return null;
	}
	
	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {
		
		//Dtoから画面へ設定
		this.nlNo = this.nlDtoList.get(0).getNlNo();
		this.nlSendDay = this.nlDtoList.get(0).getNlSendDay();
		this.nlSendKbn = this.nlDtoList.get(0).getNlSendKbn();
		this.nlSendHour = this.nlDtoList.get(0).getNlSendHour();
		this.nlSendMin = this.nlDtoList.get(0).getNlSendMin();
		this.nlTitle = this.nlDtoList.get(0).getNlTitle();
		this.nlText = this.nlDtoList.get(0).getNlText();
		this.nlSign = this.nlDtoList.get(0).getNlSign();
		this.nlFromMadd = this.nlDtoList.get(0).getNlFromMadd();
		this.nlFromName = this.nlDtoList.get(0).getNlFromName();
		this.nlTextFormat = this.nlDtoList.get(0).getNlTextFormat();
		this.nlActive = this.nlDtoList.get(0).isNlActive();
		
		//一時フォルダがなければ生成
		if (GrStr.isBlank(this.nlTempDir)) {
			this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		//正規フォルダから、一時フォルダに画像コピー
		this.hmma02609Logic.copyNlImage2Nltmp(this.getHansokuUserDto().getCompanyCd(),this.nlTempDir,this.nlNo);
		
		//本文のsrcで使用しているURLを正規フォルダから一時フォルダへ書き換える
		String srcStr = 
			HmConst.NL_FOLDER_NAME + "/" +
			this.nlDtoList.get(0).getNlNo() + "/";
		String destStr = 
			HmConst.NL_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nlTempDir + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);
		
		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nlTextFormat)) {
    		this.nlTextText = this.nlText;	
    		this.nlSignText = this.nlSign;
		} else {
        	this.nlTextHtml = this.nlText;
        	this.nlSignHtml = this.nlSign;
		}
		
		//添付ファイルの参照
		if ("true".equals(this.nlDtoList.get(0).getNlImage()) && this.attachFileNameItems == null) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NL_FOLDER_NAME + File.separator +
    			this.nlDtoList.get(0).getNlNo().toString() + File.separator +
    			HmConst.NL_IMG_FOLDER_NAME + File.separator;
			
			// ファイル名
			String fileName = "";
			
			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			for(File nlDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + nlDir.getName());
				for(File nltFile : (List<File>) fList){
					fileName = nltFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(nlDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(nlDir.getName());
			}
		}
		
		//HTML画像ファイルの参照
		if(HmConst.SMG_SEND_FORMAT_HTML.equals(this.nlTextFormat)){
			
			this.attachFileHtmlImgNameItems = new ArrayList<String>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NL_FOLDER_NAME + File.separator +
    			this.nlDtoList.get(0).toString() + File.separator +
				HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
			
			//フォルダ内のファイルを取得
			List<File> fList = GrFile.getFileListInDir( td );
			if(fList != null){
				for(File nltFile : (List<File>) fList){
					// 画面表示用のファイル名リスト
					this.attachFileHtmlImgNameItems.add( nltFile.getName() );
				}
			}
		}
		
		//有効ラジオボタンの設定
		if(this.nlActive){
			this.nlActiveRadio = "有効";
		}else{
			this.nlActiveRadio = "無効";
		}
	}

	/**
	 * 次へ
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="nlDtoList,rfgCd,nlNo,nlActive,nlActiveRadio,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat,nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir,attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl,attachFileNameItems,attachFileNameHt,attachIdx,schTenpoGroup,selectTenpoGroupName")
	public Class doHmma02610() throws IOException {

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSign)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}		
		
		//確認画面に遷移
		return Hmma02610Page.class;
	}
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma02600() {

		//自動マーケティングTOP画面に遷移
		return Hmma02600Page.class;
	}
	
	

	public Class doHmma02625() {
		return Hmma02625IfPage.class;
	}
	
	
	public void getTemplate() throws IOException {
		NewsLetterTemplateDto nltDto = this.hmma02609Logic.selectNewsLetterTemplate(this.nltNo);
		
		//フォルダがなければ生成
		if (GrStr.isBlank(this.nlTempDir)) {
			this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		//ニュースレターテンプレートフォルダから、ニュースレター一時フォルダに画像コピー
		this.hmma02609Logic.copyNltImage2Nltmp(this.getHansokuUserDto().getCompanyCd(),this.nlTempDir,nltDto.getNltNo());

		this.nlTitle = nltDto.getNltTitle();
		this.nlText = nltDto.getNltText();
		this.nlSign = nltDto.getNltSign();
		this.nlTextFormat = nltDto.getNltTextFormat();
		
		//本文のsrcで使用しているURLをニュースレターテンプレート正規フォルダからニュースレター一時フォルダへ書き換える
		String srcStr = 
			HmConst.NLT_FOLDER_NAME + "/" +
			nltDto.getNltNo() + "/";
		String destStr = 
			HmConst.NL_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nlTempDir + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);
		
		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nlTextFormat)) {
    		this.nlTextText = this.nlText;	
    		this.nlSignText = this.nlSign;
		} else {
        	this.nlTextHtml = this.nlText;
        	this.nlSignHtml = this.nlSign;
		}
		
		//添付ファイルの参照
		if ("true".equals(nltDto.getNltImage())) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			nltDto.getNltNo().toString() + File.separator +
    			HmConst.NL_IMG_FOLDER_NAME + File.separator;
			
			// ファイル名
			String fileName = "";
			
			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			if (dList != null) {
				for(File nlDir : (List<File>) dList){
					//フォルダ内のファイルを取得
					List<File> fList = GrFile.getFileListInDir( td + File.separator + nlDir.getName());
					for(File nltFile : (List<File>) fList){
						fileName = nltFile.getName();
	        			// 画面表示用のファイル名リスト
	        			this.attachFileNameItems.add( fileName );
	        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
	        			this.attachFileNameHt.put( fileName, new Integer(nlDir.getName()) );
					}
	    			//リストの連番
	    			this.attachIdx = new Integer(nlDir.getName());
				}
			}
		}else{
			this.attachFileNameItems = null;
			this.attachFileNameHt = null;
		}
		
		//HTML画像ファイルの参照
		if(HmConst.SMG_SEND_FORMAT_HTML.equals(this.nlTextFormat)){
			
			this.attachFileHtmlImgNameItems = new ArrayList<String>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			nltDto.getNltNo().toString() + File.separator +
				HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
			
			//フォルダ内のファイルを取得
			List<File> fList = GrFile.getFileListInDir( td );
			if(fList != null){
				for(File nltFile : (List<File>) fList){
					// 画面表示用のファイル名リスト
					this.attachFileHtmlImgNameItems.add( nltFile.getName() );
				}
			}
		}
		
		
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doTemplate() throws IOException{
		
//		NewsLetterTemplateDto nltDto = this.hmma02609Logic.selectNewsLetterTemplate(this.nltNo);
//		
//		//フォルダがなければ生成
//		if (GrStr.isBlank(this.nlTempDir)) {
//			this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
//		}
//		//ニュースレターテンプレートフォルダから、ニュースレター一時フォルダに画像コピー
//		this.hmma02609Logic.copyNltImage2Nltmp(this.getHansokuUserDto().getCompanyCd(),this.nlTempDir,nltDto.getNltNo());
//
//		this.nlTitle = nltDto.getNltTitle();
//		this.nlText = nltDto.getNltText();
//		this.nlSign = nltDto.getNltSign();
//		this.nlTextFormat = nltDto.getNltTextFormat();
//		
//		//本文のsrcで使用しているURLをニュースレターテンプレート正規フォルダからニュースレター一時フォルダへ書き換える
//		String srcStr = 
//			HmConst.NLT_FOLDER_NAME + "/" +
//			nltDto.getNltNo() + "/";
//		String destStr = 
//			HmConst.NL_FOLDER_NAME + "/" +
//			HmConst.TEMP_FOLDER_NAME + "/" +
//			this.nlTempDir + "/";
//		this.nlText = this.nlText.replace(srcStr, destStr);
//		this.nlSign = this.nlSign.replace(srcStr, destStr);
//		
//		//テキストの画面表示
//		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nlTextFormat)) {
//    		this.nlTextText = this.nlText;	
//    		this.nlSignText = this.nlSign;
//		} else {
//        	this.nlTextHtml = this.nlText;
//        	this.nlSignHtml = this.nlSign;
//		}
//		
//		//添付ファイルの参照
//		if ("true".equals(nltDto.getNltImage())) {
//			
//			this.attachFileNameItems = new ArrayList<String>();
//			this.attachFileNameHt = new Hashtable<String, Integer>();
//			String td =
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//    			HmConst.COMPANY_FOLDER_NAME + File.separator +
//    			this.getHansokuUserDto().getCompanyCd() + File.separator +
//    			HmConst.NLT_FOLDER_NAME + File.separator +
//    			nltDto.getNltNo().toString() + File.separator +
//    			HmConst.NL_IMG_FOLDER_NAME + File.separator;
//			
//			// ファイル名
//			String fileName = "";
//			
//			//List<File> dList = GrFile.getFileListSortByTime( td, false );
//			List<File> dList = GrFile.getFileListInDir( td );
//			for(File nlDir : (List<File>) dList){
//				//フォルダ内のファイルを取得
//				List<File> fList = GrFile.getFileListInDir( td + File.separator + nlDir.getName());
//				for(File nltFile : (List<File>) fList){
//					fileName = nltFile.getName();
//        			// 画面表示用のファイル名リスト
//        			this.attachFileNameItems.add( fileName );
//        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
//        			this.attachFileNameHt.put( fileName, new Integer(nlDir.getName()) );
//				}
//    			//リストの連番
//    			this.attachIdx = new Integer(nlDir.getName());
//			}
//		}else{
//			this.attachFileNameItems = null;
//			this.attachFileNameHt = null;
//		}
//		
//		//HTML画像ファイルの参照
//		if(HmConst.SMG_SEND_FORMAT_HTML.equals(this.nlTextFormat)){
//			
//			this.attachFileHtmlImgNameItems = new ArrayList<String>();
//			String td =
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//    			HmConst.COMPANY_FOLDER_NAME + File.separator +
//    			this.getHansokuUserDto().getCompanyCd() + File.separator +
//    			HmConst.NLT_FOLDER_NAME + File.separator +
//    			nltDto.getNltNo().toString() + File.separator +
//				HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
//			
//			//フォルダ内のファイルを取得
//			List<File> fList = GrFile.getFileListInDir( td );
//			if(fList != null){
//				for(File nltFile : (List<File>) fList){
//					// 画面表示用のファイル名リスト
//					this.attachFileHtmlImgNameItems.add( nltFile.getName() );
//				}
//			}
//		}
		
		getTemplate();
		
		return Hmma02609Page.class;
	}
	

	
	public Class doHmma02611() {
		return Hmma02611Page.class;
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
			if (GrStr.isBlank(this.nlTempDir)) {
				this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			
			//ニュースレターテンプレート添付画像テンポラリフォルダに画像をアップロード
			this.hmma02609Logic.uploadImage2Nltmp(this.attachFile, this.hansokuUserDto, this.attachIdx, this.nlTempDir, newName);
			
		}
		
		this.attachFile = null;
	}
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02609Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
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
				HmConst.NL_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + 
				this.nlTempDir + File.separator +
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
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + 
			this.nlTempDir + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx + File.separator;
		
		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma02609Page.class;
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
			
			// 2010/08/10 Hamada Add
			// ファイル名に全角文字が含まれているとエラーになるためコメントアウト
			// アップロードファイル名チェック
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
			if (GrStr.isBlank(this.nlTempDir)) {
				this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			
			//ニュースレターHTML画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma02609Logic.uploadHtmlImage2Nltmp(this.attachFileHtmlImg, this.nlTempDir, this.hansokuUserDto, this.expandRate, newName);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			
    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.nlText + this.nlSign);
    		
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
	 * 署名リストからの選択で署名の更新
	 * @return
	 * @throws IOException 
	 */
	public Class doChangeSignature() throws IOException {
		String strVar = "";
		
		NewsLetterSignDto dto = hmma02609Logic.getNlSignDto(this.hansokuUserDto.getCompanyCd(), this.nlSignCd);
		strVar = GrStr.nullChanged(dto.getNlsText(),"");
    	//テキスト
    	if ("1".equals(this.nlTextFormat)) {
		    nlSignText = strVar;
    	}	else {
		    nlSignHtml = strVar.replaceAll("\n", "<br/>");
		    nlSignHtml = strVar.replaceAll("\r\n", "<br/>");
    	}
		
		return null;
	}	
	
}
