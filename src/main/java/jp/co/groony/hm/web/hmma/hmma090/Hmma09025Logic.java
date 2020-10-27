/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 休日 ロジック
 */
public class Hmma09025Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 売上テーブルDao
	 */
	public SalesDao salesDao;

	/**
	 * 休日をselect
	 * @author shimajiri
	 * @param companyCd
	 * @param page
	 * @return
	 */
	public List<HolidayDto> selectHol(Integer companyCd ,String year,Integer officeCd){

		return this.holidayDao.selectHolidayListByYear(companyCd, year,officeCd);
	}

	/**
	 * 休日をselect
	 * @author shimajiri
	 * @param companyCd
	 * @return
	 */
	public List<HolidayDto> selectAllHol(Integer companyCd ,Integer officeCd){

		return this.holidayDao.selectAllHolidayList(companyCd, officeCd);
	}

	/**
	 * 曜日による日付の検索・更新
	 * @param weekFlg
	 * @param weekCd
	 * @param page
	 * @return
	 */
	public HolidayDto nextWeekDay(boolean weekFlg ,String weekCd,Integer companyCd,String haUserId,Integer office,List<HolidayDto> list,
			boolean teikyuFirstFlg, boolean teikyuSecondFlg, boolean teikyuThirdFlg, boolean teikyuFourthFlg, boolean teikyuFifthFlg){

		Timestamp day = GrDate.rdownTimestamp(this.date(weekCd),"HOUR");
		//休日の有無チェック
		HolidayDto holi =  new HolidayDto();
		try{
			holi = this.holidayDao.selectByIdToOfficeCd(companyCd, GrDate.timestampToStr(day,"yyyy/MM/dd"),office);
		}catch(NullPointerException e){
		}

		if(list != null && null != holi){
			for(HolidayDto dto:list){
				if(dto.getHolHoliday().equals(holi.getHolHoliday())){
					return null;
				}
			}
		}

		//定休日の判定を行う
		boolean teikyuFlg;
		if(weekFlg){
			//毎週の場合は定休日とする
			teikyuFlg = true;
		}else if(teikyuFirstFlg || teikyuSecondFlg || teikyuThirdFlg || teikyuFourthFlg || teikyuFifthFlg){
			//特定曜日のいずれかが指定されていれば、特定曜日の判定を行う
			teikyuFlg = GrDate.isSpecificWeek(day, teikyuFirstFlg, teikyuSecondFlg, teikyuThirdFlg, teikyuFourthFlg, teikyuFifthFlg);
		}else{
			//毎週、特定曜日のいずれも設定していない場合は、定休日ではない
			teikyuFlg = false;
		}

		if( teikyuFlg ){
			if( null == holi ){
				//休日未登録の為新規登録
				holi =  new HolidayDto();
				holi.setCompanyCd(companyCd);
				holi.setHolHoliday(day);
				holi.setOfficeCd(office);
				holi.setSysInfo(
						haUserId, GrDate.getSysTimestamp(), haUserId, GrDate.getSysTimestamp());
				holi.setAutoRegFlg(teikyuFlg);
				try{
					this.holidayDao.insert(holi);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else if(holi.isCancelFlg() == true){
				// 休日未登録の為新規登録
				holi.setAutoRegFlg(teikyuFlg);
				holi.setCancelFlg(false);
				try{
					this.holidayDao.update(holi);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}else{
			if( null != holi && holi.isAutoRegFlg() ){
				//定休日チェックがfalseでオート登録された休日の場合削除
				holi.setCancelFlg(true);
				try{
					this.holidayDao.update(holi);
				}catch(NotSingleRowUpdatedRuntimeException e){
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return null;
	}

	/**
	 * 休日更新
	 * @param page	ページ
	 */
	public void updateToHoliday(Hmma09025Page page){
		/**
		 * 休日
		 */
		/*----------------*/
		/*-休日の削除    -*/
		/*----------------*/
		// キャンセルに変更
		if(page.delHolidayList != null){
			try{
				for(HolidayDto dto : page.delHolidayList){
					dto.setCancelFlg(true);
					this.holidayDao.update(dto);
				}
			}catch(NotSingleRowUpdatedRuntimeException e){
				throw new SRuntimeException("Wapp0001");
			}
		}
		
		/*--------------*/
		/*-休日の更新  -*/
		/*--------------*/
		if(page.holHolidayItems != null){
			
			for(HolidayDto hldDto:page.holHolidayItems){
				
				boolean insertFlg = true;
				// 休日が登録されていないかチェック
				if(page.holidayList != null){
					
					for(HolidayDto holidayDto : page.holidayList){
						if( hldDto.getHolHoliday().equals(holidayDto.getHolHoliday()) ){
							insertFlg = false;
							// update
							if(holidayDto.isCancelFlg()){
								// キャンセルフラグをtrue
								holidayDto.setAutoRegFlg(false);
								holidayDto.setCancelFlg(false);
								try{
									// 休日復活
									this.holidayDao.update(holidayDto);
									break;
								}catch(NotSingleRowUpdatedRuntimeException e){
									// 排他エラー
									throw new SRuntimeException("Wapp0001");
								}
								
							}
							continue;
						}
					}
					
				}
				if(insertFlg){
					hldDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					hldDto.setOfficeCd(page.selectOffice);
					hldDto.setSysInfo(
							page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
					// 定休日フラグセット
					hldDto.setAutoRegFlg(hldDto.isAutoRegFlg());
					//休日挿入
					try{
						this.holidayDao.insert(hldDto);
					}catch(NotSingleRowUpdatedRuntimeException e){
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
					continue;
				}
			}
		}
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();
		Integer office = page.selectOffice;

		// 定休日判断
		List<ChangeDateTimeDto> list = new ArrayList<ChangeDateTimeDto>();
		list = selectCdtList(page.getHansokuUserDto().getCompanyCd(), page.selectOffice);
		for(ChangeDateTimeDto dto:list){
			try {
				if (HmConst.WEEK_MONDAY.equals(dto.getCdtWeekCd())) {
					//月曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_MONDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				} else if (HmConst.WEEK_TUESDAY.equals(dto.getCdtWeekCd())) {
					//火曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_TUESDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				} else if (HmConst.WEEK_WEDNESDAY.equals(dto.getCdtWeekCd())) {
					//水曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_WEDNESDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				} else if (HmConst.WEEK_THURSDAY.equals(dto.getCdtWeekCd())) {
					//木曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_THURSDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				} else if (HmConst.WEEK_FRIDAY.equals(dto.getCdtWeekCd())) {
					//金曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_FRIDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				} else if (HmConst.WEEK_SATURDAY.equals(dto.getCdtWeekCd())) {
					//土曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_SATURDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				} else if (HmConst.WEEK_SUNDAY.equals(dto.getCdtWeekCd())) {
					//日曜日
					this.nextWeekDay(dto.getTeikyuFlg(),HmConst.WEEK_SUNDAY,companyCd,haUserId,office,page.delHolidayList,
							dto.isTeikyuFirstFlg(), dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(), dto.isTeikyuFifthFlg());
				}
			} catch (Exception e) {
				continue;
			}
		}
				
		//定休日設定
		//次の曜日の日付検索・更新
	}

	/**
	 * ７日後までの休日の検索メソッド
	 * @param weekCd
	 */
	public Timestamp date(String weekCd){
		String weekNumber = GrDate.getDayOfWeekNumber(GrDate.getSysTimestamp());
		int weekNumberInt = Integer.parseInt(weekNumber);
		int weekCdInt = Integer.parseInt(weekCd);
		//曜日間の日数を求めて日付検索
		if(weekCdInt == weekNumberInt){
			return  GrDate.addDate(GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR"), 7);
		}else if(weekNumberInt < weekCdInt){
			return GrDate.addDate(GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR"), weekCdInt - weekNumberInt);
		}else {
			return GrDate.addDate(GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR"), 7 - (weekNumberInt - weekCdInt));
		}
	}


	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd,final Integer officeCd){

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
		HolidayDto holDto = this.holidayDao.selByFast(companyCd,officeCd);
		//初回売上データの1日を取得
		int fastYear;
		if( null == holDto ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( holDto.getHolHoliday(), "yyyy"));
		}

		HolidayDto holDto2 = this.holidayDao.selByEnd(companyCd,officeCd);
		//現月の1日を取得
		int thisYear =0;
		try{
			thisYear= Integer.parseInt(GrDate.timestampToStr( holDto2.getHolHoliday(), "yyyy"));
		}catch(Exception e){
			thisYear = Integer.parseInt(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		}


		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
			final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * オフィスコードを条件に営業時間テーブルからレコードの取得
	 * @author kakuta
	 * @param companyCd ：会社コード(必須）
	 * @param officeCd	：オフィスコード(必須）
	 * @return 営業時間レコードのリスト
	 */
	public List<ChangeDateTimeDto> selectCdtList(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * 指定日の売上があるかチェックする
	 * true :売上が有る
	 * false:売上が無い
	 * @author shimajiri;2010/12/09改修
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	public boolean isSalesOpenDateCheck(Integer companyCd,Integer officeCd,Timestamp openDate)throws ParseException{
		Integer salCnt = this.salesDao.selectHolidaySales(companyCd,GrDate.timestampToDate(openDate),officeCd,isDbVerUnder9());
		return !salCnt.equals(0);
	}

	/**
	 * リスト内に選択年が存在するかチェック
	 * @return
	 */
	public boolean isInFormYear(String year ,List<FormListDto> list){
		boolean res = true;
		for(FormListDto dto:list){
			// ある
			if(dto.getValue().equals(year) == true){
				res = false;
				break;
			}
		}
		return res;
	}

	/**
	 * 
	 * @param delList
	 * @param holiday
	 * @return
	 */
	public List<HolidayDto> deleteList(List<HolidayDto> delList ,Timestamp holiday){
		if(delList == null){
			return null;
		}
		if(holiday == null){
			return null;
		}
		List<HolidayDto> list = new ArrayList<HolidayDto>();
		for(HolidayDto dto :delList){
			if(!dto.getHolHoliday().equals(holiday)){
				
				list.add(dto);
			}
		}
		
		return list;
	}

	/**
	 * POS管理を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public PosSystemManageDto getPosSystemManage(Integer companyCd, Integer officeCd){
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

	/**
	 * 休日設定期間 更新
	 * @param companyCd
	 * @param officeCd
	 * @param psmAvailableReserveTerm
	 */
	public void updatePsmAvailableReserveTerm( final Integer companyCd, final Integer officeCd, final String haUserId, final String psmAvailableReserveTerm ) {
		
		PosSystemManageDto posSystemManageDto = this.posSystemManageDao.selectById2( companyCd, officeCd );
		
		posSystemManageDto.setPsmAvailableReserveTerm( Integer.valueOf( psmAvailableReserveTerm ) );
		posSystemManageDto.setUpdUser( haUserId );
		
		this.posSystemManageDao.update( posSystemManageDto );
	}
}
