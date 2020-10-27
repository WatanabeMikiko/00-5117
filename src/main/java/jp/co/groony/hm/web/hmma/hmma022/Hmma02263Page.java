/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.util.GrDate;

/**
 * 継続率表－日別－来客・未来客ページクラス
 */
public class Hmma02263Page extends Hmma022Page {

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 初来店日
	 */
	@PageScope
	public String fvDate;

	/**
	 * 継続来店日
	 */
	@PageScope
	public String cvDate;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 初来店日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日（E）")
	public Date firstVisitDate;

	/**
	 * 継続来店日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日（E）")
	public Date continueVisitDate;

	/**
	 * 来客・未来客リスト
	 */
	@PageScope
	public List<Hmma02263CustomersDto> hmma02263CustomersItems;
	/**
	 * 来店客 顧客コード
	 */
	@PageScope
	public Integer visitingkokyakuCd;

	/**
	 * 来店客（顧客名）
	 */
	@PageScope
	public String visitingCustomers;

	/**
	 * 未来店客 顧客コード
	 */
	@PageScope
	public Integer nonVisitingkokyakuCd;

	/**
	 * 未来店客（顧客名）
	 */
	@PageScope
	public String nonVisitingCustomers;

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02263Logic hmma02263Logic;

	/**
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		this.officeName = hmma02263Logic.getOfficeName(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		this.firstVisitDate  = GrDate.strToDate3(fvDate, "yyyyMMdd"); 
		this.continueVisitDate  = GrDate.strToDate3(cvDate, "yyyyMMdd"); 
		this.hmma02263CustomersItems = hmma02263Logic.getCustomersList(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.firstVisitDate, this.continueVisitDate);
		return null;	
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws ParseException {
		return null;
	}

	/**
	 * 来店客 顧客名を出力
	 * @return
	 */
	public String getVisitingCustomersDisp() {
		if (visitingkokyakuCd == null) return null; 
		return "<a onclick=\"window.open('../hmma017/hmma01703.html?kokyakuCd=" + this.visitingkokyakuCd + "&newwindow=true');\">" + visitingCustomers + "</a>";
	}

	/**
	 * 未来店客 顧客名を出力
	 * @return
	 */
	public String getNonVisitingCustomersDisp() {
		if (nonVisitingkokyakuCd == null) return null; 
		return "<a onclick=\"window.open('../hmma017/hmma01703.html?kokyakuCd=" + this.nonVisitingkokyakuCd + "&newwindow=true');\">" + nonVisitingCustomers + "</a>";
	}
}
