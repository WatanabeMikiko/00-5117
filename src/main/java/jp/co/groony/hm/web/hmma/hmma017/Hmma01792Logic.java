/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


/**
 * 顧客グループ項目属性編集
 * @author ikemoto
 *
 */
public class Hmma01792Logic extends Hmma01790Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 項目ごとの顧客データ登録有無
	 */
	public boolean isKokyakuDataExists(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd) {

		if (kokyakuGroupKokyakuInfoDao.selectCntBykgiItemCd(companyCd, kokyakuGroupCode, kgiItemCd) > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * リスト項目数の取得
	 */
	public int getItemOptionCnt(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd) {

		return kokyakuGroupItemOptionDao.selectCntByKgiItemCd(companyCd, kokyakuGroupCode, kgiItemCd);
	}


}
