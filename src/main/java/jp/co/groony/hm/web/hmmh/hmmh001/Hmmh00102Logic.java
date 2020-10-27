/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00102Logic.java,v 1.1 2010/06/17 08:21:30 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:30 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.HanyouMastDto;


/**
 * 顧客種別入力
 * @author kakuta
 *
 */
public class Hmmh00102Logic extends Hmmh001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 販促ユーザテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 団体種別を取得
	 */
	public List<HanyouMastDto> selectConsumerGroupKbn() {
		
		return this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_CONSUMER_GROUP_KBN);
	}

	/**
	 * 団体種別リストに団体種別を設定
	 */
	public List<ConsumerGroupKbnRow> setConsumerGroupKbnRowItems(List<HanyouMastDto> hanyouMastList) {
		
		List<ConsumerGroupKbnRow> rows = new ArrayList<ConsumerGroupKbnRow>();
		
		for (HanyouMastDto hmDto : hanyouMastList) {
			
			if (rows.size() == 0 
					|| rows.size() == 1
					|| rows.get(rows.size()-1).consumerGroupKbnColItems.size() == 2) {
				
				ConsumerGroupKbnRow row = new ConsumerGroupKbnRow();
				row.consumerGroupKbnColItems= new ArrayList<HanyouMastDto>();
				rows.add(row);				
			}
			
			rows.get(rows.size()-1).consumerGroupKbnColItems.add(hmDto);
		}
		
		return rows;
	}
	
}
