package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 会員募集設定 ロジック
 * @author shirokawa
 */
public class Hmma090B1Logic extends Hmma090Logic {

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
	 * POS管理からレポート発行区分を取得
	 */
	public List<PosSystemManageDto> getPosSystemManage(HansokuUserDto huDto){
		return posSystemManageDao.selectReceiptChangeKbnByTenpoGroupNo(huDto.getCompanyCd(), huDto.getTenpoGroupNo());
	}

	/**
	 * 更新メソッド
	 */
	public void update(List<PosSystemManageDto> posSystemManageItems,String HaUserId /*Hmma090B1Page page*/){

		for(PosSystemManageDto dto:posSystemManageItems){

			PosSystemManageDto posSystemManageDto =
				this.posSystemManageDao.selectByCoOfId(dto.getCompanyCd(), dto.getOfficeCd());

			if(posSystemManageDto == null){
				posSystemManageDto = new PosSystemManageDto();
				posSystemManageDto.setCompanyCd(dto.getCompanyCd());
				posSystemManageDto.setOfficeCd(dto.getOfficeCd());
				//自動発行
				posSystemManageDto.setReceiptKbn(dto.getReceiptKbn());
				//出力タイプ
				posSystemManageDto.setPsmReceiptOutputType(dto.getPsmReceiptOutputType());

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
				//自動発行
				posSystemManageDto.setReceiptKbn(dto.getReceiptKbn());
				//出力タイプ
				posSystemManageDto.setPsmReceiptOutputType(dto.getPsmReceiptOutputType());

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
