/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;

/**
 *
 * 座席・営業時間・休日メンテナンス
 * @author shimajiri
 *
 */
public class Hmma09027Page extends Hmma090Page  {

	/**
	 * 選択されている年
	 */
	@PageScope
	public boolean yearSelected;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 予約単位時間
	 */
	@PageScope
	public Integer reservationUnitTime;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09027";
	/**
	 * 画面ロジック
	 */
	public transient Hmma09027Logic hmma09027Logic;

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

		//店舗名設定
		this.officeName = this.hmma09027Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.format();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09027Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
//		たまに取れないときがあるのでセッションオブジェクトの再設定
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

		//予約単位時間
		this.reservationUnitTime = 5;
	}
	/**
	 * 予約単位時間更新
	 * @return
	 */
	public Class doUpdateReservationUnitTime() {
		
		this.hmma09027Logic.updateReservationUnitTime(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), this.reservationUnitTime, this.getHansokuUserDto().getHaUserId());
		
		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1926");
		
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
