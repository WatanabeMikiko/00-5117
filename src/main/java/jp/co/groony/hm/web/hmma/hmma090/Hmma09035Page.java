/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.WeatherDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 天候設定
 * @author shimajiri
 *
 */
public class Hmma09035Page extends Hmma090Page{
	/*-----------------------------------------------*/
	/*-画面入力項目									-*/
	/*-----------------------------------------------*/
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date openDate;

	/**
	 * 天気リスト
	 */
	@PageScope
	public List<FormListDto> weatherCdItems;

	/**
	 * 天気コード
	 */
	@PageScope
	public String weatherCd;
	/*-----------------------------------------------*/
	/*-画面表示項目									-*/
	/*-----------------------------------------------*/
	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int officeIndex;

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<WeatherDto> officeItems;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 選択店舗
	 */
	@SubapplicationScope
	public Integer office;
	/*-----------------------------------------------*/
	/*-画面メンバ									-*/
	/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09035";
	/**
	 * 画面ロジック
	 */
	public  Hmma09035Logic hmma09035Logic;
	/*-----------------------------------------------*/
	/*-メソッド										-*/
	/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09035Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.openDate = GrDate.getSysDate();
		this.weatherCdItems = this.hmma09035Logic.getWeatherList();
		this.officeItems =
			this.hmma09035Logic.weatherDao.selectByWeatherToOffice(
					this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), openDate);

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09035Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 描画前処理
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
	 * @return
	 */
	public Class doSetWether() {
		this.hmma09035Logic.update(this);
		FacesMessageUtil.addInfoMessage("Iapp1906");
		return null;
	}

	public Class doChangeDay(){
		this.officeItems =
			this.hmma09035Logic.weatherDao.selectByWeatherToOffice(
					this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), openDate);

		return null;
	}

	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/
	/**
	 * 一覧表示
	 * @return
	 */
	public Class doShowWeather() {
		return Hmma09036Page.class;
	}

	/**
	 * マスタメンテに戻る
	 * @return
	 */
	public Class doHmma09000() {
		return Hmma09000Page.class;
	}

	/**
	 * 客席設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class doHmma09031() {
		return Hmma09031Page.class;
	}

	/**
	 * RF値設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class doHmma09032() {
		return Hmma09032Page.class;
	}

	/**
	 * 営業設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class doHmma09033() {
		return Hmma09033Page.class;
	}

	/**
	 * 自画面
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
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 *
	 */
	public String getOfficerowStyleClass(){
		return (this.officeIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 *
	 * @author shimajiri
	 * @return
	 */
	public String getdoShowWeatherOnclick(){
		return "dispfffffff("+this.officeIndex+");";
	}

	/**
	 * 天候詳細画面
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public String getshowLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09035Form:officeItems:" + this.officeIndex + ":doShowWeather');";
	}

}
