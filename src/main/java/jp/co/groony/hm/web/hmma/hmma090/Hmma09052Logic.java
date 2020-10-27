/**
 * 
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.AccountingYearDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.AccountingYearDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 年度(決算期)設定 ロジック
 * @author shimajiri;2010/08/03
 */
public class Hmma09052Logic extends Hmma090Logic {

	/**
	 * 会計期 Dao
	 * @author shimajiri;2010/08/04
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/**
	 * 
	 * @author shimajiri;2010/08/06
	 */
	public AccountingYearDao accountingYearDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	/**
	 * 会社コードで会計期リスト取得
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	public AccountingPeriodDto getPeriod(Integer companyCd ,Integer apNo){
		AccountingPeriodDto dto = new AccountingPeriodDto();
		dto = this.accountingPeriodDao.selectById(companyCd, apNo);
		return dto;
	}

	/**
	 * 期末年取得
	 * @author shimajiri;2010/08/04
	 * @param dto
	 * @return
	 */
	public Integer getEndYear(AccountingPeriodDto dto){
		if(dto == null) return null;
		
		Date da = dto.getEnding();
		Integer begin = Integer.parseInt(da.toString().split("-")[0]); 
		
		return begin;
	}
	/**
	 * 期末月取得
	 * @author shimajiri;2010/08/04
	 * @param dto
	 * @return
	 */
	public Integer getEndMonth(AccountingPeriodDto dto){
		if(dto == null) return null;
		
		Date da = dto.getEnding();
		Integer begin = Integer.parseInt(da.toString().split("-")[1]); 
		
		return begin;
	}
	
	/**
	 * 更新処理
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param apNo
	 * @param year
	 * @param month
	 * @param note
	 */
	public void updateBegin(Integer companyCd,Integer apNo,Integer year,Integer month,String note)throws Exception{
		
		if(year == null || month == null || year == 0 || month == 0){
			
			throw new SRuntimeException("Wapp1907");
		}
		
		AccountingPeriodDto dto = new AccountingPeriodDto();
		// 更新するデータ取得
		dto = this.getPeriod(companyCd, apNo);
		
		// 終了日付
		Date endDate = null;
		try{
			endDate = GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(year + "/" + month +"/01","yyyy/M/dd"),1),-1);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}
		if(true == this.checkTime(dto.getBeginning(),endDate)){
			throw new SRuntimeException("Wapp1904");
		}
		
		Date day = dto.getEnding();
		dto.setEnding(endDate);
		// 備考作成
		if(GrDate.getBetweenMonth(day, endDate) != 0 ){
			Integer betNote = GrDate.getBetweenMonth(dto.getBeginning(), endDate)+1;
			
			if(betNote != 12)	dto.setNote(betNote+"ヵ月決算。");
			else	dto.setNote("");
			
		}else{
			dto.setNote(note);
		}
		
		try{
			// 更新
			this.accountingPeriodDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * 更新処理
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param apNo
	 * @param year
	 * @param month
	 * @param haUserId
	 */
	public void updateBeginList(Integer companyCd,Integer apNo,Integer year,Integer month,String haUserId)throws Exception{
		
		if(year == null || month == null || year == 0 || month == 0){
			
			throw new SRuntimeException("Wapp1907");
		}

		List<AccountingPeriodDto> list = new ArrayList<AccountingPeriodDto>();
		// データ取得
		list = this.accountingPeriodDao.selectByApNoAndCompany(companyCd, apNo);
		
		for(int cnt = 0;cnt < list.size();cnt++){
			
			AccountingPeriodDto dto = new AccountingPeriodDto();
			dto = list.get(cnt);
			// 期首
			Date beginDate = null;
			try{
				beginDate = GrDate.addMonth(GrDate.strToDate3((year + cnt)  + "/" + month  +"/01","yyyy/M/dd"),1);
			}catch(Exception e){
				throw new SRuntimeException("Wapp1909");
			}
			// 期末
			Date endDate = null;
			try{
				endDate = GrDate.addDate(GrDate.addMonth(GrDate.strToDate3((year + cnt) + "/" + month +"/01","yyyy/M/dd"),13),-1);
			}catch(Exception e){
				throw new SRuntimeException("Wapp1909");
			}
			
			dto.setBeginning(beginDate);
			dto.setEnding(endDate);
			try{
				// 更新
				this.accountingPeriodDao.update(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		
		// 更新後、更新当日の入っている会計期がなければinsert
		AccountingPeriodDto dto = new AccountingPeriodDto();
		dto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.getSysDate());
		if(dto==null)	this.insertPeriod(companyCd,haUserId);
		
	}
	
	/**
	 * 会計期登録
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param haUserId
	 */
	public void insertPeriod(Integer companyCd,String haUserId)throws ParseException{
		
		// 会計期データ取得
		AccountingYearDto yearDto = new AccountingYearDto();
		yearDto = this.accountingYearDao.selectById(companyCd);
		
		String beginning = GrDate.dateToStr(yearDto.getBeginning(),"MM");
		
		String day = GrDate.getNowYear() + "/" + beginning + "/01";
		
		Date begin = GrDate.strToDate3(day, "yyyy/M/d");
		Date end = GrDate.addDate(GrDate.addMonth(begin, 12),-1);

		Integer period = this.accountingPeriodDao.selectMaxPeriod(companyCd);
		
		AccountingPeriodDto dto = new AccountingPeriodDto();
		// セット
		dto.setCompanyCd(companyCd);
		dto.setPeriod(period);
		dto.setBeginning(begin);
		dto.setEnding(end);
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setRegUser(haUserId);
		dto.setTimestamp(GrDate.getSysTimestamp());
		dto.setUpdUser(haUserId);

		try{
			// 登録
			this.accountingPeriodDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}
	
	/**
	 * 会計開始期更新
	 * @author shimajiri;2010/08/09
	 * @param companyCd
	 * @param haUserId
	 * @param period
	 * @param ending
	 * @throws ParseException
	 */
	public void updateBegining(Integer companyCd,String haUserId,Integer period,Integer ending)throws ParseException{
		if(period == null || ending == null || period == 0 || ending == 0){
			
			throw new SRuntimeException("Wapp1907");
		}
		
		AccountingYearDto dto = new AccountingYearDto();
		dto = this.accountingYearDao.selectById(companyCd);
		// 開始月・決算月の日付(文字型)作成
		Integer beginning = ending + 1;
		Integer year = null;
		
		if(GrDate.getNowMonth() > beginning){
			year = Integer.parseInt(GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(),-12),"yyyy"));
		}else{
			year = GrDate.getNowYear();
		}
		
		String day = (year + 1) + "/" + ending  + "/1";
		Date begin = null;
		try{
			begin = GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),-11);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}
		// なんかいろいろセット
//		dto.setStartPeriod(period);	// 開始期変更しない
		dto.setBeginning(begin);
		dto.setEnding(GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),1),-1));
		try{
			// 更新処理
			this.accountingYearDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * 日付の大小チェック
	 * @param openTime
	 * @param endTime
	 */
	public boolean checkTime(Date openTime, Date endTime){
		//チェック用
		Date ctrStartDate = openTime;
		Date ctrEndData = endTime;
		
		//年月日の大小チェック
		if(ctrStartDate.compareTo(ctrEndData) > 0){
			return true;
		}
		return false;
	}

	/**
	 * 月リスト取得
	 * @author shimajiri;2010/08/10
	 * @return
	 */
	public List<FormListDto> getMonthList(){
		
		List<FormListDto> list = new ArrayList<FormListDto>();
		
		for(int cnt = 1;cnt <= 12 ;cnt++){
			FormListDto dto = new FormListDto(Integer.toString(cnt),Integer.toString(cnt));
			
			list.add(dto);
		}
		
		return list;
	}

}
