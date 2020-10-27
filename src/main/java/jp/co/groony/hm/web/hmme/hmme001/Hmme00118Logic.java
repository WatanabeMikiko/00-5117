package jp.co.groony.hm.web.hmme.hmme001;

import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;

/**
 *  ECサイト － ユーザ登録完了画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00118Logic extends HmmeLogic {

	/**
	 * 一見様許可状態取得
	 * @param eCompanyCd
	 * @param eOfficeCd
	 * @return
	 */
	public boolean isEcpNotRegularCustomer(Integer eCompanyCd, Integer eOfficeCd) {

		EcPropertyDto ecPropertyDto = this.ecPropertyDao.selectById(eCompanyCd, eOfficeCd);
		if (ecPropertyDto == null) {
			return false;
		}
		return ecPropertyDto.isEcpNotRegularCustomer();
		
	}
}
