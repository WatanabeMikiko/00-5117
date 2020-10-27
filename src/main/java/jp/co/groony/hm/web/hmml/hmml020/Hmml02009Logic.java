package jp.co.groony.hm.web.hmml.hmml020;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuLmappOfficeDao;
import jp.co.groony.hm.dto.KokyakuLmappOfficeDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ 系列店追加 ロジック
 * @author shirokawa
 */
public class Hmml02009Logic extends HmmlAppLogic {

	/**
	 * 顧客LiveMembersアプリ登録店舗Dao
	 */
	public KokyakuLmappOfficeDao kokyakuLmappOfficeDao;

	/**
	 * 店舗一覧取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<Hmml02009OfficeDto> getOfficeList(Integer companyCd, Integer kokyakuCd) {

		List<KokyakuLmappOfficeDto> lmappList = this.kokyakuLmappOfficeDao.selectByKokyakuCd(companyCd, kokyakuCd);

		List<OfficeDto> officeList = this.officeDao.selectByCompanyCd(companyCd);

		List<Hmml02009OfficeDto> dispOfficeList = new ArrayList<Hmml02009OfficeDto>();

		for(OfficeDto office : officeList){
			Hmml02009OfficeDto dispOffice = new Hmml02009OfficeDto();
			dispOffice.setCompanyCd(office.getCompanyCd());
			dispOffice.setOfficeCd(office.getOfficeCd());
			dispOffice.setOfName(office.getOfName());
			dispOffice.setOfAddress(office.getOfAddress());

			ReservationTextManagementDto rtm = this.reservationTextManagementDao.selectById(office.getCompanyCd(), office.getOfficeCd());
			if(rtm == null)continue;
			dispOffice.setSyoukaiMoyoriEkiText(rtm.getSyoukaiMoyoriEkiText());
			if(!GrStr.isBlank(rtm.getSyoukaiEigiyouJikanText())){
				dispOffice.setSyoukaiEigiyouJikanText(rtm.getSyoukaiEigiyouJikanText());
			}else{
				dispOffice.setSyoukaiEigiyouJikanText(this.getEigiyouJikan(office.getCompanyCd(), office.getOfficeCd()));
			}
			if(!GrStr.isBlank(rtm.getSyoukaiTeikilyuubiText())){
				dispOffice.setSyoukaiTeikilyuubiText(rtm.getSyoukaiTeikilyuubiText());
			}else{
				dispOffice.setSyoukaiTeikilyuubiText(this.getTeikilyuubi(office.getCompanyCd(), office.getOfficeCd()));
			}
			dispOffice.setSyoukaiEyeCatchingImgUrl(rtm.getSyoukaiEyeCatchingImgUrl());

			dispOffice.setDispOrder(null);
			dispOffice.setExistFlag(false);
			dispOffice.setCheckFlag(false);
			for(KokyakuLmappOfficeDto lmapp : lmappList){
				if(Integer.valueOf(office.getCompanyCd()).equals(lmapp.getCompanyCd())
						&& office.getOfficeCd().equals(lmapp.getOfficeCd())){
					dispOffice.setExistFlag(true);
					dispOffice.setCheckFlag(true);
					dispOffice.setDispOrder(lmapp.getOfficeCd());
					break;
				}
			}

			dispOfficeList.add(dispOffice);
		}

		return dispOfficeList;
	}

	/**
	 * 顧客LiveMembersアプリ登録店舗更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param dispOfficeList
	 * @return
	 */
	public int updateKokyakuLmappOffice(Integer companyCd, Integer kokyakuCd, List<Hmml02009OfficeDto> dispOfficeList){

		int cnt = 0;

		for(Hmml02009OfficeDto dispOffice : dispOfficeList){
			if(!dispOffice.isExistFlag() && dispOffice.isCheckFlag()){
				//登録
				KokyakuLmappOfficeDto klo = new KokyakuLmappOfficeDto();
				klo.setCompanyCd(companyCd);
				klo.setKokyakuCd(kokyakuCd);
				klo.setOfficeCd(dispOffice.getOfficeCd());
				klo.setDispOrder(this.kokyakuLmappOfficeDao.selectMaxDispOrder(companyCd, kokyakuCd) + 1);
				klo.setRegUser(kokyakuCd.toString());
				klo.setRegDate(GrDate.getSysTimestamp());
				klo.setUpdUser(kokyakuCd.toString());
				klo.setTimestamp(GrDate.getSysTimestamp());
				cnt += this.kokyakuLmappOfficeDao.insert(klo);
			}else if(dispOffice.isExistFlag() && !dispOffice.isCheckFlag()){
				//削除
				cnt += this.kokyakuLmappOfficeDao.deleteById(companyCd, kokyakuCd, dispOffice.getOfficeCd());
			}
		}

		return cnt;
	}

	/**
	 * 1つ以上チェックがあるか？
	 * @param dispOfficeList
	 * @return
	 */
	public boolean isCheck(List<Hmml02009OfficeDto> dispOfficeList){

		boolean check = false;

		for(Hmml02009OfficeDto dispOffice : dispOfficeList){
			if(dispOffice.isCheckFlag()){
				check = true;
				break;
			}
		}

		return check;
	}

}
