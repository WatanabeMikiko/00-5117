/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.RevisitDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dto.RevisitDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmTenpoGroupLogic;
import jp.co.groony.util.GrDate;

/**
 * 売上管理－担当別売上集計表－月別[モック用]ロジック
 * @author kakuta
 */
public class Hmma021L1Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public HmTenpoGroupLogic hmTenpoGroupLogic;

//	/**
//	 * 担当別売上実績Dao
//	 */
//	public SalesResultsTantouHikakuDao salesResultsTantouHikakuDao;

	/**
	 * 初回来店営業日DAO
	 */
	public FirstVisitOpenDateDao firstVisitOpenDateDao;

	/**
	 * 再来店DAO
	 */
	public RevisitDao revisitDao;

//	/**
//	 * 店舗グループDAO
//	 */
//	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 担当ごと帳票出力用Dao
	 */
	public SalesReportTantouDao salesReportTantouDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

//	/**
//	 * 月別担当別売上実績件数取得
//	 * @param companyCd 会社コード
//	 * @param tenpoGroupNo 店舗グループコード
//	 * @param year 年
//	 * @param month 月
//	 * @param haUserGrpCd 販促ユーザグループコード
//	 * @param capacity0NonDisplayFlg 対応人数0を表示しないフラグ
//	 * @return
//	 * @throws ParseException
//	 * @throws InterruptedException
//	 */
//	public int selectMonthlyHikakuCnt(Integer companyCd,Integer tenpoGroupNo, Integer year,Integer month,
//			String haUserGrpCd, boolean capacity0NonDisplayFlg) throws ParseException, InterruptedException{
//
//		//集計月作成
//		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
//		Calendar cal = Calendar.getInstance();
//		cal.set(year,month-1,1);
//		int last;
//		if(this.isThisMonth(year,month)){
//			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
//		}else{
//			last = cal.getActualMaximum(Calendar.DATE);//月末
//		}
//		cal.set(year,month-1,last);
//		Timestamp endDate = new Timestamp(cal.getTimeInMillis());
//
//		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
//		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");
//
//		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);
//
//		int cnt = 0;
//		try {
//			this.salesResultsTantouHikakuDao.createSalBetweenTemp(companyCd, startDate, endDate);
//			Thread.sleep(100);
//			this.salesResultsTantouHikakuDao.createSalBetweenTempPkey();
//			Thread.sleep(100);
//			cnt = this.salesResultsTantouHikakuDao.selectSalesResultsTantouCnt(	companyCd, tenpoGroupNo, null,
//				true, startDate, endDate, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn());
//		} finally {
//			this.salesResultsTantouHikakuDao.deleteSalBetweenTemp();
//			Thread.sleep(100);
//		}
//
//		return cnt;
//	}

	/**
	 * 月別担当別売上実績取得
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループコード
	 * @param year 年
	 * @param month 月
	 * @param cutHaUserNameSize 販促ユーザ名サイズ
	 * @param haUserGrpCd 販促ユーザグループコード
	 * @param capacity0NonDisplayFlg 対応人数0を表示しないフラグ
	 * @return 月別担当別売上実績情報
	 * @throws ParseException
	 */
	public List<SalesResultsTantouHikakuDto> selectMonthlyHikaku(
			Integer companyCd,Integer tenpoGroupNo, Integer year,Integer month, Integer cutHaUserNameSize, String haUserGrpCd,
			boolean capacity0NonDisplayFlg, String haUserId, Integer dispCntFrom, Integer dispCntTo, boolean isZeinuki) throws ParseException{

		//集計月作成
		Timestamp firstDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
	    cal.set(year,month-1,last);
	    Timestamp lastDate = new Timestamp(cal.getTimeInMillis());

	    firstDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(firstDate), "HOUR");
	    lastDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(lastDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		//売上集計作成
		//this.createSalesDailySummary(companyCd, null, GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), haUserId);

		List<SalesResultsTantouHikakuDto> srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList2(
				companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(), GrDate.timestampToStr(firstDate, "yyyyMMdd"), GrDate.timestampToStr(lastDate, "yyyyMMdd"),
				(dispCntFrom-1), (dispCntTo-dispCntFrom+1), isZeinuki);

		Date startDate = GrDate.addMonth(GrDate.timestampToDate(firstDate), -2);
		Date endDate = GrDate.timestampToDate(lastDate);
		Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);

	//	this.firstVisitOpenDateDao.deleteOpenDateReturned(companyCd, startDate, endDate);
		this.firstVisitOpenDateDao.createSalBetweenTemp(companyCd, startDate, endDate);
		this.firstVisitOpenDateDao.createSalBetweenTempPkey();
		this.firstVisitOpenDateDao.createSalBetweenTempIndex();
		this.firstVisitOpenDateDao.insertOpenDateRangeTemp(companyCd, startDate, endDate);
		this.firstVisitOpenDateDao.deleteOpenDateRangeTemp(companyCd, startDate, endDate);
		this.firstVisitOpenDateDao.updateOpenDateRangeTemp(companyCd, startDate, endDate);

		for (SalesResultsTantouHikakuDto dto : srthItems) {

			// 全体単価
			if (dto.getThSalTotal() > 0
					&& dto.getThHeadCount() > 0) {
				dto.setThSalTotalPerHeadCnt(
						new BigDecimal(dto.getThSalTotal()
								/ dto.getThHeadCount()));
			} else {

				dto.setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			dto.setUriageStartDate(firstDate);
			dto.setUriageEndDate(lastDate);

			// 3ヶ月
			RevisitDto revisitDto =
					this.revisitDao.selectTantou(companyCd, officeCd, startDate, endDate, dto.getSrthHaUserId());

			if (revisitDto != null & revisitDto.getShinki() != 0) {
				// 新規再来率
				dto.setVisitFirst3MonthDisp(
						this.roundHalfUp(String.valueOf(revisitDto.getSairai1().floatValue() / revisitDto.getShinki().floatValue() * 100), 1));

				// 再来固定率
				dto.setVisitSecond3MonthDisp(
						this.roundHalfUp(String.valueOf(revisitDto.getSairai2().floatValue() / revisitDto.getShinki().floatValue() * 100), 1));

				// 固定再来率
				dto.setVisitThird3MonthDisp(
						this.roundHalfUp(String.valueOf(revisitDto.getSairai3().floatValue() / revisitDto.getShinki().floatValue() * 100), 1));
			} else {
				// 新規再来率
				dto.setVisitFirst3MonthDisp("0.0");

				// 再来固定率
				dto.setVisitSecond3MonthDisp("0.0");

				// 固定再来率
				dto.setVisitThird3MonthDisp("0.0");
			}

			// 3ヶ月
			RevisitDto sousairaiDto =
					this.revisitDao.selectSousairaiTantou(companyCd, officeCd, startDate, endDate, dto.getSrthHaUserId());

			if (sousairaiDto != null & sousairaiDto.getKyakusuu().floatValue() != 0) {
				// 総再来率
				dto.setVisitTotal3MonthDisp(
						this.roundHalfUp(String.valueOf(sousairaiDto.getSousairai().floatValue() / sousairaiDto.getKyakusuu().floatValue() * 100), 1));
			} else {
				// 総再来率
				dto.setVisitTotal3MonthDisp("0.0");
			}
		}


		//新規再来率 再来固定率 固定再来率 総再来率が使用されるため、こちらで削除
		this.firstVisitOpenDateDao.deleteSalBetweenTemp();

		return srthItems;
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 * @param val 数値
	 * @param fraction 表示する小数点以下の桁数
	 * @return
	 */
    private String roundHalfUp(String val,int fraction){

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction,BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}
}
