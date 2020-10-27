/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SupplierDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 仕入先編集
 * @author shirokawa
 */
public class Hmma09093Page extends Hmma090Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Eapp1917",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doUpdate")
	public String supplierName;
	/**
	 * 仕入先名フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doUpdate")
	public String supplierNameKana;
	/**
	 * 電話番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String supplierTel;
	/**
	 * FAX番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String supplierFax;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	public String supplierMailAddress;
	/**
	 * 住所
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doUpdate")
	public String supplierAddress;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先
	 */
	@SubapplicationScope
	public SupplierDto supplierDto;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09093Logic hmma09093Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09093";
	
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
		
		//画面入力パラメータチェック
		if(this.supplierDto == null)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		//仕入先名
		this.supplierName = this.supplierDto.getSupplierName();
		//仕入先名フリガナ
		this.supplierNameKana = this.supplierDto.getSupplierNameKana();
		//電話番号
		this.supplierTel = this.supplierDto.getSupplierTel();
		//FAX番号
		this.supplierFax = this.supplierDto.getSupplierFax();
		//メールアドレス
		this.supplierMailAddress = this.supplierDto.getSupplierMailAddress();
		//住所
		this.supplierAddress = this.supplierDto.getSupplierAddress();
		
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
	 * 仕入先アップデート
	 * @return
	 */
	public Class doUpdate(){
		
		//仕入先名
		this.supplierDto.setSupplierName(this.supplierName);
		//仕入先名
		this.supplierDto.setSupplierNameKana(this.supplierNameKana);
		//電話番号
		this.supplierDto.setSupplierTel(this.supplierTel);
		//FAX番号
		this.supplierDto.setSupplierFax(this.supplierFax);
		//メールアドレス
		this.supplierDto.setSupplierMailAddress(this.supplierMailAddress);
		//住所
		this.supplierDto.setSupplierAddress(this.supplierAddress);
		
		//更新ユーザ
		this.supplierDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
		
		//更新
		this.hmma09093Logic.update(this.supplierDto);
		
		//仕入先一覧に戻る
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
