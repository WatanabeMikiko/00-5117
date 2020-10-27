/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.util.GrFile;

/**
 * バナー設定-店舗選択画面 ロジック
 * @author a.satou
 *
 */
public class Hmma090M22Logic extends Hmma090Logic {

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * ユーザ個別使用サービス
	 */
	public transient UserServiceDao userServiceDao;

	public transient ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * ユーザ個別使用サービス取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param serviceCd
	 * @return
	 */
	public UserServiceDto getUserServiceDto(Integer companyCd, String haUserId, String serviceCd) {
		return this.userServiceDao.selectById(haUserId, companyCd, serviceCd);
	}

	/**
	 * バナー情報の削除
	 * @throws IOException
	 */
	public int delBaner(final List<ReservationTextManagementDto> officeBanerItems, Integer officeBanerIndex, Integer companyCd, Integer officeCd, String haUserId) throws IOException{

		//店舗紹介取得
		ReservationTextManagementDto reservationTextManagementDto =
				this.reservationTextManagementDao.selectTempoSyoukai(officeBanerItems.get(officeBanerIndex).getCompanyCd(),
						officeBanerItems.get(officeBanerIndex).getOfficeCd());
		if(null == reservationTextManagementDto) return 0;

		reservationTextManagementDto.setImgBanerImgUrl(null);
		reservationTextManagementDto.setImgBanerLinkUrl(null);
		reservationTextManagementDto.setTextBanerText(null);
		reservationTextManagementDto.setBanerUpdDate(null);

		//本番フォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
			officeBanerItems.get(officeBanerIndex).getOfficeCd() + File.separator  ;

		//一時フォルダの削除
		GrFile.del(destDir);

		// バナー情報を削除する
		return this.reservationTextManagementDao.updateTempoBaner(haUserId, reservationTextManagementDto.getImgBanerImgUrl(),
				reservationTextManagementDto.getImgBanerLinkUrl(), reservationTextManagementDto.getTextBanerText(), companyCd, officeBanerItems.get(officeBanerIndex).getOfficeCd());

	}

	/**
	 * 店舗グループ全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<ReservationTextManagementDto> selectBanerList(final Hmma090M22Page page) {

		return this.reservationTextManagementDao.selectBanerList(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getTenpoGroupNo(),
				page.sortType090M22,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 *
	 * 店舗グループNoに対応する店舗グループ名を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}

}
