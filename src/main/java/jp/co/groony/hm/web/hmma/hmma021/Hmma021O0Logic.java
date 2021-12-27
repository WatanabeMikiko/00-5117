package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.List;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryReceiptDao;
import jp.co.groony.hm.dao.SeikyuToukeiSummaryTaskDao;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryReceiptDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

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
		public List<SeikyuToukeiDailySummaryReceiptDto> getSeikyuToukeiTotal(List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptKenkouTotal,
				List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptIryouTotal, List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyPrimaryItemReceiptList, List<SeikyuToukeiDailySummaryDto> seikyuToukeiTotalDailyZihiList) {

			List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiTotalDailySummaryList = new ArrayList<SeikyuToukeiDailySummaryReceiptDto>();
			SeikyuToukeiDailySummaryReceiptDto totalDto = new SeikyuToukeiDailySummaryReceiptDto();

			//健康保険合計の合算
			totalDto = receiptDtoSumCalc(totalDto, seikyuToukeiDailyReceiptKenkouTotal);
			//医療助成合計の合算
			totalDto = receiptDtoSumCalc(totalDto, seikyuToukeiDailyReceiptIryouTotal);
			//自賠責、労災の合算
			totalDto = receiptDtoSumCalc(totalDto, seikyuToukeiDailyPrimaryItemReceiptList);
			//窓口負担額(POS会計)を取得
			for(SeikyuToukeiDailySummaryReceiptDto stdrDto : seikyuToukeiDailyReceiptKenkouTotal) {
				totalDto.setCopaymentAmountPos(stdrDto.getCopaymentAmountPos());
			}
			//自費合計の合算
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

		/**
		 * SeikyuToukeiDailySummaryReceiptDto同士の合算
		 *
		 */
		public SeikyuToukeiDailySummaryReceiptDto receiptDtoSumCalc(SeikyuToukeiDailySummaryReceiptDto resultTotalDto, List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiSummaryList){
			for(SeikyuToukeiDailySummaryReceiptDto stdrDto : seikyuToukeiSummaryList) {
				resultTotalDto.setKarteCount(resultTotalDto.getKarteCount() + stdrDto.getKarteCount());
				resultTotalDto.setVisitCount(resultTotalDto.getVisitCount() + stdrDto.getVisitCount());
				resultTotalDto.setTotalInjuredCount(resultTotalDto.getTotalInjuredCount() + stdrDto.getTotalInjuredCount());
				resultTotalDto.setOnePart(resultTotalDto.getOnePart() + stdrDto.getOnePart());
				resultTotalDto.setTwoPart(resultTotalDto.getTwoPart() + stdrDto.getTwoPart());
				resultTotalDto.setThreePart(resultTotalDto.getThreePart() + stdrDto.getThreePart());
				resultTotalDto.setFourPart(resultTotalDto.getFourPart() + stdrDto.getFourPart());
				resultTotalDto.setFiveOrMorePart(resultTotalDto.getFiveOrMorePart() + stdrDto.getFiveOrMorePart());
				resultTotalDto.setCopaymentAmount(resultTotalDto.getCopaymentAmount() + stdrDto.getCopaymentAmount());
				resultTotalDto.setBillingAmount(resultTotalDto.getBillingAmount() + stdrDto.getBillingAmount());
				resultTotalDto.setTotalAmount(resultTotalDto.getTotalAmount() + stdrDto.getTotalAmount());
			}
			return resultTotalDto;
		}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, final Hmma021O0Page page ) throws IOException {
		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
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
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("カルテ枚数（枚）");
		ttmpLine.add("延べ来院数（回）");
		ttmpLine.add("1カルテ当たりの平均来院回数（回/枚）");
		ttmpLine.add("総負傷数（部位）");
		ttmpLine.add("1カルテ当たりの平均負傷数（部位/枚）");
		ttmpLine.add("1部位（枚）");
		ttmpLine.add("2部位（枚）");
		ttmpLine.add("3部位（枚）");
		ttmpLine.add("4部位（枚）");
		ttmpLine.add("5部位以上（枚）");
		ttmpLine.add("窓口負担額（POS会計）");
		ttmpLine.add("窓口負担額（円）");
		ttmpLine.add("請求額（円）");
		ttmpLine.add("総金額（円）");
		ttmpLine.add("1カルテ当たりの金額（円/枚）");

		// CSV出力
		csvWriter.writeNext( ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SeikyuToukeiDailySummaryReceiptDto dto : page.seikyuToukeiDailyReceiptKenkouItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("健康保険");
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryReceiptDto dto : page.seikyuToukeiDailyReceiptKenkouTotalItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("健康保険合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmountPos()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryReceiptDto dto : page.seikyuToukeiDailyReceiptIryouItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("医療助成");
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryReceiptDto dto : page.seikyuToukeiDailyReceiptIryouTotalItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("医療助成合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryReceiptDto dto : page.seikyuToukeiDailyPrimaryItemReceiptItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryDto dto : page.seikyuToukeiDailyZihiItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("自費");
			tmpLine.add(dto.getGoodsGroupName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf("-"));
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryDto dto : page.seikyuToukeiDailyZihiTotalItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("自費合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf("-"));
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiDailySummaryReceiptDto dto : page.seikyuToukeiTotalDailyItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("総合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmountPos()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}
		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}
}
