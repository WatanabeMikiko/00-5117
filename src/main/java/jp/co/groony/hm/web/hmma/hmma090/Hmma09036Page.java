/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author shimajiri
 *
 */
public class Hmma09036Page extends Hmma090Page{

	/*-----------------------------------------------*/
	/*-画面メンバ									-*/
	/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09036";
	/**
	 * 画面ロジック
	 */
	public  Hmma09036Logic hmma09036Logic;
	/*-----------------------------------------------*/
	/*-画面入力項目									-*/
	/*-----------------------------------------------*/
	/**
	 * 月
	 */
	@PageScope
	@Required
	public String month;

	/**
	 * 月リスト
	 */
	@PageScope
	public List<FormListDto> monthItems;

	/*-----------------------------------------------*/
	/*-画面表示項目									-*/
	/*-----------------------------------------------*/
	/**
	 *
	 */
	@PageScope
	public String ofName;
	/**
	 *
	 */
	@PageScope
	public Integer office;

	/**
	 *
	 */
	@PageScope
	public int monthWeatherIndex;

	/**
	 *
	 */
	@PageScope
	public List<DateWeatherDto> monthWeatherItems;

	/**
	 *
	 */
	@PageScope
	public String monthWeatherrow;

	/**
	 * 月曜日付
	 */
	@PageScope
	public String monday;

	/**
	 * 火曜日付
	 */
	@PageScope
	public String tuesday;

	/**
	 * 水曜日付
	 */
	@PageScope
	public String wednesday;

	/**
	 * 木曜日付
	 */
	@PageScope
	public String thursday;

	/**
	 * 金曜日付
	 */
	@PageScope
	public String friday;

	/**
	 * 土曜日付
	 */
	@PageScope
	public String saturday;

	/**
	 * 日曜日付
	 */
	@PageScope
	public String sunday;

	/**
	 * 月曜天気
	 */
	@PageScope
	public String mondayWeather;

	/**
	 * 火曜天気
	 */
	@PageScope
	public String tuesdayWeather;

	/**
	 * 水曜天気
	 */
	@PageScope
	public String wednesdayWeather;

	/**
	 * 木曜天気
	 */
	@PageScope
	public String thursdayWeather;

	/**
	 * 金曜天気
	 */
	@PageScope
	public String fridayWeather;

	/**
	 * 土曜天気
	 */
	@PageScope
	public String saturdayWeather;

	/**
	 * 日曜天気
	 */
	@PageScope
	public String sundayWeather;

	/**
	 * 月曜天気表示フラグ
	 */
	@PageScope
	public boolean monImgFlg;

	/**
	 * 火曜天気表示フラグ
	 */
	@PageScope
	public boolean tueImgFlg;

	/**
	 * 水曜天気表示フラグ
	 */
	@PageScope
	public boolean wedImgFlg;

	/**
	 * 木曜天気表示フラグ
	 */
	@PageScope
	public boolean thuImgFlg;

	/**
	 * 金曜天気表示フラグ
	 */
	@PageScope
	public boolean friImgFlg;

	/**
	 * 土曜天気表示フラグ
	 */
	@PageScope
	public boolean satImgFlg;

	/**
	 * 日曜天気表示フラグ
	 */
	@PageScope
	public boolean sunImgFlg;

	/*-----------------------------------------------*/
	/*-メソッド										-*/
	/*-----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09036Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.monthItems = this.hmma09036Logic.getMonthList(this);
//		this.month = GrDate.getSysDateTimeStr("yyyy/MM");
		if (this.monthItems != null || this.monthItems.size() > 0) {
			this.month = this.monthItems.get(this.monthItems.size()-1).getValue();
		} else {
			this.month = GrDate.getSysDateTimeStr("yyyy/MM");
		}
		this.monthWeatherItems = this.hmma09036Logic.getDateWeather(this);
		this.ofName = this.hmma09036Logic.officeDao.selectById(office).getOfName();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09036Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
//		this.setAuthority();
		return null;
	}

	/**
	 *
	 * @author shimajiri;2010/07/27
	 * @return
	 * @throws Exception
	 */
	public Class doChangeMonth() throws Exception{

		this.monthWeatherItems = this.hmma09036Logic.getDateWeather(this);
		this.ofName = this.hmma09036Logic.officeDao.selectById(office).getOfName();
		return null;
	}

	/**
	 *
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class doHmma09035() {
		return Hmma09035Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * 日曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getsundayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getSundayWeather());
	}

	/**
	 * 月曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getmondayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getMondayWeather());
	}

	/**
	 * 火曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String gettuesdayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getTuesdayWeather());
	}

	/**
	 * 水曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getwednesdayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getWednesdayWeather());
	}

	/**
	 * 木曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getthursdayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getThursdayWeather());
	}

	/**
	 * 金曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getfridayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getFridayWeather());
	}

	/**
	 * 土曜天気イメージ
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getsaturdayWeatherImgSrc(){
		return this.hmma09036Logic.getWeatherImg(this.monthWeatherItems.get(this.monthWeatherIndex).getSaturdayWeather());
	}


}
