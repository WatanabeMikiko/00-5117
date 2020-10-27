/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;


/**
 * 再来店分析
 * @author shimajiri
 *
 */
public class Hmma02206Logic extends Hmma022Logic {

	/**
	 * 会計期間DAO
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/**
	 * 再来店分析データ情報DAO
	 */
	public RevisitAnalyzeDao revisitAnalyzeDao;

	/**
	 * 新規区分
	 */
	private static final String FIRST_KBN = "0";

	/**
	 * 2回目区分
	 */
	private static final String SECOND_KBN = "1";

	/**
	 * 3回目区分
	 */
	private static final String REPEATER_KBN = "2";

	/**
	 * 計算メソッド
	 */
	public List<RevisitAnalyzeMonthDto> calculate(Integer companyCd,Integer officeCd,String haUserId,Timestamp month,/*Integer year,Integer month,*/Integer monthSpan/*Hmma02206Page page*/)throws Exception{

		// テンポラリ生成
		this.revisitAnalyzeDao.deleteHirePurchaseReceiptTemp();
		this.revisitAnalyzeDao.createHirePurchaseReceiptTemp(companyCd, officeCd);
		this.revisitAnalyzeDao.createHirePurchaseReceiptTempPkey();
		this.revisitAnalyzeDao.deleteReturnedReceiptTemp();
		this.revisitAnalyzeDao.createReturnedReceiptTemp(companyCd, officeCd);
		this.revisitAnalyzeDao.createReturnedReceiptTempPkey();

		//終了月から開始月までの差
		Integer monthCnt = monthSpan;

		//月単位の再来店分析データのリスト作成
		List<RevisitAnalyzeMonthDto> ramItems = new ArrayList<RevisitAnalyzeMonthDto>();

		//選択された月数ループ処理を行う
		for(int i = 1;i<=monthSpan;i++){

			//開始月作成
			Timestamp staMonth = GrDate.dateToTimestamp(GrDate.addMonth(month, -(monthCnt - 1)) );
			//終了月作成
			Timestamp endMonth = month;

			//前埋め文字リスト作成
			List<String> fillItems = new ArrayList<String>();
			for(int j=1;j <= monthSpan - monthCnt;j++) fillItems.add("&nbsp;");

			//月単位の再来店分析データ作成
			RevisitAnalyzeMonthDto ramDto = new RevisitAnalyzeMonthDto();

			//月設定
			ramDto.setMonth(GrDate.dateToTimestamp(GrDate.addMonth(month, -(monthCnt - 1))));

			//再来店分析データ取得
			this.revisitAnalyzeDao.deleteSalesSalfTemp();
			this.revisitAnalyzeDao.createSalesSalfTemp(companyCd, officeCd, haUserId, staMonth);
			this.revisitAnalyzeDao.createSalesSalfTempPkey();
			this.revisitAnalyzeDao.createSalesSalfTempOpenDateIndex();
			this.revisitAnalyzeDao.createSalesSalfTempSalSalesDateIndex();
			this.revisitAnalyzeDao.createSalesSalfTempSalKaiinNoIndex();
			this.revisitAnalyzeDao.deleteSalfHirePurchaseReceiptTemp();
			this.revisitAnalyzeDao.deleteSalfReturnedReceiptTemp();
			this.revisitAnalyzeDao.deleteSalesSalpTemp();
			this.revisitAnalyzeDao.createSalesSalpTemp(companyCd, officeCd, staMonth);
			this.revisitAnalyzeDao.createSalesSalpTempPkey();
			this.revisitAnalyzeDao.createSalesSalpTempOpenDateIndex();
			this.revisitAnalyzeDao.createSalesSalpTempSalSalesDateIndex();
			this.revisitAnalyzeDao.createSalesSalpTempSalKaiinNoIndex();
			this.revisitAnalyzeDao.deleteSalpHirePurchaseReceiptTemp();
			this.revisitAnalyzeDao.deleteSalpReturnedReceiptTemp();
			this.revisitAnalyzeDao.deleteSalesSalrTemp();
			this.revisitAnalyzeDao.createSalesSalrTemp(companyCd, officeCd, staMonth, endMonth);
			this.revisitAnalyzeDao.createSalesSalrTempPkey();
			this.revisitAnalyzeDao.createSalesSalrTempOpenDateIndex();
			this.revisitAnalyzeDao.createSalesSalrTempSalSalesDateIndex();
			this.revisitAnalyzeDao.createSalesSalrTempSalKaiinNoIndex();
			this.revisitAnalyzeDao.deleteSalrHirePurchaseReceiptTemp();
			this.revisitAnalyzeDao.deleteSalrReturnedReceiptTemp();
			this.revisitAnalyzeDao.deleteSalesReturnMonthsTemp();
			this.revisitAnalyzeDao.createSalesReturnMonthsTemp();
			this.revisitAnalyzeDao.createSalesReturnMonthsIndex();
			this.revisitAnalyzeDao.deleteSalesFirstVisitKbnTemp();
			this.revisitAnalyzeDao.createSalesFirstVisitKbnTemp();
			this.revisitAnalyzeDao.createSalesFirstVisitKbnIndex();
			List<RevisitAnalyzeDto> revisitAnalyzeList =
				this.revisitAnalyzeDao.selectRevisitAnalyze(companyCd, officeCd, haUserId, staMonth, endMonth, monthCnt);
			this.revisitAnalyzeDao.deleteSalesSalfTemp();
			this.revisitAnalyzeDao.deleteSalesSalpTemp();
			this.revisitAnalyzeDao.deleteSalesSalrTemp();
			this.revisitAnalyzeDao.deleteSalesReturnMonthsTemp();
			this.revisitAnalyzeDao.deleteSalesFirstVisitKbnTemp();

			//新規、2回目、リピーターのデータを分けて設定する
			for(RevisitAnalyzeDto revisitAnalyzeDto : revisitAnalyzeList){
				//新規の再来店分析データ設定
				if(revisitAnalyzeDto.getFirstVisitKbn().equals(FIRST_KBN)){
					revisitAnalyzeDto.setFillItems(fillItems);
					ramDto.setFirstRevisitAnalyzeDto(revisitAnalyzeDto);
				}
				//2回目の再来店分析データ設定
				else if(revisitAnalyzeDto.getFirstVisitKbn().equals(SECOND_KBN)){
					revisitAnalyzeDto.setFillItems(fillItems);
					ramDto.setSecondRevisitAnalyzeDto(revisitAnalyzeDto);
				}
				//リピーターの再来店分析データ設定
				else if(revisitAnalyzeDto.getFirstVisitKbn().equals(REPEATER_KBN)){
					revisitAnalyzeDto.setFillItems(fillItems);
					ramDto.setRepeaterRevisitAnalyzeDto(revisitAnalyzeDto);
				}
			}

			//月単位の再来店分析データをリストに設定
			ramItems.add(ramDto);

			//終了月と開始月の差を1引いて開始月を翌月にする
			monthCnt--;

		}

		// テンポラリ破棄
		this.revisitAnalyzeDao.deleteHirePurchaseReceiptTemp();
		this.revisitAnalyzeDao.deleteReturnedReceiptTemp();

		return ramItems;
	}

	/**
	 * 最初の月を取得
	 * @return
	 */
	public Timestamp getFirstMonth(Integer companyCd){
		Date date = this.accountingPeriodDao.selectFirstPeriodBeginning(companyCd);
		if(date == null)date = GrDate.getSysDate();
		return GrDate.dateToTimestamp(date);
	}

	/**
	 * 顧客担当リスト取得
	 */
	public List<FormListDto> getTantouLis( Integer companyCd, Integer officeCd){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//販促ユーザ取得
		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectByOfficeCdSort( companyCd, officeCd);
		for(HansokuUserDto haUdto : (List<HansokuUserDto>) haUserLis) {
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(haUdto.getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				final FormListDto fldto = new FormListDto(haUdto.getHaUserName(), haUdto.getHaUserId());
				formList.add(fldto);
			}
		}
		return formList;
	}
}
