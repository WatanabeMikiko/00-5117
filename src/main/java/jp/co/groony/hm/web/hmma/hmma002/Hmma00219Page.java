/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * オプションの変更
 *
 * @author h.ikemoto
 *
 */
public class Hmma00219Page extends Hmma002Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	public String coAppAccunt;

	/**
	 * アプリケーション利用アカウント数（１０人以上）
	 */
	@SubapplicationScope
	public Integer coAppAccuntOver;

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	public Integer coMailBoxSize;

	/**
	 * メールアプリケーション数
	 */
	@SubapplicationScope
	public Integer coMailAppCnt;

	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	public Integer coMailFolderCnt;

	/**
	 * メルマガ契約時に与えられる初期配信可能件数
	 */
	@SubapplicationScope
	public Integer mgInitPurchaseCnt;

	/**
	 * メルマガ配信数追加購入の1購入あたりの追加配信数
	 */
	@SubapplicationScope
	public Integer mgAddaPurchaseCnt;

	/**
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	public Integer coMgKounyuCnt;

	/**
	 * メルマガ毎月追加配信数
	 */
	@SubapplicationScope
	public Integer coMgAddMonthlyCnt;

	/**
	 * メルマガ毎月追加単位数
	 */
	@SubapplicationScope
	public Integer mgAddMonthlyPurchaseCnt;

	/**
	 * 顧客管理レコード数
	 */
	@SubapplicationScope
	public Integer coKokyakuRecordCnt;

	/**
	 * グループ企業用統合アプリケーション
	 */
	@SubapplicationScope
	public Boolean coAppGroup;

	/**
	 * 最強管理者フラグメニュー有効用
	 */
	@PageScope
	public boolean haAdminUserFlgMenu;

	/**
	 * 店舗ごとのファイル容量制限サイズ
	 */
	@SubapplicationScope
	public List<KounyuOfficeFileSizeLimitDto> kounyuOfficeFileSizeLimitDtoItems;
	public int kounyuOfficeFileSizeLimitDtoIndex;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * アプリケーション利用アカウント数
	 */
	@PageScope
	public String coAppAccuntStr;

	/**
	 * メールBOXサイズ
	 */
	@PageScope
	public String coMailBoxSizeStr;

	/**
	 * メールアプリケーション数
	 */
	@PageScope
	public String coMailAppCntStr;

	/**
	 * メールフォルダ数
	 */
	@PageScope
	public String coMailFolderCntStr;

	/**
	 * 顧客管理レコード数
	 */
	@PageScope
	public String coKokyakuRecordCntStr;

	/**
	 * グループ企業用統合アプリケーション
	 */
	@PageScope
	public String coAppGroupStr;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 送信完了フラグ
	 */
	@PageScope
	public boolean sendFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma00218Logic hmma00218Logic;

	/**
	 * 画面ロジック
	 */
	public Hmma00219Logic hmma00219Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

    	//最強管理者フラグ
    	this.haAdminUserFlgMenu = this.getHansokuUserDto().isHaAdminUserFlg();

		// ユーザアカウント数
		if (this.coAppAccuntOver != null) {
			this.coAppAccuntStr = this.coAppAccuntOver + "人";
		} else {
			this.coAppAccuntStr = this.hmCommonLogic.getItemName(HmConst.HCD_APP_ACCUNT, this.coAppAccunt);
		}

		// メールBOXサイズ
		if (this.coMailBoxSize != null) {
			this.coMailBoxSizeStr = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize.toString());
		}

		// メールアプリケーション数
		if (this.coMailAppCnt != null) {
			this.coMailAppCntStr = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt.toString());
		}

		// メールフォルダ数
		if (this.coMailFolderCnt != null) {
			this.coMailFolderCntStr = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt.toString());
		}

		// 顧客管理レコード数
		if (this.coKokyakuRecordCnt != null) {
			this.coKokyakuRecordCntStr = this.hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_RECORD_CNT, this.coKokyakuRecordCnt.toString());
		}

		//グループ企業用統合アプリケーション
		if (this.coAppGroup == null) {
			this.coAppGroup = false;
		}
		if (this.coAppGroup) {
			this.coAppGroupStr = "有";
		} else {
			this.coAppGroupStr = "無";
		}

		//画面で送信完了を判断するためのフラグ
		this.sendFlg = false;

		return null;
	}

	/**
	 * ジョイントメールの契約あり
	 * @return
	 */
	public boolean isMailProOwn() {
    	return this.hmma00218Logic.isOwn(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CD_PRO);
	}

	/**
	 * メールマガジンの契約あり
	 * @return
	 */
	public boolean isMailMagazineOwn() {
    	return this.hmma00218Logic.isOwn(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CD_MM);
	}

	/**
	 * 送信する
	 * @return
	 */
	public Class doSend() throws IOException {

		//メールの送信
		this.hmma00219Logic.mailSend(this);

		FacesMessageUtil.addInfoMessage("Iapp1023");

		//画面で送信完了を判断するためのフラグ
		this.sendFlg = true;

		return null;
	}

	/**
	 * メルマガ配信件数追加あり
	 * @return
	 */
	public boolean isAddPurchaseCnt() {

		//if (this.coMgKounyuCnt != null && this.coMgKounyuCnt > 0) {
		if (this.coMgAddMonthlyCnt != null && this.coMgAddMonthlyCnt > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 前画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="coAppAccunt,coAppAccuntOver,coMailBoxSize,coMailAppCnt,coMailFolderCnt,mgInitPurchaseCnt,mgInitPurchaseCnt,mgAddaPurchaseCnt,coMgKounyuCnt,coKokyakuRecordCnt,coAppGroup,coMgAddMonthlyCnt,mgAddMonthlyPurchaseCnt,kounyuOfficeFileSizeLimitDtoItems")
	public Class doHmma00218() {
		//前画面に遷移
		return Hmma00218Page.class;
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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

    /**
     * 容量サイズ表示
	 * @return
	 */
	public String getSizeLimitStr() {

		return GrFile.byteLengthToStr(kounyuOfficeFileSizeLimitDtoItems.get(kounyuOfficeFileSizeLimitDtoIndex).getSizeLimit());
	}
}
