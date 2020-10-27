/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.dto.EnqueteDto;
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
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 *アンケート管理－回答クーポン登録
 *
 *
 * @author matuda
 *
 */
public class Hmma01380Page extends Hmma013Page {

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
    public boolean enqCouponUse;

    /**
     * クーポン利用無期限
     */
	@SubapplicationScope
    public boolean enqCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
	@SubapplicationScope
    public Timestamp enqCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
	@SubapplicationScope
    public Timestamp enqCouponLimitDateTo;

    /**
     * クーポンHTML
     */
	@SubapplicationScope
	@Required(target="doHmma01381")
    public String enqCouponHtml;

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
	@SubapplicationScope
	public boolean attachFileFlg = false;

	/**
	 * アップロード画像有無(アップロード後表示位置)
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqTempDir;

	/**
	 * HTML使用画像の一時フォルダPath
	 */
	@SubapplicationScope
	public String enqTempPath;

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
	 * アンケートコード
	 */
	@SubapplicationScope
	public Integer enqNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	public String enqName;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp enqCloseTime;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート情報
	 */
	@SubapplicationScope
	public EnqueteDto enqDto;

    /**
     * クーポンHTML
     */
	@SubapplicationScope
    public String enqCouponTextHtml;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧からの遷移を示すフラグ
	 */
	@PageScope
	public boolean firstFlg;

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
	public transient Hmma01380Logic hmma01380Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01380";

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
		//既に取得した場合はなにもしない
		if( true == this.firstFlg ) {
			this.enqDto = this.enqueteLogic.selEnqueteById( this.getHansokuUserDto().getCompanyCd(), this.enqNo );

			if( null!= this.enqDto ) {
	            //クーポン適応
	            this.enqCouponUse = this.enqDto.isEnqCouponUse();
	            //クーポン利用無期限
	            this.enqCouponNoLimit = this.enqDto.isEnqCouponNoLimit();
	            //クーポン利用期間（from)
	            this.enqCouponLimitDateFrom = this.enqDto.getEnqCouponLimitDateFrom();
	            //クーポン利用期間（to)
	            this.enqCouponLimitDateTo = this.enqDto.getEnqCouponLimitDateTo();
	            //クーポンHTML
	            this.enqCouponHtml = this.enqDto.getEnqCouponHtml();
			}
		}
		 this.firstFlg = false;

		//2010/07/14 ikemoto 一覧のメール作成からの遷移時
		//最初の一回だけ動かす。次画面からの遷移だと全てthis.fromListFlg = trueになるから
		if (this.previousViewId.indexOf("hmma013121") < 0) {
			this.fromListFlg = true;

    		//表示項目のみ設定する
			if (this.enqDto != null) {
        		this.enqName = this.enqDto.getEnqName();
        		this.enqNoTermLimit = this.enqDto.isEnqNoTermLimit();
        		this.enqCloseDate = this.enqDto.getEnqCloseDatetime();
        		this.enqCloseTime = this.enqDto.getEnqCloseDatetime();
			}
		} else {
			this.fromListFlg = false;
		}

		return null;
	}

	/**
	 * 画像アップロード
	 * @return
	 */
	public void doAddAttachFile() throws IOException, InterruptedException {

		if( null != this.attachFile ) {


//			// アップロードファイル名チェック
//			if( true == GrFile.invalidName( GrFile.getFileName( this.attachFile.getName() ) ) ) {
//	    		Object[] args = { this.attachFile.getName() };
//	    		throw new SRuntimeException( "Wapp0003", args );
//			}
			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFile.getName(), false ) ) {
				Object[] args = { this.attachFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}


			//画像保存一時フォルダ作成
			if (GrStr.isBlank(this.enqTempDir)) {
				this.enqTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileUrl = this.hmma01380Logic.uploadHtmlImage2EnqCoupontmp(this.attachFile, this.enqTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.enqCouponHtml);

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
    			Object[] args = { "回答クーポン本文", limSizeStr };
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

		//テンプレートの挿入
		if( null != this.refCtDto ) {
			this.setEnqctInfo();
		}

		return null;
	}

	/**
	 * テンプレート挿入処理
	 *
	 */
	private void setEnqctInfo() throws IOException {

		// テンプレ番号
		//this.refEnqtNo = this.refEnqtDto.getEnqtNo();

		// 本文
		this.enqCouponHtml = GrStr.isBlank( this.refCtDto.getCtCouponHtml() ) == true ? "" : this.refCtDto.getCtCouponHtml();

		//画像ファイルのコピー
		this.enqueteLogic.copyCouponTenplateFile(getHansokuUserDto().getCompanyCd(), this.enqNo, this.refCtDto.getCtNo());
		//URLの書き換え
		this.enqCouponHtml = this.enqueteLogic.reWriteUrlCoupon(this.enqNo, this.enqCouponHtml);

		this.refCtDto = null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300()throws IOException {

		if( !GrStr.isBlank(this.enqTempDir) ){
			//一時添付フォルダー削除
			GrFile.del( this.enqTempPath( this.hansokuUserDto.getCompanyCd(), this.enqTempDir) );
		}
		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * テンプレート選択画面オープン指示
	 *
	 */
	public void doOperationOpenSelTempWindow() {
		this.openSelTempWindowFlg = true;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 署名選択画面遷移
	 * @return
	 */
	public Class doHmma01371() {

		// 署名選択画面に遷移
		return Hmma01371Page.class;
	}
	/**
	 * アンケート回答メール確認画面へ
	 * @return
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300," +
				"enqNo,enqCouponUse,enqCouponNoLimit,enqCouponLimitDateFrom,enqCouponLimitDateTo,enqCouponHtml,enqCouponTextHtml,enqDto," +
				"enqTempDir,enqTempPath,attachFileUrl,enqName,enqNoTermLimit,enqCloseDate,enqCloseTime")
	public Class doHmma01381()throws IOException {

		enqCouponTextHtml = enqCouponHtml;

		//入力チェック
		if (this.enqCouponUse && GrStr.isBlank(enqCouponHtml)) {
			throw new SRuntimeException("Eapp113f");
		}

		//利用期間あり
		if (!this.enqCouponNoLimit) {
			//有効期限の大小チェック
			if (this.enqCouponLimitDateFrom == null && this.enqCouponLimitDateTo == null) {
				throw new SRuntimeException("Eapp113d");
			} else {
				//fromが入力されていない
				if (this.enqCouponLimitDateFrom == null) {
					throw new SRuntimeException("Eapp113b");
				//toが入力されていない
				} else if (this.enqCouponLimitDateTo == null) {
					throw new SRuntimeException("Eapp113c");
				}
			}
		//無期限
		} else {
			//有効期限の大小チェック
			if (this.enqCouponLimitDateFrom != null || this.enqCouponLimitDateTo != null) {
				throw new SRuntimeException("Eapp113e");
			}
		}

		//画像保存一時tenpフォルダー
		if( !GrStr.isBlank(this.enqTempDir) ){
			//一時添付フォルダーパス継承
			this.enqTempPath = this.enqTempPath( this.hansokuUserDto.getCompanyCd(), this.enqTempDir );
		}

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (!this.hmCommonLogic.isExistHtmlImg(this.enqCouponHtml)) {
			FacesMessageUtil.addInfoMessage("Eapp0041");
			return null;
		}

		//アンケート回答メール確認画面に遷移
		return Hmma01381Page.class;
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


	/**
	 * PCアンケートリンク
	 * @return
	 */
	public String getpcEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma013/hmma01322.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo;
	}

	/**
	 * 携帯アンケートリンク
	 * @return
	 */
	public String getmbEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmmb.webapp.view.url") + "hmmb/hmmb013/hmmb01323.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo;
	}

}
