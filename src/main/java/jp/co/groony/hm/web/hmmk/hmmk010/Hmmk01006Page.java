/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;

import javax.annotation.Resource;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;

/**
 * 予約取消確認
 *
 * @author kakuta
 *
 */
public class Hmmk01006Page extends Hmmk010Page {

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
	public String goodsName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 予約削除後、メール送信中の例外発生通知フラグ
	 */
	@RedirectScope
	public boolean mailSendFailFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01006Logic hmmk01006Logic;

	/**
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmmk01006Page.class);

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
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01006Logic.getReservationTextManagementDto(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		this.JudgmentCustomizeCompany();

		//店舗名
		this.officeName = this.reservationDto.getOfName();
		//年月日
		this.reservationDate = this.reservationDto.getReservationDate();
		//担当ID
		this.tantouId = this.reservationDto.getTantouId();
		//担当者
		if (this.tantouId == null || "".equals( this.tantouId )) {
			if (!this.customizeCompany) {
				this.tantouName = Hmmk010Logic.NONE_STAFF_NAME;
			} else {
				this.tantouName = Hmmk010Logic.NONE_STAFF_NAME_CUSTOMIZE;
			}
		} else {
			this.tantouName = this.reservationDto.getTantouName();
		}
		//予約時間
		this.reservationStartTime = this.reservationDto.getReservationStartTime();
		this.reservationEndTime = this.reservationDto.getReservationEndTime();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		return null;
	}

	/**
	 * 予約取消完了画面遷移
	 * @return
	 * @throws Exception
	 */
	public Class doHmmk01007() throws Exception {

		//予約取消・メール送信
		try {
			this.hmmk01006Logic.cancelReservation(this, this.kokyakuLoginDto);
			this.mailSendFailFlg = false;
		} catch(Exception e) {
			this.mailSendFailFlg = true;
		}

		return Hmmk01007Page.class;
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
}
