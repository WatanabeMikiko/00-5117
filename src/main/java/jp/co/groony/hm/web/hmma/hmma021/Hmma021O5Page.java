package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NetSalesReportDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 担当別 純売上表-月別
 *
 * @author y.matsuura
 *
 */
public class Hmma021O5Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 純売上Items
	 */
	@PageScope
	public List<NetSalesReportDto> netSalesReportItems;

	/**
	 * 純売上リストインデックス
	 */
	@PageScope
	public Integer netSalesReportIndex;

	/**
	 * 開始日曜日
	 */
	@PageScope
	public String startWeekDsp;
	/**
	 * 終了日曜日
	 */
	@PageScope
	public String endWeekDsp;
	/**
	 * 営業日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM")
	public Date nsOpenDate;
	/**
	 * 純売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long netSales;
	/**
	 * 売掛金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long todayReceivable;
	/**
	 * 売掛入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long paymentReceivable;
	/**
	 * 売掛残高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long beforeReceivable;
	/**
	 * チケット利用＆技術売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketsTechSales;
	/**
	 * 返金金額合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long canselTicketsSales;
	/**
	 * 利用額合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketPriceTotal;
	/**
	 * 残高金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketReceivableTotal;
	/**
	 * 残高金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long usedTicketReceivable;
	/**
	 * 解約返金金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cancelTicketSalesTotal;
	/**
	 * 客単価
	 */
	@PageScope
	public String perCustomer;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * スタッフ名
	 */
	@PageScope
	public String haUserName;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 期間日指定して出力した事を示すフラグ（出力ボタン）
	 */
	@PageScope
	public boolean outputDateSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 内訳選択区分（1:基準月 2:前月 3:前年月 ）
	 */
	@SubapplicationScope
	public String selMonthlyKbn;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 開始日
	 */
	@PageScope
	public Date startDate;
	/**
	 * 終了日
	 */
	@PageScope
	public Date endDate;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma021O5Logic hmma021O5Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma021O5";
	
    /**
     *純売上CSV tempフォルダ(エクスポート)
     */
    @PageScope
    public String tmpFolder = "";

	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		//年リスト取得
		this.yearItems = this.hmma021O5Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		//初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		//店舗グループセット
		this.initTenpoGroup(false);

		//日付が設定されていない場合設定
		if (this.kijyunDate == null) {
			this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
		}

		//曜日設定
		this.startWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021O5Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		//出力期間の初期設定
		if(null == this.analyzeSta || null == this.analyzeEnd) {
			Timestamp defaultDate = this.isCustomizeDefaultToday() ? GrDate.getSysTimestamp() : GrDate.addDate(GrDate.getSysTimestamp(), -1);
			this.analyzeSta = GrDate.rdownTimestamp(defaultDate, "HOUR");
			this.analyzeEnd = GrDate.rdownTimestamp(defaultDate, "HOUR");
		}

		// tempフォルダパスの生成（エクスポート用）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + File.separator + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_"
					+ this.getHansokuUserDto().getCompanyCd() + "_" + this.getHansokuUserDto().getHaUserId() + "_"
					+ GrStr.getRandomStr();
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		// 検索対象月の日付を生成
		serchDateGenerator();

		//集計表作成
		this.createAnalyze();

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 表作成(選択店舗グループ名取得)
	 * 店舗選択時に使用される想定
	 * @return
	 */
	public Class<?> doCreate() throws ParseException {

		return null;

	}

	/**
	 * 集計表作成
	 */
	public void createAnalyze() {
		/*単店とグループで分ける*/
		if (this.isTenpoGroupKbnOne()) {
			this.netSalesReportItems = this.hmma021O5Logic.selectDailyReport(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup), GrDate.dateToStr(this.startDate, "yyyyMMdd"),
					GrDate.dateToStr(this.endDate, "yyyyMMdd"), this.dispZeinuki, true);
		} else {
			this.netSalesReportItems = this.hmma021O5Logic.selectDailyReport(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup), GrDate.dateToStr(this.startDate, "yyyyMMdd"),
					GrDate.dateToStr(this.endDate, "yyyyMMdd"), this.dispZeinuki, false);
		}

		// コースチケット 残高集計
		List<NetSalesReportDto> usedTicketReceivableList =  this.hmma021O5Logic.selectCouseRemainingDays(this.hansokuUserDto.getCompanyCd(),
		Integer.valueOf(this.schTenpoGroup), GrDate.dateToStr(this.startDate, "yyyyMMdd"),
		GrDate.dateToStr(this.endDate, "yyyyMMdd"), this.dispZeinuki);
		Map<String, Long> usedTicketReceivableTotalMap = new HashMap<String,Long>();
		for (NetSalesReportDto ntsrDto : usedTicketReceivableList) {
			if (ntsrDto.getOfficeCd() != null && ntsrDto.getHaUserId() != null  && ntsrDto.getNsOpenDate() != null ) {
				String keyCode = String.valueOf(ntsrDto.getOfficeCd() + ntsrDto.getHaUserId() + GrDate.dateToStr(ntsrDto.getNsOpenDate(),"yyyyMMdd"));
				usedTicketReceivableTotalMap.put(keyCode, ntsrDto.getUsedTicketReceivable());
			}
		}


		for (NetSalesReportDto ntsrDto : this.netSalesReportItems) {

			Integer schOfficeCd = ntsrDto.getOfficeCd();

			//チケット残高合計
			this.usedTicketReceivableTotal = 0L;
			// コースチケット 残高合計
			if (ntsrDto.getOfficeCd() != null && ntsrDto.getHaUserId() != null  && ntsrDto.getNsOpenDate() == null ) {
				String keyCode = String.valueOf(ntsrDto.getOfficeCd() + ntsrDto.getHaUserId() + GrDate.dateToStr(this.endDate,"yyyyMMdd"));
				Long usedTicketReceivable = usedTicketReceivableTotalMap.get(keyCode);
				if(usedTicketReceivable != null) this.usedTicketReceivableTotal += usedTicketReceivable;
			} else {
				String keyCode = String.valueOf(ntsrDto.getOfficeCd() + ntsrDto.getHaUserId() + GrDate.dateToStr(ntsrDto.getNsOpenDate(),"yyyyMMdd"));
				Long usedTicketReceivable = usedTicketReceivableTotalMap.get(keyCode);
				if(usedTicketReceivable != null) this.usedTicketReceivableTotal += usedTicketReceivable;
			}
			// チャージチケット 残高合計
			this.usedTicketReceivableTotal += this.hmma021O5Logic
					.selectchargeRemainingDays(this.hansokuUserDto.getCompanyCd(), schOfficeCd, this.endDate, ntsrDto.getHaUserId());

			//純売上(総売上 - 売掛金 + 売掛入金)
			ntsrDto.setNetSales(ntsrDto.getTotalSales() - ntsrDto.getReceivableSales() + ntsrDto.getPaymentReceivable());
			//売上(総売上 - チケット販売売上 + チケット利用)
			ntsrDto.setUsedTicketsTechSales(ntsrDto.getTotalSales() - ntsrDto.getTicketSales() + ntsrDto.getUsedTicketPriceTotal());
			//未消化残高(チケット利用残高)
			ntsrDto.setUsedTicketReceivable(this.usedTicketReceivableTotal);
			//客単価(コースチケット利用額 / コースチケット利用回数)
			ntsrDto.setPerCustomer(hmma021O5Logic.floatRoundHalfUp(ntsrDto.getUsedCourceTicketPrice(), ntsrDto.getUsedCourceTicketCount()));

		}

	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * 純売上－店舗別 日別画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma021O2() {
		//純売上－店舗別に遷移
		return Hmma021O2Page.class;
	}

	/**
	 * 純売上－店舗別 月別画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma021O3() {
		//純売上－店舗別に遷移
		return Hmma021O3Page.class;
	}

	/**
	 * 純売上－担当別 日別画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma021O4() {
		//純売上－担当別に遷移
		return Hmma021O4Page.class;
	}



	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 *
	 */
	protected void analyzeValidation(final Timestamp analyzeSta, final Timestamp analyzeEnd) {
		//開始日入力チェック
		if (analyzeSta == null) {
			throw new SRuntimeException("Eapp1214");
		}

		//終了日入力チェック
		if (analyzeEnd == null) {
			throw new SRuntimeException("Eapp1215");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr(analyzeSta, "yyyyMMdd");
		final long staLong = Long.valueOf(staStr);
		final String endStr = GrDate.timestampToStr(analyzeEnd, "yyyyMMdd");
		final long endLong = Long.valueOf(endStr);
		if (staLong > endLong) {
			throw new SRuntimeException("Iapp1215");
		}

		// param_mastのデータ検索
		int limitDays = 31; // Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021B0.report.limit.days");
		if (null != daysValue) {
			limitDays = Integer.parseInt(daysValue);
		}

		// 開始日付から出力期間の限界の日付を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime(analyzeSta);
		staCal.add(Calendar.DATE, limitDays);
		java.util.Date limitDate = staCal.getTime();
		String limitDateStr = GrDate.dateToStr(limitDate, "yyyyMMdd");
		long limitDateLong = Long.valueOf(limitDateStr);
		// 出力最大期間を超過している場合は入力エラー
		if (limitDateLong <= endLong) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add(limitDays);
			throw new SRuntimeException("Iapp1217", li.toArray());
		}
	}


	/**
	 * 店舗グループが単独店舗所属であればtrue
	 * @return
	 */
	public boolean isTenpoGroupKbnOne() {
		if (HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 店舗切り替えボタン表示可否
	 *
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 *
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP
				: HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getnetSalesReportRowStyleClass() {

		String ret = "";

		// 偶数行
		if ((this.netSalesReportIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * 開始日と終了日が同じ場合はtrue、それ以外はfalse
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isEqualsDate() {

		if (this.startDate == null || this.endDate == null) return false;

		if (this.startDate.equals(this.endDate)) {
			return true;
		}
		return false;
	}

	/**
	 * 基準年月が今月か？
	 *  今月:true
	 *  今月以外:false
	 * @return
	 */
	public boolean isThisMonth(){
		if(this.year == null)return false;
		if(this.month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == this.year && GrDate.getNowMonth() == this.month;
	}

	/**
	 *  検索対象月の日付を生成
	 */
	public void serchDateGenerator(){
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1); // 当月始
		Calendar edCal = (Calendar) stCal.clone();
		if (this.isThisMonth()) {
			edCal.set(Calendar.DATE,
					Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
		} else {
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
		}
		//検索日付を設定
		this.startDate = GrDate.calendarToDate(stCal);
		this.endDate = GrDate.calendarToDate(edCal);
	}

	/*----------------------------------------------*/
	/* カレンダー ダイナミックプロパティ			*/
	/*----------------------------------------------*/

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O5Form'," + this.label + ",12)";
	}

	/**
	 * エクスポート
	 * 
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doNetSalesExportByPersonMonth() throws IOException, ParseException {
		// ファイルの生成
		String filename = hmma021O5Logic.createExportFile(tmpFolder, this.hansokuUserDto.getCompanyCd(),
				HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn), this.netSalesReportItems);

		final File file = new File(filename);
		this.response.setContentType("binary/octet-stream");

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser(file.getName());

		if (false == GrStr.isBlank(ret)) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader("Content-Disposition", disHeader);
		OutputStream os = null;

		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

}
