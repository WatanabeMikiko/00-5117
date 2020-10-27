package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.AccountingYearDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.AccountingYearDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;




/**
 * 会計期登録バッチ
 * 
 * @author shimajiri;2010/08/06
 * 
 */
public abstract class Hmma09053STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma09053STask.class);
    
    /**
	 * パラメータの取得
	 */
	public AccountingYearDao accountingYearDao;
    
	/**
	 * ユーザ接続情報テーブルDAO
	 */
	public AccountingPeriodDao accountingPeriodDao;
	
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			// DB更新
			this.insertConnectionInfo();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 更新処理
	 *
	 */
	public void insertConnectionInfo() throws Exception {
		
		clog.info("■■■■■会計期の登録START■■■■■");
		
		
		List<AccountingYearDto> list = this.accountingYearDao.selectAll();
		
		for(AccountingYearDto dto:list){
			// 
			AccountingPeriodDto periodDto = new AccountingPeriodDto();
			// 今期があるか
			periodDto = this.accountingPeriodDao.selectByDateAndCompanyCd(dto.getCompanyCd(), GrDate.getSysDate());
			// 今期がない時
			if(periodDto == null){
				
				try{
					Date begin = GrDate.strToDate3(GrDate.getNowYear() + "/" + 
							GrDate.dateToStr(dto.getBeginning(),"MM") + "/01" ,"yyyy/MM/dd");
					
					Date end = GrDate.addDate(GrDate.addMonth(begin, 12),-1);
					
					Integer period = null;
					
					period = this.accountingPeriodDao.selectMaxPeriod(dto.getCompanyCd());
					// データセット
					periodDto = new AccountingPeriodDto();
					
					periodDto.setCompanyCd(dto.getCompanyCd());
					periodDto.setPeriod(period + 1);
					periodDto.setBeginning(begin);
					periodDto.setEnding(end);
					periodDto.setRegDate(GrDate.getSysTimestamp());
					periodDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
					periodDto.setTimestamp(GrDate.getSysTimestamp());
					periodDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					
					this.accountingPeriodDao.insert(periodDto);
				}catch(Exception e){
					this.exceptionPrint(e);
				}
			}
		}
		
		
		clog.info("■■■■■会計期の登録END■■■■■");
	}
	
    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}
