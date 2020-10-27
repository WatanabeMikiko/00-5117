package jp.co.groony.hm.web.hmml.hmml011;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * セルフ属性登録 顧客パスワード編集
 * @author shirokawa
 */
public class Hmml01108Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客 パスワード
	 */
	@PageScope
	@Required(target="doConfirm", messageId="Wapp5008")
	@Length(maximum=30, target="doConfirm", maximumMessageId="Wapp5011")
	@RegularExpression( messageId="Wapp5013",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doConfirm")
	public String kyaPass;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		this.kyaPass = this.kokyakuDto.getKyaPass();

		return null;
	}

	public Class<?> prerender() {

		if(!this.isKokyaku()){
			throw new SRuntimeException("Eapp5001");
		}

		return null;
	}

	/**
	 * 登録内容確認
	 * @return
	 */
	public Class<?> doConfirm(){

		this.kokyakuDto.setKyaPass(this.kyaPass);

		return Hmml01109Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaPass(this.kyaPass);

		return Hmml01107Page.class;
	}

}
