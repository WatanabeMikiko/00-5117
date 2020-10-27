/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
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
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * アンケートメールテンプレート登録
 * 
 * @author ikemoto
 *
 */
public class Hmma01391Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * アンケートメールテンプレート名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String enqtName;
	/**
	 * タイトル
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String enqtTitle;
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
	public String enqtText;
	/**
	 * フッター
	 */
	@PageScope
	@Length(maximum=3000, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String enqtFooter;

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
	@Required(target="doHmma01392")
	public String enqtTxtFormat;
	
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
	public String enqtTextText;
	
	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String enqtTextHtml;
	
	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String enqtFooterText;
	
	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String enqtFooterHtml;
	
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqtTempDir;
	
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
	 * HTML使用画像の一時フォルダ
	 */
	@PageScope
	public Integer insEnqtNo;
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
	public transient Hmma01391Logic hmma01391Logic;
	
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

		//メルマガリスト（プルダウン）の設定
		//this.mgNoPdItems = this.mailMagazineLogic.getMgFormList2(this.hansokuUserDto.getCompanyCd());
//		this.mgNoPd = this.mgNoPd00700;	//テンプレート一覧画面の選択値を初期表示する。

		//添付画像テンポラリフォルダの削除
		this.hmma01391Logic.delEnqtmpDir(this.hansokuUserDto);
		
		//書式区分の初期設定
		this.enqtTxtFormat = HmConst.SMG_SEND_FORMAT_TEXT;	//テキスト
		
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
		
		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqtName,pageNum01390,sortType01390,pageLimit01390")
	public Class doHmma01390() {

		//一覧画面に遷移
		return Hmma01390Page.class;
	}
	
	/**
	 * テンプレート登録トランザクション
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
		if (HmConst.MG_FORMAT_HTML.equals(enqtTxtFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.enqtText)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}			
		
		
		//登録
		this.hmma01391Logic.doInsert(this);
		this.insEnqtNo = this.hmma01391Logic.getInsEnqtNo();
		
		if (GrStr.isBlank(this.enqtFooter)) { this.enqtFooter = ""; }
		if (GrStr.isBlank(this.enqtText)) { this.enqtText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.enqtText = this.enqtText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.enqtText = this.enqtText.replace("\\", "/");
		this.enqtFooter = this.enqtFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.enqtFooter = this.enqtFooter.replace("\\", "/");
		
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.enqtTempDir + "/";
		String destStr = insEnqtNo + "/";
		this.enqtText = this.enqtText.replace(srcStr, destStr);
		this.enqtFooter = this.enqtFooter.replace(srcStr, destStr);
		
		//更新
		this.hmma01391Logic.updEnqTemplate(this);
		
		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma01391Logic.moveEnqttmp(this);
		
		//イメージフォルダのパス
		String imagePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator + this.insEnqtNo + File.separator + 
			HmConst.ENQ_HTML_IMG_FOLDER_NAME + File.separator;
		
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.enqtText + this.enqtFooter, imagePath);
		
		
		//ファイルアップロード
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			this.hmma01391Logic.copyEnqTmpImage2Enq(this.hmma01391Logic.getInsEnqtNo(), this.hansokuUserDto);
		}
		
		//一覧画面に遷移
		return Hmma01390Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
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
			HmConst.ENQT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
			this.attachIdx + File.separator;

			GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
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
			
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.enqtTempDir)) {
				this.enqtTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma01391Logic.uploadHtmlImage2Enqctmp(this.attachFileHtmlImg, this.enqtTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;
			
    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.enqtText + this.enqtFooter);
    		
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
		this.attachFile = null;
	}
	
}
