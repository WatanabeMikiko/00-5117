/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;


import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021Logic;
import jp.co.groony.util.GrDate;


/**
 * 新規・リピーター分析表 ロジック
 * @author
 *
 */
public class Hmma02270Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	public PersistencyRateDao persistencyRateDao;
	public CHanyouMastDao cHanyouMastDao;
	public FirstAndRepeatCustomerDao firstAndRepeatCustomerDao;
	public VisitCustomerAnalyzeDao visitCustomerAnalyzeDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * 新規・リピーター分析表取得
	 * FirstAndRepeatCustomerList ⊃ firstAndRepeatCustomerDto ⊃ (firstVisitAnalyzeDto ∪ repeatVisitAnalyzeDto)
	 * @param page
	 * @param huDto
	 * @param allFlg
	 * @return
	 * @throws ParseException
	 */
	public List<FirstAndRepeatCustomerDto> selectAnalyze(Integer companyCd,Integer officeCd,String startDate,String endDate, Integer schTenpoGroup)throws ParseException{
		//担当者ごとの新規とリピーター
		List<FirstAndRepeatCustomerDto> firstAndRepeatCustomerList = firstAndRepeatCustomerDao.selectHansokuUser(companyCd,schTenpoGroup);



		//新規取得
		List<VisitCustomerAnalyzeDto> firstVisitAnalyzeList = visitCustomerAnalyzeDao.selectFirstVisitAnalyze(companyCd,officeCd,startDate,endDate);
		//新規来店回数
		List<VisitCustomerAnalyzeDto> firstVisitCountList = visitCustomerAnalyzeDao.selectFirstVisitCountMounth(companyCd,officeCd,startDate,endDate);
		//リピーター取得
		List<VisitCustomerAnalyzeDto> repeatVisitAnalyzeList = visitCustomerAnalyzeDao.selectRepeatVisitAnalyze(companyCd,officeCd,startDate,endDate);
		//担当者ごとのリスト作成
		for (FirstAndRepeatCustomerDto firstAndRepeatCustomerDto : firstAndRepeatCustomerList) {

			String tantouId = firstAndRepeatCustomerDto.getTantouId();

			firstAndRepeatCustomerDto.setFirstVisitAnalyzeDto(new VisitCustomerAnalyzeDto());
			firstAndRepeatCustomerDto.setRepeatVisitAnalyzeDto(new VisitCustomerAnalyzeDto());

			//新規
			for (VisitCustomerAnalyzeDto firstVisitAnalyzeDto : firstVisitAnalyzeList){
				if (tantouId.equals(firstVisitAnalyzeDto.getTantouId())){
					firstAndRepeatCustomerDto.setFirstVisitAnalyzeDto(firstVisitAnalyzeDto);
					break;
				}
			}
			//新規来店回数をセット
			for (VisitCustomerAnalyzeDto firstVisitCountDto : firstVisitCountList){
				if (tantouId.equals(firstVisitCountDto.getTantouId())){
					VisitCustomerAnalyzeDto fvaDto = firstAndRepeatCustomerDto.getFirstVisitAnalyzeDto();
					fvaDto.setVisitCountMounth(firstVisitCountDto.getVisitCountMounth());
					break;
				}
			}
			//新規来店率算出
			calcVisitRate(firstAndRepeatCustomerDto.getFirstVisitAnalyzeDto());

			//リピーター
			for (VisitCustomerAnalyzeDto repeatVisitAnalyzeDto : repeatVisitAnalyzeList){
				if (tantouId.equals(repeatVisitAnalyzeDto.getTantouId())){
					//リピーター来店率算出
					calcVisitRate(repeatVisitAnalyzeDto);
					firstAndRepeatCustomerDto.setRepeatVisitAnalyzeDto(repeatVisitAnalyzeDto);
					break;
				}
			}

		}
		//firstAndRepeatCustomerDto.setRepeatVisitAnalyzeDto(repeatVisitAnalyzeList);



		return firstAndRepeatCustomerList;
	}

	/**
	 * 来店率算出
	 */
	public void calcVisitRate(VisitCustomerAnalyzeDto visitCustomerAnalyzeDto){
		DecimalFormat decimalFormat = new DecimalFormat("##0.00");
		Integer visitCountMounth = visitCustomerAnalyzeDto.getVisitCountMounth();
		if(visitCountMounth != 0 && visitCountMounth != null){
			if(visitCustomerAnalyzeDto.getVisitCount7days() != 0)visitCustomerAnalyzeDto.setVisitRate7days(decimalFormat.format(caltRate(visitCustomerAnalyzeDto.getVisitCount7days(),visitCountMounth)));
			if(visitCustomerAnalyzeDto.getVisitCount14days() != 0)visitCustomerAnalyzeDto.setVisitRate14days(decimalFormat.format(caltRate(visitCustomerAnalyzeDto.getVisitCount14days(),visitCountMounth)));
			if(visitCustomerAnalyzeDto.getVisitCount21days() != 0)visitCustomerAnalyzeDto.setVisitRate21days(decimalFormat.format(caltRate(visitCustomerAnalyzeDto.getVisitCount21days(),visitCountMounth)));
			if(visitCustomerAnalyzeDto.getVisitCount30days() != 0)visitCustomerAnalyzeDto.setVisitRate30days(decimalFormat.format(caltRate(visitCustomerAnalyzeDto.getVisitCount30days(),visitCountMounth)));
			if(visitCustomerAnalyzeDto.getVisitCount60days() != 0)visitCustomerAnalyzeDto.setVisitRate60days(decimalFormat.format(caltRate(visitCustomerAnalyzeDto.getVisitCount60days(),visitCountMounth)));
			if(visitCustomerAnalyzeDto.getVisitCount180days() != 0)visitCustomerAnalyzeDto.setVisitRate180days(decimalFormat.format(caltRate(visitCustomerAnalyzeDto.getVisitCount180days(),visitCountMounth)));
		}
	}

	/**
	 * 百分率計算 num1/num2
	 * @param num1
	 * @param num2
	 * @return
	 */
	public static BigDecimal caltRate(Integer num1, Integer num2){
		BigDecimal n1 = new BigDecimal(num1);
		BigDecimal n2 = new BigDecimal(num2);
		BigDecimal n3 = new BigDecimal("100");

		BigDecimal rate = (n1.divide(n2, 4, BigDecimal.ROUND_HALF_UP)).multiply(n3);

		return rate;
	}

	/**
	 * nullをゼロに変換する
	 * @param obj
	 * @return
	 */
	public static Long n2z(Object obj) {
		if(null == obj) return 0L;
		try {
			return new Long(obj.toString());
		} catch (Exception e) {
			return 0L;
		}
	}
/*
	*//**
	 * 新規客を集計
	 * @return
	 *//*
	public List<VisitCustomerAnalyzeDto> getFirstVisitAnalyzeList(){
		List<VisitCustomerAnalyzeDto> firstVisitAnalyzeList = new ArrayList<VisitCustomerAnalyzeDto>();
		firstVisitAnalyzeList = VisitCustomerAnalyzeDao.selectFirstVisitAnalyze();
		return firstVisitAnalyzeList;
	}*/
	/**
	 * 今月か？
	 *  今月:true
	 *  今月以外:false
	 */
	public boolean isThisMonth(Integer year, Integer month){
		if(year == null)return false;
		if(month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == year && GrDate.getNowMonth() == month;
	}



}
