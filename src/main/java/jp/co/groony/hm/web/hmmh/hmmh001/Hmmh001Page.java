/**
 * 
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.lang.reflect.Field;
import java.util.List;

import jp.co.groony.hm.dto.OrderFormDto;
import jp.co.groony.hm.web.hmmh.HmmhPage;
import jp.co.groony.hm.web.hmmh.logic.OrderFormLogic;

import org.seasar.teeda.core.context.servlet.ServletFacesContextImpl;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ページクラスの機能階層スーパークラス
 * [注文入力機能]
 * 
 * @author kakuta
 */
public abstract class Hmmh001Page extends HmmhPage{	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数										*/
/*----------------------------------------------*/	
	
	/**
	 * 注文
	 */
	@SubapplicationScope
	public Integer page;
	
	/**
	 * 注文
	 */
	@SubapplicationScope
	public OrderFormDto orderFormDto;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 注文共通ロジック
	 */
	public OrderFormLogic orderFormLogic;
	
	/**
	 * 各画面でエラー発生後にログイン画面に自動遷移する際、
	 * エラーの内容に関わらず、メッセージ文言を統一して出力する。
	 */
	protected void clearMessages() {

		try {

			ServletFacesContextImpl context = (ServletFacesContextImpl)this.facesContext;

			Field f = context.getClass().getDeclaredField( "messages" );
			f.setAccessible( true );
			List messages = (List)f.get( context );
			messages.clear();

			Field declaredField = context.getClass().getDeclaredField( "messageClientIds" );
			declaredField.setAccessible( true );
			List messageClientIds = (List)declaredField.get( context );
			messageClientIds.clear();
		} catch( Exception e ) {
			
		}
	}
	
	
}
