package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Time;
import java.util.List;

import jp.co.groony.hm.dao.SalesCompleteEmailAddressDao;
import jp.co.groony.hm.dto.SalesCompleteEmailAddressDto;
import jp.co.groony.util.GrDate;

/**
 * 売上レポートメール設定 ロジック
 * @author shirokawa
 */
public class Hmma09012Logic extends Hmma090Logic {

	/**
	 * 売上レポートメールアドレスDAO
	 */
	public SalesCompleteEmailAddressDao salesCompleteEmailAddressDao;

	/**
	 * 売上レポートメール設定リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<SalesCompleteEmailAddressDto> getSalesCompleteEmailAddressList(Integer companyCd){
		return this.salesCompleteEmailAddressDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 売上レポートメール設定取得
	 * @param companyCd
	 * @param email
	 * @param mailSendTime
	 * @return
	 */
	public SalesCompleteEmailAddressDto getSalesCompleteEmailAddress(Integer companyCd, String email, Time mailSendTime) {
		return this.salesCompleteEmailAddressDao.selectById(companyCd, email, mailSendTime);
	}

	/**
	 * 売上レポートメールアドレス追加
	 * @param companyCd
	 * @param email
	 * @param mailSendTime
	 * @param userId
	 * @return
	 */
	public int insertSalesCompleteEmailAddress(Integer companyCd, String email, Time mailSendTime, String userId) {
		SalesCompleteEmailAddressDto salesCompleteEmailAddressDto = new SalesCompleteEmailAddressDto();
		salesCompleteEmailAddressDto.setCompanyCd(companyCd);
		salesCompleteEmailAddressDto.setEmail(email);
		salesCompleteEmailAddressDto.setMailSendTime(mailSendTime);
		salesCompleteEmailAddressDto.setRegUser(userId);
		salesCompleteEmailAddressDto.setRegDate(GrDate.getSysTimestamp());
		salesCompleteEmailAddressDto.setUpdUser(userId);
		salesCompleteEmailAddressDto.setTimestamp(GrDate.getSysTimestamp());//page.getHansokuUserDto().getHaUserId())
		return this.salesCompleteEmailAddressDao.insert(salesCompleteEmailAddressDto);
	}

	/**
	 * 売上レポートメールアドレス削除
	 * @param salesCompleteEmailAddressDto
	 * @return
	 */
	public int deleteSalesCompleteEmailAddress(SalesCompleteEmailAddressDto salesCompleteEmailAddressDto) {
		return this.salesCompleteEmailAddressDao.delete(salesCompleteEmailAddressDto);
	}

}
