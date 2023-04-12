/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 年月の選択 ページクラス
 *
 * @author ootsubo
 *
 */
public class Hmmk01020Page extends Hmmk010Page {

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	
	/**
	 * カレンダーページテキスト編集エリア
	 */
	@PageScope
	public String reservationCalenderPageText;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 予約年月日リスト
	 */
	@PageScope
	public List<FormListDto> reservationDateYMItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk01020Logic hmmk01020Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return
	 * @throws Exception
	 */
	public Class<Hmmk01020Page> initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01020Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if( "".equals( this.tantouId ) ) {
			this.tantouId = null;
		}

		// 予約対象年月リストを設定
		if( this.reservationDateYMItems == null ) {
			this.reservationDateYMItems = this.hmmk01020Logic.getReservationDateFormList( this.kokyakuLoginDto.getCompanyCd(), this.officeCd, GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR") );
		}

		if (this.tantouId != null) {

    		// 担当者がヘルプの場合、予約対象年月リストを絞る
    		this.reservationDateYMItems = this.hmmk01020Logic.getHelpReservationDateFormList(
    				  this.kokyakuLoginDto.getCompanyCd()
    				, this.officeCd
    				, this.tantouId
    				, this.reservationDateYMItems);
		}

		// 予約日にリストの一番上の日付を設定
		if( this.reservationDateYM == null ) {
			if (this.reservationDateYMItems != null && this.reservationDateYMItems.size() > 0) {
				this.reservationDateYM = GrDate.cnvStr2Timestamp(this.reservationDateYMItems.get(0).getValue(), "yyyy/MM");
			}
		}
		
		return null;
	}

	/**
	 * 描画前メソッド
	 * @return
	 */
	public Class<Hmmk01020Page> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		// ログインしたお客様の会社と選択された店舗番号で文言を取得する。
		ReservationTextManagementDto reservationTextManagementDto = hmmk01020Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
		reservationCalenderPageText = reservationTextManagementDto.getReservationCalenderPageText();

		return null;
	}

	/**
	 * 日時選択ページへ遷移
	 * @return
	 * @throws ParseException 
	 */
	public Class<? extends HmmkPage> doSearch() throws ParseException {
		
		if (this.customizeHotyogaFlg) {
			return Hmmk01021Page.class;
		}
		return Hmmk01016Page.class;
	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinute() {

		int h = 0;
		int m = 0;

		if (this.serviceTotalTime != null) {

			Timestamp ts = GrDate.calendarToTimestamp(this.serviceTotalTime);

			h = Integer.parseInt(GrDate.timestampToStr(ts, "H"));
			m = Integer.parseInt(GrDate.timestampToStr(ts, "m"));

		}

		return h*60 + m;
	}

	
	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinuteMonthlyMembership() {

		int h = 0;
		int m = 0;

		if (this.serviceTotalTime != null) {

			Timestamp ts = GrDate.calendarToTimestamp(this.serviceTotalTime);

			h = Integer.parseInt(GrDate.timestampToStr(ts, "H"));
			m = Integer.parseInt(GrDate.timestampToStr(ts, "m"));

		}

		return h*60 + m;
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 予約カレンダー画面テキスト編集が空欄じゃない場合は「true」、それ以外は「false」を戻す
	 * @return
	 */
	public boolean isReservationCalenderPageTextDisp() {

		return (!GrStr.isBlank(this.reservationCalenderPageText)) ? true : false;
	}
}
