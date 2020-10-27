/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.AfterFollowMailSendTempDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrDate;

/**
 * アフターフォロー分析 ロジック
 * @author kakuta
 */
public class Hmma02230Logic extends Hmma022Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 顧客一覧取得
	 * @param sessionId		セッションID
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNo
	 * @param analyzeSta	開始日
	 * @param analyzeEnd	終了日
	 * @param haUserId		販促ユーザID
	 * @param dispCntFrom	開始行
	 * @param dispCnt		取得件数
	 * @return
	 * @throws ParseException 
	 */
	public List<KokyakuDto> getKokyakuAfterFollowList(
			String sessionId, Integer companyCd, Integer tenpoGroupNo, Timestamp analyzeSta, Timestamp analyzeEnd, String haUserId,
			int dispCntFrom, int dispCnt) throws ParseException {
		
		return kokyakuDao.selectKokyakuAfterFollowList(
				sessionId, companyCd, tenpoGroupNo, 
				GrDate.timestampToDate(analyzeSta), GrDate.timestampToDate(analyzeEnd), 
				haUserId, dispCntFrom, dispCnt);
	}

	/**
	 * 顧客件数取得
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNo
	 * @param analyzeSta	開始日
	 * @param analyzeEnd	終了日
	 * @param haUserId		販促ユーザID
	 * @return 件数
	 * @throws ParseException 
	 */
	public int getKokyakuAfterFollowCount(
			Integer companyCd, Integer tenpoGroupNo, Timestamp analyzeSta, Timestamp analyzeEnd, String haUserId) throws ParseException {
		
		return kokyakuDao.selectKokyakuAfterFollowCount(
				companyCd, tenpoGroupNo, GrDate.timestampToDate(analyzeSta), GrDate.timestampToDate(analyzeEnd), haUserId);
	}

	/**
	 * すべて選択
	 * @param allchk		すべて選択フラグ
	 * @param sessionId		セッションID
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNo
	 * @param analyzeSta	開始日
	 * @param analyzeEnd	終了日
	 * @param haUserId		販促ユーザID
	 * @param loginUserId	ログインユーザID
	 * @throws ParseException 
	 */
	public void allSelectOn(
			boolean allchk, String sessionId, Integer companyCd, Integer tenpoGroupNo, 
			Timestamp analyzeSta, Timestamp analyzeEnd, String haUserId, String loginUserId) throws ParseException {
		
		this.afterFollowMailSendTempDao.deleteAllSelect(sessionId);
		
		if (allchk) 
			this.afterFollowMailSendTempDao.insertAllSelect(
					sessionId, companyCd, tenpoGroupNo, 
					GrDate.timestampToDate(analyzeSta), GrDate.timestampToDate(analyzeEnd), 
					haUserId, loginUserId);
	}

	/**
	 * チェックを付ける
	 * @param sessionId		セッションID
	 * @param kokyakuCd		顧客コード
	 * @throws ParseException 
	 */
	public void selectOn(String sessionId, Integer kokyakuCd, String loginUserId) {
		
		AfterFollowMailSendTempDto afmstDto = new AfterFollowMailSendTempDto();
		
		afmstDto.setSessionId(sessionId);
		afmstDto.setKokyakuCd(kokyakuCd);
		afmstDto.setRegUser(loginUserId);
		afmstDto.setRegDate(GrDate.getSysTimestamp());
		afmstDto.setUpdUser(loginUserId);
		afmstDto.setTimestamp(GrDate.getSysTimestamp());

		this.afterFollowMailSendTempDao.insert(afmstDto);
	}

	/**
	 * チェックをはずす
	 * @param sessionId		セッションID
	 * @param kokyakuCd		顧客コード
	 * @throws ParseException 
	 */
	public void selectOff(String sessionId, Integer kokyakuCd) {
		
		this.afterFollowMailSendTempDao.deleteBySessionIdKokyakuCd(sessionId, kokyakuCd);
	}

	/**
	 * チェックした件数取得
	 *
	 * @param sessionId セッションID
	 * @return
	 */
	public int getKokyakuAfterFollowCount(String sessionId) {
		return this.afterFollowMailSendTempDao.selectBySessionIdCount(sessionId);
	}
}
