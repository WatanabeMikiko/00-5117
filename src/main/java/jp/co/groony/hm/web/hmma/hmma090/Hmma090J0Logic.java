package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;

/**
 * 書面設定 店舗一覧 ロジック
 * @author shirokawa
 */
public class Hmma090J0Logic extends Hmma090Logic {
	
	/**
	 * 支店Dao
	 */
	public OfficeDao officeDao;
	
	/**
	 * 店舗件数取得用
	 * @return
	 */
	public List<OfficeDto> selectToOfficeCnt(Hmma090J0Page page){
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();
		List<TenpoGroupMappingDto> tenpoGroupMappingList = this.tenpoGroupMappingDao.selectByTenpoGroupNo(page.getHansokuUserDto().getTenpoGroupNo());
		for(TenpoGroupMappingDto tenpoGroupMappingDto:tenpoGroupMappingList){
			officeList.add(this.officeDao.selectById(tenpoGroupMappingDto.getOfficeCd()));
		}
		
		return officeList;
	}
	
	/**
	 * 店舗リスト取得
	 * 
	 * @param page	Hmma090J0Pageクラス
	 * @return		営業所DTOのリスト
	 */
	public List<OfficeDto> selectToOffice(Hmma090J0Page page){
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();
		
//		int to = 0;
//		try{
//			to = Integer.parseInt(page.pageLimit090J0);
//		}catch(Exception e){
//			to = 10;
//		}
		
		List<TenpoGroupMappingDto> tenpoGroupMappingList = 
			this.tenpoGroupMappingDao.selectByTenpoGNoCnt(
					page.getHansokuUserDto().getTenpoGroupNo(),
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1));
//					page.dispCntFrom-1,to);
		
		for(TenpoGroupMappingDto tenpoGroupMappingDto:tenpoGroupMappingList){
			officeList.add(this.officeDao.selectByofficeCd(tenpoGroupMappingDto.getOfficeCd()));
		}
		
		return officeList;
	}

}
