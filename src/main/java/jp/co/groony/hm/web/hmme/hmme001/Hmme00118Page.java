/**
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmme.HmmePage;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * PC用会員ページ － ユーザ登録完了画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00118Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;

	/**
	 * パスワード
	 */
	@SubapplicationScope
	public String kyaPass;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00118Logic hmme00118Logic;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00118Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "新規会員登録完了│" + officeName;

    	//画像の取得
    	hmme00118Logic.setEcProperty(this);

		return null;
	}


	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * ショッピングページへ遷移
	 * @return
	 * @throws IOException
	 */
	public Class<? extends HmmePage> doHmme00101() throws IOException {

		if (!this.previewLayoutFlg) {

    		KokyakuLoginDto kyaDto = null;

    		//ユーザ確認
    		try {
    			kyaDto = this.hmme00118Logic.loginProc(this.eCompanyCd, this.kyaMailAddress, this.kyaPass);
    			ecpNotRegularCustomer = this.hmme00118Logic.isEcpNotRegularCustomer(eCompanyCd, eOfficeCd);
    			session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER, ecpNotRegularCustomer);
    		} catch(SRuntimeException e) {
    			FacesMessageUtil.addInfoMessage(e.getMessageCode());
    			return null;
    		}

        	//ログイン処理
        	this.userLogin(kyaDto);
		}

		//トップへ
		return Hmme00101Page.class;
	}

}

