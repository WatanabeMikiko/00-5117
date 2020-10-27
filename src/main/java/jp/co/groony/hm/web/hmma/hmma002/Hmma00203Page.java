/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アプリケーションの追加確認
 * @author h.ikemoto
 *
 */
public class Hmma00203Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	public String coMailBoxSize;
	
	/**
	 * メールアプリケーション数(アカウント数)
	 */
	@SubapplicationScope
	public String coMailAppCnt;
	
	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	public String coMailFolderCnt;
	
	/**
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	public Integer coMgKounyuCnt;
	
	/**
	 * メルマガ配信数追加購入の1購入あたりの追加配信数
	 */
	@SubapplicationScope
	public Integer mgAddaPurchaseCnt;
	
	/**
	 * メルマガ契約時に与えられる初期配信可能件数
	 */
	@SubapplicationScope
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
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 追加するアプリケーションインデックス
	 */
	@PageScope
	public int addRequestSrvIndex;

	/**
	 * 追加するアプリケーションリスト
	 */
	@PageScope
	public List<RequestServiceDto> addRequestSrvItems;
	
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
	 * メールBOXサイズ
	 */
	@PageScope
	public String coMailBoxSizeStr;
	
	/**
	 * メールアプリケーション数(アカウント数)
	 */
	@PageScope
	public String coMailAppCntStr;
	
	/**
	 * メールフォルダ数
	 */
	@PageScope
	public String coMailFolderCntStr;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 未契約アプリケーションリスト
	 */
	@SubapplicationScope
	public List<RequestServiceDto> addRequestUnConSrvItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 送信完了フラグ
	 */
	@PageScope
	public boolean sendFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmma00203Logic hmma00203Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//追加アプリケーション
		this.addRequestSrvItems = hmma00203Logic.getRequestService(this.addRequestUnConSrvItems);
			
    	//メールBOXサイズ
    	this.coMailBoxSizeStr = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_BOX_SIZE, this.coMailBoxSize);
    	//メールアプリケーション数(アカウント数)
    	this.coMailAppCntStr = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_APP_CNT, this.coMailAppCnt);
    	//メールフォルダ数
    	this.coMailFolderCntStr = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_FOLDER_CNT, this.coMailFolderCnt);
    	
		//メルマガ配信数追加購入の1購入あたりの追加配信数
		this.mgAddaPurchaseCnt = this.hmCommonLogic.getIntegerParam(null, null, "mg.adda.purchase.cnt");
		//メルマガ契約時に与えられる初期配信可能件数
		this.mgInitPurchaseCnt = this.hmCommonLogic.getIntegerParam(null, null, "mg.init.purchase.cnt");
		
		//画面で送信完了を判断するためのフラグ
		this.sendFlg = false;
		
    	return null;
	}
	
	/**
	 * 追加アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isCategory() {
    	//最初の行なら<td>を表示する 
    	if (addRequestSrvIndex == 0) {
    		return true;
    	}
    	//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する    
    	return !serviceCatName.equals(addRequestSrvItems.get(addRequestSrvIndex - 1).serviceCatName);
	}
	
	/**
	 * 追加アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getCategoryRowspan() {
		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = addRequestSrvIndex + 1; i < addRequestSrvItems.size(); ++i) {
			if (!serviceCatName.equals(addRequestSrvItems.get(i).serviceCatName)) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}
	
	/**
	 * 追加アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isCategory2() {
    	return this.isCategory();
	}
	
	/**
	 * 追加アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getCategory2Rowspan() {
		return this.getCategoryRowspan();
	}
	
	/**
	 * ジョイントメールか
	 * @return
	 */
	public boolean isMailPRO() {
    	return HmConst.SERVICE_CD_PRO.equals(addRequestSrvItems.get(addRequestSrvIndex).serviceCatCd);
	}
	
	/**
	 * メルマガか
	 * @return
	 */
	public boolean isMailMagazine() {
    	return HmConst.SERVICE_CD_MM.equals(addRequestSrvItems.get(addRequestSrvIndex).serviceCatCd);
	}
	
	/**
	 * ジョイントメール、メルマガ以外
	 * @return
	 */
	public boolean isNoOption() {
    	return !HmConst.SERVICE_CD_PRO.equals(addRequestSrvItems.get(addRequestSrvIndex).serviceCatCd)
    	 && !HmConst.SERVICE_CD_MM.equals(addRequestSrvItems.get(addRequestSrvIndex).serviceCatCd);
	}
	
	/**
	 * メルマガ配信件数追加あり
	 * @return
	 */
	public boolean isAddPurchaseCnt() {
		if (this.coMgKounyuCnt != null && this.coMgKounyuCnt > 0) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * 送信する
	 * @return
	 */
	public Class doSend() throws IOException {
		
		//メールの送信
		this.hmma00203Logic.mailSend(this.addRequestSrvItems, this.getHansokuUserDto(), "hmma00203", HmConst.MAIL_PRO_ADD_REQUIRE_APP_NO, 
				this.coMailBoxSizeStr, this.coMailAppCntStr, this.coMailFolderCntStr, this.mgAddMonthlyPurchaseCnt, this.mgInitPurchaseCnt, this.coMgAddMonthlyCnt);
		
		FacesMessageUtil.addInfoMessage("Iapp1022");
		
		//画面で送信完了を判断するためのフラグ
		this.sendFlg = true;
		
		return null;
	}
	
	/**
	 * 前画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="addRequestUnConSrvItems,coMailBoxSize,coMailAppCnt,coMailFolderCnt,coMgKounyuCnt,mgAddaPurchaseCnt,mgInitPurchaseCnt,coMgAddMonthlyCnt,mgAddMonthlyPurchaseCnt")
	public Class doHmma00202() {
		//前画面に遷移
		return Hmma00202Page.class;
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
