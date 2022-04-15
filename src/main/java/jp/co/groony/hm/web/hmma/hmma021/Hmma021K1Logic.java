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
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RevisitDto;
import jp.co.groony.util.GrDate;



/**
 * 売上管理－店舗売上集計表－月別[モック用]ロジック
 * @author kakuta
 */
public class Hmma021K1Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗売上実績Dao
	 */
	public TenpoJissekiDao tenpoJissekiDao;

	/**
	 * 初回来店営業日DAO
	 */
	public FirstVisitOpenDateDao firstVisitOpenDateDao;

	/**
	 * 再来店DAO
	 */
	public RevisitDao revisitDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 月別売上実績取得
	 */
	public List<TenpoJissekiDto> selectJisseki(final Hmma021K1Page page, final HansokuUserDto huDto, boolean allFlg, boolean isZeinuki)throws ParseException{

		//集計月作成（1日）
		Timestamp firstDate = GrDate.dateToTimestamp(GrDate.strToDate3(page.year+ "/" + page.month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(page.year,page.month-1,1);
		int last;
		if(this.isThisMonth(page.year,page.month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
	    cal.set(page.year,page.month-1,last);
	    Timestamp lastDate = new Timestamp(cal.getTimeInMillis());

		//月別売上実績取得 Hmma021K1PageにticketUsedがないためdispTicketUsedはfalse固定にする
		List<TenpoJissekiDto> tjItems = this.tenpoJissekiDao.selectTenpoJisseki2Mok(
				huDto.getCompanyCd()
				, Integer.valueOf(page.schTenpoGroup)
				, GrDate.timestampToStr(firstDate, "yyyyMMdd")
				, GrDate.timestampToStr(lastDate, "yyyyMMdd")
				, isZeinuki, false);

		Date startDate = GrDate.addMonth(GrDate.timestampToDate(firstDate), -2);
		Date endDate = GrDate.timestampToDate(lastDate);

	//	this.firstVisitOpenDateDao.deleteOpenDateReturned(huDto.getCompanyCd(), startDate, endDate);
		this.firstVisitOpenDateDao.createSalBetweenTemp(huDto.getCompanyCd(), startDate, endDate);
		this.firstVisitOpenDateDao.createSalBetweenTempPkey();
		this.firstVisitOpenDateDao.insertOpenDateRangeTemp(huDto.getCompanyCd(), startDate, endDate);
		this.firstVisitOpenDateDao.deleteOpenDateRangeTemp(huDto.getCompanyCd(), startDate, endDate);
		this.firstVisitOpenDateDao.updateOpenDateRangeTemp(huDto.getCompanyCd(), startDate, endDate);
		this.firstVisitOpenDateDao.deleteSalBetweenTemp();

		// 全店舗一括で取得する
		List<RevisitDto> revisitDtoList = this.revisitDao.selectTenpoNoOffice(huDto.getCompanyCd(), startDate, endDate);
		List<RevisitDto> sousairaiDtoList = this.revisitDao.selectSousairaiTenpoNoOffice(huDto.getCompanyCd(), startDate, endDate);

		for (TenpoJissekiDto tJDto : tjItems) {

			// 全体単価
			if (tJDto.getThSalTotal() > 0
					&& tJDto.getThHeadCount() > 0) {
				tJDto.setThSalTotalPerHeadCnt(
						new BigDecimal(tJDto.getThSalTotal()
								/ tJDto.getThHeadCount()));
			} else {

				tJDto.setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			tJDto.setUriageStartDate(firstDate);
			tJDto.setUriageEndDate(lastDate);

			// 3ヶ月
			RevisitDto revisitDto = searchOffice(revisitDtoList, tJDto.getThOfficeCd());

			if (revisitDto != null && revisitDto.getShinki() != 0) {
				// 新規再来率
				tJDto.setVisitFirst3MonthDisp(
						this.roundHalfUp(String.valueOf(revisitDto.getSairai1().floatValue() / revisitDto.getShinki().floatValue() * 100), 1));

				// 再来固定率
				tJDto.setVisitSecond3MonthDisp(
						this.roundHalfUp(String.valueOf(revisitDto.getSairai2().floatValue() / revisitDto.getShinki().floatValue() * 100), 1));

				// 固定再来率
				tJDto.setVisitThird3MonthDisp(
						this.roundHalfUp(String.valueOf(revisitDto.getSairai3().floatValue() / revisitDto.getShinki().floatValue() * 100), 1));
			} else {
				// 新規再来率
				tJDto.setVisitFirst3MonthDisp("0.0");

				// 再来固定率
				tJDto.setVisitSecond3MonthDisp("0.0");

				// 固定再来率
				tJDto.setVisitThird3MonthDisp("0.0");
			}

			// 3ヶ月
			RevisitDto sousairaiDto = searchOffice(sousairaiDtoList, tJDto.getThOfficeCd());

			if (sousairaiDto != null && sousairaiDto.getKyakusuu().floatValue() != 0) {
				// 総再来率
				tJDto.setVisitTotal3MonthDisp(
						this.roundHalfUp(String.valueOf(sousairaiDto.getSousairai().floatValue() / sousairaiDto.getKyakusuu().floatValue() * 100), 1));
			} else {
				// 総再来率
				tJDto.setVisitTotal3MonthDisp("0.0");
			}
		}
		return tjItems;
	}

	/**
	 * 全店舗分のリストから特定店舗の情報を返す
	 *
	 * @param dtoList
	 * @param officeCd
	 * @return
	 */
	private RevisitDto searchOffice(List<RevisitDto> dtoList, Integer officeCd) {
		for (RevisitDto dto : dtoList) {
			if (dto.getOfficeCd().intValue() == officeCd) {
				return dto;
			}
		}
		return null;
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectJissekiCnt(Hmma021K1Page page, HansokuUserDto huDto) {

		return this.tenpoJissekiDao.selectTenpoJissekiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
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
