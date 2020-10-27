package jp.co.groony.hm.web.hmml.hmml020;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ QRコード
 * @author shirokawa
 */
public class Hmml02013Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 会社コード、オフィスコード、会員番号（パラメータ）(16進)
	 */
	@PageScope
	public String p;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * Firebase Dynamic LinksのURL
	 */
	@PageScope
	public String fdlUrl;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02013Logic hmml02013Logic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml02013Page.class);

	/**
	 * Firebase Dynamic LinksのURLの前の固定部分
	 */
	private static final String FDL_URL_FRONT = "https://livemembers.page.link/?link=";
	/**
	 * Firebase Dynamic LinksのURLの後の固定部分
	 */
	private static final String FDL_URL_BACK = "&apn=jp.co.groony.livemembers&isi=1286973217&ibi=jp.co.groony.hm.live-members&ofl=https://www.google.com/search?q%3DLiveMembers&efr=1";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		this.fdlUrl = null;

		try{
			clog.info( "[hmml02013Page]暗号パラメータ(p)：" + this.p);
			Integer[] decryptData = this.hmml02013Logic.decryptHex(this.p);
			this.companyCd = decryptData[0];
			this.officeCd = decryptData[1];
			this.kokyakuCd = decryptData[2];
			this.fdlUrl = FDL_URL_FRONT + this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + this.companyCd + "/" + this.officeCd + "/" + this.kokyakuCd + "/" + FDL_URL_BACK;
			clog.info( "[hmml02013Page]復号会社コード：" + this.companyCd + "　復号オフィスコード：" + this.officeCd + "　復号顧客コード：" + this.kokyakuCd);
		}catch(Exception e){
			clog.warn( "[hmml02013Page]復号化処理失敗　暗号パラメータ(p)：" + this.p);
			//URLのパラメータを復号化できなければエラーにする
			FacesMessageUtil.addInfoMessage("Eapp4081");
			return null;
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		return null;
	}

	/**
	 * Firebase Dynamic Linksのリンク
	 * @return
	 */
	public String getFdlLinkHref() {
		return this.fdlUrl;
	}

	/**
	 * Firebase Dynamic Linksのリンクがあるか？
	 * @return
	 */
	public boolean isFdlLink() {
		return !GrStr.isBlank(this.fdlUrl);
	}

}
