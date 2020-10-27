/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb006;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailRejectionKokyakuDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmmb.HmmbPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ解除ページ
 * @author ikemoto
 *
 */
public class Hmmb00609Page extends HmmbPage {

/*----------------------------------------------*/
/* 画面パラメータ								*/
/*----------------------------------------------*/
	/**
	 * メルマガ番号
	 */
	@SubapplicationScope
	public Integer mgNo;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	public String mgName;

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
	 * 画面ロジック
	 */
	public transient Hmmb00603Logic hmmb00603Logic;
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;
	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//パラメータチェック
		if(null == this.mgNo || null == this.kokyakuCd){
			//ブラウザ操作により画面保持情報が失われた可能性あり。
			FacesMessageUtil.addInfoMessage("Eapp1064");
			return null;
		}

		//顧客の取得
		KokyakuDto kDot = kokyakuLogic.selectById(this.companyCd, this.kokyakuCd);
		if (kDot == null) {
			FacesMessageUtil.addInfoMessage("Wapp1064");
		}

		//本登録済みかチェックする
		if(this.mailMagazineLogic.isMgHonRegist(this.companyCd, this.mgNo, kDot.getKyaMailAddress())){
    		//購読解除
    		this.mailMagazineLogic.mgRegistCancel(this.companyCd, this.mgNo, kDot.getKyaMailAddress());
		}

		//メルマガ解除顧客テーブルに登録
		MailRejectionKokyakuDto mRejkDto = this.mailMagazineLogic.getMailRejectionKokyaku(this.companyCd, this.mgNo, this.kokyakuCd);
		if (mRejkDto == null) {
			this.mailMagazineLogic.regMailRejectionKokyaku(this.companyCd,this.mgNo, this.kokyakuCd);
		}

		//購読解除メール送信
		this.mailMagazineLogic.sendRegistCancelMail(this.companyCd, this.mgNo, kDot.getKyaMailAddress());

		//メルマガ名取得
		MailMagazineDto mDto = this.mailMagazineLogic.selMailMagazineById(this.companyCd, this.mgNo);
		this.mgName = mDto.getMgName();

		//解除完了メッセージ
		//FacesMessageUtil.addInfoMessage("Iapp1062");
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

