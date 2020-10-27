/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml030;

import java.util.List;

import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;



/**
 * LMアプリ用会員ページ － 予約担当選択画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml03001Logic extends HmmlAppLogic {

	/**
	 *  売上DAO
	 */
	public transient SalesDao salesDao;

	/**
	 * 前回担当スタッフ
	 */
	public SalesDto getSelectLastStaff( Integer companyCd, Integer officeCd, String kaiinNo){
		return salesDao.selectLastStaff( companyCd,officeCd, kaiinNo,isDbVerUnder9());
	}

}