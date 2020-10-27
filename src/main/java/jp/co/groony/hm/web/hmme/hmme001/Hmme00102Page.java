package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ECサイト － 会員登録情報画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00102Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 顧客　姓
	 */
	@PageScope
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * 社名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 都道府県
	 */
	@PageScope
	public String kyaAddName;

	/**
	 * 住所1
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3
	 */
	@PageScope
	public String kyaAddress3;

	/**
	 * 郵便番号1
	 */
	@PageScope
	public String kyaPostNo1;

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
	public transient Hmme00102Logic hmme00102Logic;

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

    	//顧客メールアドレス
    	kyaMailAddress = ecKokyakuLoginDto.getKyaMailAddress();
    	//顧客　姓
    	kyaNameSei = ecKokyakuLoginDto.getKyaNameSei();
    	//顧客　名
    	kyaNameMei = ecKokyakuLoginDto.getKyaNameMei();
    	//社名
    	kyaName = ecKokyakuLoginDto.getKyaName();
    	//顧客フリガナ
    	kyaFurigana = ecKokyakuLoginDto.getKyaFurigana();
    	//電話番号1
    	kyaTel1 = ecKokyakuLoginDto.getKyaTel1();
    	//携帯電話番号
    	kyaMTel1 = ecKokyakuLoginDto.getKyaMTel1();
    	//都道府県
    	kyaAddName = hmme00102Logic.getAddName(ecKokyakuLoginDto.getKyaAddCd());
    	//住所1
    	kyaAddress1 = ecKokyakuLoginDto.getKyaAddress1();
    	//住所2
    	kyaAddress2 = ecKokyakuLoginDto.getKyaAddress2();
    	//住所3
    	kyaAddress3 = ecKokyakuLoginDto.getKyaAddress3();
    	//郵便番号1
    	kyaPostNo1 = ecKokyakuLoginDto.getKyaPostNo1();

		officeName = hmme00102Logic.getOfficeName(eOfficeCd);

    	//画像の取得
    	hmme00102Logic.setEcProperty(this);

    	//タイトル
    	titleValue = "マイページ│" + officeName;

		return null;
	}



	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException {

    	//カテゴリリスト
    	goodsGroupDtoItems = hmme00102Logic.getGoodsGroupDtoList(this);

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
	 * 編集ボタン処理
	 * @return
	 */
	public Class doHmme00103() {

		return Hmme00103Page.class;
	}

	/**
	 * ユーザが個人か否か
	 * @return
	 */
	public boolean isPersonal() {

		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 郵便番号の有無
	 * @return
	 */
	public boolean isNullPostNo() {
		return GrStr.isBlank(kyaPostNo1);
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

