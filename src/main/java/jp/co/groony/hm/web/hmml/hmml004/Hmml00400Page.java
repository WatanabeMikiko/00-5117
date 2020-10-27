/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * パスワード送信画面
 */
package jp.co.groony.hm.web.hmml.hmml004;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *  PC用会員ページ － パスワード送信画面
 *
 * @author abe
 *
 */
public class Hmml00400Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doSendMail")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doSendMail")
	public String kyaMailAddress;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * メールアドレス
	 */
	@PageScope
	public boolean kyaMailAddressFlag;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml00400Logic hmml00400Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("password");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		FacesContext context = FacesContext.getCurrentInstance();

		// 各画面項目のエラー判定
		// メールアドレス
		this.kyaMailAddressFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00400Form:kyaMailAddress");

		if(false == kyaMailAddressFlag)
			this.hasMessages = FacesMessageUtil.hasMessages();
		else {
			// 入力項目エラーが存在する場合は非表示(エラーが発生しているはずがない)
			this.hasMessages = false;
		}

		return null;
	}

	/**
	 * 送信する
	 * @return Class
	 */
	public Class<? extends HmmlPage> doSendMail() {

		// メール送信
		hmml00400Logic.sendMail(this.sCompanyCd, this.sOfficeCd, this.kyaMailAddress);

		return Hmml00401Page.class;
	}

	/**
	 * メールアドレスのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaMailAddressErrorStyle() {
		if(this.kyaMailAddressFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}


}
