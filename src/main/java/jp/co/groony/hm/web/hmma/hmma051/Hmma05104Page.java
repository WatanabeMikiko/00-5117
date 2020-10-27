/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma051;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ToDo 個人設定画面
 * @author ootsubo
 *
 */
public class Hmma05104Page extends Hmma051Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * dhtmlxCombo NullLabel
	 */
	private static final String DHTMLXCOMBO_NULL_LABEL = "--";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05104Logic hmma05104Logic;
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 繰越区分
	 */
	@PageScope
	@Required( target="doUpdate" )
	public String takeoverKbn;
	
	/**
	 * 繰越区分リスト
	 */
	@PageScope
	public List<FormListDto> takeoverKbnItems;
	
	/**
	 * アラート通知時間
	 */
	@PageScope
	@Required( target="doUpdate" )
	public String alertTime;
	
	/**
	 * アラート通知時間リスト
	 */
	@PageScope
	public List<FormListDto> alertTimeItems;
	
/*----------------------------------------------*/
/* 検索条件										*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面に表示する情報を取得
		this.settingDispData();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
		// 繰越区分リスト取得
		this.takeoverKbnItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_TI_TAKE_OVER_KBN );
		
		// アラート通知時間リスト取得
		this.alertTimeItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_5_MINUTE_INTERVAL );
		this.alertTimeItems.add( 0, new FormListDto( DHTMLXCOMBO_NULL_LABEL, DHTMLXCOMBO_NULL_LABEL ) );
		
		// 入力項目初期値設定
		this.takeoverKbn = this.getHansokuUserDto().getHaTodoTakeOverKbn();
		BigDecimal alertTimeDec = this.getHansokuUserDto().getHaTodoAlertTime();
		if( null != alertTimeDec ) {
			this.alertTime = alertTimeDec.toString();
			this.alertTimeItems.add( 0, new FormListDto( this.alertTime, this.alertTime ) );
		}
	}
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {
		
		this.hmma05104Logic.updateToDoSettings( this );
		
		return Hmma05100Page.class;
	}
	
/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ToDo Top画面へ遷移
	 * @return
	 */
	public Class doHmma05100() {
		
		return Hmma05100Page.class;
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
