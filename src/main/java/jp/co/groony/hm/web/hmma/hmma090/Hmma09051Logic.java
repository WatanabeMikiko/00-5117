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
public class Hmma09051Logic extends Hmma090Logic {

	/**
	 * 開始期設定 Dao
	 * @author shimajiri;2010/08/04
	 */
	public AccountingYearDao accountingYearDao;

	/**
	 * 会計期 Dao
	 * @author shimajiri;2010/08/04
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 会社コードで会計期リスト取得
	 * @author shimajiri;2010/08/04
	 * @return
	 */
	public List<AccountingPeriodDto> getPeriodList(Integer companyCd){
		List<AccountingPeriodDto> list = new ArrayList<AccountingPeriodDto>();
		list = this.accountingPeriodDao.selectByCompanyCd(companyCd);
		return list;
	}

	/**
	 * 画面入力項目
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @return
	 */
	public AccountingYearDto getBeginYear(Integer companyCd){
		AccountingYearDto dto = new AccountingYearDto();
		dto = this.accountingYearDao.selectById(companyCd);
		return dto;
	}

	/**
	 * 開始期登録処理
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param period
	 * @param beginning
	 * @param ending
	 * @param haUserId
	 */
	public void insertBiginnig(Integer companyCd,Integer period,Integer ending,String haUserId)throws ParseException{

		if(period==null || ending == null || period == 0 || ending == 0){
			throw new SRuntimeException("Wapp1906");
		}

		AccountingYearDto dto = new AccountingYearDto();

		Integer year = null;

		if(GrDate.getNowMonth() < ending + 1){
			year = Integer.parseInt(GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(),-12),"yyyy"));
		}else{
			year = GrDate.getNowYear();
		}

		// 開始月・決算月の日付(文字型)作成
		String day = year + "/" + ending + "/1";


		Date begin = null;
		try{
			begin = GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),1);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}

		Date end = null;
		try{
			end = GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),13),-1);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}

		// なんかいろいろセット
		dto.setCompanyCd(companyCd);
		dto.setStartPeriod(period);
		dto.setBeginning(begin);
		dto.setEnding(end);
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setRegUser(haUserId);
		dto.setTimestamp(GrDate.getSysTimestamp());
		dto.setUpdUser(haUserId);
		try{
			// 登録処理
			this.accountingYearDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * 会計期登録
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param period
	 * @param beginning
	 * @param ending
	 * @param haUserId
	 */
	public void insertPeriod(Integer companyCd,Integer period,Integer beginning,Integer ending,String haUserId)throws ParseException{

		if(period == null || beginning == null || ending == null|| period == 0 || beginning == 0|| ending == 0){
			throw new SRuntimeException("Wapp1906");
		}

		AccountingPeriodDto dto = new AccountingPeriodDto();
		// 開始月・決算月の日付(文字型)作成
		Integer year = null;

		if(GrDate.getNowMonth() < beginning){
			year = Integer.parseInt(GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(),-12),"yyyy"));
		}else{
			year = GrDate.getNowYear();
		}

		Date begin = null;
		try{
			begin = GrDate.strToDate3(year + "/" + beginning + "/1","yyyy/M/d");
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}

		Date end = null;
		try{
			if(beginning <= ending){
				end = GrDate.addDate(GrDate.addMonth(GrDate.strToDate3((year) + "/" + ending + "/1","yyyy/M/d"),1),-1);
			}else{
				end = GrDate.addDate(GrDate.addMonth(GrDate.strToDate3((year + 1) + "/" + ending + "/1","yyyy/M/d"),1),-1);
			}
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}

		if(GrDate.getSysDate().compareTo(end) > 0){
			throw new SRuntimeException("Wapp1908");
		}

		// セット
		dto.setCompanyCd(companyCd);
		dto.setPeriod(period);
		dto.setBeginning(begin);
		dto.setEnding(end);
		dto.setNote("");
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
	 * @author shimajiri;2010/08/05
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

		String day = GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3((year + 1) + "/" + ending  + "/1" ,"yyyy/M/d") ,1),"yyyy/MM/d");
		Date begin = null;
		try{
			begin = GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),0);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}
		// なんかいろいろセット
		dto.setStartPeriod(period);
		dto.setBeginning(begin);
		dto.setEnding(GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),12),-1));
		dto.setUpdUser(haUserId);
		try{
			// 更新処理
			this.accountingYearDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

	}

	/**
	 * 会計期更新
	 * @author shimajiri;2010/08/05
	 * @param companyCd
	 * @param haUserId
	 * @param period
	 * @param ending
	 * @throws ParseException
	 */
	public void updatePeriod(Integer companyCd,String haUserId,Integer ending ,Integer period)throws ParseException{

		if(ending == null|| ending == 0){

			throw new SRuntimeException("Wapp1907");
		}

		// 開始月・決算月の日付(文字型)作成
		Integer beginning = ending + 1;
		Integer year = null;

		if(GrDate.getNowMonth() > beginning){
			year = Integer.parseInt(GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(),+12),"yyyy"));
		}else{
			year = GrDate.getNowYear();
		}

		String day = year + "/" + ending  + "/1";

		AccountingPeriodDto dto = new AccountingPeriodDto();

		// 更新対象データ
		// 現在日付の含まれる期を取得
		dto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.getSysDate());

		// 日付
		Date date = null;
		try{
			date = GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(day,"yyyy/M/d"),1),-1);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}

		if(date.compareTo(dto.getBeginning()) < 0){
			date = GrDate.addMonth(date, 12);
		}else if(date.compareTo(dto.getBeginning()) == 0){
			date = GrDate.addMonth(date, -12);
		}
		// DBの値退避
		Date endDay = dto.getEnding();

		// いろいろセット
		dto.setEnding(date);
		// 備考作成
		if(GrDate.getBetweenMonth(endDay, date) != 0 ){
			Integer betNote = GrDate.getBetweenMonth(dto.getBeginning(), date) + 1;

			if(betNote < 12){
				dto.setNote(betNote + "ヵ月決算。");
			}else{
				dto.setNote(null);
			}

//		}else{
//			dto.setNote(null);
		}
		dto.setUpdUser(haUserId);

		try{
			// 更新
			this.accountingPeriodDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//現在日付以降の期を更新する。
		this.updatePeriodList2(companyCd,haUserId,period,GrDate.addMonth(date, -12),date,dto.getApNo());

		// 更新後、更新当日の入っている会計期がなければinsert
		dto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.getSysDate());
		if(dto==null)	this.insertPeriod2(companyCd, period + 1, beginning, haUserId);

	}

	/**
	 * 会計期更新(リスト)
	 * @author shimajiri;2010/08/05
	 * @param companyCd
	 * @param haUserId
	 * @param period
	 * @throws ParseException
	 */
	public void updatePeriodList(Integer companyCd,String haUserId,Integer period)throws ParseException{

		if(period == null || period == 0 ){

			throw new SRuntimeException("Wapp1907");
		}

		List<AccountingPeriodDto> list = new ArrayList<AccountingPeriodDto>();
		list = this.getPeriodList(companyCd);

		for(int cnt = 0;cnt < list.size();cnt++){

			// 更新対象データ
			AccountingPeriodDto dto = new AccountingPeriodDto();

			dto = list.get(cnt);

			// いろいろセット
			dto.setPeriod(period + cnt);
			dto.setUpdUser(haUserId);

			try{
				// 更新
				this.accountingPeriodDao.update(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}

	/**
	 * 会計期更新(リスト)
	 * @author shimajiri;2010/08/05
	 * @param companyCd
	 * @param haUserId
	 * @param period
	 * @throws ParseException
	 */
	public void updatePeriodList2(Integer companyCd,String haUserId,Integer period ,Date beginning,Date ending,int apNo)throws ParseException{

		if(period == null || period == 0 ){

			throw new SRuntimeException("Wapp1907");
		}

		List<AccountingPeriodDto> list = new ArrayList<AccountingPeriodDto>();
		list = this.accountingPeriodDao.selectByApNoAndCompany(companyCd,apNo);

		for(int cnt = 0;cnt < list.size();cnt++){

			// 更新対象データ
			AccountingPeriodDto dto = new AccountingPeriodDto();

			dto = list.get(cnt);

			// いろいろセット
			dto.setBeginning(GrDate.addDate(GrDate.addMonth(beginning,12 * (cnt+1)),1));
			dto.setEnding(GrDate.addMonth(ending,12 * (cnt+1)));
			dto.setNote(null);
			dto.setUpdUser(haUserId);

			try{
				// 更新
				this.accountingPeriodDao.update(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}
	/**
	 * 会計期登録
	 * @author shimajiri;2010/08/04
	 * @param companyCd
	 * @param period
	 * @param beginning
	 * @param ending
	 * @param haUserId
	 */
	public void insertPeriod2(Integer companyCd,Integer period,Integer beginning,String haUserId)throws ParseException{

		if(period == null || beginning == null || period == 0 || beginning == 0){
			throw new SRuntimeException("Wapp1906");
		}

		AccountingPeriodDto dto = new AccountingPeriodDto();

		String day = GrDate.getNowYear() + "/" + beginning + "/01";

		Date begin = null;
		Date end = null;
		try{
			begin = GrDate.strToDate3(day, "yyyy/M/d");
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}
		try{
			end = GrDate.addDate(GrDate.addMonth(begin, 12),-1);
		}catch(Exception e){
			throw new SRuntimeException("Wapp1909");
		}
		// セット
		dto.setCompanyCd(companyCd);
		dto.setPeriod(period);
		dto.setBeginning(begin);
		dto.setEnding(end);
		dto.setNote(null);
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
	 * 期首(月)取得
	 * @author shimajiri;2010/08/04
	 * @param dto
	 * @return
	 */
	public Integer getBegin(AccountingYearDto dto){
		if(dto == null) return null;

		Date bi = dto.getBeginning();
		Integer begin = Integer.parseInt(bi.toString().split("-")[1]);

		return begin;
	}

	/**
	 * 期末(月)取得
	 * @author shimajiri;2010/08/04
	 * @param dto
	 * @return
	 */
	public Integer getEnd(AccountingYearDto dto){
		if(dto == null) return null;

		Date bi = dto.getEnding();
		Integer begin = Integer.parseInt(bi.toString().split("-")[1]);

		return begin;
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
