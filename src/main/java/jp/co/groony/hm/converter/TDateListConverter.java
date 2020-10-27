package jp.co.groony.hm.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.ConverterException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.component.html.THtmlSelectOneMenu;
import org.seasar.teeda.extension.convert.TDateTimeConverter;

/**
 * 日付のリスト3つからデータを回収して設定するコンバーター
 * アノテーションは@DateListConverter
 *  ※リストに値は設定しません
 *  yearId,monthId,dayIdは必須です。
 * @author shirokawa
 */
public class TDateListConverter extends TDateTimeConverter{

	private String yearId;
	private String monthId;
	private String dayId;

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value)throws ConverterException {

		if(GrStr.isBlank(this.getPattern())){
			this.setPattern(HmConst.FORMAT_YYYYMMDD);
		}

		String dateStr = this.getPattern();

		String year = "";
		if(!GrStr.isBlank(this.yearId)){
			UIComponent yearUic = component.findComponent(this.yearId);
			if(yearUic != null && yearUic instanceof THtmlSelectOneMenu){
				THtmlSelectOneMenu yearThsom = (THtmlSelectOneMenu)yearUic;
				if(yearThsom.getValue() != null && !yearThsom.getValue().equals(0)){
					year = yearThsom.getValue().toString();
				}
			}
		}
		dateStr = dateStr.replace("yyyy", year);

		String month = "";
		if(!GrStr.isBlank(this.monthId)){
			UIComponent monthUic = component.findComponent(this.monthId);
			if(monthUic != null && monthUic instanceof THtmlSelectOneMenu){
				THtmlSelectOneMenu monthThsom = (THtmlSelectOneMenu)monthUic;
				if(monthThsom.getValue() != null && !monthThsom.getValue().equals(0)){
					month = monthThsom.getValue().toString();
				}
			}
		}
		dateStr = dateStr.replace("MM", month);

		String day = "";
		if(!GrStr.isBlank(this.dayId)){
			UIComponent dayUic = component.findComponent(this.dayId);
			if(dayUic != null && dayUic instanceof THtmlSelectOneMenu){
				THtmlSelectOneMenu dayThsom = (THtmlSelectOneMenu)dayUic;
				if(dayThsom.getValue() != null && !dayThsom.getValue().equals(0)){
					day = dayThsom.getValue().toString();
				}
			}
		}
		dateStr = dateStr.replace("dd", day);

		if(this.getPattern().replace("yyyy", "").replace("MM", "").replace("dd", "").equals(dateStr))dateStr = null;

		return super.getAsObject(context, component, dateStr);
	}

	/**
	 * @return yearId
	 */
	public String getYearId() {
		return yearId;
	}

	/**
	 * @param yearId セットする yearId
	 */
	public void setYearId(String yearId) {
		this.yearId = yearId;
	}

	/**
	 * @return monthId
	 */
	public String getMonthId() {
		return monthId;
	}

	/**
	 * @param monthId セットする monthId
	 */
	public void setMonthId(String monthId) {
		this.monthId = monthId;
	}

	/**
	 * @return dayId
	 */
	public String getDayId() {
		return dayId;
	}

	/**
	 * @param dayId セットする dayId
	 */
	public void setDayId(String dayId) {
		this.dayId = dayId;
	}


}
