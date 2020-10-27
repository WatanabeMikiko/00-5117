/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuExpRfmAnalyzeDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02206Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02219Page;
import jp.co.groony.util.GrStr;

/**
 * RFM分析TOP
 *
 * @author shirokawa
 *
 */
public class Hmma02500Page extends Hmma025Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 表示中分析設定名（エリア）
	 */
	@PageScope
	public String selAnalyzeTargetAreaName;
	/**
	 * 表示中分析設定名（性別）
	 */
	@PageScope
	public String selAnalyzeTargetSexName;
	/**
	 * 表示中分析設定名（担当）
	 */
	@PageScope
	public String selAnalyzeTargetTantouName;
	/**
	 * 表示中分析設定名（職業）
	 */
	@PageScope
	public String selAnalyzeTargetJobName;
	/**
	 * 表示中分析設定名（年代）
	 */
	@PageScope
	public String selAnalyzeTargetGeneName;

	/**
	 * 顧客マスタ拡張Dto(RFM分析用)リスト
	 */
	@PageScope
	public List<KokyakuExpRfmAnalyzeDto> keraItems;

	/**
	 * 顧客マスタ拡張Dto(RFM分析用)リストインデックス
	 */
	@PageScope
	public Integer keraIndex;

	/**
	 * RFM分析マトリクス図DTO
	 */
	@PageScope
	public List<RfmAnalyzeMatrixDto> matrixItems;

	/**
	 * 消費者種別名
	 */
	@PageScope
	public String consumerKbnName;

	/**
	 * RFMグループ1人数
	 */
	@PageScope
	public Integer rfg1Count;

	/**
	 * RFMグループ2人数
	 */
	@PageScope
	public Integer rfg2Count;

	/**
	 * RFMグループ3人数
	 */
	@PageScope
	public Integer rfg3Count;

	/**
	 * RFMグループ4人数
	 */
	@PageScope
	public Integer rfg4Count;

	/**
	 * RFMグループ5人数
	 */
	@PageScope
	public Integer rfg5Count;

	/**
	 * RFMグループ6人数
	 */
	@PageScope
	public Integer rfg6Count;

	/**
	 * RFMグループ7人数
	 */
	@PageScope
	public Integer rfg7Count;

//	/**
//	 * 散布図 Rの表示値0
//	 */
//	@PageScope
//	public String chartRNumber0;

	/**
	 * 散布図 Rの表示値R3
	 */
	@PageScope
	public String chartRNumberR3;

	/**
	 * 散布図 Rの表示値R2
	 */
	@PageScope
	public String chartRNumberR2;

	/**
	 * 散布図 Rの表示値R1
	 */
	@PageScope
	public String chartRNumberR1;

//	/**
//	 * 散布図 Fの表示値0
//	 */
//	@PageScope
//	public String chartFNumber0;

//	/**
//	 * 散布図 Fの表示値最大
//	 */
//	@PageScope
//	public String chartFNumberMax;

	/**
	 * 散布図 Fの表示値F3
	 */
	@PageScope
	public String chartFNumberF3;

	/**
	 * 散布図 Fの表示値F2
	 */
	@PageScope
	public String chartFNumberF2;

	/**
	 * 散布図 Fの表示値F1
	 */
	@PageScope
	public String chartFNumberF1;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 営業分析編集権限フラグ
	 */
	@PageScope
	public boolean authAnalyzeEdit;

	/**
	 * 店舗グループ対応フラグ
	 */
	@PageScope
	public boolean tenpoGroupSupportFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma02500Logic hmma02500Logic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma025_hmma02500";

	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 *
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		//RFM分析では使用しないが営業分析メニュー下にあるため、営業分析に戻るまで値だけ保存しておく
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

		//店舗グループ対応フラグ
		this.tenpoGroupSupportFlag = this.isTenpoGroupSupport(this.hansokuUserDto.getCompanyCd());

		//店舗グループセット
		this.initTenpoGroup(this.tenpoGroupSupportFlag);

		//配信設定（エリア）リストの設定
		if(null == this.analyzeTargetAreaItems) this.analyzeTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//配信設定（性別）リストの設定
		if(null == this.analyzeTargetSexItems) this.analyzeTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
//		//配信設定（担）リストの設定
//		if(null == this.analyzeTargetTantouItems) this.analyzeTargetTantouItems = this.hmma02500Logic.getTantouLis(this.getHansokuUserDto().getCompanyCd(), this.ROLE_KBN);
		//配信設定（職業）リストの設定
		if(null == this.analyzeTargetJobItems) this.analyzeTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//配信設定（年代）リストの設定
		if(null == this.analyzeTargetGeneItems) this.analyzeTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());

		//RF値が設定されていない場合設定する
		if(this.rfvFDays == null){
			setRfvFDays();
		}


		//アフターフォロー分析で選択した顧客をクリア
		this.hmma02500Logic.allSelectOff(this.request.getRequestedSessionId());

		//営業分析編集権限取得
		this.authAnalyzeEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_ANALYZE, HmConst.FUNC_CD_ANALYZE_EDIT);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		//this.setAuthority(PAGE_ID);
		if(this.isTenpo()){

			//対象日数から各調査範囲を選択状態にする
			switch(this.rfvFDays){
			case 30://1ヵ月
				this.rfMonthlyDisp = "1ヵ月";
				break;
			case 90://3ヵ月
				this.rfMonthlyDisp = "3ヵ月";
				break;
			case 180://6ヵ月
				this.rfMonthlyDisp = "6ヵ月";
				break;
			case 360://1年
				this.rfMonthlyDisp = "1年";
				break;
			case 720://2年
				this.rfMonthlyDisp = "2年";
				break;
			default:
				//対象日数が想定外の場合1ヵ月を選択状態にする
				this.rfMonthlyDisp = "1ヵ月";
			}

			//調整に使用するためR値をロジックに設定
			this.hmma02500Logic.setRValue(this.getRfvDto(),150);

			//調整に使用するためF値をロジックに設定
			this.hmma02500Logic.setFValue(this.getRfvDto(),250,24);

			//配信設定（担）リストの設定
			if (GrStr.isNumeric(this.schTenpoGroup)) {
				Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
				this.analyzeTargetTantouItems = this.hmma02500Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), officeCd);
			}

			//店舗グループ名設定
			this.setTenpoGroupName();
		}

		this.serch();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 */
	private void serch(){

		if ((this.schTenpoGroup != null && !this.schTenpoGroup.equals(this.schTenpoGroupBackup)) || this.schTenpoGroupBackup == null) {
			setRfvFDays();
			this.schTenpoGroupBackup = this.schTenpoGroup;
		}

		//Rの表示数値設定
//		this.chartRNumber0 = "0"; → 固定値のためHTMLに直書き
		this.chartRNumberR3 = this.getRfvDto().getRfvR3().toString();
		this.chartRNumberR2 = this.getRfvDto().getRfvR2().toString();
		this.chartRNumberR1 = this.getRfvDto().getRfvR1().toString();

		//Fの表示数値設定
//		this.chartFNumber0 = "0"; → 固定値のためHTMLに直書き
//		this.chartFNumberMax = "24以上"; → 固定値のためHTMLに直書き
		this.chartFNumberF3 = this.getRfvDto().getRfvF3From().toString();
		this.chartFNumberF2 = this.getRfvDto().getRfvF2From().toString();
		this.chartFNumberF1 = this.getRfvDto().getRfvF1From().toString();

		//散布図データ取得
		this.keraItems = this.rfmAnalyzeLogic.selectRfmAnalyze(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.getRfvDto().getRfvFDays(), this.analyzeTargetArea, this.analyzeTargetSex,
				this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene);

		//マトリクス図作成
		this.matrixItems = this.hmma02500Logic.createMatrix(this.hansokuUserDto.getCompanyCd(),Integer.valueOf(this.schTenpoGroup),this.keraItems,this.getRfvDto());

		//表示用の検索条件設定
		this.selAnalyzeTargetAreaName = (this.analyzeTargetArea != null) ? this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD,this.analyzeTargetArea) : "条件なし";
		this.selAnalyzeTargetSexName = (this.analyzeTargetSex != null) ? this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD,this.analyzeTargetSex) : "条件なし";
		this.selAnalyzeTargetTantouName = (this.analyzeTargetTantou != null) ? this.hmma02500Logic.getTantouName(this.hansokuUserDto.getCompanyCd(),this.analyzeTargetTantou) : "条件なし";
		this.selAnalyzeTargetJobName = (this.analyzeTargetJob != null) ? this.hmCommonLogic.getItemName(HmConst.HCD_JOB_CD,this.analyzeTargetJob) : "条件なし";
		this.selAnalyzeTargetGeneName = (this.analyzeTargetGene != null) ? this.generationLogic.getGenerationName(this.hansokuUserDto.getCompanyCd(), this.analyzeTargetGene) : "条件なし";
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 絞込ボタン処理
	 */
	public Class doSerch() {

		this.serch();

		return null;
	}

	/**
	 * [購入動向分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02219() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02219Page.class;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	public Class doHmma02500() {

		return Hmma02500Page.class;
	}

	/**
	 * [再来店分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02206() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02206Page.class;
	}

	/**
	 * 画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,analyzeTargetArea,analyzeTargetSex,analyzeTargetTantou,analyzeTargetJob,analyzeTargetGene,schTenpoGroup,schTenpoGroupBackup,analyzeSta,analyzeEnd,rfvFDays,rfMonthlyDisp")
	public Class doHmma02501() {

		return Hmma02501Page.class;

	}


/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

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
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * 散布図F3値位置設定
	 * @return
	 */
	public String getchartFNumberF3Style(){
		//F3From表示位置 - 数値表示幅(40) / 2
		Integer left = this.hmma02500Logic.adjustFValue(this.getRfvDto().getRfvF3From()) - 20;
		return "left:" + left + "px;";
	}

	/**
	 * 散布図F2値位置設定
	 * @return
	 */
	public String getchartFNumberF2Style(){
		//F2From表示位置 - 数値表示幅(40) / 2
		Integer left = this.hmma02500Logic.adjustFValue(this.getRfvDto().getRfvF2From()) - 20;
		return "left:" + left + "px;";
	}

	/**
	 * 散布図F1値位置設定
	 * @return
	 */
	public String getchartFNumberF1Style(){
		//F1From表示位置 - 数値表示幅(40) / 2
		Integer left = this.hmma02500Logic.adjustFValue(this.getRfvDto().getRfvF1From()) - 20;
		return "left:" + left + "px;";
	}

	/**
	 * 散布図の点の座標設定
	 * @return
	 */
	public String getrfchartdotStyle(){

		KokyakuExpRfmAnalyzeDto keraDto = this.keraItems.get(this.keraIndex);

		Integer top = this.hmma02500Logic.adjustRValue(keraDto.getKyaexrfmaRValue());
		Integer left = this.hmma02500Logic.adjustFValue(keraDto.getKyaexrfmaPurchaseFrequency());

		if(top == null || left == null)return "display:none;";

		return "position:absolute;top:" + top + "px;left:" + left + "px;";
	}

	/**
	 * 散布図の点の座標設定
	 * @return
	 */
	public String getrfchartdotStyleClass(){

		KokyakuExpRfmAnalyzeDto keraDto = this.keraItems.get(this.keraIndex);

		//男性
		if(HmConst.SEX_MAN.equals(keraDto.getKyaSex())) return CLASS_RFM_DOT_MAN;
		//女性
		else if(HmConst.SEX_WOMAN.equals(keraDto.getKyaSex())) return CLASS_RFM_DOT_WOMAN;
		//その他
		else return CLASS_RFM_DOT_NONE;

	}

}
