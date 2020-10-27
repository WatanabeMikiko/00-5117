/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メーリングリスト編集
 * @author shimajiri;2010/06/17
 *
 */
public class Hmma05502Page extends Hmma055Page{

	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/17
	 */
	@SubapplicationScope
	public String mailListName;

	/**
	 * メーリングリスト(判断用)
	 * @author shimajiri;2010/06/17
	 */
	@PageScope
	public List<HaUserMlChkDto> mailUserList;

	/**
	 * メーリングリスト説明
	 * @author shimajiri;2010/06/24
	 */
	@SubapplicationScope
	public String mlSummaryPara;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/17
	 */
	@PageScope
	public String mlName;

	/**
	 * メーリングリスト説明
	 * @author shimajiri;2010/06/17
	 */
	@PageScope
	public String mlSummary;

	/**
	 * 販促ユーザIndex
	 * @author shimajiri;2010/06/17
	 */
	public int haUserIndex;

	/**
	 * 販促ユーザリスト
	 * @author shimajiri;2010/06/17
	 */
	@PageScope
	public List<HaUserMlChkDto> haUserItems;

	/**
	 * 販促ユーザ選択用チェック
	 * @author shimajiri;2010/06/17
	 */
	@PageScope
	public boolean haUserCheck;

	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/06/17
	 */
	public String haUserName;

	/**
	 * 販促ユーザID
	 * @author shimajiri;2010/06/17
	 */
	public String haUserId;

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/06/17
	 */
	public Hmma05502Logic hmma05502Logic;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 * @author shimajiri;2010/06/17
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma055_hmma05502";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/06/17
	 * @throws Exception
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		this.mlName = this.mailListName;
		this.mlSummary = this.mlSummaryPara;
		this.mailUserList = this.haUserItems = this.hmma05502Logic.getHaUserList(this.getHansokuUserDto().getCompanyCd(),this.mlName,this.getHansokuUserDto().getHaUserMail()); 
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/06/17
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		// メーリングリスト取得
		return null;
	}

	/**
	 * 更新
	 * @author shimajiri;2010/06/17
	 * @return
	 */
	public Class doUpdate() {
		boolean mlUpFlg = this.hmma05502Logic.updMlMembers(this.mlName, this.haUserItems,this.mailUserList);
		if(!mlUpFlg){

			throw new SRuntimeException("Eapp1552");
		}
		this.hmma05502Logic.description(this.mlName, this.mlSummary);
		return Hmma05500Page.class;
	}

	/**
	 * 削除
	 * @author shimajiri;2010/06/17
	 * @return
	 */
	public Class doDelete() {

		this.hmma05502Logic.delMl(this.mlName);

		return Hmma05500Page.class;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * 戻る
	 * @author shimajiri;2010/06/17
	 * @return
	 */
	public Class doHmma05500() {

		return Hmma05500Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 行の色変え
	 * @author shimajiri;2010/06/23
	 * @return
	 */
	public String gethaUserrowStyleClass(){
		return (this.haUserIndex + 1) % 2 == 0 ? "even" : "odd";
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
