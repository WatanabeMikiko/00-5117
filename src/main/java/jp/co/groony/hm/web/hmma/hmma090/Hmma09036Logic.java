/**
 * 
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.WeatherDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.WeatherDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 天候詳細　ロジック
 * @author shimajiri
 *
 */
public class Hmma09036Logic extends Hmma090Logic {

	/**
	 * 
	 * @author shimajiri;2010/07/27
	 */
	public WeatherDao weatherDao;

	/**
	 * 
	 * @author shimajiri;2010/07/27
	 */
	public OfficeDao officeDao;
	
	/**
	 * 日付ごとの天気を求めて一週間ごとのリストにする。
	 */
	public List<DateWeatherDto> getDateWeather(Hmma09036Page page)throws Exception{
		String month = page.month;

		String strDate = month + "/01";
		String endDate = this.getEndDate(month);

		List<WeatherDto> weatherList = this.weatherDao.selectMonthWeather(page.getHansokuUserDto().getCompanyCd(),page.office,strDate,endDate);


		List<DateWeatherDto> dateWeatherList = new ArrayList<DateWeatherDto>();
		int cnt = 0;
		DateWeatherDto dateWeatherDto = new DateWeatherDto();
		
		Integer fastCd = Integer.parseInt(GrDate.getDayOfWeekNumber(GrDate.strToDate2(strDate)));
		//曜日毎に値の代入
		for(int cntWeek = 1;cntWeek < fastCd ;cntWeek++){
			switch (cntWeek) {
			case 1: 
				dateWeatherDto.setSunday("") ;
				dateWeatherDto.setSundayWeather("") ;
				dateWeatherDto.setSunImgFlg(false);
				break;
			case 2:
				dateWeatherDto.setMonday("") ;
				dateWeatherDto.setMondayWeather("") ;
				dateWeatherDto.setMonImgFlg(false);
				break;
			case 3:
				dateWeatherDto.setTuesday("") ;
				dateWeatherDto.setTuesdayWeather("") ;
				dateWeatherDto.setTueImgFlg(false);
				break;
			case 4:
				dateWeatherDto.setWednesday("") ;
				dateWeatherDto.setWednesdayWeather("") ;
				dateWeatherDto.setWedImgFlg(false);
				break;
			case 5:
				dateWeatherDto.setThursday("") ;
				dateWeatherDto.setThursdayWeather("") ;
				dateWeatherDto.setThuImgFlg(false);
				break;
			case 6:
				dateWeatherDto.setFriday("") ;
				dateWeatherDto.setFridayWeather("") ;
				dateWeatherDto.setFriImgFlg(false);
				break;
			case 7:
				dateWeatherDto.setSaturday("") ;
				dateWeatherDto.setSaturdayWeather("") ;
				dateWeatherDto.setSatImgFlg(false);
				break;
			}
			cnt++;
		}
		for(WeatherDto dto:weatherList){
			if(cnt == 0 ){
				dateWeatherDto = new DateWeatherDto();
			}
			switch (Integer.parseInt(GrDate.getDayOfWeekNumber(dto.getOpenDate()))){ 
			case 1: 
				dateWeatherDto.setSunday(GrDate.dateToStr(dto.getOpenDate(),"d")) ;
				dateWeatherDto.setSundayWeather(dto.getWeatherName()) ;
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setSunImgFlg(false);
				}else{
					dateWeatherDto.setSunImgFlg(true);
				}
				break;
			case 2:
				dateWeatherDto.setMonday(GrDate.dateToStr(dto.getOpenDate(),"d")) ;
				dateWeatherDto.setMondayWeather(dto.getWeatherName()) ;
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setMonImgFlg(false);
				}else{
					dateWeatherDto.setMonImgFlg(true);
				}
				break;
			case 3:
				dateWeatherDto.setTuesday(GrDate.dateToStr(dto.getOpenDate(),"d"));
				dateWeatherDto.setTuesdayWeather(dto.getWeatherName());
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setTueImgFlg(false);
				}else{
					dateWeatherDto.setTueImgFlg(true);
				}
				break;
			case 4:
				dateWeatherDto.setWednesday(GrDate.dateToStr(dto.getOpenDate(),"d")) ;
				dateWeatherDto.setWednesdayWeather(dto.getWeatherName()) ;
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setWedImgFlg(false);
				}else{
					dateWeatherDto.setWedImgFlg(true);
				}
				break;
			case 5:
				dateWeatherDto.setThursday(GrDate.dateToStr(dto.getOpenDate(),"d")) ;
				dateWeatherDto.setThursdayWeather(dto.getWeatherName()) ;
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setThuImgFlg(false);
				}else{
					dateWeatherDto.setThuImgFlg(true);
				}
				break;
			case 6:
				dateWeatherDto.setFriday(GrDate.dateToStr(dto.getOpenDate(),"d")) ;
				dateWeatherDto.setFridayWeather(dto.getWeatherName()) ;
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setFriImgFlg(false);
				}else{
					dateWeatherDto.setFriImgFlg(true);
				}
				break;
			case 7:
				dateWeatherDto.setSaturday(GrDate.dateToStr(dto.getOpenDate(),"d")) ;
				dateWeatherDto.setSaturdayWeather(dto.getWeatherName()) ;
				if(GrStr.isBlank(dto.getWeatherName())){
					dateWeatherDto.setSatImgFlg(false);
				}else{
					dateWeatherDto.setSatImgFlg(true);
				}
				break;
			}
			
			cnt++;
			if(cnt == 7 ){
				dateWeatherList.add(dateWeatherDto);
				cnt = 0;
				dateWeatherDto = null;
			}
		}
		if(dateWeatherDto!=null){
			dateWeatherList.add(dateWeatherDto);
		}
		
		return dateWeatherList;
	}

	/**
	 * selectタグの中身
	 * @return
	 */
	public List<FormListDto> getMonthList(Hmma09036Page page){
		List<FormListDto> list = new ArrayList<FormListDto>();

		// 2010/10/14 hamada add
		// 入力月以外を表示しないように変更
//		Date openDate = this.weatherDao.selectFastMonth(page.getHansokuUserDto().getCompanyCd(), page.office);
//		if(openDate == null ) openDate = GrDate.getSysDate();
//		Integer monthBetween = GrDate.getBetweenMonth(openDate, GrDate.getSysDate());
//		for(int cnt = 0;cnt <= monthBetween;cnt++){
//			list.add(new FormListDto(GrDate.dateToStr(GrDate.addMonth(openDate, cnt),"yyyy年MM月"),GrDate.dateToStr(GrDate.addMonth(openDate, cnt),"yyyy/MM")));
//		}		
		
		Date openDate[] = this.weatherDao.selectFastMonth(page.getHansokuUserDto().getCompanyCd(), page.office);
		if(openDate == null || openDate.length == 0) {
			list.add(new FormListDto(GrDate.dateToStr(GrDate.getSysDate(),"yyyy年MM月"),GrDate.dateToStr(GrDate.getSysDate(),"yyyy/MM")));
		} else {
			for (int cnt = 0; cnt < openDate.length ;cnt++) {
				list.add(new FormListDto(GrDate.dateToStr(openDate[cnt],"yyyy年MM月"),GrDate.dateToStr(openDate[cnt],"yyyy/MM")));
			}
		}
		return list;
	}
	/**
	 * 年月のみからその月の日付を求める
	 * @param month
	 * @return
	 * @throws Exception
	 */
	public String getEndDate(String month)throws Exception{

		if(month == null){
			return null;
		}
		Date addNextMonth = GrDate.addMonth(GrDate.strToDate2(month + "/01"),1);

		return GrDate.dateToStr(GrDate.addDate(addNextMonth, -1), "yyyy/MM/dd");
	}

	/**
	 * ダイナミックプロパティで画像ソース変更用
	 * @author shimajiri;2010/07/27
	 * @param weather
	 * @return
	 */
	public String getWeatherImg(String weather){
		if(GrStr.isBlank(weather)){
			return "";
		}
			
		String res = "";
		if(weather.equals("晴れ")){
			res = "../../../img/hmma/weather/hare.png";
		}else if(weather.equals("曇り")){
			res = "../../../img/hmma/weather/kumori.png";
		}else if(weather.equals("曇りのち晴れ")){
			res = "../../../img/hmma/weather/kumori_hare.png";
		}else if(weather.equals("晴れのち雨")){
			res = "../../../img/hmma/weather/hare_ame.png";
		}else if(weather.equals("雨")){
			res = "../../../img/hmma/weather/ame.png";
		}else if(weather.equals("曇りのち雪")){
			res = "../../../img/hmma/weather/kumori_yuki.png";
		}else if(weather.equals("雨のち晴れ")){
			res = "../../../img/hmma/weather/ame_hare.png";
		}else if(weather.equals("雨のち曇り")){
			res = "../../../img/hmma/weather/ame_kumori.png";
		}else if(weather.equals("雨のち雪")){
			res = "../../../img/hmma/weather/ame_yuki.png";
		}else if(weather.equals("雪のち晴れ")){
			res = "../../../img/hmma/weather/yuki_hare.png";
		}else if(weather.equals("雪のち曇り")){
			res = "../../../img/hmma/weather/yuki_kumori.png";
		}else if(weather.equals("雪のち雨")){
			res = "../../../img/hmma/weather/yuki_ame.png";
		}else if(weather.equals("雪")){
			res = "../../../img/hmma/weather/yuki.png";
		}else if(weather.equals("晴れのち曇り")){
			res = "../../../img/hmma/weather/hare_kumori.png";
		}else if(weather.equals("晴れのち雪")){
			res = "../../../img/hmma/weather/hare_yuki.png";
		}else if(weather.equals("曇りのち雨")){
			res = "../../../img/hmma/weather/kumori_ame.png";
		}
		
		return res;
	}

}
