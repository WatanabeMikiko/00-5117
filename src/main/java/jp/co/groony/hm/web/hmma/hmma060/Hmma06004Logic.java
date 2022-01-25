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

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.HaUserAttendanceAggregateDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserAttendanceAggregateDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HaUserAttendanceLogic;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma06004Logic extends Hmma060Logic {

	/**
	 * 勤怠管理TBL DAO
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 販促ユーザ勤怠管理集計DAO
	 */
	public HaUserAttendanceAggregateDao haUserAttendanceAggregateDao;

	/**
	 * ダイナミックタスク情報DAO
	 */
	public DynamicTaskDao dynamicTaskDao;

	/**
	 * 勤怠管理集計タスクID
	 */
	public static final String DTASK_HMMA06004_ID = "hmma06004";

	/**
	 * 勤怠管理集計タスク備考
	 */
	public static final String DTASK_HMMA06004_NOTE = "勤怠管理集計タスク";

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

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
	public List<HaUserAttendanceAggregateDto> getHaUserAttendanceDtoList(Integer companyCd, Integer year,Integer month, Integer tenpoGroupNo,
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

		String strMonth = month < 10 ? "0" + month : "" + month ;

		List<HaUserAttendanceAggregateDto> haUserAggregateList = this.haUserAttendanceAggregateDao.selectAggregateOfAllUsers(companyCd,
				year+strMonth,tenpoGroupNo,startDate,endDate,(dispCntFrom-1),
				(dispCntTo-dispCntFrom+1));

		for(HaUserAttendanceAggregateDto aggregateDto : haUserAggregateList) {

			aggregateDto.setDeemedOvertimeHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getDeemedOvertimeHours()));
			aggregateDto.setDeemedOvertimeMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getDeemedOvertimeMinutes()));
			aggregateDto.setAttendanceDays(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getAttendanceDays()));
			aggregateDto.setWorkTimeHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getWorkTimeHours()));
			aggregateDto.setWorkTimeMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getWorkTimeMinutes()));
			aggregateDto.setMonthlyDeemedActualWorkHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getMonthlyDeemedActualWorkHours()));
			aggregateDto.setMonthlyDeemedActualWorkMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getMonthlyDeemedActualWorkMinutes()));
			aggregateDto.setActualWorkWithoutDeemedMonthlyHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getActualWorkWithoutDeemedMonthlyHours()));
			aggregateDto.setActualWorkWithoutDeemedMonthlyMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getActualWorkWithoutDeemedMonthlyMinutes()));
			aggregateDto.setOverworkTimeHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getOverworkTimeHours()));
			aggregateDto.setOverworkTimeMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getOverworkTimeMinutes()));
			aggregateDto.setCustomDeemedOvertimeHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getCustomDeemedOvertimeHours()));
			aggregateDto.setCustomDeemedOvertimeMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getCustomDeemedOvertimeMinutes()));
//			aggregateDto.setNoOvertimeWithoutMonthHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getNoOvertimeWithoutMonthHours()));
//			aggregateDto.setNoOvertimeWithoutMonthMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getNoOvertimeWithoutMonthMinutes()));
			aggregateDto.setOtherTimeHours(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getOtherTimeHours()));
			aggregateDto.setOtherTimeMinutes(HaUserAttendanceLogic.getDisplayTime(aggregateDto.getOtherTimeMinutes()));
		}

		return haUserAggregateList;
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
	public void createExportFile(String tmpFolder, final Hmma06004Page page ) throws IOException, ParseException {
		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(page.year+ "/" + page.month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(page.year,page.month-1,1);
		int last = cal.getActualMaximum(Calendar.DATE);
		cal.set(page.year,page.month-1,last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		String strMonth = page.month < 10 ? "0" + page.month : "" + page.month ;

		List<HaUserAttendanceAggregateDto> haUserAttendanceExportItems = this.haUserAttendanceAggregateDao.selectAggregateOfAllUsers(page.getHansokuUserDto().getCompanyCd(),
				page.year + strMonth,page.tenpoGroup,startDate,endDate,null,null);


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

		ttmpLine = new ArrayList<String>(10);	//1行
		ttmpLine.add( "スタッフ名");
		if (page.displayBreakTimeFlg) {
			ttmpLine.add( "みなし残業時間");
		}
		ttmpLine.add( "出勤日数");
		ttmpLine.add( "月間実働時間");
		if (page.displayBreakTimeFlg) {
			ttmpLine.add( "月間みなし無しの実労働");
			ttmpLine.add( "月間みなし込みの実労働");
		}

		ttmpLine.add( "月間残業時間");
		if (page.displayBreakTimeFlg) {
			ttmpLine.add( "月間みなし込みの残業時間");
		}
		ttmpLine.add( "月間折衝・その他時間");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		final String ZERO_TIME = "0:00";
		List<String> tmpLine = null;
		String timeStr = null;
		for( HaUserAttendanceAggregateDto haUserAttendanceDto : haUserAttendanceExportItems ) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>(10);	//1行

			// 1.スタッフ名
			tmpLine.add( haUserAttendanceDto.getHaUserName() ) ;

			if (page.displayBreakTimeFlg) {
				// 2.みなし残業時間
				timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getDeemedOvertimeHours(),haUserAttendanceDto.getDeemedOvertimeMinutes());
				if( GrStr.isBlank(timeStr) )  {
					tmpLine.add(ZERO_TIME);
				} else {
					tmpLine.add(timeStr);
				}
			}

			// 3.出勤日数
			tmpLine.add( "" + (haUserAttendanceDto.getAttendanceDays() == null ? 0 : haUserAttendanceDto.getAttendanceDays()));

			//4.月間実働時間
			timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getWorkTimeHours(),haUserAttendanceDto.getWorkTimeMinutes());
			if( GrStr.isBlank(timeStr) )  {
				tmpLine.add(ZERO_TIME);
			} else {
				tmpLine.add(timeStr);
			}

			if (page.displayBreakTimeFlg) {
				//5.月間みなし無しの実労働
				timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getMonthlyDeemedActualWorkHours(),haUserAttendanceDto.getMonthlyDeemedActualWorkMinutes());
				if( GrStr.isBlank(timeStr) )  {
					tmpLine.add(ZERO_TIME);
				} else {
					tmpLine.add(timeStr);
				}

				//6.月間みなし込みの実労働
				timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getActualWorkWithoutDeemedMonthlyHours(),haUserAttendanceDto.getActualWorkWithoutDeemedMonthlyMinutes());
				if( GrStr.isBlank(timeStr) )  {
					tmpLine.add(ZERO_TIME);
				} else {
					tmpLine.add(timeStr);
				}
			}

			//7.月間残業時間
			timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getOverworkTimeHours(), haUserAttendanceDto.getOverworkTimeMinutes());
			if( GrStr.isBlank(timeStr) )  {
				tmpLine.add(ZERO_TIME);
			} else {
				tmpLine.add(timeStr);
			}

			if (page.displayBreakTimeFlg) {
				//8.月間みなし込みの残業時間
				timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getCustomDeemedOvertimeHours() ,haUserAttendanceDto.getCustomDeemedOvertimeMinutes());
				if( GrStr.isBlank(timeStr) )  {
					tmpLine.add(ZERO_TIME);
				} else {
					tmpLine.add(timeStr);
				}
			}

			// 10.月間残業時間
			timeStr = HaUserAttendanceLogic.convertToTimeStr(haUserAttendanceDto.getOtherTimeHours(), haUserAttendanceDto.getOtherTimeMinutes());
			if( GrStr.isBlank(timeStr) )  {
				tmpLine.add(ZERO_TIME);
			} else {
				tmpLine.add(timeStr);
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

	/**
	 * 勤怠管理集計タスク終了確認
	 *
	 * @param ajaxHaUserAttendanceSummaryDtaskId
	 * @return
	 */
	public boolean isEndSalesDailySummaryDTaskStatus(Integer dTaskId) {

		if(dTaskId == null)return false;

		DynamicTaskDto dTask = this.hmDynamicTaskLogic.selectById(dTaskId);

		if(dTask == null)return false;

		if(HmConst.TK_STS_END.equals(dTask.getDtStatus())){
			return true;
		}else if(HmConst.TK_STS_STOPEND.equals(dTask.getDtStatus())){
			return true;
		}else if(HmConst.TK_STS_ERREND.equals(dTask.getDtStatus())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 勤怠管理集計タスク登録
	 *
	 * @param companyCd
	 * @param year
	 * @param month
	 * @return
	 */
	public Integer registHaUserAttendanceSummaryDtask(Integer companyCd, Integer year, Integer month) {

		String startDate = year.toString() + "-" + month.toString() + "-1";
		String endDate = year.toString() + "-" + month.toString() + "-" + String.valueOf(GrDate.getManthEnd(year, month));

		//勤怠管理集計タスクを取得
		List<DynamicTaskDto> dTaskList = this.dynamicTaskDao.selectByFunctionId(DTASK_HMMA06004_ID);

		//売上集計(パーティショニング)タスクに同じ店舗の同じ営業日が無いか確認する。
		Integer dtaskId = null;
		for(DynamicTaskDto dTask : dTaskList){
			if(GrStr.compareString(companyCd.toString(), dTask.getDtParam1())
					&& GrStr.compareString(startDate, dTask.getDtParam2())
					&& GrStr.compareString(endDate, dTask.getDtParam3()) ){
				//初期状態又は即時起動中のデータがあればそのidを取得する
				if(HmConst.TK_STS_INIT.equals(dTask.getDtStatus())
						|| HmConst.TK_STS_NONDELAY_BOOT.equals(dTask.getDtStatus())){
					dtaskId = dTask.getDtaskId();
				}
			}
		}

		//同じ店舗、同じ営業日のデータがすでにあるので、新たに登録しない
		if(dtaskId != null){
			return dtaskId;
		}

		//POS同期（下り）一時テーブル作成タスクのパラメータ作成
		List<String> dtParamList = new ArrayList<String>();
		//会社コード
		dtParamList.add(companyCd.toString());
		//開始日
		dtParamList.add(startDate);
		//終了日
		dtParamList.add(endDate);
		//即時起動
		return this.hmDynamicTaskLogic.registNonDelayDTask( DTASK_HMMA06004_ID, companyCd,
				DTASK_HMMA06004_NOTE, dtParamList, HmConst.WEB_SYSTEM_USERID);
	}

	/**
	 * 販促ユーザ勤怠管理集計にレコードが存在するか確認
	 * @param companyCd
	 * @param year
	 * @param month
	 * @return ture：0件、false：0件以外
	 */
	public boolean isHaUserAttendanceAggregateCountZero(Integer companyCd, Integer year, Integer month) {

		int cnt = this.haUserAttendanceAggregateDao.selectCount(companyCd,
				GrDate.timestampToStr(GrDate.strToTimestamp(year + "-" + month + "-01", "yyyy-MM-dd"), "yyyyMM"));

		if (cnt == 0) {
			return true;
		}
		return false;
	}

}