/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.MemberRankDao;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.util.GrDate;

/**
 * 会員種別マスタ　ロジック
 * @author ikemoto
 *
 */
public class Hmma09004Logic extends Hmma090Logic {

	/**
	 * 会員ランクマスタDAO
	 */
	public MemberRankDao memberRankDao;

	/**
	 * 会員ランクリストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<MemberRankDto> getMemberRankDtoList(Integer companyCd) {

		return this.memberRankDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 会員ランクマスタの登録
	 */
	public void insMemberRank(final Hmma09004Page page){

		MemberRankDto memberRankDto = new MemberRankDto();
		memberRankDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		memberRankDto.setMemberRankNumber(page.memberRankNumberIns);
		memberRankDto.setMemberRankName(page.memberRankNameIns);
		memberRankDto.setMemberRankLimitFlg(page.memberRankLimitFlgIns);
		if (page.memberRankLimitFlgIns) {
			memberRankDto.setMemberRankNoticeDay(page.memberRankNoticeDayIns);
		} else {
			memberRankDto.setMemberRankNoticeDay(null);
		}
		memberRankDto.setMemberRankReservationFlg(page.memberRankReservationFlgIns);
		memberRankDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		memberRankDto.setRegDate(GrDate.getSysTimestamp());
		memberRankDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		memberRankDto.setTimestamp(GrDate.getSysTimestamp());

		this.memberRankDao.insert(memberRankDto);

	}

	/**
	 * 会員ランクの更新
	 */
	public void updMemberRank(MemberRankDto memberRankDto, String userId){

		if (!memberRankDto.isMemberRankLimitFlg()) {
			memberRankDto.setMemberRankNoticeDay(null);
		}

		memberRankDto.setUpdUser(userId);
		this.memberRankDao.update(memberRankDto);

	}

	/**
	 * 会員ランクの削除
	 */
	public void delMemberRank(MemberRankDto memberRankDto){

		this.memberRankDao.delete(memberRankDto);

	}
}
