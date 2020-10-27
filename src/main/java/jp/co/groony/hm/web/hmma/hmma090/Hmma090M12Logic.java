/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dao.ReservationOshiraseOfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.util.GrFile;


/**
 * LiveMembers設定
 * お知らせ内容
 *
 * @author ikemoto
 *
 */
public class Hmma090M12Logic extends Hmma090Logic {

	/**
	 * お知らせ
	 */
	public ReservationOshiraseDao reservationOshiraseDao;

	/**
	 * お知らせのカテゴリー
	 */
	public ReservationOshiraseCategoryDao reservationOshiraseCategoryDao;

	/**
	 * お知らせ 公開顧客
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * お知らせ 公開店舗
	 */
	public ReservationOshiraseOfficeDao reservationOshiraseOfficeDao;

	/**
	 * 店舗
	 */
	public OfficeDao officeDao;

	/**
	 * 公開顧客数
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public int getKokyakuCnt(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseKokyakuDao.selectCntByOshiraseId(companyCd, reservationOshiraseId);
	}

	/**
	 * お知らせ取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public ReservationOshiraseDto getReservationOshiraseDto(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseDao.selectById(companyCd, reservationOshiraseId);
	}

	/**
	 * 公開店舗名リストの取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public List<ReservationOshiraseOfficeDto> getOfficeDtoList(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseOfficeDao.selectByOshiraseId(companyCd, reservationOshiraseId, null);
	}

	/**
	 * カテゴリ名リストの取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public List<ReservationOshiraseCategoryDto> getCategoryDtoList(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseCategoryDao.selectByOshiraseId(companyCd, reservationOshiraseId);
	}

	/**
	 * 削除
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 * @throws IOException
	 */
	public int del(Integer companyCd, Integer reservationOshiraseId) throws IOException {

		int cnt = this.reservationOshiraseDao.deleteById(companyCd, reservationOshiraseId);

		//本番フォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			reservationOshiraseId + File.separator;

		//フォルダの削除
		GrFile.del(destDir);

		return cnt;
	}

	/**
	 * 投稿店舗、公開店舗に所属店舗以外があれば削除不可
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param roToukouOfficeCd
	 * @param haUserId
	 * @return true 削除可
	 */
	public boolean isDeleteable(Integer companyCd, Integer reservationOshiraseId, Integer roToukouOfficeCd, String haUserId) {


		List<OfficeDto> officeDtoList = this.officeDao.selectByUserId2(companyCd, haUserId);
		if (officeDtoList == null) {
			return false;
		}

		List<Integer> officeCdList = new ArrayList<Integer>();
		for (OfficeDto officeDto : officeDtoList) {
			officeCdList.add(officeDto.getOfficeCd());
		}

		//投稿店舗が所属店舗に無い
		boolean existsFlg = false;
		for (Integer officeCd : officeCdList) {
			if (officeCd.equals(roToukouOfficeCd)) {
				existsFlg = true;
				break;
			}
		}

		if (existsFlg) {
			//所属店舗以外の公開店舗数
			int cnt = this.reservationOshiraseOfficeDao.selectCntByNotInOfficeCd(companyCd, reservationOshiraseId, officeCdList);
			if (cnt == 0) {
				return true;
			} else {
				return false;
			}

		} else {
			return false;
		}
	}

}
