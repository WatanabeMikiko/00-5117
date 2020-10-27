package jp.co.groony.hm.batch.statical;

import org.seasar.extension.dbcp.ConnectionPool;
import org.seasar.framework.container.S2Container;




/**
 * スタティックタスクの共通処理クラス
 * 
 * @author ootsubo
 * 
 */
public abstract class HmSTaskCommonLogic{
	
	/**
	 * コネクションプールを閉じる。
	 * @param container
	 */
	public static void closeConnectionPool( S2Container container ) {
		
		Object[] objList = container.findAllComponents(ConnectionPool.class);
    	for( Object obj : objList ) {
    		ConnectionPool pool = (ConnectionPool)obj;
    		pool.close();
    	}
	}
}
