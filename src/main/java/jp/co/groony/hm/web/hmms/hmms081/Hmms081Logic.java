package jp.co.groony.hm.web.hmms.hmms081;

import java.sql.Timestamp;

import jp.co.groony.hm.web.hmms.HmmsLogic;

/**
 * android POS 同期処理 ロジック スーパークラス
 * 
 * @author ootsubo
 *
 */
public class Hmms081Logic extends HmmsLogic {
	/**
	 * ObjectをStringにする
	 * @param object
	 * @return
	 */
	protected String objectToString(Object object){
		if(object == null)return null;
		else return object.toString();
	}
	/**
	 * ObjectをIntegerにする
	 * @param object
	 * @return
	 */
	protected Integer objectToInteger(Object object){
		if(object == null)return null;
		else return Integer.parseInt(object.toString());
	}
	/**
	 * ObjectをLongにする
	 * @param object
	 * @return
	 */
	protected Long objectToLong(Object object){
		if(object == null)return null;
		else return Long.parseLong(object.toString());
	}	
	/**
	 * ObjectをTimestampにする
	 * @param object
	 * @return
	 */
	protected Timestamp objectToTimestamp(Object object){
		if(object == null)return null;
		else return new Timestamp(Long.parseLong(object.toString()));
	}	
}
