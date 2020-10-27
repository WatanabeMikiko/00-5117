/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dao.CustomerPerJobDao;
import jp.co.groony.hm.dto.CustomerPerJobDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 必要人数の算出（時間帯別詳細） ロジック
 * @author shirokawa
 *
 */
public class Hmma02224Logic extends Hmma022Logic {
	
	/**
	 * 入客数データ情報DAO
	 */
	public SalesHeadCountDao salesHeadCountDao;
	
	/**
	 * 職種別一人当たり客数 DAO
	 */
	public CustomerPerJobDao customerPerJobDao;
	
	
	/**
	 * 営業開始時間から終了時間までのリストを作成
	 */
	public List<Integer> createTimeList(final Integer companyCd,final String weekCd,final Integer officeCd){
		
		//営業開始時間と営業終了時間の設定
		Integer staTime = 0;
		Integer endTime = 0;
		try{
			staTime = Integer.parseInt(GrDate.timeToStr(this.changeDateTimeDao.selectByIdToOfficeCd(companyCd,weekCd,officeCd).getCdtStartTime(),"HH"));
			//endTime = Integer.parseInt(GrDate.timeToStr(this.changeDateTimeDao.selectByIdToOfficeCd(companyCd,weekCd,officeCd).getCdtEndTime(),"HH"));
			endTime = (staTime - 1 < 0) ? staTime - 1 + 24 : staTime - 1;
		}catch(Exception e){
			//データがとれないときは24時間全て表示する（0時～23時）
			staTime = 0;
			endTime = 23;
		}
		
		//営業開始時間から営業終了時間までのリストを作成
		int addInt = staTime;
		List<Integer> timeItems = new ArrayList<Integer>();
		for(int i=0 ; i < 24 ; i++){
			if(addInt >= 24)addInt -= 24;
			timeItems.add(Integer.valueOf(addInt));
			if(addInt == endTime)break;
			addInt++;
		}
		return timeItems;
	}
	
	/**
	 * 時間帯別必要人数の表の作成
	 */
	public List<WidthTableDto> selectCustomerPerJobTableWtDto(
			final Integer companyCd,final Timestamp analyzeSta,final Timestamp analyzeEnd,final String weekCd,final Integer officeCd,final List<Integer> timeItems){
		
		//分析開始日から分析終了日までの休日を抜いた日数
		Integer days  
			= this.salesHeadCountDao.selectWeekCount(analyzeSta,analyzeEnd, Integer.parseInt(weekCd))
			- this.holidayDao.selHolidayListByBiteen(companyCd, officeCd, new Date(analyzeSta.getTime()), new Date(analyzeEnd.getTime()), "yyyy/MM/dd", Integer.parseInt(weekCd));		
		
		//分析期間中に営業日が無い場合、メッセージを表示しnullを返す。
		if(days <= 0){
			FacesMessageUtil.addInfoMessage("Iapp1224");
			return null;
		}
		
		//職種別一人当たり客数を取得
		List<CustomerPerJobDto> cpjItems = this.customerPerJobDao.selectByCompanyCdOfficeCd(companyCd,officeCd);
		
		//職種設定が無い場合、メッセージを表示しnullを返す。
		if(cpjItems.size() == 0){
			FacesMessageUtil.addInfoMessage("Iapp1225");
			return null;
		}
		
		//入客数を取得
		List<SalesHeadCountDto> shcItems = this.salesHeadCountDao.selectTimelyHeadCount(companyCd, officeCd, analyzeSta, analyzeEnd, weekCd);
		
		//分析期間中の入客数が0人の場合はnullを返す。
		if(shcItems.size() == 0){
			FacesMessageUtil.addInfoMessage("Iapp1226");
			return null;
		}
		

		//時間帯別最大入客数・平均入客数（表の最下行への設定用）
		WidthTableDto wtTotalMaxDto = new WidthTableDto();
		WidthTableDto wtTotalAvgDto = new WidthTableDto();
		
		//時間帯別最大入客数・平均入客数（上記DTO内への設定用）
		List<String> totalMaxItems = new ArrayList<String>();
		List<String> totalAvgItems = new ArrayList<String>();
		
		//時間帯別最大入客数・平均入客数（時間帯別必要人数の計算用）
		List<BigDecimal> maxList = new ArrayList<BigDecimal>();
		List<BigDecimal> avgList = new ArrayList<BigDecimal>();
		
		//時間帯別の最大入客数と平均入客数を求め、表の最下行のデータを作成する
		for(Integer time : timeItems){
			BigDecimal max = new BigDecimal(0);
			BigDecimal sum = new BigDecimal(0);
			for(SalesHeadCountDto schDto :shcItems){
				if(time.equals(Integer.valueOf(schDto.getTimely())) ){
					max = max.add(new BigDecimal(schDto.getHeadCntMax().intValue()));
					sum = sum.add(new BigDecimal(schDto.getHeadCntSum().intValue()));
				}
			}
			
			//計算用リストへ最大入客数と平均入客数を設定
			maxList.add(max);
			BigDecimal avg = sum.divide(new BigDecimal(days),1,BigDecimal.ROUND_HALF_UP);//合計を日数で割り平均を求める
			avgList.add(avg);
			
			//最大入客数と平均入客数の桁合わせと単位を設定し、DTO設定用リストに設定
			totalMaxItems.add(GrStr.fractionSpace(String.valueOf(max.floatValue()),1,"&nbsp;",false) + "人");
			totalAvgItems.add(GrStr.fractionSpace(String.valueOf(avg.floatValue()),1,"&nbsp;",false) + "人");
			
		}
		
		//最大入客数と平均入客数のタイトルを設定
		wtTotalMaxDto.setWtTitle("最大入客数");
		wtTotalAvgDto.setWtTitle("平均入客数");
		
		//最大入客数と平均入客数のリストを表の最下行への設定用DTOに設定
		wtTotalMaxDto.setWtDataItems(totalMaxItems);
		wtTotalAvgDto.setWtDataItems(totalAvgItems);
		
		
		//時間帯別必要人数（画面表示用）
		List<WidthTableDto> wtItems = new ArrayList<WidthTableDto>();
		
		//職種別処理（表の1行を作成）
		for(CustomerPerJobDto cpjDto : cpjItems){
			
			//職種別最大必要人数・平均必要人数（表への設定用）
			WidthTableDto wtMaxDto = new WidthTableDto();
			WidthTableDto wtAvgDto = new WidthTableDto();
			
			//職種別の必要最大人数と平均人数（上記DTOへの設定用）
			List<String> maxItems = new ArrayList<String>();
			List<String> avgItems = new ArrayList<String>();
			
			//時間帯別に必要最大入客数と平均入客数を対応客限度数で割り、必要人数を設定する
			for(int i=0 ; i < timeItems.size() ; i++){
				maxItems.add(GrStr.fractionSpace(String.valueOf(maxList.get(i).divide(new BigDecimal(cpjDto.getCpjLimit()),1,BigDecimal.ROUND_HALF_UP).floatValue()),1,"&nbsp;",false) + "人");
				avgItems.add(GrStr.fractionSpace(String.valueOf(avgList.get(i).divide(new BigDecimal(cpjDto.getCpjLimit()),1,BigDecimal.ROUND_HALF_UP).floatValue()),1,"&nbsp;",false) + "人");
			}
			
			//職種別のの必要最大人数と平均人数のタイトルを設定
			wtMaxDto.setWtTitle(cpjDto.getCpjJobName() + " 最大");
			wtAvgDto.setWtTitle(cpjDto.getCpjJobName() + " 平均");
			
			//必要最大人数と平均人数を表へ設定するためのDTOへ設定
			wtMaxDto.setWtDataItems(maxItems);
			wtAvgDto.setWtDataItems(avgItems);
			
			//画面表示用の時間帯別必要人数のリストへ追加
			wtItems.add(wtMaxDto);
			wtItems.add(wtAvgDto);
			
		}
		
		//最大入客数と平均入客数を画面表示用の時間帯別必要人数のリストへ追加
		wtItems.add(wtTotalMaxDto);
		wtItems.add(wtTotalAvgDto);
		
		return wtItems;
	}

}
