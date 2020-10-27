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
 * 継続率表－日別－初来店者ページクラス
 */
public class Hmma02268Page extends Hmma022Page {

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 初来店日
	 */
	@PageScope
	public String fvMonth;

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
	public Date firstVisitMonth;

	/**
	 * 初来客リスト
	 */
	@PageScope
	public List<Hmma02266CustomersDto> hmma02268CustomersItems;
	/**
	 * 初来店客 顧客コード
	 */
	@PageScope
	public Integer visitingkokyakuCd;

	/**
	 * 初来店客（顧客名）
	 */
	@PageScope
	public String visitingCustomers;

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02266Logic hmma02266Logic;

	/**
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		this.officeName = hmma02266Logic.getOfficeName(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		this.firstVisitMonth  = GrDate.strToDate3(fvMonth, "yyyyMMdd"); 
		this.hmma02268CustomersItems = hmma02266Logic.getCustomersList(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.firstVisitMonth, GrDate.endMonth(this.firstVisitMonth));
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
	 * 初来客月を出力
	 * @return
	 */
	public String getFirstVisitMonthDisp() {
		return GrDate.dateToStr(this.firstVisitMonth, "yyyy年MM月");
	}

	/**
	 * 来店客 顧客名を出力
	 * @return
	 */
	public String getVisitingCustomersDisp() {
		if (visitingkokyakuCd == null) return null; 
		return "<a onclick=\"window.open('../hmma017/hmma01703.html?kokyakuCd=" + this.visitingkokyakuCd + "&newwindow=true');\">" + visitingCustomers + "</a>";
	}
}
