/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.web.hmms.HmmsLogic;

/**
 * android POS 同期処理 ロジック スーパークラス
 * 
 * @author ootsubo
 *
 */
public class Hmms080Logic extends HmmsLogic {

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;
}
