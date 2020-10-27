/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * ログイン画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.framework.container.S2Container;
import org.seasar.framework.convention.NamingConvention;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *  PC用会員ページ － ログイン画面
 *
 * @author abe
 *
 */
public class Hmml01090Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	@Required(target="doLogin")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doLogin")
	public String kyaMailAddress;

	/**
	 * パスワード
	 */
	@PageScope
	@Required(target="doLogin")
	public String kyaPassword;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 遷移元パス (戻り先画面)
	 */
	@PageScope
	public String pagePath;
	/**
	 * 遷移元 Class (戻り先画面)
	 */
	@PageScope
	public Class<?> previousPageClass;
	/**
	 * 遷移先 Class (ログイン後の遷移先)
	 */
	@PageScope
	public Class<?> nextPageClass;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * メールアドレス
	 */
	@PageScope
	public boolean kyaMailAddressFlag;

	/**
	 * パスワード
	 */
	@PageScope
	public boolean kyaPasswordFlag;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * TOPログインフラグ
	 */
	@PageScope
	public boolean topLoginFlg;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	public transient S2Container container;
	public transient NamingConvention namingConvention;

	/**
	 * 画面ロジック
	 */
	public transient Hmml01090Logic hmml01090Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("members");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		this.pagePath = namingConvention.fromPageClassToPath(Hmml01090Page.class);

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

        //TOPログインフラグ
        this.topLoginFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01090Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.topLoginFlg = reservationTextManagementDto.isTopLoginFlg();
		}


		if(null != this.previousViewId) {
			// 遷移元画面 (戻り先画面) 取得
			if(true != this.pagePath.equals(this.previousViewId)) {
				String pageName =  namingConvention.fromPathToPageName(this.previousViewId);
				this.previousPageClass = (Class<?>)namingConvention.fromComponentNameToClass(pageName);
			} else {
				// 遷移元が存在しない場合はトップページとする
				this.previousPageClass = Hmml01000Page.class;
			}
			if(0 < this.previousViewId.indexOf("hmml01030")) {
				// 遷移元が「予約 ログイン画面」の場合 ログイン後は「予約登録確認画面」へ遷移
				this.nextPageClass = Hmml01003Page.class;
			} else if((0 < this.previousViewId.indexOf("hmml00230")) || (0 < this.previousViewId.indexOf("hmml00401"))) {
				// 遷移元が「ログアウト画面」「パスワード送信画面」の場合は トップページ へ
				this.nextPageClass = Hmml01000Page.class;
				this.previousPageClass = Hmml01000Page.class;
			} else {
				// 次画面は遷移元
				this.nextPageClass = this.previousPageClass;
			}
		} else {
			// 遷移元が無い場合はトップページへ
			this.previousPageClass = Hmml01000Page.class;
			this.nextPageClass = Hmml01000Page.class;
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		if(this.multipleTabWindowErrorFlag) {
			FacesMessageUtil.addWarnMessage("Wapp5020");
			this.multipleTabWindowErrorFlag = false;
		}

		FacesContext context = FacesContext.getCurrentInstance();

		// 各画面項目のエラー判定
		// メールアドレス
		this.kyaMailAddressFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01090Form:kyaMailAddress");
		// パスワード
		this.kyaPasswordFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01090Form:kyaPassword");

		if(false == this.kyaMailAddressFlag && false == this.kyaPasswordFlag)
			this.hasMessages = FacesMessageUtil.hasMessages();
		else {
			// 入力項目エラーが存在する場合は非表示(エラーが発生しているはずがない)
			this.hasMessages = false;
		}

		return null;
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<?> doPrevious() {
		return this.previousPageClass;
	}

	/**
	 * ログイン処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<?> doLogin() throws IOException {

		KokyakuLoginDto kyaDto = null;

		//ログイン処理
		try {
			kyaDto = this.hmml01090Logic.loginProc(this.sCompanyCd, this.kyaMailAddress, this.kyaPassword);
		} catch(SRuntimeException e) {
			FacesMessageUtil.addInfoMessage(e.getMessageCode());
			return null;
		}

		// 顧客ログイン情報をセッションスコープのメンバに設定
		this.kokyakuLoginDto.setKokyakuCd(kyaDto.getKokyakuCd());		// 顧客コード
		this.kokyakuLoginDto.setCompanyCd(kyaDto.getCompanyCd());		// 会社コード
		this.kokyakuLoginDto.setKyaName(kyaDto.getKyaName());			// 顧客名
		this.kokyakuLoginDto.setKyaFurigana(kyaDto.getKyaFurigana());	// フリガナ
		this.kokyakuLoginDto.setKyaMailAddress(kyaDto.getKyaMailAddress());	// メールアドレス
		this.kokyakuLoginDto.setKyaKaiinNo(kyaDto.getKyaKaiinNo());		// 会員番号
		this.kokyakuLoginDto.setKyaPublicKaiinNo(kyaDto.getKyaPublicKaiinNo());//公開会員番号

		this.kokyakuLoginDto.setKyaLastPurchaseDate(kyaDto.getKyaLastPurchaseDate());	// 最終購入日

		this.kokyakuLoginDto.setKyaPoint(kyaDto.getKyaPoint());		// 累計ポイント
		this.kokyakuLoginDto.setKyaMyTenpo(kyaDto.getKyaMyTenpo());		// マイ店舗（オフィスコード）

		// sessionにセット
		this.session.setAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

		this.session.setAttribute( HmConst.LOGOUT_STATUS, false );
		this.logoutStatus = false;

		//会員ランクならログイン後は来店履歴へ遷移
		if (customizeMemberRankFlg) {

			response.sendRedirect("../../hmml/hmml008/hmml00800.html" + this.getUrlParam());
			this.facesContext.responseComplete();

			return null;

		} else {

			return this.nextPageClass;
		}

	}


	/**
	 * パスワードをお忘れの方 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoPasswdHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml004/hmml00400.html" + this.getUrlParam();
	}

	/**
	 * メールアドレスのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaMailAddressErrorStyle() {
		if(this.kyaMailAddressFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * パスワードのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaPasswordErrorStyle() {
		if(this.kyaPasswordFlag)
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

	/**
	 * ログインが必要
	 * @return
	 */
	public boolean isRequiredLogin() {

		return this.customizeMemberRankFlg || this.topLoginFlg;
	}
}
