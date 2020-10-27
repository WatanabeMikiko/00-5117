/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailSignatureDto;


/**
 * アフターフォロー分析
 * 送信対象の確認
 *
 * @author kakuta
 */
public class Hmma02231Logic extends Hmma022Logic {

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 *  共通メール署名DAO
	 */
	public MailSignatureDao mailSignatureDao;

	/**
	 * メルマガ署名の一覧を返す
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMgSignatureDtoList(Integer companyCd) {

		List<MailSignatureDto> list = this.mailSignatureDao.selectAllOnCompany( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();

       	for(MailSignatureDto dto : (List<MailSignatureDto>) list) {
       		retList.add(new FormListDto(dto.getSigName(), dto.getSigNo().toString()));
       	}

       	return retList;
	}

	/**
	 * 顧客件数取得
	 *
	 * @param sessionId セッションID
	 * @return
	 */
	public int getKokyakuAfterFollowCount(String sessionId, Integer companyCd) {
		return this.kokyakuDao.selectBySessionIdCount(sessionId, companyCd);
	}

	/**
	 * 顧客一覧取得
	 *
	 * @param requestedSessionId セッションID
	 * @param dispCntFrom	開始行
	 * @param dispCnt		取得件数
	 * @return
	 */
	public List<KokyakuDto> getKokyakuAfterFollowList(String sessionId, Integer companyCd, int dispCntFrom, int dispCnt) {
		return this.kokyakuDao.selectBySessionId(sessionId, companyCd, dispCntFrom, dispCnt);
	}
}
