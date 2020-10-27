package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 予約管理アラート設定 ロジック
 * @author ikemoto
 */
public class Hmma090E2Logic extends Hmma090Logic {

	/**
	 * POS管理 Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理からキャンセル数税区分を取得
	 */
	public List<PosSystemManageDto> getPosSystemManage(Hmma090E2Page page){
		return posSystemManageDao.selectPsmReservationAlertByTenpoGroupNo(page.getHansokuUserDto().getCompanyCd(),
				                                                   page.getHansokuUserDto().getTenpoGroupNo(),
				                                                   (page.dispCntFrom-1),
				                                    			   (page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 店舗件数取得用
	 * @return
	 */
	public Integer getPosSystemManageCnt(HansokuUserDto huDto){
		return posSystemManageDao.selectCntByTenpoGroupNo(huDto.getCompanyCd(), huDto.getTenpoGroupNo());
	}


	/**
	 * 更新メソッド
	 */
	public void update(List<PosSystemManageDto> posSystemManageItems,String HaUserId /*Hmma090E2Page page*/){

		for(PosSystemManageDto dto:posSystemManageItems){

			PosSystemManageDto posSystemManageDto =
				this.posSystemManageDao.selectByCoOfId(dto.getCompanyCd(), dto.getOfficeCd());

			if(posSystemManageDto == null){
				posSystemManageDto = new PosSystemManageDto();
				posSystemManageDto.setCompanyCd(dto.getCompanyCd());
				posSystemManageDto.setOfficeCd(dto.getOfficeCd());

            	//予約管理満席アラート
            	posSystemManageDto.setPsmAlertSeatFull(dto.isPsmAlertSeatFull());
            	//予約管理スタッフ休日アラート
            	posSystemManageDto.setPsmAlertStaffHoliday(dto.isPsmAlertStaffHoliday());
            	//予約管理スタッフ予約可能時間外アラート
                posSystemManageDto.setPsmAlertStaffTime(dto.isPsmAlertStaffTime());
                //予約管理スタッフ対応不可能商品アラート
                posSystemManageDto.setPsmAlertStaffGoods(dto.isPsmAlertStaffGoods());
                //予約管理特定機材最大数超過アラート
                posSystemManageDto.setPsmAlertMaxEquipment(dto.isPsmAlertMaxEquipment());

				posSystemManageDto.setSysInfo(
						HaUserId,
						GrDate.getSysTimestamp(),
						HaUserId,
						GrDate.getSysTimestamp());
				try{
					this.posSystemManageDao.insert(posSystemManageDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{

            	//予約管理満席アラート
            	posSystemManageDto.setPsmAlertSeatFull(dto.isPsmAlertSeatFull());
            	//予約管理スタッフ休日アラート
            	posSystemManageDto.setPsmAlertStaffHoliday(dto.isPsmAlertStaffHoliday());
            	//予約管理スタッフ予約可能時間外アラート
                posSystemManageDto.setPsmAlertStaffTime(dto.isPsmAlertStaffTime());
                //予約管理スタッフ対応不可能商品アラート
                posSystemManageDto.setPsmAlertStaffGoods(dto.isPsmAlertStaffGoods());
                //予約管理特定機材最大数超過アラート
                posSystemManageDto.setPsmAlertMaxEquipment(dto.isPsmAlertMaxEquipment());

				posSystemManageDto.setUpdUser(HaUserId);
				try{
					this.posSystemManageDao.update(posSystemManageDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	}
}
