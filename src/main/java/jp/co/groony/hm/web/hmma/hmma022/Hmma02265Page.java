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
 * 継続率表－月別－来客・未来客ページクラス
 */
public class Hmma02265Page extends Hmma022Page {

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 初来店開始日
	 */
	@PageScope
	public String fvMonth;

	/**
	 * 継続来店開始日
	 */
	@PageScope
	public String cvMonth;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 初来店月
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日（E）")
	public Date firstVisitMonth;

	/**
	 * 継続来店月
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日（E）")
	public Date continueVisitMonth;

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
	public transient Hmma02265Logic hmma02265Logic;

	/**
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		this.officeName = hmma02265Logic.getOfficeName(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		this.firstVisitMonth  = GrDate.strToDate3(fvMonth, "yyyyMM"); 
		this.continueVisitMonth  = GrDate.strToDate3(cvMonth, "yyyyMM"); 
		this.hmma02263CustomersItems = hmma02265Logic.getCustomersList(this.hansokuUserDto.getCompanyCd(), this.officeCd,
				this.firstVisitMonth, GrDate.endMonth(this.firstVisitMonth), this.continueVisitMonth, GrDate.endMonth(this.continueVisitMonth));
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

	/**
	 * 初来客月を出力
	 * @return
	 */
	public String getFirstVisitMonthDisp() {
		return GrDate.dateToStr(this.firstVisitMonth, "yyyy年MM月");
	}

	/**
	 * 継続来店月を出力
	 * @return
	 */
	public String getContinueVisitMonthDisp() {
		return GrDate.dateToStr(this.continueVisitMonth, "yyyy年MM月");
	}
}
