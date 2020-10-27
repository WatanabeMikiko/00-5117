package jp.co.groony.hm.web.hmms.hmms085;

import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;

/**
 * LiveMembersFCMトークン更新 ロジック
 * @author shirokawa
 */
public class Hmms08516Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 顧客LiveMembersアプリ登録情報FCMトークン更新
	 * @param kokyakuLmappRegistration
	 * @param userId
	 * @return
	 */
	public int updateFcmTokenKokyakuLmappRegistration(KokyakuLmappRegistrationDto kokyakuLmappRegistration, String fcmToken, String userId) {

		//Firebase Cloud Messaging トークン
		kokyakuLmappRegistration.setFcmToken(fcmToken);
		//更新ユーザ
		kokyakuLmappRegistration.setUpdUser(userId);

		return this.kokyakuLmappRegistrationDao.update(kokyakuLmappRegistration);
	}

}
