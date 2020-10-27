/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * @author shimajiri
 *
 */
public class Hmma02300Page extends Hmma023Page{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma023_hmma02300";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02300Logic hmma02300Logic;

	/*----------------------------------------------*/
	/* 入力項目										*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 期間分析ボタンdisabled設定フラグ
	 * (営業時間が登録されているかどうか
	 * true：登録さていない　
	 * false：登録されている)
	 */
	@PageScope
	public boolean termAnaBtnDisabled;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 売上高平均(上位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesUp;
	public String salesUp;
	/**
	 * 売上高平均(下位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesDwn;
	public String salesDwn;
	/**
	 * 入客数平均(上位20％)
	 */
//	@NumberConverter(pattern="#,###.#")
	@PageScope
//	public BigDecimal headUp;
	public String headUp;
	/**
	 * 入客数平均(下位20％)
	 */
//	@NumberConverter(pattern="#,###.#")
	@PageScope
//	public BigDecimal headDwn;
	public String headDwn;
	/**
	 * 客席回転数平均(上位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal headParSeatUp;
	public String headParSeatUp;
	/**
	 * 客席回転数平均(下位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal headParSeatDwn;
	public String headParSeatDwn;
	/**
	 * 一人当たり単価平均(上位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesParHeadUp;
	public String salesParHeadUp;
	/**
	 * 一人当たり単価平均(下位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesParHeadDwn;
	public String salesParHeadDwn;
	/**
	 * 一人当たり注文数平均(上位20％)
	 */
//	@NumberConverter(pattern="#,###.#")
	@PageScope
//	public BigDecimal amountParHeadUp;
	public String amountParHeadUp;
	/**
	 * 一人当たり注文数平均(下位20％)
	 */
//	@NumberConverter(pattern="#,###.#")
	@PageScope
//	public BigDecimal amountParHeadDwn;
	public String amountParHeadDwn;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
			// 入力値チェック
			this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//他サブアプリケーションから店舗グループが受け渡された場合設定する
		if(this.schTenpoGroupRedirect != null){
			this.schTenpoGroup = this.schTenpoGroupRedirect;
		}

		// 画面初期値設定
		this.setFirstValue();
		this.setFirstParam();
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

//		// 画面表示制御
//		this.setDispObject();

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}
	/**
	 * 画面初期値設定
	 *
	 */
	private void setFirstValue() throws Exception{

		//店舗グループセット
		this.initTenpoGroup(false);

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
			// 入力値チェック
			this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		}

		if( null != this.analyzeSta && null != this.analyzeEnd ) {
			// 入力値チェック
			this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
			return;
		}

		// 分析開始・終了期間の初期値とする日付の計算値を取得
		// マシン日付から当変数の値を日加算した日付を初期値とする
		final Integer startDayAgo =
			this.hmCommonLogic.getIntegerParam( null, null, "analyze.start.day" );
		final Integer endDayAgo =
			this.hmCommonLogic.getIntegerParam( null, null, "analyze.end.day" );

		this.analyzeSta = GrDate.addDate( GrDate.getSysTimestamp(), startDayAgo );
		this.analyzeEnd = GrDate.addDate( GrDate.getSysTimestamp(), endDayAgo );

	}

	/**
	 *
	 * @throws Exception
	 */
	public void setFirstParam()throws Exception{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//分析開始日から分析終了日までの休日を抜いた日数×20％(端数切り上げ)
		BigDecimal limit = new BigDecimal(
				this.hmma02300Logic.salesRankDao.selectWeekCount(
						this.getHansokuUserDto().getCompanyCd(),
						null,
						GrDate.timestampToStr(this.analyzeSta,"yyyy/MM/dd"),
						GrDate.timestampToStr(this.analyzeEnd,"yyyy/MM/dd"),
						this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup))) * 0.2).setScale(0, BigDecimal.ROUND_UP);
		//上位２０％の日付
		String[] upDate = (String[])this.hmma02300Logic.salesRankDao.selectSalesUp(
				this.getHansokuUserDto().getCompanyCd(), GrDate.timestampToStr(this.analyzeSta,"yyyy/MM/dd"), GrDate.timestampToStr(this.analyzeEnd,"yyyy/MM/dd"),
				HmConst.POS_RETURNED_SAL,limit.intValue(), officeCd).toArray(new String[]{});

		if(upDate == null || upDate.length == 0){

			this.analyzeStaPara = this.analyzeSta;
			this.analyzeEndPara = this.analyzeEnd;
			throw new SRuntimeException("Iapp1235");
		}

		//下位２０％の日付
		String[] dwnDate = (String[])this.hmma02300Logic.salesRankDao.selectSalesDwn(
				this.getHansokuUserDto().getCompanyCd(), GrDate.timestampToStr(this.analyzeSta,"yyyy/MM/dd"), GrDate.timestampToStr(this.analyzeEnd,"yyyy/MM/dd")
				, HmConst.POS_RETURNED_SAL,limit.intValue(), officeCd).toArray(new String[]{});

		if(dwnDate == null || dwnDate.length == 0){

			this.analyzeStaPara = this.analyzeSta;
			this.analyzeEndPara = this.analyzeEnd;
			throw new SRuntimeException("Iapp1235");
		}

		this.salesUp = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getSalesUp(this,upDate,limit,officeCd)),1,"&nbsp;",true);
		this.salesDwn = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getSalesDwn(this,dwnDate,limit,officeCd)),1,"&nbsp;", true);
		this.headUp = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getHeadUp(this,upDate,limit,officeCd)),1,"&nbsp;",false);
		this.headDwn = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getHeadDwn(this,dwnDate,limit,officeCd)),1,"&nbsp;",false);
		this.headParSeatUp = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getHeadParSeatUp(this,upDate,limit,officeCd)),1,"&nbsp;",false);
		this.headParSeatDwn = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getHeadParSeatDwn(this,dwnDate,limit,officeCd)),1,"&nbsp;",false);
		this.salesParHeadUp = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getSalesParHeadUp(this,upDate,limit,officeCd)),1,"&nbsp;",true);
		this.salesParHeadDwn = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getSalesParHeadDwn(this,dwnDate,limit,officeCd)),1,"&nbsp;",true);
		this.amountParHeadUp = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getAmountParHeadUp(this, upDate, limit,officeCd)),1,"&nbsp;",false);
		this.amountParHeadDwn = GrStr.fractionSpace(String.valueOf(this.hmma02300Logic.getAmountParHeadDwn(this,dwnDate,limit,officeCd)),1,"&nbsp;",false);

	}

	public Class doCalculate()throws Exception{

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

//		this.hmma02300Logic.validata(this.analyzeSta, this.analyzeEnd);
		this.setFirstParam();

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;
	}

	public Class doSelectTenpoGroup()throws Exception{

		Timestamp backUpAnalyzeSta = this.analyzeSta;
		Timestamp backUpAnalyzeEnd = this.analyzeEnd;

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		this.setFirstParam();

		this.analyzeSta = backUpAnalyzeSta;
		this.analyzeEnd = backUpAnalyzeEnd;

		return null;
	}

	/*----------------------------*/
	/*-ページ遷移   			 -*/
	/*----------------------------*/

//	/**
//	 * 売上高平均
//	 */
//	public Class doHmma02301() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02301Page.class;
//	}
//
//	/**
//	 * 入客数平均
//	 */
//	public Class doHmma02302() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02302Page.class;
//	}
//
//	/**
//	 * 客席回転率平均
//	 * @return
//	 */
//	public Class doHmma02303() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02303Page.class;
//	}
//
//	/**
//	 * 	一人当たり単価平均
//	 * @return
//	 */
//	public Class doHmma02304() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02304Page.class;
//	}
//
//	/**
//	 * 一人当たり注文数平均
//	 * @return
//	 */
//	public Class doHmma02305() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02305Page.class;
//	}
//
//	/**
//	 * 営業分析に戻る
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeStaRedirect,analyzeEndRedirect")
//	public Class doHmma02200() {
////		// 入力値チェック
////		this.validation();
//
//		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
//		this.analyzeStaRedirect = this.analyzeStaPara;
//		this.analyzeEndRedirect = this.analyzeEndPara;
//
//		return Hmma02200Page.class;
//	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * [売上高平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02301Disabled() {

		return this.termAnaBtnDisabled;
	}

	/**
	 * [入客数平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02302Disabled() {

		return this.termAnaBtnDisabled;
	}

	/**
	 * [客席回転率平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02303Disabled() {

		return this.termAnaBtnDisabled;
	}

	/**
	 * [一人当たり単価平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02304Disabled() {

		return this.termAnaBtnDisabled;
	}

	/**
	 * [一人当たり注文数平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02305Disabled() {

		return this.termAnaBtnDisabled;
	}

	/**
	 * [営業分析に戻る]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02200Disabled() {

		return this.termAnaBtnDisabled;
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
}
