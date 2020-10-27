package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * バーコード設定 ロジック
 */
public class Hmma09101Logic extends Hmma090Logic {

	/**
	 * POS管理 Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理からバーコード設定区分を取得
	 */
	public List<PosSystemManageDto> getPosSystemManage(HansokuUserDto huDto) {
		return posSystemManageDao.selectBarCodeKbnByTenpoGroupNo(
				huDto.getCompanyCd(), huDto.getTenpoGroupNo());
	}

	/**
	 * 更新メソッド
	 */
	public void update(List<PosSystemManageDto> posSystemManageItems,
			String HaUserId) {

		for (PosSystemManageDto dto : posSystemManageItems) {

			PosSystemManageDto posSystemManageDto = this.posSystemManageDao
					.selectByCoOfId(dto.getCompanyCd(), dto.getOfficeCd());

			if (posSystemManageDto == null) {
				posSystemManageDto = new PosSystemManageDto();
				posSystemManageDto.setCompanyCd(dto.getCompanyCd());
				posSystemManageDto.setOfficeCd(dto.getOfficeCd());
				posSystemManageDto.setPsmBarCodeAccount(dto.isPsmBarCodeAccount());
				posSystemManageDto.setPsmBarCodeReserve(dto.isPsmBarCodeReserve());
				posSystemManageDto.setPsmBarCodeStock(dto.isPsmBarCodeStock());
				posSystemManageDto.setSysInfo(HaUserId,
						GrDate.getSysTimestamp(), HaUserId,
						GrDate.getSysTimestamp());
				try {
					this.posSystemManageDao.insert(posSystemManageDto);
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			} else {
				posSystemManageDto.setPsmBarCodeAccount(dto.isPsmBarCodeAccount());
				posSystemManageDto.setPsmBarCodeReserve(dto.isPsmBarCodeReserve());
				posSystemManageDto.setPsmBarCodeStock(dto.isPsmBarCodeStock());
				posSystemManageDto.setUpdUser(HaUserId);
				try {
					this.posSystemManageDao.update(posSystemManageDto);
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	}
}
