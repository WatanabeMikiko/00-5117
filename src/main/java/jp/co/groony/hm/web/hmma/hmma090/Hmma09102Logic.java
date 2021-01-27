/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;
import jp.co.groony.hm.dao.DiscountTicketDao;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.util.GrDate;

/**
 * 割引マスタ　メンテナンス　ロジック
 * @author t.mukaiyama
 *
 */
public class Hmma09102Logic extends Hmma090Logic {

	/**
	 * 割引マスタDAO
	 */
	public DiscountTicketDao discountTicketDao;

	//スプレッド add 20210118 start
	/**
	 * 割引マスタリストの取得
	 *
	 * @param companyCd
	 * @param isDiscountAtSales
	 * @return
	 */
	public List<DiscountTicketDto> getDiscountTicketDtoList(Integer companyCd,boolean isDiscountAtSales) {

		return discountTicketDao.selectByCompanyCdAndType(companyCd,isDiscountAtSales);
	}
	//スプレッド add 20210118 end

	/**
	 * 割引マスタの登録
	 */
	public void insDiscountTicket(final Hmma09102Page page){

		DiscountTicketDto discountTicketDto = new DiscountTicketDto();

		discountTicketDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		discountTicketDto.setDiscountTicketTitle(page.discountTicketTitleForIns);
		discountTicketDto.setDiscountTicketSyu(page.discountTicketSyuForIns);
		discountTicketDto.setDiscountTicketKbn(page.discountTicketKbnForIns);
		discountTicketDto.setDiscountTicketPrice(page.discountTicketPriceForIns);
		discountTicketDto.setDiscountTicketPercent(page.discountTicketPercentForIns);
		discountTicketDto.setDispOrder(page.dispOrderForIns);
		discountTicketDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		discountTicketDto.setRegDate(GrDate.getSysTimestamp());
		discountTicketDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		discountTicketDto.setTimestamp(GrDate.getSysTimestamp());
		discountTicketDto.setDiscountTicketUsePoint(page.discountTicketUsePointForIns);

		discountTicketDao.insert(discountTicketDto);
	}

	/**
	 * 割引マスタの更新
	 */
	public void updDiscountTicket(DiscountTicketDto discountTicketDto, String userId){

		discountTicketDto.setUpdUser(userId);

		discountTicketDao.update(discountTicketDto);
	}

	/**
	 * 割引マスタの削除
	 */
	public void delDiscountTicket(DiscountTicketDto discountTicketDto){

		discountTicketDao.delete(discountTicketDto);
	}
}
