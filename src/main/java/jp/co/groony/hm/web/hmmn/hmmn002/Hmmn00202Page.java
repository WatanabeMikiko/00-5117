/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 新規契約報告 登録画面
 * @author ootsubo
 *
 */
public class Hmmn00202Page extends Hmmn002Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00202Logic hmmn00202Logic;

	/**
	 * 値初期化フラグ
	 */
	@SubapplicationScope
	public boolean backFlg;

	/**
	 * 利用会社参照ボタン押下フラグ
	 */
	@PageScope
	public boolean refBtnFlg;

	/**
	 * システム利用会社DTO
	 */
	@SubapplicationScope
	public CompanyDto companyRefDto;

	/**
	 * システム利用会社コード
	 */
	@SubapplicationScope
	public Integer companyRefCd;

	/**
	 * 参照システム利用会社名
	 */
	@SubapplicationScope
	@Required(target="doHmmn00203")
	public String coSyaMeiRef;

	/**
	 * 登録日
	 */
	@SubapplicationScope
	public Timestamp khRegDate;

	/**
	 * 入力担当者コード
	 */
	@SubapplicationScope
	@Required(target="doHmmn00203")
	public String coTaEigyoCd;

	/**
	 * 入力担当者リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coTaEigyoCdItems;

	/**
	 * 入力担当者名
	 */
	@SubapplicationScope
	public String coTaName;

	/**
	 * 契約種別コード
	 */
	@SubapplicationScope
	@Required(target="doHmmn00203")
	public String khKeiyakuSyubetu;

	/**
	 * 契約種別リスト
	 */
	@SubapplicationScope
	public List<FormListDto> khKeiyakuSyubetuItems;

	/**
	 * 契約種別名称
	 */
	@SubapplicationScope
	public String khKeiyakuSyubetuName;

	/**
	 * アプリ一覧のindex
	 */
	public int serviceIndex;

	/**
	 * アプリ一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> serviceItems;

	/**
	 * 選択されたアプリコードリスト
	 */
	@SubapplicationScope
	public String[] service;

	/**
	 * 追加選択されたアプリリスト
	 */
	@SubapplicationScope
	public List<ServiceCategoryDto> serviceAddItems;

	/**
	 * 契約日
	 */
	@SubapplicationScope
	@Required(target="doHmmn00203")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00203")
	public Timestamp khKeiyakuDate;

	/**
	 * 利用開始日
	 */
	@SubapplicationScope
	@Required(target="doHmmn00203")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00203")
	public Timestamp khRiyouDate;

	/**
	 * 支払日
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00203")
	public Timestamp khShihaDate;

	/**
	 * 支払形態
	 */
	@SubapplicationScope
	public String khShiharaiKbn;

	/**
	 * 支払形態名称
	 */
	@SubapplicationScope
	public String khShiharaiKbnName;

	/**
	 * 支払形態リスト
	 */
	@SubapplicationScope
	public List<FormListDto> khShiharaiKbnItems;

	/**
	 * 請求書の宛名
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doHmmn00203")
	public String khSeikyuMei;

	/**
	 * 請求先住所
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doHmmn00203")
	@RegularExpression(messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doHmmn00203")
	public String khSeikyuAddress;

	/**
	 * 日割金額
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00203")
	public Integer khHiwariKin;

	/**
	 * 合計金額
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00203")
	public Integer khGoukeiKin;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doHmmn00203")
	public String khBikou;

	/**
	 * 遷移先ページ
	 */
	@SubapplicationScope
	public Class nextPageClass;

	/**
	 * アプリケーション利用アカウント数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coAppAccuntItems;

	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	public Integer coAppAccunt;

	/**
	 * アプリケーション利用アカウント数(10人以上)
	 */
	@SubapplicationScope
	@NumberLength(integralMax=3, target="doHmmn00203")
	public Integer coAppAccuntOver;

	/**
	 * メールBOXサイズリスト
	 */
	@SubapplicationScope
	public List<FormListDto> coMailBoxSizeItems;

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	public Integer coMailBoxSize;

	/**
	 * メールアプリケーション数(アカウント数)リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coMailAppCntItems;

	/**
	 * メールアプリケーション数(アカウント数)
	 */
	@SubapplicationScope
	public Integer coMailAppCnt;

	/**
	 * メールフォルダ数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coMailFolderCntItems;

	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	public Integer coMailFolderCnt;

	/**
	 * グループ
	 */
	@SubapplicationScope
	public boolean coAppGroup;

	/**
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	@NumberLength(integralMax=4, target="doHmmn00203")
	public Integer coMgKounyuCnt;

	/**
	 * 顧客管理レコード数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coKokyakuRecordCntItems;

	/**
	 * 顧客管理レコード数
	 */
	@SubapplicationScope
	public Integer coKokyakuRecordCnt;

	/**
	 * メルマガ追加配信数数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coMgAddMonthlyCntItems;

	/**
	 * メルマガ毎月追加配信数
	 */
	@SubapplicationScope
	public Integer coMgAddMonthlyCnt;

	/**
	 * メルマガ毎月追加単位数
	 */
	@PageScope
	public Integer mgAddMonthlyPurchaseCnt;

	/**
	 * アプリケーション利用アカウント数(汎用ItemName)
	 */
	@SubapplicationScope
	public String coAppAccuntName;

	/**
	 * メールBOXサイズ(汎用ItemName)
	 */
	@SubapplicationScope
	public String coMailBoxSizeName;

	/**
	 * メールアプリケーション数(汎用ItemName)
	 */
	@SubapplicationScope
	public String coMailAppCntName;

	/**
	 * メールフォルダ数(汎用ItemName)
	 */
	@SubapplicationScope
	public String coMailFolderCntName;

	/**
	 * グループ(有り：無し)
	 */
	@SubapplicationScope
	public String coAppGroupName;

	/**
	 * 顧客管理レコード数(汎用ItemName)
	 */
	@SubapplicationScope
	public String coKokyakuRecordCntName;

	/**
	 * メルマガ配信数追加購入の1購入あたりの追加配信数取得
	 */
	@PageScope
	public Integer mgAddPurchaseCnt;

	/**
	 * 店舗数
	 */
	@SubapplicationScope
	public Integer coTenpoCnt;

	/**
	 * POS端末数
	 */
	@SubapplicationScope
	public Integer coPosTermCnt;

	/**
	 * POS区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kosPosKbnItems;

	/**
	 * POS区分
	 */
	@SubapplicationScope
	public String kosPosKbn;

	/**
	 * POS区分(汎用ItemName)
	 */
	@SubapplicationScope
	public String kosPosKbnName;

	/**
	 * 契約通知メール送信フラグ
	 */
	@SubapplicationScope
	public boolean khMailSendFlg;

	/**
	 * 除外サービス一覧のindex
	 */
	public int excludeServiceIndex;

	/**
	 * 除外サービス一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> excludeServiceItems;

	/**
	 * 選択除外サービス一覧リスト
	 */
	@SubapplicationScope
	public String[] excludeService;

	/**
	 * 有効機能一覧のindex
	 */
	public int appFunctionCtrlIndex;

	/**
	 * 有効機能一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> appFunctionCtrlItems;

	/**
	 * 選択有効機能一覧リスト
	 */
	@SubapplicationScope
	public String[] appFunctionCtrl;

	/**
	 * 他社連携レセコンコード
	 */
	@SubapplicationScope
	public String outsideRezeptCd;
	@PageScope
	public List<FormListDto> outsideRezeptCdItems;

	/**
	 * 他社連携 OCR有無
	 */
	@SubapplicationScope
	public String outsideOcr;
	@PageScope
	public List<FormListDto> outsideOcrItems;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		// 参照画面からの戻り先ページを設定
		this.nextPageClass = Hmmn00202Page.class;

		// 参照画面・確認画面からの回帰時に画面項目を初期化しない
		if( false == this.backFlg ) {

			// 画面項目を初期化
			clearPageValue();

			// アプリリストを取得
			this.serviceItems =
				this.hmServiceCategoryLogic.getServiceCategoryList( HmConst.SERVICE_KBN_APP );

			// 『顧客管理』は必須選択のため、初期表示で既に選択状態とする。
			this.service = new String[serviceItems.size()];
			this.service[0] = HmConst.SERVICE_CD_KOKYAKU;

			// 登録日付(マシン日付)を取得
			this.khRegDate = GrDate.getSysTimestamp();

			//除外サービス
			excludeServiceItems = hmmn00202Logic.getExcludeServices();
    		//有効機能リストを取得
    		appFunctionCtrlItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_APP_FUNCTION_CTRL );

		}
		this.backFlg = false;

		// 担当者リストを取得
		this.coTaEigyoCdItems =
			this.hmTantouEigyouLogic.getTaEigyouList( null );
		// 契約種別リストを取得
		this.khKeiyakuSyubetuItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KH_KEIYAKU_SYUBETU );
		// 支払形態リストを取得
		this.khShiharaiKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KH_SHIHARAI_KBN );
		// ユーザアカウント数リスト取得
		this.coAppAccuntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_APP_ACCUNT );
		// メールBOXサイズリスト取得
		this.coMailBoxSizeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_BOX_SIZE );
		// メールアプリケーション数リスト取得
		this.coMailAppCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_APP_CNT );
		// メールフォルダ数リスト取得
		this.coMailFolderCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_FOLDER_CNT );
		// 顧客管理レコード数リスト取得
		this.coKokyakuRecordCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYAKU_RECORD_CNT );
		// メルマガ配信追加数リスト取得
		this.coMgAddMonthlyCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAILMAGA_ADD_CNT );
		// POS区分リスト取得
		this.kosPosKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_POS_KBN );

		// 利用会社が参照された場合
		if( null != this.companyRefDto ) {
			this.setRefCompanyInfo();
		}

		// メルマガ配信数追加購入の1購入あたりの追加配信数取得
		if (this.mgAddPurchaseCnt == null) {
    		this.mgAddPurchaseCnt =
    			this.hmCommonLogic.getIntegerParam( null, null, "mg.adda.purchase.cnt" );
		}
    	//メルマガ追加月単位数
		if (mgAddMonthlyPurchaseCnt == null) {
			this.mgAddMonthlyPurchaseCnt = this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}

		//他社レセコンコード
		this.outsideRezeptCdItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_OUTSIDE_REZEPT_CD );

		//他社連携 OCR有無
		this.outsideOcrItems = new ArrayList<FormListDto>();
		this.outsideOcrItems.add(new FormListDto("有", "1"));
		this.outsideOcrItems.add(new FormListDto("無", "0"));

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 参照した利用会社情報設定
	 *
	 */
	private void setRefCompanyInfo() {

		// 参照会社validate
		this.hmmn00202Logic.validateRefCom( this.companyRefDto );

		// 社名と会社コードを取得
		this.coSyaMeiRef = this.companyRefDto.getCoSyaMei();
		this.companyRefCd = this.companyRefDto.getCompanyCd();
		this.companyRefDto = null;
	}

	/**
	 * 入力項目を初期化
	 *
	 */
	private void clearPageValue() {

		this.coSyaMeiRef = null;			// 利用者名
		this.companyRefCd = null;			// 利用者コード
		this.companyRefDto = null;			// 利用者コードDTO
		this.coTaEigyoCd = this.tantouEigyouDto.getTaEigyoCd();	// 入力担当者コード
		this.khKeiyakuSyubetu = null;		// 契約種別
		this.coTaName = null;				// 入力担当者名
		this.serviceItems = null;			// サービス一覧
		this.serviceAddItems = null;		// 追加対象サービス一覧
		this.service = null;				// 追加対象サービスのコードリスト
		this.khKeiyakuDate = null;			// 契約日付
		this.khRiyouDate = null;			// 利用開始日
		this.khShihaDate = null;			// 支払日
		this.khShiharaiKbn = null;			// 支払形態
		this.khShiharaiKbnName = null;		// 選択された支払形態名
		this.khSeikyuMei = null;			// 請求書の宛名
		this.khSeikyuAddress = null;		// 請求先住所
		this.khHiwariKin = null;			// 日割り金額
		this.khGoukeiKin = null;			// 合計金額
		this.khBikou = null;				// 備考
		this.coAppAccunt = null;			// アプリ利用アカウント数
		this.coAppAccuntOver = null;		// アプリ利用アカウント数(10人以降)
		this.coAppAccuntName = null;		// アプリ利用アカウント数(区分に対する名称)
		this.coMailBoxSize = null;			// メールボックスサイズ
		this.coMailBoxSizeName = null;		// メールボックスサイズ(区分に対する名称)
		this.coMailAppCnt = null;			// メールアプリ数
		this.coMailAppCntName = null;		// メールアプリ数(区分に対する名称)
		this.coMailFolderCnt = null;		// メールフォルダー数
		this.coMailFolderCntName = null;	// メールフォルダー数(区分に対する名称)
		this.coAppGroup = false;			// グループ統合アプリ
		this.coAppGroupName = null;			// グループ統合アプリ(true:falseに対する名称)
		this.coMgKounyuCnt = null;			// メルマガ配信数追加購入数
		this.coMgAddMonthlyCnt = null;		// メルマガ毎月配信追加数
		this.coKokyakuRecordCnt = null;		// 顧客管理レコード数
		this.coKokyakuRecordCntName = null;	// 顧客管理レコード数(区分に対する名称)
		this.coTenpoCnt = null;				// 店舗数
		this.coPosTermCnt = null;			// POS端末数
		this.kosPosKbn = null;				// POS区分
		this.kosPosKbnName = null;			// POS区分(区分に対する名称)
		this.khMailSendFlg = true;			// 契約通知メール送信フラグ（初期値はtrue）
		excludeService = null;				//除外サービス

	}

	/**
	 * 検索ボタン処理
	 */
	public Class doComRef() {

		// 参照を行う事を示すフラグを立てる
		// (画面再描画時にこのフラグを判断に使用し、参照画面をjsで呼び出す)
		this.refBtnFlg = true;

		return null;
	}

	/**
	 * 確認ボタン処理
	 */
	public Class doHmmn00203() {

		//2010/09/02 ikemoto 画面からメールフォルダ数の入力を削除した。入力の代わりに固定で最大の40を入れる
		this.coMailFolderCnt = 5;
		// 確認画面で表示する項目をセット
		this.setDispData();

		// 入力値チェック
		this.hmmn00202Logic.validateInputData( this );

		// 確認画面へ遷移
		return Hmmn00203Page.class;
	}

	/**
	 * 確認画面で表示する項目をセット
	 *
	 */
	private void setDispData() {

		// 入力担当者名
		this.coTaName =
			this.hmmn00202Logic.getTaEigyoInfo( this.coTaEigyoCd );
		// 契約種別名称
		this.khKeiyakuSyubetuName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_KH_KEIYAKU_SYUBETU, this.khKeiyakuSyubetu );
		// 追加アプリリスト
		this.serviceAddItems =
			this.hmmn00202Logic.getSelectedSrvCatList( this.service );
		// 支払形態名称取得
		this.khShiharaiKbnName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_KH_SHIHARAI_KBN, this.khShiharaiKbn );
		// アプリケーション利用アカウント数名称取得
		if( null != this.coAppAccuntOver && 10 <= this.coAppAccuntOver ) {
			this.coAppAccuntName = String.valueOf( this.coAppAccuntOver ) + APP_ACCUNT_DISP_WORD;
		} else {
			this.coAppAccuntName =
				this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_APP_ACCUNT, this.coAppAccunt );
		}
		// メールBOXサイズ名称取得
		this.coMailBoxSizeName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize );
		// メールアプリケーション数名称取得
		this.coMailAppCntName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt );
		// メールフォルダ数名称取得
		this.coMailFolderCntName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt );
		// グループ企業用統合アプリケーション
		if( this.coAppGroup ) {
			this.coAppGroupName = GROUP_ARI;
		} else {
			this.coAppGroupName = GROUP_NASI;
		}
		// 顧客管理レコード数名称取得
		this.coKokyakuRecordCntName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_KOKYAKU_RECORD_CNT, this.coKokyakuRecordCnt );

		// POS区分名称取得
		this.kosPosKbnName =
			this.hmmn00202Logic.getHanyouItemName( HmConst.HCD_POS_KBN, this.kosPosKbn );
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}
}
