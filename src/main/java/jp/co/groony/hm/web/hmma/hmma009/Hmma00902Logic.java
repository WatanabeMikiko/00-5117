/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma009;



import java.io.IOException;

import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * DM差出人詳細画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00902Logic extends HmmaLogic {
	
	/**
	 * DM差出人テーブル共通DAO
	 */
	public DmSenderDao dmSenderDao;

	/**
	 * DM差出人情報取得
	 * @param
	 * @return
	 * @throws IOException 
	 */
	public DmSenderDto selectById(Integer companyCd, Integer dmsNo) 
	throws IOException{
	
		//DM差出人情報をDBより取得
		return this.dmSenderDao.selectById(companyCd, dmsNo);
	}

}
