package jp.co.groony.hm.batch.statical.hmma.hmma999;

import java.util.List;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dto.DynamicTaskDto;

import org.apache.log4j.Logger;




/**
 * スタティックタスクのサンプル
 * 
 * @author T.Anzawa
 * 
 */
public abstract class Hmma99999STask extends HmSTask{

    private static Logger clog = Logger.getLogger(Hmma99999STask.class);

    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() throws Exception {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		//Daoコンポーネントの取得
		DynamicTaskDao dtDao = (DynamicTaskDao) this.getCompornent("DynamicTaskDao");

		//データ取得
		List<DynamicTaskDto> dtDtoList = dtDao.selectAll();
		
		for(DynamicTaskDto dtDto : (List<DynamicTaskDto>) dtDtoList){
		
			this.txProc(dtDto.getDtNote());
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    
    /**
     * トランザクション処理
     * @throws Exception 
     */
    public void txProc(String str) throws Exception{
    	
		clog.info("[txProc]START ");
    	
		clog.info("[txProc]" + str);
		
		clog.info("[txProc]END ");
    	
    }

}
