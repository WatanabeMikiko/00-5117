/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk012;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 
 * モバイル用会員ページ － 未使用コースチケット・回数券 Pageクラス
 * 
 * @author ootsubo
 *
 */
public class Hmmk01200Page extends HmmkPage {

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk01200Logic hmmk01200Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期化メソッド
	 * @return
	 * @throws Exception 
	 */
	public Class<Hmmk01200Page> initialize() throws Exception {
		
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
	public Class<Hmmk01200Page> prerender() {
		
		// 未使用コースチケット情報取得
		this.salesCourseTicketsDtoItems = this.hmmk01200Logic.getSalesCourseTicketsList( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaKaiinNo() );
		
		return null;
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

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
