/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.web.hmma.hmma028.CustomizeReservationReceptFunction;
import jp.co.groony.hm.web.layout.UserServiceExpDao;
import jp.co.groony.hm.web.layout.UserServiceExpDto;

/**
 * マスタメンテTOP　ロジック
 * @author kakuta
 *
 */
public class Hmma09000Logic extends Hmma090Logic {

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * ユーザサービス拡張DAO
	 */
	public UserServiceExpDao userServiceExpDao;

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd, String serviceCd) {
		KounyuServiceDto kounyuServiceDto = this.kounyuServiceDao.selectById(companyCd, serviceCd);
		if (kounyuServiceDto != null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ユーザーサービスリストから権限リストを取得する
	 * @author a.satou
	 */
	public List<UserServiceExpDto> selectByDisp( final String haUserId, final Integer companyCd, final String funcCd) {
		return this.userServiceExpDao.selectByDisp( haUserId, companyCd, funcCd);

	}

	/**
	 * カスタマイズ受付票機能有効判定
	 * @param companyCd
	 * @return
	 */
	public CustomizeReservationReceptFunction isCustomizeReservationReceptDisplay(Integer companyCd) {
		return CustomizeReservationReceptFunction.getCustom(this.hmCommonLogic.getStrParam( companyCd, null, "customizereservationrecept_on"));
	}

}
