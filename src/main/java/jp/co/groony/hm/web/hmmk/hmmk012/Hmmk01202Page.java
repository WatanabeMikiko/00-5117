/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk012;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;

/**
 * 
 * モバイル用会員ページ － 未使用月会費・回数券 Pageクラス
 * 
 * @author Sumukha
 *
 */
public class Hmmk01202Page extends HmmkPage {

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
	 * 有効期限
	 */
	@PageScope
	public Date expirationDate;
	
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk01202Logic hmmk01202Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期化メソッド
	 * @return
	 * @throws Exception 
	 */
	public Class<Hmmk01202Page> initialize() throws Exception {
		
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
	public Class<Hmmk01202Page> prerender() {
		
		// 未使用月会費情報取得
		this.salesMonthlyMembershipFeePaymentDtoItems = this.hmmk01202Logic.getSalesMonthlyMembershipFeeTicketsList( this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKokyakuCd(), this.kokyakuLoginDto.getOfficeCd());
		
		return null;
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

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
