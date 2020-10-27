/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;


/**
 * 当月内予備日数 ロジック
 */
public class Hmma09038Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * POS管理を取得する
	 * @param 会社コード
	 * @param 店舗コード
	 * @return
	 */
	public PosSystemManageDto getPosSystemManage(Integer companyCd, Integer officeCd){
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

	/**
	 * 当月内予備日数を更新する
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 当月内予備日数
	 * @param ユーザID
	 */
	public void updatePreliminaryDays(Integer companyCd, Integer officeCd, Integer preliminaryDays, String haUserId){
		
		PosSystemManageDto psm = this.posSystemManageDao.selectById2(companyCd, officeCd);
		
		if(psm == null){
			psm = new PosSystemManageDto();
			psm.setCompanyCd(companyCd);
			psm.setOfficeCd(officeCd);
			//オンタイムから予約不可時間
			psm.setPreliminaryDays(preliminaryDays);
			psm.setSysInfo(
					haUserId, 
					GrDate.getSysTimestamp(), 
					haUserId, 
					GrDate.getSysTimestamp());
			try{
				this.posSystemManageDao.insert(psm);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}else{
			//オンタイムから予約不可時間
			psm.setPreliminaryDays(preliminaryDays);
			psm.setUpdUser(haUserId);
			try{
				this.posSystemManageDao.update(psm);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		
	}
}
