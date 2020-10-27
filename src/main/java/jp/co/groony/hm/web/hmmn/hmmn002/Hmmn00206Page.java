/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 追加・管理 登録画面
 * @author ootsubo
 *
 */
public class Hmmn00206Page extends Hmmn002Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 契約報告コード
	 */
	@SubapplicationScope
	public Integer preKhCd;

	/**
	 * 画面ロジック
	 */
	public transient Hmmn00206Logic hmmn00206Logic;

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
	 * 参照利用会社名
	 */
	@SubapplicationScope
	@Required(target="doHmmn00207")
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
	@Required(target="doHmmn00207")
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
	@Required(target="doHmmn00207")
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
	 * 追加選択されたアプリリスト
	 */
	@SubapplicationScope
	public List<ServiceCategoryDto> serviceAddSelItems;

	/**
	 * 解約選択されたアプリリスト
	 */
	@SubapplicationScope
	public List<ServiceCategoryDto> serviceCancelSelItems;

	/**
	 * 追加アプリ一覧のindex
	 */
	public int serviceAddIndex;

	/**
	 * 追加アプリ一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> serviceAddItems;

	/**
	 * 選択された追加アプリコードリスト
	 */
	@SubapplicationScope
	public String[] serviceAdd;

	/**
	 * 解約アプリ一覧のindex
	 */
	public int serviceCancelIndex;

	/**
	 * 解約アプリ一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> serviceCancelItems;

	/**
	 * 選択された解約アプリコードリスト
	 */
	@SubapplicationScope
	public String[] serviceCancel;

	/**
	 * 契約日
	 */
	@SubapplicationScope
	@Required(target="doHmmn00207")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00207")
	public Timestamp khKeiyakuDate;

	/**
	 * 利用開始日
	 */
	@SubapplicationScope
	@Required(target="doHmmn00207")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00207")
	public Timestamp khRiyouDate;

	/**
	 * 支払日
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmmn00207")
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
	@Length(maximum=100, target="doHmmn00207")
	public String khSeikyuMei;

	/**
	 * 請求先住所
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doHmmn00207")
	@RegularExpression(messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doHmmn00207")
	public String khSeikyuAddress;

	/**
	 * 日割金額
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00207")
	public Integer khHiwariKin;

	/**
	 * 合計金額
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00207")
	public Integer khGoukeiKin;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doHmmn00207")
	public String khBikou;

	/**
	 * 遷移先ページ
	 */
	@SubapplicationScope
	public Class nextPageClass;

	/**
	 * 追加アプリ入力オブジェクト表示フラグ
	 */
	@SubapplicationScope
	public boolean dspAddServiceFlg;

	/**
	 * 解約アプリ入力オブジェクト表示フラグ
	 */
	@SubapplicationScope
	public boolean dspCancelServiceFlg;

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
	@NumberLength(integralMax=3, target="doHmmn00207")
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
	@NumberLength(integralMax=4, target="doHmmn00207")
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
	 * その契約時でのメルマガサービス総購入数
	 */
	@SubapplicationScope
	public Integer coMgLatestTotal;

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
	 * 店舗ごとのファイル容量制限サイズ
	 */
	@SubapplicationScope
	public List<KeiyakuOfficeFileSizeLimitDto> keiyakuOfficeFileSizeLimitDtoItems;
	public int keiyakuOfficeFileSizeLimitDtoIndex;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * ファイル容量制限サイズ
	 */
	@PageScope
	@Required(target="doHmmn00207")
	public Long sizeLimit;

	/**
	 * 編集前ファイル容量制限サイズ
	 */
	@PageScope
	public Long preSizeLimit;

	/**
	 * ファイル容量制限サイズリスト
	 */
	@PageScope
	public List<FormListDto> sizeLimitItems;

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
		this.nextPageClass = Hmmn00206Page.class;

		// 参照画面・確認画面からの回帰時に画面項目を初期化しない
		if( false == this.backFlg ) {

			// 画面項目を初期化
			clearPageValue();

			// 登録日付(マシン日付)を取得
			this.khRegDate = GrDate.getSysTimestamp();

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
		// メルマガ毎月配信追加数リスト取得
		this.coMgAddMonthlyCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAILMAGA_ADD_CNT );
		// POS区分リスト取得
		this.kosPosKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_POS_KBN );
		//ファイル容量制限サイズリスト
		this.sizeLimitItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_SIZE_LIMIT );

		// 利用会社が参照された場合
		if( null != this.companyRefDto ) {
			this.setRefCompanyInfo();
			this.setRefBeforeData();

			//除外サービス
			excludeServiceItems = hmmn00206Logic.getExcludeServices();
			//有効機能
			appFunctionCtrlItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_APP_FUNCTION_CTRL );
			//POSを契約している場合は除外サービス、有効機能を取得
			if (coPosTermCntBef != null) {
				excludeService = hmmn00206Logic.getRegExcludeServiceArray(this.preKhCd, excludeServiceItems);
				appFunctionCtrl = hmmn00206Logic.getRegAppFunctionCtrlArray(this.preKhCd);

			} else {
				excludeService = null;
				appFunctionCtrl = null;
			}

        	//店舗ごとのファイル容量制限サイズ
        	this.keiyakuOfficeFileSizeLimitDtoItems = hmmn00206Logic.getOfficeFileSizeLimit(this.companyRefCd, this.preKhCd);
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

		// 以前の契約情報を取得
		KeiyakuHoukokuDto dto =
			this.hmmn00206Logic.getBeforeKeiyaku( this.companyRefDto );

		// 社名と会社コードをセット
		this.coSyaMeiRef = this.companyRefDto.getCoSyaMei();
		this.companyRefCd = this.companyRefDto.getCompanyCd();

		if( null != dto ) {
			// 一つ前の契約情報が"処理済"でなければ、追加・解約登録は行えない
			if( !HmConst.KH_WORK_STAT_END.equals( dto.getKhStat() ) ) {
				Object[] args = { this.coSyaMeiRef };
				this.coSyaMeiRef = null;
				this.companyRefCd = null;
				throw new SRuntimeException( "Iapp2025", args );
			}

			/*2009/01/13 池本 解約後の追加などで月次処理が複雑になるためチェックを入れたが
			 * 購入履歴で都合が悪いのでここではチェックせず、サービスの追加時に当月の解約をチェックする
			 * ように変更するため削除
			// 以前の契約の月次処理が済んでいない場合は、追加・解約登録は行えない
			if( true == HmConst.KH_WORK_STAT_END.equals( dto.getKhStat() )
					&& false == dto.isKhMonthlyFlg() ) {
				Object[] args = { this.coSyaMeiRef };
				this.coSyaMeiRef = null;
				this.companyRefCd = null;
				throw new SRuntimeException( "Wapp2027", args );
			}
			*/
			// 取得した契約情報をpageのメンバに移す
			this.setPageInfo( dto );

		} else {
			// 以前に契約情報が存在しなければ、追加・解約登録は行えない
			Object[] args = { this.coSyaMeiRef };
			this.coSyaMeiRef = null;
			this.companyRefCd = null;
			throw new SRuntimeException( "Iapp2023", args );
		}

		this.companyRefDto = null;
	}

	/**
	 * 編集前のAPPオプション情報を設定
	 *
	 */
	private void setRefBeforeData() {

		// アプリケーション利用アカウント数名称取得
		if( null != this.coAppAccunt && 3 >= this.coAppAccunt ) {
			this.coAppAccuntBef =
				this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_APP_ACCUNT, this.coAppAccunt );
		} else if( null != this.coAppAccuntOver && 10 <= this.coAppAccuntOver ) {
			this.coAppAccuntBef = String.valueOf( this.coAppAccuntOver ) + APP_ACCUNT_DISP_WORD;
		}
		// メールBOXサイズ名称取得
		this.coMailBoxSizeBef =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize );
		// メールアプリケーション数名称取得
		this.coMailAppCntBef =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt );
		// メールフォルダ数名称取得
		this.coMailFolderCntBef =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt );
		// グループ企業用統合アプリケーション
		if( this.coAppGroup ) {
			this.coAppGroupBef = GROUP_ARI;
		} else {
			this.coAppGroupBef = GROUP_NASI;
		}
		// メルマガ配信数追加購入数
		this.coMgKounyuCntBef = this.coMgKounyuCnt;
		this.coMgKounyuCnt = null;	//編集ではなく追加
		//メルマガ毎月配信追加数
		this.coMgAddMonthlyCntBef = this.coMgAddMonthlyCnt;
		// 顧客管理レコード数名称取得
		this.coKokyakuRecordCntBef =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_KOKYAKU_RECORD_CNT, this.coKokyakuRecordCnt );
		// POS区分
		this.kosPosKbnNameBef =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_POS_KBN, this.kosPosKbn );
		// 店舗数
		this.coTenpoCntBef = this.coTenpoCnt;
		// POS端末数
		this.coPosTermCntBef = this.coPosTermCnt;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo( final KeiyakuHoukokuDto dto ){

		preKhCd = dto.getKhCd();

		this.coTaEigyoCd = dto.getTaEigyoCd();
		this.coTaName = dto.getTaEigyoName();
		this.khKeiyakuSyubetu = dto.getKhKeiyakuSyubetu();
		this.khKeiyakuSyubetuName = this.hmCommonLogic.getItemName( HmConst.HCD_KH_KEIYAKU_SYUBETU, dto.getKhKeiyakuSyubetu() );
//		this.khKeiyakuDate = dto.getKhKeiyakuDate();
//		this.khRiyouDate = dto.getKhRiyouDate();
//		this.khShihaDate = dto.getKhShihaDate();
		this.khShiharaiKbn = dto.getKhShiharaiKbn();
		this.khShiharaiKbnName = dto.getKhShiharaiKbnName();
		this.khSeikyuMei = dto.getKhSeikyuMei();
		this.khSeikyuAddress = dto.getKhSeikyuAddress();
//		this.khHiwariKin = dto.getKhHiwariKin();
//		this.khGoukeiKin = dto.getKhGoukeiKin();
//		this.khBikou = dto.getKhBikou();
		if( 10 <= dto.getCoAppAccunt() ) {
			this.coAppAccuntOver = dto.getCoAppAccunt();
		} else {
			this.coAppAccunt = dto.getCoAppAccunt();
		}
		this.coMailBoxSize = dto.getCoMailBoxSize();
		this.coMailAppCnt = dto.getCoMailAppCnt();
		//2010/09/02 ikemoto メールフォルダー数の削除
		//this.coMailFolderCnt = dto.getCoMailFolderCnt();
		this.coAppGroup = dto.isCoAppGroup();
		this.coMgKounyuCnt = dto.getCoMgKounyuCnt();
		this.coMgAddMonthlyCnt = dto.getCoMgMonthlyAddCnt();
		this.coMgLatestTotal = dto.getCoMgLatestTotal();
		this.coKokyakuRecordCnt = dto.getCoKokyakuRecordCnt();
		this.kosPosKbn = dto.getCoPosKbn();			// POS区分
		this.coTenpoCnt = dto.getCoTenpoCnt();					// 店舗数
		this.coPosTermCnt = dto.getCoPosTermCnt();				// POS端末数
		this.khMailSendFlg = dto.isKhMailSendFlg();				// 契約通知メール送信フラグ（初期値はtrue）

		// 追加対象アプリとして表示するアプリリスト
		this.serviceAddItems = this.hmmn00206Logic.serviceAddList;
		if( null != this.serviceAddItems && 0 < this.serviceAddItems.size() ) {
			this.dspAddServiceFlg = true;
		} else {
			this.dspAddServiceFlg = false;
		}
		// 解約対象アプリとして表示するアプリリスト
		this.serviceCancelItems = this.hmmn00206Logic.serviceCancelList;
		if( null != this.serviceCancelItems && 0 < this.serviceCancelItems.size()) {
			this.dspCancelServiceFlg = true;
		} else {
			this.dspCancelServiceFlg = false;
		}

		//他社連携レセコンコード
		this.outsideRezeptCd = dto.getOutsideRezeptCd();

		//他社連携 OCR有無
		if (!GrStr.isBlank(this.outsideRezeptCd)) {
			if (dto.isOutsideOcrFlg()) {
				this.outsideOcr = "1";
			} else {
				this.outsideOcr = "0";
			}
		}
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
		this.dspAddServiceFlg = false;		// 追加アプリ入力オブジェクト表示フラグ
		this.serviceAddItems = null;		// 追加アプリリスト
		this.serviceAddSelItems = null;	// 追加対象サービス一覧
		this.serviceAdd = null;			// 追加対象サービスのコードリスト
		this.dspCancelServiceFlg = false;	// 解約アプリ入力オブジェクト表示フラグ
		this.serviceCancelItems = null;	// 解約アプリリスト
		this.serviceCancelSelItems = null;	// 解約対象サービス一覧
		this.serviceCancel = null;			// 解約対象サービスのコードリスト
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
		this.coAppAccuntBef = null;		// アプリ利用アカウント数(編集前)
		this.coMailBoxSize = null;			// メールボックスサイズ
		this.coMailBoxSizeName = null;		// メールボックスサイズ(区分に対する名称)
		this.coMailBoxSizeBef = null;		// メールボックスサイズ(編集前)
		this.coMailAppCnt = null;			// メールアプリ数
		this.coMailAppCntName = null;		// メールアプリ数(区分に対する名称)
		this.coMailAppCntBef = null;		// メールアプリ数(編集前)
		this.coMailFolderCnt = null;		// メールフォルダー数
		this.coMailFolderCntName = null;	// メールフォルダー数(区分に対する名称)
		this.coMailFolderCntBef = null;	// メールフォルダー数(編集前)
		this.coAppGroup = false;			// グループ統合アプリ
		this.coAppGroupName = null;		// グループ統合アプリ(true:falseに対する名称)
		this.coAppGroupBef = null;			// グループ統合アプリ(編集前)
		this.coMgKounyuCnt = null;			// メルマガ配信数追加購入数
		this.coMgKounyuCntBef = null;		// メルマガ配信数追加購入数(編集前)
		this.coMgAddMonthlyCnt = null;		// メルマガ毎月配信追加数
		this.coMgAddMonthlyCntBef = null;	// メルマガ毎月配信追加数(編集前)
		this.coKokyakuRecordCnt = null;	// 顧客管理レコード数
		this.coKokyakuRecordCntName = null;// 顧客管理レコード数(区分に対する名称)
		this.coKokyakuRecordCntBef = null;	// 顧客管理レコード数(編集前)
		this.coTenpoCnt = null;			// 店舗数
		this.coTenpoCntBef = null;			// 店舗数(編集前)
		this.coPosTermCnt = null;			// POS端末数
		this.coPosTermCntBef = null;		// POS端末数(編集前)
		this.kosPosKbn = null;				// POS区分
		this.kosPosKbnNameBef = null;		// POS区分(編集前)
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
	public Class doHmmn00207() throws IOException {

		// 確認画面で表示する項目をセット
		this.setDispData();

		// 入力値チェック
		this.hmmn00206Logic.validateInputData( this );

		// 確認画面へ遷移
		return Hmmn00207Page.class;
	}

	/**
	 * 確認画面で表示する項目をセット
	 *
	 */
	private void setDispData() {

		// 入力担当者名
		this.coTaName =
			this.hmmn00206Logic.getTaEigyoInfo( this.coTaEigyoCd );
		// 契約種別名称
		this.khKeiyakuSyubetuName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_KH_KEIYAKU_SYUBETU, this.khKeiyakuSyubetu );
		// 追加アプリリスト
		this.serviceAddSelItems =
			this.hmmn00206Logic.getSelectedSrvCatList( this.serviceAdd );
		// 解約アプリリスト
		this.serviceCancelSelItems =
			this.hmmn00206Logic.getSelectedSrvCatList( this.serviceCancel );
		// 支払形態名称取得
		this.khShiharaiKbnName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_KH_SHIHARAI_KBN, this.khShiharaiKbn );
		// アプリケーション利用アカウント数名称取得
		if( null != this.coAppAccuntOver && 10 <= this.coAppAccuntOver ) {
			this.coAppAccuntName = String.valueOf( this.coAppAccuntOver ) + APP_ACCUNT_DISP_WORD;
		} else {
			this.coAppAccuntName =
				this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_APP_ACCUNT, this.coAppAccunt );
		}
		// メールBOXサイズ名称取得
		this.coMailBoxSizeName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize );
		// メールアプリケーション数名称取得
		this.coMailAppCntName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt );
		// メールフォルダ数名称取得
		this.coMailFolderCntName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt );
		// グループ企業用統合アプリケーション
		if( this.coAppGroup ) {
			this.coAppGroupName = GROUP_ARI;
		} else {
			this.coAppGroupName = GROUP_NASI;
		}
		// 顧客管理レコード数名称取得
		this.coKokyakuRecordCntName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_KOKYAKU_RECORD_CNT, this.coKokyakuRecordCnt );
		// POS区分
		this.kosPosKbnName =
			this.hmmn00206Logic.getHanyouItemName( HmConst.HCD_POS_KBN, this.kosPosKbn );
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

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getTarowStyleClass() {
		return (keiyakuOfficeFileSizeLimitDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

    /**
     * 容量サイズ表示
	 * @return
	 */
	public String getPreSizeLimitStr() {

		return GrFile.byteLengthToStr(keiyakuOfficeFileSizeLimitDtoItems.get(keiyakuOfficeFileSizeLimitDtoIndex).getPreSizeLimit());
	}
}
