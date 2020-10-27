package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 契約書有効無効設定
 * @author shirokawa
 */
public class Hmma090J2Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 契約書機能有効フラグ
	 */
	@PageScope
	public boolean contractEnableFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090J2";

	/**
	 * 画面ロジック
	 */
	public transient Hmma090J2Logic hmma090J2Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090J2Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.contractEnableFlg = this.hmma090J2Logic.isContractEnableFlg(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}

	/**
	 * 設定反映ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> doUpdate() throws IOException{

		this.hmma090J2Logic.updateContractEnableFlg(this.getHansokuUserDto().getCompanyCd(), this.contractEnableFlg, this.getHansokuUserDto().getHaUserId());

		FacesMessageUtil.addInfoMessage("Iapp1976");
		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}
