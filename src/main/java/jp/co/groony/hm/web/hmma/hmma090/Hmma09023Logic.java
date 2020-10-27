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
 * 予約単位時間 ロジック
 */
public class Hmma09023Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * POS管理を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public PosSystemManageDto getPosSystemManage(Integer companyCd, Integer officeCd){
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

	/**
	 * 予約単位時間を更新する
	 * @param companyCd
	 * @param officeCd
	 * @param reservationUnitTime
	 * @param haUserId
	 */
	public void updateReservationUnitTime(Integer companyCd, Integer officeCd, Integer reservationUnitTime, String haUserId){
		
		PosSystemManageDto psm = this.posSystemManageDao.selectById2(companyCd, officeCd);
		
		if(psm == null){
			psm = new PosSystemManageDto();
			psm.setCompanyCd(companyCd);
			psm.setOfficeCd(officeCd);
			//予約単位時間
			psm.setPsmReservationUnitTime(reservationUnitTime);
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
			//予約単位時間
			psm.setPsmReservationUnitTime(reservationUnitTime);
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
