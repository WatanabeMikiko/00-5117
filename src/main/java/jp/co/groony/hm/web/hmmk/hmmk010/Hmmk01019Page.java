/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.io.IOException;
import java.sql.Timestamp;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrStr;

/**
 * ご予約 予約完了 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01019Page extends Hmmk010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;					// Teedaが設定

	/**
	 * 予約メール事前通知日数（アイテム名）
	 */
	@PageScope
	public String kyaReservationMailDaysDisp;

	@PageScope
	public String reservationCompletePageText;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 予約登録後、メール送信中の例外発生通知フラグ
	 */
	@PageScope
	public boolean mailSendFailFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01019Logic hmmk01019Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01019Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		//担当者
		if ((this.tantouName == null || "".equals(this.tantouName)) && this.reservationDto != null) {
			if(this.reservationDto.isNominateFlg()) {
				this.tantouName = this.reservationDto.getTantouName();
			}else {
				this.tantouName = null;
			}
		}
		//開始時間
		this.reservationStartTime = this.reservationDto.getReservationStartTime();
		//終了時間
		this.reservationEndTime = this.reservationDto.getReservationEndTime();

		//予約メール事前通知日数（アイテム名）
		this.kyaReservationMailDaysDisp = this.hmmk01019Logic.getKyaReservationMailDaysDisp(this.kokyakuLoginDto.getKokyakuCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		// ログインしたお客様の会社と店舗番号で文言を取得する。
		// メール送信失敗時は専用の文言を使用する
		if (true == this.mailSendFailFlg) {
			reservationCompletePageText = FacesMessageUtil.getSummary("Wapp0025", null);
		}
		else {
			ReservationTextManagementDto reservationTextManagementDto = hmmk01019Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
			if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
			reservationCompletePageText = reservationTextManagementDto.getReservationCompletePageText();
		}

		return null;
	}

	/**
	 * 予約受付リンク
	 * @return
	 */
	public String getdoHmmk01013Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk010/hmmk01013.html" + this.getUrlParam();
	}

	/**
	 * true 要望が未登録
	 * @return
	 */
	public boolean isNullRsvBikou() {

		return GrStr.isBlank(rsvBikou);

	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 会員情報編集リンク
	 * @return
	 */
	public String getdoHmmk00401Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk004/hmmk00401.html" + this.getUrlParam();
	}
}
