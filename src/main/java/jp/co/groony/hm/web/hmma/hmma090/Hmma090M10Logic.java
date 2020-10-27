/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import java.util.List;

import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dto.MgTmpIndividualDto;

/**
 * LiveMembers設定
 * お知らせ 顧客一覧
 *
 * @author ikemoto
 *
 */
public class Hmma090M10Logic extends Hmma090Logic {

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {
    	return mgTmpIndividualDao.selectCountBySessionId(sessionId);
    }

	/**
	 * テンポラリ配信リストの取得
	 *
	 * @param sessionId
	 * @return
	 */
    public List<MgTmpIndividualDto> selTmpIndividualBySessionId(String sessionId, int dispCntFrom, int dispCnt) {

		return this.mgTmpIndividualDao.selectBySessionId(sessionId, dispCntFrom, dispCnt);
    }

    /**
     * テンポラリから顧客の削除
     *
     * @param mgKokyakuItems
     */
    public void deleteKokyaku(List<MgTmpIndividualDto> mgKokyakuItems) {

    	for (MgTmpIndividualDto mgTmpIndividualDto : mgKokyakuItems) {

    		if (mgTmpIndividualDto.isDelflg()) {
    			this.mgTmpIndividualDao.delete(mgTmpIndividualDto);
    		}
    	}
    }

}
