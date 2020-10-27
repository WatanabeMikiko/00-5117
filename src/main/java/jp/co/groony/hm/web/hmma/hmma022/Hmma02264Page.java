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
 * 継続率表－週別－来客・未来客ページクラス
 */
public class Hmma02264Page extends Hmma022Page {

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 初来店開始日
	 */
	@PageScope
	public String fvsDate;

	/**
	 * 初来店終了日
	 */
	@PageScope
	public String fveDate;

	/**
	 * 継続来店開始日
	 */
	@PageScope
	public String cvsDate;

	/**
	 * 継続来店終了日
	 */
	@PageScope
	public String cveDate;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 初来店開始日
	 */
	@PageScope
	public Date firstVisitStartDate;

	/**
	 * 初来店終了日
	 */
	@PageScope
	public Date firstVisitEndDate;

	/**
	 * 継続来店開始日
	 */
	@PageScope
	public Date continueVisitStartDate;

	/**
	 * 継続来店終了日
	 */
	@PageScope
	public Date continueVisitEndDate;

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
	public transient Hmma02264Logic hmma02264Logic;

	/**
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		this.officeName = hmma02264Logic.getOfficeName(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		this.firstVisitStartDate  = GrDate.strToDate3(fvsDate, "yyyyMMdd"); 
		this.firstVisitEndDate  = GrDate.strToDate3(fveDate, "yyyyMMdd"); 
		this.continueVisitStartDate  = GrDate.strToDate3(cvsDate, "yyyyMMdd"); 
		this.continueVisitEndDate  = GrDate.strToDate3(cveDate, "yyyyMMdd"); 
		this.hmma02263CustomersItems = hmma02264Logic.getCustomersList(this.hansokuUserDto.getCompanyCd(), this.officeCd,
				this.firstVisitStartDate, this.firstVisitEndDate, this.continueVisitStartDate, this.continueVisitEndDate);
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
	 * 初来客週を出力
	 * @return
	 */
	public String getFirstVisitWeekDisp() {
		return GrDate.dateToStr(this.firstVisitStartDate, "yyyy年MM月dd日（E）") +
				"<br/>&emsp;～" + GrDate.dateToStr(this.firstVisitEndDate, "yyyy年MM月dd日（E）");
	}

	/**
	 * 継続来店週を出力
	 * @return
	 */
	public String getContinueVisitWeekDisp() {
		return GrDate.dateToStr(this.continueVisitStartDate, "yyyy年MM月dd日（E）") +
				"<br/>&emsp;～" + GrDate.dateToStr(this.continueVisitEndDate, "yyyy年MM月dd日（E）");
	}
}
