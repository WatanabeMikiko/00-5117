/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.hm.web.hmmk.hmmk001.Hmmk00101Page;
import jp.co.groony.util.GrDate;

/**
 * 予約受付ページ スーパークラス
 *
 * @author kakuta
 *
 */
public class Hmmk010Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * オフィス名称
	 */
	@SubapplicationScope
	public String officeName;

	/**
	 * 予約年月
	 */
	@SubapplicationScope
	@Required(target="doSearch")
	@TimestampConverter(pattern="yyyy/MM")
	public Timestamp reservationDateYM;

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@Required(target="doSerch")
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 予約希望日時(OMGカスタマイズ)
	 */
	@SubapplicationScope
	public Timestamp preferredDate;

	/**
	 * 担当者ID
	 */
	@SubapplicationScope
	public String tantouId;

	/**
	 * 担当者名称
	 */
	@SubapplicationScope
	public String tantouName;

	/**
	 * 予約DTO
	 */
	@SubapplicationScope
	public ReservationDto reservationDto;

	/**
	 * サービス
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> serviceItems;

	/**
	 * サービス（チケット）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> serviceItemsTickets;

//	/**
//	 * サービス
//	 */
//	@SubapplicationScope
//	public List<ReservationDetailsDto> serviceMonthlyMembershipItems;

	/**
	 * 予約商品グループ単位リスト
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems;

	/**
	 * コースチケット単位の商品リスト
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> rsvCourseTicketItems;

	/**
	 * Product list by monthly membership fee payment
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> rsvMonthlyMembershipFeePaymentItems;

	///////////////////////OMGカスタマイズ
	/**
	 * 予約オプション商品グループ単位の商品リスト
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> optGoodsGroupDtoItems;

	/**
	 * 予約商品グループ単位リストのコピー
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> copyGoodsGroupDtoItems;

	/**
	 * チェックボックス用 予約商品グループリスト
	 */
	@SubapplicationScope
	public List<SelectBoxDto> checkGoodsGroupItems;
	/**
	 * チェックボックス用 オフィスコード(変更チェック)
	 */
	@SubapplicationScope
	public Integer chkboxOfficeCd;


	/**
	 * サービス料金合計
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0円")
	public int serviceTotalPrice;

	/**
	 * 金額会計時に入力商品有り
	 */
	@SubapplicationScope
	public boolean priceInputFlg;

	/**
	 * サービス総作業時間
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="HH時間mm分")
	public Calendar serviceTotalTime;

	/**
	 * サービス総作業時間（チケット）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="HH時間mm分")
	public Calendar serviceTotalTimeTickets;

	/**
	 * サービス総作業時間（月会費チケット）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="HH時間mm分")
	public Calendar serviceTotalTimeMMTickets;

	/**
	 * 一番早い営業開始時刻
	 */
	@SubapplicationScope
	public Time fastOpenTime;

	/**
	 * 一番遅い営業終了時刻(終了時刻が翌日であることを考慮していない)
	 */
	@SubapplicationScope
	public Time lateCloseTime;

	/**
	 * 一番早い営業開始時刻(Calendar)
	 */
	@SubapplicationScope
	public Calendar calFastOpenTime;

	/**
	 * 一番遅い営業終了時刻(Calendar)(終了時刻が翌日であることを考慮済み)
	 */
	@SubapplicationScope
	public Calendar calLateCloseTime;

	/**
	 * 翌日営業終了フラグ
	 */
	@SubapplicationScope
	public boolean nextDayCloseFlag = false;

	/**
	 * 予約空き時間検索の開始時刻(Calendar)
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd HH:mm")
	public Calendar calSerchStartTime;

	/**
	 * 予約空き時間検索の終了時刻(Calendar)
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd HH:mm")
	public Calendar calSerchEndTime;

	/**
	 * 日付選択初期表示フラグ
	 */
	@SubapplicationScope
	public boolean initialFlg = false;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=400, target="doHmmk01019")
	public String rsvBikou;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * コースチケットフラグ
	 */
	@SubapplicationScope
	public boolean courseTicketFlg;

	/**
	 * コースチケット選択フラグ
	 */
	@SubapplicationScope
	public boolean ticketsSelectedFlg;

	/**
	 * monthly membership fee payment selection flag
	 */
	@SubapplicationScope
	public boolean monthlyMembershipFeePaymentSelectedFlg;

	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	/**
	 * 販売済みコースチケット
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDto> salesCourseTicketsDtoItems;
	@SubapplicationScope
	public int salesCourseTicketsDtoIndex;

	/**
	 * 販売済みコースチケット明細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;

	/**
	 * 販売済みコースチケット明細リスト
	 */
	@SubapplicationScope
	public ArrayList<List<SalesCourseTicketsDetailsDto>> salesCourseTicketsDetailsDtoItemsList;

	/**
	 * sold sales monthly membership fee payment
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems;

	@SubapplicationScope
	public int salesMonthlyMembershipFeePaymentDtoIndex;

	/**
	 * sold monthly membership fee tickets details list
	 */
	@SubapplicationScope
	public ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>> salesMonthlyMembershipFeeTicketsDtoItemsList;

	/**
	 * Selected SalesMonthlyMembershipFeeTickets details
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems;

	/**
	 * Selected SalesMonthlyMembershipFeeTickets details
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems;

	/**
	 * hmml01001スキップフラグ
	 */
	@SubapplicationScope
	public boolean hmml01001SkipFlg;

	/**
	 * サービス料金合計（総額表示）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPriceIncludeTax;

	/**
	 * LiveMembers商品価格消費税区分
	 */
	@SubapplicationScope
	public String lmGoodsDispTaxKbn;

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 予約詳細画面遷移
	 * @return
	 */
	public Class<?> doHmmk01005() {

		return Hmmk01005Page.class;
	}

	/**
	 * 予約取消確認画面遷移
	 * @return
	 */
	public Class<?> doHmmk01006() {

		return Hmmk01006Page.class;
	}

	/**
	 * メニュー画面遷移
	 * @return
	 */
	public Class<?> doHmmk00101() {

		return Hmmk00101Page.class;
	}


/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * 予約年月日の曜日
	 * @return
	 */
	public String getReservationDateWeek() {
		return GrDate.getDayOfWeek(this.reservationDate);
	}

	/**
	 * 商品価格表示が税抜きならtrue
	 * @return
	 */
	public boolean isGoodsPriceTax() {
		if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)){
			return true;
		}else  {
			return false;
		}
	}

}
