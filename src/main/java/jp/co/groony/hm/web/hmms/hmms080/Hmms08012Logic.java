package jp.co.groony.hm.web.hmms.hmms080;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import net.arnx.jsonic.JSON;

/**
 * android POS 同期処理（下り - kokyaku取得） ロジッククラス
 *
 * @author m.utaka
 *
 */
public class Hmms08012Logic extends Hmms080Logic {

	/**
	 * 顧客マスタ
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * POS端末に反映する対象データのJSONデータの件数を確認
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param limitedDisplayKokyaku1Flg true [RINX] 顧客の参照範囲を店舗グループに限定
	 * @return
	 * @throws Exception
	 */
	public String createJsonData(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel, String haUserId, boolean limitedDisplayKokyaku1Flg) throws Exception {
		List<Integer> retList = new ArrayList<Integer>();
		Integer cnt = new Integer(this.kokyakuDao.selectPosDirectSearchCount(companyCd, kyaName, kyaKaiinNo, kyaTel, haUserId, limitedDisplayKokyaku1Flg));
		retList.add(cnt);
		return JSON.encode(retList);
	}
}
