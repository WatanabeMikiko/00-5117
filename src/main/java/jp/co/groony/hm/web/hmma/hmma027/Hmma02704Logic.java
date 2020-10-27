/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02704Logic.java,v 1.10 2010/09/01 10:03:53 anzawa Exp $
 * VERSION   : $Revision: 1.10 $
 * DATE      : $Date: 2010/09/01 10:03:53 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesObjectivesDailyDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 日別売上目標合計
 *
 * @author fukuie
 */
public class Hmma02704Logic extends Hmma027Logic {

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 売上目標（月単位）DAO
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;

	/**
	 * 入力済み、続きからを選ばれた場合、入力月の一番新しいデータをセレクト
	 */
	public String selectDaily(Integer companyCd, Integer officeCd){
		return this.salesObjectivesDailyDao.selectToDate(companyCd, officeCd);
	}

	/**
	 * 前月の日別に合計値をもとめたリストを取得
	 */
	public List<ObjectivesDto> selectPrevMonthlySalesObjectives(Integer companyCd,Integer officeCd,Integer year,Integer month,Integer prevYear,Integer prevMonth) throws Exception{

		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));

		//集計月作成（1日）
		Timestamp prevDate = GrDate.dateToTimestamp(GrDate.strToDate3(prevYear+ "/" + prevMonth + "/1" , "yyyy/MM/dd"));


		//月間売上実績取得
		List<ObjectivesDto> objItems = this.objectivesDao.selectSalesObjectivesDay(companyCd, officeCd, date);

		//月間売上実績取得
		List<ObjectivesDto> prevObjItems = this.objectivesDao.selectSalesObjectivesDay(companyCd, officeCd, prevDate);

		//日付インデックス
		int dayObjIndex=0;

		for(ObjectivesDto objDto : objItems){
				if(prevObjItems.size()>dayObjIndex){
					if(!objDto.isHolidayFlg()){

						objItems.get(dayObjIndex).setObjectivesTotal(prevObjItems.get(dayObjIndex).getObjectivesTotal());
					}
				}

				dayObjIndex++;
		}

		return objItems;
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @author fukuie
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd,final Hmma02704Page page) throws ParseException {

		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上目標データ取得
		Timestamp firstDate = this.salesObjectivesDailyDao.selByFast(companyCd,officeCd);

		//最新日付売上目標データ取得
		Timestamp lastDate = this.salesObjectivesDailyDao.selByLast(companyCd,officeCd);

		//初回売上目標データの1日を取得
		int firstYear;
		Integer lastYear=null;
		if( null == firstDate ){
			//目標がない場合現在のデータ
			firstYear = Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));

		}else{
			firstYear = Integer.parseInt(GrDate.timestampToStr( firstDate, "yyyy"));

			lastYear = Integer.parseInt(GrDate.timestampToStr( lastDate, "yyyy"));
		}
		//現月の1日を取得
		int thisYear = Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));

		for( int year = firstYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);

	     }
		if(lastYear != null){
			if(thisYear==lastYear){
	    		FormListDto fldto = new FormListDto(Integer.toString(thisYear+1), Integer.toString(thisYear+1));
	    		formList.add(fldto);
			}else if(lastYear>thisYear){
				for(int y=thisYear;y<=lastYear;y++){
		    		FormListDto fldto = new FormListDto(Integer.toString(y+1), Integer.toString(y+1));
		    		formList.add(fldto);
				}
			}

		}

		return formList;
	}

	/**
	 * 日合計更新
	 *
	 * @param page	Hmma02704Pageクラス
	 * @return	件数
	 */
	public int insSalesObjectivesDaily(final Hmma02704Page page){

		SalesObjectivesDailyDto sodDto = new SalesObjectivesDailyDto();
		int cnt = 0;

		//オフィスコード取得
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		try{
			cnt += this.salesObjectivesDailyDao.deleteDaily(page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate());
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		for(ObjectivesDto objDto :page.objItems){

			if(objDto.getObjectivesTotal()!=null){

				sodDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				sodDto.setOfficeCd(officeCd);
				sodDto.setObjectivesDate(objDto.getOpenDate());
				sodDto.setObjectivesProceeds(objDto.getObjectivesTotal());
				sodDto.setCourseTicketsObjectivesProceeds(objDto.getCourseTicketsObjectivesTotal());

				sodDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				sodDto.setRegDate(GrDate.getSysTimestamp());
				sodDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				sodDto.setTimestamp(GrDate.getSysTimestamp());

				try{
					cnt += this.salesObjectivesDailyDao.insert(sodDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}

			} else if(objDto.getCourseTicketsObjectivesTotal() != null) {
				sodDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				sodDto.setOfficeCd(officeCd);
				sodDto.setObjectivesDate(objDto.getOpenDate());
				sodDto.setObjectivesProceeds(0);
				sodDto.setCourseTicketsObjectivesProceeds(objDto.getCourseTicketsObjectivesTotal());

				sodDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				sodDto.setRegDate(GrDate.getSysTimestamp());
				sodDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				sodDto.setTimestamp(GrDate.getSysTimestamp());

				try{
					cnt += this.salesObjectivesDailyDao.insert(sodDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		if (page.updateSomFlag) {

			//売上目標（月単位）を更新
			SalesObjectivesMonthlyDto somDto =
				salesObjectivesMonthlyDao.selectById(
						page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate());

			if (somDto == null) {
				somDto = new SalesObjectivesMonthlyDto();
				somDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());	//会社コード
				somDto.setOfficeCd(officeCd);									//オフィスコード
				somDto.setObjectivesDate(page.objItems.get(0).getOpenDate());	//日付
				somDto.setObjectivesProceeds(page.totalObjectivesTotal);		//目標金額
				somDto.setRegUser(page.getHansokuUserDto().getHaUserId());		//登録ユーザ
				somDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
				somDto.setUpdUser(page.getHansokuUserDto().getHaUserId());		//更新ユーザ
				somDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付

				try{
					salesObjectivesMonthlyDao.insert(somDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			} else {
				somDto.setObjectivesProceeds(page.totalObjectivesTotal);	//目標金額
				somDto.setUpdUser(page.getHansokuUserDto().getHaUserId());	//更新ユーザ

				try{
					salesObjectivesMonthlyDao.update(somDto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		};

		page.moveAlertFlg = false;

		return cnt;
	}

	/**
	 * 月別売上目標取を日割りして設定する。
	 * @param page
	 * @return
	 */
	public void setDailyObjectives(Hmma02704Page page) {

		int holCnt = 0;

		for (ObjectivesDto odto : page.objItems) {
			if (odto.isHolidayFlg()) {
				holCnt++;
			}
		}

		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		SalesObjectivesMonthlyDto somDto =
			salesObjectivesMonthlyDao.selectById(
					page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate());

		//月別売上目標が設定されていない場合は処理を抜ける
		if (somDto == null) return;

		//月の売上目標
		page.totalObjectivesTotal = somDto.getObjectivesProceeds();

		//月の売上目標の日割り
		Integer objProcDai = page.totalObjectivesTotal / (page.objItems.size() - holCnt);

		//月の売上目標の日割りの余り
		Integer objProcDaiOvr = page.totalObjectivesTotal - (objProcDai * (page.objItems.size() - holCnt));

		//日別売上目標を設定する。
		for (ObjectivesDto odto : page.objItems) {
			if (!odto.isHolidayFlg()) {
				odto.setObjectivesTotal(objProcDai);
			}
		}

		//月の売上目標の日割りの余りを最終日に足す
		for (int i = page.objItems.size()-1; i >= 0; i--) {
			ObjectivesDto odto = page.objItems.get(i);
			if (!odto.isHolidayFlg()) {
				odto.setObjectivesTotal(odto.getObjectivesTotal() + objProcDaiOvr);
				break;
			}
		}
		page.moveAlertFlg = true;
	}
}
