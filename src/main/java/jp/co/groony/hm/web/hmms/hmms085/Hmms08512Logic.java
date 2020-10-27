package jp.co.groony.hm.web.hmms.hmms085;

/**
 * LiveMembers店舗追加認証 ロジック
 * @author shirokawa
 */
public class Hmms08512Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 顧客のパスワード更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaPass
	 * @param userId
	 */
	public int updateKyaPass(Integer companyCd, Integer kokyakuCd, String kyaPass, String userId) {
		return this.kokyakuDao.updateKyaPass(companyCd, kokyakuCd, kyaPass, userId);
	}

	/**
	 * 顧客のマイ店舗更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaMyTenpo
	 * @param userId
	 * @return
	 */
	public int updateKyaMyTenpo(Integer companyCd, Integer kokyakuCd, Integer kyaMyTenpo, String userId) {
		return this.kokyakuDao.updateKyaMyTenpo(companyCd, kokyakuCd, kyaMyTenpo, userId);
	}

}
