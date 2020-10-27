/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 売上高別高低比較－売上高平均
 * @author shimajiri
 *
 */
public class Hmma02301Page extends Hmma023Page{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma023_hmma02301";

	/**
	 *
	 */
	public Hmma02301Logic hmma02301Logic;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 *
	 */
	@PageScope
	public int openTimeIndex;

	/**
	 * 営業時間リスト
	 */
	@PageScope
	public List<SalesRankDto> openTimeItems;

	/**
	 * 営業時間
	 */
	@PageScope
	public String openTime;

	/**
	 *
	 */
	@PageScope
	public int salesUpIndex;

	/**
	 * 売上上位20％リスト
	 */
	@PageScope
	public List<SalesRankDto> salesUpItems;

	/**
	 * 売り上げ上位20％(1時間当たり)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesUp;
	public String salesUpText;

	/**
	 *
	 */
	@PageScope
	public int salesDwnIndex;

	/**
	 * 売上下位20％リスト
	 */
	@PageScope
	public List<SalesRankDto> salesDwnItems;
	/**
	 * 売上下位20％(1時間当たり)
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesDwn;
	public String salesDwnText;
	/**
	 * 売り上げ上位20％合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###.#")
	public BigDecimal salesUpSum;
	/**
	 * 売り上げ上位20％合計（表示用）
	 */
	@PageScope
	public String salesUpSumText;
	/**
	 * 売上下位20％合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###.#")
	public BigDecimal salesDwnSum;
	/**
	 * 売上下位20％合計（表示用）
	 */
	@PageScope
	public String salesDwnSumText;

	/**
	 * 表・グラフ表示フラグ
	 */
	@PageScope
	public boolean dispFlg;

	/*----------------------------------------------*/
	/* グラフ表示項目								*/
	/*----------------------------------------------*/
	/**
	 * グラフマップ
	 */
	public String salRankGraphChartMap;
	/**
	 * グラフパス
	 */
	public String salRankGraphImg;

	/*----------------------------------------------*/
	/* メソッド　								　　*/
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

		//店舗グループセット
		this.initTenpoGroup(false);

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		//計算メソッド呼び出し
		this.openTimeItems = this.salesUpItems = this.salesDwnItems =
			this.hmma02301Logic.rankDaysList(this);

		//営業時間未設定
		if(this.openTimeItems == null || this.openTimeItems.size() == 0){
			//表・グラフの非表示
			this.dispFlg = false;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		this.salesUpSum = this.hmma02301Logic.getSumUp();
		this.salesDwnSum = this.hmma02301Logic.getSumDwn();

		this.salesUpSumText = GrStr.fractionSpace(String.valueOf(this.salesUpSum.floatValue()),1,"&nbsp;",true);
		this.salesDwnSumText = GrStr.fractionSpace(String.valueOf(this.salesDwnSum.floatValue()),1,"&nbsp;",true);

		//グラフ作成
		this.salRankGraphImg = this.hmma02301Logic.createJfree(
				this.getHansokuUserDto().getCompanyCd(),this.openTimeItems,this.salesUpSum,this.salesDwnSum,"売上高平均");
		this.salRankGraphChartMap = this.hmma02301Logic.getRankGraphMapTag();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

//		画面表示制御
//		this.setDispObject();

		//店舗グループ名設定
		this.setTenpoGroupName();
		//営業時間未設定
		if(this.openTimeItems == null || this.openTimeItems.size() == 0){
			//表・グラフの非表示
			this.dispFlg = false;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		//グラフ作成
		this.salRankGraphImg = this.hmma02301Logic.createJfree(
				this.getHansokuUserDto().getCompanyCd(),this.openTimeItems,this.salesUpSum,this.salesDwnSum,"売上高平均");
		this.salRankGraphChartMap = this.hmma02301Logic.getRankGraphMapTag();

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;
	}
	/**
	 * 算出する
	 */
	public Class doCalculate() throws Exception{
//		this.validation();

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//計算メソッド呼び出し
		this.openTimeItems = this.salesUpItems = this.salesDwnItems =
			this.hmma02301Logic.rankDaysList(this);

		//営業時間未設定
		if(this.openTimeItems == null && this.openTimeItems.size() == 0){
			//表・グラフの非表示
			this.dispFlg = false;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		this.salesUpSum = this.hmma02301Logic.getSumUp();
		this.salesDwnSum = this.hmma02301Logic.getSumDwn();

		this.salesUpSumText = GrStr.fractionSpace(String.valueOf(this.salesUpSum.floatValue()),1,"&nbsp;",true);
		this.salesDwnSumText = GrStr.fractionSpace(String.valueOf(this.salesDwnSum.floatValue()),1,"&nbsp;",true);


		return null;
	}

	/**
	 * 算出する（店舗選択時）
	 * @return
	 */
	public Class doSelectTenpoGroup()throws Exception{

		Timestamp backUpAnalyzeSta = this.analyzeSta;
		Timestamp backUpAnalyzeEnd = this.analyzeEnd;

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//計算メソッド呼び出し
		this.openTimeItems = this.salesUpItems = this.salesDwnItems =
			this.hmma02301Logic.rankDaysList(this);

		//営業時間未設定
		if(this.openTimeItems == null){
			//表・グラフの非表示
			this.dispFlg = false;
			this.analyzeSta = backUpAnalyzeSta;
			this.analyzeEnd = backUpAnalyzeEnd;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		this.salesUpSum = this.hmma02301Logic.getSumUp();
		this.salesDwnSum = this.hmma02301Logic.getSumDwn();

		this.salesUpSumText = GrStr.fractionSpace(String.valueOf(this.salesUpSum.floatValue()),1,"&nbsp;",true);
		this.salesDwnSumText = GrStr.fractionSpace(String.valueOf(this.salesDwnSum.floatValue()),1,"&nbsp;",true);

		//グラフ作成
		this.salRankGraphImg = this.hmma02301Logic.createJfree(
				this.getHansokuUserDto().getCompanyCd(),this.openTimeItems,this.salesUpSum,this.salesDwnSum,"売上高平均");
		this.salRankGraphChartMap = this.hmma02301Logic.getRankGraphMapTag();

		this.analyzeSta = backUpAnalyzeSta;
		this.analyzeEnd = backUpAnalyzeEnd;

		return null;

	}

//	/**
//	 * 初期化
//	 */
//	public void validation() throws Exception{
//		//エラーチェック
//		this.hmma02301Logic.validata(this.analyzeSta, this.analyzeEnd);
//		final String endStr = GrDate.timestampToStr( this.analyzeEnd, "yyyyMMdd" );
//		final long endLong = Long.valueOf( endStr );
//		// 分析を行う限界の期間(月単位)を取得
//		final Integer limitMonth =
//			this.hmCommonLogic.getIntegerParam( null, null, "analyze.limit.month" );
//		if( null == limitMonth || 0 == limitMonth) {
//			// 限界期間が設定されていない場合はエラーなし
//			return;
//		}
//		// 開始日付から分析期間の限界の日時を取得
//		final Calendar staCal = Calendar.getInstance();
//		staCal.setTime( this.analyzeSta );
//		staCal.add( Calendar.MONTH, limitMonth );
//		final java.util.Date limitDate = staCal.getTime();
//		final String limitDateStr = GrDate.dateToStr( limitDate, "yyyyMMdd" );
//		final long limitDateLong = Long.valueOf( limitDateStr );
//		// 分析最大期間を超過している場合は入力エラー
//		if( limitDateLong <= endLong ) {
//			final List<Integer> li = new ArrayList<Integer>();
//			li.add( limitMonth );
//			throw new SRuntimeException( "Iapp1222", li.toArray() );
//		}
//	}
	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/
//	/**
//	 *
//	 * @author shimajiri;
//	 */
//	public Class doHmma02300() {
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02300Page.class;
//	}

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

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * 画像のソース
	 */
	public String getSalRankGraphImgSrc(){

		return  "hmma02399.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.salRankGraphImg;
	}

	/**
	 * Usemap設定
	 * @return
	 * @throws IOException
	 */
	public String getSalRankGraphImgUsemap() {

		return "#" + this.hmma02301Logic.getChartMapName();
	}
//	/**
//	 * グラフの表示・非表示
//	 */
//	public String getSalRankGraphImgStyle(){
//
//		return this.salRankGraphImg != null ? "display:inline;":"display:none;";
//	}

	/*----------*/
	/*-表色変え-*/
	/*----------*/
//	/**
//	 * 偶数列と奇数列で色変え
//	 * @return
//	 */
//	public String getopenTimerowStyleClass(){
//		return (this.openTimeIndex + 1) % 2 == 1 ? HmConst.CLASS_ODD:HmConst.CLASS_EVEN;
//	}
	/**
	 * 偶数列と奇数列で色変え
	 * @return
	 */
	public String getsalesUprowStyleClass(){
//		return (this.salesUpIndex + 1) % 2 == 1 ? HmConst.CLASS_ODD:HmConst.CLASS_EVEN;
		return this.salesUpIndex == this.salesUpItems.size() - 1 ? HmConst.CLASS_RIGHT_BORDER :null;
	}
	/**
	 * 偶数列と奇数列で色変え
	 * @return
	 */
	public String getsalesDwnrowStyleClass(){
//		return (this.salesDwnIndex + 1) % 2 == 1 ? HmConst.CLASS_ODD:HmConst.CLASS_EVEN;
		return this.salesDwnIndex == this.salesDwnItems.size() - 1 ? HmConst.CLASS_RIGHT_BORDER :null;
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


}
