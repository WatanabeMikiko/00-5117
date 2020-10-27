package jp.co.groony.hm.web.hmms.hmms080;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.KokyakuDto;
import net.arnx.jsonic.JSON;

/**
 * android POS 同期処理（下り - kokyaku取得） ロジッククラス
 *
 * @author m.utaka
 *
 */
public class Hmms08013Logic extends Hmms080Logic {

	/**
	 * 顧客マスタ
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * POS端末に反映する対象データのJSONデータを生成
	 *
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param limitedDisplayKokyaku1Flg
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 * @throws Exception
	 */
	public String createJsonData(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel, String haUserId, boolean limitedDisplayKokyaku1Flg, int dispCntFrom, int dispCnt) throws Exception {
		List<KokyakuDto> retList = new ArrayList<KokyakuDto>();
		retList = this.kokyakuDao.selectPosDirectSearch(companyCd, kyaName, kyaKaiinNo, kyaTel, haUserId, limitedDisplayKokyaku1Flg, dispCntFrom, dispCnt);
		return JSON.encode(retList);
	}
}
