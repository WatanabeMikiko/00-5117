/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * サービスの追加・変更画面
 * @author matuda
 *
 */
public class Hmmn00106Page extends Hmmn001Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * アカウント区分
	 */
	@SubapplicationScope
	@Required
	public Integer coAppAccuntKubun;
	/**
	 * アカウント数コード
	 */
	@SubapplicationScope
	public Integer coAppAccuntCd;
	/**
	 * アカウント数入力
	 */
	@SubapplicationScope
	@NumberLength(integralMax=3, target="doOnceInsert")
	public Integer coAppAccuntInput;
	/**
	 * 選択アプリケーション
	 */
	@SubapplicationScope
	public int[] coApp;
	/**
	 * メルマガサービス購入数
	 */
	@SubapplicationScope
	public Integer coMgKounyuCnt;
	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	public String coMailBoxSize;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * アカウント数リスト
	 */
	@PageScope
	public List coAppAccuntCdItems;
	/**
	 * アプリケーションリスト
	 */
	@PageScope
	public List<FormListDto> coAppItems;
	/**
	 * メールBOXサイズリスト
	 */
	@PageScope
	public List coMailBoxSizeItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社コード（更新前）
	 */
	@PageScope
	public Integer companyCdOld;
	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	public Integer coAppAccunt;
	/**
	 * 販売促進アプリサービスリスト
	 */
	@SubapplicationScope
	public List<KounyuServiceDto> kounyuServiceItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 決裁者担当初期フラグ
	 */
	@PageScope
	public boolean firstFlg;
	/**
	 * 更新フラグ(戻る画面判断)
	 */
	@PageScope
	public boolean upDateFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00106Logic hmmn00106Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize() {
		
		//アカウント区分初期値
		if( this.coAppAccuntKubun == null )this.coAppAccuntKubun = HmConst.APP_ACCUNT_KUBN_S;
		//アカウント数リストを取得
		this.coAppAccuntCdItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_APP_ACCUNT);
		//アプリケーションリスト取得
		this.coAppItems = this.hmmn00106Logic.getServiceFormList();
		//メールBOXサイズリスト取得
		this.coMailBoxSizeItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MAIL_BOX_SIZE);
		//サービス項目取得(初期化)
		if(this.firstFlg)this.hmmn00106Logic.getService(this);
		
		this.firstFlg = false;
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		
		  //ヘッダのログイン者名表示
		  this.getHmmnHeaderPage().setTaName(this.tantouEigyouDto.getTaName());
		
		return null;
	}
	
	
	/**
	 * データ登録ボタン
	 * @return
	 */
	public Class doOnceInsert() {

		//データチェック
		this.hmmn00106Logic.validateData(this);
		//販売促進アプリサービスリスト初期化
		kounyuServiceItems = new ArrayList<KounyuServiceDto>();
		//販売促進アプリサービスリスト(顧客登録・変更画面表示用)
		this.hmmn00106Logic.setKounyuServiceItems(this.kounyuServiceItems, this.coApp);
		//アプリケーション利用アカウント数セット
		this.hmmn00106Logic.setCoAppAccunt(this);
		
		if(this.upDateFlg){
			//利用者編集画面に遷移
			return Hmmn00101Page.class;
		}else{
			//新規利用者登録画面に遷移
			return Hmmn00101Page.class;
		}
	}
	
	/**
	 * 編集前ボタン
	 * @return
	 */
	public Class doFarst(){
		
		//決裁者項目取得(初期化)
		this.hmmn00106Logic.getService(this);
		
		return null;
		
	}
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}


	
}
