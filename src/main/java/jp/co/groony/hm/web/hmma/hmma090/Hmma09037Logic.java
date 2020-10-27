/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.PriceCoefficientDao;
import jp.co.groony.hm.dto.PriceCoefficientDto;
import jp.co.groony.util.GrDate;

/**
 * 単価係数設定(ケイズカスタマイズ) ロジック
 * @author m.nishiki
 *
 */
public class Hmma09037Logic extends Hmma090Logic {

	/**
	 * 単価係数DAO
	 */
	public PriceCoefficientDao priceCoefficientDao;

	/**
	 * 単価係数リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<PriceCoefficientDto> getPriceCoefficientDtoList(Integer companyCd) {
		return priceCoefficientDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 単価係数の登録
	 */
	public void insPriceCoefficient(final Hmma09037Page page){

		PriceCoefficientDto priceCoefficientDto = new PriceCoefficientDto();

		priceCoefficientDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		priceCoefficientDto.setSalesGroupingName(page.salesGroupingNameForIns);
		priceCoefficientDto.setUnitPrice(Integer.valueOf(page.unitPriceForIns));
		priceCoefficientDto.setDispOrder(page.dispOrderForIns);
		priceCoefficientDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		priceCoefficientDto.setRegDate(GrDate.getSysTimestamp());
		priceCoefficientDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		priceCoefficientDto.setTimestamp(GrDate.getSysTimestamp());

		priceCoefficientDao.insert(priceCoefficientDto);

	}

	/**
	 * 単価係数の更新
	 */
	public void updPriceCoefficient(PriceCoefficientDto priceCoefficientDto, String userId){

		priceCoefficientDto.setUpdUser(userId);

		priceCoefficientDao.update(priceCoefficientDto);

	}

	/**
	 * カード種類の削除
	 */
	public void delPriceCoefficient(PriceCoefficientDto priceCoefficientDto){

		priceCoefficientDao.delete(priceCoefficientDto);

	}
}
