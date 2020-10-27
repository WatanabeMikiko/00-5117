/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import jp.co.groony.hm.dao.BbsCategoryDao;
import jp.co.groony.hm.dao.BbsFavoriteThreadDao;
import jp.co.groony.hm.dao.BbsThreadDao;
import jp.co.groony.hm.dao.BbsWriteDataDao;
import jp.co.groony.hm.web.hmmb.HmmbLogic;

/**
 * 掲示板親クラス - モバイル
 * @author shimajiri
 *
 */
public class Hmmb056Logic extends HmmbLogic{
	/**
	 * 掲示板カテゴリーDao
	 * @author shimajiri:2010/05/26
	 */
	public BbsCategoryDao bbsCategoryDao;
	/**
	 * 掲示板書き込みデータDao
	 * @author shimajiri:2010/05/26
	 */
	public BbsWriteDataDao bbsWriteDataDao;
	/**
	 * お気に入り掲示板Dao
	 * @author shimajiri:2010/05/26
	 */
	public BbsFavoriteThreadDao bbsFavoriteThreadDao;
	/**
	 * 掲示板スレッドDao
	 * @author shimajiri:2010/05/26
	 */
	public BbsThreadDao bbsThreadDao;

}
