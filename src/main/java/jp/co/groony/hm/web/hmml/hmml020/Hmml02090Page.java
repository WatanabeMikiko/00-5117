package jp.co.groony.hm.web.hmml.hmml020;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml000.Hmml00000Page;

/**
 * LiveMembersアプリ デジタル診察券サンプル
 * @author shirokawa
 */
public class Hmml02090Page extends Hmml00000Page {

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 診察券画像絶対URL
	 */
	@PageScope
	public String patientRegistrationCardImgUrl;
	/**
	 * 診察券バーコード画像絶対URL
	 */
	@PageScope
	public String patientRegistrationCardBarCodeImgUrl;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02090Logic hmml02090Logic;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml02090Page.class);


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	@Override
	public Class<? extends HmmlPage> initialize() {
		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	@Override
	public Class<? extends HmmlPage> prerender() {

		//診察券バーコード画像絶対URL
		this.patientRegistrationCardBarCodeImgUrl = this.hmml02090Logic.getKokyakuBarCodeImgUrl(this.companyCd, 0, clog);

		return null;
	}

	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 診察券部分の背景に診察券画像を設定
	 * @return
	 */
	public String getPatientRegistrationCardDivStyle() {
		return "background-image:url('" + this.patientRegistrationCardImgUrl + "');";
	}

	/**
	 * 診察券バーコード画像src
	 * @return
	 */
	public String getPatientRegistrationCardBarCodeImgSrc() {
		if(this.patientRegistrationCardBarCodeImgUrl != null) {
			return this.patientRegistrationCardBarCodeImgUrl;
		}else {
			return "";
		}
	}


}
