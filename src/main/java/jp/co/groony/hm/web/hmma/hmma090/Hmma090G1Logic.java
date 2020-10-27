/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.BeautyDiagnosisDetailsDao;
import jp.co.groony.hm.dto.BeautyDiagnosisDetailsDto;
import jp.co.groony.util.GrDate;

/**
 * Beauty診断項目 メンテナンス　ロジック
 * @author T.Ohuchi
 *
 */
public class Hmma090G1Logic extends Hmma090Logic {

	/**
	 * Beauty診断項目DAO
	 */
	public BeautyDiagnosisDetailsDao beautyDiagnosisDetailsDao;

	/**
	 * Beauty診断項目リストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<BeautyDiagnosisDetailsDto> getBeautyDiagnosisDetailsDtoList(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyDiagnosisDetailsDao.selectBeautyDiagnosisDetailsDto(companyCd, officeCd, titleCategoryCd);

	}

	/**
	 * Beauty診断項目リスト件数の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	public Integer getSelectBydetailsCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyDiagnosisDetailsDao.selectBydetailsCount(companyCd, officeCd, titleCategoryCd);

	}

	/**
	 * Beauty診断タイトルリストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer getSelectBydetailsUpdateCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd , Integer detailsCategoryCd, Integer detailsDspOrder) {

		return beautyDiagnosisDetailsDao.selectBydetailsUpdateCount(companyCd, officeCd, titleCategoryCd, detailsCategoryCd, detailsDspOrder);

	}



	/**
	 * Beauty診断項目の登録
	 */
	public void insBeautyDiagnosisDetails(final Hmma090G1Page page){

		BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto = new BeautyDiagnosisDetailsDto();

		beautyDiagnosisDetailsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		beautyDiagnosisDetailsDto.setOfficeCd(page.officeCd);
		beautyDiagnosisDetailsDto.setTitleCategoryCd(page.titleCategoryCd);
		beautyDiagnosisDetailsDto.setDetailsCategoryName(page.detailsNameForIns);
		beautyDiagnosisDetailsDto.setDetailsDspOrder(page.dispOrderForIns);
		beautyDiagnosisDetailsDto.setDetailsDspKbn(page.detailsNameUseKbnForIns);
		beautyDiagnosisDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		beautyDiagnosisDetailsDto.setRegDate(GrDate.getSysTimestamp());
		beautyDiagnosisDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		beautyDiagnosisDetailsDto.setUpdDate(GrDate.getSysTimestamp());

		beautyDiagnosisDetailsDao.insert(beautyDiagnosisDetailsDto);

	}

	/**
	 * Beauty診断項目の更新
	 */
	public void updBeautyDiagnosisDetails(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto, String userId){

		beautyDiagnosisDetailsDto.setUpdUser(userId);

		beautyDiagnosisDetailsDao.update(beautyDiagnosisDetailsDto);

	}

	/**
	 * Beauty診断項目の削除
	 */
	public void delBeautyDiagnosisDetails(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto){

		beautyDiagnosisDetailsDao.delete(beautyDiagnosisDetailsDto);

	}

	/**
	 * 店舗グループ名取得
	 * @param tenpoGroupNo 店舗グループNO
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo){
		if(tenpoGroupNo == null) return null;
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}


}
