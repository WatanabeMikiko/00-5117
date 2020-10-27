package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 *  PC用会員ページ － チャージ・プリペイド・金券残高 Pageクラス
 *
 * @author ootsubo
 *
 */
public class Hmml01081Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * チャージチケット DTOリスト
	 */
	@PageScope
	public List<SalesChargeTicketsDto> salesChargeTicketsDtoItems;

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
	 * 残高
	 */
	@NumberConverter(pattern = "#,##0")
	@PageScope
	public Integer useablePrice;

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
	public transient Hmml01081Logic hmml01081Logic;

/*----------------------------------------------*/
/* メソッド - Public							*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<Hmml01081Page> initialize() {

		// 画面固有のスタイル指定
		this.settingPageStyle();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<Hmml01081Page> prerender() throws IOException {

		// エラーメッセージ有無フラグ
		this.hasMessages = FacesMessageUtil.hasMessages();

		// チャージチケット情報取得
		this.salesChargeTicketsDtoItems = this.hmml01081Logic.getSalesChargeTicketsList( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo(), this.sortType);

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

		this.hmmlDataDto.setStyleColor("charge");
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
	 * チャージチケット・回数券 データ有無
	 */
	public boolean isExistSalesChargeTickets() {

		if( this.salesChargeTicketsDtoItems == null || this.salesChargeTicketsDtoItems.size() == 0 ) {
			return false;
		} else {
			return true;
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
