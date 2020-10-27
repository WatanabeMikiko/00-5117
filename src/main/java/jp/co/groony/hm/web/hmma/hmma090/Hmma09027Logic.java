/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;


/**
 * 営業設定(一括)　ロジック
 * @author shimajiri
 *
 */
public class Hmma09027Logic extends Hmma090Logic {

	/**
	 * 予約単位時間を更新する
	 * @param companyCd
	 * @param officeCd
	 * @param reservationUnitTime
	 * @param haUserId
	 */
	public void updateReservationUnitTime(Integer companyCd, Integer tenpoGroupNo, Integer reservationUnitTime, String haUserId){
		
		//所属店舗グループから店舗リスト作成
		List<TenpoGroupMappingDto> tenpoList= this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);
		
		//店舗ごとにオンタイムから予約不可時間を更新する
		for(TenpoGroupMappingDto tgm : tenpoList){
			
			Integer officeCd = tgm.getOfficeCd();
			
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
}
