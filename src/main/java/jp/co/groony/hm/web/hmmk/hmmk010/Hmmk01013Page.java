/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ご予約 店舗の選択 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01013Page extends Hmmk010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * オフィスコード
	 */
	@Required(target="doHmmk01014")
	@PageScope
	public Integer officeCdSelect;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<FormListDto> officeCdSelectItems;

	/**
	 * 店舗ラベル
	 */
	@PageScope
	public String officeCdSelectLabel;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01013Logic hmmk01013Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		this.officeCd = null;
		this.tantouId = null;
		this.reservationDate = null;
		this.reservationDto = new ReservationDto();
		this.reservationDto.setCompanyCd(this.kokyakuLoginDto.getCompanyCd());
		this.serviceItems = null;
		this.serviceItemsTickets = null;
		this.rsvGoodsGroupDtoItems = null;

		if ("".equals(this.tantouId)) this.tantouId = null;

		//オフィスコード・店名・担当IDを設定
		this.hmmk01013Logic.setItems(this, this.kokyakuLoginDto);

		if (this.officeCdSelect == null) this.officeCdSelect = this.officeCd;

		this.officeCdSelectItems = this.hmmk01013Logic.getOfficeFormList(this.kokyakuLoginDto.getCompanyCd());

		if (this.officeCdSelectItems.size() == 1) {
			this.reservationDto.setOfficeCd(this.officeCd);
			this.reservationDto.setOfName(this.officeName);

			return nextPage();
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.addUrlParam();

		return null;
	}

	/**
	 * 「ご予約 サービスの選択」画面遷移
	 * @return
	 */
	public Class<?> doNextPage() {
		if (this.officeCd != this.officeCdSelect) {
			this.rsvGoodsGroupDtoItems = null;
			this.reservationDate = null;
		}

		this.officeCd = this.officeCdSelect;
		this.officeName = this.officeCdSelectLabel;

		this.reservationDto.setOfficeCd(this.officeCd);
		this.reservationDto.setOfName(this.officeName);

		return nextPage();
	}

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	private Class<?> nextPage() {
		// セッションから会員番号を取得
		if (this.kokyakuLoginDto == null) {
			this.kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY);
		}
		this.kaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();

		// 未使用コースチケット判定
		this.courseTicketFlg = false;
		if (this.kaiinNo != null) {
			// 未使用コースチケット件数取得
			boolean rc = this.hmmk01013Logic.isDispCourseTickets(this.kokyakuLoginDto.getCompanyCd(), this.kaiinNo);
			if (rc) {
				this.courseTicketFlg = true;
				//顧客が所有するコースチケットの取得
				salesCourseTicketsDtoItems = hmmk01013Logic.getSalesCourseTicketsDtoListByKaiinNo(this.kokyakuLoginDto.getCompanyCd(), this.kaiinNo);
				//チケット詳細の取得
				if (salesCourseTicketsDtoItems != null && salesCourseTicketsDtoItems.size() > 0 ) {
					salesCourseTicketsDetailsDtoItemsList = new ArrayList<List<SalesCourseTicketsDetailsDto>>();

					for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
						salesCourseTicketsDetailsDtoItems = hmmk01013Logic.getSalesCourseTicketsDetailsDtoList(
								sctDto.getCompanyCd(),sctDto.getOfficeCd(), sctDto.getTermId(), sctDto.getSalesCourseTicketsNo());

						salesCourseTicketsDetailsDtoItemsList.add(salesCourseTicketsDetailsDtoItems);
					}
				}
			}
		}

		if(this.customizeOMGFlg){
			return Hmmk01023Page.class; // 希望日時選択画面へ
		} else if(this.customizeHotyogaFlg) {
			return Hmmk01014Page.class; // 通常はコース選択へ
		} else {
			if (this.courseTicketFlg) {
				return Hmmk01027Page.class; // コースチケット選択へ
			} else {
				return Hmmk01014Page.class; // 通常はコース選択へ
			}
		}
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
