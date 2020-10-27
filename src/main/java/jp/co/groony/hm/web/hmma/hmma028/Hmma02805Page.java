package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 施術履歴
 * @author shirokawa
 */
public class Hmma02805Page extends Hmma028Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 性別（表示用）
	 */
	@SubapplicationScope
	public String kyaSexDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 担当スタッフ 性別
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	//施術履歴
	/**
	 * 売上（施術履歴）リスト
	 */
	@PageScope
	public List<SalesExpHistoryDto> salesItems;

	/**
	 * 売上（施術履歴）インデックス
	 */
	@PageScope
	public Integer salesIndex;

	/**
	 * 売上営業日の年
	 */
	@PageScope
	public Integer salOpenDateYear;

	/**
	 * 売上営業日の月
	 */
	@PageScope
	public Integer salOpenDateMonth;

	/**
	 * 売上営業日の日
	 */
	@PageScope
	public Integer salOpenDateDay;

	/**
	 * 担当スタイリスト（文字数カット）
	 */
	@PageScope
	public String cutSalHaUserName;

	/**
	 * 売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salTotal;

	/**
	 * 売上メモ
	 */
	@PageScope
	public String salMemo;

	/**
	 * 予約のカルテメモ
	 */
	@PageScope
	public String reservationKarteMemo;

	/**
	 * 売上明細
	 */
	@PageScope
	public List<SalesDetailsDto> salesDetailsItems;

	/**
	 * 売上明細インデックス
	 */
	@PageScope
	public Integer salesDetailsIndex;

	/**
	 * 施術履歴の利用コースチケット
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;
	/**
	 * 施術履歴の利用コースチケットインデックス
	 */
	@PageScope
	public Integer salesCourseTicketsDetailsDtoIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String sadGoodsName;

	/**
	 * 利用コースチケット名
	 */
	@PageScope
	public String goodsName;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * メモ編集画面のモード区分
	 */
	@SubapplicationScope
	public String hmma02806ModeKbn;
	/**
	 * 編集するメモの予約又は売上のオフィスコード
	 */
	@SubapplicationScope
	public Integer hmma02806OfficeCd;
	/**
	 * 編集するメモの予約又は売上の端末ID
	 */
	@SubapplicationScope
	public String hmma02806TermId;
	/**
	 * 編集するメモの予約の予約コード
	 */
	@SubapplicationScope
	public Long hmma02806ReservationCd;
	/**
	 * 編集するメモの売上の売上番号
	 */
	@SubapplicationScope
	public Integer hmma02806SalesNo;
	/**
	 * メモ編集画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma02806BackPage;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	@SubapplicationScope
	public Integer goodsIdItemsCnt;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public List<String> groupIdItems;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * チケットID
	 */
	@SubapplicationScope
	public String schTicketsNoRemarks;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02805Logic hmma02805Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {

		//施術履歴設定
		this.salesItems = this.hmma02805Logic.selectSalesHistoryByKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.kaiinNo, true);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		return null;
	}

	/**
	 * 予約メモ（電子カルテのメモ）編集
	 * @return
	 */
	public Class<?> doHmma02806Reservation(){
		this.hmma02806ModeKbn = Hmma02806Page.MODE_KBN_RESERVATION_KARTE_MEMO;
		SalesExpHistoryDto sales = this.salesItems.get(this.salesIndex);
		this.hmma02806OfficeCd = sales.getReservationOfficeCd();
		this.hmma02806TermId = sales.getReservationTermId();
		this.hmma02806ReservationCd = sales.getReservationReservationCd();
		this.hmma02806BackPage = Hmma02805Page.class;
		return Hmma02806Page.class;
	}

	/**
	 * 施術メモ（売上のメモ）編集
	 * @return
	 */
	public Class<?> doHmma02806Sales(){
		this.hmma02806ModeKbn = Hmma02806Page.MODE_KBN_SALES_SAL_MEMO;
		SalesExpHistoryDto sales = this.salesItems.get(this.salesIndex);
		this.hmma02806OfficeCd = sales.getOfficeCd();
		this.hmma02806TermId = sales.getSalTermId();
		this.hmma02806SalesNo = sales.getSalesNo();
		this.hmma02806BackPage = Hmma02805Page.class;
		return Hmma02806Page.class;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {

		return Hmma02804Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 売上があるか
	 */
	public boolean isSales(){
		return this.salesItems.get(this.salesIndex).getSalesNo() != null;
	}

	/**
	 * 予約があるか
	 */
	public boolean isReservation(){
		return this.salesItems.get(this.salesIndex).getReservationReservationCd() != null;
	}

	/**
	 * 売上明細の商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isSadGoodsNameSlash(){
		return (this.salesDetailsIndex + 1) != this.salesDetailsItems.size();
	}

	/**
	 * 利用コースチケットの商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isCourseTicketsGoodsNameSlash(){
		return (this.salesCourseTicketsDetailsDtoIndex + 1) != this.salesCourseTicketsDetailsDtoItems.size();
	}

	/**
	 * 売上明細の商品と利用コースチケットの商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isSadCourseTicketsGoodsNameSlash(){
		if (this.salesDetailsItems != null && this.salesCourseTicketsDetailsDtoItems != null &&
				this.salesDetailsItems.size() > 0 && this.salesCourseTicketsDetailsDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 施術履歴のクラス
	 * @return
	 */
	public String getHistoryTrStyle(){
		if(( this.salesIndex + 1) % 2 == 0){
			return "background:#ffffff;";
		}else{
			return "background:#f6f6f3;";
		}
	}

	/**
	 * 予約メモボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma02806ReservationLinkOnclick() {
		return 	"linkSubmit('hmma02805Form:salesItems:" + this.salesIndex + ":doHmma02806Reservation');";
	}

	/**
	 * 施術メモボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma02806SalesLinkOnclick() {
		return 	"linkSubmit('hmma02805Form:salesItems:" + this.salesIndex + ":doHmma02806Sales');";
	}

}
