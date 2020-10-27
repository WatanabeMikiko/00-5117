/**
 * 
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyLmSettingDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.CompanyLmSettingDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrDate;

/**
 * 会員ページ予約受付設定
 * 
 * @author kakuta
 */
public class Hmma090M1Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 汎用マスタDAO
	 */
	public transient HanyouMastDao hanyouMastDao;

	/**
	 * LiveMembers設定(会社単位)マスタDAO
	 */
	public transient CompanyLmSettingDao companyLmSettingDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 予約メール事前通知日数取得
	 */
	public Integer getDefReservationMailDays(Integer companyCd) {

		Integer defReservationMailDays = 2;

		CompanyLmSettingDto companyLmSettingDto = this.companyLmSettingDao.selectById(companyCd);

        if(companyLmSettingDto != null){
        	defReservationMailDays = companyLmSettingDto.getDefReservationMailDays();
        }

        return defReservationMailDays;
	}

	/**
	 * 予約メール事前通知日数リスト取得
	 */
	public List<FormListDto> getDefReservationMailDaysList() {

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		List<HanyouMastDto> hanyouMastDtoDtoList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_KYA_RESERVATION_MAIL_DAYS);

        for(HanyouMastDto hanyouMastDto : (List<HanyouMastDto>) hanyouMastDtoDtoList)
        {
    		final FormListDto fldto = new FormListDto(hanyouMastDto.getItemName(), hanyouMastDto.getItemCd());
    		formList.add(fldto);
        }

        return formList;
	}

	/**
	 * 予約メール事前通知日数初期値更新
	 * 
	 * @param defReservationMailDays   予約メール事前通知日数初期値
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Integer defReservationMailDays, HansokuUserDto hansokuUserDto) {
		
		CompanyLmSettingDto companyLmSettingDto = this.companyLmSettingDao.selectById(hansokuUserDto.getCompanyCd());
		
		if (companyLmSettingDto == null) {
			companyLmSettingDto = new CompanyLmSettingDto();
			//会社コード
			companyLmSettingDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//予約メール事前通知日数初期値
			companyLmSettingDto.setDefReservationMailDays(defReservationMailDays);
			//登録ユーザ
			companyLmSettingDto.setRegUser(hansokuUserDto.getHaUserId());
			//登録日付
			companyLmSettingDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			companyLmSettingDto.setUpdUser(hansokuUserDto.getHaUserId());
			//更新日付
			companyLmSettingDto.setRegDate(GrDate.getSysTimestamp());
			
			this.companyLmSettingDao.insert(companyLmSettingDto);
		} else {
			//予約メール事前通知日数初期値
			companyLmSettingDto.setDefReservationMailDays(defReservationMailDays);
			//更新ユーザ
			companyLmSettingDto.setUpdUser(hansokuUserDto.getHaUserId());
			//更新日付
			companyLmSettingDto.setRegDate(GrDate.getSysTimestamp());
			
			this.companyLmSettingDao.update(companyLmSettingDto);
		}
	}
}
