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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CustomerPerJobDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.CustomerPerJobDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;

/**
 * 曜日別一時間あたりの必要人数の算出
 * @author shimajiri
 *
 */
public class Hmma02202Logic extends Hmma022Logic {
	
	
	/**
	 * 入客数データ情報DAO
	 */
	public SalesHeadCountDao salesHeadCountDao;
	
	/**
	 * 汎用マスタTBL Dao
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * 職種別一人当たり客数 DAO
	 */
	public CustomerPerJobDao customerPerJobDao;
	
	
	/**
	 * 期間付き売上高合計をselect
	 */
	public List<String> selectCustomerJobName(Hmma02202Page page){
		List<CustomerPerJobDto> cpjList = this.selectCustomerPerJob(page);
		ArrayList<String> cpjArray = new ArrayList<String>();
		for(int i = 0;i< cpjList.size();i++){
			cpjArray.add(cpjList.get(i).getCpjJobName());
		}
		List<String> selectCpj = cpjArray;
		return selectCpj;
	}

	/**
	 * 期間付き売上高合計をselect
	 */
	public List<CustomerPerJobDto> selectCustomerPerJob(Hmma02202Page page){
		
		return this.customerPerJobDao.selectByCompanyCdOfficeCd(page.getHansokuUserDto().getCompanyCd() ,Integer.valueOf(111));
	}
	
	/**
	 * 曜日一覧取得
	 */
	public List<HanyouMastDto> selectWeekList(final Integer companyCd,final Timestamp analyzeSta,final Timestamp analyzeEnd,final Integer officeCd){
		
		//曜日一覧取得
		List<HanyouMastDto> weekItems = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_WEEK_CD);
		
		//分析開始日から分析終了日までの休日を抜いた日数を汎用マスタの予備項目番号に設定
		for(HanyouMastDto weekDto : weekItems){
			Integer days 
				= this.salesHeadCountDao.selectWeekCount(analyzeSta,analyzeEnd, Integer.parseInt(weekDto.getItemCd()))
				- this.holidayDao.selHolidayListByBiteen(companyCd,officeCd, new Date(analyzeSta.getTime()), new Date(analyzeEnd.getTime()), "yyyy/MM/dd", Integer.parseInt(weekDto.getItemCd()));	
			weekDto.setColNum(days.toString());
		}
		
		return weekItems;
		
	}
	
	
	/**
	 * 曜日別必要人数の表の作成
	 */
	public List<WidthTableDto> selectCustomerPerJobTableWtDto(
			final Integer companyCd,final Timestamp analyzeSta,final Timestamp analyzeEnd,final Integer officeCd,final List<HanyouMastDto> weekItems){
				
		//職種別一人当たり客数を取得
		List<CustomerPerJobDto> cpjItems = this.customerPerJobDao.selectByCompanyCdOfficeCd(companyCd,officeCd);
		
		//職種設定が無い場合、メッセージを表示しnullを返す。
		if(cpjItems.size() == 0){
			FacesMessageUtil.addInfoMessage("Iapp1225");
			return null;
		}
		
		//入客数を取得
		List<SalesHeadCountDto> shcItems = this.salesHeadCountDao.selectWeekHeadCount(companyCd, officeCd, analyzeSta, analyzeEnd);
		
		//分析期間中の入客数が0人の場合はnullを返す。
		if(shcItems.size() == 0){
			FacesMessageUtil.addInfoMessage("Iapp1226");
			return null;
		}
		
		
		//曜日別最大入客数・平均入客数（表の最下行への設定用）
		WidthTableDto wtTotalMaxDto = new WidthTableDto();
		WidthTableDto wtTotalAvgDto = new WidthTableDto();
		
		//曜日別最大入客数・平均入客数（上記DTO内への設定用）
		List<String> totalMaxItems = new ArrayList<String>();
		List<String> totalAvgItems = new ArrayList<String>();
		
		//曜日別最大入客数・平均入客数（曜日別必要人数の計算用）
		List<BigDecimal> maxList = new ArrayList<BigDecimal>();
		List<BigDecimal> avgList = new ArrayList<BigDecimal>();
		
		//曜日別の最大入客数と平均入客数を求め、表の最下行のデータを作成する
		for(HanyouMastDto weekDto : weekItems){
			//営業日の日数が0以外の曜日に値を設定する
			if(Integer.valueOf(weekDto.getColNum()).intValue() != 0){
				BigDecimal max = new BigDecimal(0);
				BigDecimal sum = new BigDecimal(0);
				for(SalesHeadCountDto schDto :shcItems){
					if(weekDto.getItemCd().equals(schDto.getWeekCd()) ){
						max = max.add(new BigDecimal(schDto.getHeadCntMax().intValue()));
						sum = sum.add(new BigDecimal(schDto.getHeadCntSum().intValue()));
					}
				}
				//計算用リストへ最大入客数と平均入客数を設定
				maxList.add(max);
				BigDecimal avg = sum.divide(new BigDecimal(weekDto.getColNum()),1,BigDecimal.ROUND_HALF_UP);//合計を日数で割り平均を求める
				avgList.add(avg);
				
				//最大入客数と平均入客数の桁合わせと単位を設定し、DTO設定用リストに設定
				totalMaxItems.add(GrStr.fractionSpace(String.valueOf(max.floatValue()),1,"&nbsp;",false) );
				totalAvgItems.add(GrStr.fractionSpace(String.valueOf(avg.floatValue()),1,"&nbsp;",false) );
			}else{
				maxList.add(null);
				avgList.add(null);
				
				//営業日が0の曜日の場合、最大入客数と平均入客数に"-"を設定
				totalMaxItems.add("<div align=\"center\">-</div>");
				totalAvgItems.add("<div align=\"center\">-</div>");
			}
		}
		
		//最大入客数と平均入客数のタイトルを設定
		wtTotalMaxDto.setWtTitle("最大入客数");
		wtTotalAvgDto.setWtTitle("平均入客数");
		
		//最大入客数と平均入客数のリストを表の最下行への設定用DTOに設定
		wtTotalMaxDto.setWtDataItems(totalMaxItems);
		wtTotalAvgDto.setWtDataItems(totalAvgItems);
		
		//曜日別必要人数（画面表示用）
		List<WidthTableDto> wtItems = new ArrayList<WidthTableDto>();
		
		//職種別処理（表の1行を作成）
		for(CustomerPerJobDto cpjDto : cpjItems){
			
			//職種別最大必要人数・平均必要人数（表への設定用）
			WidthTableDto wtMaxDto = new WidthTableDto();
			WidthTableDto wtAvgDto = new WidthTableDto();
			
			//職種別の必要最大人数と平均人数（上記DTOへの設定用）
			List<String> maxItems = new ArrayList<String>();
			List<String> avgItems = new ArrayList<String>();
			
			//曜日別に必要最大入客数と平均入客数を対応客限度数で割り、必要人数を設定する
			for(int i=0 ; i < weekItems.size() ; i++){
				//営業日の日数が0以外の曜日に値を設定する
				if(Integer.valueOf(weekItems.get(i).getColNum()).intValue() != 0){
					maxItems.add(GrStr.fractionSpace(String.valueOf(maxList.get(i).divide(new BigDecimal(cpjDto.getCpjLimit()),1,BigDecimal.ROUND_HALF_UP).floatValue()),1,"&nbsp;",false));
					avgItems.add(GrStr.fractionSpace(String.valueOf(avgList.get(i).divide(new BigDecimal(cpjDto.getCpjLimit()),1,BigDecimal.ROUND_HALF_UP).floatValue()),1,"&nbsp;",false));
				}else{
					//営業日が0の曜日の場合、最大入客数と平均入客数に"-"を設定
					maxItems.add("<div align=\"center\">-</div>");
					avgItems.add("<div align=\"center\">-</div>");
				}
			}
			
			//職種別の必要最大人数と平均人数のタイトルを設定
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
