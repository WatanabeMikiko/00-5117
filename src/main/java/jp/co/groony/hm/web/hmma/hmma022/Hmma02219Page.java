/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.SalesTrendTotalDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;


/**
 *
 * 購入動向分析
 * @author shimajiri
 *
 */
public class Hmma02219Page extends Hmma022Page{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma022_hmma02219";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02219Logic hmma02219Logic;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始日の曜日
	 */
	@PageScope
	public String stratWeekCd;

	/**
	 * 分析終了日の曜日
	 */
	@PageScope
	public String endWeekCd;

	/**
	 * 一人当たり平均単価情報一覧のインデックス
	 */
	public int salesAddIndex;

	/**
	 * 一人当たり平均単価情報リスト
	 */
	@SubapplicationScope
	public List<SalesTrendTotalDto> salesAddItems;

	/**
	 * 売上日時
	 */
	public Date openDate;

	/**
	 * 曜日テキスト
	 */
	public String weekText;

	/**
	 * 休日フラグ
	 */
	public boolean holidayFlg;

	/**
	 * 座席フラグ
	 */
	public boolean seatFlg;

	/**
	 * 売上フラグ
	 * @author shimajiri
	 */
	public boolean salFlg;
	/*-------------男性--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	public String mensSalTotalPerHeadCntText;

	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	public String mensSadAmountPerHeadCntText;

	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	public String mensSalTotalPerGroupCntText;

	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	public String mensSadAmountPerGroupCntText;

	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */
	public String mensSumSalHeadCountText;

	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	public String mensSumSalTotalText;
	/**
	 * 客席回転数
	 * @author shimajiri:2010/12/29
	 */
	public String mensHeadCntPerSeatCntText;
	/**
	 * 新規客-入客数
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrFirstHeadCountText;
	/**
	 * 新規客-売上
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrFirstTotalText;
	/**
	 * 新規客-単価
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrFirstUnitTotalText;
	/**
	 * 新規客-一人当たり注文数
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrFirstAmountText;
	/**
	 * リピート客-入客数
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrRepeaterHeadCountText;
	/**
	 * リピート客-売上
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrRepeaterTotalText;
	/**
	 * リピート客-単価
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrRepeaterUnitTotalText;
	/**
	 * リピート客-一人当たり注文数
	 * @author shimajiri:2010/12/30
	 */
	public String mensSrRepeaterAmountText;

	/*-------------女性--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	public String wemensSalTotalPerHeadCntText;

	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	public String wemensSadAmountPerHeadCntText;

	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	public String wemensSalTotalPerGroupCntText;

	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	public String wemensSadAmountPerGroupCntText;

	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */
	public String wemensSumSalHeadCountText;

	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	public String wemensSumSalTotalText;
	/**
	 * 客席回転数
	 * @author shimajiri:2010/12/29
	 */
	public String wemensHeadCntPerSeatCntText;

	/**
	 * 新規客-入客数
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrFirstHeadCountText;
	/**
	 * 新規客-売上
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrFirstTotalText;
	/**
	 * 新規客-単価
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrFirstUnitTotalText;
	/**
	 * 新規客-一人当たり注文数
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrFirstAmountText;
	/**
	 * リピート客-入客数
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrRepeaterHeadCountText;
	/**
	 * リピート客-売上
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrRepeaterTotalText;
	/**
	 * リピート客-単価
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrRepeaterUnitTotalText;
	/**
	 * リピート客-注文数
	 * @author shimajiri:2010/12/30
	 */
	public String wemensSrRepeaterAmountText;



	/*-------------その他--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	public String otherSalTotalPerHeadCntText;

	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	public String otherSadAmountPerHeadCntText;

	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	public String otherSalTotalPerGroupCntText;

	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	public String otherSadAmountPerGroupCntText;

	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */
	public String otherSumSalHeadCountText;

	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	public String otherSumSalTotalText;
	/**
	 * 客席回転数
	 * @author shimajiri:2010/12/29
	 */
	public String otherHeadCntPerSeatCntText;

	/**
	 * 新規客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrFirstHeadCountText;
	/**
	 * 新規客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrFirstTotalText;
	/**
	 * 新規客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrFirstUnitTotalText;
	/**
	 * 新規客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrFirstAmountText;
	/**
	 * リピート客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrRepeaterHeadCountText;
	/**
	 * リピート客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrRepeaterTotalText;
	/**
	 * リピート客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrRepeaterUnitTotalText;
	/**
	 * リピート客-
	 * @author shimajiri:2010/12/30
	 */
	public String otherSrRepeaterAmountText;


	/*-------------全体--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	public String allsSalTotalPerHeadCntText;

	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	public String allsSadAmountPerHeadCntText;

	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	public String allsSalTotalPerGroupCntText;

	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	public String allsSadAmountPerGroupCntText;

	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */
	public String allsSumSalHeadCountText;

	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	public String allsSumSalTotalText;

	/**
	 * 客席回転数
	 * @author shimajiri:2010/12/29
	 */
	public String allsHeadCntPerSeatCntText;

	/**
	 * 新規客-入客数
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrFirstHeadCountText;
	/**
	 * 新規客-売上
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrFirstTotalText;
	/**
	 * 新規客-単価
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrFirstUnitTotalText;
	/**
	 * 新規客-注文数
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrFirstAmountText;
	/**
	 * リピート客-入客数
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrRepeaterHeadCountText;
	/**
	 * リピート客-売上
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrRepeaterTotalText;
	/**
	 * リピート客-単価
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrRepeaterUnitTotalText;
	/**
	 * リピート客-注文数
	 * @author shimajiri:2010/12/30
	 */
	public String allsSrRepeaterAmountText;


	/**
	 * 座席数テキスト
	 */
	public String scSeatCountText;

	/**
	 * 客席回転数テキスト
	 */
	public String headCntPerSeatCntText;

	/**
	 * 売上高テキスト
	 */
	public String sumSalTotalText;

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndPara;

	/**
	 * 最大値
	 */
	@PageScope
	public SalesTrendTotalDto maxDto;

	/**
	 * 休業日項目名
	 */
	@PageScope
	public String holidayColumnName;

	/*----------------------------------------------*/
	/* 平均表示用変数								*/
	/*----------------------------------------------*/
	/*---女性---------------------------------------*/
	@SubapplicationScope
	public String wemanAvgHeadCnt;
	@SubapplicationScope
	public String wemanAvgTotal;
	@SubapplicationScope
	public String wemanAvgTotalParHead;
	@SubapplicationScope
	public String wemanAvgAmountParHead;
	@SubapplicationScope
	public String wemanAvgHeadCntPerSeatCnt;
	@SubapplicationScope
	public String wemanAvgNewHeadCnt;
	@SubapplicationScope
	public String wemanAvgNewTotal;
	@SubapplicationScope
	public String wemanAvgNewTotalParHead;
	@SubapplicationScope
	public String wemanAvgNewAmountParHead;
	@SubapplicationScope
	public String wemanAvgRepHeadCnt;
	@SubapplicationScope
	public String wemanAvgRepTotal;
	@SubapplicationScope
	public String wemanAvgRepTotalParHead;
	@SubapplicationScope
	public String wemanAvgRepAmountParHead;

	/*---男性---------------------------------------*/
	@SubapplicationScope
	public String menAvgHeadCnt;
	@SubapplicationScope
	public String menAvgTotal;
	@SubapplicationScope
	public String menAvgTotalParHead;
	@SubapplicationScope
	public String menAvgAmountParHead;
	@SubapplicationScope
	public String menAvgHeadCntPerSeatCnt;
	@SubapplicationScope
	public String menAvgNewHeadCnt;
	@SubapplicationScope
	public String menAvgNewTotal;
	@SubapplicationScope
	public String menAvgNewTotalParHead;
	@SubapplicationScope
	public String menAvgNewAmountParHead;
	@SubapplicationScope
	public String menAvgRepHeadCnt;
	@SubapplicationScope
	public String menAvgRepTotal;
	@SubapplicationScope
	public String menAvgRepTotalParHead;
	@SubapplicationScope
	public String menAvgRepAmountParHead;

	/*---その他-------------------------------------*/
	@SubapplicationScope
	public String otherAvgHeadCnt;
	@SubapplicationScope
	public String otherAvgTotal;
	@SubapplicationScope
	public String otherAvgTotalParHead;
	@SubapplicationScope
	public String otherAvgAmountParHead;
	@SubapplicationScope
	public String otherAvgHeadCntPerSeatCnt;
	@SubapplicationScope
	public String otherAvgNewHeadCnt;
	@SubapplicationScope
	public String otherAvgNewTotal;
	@SubapplicationScope
	public String otherAvgNewTotalParHead;
	@SubapplicationScope
	public String otherAvgNewAmountParHead;
	@SubapplicationScope
	public String otherAvgRepHeadCnt;
	@SubapplicationScope
	public String otherAvgRepTotal;
	@SubapplicationScope
	public String otherAvgRepTotalParHead;
	@SubapplicationScope
	public String otherAvgRepAmountParHead;

	/*---全体---------------------------------------*/
	@SubapplicationScope
	public String allAvgHeadCnt;
	@SubapplicationScope
	public String allAvgTotal;
	@SubapplicationScope
	public String allAvgTotalParHead;
	@SubapplicationScope
	public String allAvgAmountParHead;
	@SubapplicationScope
	public String allAvgHeadCntPerSeatCnt;
	@SubapplicationScope
	public String allAvgNewHeadCnt;
	@SubapplicationScope
	public String allAvgNewTotal;
	@SubapplicationScope
	public String allAvgNewTotalParHead;
	@SubapplicationScope
	public String allAvgNewAmountParHead;
	@SubapplicationScope
	public String allAvgRepHeadCnt;
	@SubapplicationScope
	public String allAvgRepTotal;
	@SubapplicationScope
	public String allAvgRepTotalParHead;
	@SubapplicationScope
	public String allAvgRepAmountParHead;

	/*----------------------------------------------*/
	/* 合計表示用変数								*/
	/*----------------------------------------------*/
	/*---女性---------------------------------------*/
	@SubapplicationScope
	public String wemanSumHeadCnt;
	@SubapplicationScope
	public String wemanSumTotal;
	@SubapplicationScope
	public String wemanSumTotalParHead;
	@SubapplicationScope
	public String wemanSumAmountParHead;
	@SubapplicationScope
	public String wemanSumHeadCntPerSeatCnt;
	@SubapplicationScope
	public String wemanSumNewHeadCnt;
	@SubapplicationScope
	public String wemanSumNewTotal;
	@SubapplicationScope
	public String wemanSumNewTotalParHead;
	@SubapplicationScope
	public String wemanSumNewAmountParHead;
	@SubapplicationScope
	public String wemanSumRepHeadCnt;
	@SubapplicationScope
	public String wemanSumRepTotal;
	@SubapplicationScope
	public String wemanSumRepTotalParHead;
	@SubapplicationScope
	public String wemanSumRepAmountParHead;

	/*---男性---------------------------------------*/
	@SubapplicationScope
	public String menSumHeadCnt;
	@SubapplicationScope
	public String menSumTotal;
	@SubapplicationScope
	public String menSumTotalParHead;
	@SubapplicationScope
	public String menSumAmountParHead;
	@SubapplicationScope
	public String menSumHeadCntPerSeatCnt;
	@SubapplicationScope
	public String menSumNewHeadCnt;
	@SubapplicationScope
	public String menSumNewTotal;
	@SubapplicationScope
	public String menSumNewTotalParHead;
	@SubapplicationScope
	public String menSumNewAmountParHead;
	@SubapplicationScope
	public String menSumRepHeadCnt;
	@SubapplicationScope
	public String menSumRepTotal;
	@SubapplicationScope
	public String menSumRepTotalParHead;
	@SubapplicationScope
	public String menSumRepAmountParHead;

	/*---その他-------------------------------------*/
	@SubapplicationScope
	public String otherSumHeadCnt;
	@SubapplicationScope
	public String otherSumTotal;
	@SubapplicationScope
	public String otherSumTotalParHead;
	@SubapplicationScope
	public String otherSumAmountParHead;
	@SubapplicationScope
	public String otherSumHeadCntPerSeatCnt;
	@SubapplicationScope
	public String otherSumNewHeadCnt;
	@SubapplicationScope
	public String otherSumNewTotal;
	@SubapplicationScope
	public String otherSumNewTotalParHead;
	@SubapplicationScope
	public String otherSumNewAmountParHead;
	@SubapplicationScope
	public String otherSumRepHeadCnt;
	@SubapplicationScope
	public String otherSumRepTotal;
	@SubapplicationScope
	public String otherSumRepTotalParHead;
	@SubapplicationScope
	public String otherSumRepAmountParHead;

	/*---全体---------------------------------------*/
	@SubapplicationScope
	public String allSumHeadCnt;
	@SubapplicationScope
	public String allSumTotal;
	@SubapplicationScope
	public String allSumTotalParHead;
	@SubapplicationScope
	public String allSumAmountParHead;
	@SubapplicationScope
	public String allSumHeadCntPerSeatCnt;
	@SubapplicationScope
	public String allSumNewHeadCnt;
	@SubapplicationScope
	public String allSumNewTotal;
	@SubapplicationScope
	public String allSumNewTotalParHead;
	@SubapplicationScope
	public String allSumNewAmountParHead;
	@SubapplicationScope
	public String allSumRepHeadCnt;
	@SubapplicationScope
	public String allSumRepTotal;
	@SubapplicationScope
	public String allSumRepTotalParHead;
	@SubapplicationScope
	public String allSumRepAmountParHead;


	/**
	 * 平均座席フラグ
	 */
	@PageScope
	public boolean avgSeatFlg;

	/**
	 * 合計座席フラグ
	 */
	@PageScope
	public boolean sumSeatFlg;
	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";
	/**
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder2 = "";

	/*----------------------------------------------*/
	/* 顧客区分リスト								*/
	/*----------------------------------------------*/
	/**
	 *
	 */
	public String[] mensCustomerList;
	/**
	 *
	 */
	public String[] wemensCustomerList;
	/**
	 *
	 */
	public String[] otherCustomerList;

	/**
	 * 集計開始日
	 */
	@PageScope
	public String from_date;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//グラフへのパラメータ
		this.graphParaSet();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(false);

    	//処理対象日付from
    	this.from_date = null;
    	ParamMastDto paramMastDto = hmCommonLogic.getParam("Hmma02200STask.from_date");
    	if (paramMastDto != null && paramMastDto.getParamValue() != null) {
    		this.from_date = paramMastDto.getParamValue();
    	}

		this.doCreate();

		//休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");
		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder2)) {
			this.tmpFolder2 = "temp" + "/" +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			this.getHansokuUserDto().getHaUserId() + "_" +
			GrStr.getRandomStr();
		}

		//アフターフォロー分析で選択した顧客をクリア
		this.hmma02219Logic.allSelectOff(this.request.getRequestedSessionId());


		return null;
	}

	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 *
	 *
	 */
	private void graphParaSet(){

		this.analyzeStaPara = this.analyzeSta;

		this.analyzeEndPara = this.analyzeEnd;

		this.stratWeekCd = GrDate.getDayOfWeek(this.analyzeSta);

		this.endWeekCd = GrDate.getDayOfWeek(this.analyzeEnd);

	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名セット
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 表の作成メソッド
	 * @return
	 */
	public Class doCreate()  throws Exception {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//「別に会計」した売上を未集計に変更
		hmma02219Logic.cancelSalesCombineBase();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//売上動向のリアルタイム集計
		hmma02219Logic.salesTrendTotal(this.getHansokuUserDto().getCompanyCd(), officeCd, this);


		//検索条件セット
		SalesSKey skey = this.hmma02219Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				GrDate.timestampToDate(this.analyzeSta),
				GrDate.timestampToDate(this.analyzeEnd));
/* Change start n.shinki 年代マスタの設定 */
//		this.hmma02219Logic.getList(this);
		this.hmma02219Logic.getList(this, this.hansokuUserDto.getCompanyCd());
/* Change end n.shinki 年代マスタの設定 */
		//集計
		this.salesAddItems = this.hmma02219Logic.getSalesAdd(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList);
		//最大値
		this.maxDto = this.hmma02219Logic.getMax(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList);
		//平均値
		this.setAvg(this.hmma02219Logic.getAvg(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList));
		// 合計値
		this.setSum(this.hmma02219Logic.getSum(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList));

		//グラフへのパラメータ
		this.graphParaSet();

		this.pdfPrintFlg = false;

		return null;

	}

	/**
	 * 店舗選択時の表の作成メソッド
	 * @return
	 * @throws ParseException
	 */
	public Class doSelectTenpoGroup() throws ParseException{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索条件セット
		SalesSKey skey = this.hmma02219Logic.setSkey(
				this.hansokuUserDto.getCompanyCd(),
				officeCd,
				GrDate.timestampToDate(this.analyzeStaPara),
				GrDate.timestampToDate(this.analyzeEndPara));
/* Change start n.shinki 年代マスタの設定 */
//		this.hmma02219Logic.getList(this);
		this.hmma02219Logic.getList(this, this.hansokuUserDto.getCompanyCd());
/* Change end n.shinki 年代マスタの設定 */
		//集計
		this.salesAddItems = this.hmma02219Logic.getSalesAdd(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList);

		//最大値
		this.maxDto = this.hmma02219Logic.getMax(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList);

		//平均値
		this.setAvg(this.hmma02219Logic.getAvg(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList));
		// 合計値
		this.setSum(this.hmma02219Logic.getSum(skey,this.mensCustomerList,this.wemensCustomerList,this.otherCustomerList));

		this.pdfPrintFlg = false;

		return null;
	}

	/**
	 * 平均値設定
	 * @return
	 */
	private void setAvg(SalesTrendTotalDto avgDto){
		String zero = Integer.toString(0) + "&nbsp;&nbsp;";

		if(avgDto != null){

			this.wemanAvgHeadCnt = fractionSpace(avgDto.getWemensSumSalHeadCount());
			this.wemanAvgTotal = fractionSpace(avgDto.getWemensSumSalTotal());
			this.wemanAvgTotalParHead = fractionSpace(avgDto.getWemensSalTotalPerHeadCnt());
			this.wemanAvgAmountParHead = fractionSpace(avgDto.getWemensSadAmountPerHeadCnt());
			this.wemanAvgHeadCntPerSeatCnt = fractionSpace(avgDto.getWemensHeadCntPerSeatCnt());
			this.wemanAvgNewHeadCnt = fractionSpace(avgDto.getWemensSrFirstHeadCount());
			this.wemanAvgNewTotal = fractionSpace(avgDto.getWemensSrFirstTotal());
			this.wemanAvgNewTotalParHead = fractionSpace(avgDto.getWemensSrFirstUnitTotal());
			//this.wemanAvgNewAmountParHead = fractionSpace(avgDto.getWemensSrFirstAmount());
			this.wemanAvgNewAmountParHead = fractionSpace(avgDto.getWemensSrFirstUnitAmount());
			this.wemanAvgRepHeadCnt = fractionSpace(avgDto.getWemensSrRepeaterHeadCount());
			this.wemanAvgRepTotal = fractionSpace(avgDto.getWemensSrRepeaterTotal());
			this.wemanAvgRepTotalParHead = fractionSpace(avgDto.getWemensSrRepeaterUnitTotal());
			//this.wemanAvgRepAmountParHead = fractionSpace(avgDto.getWemensSrRepeaterAmount());
			this.wemanAvgRepAmountParHead = fractionSpace(avgDto.getWemensSrRepeaterUnitAmount());

			/*---男性---------------------------------------*/
			this.menAvgHeadCnt = fractionSpace(avgDto.getMensSumSalHeadCount());
			this.menAvgTotal = fractionSpace(avgDto.getMensSumSalTotal());
			this.menAvgTotalParHead = fractionSpace(avgDto.getMensSalTotalPerHeadCnt());
			this.menAvgAmountParHead = fractionSpace(avgDto.getMensSadAmountPerHeadCnt());
			this.menAvgHeadCntPerSeatCnt = fractionSpace(avgDto.getMensHeadCntPerSeatCnt());
			this.menAvgNewHeadCnt = fractionSpace(avgDto.getMensSrFirstHeadCount());
			this.menAvgNewTotal = fractionSpace(avgDto.getMensSrFirstTotal());
			this.menAvgNewTotalParHead = fractionSpace(avgDto.getMensSrFirstUnitTotal());
			//this.menAvgNewAmountParHead = fractionSpace(avgDto.getMensSrFirstAmount());
			this.menAvgNewAmountParHead = fractionSpace(avgDto.getMensSrFirstUnitAmount());
			this.menAvgRepHeadCnt = fractionSpace(avgDto.getMensSrRepeaterHeadCount());
			this.menAvgRepTotal = fractionSpace(avgDto.getMensSrRepeaterTotal());
			this.menAvgRepTotalParHead = fractionSpace(avgDto.getMensSrRepeaterUnitTotal());
			//this.menAvgRepAmountParHead = fractionSpace(avgDto.getMensSrRepeaterAmount());
			this.menAvgRepAmountParHead = fractionSpace(avgDto.getMensSrRepeaterUnitAmount());

			/*---その他-------------------------------------*/
			this.otherAvgHeadCnt = fractionSpace(avgDto.getOtherSumSalHeadCount());
			this.otherAvgTotal = fractionSpace(avgDto.getOtherSumSalTotal());
			this.otherAvgTotalParHead = fractionSpace(avgDto.getOtherSalTotalPerHeadCnt());
			this.otherAvgAmountParHead = fractionSpace(avgDto.getOtherSadAmountPerHeadCnt());
			this.otherAvgHeadCntPerSeatCnt = fractionSpace(avgDto.getOtherHeadCntPerSeatCnt());
			this.otherAvgNewHeadCnt = fractionSpace(avgDto.getOtherSrFirstHeadCount());
			this.otherAvgNewTotal = fractionSpace(avgDto.getOtherSrFirstTotal());
			this.otherAvgNewTotalParHead = fractionSpace(avgDto.getOtherSrFirstUnitTotal());
			//this.otherAvgNewAmountParHead = fractionSpace(avgDto.getOtherSrFirstAmount());
			this.otherAvgNewAmountParHead = fractionSpace(avgDto.getOtherSrFirstUnitAmount());
			this.otherAvgRepHeadCnt = fractionSpace(avgDto.getOtherSrRepeaterHeadCount());
			this.otherAvgRepTotal = fractionSpace(avgDto.getOtherSrRepeaterTotal());
			this.otherAvgRepTotalParHead = fractionSpace(avgDto.getOtherSrRepeaterUnitTotal());
			//this.otherAvgRepAmountParHead = fractionSpace(avgDto.getOtherSrRepeaterAmount());
			this.otherAvgRepAmountParHead = fractionSpace(avgDto.getOtherSrRepeaterUnitAmount());

			/*---全体---------------------------------------*/
			this.allAvgHeadCnt = fractionSpace(avgDto.getAllsSumSalHeadCount());
			this.allAvgTotal = fractionSpace(avgDto.getAllsSumSalTotal());
			this.allAvgTotalParHead = fractionSpace(avgDto.getAllsSalTotalPerHeadCnt());
			this.allAvgAmountParHead = fractionSpace(avgDto.getAllsSadAmountPerHeadCnt());
			this.allAvgHeadCntPerSeatCnt = fractionSpace(avgDto.getAllsHeadCntPerSeatCnt());
			this.allAvgNewHeadCnt = fractionSpace(avgDto.getAllsSrFirstHeadCount());
			this.allAvgNewTotal = fractionSpace(avgDto.getAllsSrFirstTotal());
			this.allAvgNewTotalParHead = fractionSpace(avgDto.getAllsSrFirstUnitTotal());
			//this.allAvgNewAmountParHead = fractionSpace(avgDto.getAllsSrFirstAmount());
			this.allAvgNewAmountParHead = fractionSpace(avgDto.getAllsSrFirstUnitAmount());
			this.allAvgRepHeadCnt = fractionSpace(avgDto.getAllsSrRepeaterHeadCount());
			this.allAvgRepTotal = fractionSpace(avgDto.getAllsSrRepeaterTotal());
			this.allAvgRepTotalParHead = fractionSpace(avgDto.getAllsSrRepeaterUnitTotal());
			//this.allAvgRepAmountParHead = fractionSpace(avgDto.getAllsSrRepeaterAmount());
			this.allAvgRepAmountParHead = fractionSpace(avgDto.getAllsSrRepeaterUnitAmount());


			this.avgSeatFlg = this.salesAddItems.get(0).isSeatFlg();
		}else{
			/*---女性---------------------------------------*/
			this.wemanAvgHeadCnt = zero;
			this.wemanAvgTotal = zero;
			this.wemanAvgTotalParHead = zero;
			this.wemanAvgAmountParHead = zero;
			this.wemanAvgHeadCntPerSeatCnt = zero;
			this.wemanAvgNewHeadCnt = zero;
			this.wemanAvgNewTotal = zero;
			this.wemanAvgNewTotalParHead = zero;
			this.wemanAvgNewAmountParHead = zero;
			this.wemanAvgRepHeadCnt = zero;
			this.wemanAvgRepTotal = zero;
			this.wemanAvgRepTotalParHead = zero;
			this.wemanAvgRepAmountParHead = zero;

			/*---男性---------------------------------------*/
			this.menAvgHeadCnt = zero;
			this.menAvgTotal = zero;
			this.menAvgTotalParHead = zero;
			this.menAvgAmountParHead = zero;
			this.menAvgHeadCntPerSeatCnt = zero;
			this.menAvgNewHeadCnt = zero;
			this.menAvgNewTotal = zero;
			this.menAvgNewTotalParHead = zero;
			this.menAvgNewAmountParHead = zero;
			this.menAvgRepHeadCnt = zero;
			this.menAvgRepTotal = zero;
			this.menAvgRepTotalParHead = zero;
			this.menAvgRepAmountParHead = zero;

			/*---その他-------------------------------------*/
			this.otherAvgHeadCnt = zero;
			this.otherAvgTotal = zero;
			this.otherAvgTotalParHead = zero;
			this.otherAvgAmountParHead = zero;
			this.otherAvgHeadCntPerSeatCnt = zero;
			this.otherAvgNewHeadCnt = zero;
			this.otherAvgNewTotal = zero;
			this.otherAvgNewTotalParHead = zero;
			this.otherAvgNewAmountParHead = zero;
			this.otherAvgRepHeadCnt = zero;
			this.otherAvgRepTotal = zero;
			this.otherAvgRepTotalParHead = zero;
			this.otherAvgRepAmountParHead = zero;

			/*---全体---------------------------------------*/
			this.allAvgHeadCnt = zero;
			this.allAvgTotal = zero;
			this.allAvgTotalParHead = zero;
			this.allAvgAmountParHead = zero;
			this.allAvgHeadCntPerSeatCnt = zero;
			this.allAvgNewHeadCnt = zero;
			this.allAvgNewTotal = zero;
			this.allAvgNewTotalParHead = zero;
			this.allAvgNewAmountParHead = zero;
			this.allAvgRepHeadCnt = zero;
			this.allAvgRepTotal = zero;
			this.allAvgRepTotalParHead = zero;
			this.allAvgRepAmountParHead = zero;

			this.avgSeatFlg = this.salesAddItems.get(0).isSeatFlg();

		}

		return;
	}

	/**
	 * 合計値値設定
	 * @return
	 */
	private void setSum(SalesTrendTotalDto sumDto){
		String zero = GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;

		if(sumDto != null){

			this.wemanSumHeadCnt = fractionSpace(sumDto.getWemensSumSalHeadCount());
			this.wemanSumTotal = fractionSpace(sumDto.getWemensSumSalTotal());
			this.wemanSumTotalParHead = fractionSpace(sumDto.getWemensSalTotalPerHeadCnt());
			this.wemanSumAmountParHead = fractionSpace(sumDto.getWemensSadAmountPerHeadCnt());
			this.wemanSumHeadCntPerSeatCnt = fractionSpace(sumDto.getWemensHeadCntPerSeatCnt());
			this.wemanSumNewHeadCnt = fractionSpace(sumDto.getWemensSrFirstHeadCount());
			this.wemanSumNewTotal = fractionSpace(sumDto.getWemensSrFirstTotal());
			this.wemanSumNewTotalParHead = fractionSpace(sumDto.getWemensSrFirstUnitTotal());
			//this.wemanSumNewAmountParHead = fractionSpace(sumDto.getWemensSrFirstAmount());
			this.wemanSumNewAmountParHead = fractionSpace(sumDto.getWemensSrFirstUnitAmount());

			this.wemanSumRepHeadCnt = fractionSpace(sumDto.getWemensSrRepeaterHeadCount());
			this.wemanSumRepTotal = fractionSpace(sumDto.getWemensSrRepeaterTotal());
			this.wemanSumRepTotalParHead = fractionSpace(sumDto.getWemensSrRepeaterUnitTotal());
			//this.wemanSumRepAmountParHead = fractionSpace(sumDto.getWemensSrRepeaterAmount());
			this.wemanSumRepAmountParHead = fractionSpace(sumDto.getWemensSrRepeaterUnitAmount());

			/*---男性---------------------------------------*/
			this.menSumHeadCnt = fractionSpace(sumDto.getMensSumSalHeadCount());
			this.menSumTotal = fractionSpace(sumDto.getMensSumSalTotal());
			this.menSumTotalParHead = fractionSpace(sumDto.getMensSalTotalPerHeadCnt());
			this.menSumAmountParHead = fractionSpace(sumDto.getMensSadAmountPerHeadCnt());
			this.menSumHeadCntPerSeatCnt = fractionSpace(sumDto.getMensHeadCntPerSeatCnt());
			this.menSumNewHeadCnt = fractionSpace(sumDto.getMensSrFirstHeadCount());
			this.menSumNewTotal = fractionSpace(sumDto.getMensSrFirstTotal());
			this.menSumNewTotalParHead = fractionSpace(sumDto.getMensSrFirstUnitTotal());
			//this.menSumNewAmountParHead = fractionSpace(sumDto.getMensSrFirstAmount());
			this.menSumNewAmountParHead = fractionSpace(sumDto.getMensSrFirstUnitAmount());

			this.menSumRepHeadCnt = fractionSpace(sumDto.getMensSrRepeaterHeadCount());
			this.menSumRepTotal = fractionSpace(sumDto.getMensSrRepeaterTotal());
			this.menSumRepTotalParHead = fractionSpace(sumDto.getMensSrRepeaterUnitTotal());
			//this.menSumRepAmountParHead = fractionSpace(sumDto.getMensSrRepeaterAmount());
			this.menSumRepAmountParHead = fractionSpace(sumDto.getMensSrRepeaterUnitAmount());

			/*---その他-------------------------------------*/
			this.otherSumHeadCnt = fractionSpace(sumDto.getOtherSumSalHeadCount());
			this.otherSumTotal = fractionSpace(sumDto.getOtherSumSalTotal());
			this.otherSumTotalParHead = fractionSpace(sumDto.getOtherSalTotalPerHeadCnt());
			this.otherSumAmountParHead = fractionSpace(sumDto.getOtherSadAmountPerHeadCnt());
			this.otherSumHeadCntPerSeatCnt = fractionSpace(sumDto.getOtherHeadCntPerSeatCnt());
			this.otherSumNewHeadCnt = fractionSpace(sumDto.getOtherSrFirstHeadCount());
			this.otherSumNewTotal = fractionSpace(sumDto.getOtherSrFirstTotal());
			this.otherSumNewTotalParHead = fractionSpace(sumDto.getOtherSrFirstUnitTotal());
			//this.otherSumNewAmountParHead = fractionSpace(sumDto.getOtherSrFirstAmount());
			this.otherSumNewAmountParHead = fractionSpace(sumDto.getOtherSrFirstUnitAmount());
			this.otherSumRepHeadCnt = fractionSpace(sumDto.getOtherSrRepeaterHeadCount());
			this.otherSumRepTotal = fractionSpace(sumDto.getOtherSrRepeaterTotal());
			this.otherSumRepTotalParHead = fractionSpace(sumDto.getOtherSrRepeaterUnitTotal());
			//this.otherSumRepAmountParHead = fractionSpace(sumDto.getOtherSrRepeaterAmount());
			this.otherSumRepAmountParHead = fractionSpace(sumDto.getOtherSrRepeaterUnitAmount());

			/*---全体---------------------------------------*/
			this.allSumHeadCnt = fractionSpace(sumDto.getAllsSumSalHeadCount());
			this.allSumTotal = fractionSpace(sumDto.getAllsSumSalTotal());
			this.allSumTotalParHead = fractionSpace(sumDto.getAllsSalTotalPerHeadCnt());
			this.allSumAmountParHead = fractionSpace(sumDto.getAllsSadAmountPerHeadCnt());
			this.allSumHeadCntPerSeatCnt = fractionSpace(sumDto.getAllsHeadCntPerSeatCnt());
			this.allSumNewHeadCnt = fractionSpace(sumDto.getAllsSrFirstHeadCount());
			this.allSumNewTotal = fractionSpace(sumDto.getAllsSrFirstTotal());
			this.allSumNewTotalParHead = fractionSpace(sumDto.getAllsSrFirstUnitTotal());
			//this.allSumNewAmountParHead = fractionSpace(sumDto.getAllsSrFirstAmount());
			this.allSumNewAmountParHead = fractionSpace(sumDto.getAllsSrFirstUnitAmount());
			this.allSumRepHeadCnt = fractionSpace(sumDto.getAllsSrRepeaterHeadCount());
			this.allSumRepTotal = fractionSpace(sumDto.getAllsSrRepeaterTotal());
			this.allSumRepTotalParHead = fractionSpace(sumDto.getAllsSrRepeaterUnitTotal());
			//this.allSumRepAmountParHead = fractionSpace(sumDto.getAllsSrRepeaterAmount());
			this.allSumRepAmountParHead = fractionSpace(sumDto.getAllsSrRepeaterUnitAmount());


			this.sumSeatFlg = this.salesAddItems.get(0).isSeatFlg();
		}else{
			/*---女性---------------------------------------*/
			this.wemanSumHeadCnt = zero;
			this.wemanSumTotal = zero;
			this.wemanSumTotalParHead = zero;
			this.wemanSumAmountParHead = zero;
			this.wemanSumHeadCntPerSeatCnt = zero;
			this.wemanSumNewHeadCnt = zero;
			this.wemanSumNewTotal = zero;
			this.wemanSumNewTotalParHead = zero;
			this.wemanSumNewAmountParHead = zero;
			this.wemanSumRepHeadCnt = zero;
			this.wemanSumRepTotal = zero;
			this.wemanSumRepTotalParHead = zero;
			this.wemanSumRepAmountParHead = zero;

			/*---男性---------------------------------------*/
			this.menSumHeadCnt = zero;
			this.menSumTotal = zero;
			this.menSumTotalParHead = zero;
			this.menSumAmountParHead = zero;
			this.menSumHeadCntPerSeatCnt = zero;
			this.menSumNewHeadCnt = zero;
			this.menSumNewTotal = zero;
			this.menSumNewTotalParHead = zero;
			this.menSumNewAmountParHead = zero;
			this.menSumRepHeadCnt = zero;
			this.menSumRepTotal = zero;
			this.menSumRepTotalParHead = zero;
			this.menSumRepAmountParHead = zero;

			/*---その他-------------------------------------*/
			this.otherSumHeadCnt = zero;
			this.otherSumTotal = zero;
			this.otherSumTotalParHead = zero;
			this.otherSumAmountParHead = zero;
			this.otherSumHeadCntPerSeatCnt = zero;
			this.otherSumNewHeadCnt = zero;
			this.otherSumNewTotal = zero;
			this.otherSumNewTotalParHead = zero;
			this.otherSumNewAmountParHead = zero;
			this.otherSumRepHeadCnt = zero;
			this.otherSumRepTotal = zero;
			this.otherSumRepTotalParHead = zero;
			this.otherSumRepAmountParHead = zero;

			/*---全体---------------------------------------*/
			this.allSumHeadCnt = zero;
			this.allSumTotal = zero;
			this.allSumTotalParHead = zero;
			this.allSumAmountParHead = zero;
			this.allSumHeadCntPerSeatCnt = zero;
			this.allSumNewHeadCnt = zero;
			this.allSumNewTotal = zero;
			this.allSumNewTotalParHead = zero;
			this.allSumNewAmountParHead = zero;
			this.allSumRepHeadCnt = zero;
			this.allSumRepTotal = zero;
			this.allSumRepTotalParHead = zero;
			this.allSumRepAmountParHead = zero;

			this.sumSeatFlg = this.salesAddItems.get(0).isSeatFlg();

		}
		return;
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.ANALYZE_CHART_FOLDER_NAME + File.separator + this.tmpFolder2;
		GrFile.del(dir);

		//pdfデータ生成
		hmma02219Logic.createPdf( this.hansokuUserDto.getHaUserName(), this.holidayColumnName,this.selectTenpoGroupName ,tmpFolder2, "一覧表（" + GrDate.timestampToStr(this.analyzeStaPara,"yyyy/MM/dd") + "～"+ GrDate.timestampToStr(this.analyzeEndPara,"yyyy/MM/dd") +"）" , this.salesAddItems, new Long(0), new Long(0), new Long(0));

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}


	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/


	public Class doHmma02200() {

		//分析せず戻る場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02200Page.class;
	}

	/**
	 * [購入動向分析]ページ遷移
	 * @return
	 */
	@Override
	public Class doHmma02219() {

		//分析せずページ遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//		// 入力値チェック
		//		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02219Page.class;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		//分析せずページ遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//		// 入力値チェック
		//		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * [再来店分析]ページ遷移（理美容のみ表示）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	@Override
	public Class doHmma02206() {

		//分析せずページ遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//		// 入力値チェック
		//		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02206Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanHeadCntStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSumSalHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSumSalHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSumSalHeadCount().compareTo(this.maxDto.getWemensSumSalHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanHeadCntStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSumSalHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getMensSumSalHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSumSalHeadCount().compareTo(this.maxDto.getMensSumSalHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherHeadCntStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSumSalHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSumSalHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSumSalHeadCount().compareTo(this.maxDto.getOtherSumSalHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallHeadCntStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSumSalHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSumSalHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSumSalHeadCount().compareTo(this.maxDto.getAllsSumSalHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}
	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanTotalHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSalTotalPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSalTotalPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSalTotalPerHeadCnt().compareTo(this.maxDto.getWemensSalTotalPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanTotalHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSalTotalPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getMensSalTotalPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSalTotalPerHeadCnt().compareTo(this.maxDto.getMensSalTotalPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherTotalHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSalTotalPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSalTotalPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSalTotalPerHeadCnt().compareTo(this.maxDto.getOtherSalTotalPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallTotalHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSalTotalPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSalTotalPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSalTotalPerHeadCnt().compareTo(this.maxDto.getAllsSalTotalPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSadAmountPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSadAmountPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSadAmountPerHeadCnt().compareTo(this.maxDto.getWemensSadAmountPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSadAmountPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getMensSadAmountPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSadAmountPerHeadCnt().compareTo(this.maxDto.getMensSadAmountPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSadAmountPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSadAmountPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSadAmountPerHeadCnt().compareTo(this.maxDto.getOtherSadAmountPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSadAmountPerHeadCnt() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSadAmountPerHeadCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSadAmountPerHeadCnt().compareTo(this.maxDto.getAllsSadAmountPerHeadCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}




	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanHeadSeatStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensHeadCntPerSeatCnt() != null &&
				new Float(0).compareTo(this.maxDto.getWemensHeadCntPerSeatCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensHeadCntPerSeatCnt().compareTo(this.maxDto.getWemensHeadCntPerSeatCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanHeadSeatStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensHeadCntPerSeatCnt() != null &&
				new Float(0).compareTo(this.maxDto.getMensHeadCntPerSeatCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensHeadCntPerSeatCnt().compareTo(this.maxDto.getMensHeadCntPerSeatCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherHeadSeatStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherHeadCntPerSeatCnt() != null &&
				new Float(0).compareTo(this.maxDto.getOtherHeadCntPerSeatCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherHeadCntPerSeatCnt().compareTo(this.maxDto.getOtherHeadCntPerSeatCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallHeadSeatStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsHeadCntPerSeatCnt() != null &&
				new Float(0).compareTo(this.maxDto.getAllsHeadCntPerSeatCnt()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsHeadCntPerSeatCnt().compareTo(this.maxDto.getAllsHeadCntPerSeatCnt()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}






	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanFirstHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrFirstHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrFirstHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrFirstHeadCount().compareTo(this.maxDto.getWemensSrFirstHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanFirstHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrFirstHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrFirstHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrFirstHeadCount().compareTo(this.maxDto.getMensSrFirstHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherFirstHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrFirstHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrFirstHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrFirstHeadCount().compareTo(this.maxDto.getOtherSrFirstHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallFirstHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrFirstHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrFirstHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrFirstHeadCount().compareTo(this.maxDto.getAllsSrFirstHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanFirstTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrFirstTotal() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrFirstTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrFirstTotal().compareTo(this.maxDto.getWemensSrFirstTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanFirstTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrFirstTotal() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrFirstTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrFirstTotal().compareTo(this.maxDto.getMensSrFirstTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherFirstTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrFirstTotal() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrFirstTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrFirstTotal().compareTo(this.maxDto.getOtherSrFirstTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallFirstTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrFirstTotal() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrFirstTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrFirstTotal().compareTo(this.maxDto.getAllsSrFirstTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}
	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSumSalTotal() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSumSalTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSumSalTotal().compareTo(this.maxDto.getWemensSumSalTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSumSalTotal() != null &&
				new Float(0).compareTo(this.maxDto.getMensSumSalTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSumSalTotal().compareTo(this.maxDto.getMensSumSalTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSumSalTotal() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSumSalTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSumSalTotal().compareTo(this.maxDto.getOtherSumSalTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSumSalTotal() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSumSalTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSumSalTotal().compareTo(this.maxDto.getAllsSumSalTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}




	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanFirstUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrFirstUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrFirstUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrFirstUnitTotal().compareTo(this.maxDto.getWemensSrFirstUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanFirstUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrFirstUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrFirstUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrFirstUnitTotal().compareTo(this.maxDto.getMensSrFirstUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherFirstUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrFirstUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrFirstUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrFirstUnitTotal().compareTo(this.maxDto.getOtherSrFirstUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallFirstUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrFirstUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrFirstUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrFirstUnitTotal().compareTo(this.maxDto.getAllsSrFirstUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}
	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanFirstAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrFirstUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrFirstUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrFirstUnitAmount().compareTo(this.maxDto.getWemensSrFirstUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanFirstAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrFirstUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrFirstUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrFirstUnitAmount().compareTo(this.maxDto.getMensSrFirstUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherFirstAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrFirstUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrFirstUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrFirstUnitAmount().compareTo(this.maxDto.getOtherSrFirstUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallFirstAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrFirstUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrFirstUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrFirstUnitAmount().compareTo(this.maxDto.getAllsSrFirstUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}
	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanRepHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrRepeaterHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrRepeaterHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrRepeaterHeadCount().compareTo(this.maxDto.getWemensSrRepeaterHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanRepHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrRepeaterHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrRepeaterHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrRepeaterHeadCount().compareTo(this.maxDto.getMensSrRepeaterHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherRepHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrRepeaterHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrRepeaterHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrRepeaterHeadCount().compareTo(this.maxDto.getOtherSrRepeaterHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallRepHeadStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrRepeaterHeadCount() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrRepeaterHeadCount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrRepeaterHeadCount().compareTo(this.maxDto.getAllsSrRepeaterHeadCount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}
	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanRepTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrRepeaterTotal() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrRepeaterTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrRepeaterTotal().compareTo(this.maxDto.getWemensSrRepeaterTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanRepTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrRepeaterTotal() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrRepeaterTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrRepeaterTotal().compareTo(this.maxDto.getMensSrRepeaterTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherRepTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrRepeaterTotal() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrRepeaterTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrRepeaterTotal().compareTo(this.maxDto.getOtherSrRepeaterTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallRepTotalStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrRepeaterTotal() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrRepeaterTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrRepeaterTotal().compareTo(this.maxDto.getAllsSrRepeaterTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanRepUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrRepeaterUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrRepeaterUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrRepeaterUnitTotal().compareTo(this.maxDto.getWemensSrRepeaterUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanRepUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrRepeaterUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrRepeaterUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrRepeaterUnitTotal().compareTo(this.maxDto.getMensSrRepeaterUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherRepUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrRepeaterUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrRepeaterUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrRepeaterUnitTotal().compareTo(this.maxDto.getOtherSrRepeaterUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallRepUnitStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrRepeaterUnitTotal() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrRepeaterUnitTotal()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrRepeaterUnitTotal().compareTo(this.maxDto.getAllsSrRepeaterUnitTotal()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 女性入客数最大値の色設定
	 * @return
	 */
	public String getwemanRepAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getWemensSrRepeaterUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getWemensSrRepeaterUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getWemensSrRepeaterUnitAmount().compareTo(this.maxDto.getWemensSrRepeaterUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 男性入客数最大値の色設定
	 * @return
	 */
	public String getmanRepAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getMensSrRepeaterUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getMensSrRepeaterUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getMensSrRepeaterUnitAmount().compareTo(this.maxDto.getMensSrRepeaterUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * その他入客数最大値の色設定
	 * @return
	 */
	public String getotherRepAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getOtherSrRepeaterUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getOtherSrRepeaterUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getOtherSrRepeaterUnitAmount().compareTo(this.maxDto.getOtherSrRepeaterUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}

	/**
	 * 全体入客数最大値の色設定
	 * @return
	 */
	public String getallRepAmountStyle(){

		String ret = "";
		if(this.maxDto != null && this.maxDto.getAllsSrRepeaterUnitAmount() != null &&
				new Float(0).compareTo(this.maxDto.getAllsSrRepeaterUnitAmount()) != 0 &&
				this.salesAddItems.get(this.salesAddIndex).getAllsSrRepeaterUnitAmount().compareTo(this.maxDto.getAllsSrRepeaterUnitAmount()) == 0 ){
			ret += HmConst.STYLE_MAX;
		}
		return ret;
	}




	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsalesAddrowStyleClass() {

		String ret = "";

		//休日
		if(this.holidayFlg)ret += "table_holiday ";
		//土曜日
		else if(GrDate.getDayOfWeekNumber(this.openDate).equals(HmConst.WEEK_SATURDAY))ret += HmConst.CLASS_TABLE_SAT;
		//日曜日
		else if(GrDate.getDayOfWeekNumber(this.openDate).equals(HmConst.WEEK_SUNDAY))ret += HmConst.CLASS_TABLE_SUN;
		//偶数行
		else if((salesAddIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		if(!this.holidayFlg)ret +=  HmConst.CLASS_CELL_RIGHT;

		//
		ret += "fNumber ";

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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 小数点以下がある場合、アノテーションのフォーマットが効かないので
	 * @param val
	 * @return
	 */
	private String fractionSpace(Float val) {

		return val != null ? GrStr.fractionSpace(val.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;

	}

}
