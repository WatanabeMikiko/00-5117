package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 *  PC用会員ページ － 未使用コースチケット・回数券 Pageクラス
 *
 * @author ootsubo
 *
 */
public class Hmml01080Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 未使用コースチケット DTOリスト
	 */
	@PageScope
	public List<SalesCourseTicketsDto> salesCourseTicketsDtoItems;

	/**
	 * 未使用コースチケット DTOリスト インデックス
	 */
	@PageScope
	public int salesCourseTicketsDtoIndex;


	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 有効期限
	 */
	@PageScope
	public Timestamp limitDate;

	/**
	 * 販売済みコースチケット詳細 DTOリスト
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;

	/**
	 * 販売済みコースチケット詳細 DTOリスト インデックス
	 */
	@PageScope
	public int salesCourseTicketsDetailsDtoIndex;

	/**
	 * 施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 利用済み区分
	 */
	@PageScope
	public String usedKbn;

	/**
	 * ソート順
	 */
	@SubapplicationScope
	public String sortType;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01080Logic hmml01080Logic;

/*----------------------------------------------*/
/* メソッド - Public							*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<Hmml01080Page> initialize() {

		// 画面固有のスタイル指定
		this.settingPageStyle();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<Hmml01080Page> prerender() throws IOException {

		// エラーメッセージ有無フラグ
		this.hasMessages = FacesMessageUtil.hasMessages();

		// 未使用コースチケット情報取得
		this.salesCourseTicketsDtoItems = this.hmml01080Logic.getSalesCourseTicketsList( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo() ,this.sortType);

		return null;
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<Hmml01000Page> doBack() {
		return Hmml01000Page.class;
	}

/*----------------------------------------------*/
/* メソッド - Private							*/
/*----------------------------------------------*/
	/**
	 * 画面固有のスタイル指定
	 */
	private void settingPageStyle() {

		this.hmmlDataDto.setStyleColor("course");
		this.hmmlDataDto.setStyleName("white");
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getGoReservTopHref() throws IOException {
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * 未使用コースチケット・回数券 データ有無
	 */
	public boolean isExistSalesCourseTickets() {

		if( this.salesCourseTicketsDtoItems == null || this.salesCourseTicketsDtoItems.size() == 0 ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * チケット使用有無
	 * @return
	 */
	public boolean isUsed() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesCourseTicketsDtoItems.get( this.salesCourseTicketsDtoIndex ).getSalesCourseTicketsDetailsDtoItems().get( this.salesCourseTicketsDetailsDtoIndex );

		if( HmConst.USED_KBN_USED.equals( salesCourseTicketsDetailsDto.getUsedKbn() ) == true ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 有効期限の有無
	 * @return
	 */
	public boolean isLimit() {

		SalesCourseTicketsDto salesCourseTicketsDto = this.salesCourseTicketsDtoItems.get( this.salesCourseTicketsDtoIndex );

		if( salesCourseTicketsDto.getLimitDate() != null ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}
}
