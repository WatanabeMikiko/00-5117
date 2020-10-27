/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;


import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ParamMastDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 新規契約時送信メール詳細
 * @author matuda
 *
 */
public class Hmmn00111Page extends Hmmn001Page {
	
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
		this.subjectDto = this.hmCommonLogic.getParam( HmConst.KEIYAKU_NEW_MAIL_SUBJECT );
		this.subject = this.subjectDto.getParamValue();
		// 本文取得
		this.bodyDto = this.hmCommonLogic.getParam( HmConst.KEIYAKU_NEW_MAIL_BODY );
		this.body = this.bodyDto.getParamValue();
		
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

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmmn00112() {

		//変更画面に遷移
		return Hmmn00112Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}

}
