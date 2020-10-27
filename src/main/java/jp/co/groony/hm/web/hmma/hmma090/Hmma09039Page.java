/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.IntegerConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;

/**
 *
 * 当月内予備日数(一括設定) ページ
 *
 */
public class Hmma09039Page extends Hmma090Page  {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;
	/**
	 * 当月内予備日数
	 */
	@PageScope
	@Required(target="doUpdate")
	@LongRange(target="doUpdate", minimum = 0, maximum = 30)
	@IntegerConverter(target="doUpdate")
	public Integer preliminaryDays;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09039";
	/**
	 * 画面ロジック
	 */
	public transient Hmma09039Logic hmma09039Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.officeName = this.hmma09039Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.format();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09039Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}
	/**
	 * 初期化処理
	 *
	 */
	public void format(){

		//予約受付時間
		this.preliminaryDays = 0;
		
	}

	/**
	 * 当月内予備日数設定
	 * @return
	 */
	public Class doUpdate() {
		
		this.hmma09039Logic.updateReservationImpossibleOnTime(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), this.preliminaryDays, this.getHansokuUserDto().getHaUserId());
		
		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1987");
		
		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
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
}
