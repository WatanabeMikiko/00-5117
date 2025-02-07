/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約関連画面 スーパークラス
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ReservationAccompanyLmDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 予約関連画面 スーパークラス
 *
 * @author abe
 *
 */
public abstract class Hmml010Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * オフィス名称
	 */
	@SubapplicationScope
	public String officeName;

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp reservationDate;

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
	 * 担当者名称 フリガナ
	 */
	@SubapplicationScope
	public String tantouNameFurigana;

	/**
	 * 担当者画像パス
	 */
	@SubapplicationScope
	public String tantouImagePath;

	/**
	 * 担当者データディレクトリ
	 */
	@SubapplicationScope
	public String tantouDataDir;

	/**
	 * 予約開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 予約終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 予約詳細リスト
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> reservationDetailsList;

	/**
	 * サービス総作業時間
	 */
	@SubapplicationScope
	public Calendar serviceTotalTime;

	/**
	 * サービス料金合計
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPrice;

	/**
	 * サービス料金合計（総額表示）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPriceIncludeTax;

	/**
	 * サービス(商品グループ)
	 */
//	@SubapplicationScope
//	public List<GoodsGroupDto> goodsGroupItems;

	/**
	 * 予約商品グループ単位の商品リスト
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

	/**
	 * 未定の商品リスト
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> rsvMiteiItems;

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
	 * sold monthly membership fee tickets list
	 */
	@SubapplicationScope
	public ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>> salesMonthlyMembershipFeeTicketsDtoItemsList;

	/**
	 * FIX IT
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems;

	/**
	 * 予約通常商品グループ単位の商品リスト(OMG用)
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> regGoodsGroupDtoItems;

	/**
	 * 予約オプション商品グループ単位の商品リスト(OMG用)
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> optGoodsGroupDtoItems;

	/**
	 * 商品グループリスト(チェックボックス用)
	 */
	@SubapplicationScope
	public List<SelectBoxDto> checkGoodsGroupItems;

	/**
	 * 予約オプション商品のコピー (旧OMG用)
	 */
	@SubapplicationScope
	public List<RsvGoodsGroupDto> copyGoodsGroupDtoItems;

//	/**
//	 * 予約変更フラグ
//	 */
//	@SubapplicationScope
//	public boolean resrvChangeFlag = false;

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
	 * 表示ページ番号(0:現在、1:次週,..)バックアップ
	 */
	@SubapplicationScope
	public Integer dspPageNoBackup;

	/**
	 * 予約希望日時(OMGカスタマイズ)
	 */
	@SubapplicationScope
	public Timestamp preferredDate;

	/**
	 * 予約希望日
	 */
	@SubapplicationScope
	public String revPreDate;

	/**
	 * 予約希望日時(時間)
	 */
	@SubapplicationScope
	@Required
	public String revPreDatehour;

	/**
	 * 予約希望日時(分)
	 */
	@SubapplicationScope
	@Required
	public String revPreDatemin;

	/**
	 * 選択中の担当者 OMG用
	 */
	@SubapplicationScope
	@Required
	public String tantouStaff;

	/**
	 * 担当者選択ボックス OMG用 エラー回避の為、Hmml01006Pageから移動
	 */
	@SubapplicationScope
	public List<FormListDto> tantouStaffItems;

	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	/**
	 * FIX IT
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems;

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
	 * Monthly Membership Ticket Flag
	 */
	@SubapplicationScope
	public boolean monthlyMembershipTicketFlg;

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
	 * 販売済みコースチケット
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDto> salesCourseTicketsDtoItems;

	@SubapplicationScope
	public int salesCourseTicketsDtoIndex;

	/**
	 * sold sales monthly membership fee tickets
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems;

	@SubapplicationScope
	public int salesMonthlyMembershipFeePaymentDtoIndex;

	/**
	 * hmml01001スキップフラグ
	 */
	@SubapplicationScope
	public boolean hmml01001SkipFlg;

	/**
	 * 複数タブ（ウィンドウ）エラーフラグ
	 */
	@SubapplicationScope
	public boolean multipleTabWindowErrorFlag;

	/**
	 * 同行者フラグ（※カスタマイズフラグではない）
	 */
	@SubapplicationScope
	public boolean accompanyFlag;

	/**
	 * 同行者リスト
	 */
	@SubapplicationScope
	public List<ReservationAccompanyLmDto> reservationAccompanyLmItems;

	/**
	 * 複数対応の担当者リスト
	 */
	@SubapplicationScope
	public List<StaffColDto> multipleTantouItems;

	/**
	 * true 施術目安時間、料金の表示設定有
	 * @return
	 */
	public boolean isDisplayFlg() {
		if(this.displayServiceTimeFlg == true || this.displayServicePriceFlg == true){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 新規予約フォーム 店舗敬称
	 * @return
	 */
	public String getHmml01009_14OfficeHonorificTitle() {

		String officeHonorificTitle = this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMML01009_14_OFFICE_HONORIFIC_TITLE);
		if(GrStr.isBlank(officeHonorificTitle)) {
			officeHonorificTitle = "クリニック";
		}
		return officeHonorificTitle;
	}

	/**
	 * 予約同行者機能及び予約項目機能カスタマイズ
	 * @return
	 */
	public boolean isCustomizeReservationAccompanyInquiries() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.CUSTOMIZE_RESERVATION_ACCOMPANY_INQUIRIES));
	}

}
