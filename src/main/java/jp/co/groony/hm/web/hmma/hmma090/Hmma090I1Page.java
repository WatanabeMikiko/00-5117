package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;

import org.seasar.framework.beans.util.Beans;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * 予約ページテキスト編集 ページ
 *
 */
public class Hmma090I1Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090I1Logic hmma090I1Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090I1";

	/**
	 * 店舗一覧インデックス 前画面（hmma090I0から遷移で対象データを特定する為）
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗一覧 前画面（hmma090I0から遷移で対象データを特定する為）
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	@SubapplicationScope
	public OfficeDto office;

	/**
	 * 表示用店舗名
	 */
	@PageScope
	public String ofNameDisp;

	@PageScope
	public ReservationTextManagementDto reservationTextManagement;

	@PageScope
	public String reservationCalenderPageText;

	@PageScope
	public String reservationConfirmationPageText;

	@PageScope
	public String reservationCompletePageText;

	@PageScope
	@Length(maximum = 2000)
	public String reservationCompleteMailTextForCustomer;

	@PageScope
	@Length(maximum = 2000)
	public String reservationCompleteMailTextForStaff;

	/**
	 * 予約カレンダー画面表示フラグ
	 * OMG、ホットヨガは未対応なので非表示
	 * trueで表示
	 */
	@PageScope
	public boolean calenderPageDispFlg;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		/*
		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		//予約カレンダー画面表示フラグ
		//OMG、ホットヨガは未対応なので非表示
		String hmmlCustomize = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_OMG);
		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomize)) {
			calenderPageDispFlg = false;
		} else {
			calenderPageDispFlg = true;
		}
		if (calenderPageDispFlg) {
    		hmmlCustomize = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_HOTYOGA);
    		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomize)) {
    			calenderPageDispFlg = false;
    		} else {
    			calenderPageDispFlg = true;
    		}
		}

    	//LM設定の権限
    	this.hmma090I1Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090I1Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "14");

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
//		this.setAuthority();

		// 画面表示値取得
		reservationTextManagement = hmma090I1Logic.selectById(
				this.hansokuUserDto.getCompanyCd(), office.getOfficeCd());
		if (reservationTextManagement != null) {
			Beans.copy(reservationTextManagement, this).execute();
		}

		ofNameDisp = office.getOfNameDisp();
		return null;
	}

//	/**
//	 * 権限設定
//	 */
//	private void setAuthority() {
//
//	}

	/**
	 * 設定ボタン
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doUpdate() throws Exception {

		ReservationTextManagementDto reservationTextManagement = new ReservationTextManagementDto();
		reservationTextManagement.setCompanyCd(this.hansokuUserDto
				.getCompanyCd());
		reservationTextManagement.setOfficeCd(office.getOfficeCd());
		reservationTextManagement
				.setReservationCalenderPageText(reservationCalenderPageText);
		reservationTextManagement
				.setReservationConfirmationPageText(reservationConfirmationPageText);
		reservationTextManagement
				.setReservationCompletePageText(reservationCompletePageText);
		reservationTextManagement
				.setReservationCompleteMailTextForCustomer(reservationCompleteMailTextForCustomer);
		reservationTextManagement
				.setReservationCompleteMailTextForStaff(reservationCompleteMailTextForStaff);

		hmma090I1Logic.update(reservationTextManagement, this.hansokuUserDto.getHaUserId());

		// 画面のデータをDBに設定する
		FacesMessageUtil.addInfoMessage("Iapp1971");
		return null;
	}

	/**
	 * @return 自動送信メール内容 プレビュー画面遷移
	 */
	public Class<?> doHmma090I2() {
		return Hmma090I2Page.class;
	}
	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * @return 自動送信メール内容 プレビュー画面遷移
	 */
	public Class<?> doBack() {

		//複数店舗あれば、店舗一覧
		if (this.officeItems != null && this.officeItems.size() > 1) {
			return Hmma090I0Page.class;
		} else {
			//LM設定
			return Hmma090M4Page.class;
		}
	}
}
