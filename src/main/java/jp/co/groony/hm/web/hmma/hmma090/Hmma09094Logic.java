/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.SpecialDiscountDao;
import jp.co.groony.hm.dto.SpecialDiscountDto;
import jp.co.groony.util.GrDate;

/**
 * 特定割引名目メンテナンス　ロジック
 * @author ikemoto
 *
 */
public class Hmma09094Logic extends Hmma090Logic {

	/**
	 * 特別割引名目DAO
	 */
	public SpecialDiscountDao specialDiscountDao;

	/**
	 * 特別割引名目リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<SpecialDiscountDto> getSpecialDiscountDtoList(Integer companyCd) {

		return specialDiscountDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 特別割引名目の登録
	 */
	public void insSpecialDiscount(final Hmma09094Page page){

		SpecialDiscountDto specialDiscountDto = new SpecialDiscountDto();

		specialDiscountDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		specialDiscountDto.setSpecialDiscountName(page.specialDiscountNameForIns);
		specialDiscountDto.setSpecialDiscountRange(page.specialDiscountRangeForIns);
		specialDiscountDto.setDispOrder(page.dispOrderForIns);
		specialDiscountDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		specialDiscountDto.setRegDate(GrDate.getSysTimestamp());
		specialDiscountDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		specialDiscountDto.setTimestamp(GrDate.getSysTimestamp());

		specialDiscountDao.insert(specialDiscountDto);

	}

	/**
	 * 特別割引名目の更新
	 */
	public void updSpecialDiscount(SpecialDiscountDto specialDiscountDto, String userId){

		specialDiscountDto.setUpdUser(userId);

		specialDiscountDao.update(specialDiscountDto);

	}

	/**
	 * 特別割引名目の削除
	 */
	public void delSpecialDiscount(SpecialDiscountDto specialDiscountDto){

		specialDiscountDao.delete(specialDiscountDto);

	}
}
