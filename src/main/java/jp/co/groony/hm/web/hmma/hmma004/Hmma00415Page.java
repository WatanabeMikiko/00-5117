/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponTemplateDto;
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
 * クーポンテンプレート編集
 *
 * @author ikemoto
 *
 */
public class Hmma00415Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * テンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer ctNo;

	/**
	 * テンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<CouponTemplateDto> ctDtoForUpdItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String ctName;
	/**
	 * 本文
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=18000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String ctText;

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
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String ctTextHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String ctTempDir;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 画像
	 */
	@PageScope
	public String tImage;
	/**
	 * 画像URL
	 */
	@PageScope
	public String imageUrl;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート名（更新前）
	 */
	@PageScope
	public String ctNameOld;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean tImageFlg;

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
	 *
	 */
	public transient FacesContext facesContext;
	/**
	 * 画面ロジック
	 */
	public transient Hmma00415Logic hmma00415Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma004_hmma00400";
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
		if(null == this.ctDtoForUpdItems) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//メルマガリスト（プルダウン）の設定
		//this.mgNoPdItems = this.mailMagazineLogic.getMgFormList2(this.hansokuUserDto.getCompanyCd());

		//画面情報の初期設定
		if(GrStr.isBlank(this.ctName)){
			this.setInitPageInfo();
		}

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

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * テンプレートの更新
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schCtName,pageNum00412,sortType00412,pageLimit00412")
	public Class doUpdate()
	throws SRuntimeException, IOException {

		//データチェック
//		this.hmCommonLogic.validateUploadImg(this.uploadedFile);

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (!this.hmCommonLogic.isExistHtmlImg(this.ctText)) {
			FacesMessageUtil.addInfoMessage("Eapp0041");
			return null;
		}

		if (GrStr.isBlank(this.ctText)) { this.ctText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.ctText = this.ctText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.ctText = this.ctText.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.ctTempDir + "/";
		String destStr = this.ctDtoForUpdItems.get(0).getCtNo() + "/";
		this.ctText = this.ctText.replace(srcStr, destStr);

		this.ctDtoForUpdItems.get(0).setCtCouponHtml(this.ctText);

		//更新
		this.hmma00415Logic.doUpdate(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma00415Logic.moveMgcttmp(this);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator + this.ctDtoForUpdItems.get(0).getCtNo() + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.ctText, imagePath);

		return Hmma00412Page.class;
	}

	/**
	 * テンプレートの削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doDelete() {

		//削除
		this.hmma00415Logic.deleteById(this);

		//一覧画面に遷移
		return Hmma00412Page.class;
	}

	/**
	 * 詳細画面に戻る
	 * @return
	 */
	public Class doHmma00414() {

		//詳細画面に遷移
		return Hmma00414Page.class;
	}


	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {

		//画面情報の初期設定
		//this.mgNoPd = this.mgtDtoForUpd.getMgNo();
		this.ctName = this.ctDtoForUpdItems.get(0).getCtName();
		/* 2009/03/30 ikemoto 複数添付対応
		if(this.mgtDtoForUpd.isMgtImageFlg()){
			this.mgtImage = this.mgtDtoForUpd.getMgtImage();
			this.imageUrl = this.mgtDtoForUpd.getImageUrl() + "?newwindow=true";
		}
		*/
		this.ctText = this.ctDtoForUpdItems.get(0).getCtCouponHtml();
		this.regDate = this.ctDtoForUpdItems.get(0).getRegDate();

       	this.ctTextHtml = this.ctText;

		//画面保持情報の設定
		this.ctNameOld = this.ctDtoForUpdItems.get(0).getCtName();

	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00460-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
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
			if (GrStr.isBlank(this.ctTempDir)) {
				this.ctTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma00415Logic.uploadHtmlImage2Mgctmp(this.attachFileHtmlImg, this.ctTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.ctText);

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
	}

}
