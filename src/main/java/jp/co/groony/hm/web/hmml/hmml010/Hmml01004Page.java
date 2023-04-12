/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約登録完了画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * PC用会員ページ － 予約登録完了画面
 *
 * @author abe
 *
 */
public class Hmml01004Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	public transient Hmml01004Logic hmml01004Logic;

	@PageScope
	public String reservationCompletePageText;

	/**
	 * 登録した予約オフィスコード
	 */
	@SubapplicationScope
	public Integer registReservationOfficeCd;
	/**
	 * 登録した予約端末ID
	 */
	@SubapplicationScope
	public String registReservationTermId;
	/**
	 * 登録した予約予約コード
	 */
	@SubapplicationScope
	public Long registReservationReservationCd;

	/**
	 * 予約登録後、メール送信中の例外発生通知フラグ
	 */
	@PageScope
	public boolean mailSendFailFlg;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reserve");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示

		// 商品グループ検索クリア
		this.rsvGoodsGroupDtoItems = null;
		// コースチケット単位の商品リストクリア
		this.rsvCourseTicketItems = null;
		// 販売済みコースチケット明細リストクリア
		this.salesCourseTicketsDetailsDtoItemsList = null;
		//販売済み月間チケット詳細のリストをクリア
		this.salesMonthlyMembershipFeeTicketsDtoItemsList = null;

		return null;
	}
	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		// ログインしたお客様の会社と選択された店舗番号で文言を取得する。
		// メール送信失敗時は専用の文言を使用する
		if (true == this.mailSendFailFlg) {
			reservationCompletePageText = FacesMessageUtil.getSummary("Wapp0025", null);
		}
		else {
			ReservationTextManagementDto reservationTextManagementDto = hmml01004Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
			if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
			reservationCompletePageText = reservationTextManagementDto.getReservationCompletePageText();
		}

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoReservTopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * 他のご予約内容の確認 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoOtherReservHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml005/hmml00500.html" + this.getUrlParam();
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
