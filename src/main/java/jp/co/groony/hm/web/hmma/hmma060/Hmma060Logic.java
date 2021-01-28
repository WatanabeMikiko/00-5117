/*
 *
 */
package jp.co.groony.hm.web.hmma.hmma060;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserAttendanceByDayDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.SalesExpDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;

/**
 * 勤怠管理の機能階層スーパークラス
 * @author m.kayahara
 *
 */
public class Hmma060Logic extends HmmaLogic {


	/**
	 * 売上テーブル拡張DAO
	 */
	public SalesExpDao salesExpDao;
	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 販促ユーザ勤怠管理DAO
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

	/**
	 *
	 */
	public HaUserAttendanceByDayDao haUserAttendanceByDayDao;

	/**
	 * 販促ユーザが存在するかチェックする
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public boolean isHansokuUserExist( Integer companyCd, String haUserId ) {
		HansokuUserDto dto = hansokuUserDao.selectById(companyCd, haUserId);
		if( null !=  dto ) {
			return true;
		}
		return false;
	}

	/**
	 * 販促ユーザを取得する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @return
	 * @throws Exception
	 */
	public HansokuUserDto selectHansokuUserDto( Integer companyCd, String haUserId , int year , int month ) throws Exception {
		HansokuUserDto dto = hansokuUserDao.selectById(companyCd, haUserId);
		if( null !=  dto ) {
			return dto;
		}

		// ユーザが削除されている場合、指定月の１日から末日の最新の販促ユーザDTOを取得する。
		Timestamp startTime  = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd") );
		Timestamp endTime = GrDate.endMonth(startTime);
		dto = hansokuUserDao.selectByPeriodLatestUser(companyCd, haUserId, startTime , endTime );
		return dto;
	}

	/**
	 * 日別に合計値をもとめたリストを取得
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param year		年
	 * @param month		月
	 */
	public List<HaUserAttendanceDto> selectDailyUserAttendanceDto(
			Integer companyCd, String haUserId ,Integer year, Integer month) throws Exception{

		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));

		//月間売上実績取得
		List<HaUserAttendanceDto> objItems = this.haUserAttendanceDao.selectHaUserAttendanceDay(companyCd, haUserId , date);

		return objItems;
	}


	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd) throws ParseException {

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
		Timestamp salesDate = this.salesExpDao.selectBySalSalesDateFirst(companyCd);
		//初回売上データの1日を取得
		int fastYear;
		if( null == salesDate ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( salesDate, HmConst.FORMAT_YYYY));
		}
		//現月の1日を取得
		int thisYear = Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));

		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);

	     }
		return formList;
	}

	/**
	 * 日別に合計値をもとめたリストを取得
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param year		年
	 * @param month		月
	 */
	public List<HaUserAttendanceByDayDto> selectDailyHaUserAttendanceDto(
			Integer companyCd, String haUserId ,Integer year, Integer month) throws Exception{

		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));

		//月間売上実績取得
		List<HaUserAttendanceByDayDto> objItems = this.haUserAttendanceByDayDao.selectDailyAttendance(companyCd, haUserId , date);

		return objItems;
	}
}
