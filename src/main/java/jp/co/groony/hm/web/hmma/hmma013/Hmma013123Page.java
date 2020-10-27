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
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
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
 *アンケート管理－回答クーポン登録（ウイザード化）
 *
 *
 * @author ikemoto
 *
 */
public class Hmma013123Page extends Hmma013Page {

	/**
	 * テンプレートDTO
	 * ※子画面から受け取る
	 */
	@SubapplicationScope
	public CouponTemplateDto refCtDto;

	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	public String enqName;
	/**
	 * 公開開始日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqOpenDate;
	/**
	 * 公開開始時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqOpenTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqOpenTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqOpenTimeMin;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqCloseTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqCloseTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqCloseTimeMin;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String enqNote;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public Boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public Boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public Boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public Boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public Boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public Boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public Boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public Boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public Boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public Boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public Boolean familyflg;

	/**
	 * 設問区分
	 */
	@SubapplicationScope
	public String enqqKbn;
	/**
	 * 設問一覧のIndex
	 */
	@SubapplicationScope
	public int enqQuestionIndex;
	/**
	 * 設問一覧
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	/**
	 * 設問一覧の項目（順序）
	 */
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@SubapplicationScope
	public String enqqText;

	/**
	 * 設問一覧の項目（必須フラグ）
	 */
	@SubapplicationScope
	public boolean enqqRequiredFlg;


	/**
	 * アンケート公開タイプ
	 */
	@SubapplicationScope
	public String enqOpenType;

	/**
	 * アンケート公開タイプリスト
	 */
	public List<FormListDto> enqOpenTypeItems;

	/**
	 * アンケート送信対象クライアント
	 */
	@SubapplicationScope
	public String enqSendClient;

	/**
	 * アンケート送信対象クライアントリスト
	 */
	public List<FormListDto> enqSendClientItems;
	/**
	 * テキストリンク
	 */
	@SubapplicationScope
	public String linktext;

	/**
	 * 背景色
	 */
	@SubapplicationScope
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@SubapplicationScope
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@SubapplicationScope
	public String bdcolfield;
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
	@Required(target="doHmma013124")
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
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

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
    public String enqCouponTextHtml;

	/**
	 * アンケート情報
	 */
	@SubapplicationScope
	public EnqueteDto enqDto;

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
			this.enqDto = this.enqueteLogic.selEnqueteById( this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param );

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
		this.enqueteLogic.copyCouponTenplateFile(getHansokuUserDto().getCompanyCd(), this.enqNo4Param, this.refCtDto.getCtNo());
		//URLの書き換え
		this.enqCouponHtml = this.enqueteLogic.reWriteUrlCoupon(this.enqNo4Param, this.enqCouponHtml);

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
	 * アンケート回答メール確認画面へ
	 * @return
	 * @throws SRuntimeException
	 */
	public Class doHmma013124()throws IOException {

		enqCouponTextHtml = enqCouponHtml;

		//入力チェック
		if (this.enqCouponUse && GrStr.isBlank(enqCouponHtml)) {
			throw new SRuntimeException("Eapp113f");
		}

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (!this.hmCommonLogic.isExistHtmlImg(this.enqCouponHtml)) {
			FacesMessageUtil.addInfoMessage("Eapp0041");
			return null;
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

		//アンケート回答メール確認画面に遷移
		return Hmma013124Page.class;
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
	 * 公開開始時間(HH時mm分)
	 */
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp getenqOpenTimeDisp() {
		return this.enqOpenTime;
	}

	/**
	 * 公開終了時間(HH時mm分)
	 */
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp getenqCloseTimeDisp() {
		return this.enqCloseTime;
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

		return this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma013/hmma01322.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;
	}

	/**
	 * 携帯アンケートリンク
	 * @return
	 */
	public String getmbEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmmb.webapp.view.url") + "hmmb/hmmb013/hmmb01323.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;
	}


	/**
	 * アンケート作成タブのClass
	 * @return　
	 */
	public String getcreateEnqTabClass() {
		if (this.fromListFlg) {
			return "off";
		} else {
			return "stay";
		}
	}

}
