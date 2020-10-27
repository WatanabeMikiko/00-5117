/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * クーポン測定メニュー
 * @author shirokawa
 *
 */
public class Hmma02212Page extends Hmma022Page {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma022_hmma02212";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(target="doHmma02200,doHmma02213,doHmma02214,doHmma02215,doHmma02216")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doHmma02200,doHmma02213,doHmma02214,doHmma02215,doHmma02216")
	public Timestamp analyzeSta;
	
	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(target="doHmma02200,doHmma02213,doHmma02214,doHmma02215,doHmma02216")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doHmma02200,doHmma02213,doHmma02214,doHmma02215,doHmma02216")
	public Timestamp analyzeEnd;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面権限のチェック
		this.checkAuthority();
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		return null;
	}
	
	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {
		
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doHmma02200() {
		
		return Hmma02200Page.class;
	}
	/**
	 * クーポン別利用率 ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doHmma02213() {
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		return Hmma02213Page.class;
	}
	/**
	 * クーポン別客単価 ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doHmma02214() {
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		return Hmma02214Page.class;
	}
	/**
	 * クーポン別利用時間帯 ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doHmma02215() {
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		return Hmma02215Page.class;
	}
	/**
	 * クーポン別返信期間 ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doHmma02216() {
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		return Hmma02216Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
