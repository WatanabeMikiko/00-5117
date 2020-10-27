/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 仕入先追加
 * @author shirokawa
 */
public class Hmma09091Page extends Hmma090Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Eapp1917",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doInsert")
	public String supplierName;
	/**
	 * 仕入先名フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doInsert")
	public String supplierNameKana;
	/**
	 * 電話番号
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String supplierTel;
	/**
	 * FAX番号
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String supplierFax;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doInsert")
	public String supplierMailAddress;
	/**
	 * 住所
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doInsert")
	public String supplierAddress;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09091Logic hmma09091Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09091";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		return null;
	}
	
	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	/**
	 * 仕入先インサート
	 * @return
	 */
	public Class doInsert(){
		
		this.hmma09091Logic.insert(this.getHansokuUserDto(),this.supplierName,this.supplierNameKana,this.supplierTel,this.supplierFax,this.supplierMailAddress,this.supplierAddress);
		
		return Hmma09090Page.class;
	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
}
