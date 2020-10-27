package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.StaffColDto;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrStr;


/**
 * LiveMembersアプリ スタッフ一覧
 * @author shirokawa
 */
public class Hmml02008Page extends HmmlPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	@PageScope
	public List<StaffColDto> colItems;
	@PageScope
	public Integer colIndex;
	@PageScope
	public String haUserName;
	@PageScope
	public String haUserProfile;
	@PageScope
	public String haUserImage;
	@PageScope
	public boolean nullCompanyCd;
	@PageScope
	public boolean nullHaUserId;
	@PageScope
	public boolean nullHaUserImage;
	@PageScope
	public String haUserFurigana;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02008Logic hmml02008Logic;

	/**
	 * 前回担当スタッフID
	 */
	public String selectLastStaffId;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml02008Logic.restorePage(Hmml02008Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		this.lmappSetSessionStatus(true, this.hmml02008Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ スキップの場合スタッフ一覧を表示しない
		if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, "hmml01001.skip"), HmConst.PARAM_ON)) {
			this.colItems = new ArrayList<StaffColDto>();
		} else {
			this.colItems = this.hmml02008Logic.getHansokuUserDataList(this.sCompanyCd, this.sOfficeCd);
		}
		SalesDto selectLastStaff = hmml02008Logic.getSelectLastStaff(sCompanyCd,sOfficeCd,this.kokyakuLoginDto.getKyaKaiinNo());
		if(selectLastStaff != null){
			selectLastStaffId = selectLastStaff.getSalHaUserId();
		}

		return null;
	}

	/**
	 * 店舗トップ
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02004() {
		return Hmml02004Page.class;
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml02008Logic.backupPage(Hmml02008Page.class, this);
		return Hmml03090Page.class;
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * スタッフ画像
	 *
	 * @return
	 * @throws IOException
	 */
	public String gethaUserImageSrc() throws IOException {

		StaffColDto col = this.colItems.get(this.colIndex);
		String imageFileName = col.getHaUserImage();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.USER_FOLDER_NAME +"/"
								+ col.getHaUserDataDir() + "/" + HmConst.USER_IMG_FOLDER_NAME + "/" + imageFileName;
		return imageUrl;
	}

	/**
	 * スタッフ一覧があるか
	 * @return
	 */
	public boolean isExistStaffList(){
		return this.colItems != null && this.colItems.size() > 0;
	}

	/**
	 * 前回担当スタッフ表示
	 * @return
	 */
	public boolean isSelectStaff(){
		StaffColDto staffColDto = this.colItems.get(this.colIndex);
		if(selectLastStaffId != null){
			if(selectLastStaffId.equals(staffColDto.getHaUserId())){
				return true;
			}
		}
	return false;
	}

}