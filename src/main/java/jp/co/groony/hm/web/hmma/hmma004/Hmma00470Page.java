/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メルマガ管理－購読登録完了クーポン登録　ページ
 *
 *
 * @author ikemoto
 *
 */
public class Hmma00470Page extends Hmma004Page {

	/**
	 * テンプレートDTO
	 * ※子画面から受け取る
	 */
	@SubapplicationScope
	public CouponTemplateDto refCtDto;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

    /**
     * クーポン適応
     */
	@SubapplicationScope
    public boolean mgCouponUse;

    /**
     * 既存顧客クーポン送信なし
     */
	@SubapplicationScope
    public boolean mgCostmCouponSend;

    /**
     * クーポン利用無期限
     */
	@SubapplicationScope
    public boolean mgCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
	@SubapplicationScope
    public Timestamp mgCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
	@SubapplicationScope
    public Timestamp mgCouponLimitDateTo;

    /**
     * クーポンHTML
     */
	@SubapplicationScope
    public String mgCouponHtml;

	/**
	 * アップロード画像
	 */
	@PageScope
	public UploadedFile attachFile;

	/**
	 * アップロード画像URL
	 */
	@SubapplicationScope
	public String attachFileUrl;

	/**
	 * アップロード画像有無
	 */
	@PageScope
	public boolean attachFileFlg = false;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String mgTempDir;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFile")
	public Integer expandRate;


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * チェック用メルマガ番号（Ajaxパラメータ）
	 */
//	@PageScope
//	public Integer chkMgNo;

	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 読者グループ名
	 */
	@PageScope
	public String mgName;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

    /**
     * クーポンHTML
     */
	@SubapplicationScope
    public String mgCouponTextHtml;


	/**
	 * メルマガ情報
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoItems;
	/**
	 * 登録済みファイルサイズ（ファイルサイズチェック)
	 */
	@PageScope
	public long fileSize;
	/**
	 * 登録済みファイルサイズ取得済みフラグ（ファイルサイズチェック)
	 * false:取得する　true:取得済み
	 */
	@PageScope
	public boolean fileSizeFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ存在フラグ
	 */
	@PageScope
	public boolean mgExistFlg;
	/**
	 * サブメニューのメルマガ管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00400999AuthFlg;

	/**
	 * 登録フォーム存在フラグ
	 */
	@SubapplicationScope
	public boolean formNotExistFlg;

	/**
	 * テンプレート選択画面オープン指示フラグ
	 */
	@PageScope
	public boolean openSelTempWindowFlg;

	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00470Logic hmma00470Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma004_hmma00460";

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

		//読者グループからの遷移ならばすでに登録フォームが存在する
		if (this.previousViewId.indexOf("hmma00400") != -1) {
			this.mgDtoItems = null;
		}
		//既に取得した場合はなにもしない
		if (this.mgDtoItems == null || (this.mgDtoItems != null && !this.mgDtoItems.get(0).getMgNo().equals(this.mgNo)) ) {
			this.mgDtoItems = new ArrayList<MailMagazineDto>();
			this.mgDtoItems.add(this.hmma00470Logic.getFormInfo(this.getHansokuUserDto().getCompanyCd(), this.mgNo));

            //クーポン適応
            this.mgCouponUse = this.mgDtoItems.get(0).isMgCouponUse();
            //既存顧客クーポン送信なし
            this.mgCostmCouponSend = this.mgDtoItems.get(0).isMgCostmCouponSend();
            //クーポン利用無期限
            this.mgCouponNoLimit = this.mgDtoItems.get(0).isMgCouponNoLimit();
            //クーポン利用期間（from)
            this.mgCouponLimitDateFrom = this.mgDtoItems.get(0).getMgCouponLimitDateFrom();
            //クーポン利用期間（to)
            this.mgCouponLimitDateTo = this.mgDtoItems.get(0).getMgCouponLimitDateTo();
            //クーポンHTML
            this.mgCouponHtml = this.mgDtoItems.get(0).getMgCouponHtml();

    		//読者グループ名
    		mgName = this.mgDtoItems.get(0).getMgName();

		}

		//2010/07/26 ikemoto 一覧のフォーム作成からの遷移時
		if (this.previousViewId.indexOf("hmma00411") < 0) {
			this.fromListFlg = true;
		} else {
			fromListFlg = false;
		}

    	//会社コード
    	this.companyCd = this.hansokuUserDto.getCompanyCd();
    	/*
    	if( !this.fileSizeFlg ){
			//ファイルサイズ取得パス生成
			String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME;
    		//既存ファイルサイズ取得
    		this.fileSize = GrFile.getFileSizeOut( path ,HmConst.MG_COUPON_FOLDER_NAME ,HmConst.TEMP_FOLDER_NAME  );
    		//ファイルサイズ取得済みに設定
    		this.fileSizeFlg = true;
    	}
    	*/

		return null;
	}

	/**
	 * 画像アップロード
	 * @return
	 */
	public void doAddAttachFile() throws IOException, InterruptedException  {

		if( null != this.attachFile ) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFile.getName(), false ) ) {
				Object[] args = { this.attachFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//画像保存一時フォルダ作成
			if (GrStr.isBlank(this.mgTempDir)) {
				this.mgTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileUrl = this.hmma00470Logic.uploadHtmlImage2SmgCoupontmp(this.attachFile, this.mgTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

			/*
			//ファイルサイズチェック
			if( this.fileSize + GrFile.getFileSize( this.tempPath( this.mgTempDir ) ) > this.hmCommonLogic.getIntegerParam(null, null, "mg.coupon.filesize") ){
				//ファイルサイズエラーの為添付画像非表示
				this.attachFileFlg = false;
				throw new SRuntimeException("Eapp1048");
			}
			*/

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.mgCouponHtml);

    		long fSize = 0;
        	for(String fpath : (List<String>) fList) {
        		File f = new File(fpath);
        		if (f != null) {
        			fSize += f.length();
        		}
        	}
    		if (fSize > limSizeNum) {
    			this.attachFileUrl = "";
    			this.attachFileFlg = false;
    			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
    			Object[] args = { "クーポン内容", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}

		this.attachFile = null;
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

		//テンプレートの挿入
		if( null != this.refCtDto ) {
			this.setMgctInfo();
		}

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * テンプレート挿入処理
	 *
	 */
	private void setMgctInfo() throws IOException {

		// テンプレ番号
		//this.refEnqtNo = this.refEnqtDto.getEnqtNo();

		//別ブラウザ立ち上げでdtoが消えた場合に再取得
		if (GrStr.isBlank( this.refCtDto.getCtCouponHtml()) && this.refCtDto.getCtNo() != null) {
			this.refCtDto = hmma00470Logic.getCouponInfo(this.refCtDto.getCtNo(), this.getHansokuUserDto().getCompanyCd());
		}
		// 本文
		this.mgCouponHtml = GrStr.isBlank( this.refCtDto.getCtCouponHtml() ) == true ? "" : this.refCtDto.getCtCouponHtml();

		//画像ファイルのコピー
		this.mailMagazineLogic.copyCouponTenplateFile(getHansokuUserDto().getCompanyCd(), this.mgNo, this.refCtDto.getCtNo());
		//URLの書き換え
		this.mgCouponHtml = this.mailMagazineLogic.reWriteUrlCoupon(this.mgNo, this.mgCouponHtml);

		this.refCtDto = null;
	}

	/**
	 * メルマガ一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400()throws IOException {

		if( !GrStr.isBlank(this.mgTempDir) ){
			//一時添付フォルダー削除
			GrFile.del( this.tempPath(this.mgTempDir) );
		}
		return Hmma00400Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * テンプレート選択画面オープン指示
	 *
	 */
	public void doOperationOpenSelTempWindow() {
		this.openSelTempWindowFlg = true;
	}

	/**
	 * 購読フォーム確認画面へ
	 * @return
	 * @throws SRuntimeException
	 */
	//@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	@TakeOver(type=TakeOverType.INCLUDE, properties="fromListFlg,schMgName,pageNum00400,sortType00400,pageLimit00400,mgNo,mgCouponUse,mgCostmCouponSend,mgCouponNoLimit,mgCouponLimitDateFrom,mgCouponLimitDateTo,mgCouponHtml,mgCouponTextHtml,mgDtoItems,mgTempDir,attachFileUrl,attachFileFlg,formNotExistFlg")
	public Class doHmma00471() throws IOException {


		mgCouponTextHtml = mgCouponHtml;

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (!this.hmCommonLogic.isExistHtmlImg(this.mgCouponHtml)) {
			FacesMessageUtil.addInfoMessage("Eapp0041");
			return null;
		}

		//入力チェック
		if (this.mgCouponUse && GrStr.isBlank(mgCouponHtml)) {
   			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
			throw new SRuntimeException("Eapp1047");
		}


		//利用期間あり
		if (!this.mgCouponNoLimit) {
			//有効期限の大小チェック
			if (this.mgCouponLimitDateFrom == null && this.mgCouponLimitDateTo == null) {
				this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
				throw new SRuntimeException("Eapp1044");
			} else {
				//fromが入力されていない
				if (this.mgCouponLimitDateFrom == null) {
					this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
					throw new SRuntimeException("Eapp1042");
				//toが入力されていない
				} else if (this.mgCouponLimitDateTo == null) {
					this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
					throw new SRuntimeException("Eapp1043");
				}
			}
		//無期限
		} else {
			//有効期限の大小チェック
			if (this.mgCouponLimitDateFrom != null || this.mgCouponLimitDateTo != null) {
				this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
				throw new SRuntimeException("Eapp1045");
			}
		}

		//this.mgCouponHtml = this.mgCouponHtml.replaceAll("img id=\"attachFileUrl\"", "img");

		//確認画面に遷移
		return Hmma00471Page.class;
	}

	/**
	 * 一時添付フォルダーパス取得
	 * @param tempDir
	 * @return 一時ファイルパス
	 * @throws IOException
	 */
	private String tempPath( String tempDir )throws IOException{

		String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME + File.separator +
		HmConst.TEMP_FOLDER_NAME + File.separator + tempDir;

		return path;
	}

	/**
	 * アップロード画像のソース
	 * @return
	 * @throws IOException
	 */
	public String getAttachFileUrlSrc() throws IOException{
		if (GrStr.isBlank(this.attachFileUrl)) {
			return "";
		} else {
			return this.attachFileUrl;
		}
	}

	/**
	 * 空submit
	 * @return
	 */
	public Class doEmptySubmit() {
		return null;
	}



}
