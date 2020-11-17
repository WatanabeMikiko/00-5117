package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrDate;

/**
 * リピート率集計
 * 葉山一色様カスタマイズ
 * @author shirokawa
 */
public class Hmma02271Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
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
	 * 年(選択年)
	 */
	@PageScope
	public Integer year;

	/**
	 * 月(選択月)
	 */
	@PageScope
	public Integer month;

	/**
	 * リピート率集計
	 */
	@PageScope
	public List<Hmma02271RepeatRateDto> repeatRateItems;

	/**
	 * リピート率集計インデックス
	 */
	@PageScope
	public Integer repeatRateIndex;

	/**
	 * 顧客名（新患名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 予約年月日
	 */
	@PageScope
	@TimestampConverter(pattern="MM月dd日")
	public Timestamp reservationDate;
	/**
	 * 担当者名
	 */
	@PageScope
	public String tantouName;
	/**
	 * 1回目
	 */
	@PageScope
	public String count1;
	/**
	 * 2回目
	 */
	@PageScope
	public String count2;
	/**
	 * 3回目
	 */
	@PageScope
	public String count3;
	/**
	 * 4回目
	 */
	@PageScope
	public String count4;
	/**
	 * 5回目
	 */
	@PageScope
	public String count5;
	/**
	 * 6回目
	 */
	@PageScope
	public String count6;
	/**
	 * 7回目
	 */
	@PageScope
	public String count7;
	/**
	 * 8回目
	 */
	@PageScope
	public String count8;
	/**
	 * 9回目
	 */
	@PageScope
	public String count9;
	/**
	 * 10回目
	 */
	@PageScope
	public String count10;

	/**
	 * 1回目カウント合計
	 */
	@PageScope
	public Integer sumCnt1;
	/**
	 * 2回目カウント合計
	 */
	@PageScope
	public Integer sumCnt2;
	/**
	 * 3回目カウント合計
	 */
	@PageScope
	public Integer sumCnt3;
	/**
	 * 4回目カウント合計
	 */
	@PageScope
	public Integer sumCnt4;
	/**
	 * 5回目カウント合計
	 */
	@PageScope
	public Integer sumCnt5;
	/**
	 * 6回目カウント合計
	 */
	@PageScope
	public Integer sumCnt6;
	/**
	 * 7回目カウント合計
	 */
	@PageScope
	public Integer sumCnt7;
	/**
	 * 8回目カウント合計
	 */
	@PageScope
	public Integer sumCnt8;
	/**
	 * 9回目カウント合計
	 */
	@PageScope
	public Integer sumCnt9;
	/**
	 * 10回目カウント合計
	 */
	@PageScope
	public Integer sumCnt10;

	/**
	 * 2回目リピート率
	 */
	@PageScope
	public String repeatRate2;
	/**
	 * 3回目リピート率
	 */
	@PageScope
	public String repeatRate3;
	/**
	 * 4回目リピート率
	 */
	@PageScope
	public String repeatRate4;
	/**
	 * 5回目リピート率
	 */
	@PageScope
	public String repeatRate5;
	/**
	 * 6回目リピート率
	 */
	@PageScope
	public String repeatRate6;
	/**
	 * 7回目リピート率
	 */
	@PageScope
	public String repeatRate7;
	/**
	 * 8回目リピート率
	 */
	@PageScope
	public String repeatRate8;
	/**
	 * 9回目リピート率
	 */
	@PageScope
	public String repeatRate9;
	/**
	 * 10回目リピート率
	 */
	@PageScope
	public String repeatRate10;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 画面ID
//	 */
//	@PageScope
//	private static final String PAGE_ID = "hmma_hmma022_hmma02271";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02271Logic hmma02271Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//年リスト取得
		this.yearItems = this.hmma02271Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年-1ヶ月) デフォルト値は一ヶ月前
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.addMonthTs(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月-1ヶ月)デフォルト値は一ヶ月前
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.addMonthTs(GrDate.getSysTimestamp(), -1), "MM"));

		return null;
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

		//店舗グループ名設定
		this.setTenpoGroupName();

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		//リピート率集計作成
		this.createRepeatRate();

		return null;
	}

	/**
	 * 店舗選択
	 * @return
	 */
	public Class<?> doSelectTenpoGroup() {

		//リピート率集計作成
		this.createRepeatRate();

		return null;
	}

	/**
	 * カレンダー選択
	 * @return
	 */
	public Class<?> doSelectMonthlyCalendar(){

		//リピート率集計作成
		this.createRepeatRate();

		return null;
	}

	/**
	 * リピート率集計作成
	 */
	public void createRepeatRate() {

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//リピート率集計取得
		this.repeatRateItems = this.hmma02271Logic.createRepeatRate(this.hansokuUserDto.getCompanyCd(), officeCd, this.year, this.month);

		//合計カウント作成
		this.sumCnt1 = 0;
		this.sumCnt2 = 0;
		this.sumCnt3 = 0;
		this.sumCnt4 = 0;
		this.sumCnt5 = 0;
		this.sumCnt6 = 0;
		this.sumCnt7 = 0;
		this.sumCnt8 = 0;
		this.sumCnt9 = 0;
		this.sumCnt10 = 0;
		for(Hmma02271RepeatRateDto repeatRate : this.repeatRateItems) {
			if("1".equals(repeatRate.getCount1()))  this.sumCnt1++;
			if("1".equals(repeatRate.getCount2()))  this.sumCnt2++;
			if("1".equals(repeatRate.getCount3()))  this.sumCnt3++;
			if("1".equals(repeatRate.getCount4()))  this.sumCnt4++;
			if("1".equals(repeatRate.getCount5()))  this.sumCnt5++;
			if("1".equals(repeatRate.getCount6()))  this.sumCnt6++;
			if("1".equals(repeatRate.getCount7()))  this.sumCnt7++;
			if("1".equals(repeatRate.getCount8()))  this.sumCnt8++;
			if("1".equals(repeatRate.getCount9()))  this.sumCnt9++;
			if("1".equals(repeatRate.getCount10())) this.sumCnt10++;
		}

		//リピート率計算
		this.repeatRate2  = this.hmma02271Logic.formatPercent(this.sumCnt2 , this.sumCnt1);
		this.repeatRate3  = this.hmma02271Logic.formatPercent(this.sumCnt3 , this.sumCnt1);
		this.repeatRate4  = this.hmma02271Logic.formatPercent(this.sumCnt4 , this.sumCnt1);
		this.repeatRate5  = this.hmma02271Logic.formatPercent(this.sumCnt5 , this.sumCnt1);
		this.repeatRate6  = this.hmma02271Logic.formatPercent(this.sumCnt6 , this.sumCnt1);
		this.repeatRate7  = this.hmma02271Logic.formatPercent(this.sumCnt7 , this.sumCnt1);
		this.repeatRate8  = this.hmma02271Logic.formatPercent(this.sumCnt8 , this.sumCnt1);
		this.repeatRate9  = this.hmma02271Logic.formatPercent(this.sumCnt9 , this.sumCnt1);
		this.repeatRate10 = this.hmma02271Logic.formatPercent(this.sumCnt10, this.sumCnt1);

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

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getRepeatRateRowStyleClass() {
		String ret = "";
		//偶数行
		if(( this.repeatRateIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * 1回目のクラス
	 * @return
	 */
	public String getCount1tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count1)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 2回目のクラス
	 * @return
	 */
	public String getCount2tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count2)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 3回目のクラス
	 * @return
	 */
	public String getCount3tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count3)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 4回目のクラス
	 * @return
	 */
	public String getCount4tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count4)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 5回目のクラス
	 * @return
	 */
	public String getCount5tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count5)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 6回目のクラス
	 * @return
	 */
	public String getCount6tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count6)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 7回目のクラス
	 * @return
	 */
	public String getCount7tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count7)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 8回目のクラス
	 * @return
	 */
	public String getCount8tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count8)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 9回目のクラス
	 * @return
	 */
	public String getCount9tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count9)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}
	/**
	 * 10回目のクラス
	 * @return
	 */
	public String getCount10tdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if("1".equals(this.count10)) ret += HmConst.CLASS_CELL_RIGHT;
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
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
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
		return "selectMonthlyCalendar(" + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar(" + this.label + ",12)";
	}

	/**
	 * RFM分析への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class<?> doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

}
