/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk005;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * モバイル－ご意見ご要望送信確認　ページ
 * 
 * 
 * @author fukuie
 *
 */
public class Hmmk00500Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	@Length(maximum=18000)
	@Required(target="doHmmk00501")
	public String smgText;
	
	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * 表示フラグ（エラー時送信フォームを表示させないようにするため）
	 */
	public boolean dispFlag;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00500Logic hmmk00500Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	

	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {
		
		this.dispFlag = true;
		
		//顧客のメールアドレスの設定が無い場合エラー
		if(GrStr.isBlank(this.kokyakuLoginDto.getKyaMailAddress())) {
			this.dispFlag = false;
			//エラーメッセージ
			throw new SRuntimeException("Eapp1141");
		}
		
		//顧客の名前の設定が無い場合エラー
		if(GrStr.isBlank(this.kokyakuLoginDto.getKyaName())) {
			this.dispFlag = false;
			//エラーメッセージ
			throw new SRuntimeException("Eapp1142");
		}
		
		//パラメータマスタに送信先メールアドレスの設定が無い場合エラー
		if(GrStr.isBlank(this.hmCommonLogic.getStrParam(null, null, "hmmk00501.mail.address"))) {
			this.dispFlag = false;
			//エラーメッセージ
			throw new SRuntimeException("Eapp1143");
		}
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.addUrlParam();

		return null;
	}
	
	/**
	 * メール送信確認画面
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="smgText")
	public Class doHmmk00501(){
		return Hmmk00501Page.class;
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMK_LAYOUT_HTML;
	}
	
}
