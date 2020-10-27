/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02300Page;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02310Page;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 天候別入客数・売上高・商品販売数
 * @author matuda
 */
public class Hmma02204Page extends Hmma022Page{

	/*----------------------------------------------*/
	/* save data 									*/
	/*----------------------------------------------*/

//	/**
//	* 検索条件店舗グループコード
//	*/
//	@SubapplicationScope
//	@Required
//	public String schTenpoGroup;
	/*----------------------------------------------*/
	/* 店舗グループ					*/
	/*----------------------------------------------*/
//	/**
//	* 検索条件項目（店舗グループリスト）
//	*/
//	@PageScope
//	public List<FormListDto> schTenpoGroupItems;
//	/**
//	* 権限店舗グループ区分
//	*/
//	@PageScope
//	public String kengenTenpoGroupKbn;
//	/**
//	* 選択店舗グループ名
//	*/
//	@PageScope
//	public String selectTenpoGroupName;

	/*----------------------------------------------*/
	/* 入力項目										*/
	/*----------------------------------------------*/

	/**
	 * 分析期間開始
	 */
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析期間終了
	 */
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 選択天候区分リスト
	 */
	@PageScope
	public List<FormListDto> schWeatherItems;
	/**
	 * 選択中の天候区分
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	public String schWeather;
	/**
	 * 表示天候区分リスト
	 */
	@PageScope
	public List<String> weatherNameItems;
	/**
	 * 天候区分名
	 */
	@PageScope
	public String weatherName;
	/**
	 * 天候区分内客数リスト
	 */
	@PageScope
	public List<Long> headCntItems;
	/**
	 * 天候区分内客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long headCnt;
	/**
	 * 天候区分内売上高リスト
	 */
	@PageScope
	public List<Long> salTotalItems;
	/**
	 * 天候区分内売上高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long salTotal;
	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;
	/**
	 * 一覧絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup;
	/**
	 * 商品名カットサイズ
	 */
	@PageScope
	public Integer cutGdsGoodsNameSize;

	//----------商品別売上集計START-----------


	/**
	 * 商品別のIndex
	 */
	@PageScope
	public int salGoodsIndex;
	/**
	 * 選択天候商品売上表
	 */
	@PageScope
	public List<SalesCustomerDto> salGoodsItems;

	/**
	 *　リスト項目名
	 */
	@PageScope
	public String kbnName;
	/**
	 *　リスト項目名文字数カット
	 */
	@PageScope
	public String kbnCutName;
	/**
	 * 0
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal zeroData;
	/**
	 * 1
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal oneData;
	/**
	 * 2
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal twoData;
	/**
	 * 3
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal thrData;
	/**
	 * 4
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal fouData;
	/**
	 * 5
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal fivData;
	/**
	 * 6
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal sixData;
	/**
	 * 7
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal svnData;
	/**
	 * 8
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal eitData;
	/**
	 * 9
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal ninData;
	/**
	 * 10
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal tenData;
	/**
	 * 11
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal elvData;
	/**
	 * 12
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal twlData;
	/**
	 * 13
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal trtData;
	/**
	 * 14
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal fotData;
	/**
	 * 15
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal fitData;
	/**
	 * 16
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal sitData;
	/**
	 * 17
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal svtData;
	/**
	 * 18
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal etnData;
	/**
	 * 19
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal nitData;
	/**
	 * 20
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal twtData;
	/**
	 * 21
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal ttoData;
	/**
	 * 22
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal tttData;
	/**
	 * 23
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public BigDecimal ttsData;
	/**
	 * リスト項目内合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long kbnTotal;
	/**
	 * データ項目単位
	 */
	@PageScope
	public String dataTaniName;
	/**
	 * 合計単位
	 */
	@PageScope
	public String kbnTotalTaniName;

	/**
	 * 区分の内容が過去の物の時のフラグ（マスタから削除されたデータ）
	 */
	@PageScope
	public boolean kbnOldFlag;
	//----------商品別売上集計START-----------

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely0;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely1;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely2;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely3;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely4;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely5;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely6;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely7;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely8;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely9;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely10;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely11;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely12;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely13;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely14;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely15;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely16;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely17;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely18;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely19;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely20;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely21;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely22;

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely23;

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeEndPara;


	/*----------------------------------------------*/
	/* 画面制御										*/
	/*----------------------------------------------*/

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 検索条件（天候） をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean weatherSelected;

	/**
	 * 店舗グループ（ajaxパラメータ）
	 */
	@PageScope
	public String changeTenpoGroupNo;

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma02204Logic hmma02204Logic;

	/**
	 *　商品グループ共通ロジック
	 */
	public GoodsGroupLogic goodsGroupLogic;

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02204";

	/*------------------*/
	/*-メソッド        -*/
	/*------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception {

//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();


		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		this.graphParaSet();
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 他サブアプリケーションから店舗グループが受け渡された場合設定する
		if(this.schTenpoGroupRedirect != null){
			this.schTenpoGroup = this.schTenpoGroupRedirect;
		}

//		//画面入力パラメータチェック
//		if(null == this.analyzeSta
//		|| null == this.analyzeEnd){
//		throw new Exception(this.labelHelper.getLabelValue("E0000001"));
//		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//商品グループリストの設定
		if(null == this.schGoodsGroupItems){

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			this.schGoodsGroupItems =
				this.goodsGroupLogic.getGoodsGroupList(
						this.getHansokuUserDto().getCompanyCd(),
						officeCd);

			//過去の商品グループを追加　売上詳細に商品グループを持つので削除
//			this.schGoodsGroupItems.add(new FormListDto(HmConst.GOSGROUP_OLD_LABEL,HmConst.GOSGROUP_OLD_VALUE));
		}

//		getGoodsGroup();
		//天候区分取得
		if( null == this.schWeatherItems ){
			this.schWeatherItems = this.hmCommonLogic.getFormList( null , HmConst.HCD_POS_WEATHER);
		}

		//選択天候商品別リスト取得
		this.serch();

//		this.cpjJobNameItems = this.hmma02202Logic.selectCustomerJobName(this);
//		this.format(HmConst.WEEK_MONDAY);
		return null;
	}


	private void getGoodsGroup() {
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		if (officeCd != null) {
			this.schGoodsGroupItems =
				this.goodsGroupLogic.getGoodsGroupList(
						this.getHansokuUserDto().getCompanyCd(),
						officeCd);
	}	}


	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch(){
//		//選択期間チェック
//		this.validation();
		//商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02204.KbnName.cutsize");
		//天候選択チェック　nullの場合　最初の天候を取得
		if( GrStr.isBlank(this.schWeather) )this.schWeather = this.schWeatherItems.get(0).getValue();
		//選択天候商品売上表
		this.salGoodsItems = this.hmma02204Logic.selGoodsLisDataSet( this );
		//天候別リスト取得
		this.hmma02204Logic.weatherKbnLis( this );


	}

	/**
	 * @return
	 */
	public Class prerender() {

//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		if(this.isTenpo()){

			//選択店舗グループ名取得
			if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

			getGoodsGroup();
			this.serch();

//		//商品グループ選択時
//		if( this.listSelected ){
//			//検索
//			this.serch();
//			//初期化
//			this.listSelected = false;
//		}
//		//天候リスト選択時
//		if( this.weatherSelected ){
//			//検索
//			this.serch();
//			//初期化
//			this.weatherSelected = false;
//		}
		}
		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}


	/**
	 *
	 *
	 */
	private void graphParaSet(){

		this.analyzeStaPara = this.analyzeSta;

		this.analyzeEndPara = this.analyzeEnd;

	}

	/**
	 * 営業分析メインに戻る
	 * @return
	 */
	public Class doHmma02200() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02200Page.class;
	}

	public Class doCreate() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//検索
		this.serch();
		//グラフ選択日付セット
		this.graphParaSet();

		return null;
	}

	/**
	 * スタッフ必要人数の算出へ遷移
	 * @return
	 */
	public Class doHmma02202() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02202Page.class;
	}

	/**
	 * 売上高別高低比較へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02300() {

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02300Page.class;
	}

	/**
	 * 売上高別高低比較2へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02310() {

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		this.schTenpoGroupRedirect = this.schTenpoGroup;
		return Hmma02310Page.class;
	}


	/**
	 * 入力値チェック
	 * 　チェック項目
	 * 　１．開始日が終了日よりも過去日で入力されているかどうか
	 * 　２．分析最大期間を超過しているかどうか
	 */
//	private void validation() {

//	// 開始日が終了日より未来日の場合は入力エラー
//	final String staStr = GrDate.timestampToStr( this.analyzeSta, "yyyyMMdd" );
//	final long staLong = Long.valueOf( staStr );
//	final String endStr = GrDate.timestampToStr( this.analyzeEnd, "yyyyMMdd" );
//	final long endLong = Long.valueOf( endStr );
//	if( staLong > endLong ) {
//	throw new SRuntimeException( "Iapp1221" );
//	}

//	// 終了日に未来日が入力された場合はエラー
//	final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
//	final long nowtimeLong = Long.valueOf( nowtimeStr );
//	if( endLong > nowtimeLong ) {
//	throw new SRuntimeException( "Iapp1223" );
//	}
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
	 * 比較表の項目名ツールチップのダイナミックプロパティ(詳細リンク有)
	 * @return
	 */
	public String getKbnNameTpTitle() {
		return this.kbnName;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSalGoodsrowStyleClass() {

		if (this.salGoodsIndex == 0) {
			return HmConst.CLASS_TR_HILIGHT_RED + "fNumber cellRight bottomBorder";
		} else if (this.salGoodsIndex == 1) {
			return HmConst.CLASS_TR_HILIGHT_ORANGE + "fNumber cellRight bottomBorder";
		} else {
			if(this.kbnOldFlag)return HmConst.CLASS_TABLE_OLD_ITEM + " fNumber cellRight";
			return ( this.salGoodsIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT + " fNumber"
					: HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT + " fNumber";
		}
	}

	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph0Onclick(){
		return "callHmma02204Graph(" + this.timely0 + ")";
	}

	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph1Onclick(){
		return "callHmma02204Graph(" + this.timely1 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph2Onclick(){
		return "callHmma02204Graph(" + this.timely2 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph3Onclick(){
		return "callHmma02204Graph(" + this.timely3 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph4Onclick(){
		return "callHmma02204Graph(" + this.timely4 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph5Onclick(){
		return "callHmma02204Graph(" + this.timely5 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph6Onclick(){
		return "callHmma02204Graph(" + this.timely6 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph7Onclick(){
		return "callHmma02204Graph(" + this.timely7 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph8Onclick(){
		return "callHmma02204Graph(" + this.timely8 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph9Onclick(){
		return "callHmma02204Graph(" + this.timely9 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph10Onclick(){
		return "callHmma02204Graph(" + this.timely10 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph11Onclick(){
		return "callHmma02204Graph(" + this.timely11 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph12Onclick(){
		return "callHmma02204Graph(" + this.timely12 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph13Onclick(){
		return "callHmma02204Graph(" + this.timely13 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph14Onclick(){
		return "callHmma02204Graph(" + this.timely14 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph15Onclick(){
		return "callHmma02204Graph(" + this.timely15 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph16Onclick(){
		return "callHmma02204Graph(" + this.timely16 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph17Onclick(){
		return "callHmma02204Graph(" + this.timely17 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph18Onclick(){
		return "callHmma02204Graph(" + this.timely18 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph19Onclick(){
		return "callHmma02204Graph(" + this.timely19 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph20Onclick(){
		return "callHmma02204Graph(" + this.timely20 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph21Onclick(){
		return "callHmma02204Graph(" + this.timely21 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph22Onclick(){
		return "callHmma02204Graph(" + this.timely22 + ")";
	}
	/**
	 * 天候時間帯グラフ
	 * @return
	 */
	public String getGraph23Onclick(){
		return "callHmma02204Graph(" + this.timely23 + ")";
	}

	/**
	 * 表示スタイル0
	 * @return
	 */
	public String getZeroStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME02;
	}

	/**
	 * 表示スタイル1
	 * @return
	 */
	public String getOneStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME02;
	}

	/**
	 * 表示スタイル2
	 * @return
	 */
	public String getTwoStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME02;
	}

	/**
	 * 表示スタイル3
	 * @return
	 */
	public String getThrStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME02;
	}

	/**
	 * 表示スタイル4
	 * @return
	 */
	public String getFouStyleClass(){

		if(this.salGoodsIndex < 2) return HmConst.CLASS_RIGHT_BORDER;
		
		return HmConst.CLASS_TIME02_RIGHT_BORDER;
	}

	/**
	 * 表示スタイル5
	 * @return
	 */
	public String getFivStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME03;
	}

	/**
	 * 表示スタイル6
	 * @return
	 */
	public String getSixStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME03;
	}

	/**
	 * 表示スタイル7
	 * @return
	 */
	public String getSvnStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME03;
	}

	/**
	 * 表示スタイル8
	 * @return
	 */
	public String getEitStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME03;
	}

	/**
	 * 表示スタイル9
	 * @return
	 */
	public String getNinStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME03;
	}

	/**
	 * 表示スタイル10
	 * @return
	 */
	public String getTenStyleClass(){

		if(this.salGoodsIndex < 2) return HmConst.CLASS_RIGHT_BORDER;
		
		return HmConst.CLASS_TIME03_RIGHT_BORDER;
	}

	/**
	 * 表示スタイル11
	 * @return
	 */
	public String getElvStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME04;
	}

	/**
	 * 表示スタイル12
	 * @return
	 */
	public String getTwlStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME04;
	}

	/**
	 * 表示スタイル13
	 * @return
	 */
	public String getTrtStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME04;
	}

	/**
	 * 表示スタイル14
	 * @return
	 */
	public String getFotStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME04;
	}

	/**
	 * 表示スタイル15
	 * @return
	 */
	public String getFitStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME04;
	}

	/**
	 * 表示スタイル16
	 * @return
	 */
	public String getSitStyleClass(){

		if(this.salGoodsIndex < 2) return HmConst.CLASS_RIGHT_BORDER;
		
		return HmConst.CLASS_TIME04_RIGHT_BORDER;
	}

	/**
	 * 表示スタイル17
	 * @return
	 */
	public String getsvtStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME01;
	}

	/**
	 * 表示スタイル18
	 * @return
	 */
	public String getEtnStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME01;
	}

	/**
	 * 表示スタイル19
	 * @return
	 */
	public String getNitStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME01;
	}

	/**
	 * 表示スタイル20
	 * @return
	 */
	public String getTwtStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME01;
	}

	/**
	 * 表示スタイル21
	 * @return
	 */
	public String getTtoStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME01;
	}

	/**
	 * 表示スタイル22
	 * @return
	 */
	public String getTttStyleClass(){

		if(this.salGoodsIndex < 2) return HmConst.CLASS_RIGHT_BORDER;
		
		return HmConst.CLASS_TIME01_RIGHT_BORDER;
	}

	/**
	 * 表示スタイル23
	 * @return
	 */
	public String getTtsStyleClass(){

		if(this.salGoodsIndex < 2) return "";
		
		return HmConst.CLASS_TIME02;
	}

	/**
	 * 表示スタイル0
	 * @return
	 */
	public String getZeroStyle(){

		if( !new BigDecimal(0).equals( this.zeroData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getZeroData().equals( this.zeroData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル1
	 * @return
	 */
	public String getOneStyle(){

		if( !new BigDecimal(0).equals( this.oneData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getOneData().equals( this.oneData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル2
	 * @return
	 */
	public String getTwoStyle(){

		if( !new BigDecimal(0).equals( this.twoData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTwoData().equals( this.twoData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル3
	 * @return
	 */
	public String getThrStyle(){

		if( !new BigDecimal(0).equals( this.thrData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getThrData().equals( this.thrData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル4
	 * @return
	 */
	public String getFouStyle(){

		if( !new BigDecimal(0).equals( this.fouData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getFouData().equals( this.fouData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル5
	 * @return
	 */
	public String getFivStyle(){

		if( !new BigDecimal(0).equals( this.fivData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getFivData().equals( this.fivData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル6
	 * @return
	 */
	public String getSixStyle(){

		if( !new BigDecimal(0).equals( this.sixData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getSixData().equals( this.sixData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル7
	 * @return
	 */
	public String getSvnStyle(){

		if( !new BigDecimal(0).equals( this.svnData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getSvnData().equals( this.svnData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル8
	 * @return
	 */
	public String getEitStyle(){

		if( !new BigDecimal(0).equals( this.eitData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getEitData().equals( this.eitData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル9
	 * @return
	 */
	public String getNinStyle(){

		if( !new BigDecimal(0).equals( this.ninData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getNinData().equals( this.ninData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル10
	 * @return
	 */
	public String getTenStyle(){

		if( !new BigDecimal(0).equals( this.tenData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTenData().equals( this.tenData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル11
	 * @return
	 */
	public String getElvStyle(){

		if( !new BigDecimal(0).equals( this.elvData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getElvData().equals( this.elvData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル12
	 * @return
	 */
	public String getTwlStyle(){

		if( !new BigDecimal(0).equals( this.twlData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTwlData().equals( this.twlData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル13
	 * @return
	 */
	public String getTrtStyle(){

		if( !new BigDecimal(0).equals( this.trtData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTrtData().equals( this.trtData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル14
	 * @return
	 */
	public String getFotStyle(){

		if( !new BigDecimal(0).equals( this.fotData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getFotData().equals( this.fotData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル15
	 * @return
	 */
	public String getFitStyle(){

		if( !new BigDecimal(0).equals( this.fitData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getFitData().equals( this.fitData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル16
	 * @return
	 */
	public String getSitStyle(){

		if( !new BigDecimal(0).equals( this.sitData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getSitData().equals( this.sitData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル17
	 * @return
	 */
	public String getSvtStyle(){

		if( !new BigDecimal(0).equals( this.svtData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getSvtData().equals( this.svtData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル18
	 * @return
	 */
	public String getEtnStyle(){

		if( !new BigDecimal(0).equals( this.etnData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getEtnData().equals( this.etnData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル19
	 * @return
	 */
	public String getNitStyle(){

		if( !new BigDecimal(0).equals( this.nitData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getNitData().equals( this.nitData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}

	/**
	 * 表示スタイル20
	 * @return
	 */
	public String getTwtStyle(){

		if( !new BigDecimal(0).equals( this.twtData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTwtData().equals( this.twtData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル21
	 * @return
	 */
	public String getTtoStyle(){

		if( !new BigDecimal(0).equals( this.ttoData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTtoData().equals( this.ttoData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル22
	 * @return
	 */
	public String getTttStyle(){

		if( !new BigDecimal(0).equals( this.tttData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTttData().equals( this.tttData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 表示スタイル23
	 * @return
	 */
	public String getTtsStyle(){

		if( !new BigDecimal(0).equals( this.ttsData ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getTtsData().equals( this.ttsData )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
	}
	/**
	 * 合計スタイル
	 * @return
	 */
	public String getTotalStyle(){

		if( !new Long(0).equals( this.kbnTotal ) && this.salGoodsIndex >= 2 && this.hmma02204Logic.getMaxDto().getKbnTotal().equals( this.kbnTotal )){
			//最大スタイルクラス指定
			return HmConst.STYLE_MAX;
		}else{
			//通常
			return "";
		}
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

//	/**
//	* 偶数行と奇数行の色を変えるダイナミックプロパティ
//	*
//	* @return cssのクラス名
//	*/
//	public String getCpjPerJobrow() {
//	return ( this.cpjPerJobIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN
//	: HmConst.CLASS_ODD;
//	}

/*----------------------------------------------*/
/* ajax											*/
/*----------------------------------------------*/

	/**
	 * 商品グループの取得
	 *
	 * @return 商品グループリスト
	 */
	public String ajaxChangeTenpoGroup(){

		if(null == this.changeTenpoGroupNo) throw new SRuntimeException("Eapp0001");

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.changeTenpoGroupNo));

		//商品グループリストの取得
		List<FormListDto> flList =
			this.goodsGroupLogic.getGoodsGroupList(
					this.getHansokuUserDto().getCompanyCd(),
					officeCd);

		String ret = JSON.encode(flList);

		return ret;
	}

}
