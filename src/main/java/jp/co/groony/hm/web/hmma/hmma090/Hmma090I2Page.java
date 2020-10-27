/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090I2Logic.Hmma090I2LogicVo;
import jp.co.groony.util.GrDate;

import org.seasar.framework.beans.util.Beans;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 *
 * 自動送信メール内容 プレビュー
 *
 */
public class Hmma090I2Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	@PageScope
	public String ofNameDisp;

	/**
	 * 本文プレビュー
	 */
	@PageScope
	public String preViewPcBodyText;

	@PageScope
	public String preViewMobileBodyText;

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
	 * 予約カレンダー画面表示フラグ
	 * OMG、ホットヨガは未対応なので非表示
	 * trueで表示
	 */
	@PageScope
	public boolean calenderPageDispFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090I2Logic hmma090I2Logic;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma090I2";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		office = officeItems.get(officeIndex);
		ofNameDisp = office.getOfName();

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
    	this.hmma090I2Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setKyaName("お客様のお名前表示");
		kokyakuDto.setKokyakuCd(1234567890);
		kokyakuDto.setKyaPublicKaiinNo("123-4567-890");

		ReservationDto reservationDto = new ReservationDto();
		reservationDto.setReservationDate(GrDate.strToTimestamp("2014-07-08 12:13:14", "yyyy-MM-dd hh:mm:ss"));
		reservationDto.setReservationStartTime(GrDate.strToTimestamp("2014-07-08 12:13:14", "yyyy-MM-dd H:mm:ss"));
		reservationDto.setReservationEndTime(GrDate.strToTimestamp("2014-09-10 15:16:17", "yyyy-MM-dd H:mm:ss"));
		reservationDto.setTantouName("テスト担当者");

		List<ReservationDetailsDto> reservationDetailsList = new ArrayList<ReservationDetailsDto>();
		ReservationDetailsDto reservationDetailsDto1 = new ReservationDetailsDto();
		ReservationDetailsDto reservationDetailsDto2 = new ReservationDetailsDto();
		reservationDetailsDto1.setGoodsGroupName("商品名１");
		reservationDetailsDto2.setGoodsGroupName("商品名２");
		reservationDetailsList.add(reservationDetailsDto1);
		reservationDetailsList.add(reservationDetailsDto2);

		List<SalesCourseTicketsDetailsDto> courseItem = new ArrayList<SalesCourseTicketsDetailsDto>();
		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto1 = new SalesCourseTicketsDetailsDto();
		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto2 = new SalesCourseTicketsDetailsDto();
		salesCourseTicketsDetailsDto1.setCtdName("コースチケット１");
		salesCourseTicketsDetailsDto2.setCtdName("コースチケット２");
		courseItem.add(salesCourseTicketsDetailsDto1);
		courseItem.add(salesCourseTicketsDetailsDto2);

		Hmma090I2LogicVo hmCommonLogicVo = hmma090I2Logic.preViewTemplate(
				office.getCompanyCd(), office, kokyakuDto,
				reservationDto, reservationDetailsList, courseItem);
		Beans.copy(hmCommonLogicVo, this).execute();

		// プレビューボタン押下した場合にhmmlが開けるようにする為のフラグ
		this.session.setAttribute("testFlg", "on");

		return null;

	}
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 編集
	 *
	 * @return
	 */
	public Class<?> doHmma090I1() {

		return Hmma090I1Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	public String getgoPreviewSiteOnclick() throws Exception {
		String url = this.hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);
		url = url.replace("hmma", "hmml");
		return "window.open('" + url
				+ "view/hmml/hmml010/hmml01000.html?preViewOn=on&newwindow=true&sCompanyCd="
				+ office.getCompanyCd() + "&sOfficeCd=" + office.getOfficeCd() + "', '');";

	}
	public String getgoPreviewCalenderSiteOnclick() throws Exception {
		String url = this.hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);
		url = url.replace("hmma", "hmml");
		return "window.open('" + url
				+ "view/hmml/hmml010/hmml01000.html?preViewOn=cal&newwindow=true&sCompanyCd="
				+ office.getCompanyCd() + "&sOfficeCd=" + office.getOfficeCd() + "', '');";

	}
	public String getgoPreviewConfirmationSiteOnclick() throws Exception {
		String url = this.hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);
		url = url.replace("hmma", "hmml");
		return "window.open('" + url
				+ "view/hmml/hmml010/hmml01000.html?preViewOn=confirmation&newwindow=true&sCompanyCd="
				+ office.getCompanyCd() + "&sOfficeCd=" + office.getOfficeCd() + "', '');";

	}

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
