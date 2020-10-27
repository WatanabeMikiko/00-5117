/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;


/**
 * 新規予約フォーム 顧客登録
 *
 * @author ikemoto
 *
 */
public class Hmml01011Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 新規予約フォームDao
	 */
	public transient NewReservationFormDao newReservationFormDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd2(companyCd, officeCd);
	}


	/**
	 * 新規予約フォーム
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public NewReservationFormDto getNewReservationFormDto(Integer companyCd, Integer formNo) {
		return this.newReservationFormDao.selectById(companyCd, formNo);
	}

	/***
	 * 汎用マスタから月のリスト取得
	 * @return 年リスト
	 */
	public List<FormListDto> getYearFormList() {

		List<FormListDto> result = new ArrayList<FormListDto>();
		List<FormListDto> items = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);

		int nowYear = GrDate.getNowYear();
		for (FormListDto m : items) {
			if (Integer.valueOf(m.getValue()) > nowYear -1 )
				continue;
			m.setLabel(m.getLabel()+"年");
			result.add(m);
		}
		return result;
	}

	/***
	 * 汎用マスタから月のリスト取得
	 * @return 月リスト
	 */
	public List<FormListDto> getMonthFormList() {
		List<FormListDto> result = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);

		for (FormListDto formListDto : result) {
			formListDto.setLabel(formListDto.getLabel()+"月");
		}
		return result;
	}

	/***
	 * 汎用マスタから日のリスト取得
	 * @return 日リスト
	 */
	public List<FormListDto> getDayFormList() {
		List<FormListDto> result = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);

		for (FormListDto formListDto : result) {
			formListDto.setLabel(formListDto.getLabel()+"日");
		}
		return result;
	}

}
