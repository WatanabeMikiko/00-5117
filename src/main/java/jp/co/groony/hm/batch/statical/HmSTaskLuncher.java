/**
 * 
 */
package jp.co.groony.hm.batch.statical;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;

/**
 * 
 * 
 * @author T.Anzawa
 *
 */
public class HmSTaskLuncher {

    private static Logger log = Logger.getLogger(HmSTaskLuncher.class);
	
	/**
	 * @param args
	 * ・第1引数　：　タスクのdiconファイル名
	 * ・第2引数　：　タスクのコンポーネント名
	 */
	public static void main(String[] args) {

        //バッチ処理コンポーネントの生成 
        S2Container container = S2ContainerFactory.create(args[0]);
        container.init();
        
        try {
            //バッチ処理の開始
        	log.info("【" + args[1] + "】：スタティックタスクを起動します");
            
        	//S2コンテナからタスクコンポーネントを取得
            HmSTask hmSTask = (HmSTask) container.getComponent(args[1]);
            //タスクにS2コンテナをセット
            hmSTask.setContainer(container);

            if(args.length == 6 ) {
            	hmSTask.executeTask(args[2],args[3],args[4],args[5]);
            }else {
            	//タスク処理を実行
                hmSTask.executeTask();
            }


        } catch (Exception e) {
        	log.error("############################################################");
        	log.error(e);
            StackTraceElement elements[] = e.getStackTrace();
            for (int i=0, n=elements.length; i<n; i++) {
            	log.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                    elements[i].getMethodName()+"()");
            }
            log.error("############################################################");
            
        } finally {
            container.destroy();
            //バッチ処理の終了
            log.info("【" + args[1] + "】：スタティックタスクを終了します");
        }
		
	}

}
