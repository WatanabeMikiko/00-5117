package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * キャンセル数設定 ロジック
 * @author h.yamada
 */
public class Hmma090A9Logic extends Hmma090Logic {

	/**
	 * POS管理 Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理からキャンセル数税区分を取得
	 */
	public List<PosSystemManageDto> getPosSystemManage(Hmma090A9Page page){
		return posSystemManageDao.selectPsmCancelCountKbnByTenpoGroupNo(page.getHansokuUserDto().getCompanyCd(),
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
	public void update(List<PosSystemManageDto> posSystemManageItems,String HaUserId /*Hmma090A9Page page*/){

		for(PosSystemManageDto dto:posSystemManageItems){

			PosSystemManageDto posSystemManageDto =
				this.posSystemManageDao.selectByCoOfId(dto.getCompanyCd(), dto.getOfficeCd());

			if(posSystemManageDto == null){
				posSystemManageDto = new PosSystemManageDto();
				posSystemManageDto.setCompanyCd(dto.getCompanyCd());
				posSystemManageDto.setOfficeCd(dto.getOfficeCd());
				posSystemManageDto.setPsmCancelCountKbn(dto.getPsmCancelCountKbn());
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
				//キャンセル数区分
				posSystemManageDto.setPsmCancelCountKbn(dto.getPsmCancelCountKbn());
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
