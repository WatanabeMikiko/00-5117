/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma060;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HaUserAttendanceLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 勤怠管理一覧
 * @author y.katou
 *
 */
public class Hmma06000Logic extends Hmma060Logic {

	/**
	 * 勤怠管理TBL DAO
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 当年から前後param[tickets.limit.date.year]の年リスト
	 * @return
	 */
	public List<FormListDto> getSchLimitDateYearList() {

		int limYear = this.hmCommonLogic.getIntegerParam( null, null, "tickets.limit.date.year");
		int currentYear = GrDate.getNowYear();
		List<FormListDto> list = new ArrayList<FormListDto>();

		for (int i = 0; i < limYear; i++) {
			list.add(new FormListDto(String.valueOf(currentYear-limYear+i), String.valueOf(currentYear-limYear+i)));
		}

		list.add(new FormListDto(String.valueOf(currentYear), String.valueOf(currentYear)));

		for (int i = 1; i <= limYear; i++) {
			list.add(new FormListDto(String.valueOf(currentYear+i), String.valueOf(currentYear+i)));
		}

		return list;
	}

	/**
	 * 勤怠管理一覧件数取得
	 * @param year 年
	 * @param month 月
	 * @return
	 * @throws ParseException
	 */
	public int getHaUserAttendanceCnt(Integer companyCd,Integer year,Integer month, Integer tenpoGroupNo) throws ParseException {
		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(year,month-1,1);
		int last = cal.getActualMaximum(Calendar.DATE);
		cal.set(year,month-1,last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		//勤怠管理DAOより指定月のユーザー数を取得
		return this.haUserAttendanceDao.selectHaUserAttendanceMonthCnt(companyCd, startDate, endDate, tenpoGroupNo);

	}

	/**
	 * 勤怠管理一覧取得
	 * @param companyCd 会社コード
	 * @param year 年
	 * @param month 月
	 * @return 勤怠管理一覧情報
	 * @throws ParseException
	 */
	public List<HaUserAttendanceDto> getHaUserAttendanceDtoList(Integer companyCd, Integer year,Integer month, Integer tenpoGroupNo,
			Integer dispCntFrom, Integer dispCntTo, String sortType) throws ParseException {

		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(year,month-1,1);
		int last = cal.getActualMaximum(Calendar.DATE);
		cal.set(year,month-1,last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		//勤怠管理DAOより指定月のユーザー毎の勤怠情報を取得する
		List<HaUserAttendanceDto> haUserAttendanceItems = this.haUserAttendanceDao.selectHaUserAttendanceMonth(companyCd, startDate, endDate, tenpoGroupNo,
															(dispCntFrom-1),
															(dispCntTo-dispCntFrom+1), sortType);
		for (HaUserAttendanceDto dto : haUserAttendanceItems) {

			// 月間実働時間を時間/分へ変換する
			dto.setWorkTimeDisp( HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getWorkTime() ) );
			dto.setWorkTimeHourDisp( HaUserAttendanceLogic.getMinutesToHour(dto.getWorkTime() ) );
			dto.setWorkTimeMinitusDisp( HaUserAttendanceLogic.getMinutes(dto.getWorkTime() ) );

			// 月間残業時間編集（分からhh時mm分に変換）
			dto.setOverworkTimeDisp( HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOvertimeWork() ) );
			dto.setOverworkTimeHourDisp(HaUserAttendanceLogic.getMinutesToHour(dto.getOvertimeWork() ) );
			dto.setOverworkTimeMinitusDisp(HaUserAttendanceLogic.getMinutes(dto.getOvertimeWork() ) );

			// 月間折衝・その他時間編集（分からhh時mm分に変換）
			dto.setOtherTimeDisp( HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOtherTime() ) );
			dto.setOtherTimeHourDisp( HaUserAttendanceLogic.getMinutesToHour(dto.getOtherTime() ) );
			dto.setOtherTimeMinitusDisp(HaUserAttendanceLogic.getMinutes(dto.getOtherTime() ) );
		}
		return haUserAttendanceItems;
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author kakuta
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesTechSellItems エクスポートするデータ
	 * @throws IOException
	 * @throws ParseException
	 */
	public void createExportFile(String tmpFolder, final Hmma06000Page page ) throws IOException, ParseException {
		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(page.year+ "/" + page.month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(page.year,page.month-1,1);
		int last = cal.getActualMaximum(Calendar.DATE);
		cal.set(page.year,page.month-1,last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		// 検索条件に合致する全件を取得する
		final Integer ALL_ITEMS = 9999;
		List<HaUserAttendanceDto> haUserAttendanceExportItems = this.haUserAttendanceDao.selectHaUserAttendanceMonth(
				page.getHansokuUserDto().getCompanyCd(), startDate, endDate, page.tenpoGroup,
				0,
				ALL_ITEMS,null);

		// エクスポートファイルパスの作成
		//ファイル削除(exportdataを利用する)
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String dir = getExportResultDirectoryPath( companyCd ) + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////
		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add( "集計開始日" );
		ttmpLine.add(GrDate.dateToStr(startDate,"yyyy/MM/dd") );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add( "集計終了日" );
		ttmpLine.add(GrDate.dateToStr(endDate,"yyyy/MM/dd") );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add( "スタッフ名" );
		ttmpLine.add( "出勤日数" );
		ttmpLine.add( "月間実働時間" );
		ttmpLine.add( "月間残業時間" );
		ttmpLine.add( "月間折衝・その他時間" );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		final String ZERO_TIME = "0:00";
		List<String> tmpLine = null;
		for( HaUserAttendanceDto haUserAttendanceDto : haUserAttendanceExportItems ) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>();	//1行

			// 1.スタッフ名
			tmpLine.add( haUserAttendanceDto.getHaUserName() ) ;

			// 2.出勤日数
			tmpLine.add( haUserAttendanceDto.getAttendanceDays() );

			// 3.月間実働時間
			String workTimeStr = HaUserAttendanceLogic.convertMinutesToTimeStr(haUserAttendanceDto.getWorkTime());
			if( GrStr.isBlank(workTimeStr) )  {
				tmpLine.add(ZERO_TIME);
			} else {
				tmpLine.add(workTimeStr);
			}

			// 4.月間残業時間
			String overTimeWorkStr = HaUserAttendanceLogic.convertMinutesToTimeStr(haUserAttendanceDto.getOvertimeWork());
			if( GrStr.isBlank( overTimeWorkStr ) ) {
				tmpLine.add(ZERO_TIME);
			} else {
				tmpLine.add(overTimeWorkStr);
			}

			// 5.月間折衝・その他時間
			String otherTimeStr = HaUserAttendanceLogic.convertMinutesToTimeStr(haUserAttendanceDto.getOtherTime() );
			if( GrStr.isBlank(otherTimeStr) ) {
				tmpLine.add(ZERO_TIME);
			} else {
				tmpLine.add( otherTimeStr );
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}
	/**
	 * 勤怠管理情報エクスポート処理結果ディレクトリーパスの取得
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.ATTENDANCE_FOLDER_NAME + File.separator +
			HmConst.HAUSER_EXPORT_FOLDER_NAME;

		return ret;
	}

	/**
	 * 店舗グループか単独店舗か判定する
	 * @param groupTenpoNo
	 * @return
	 */
	public boolean isTenpoGroupCheck(Integer groupTenpoNo) {
		TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(groupTenpoNo);
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())){
			return false;
		}else{
			return true;
		}
	}

}
