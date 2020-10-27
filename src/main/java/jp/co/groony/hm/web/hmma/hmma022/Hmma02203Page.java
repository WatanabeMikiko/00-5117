/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.hmma026.Hmma02600Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * レコメンド分析
 * @author shimajiri
 *
 */
public class Hmma02203Page extends Hmma022Page{

	/*----------------------------------------*/
	/* 画面パラメータ                         */
	/*----------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02203";

	/*----------------------------------------*/
	/* 画面ロジック                           */
	/*----------------------------------------*/
	public Hmma02203Logic hmma02203Logic;
	/*----------------------------------------*/
	/* 戻る対策用項目                         */
	/*----------------------------------------*/
	/**
	 * 分析開始年月日(ブラウザ戻る対策)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日(ブラウザ戻る対策)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEndPara;
	/*------------------------------------------*/
	/* 入力用項目								*/
	/*------------------------------------------*/
	/**
	 * 分析開始年月日(入力)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCalculate")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日(入力)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCalculate")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * 表示する順位リスト
	 */
	@PageScope
	public List<FormListDto> rankNoItems;

	/**
	 * 表示する順位
	 */
	@PageScope
	@Required
	public Integer rankNo;

	/**
	 *
	 */
	public String costomerKbnGoodsCut;

	/**
	 *
	 */
	public String consumerKbnGoodsId;

	/*----------------------------------------*/
	/* 色変え用項目                           */
	/*----------------------------------------*/
	/**
	 *
	 */
	@PageScope
	public String sadAmountrow;
	/**
	 *
	 */
	@PageScope
	public String analyzeGoodsIdPara;

	/*----------------------------------------*/
	/* 表示用項目                             */
	/*----------------------------------------*/
	/**
	 *
	 */
	@PageScope
	public int sadGoodsIdIndex;

	/**
	 *
	 */
	@PageScope
	public int headerIndex;

	/**
	 * 列インデックス
	 */
	@PageScope
	public int consumerGoodsDtoIndex;

	/**
	 * ヘッダリスト
	 */
	@PageScope
	public List<ConsumerKbnDto> headerItems;

	/**
	 * 年代種別名称
	 */
	@PageScope
	public String consumerKbnName;

	/**
	 * 順位リスト
	 */
	@PageScope
	public List<Hmma02203Dto> sadGoodsIdItems;

	/**
	 * 列リスト
	 */
	@PageScope
	public List<Hmma02203ConsumerGoodsDto> consumerGoodsDtoItems;

	/**
	 * 消費者種別
	 */
	@SubapplicationScope
	public String customerKbn;

//	/**
//	 * 顧客情報エクスポートの権限フラグ
//	 */
//	@SubapplicationScope
//	public boolean goHmma02614Flg;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 営業分析編集権限フラグ
	 */
	@PageScope
	public boolean authAnalyzeEdit;

	/*----------------------------------------*/
	/* メソッド                               */
	/*----------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();


		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//店舗グループセット
		this.initTenpoGroup(true);

		//年代種別取得
		this.headerItems = this.hmma02203Logic.getConsumerKbnList(this.getHansokuUserDto().getCompanyCd());

		//レコメンド分析（客層別注文傾向）の表示順位
		if(null == this.rankNoItems){
			this.rankNoItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_ANA_REC_DISP_RANK);
		}
		this.rankNo = Integer.parseInt(this.rankNoItems.get(0).getValue());

//		this.validation();
		//権限設定
		this.setAuthority();
		this.sadGoodsIdItems = this.hmma02203Logic.calculate(this);

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名設定
		this.setTenpoGroupName();

		this.authAnalyzeEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_ANALYZE, HmConst.FUNC_CD_ANALYZE_EDIT);

		return null;
	}
//	public void validation(){
//
//		this.hmma02203Logic.validata(this.analyzeSta, this.analyzeEnd);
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
//
//
//		this.analyzeStaPara = this.analyzeSta;
//		this.analyzeEndPara = this.analyzeEnd;
//
//	}

	/**
	 * 計算ロジックへ
	 * @return
	 */
	public Class doCalculate(){

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//年代種別取得
		this.headerItems = this.hmma02203Logic.getConsumerKbnList(this.getHansokuUserDto().getCompanyCd());

		this.sadGoodsIdItems = this.hmma02203Logic.calculate(this);

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;
	}

	/**
	 * 計算ロジックへ（店舗選択時）
	 * @return
	 */
	public Class doSelectTenpoGroup() {

		Timestamp backUpAnalyzeSta = this.analyzeSta;
		Timestamp backUpAnalyzeEnd = this.analyzeEnd;

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//年代種別取得
		this.headerItems = this.hmma02203Logic.getConsumerKbnList(this.getHansokuUserDto().getCompanyCd());

		this.sadGoodsIdItems = this.hmma02203Logic.calculate(this);

		this.analyzeSta = backUpAnalyzeSta;
		this.analyzeEnd = backUpAnalyzeEnd;

		return null;

	}

	/**
	 *
	 * @return
	 */
	public Class doColor(){
		return null;
	}

	/**
	 * 営業分析トップへの画面遷移
	 * @return
	 */
	public Class doHmma02200() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02200Page.class;
	}

	/**
	 * レコメンド分析（客層別注文傾向）への画面遷移
	 * @return
	 */
	public Class doHmma02203() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02203Page.class;
	}

	/**
	 * 商品グループ別購買層分析への画面遷移
	 * @return
	 */
	public Class doHmma02226() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02226Page.class;
	}

	/**
	 * 客層別詳細への画面遷移
	 * @return
	 */
	public Class doHmma02223() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02223Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

//		this.goHmma02614Flg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02614");

	}

	public Class doHmma02600(){
		this.schTenpoGroupRedirect = this.schTenpoGroup;
		return Hmma02600Page.class;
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
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSadAmountrowStyleClass() {

		String ret = "";

		//1位
		if(sadGoodsIdIndex==0)ret += HmConst.CLASS_CELL_RANK_1;
		//２位
		else if(sadGoodsIdIndex==1)ret += HmConst.CLASS_CELL_RANK_2;
		//３位
		else if(sadGoodsIdIndex==2)ret += HmConst.CLASS_CELL_RANK_3;
		//奇数行
		else if((sadGoodsIdIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/*--------------*/
	/*-リンク先指定-*/
	/*--------------*/
	/**
	 * リンク先指定ダイナミックプロパティ
	 * @return
	 */
	public String getCostomerKbnLinkOnclick(){
		return "linkSubmitHmma02223('" + this.headerItems.get(headerIndex).getConsumerKbnCd() + "')";
	}

	/**
	 * 順位を取得
	 * @return
	 */
	public String getRanking(){
		return Integer.toString(this.sadGoodsIdIndex + 1);
	}

	/*-----------------*/
	/*-onclickイベント-*/
	/*-----------------*/
	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 */
	public String getCostomerKbnOnclick(){

		return "callConsumerKbn(" + this.sadGoodsIdIndex + ", " + this.consumerGoodsDtoIndex + ")";
	}


	/*------------------*/
	/*-選択商品名色変え-*/
	/*------------------*/
	/**
	 * 選択商品色変えダイナミックプロパティ
	 */
	public String getCostomerKbnStyle(){

		String ret = "";

		if(this.analyzeGoodsIdPara == null) return ret;

		Hmma02203Dto hmma02203Dto = this.sadGoodsIdItems.get(this.sadGoodsIdIndex);
		String consumerKbnGoodsId = hmma02203Dto.getConsumerGoodsDtoItems().get(this.consumerGoodsDtoIndex).getConsumerKbnGoodsId();

		ret += this.analyzeGoodsIdPara.equals(consumerKbnGoodsId) ? HmConst.STYLE_MAX:"";

		return ret;
	}


	/**
	 * ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCostomerKbnGoodsTpTitle() {
		Hmma02203Dto hmma02203Dto = this.sadGoodsIdItems.get(this.sadGoodsIdIndex);
		return hmma02203Dto.getConsumerGoodsDtoItems().get(this.consumerGoodsDtoIndex).getCostomerKbnGoods();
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

	/*------------*/
	/*-セルの結合-*/
	/*------------*/
	/**
	 * 客層タイトル列結合
	 * @return
	 */
	public String getKyakusoTitleColspan(){

		return Integer.toString(this.headerItems.size());
	}

	/**
	 * 店舗グループリスト
	 * @return 単独店舗権限以外表示
	 */
	public String getRankTitleRowspan(){

		return this.rankNo.toString();
	}

	/**
	 * 層別注文ランキング表示
	 */
	public boolean isRank(){

		return sadGoodsIdIndex == 0 ? true : false;

	}
}
