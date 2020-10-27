/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メルマガ管理－購読登録完了クーポン登録　ページ
 *
 *
 * @author ikemoto
 *
 */
public class Hmma00471Page extends Hmma004Page {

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
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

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
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String mgTempDir;

	/**
	 * 登録フォーム存在フラグ
	 */
	@SubapplicationScope
	public boolean formNotExistFlg;

	/**
	 * クーポン存在フラグ
	 */
	@PageScope
	public boolean regMesFlg;

	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00471Logic hmma00471Logic;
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

		//クーポンが既に存在する
		if (GrStr.isBlank(this.mgDtoItems.get(0).getMgCouponHtml())) {
			this.regMesFlg = true;
		} else {
			this.regMesFlg = false;
		}

		mgName = this.mgDtoItems.get(0).getMgName();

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
	 * メルマガクーポン編集画面遷移 09-07-07 未使用画像削除後に画像サイズチェックしている為、attachFileUrlとattachFileFlgは引継から削除matuda
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="fromListFlg,schMgName,pageNum00400,sortType00400,pageLimit00400,mgNo,mgCouponUse,mgCostmCouponSend,mgCouponNoLimit,mgCouponLimitDateFrom,mgCouponLimitDateTo,mgCouponHtml,mgCouponTextHtml,mgDtoItems,mgTempDir,formNotExistFlg")
	public Class doHmma00470() {

		mgCouponHtml = mgCouponTextHtml;
		return Hmma00470Page.class;
	}

	/**
	 * 購読者一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400() throws IOException{

		if( !GrStr.isBlank(this.mgTempDir) ){
			//一時添付フォルダー削除
			GrFile.del( this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME + File.separator +
					HmConst.TEMP_FOLDER_NAME + File.separator + this.mgTempDir );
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
	 * メルマガクーポン更新トランザクション
	 * @return
	 * @throws SRuntimeException
	 */
	public Class doUpdate() throws IOException {

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		if (this.mgCouponTextHtml == null) {
			this.mgCouponTextHtml = "";
		}
		this.mgCouponHtml = this.mgCouponTextHtml.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.mgCouponHtml = this.mgCouponHtml.replace("\\", "/");
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.mgTempDir + "/";
		String destStr = this.mgNo + "/";
		this.mgCouponHtml = this.mgCouponHtml.replace(srcStr, destStr);

		//一時フォルダのファイルを本フォルダへ移動
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + this.mgTempDir + File.separator +
			HmConst.MG_COUPON_FOLDER_NAME + File.separator;

		String destDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME + File.separator +
			this.mgNo + File.separator +
			HmConst.MG_COUPON_FOLDER_NAME + File.separator;
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時ファイル削除
		GrFile.del(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + this.mgTempDir);

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.mgCouponHtml, destDir);


		MailMagazineDto mmDto = this.hmma00471Logic.getFormInfo(this.getHansokuUserDto().getCompanyCd(), this.mgNo);

		//登録
		this.hmma00471Logic.doUpdate(this);

		//
		//一覧からの作成で遷移してきた場合はメルマガ一覧画面に遷移
		if (this.fromListFlg) {
			return Hmma00400Page.class;
		}

		//更新の場合は一覧へ
		if (!GrStr.isBlank(mmDto.getMgCouponHtml())) {
			return Hmma00400Page.class;
		} else {
			//新規で登録フォームが無い場合も一覧へ
			if (GrStr.isBlank(mmDto.getMgHtmltype())) {
				return Hmma00400Page.class;

				//新規で登録フォームが有る場合はリンクの表示画面へ
			} else {
				return Hmma00472Page.class;
			}
		}


	}

	/**
	 * 登録ボタンの名称称
	 * @return
	 */
	public String getDoUpdateValue() {

		//登録フォームが既に存在する
		if (GrStr.isBlank(this.mgDtoItems.get(0).getMgCouponHtml())) {
			return "登録する";
		} else {
			return "更新する";
		}
	}

}
