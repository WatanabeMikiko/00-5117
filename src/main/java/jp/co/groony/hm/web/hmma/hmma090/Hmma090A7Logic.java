package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 割引設定 ロジック
 * @author n.shinki
 */
public class Hmma090A7Logic extends Hmma090Logic {

	/**
	 * レシート発行区分（自動発行:0、後発行:1）
	 */
    public static final String RECEPT_KBN_00 = "0";
    public static final String RECEPT_KBN_01 = "1";

	/**
	 * POS管理 Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理から割引税区分を取得
	 */
	public List<PosSystemManageDto> getPosSystemManage(Hmma090A7Page page){
		return posSystemManageDao.selectPsmDiscountTaxKbnByTenpoGroupNo(page.getHansokuUserDto().getCompanyCd(),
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
	public void update(List<PosSystemManageDto> posSystemManageItems,String HaUserId /*Hmma090A7Page page*/){

		for(PosSystemManageDto dto:posSystemManageItems){

			PosSystemManageDto posSystemManageDto =
				this.posSystemManageDao.selectByCoOfId(dto.getCompanyCd(), dto.getOfficeCd());

			if(posSystemManageDto == null){
				posSystemManageDto = new PosSystemManageDto();
				posSystemManageDto.setCompanyCd(dto.getCompanyCd());
				posSystemManageDto.setOfficeCd(dto.getOfficeCd());
				posSystemManageDto.setPsmDiscountTaxKbn(dto.getPsmDiscountTaxKbn());
				posSystemManageDto.setDspPsmDiscountTaxKbn(dto.isDspPsmDiscountTaxKbn());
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
				//割引税区分
				posSystemManageDto.setPsmDiscountTaxKbn(dto.getPsmDiscountTaxKbn());
				posSystemManageDto.setDspPsmDiscountTaxKbn(dto.isDspPsmDiscountTaxKbn());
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
