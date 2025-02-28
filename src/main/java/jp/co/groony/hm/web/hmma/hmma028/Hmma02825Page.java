package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationAccompanyDto;
import jp.co.groony.hm.dto.ReservationAccompanyLmDto;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-同行者編集
 * @author shirokawa
 */
public class Hmma02825Page extends Hmma028Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 編集中の同行者リスト
	 */
	@SubapplicationScope
	public List<ReservationAccompanyDto> reservationAccompanyEditItems;

	/**
	 * 編集中の同行者リストのIndex
	 */
	@PageScope
	public Integer reservationAccompanyEditIndex;

	/**
	 * 同行者の顧客名
	 */
	@PageScope
	public String raKyaName;

	/**
	 * 同行者のフリガナ
	 */
	@PageScope
	public String raKyaFurigana;

	/**
	 * 予約同行者LMリスト
	 */
	@PageScope
	public List<ReservationAccompanyLmDto> reservationAccompanyLmItems;

	/**
	 * 予約同行者LMリストのIndex
	 */
	@PageScope
	public Integer reservationAccompanyLmIndex;

	/**
	 * 同行者名フリガナ
	 */
	@PageScope
	public String ralFurigana;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * hmma02823とhmma02824で使用する戻りがhmma02825のフラグ
	 */
	@RedirectScope
	public boolean hmma02823Hmma02824BackHmma02825Flag;

	/**
	 * 検索用の顧客名（hmma02823へ遷移時のため）
	 */
	@RedirectScope
	public String schKyaName;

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
	public transient Hmma02825Logic hmma02825Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * initialize
	 * @return
	 */
	public Class<?> initialize() {

		//編集時のみ予約同行者LMを取得する（追加時はLMからの予約ではないためデータは存在しない）
		if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)) {
			this.reservationAccompanyLmItems = this.hmma02825Logic.getReservationAccompanyLm(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
		}else {
			this.reservationAccompanyLmItems = null;
		}

		return null;
	}

	/**
	 * prerender
	 * @return
	 */
	public Class<?> prerender() {

		return null;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class<?> doSave() {

		this.reservationAccompanyItems = this.reservationAccompanyEditItems;

		return Hmma02804Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack() {

		return Hmma02804Page.class;
	}

	/**
	 * 同行者リストの×ボタン
	 * @return
	 */
	public Class<?> doReservationAccompanyEditDel() {
		this.reservationAccompanyEditItems.remove(this.reservationAccompanyEditIndex.intValue());
		return null;
	}

	/**
	 * 予約同行者LMリストの名前で検索ボタン
	 * @return
	 */
	public Class<?> doReservationAccompanyLmSearch() {

		ReservationAccompanyLmDto ral = this.reservationAccompanyLmItems.get(this.reservationAccompanyLmIndex);

		if(!GrStr.isBlank(ral.getRalFurigana())) {
			this.schKyaName = ral.getRalFurigana();
		}else {
			this.schKyaName = ral.getRalNameSei();
			if(!GrStr.isBlank(ral.getRalNameMei())) {
				this.schKyaName += ral.getRalNameMei();
			}
		}

		this.hmma02823Hmma02824BackHmma02825Flag = true;

		return Hmma02823Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 同行者LMの同行者名
	 * @return
	 */
	public String getRalName() {

		ReservationAccompanyLmDto ral = this.reservationAccompanyLmItems.get(this.reservationAccompanyLmIndex);

		if(!GrStr.isBlank(ral.getRalNameMei())) {
			return ral.getRalNameSei() + " " + ral.getRalNameMei();
		}else {
			return ral.getRalNameSei();
		}
	}

	/**
	 * 同行者LMの性別表示
	 * @return
	 */
	public String getRalSexDisp() {

		ReservationAccompanyLmDto ral = this.reservationAccompanyLmItems.get(this.reservationAccompanyLmIndex);

		if(HmConst.SEX_MAN.equals(ral.getRalSex())) {
			return "男性";
		}else if(HmConst.SEX_WOMAN.equals(ral.getRalSex())) {
			return "女性";
		}else {
			return "";
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 同行者リストの×ボタンのリンクのオンクリック
	 * @return
	 */
	public String getDoReservationAccompanyEditDelLinkOnclick() {
		return "linkSubmit('hmma02825Form:reservationAccompanyEditItems:" + this.reservationAccompanyEditIndex + ":doReservationAccompanyEditDel');";
	}

	/**
	 * 予約同行者LMリストの名前で検索ボタンのオンクリック
	 * @return
	 */
	public String getDoReservationAccompanyLmSearchLinkOnclick() {
		return "linkSubmit('hmma02825Form:reservationAccompanyLmItems:" + this.reservationAccompanyLmIndex + ":doReservationAccompanyLmSearch');";
	}

}
