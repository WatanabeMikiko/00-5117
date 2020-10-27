/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メーリングリスト
 * @author shimajiri;2010/06/05
 *
 */
public class Hmma05500Page extends Hmma055Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ML Index
	 * @author shimajiri;2010/06/05
	 */
	public int mlIndex;

	/**
	 * ML リスト
	 * @author shimajiri;2010/06/05
	 */
	@PageScope
	public List<MlAccountDto> mlItems;

	/**
	 * ML 名
	 * @author shimajiri;2010/06/05
	 */
	public String mlName;

	/**
	 * 概要
	 * @author shimajiri;2010/06/09
	 */
	public String mlSummary;

	/**
	 * リスト表示フラグ
	 * @author shimajiri;2010/06/16
	 */
	public boolean mlDispFlg;
	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
	/**
	 * リスト名
	 * @author shimajiri;2010/06/16
	 */
	@SubapplicationScope
	public String mailListName;

	/**
	 * メーリングリスト説明
	 * @author shimajiri;2010/06/24
	 */
	@SubapplicationScope
	public String mlSummaryPara;

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/06/05
	 */
	public Hmma05500Logic hmma05500Logic;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 * @author shimajiri;2010/06/06
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma055_hmma05500";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public Class initialize() throws Exception{
//		//たまに取れないときがあるのでセッションオブジェクトの再設定
//		this.setSessionObjects();
//
//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public Class prerender() {
//		// リスト表示フラグ
//		this.mlDispFlg = true;
//
//		//たまに取れないときがあるのでセッションオブジェクトの再設定
//		this.setSessionObjects();
//		//レイアウト情報設定
//		this.setInfoForLayout();
////		//権限設定
////		//管理者権限でMLの追加を許可するためボタンの表示・非表示をする。
////		this.setAuthority();
//		// メーリングリスト取得
//		this.mlItems = this.hmma05500Logic.getMlList(this.getHansokuUserDto().getCompanyCd(),this.getHansokuUserDto().getHaUserMail());
//		if(this.mlItems ==null || this.mlItems.size() == 0){
//			this.mlDispFlg = false;
//		}
		return null;
	}
	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * 新規作成画面
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public Class doHmma05501() {
		return Hmma05501Page.class;
	}

	/**
	 * メーリングリスト編集
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public Class doHmma05502(){
		this.mailListName = this.mlItems.get(this.mlIndex).getMlName();
		this.mlSummaryPara = this.mlItems.get(this.mlIndex).getMlSummary();
		return Hmma05502Page.class;
	}

	/**
	 * ログ一覧
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public Class doHmma05503(){
		this.mailListName = this.mlItems.get(this.mlIndex).getMlName();
		return Hmma05503Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*------onClickイベント---------*/
	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public String getHmma05502Onclick(){

		return "document.getElementById('includeChildBody:hmma05500Form:mlItems:" + this.mlIndex + ":doHmma05502').click();";
	}

	/**
	 * ログを見る
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public String getHmma05503Onclick(){

		return "document.getElementById('includeChildBody:hmma05500Form:mlItems:" + this.mlIndex + ":doHmma05503').click();";
	}
	/*----------色変え--------------*/
	/**
	 * 行の色変え
	 * @author shimajiri;2010/06/23
	 * @return
	 */
	public String getmlrowStyleClass(){
		return (this.mlIndex + 1) % 2 == 0 ? "even" : "odd";
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
