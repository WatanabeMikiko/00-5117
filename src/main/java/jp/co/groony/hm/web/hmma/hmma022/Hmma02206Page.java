/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 再来店分析
 * @author shimajiri
 *
 */
public class Hmma02206Page extends Hmma022Page{

	/*------------------------------*/
	/*画面メンバー　　　　　　　　　*/
	/*------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02206";
	/**
	 * 画面ロジック
	 */
	public Hmma02206Logic hmma02206Logic;
	/*------------------------------*/
	/*画面選択項目　　　　　　　　　*/
	/*------------------------------*/

	/**
	 * 分析終了月
	 */
	@SubapplicationScope
	@Required(target="doCalculate,doFirstVisitNotRevisit,doRepeaterVisitNotRevisit,doSecondVisitNotRevisit")
	@TimestampConverter(pattern="yyyy年M月")
	public Timestamp selMonth;

	/**
	 * 選択可能な最初の月
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年M月")
	public Timestamp firstMonth;

	/**
	 * 選択可能な最後の月（今月）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年M月")
	public Timestamp lastMonth;

	/**
	 * 担当者ID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 担当者IDリスト
	 */
	@PageScope
	public List<FormListDto> haUserIdItems;

	/**
	 * 分析期間
	 */
	@SubapplicationScope
	public Integer monthSpan;

	/*----------------------------*/
	/*画面表示項目　　　　　　　　*/
	/*----------------------------*/
	/**
	 * 月単位再来店分析データ情報
	 */
	@PageScope
	public List<RevisitAnalyzeMonthDto> revisitAnalyzeMonthItems;
	/**
	 * 月単位再来店分析データ情報インデックス
	 */
	@PageScope
	public Integer revisitAnalyzeMonthIndex;

	//ここからRevisitAnalyzeMonthDto項目
	/**
	 * 年月
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年M月")
	public Timestamp month;

	/**
	 * 再来店分析データ情報DTO（新規）
	 */
	@PageScope
	public List<RevisitAnalyzeDto> firstRevisitAnalyzeItems;

	/**
	 * 再来店分析データ情報DTO（新規）インデックス
	 */
	@PageScope
	public Integer firstRevisitAnalyzeIndex;

	/**
	 * 再来店分析データ情報DTO（2回目）
	 */
	@PageScope
	public List<RevisitAnalyzeDto> secondRevisitAnalyzeItems;

	/**
	 * 再来店分析データ情報DTO（2回目）インデックス
	 */
	@PageScope
	public Integer secondRevisitAnalyzeIndex;

	/**
	 * 再来店分析データ情報DTO（リピーター）
	 */
	@PageScope
	public List<RevisitAnalyzeDto> repeaterRevisitAnalyzeItems;

	/**
	 * 再来店分析データ情報DTO（リピーター）
	 */
	@PageScope
	public Integer repeaterRevisitAnalyzeIndex;


	//ここまでRevisitAnalyzeMonthDto項目

	//ここからRevisitAnalyzeDto項目
	/**
	 * 当月初来店人数
	 */
	@PageScope
	public Integer firstVisit;

	/**
	 * 当月又は1ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit01Count;
	/**
	 * 当月又は1ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit01PercentDisp;
	/**
	 * 当月又は1ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit01DispFlg;

	/**
	 * 2ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit02Count;
	/**
	 * 2ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit02PercentDisp;
	/**
	 * 2ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit02DispFlg;

	/**
	 * 3ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit03Count;
	/**
	 * 3ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit03PercentDisp;
	/**
	 * 3ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit03DispFlg;

	/**
	 * 4ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit04Count;
	/**
	 * 4ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit04PercentDisp;
	/**
	 * 4ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit04DispFlg;

	/**
	 * 5ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit05Count;
	/**
	 * 5ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit05PercentDisp;
	/**
	 * 5ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit05DispFlg;

	/**
	 * 6ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit06Count;
	/**
	 * 6ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit06PercentDisp;
	/**
	 * 6ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit06DispFlg;

	/**
	 * 7ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit07Count;
	/**
	 * 7ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit07PercentDisp;
	/**
	 * 7ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit07DispFlg;

	/**
	 * 8ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit08Count;
	/**
	 * 8ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit08PercentDisp;
	/**
	 * 8ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit08DispFlg;

	/**
	 * 9ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit09Count;
	/**
	 * 9ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit09PercentDisp;
	/**
	 * 9ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit09DispFlg;

	/**
	 * 10ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit10Count;
	/**
	 * 10ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit10PercentDisp;
	/**
	 * 10ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit10DispFlg;

	/**
	 * 11ヵ月後再来店人数
	 */
	@PageScope
	public Integer revisit11Count;
	/**
	 * 11ヵ月後累計再来店率
	 */
	@PageScope
	public String revisit11PercentDisp;
	/**
	 * 11ヵ月後表示フラグ
	 */
	@PageScope
	public boolean revisit11DispFlg;

	/**
	 * 累計再来店人数
	 */
	@PageScope
	public Integer revisitTotalCount;
	/**
	 * 累計再来店率
	 */
	@PageScope
	public String revisitTotalPercentDisp;

	/**
	 * 失客数
	 */
	@PageScope
	public Integer notRevisitCount;
	/**
	 * 失客率
	 */
	@PageScope
	public String notRevisitPercentDisp;
	/**
	 * 失客顧客No一覧
	 */
	@PageScope
	public List<String> notRevisitKaiinNoItems;

	/**
	 * 前埋め用文字リスト（値の先頭を左にずらすために挿入する文字リスト）
	 */
	@PageScope
	public List<String> fillItems;
	/**
	 * 前埋め用文字（値の先頭を左にずらすために挿入する文字）
	 */
	@PageScope
	public String fill;
	//ここまでRevisitAnalyzeDto項目

	/**
	 * 再来店年月リスト
	 */
	@PageScope
	public List<Timestamp> revisitMonthItems;
	/**
	 * 再来店年月
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年M月")
	public Timestamp revisitMonth;

	/**
	 * 来店年月（次画面パラメータ）
	 */
	@SubapplicationScope
	public Timestamp visitMonthPara;
	/**
	 * 分析終了月（次画面パラメータ）
	 */
	@SubapplicationScope
	public Timestamp analyzeEndMonthPara;
	/**
	 * 来店区分（新規・2回目・3回目以上）（次画面パラメータ）
	 */
	@SubapplicationScope
	public String visitKbnPara;
	/**
	 * 失客顧客No一覧（次画面パラメータ）
	 */
	@SubapplicationScope
	public List<String> notRevisitKaiinNoItemsPara;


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

	/**
	 * 新規区分
	 */
	private static final String FIRST_KBN = "0";

	/**
	 * 2回目区分
	 */
	private static final String SECOND_KBN = "1";

	/**
	 * 3回目区分
	 */
	private static final String REPEATER_KBN = "2";

	/*--------------------------*/
	/*メソッド　　　　　　　　　*/
	/*--------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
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


		this.format();
		//初期月設定(今月)
		if( null == this.selMonth ) this.selMonth = GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM),HmConst.FORMAT_YYYYMM);
		//再来店分析のデフォルト期間
		if( null == this.monthSpan ) this.monthSpan = Integer.valueOf( this.hmCommonLogic.getParam( HmConst.HMMA02206_REVISIT_ANALYZE_MONTH_SPAN ).getParamValue() );

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//データ取得
		this.revisitAnalyzeMonthItems = this.hmma02206Logic.calculate(this.getHansokuUserDto().getCompanyCd(), officeCd, this.haUserId, this.selMonth, this.monthSpan);

		//再来年月設定
		this.revisitMonthItems = new ArrayList<Timestamp>();
		for(int index=1;index < this.revisitAnalyzeMonthItems.size();index++)this.revisitMonthItems.add(this.revisitAnalyzeMonthItems.get(index).getMonth());

		//アフターフォロー分析で選択した顧客をクリア
		this.hmma02206Logic.allSelectOff(this.request.getRequestedSessionId());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//配信設定（担）リストの設定
		if (GrStr.isNumeric(this.schTenpoGroup)) {
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.haUserIdItems = this.hmma02206Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), officeCd);
		}

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 初期化
	 */
	public void format() throws Exception{

		this.firstMonth = this.hmma02206Logic.getFirstMonth(this.getHansokuUserDto().getCompanyCd());
		this.lastMonth = GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM),HmConst.FORMAT_YYYYMM);
//		this.haUserIdItems = this.hmma02206Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd());

	}
	/**
	 * 分析する
	 * @return
	 * @throws Exception
	 */
	public Class doCalculate() throws Exception{
		//店舗グループセット
		this.initTenpoGroup(false);

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//データ取得
		this.revisitAnalyzeMonthItems = this.hmma02206Logic.calculate(this.getHansokuUserDto().getCompanyCd(), officeCd, this.haUserId, this.selMonth, this.monthSpan);

		//再来年月設定
		this.revisitMonthItems = new ArrayList<Timestamp>();
		for(int index=1;index < this.revisitAnalyzeMonthItems.size();index++)this.revisitMonthItems.add(this.revisitAnalyzeMonthItems.get(index).getMonth());

		return null;
	}

	/**
	 * 失客顧客一覧（新規）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeSta,analyzeEnd,schTenpoGroup,visitMonthPara,analyzeEndMonthPara,visitKbnPara,notRevisitKaiinNoItemsPara,selMonth,monthSpan,haUserId")
	public Class doFirstVisitNotRevisit() {

		RevisitAnalyzeMonthDto ramDto = this.revisitAnalyzeMonthItems.get(this.revisitAnalyzeMonthIndex);
		this.visitMonthPara = ramDto.getMonth();
		this.analyzeEndMonthPara = this.selMonth;
		this.visitKbnPara = FIRST_KBN;
		this.notRevisitKaiinNoItemsPara = ramDto.getFirstRevisitAnalyzeItems().get(0).getNotRevisitKaiinNoItems();

		return Hmma02228Page.class;
	}
	/**
	 * 失客顧客一覧（2回目）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeSta,analyzeEnd,schTenpoGroup,visitMonthPara,analyzeEndMonthPara,visitKbnPara,notRevisitKaiinNoItemsPara,selMonth,monthSpan,haUserId")
	public Class doSecondVisitNotRevisit() {

		RevisitAnalyzeMonthDto ramDto = this.revisitAnalyzeMonthItems.get(this.revisitAnalyzeMonthIndex);
		this.visitMonthPara = ramDto.getMonth();
		this.analyzeEndMonthPara = this.selMonth;
		this.visitKbnPara = SECOND_KBN;
		this.notRevisitKaiinNoItemsPara = ramDto.getSecondRevisitAnalyzeItems().get(0).getNotRevisitKaiinNoItems();

		return Hmma02228Page.class;
	}
	/**
	 * 失客顧客一覧（リピーター）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeSta,analyzeEnd,schTenpoGroup,visitMonthPara,analyzeEndMonthPara,visitKbnPara,notRevisitKaiinNoItemsPara,selMonth,monthSpan,haUserId")
	public Class doRepeaterVisitNotRevisit() {

		RevisitAnalyzeMonthDto ramDto = this.revisitAnalyzeMonthItems.get(this.revisitAnalyzeMonthIndex);
		this.visitMonthPara = ramDto.getMonth();
		this.analyzeEndMonthPara = this.selMonth;
		this.visitKbnPara = REPEATER_KBN;
		this.notRevisitKaiinNoItemsPara = ramDto.getRepeaterRevisitAnalyzeItems().get(0).getNotRevisitKaiinNoItems();

		return Hmma02228Page.class;
	}

	/**
	 * 店舗選択
	 * @author kakuta
	 *
	 * @return
	 */
	public Class doSelectTenpoGroup() {
		return Hmma02206Page.class;
	}

	/*----------------------------------------------*/
	/* ページ遷移								　　*/
	/*----------------------------------------------*/

	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeSta,analyzeEnd")
	public Class doHmma02200() {


		return Hmma02200Page.class;
	}

	/**
	 * RFM分析への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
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
	public String getrevisitAnalyzeMonthrow1StyleClass() {
		return ( this.revisitAnalyzeMonthIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getrevisitAnalyzeMonthrow2StyleClass() {
		return ( this.revisitAnalyzeMonthIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getrevisitAnalyzeMonthrow3StyleClass() {
		return ( this.revisitAnalyzeMonthIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getrevisitAnalyzeMonthrow4StyleClass() {
		return ( this.revisitAnalyzeMonthIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getrevisitAnalyzeMonthrow5StyleClass() {
		return ( this.revisitAnalyzeMonthIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getrevisitAnalyzeMonthrow6StyleClass() {
		return ( this.revisitAnalyzeMonthIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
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
	 * 失客顧客一覧クリックイベント
	 * @return
	 */
	public String getdoFirstVisitNotRevisitLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02206Form:revisitAnalyzeMonthItems-1:" + this.revisitAnalyzeMonthIndex +  ":firstRevisitAnalyzeItems-1:0:doFirstVisitNotRevisit');";
	}

	/**
	 * 失客顧客一覧クリックイベント
	 * @return
	 */
	public String getdoSecondVisitNotRevisitLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02206Form:revisitAnalyzeMonthItems-1:" + this.revisitAnalyzeMonthIndex + ":secondRevisitAnalyzeItems-2:0:doSecondVisitNotRevisit');";
	}

	/**
	 * 失客顧客一覧クリックイベント
	 * @return
	 */
	public String getdoRepeaterVisitNotRevisitLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02206Form:revisitAnalyzeMonthItems-1:" + this.revisitAnalyzeMonthIndex + ":repeaterRevisitAnalyzeItems-3:0:doRepeaterVisitNotRevisit');";
	}


	/**
	 * 再来店月Colspan設定
	 * @return
	 */
	public String getrevisitMonthThColspan(){
		if (this.revisitMonthItems == null) {
			return "0";
		}
		return Integer.valueOf(this.revisitMonthItems.size()).toString();
	}

	/**
	 * 失客顧客一覧（新規）表示可否設定
	 * @return
	 */
	public boolean getfirstVisitNotRevisitDisp() {
		return !this.revisitAnalyzeMonthItems.get(this.revisitAnalyzeMonthIndex).getFirstRevisitAnalyzeItems().get(0).getNotRevisitCount().equals(Integer.valueOf("0"));
	}
	/**
	 * 失客顧客一覧（2回目）表示可否設定
	 * @return
	 */
	public boolean getsecondVisitNotRevisitDisp() {
		return !this.revisitAnalyzeMonthItems.get(this.revisitAnalyzeMonthIndex).getSecondRevisitAnalyzeItems().get(0).getNotRevisitCount().equals(Integer.valueOf("0"));
	}
	/**
	 * 失客顧客一覧（リピーター）表示可否設定
	 * @return
	 */
	public boolean getrepeaterVisitNotRevisitDisp() {
		return !this.revisitAnalyzeMonthItems.get(this.revisitAnalyzeMonthIndex).getRepeaterRevisitAnalyzeItems().get(0).getNotRevisitCount().equals(Integer.valueOf("0"));
	}

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

}
