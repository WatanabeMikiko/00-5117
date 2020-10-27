/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;

/**
 *
 * 予約単位時間 ページ
 *
 */
public class Hmma09023Page extends Hmma090Page  {
	
	/**
	 * Logger
	 */
	@SuppressWarnings("unused")
	private static Logger logger = Logger.getLogger(Hmma09023Page.class);

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer selectOffice;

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

	/**
	 * オンタイムから予約不可時間
	 */
	@PageScope
	@Required(target="doUpdateReservationImpossibleOnTime")
	@LongRange(target="doUpdateReservationImpossibleOnTime", minimum = 0, maximum = 23)
	public Integer reservationImpossibleOnTime;

	/*----------------------------------------------*/
	/* 更新用保持リスト								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 削除リスト									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09023";

	/**
	 * 画面ロジック
	 */
	public transient Hmma09023Logic hmma09023Logic;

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

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09023Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09023Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//営業時間・営業切替時間・定休日の設定
		this.format();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}

	/**
	 * 初期化処理
	 */
	public void format(){

		//店舗名
		this.officeName = this.hmma09023Logic.officeDao.selectById(this.selectOffice).getOfName();
		
		//POS管理取得
		PosSystemManageDto psm = this.hmma09023Logic.getPosSystemManage(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);

		//予約単位時間
		if(psm != null && psm.getPsmReservationUnitTime() != null){
			this.reservationUnitTime = psm.getPsmReservationUnitTime();
		}else{
			this.reservationUnitTime = 5;
		}
	}

	/**
	 * TimeをTimestampに変換する。
	 *
	 * @param time
	 * @return 日時文字列
	 */
	public Timestamp timeToTimestamp(Time time) {

		if (time == null) {
			return null;
		}
		return new Timestamp(time.getTime());

	}

	/**
	 * 予約単位時間更新
	 * @return
	 */
	public Class doUpdateReservationUnitTime() {
		
		this.hmma09023Logic.updateReservationUnitTime(this.getHansokuUserDto().getCompanyCd(), this.selectOffice, this.reservationUnitTime, this.getHansokuUserDto().getHaUserId());
		
		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1926");
		
		return null;
	}

	/*----------------------------------------------*/
	/* メソッド										*/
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
