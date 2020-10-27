/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート編集
 * @author T.Anzawa
 *
 */
public class Hmma01303Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート情報（更新用）
	 */
	@PageScope
	public EnqueteExpDto enqueteDto4Upd;
	/**
	 * アンケート設問拡張情報リスト（更新用）
	 */
	@PageScope
	public List<EnqQuestionExpDto> enqqList4Upd;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String enqName;
	/**
	 * 公開開始日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqOpenDate;
	/**
	 * 公開開始時間(HH:mm)
	 */
	@SubapplicationScope
	public Timestamp enqOpenTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqOpenTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqOpenTimeMin;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@TimestampConverter(pattern="yyyy/MM/dd", target="doUpdate")
	public Timestamp enqCloseDate;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 * 2010/07/11 ikemoto 公開終了日を変更して設問種類を変えた時になぜか公開終了日が変わっていない
	 * javascriptで強引に変えてこの変数で受ける
	 */
	public Timestamp enqCloseDateBuff;

	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	public Timestamp enqCloseTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String enqCloseTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String enqCloseTimeMin;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public boolean enqNoTermLimit;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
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
	@Required(target="doUpdate")
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@Required(target="doUpdate")
	@Length(maximum=400, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@SubapplicationScope
	public String enqqText;
	/**
	 * 設問一覧の項目（必須回答フラグ）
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
	 * 設問区分リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> enqqKbnItems;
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
	 * 変更前のアンケート名（hidden）
	 */
	@SubapplicationScope
	public String oldenqName;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage = "hmma_hmma013_hmma01303";

	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 複製フラグ
	 * 次画面が編集ならばfalse,複製画面ならばtrue
	 */
	@SubapplicationScope
	public boolean copyFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01303Logic hmma01303Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01303";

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

		//詳細画面からの遷移の場合のみ画面表示する
		if (this.previousViewId.indexOf("hmma01302") > 0) {

    		//画面入力パラメータチェック
    		// 09/09/02 いちいち例外throwさせるわけにはいかない。
    		if(null == this.enqueteDto4Upd) {
    //			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
    			this.enqueteDto4Upd = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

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
    			this.enqQuestionItems = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
    		}

    		//画面情報の初期設定
    		this.setInitPageInfo();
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
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{

		//画面情報の初期設定
		this.enqName = this.enqueteDto4Upd.getEnqName();
		this.enqOpenDate = this.enqueteDto4Upd.getEnqOpenDatetime();
		this.enqOpenTime = this.enqueteDto4Upd.getEnqOpenDatetime();
		this.enqCloseDate = this.enqueteDto4Upd.getEnqCloseDatetime();
		this.enqCloseTime = this.enqueteDto4Upd.getEnqCloseDatetime();
		this.enqNoTermLimit = this.enqueteDto4Upd.isEnqNoTermLimit();
		this.enqNote = this.enqueteDto4Upd.getEnqNote();

		this.nameflg = this.enqueteDto4Upd.isEnqQnameFlg();
		this.nickflg = this.enqueteDto4Upd.isEnqQnickFlg();
		this.telflg = this.enqueteDto4Upd.isEnqQtelFlg();
		this.ageflg = this.enqueteDto4Upd.isEnqQageFlg();
		this.sexflg = this.enqueteDto4Upd.isEnqQsexFlg();
		this.jobflg = this.enqueteDto4Upd.isEnqQjobFlg();
		this.maddflg = this.enqueteDto4Upd.isEnqQmailFlg();
		this.addcdflg = this.enqueteDto4Upd.isEnqQaddFlg();
		this.addflg = this.enqueteDto4Upd.isEnqQaddressFlg();
		this.incomeflg = this.enqueteDto4Upd.isEnqQincomeFlg();
		this.familyflg = this.enqueteDto4Upd.isEnqQfamilyFlg();

		//開始時間の表示
		if (this.enqOpenTime != null) {
			this.enqOpenTimeHour = GrDate.timestampToStr(this.enqOpenTime, "HH");
			this.enqOpenTimeMin = GrDate.timestampToStr(this.enqOpenTime, "mm");
		}
		//終了時間の表示
		if (this.enqCloseTime != null) {
			this.enqCloseTimeHour = GrDate.timestampToStr(this.enqCloseTime, "HH");
			this.enqCloseTimeMin = GrDate.timestampToStr(this.enqCloseTime, "mm");
		}

		/*
		//設問リストのコピー
		this.enqQuestionItems = new ArrayList<EnqQuestionExpDto>();

		if( null == this.enqqList4Upd ) {
			this.enqqList4Upd = this.enqueteLogic.selEnqQuestionExpList(this.enqNo);
		}

		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) this.enqqList4Upd){
			this.enqQuestionItems.add(enqqDto.clone(null));
		}
		*/
		//画面保持項目の設定
		this.oldenqName = this.enqueteDto4Upd.getEnqName();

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

		this.enqCloseDate = this.enqCloseDateBuff;
		this.selEnqqKbn = HmConst.ENQQ_QKBN_ONE;
		return this.doUpdateEnqqKbn();
	}
	/**
	 * 設問種類の変更（複数）
	 * @return
	 */
	public Class doUpdateMultiEnqqKbn() {

		this.enqCloseDate = this.enqCloseDateBuff;
		this.selEnqqKbn = HmConst.ENQQ_QKBN_MULTI;
		return this.doUpdateEnqqKbn();
	}
	/**
	 * 設問種類の変更（フリー）
	 * @return
	 */
	public Class doUpdateFreeEnqqKbn() {

		this.enqCloseDate = this.enqCloseDateBuff;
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
			return Hmma013126Page.class;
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
	 * 回答設定画面への遷移
	 * @return
	 */
	public Class doHmma013126() {

		return Hmma013126Page.class;
	}

	/**
	 * 編集ボタン処理
	 */
	public Class doUpdate(){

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
		this.hmma01303Logic.chkOneAnsItems(this.enqQuestionItems);

		//公開開始・終了日付の相関チェック
		this.hmma01303Logic.chkEnqOpenCloseTime(
				GrDate.combineDateTime(this.enqOpenDate, this.enqOpenTime, "SECOND"),
				GrDate.combineDateTime(this.enqCloseDate, this.enqCloseTime, "SECOND"),
				this.enqNoTermLimit);

		//複製の作成なら新規登録
		if (this.copyFlg) {
    		this.hmma01303Logic.doInsert(this);
		} else {
    		//アンケート編集処理
    		this.hmma01303Logic.doUpdate(this);
		}

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 回答設定ウインドウの呼び出し
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="enqQuestionItems, enqQuestionIndex, windowRetPage")
	public Class doAnswerWindow() {

		this.windowRetPage = "hmma_hmma013_hmma01303";
		return Hmma01350IfPage.class;
	}

	/**
	 * 複数回答設定ウインドウの呼び出し
	 * ※@TakeOverは効いてないかも
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="enqQuestionItems, enqQuestionIndex, windowRetPage")
	public Class doMultiAnswerWindow() {

		this.windowRetPage = "hmma_hmma013_hmma01303";
		return Hmma01363Page.class;
	}

	/**
	 * 詳細画面遷移
	 * @return
	 */
	public Class doHmma01302() {

		//詳細画面に遷移
		return Hmma01302Page.class;
	}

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

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public String getisEnqNoTermStyle() {

		if( false == this.enqNoTermLimit ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public String getisNotEnqNoTermStyle() {

		if( false == this.enqNoTermLimit ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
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
	 * 終了日 活性・不活性
	 * @return
	 */
	public boolean getenqCloseDateReadOnly() {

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
		/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqqrowStyleClass() {
		return (this.enqQuestionIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 種類変更ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoUpdateEnqqKbnLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01307Form:enqQuestionItems:" + this.enqQuestionIndex + ":doUpdateEnqqKbn');";

	}

	/**
	 * 設問内容の横幅
	 * @return
	 */
	public String getenqqTextStyle() {

		if(HmConst.ENQQ_QKBN_FREE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return 	"width:73%;";
		} else {
			return 	"width:90%;";
		}

	}

	/**
	 * 編集ボタンのオンクリックイベント（択一）
	 * @return
	 */
	public String getdoHmma013126LinkOneOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01303Form:enqQuestionItems:" + this.enqQuestionIndex + ":doHmma013126');";

	}

	/**
	 * 編集ボタンのオンクリックイベント（複数）
	 * @return
	 */
	public String getdoHmma013126LinkMultiOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01303Form:enqQuestionItems:" + this.enqQuestionIndex + ":doHmma013126');";

	}

	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDelQuestionLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01303Form:enqQuestionItems:" + this.enqQuestionIndex + ":doDelQuestion');";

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
