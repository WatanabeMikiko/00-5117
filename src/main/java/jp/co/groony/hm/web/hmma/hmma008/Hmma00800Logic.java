/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;


/**
 * DM用紙の設定（表面用）画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00800Logic extends Hmma008Logic {

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {

		return this.letterTmpIndividualDao.selectCountBySessionId(sessionId);
    }


}
