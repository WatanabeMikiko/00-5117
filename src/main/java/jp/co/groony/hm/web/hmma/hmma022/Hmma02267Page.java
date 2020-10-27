/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.util.GrDate;

/**
 * 継続率表－日別－初来店者ページクラス
 */
public class Hmma02267Page extends Hmma022Page {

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
	 * 初来客リスト
	 */
	@PageScope
	public List<Hmma02266CustomersDto> hmma02267CustomersItems;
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
	public transient Hmma02267Logic hmma02267Logic;

	/**
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		this.officeName = hmma02267Logic.getOfficeName(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		this.firstVisitStartDate  = GrDate.strToDate3(fvsDate, "yyyyMMdd"); 
		this.firstVisitEndDate  = GrDate.strToDate3(fveDate, "yyyyMMdd"); 
		this.hmma02267CustomersItems = hmma02267Logic.getCustomersList(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.firstVisitStartDate, firstVisitEndDate);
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
	 * 初来客週を出力
	 * @return
	 */
	public String getFirstVisitWeekDisp() {
		return GrDate.dateToStr(this.firstVisitStartDate, "yyyy年MM月dd日（E）") +
				"<br/>&emsp;～" + GrDate.dateToStr(this.firstVisitEndDate, "yyyy年MM月dd日（E）");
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
