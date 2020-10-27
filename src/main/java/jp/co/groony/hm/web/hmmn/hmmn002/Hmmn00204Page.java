/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 新規契約報告 編集画面
 * @author ootsubo
 *
 */
public class Hmmn00204Page extends Hmmn002Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 契約報告コード
	 */
	@SubapplicationScope
	public Integer khCd;

	/**
	 * 画面ロジック
	 */
	public transient Hmmn00204Logic hmmn00204Logic;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * 値初期化フラグ
	 */
	@SubapplicationScope
	public boolean backFlg;

	/**
	 * 利用者名
	 */
	@SubapplicationScope
	public String coSyaMei;

	/**
	 * 登録日付
	 */
	@SubapplicationScope
	public Timestamp regDate;

	/**
	 * 入力担当者名
	 */
	@SubapplicationScope
	public String coTaName;

	/**
	 * 担当営業コード
	 */
	@SubapplicationScope
	@Required(target="doHmmn00205")
	public String coTaEigyoCd;

	/**
	 * 担当営業リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coTaEigyoCdItems;

	/**
	 * 契約種別コード
	 */
	@SubapplicationScope
	@Required(target="doHmmn00205")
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
	 * 契約日付
	 */
	@SubapplicationScope
	@Required(target="doHmmn00205")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00205")
	public Timestamp khKeiyakuDate;

	/**
	 * 利用開始日付
	 */
	@SubapplicationScope
	@Required(target="doHmmn00205")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00205")
	public Timestamp khRiyouDate;

	/**
	 * 支払日付
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00205")
	public Timestamp khShihaDate;

	/**
	 * 支払形態リスト
	 */
	@SubapplicationScope
	public List<FormListDto> khShiharaiKbnItems;

	/**
	 * 支払区分
	 */
	@SubapplicationScope
	public String khShiharaiKbn;

	/**
	 * 支払形態名称
	 */
	@SubapplicationScope
	public String khShiharaiKbnName;

	/**
	 * 請求書の宛名
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doHmmn00205")
	public String khSeikyuMei;

	/**
	 * 請求先住所
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doHmmn00205")
	@RegularExpression(messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doHmmn00203")
	public String khSeikyuAddress;

	/**
	 * 日割金額
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00205")
	public Integer khHiwariKin;

	/**
	 * 合計金額
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00205")
	public Integer khGoukeiKin;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doHmmn00205")
	public String khBikou;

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
	@NumberLength(integralMax=3, target="doHmmn00205")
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
	@NumberLength(integralMax=4, target="doHmmn00205")
	public Integer coMgKounyuCnt;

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
	@SubapplicationScope
	public Integer mgAddMonthlyPurchaseCnt;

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
	 * その契約時でのメルマガサービス総購入数
	 */
	@SubapplicationScope
	public Integer coMgLatestTotal;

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
	 * 店舗数
	 */
	@SubapplicationScope
	public Integer coTenpoCnt;

	/**
	 * POS端末数
	 */
	@SubapplicationScope
	public Integer coPosTermCnt;

	// 編集前の値として画面に表示する項目(～Bef)
	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	public String coAppAccuntBef;

	/**
	 * アプリケーション利用アカウント数(10人以上)
	 */
	@SubapplicationScope
	public String coAppAccuntOverBef;

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	public String coMailBoxSizeBef;

	/**
	 * メールアプリケーション数(アカウント数)
	 */
	@SubapplicationScope
	public String coMailAppCntBef;

	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	public String coMailFolderCntBef;

	/**
	 * グループ
	 */
	@SubapplicationScope
	public String coAppGroupBef;

	/**
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	public Integer coMgKounyuCntBef;

	/**
	 * メルマガ毎月追加配信数
	 */
	@SubapplicationScope
	public Integer coMgAddMonthlyCntBef;

	/**
	 * 顧客管理レコード数
	 */
	@SubapplicationScope
	public String coKokyakuRecordCntBef;

	/**
	 * 店舗数
	 */
	@SubapplicationScope
	public Integer coTenpoCntBef;

	/**
	 * POS端末数
	 */
	@SubapplicationScope
	public Integer coPosTermCntBef;

	/**
	 * メルマガ配信数追加購入数(以前の確定データ)
	 */
	@SubapplicationScope
	public Integer exCoMgKounyuCnt;

	/**
	 * メルマガ配信数追加購入の1購入あたりの追加配信数取得
	 */
	@SubapplicationScope
	public Integer mgAddPurchaseCnt;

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
	 * POS区分
	 */
	@SubapplicationScope
	public String kosPosKbnNameBef;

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

		// アプリリストを取得
		this.serviceItems =
			this.hmServiceCategoryLogic.getServiceCategoryList( HmConst.SERVICE_KBN_APP );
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
		// メルマガ毎月配信追加数リスト取得
		this.coMgAddMonthlyCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAILMAGA_ADD_CNT );
		// POS区分リスト取得
		this.kosPosKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_POS_KBN );


		// 編集前のAPPオプション情報を設定
		if( false == this.backFlg ) {
			this.setRefBeforeData();

    		//除外サービス
    		excludeServiceItems = hmmn00204Logic.getExcludeServices();
    		//有効機能
    		appFunctionCtrlItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_APP_FUNCTION_CTRL );
    		//POSを契約している場合は除外サービス、有効機能を取得
    		if (coPosTermCntBef != null) {
    			excludeService = hmmn00204Logic.getRegExcludeServiceArray(this.khCd, excludeServiceItems);
    			appFunctionCtrl = hmmn00204Logic.getRegAppFunctionCtrlArray(this.khCd);

    		} else {
    			excludeService = null;
    			appFunctionCtrl = null;
    		}

		}
		this.backFlg = false;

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
	 * 編集前のAPPオプション情報を設定
	 *
	 */
	private void setRefBeforeData() {

		// アプリケーション利用アカウント数名称取得
		if( null != this.coAppAccunt && 3 >= this.coAppAccunt ) {
			this.coAppAccuntBef =
				this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_APP_ACCUNT, this.coAppAccunt );
			this.coAppAccuntOver = null;
		} else if( null != this.coAppAccuntOver && 10 <= this.coAppAccuntOver ) {
			this.coAppAccuntBef = String.valueOf( this.coAppAccuntOver ) + APP_ACCUNT_DISP_WORD;
			this.coAppAccunt = null;
		}
		// メールBOXサイズ名称取得
		this.coMailBoxSizeBef =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize );
		// メールアプリケーション数名称取得
		this.coMailAppCntBef =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt );
		// メールフォルダ数名称取得
		this.coMailFolderCntBef =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt );
		// グループ企業用統合アプリケーション
		if( true == this.coAppGroup ) {
			this.coAppGroupBef = GROUP_ARI;
		} else {
			this.coAppGroupBef = GROUP_NASI;
		}
		// メルマガ配信数追加購入数
		this.coMgKounyuCntBef = this.coMgKounyuCnt;
		//メルマガ毎月配信追加数
		this.coMgAddMonthlyCntBef = this.coMgAddMonthlyCnt;
		// 顧客管理レコード数名称取得
		this.coKokyakuRecordCntBef =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_KOKYAKU_RECORD_CNT, this.coKokyakuRecordCnt );
		// POS区分
		this.kosPosKbnNameBef =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_POS_KBN, this.kosPosKbn );
		// 店舗数
		this.coTenpoCntBef = this.coTenpoCnt;
		// POS端末数
		this.coPosTermCntBef = this.coPosTermCnt;
	}

	/**
	 * 確認ボタン処理
	 * @return
	 */
	public Class doHmmn00205() throws IOException {

		// 確認画面で表示する項目をセット
		this.setDispData();

		// 入力値チェック
		this.hmmn00204Logic.validateInputData( this );

		// 確認画面へ遷移
		return Hmmn00205Page.class;
	}

	/**
	 * 確認画面で表示する項目をセット
	 *
	 */
	private void setDispData() {

		// 入力担当者名
		this.coTaName =
			this.hmmn00204Logic.getTaEigyoInfo( this.coTaEigyoCd );
		// 契約種別名称
		this.khKeiyakuSyubetuName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_KH_KEIYAKU_SYUBETU, this.khKeiyakuSyubetu );
		// 追加アプリリスト
		this.serviceAddItems =
			this.hmmn00204Logic.getSelectedSrvCatList( this.service );
		// 支払形態名称取得
		this.khShiharaiKbnName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_KH_SHIHARAI_KBN, this.khShiharaiKbn );
		// アプリケーション利用アカウント数名称取得
		if( null != this.coAppAccuntOver && 10 <= this.coAppAccuntOver ) {
			this.coAppAccuntName = String.valueOf( this.coAppAccuntOver ) + APP_ACCUNT_DISP_WORD;
		} else {
			this.coAppAccuntName =
				this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_APP_ACCUNT, this.coAppAccunt );
		}
		// メールBOXサイズ名称取得
		this.coMailBoxSizeName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize );
		// メールアプリケーション数名称取得
		this.coMailAppCntName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt );
		// メールフォルダ数名称取得
		this.coMailFolderCntName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt );
		// グループ企業用統合アプリケーション
		if( this.coAppGroup ) {
			this.coAppGroupName = GROUP_ARI;
		} else {
			this.coAppGroupName = GROUP_NASI;
		}
		// 顧客管理レコード数名称取得
		this.coKokyakuRecordCntName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_KOKYAKU_RECORD_CNT, this.coKokyakuRecordCnt );
		// POS区分
		this.kosPosKbnName =
			this.hmmn00204Logic.getHanyouItemName( HmConst.HCD_POS_KBN, this.kosPosKbn );
	}

	/**
	 * 戻るボタン処理
	 * @return
	 */
	public Class doHmmn00212() throws IOException {

		// 詳細画面へ遷移
		return Hmmn00212Page.class;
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
