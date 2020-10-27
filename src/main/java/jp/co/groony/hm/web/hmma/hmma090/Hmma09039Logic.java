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
 * 当月内予備日数(一括設定) ロジック
 *
 */
public class Hmma09039Logic extends Hmma090Logic {

	/**
	 * オンタイムから予約不可時間を更新する
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 当月内予備日数
	 * @param ユーザID
	 */
	public void updateReservationImpossibleOnTime(Integer companyCd, Integer tenpoGroupNo, Integer preliminaryDays, String haUserId){
		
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
				//当月内予備日数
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
				//当月内予備日数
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
}
