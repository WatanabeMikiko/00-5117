/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.web.hmma.hmma002;

import jp.co.groony.hm.dao.PrintUserSealDao;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ユーザ定義シールLogic
 * @author shimajiri
 *
 */
public class Hmma00226Logic extends Hmma002Logic{
	
	/**
	 * ユーザ定義シールDao
	 * @author shimajiri:2011/02/07
	 */
	public PrintUserSealDao printUserSealDao;
	
	/**
	 * 登録
	 * @author shimajiri;2011/02/07
	 * @param page
	 * @return
	 */
	public int insert(Hmma00226Page page){
		int cnt = 0;
		
		PrintUserSealDto dto = this.setPrintUserSealDto(page);
		
		try{
			cnt = this.printUserSealDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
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
	public PrintUserSealDto setPrintUserSealDto(Hmma00226Page page){
		PrintUserSealDto dto = new PrintUserSealDto();
		Integer pusNo = this.printUserSealDao.getNextvalPusNoSeq();
		
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dto.setPusNo(pusNo);
		dto.setPusName(page.pusName);
		dto.setLabelCnt(page.labelCnt);
		dto.setHorizonSp(page.horizonSp);
		dto.setVerticalSp(page.verticalSp);
		dto.setHidariYohaku(page.hidariYohaku);
		dto.setUeYohaku(page.ueYohaku);
		dto.setSheTate(page.sheTate);
		dto.setSheYoko(page.sheYoko);
		
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		dto.setTimestamp(GrDate.getSysTimestamp());
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		return dto;
	}

}
