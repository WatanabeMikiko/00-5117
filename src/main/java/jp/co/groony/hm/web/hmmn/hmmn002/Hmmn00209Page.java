/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 追加・解約 編集確認画面
 * @author ootsubo
 */
public class Hmmn00209Page extends Hmmn002Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00209Logic hmmn00209Logic;

	/**
	 * 編集画面へ戻る事を示すフラグ
	 * 編集画面に遷移する際"true"を代入
	 */
	@SubapplicationScope
	public boolean backFlg;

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
	 * 一覧ページ検索条件項目（状態）
	 */
	@SubapplicationScope
	public String khStatCond;

	/**
	 * 一覧ページ検索条件項目（作業種別）
	 */
	@SubapplicationScope
	public String khSyubetuCond;

	/**
	 * システム利用者名
	 */
	@SubapplicationScope
	public String coSyaMei;

	/**
	 * システム利用会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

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
	 * 解約アプリ一覧のindex
	 */
	public int serviceCancelIndex;

	/**
	 * 解約アプリ一覧リスト
	 */
	@SubapplicationScope
	public List<FormListDto> serviceCancelItems;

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
	 * 請求書の宛名
	 */
	@SubapplicationScope
	public String khSeikyuMei;

	/**
	 * 請求先住所
	 */
	@SubapplicationScope
	public String khSeikyuAddress;

	/**
	 * 日割金額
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
	 * 登録日
	 */
	@SubapplicationScope
	public Timestamp khRegDate;

	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	@Required
	public Integer coAppAccunt;

	/**
	 * アプリケーション利用アカウント数(10人以上)
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doHmmn00203")
	public Integer coAppAccuntOver;

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	public Integer coMailBoxSize;

	/**
	 * メールアプリケーション数(アカウント数)
	 */
	@SubapplicationScope
	public Integer coMailAppCnt;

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
	@NumberLength(integralMax=9, target="doHmmn00203")
	public Integer coMgKounyuCnt;

	/**
	 * メルマガ毎月追加配信数
	 */
	@SubapplicationScope
	public Integer coMgAddMonthlyCnt;

	/**
	 * メルマガ毎月追加配信数×月単位数
	 */
	@PageScope
	public Integer coMgAddMonthlyTotalCnt;

	/**
	 * メルマガ毎月追加単位数
	 */
	@PageScope
	public Integer mgAddMonthlyPurchaseCnt;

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
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	public Integer coMgKounyuCntBef;

	/**
	 * メルマガ配信数追加購入数(以前の確定データ)
	 */
	public Integer exCoMgKounyuCnt;

	/**
	 * その契約時でのメルマガサービス総購入数
	 */
	@SubapplicationScope
	public Integer coMgLatestTotal;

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
	@SubapplicationScope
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

    	//メルマガ毎月追加配信数×月単位数
		if (this.coMgAddMonthlyCnt != null && this.coMgAddMonthlyTotalCnt == null) {
        	this.coMgAddMonthlyTotalCnt = this.coMgAddMonthlyCnt * this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}

    	//メルマガ追加月単位数
		if (mgAddMonthlyPurchaseCnt == null) {
			this.mgAddMonthlyPurchaseCnt = this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}

		//除外選択されたサービスリスト取得
		excludeServiceAddItems = hmmn00209Logic.getSelectedExcludeServiceList(excludeService);
		//選択された有効機能
		if (appFunctionCtrl != null && appFunctionCtrl.length > 0) {
			appFunctionCtrlAddItems = this.hmCommonLogic.getFormListByItemCdArray(HmConst.HCD_APP_FUNCTION_CTRL, appFunctionCtrl);
		} else {
			appFunctionCtrlAddItems = null;
		}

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
	 * 戻るボタン処理
	 * @return
	 */
	@TakeOver
	public Class doHmmn00208() {

		this.backFlg = true;

		return Hmmn00208Page.class;
	}

	/**
	 * 契約報告更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="pageNum00201,sortType00201,pageLimit00201")
	public Class doOnceUpdate() throws SRuntimeException, IOException {

		// 更新
		this.hmmn00209Logic.doUpdate( this );

		// 一覧画面に遷移
		return Hmmn00201Page.class;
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
	 * 容量サイズが減らされた
	 * @return
	 */
	public boolean isDecreaseSizeLimit() {

		if (keiyakuOfficeFileSizeLimitDtoItems.get(keiyakuOfficeFileSizeLimitDtoIndex).getSizeLimit() -
				keiyakuOfficeFileSizeLimitDtoItems.get(keiyakuOfficeFileSizeLimitDtoIndex).getPreSizeLimit() < 0) {
			return true;
		} else {
			return false;
		}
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
