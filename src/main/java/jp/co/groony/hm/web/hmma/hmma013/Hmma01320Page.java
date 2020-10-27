/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;



import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート－回答フォーム作成　ページ
 * @author T.Anzawa
 *
 */
public class Hmma01320Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo;

	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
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
	@TimestampConverter(pattern="HH:mm")
	public Timestamp enqOpenTime;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp enqCloseTime;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public Boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public Boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public Boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public Boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public Boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public Boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public Boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public Boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public Boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public Boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public Boolean familyflg;
	/**
	 * 設問区分
	 */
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
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@SubapplicationScope
	public String enqqText;

	/**
	 * 設問一覧の項目（必須フラグ）
	 */
	@SubapplicationScope
	public boolean enqqRequiredFlg;
	/**
	 * [表示用]アンケート回答項目リスト
	 * ※アンケート設問拡張情報リストにネストされているリストです。
	 */
	@PageScope
	public List<EnqOneqAnsitemDto> enqOneAnsItems;
	/**
	 * [表示用]アンケート回答項目リスト要素DTO
	 */
	@PageScope
	public EnqOneqAnsitemDto enqOneAns;
	/**
	 * [表示用]アンケート回答項目リスト項目（回答項目順序）
	 */
	@PageScope
	public Integer aitemDispOrder;
	/**
	 * [表示用]アンケート回答項目リスト項目（回答項目テキスト）
	 */
	@PageScope
	public String aitemText;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート公開タイプ
	 */
	@Required
	@SubapplicationScope
	public String enqOpenType;

	/**
	 * アンケート公開タイプリスト
	 */
	public List<FormListDto> enqOpenTypeItems;

	/**
	 * アンケート送信対象クライアント
	 */
	@Required
	@SubapplicationScope
	public String enqSendClient;

	/**
	 * アンケート送信対象クライアントリスト
	 */
	public List<FormListDto> enqSendClientItems;
	/**
	 * テキストリンク
	 */
	@SubapplicationScope
	@Length(maximum=500, target="doUpdateEnqForm")
	public String linktext;

	/**
	 * 背景色
	 */
	@SubapplicationScope
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@SubapplicationScope
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@SubapplicationScope
	public String bdcolfield;

	/**
	 * 年代リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;
	/**
	 * 性別リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 職業リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaSyokugyoCdItems;
	/**
	 * 都道府県リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 収入リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> incomeCdItems;
	/**
	 * 家族構成リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> familyCdItems;

	/**
	 * [表示用]アンケート設問拡張情報リスト項目（フリー回答設問の回答結果）
	 */
	@PageScope
	public String freeqAns;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（択一回答設問の回答結果（回答番号））
	 */
	@PageScope
	public String enqOneAnsResult;
	/**
	 * [表示用]択一回答設問の回答項目リスト（回答用ラジオボタンフォーム）
	 * ※アンケート設問拡張情報リストにネストされているリストです。
	 */
	@PageScope
	public List<FormListDto> enqOneAnsResultItems;


	/**
	 * 年代コード
	 */
	@PageScope
	public String kyaNendai;
	/**
	 * 性別コード
	 */
	@PageScope
	public String kyaSex;
	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 職業コード
	 */
	@PageScope
	public String kyaSyokugyoCd;
	/**
	 * 収入コード
	 */
	@PageScope
	public String incomeCd;
	/**
	 * 家族構成コード
	 */
	@PageScope
	public String familyCd;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * HMMAサーバURL　※HTMLコード生成用
	 */
	@PageScope
	public String hmmaSvurl;
	/**
	 * HMMBサーバURL　※HTMLコード生成用
	 */
	@PageScope
	public String hmmbSvurl;
	/**
	 * HMMBサーバURL　※HTMLコード生成用
	 */
	@PageScope
	public int itemCnt;

	/**
	 * アンケートページの埋め込みhtml
	 * またはURL
	 */
	@SubapplicationScope
	public String htmlCode;

	//アンケートフォームまで戻った時用の編集内容保存
	@SubapplicationScope
	public String backSenqFromMadd;
	@SubapplicationScope
	public String backSenqFromName;
	@SubapplicationScope
	public String backSenqSubject;
	@SubapplicationScope
	public Timestamp backSenqSendDate;
	@SubapplicationScope
	public Timestamp backSenqSendTime;
	@SubapplicationScope
	public String backSenqText;
	@SubapplicationScope
	public String backSenqFooter;
	@SubapplicationScope
	public String backSenqSendKbn ;
	@SubapplicationScope
	public String backSenqTargetKokbn;
	@SubapplicationScope
	public String backSenqTargetTadd;
	@SubapplicationScope
	public String backSenqTargetSex;
	@SubapplicationScope
	public String backSenqTargetArea;
	@SubapplicationScope
	public String backSenqTargetJob;
	@SubapplicationScope
	public String backSenqTargetGene;
	@SubapplicationScope
	public String backSenqTargetKyaKanriGrp;
	@SubapplicationScope
	public String backSchAndor;
	@SubapplicationScope
	public String backSchKyaKeyWord;
	@SubapplicationScope
	public String backEnqName;
	@SubapplicationScope
	public String backSenqTargetKbnName;
	@SubapplicationScope
	public String backSenqTextFormat;
	@SubapplicationScope
	public String backSenqTextText;
	@SubapplicationScope
	public String backSenqFooterText;
	@SubapplicationScope
	public String backSenqTextHtml;
	@SubapplicationScope
	public String backSenqFooterHtml;
	@SubapplicationScope
	public boolean backSenqTargetKbnKokyakuFlg;
	@SubapplicationScope
	public boolean backSenqTargetKbnIndividualFlg;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メール配信を行ったことを示すフラグ
	 */
	@PageScope
	public boolean enqSendedFlg;

	/**
	 * 公開終了フラグ
	 */
	@PageScope
	public boolean enqOpenEndFlg;

	/**
	 * アンケートTBL DTO
	 */
	@SubapplicationScope
	public EnqueteExpDto enqueteExpDto;

	/**
	 * 公開タイプがメール送信
	 */
	@PageScope
	public boolean enqOpenTypeMail;

	/**
	 * 基本項目フラグ
	 * ※基本項目が1つも設定されていない場合はfalse
	 */
	@PageScope
	public boolean baseItemflg;

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean helpMessageOpen;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01320";

	/**
	 * 画面ロジック
	 */
	public transient Hmma01320Logic hmma01320Logic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)
				&& false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310")
				&& false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01312")){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if (this.enqNo != null) {
			this.enqNo4Param = this.enqNo;
		}

		//HMMAサーバURLの設定
//		this.hmmaSvurl = this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH);
		HmProp hmProp = new HmProp();
		this.hmmaSvurl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);
		//HMMBサーバURLの設定
//		this.hmmbSvurl = this.hmProp.rPropStr("hmmb.webapp.view.url");
		this.hmmbSvurl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);
		//基本入力項目数
		this.itemCnt = 10;
		// アンケート公開タイプリスト取得
		this.enqOpenTypeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_ENQ_OPEN_TYPE );
		// アンケート送信対象クライアントリスト取得
		this.enqSendClientItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_ENQ_SEND_CLIENT );

		// 送信履歴があるかどうか判断
		this.enqueteExpDto = this.hmma01320Logic.getEnqueteDto( this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param );
		if( null == this.enqueteExpDto ) {
			this.enqSendedFlg = false;
		} else {
			if( null == this.enqueteExpDto.getSenqSubject() ) {
				this.enqSendedFlg = false;
			} else {
				this.enqSendedFlg = true;
			}
			if( null == this.enqOpenType ) {
				this.enqOpenType = this.enqueteExpDto.getEnqOpenType();
				//回答フォーム管理権限が無く通知メール管理権限がある場合通知メール送信をセット
				if( null == this.enqOpenType && false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)
						&& true == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310"))this.enqOpenType = HmConst.ENQ_OPEN_TYPE_MAIL ;
			}
			if( null == this.enqSendClient ) {
				this.enqSendClient = this.enqueteExpDto.getEnqSendClient();
			}
		}

		//アンケート公開終了フラグセット
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteExpDto.getEnqOpenSts())){
			//アンケート公開終了
			this.enqOpenEndFlg = true;
		}else{
			//アンケート公開終了前
			this.enqOpenEndFlg = false;
		}

		//公開タイプメール送信
		if (this.enqOpenType == HmConst.ENQ_OPEN_TYPE_MAIL) {
			this.enqOpenTypeMail = true;
		} else {
			this.enqOpenTypeMail = false;
		}

		//アンケートフォーム背景色
		if (GrStr.isBlank(this.bgcolfield)) {
			this.bgcolfield = this.enqueteExpDto.getEnqBackGroundColor();
		}
		//アンケートフォーム文字色
		if (GrStr.isBlank(this.fontcolfield)) {
			this.fontcolfield = this.enqueteExpDto.getEnqCharColor();
		}
		//アンケートフォームボーダー色
		if (GrStr.isBlank(this.bdcolfield)) {
			this.bdcolfield = this.enqueteExpDto.getEnqBoderColor();
		}
		//アンケートフォームリンクテキスト
		if (GrStr.isBlank(this.linktext)) {
			this.linktext = this.enqueteExpDto.getEnqLinkText();
		}
		//それでもNULLなら
		if( GrStr.isBlank(this.linktext) ){
			this.linktext = this.hmCommonLogic.getStrParam(null, null, "enq.link.text");
		}

    	//アンケート名
    	this.enqName = this.enqueteExpDto.getEnqName();
    	//公開開始日(yyyy/MM/dd)
    	enqOpenDate = this.enqueteExpDto.getEnqOpenDatetime();
    	//公開開始時間(HH:mm)
    	enqOpenTime = this.enqueteExpDto.getEnqOpenDatetime();
    	//公開終了日(yyyy/MM/dd)
    	enqCloseDate = this.enqueteExpDto.getEnqCloseDatetime();
    	//公開終了時間(HH:mm)
    	enqCloseTime = this.enqueteExpDto.getEnqCloseDatetime();
    	//公開無期限
    	this.enqNoTermLimit = this.enqueteExpDto.isEnqNoTermLimit();

		this.baseItemflg = this.enqueteExpDto.isEnqQnameFlg() || this.enqueteExpDto.isEnqQnickFlg()
			|| this.enqueteExpDto.isEnqQtelFlg() || this.enqueteExpDto.isEnqQageFlg()
			|| this.enqueteExpDto.isEnqQsexFlg() || this.enqueteExpDto.isEnqQjobFlg()
			|| this.enqueteExpDto.isEnqQmailFlg() || this.enqueteExpDto.isEnqQaddFlg()
			|| this.enqueteExpDto.isEnqQaddressFlg() || this.enqueteExpDto.isEnqQincomeFlg() || this.enqueteExpDto.isEnqQfamilyFlg();

		//年代リストの設定
		if(this.enqueteExpDto.isEnqQageFlg()) this.kyaNendaiItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//性別リストの設定
		if(this.enqueteExpDto.isEnqQsexFlg()) this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//都道府県リストの設定
		if(this.enqueteExpDto.isEnqQaddFlg()) this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//職業リストの設定
		if(this.enqueteExpDto.isEnqQjobFlg()) this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//収入リストの設定
		if(this.enqueteExpDto.isEnqQincomeFlg()) this.incomeCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_INCOME_KBN);
		//家族構成リストの設定
		if(this.enqueteExpDto.isEnqQfamilyFlg()) this.familyCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FAMILY_STRUCT);

		if (GrStr.isBlank(this.enqOpenType)) {
			this.enqOpenType = HmConst.ENQ_OPEN_TYPE_IFRAME;
		}

		//アンケート設問拡張リストの取得
		this.enqQuestionItems = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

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

		this.baseItemflg = this.enqueteExpDto.isEnqQnameFlg() || this.enqueteExpDto.isEnqQnickFlg()
			|| this.enqueteExpDto.isEnqQtelFlg() || this.enqueteExpDto.isEnqQageFlg()
			|| this.enqueteExpDto.isEnqQsexFlg() || this.enqueteExpDto.isEnqQjobFlg()
			|| this.enqueteExpDto.isEnqQmailFlg() || this.enqueteExpDto.isEnqQaddFlg()
			|| this.enqueteExpDto.isEnqQaddressFlg() || this.enqueteExpDto.isEnqQincomeFlg() || this.enqueteExpDto.isEnqQfamilyFlg();
		if (this.enqueteExpDto != null) {
        	this.nameflg = this.enqueteExpDto.isEnqQnameFlg();
        	this.nickflg = this.enqueteExpDto.isEnqQnickFlg();
        	this.telflg = this.enqueteExpDto.isEnqQtelFlg();
        	this.ageflg = this.enqueteExpDto.isEnqQageFlg();
        	this.sexflg = this.enqueteExpDto.isEnqQsexFlg();
        	this.jobflg = this.enqueteExpDto.isEnqQjobFlg();
        	this.maddflg = this.enqueteExpDto.isEnqQmailFlg();
        	this.addcdflg = this.enqueteExpDto.isEnqQaddFlg();
        	this.addflg = this.enqueteExpDto.isEnqQaddressFlg();
        	this.incomeflg = this.enqueteExpDto.isEnqQincomeFlg();
        	this.familyflg = this.enqueteExpDto.isEnqQfamilyFlg();
		}

		return null;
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

	/**
	 * 更新する
	 * @return
	 */
	public Class doUpdateEnqForm() throws IOException {
		//アンケートフォームの更新
		this.hmma01320Logic.updateEnqeteForm(this);

		//QRコードの作成
		this.createQrCode(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param );

		//一覧画面に遷移
		return Hmma013127Page.class;
	}

	/**
	 * 通知メール配信（参照）画面遷移
	 * @return
	 */
	public Class doHmma01312() {

		return Hmma01312Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 公開タイプの選択 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getenqOpenTypeDisabled() throws IOException{

		//公開終了ＯＲ回答フォーム権限無しなら作成不可
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteExpDto.getEnqOpenSts())
				|| false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01320")){
			return true;
		}

		//削除フラグチェック
		if(this.enqueteExpDto.isEnqDelflg()){
			return true;
		}
		return false;
	}

	/**
	 * 送信対象クライアントの選択 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getenqSendClientDisabled() throws IOException{

		//公開終了なら作成不可
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteExpDto.getEnqOpenSts())
				|| false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310")
				|| false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01312")){
			return true;
		}

		//配信登録済みで、配信区分が「日時指定配信」で配信ステータスが「配信予定」の場合以外は変更不可
		if( enqSendedFlg  &&
			( false == HmConst.SENQ_SEND_KBN_TIMER.equals(this.enqueteExpDto.getSenqSendKbn()) ||
				false == HmConst.SENQ_SEND_STS_EXPECTED.equals(this.enqueteExpDto.getSenqSendStatus()))){
			return true;
		}

		//削除フラグチェック
		if(this.enqueteExpDto.isEnqDelflg()){
			return true;
		}

		return false;
	}

	/**
	 * 設定記録ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoUpdateDisabled() throws IOException{

		//公開終了なら作成不可
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteExpDto.getEnqOpenSts())){
			return true;
		}

		//削除フラグチェック
		if(this.enqueteExpDto.isEnqDelflg()){
			return true;
		}

		return false;
	}

	/**
	 * 配信作成ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01310Disabled() throws IOException{

		//公開終了なら作成不可
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteExpDto.getEnqOpenSts())
				|| false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310")){
			return true;
		}

		//削除フラグチェック
		if(this.enqueteExpDto.isEnqDelflg()){
			return true;
		}

		return false;
	}

	/**
	 * 配信編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01312Disabled() throws IOException{

		//削除フラグチェック
		if(this.enqueteExpDto.isEnqDelflg()
				|| false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01312")){
			return true;
		}

		return false;
	}

	/**
	 * 択一回答設問かどうか
	 */
	public boolean isOneAnsq(){

		if(HmConst.ENQQ_QKBN_ONE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * フリー設問かどうか
	 */
	public boolean isFreeq(){

		if(HmConst.ENQQ_QKBN_FREE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	// 09/05/19 ootsubo 追加
	/**
	 * 複数選択回答設問かどうか
	 */
	public boolean isMultiAnsq(){

		if(HmConst.ENQQ_QKBN_MULTI.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 必須回答かどうか
	 */
	public boolean isEnqqRequiredFlg(){

		if (this.enqQuestionItems != null) {
			return this.enqQuestionItems.get(this.enqQuestionIndex).isEnqqRequiredFlg();
		} else {
			return false;
		}
	}

	/**
	 * 回答キーに関する表示項目 表示・非表示
	 * @return
	 */
	public String getansKeyDisp2Style() {
		//公開タイプがメール送信ならば回答キーが表示される
		if (HmConst.ENQ_OPEN_TYPE_MAIL.equals(this.enqOpenType)) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public boolean isEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public boolean isNotEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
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
	 *  その他検索条件の表示
	 * @return　cssのクラス名
	 */
	public String gethelpMessageStyle() {
		if (this.helpMessageOpen) {
			return "";
		} else {
			return "display:none;";
		}
	}

}
