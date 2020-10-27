/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02700Logic.java,v 1.6 2010/09/06 08:40:40 anzawa Exp $
 * VERSION   : $Revision: 1.6 $
 * DATE      : $Date: 2010/09/06 08:40:40 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.util.GrDate;

/**
 * 目標管理
 * @author fukuie
 *
 */
public class Hmma02700Logic extends Hmma027Logic {

	/**
	 * 売上目標（月単位）Dao
	 * @author shimajiri;2010/08/19
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;
	
	/**
	 * 選択店舗の目標の最終登録月検索
	 * @author shimajiri;2010/08/19
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード	
	 * @return 最終登録年月
	 * @throws ParseException 
	 */
	public String getObjectivesLastMonth(Integer companyCd, Integer officeCd) throws ParseException{
		
		Timestamp monthly = this.salesObjectivesMonthlyDao.selectLastMonthly(companyCd, officeCd);
		
//		if (monthly == null) {
//			return null;
//		}
		
		AccountingPeriodDto apDto = 
			accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.timestampToDate(monthly));
		
		if (apDto == null) {
			List<AccountingPeriodDto> apList = this.getApDto(companyCd, GrDate.timestampToDate(monthly));
			// 2010/10/04 hamada add
//			apDto = apList.get(apList.size()-1);
			if (apList != null) {
				if (apList.size() > 0) {
					apDto = apList.get(apList.size()-1);
				}
			}	
		}
		// 2010/10/04 hamada add
//		String res = apDto.getPeriod().toString() + "期の" + GrDate.timestampToStr(monthly, "yyyy年MM月");
		String res = null;
		if (apDto != null) {
			if (monthly != null) {
				res = apDto.getPeriod().toString() + "期の" + GrDate.timestampToStr(monthly, "yyyy年MM月");
			} else {
				res = "";
			}
		}
		return res;
	}
}
