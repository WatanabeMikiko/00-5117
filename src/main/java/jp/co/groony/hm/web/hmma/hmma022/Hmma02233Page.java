/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アフターフォロー分析
 * 本文作成方法の入力
 * 
 * @author kakuta
 */
public class Hmma02233Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

	/**
	 * ボタン表示
	 */
	@SubapplicationScope
	public String newTextBtnName;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02233Logic hmma02233Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02233";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//書式の設定
		if (GrStr.isBlank(this.afmTextMethod)) {
			this.afmTextMethod = HmConst.AFM_TEXT_METHOD_NEW;
		}
		return null;
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		// ボタン表示名称
		if(GrStr.isBlank( this.afmText )){
			this.newTextBtnName = "新しく本文を入力する";
		}else{
			this.newTextBtnName = "作成した文書を編集する";
		}

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
		this.hmma02233Flg = true;
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	@Override
	public String getstep3to4ImgSrc() {
		
		if (this.hmma02238Flg) {
			return "../../../img/hmma/step/step_on_end.gif";
		} else {
			return "../../../img/hmma/step/step_on_off_.gif";
		}
	}
}
