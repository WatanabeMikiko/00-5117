/**
 * 
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.WeatherDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.WeatherDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 天候設定　ロジック
 * @author shimajiri
 *
 */
public class Hmma09035Logic extends Hmma090Logic {

	/**
	 * 汎用マスタTBL Dao
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * 天候TBL Dao
	 */
	public WeatherDao weatherDao;

	/**
	 * 更新メソッド
	 */
	public void update(Hmma09035Page page){

		for(WeatherDto dto:page.officeItems){

			WeatherDto weatherDto = this.weatherDao.selectById(page.getHansokuUserDto().getCompanyCd(), dto.getOfficeCd(), page.openDate);

			if(dto.getWeatherCd()!= null){
				if(weatherDto == null){
					weatherDto = new WeatherDto();
					weatherDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					weatherDto.setOfficeCd(dto.getOfficeCd());
					weatherDto.setOpenDate(page.openDate);
					weatherDto.setWeatherCd(dto.getWeatherCd());
					weatherDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
					try{
						this.weatherDao.insert(weatherDto);
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				}else{
					weatherDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					weatherDto.setWeatherCd(dto.getWeatherCd());
					try{
						this.weatherDao.update(weatherDto);
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				}
			}
		}
	}

	/**
	 * selectタグの中身
	 * @return
	 */
	public List<FormListDto> getWeatherList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		List<HanyouMastDto> weatherList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_POS_WEATHER);

		//初回売上データ取得
		//初回売上データの1日を取得
		for( HanyouMastDto dto:weatherList ){
			//初回～現年までの年リスト取得
			final FormListDto fldto = new FormListDto(dto.getItemName(),dto.getItemCd());
			formList.add(fldto);

		}

		return formList;
	}
}
