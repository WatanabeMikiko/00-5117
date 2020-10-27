/**
 * 
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 担当者切替待ち時間
 * @author fukuie
 *
 */
public class Hmma09048Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/	
	
	
	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;
	
	public PosSystemManageDto selectByPosSysLogoutTime( Integer companyCd){
		return posSystemManageDao.selectById(companyCd);
	}
	
	public PosSystemManageDto selectByPosSysId( Integer companyCd,Integer officeCd){
		return posSystemManageDao.selectByCoOfId(companyCd,officeCd);
	}
	
	public List<PosSystemManageDto> selectByPosCoAll( Integer companyCd){
		return posSystemManageDao.selectByIdList(companyCd);
	}
	
	public void update(Hmma09048Page page){
		
		List<PosSystemManageDto> psmDtoList = selectByPosCoAll(page.getHansokuUserDto().getCompanyCd());
		
		for (int i = 0; i < psmDtoList.size(); i++){
		
			PosSystemManageDto psmDto =	psmDtoList.get(i);
				
			psmDto = selectByPosSysId(page.getHansokuUserDto().getCompanyCd(),psmDto.getOfficeCd());
			
			psmDto.setPsmAutoLogoutTime(page.psmAutoLogoutTime);
			
			
			//更新
			try{
				this.posSystemManageDao.update(psmDto);
				
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}	
		}
		
		FacesMessageUtil.addInfoMessage("Iapp1907");
	}
	
	/*public void update(Hmma09048Page page){
		
		PosSystemManageDto psmDto = new PosSystemManageDto();
		
		psmDto = selectByPosSysId(page.getHansokuUserDto().getCompanyCd());
		
		psmDto.setPsmAutoLogoutTime(page.psmAutoLogoutTime);
		
		this.posSystemManageDao.update(psmDto);
	}*/
	
	
	
}
