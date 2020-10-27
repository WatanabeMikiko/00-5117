/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00554IfPage;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

/**
 * 再来店分析　失客顧客一覧
 * @author shirokawa
 */
public class Hmma02228Page extends Hmma022Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 再来店分析 顧客情報DTO
	 */
	@PageScope
	public List<KokyakuExpRevisitAnalyzeDto> keraItems;

	/**
	 * 再来店分析 顧客情報インデックス
	 */
	@PageScope
	public Integer keraIndex;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 担当者名
	 */
	@PageScope
	public String kyaTantouName2;

	/**
	 * メルマガ購読フラグ
	 */
	@PageScope
	public boolean mgFlg;

	/**
	 * 来店日
	 */
	@PageScope
	public Timestamp visitDate;

//	/**
//	 * 売上合計
//	 */
//	@PageScope
//	@NumberConverter(pattern="#,##0円")
//	public Integer salTotal;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@PageScope
	public String salTermId;

	/**
	 * 売上No
	 */
	@PageScope
	public Integer salesNo;


	/**
	 * 来店区分名
	 */
	@PageScope
	public String visitKbnName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 再来店年月（前画面からの項目）
	 */
	@TimestampConverter(pattern="yyyy年M月")
	@SubapplicationScope
	public Timestamp visitMonthPara;
	/**
	 * 分析終了月（前画面からの項目）
	 */
	@TimestampConverter(pattern="yyyy年M月")
	@SubapplicationScope
	public Timestamp analyzeEndMonthPara;
	/**
	 * 来店区分（新規・2回目・3回目以上）（前画面からの項目）
	 */
	@SubapplicationScope
	public String visitKbnPara;
	/**
	 * 失客顧客No一覧（前画面からの項目）
	 */
	@SubapplicationScope
	public List<String> notRevisitKaiinNoItemsPara;

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;
	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * 担当者ID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 分析期間
	 */
	@SubapplicationScope
	public Integer monthSpan;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * メルマガを送るリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00554999AuthFlg;

	/**
	 * 検索条件店舗グループコード（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxSchTenpoGroup;

	/**
	 * 会員番号（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxSalKaiinNo;

	/**
	 * 売上営業日（ajaxパラメータ）
	 */
	@PageScope
	public Timestamp ajaxSalOpenDate;

	/**
	 * 担当者ID（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxHaUserId;

/*----------------------------------------------*/
/* 他サブアプリケーションへ受け渡す項目			*/
/*----------------------------------------------*/

	/**
	 * 配信先区分(hmma00554If)
	 */
	@RedirectScope
	public String mgTargetKbn;
//	/**
//	 * 個別指定顧客リスト（モーダルウインドウにて設定される）(hmma00554If)
//	 */
//	@RedirectScope
//	public List<KokyakuDto> mgIndividualKokyakuItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02228";
	/**
	 * 画面ロジック
	 */
	public Hmma02228Logic hmma02228Logic;

	/**
	 * 新規区分
	 */
	private static final String FIRST_KBN = "0";

	/**
	 * 2回目区分
	 */
	private static final String SECOND_KBN = "1";

	/**
	 * 3回目区分
	 */
	private static final String REPEATER_KBN = "2";

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(this.visitKbnPara.equals(FIRST_KBN)){
			this.visitKbnName = "新規";
		}else if(this.visitKbnPara.equals(SECOND_KBN)){
			this.visitKbnName = "2回目";
		}else if(this.visitKbnPara.equals(REPEATER_KBN)){
			this.visitKbnName = "3回目以上";
		}

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//データ取得
		this.keraItems = this.hmma02228Logic.selectRevisitAnalyzeKokyaku(this.getHansokuUserDto().getCompanyCd(),officeCd, this.haUserId, this.visitMonthPara,this.notRevisitKaiinNoItemsPara);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00554999AuthFlg =
			this.hmmaCommonLogic.isUserServicePart(
					this.hansokuUserDto.getHaUserId(),this.hansokuUserDto.getCompanyCd(),HmConst.SERVICE_CD_MM,HmConst.FUNC_CD_MM_SAKUSEI);

	}

	/*----------------------------------------------*/
	/* ページ遷移								　　*/
	/*----------------------------------------------*/

	/**
	 * メルマガ送信(hmma00554If)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgTargetKbn")
	public Class<?> doHmma00554If() throws IOException {

//		//配信顧客の選択方法を「顧客を選択して配信する。」の状態にするための項目
//		this.mgTargetKbn = "2";

//		//hmma00554Ifの選択顧客にこの画面(hmma02501)の表示顧客を設定する（メルマガ購読フラグがtrueの顧客のみ）
//		this.mgIndividualKokyakuItems = new ArrayList<KokyakuDto>();
//		for(KokyakuExpRevisitAnalyzeDto keraDto : (List<KokyakuExpRevisitAnalyzeDto>) this.keraItems){
//			if(keraDto.isMgFlg()){
//				this.mgIndividualKokyakuItems.add(keraDto.clone());
//			}
//		}

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		//hmma00554Ifの選択顧客にこの画面(hmma02501)の表示顧客を設定する（メルマガ購読フラグがtrueの顧客のみ）
		for(KokyakuExpRevisitAnalyzeDto keraDto : (List<KokyakuExpRevisitAnalyzeDto>) this.keraItems){
			if(keraDto.isMgFlg() && !GrStr.isBlank(keraDto.getKyaMailAddress())){
				mailMagazineLogic.insTmpIndividualBySessionId(
						this.request.getRequestedSessionId(), keraDto.getKokyakuCd(), hansokuUserDto.getHaUserId());
			}
		}

		return Hmma00554IfPage.class;

	}

	/**
	 * RFM分析への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class<?> doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getkeraItemsrowStyleClass() {
		return ( this.keraIndex + 1) % 2 == 0 ? "":HmConst.CLASS_TABLE_ALT ;
	}

	/**
	 * メルマガ送信ボタン無効設定（表示）
	 * @return
	 */
	public String getmgButtonStyleClass(){
		for(KokyakuExpRevisitAnalyzeDto keraDto:this.keraItems){
			if(keraDto.isMgFlg())return "btn btn_7c centerAuto";
		}
		return "btn btn_7c_disabled centerAuto";
	}

	/**
	 * メルマガ送信ボタン無効設定（オンクリック）
	 * @return
	 */
	public String getmgButtonOnclick(){
		for(KokyakuExpRevisitAnalyzeDto keraDto:this.keraItems){
			if(keraDto.isMgFlg())return "linkSubmitNewWindow('hmma02228Form','doHmma00554If');";
		}
		return "";
	}

	/**
	 * 注文内容onclick設定
	 * @return
	 */
	public String getOrderButtonOnclick(){
		return "orderDialog(" + this.keraIndex + ");";
	}

	/**
	 * 顧客区分アイコンのダイナミックプロパティ
	 * @return
	 */
	public String getkyaKbnImgSrc(){

		String ret = null;

		//顧客情報取得
		KokyakuDto kyaDto = this.keraItems.get(this.keraIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(kyaDto.getKyaKbn())){
			//個人
			ret = "../../../img/hmma/icon/personal.png";
		}else{
			//法人
			ret = "../../../img/hmma/icon/company.png";
		}
		return ret;
	}
}
