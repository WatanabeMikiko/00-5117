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
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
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
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * アフターフォロー分析
 * 本文の入力
 *
 * @author kakuta
 *
 */
public class Hmma02236Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;

	/**
	 * 署名コード
	 */
	@PageScope
	public Integer sigNo;

	/**
	 * 署名リスト
	 */
	@PageScope
	public List<FormListDto> sigNoItems;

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

	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

	/**
	 * 署名選択画面オープン指示フラグ
	 */
	@PageScope
	public boolean openSelSigWindowFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02236Logic hmma02236Logic;

	/**
	 * テンプレート選択
	 */
	private static final String HMMA02234_VIEWID = "hmma02234.html";

	/**
	 * テンプレート詳細
	 */
	private static final String HMMA02249_VIEWID = "hmma02249.html";
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02236";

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

		//前画面がテンプレート選択ならば、テンプレートの適応を行う
		if(GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA02234_VIEWID)
				|| GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA02249_VIEWID)){
			this.doApplyTemplate();

		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//署名の一覧を返す
		this.sigNoItems = hmma02236Logic.getMgSignatureDtoList(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 署名リストからの選択で署名の更新
	 * @return
	 * @throws IOException
	 */
	public Class doChangeSignature() throws IOException {

		MailSignatureDto dto = hmma02236Logic.getMgSignatureDto(this.hansokuUserDto.getCompanyCd(), this.sigNo);

		//テキスト
		if (HmConst.AFM_FORMAT_TEXT.equals(this.afmTextFormat)) {
			this.afmSignText = dto.getSigText();
		}	else {
			this.afmSignHtml = dto.getSigText().replaceAll("\n", "<br/>");
			this.afmSignHtml = dto.getSigText().replaceAll("\r\n", "<br/>");
		}

		return null;
	}

	/**
	 * 添付ファイル入力画面への遷移
	 * @return
	 * @throws IOException 
	 */
	public Class doHmma02237() throws IOException {

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.afmTextFormat)) {

			if (!this.hmCommonLogic.isExistHtmlImg(this.afmTextHtml + this.afmSignHtml)) {
				FacesMessageUtil.addInfoMessage("Eapp0041");
				return null;
			}
		}
		return Hmma02237Page.class;
	}

	/**
	 * 署名選択画面オープン指示
	 *
	 */
	public void doOperationOpenSelSigWindow() {
		this.openSelSigWindowFlg = true;
	}

	/**
	 * 前へ
	 * @return
	 */
	public Class doPrevious() throws IOException {

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.AFM_FORMAT_HTML.equals(this.afmTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.afmTextHtml+this.afmSignHtml)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}

		//新しく本文を入力する
		if (HmConst.MG_TEXT_METHOD_NEW.equals(this.afmTextMethod)) {
			return Hmma02235Page.class;
		} else {
		//テンプレートから選択する
			return Hmma02235Page.class;
		}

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
			if (GrStr.isBlank(this.afmTempDir)) {
				this.afmTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			//ファイル名
			//添付ファイルテンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma02236Logic.uploadHtmlImage2Afmtmp(this.attachFileHtmlImg, this.afmTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;

			//htmlで使用している画像の合計サイズチェック
			String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
			long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
			String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
			List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.afmTextHtml + this.afmSignHtml);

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
				Object[] args = { "アフターフォローメール本文", limSizeStr };
				throw new SRuntimeException("Eapp0035",args);
			}
		}
		this.attachFileHtmlImg = null;
	}

	/**
	 * 画像UPロードの有無
	 */
	public String getimgUploadStyle(){

		if (HmConst.MG_FORMAT_TEXT.equals(this.afmTextFormat)) {
			return "display:none;";
		} else {
			return "";
		}
	}

	/**
	 * テンプレート適用ボタン押下
	 * @return
	 * @throws IOException
	 */
	public Class doApplyTemplate() throws IOException {

		if(null == this.afmtNo){
			return null;
		}

		//テンプレート情報の取得
		final AfterFollowMailTemplateDto afmtDto = this.hmma02236Logic.getAfmt(this.afmtNo);

		//画面項目に適用する。
		this.afmTitle = afmtDto.getAfmtTitle();
		this.afmText = afmtDto.getAfmtText();
		this.afmTextFormat = afmtDto.getAfmtTextFormat();

		//テキストの画面表示
		if (HmConst.AFM_FORMAT_TEXT.equals(this.afmTextFormat)) {
    		this.afmTextText = this.afmText;
		} else {
        	this.afmTextHtml = this.afmText;
		}

		//添付ファイルテンポラリフォルダにテンプレートの登録画像をコピー
		if(afmtDto.isAfmtFileFlag()){
			this.hmma02236Logic.copyAfmtImage2Afmtmp(afmtDto.getAfmtNo(), this.hansokuUserDto);

    		//添付ファイルの参照
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator +
    			HmConst.AFM_FOLDER_NAME + File.separator +
    			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId();

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File afmDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + afmDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(afmDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(afmDir.getName());
			}
			dList = null;
		}

		//HTMLメール画像が存在すればtempフォルダにコピーする
		String afmtHtmlImg =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtDto.getAfmtNo() + File.separator + HmConst.AFM_HTML_IMG_FOLDER_NAME;
		if (GrFile.isExistDirectory(afmtHtmlImg)) {
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.afmTempDir)) {
				this.afmTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

    		String afmtmpDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator + 
    			HmConst.AFM_FOLDER_NAME + File.separator +
    			HmConst.TEMP_FOLDER_NAME + File.separator + this.afmTempDir + File.separator +
    			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator ;

    		GrFile.copyDirectory(afmtHtmlImg, afmtmpDir);
		}

		return null;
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
	 * 前の操作への遷移
	 * @return
	 */
	public Class doPrevPage() {

		if(this.afmtNo != null) return Hmma02234Page.class;
		
		return Hmma02235Page.class;
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	@Override
	public String getstep3to4ImgSrc() {
		
		if (this.hmma02238Flg) {
			return "../../../img/hmma/step/step_on_end.gif";
		} else {
			return "../../../img/hmma/step/step_on_off_.gif";
		}
	}
}
