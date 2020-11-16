package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.web.hmme.HmmePage;

/**
 * ECサイト － ベリトランス決済中画面
 *
 *  @author sano
 *
 */
public class Hmme00119Page extends HmmePage {


	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * payment_key
	 */
	@SubapplicationScope
	public String paymentKey;

	/**
	 * ベリトランス pop.js読み込みタグ文字列
	 */
	@SubapplicationScope
	public String veritransScriptTag;

	/**
	 * 決済オプション：決済成功時リダイレクト先URL
	 */
	@PageScope
	public String successUrl;

	/**
	 * 決済オプション：決済失敗時リダイレクト先URL
	 */
	@PageScope
	public String failureUrl;

	/**
	 * 決済オプション：決済未完了時リダイレクト先URL
	 */
	@PageScope
	public String incompleteUrl;

	/**
	 * 決済オプション：決済画面言語指定
	 */
	@PageScope
	public String paymentLanguage;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00119Logic hmme00119Logic;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00119Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "決済処理中│" + officeName;

    	//画像の取得
    	hmme00119Logic.setEcProperty(this);

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<? extends HmmePage> prerender() {

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

		// 決済オプション設定
		String hmmlRoute = "";
		try {
			hmmlRoute = this.hmCommonLogic.getViewUrl();
		} catch(IOException e) {
			// 取れない場合は
		}
		successUrl = hmmlRoute + "hmme/hmme001/hmme00110.html?eCompanyCd=" + eCompanyCd.toString() + "&eOfficeCd=" + eOfficeCd.toString();
		failureUrl = hmmlRoute + "hmme/hmme001/hmme00109.html?eCompanyCd=" + eCompanyCd.toString() + "&eOfficeCd=" + eOfficeCd.toString();
		incompleteUrl = failureUrl;
		paymentLanguage = "ja";

		return null;
	}

}
