/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メーリングリスト新規作成
 * @author shimajiri;2010/06/09
 *
 */
public class Hmma05501Page extends Hmma055Page{

	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/09
	 */
	@PageScope
	@Required(target="doRegister")
	public String mlName;

	/**
	 * 概要
	 * @author shimajiri;2010/06/09
	 */
	@PageScope
	public String mlSummary;

	/**
	 * メーリングリストパスワード
	 * @author shimajiri;2010/06/09
	 */
	@PageScope
	@Required(target="doRegister")
	public String mlPass;

	/**
	 * 販促ユーザIndex
	 * @author shimajiri;2010/06/09
	 */
	public int haUserIndex;

	/**
	 * 販促ユーザリスト
	 * @author shimajiri;2010/06/09
	 */
	@PageScope
	public List<HaUserMlChkDto> haUserItems;

	/**
	 * リストに登録するユーザチェック
	 * @author shimajiri;2010/06/09
	 */
	public boolean haUserCheck;

	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/06/09
	 */
	public String haUserName;

	/**
	 * 販促ユーザID
	 * @author shimajiri;2010/06/09
	 */
	public String haUserId;

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/06/09
	 */
	public Hmma05501Logic hmma05501Logic;
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 * @author shimajiri;2010/06/09
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma055_hmma05501";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/06/09
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// ML名
		this.mlName = null;
		// ML概要
		this.mlSummary = null;
		// MLパスワード
		this.mlPass = null;
		// 販促ユーザリスト
		this.haUserItems = this.hmma05501Logic.getHaUserList(this.getHansokuUserDto().getCompanyCd(),this.getHansokuUserDto().getHaUserMail());
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/06/09
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		return null;
	}

	/**
	 * 登録
	 * @author shimajiri;2010/06/09
	 * @return
	 */
	public Class doRegister() {
		boolean mlFlg = false;
		// 半角小文字英数判定
		if (this.mlName !=null && !this.mlName.matches("[0-9a-z]+")) {
			 throw new SRuntimeException("Eapp1554");
		 }

		// 新規ML登録
		mlFlg = this.hmma05501Logic.newMlList(this.mlName,this.mlPass,this.hansokuUserDto.getCompanyCd());
		// 作成したMLにメンバー登録
		if(mlFlg){
			boolean memFlg = this.hmma05501Logic.addMlMembers(this.mlName ,this.haUserItems);
			if(!memFlg){
				//メッセージ表示
				throw new SRuntimeException( "Eapp1552" );
			}
			this.hmma05501Logic.description(this.mlName, this.mlSummary);
		}else{
			//メッセージ表示
			throw new SRuntimeException( "Eapp1551" );
		}
		return Hmma05500Page.class;
	}

	/**
	 * MLTopに戻る
	 * @author shimajiri;2010/06/14
	 * @return
	 */
	public Class doHmma05500(){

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
