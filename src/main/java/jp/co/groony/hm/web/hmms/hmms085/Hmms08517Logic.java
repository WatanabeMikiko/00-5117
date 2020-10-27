package jp.co.groony.hm.web.hmms.hmms085;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;

/**
 * LiveMembers要再認証からの再認証 ロジック
 * @author shirokawa
 */
public class Hmms08517Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 顧客LiveMembersアプリ登録情報更新（要認証→利用中）
	 * @param kokyakuLmappRegistration
	 * @param userId
	 * @return
	 */
	public int updateAppStatusKbn(KokyakuLmappRegistrationDto kokyakuLmappRegistration, String userId) {

		//アプリ状態区分
		kokyakuLmappRegistration.setAppStatusKbn(HmConst.KOKYAKU_LMAPP_REGISTRATION_USE);
		//更新ユーザ
		kokyakuLmappRegistration.setUpdUser(userId);

		return this.kokyakuLmappRegistrationDao.update(kokyakuLmappRegistration);
	}

}
