/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.util.List;

import jp.co.groony.hm.dao.BbsFavoriteThreadDao;
import jp.co.groony.hm.dao.BbsThreadDao;
import jp.co.groony.hm.dao.BbsWriteDataDao;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;

/**
 * 掲示板ガジェット
 * @author hamada
 *
 */
public class Hmma05804Logic extends Hmma058Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * お気に入りTBL DAO
	 */
	public BbsFavoriteThreadDao bbsFavoriteThreadDao;
	
	
	/**
	 * スレッドTBL DAO
	 */
	public BbsThreadDao bbsThreadDao;
	
	/**
	 * レスTBL DAO
	 */
	public BbsWriteDataDao bbsWriteDataDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * お気に入り一覧取得
	 */
	public List<BbsFavoriteThreadDto> getFavoriteThread(Integer companyCd, String haUserId) {
		return bbsFavoriteThreadDao.selectAllByCoAndUser(companyCd, haUserId);
	}
	
	
	/**
	 * スレッド情報新着順
	 * @param companyCd
	 * @return
	 */
	public List<BbsThreadDto> getThreadLastedResOrder(Integer companyCd) {
		return this.bbsThreadDao.selectAllByLastedResOrder(companyCd);
	}	 
	
	/**
	 * スレッドごとの最大書き込み件数取得
	 * @param companyCd
	 * @return
	 */
	public Long getResMaxCode(Integer companyCd, Long categoryCd, Long threadCd) {
		Long lngVar = 0l;
		//会社コードによる最大カテゴリ番号取得
		lngVar = this.bbsWriteDataDao.selectMaxCount(companyCd,categoryCd,threadCd);
		if (lngVar == null) {
			lngVar = 0l;
		}
		return lngVar;
	}		
	
	
	
}
