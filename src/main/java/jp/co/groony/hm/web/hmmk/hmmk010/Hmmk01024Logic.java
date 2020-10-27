/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.util.GrDate;


/**
 * ご予約 日付と時間帯の選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01024Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

//	/**
//	 * 一番早い営業開始時刻
//	 */
//	public Time fastOpenTime;
//
//	/**
//	 * 一番遅い営業終了時刻(終了時刻が翌日であることを考慮していない)
//	 */
//	public Time lateCloseTime;
//
//	/**
//	 * 翌日営業終了フラグ
//	 */
//	public boolean nextDayCloseFlag = false;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 開始日から予約可能日数分の予約日リストを取得する。
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param st		開始日
	 * @return
	 */
	public List<FormListDto> getReservationDateFormList(Integer companyCd, Integer officeCd, Timestamp reservationDateYM ) {

		// 休日取得
		List<HolidayDto> holidayList = this.holidayDao.selectHolidayListByNowOver(companyCd, officeCd);

		// リストの先頭となる日付
		Timestamp st = this.getFrontDate( reservationDateYM );

		// 該当月の月末取得
		int lastDay = GrDate.monthEndDayByString( GrDate.timestampToStr( reservationDateYM, "yyyy/MM" ) );
		// 予約可能範囲期間
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
		Timestamp limitDate = GrDate.addDate( GrDate.getSysTimestamp(), psmAvailableReserveTerm );
		// リストの最後となる日付
		Timestamp ed = GrDate.strToTimestamp( GrDate.timestampToStr( reservationDateYM, "yyyy/MM/" ) + String.valueOf( lastDay ), "yyyy/MM/dd" );
		if( limitDate.compareTo( ed ) < 0 ) {
			ed = GrDate.addDate( limitDate, -1 );
		} else {
			ed = GrDate.addDate( ed, 1 );
		}

		// 戻り値格納リスト
		List<FormListDto> formListList = new ArrayList<FormListDto>();

		while(st.before(ed)) {

			boolean holidayFlag = false;
			for (HolidayDto holidayDto : holidayList) {
				if(st.equals(holidayDto.getHolHoliday())) {
					holidayFlag = true;
				}
			}

			if (!holidayFlag) {
				String v = GrDate.timestampToStr(st, "yyyy/MM/dd");
				String l = v + "（" + GrDate.getDayOfWeek(st) + "）";
				formListList.add(new FormListDto(l, v));
			}
			st = GrDate.addDate(st, 1);
		}

		return formListList;
	}

	/**
	 * 予約日選択リストの先頭となる日付を取得
	 * @return
	 */
	public Timestamp getFrontDate( final Timestamp reservationDateYM ) {

		Timestamp st = GrDate.rdownTimestamp( reservationDateYM, "HOUR" );
		if( GrDate.timestampToStr( reservationDateYM, "yyyyMM" ).equals( GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMM" ) ) == true ) {
			// 当月の場合は、現在日からリストを開始。
			st = GrDate.rdownTimestamp( GrDate.getSysTimestamp(), "HOUR" );
		}

		return st;
	}

	/***
	 * @return 選択リストの要素設定(時間)
	 */
	public List<FormListDto> getHourFormList() {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		FormListDto dto;

		for(int i=0;i<24;i++)
		{
			String a = String.valueOf(i);
			if(a.length() == 1)
				a = "0" + a;
			dto = new FormListDto(a,a);
			list.add(dto);
		}
		return list;
	}

	/***
	 * @return 選択リストの要素設定(分)
	 */
	public List<FormListDto> getMinFormList() {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		FormListDto dto;
		for(int i=0;i<60;i=i+5)
		{
			String a = String.valueOf(i);
			if(a.length() == 1)
				a = "0" + a;
			dto = new FormListDto(a,a);
			list.add(dto);
		}
		return list;
	}

	/***
	 * @return 希望日
	 * @throws ParseException
	 */
	public Timestamp setPreferredDate(String inputString) throws ParseException {
		Timestamp retTimeStamp = new Timestamp(new SimpleDateFormat("yyyy/MM/dd HH:mm").parse(inputString).getTime());
		return retTimeStamp;
	}

}
