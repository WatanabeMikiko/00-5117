/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.BeautyDiagnosisTitleDao;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.util.GrDate;

/**
 * Beauty診断タイトル メンテナンス　ロジック
 * @author T.Ohuchi
 *
 */
public class Hmma090G0Logic extends Hmma090Logic {

	/**
	 * Beauty診断タイトルDAO
	 */
	public BeautyDiagnosisTitleDao beautyDiagnosisTitleDao;

	/**
	 * Beauty診断タイトルリストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<BeautyDiagnosisTitleDto> getBeautyDiagnosisTitleDtoList(Integer companyCd) {

		return beautyDiagnosisTitleDao.selectBeautyDiagnosisTitleDto(companyCd);

	}

	/**
	 * Beauty診断タイトルリスト件数の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	public Integer getSelectBytitleCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyDiagnosisTitleDao.selectByTitleUpdateCount(companyCd, officeCd, titleCategoryCd);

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

		return beautyDiagnosisTitleDao.selectBydetailsCount(companyCd, officeCd, titleCategoryCd);

	}


	/**
	 * Beauty診断タイトルの登録
	 */
	public void insBeautyDiagnosisTitle(final Hmma090G0Page page){

		BeautyDiagnosisTitleDto beautyDiagnosisTitleDto = new BeautyDiagnosisTitleDto();

		//選択中の店舗コード取得
		Integer officeCd = page.tenpoGroup;

		beautyDiagnosisTitleDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		beautyDiagnosisTitleDto.setOfficeCd(officeCd);
		beautyDiagnosisTitleDto.setTitleCategoryName(page.titleNameForIns);
		beautyDiagnosisTitleDto.setTitleDspOrder(page.dispOrderForIns);
		beautyDiagnosisTitleDto.setTitleDspKbn(page.titleNameUseKbnForIns);
		beautyDiagnosisTitleDto.setTitleCatalogKbn(page.titleCatalogKbnForIns);
		beautyDiagnosisTitleDto.setTitleKbn(page.titleKbnForIns);
		beautyDiagnosisTitleDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		beautyDiagnosisTitleDto.setRegDate(GrDate.getSysTimestamp());
		beautyDiagnosisTitleDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		beautyDiagnosisTitleDto.setUpdDate(GrDate.getSysTimestamp());

		beautyDiagnosisTitleDao.insert(beautyDiagnosisTitleDto);

	}

	/**
	 * Beauty診断タイトルの更新
	 */
	public void updBeautyDiagnosisTitle(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto, String userId){

		beautyDiagnosisTitleDto.setUpdUser(userId);

		beautyDiagnosisTitleDao.update(beautyDiagnosisTitleDto);

	}

	/**
	 * Beauty診断タイトルの削除
	 */
	public void delBeautyDiagnosisTitle(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto){

		beautyDiagnosisTitleDao.delete(beautyDiagnosisTitleDto);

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
