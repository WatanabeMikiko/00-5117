package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ECサイト － プライバシーポリシー
 *
 *  @author ikemoto
 *
 */
public class Hmme00113Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * プライバシーポリシー
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpPrivacyPolicy;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00113Logic hmme00113Logic;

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

		officeName = hmme00113Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "プライバシーポリシー│" + officeName;

    	//プライバシーポリシーの取得
    	hmme00113Logic.setPagePrivacyPolicy(this, eCompanyCd, eOfficeCd);

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException {

    	//カテゴリリスト
    	goodsGroupDtoItems = hmme00113Logic.getGoodsGroupDtoList(this);

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * プライバシーポリシーの有無
	 * @return
	 */
	public boolean isRegEcpPrivacyPolicy(){

		if (GrStr.isBlank(ecpPrivacyPolicy)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return HMME_LAYOUT_1_HTML;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}

	}
}

