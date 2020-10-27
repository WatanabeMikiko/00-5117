/**
 * 
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;

/**
 * ロジック
 * @author shimajiri
 *
 */
public class Hmma09060Logic extends Hmma090Logic {
	
	/**
	 * 支店Dao
	 */
	public OfficeDao officeDao;
	
	/**
	 * pos端末設定内容 Dao
	 * @author shimajiri;2010/12/03
	 */
	public PosTermDao posTermDao;
	
	/**
	 * 会社Dao
	 * @author shimajiri;2010/12/03
	 */
	public CompanyDao companyDao;
	
	/**
	 * 店舗件数取得用
	 * @return
	 */
	public List<OfficeDto> selectToOfficeCnt(Hmma09060Page page){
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
	 * @param page	Hmma09060Pageクラス
	 * @return		営業所DTOのリスト
	 */
	public List<OfficeDto> selectToOffice(Hmma09060Page page){
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();
		
		List<TenpoGroupMappingDto> tenpoGroupMappingList = 
			this.tenpoGroupMappingDao.selectByTenpoGNoCnt(
					page.getHansokuUserDto().getTenpoGroupNo(),
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1));
		
		for(TenpoGroupMappingDto tenpoGroupMappingDto:tenpoGroupMappingList){
			officeList.add(this.officeDao.selectPosTerm(tenpoGroupMappingDto.getOfficeCd()));
		}
		
		return officeList;
	}

	/**
	 * 全端末台数取得（所属店舗グループ）
	 * @author shimajiri;2010/12/03
	 * @param tenpoGroupNo
	 * @return
	 */
	public Integer getAllPtCnt(Integer tenpoGroupNo){
		Integer ptAllCnt = 0;
		ptAllCnt = this.posTermDao.selectByTgNo(tenpoGroupNo);
		return ptAllCnt;
	}
	
	/**
	 * 全端末台数取得（会社）
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	public Integer getCAllPtCnt(Integer companyCd){
		Integer ptCAllCnt = 0;
		ptCAllCnt = this.posTermDao.selectByCompanyCd(companyCd);
		return ptCAllCnt;
	}
	
	/**
	 * 端末契約可能台数
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	public Integer getCPosTermCnt(Integer companyCd){
		return this.companyDao.selectPosTermCnt(companyCd);
	}

}
