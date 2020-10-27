/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケート管理－回答クーポン登録確認　ページ
 * 
 * 
 * @author matuda
 *
 */
public class Hmma01381Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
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
	@TimestampConverter(pattern="yyyy年MM月dd日")
    public Timestamp enqCouponLimitDateFrom;
    
    /**
     * クーポン利用期間（to)
     */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
    public Timestamp enqCouponLimitDateTo;
    
    /**
     * クーポンHTML
     */
	@SubapplicationScope
    public String enqCouponHtml;
	
	/**
	 * アンケートコード
	 */
	@SubapplicationScope
	public Integer enqNo;
	
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqTempDir;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	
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
     * クーポンHTML
     */
	@SubapplicationScope
    public String enqCouponTextHtml;
	
	/**
	 * アンケート情報
	 */
	@SubapplicationScope
	public EnqueteDto enqDto;
	
	/**
	 * HTML使用画像の一時フォルダPath
	 */
	@SubapplicationScope
	public String enqTempPath;
	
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
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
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
	public transient Hmma01381Logic hmma01381Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01381";
	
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
	 * 回答クーポン編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300," +
				"enqNo,enqCouponUse,enqCouponNoLimit,enqCouponLimitDateFrom,enqCouponLimitDateTo,enqCouponHtml,enqCouponTextHtml,enqDto,enqTempDir")
	public Class doHmma01380() {

		enqCouponHtml = enqCouponTextHtml;
		
		return Hmma01380Page.class;
	}

	/**
	 * アンケート一覧画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() throws IOException {
	
		if( !GrStr.isBlank(this.enqTempDir) ){
			//一時添付フォルダー削除
			GrFile.del( this.enqTempPath );
		}
		
		return Hmma01300Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * メルマガクーポン更新トランザクション
	 * @return
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doUpdate() throws IOException {

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.enqCouponHtml = this.enqCouponTextHtml.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.enqCouponHtml = this.enqCouponHtml.replace("\\", "/");
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.enqTempDir + "/";
		String destStr = this.enqNo + "/";
		this.enqCouponHtml = this.enqCouponHtml.replace(srcStr, destStr);
		
		String destDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator + 
		this.enqNo + File.separator + 
		HmConst.ENQ_COUPON_FOLDER_NAME + File.separator;
		
		if( !GrStr.isBlank(this.enqTempDir) ){
			//フォルダ移動
			GrFile.moveDirectory(this.enqTempPath + File.separator + 
					HmConst.ENQ_COUPON_FOLDER_NAME + File.separator, destDir);
			//一時添付フォルダー削除
			GrFile.del( this.enqTempPath );
		}

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.enqCouponHtml, destDir);
		//登録
		this.hmma01381Logic.doUpdate(this);
		
		//メルマガ一覧画面に遷移
		return Hmma01300Page.class;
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
