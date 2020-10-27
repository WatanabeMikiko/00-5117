package jp.co.groony.hm.web.hmms.hmms085;

import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;

/**
 * LiveMembers店舗削除 ロジック
 * @author shirokawa
 */
public class Hmms08514Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 顧客LiveMembersアプリ登録情報削除
	 * @param kokyakuLmappRegistration
	 * @param userId
	 * @return
	 */
	public int deleteKokyakuLmappRegistration(KokyakuLmappRegistrationDto kokyakuLmappRegistration, String userId) {

		//削除フラグtrue
		kokyakuLmappRegistration.setDeleteFlag(true);
		//更新ユーザ
		kokyakuLmappRegistration.setUpdUser(userId);

		return this.kokyakuLmappRegistrationDao.update(kokyakuLmappRegistration);
	}

}
