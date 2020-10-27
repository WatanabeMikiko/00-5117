/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.BeautyContractDetailsDao;
import jp.co.groony.hm.dto.BeautyContractDetailsDto;
import jp.co.groony.util.GrDate;

/**
 * Beauty診断項目 メンテナンス　ロジック
 * @author T.Ohuchi
 *
 */
public class Hmma090G6Logic extends Hmma090Logic {

	/**
	 * Beauty診断項目（表示しない:0、表示する:1）
	 */
    public static final String BEAUTY_DETAILS_USEKBN_00 = "0";
    public static final String BEAUTY_DETAILS_USEKBN_01 = "1";

	/**
	 * Beauty診断項目DAO
	 */
	public BeautyContractDetailsDao beautyContractDetailsDao;

	/**
	 * Beauty診断項目リストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<BeautyContractDetailsDto> getBeautyContractDetailsDtoList(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyContractDetailsDao.selectBeautyContractDto(companyCd, officeCd, titleCategoryCd, null, null);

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

		return beautyContractDetailsDao.selectBydetailsCount(companyCd, officeCd, titleCategoryCd);

	}

	/**
	 * Beauty診断タイトルリストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer getSelectBydetailsUpdateCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd , Integer detailsCategoryCd, Integer detailsDspOrder) {

		return beautyContractDetailsDao.selectBydetailsUpdateCount(companyCd, officeCd, titleCategoryCd, detailsCategoryCd, detailsDspOrder);

	}



	/**
	 * Beauty診断項目の登録
	 */
	public void insBeautyContractDetails(final Hmma090G6Page page){

		BeautyContractDetailsDto beautyContractDetailsDto = new BeautyContractDetailsDto();

		beautyContractDetailsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		beautyContractDetailsDto.setOfficeCd(page.officeCd);
		beautyContractDetailsDto.setTitleCategoryCd(page.titleCategoryCd);
		beautyContractDetailsDto.setDetailsCategoryName(page.detailsNameForIns);
		beautyContractDetailsDto.setDetailsCategoryDspNo(page.detailsCategoryDspNoForIns);
		beautyContractDetailsDto.setDetailsDspOrder(page.dispOrderForIns);
		beautyContractDetailsDto.setDetailsDspKbn(page.detailsNameUseKbnForIns);
		beautyContractDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		beautyContractDetailsDto.setRegDate(GrDate.getSysTimestamp());
		beautyContractDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		beautyContractDetailsDto.setUpdDate(GrDate.getSysTimestamp());

		beautyContractDetailsDao.insert(beautyContractDetailsDto);

	}

	/**
	 * Beauty診断項目の更新
	 */
	public void updBeautyContractDetails(BeautyContractDetailsDto beautyContractDetailsDto, String userId){

		beautyContractDetailsDto.setUpdUser(userId);

		beautyContractDetailsDao.update(beautyContractDetailsDto);

	}

	/**
	 * Beauty診断項目の削除
	 */
	public void delBeautyContractDetails(BeautyContractDetailsDto beautyContractDetailsDto){

		beautyContractDetailsDao.delete(beautyContractDetailsDto);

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
