/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.util.List;

import jp.co.groony.hm.dao.PrintUserDao;
import jp.co.groony.hm.dao.PrintUserTypeDao;
import jp.co.groony.hm.dto.PrintUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * DMユーザ定義用紙一覧画面
 * @author ikemoto
 *
 */
public class Hmma00208Logic extends HmmaLogic {

	/**
	 * DMユーザ定義用紙テーブル共通DAO
	 */
	public PrintUserTypeDao printUserTypeDao;
	/**
	 * DMユーザ定義用紙テーブル共通DAO
	 */
	public PrintUserDao printUserDao;

	/**
	 * DMユーザ定義用紙全件数取得
	 * @return
	 */
	public int selectPutDataCnt(Integer companyCd) {

		return this.printUserDao.selCntByCo(companyCd);
	}
	
	/**
	 * DMユーザ定義用紙一覧取得
	 * @param
	 * @return
	 */
	public List<PrintUserDto> selectPutPage(final Hmma00208Page page){
	
		return this.printUserDao.selectByCoCd(
				page.getHansokuUserDto().getCompanyCd(), 
				page.sortType00208,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * DMユーザ定義用紙削除
	 * @param
	 * @return
	 */
	public int deletePut(final List<PrintUserDto> userPaperItems){
	
		int delCnt = 0;
        for(PrintUserDto putDto : (List<PrintUserDto>) userPaperItems){
        	//削除チェックありなら削除
        	if(true == putDto.isDelFlg()){
        		if(putDto.getSheetSpeciation().equals("1")){
        			
        			try{
        				this.printUserDao.deletePut(putDto.getCompany_cd(),putDto.getPutNo());
        				delCnt++;
        			}catch (NotSingleRowUpdatedRuntimeException e){
        				//排他エラー
        				delCnt = 0;	//初期化
        				throw new SRuntimeException("Wapp0001");
        			}
        		}else{
        			try{
        				this.printUserDao.deletePus(putDto.getCompany_cd(),putDto.getPutNo());
        				delCnt++;
        			}catch (NotSingleRowUpdatedRuntimeException e){
        				//排他エラー
        				delCnt = 0;	//初期化
        				throw new SRuntimeException("Wapp0001");
        			}

        		}
        		
        	}
        }

		return delCnt;
	}
	
}
