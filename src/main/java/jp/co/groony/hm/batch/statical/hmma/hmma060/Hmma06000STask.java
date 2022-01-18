package jp.co.groony.hm.batch.statical.hmma.hmma060;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.HaUserAttendanceAgrregateLogic;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;

/**
 * 販促ユーザ勤怠管理集計バッチ
 *
 * @author kakuta
 *
 */
public class Hmma06000STask extends HmSTask {

	/**
	 *
	 */
	private static Logger clog = Logger.getLogger(Hmma06000STask.class);

	/**
	 * companyCd
	 */
	public Integer companyCd;

	/**
	 * haUserId
	 */
	public String haUserId;

	/**
	 * fromDate
	 */
	public Timestamp fromDate;

	/**
	 * toDate
	 */
	public Timestamp toDate;

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * haUserAttendanceAgrregateLogic
	 */
	public HaUserAttendanceAgrregateLogic haUserAttendanceAgrregateLogic;

	/**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {

		clog.info("[executeTask] Start ");

		try {
			List<CompanyDto> companyDtoList = companyDao.selectAll();
			boolean deemedOvertimeHoursFlag;
			for (CompanyDto companyDto : companyDtoList) {
				this.companyCd = companyDto.getCompanyCd();
				deemedOvertimeHoursFlag = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(
						this.companyCd, null, HmConst.HMMA_DEEMED_OVERTIME_HOURS));
				List<HansokuUserDto> userList = hansokuUserDao.selectUser(this.companyCd);
				for (HansokuUserDto user : userList) {
					this.haUserId = user.getHaUserId();
					Timestamp systs = GrDate.getSysTimestamp();
					systs = GrDate.addDate(systs, -1);				//前日を基準に修正する。
					//初期年取得(現年)
					Integer year = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy"));
					//初期月取得(現月)
					Integer month = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "MM"));

					//集計月作成
					Timestamp startDate = GrDate
							.dateToTimestamp(GrDate.strToDate3(year + "/" + month + "/1", "yyyy/MM/dd"));
					Calendar cal = Calendar.getInstance();
					cal.set(year, month - 1, 1);
					int last = cal.getActualMaximum(Calendar.DATE);
					cal.set(year, month - 1, last);
					Timestamp endDate = new Timestamp(cal.getTimeInMillis());

					this.fromDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
					this.toDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");
					haUserAttendanceAgrregateLogic.processAttendance(this.companyCd.toString(),  this.haUserId,
							this.fromDate.toString(),  this.toDate.toString(), deemedOvertimeHoursFlag);
				}
			}
		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask] End ");
	}




	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
					elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}
}
