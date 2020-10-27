/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート作成
 * @author T.Anzawa
 *
 */
public class Hmma01301Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String enqName;
	/**
	 * 公開開始日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	@TimestampConverter(pattern="yyyy/MM/dd", target="doInsert,doAnswerWindow,doMultiAnswerWindow,doAnswerWindow,doMultiAnswerWindow")
	public Timestamp enqOpenDate;
	/**
	 * 公開開始時間(HH:mm)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	//@TimestampConverter(pattern="HH:mm", target="doInsert,doAnswerWindow,doMultiAnswerWindow,doAnswerWindow,doMultiAnswerWindow")
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqOpenTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String enqOpenTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String enqOpenTimeMin;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	@TimestampConverter(pattern="yyyy/MM/dd", target="doInsert,doAnswerWindow,doMultiAnswerWindow,doAnswerWindow,doMultiAnswerWindow")
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	//@TimestampConverter(pattern="HH:mm", target="doInsert,doAnswerWindow,doMultiAnswerWindow,doAnswerWindow,doMultiAnswerWindow")
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqCloseTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String enqCloseTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String enqCloseTimeMin;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public boolean enqNoTermLimit;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String enqNote;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public boolean familyflg;

	/**
	 * 設問区分リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> enqqKbnItems;
	/**
	 * 設問区分（設問追加）
	 */
	@SubapplicationScope
	public String addEnqqKbn;
	/**
	 * 設問区分
	 */
	@Required(target="dummyMethod")
	@SubapplicationScope
	public String enqqKbn;
	/**
	 * 設問一覧のIndex
	 */
	@SubapplicationScope
	public int enqQuestionIndex;
	/**
	 * 設問一覧
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	/**
	 * 設問一覧の項目（順序）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@Required(target="doInsert")
	@Length(maximum=400, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@SubapplicationScope
	public String enqqText;
	/**
	 * 設問一覧の項目（必須フラグ）
	 */
	@SubapplicationScope
	public boolean enqqRequiredFlg;

	/**
	 * 開始時間(時)
	 */
	@SubapplicationScope
	public List<FormListDto> enqOpenTimeHourItems;

	/**
	 * 開始時間(分)
	 */
	@SubapplicationScope
	public List<FormListDto> enqOpenTimeMinItems;

	/**
	 * 終了時間(時)
	 */
	@SubapplicationScope
	public List<FormListDto> enqCloseTimeHourItems;

	/**
	 * 終了時間(分)
	 */
	@SubapplicationScope
	public List<FormListDto> enqCloseTimeMinItems;

	/**
	 * 変更後の設問種類
	 */
	@PageScope
	public String selEnqqKbn;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 設問一覧の項目（設問区分名称）
	 */
	@SubapplicationScope
	public String enqqKbnName;

	/**
	 * 質問表示順序リスト
	 */
	@PageScope
	public List<FormListDto> enqqDispOrderItems;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage = "hmma_hmma013_hmma01301";

	/**
	 * アンケート番号
	 * 「複製して新規作成」時に編集画面(01302)受け取る
	 */
	@SubapplicationScope
	public Integer enqNoTo01301;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01301Logic hmma01301Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01301";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//開始時間（時）リストの設定
		if(null == this.enqOpenTimeHourItems) this.enqOpenTimeHourItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		//開始時間（時）リストの設定
		if(null == this.enqOpenTimeMinItems) this.enqOpenTimeMinItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_MIN_CD);

		//終了時間（時）リストの設定
		if(null == this.enqCloseTimeHourItems) this.enqCloseTimeHourItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		//終了時間（時）リストの設定
		if(null == this.enqCloseTimeMinItems) this.enqCloseTimeMinItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_MIN_CD);


		//設問一覧
		if(null == this.enqQuestionItems){
			if( null != this.enqNoTo01301 ) {
				this.enqQuestionItems = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNoTo01301);
			} else {
				this.enqQuestionItems = new ArrayList<EnqQuestionExpDto>();
			}
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//設問区分リストの取得
		this.enqqKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_ENQQ_QKBN);

		//質問表示順序リストの取得
		this.enqqDispOrderItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_ENQ_QES_DISP_ORDER_COLUMN);

		return null;
	}

	/**
	 * 択一回答設問追加
	 * @return
	 */
	public Class doAddSimpleQuestion() {

		this.addEnqqKbn = HmConst.ENQQ_QKBN_ONE;
		return this.doAddQuestion();
	}

	/**
	 * 複数選択回答設問追加
	 * @return
	 */
	public Class doAddMultiQuestion() {

		this.addEnqqKbn = HmConst.ENQQ_QKBN_MULTI;
		return this.doAddQuestion();
	}

	/**
	 * フリー回答設問追加
	 * @return
	 */
	public Class doAddFreeQuestion() {

		this.addEnqqKbn = HmConst.ENQQ_QKBN_FREE;
		return this.doAddQuestion();
	}

	/**
	 * 設問追加
	 * @return
	 */
	public Class doAddQuestion() {

		EnqQuestionExpDto enqqDto = new EnqQuestionExpDto();
		enqqDto.setEnqqKbn(this.addEnqqKbn);	//設問区分の設定
		enqqDto.setEnqqKbnName(this.hmCommonLogic.getItemName(HmConst.HCD_ENQQ_QKBN, this.addEnqqKbn));	//設問区分名称の設定
		enqqDto.setEnqqDispOrder(this.enqQuestionItems.size() + 1);

		this.enqQuestionItems.add(enqqDto);

		return null;
	}

	/**
	 * 設問種類の変更（択一）
	 * @return
	 */
	public Class doUpdateSimpleEnqqKbn() {

		this.selEnqqKbn = HmConst.ENQQ_QKBN_ONE;
		return this.doUpdateEnqqKbn();
	}
	/**
	 * 設問種類の変更（複数）
	 * @return
	 */
	public Class doUpdateMultiEnqqKbn() {

		this.selEnqqKbn = HmConst.ENQQ_QKBN_MULTI;
		return this.doUpdateEnqqKbn();
	}
	/**
	 * 設問種類の変更（フリー）
	 * @return
	 */
	public Class doUpdateFreeEnqqKbn() {

		this.selEnqqKbn = HmConst.ENQQ_QKBN_FREE;
		return this.doUpdateEnqqKbn();
	}

	/**
	 * 設問種類の変更
	 * @return
	 */
	public Class doUpdateEnqqKbn() {

		EnqQuestionExpDto enqqDto = this.enqQuestionItems.get(this.enqQuestionIndex);
		enqqDto.setEnqqKbn(this.selEnqqKbn);

		//フリー回答ならば回答を削除してこの画面を表示
		if (HmConst.ENQQ_QKBN_FREE.equals(this.selEnqqKbn)) {
			//tmpも合わせて変更
			enqqDto.setEnqqKbnTmp(this.selEnqqKbn);
			enqqDto.setEnqOneAnsItems(null);
			return null;
		} else {
		//フリー以外ならば回答入力画面へ遷移
			return Hmma013127Page.class;
		}
	}

	/**
	 * 質問削除
	 * @return
	 */
	public Class doDelQuestion() {

		this.enqQuestionItems.remove(this.enqQuestionIndex);

		return null;
	}

	/**
	 * 登録ボタン処理
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doInsert(){

		//開始時間の生成
		if (!GrStr.isBlank(this.enqOpenTimeHour) && !GrStr.isBlank(this.enqOpenTimeMin)) {
			this.enqOpenTime = GrDate.strToTimestamp("1970-01-01 " + this.enqOpenTimeHour + ":" + this.enqOpenTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}
		//終了時間の生成
		if (!GrStr.isBlank(this.enqCloseTimeHour) && !GrStr.isBlank(this.enqCloseTimeMin)) {
			this.enqCloseTime = GrDate.strToTimestamp("1970-01-01 " + this.enqCloseTimeHour + ":" + this.enqCloseTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}

		//設問数チェック
		if(null == this.enqQuestionItems || 0 == this.enqQuestionItems.size()){
			FacesMessageUtil.addInfoMessage("Wapp1131");
			return null;
		}

		//択一回答設問の回答項目数チェック
		this.hmma01301Logic.chkOneAnsItems(this.enqQuestionItems);

		//公開開始・終了日付の相関チェック
		this.hmma01301Logic.chkEnqOpenCloseTime(
				GrDate.combineDateTime(this.enqOpenDate, this.enqOpenTime, "SECOND"),
				GrDate.combineDateTime(this.enqCloseDate, this.enqCloseTime, "SECOND"),
				this.enqNoTermLimit);

		//アンケート登録処理
		this.hmma01301Logic.doInsert(this);

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 回答設定ウインドウの呼び出し
	 * @return
	 */
	public Class doAnswerWindow() {

		this.windowRetPage = "hmma_hmma013_hmma01301";
		return Hmma01350IfPage.class;
	}

	/**
	 * 複数回答設定ウインドウの呼び出し
	 * @return
	 */
	public Class doMultiAnswerWindow() {

		this.windowRetPage = "hmma_hmma013_hmma01301";
		return Hmma01363Page.class;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 回答設定ボタンのvalueダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getDoAnswerWindowValue() throws IOException{

		String retValue = "";

		if(HmConst.ENQQ_QKBN_ONE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			if(null != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems() &&
				0 != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems().size()){
				retValue = this.labelHelper.getLabelValue("oneAnsBtn2");
			}else{
				retValue = this.labelHelper.getLabelValue("oneAnsBtn1");
			}
		}

		return retValue;
	}

	/**
	 * 複数回答設定ボタンのvalueダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getdoMultiAnswerWindowValue() throws IOException{

		String retValue = "";

		if(HmConst.ENQQ_QKBN_MULTI.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			if(null != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems() &&
				0 != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems().size()){
				retValue = this.labelHelper.getLabelValue("oneAnsBtn2");
			}else{
				retValue = this.labelHelper.getLabelValue("oneAnsBtn1");
			}
		}

		return retValue;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqqrowStyleClass() {
		return (this.enqQuestionIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 終了日 活性・不活性
	 * @return
	 */
	public boolean getenqCloseDateDisabled() {

		if( true == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 終了時間 活性・不活性
	 * @return
	 */
	public boolean getenqCloseTimeDisabled() {

		if( true == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 終了時間 活性・不活性
	 * @return
	 */
	public boolean getenqCloseTimeHourDisabled() {

		if( true == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 終了時間 活性・不活性
	 * @return
	 */
	public boolean getenqCloseTimeMinDisabled() {

		if( true == this.enqNoTermLimit ) {
			return true;
		} else {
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

	/**
	 * 択一回答かどうか
	 */
	public String getdispOneQuestionStyle(){

		if( null == this.enqQuestionItems || 0 == this.enqQuestionItems.size() ) {
			return "display:none;";
		}

		if(HmConst.ENQQ_QKBN_ONE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return "display:inline;";
		}else{
			return "display:none;";
		}
	}

	/**
	 * フリー回答かどうか
	 */
	public String getdispFreeQuestionStyle(){

		if( null == this.enqQuestionItems || 0 == this.enqQuestionItems.size() ) {
			return "display:none;";
		}

		if(HmConst.ENQQ_QKBN_FREE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return "display:inline;";
		}else{
			return "display:none;";
		}
	}

	/**
	 * 複数選択回答かどうか
	 */
	public String getdispMultiQuestionStyle(){

		if( null == this.enqQuestionItems || 0 == this.enqQuestionItems.size() ) {
			return "display:none;";
		}

		if(HmConst.ENQQ_QKBN_MULTI.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return "display:inline;";
		}else{
			return "display:none;";
		}
	}
}
