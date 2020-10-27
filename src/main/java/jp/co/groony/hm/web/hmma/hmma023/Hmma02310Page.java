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
 * @author fukuie
 *
 */
public class Hmma02310Page extends Hmma023Page{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma023_hmma02310";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02310Logic hmma02310Logic;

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
	 * 客層別入客数平均(上位20％)
	 */
	//@NumberConverter(pattern="#,###.#")
	@PageScope
	//public BigDecimal customerToHeadUp;
	public String customerToHeadUp;
	/**
	 * 客層別入客数平均(下位20％)
	 */
	@PageScope
	//@NumberConverter(pattern="#,###.#")
//	public BigDecimal customerToHeadDwn;
	public String customerToHeadDwn;
	/**
	 * 割引利用率(上位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal discountUp;
	public String discountUp;
	/**
	 * 割引利用率(下位20％)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal discountDwn;
	public String discountDwn;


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

////		// 画面表示制御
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
				this.hmma02310Logic.salesRankDao.selectWeekCount(
						this.getHansokuUserDto().getCompanyCd(),
						null,
						GrDate.timestampToStr(this.analyzeSta,"yyyy/MM/dd"),
						GrDate.timestampToStr(this.analyzeEnd,"yyyy/MM/dd"),this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup))) * 0.2).setScale(0, BigDecimal.ROUND_UP);
		//上位２０％の日付
		String[] upDate = (String[])this.hmma02310Logic.salesRankDao.selectSalesUp(
				this.getHansokuUserDto().getCompanyCd(), GrDate.timestampToStr(this.analyzeSta,"yyyy/MM/dd"), GrDate.timestampToStr(this.analyzeEnd,"yyyy/MM/dd"),
				HmConst.POS_RETURNED_SAL,limit.intValue(), officeCd).toArray(new String[]{});
		// 日付なしのとき
		if(upDate == null || upDate.length == 0){

			this.analyzeStaPara = this.analyzeSta;
			this.analyzeEndPara = this.analyzeEnd;
			throw new SRuntimeException("Iapp1235");
		}

		//下位２０％の日付
		String[] dwnDate = (String[])this.hmma02310Logic.salesRankDao.selectSalesDwn(
				this.getHansokuUserDto().getCompanyCd(), GrDate.timestampToStr(this.analyzeSta,"yyyy/MM/dd"), GrDate.timestampToStr(this.analyzeEnd,"yyyy/MM/dd")
				, HmConst.POS_RETURNED_SAL,limit.intValue(), officeCd).toArray(new String[]{});
		// 日付なしのとき
		if(dwnDate == null || dwnDate.length == 0){

			this.analyzeStaPara = this.analyzeSta;
			this.analyzeEndPara = this.analyzeEnd;
			throw new SRuntimeException("Iapp1235");
		}


		this.customerToHeadUp = GrStr.fractionSpace(String.valueOf(this.hmma02310Logic.getCustomerToHeadUp(this, upDate,officeCd,limit)),1,"&nbsp;",false);
		this.customerToHeadDwn = GrStr.fractionSpace(String.valueOf(this.hmma02310Logic.getCustomerToHeadDwn(this, dwnDate,officeCd,limit)),1,"&nbsp;",false);
		this.discountUp = GrStr.fractionSpace(String.valueOf(this.hmma02310Logic.getDiscountUp(this, upDate,officeCd,limit)),1,"&nbsp;",false);
		this.discountDwn = GrStr.fractionSpace(String.valueOf(this.hmma02310Logic.getDiscountDwn(this, dwnDate,officeCd,limit)),1,"&nbsp;",false);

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
//	 * 客層別入客数平均
//	 * @return
//	 */
//	public Class doHmma02306() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02306Page.class;
//	}

//	/**
//	 * 割引利用率平均
//	 * @return
//	 */
//	public Class doHmma02307() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02307Page.class;
//	}

//	/**
//	 * 天候割合
//	 * @return
//	 */
//	public Class doHmma02308() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02308Page.class;
//	}

//	/**
//	 * 曜日割合
//	 * @return
//	 */
//	public Class doHmma02309() {
////		// 入力値チェック
////		this.validation();
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02309Page.class;
//	}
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
	 * [客層別入客数平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02306Disabled() {

		return this.termAnaBtnDisabled;
	}

	/**
	 * [割引利用率平均]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02307Disabled() {

		return this.termAnaBtnDisabled;
	}
	/**
	 * [天候割合]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02308Disabled() {

		return this.termAnaBtnDisabled;
	}
	/**
	 * [曜日割合]ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma02309Disabled() {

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
