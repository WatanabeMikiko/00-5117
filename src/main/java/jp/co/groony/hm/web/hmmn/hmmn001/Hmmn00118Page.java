/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ParamMastDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * Groony担当者への通知メール編集
 * @author ootsubo
 *
 */
public class Hmmn00118Page extends Hmmn001Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 件名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=3000, target="doUpdate")
	public String subject;
	/**
	 * 本文
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=3000, target="doUpdate")
	public String body;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目								 	*/
/*----------------------------------------------*/
 	/**
 	 * 件名DTO
 	 */
	@PageScope
	public ParamMastDto subjectDto;
	
	/**
 	 * 本文DTO
 	 */
	@PageScope
	public ParamMastDto bodyDto;
	 	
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
	public transient Hmmn00118Logic hmmn00118Logic;
			
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {

		return null;
	}

	/**
	 * 描画前処理
	 */
	public Class prerender() {
		
		//レイアウト情報設定
		this.setInfoForLayout();
		  
		return null;
	}
	
	/**
	 * 利用開始メール詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class doHmmn00117() {
		
		//一覧画面に遷移
		return Hmmn00117Page.class;
	}
	
	/**
	 * 利用開始メール更新トランザクション
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class doUpdate()throws Exception {

		//タイトル更新
		this.subjectDto.setParamValue(this.subject);
		this.hmmn00118Logic.doUpdate(this.subjectDto);
		// 本文更新
		this.bodyDto.setParamValue(this.body);
		this.hmmn00118Logic.doUpdate(this.bodyDto);
		
		//詳細画面に遷移
		return Hmmn00117Page.class;
		
	}
	
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
	
    
}
