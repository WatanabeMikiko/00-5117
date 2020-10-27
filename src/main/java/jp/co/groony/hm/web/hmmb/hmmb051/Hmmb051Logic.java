/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb051;

import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.web.hmmb.HmmbLogic;

/**
 * ToDoモバイル親Logic
 * @author shimajiri;2010/05/14
 *
 */
public class Hmmb051Logic extends HmmbLogic{
	/**
	 * 販促ユーザDao
	 * @author shimajiri:2010/05/15
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 会社別汎用マスタDao
	 * @author shimajiri:2010/05/15
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 顧客Dao
	 * @author shimajiri:2010/05/15
	 */
	public KokyakuDao kokyakuDao;

}
