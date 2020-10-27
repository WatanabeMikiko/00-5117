/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 追加・解約 詳細画面
 * @author ootsubo
 *
 */
public class Hmmn00213Page extends Hmmn002Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00213Logic hmmn00213Logic;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * 契約報告コード
	 */
	@SubapplicationScope
	public Integer khCd;

	/**
	 * 状態
	 */
	@SubapplicationScope
	public String khStat;

	/**
	 * 契約区分
	 */
	@SubapplicationScope
	public String khSyubetu;

	/**
	 * 作業者確認
	 */
	@SubapplicationScope
	public boolean khSagyoKakunin;

	/**
	 * 経理確認
	 */
	@SubapplicationScope
	public boolean khKeiriKakunin;

	/**
	 * 処理済日付
	 */
	@SubapplicationScope
	public Timestamp khSyoriDate;

	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;

	/**
	 * 登録日付
	 */
	@SubapplicationScope
	public Timestamp regDate;

	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp timestamp;

	/**
	 * 利用者名
	 */
	@SubapplicationScope
	public String coSyaMei;

	/**
	 * 入力担当者コード
	 */
	@SubapplicationScope
	public String coTaEigyoCd;

	/**
	 * 入力担当者名
	 */
	@SubapplicationScope
	public String coTaName;

	/**
	 * 契約種別コード
	 */
	@SubapplicationScope
	public String khKeiyakuSyubetu;

	/**
	 * 契約種別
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
	 * 解約アプリ一覧のindex
	 */
	public int serviceCancelIndex;

	/**
	 * 選択された追加アプリコードリスト
	 */
	@SubapplicationScope
	public String[] serviceAdd;

	/**
	 * 選択された解約アプリコードリスト
	 */
	@SubapplicationScope
	public String[] serviceCancel;

	/**
	 * サービス名
	 */
	@SubapplicationScope
	public String serviceCatName;

	/**
	 * 契約日付
	 */
	@SubapplicationScope
	public Timestamp khKeiyakuDate;

	/**
	 * 利用開始日
	 */
	@SubapplicationScope
	public Timestamp khRiyouDate;

	/**
	 * 支払日
	 */
	@SubapplicationScope
	public Timestamp khShihaDate;

	/**
	 * 支払区分
	 */
	@SubapplicationScope
	public String khShiharaiKbn;

	/**
	 * 支払区分名
	 */
	@SubapplicationScope
	public String khShiharaiKbnName;

	/**
	 * 請求先名
	 */
	@SubapplicationScope
	public String khSeikyuMei;

	/**
	 * 請求先住所
	 */
	@SubapplicationScope
	public String khSeikyuAddress;

	/**
	 * 日割り金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public Integer khHiwariKin;

	/**
	 * 合計金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public Integer khGoukeiKin;

	/**
	 * 備考
	 */
	@SubapplicationScope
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
	 * アプリケーション利用アカウント数(10人以降)
	 */
	@SubapplicationScope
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
	public Integer coMgKounyuCnt;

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
	 * メルマガ毎月追加配信数×月単位数
	 */
	@PageScope
	public Integer coMgAddMonthlyTotalCnt;

	/**
	 * メルマガ配信数追加購入数(以前の確定データ)
	 */
	@SubapplicationScope
	public Integer exCoMgKounyuCnt;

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
	 * POS区分
	 */
	@SubapplicationScope
	public String kosPosKbn;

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
	 * 選択除外サービス一覧リスト
	 */
	@SubapplicationScope
	public String[] excludeService;


	/**
	 * 選択除外サービスリスト インデックス
	 */
	public int excludeServiceAddIndex;

	/**
	 * 選択除外サービスリスト
	 */
	@SubapplicationScope
	public List<ServiceDto> excludeServiceAddItems;

	/**
	 * 選択除外サービス名
	 */
	@PageScope
	public String serviceName;

	/**
	 * 有効機能一覧のindex
	 */
	public int appFunctionCtrlAddIndex;

	/**
	 * 有効機能一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> appFunctionCtrlAddItems;

	/**
	 * 選択有効機能一覧リスト
	 */
	@SubapplicationScope
	public String[] appFunctionCtrl;

	/**
	 * 選択有効機能サービス名
	 */
	@PageScope
	public String label;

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
	public Long sizeLimit;

	/**
	 * 他社連携レセコンコード
	 */
	@SubapplicationScope
	public String outsideRezeptCd;

	/**
	 * 他社連携 OCR有無
	 */
	@SubapplicationScope
	public String outsideOcr;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		// 契約情報取得
		KeiyakuHoukokuDto dto =
			this.hmmn00213Logic.getKeiyakuInfo( this.companyCd, this.khCd );

		// ページにセット
		this.setPageInfo(dto);

		//POSを契約している場合は除外サービス、有効機能を取得
		if (coPosTermCnt != null) {
			excludeService = hmmn00213Logic.getRegExcludeServiceArray(this.khCd, hmmn00213Logic.getExcludeServices());
			appFunctionCtrl = hmmn00213Logic.getRegAppFunctionCtrlArray(this.khCd);

    		//除外選択されたサービスリスト取得
    		excludeServiceAddItems = hmmn00213Logic.getSelectedExcludeServiceList(excludeService);
    		//選択された有効機能
    		if (appFunctionCtrl != null && appFunctionCtrl.length > 0) {
    			appFunctionCtrlAddItems = this.hmCommonLogic.getFormListByItemCdArray(HmConst.HCD_APP_FUNCTION_CTRL, appFunctionCtrl);
    		} else {
    			appFunctionCtrlAddItems = null;
    		}
		}

    	//店舗ごとのファイル容量制限サイズ
    	this.keiyakuOfficeFileSizeLimitDtoItems = hmmn00213Logic.getOfficeFileSizeLimit(this.companyCd, this.khCd);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo( final KeiyakuHoukokuDto dto ){

		this.companyCd = dto.getCompanyCd();
		this.coSyaMei = dto.getCoSyaMei();
		this.coTaEigyoCd = dto.getTaEigyoCd();
		this.coTaName = dto.getTaEigyoName();
		this.khKeiyakuSyubetu = dto.getKhKeiyakuSyubetu();
		this.khKeiyakuSyubetuName = this.hmCommonLogic.getItemName( HmConst.HCD_KH_KEIYAKU_SYUBETU, dto.getKhKeiyakuSyubetu() );
		this.serviceAddSelItems = this.hmmn00213Logic.serviceAddList;
		this.serviceAdd = this.hmmn00213Logic.serviceAddCdArray;
		this.serviceCancelSelItems = this.hmmn00213Logic.serviceCancelList;
		this.serviceCancel = this.hmmn00213Logic.serviceCancelCdArray;
		this.khKeiyakuDate = dto.getKhKeiyakuDate();
		this.khRiyouDate = dto.getKhRiyouDate();
		this.khShihaDate = dto.getKhShihaDate();
		this.khShiharaiKbn = dto.getKhShiharaiKbn();
		this.khShiharaiKbnName = dto.getKhShiharaiKbnName();
		this.khSeikyuMei = dto.getKhSeikyuMei();
		this.khSeikyuAddress = dto.getKhSeikyuAddress();
		this.khHiwariKin = dto.getKhHiwariKin();
		this.khGoukeiKin = dto.getKhGoukeiKin();
		this.khBikou = dto.getKhBikou();
		this.khStat = dto.getKhStat();
		this.khSyubetu = dto.getKhSyubetu();
		this.khSagyoKakunin = dto.isKhSagyoKakunin();
		this.khKeiriKakunin = dto.isKhKeiriKakunin();
		this.khSyoriDate = dto.getKhSyoriDate();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.timestamp = dto.getTimestamp();
		if( null != dto.getCoAppAccunt() && 10 <= dto.getCoAppAccunt() ) {
			this.coAppAccuntOver = dto.getCoAppAccunt();
		} else {
			this.coAppAccunt = dto.getCoAppAccunt();
		}
		this.coAppAccuntName = dto.getCoAppAccuntName();
		this.coMailBoxSize = dto.getCoMailBoxSize();
		this.coMailBoxSizeName = dto.getCoMailBoxSizeName();
		this.coMailAppCnt = dto.getCoMailAppCnt();
		this.coMailAppCntName = dto.getCoMailAppCntName();

		//2010/09/02 ikemoto メールフォルダー数の削除
		//this.coMailFolderCnt = dto.getCoMailFolderCnt();
		this.coMailFolderCntName = dto.getCoMailFolderCntName();
		this.coAppGroup = dto.isCoAppGroup();
		this.coAppGroupName = dto.getCoAppGroupName();
		this.coMgKounyuCnt = dto.getCoMgKounyuCnt();

		this.coMgAddMonthlyCnt = dto.getCoMgMonthlyAddCnt();
    	//メルマガ毎月追加配信数×月単位数
		if (this.coMgAddMonthlyCnt != null && this.coMgAddMonthlyTotalCnt == null) {
        	this.coMgAddMonthlyTotalCnt = this.coMgAddMonthlyCnt * this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}

    	//メルマガ追加月単位数
		if (mgAddMonthlyPurchaseCnt == null) {
			this.mgAddMonthlyPurchaseCnt = this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}
		this.exCoMgKounyuCnt = dto.getExCoMgKounyuCnt();
		this.coMgLatestTotal = dto.getCoMgLatestTotal();
		this.coKokyakuRecordCnt = dto.getCoKokyakuRecordCnt();
		this.coKokyakuRecordCntName = dto.getCoKokyakuRecordCntName();
		this.kosPosKbn = dto.getCoPosKbn();					// POS区分
		this.coTenpoCnt = dto.getCoTenpoCnt();							// 店舗数
		this.coPosTermCnt = dto.getCoPosTermCnt();						// POS端末数
		// POS区分
		this.kosPosKbnName =
			this.hmmn00213Logic.getHanyouItemName( HmConst.HCD_POS_KBN, this.kosPosKbn );
		this.khMailSendFlg = dto.isKhMailSendFlg();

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
	 * 戻るボタン処理
	 * @return
	 */
	public Class doHmmn00201() {

		return Hmmn00201Page.class;
	}

	/**
	 * 編集ボタン処理
	 * @return
	 */
	public Class doHmmn00208() {

		return Hmmn00208Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 編集ボタン 活性・不活性
	 * @return
	 */
	public boolean getdoHmmn00208Disabled() {

		// その契約が、会社単位で最新のものならfalseを返す
		return this.hmmn00213Logic.settingDelflgDisabled( this.companyCd, this.khCd );
	}

	/**
	 * メルマガ配信件数追加あり
	 * @return
	 */
	public boolean isAddPurchaseCnt() {

		//if (this.coMgKounyuCnt != null && this.coMgKounyuCnt > 0) {
		if (this.coMgAddMonthlyCnt != null && this.coMgAddMonthlyCnt > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * POS詳細あり
	 * @return
	 */
	public boolean isPosServiceAble() {

		if (coPosTermCnt == null) {
			return false;
		} else {
			return true;
		}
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
	public String getSizeLimitStr() {

		return GrFile.byteLengthToStr(keiyakuOfficeFileSizeLimitDtoItems.get(keiyakuOfficeFileSizeLimitDtoIndex).getSizeLimit());
	}

	/**
	 * 他社連携レセコン名
	 *
	 * @return
	 */
	public String getOutsideRezeptName() {

		HanyouMastDto dto = this.hmCommonLogic.hanyouMastDao.selectByPKey(HmConst.HCD_OUTSIDE_REZEPT_CD, this.outsideRezeptCd);

		if (dto != null) {
			return dto.getItemName();
		} else {
			return "";
		}
	}

	/**
	 * 他社レセコン OCR有無
	 * @return
	 */
	public boolean isOutsideOcrFlg() {
		if (!GrStr.isBlank(this.outsideOcr) && "1".equals(this.outsideOcr)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 他社レセコン連携の有無
	 * @return
	 */
	public boolean isOutsideRezept() {
		return !GrStr.isBlank(this.outsideRezeptCd);
	}
}
