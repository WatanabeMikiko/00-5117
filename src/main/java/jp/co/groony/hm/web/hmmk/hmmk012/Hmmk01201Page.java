/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk012;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 
 * モバイル用会員ページ － チャージ・プリペイド・金券残高 Pageクラス
 * 
 * @author ootsubo
 *
 */
public class Hmmk01201Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * チャージチケット DTOリスト
	 */
	@PageScope
	public List<SalesChargeTicketsDto> salesChargeTicketsDtoItems;
	
	/**
	 * チャージチケット DTOリスト インデックス
	 */
	@PageScope
	public int salesChargeTicketsDtoIndex;
	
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk01201Logic hmmk01201Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期化メソッド
	 * @return
	 * @throws Exception 
	 */
	public Class<Hmmk01201Page> initialize() throws Exception {
		
		if( this.isUrlRedirect() ) {
			this.replaceUrlRedirect();
			return null;
		}
		
		return null;
	}

	/**
	 * 描画前メソッド
	 * @return
	 * @throws IOException 
	 */
	public Class<Hmmk01201Page> prerender() {
		
		// チャージチケット情報取得
		this.salesChargeTicketsDtoItems = this.hmmk01201Logic.getSalesChargeTicketsList( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo() );
		
		return null;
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
	 * 有効期限の有無
	 * @return
	 */
	public boolean isLimit() {
		
		SalesChargeTicketsDto salesChargeTicketsDto = this.salesChargeTicketsDtoItems.get( this.salesChargeTicketsDtoIndex );
		
		if( salesChargeTicketsDto.getLimitDate() != null ) {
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

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
