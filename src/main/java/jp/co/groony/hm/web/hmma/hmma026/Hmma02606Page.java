/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterSignDto;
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
 * ニュースレター追加画面（本文）
 * @author shirokawa
 *
 */
public class Hmma02606Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
	/**
	 * 配信日リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02602Flg;
	/**
	 * 送信元リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02603Flg;
	/**
	 * 本文リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02604Flg;
	/**
	 * 確認リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02608Flg;
	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String nlTextMethod;
	/**
	 * タイトル
	 */
	@Required(target="doHmma02607,doHmma02608")
	@Length(maximum=200, target="doHmma02607,doHmma02608")
	@SubapplicationScope
	public String nlTitle;
	/**
	 * 本文
	 */
	@Required(target="doHmma02607,doHmma02608")
	@Length(maximum=18000, target="doHmma02607,doHmma02608")
	@SubapplicationScope
	public String nlText;
	/**
	 * 署名
	 */
	@Length(maximum=4000, target="doHmma02607,doHmma02608")
	@SubapplicationScope
	public String nlSign;
	/**
	 * 配信日時-区分
	 */
	@SubapplicationScope
	public String nlSendKbn;
	/**
	 * 配信日時-日
	 */
	@SubapplicationScope
	public String nlSendDay;
	/**
	 * 配信日時-時
	 */
	@SubapplicationScope
	public String nlSendHour;
	/**
	 * 配信日時-分
	 */
	@SubapplicationScope
	public String nlSendMin;
	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String nlFromMadd;
	/**
	 * 送信者名
	 */
	@SubapplicationScope
	public String nlFromName;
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
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nlTempDir;
	/**
	 * メール画像名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileHtmlImgNameItems;
	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg;
	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlgOffsetTop;
	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;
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
	public Integer nlSignCd;
	/**
	 * 署名リスト
	 */
	@PageScope
	public List<FormListDto> nlSignCdItems;	
	
	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	public String schTenpoGroup;	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * ステップの確認画面用のフラグを持っていないため設定
	 */
	@SubapplicationScope
	public boolean blnStep4Flg;		
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02606Logic hmma02606Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02606";
	
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES = 
		"rfgCd,hmma02602Flg,hmma02603Flg,hmma02604Flg,hmma02608Flg," +
		"nlTextMethod,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat," +
		"nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir," +
		"attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl," +
		"attachFileNameItems,attachFileNameHt,attachIdx," +
		"schTenpoGroup,selectTenpoGroupName,blnStep4Flg";
	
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
		
		//リンクフラグ設定
		this.hmma02602Flg = true;
		this.hmma02603Flg = (this.nlSendKbn != null && this.nlSendDay != null && this.nlSendHour != null && this.nlSendMin != null);
		this.hmma02604Flg = (this.hmma02603Flg && this.nlFromMadd != null && this.nlFromName != null);
//		this.hmma02608Flg = (this.hmma02604Flg && this.nlTextMethod != null && this.nlTextFormat != null && this.nlTitle != null && this.nlText != null);
		
		this.hmma02608Flg = this.blnStep4Flg;			
		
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
		
    	//メルマガ署名の一覧を返す
    	this.nlSignCdItems = hmma02606Logic.getNewsLetterSignDtoList(this.hansokuUserDto.getCompanyCd());		
		
		return null;
	}
	
	/**
	 * 1.配信日の入力
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02602() throws IOException{
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSignText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}
		
		//配信日入力画面に遷移
		return Hmma02602Page.class;
	}
	
	/**
	 * 2.送信元情報の入力
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02603() throws IOException{
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSignText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}
		
		//送信元入力画面に遷移
		return Hmma02603Page.class;
	}
	
	/**
	 * 3.本文の作成
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02604() throws IOException{
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSignText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}
		
		//タイトル入力画面に遷移
		return Hmma02604Page.class;
	}
	
	/**
	 * 4.登録内容の確認
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02608() throws IOException{
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSignText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}

		//確認画面に遷移
		return Hmma02608Page.class;
	}
	
	/**
	 * 次へ
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02607() throws IOException {
		
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSignText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}		
		
		
		//署名入力画面に遷移
		return Hmma02607Page.class;
	}
	
	/**
	 * 戻る
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02605() throws IOException{
		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(this.nlTextFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.nlText+this.nlSignText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}
		
		if(HmConst.MG_TEXT_METHOD_NEW.equals(this.nlTextMethod)){
			return Hmma02605Page.class;
		}else{
			return Hmma02624Page.class;
		}
		
	}
	
	/**
	 * ニュースレターテンプレート一覧遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02601() {

		return Hmma02601Page.class;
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
			if (GrStr.isBlank(this.nlTempDir)) {
				this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			
			//ニュースレターHTML画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma02606Logic.uploadHtmlImage2Nltmp(this.attachFileHtmlImg, this.nlTempDir, this.hansokuUserDto, this.expandRate, newName);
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
	 * 署名リストからの選択で署名の更新
	 * @return
	 * @throws IOException 
	 */
	public Class doChangeSign() throws IOException {
		
		NewsLetterSignDto dto = hmma02606Logic.getNewsLetterSignDto(this.hansokuUserDto.getCompanyCd(), this.nlSignCd);
		
    	//テキスト
    	if ("1".equals(this.nlTextFormat)) {

    		this.nlSignText = dto.getNlsText();
    	}	else {
    		this.nlSignHtml = dto.getNlsText().replaceAll("\n","<br/>");
    		this.nlSignHtml = dto.getNlsText().replaceAll("\r\n", "<br/>");
    	}
		
		return null;
	}	
	
	
	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {
		
        if (this.hmma02604Flg && this.hmma02608Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {
		
        if (this.hmma02608Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}	
}
