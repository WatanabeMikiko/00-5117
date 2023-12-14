package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 *  PC用会員ページ － 未使用コースチケット・回数券 Pageクラス
 *
 * @author Sumukha
 *
 */
public class Hmml01082Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 未使用月会費 DTOリスト
	 */
	@PageScope
	public List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems;

	/**
	 * 未使用月会費 DTOリスト インデックス
	 */
	@PageScope
	public int salesMonthlyMembershipFeePaymentDtoIndex;


	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 有効期限
	 */
	@PageScope
	public Date effectiveStartDate;

	/**
	 * 販売済み月会費詳細 DTOリスト
	 */
	@PageScope
	public List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems;
	
	/**
	 * 販売済み月会費詳細 DTOリスト インデックス
	 */
	@PageScope
	public int salesMonthlyMembershipFeeTicketsDtoIndex;
	
	/**
	 * 施術名称
	 */
	@PageScope
	public String smmfgName;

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
	
	/**
	 * 有効期限
	 */@PageScope
	public Date expirationDate;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01082Logic hmml01082Logic;

/*----------------------------------------------*/
/* メソッド - Public							*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<Hmml01082Page> initialize() {

		// 画面固有のスタイル指定
		this.settingPageStyle();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<Hmml01082Page> prerender() throws IOException {

		// エラーメッセージ有無フラグ
		this.hasMessages = FacesMessageUtil.hasMessages();
		
		// 予約可能期間を取得する
		int psmAvailableReserveTerm = hmml01082Logic.getPsmAvailableReserveTerm(this.sCompanyCd, this.sOfficeCd);
		
		// 未使用月会費情報取得
		this.salesMonthlyMembershipFeePaymentDtoItems = this.hmml01082Logic.getSalesMonthlyMembershipFeeTicketsList(
				this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKokyakuCd(), psmAvailableReserveTerm,
				this.sortType);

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
		public boolean isExistSalesMonthlyTickets() {

			if( this.salesMonthlyMembershipFeePaymentDtoItems == null || this.salesMonthlyMembershipFeePaymentDtoItems.size() == 0 ) {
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

		SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto = this.salesMonthlyMembershipFeePaymentDtoItems.get( this.salesMonthlyMembershipFeePaymentDtoIndex ).getSalesMonthlyMembershipFeeTicketsDtoItems().get(this.salesMonthlyMembershipFeeTicketsDtoIndex);
		
		if( HmConst.USED_KBN_USED.equals( Integer.toString(salesMonthlyMembershipFeeTicketsDto.getUsedKbn()) ) == true ) {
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
