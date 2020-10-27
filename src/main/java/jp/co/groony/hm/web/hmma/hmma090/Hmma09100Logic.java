/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.TicketTypeDao;
import jp.co.groony.hm.dto.TicketTypeDto;
import jp.co.groony.util.GrDate;

/**
 * 電子マネー・クレジットカード種類メンテナンス　ロジック
 * @author ikemoto
 *
 */
public class Hmma09100Logic extends Hmma090Logic {

	/**
	 * カード種類DAO
	 */
	public TicketTypeDao ticketTypeDao;

	/**
	 * カード種類リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<TicketTypeDto> getTicketTypeDtoList(Integer companyCd) {

		return ticketTypeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * カード種類の登録
	 */
	public void insTicketType(final Hmma09100Page page){

		TicketTypeDto ticketTypeDto = new TicketTypeDto();

		ticketTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		ticketTypeDto.setTicketName(page.ticketNameForIns);
		ticketTypeDto.setTicketPrice(Integer.valueOf(page.ticketPriceForIns));
		ticketTypeDto.setTicketKbn(page.ticketKbnForIns);
		ticketTypeDto.setDispOrder(page.dispOrderForIns);
		ticketTypeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		ticketTypeDto.setRegDate(GrDate.getSysTimestamp());
		ticketTypeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		ticketTypeDto.setTimestamp(GrDate.getSysTimestamp());

		ticketTypeDao.insert(ticketTypeDto);

	}

	/**
	 * カード種類の更新
	 */
	public void updTicketType(TicketTypeDto ticketTypeDto, String userId){

		ticketTypeDto.setUpdUser(userId);

		ticketTypeDao.update(ticketTypeDto);

	}

	/**
	 * カード種類の削除
	 */
	public void delTicketType(TicketTypeDto ticketTypeDto){

		ticketTypeDao.delete(ticketTypeDto);

	}
}
