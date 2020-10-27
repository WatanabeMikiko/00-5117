/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.web.hmma.hmma002;

import jp.co.groony.hm.dao.PrintUserSealDao;
import jp.co.groony.hm.dto.PrintUserSealDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ユーザ定義シールLogic
 * @author shimajiri
 *
 */
public class Hmma00227Logic extends Hmma002Logic{
	
	/**
	 * ユーザ定義シールDao
	 * @author shimajiri:2011/02/07
	 */
	public PrintUserSealDao printUserSealDao;
	
	/**
	 * 
	 * @author shimajiri;2011/02/07
	 * @param companyCd
	 * @param pusNo
	 * @return
	 */
	public PrintUserSealDto getPrintUserSealDto(Integer companyCd,Integer pusNo){
		return this.printUserSealDao.selectById(pusNo, companyCd);
	}
	
	/**
	 * 
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public int updateSeal(Hmma00227Page page ){
		PrintUserSealDto dto = this.setPrintUserSealDto(page);
		int cnt = 0;
		try{
			cnt = this.printUserSealDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
	
	/**
	 * 
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public int deleteSeal(Hmma00227Page page ){
		PrintUserSealDto dto = this.setPrintUserSealDto(page);
		int cnt = 0;
		try{
			cnt = this.printUserSealDao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}

	/**
	 * ページ情報をDTOにセット
	 * @author shimajiri;2011/02/07
	 * @param page
	 * @return
	 */
	public PrintUserSealDto setPrintUserSealDto(Hmma00227Page page){
		PrintUserSealDto dto = new PrintUserSealDto();
		
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dto.setPusNo(page.putNo);
		dto.setPusName(page.pusName);
		dto.setLabelCnt(page.labelCnt);
		dto.setHorizonSp(page.horizonSp);
		dto.setVerticalSp(page.verticalSp);
		dto.setHidariYohaku(page.hidariYohaku);
		dto.setUeYohaku(page.ueYohaku);
		dto.setSheTate(page.sheTate);
		dto.setSheYoko(page.sheYoko);
		
		dto.setTimestamp(page.timestamp);
		dto.setUpdUser(page.updUser);
		dto.setRegDate(page.regDate);
		dto.setRegUser(page.regUser);
		return dto;
	}

}
