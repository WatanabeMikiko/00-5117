/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb006;


import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmmb.HmmbPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 購読フォーム管理－メルマガ購読認証（モバイル用）　ページ
 * @author T.Anzawa
 *
 */
public class Hmmb00605Page extends HmmbPage{

/*----------------------------------------------*/
/* 画面パラメータ								*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * ランダムキー
	 */
	@PageScope
	public String mkkRandomKey;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 登録メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * メルマガ名
	 */
	@PageScope
	public String mgName;
	/**
	 * メルマガサイトURL(モバイル)
	 */
	@PageScope
	public String mgMbwebUrl;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 完了フラグ
	 */
	@PageScope
	public boolean commitedflg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//ランダムキーからメルマガ情報取得
		MailMagazineDto mgDto = this.mailMagazineLogic.getMgFromRandomKey(this.companyCd, this.mkkRandomKey);
		if(null == mgDto || true == mgDto.isMgDelflg()){
			FacesMessageUtil.addInfoMessage("Wapp1061");
			return null;
		}

		//メールマガジン名
		this.mgName = mgDto.getMgName();

		//メルマガサイトURLの設定
		if(null != mgDto.getMgMbwebUrl()){
			this.mgMbwebUrl = mgDto.getMgMbwebUrl();
		}else{
			this.mgMbwebUrl = "なし";
		}

		//本登録処理
		this.kyaMailAddress = this.mailMagazineLogic.mgHonRegist(this.companyCd, this.mkkRandomKey);

		//購読登録完了メッセージ
		//FacesMessageUtil.addInfoMessage("Iapp1063");
		//docomoでメッセージが表示できないためhtmlにメッセージを記述
		this.commitedflg = true;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {


		return null;
	}


}
