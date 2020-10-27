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
 * LMトラッキングタグ
 *
 */
public class Hmma090I4Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * トラッキングタグ
	 */
	@PageScope
	@Length(maximum = 3000)
	public String truckingHeadTag;

	/**
	 * コンバージョンタグ
	 */
	@PageScope
	@Length(maximum = 3000)
	public String completionHeadTag;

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
	public transient Hmma090I4Logic hmma090I4Logic;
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

    	//LM設定の権限
    	this.hmma090I4Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090I4Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "20");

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
		reservationTextManagement = hmma090I4Logic.selectById(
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

		reservationTextManagement.setTruckingHeadTag(this.truckingHeadTag);
		reservationTextManagement.setCompletionHeadTag(this.completionHeadTag);

		hmma090I4Logic.update(reservationTextManagement, this.hansokuUserDto.getHaUserId());

		// 画面のデータをDBに設定する
		FacesMessageUtil.addInfoMessage("Iapp000e");
		return null;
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
			return Hmma090I3Page.class;
		} else {
			//LM設定
			return Hmma090M4Page.class;
		}
	}
}
