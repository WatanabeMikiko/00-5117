/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02706Logic.java,v 1.11 2010/09/06 08:53:07 anzawa Exp $
 * VERSION   : $Revision: 1.11 $
 * DATE      : $Date: 2010/09/06 08:53:07 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesObjectivesDailyDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyStaffDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 日別売上目標合計
 * @author fukuie
 *
 */
public class Hmma02706Logic extends Hmma027Logic {

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/

	/**
	 * 入力月の一番新しいデータをセレクト
	 */
	public String selectMonthlyDate(Integer companyCd, Integer officeCd){
		return this.salesObjectivesMonthlyDao.selectToDate(companyCd, officeCd);
	}

	/**
	 * 当年目標合計取得
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param period	期間（yyyyMM-yyyyMM）
	 */
	public Integer selectMonthTotalSalesObjectives(
			Integer companyCd, Integer officeCd, String period) throws Exception{

		String[] v = period.split("-");
		Date beginning = GrDate.strToDate3(v[0] + "01", "yyyyMMdd");
		Date ending = GrDate.strToDate3(v[1] + "01", "yyyyMMdd");

		//年の売上目標取得
		Integer yearProceeds =
			this.objectivesDao.selectSalesObjectivesYear(companyCd, officeCd, beginning, ending);

		return yearProceeds;
	}
	
	/**
	 * 当年目標合計取得(担当者別)
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param haUserID	施術担当者ID
	 * @param period	期間（yyyyMM-yyyyMM）
	 */
	public Integer selectMonthTotalSalesObjectivesHaUser(
			Integer companyCd, Integer officeCd, String haUserID ,String period) throws Exception{

		String[] v = period.split("-");
		Date beginning = GrDate.strToDate3(v[0] + "01", "yyyyMMdd");
		Date ending = GrDate.strToDate3(v[1] + "01", "yyyyMMdd");

		//年の売上目標取得
		Integer yearProceeds =
			this.objectivesDao.selectSalesObjectivesYearHaUser(companyCd, officeCd, haUserID, beginning, ending);

		return yearProceeds;
	}

	/**
	 * 年別の月単位で目標値取得
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param period	期間（yyyyMM-yyyyMM）
	 */
	public List<ObjectivesDto> selectYearSalesObjectives(
			Integer companyCd, Integer officeCd, String period) throws Exception{

		String[] v = period.split("-");
		Date beginning = GrDate.strToDate3(v[0] + "01", "yyyyMMdd");
		Date ending = GrDate.strToDate3(v[1] + "01", "yyyyMMdd");

		Integer years = this.differenceMonth(ending, beginning);

		//月間売上実績取得
		List<ObjectivesDto> objItems =
			this.objectivesDao.selectYearMonthObjectives(companyCd, officeCd, beginning, years);

		return objItems;
	}
	
	/**
	 * 年別の月単位で目標値取得(担当別)
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * 
	 */
	public List<SalesObjectivesMonthlyStaffDto> selectYearSalesObjectivesHaUser(
			Integer companyCd, Integer officeCd, Timestamp date) throws Exception{


		//月間売上実績取得
		List<SalesObjectivesMonthlyStaffDto> sObjItems =
			this.salesObjectivesMonthlyStaffDao.selectByObjectivesDate(companyCd, officeCd, date);

		return sObjItems;
	}

	/**
	 * 2つの日付の月数の差を求めます。
	 * java.util.Date 型の日付 date1 - date2 が何ヵ月かを整数で返します。
	 * ※端数の日数は無視します。
	 *
	 * @param date1    日付1
	 * @param date2    日付2
	 * @return 2つの日付の月数の差
	 */
	public int differenceMonth(Date date1, Date date2) {
	    Calendar cal1 = Calendar.getInstance();
	    cal1.setTime(date1);
	    cal1.set(Calendar.DATE, 1);
	    Calendar cal2 = Calendar.getInstance();
	    cal2.setTime(date2);
	    cal2.set(Calendar.DATE, 1);
	    int count = 0;
	    if (cal1.before(cal2)) {
	        while (cal1.before(cal2)) {
	            cal1.add(Calendar.MONTH, 1);
	            count--;
	        }
	    } else {
	        count--;
	        while (!cal1.before(cal2)) {
	            cal1.add(Calendar.MONTH, -1);
	            count++;
	        }
	    }
	    return count;
	}

	/**
	 * 前期分を今期分に設定する。
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @param period		今期（yyyyMMdd-yyyyMMdd）
	 * @param prevPeriod	前期（yyyyMMdd-yyyyMMdd）
	 * @return 	前期分を設定した今期リスト
	 */
	public List<ObjectivesDto> selectPrevYearSalesObjectives(
			Integer companyCd, Integer officeCd, String period, String prevPeriod) throws Exception{

		String[] arrPeriod = period.split("-");
		Date beginning = GrDate.strToDate3(arrPeriod[0] + "01", "yyyyMMdd");
		Date ending = GrDate.strToDate3(arrPeriod[1] + "01", "yyyyMMdd");
		Integer years = this.differenceMonth(ending, beginning);

		//月間売上実績取得
		List<ObjectivesDto> objItems =
			this.objectivesDao.selectYearMonthObjectives(companyCd, officeCd, beginning, years);

		String[] arrPrevPeriod = prevPeriod.split("-");
		Date prevBeginning = GrDate.strToDate3(arrPrevPeriod[0] + "01", "yyyyMMdd");
		Date prevEnding = GrDate.strToDate3(arrPrevPeriod[1] + "01", "yyyyMMdd");
		Integer prevYears = this.differenceMonth(prevEnding, prevBeginning);

		//月間売上実績取得
		List<ObjectivesDto> prevObjItems =
			this.objectivesDao.selectYearMonthObjectives(companyCd, officeCd, prevBeginning, prevYears);

		Calendar calObj = Calendar.getInstance();
		Calendar calPrevObj = Calendar.getInstance();

		for (ObjectivesDto oDto : objItems) {
			for (ObjectivesDto poDto : prevObjItems) {

				calObj.setTime(oDto.getOpenDate());
				calPrevObj.setTime(poDto.getOpenDate());

				if (calObj.get(Calendar.MONTH) == calPrevObj.get(Calendar.MONTH))
					oDto.setObjectivesTotal(poDto.getObjectivesTotal());
			}
		}

		return objItems;
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @param companyCd	会社コード(必須）
	 * @param page		Hmma02706Pageクラス
	 * @param lastDate	リストの最後の日付
	 * @return フォーム用リスト
	 * @author fukuie
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd, final Hmma02706Page page, Timestamp lastDate) throws ParseException {

		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//最新日付売上目標データ取得
		if (lastDate == null) {
			lastDate = this.salesObjectivesMonthlyDao.selByLast(companyCd,officeCd);
		}

		List<AccountingPeriodDto> apList = this.getApDto(companyCd, GrDate.timestampToDate(lastDate));

		for (AccountingPeriodDto apDto : apList) {
			String l =
				apDto.getPeriod().toString() + "期（" +
				GrDate.dateToStr(apDto.getBeginning(), "yyyy年MM月") + "～" +
				GrDate.dateToStr(apDto.getEnding(), "yyyy年MM月") + ")";
			String v =
				GrDate.dateToStr(apDto.getBeginning(), "yyyyMM") + "-" +
				GrDate.dateToStr(apDto.getEnding(), "yyyyMM");

			FormListDto fldto = new FormListDto( l, v);
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 月別目標更新処理
	 * @param page Hmma02706Pageクラス
	 * @return 件数
	 * @throws Exception
	 */
	public int insSalesObjectivesMonthly(final Hmma02706Page page) throws Exception{

		int cnt = 0;

		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		List<SalesObjectivesMonthlyDto> somList =
			this.salesObjectivesMonthlyDao.selectByObjectivesDateYear(
				page.getHansokuUserDto().getCompanyCd(),
				officeCd,
				page.objItems.get(0).getOpenDate());

		for(ObjectivesDto objDto :page.objItems){

			boolean matchFlag = false;	//一致フラグ

			for(SalesObjectivesMonthlyDto somDto :somList){
				if (somDto.getObjectivesDate().equals(objDto.getOpenDate())) {
					matchFlag = true;
					if (objDto.getObjectivesTotal() == null) {
						//削除
						try{
							this.salesObjectivesMonthlyDao.delete(somDto);
							//売上目標（月単位）を削除したときに売上目標（日単位）の該当月も削除する。
							this.salesObjectivesDailyDao.deleteDaily(
									somDto.getCompanyCd(), somDto.getOfficeCd(), somDto.getObjectivesDate());
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}
					} else if (!somDto.getObjectivesProceeds().equals(objDto.getObjectivesTotal())) {

						somDto.setObjectivesProceeds(objDto.getObjectivesTotal());	//目標金額
						somDto.setUpdUser(page.getHansokuUserDto().getHaUserId());	//更新ユーザ

						//更新
						try{
							cnt += this.salesObjectivesMonthlyDao.update(somDto);
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}

						//月単位目標金額を均等分配して日単位目標金額に設定する。（端数は最終日に加算）
						this.insSalesObjectivesDaily(somDto);
					}
					break;
				}
			}

			//新規で目標金額がない場合はレコードを追加しない
			if (objDto.getObjectivesTotal() == null) continue;

			//新規追加
			if (!matchFlag) {

				SalesObjectivesMonthlyDto somDto = new SalesObjectivesMonthlyDto();

				somDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());	//会社コード
				somDto.setOfficeCd(officeCd);									//オフィスコード
				somDto.setObjectivesDate(objDto.getOpenDate());					//日付
				somDto.setObjectivesProceeds(objDto.getObjectivesTotal());		//目標金額

				somDto.setRegUser(page.getHansokuUserDto().getHaUserId());		//登録ユーザ
				somDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
				somDto.setUpdUser(page.getHansokuUserDto().getHaUserId());		//更新ユーザ
				somDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付

				try{
					cnt += this.salesObjectivesMonthlyDao.insert(somDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}

				//月単位目標金額を均等分配して日単位目標金額に設定する。（端数は最終日に加算）
				this.insSalesObjectivesDaily(somDto);
			}
		}

		page.moveAlertFlg = false;

		return cnt;
	}
	
	/**
	 * 月別目標更新処理(担当者別)
	 * @param page Hmma02706Pageクラス
	 * @return 件数
	 * @throws Exception
	 */
	public void insSalesObjectivesMonthlyHaUser(final Hmma02706Page page) throws Exception{


		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		
		for(ObjectivesDto objDto :page.objItems){
	
			//DBの登録データ取得
			List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffDtoList = salesObjectivesMonthlyStaffDao.selectByObjectivesDate
					(page.getHansokuUserDto().getCompanyCd(), officeCd, objDto.getOpenDate());

			//入力データを取得
			List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffDtoList2 = objDto.getSalesObjectivesMonthlyStaffItems();
	
			for(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto2 : salesObjectivesMonthlyStaffDtoList2){
				int updFlg = 0;
				
				for(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto : salesObjectivesMonthlyStaffDtoList){
					if(salesObjectivesMonthlyStaffDto2.getHaUserId().equals(salesObjectivesMonthlyStaffDto.getHaUserId())){
						if(!compareInteger(salesObjectivesMonthlyStaffDto2.getObjectivesProceeds(),salesObjectivesMonthlyStaffDto.getObjectivesProceeds())){
							if(salesObjectivesMonthlyStaffDto2.getObjectivesProceeds() == null){
								try{
									//削除
									salesObjectivesMonthlyStaffDao.delete(salesObjectivesMonthlyStaffDto);
								}catch(NotSingleRowUpdatedRuntimeException e){
									// 排他エラー
									throw new SRuntimeException("Wapp0001");
								}
								
							} else {
								try{
									//更新
									salesObjectivesMonthlyStaffDao.update(salesObjectivesMonthlyStaffDto2);
								}catch(NotSingleRowUpdatedRuntimeException e){
									// 排他エラー
									throw new SRuntimeException("Wapp0001");
								}
							}							
							updFlg = 1;
						} else {
							updFlg = 2;
						}
											
					}
				}
					
					
				if(updFlg == 0){
					if(salesObjectivesMonthlyStaffDto2.getObjectivesProceeds() == null)continue;
					
					//新規追加
					SalesObjectivesMonthlyStaffDto somsDto = new SalesObjectivesMonthlyStaffDto();

					somsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());	//会社コード
					somsDto.setOfficeCd(officeCd);									//オフィスコード
					somsDto.setHaUserId(salesObjectivesMonthlyStaffDto2.getHaUserId());
					somsDto.setObjectivesDate(objDto.getOpenDate());					//日付
					somsDto.setObjectivesProceeds(salesObjectivesMonthlyStaffDto2.getObjectivesProceeds());		//目標金額

					somsDto.setRegUser(page.getHansokuUserDto().getHaUserId());		//登録ユーザ
					somsDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
					somsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());		//更新ユーザ
					somsDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付
					
					try{
						salesObjectivesMonthlyStaffDao.insert(somsDto);
					}catch(NotSingleRowUpdatedRuntimeException e){
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
					
				}

			}
		}
	}
	

	/**
	 * 月単位目標金額を均等分配して日単位目標金額に設定する。（端数は最終日に加算）
	 *
	 * @param somDto 売上目標（月単位）DTO
	 * @throws Exception
	 */
	private void insSalesObjectivesDaily(SalesObjectivesMonthlyDto somDto) throws Exception {

		Calendar cal = Calendar.getInstance();
		cal.setTime(somDto.getObjectivesDate());

		//日別売上目標取得
		List<ObjectivesDto> dailyObjectivesList =
			this.selectDailyObjectives(
					somDto.getCompanyCd(), somDto.getOfficeCd(),
					cal.get(Calendar.YEAR), cal.get(Calendar.MONTH)+1);

		int holCnt = 0;

		for (ObjectivesDto odto : dailyObjectivesList) {
			if (odto.isHolidayFlg()) {
				//休日に目標が設定されていた場合、目標金額をNULLにする。
				if (odto.getObjectivesTotal() != null) {
					odto.setObjectivesTotal(null);
				}
				holCnt++;
			}
		}

		//月の売上目標の日割り
		Integer objProcDai = somDto.getObjectivesProceeds() / (dailyObjectivesList.size() - holCnt);

		//月の売上目標の日割りの余り
		Integer objProcDaiOvr = somDto.getObjectivesProceeds() - (objProcDai * (dailyObjectivesList.size() - holCnt));

		//日別売上目標を設定する。
		for (ObjectivesDto odto : dailyObjectivesList) {
			if (!odto.isHolidayFlg()) {
				odto.setObjectivesTotal(objProcDai);
			}
		}

		//月の売上目標の日割りの余りを最終日に足す
		for (int i = dailyObjectivesList.size()-1; i >= 0; i--) {
			ObjectivesDto odto = dailyObjectivesList.get(i);
			if (!odto.isHolidayFlg()) {
				odto.setObjectivesTotal(odto.getObjectivesTotal() + objProcDaiOvr);
				break;
			}
		}

		try{
			this.salesObjectivesDailyDao.deleteDaily(
					somDto.getCompanyCd(), somDto.getOfficeCd(),
					somDto.getObjectivesDate());
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}


		SalesObjectivesDailyDto sodDto = new SalesObjectivesDailyDto();

		for(ObjectivesDto objDto :dailyObjectivesList){

			if(objDto.getObjectivesTotal()!=null){

				sodDto.setCompanyCd(somDto.getCompanyCd());					//会社コード
				sodDto.setOfficeCd(somDto.getOfficeCd());					//オフィスコード
				sodDto.setObjectivesDate(objDto.getOpenDate());				//日付
				sodDto.setObjectivesProceeds(objDto.getObjectivesTotal());	//目標金額
				if(objDto.getCourseTicketsObjectivesTotal() != null){
					sodDto.setCourseTicketsObjectivesProceeds(objDto.getCourseTicketsObjectivesTotal());	//回数券目標金額
				} else {
					sodDto.setCourseTicketsObjectivesProceeds(null);	//回数券目標金額
				}

				sodDto.setRegUser(somDto.getUpdUser());						//登録ユーザ
				sodDto.setRegDate(GrDate.getSysTimestamp());				//登録日付
				sodDto.setUpdUser(somDto.getUpdUser());						//更新ユーザ
				sodDto.setTimestamp(GrDate.getSysTimestamp());				//更新日付
				try{
					this.salesObjectivesDailyDao.insert(sodDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}

			}
		}
	}

	/**
	 * 期リストの期間に引数の年月が当てはまる行のバリューを返す。
	 * @param periodList	期リスト
	 * @param yearMonth		年月（yyyyMM）
	 * @return 期リストのバリュー
	 */
	public String selectPeriod(List<FormListDto> periodList, String yearMonth){

		if (yearMonth == null) return null;

		Integer ym = Integer.parseInt(yearMonth);

		for (FormListDto flDto : periodList) {

			String[] v = flDto.getValue().split("-");
			Integer beginning = Integer.parseInt(v[0]);
			Integer ending = Integer.parseInt(v[1]);

			if (beginning <= ym &&  ending >= ym ) return flDto.getValue();

		}

		return null;
	}
	
	private boolean compareInteger( final Integer a, final Integer b ) {

		if( a == null && b == null ) {
			return true;
		} else if( a != null && a.equals( b ) == true ) {
			return true;
		} else if( b != null && b.equals( a ) == true ) {
			return true;
		}

		return false;
	}
}
