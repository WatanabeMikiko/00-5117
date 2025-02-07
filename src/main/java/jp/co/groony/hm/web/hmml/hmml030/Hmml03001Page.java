package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01001Page;
import jp.co.groony.hm.web.hmml.hmml010.StaffColDto;
import jp.co.groony.hm.web.hmml.hmml010.StaffRowDto;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;

/**
 * LMアプリ用会員ページ － 予約担当選択画面
 *
 */
public class Hmml03001Page extends Hmml01001Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml03001Logic hmml03001Logic;

	/**
	 * 前回担当スタッフID
	 */
	public String selectLastStaffId;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	@Override
	public Class<? extends HmmlPage> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml03001Logic.restorePage(Hmml03001Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		return webClassToLmappClass(super.initialize());
	}

	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {
		Class<? extends HmmlPage> ret = webClassToLmappClass(super.prerender());

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03001Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03001Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			if(this.isLmappMultiLogin()) {
				return Hmml02004Page.class;
			}else {
				return Hmml02003Page.class;
			}
		}

		//前回担当スタッフの取得
		SalesDto selectLastStaff = hmml03001Logic.getSelectLastStaff(sCompanyCd,sOfficeCd,this.kokyakuLoginDto.getKyaKaiinNo());
		if(selectLastStaff != null){
			selectLastStaffId = selectLastStaff.getSalHaUserId();
		}

		return ret;
	}

	@Override
	public Class<? extends HmmlPage> doHmml01002() {
		return webClassToLmappClass(super.doHmml01002());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01000() {
		return webClassToLmappClass(super.doHmml01000());
	}

	@Override
	public Class<? extends HmmlPage> doAccompanyNext() {
		return webClassToLmappClass(super.doAccompanyNext());
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml03001Logic.backupPage(Hmml03001Page.class, this);
		return Hmml03090Page.class;
	}

	@Override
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

		StaffRowDto row = this.rowItems.get(this.rowIndex);
		List<StaffColDto> colItems = row.getColItems();
		StaffColDto col = colItems.get(this.colIndex);
		String imageFileName = col.getHaUserImage();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.USER_FOLDER_NAME +"/"
				+ col.getHaUserDataDir() + "/" + HmConst.USER_IMG_FOLDER_NAME + "/" + imageFileName;
		return imageUrl;
	}

	/**
	 * 指名ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	@Override
	public String getDoHmml01002LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml03001Form:rowItems:" + this.rowIndex + ":colItems:" + this.colIndex + ":doHmml01002');";
	}

	/**
	 * 指名ボタンクリック時のJavScript取得
	 * 前回スタッフ選択時用
	 * @return JavaScript文字列
	 */
	public String getDoHmml01002SelStaffLinkOnclick(){
		return "linkSubmit('includeChildBody:hmml03001Form:rowItems-1:" + this.rowIndex + ":colItems-1:" + this.colIndex + ":doHmml01002');";
	}

	/**
	 * スタッフが空
	 *
	 * @return
	 */
	public boolean isNullCompanyCd() {

		if (colItems != null) {
			if (colItems.get(colIndex) != null) {
				return (colItems.get(colIndex).getCompanyCd() == null);
			} else {
				return true;
			}
		} else {
			return true;
		}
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
