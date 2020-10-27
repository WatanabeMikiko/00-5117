/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesDto;

/**
 * ご予約 店舗の選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01013Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

//	/**
//	 * 売上DAO
//	 */
//	public transient SalesDao salesDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/***
	 * オフィスコードと店舗名をリスト形式で取得する。
	 * @param companyCd 会社コード
	 * @return 店舗リスト
	 */
	public List<FormListDto> getOfficeFormList(Integer companyCd) {

		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
	//	List<OfficeDto> officeDtoList = this.officeDao.selectByCompanyCdNoECSite(companyCd);
	//	List<OfficeDto> officeDtoList = this.officeDao.selectByCompanyCdPossibleLiveMembers(companyCd);
		List<OfficeDto> officeDtoList = this.officeDao.selectByCompanyCdInOperation(companyCd) ;

		for (OfficeDto officeDto : officeDtoList) {
			formListDtoList.add(new FormListDto(officeDto.getOfNameDisp(), officeDto.getOfficeCd().toString()));
		}

		return formListDtoList;
	}

	/**
	 * オフィスコード・店名・担当IDを設定
	 *
	 * @param reservationDto
	 * @param kokyakuLoginDto
	 */
	public void setItems(Hmmk01013Page hmmk01013Page, KokyakuLoginDto kokyakuLoginDto) {

		if (hmmk01013Page == null || kokyakuLoginDto == null) return;

		//オフィスコード・担当IDの両方が設定されている場合はスルー
		if (hmmk01013Page.officeCd != null && hmmk01013Page.tantouId != null) return;

		SalesDto salesDto = this.salesDao.selectByCompanyCdSalKaiinNo(kokyakuLoginDto.getCompanyCd(), kokyakuLoginDto.getKyaKaiinNo(), isDbVerUnder9());

		if (salesDto != null) {
			//オフィスコード・店名を設定
			if (hmmk01013Page.officeCd == null && salesDto.getOfficeCd() != null) {
				hmmk01013Page.officeCd = salesDto.getOfficeCd();
				hmmk01013Page.officeName = this.getOfficeName(kokyakuLoginDto.getCompanyCd(), hmmk01013Page.officeCd);
			}
		} else {
			List<OfficeDto> officeList = this.officeDao.selectByCompanyCd(kokyakuLoginDto.getCompanyCd());
			if (officeList != null && officeList.size() > 0) {
				hmmk01013Page.officeCd = officeList.get(0).getOfficeCd();
				hmmk01013Page.officeName = officeList.get(0).getOfName();
			}
		}
	}
}
