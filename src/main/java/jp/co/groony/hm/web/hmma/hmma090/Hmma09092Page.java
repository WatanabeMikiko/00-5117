/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SupplierDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;


/**
 * 仕入先詳細
 * @author shirokawa
 */
public class Hmma09092Page extends Hmma090Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;
	/**
	 * 仕入先名フリガナ
	 */
	@PageScope
	public String supplierNameKana;
	/**
	 * 電話番号
	 */
	@PageScope
	public String supplierTel;
	/**
	 * FAX番号
	 */
	@PageScope
	public String supplierFax;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String supplierMailAddress;
	/**
	 * 住所
	 */
	@PageScope
	public String supplierAddress;
	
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
	
	/**
	 * 仕入先コード
	 */
	@PageScope
	public Integer supplierCd;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09092Logic hmma09092Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09092";
	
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
		if(this.supplierCd == null)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		//仕入先取得
		this.supplierDto = this.hmma09092Logic.selectById(this.getHansokuUserDto().getCompanyCd(), this.supplierCd);
		
		//取得できないときエラー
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
	 * 仕入先編集へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="supplierDto")
	public Class doHmma09093(){
		return Hmma09093Page.class;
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
