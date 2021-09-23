package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.List;

import jp.co.groony.hm.dao.SeikyuToukeiMonthlySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiTotalMonthlySummaryDao;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiTotalMonthlySummaryDto;
import jp.co.groony.util.GrDate;

public class Hmma021O1Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 請求統計集計 Dao
	 */
	public SeikyuToukeiMonthlySummaryDao seikyuToukeiMonthlySummaryDao;
	/**
	 * 請求統計（合計）集計 Dao
	 */
	public SeikyuToukeiTotalMonthlySummaryDao seikyuToukeiTotalMonthlySummaryDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 請求統計集計の取得
	 *
	 */
	public List<SeikyuToukeiMonthlySummaryDto> getSeikyuToukeiDailySummaryList(Integer companyCd, Integer officeCd, Date openDate, String receiptKbn) {

		List<SeikyuToukeiMonthlySummaryDto> seikyuToukeiMonthlySummaryDtoList = this.seikyuToukeiMonthlySummaryDao.selectDailySummary(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMM"),receiptKbn);

		for(SeikyuToukeiMonthlySummaryDto stmsDto : seikyuToukeiMonthlySummaryDtoList) {
			if(0 < stmsDto.getVisitCount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfVisitCountRate((float) stmsDto.getVisitCount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(stmsDto.getKarteOfVisitCountRate()));
			}else {
				stmsDto.setKarteOfVisitCountRateDsp("0.0");
			}
			if(0 < stmsDto.getTotalInjuredCount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfInjuredCountRate((float) stmsDto.getTotalInjuredCount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfInjuredCountRateDsp(floatRoundHalfUp(stmsDto.getKarteOfInjuredCountRate()));
			}else {
				stmsDto.setKarteOfInjuredCountRateDsp("0.0");
			}
			if(0 < stmsDto.getTotalAmount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfTotalAmountRate((float) stmsDto.getTotalAmount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(stmsDto.getKarteOfTotalAmountRate()));
			}else {
				stmsDto.setKarteOfTotalAmountRateDsp("0");
			}
		}

		return seikyuToukeiMonthlySummaryDtoList;
	}

	/**
	 * 請求統計(合計)集計の取得
	 *
	 */
	public List<SeikyuToukeiTotalMonthlySummaryDto> getSeikyuToukeiTotalDailySummaryList(Integer companyCd, Integer officeCd, Date openDate, String receiptKbn) {

		List<SeikyuToukeiTotalMonthlySummaryDto> seikyuToukeiTotalMonthlySummaryDtoList = this.seikyuToukeiTotalMonthlySummaryDao.selectDailySummary(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMM"),receiptKbn);

		for(SeikyuToukeiTotalMonthlySummaryDto stmsDto : seikyuToukeiTotalMonthlySummaryDtoList) {
			//1カルテ当たりの平均来院回数
			if(0 < stmsDto.getVisitCount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfVisitCountRate((float) stmsDto.getVisitCount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(stmsDto.getKarteOfVisitCountRate()));
			}else {
				stmsDto.setKarteOfVisitCountRateDsp("0.0");
			}
			//1カルテ当たりの平均負傷数
			if(0 < stmsDto.getTotalInjuredCount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfInjuredCountRate((float) stmsDto.getTotalInjuredCount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfInjuredCountRateDsp(floatRoundHalfUp(stmsDto.getKarteOfInjuredCountRate()));
			}else {
				stmsDto.setKarteOfInjuredCountRateDsp("0.0");
			}
			//1カルテ当たりの金額
			if(0 < stmsDto.getTotalAmount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfTotalAmountRate((float) stmsDto.getTotalAmount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(stmsDto.getKarteOfTotalAmountRate()));
			}else {
				stmsDto.setKarteOfTotalAmountRateDsp("0");
			}
		}

		return seikyuToukeiTotalMonthlySummaryDtoList;
	}

    /**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp(Float val) {

		return val != null ? roundHalfUp(val.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * 小数点以下第1位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp2(Float val) {

		return val != null ? roundHalfUp(val.toString(), 0) : roundHalfUp("0.0", 0);
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String roundHalfUp(String val, int fraction) {

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction, BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}
}
