/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.util.List;

import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * 各種設定メニュー画面
 * @author ikemoto
 *
 */
public class Hmma00200Logic extends HmmaLogic {

	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;
//	public HansokuUserDao hansokuUserDao;

	/**
	 * 購入サービスの取得
	 * @param
	 * @return
	 */
	public List<KounyuServiceDto> getKounyuService(final Integer companyCd){
	
		return this.kounyuServiceDao.selectByComCd(companyCd);
	}
	
//	public List<HansokuUserDto> getSelectAll(){
//		
//		return this.hansokuUserDao.selectAll();
//	}
	
	/*public List<HansokuUserDto> getSelectAdminFlg( Integer companyCd, String haUserId ){
		
		return this.kounyuServiceDao.selectByAdminFlg(companyCd);
	}*/
	
	
	
}
