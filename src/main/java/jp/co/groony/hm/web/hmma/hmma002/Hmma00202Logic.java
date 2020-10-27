/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.util.List;

import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.framework.exception.SRuntimeException;

/**
 * アプリケーション契約追加画面
 * @author ikemoto
 *
 */
public class Hmma00202Logic extends HmmaLogic {

	/**
	 * アプリケーション契約追加DAO
	 */
	public RequestServiceDao requestServiceDao;

	/**
	 * 契約済アプリケーション取得
	 * @param
	 * @return
	 */
	public List<RequestServiceDto> getContractService(final Integer companyCd){
	
		return this.requestServiceDao.selectContract(companyCd);
	}
	
	/**
	 * 未契約アプリケーション取得
	 * @param
	 * @return
	 */
	public List<RequestServiceDto> getNotContractService(final Integer companyCd){
	
		return this.requestServiceDao.selectNotContract(companyCd);
	}
		
	/**
	 * 追加チェック
	 * @param  追加アプリ
	 */
	public void validateData(List<RequestServiceDto> addRequestUnConSrvItems, String errNo)
	throws SRuntimeException{
		
		int cnt = 0;
		
        for(RequestServiceDto rsDto : (List<RequestServiceDto>) addRequestUnConSrvItems){
        	//選択されたもの
        	if (rsDto.isChecked()) {
        		cnt++;
        	}
        }
        
        if (cnt == 0) {
    		throw new SRuntimeException(errNo);
        }
	}
	
		
	
	
}
