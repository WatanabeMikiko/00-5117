package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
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
	 * 請求統計集計の総合計
	 * @return
	 */
	public List<SeikyuToukeiTotalMonthlySummaryDto> getSeikyuToukeiTotal(List<SeikyuToukeiTotalMonthlySummaryDto> seikyuToukeiTotalMonthlyReceiptItems, List<SeikyuToukeiTotalMonthlySummaryDto> seikyuToukeiTotalMonthlyZihiItems) {
		List<SeikyuToukeiTotalMonthlySummaryDto> seikyuToukeiTotalMonthlySummaryList = new ArrayList<SeikyuToukeiTotalMonthlySummaryDto>();
		SeikyuToukeiTotalMonthlySummaryDto totalDto = new SeikyuToukeiTotalMonthlySummaryDto();
		totalDto.setKarteCount(0);
		totalDto.setVisitCount(0);
		totalDto.setTotalInjuredCount(0);
		totalDto.setOnePart(0);
		totalDto.setTwoPart(0);
		totalDto.setThreePart(0);
		totalDto.setFourPart(0);
		totalDto.setCopaymentAmount(0);
		totalDto.setBillingAmount(0);
		totalDto.setTotalAmount(0);

		for(SeikyuToukeiTotalMonthlySummaryDto stdsDto : seikyuToukeiTotalMonthlyReceiptItems) {
			totalDto.setKarteCount(stdsDto.getKarteCount());
			totalDto.setVisitCount(stdsDto.getVisitCount());
			totalDto.setTotalInjuredCount(stdsDto.getTotalInjuredCount());
			totalDto.setOnePart(stdsDto.getOnePart());
			totalDto.setTwoPart(stdsDto.getTwoPart());
			totalDto.setThreePart(stdsDto.getThreePart());
			totalDto.setFourPart(stdsDto.getFourPart());
			totalDto.setCopaymentAmount(stdsDto.getCopaymentAmount());
			totalDto.setBillingAmount(stdsDto.getBillingAmount());
			totalDto.setTotalAmount(stdsDto.getTotalAmount());
		}

		for(SeikyuToukeiTotalMonthlySummaryDto stdsDto : seikyuToukeiTotalMonthlyZihiItems) {
			totalDto.setKarteCount(totalDto.getKarteCount() + stdsDto.getKarteCount());
			totalDto.setVisitCount(totalDto.getVisitCount() + stdsDto.getVisitCount());
			totalDto.setTotalInjuredCount(totalDto.getTotalInjuredCount() + stdsDto.getTotalInjuredCount());
			totalDto.setOnePart(totalDto.getOnePart() + stdsDto.getOnePart());
			totalDto.setTwoPart(totalDto.getTwoPart() + stdsDto.getTwoPart());
			totalDto.setThreePart(totalDto.getThreePart() + stdsDto.getThreePart());
			totalDto.setFourPart(totalDto.getFourPart() + stdsDto.getFourPart());
			totalDto.setCopaymentAmount(totalDto.getCopaymentAmount() + stdsDto.getCopaymentAmount());
			totalDto.setBillingAmount(totalDto.getBillingAmount() + stdsDto.getBillingAmount());
			totalDto.setTotalAmount(totalDto.getTotalAmount() + stdsDto.getTotalAmount());
		}
		seikyuToukeiTotalMonthlySummaryList.add(totalDto);

		for(SeikyuToukeiTotalMonthlySummaryDto stdsDto : seikyuToukeiTotalMonthlySummaryList) {
			//1カルテ当たりの平均来院回数
			if(0 < stdsDto.getVisitCount() && 0 < stdsDto.getKarteCount()) {
				stdsDto.setKarteOfVisitCountRate((float) stdsDto.getVisitCount() / (float) stdsDto.getKarteCount());
				stdsDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(stdsDto.getKarteOfVisitCountRate()));
			}else {
				stdsDto.setKarteOfVisitCountRateDsp("0.0");
			}
			//1カルテ当たりの平均負傷数
			if(0 < stdsDto.getTotalInjuredCount() && 0 < stdsDto.getKarteCount()) {
				stdsDto.setKarteOfInjuredCountRate((float) stdsDto.getTotalInjuredCount() / (float) stdsDto.getKarteCount());
				stdsDto.setKarteOfInjuredCountRateDsp(floatRoundHalfUp(stdsDto.getKarteOfInjuredCountRate()));
			}else {
				stdsDto.setKarteOfInjuredCountRateDsp("0.0");
			}
			//1カルテ当たりの金額
			if(0 < stdsDto.getTotalAmount() && 0 < stdsDto.getKarteCount()) {
				stdsDto.setKarteOfTotalAmountRate((float) stdsDto.getTotalAmount() / (float) stdsDto.getKarteCount());
				stdsDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(stdsDto.getKarteOfTotalAmountRate()));
			}else {
				stdsDto.setKarteOfTotalAmountRateDsp("0");
			}
		}

		return seikyuToukeiTotalMonthlySummaryList;
	}

	/**
	 * 総来店客数
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	public Long getTotalHeadCountDays(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate ) {
		return seikyuToukeiMonthlySummaryDao.selectTotalHeadCountMonth(companyCd, officeCd, startDate, endDate);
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
