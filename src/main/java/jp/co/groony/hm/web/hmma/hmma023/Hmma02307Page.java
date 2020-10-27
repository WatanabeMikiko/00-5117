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
 *
 * 売上高別高低比較－割引利用率平均
 *
 * @author kakuta
 *
 */
public class Hmma02307Page extends Hmma023Page{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma023_hmma02307";

	/**
	 * 割引利用率平均ロジック
	 */
	public Hmma02307Logic hmma02307Logic;

	/**
	 * 時間インデックス
	 */
	@PageScope
	public int openTimeIndex;

	/**
	 * 時間リスト
	 */
	@PageScope
	public List<SalesRankDto> openTimeItems;

	/**
	 * 時間
	 */
	@PageScope
	public String openTime;

	/**
	 * 上位20％インデックス
	 */
	@PageScope
	public int salesUpIndex;

	/**
	 * 上位20％リスト
	 */
	@PageScope
	public List<SalesRankDto> salesUpItems;

	/**
	 * 上位20％
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesUp;
	public String salesUpText;

	/**
	 * 下位20％インデックス
	 */
	@PageScope
	public int salesDwnIndex;

	/**
	 * 下位20％リスト
	 */
	@PageScope
	public List<SalesRankDto> salesDwnItems;

	/**
	 * 下位20％
	 */
	@PageScope
//	@NumberConverter(pattern="#,###.#")
//	public BigDecimal salesDwn;
	public String salesDwnText;

	/**
	 * 上位20％合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public BigDecimal salesUpSum;

	/**
	 * 売り上げ上位20％合計（表示用）
	 */
	@PageScope
	public String salesUpSumText;

	/**
	 * 下位20％合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public BigDecimal salesDwnSum;

	/**
	 * 売上下位20％合計（表示用）
	 */
	@PageScope
	public String salesDwnSumText;

	/*----------------------------------------------*/
	/* グラフ表示項目								*/
	/*----------------------------------------------*/

	/**
	 * グラフコメント
	 */
	public String salRankGraphChartMap;

	/**
	 * グラフイメージURL
	 */
	public String salRankGraphImg;

	/**
	 * 表・グラフ表示フラグ
	 */
	@PageScope
	public boolean dispFlg;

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

		//データセット
		this.openTimeItems = this.salesUpItems = this.salesDwnItems = this.hmma02307Logic.rankDaysList(this);

		//営業時間未設定
		if(this.openTimeItems == null || this.openTimeItems.size() == 0){
			//表・グラフの非表示
			this.dispFlg = false;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		this.salesUpSum = this.hmma02307Logic.getSumUp();
		this.salesDwnSum = this.hmma02307Logic.getSumDwn();

		this.salesUpSumText = GrStr.fractionSpace(String.valueOf(this.salesUpSum.floatValue()),1,"&nbsp;",true);
		this.salesDwnSumText = GrStr.fractionSpace(String.valueOf(this.salesDwnSum.floatValue()),1,"&nbsp;",true);


		//グラフ作成
		this.salRankGraphImg = this.hmma02307Logic.createJfree(
				this.getHansokuUserDto().getCompanyCd(),this.openTimeItems,this.salesUpSum,this.salesDwnSum,"割引利用率平均");
		this.salRankGraphChartMap = this.hmma02307Logic.getRankGraphMapTag();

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
			this.analyzeStaPara = this.analyzeSta;
			this.analyzeEndPara = this.analyzeEnd;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		//グラフ作成
		this.salRankGraphImg = this.hmma02307Logic.createJfree(
				this.getHansokuUserDto().getCompanyCd(),this.openTimeItems,this.salesUpSum,this.salesDwnSum,"割引利用率平均");
		this.salRankGraphChartMap = this.hmma02307Logic.getRankGraphMapTag();

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;
	}
	/**
	 * 算出する
	 */
	public Class doCalculate() throws Exception{

				// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//計算メソッド呼び出し
		this.openTimeItems = this.salesUpItems = this.salesDwnItems =
			this.hmma02307Logic.rankDaysList(this);

		//営業時間未設定
		if(this.openTimeItems == null || this.openTimeItems.size() == 0){
			//表・グラフの非表示
			this.dispFlg = false;
			this.analyzeStaPara = this.analyzeSta;
			this.analyzeEndPara = this.analyzeEnd;
			return null;
		}else{
			//表・グラフの表示
			this.dispFlg = true;
		}

		this.salesUpSum = this.hmma02307Logic.getSumUp();
		this.salesDwnSum = this.hmma02307Logic.getSumDwn();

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
			this.hmma02307Logic.rankDaysList(this);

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

		this.salesUpSum = this.hmma02307Logic.getSumUp();
		this.salesDwnSum = this.hmma02307Logic.getSumDwn();

		this.salesUpSumText = GrStr.fractionSpace(String.valueOf(this.salesUpSum.floatValue()),1,"&nbsp;",true);
		this.salesDwnSumText = GrStr.fractionSpace(String.valueOf(this.salesDwnSum.floatValue()),1,"&nbsp;",true);

		//グラフ作成
		this.salRankGraphImg = this.hmma02307Logic.createJfree(
				this.getHansokuUserDto().getCompanyCd(),this.openTimeItems,this.salesUpSum,this.salesDwnSum,"割引利用率平均");
		this.salRankGraphChartMap = this.hmma02307Logic.getRankGraphMapTag();

		this.analyzeSta = backUpAnalyzeSta;
		this.analyzeEnd = backUpAnalyzeEnd;

		return null;

	}

//	/**
//	 * 初期化
//	 */
//	public void validation() throws Exception{
//		//エラーチェック
//		this.hmma02307Logic.validata(this.analyzeSta, this.analyzeEnd);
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
	/* 定数											*/
	/*----------------------------------------------*/
//	public Class doHmma02310() {
//
//		//分析せず画面遷移する場合は分析した時のデータに戻す
//		this.analyzeSta = this.analyzeStaPara;
//		this.analyzeEnd = this.analyzeEndPara;
//
//		return Hmma02310Page.class;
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

		return "#" + this.hmma02307Logic.getChartMapName();
	}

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
		return this.salesUpIndex == this.salesUpItems.size() -1 ? HmConst.CLASS_RIGHT_BORDER : null;
	}
	/**
	 * 偶数列と奇数列で色変え
	 * @return
	 */
	public String getsalesDwnrowStyleClass(){
//		return (this.salesDwnIndex + 1) % 2 == 1 ? HmConst.CLASS_ODD:HmConst.CLASS_EVEN;
		return this.salesDwnIndex == this.salesDwnItems.size() -1 ? HmConst.CLASS_RIGHT_BORDER : null;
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
