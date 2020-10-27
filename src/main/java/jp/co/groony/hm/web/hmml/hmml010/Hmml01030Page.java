/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約ログイン画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * PC用会員ページ － 予約ログイン画面
 *
 * @author abe
 *
 */
public class Hmml01030Page extends Hmml010Page {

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

	/**
	 * 新規会員メールアドレス
	 */
	@PageScope
	@Required(target="doRegist")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doRegist")
	public String kyaNewMailAddress;

	/**
	 * PC/携帯 ラジオボタン
	 */
	@PageScope
	public String deviceRadio;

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
	 * 新規会員メールアドレス
	 */
	@PageScope
	public boolean kyaNewMailAddressFlag;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	public transient Hmml01030Logic hmml01030Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

    	//OMG
    	this.customizeOMGFlg = this.isCustomizeOMG();
    	//ホットヨガ
    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reserve");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		FacesContext context = FacesContext.getCurrentInstance();

		// 各画面項目のエラー判定
		int errorCnt = 0;
		// メールアドレス
		this.kyaMailAddressFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01030Form:kyaMailAddress");
		if(this.kyaMailAddressFlag)
			errorCnt++;
		// パスワード
		this.kyaPasswordFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01030Form:kyaPassword");
		if(this.kyaPasswordFlag)
			errorCnt++;
		// 新規会員メールアドレス
		this.kyaNewMailAddressFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01030Form:kyaNewMailAddress");
		if(this.kyaNewMailAddressFlag)
			errorCnt++;

		if(0 == errorCnt)
			this.hasMessages = FacesMessageUtil.hasMessages();
		else {
			// 入力項目エラーが存在する場合は非表示(エラーが発生しているはずがない)
			this.hasMessages = false;
		}

		//フィーチャーフォンでの登録は不可
		this.deviceRadio = "pc";

		return null;
	}

	/**
	 * ログイン処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doLogin() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		KokyakuLoginDto kyaDto = null;

		//ログイン処理
		try {
			kyaDto = this.hmml01030Logic.loginProc(this.sCompanyCd, this.kyaMailAddress, this.kyaPassword);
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

		this.kokyakuLoginDto.setKyaLastPurchaseDate(kyaDto.getKyaLastPurchaseDate());	// 最終購入日

		this.kokyakuLoginDto.setKyaPoint(kyaDto.getKyaPoint());		// 累計ポイント
		this.kokyakuLoginDto.setKyaMyTenpo(kyaDto.getKyaMyTenpo());		// マイ店舗（オフィスコード）

		// sessionにセット
		this.session.setAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

		this.session.setAttribute( HmConst.LOGOUT_STATUS, false );

		/* Add start n.shinki 予約可能数の修正 */
		// 予約可能数のチェック
		if (!hmml01030Logic.isReservationOK(this.kokyakuLoginDto.getCompanyCd(),this.hmmlDataDto.getOfficeCd(),this.kokyakuLoginDto.getKyaKaiinNo())) {

			Integer count = hmml01030Logic.getReservationPossibleCount();

			//予約不可能の場合、メッセージ表示
			List<Object> obj = new ArrayList<Object>();
			obj.add(count.toString());
			FacesMessageUtil.addWarnMessage("Wapp5006", obj.toArray());
			return null;
		}
		/* Add end n.shinki 予約可能数の修正 */

		return Hmml01003Page.class;
	}

	/**
	 * 会員再登録処理
	 * @return Class
	 */
	protected Class<? extends HmmlPage> doPcRetryRegist(KokyakuLoginDto kyaDto) {

		if(null == doPcRegist())
			return null;

		// 携帯版会員登録用に作成した顧客マスタデータを削除する
		this.hmml01030Logic.deleteMobileKokyakuData(kyaDto);

		return Hmml01031Page.class;
	}

	/**
	 * 会員登録処理
	 * @return Class
	 */
	protected Class<? extends HmmlPage> doPcRegist() {

		// 予約一時保存・会員登録メール送信
		this.kyaMailAddress = this.kyaNewMailAddress;

		if(true != this.hmml01030Logic.tempRegistReservation(this))
			return null;

		return Hmml01031Page.class;
	}

	/**
	 * 携帯会員再登録処理
	 * @return Class
	 */
	protected Class<? extends HmmlPage> doMobileRetryRegist(KokyakuLoginDto kyaDto) {

		// 携帯会員登録処理で作成した内容と同じメールを作成し送信する。
		if(true != this.hmml01030Logic.kaiinRetryRegist(kyaDto))
			return null;

		return Hmml01031Page.class;
	}

	/**
	 * 携帯会員登録処理
	 * @return Class
	 */
	protected Class<? extends HmmlPage> doMobileRegist() {

		// 携帯(HMMK)による会員登録を行うためのデータを作成し、メール送信する。
		if(true != this.hmml01030Logic.kaiinRegist(this.sCompanyCd, this.sOfficeCd, this.kyaNewMailAddress))
			return null;

		return Hmml01031Page.class;
	}

	/**
	 * 新規会員登録
	 * @return Class
	 */
	public Class<? extends HmmlPage> doRegist() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		// メールアドレスの重複チェック
		if(this.hmml01030Logic.isNotUniqueMailAddress(this.sCompanyCd, this.kyaNewMailAddress)) {

			KokyakuLoginDto kyaDto = this.hmml01030Logic.getByCompanyCdMailAddressOrderUpd(this.sCompanyCd, this.kyaNewMailAddress);

			if(HmConst.REG_KBN_LMPC.equals(kyaDto.getRegKbn()) && GrStr.isBlank(kyaDto.getKyaPass())) {
				// 携帯版 会員登録中
				if(this.deviceRadio.equals("pc"))
					return doPcRetryRegist(kyaDto);
				else
					return doMobileRetryRegist(kyaDto);

			} else {
				//FacesMessageUtil.addErrorMessage("Eapp5011");
				FacesMessageUtil.addErrorMessage("Eapp5032");
				return null;
			}
		}

		if(this.deviceRadio.equals("pc"))
			return doPcRegist();
		else
			return doMobileRegist();
	}

	/**
	 * 予約日時選択画面へ戻る
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01002() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if (this.customizeHotyogaFlg || this.customizeOMGFlg) {
			return Hmml01005Page.class;
		}

		return Hmml01002Page.class;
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
	public String getKyaMailAddressErrorStyle() {
		if(this.kyaMailAddressFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * パスワードのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaPasswordErrorStyle() {
		if(this.kyaPasswordFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 新規会員メールアドレスのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaNewMailAddressErrorStyle() {
		if(this.kyaNewMailAddressFlag)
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
