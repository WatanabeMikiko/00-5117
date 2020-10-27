/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import jp.co.groony.hm.dao.AfterFollowMailDao;
import jp.co.groony.hm.dto.AfterFollowMailDto;

/**
 * アフターフォロー分析
 * 送信内容の確認
 * 
 * @author kakuta
 *
 */
public class Hmma02251Logic extends Hmma022Logic {

	/**
	 * アフターフォローメールDAO
	 */
	public transient AfterFollowMailDao afterFollowMailDao;

	/**
	 * アフターフォローメール取得
	 * 
	 * @param companyCd
	 * @param afmNo
	 * @return AfterFollowMailDto
	 */
	public AfterFollowMailDto getAfterFollowMail(Integer companyCd, Integer afmNo) {
		return afterFollowMailDao.selectByCompanyCdAfmNo(companyCd, afmNo);
	}


}
