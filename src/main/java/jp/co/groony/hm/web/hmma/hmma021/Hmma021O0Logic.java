package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryReceiptDao;
import jp.co.groony.hm.dao.SeikyuToukeiSummaryTaskDao;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryReceiptDto;
import jp.co.groony.util.GrDate;

public class Hmma021O0Logic extends Hmma021Logic {
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 請求統計集計 Dao
	 */
	public SeikyuToukeiDailySummaryDao seikyuToukeiDailySummaryDao;
	/**
	 * 請求統計集計レセコン Dao
	 */
	public SeikyuToukeiDailySummaryReceiptDao seikyuToukeiDailySummaryReceiptDao;
	/**
	 * 請求統計集計レセコン Dao
	 */
	public SeikyuToukeiSummaryTaskDao seikyuToukeiSummaryTaskDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

		/**
		 * 請求統計集計(自費)の取得
		 *
		 */
		public List<SeikyuToukeiDailySummaryDto> getSeikyuToukeiDailySummaryList(Integer companyCd, Integer officeCd, Date openDate, String primaryItemKbn) {

			List<SeikyuToukeiDailySummaryDto> seikyuToukeiDailySummaryDtoList = this.seikyuToukeiDailySummaryDao.selectDailySummary(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMMdd"),primaryItemKbn);

			for(SeikyuToukeiDailySummaryDto stdsDto : seikyuToukeiDailySummaryDtoList) {
				//1カルテ当たりの平均来院回数
				if(0 < stdsDto.getVisitCount() && 0 < stdsDto.getKarteCount()) {
					stdsDto.setKarteOfVisitCountRate((float) stdsDto.getVisitCount() / (float) stdsDto.getKarteCount());
					stdsDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(stdsDto.getKarteOfVisitCountRate()));
				}else {
					stdsDto.setKarteOfVisitCountRateDsp("0.0");
				}

				//1カルテ当たりの金額
				if(0 < stdsDto.getTotalAmount() && 0 < stdsDto.getKarteCount()) {
					stdsDto.setKarteOfTotalAmountRate((float) stdsDto.getTotalAmount() / (float) stdsDto.getKarteCount());
					stdsDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(stdsDto.getKarteOfTotalAmountRate()));
				}else {
					stdsDto.setKarteOfTotalAmountRateDsp("0");
				}
			}
			return seikyuToukeiDailySummaryDtoList;
		}

		/**
		 * 請求統計集計の取得 - レセコン健康保険
		 *
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> getSeikyuToukeiDailySummaryReceiptKenkouList(Integer companyCd, Integer officeCd, Date openDate) {
			//健康保険リストの取得
			List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailySummaryReceiptList = this.seikyuToukeiDailySummaryReceiptDao.selectDailySummaryKehkou(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMMdd"));
			//未集計の時に空データ作成
			if(seikyuToukeiDailySummaryReceiptList == null|| seikyuToukeiDailySummaryReceiptList.size() == 0) {
				List<String> receiptKindNameList = new ArrayList<String>() ;
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KOKUHO_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KYOUKAI_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KUMIAI_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KYOUSAI_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KOUKOU_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_HIYATOI_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SENIN_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_TAISYOKU_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIEIKAN_NAME);
				for(String rckn : receiptKindNameList) {
					SeikyuToukeiDailySummaryReceiptDto stdsrDto = new SeikyuToukeiDailySummaryReceiptDto();
					stdsrDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
					stdsrDto.setReceiptKindName(rckn);
					seikyuToukeiDailySummaryReceiptList.add(stdsrDto);
				}
			}
			//平均項目の算出
			seikyuToukeiDailySummaryReceiptList = this.receiptAverageCalc(seikyuToukeiDailySummaryReceiptList);

			return seikyuToukeiDailySummaryReceiptList;
		}

		/**
		 * 請求統計集計の取得 - レセコン医療助成
		 *
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> getSeikyuToukeiDailySummaryReceiptIryouList(Integer companyCd, Integer officeCd, Date openDate) {
			//健康保険リストの取得
			List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailySummaryReceiptList = this.seikyuToukeiDailySummaryReceiptDao.selectDailySummaryIryou(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMMdd"));
			//未集計の時に空データ作成
			if(seikyuToukeiDailySummaryReceiptList == null|| seikyuToukeiDailySummaryReceiptList.size() == 0) {
				List<String> receiptKindNameList = new ArrayList<String>() ;
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_BOSHI_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SHINSYOUSYA_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_HIBAKU_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_NYUUYOUZI_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_ROUZIN_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SEIKATSUHOGO_NAME);
				receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SONOTA_NAME);
				for(String rckn : receiptKindNameList) {
					SeikyuToukeiDailySummaryReceiptDto stdsrDto = new SeikyuToukeiDailySummaryReceiptDto();
					stdsrDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
					stdsrDto.setReceiptKindName(rckn);
					seikyuToukeiDailySummaryReceiptList.add(stdsrDto);
				}
			}
			//平均項目の算出
			seikyuToukeiDailySummaryReceiptList = this.receiptAverageCalc(seikyuToukeiDailySummaryReceiptList);

			return seikyuToukeiDailySummaryReceiptList;
		}

		/**
		 * 請求統計集計の取得 - レセコン項目別
		 *
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> getSeikyuToukeiDailySummaryReceiptList(Integer companyCd, Integer officeCd, Date openDate, String primaryItemKbn) {
			//健康保険リストの取得
			List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailySummaryReceiptList = this.seikyuToukeiDailySummaryReceiptDao.selectDailySummary(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMMdd"), primaryItemKbn);
			//平均項目の算出
			seikyuToukeiDailySummaryReceiptList = this.receiptAverageCalc(seikyuToukeiDailySummaryReceiptList);

			return seikyuToukeiDailySummaryReceiptList;
		}

		/**
		 * 請求統計集計の総合計
		 * @return
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> getSeikyuToukeiTotal(List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptIryouTotal,
					List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyPrimaryItemReceiptList, List<SeikyuToukeiDailySummaryDto> seikyuToukeiTotalDailyZihiList) {

			List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiTotalDailySummaryList = new ArrayList<SeikyuToukeiDailySummaryReceiptDto>();
			SeikyuToukeiDailySummaryReceiptDto totalDto = new SeikyuToukeiDailySummaryReceiptDto();

			for(SeikyuToukeiDailySummaryReceiptDto stmrDto : seikyuToukeiDailyReceiptIryouTotal) {
				totalDto.setKarteCount(totalDto.getKarteCount() + stmrDto.getKarteCount());
				totalDto.setVisitCount(totalDto.getVisitCount() + stmrDto.getVisitCount());
				totalDto.setTotalInjuredCount(totalDto.getTotalInjuredCount() + stmrDto.getTotalInjuredCount());
				totalDto.setOnePart(totalDto.getOnePart() + stmrDto.getOnePart());
				totalDto.setTwoPart(totalDto.getTwoPart() + stmrDto.getTwoPart());
				totalDto.setThreePart(totalDto.getThreePart() + stmrDto.getThreePart());
				totalDto.setFourPart(totalDto.getFourPart() + stmrDto.getFourPart());
				totalDto.setFiveOrMorePart(totalDto.getFiveOrMorePart() + stmrDto.getFiveOrMorePart());
				totalDto.setCopaymentAmount(totalDto.getCopaymentAmount() + stmrDto.getCopaymentAmount());
				totalDto.setBillingAmount(totalDto.getBillingAmount() + stmrDto.getBillingAmount());
				totalDto.setTotalAmount(totalDto.getTotalAmount() + stmrDto.getTotalAmount());
				totalDto.setCopaymentAmountPos(stmrDto.getCopaymentAmountPos());
			}

			for(SeikyuToukeiDailySummaryReceiptDto stdsDto : seikyuToukeiDailyPrimaryItemReceiptList) {
				totalDto.setKarteCount(totalDto.getKarteCount() + stdsDto.getKarteCount());
				totalDto.setVisitCount(totalDto.getVisitCount() + stdsDto.getVisitCount());
				totalDto.setTotalInjuredCount(totalDto.getTotalInjuredCount() + stdsDto.getTotalInjuredCount());
				totalDto.setOnePart(totalDto.getOnePart() + stdsDto.getOnePart());
				totalDto.setTwoPart(totalDto.getTwoPart() + stdsDto.getTwoPart());
				totalDto.setThreePart(totalDto.getThreePart() + stdsDto.getThreePart());
				totalDto.setFourPart(totalDto.getFourPart() + stdsDto.getFourPart());
				totalDto.setFiveOrMorePart(totalDto.getFiveOrMorePart() + stdsDto.getFiveOrMorePart());
				totalDto.setCopaymentAmount(totalDto.getCopaymentAmount() + stdsDto.getCopaymentAmount());
				totalDto.setBillingAmount(totalDto.getBillingAmount() + stdsDto.getBillingAmount());
				totalDto.setTotalAmount(totalDto.getTotalAmount() + stdsDto.getTotalAmount());
			}

			for(SeikyuToukeiDailySummaryDto stdsDto : seikyuToukeiTotalDailyZihiList) {
				totalDto.setKarteCount(totalDto.getKarteCount() + stdsDto.getKarteCount());
				totalDto.setVisitCount(totalDto.getVisitCount() + stdsDto.getVisitCount());
				totalDto.setTotalAmount(totalDto.getTotalAmount() + stdsDto.getTotalAmount());
			}
			seikyuToukeiTotalDailySummaryList.add(totalDto);

			seikyuToukeiTotalDailySummaryList = this.receiptAverageCalc(seikyuToukeiTotalDailySummaryList);

			return seikyuToukeiTotalDailySummaryList;
		}

		/**
		 * 健康保険の合計
		 *
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiReceiptSum(List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptList, Integer receiptKindKbn) {
			//健康保険合計を作成
			SeikyuToukeiDailySummaryReceiptDto kenhoDto = new SeikyuToukeiDailySummaryReceiptDto();
			List<SeikyuToukeiDailySummaryReceiptDto> resultReceiptList = new ArrayList<SeikyuToukeiDailySummaryReceiptDto>();
			if(receiptKindKbn == HmConst.SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_ID) {
				kenhoDto.setReceiptKindName(HmConst.SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_NAME);
			}else{
				kenhoDto.setReceiptKindName(HmConst.SEIKYU_TOUKEI_SUMMARY_IRYOUZYOSEI_NAME);
			}

			for(SeikyuToukeiDailySummaryReceiptDto stdsDto : seikyuToukeiDailyReceiptList) {
				kenhoDto.setKarteCount(kenhoDto.getKarteCount() + stdsDto.getKarteCount());
				kenhoDto.setVisitCount(kenhoDto.getVisitCount() + stdsDto.getVisitCount());
				kenhoDto.setTotalInjuredCount(kenhoDto.getTotalInjuredCount() + stdsDto.getTotalInjuredCount());
				kenhoDto.setOnePart(kenhoDto.getOnePart() + stdsDto.getOnePart());
				kenhoDto.setTwoPart(kenhoDto.getTwoPart() + stdsDto.getTwoPart());
				kenhoDto.setThreePart(kenhoDto.getThreePart() + stdsDto.getThreePart());
				kenhoDto.setFourPart(kenhoDto.getFourPart() + stdsDto.getFourPart());
				kenhoDto.setFiveOrMorePart(kenhoDto.getFiveOrMorePart() + stdsDto.getFiveOrMorePart());
				kenhoDto.setCopaymentAmount(kenhoDto.getCopaymentAmount() + stdsDto.getCopaymentAmount());
				kenhoDto.setBillingAmount(kenhoDto.getBillingAmount() + stdsDto.getBillingAmount());
				kenhoDto.setTotalAmount(kenhoDto.getTotalAmount() + stdsDto.getTotalAmount());
			}

			//1カルテ当たりの平均来院回数
			if(0 < kenhoDto.getVisitCount() && 0 < kenhoDto.getKarteCount()) {
				kenhoDto.setKarteOfVisitCountRate((float) kenhoDto.getVisitCount() / (float) kenhoDto.getKarteCount());
				kenhoDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(kenhoDto.getKarteOfVisitCountRate()));
			}else {
				kenhoDto.setKarteOfVisitCountRateDsp("0.0");
			}
			//1カルテ当たりの平均負傷数
			if(0 < kenhoDto.getTotalInjuredCount() && 0 < kenhoDto.getKarteCount()) {
				kenhoDto.setKarteOfInjuredCountRate((float) kenhoDto.getTotalInjuredCount() / (float) kenhoDto.getKarteCount());
				kenhoDto.setKarteOfInjuredCountRateDsp(floatRoundHalfUp(kenhoDto.getKarteOfInjuredCountRate()));
			}else {
				kenhoDto.setKarteOfInjuredCountRateDsp("0.0");
			}
			//1カルテ当たりの金額
			if(0 < kenhoDto.getTotalAmount() && 0 < kenhoDto.getKarteCount()) {
				kenhoDto.setKarteOfTotalAmountRate((float) kenhoDto.getTotalAmount() / (float) kenhoDto.getKarteCount());
				kenhoDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(kenhoDto.getKarteOfTotalAmountRate()));
			}else {
				kenhoDto.setKarteOfTotalAmountRateDsp("0");
			}
			//先頭行に健康保険合計
			resultReceiptList.add(0, kenhoDto);
			return resultReceiptList;
		}

		/**
		 * 総来店客数
		 * @param companyCd
		 * @param officeCd
		 * @param date
		 * @return
		 */
		public Long getTotalHeadCountDays(Integer companyCd, Integer officeCd, Timestamp date ) {
			return seikyuToukeiDailySummaryDao.selectTotalHeadCountDays(companyCd, officeCd, date);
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

		/**
		 * レセコン平均項目の算出
		 * @param seikyuToukeiTotalDailySummaryList
		 * @return
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> receiptAverageCalc(List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiSummaryList){
			for(SeikyuToukeiDailySummaryReceiptDto stdsDto : seikyuToukeiSummaryList) {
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
			return seikyuToukeiSummaryList;
		}

		/**
		 * 請求統計集計
		 * @param companyCd
		 * @param officeCd
		 * @param openDate
		 */
		public boolean executionTaskCheck(Integer companyCd,Integer officeCd, Date openDate){
			return this.seikyuToukeiSummaryTaskDao.selectIsExistProcessing(null, null, null, null);

		}

		/**
		 * 窓口負担額(POS会計)を取得
		 * @param companyCd
		 * @param officeCd
		 * @param openDate
		 */
		public List<SeikyuToukeiDailySummaryReceiptDto> getCopaymentAmountPos(List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiSummaryList, Integer companyCd,Integer officeCd, Timestamp openDate){
			Integer copaymentAmountPos = 0;
			//集計がされている場合に取得
			if(this.seikyuToukeiSummaryTaskDao.selectIsExistProcessed(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMMdd"),GrDate.dateToStr(openDate, "yyyyMMdd"))) {
				Integer fetchResult = this.seikyuToukeiDailySummaryReceiptDao.selectCopaymentAmountPos(companyCd, officeCd, openDate);
				if(fetchResult != null) {
					copaymentAmountPos = fetchResult;
				}
			}
			for(SeikyuToukeiDailySummaryReceiptDto stdsrDto : seikyuToukeiSummaryList) {
				stdsrDto.setCopaymentAmountPos(copaymentAmountPos);
			}
			return seikyuToukeiSummaryList;
		}

}
