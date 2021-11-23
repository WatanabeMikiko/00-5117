/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アプリケーションの追加
 * @author h.ikemoto
 *
 */
public class Hmma00202Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 契約済アプリケーションインデックス
	 */
	@PageScope
	public int addRequestConSrvIndex;

	/**
	 * 契約済アプリケーションリスト
	 */
	@PageScope
	public List<RequestServiceDto> addRequestConSrvItems;

	/**
	 * 未契約アプリケーションインデックス
	 */
	@PageScope
	public int addRequestUnConSrvIndex;

	/**
	 * 未契約アプリケーションリスト
	 */
	@SubapplicationScope
	public List<RequestServiceDto> addRequestUnConSrvItems;

	/**
	 * カテゴリコード
	 */
	@PageScope
	public String serviceCatCd;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public String serviceCatName;

	/**
	 * サービス名
	 */
	@PageScope
	public String serviceName;

	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public boolean checked;

	/**
	 * メールBOXサイズリスト
	 */
	@PageScope
	public List<FormListDto> coMailBoxSizeItems;

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String coMailBoxSize;

	/**
	 * メールアプリケーション数(アカウント数)リスト
	 */
	@PageScope
	public List<FormListDto> coMailAppCntItems;

	/**
	 * メールアプリケーション数(アカウント数)
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String coMailAppCnt;

	/**
	 * メールフォルダ数リスト
	 */
	@PageScope
	public List<FormListDto> coMailFolderCntItems;

	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String coMailFolderCnt;

	/**
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doNext")
	public Integer coMgKounyuCnt;

	/**
	 * メルマガ配信数追加購入の1購入あたりの追加配信数
	 */
	@PageScope
	public Integer mgAddaPurchaseCnt;

	/**
	 * メルマガ契約時に与えられる初期配信可能件数
	 */
	@PageScope
	public Integer mgInitPurchaseCnt;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma00202Logic hmma00202Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//契約済アプリケーション
		if (this.addRequestConSrvItems == null) {
			this.addRequestConSrvItems = this.hmma00202Logic.getContractService(this.hansokuUserDto.getCompanyCd());
		}

		//未契約アプリケーション
		if (this.addRequestUnConSrvItems == null) {
			this.addRequestUnConSrvItems = this.hmma00202Logic.getNotContractService(this.hansokuUserDto.getCompanyCd());
		}

		// メールBOXサイズリスト取得
		this.coMailBoxSizeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_BOX_SIZE );
		// メールアプリケーション数リスト取得
		this.coMailAppCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_APP_CNT );
		// メールフォルダ数リスト取得
		this.coMailFolderCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_FOLDER_CNT );

		//メルマガ配信数追加購入の1購入あたりの追加配信数
		this.mgAddaPurchaseCnt = this.hmCommonLogic.getIntegerParam(null, null, "mg.adda.purchase.cnt");
		//メルマガ契約時に与えられる初期配信可能件数
		this.mgInitPurchaseCnt = this.hmCommonLogic.getIntegerParam(null, null, "mg.init.purchase.cnt");

		// メルマガ配信追加数リスト取得
		this.coMgAddMonthlyCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAILMAGA_ADD_CNT );

    	//メルマガ追加月単位数
		if (mgAddMonthlyPurchaseCnt == null) {
			this.mgAddMonthlyPurchaseCnt = this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}


		return null;
	}

	/**
	 * 契約済アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isConCategory() {
    	//最初の行なら<td>を表示する
    	if (addRequestConSrvIndex == 0) {
    		return true;
    	}
    	//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する
    	return !serviceCatName.equals(addRequestConSrvItems.get(addRequestConSrvIndex - 1).serviceCatName);
	}

	/**
	 * 契約済アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getConCategoryRowspan() {
		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = addRequestConSrvIndex + 1; i < addRequestConSrvItems.size(); ++i) {
			if (!serviceCatName.equals(addRequestConSrvItems.get(i).serviceCatName)) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}

	/**
	 * 未契約アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isUnConCategory() {
    	//最初の行なら<td>を表示する
    	if (addRequestUnConSrvIndex == 0) {
    		return true;
    	}
    	//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する
    	return !serviceCatName.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex - 1).serviceCatName);
	}

	/**
	 * 未契約アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getUnConCategoryRowspan() {
		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = addRequestUnConSrvIndex + 1; i < addRequestUnConSrvItems.size(); ++i) {
			if (!serviceCatName.equals(addRequestUnConSrvItems.get(i).serviceCatName)) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}

	/**
	 * 未契約アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isUnConCategory2() {
		return this.isUnConCategory();
	}

	/**
	 * 未契約アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getUnConCategory2Rowspan() {
		return this.getUnConCategoryRowspan();
	}

	/**
	 * ジョイントメールか
	 * @return
	 */
	public boolean isMailPRO() {
    	return HmConst.SERVICE_CD_PRO.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCatCd);
	}

	/**
	 * メルマガか
	 * @return
	 */
	public boolean isMailMagazine() {
    	return HmConst.SERVICE_CD_MM.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCatCd);
	}

	/**
	 * POSか
	 * @return
	 */
	public boolean isPos() {
    	return HmConst.SERVICE_CD_POS.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCd);
	}
	
	/**
	 * ENQか
	 * @return
	 */
	public boolean isENQ() {
    	return HmConst.SERVICE_CD_ENQ.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCd);
	}
	
	/**
	 * グループウェアか否か
	 *
	 * @return
	 */
	public boolean isCRM() {

    	return HmConst.SERVICE_CAT_CD_CRM.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCatCd);
	}

	/**
	 * ジョイントメール、メルマガ以外
	 * @return
	 */
	public boolean isNoOption() {
    	return !HmConst.SERVICE_CD_PRO.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCatCd)
    	 && !HmConst.SERVICE_CD_MM.equals(addRequestUnConSrvItems.get(addRequestUnConSrvIndex).serviceCatCd);
	}

	/**
	 * 確認画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="addRequestUnConSrvItems,coMailBoxSize,coMailAppCnt,coMailFolderCnt,coMgKounyuCnt,coMgAddMonthlyCnt,mgAddMonthlyPurchaseCnt")
	public Class doNext() throws Exception {

		//アプリケーションを選択していない場合はエラー
		hmma00202Logic.validateData(this.addRequestUnConSrvItems, "Eapp1022");

		//一覧画面に遷移
		return Hmma00203Page.class;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //レイアウト情報設定
        this.setInfoForLayout();

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
