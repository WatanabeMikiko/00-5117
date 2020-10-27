/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;


import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ParamMastDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * Groony担当者への通知メール詳細
 * @author ootsubo
 *
 */
public class Hmmn00117Page extends Hmmn001Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subject;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String body;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 件名DTO
	 */
	@SubapplicationScope
	public ParamMastDto subjectDto;
	
	/**
 	 * 本文DTO
 	 */
	@SubapplicationScope
	public ParamMastDto bodyDto;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/				
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {
		
		// 件名取得
		this.subjectDto = this.hmCommonLogic.getParam( HmConst.KEIYAKU_GROONY_MAIL_SUBJECT );
		if( null != this.subjectDto ) {
			this.subject = this.subjectDto.getParamValue();
		}
		// 本文取得
		this.bodyDto = this.hmCommonLogic.getParam( HmConst.KEIYAKU_GROONY_MAIL_BODY );
		if( null != this.bodyDto ) {
			this.body = this.bodyDto.getParamValue();
		}
		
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
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmmn00118() {

		//変更画面に遷移
		return Hmmn00118Page.class;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}

}
