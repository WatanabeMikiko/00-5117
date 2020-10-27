/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * スタッフ別入金ランキング
 * ビューティサポートのみで使用
 *
 * @author ikemoto
 */
public class Hmma02187Page extends Hmma021Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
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

	/**
	 * 店舗グループNOリスト
	 */
	@PageScope
	public List<FormListDto> tenpoGroupNoItems;

	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer tenpoGroupNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

    /**
     * 店舗名
     */
	@PageScope
    public String tenpoGroupName;

    /**
     * 名前
     */
	@PageScope
    public String haUserName;

	/**
	 * 入金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalSaleProceedsReceiveSummary;

	/**
	 * 入金順位
	 */
	@PageScope
	public Integer saleProceedsRanking;

	/**
	 * 当月入金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalSaleProceedsReceive;

	/**
	 * 当月入金率
	 */
	@PageScope
	public Integer saleProceedsRatio;

	/**
	 * 当月契約
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalSaleProceeds;

	/**
	 * 当月施術
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer usedCourseTicketsSales;

	/**
	 * ランキングリスト
	 */
	@PageScope
	public List<StaffMoneyReceivedRankingDto> srthItems;

	/**
	 * ランキングリストインデックス
	 */
	@PageScope
	public Integer srthIndex;

	/**
	 * 部門リスト
	 */
	@PageScope
	public List<GoodsSectionDto> goodsSectionItems;
	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;

	/**
	 * 部門売上リスト
	 */
	@PageScope
	public List<Integer> sellGroupSalesItems;
	/**
	 * 部門売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sellGroupSales;

	/**
	 * 施術部門リスト
	 */
	@PageScope
	public List<GoodsSectionDto> titleSectionUsedCourseTicketsDtoItems;

	/**
	 * 施術部門リスト
	 */
	@PageScope
	public List<GoodsGroupDto> titleGoodsGroupHeadCountItems;

	/**
	 * 施術合計 時間
	 */
    @PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sectionWorkingMinsSumally;
    /**
     * 施術合計 金額
     */
    @PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sectionSaleProceedsSumally;
    /**
     * 施術合計 人数
     */
    @PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float sectionHeadCountSumally;
    /**
     * 部門ごと施術
     */
    @PageScope
	public List<StaffMoneySectionUsedCourseTicketsDto> sectionUsedCourseTicketsItems;

    /**
     * 商品グループごと人数
     */
    @PageScope
    public List<StaffMoneyGoodsGroupHeadCountDto> goodsGroupHeadCountItems;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 施術時間（分）
	 */
    @PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer workingMins;

	/**
	 * 施術金額
	 */
    @PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer saleProceeds;

	/**
	 * 施術人数
	 * 分配で割るので小数
	 */
    @PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public Float headCount;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02187";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02187Logic hmma02187Logic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
/*
		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/
		//年リスト取得
		this.yearItems = this.hmma02187Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		//店舗グループセット
		//this.initTenpoGroup(false);
		this.tenpoGroupNoItems = this.hmma02187Logic.selectTenpoGroupList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		if (this.tenpoGroupNoItems != null && this.tenpoGroupNoItems.size() == 1) {

			FormListDto formListDto = this.tenpoGroupNoItems.get(0);
			tenpoGroupNo = Integer.parseInt(formListDto.getValue());
		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	public boolean gettenpoGroupNoDisabled(){

		if (this.tenpoGroupNoItems != null && this.tenpoGroupNoItems.size() > 1) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender()throws ParseException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//再来店分析が重いので10件固定にする
//		//１ページのデータ件数リストの設定
//		if(null == this.pageLimit02182Items)
//			this.pageLimit02182Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.monthlySelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		//比較表作成
		this.createHikaku(false);

		return null;
	}

	/**
	 * 比較表作成
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	public void createHikaku(final boolean initPageFlg) throws NumberFormatException, ParseException{

		//部門
		this.goodsSectionItems = this.hmma02187Logic.selectGoodsSectionList(this.hansokuUserDto.getCompanyCd());

		//スタッフランキング
		this.srthItems = this.hmma02187Logic.selectRanking(this.hansokuUserDto.getCompanyCd(), this.year, this.month, this.tenpoGroupNo);

		//施術部門
		this.titleSectionUsedCourseTicketsDtoItems = this.hmma02187Logic.getGoodsSectionUsedCourseTicketsDtoList();

		//商品グループごと人数
		this.titleGoodsGroupHeadCountItems = this.hmma02187Logic.getGoodsGroupHeadCountDtoList();
	}

	/**
	 * 表作成ボタン（非表示、年・月・店舗変更時押される）
	 * @return
	 */
	public Class<?> doCreate()throws ParseException{

		//選択店舗グループ名取得
		//this.setTenpoGroupName();

		//売上実績表作成
		this.createHikaku(true);

		return null;

	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * エクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		// ファイルの生成
		hmma02187Logic.createExportFile(tmpFolder, this);

		// ファイルパスの取得
		String filename = hmma02187Logic.getExportResultDirectoryPath( this.hansokuUserDto.getCompanyCd() ) +
		                  File.separator + this.tmpFolder +
		                  File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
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

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrthRowStyleClass() {

		String ret = "nowrap";

		//偶数行
		if(( this.srthIndex + 1) % 2 == 0)ret += " " + HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * 店舗切り替えボタン表示可否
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",12)";
	}

	/**
	 * 商品別契約高 横サイズ
	 *
	 * @return
	 */
	public int getGoodsSectionContractTitleColspan() {

		if (this.goodsSectionItems != null) {
			return this.goodsSectionItems.size();
		} else {
			return 0;
		}
	}

	/**
	 * 商品別契約高 縦サイズ
	 *
	 * @return
	 */
	public int getGoodsSectionContractTitleRowspan() {

		if (this.isExsistsSectionUsedCourseTickets()) {
			return 2;
		} else {
			return 1;
		}
	}

	/**
	 * 商品別契約高の有無
	 * @return
	 */
	public boolean isExsistsGoodsSection() {

		if (this.goodsSectionItems != null && this.goodsSectionItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 施術の有無
	 * @return
	 */
	public boolean isExsistsSectionUsedCourseTickets() {

		if (this.titleSectionUsedCourseTicketsDtoItems != null && this.titleSectionUsedCourseTicketsDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *
	 * @return
	 */
	public int getuTitleRowspan() {

		if (this.isExsistsSectionUsedCourseTickets()) {
			return 3;
		}
		if (this.isExsistsGoodsSection() || isExsistsGoodsGroupHeadCount()) {
			return 2;
		} else {
			return 1;
		}
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle1Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle2Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle3Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle4Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle5Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle6Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle7Rowspan() {
		return getuTitleRowspan();
	}
	/**
	 *
	 * @return
	 */
	public int getuTitle8Rowspan() {
		return getuTitleRowspan();
	}

	/**
	 * 施術 横サイズ
	 *
	 * @return
	 */
	public int getSectionColspan() {

		if (this.titleSectionUsedCourseTicketsDtoItems != null) {
			return this.titleSectionUsedCourseTicketsDtoItems.size();
		} else {
			return 0;
		}
	}
	/**
	 * 施術時間
	 * @return
	 */
	public int getsectionWorkingMinsColspan() {
		return getSectionColspan();
	}
	/**
	 * 施術金額
	 * @return
	 */
	public int getsectionSaleProceedsColspan() {
		return getSectionColspan();
	}
	/**
	 * 施術人数
	 * @return
	 */
	public int getsectionHeadCountColspan() {
		return getSectionColspan();
	}

	/**
	 * 施術の横サイズ
	 * @return
	 */
	public int gettitleOperationColspan() {
		if (this.isExsistsSectionUsedCourseTickets()) {

			return 3 + this.titleSectionUsedCourseTicketsDtoItems.size()*3;
		} else {
			return 0;
		}
	}

	/**
	 * 商品グループごと人数の有無
	 * @return
	 */
	public boolean isExsistsGoodsGroupHeadCount() {

		if (this.titleGoodsGroupHeadCountItems != null && this.titleGoodsGroupHeadCountItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品グループごと人数の横サイズ
	 *
	 * @return
	 */
	public int gettitleGoodsGroupColspan() {

		if (this.titleGoodsGroupHeadCountItems != null) {
			return this.titleGoodsGroupHeadCountItems.size();
		} else {
			return 0;
		}
	}

	/**
	 * 商品別契約高 縦サイズ
	 *
	 * @return
	 */
	public int gettitleGoodsGroupRowspan() {

		if (this.isExsistsSectionUsedCourseTickets()) {
			return 2;
		} else {
			return 1;
		}
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return true;
//		}else{
//			return false;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}

	}

}
