/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * ニュースレター追加画面（本文の作成方法）
 * @author shirokawa
 *
 */
public class Hmma02604Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
	/**
	 * 配信日リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02602Flg;
	/**
	 * 送信元リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02603Flg;
	/**
	 * 本文リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02604Flg;
	/**
	 * 確認リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02608Flg;
	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String nlTextMethod;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String nlTitle;
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String nlText;
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String nlSign;
	/**
	 * 配信日時-区分
	 */
	@SubapplicationScope
	public String nlSendKbn;
	/**
	 * 配信日時-日
	 */
	@SubapplicationScope
	public String nlSendDay;
	/**
	 * 配信日時-時
	 */
	@SubapplicationScope
	public String nlSendHour;
	/**
	 * 配信日時-分
	 */
	@SubapplicationScope
	public String nlSendMin;
	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String nlFromMadd;
	/**
	 * 送信者名
	 */
	@SubapplicationScope
	public String nlFromName;
	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String nlTextFormat;
	/**
	 * 一時本文内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nlTextText;
	/**
	 * 一時本文内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nlTextHtml;
	/**
	 * 一時署名内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nlSignText;
	/**
	 * 一時署名内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nlSignHtml;
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nlTempDir;
	/**
	 * メール画像名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileHtmlImgNameItems;
	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg;
	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlgOffsetTop;
	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;
	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;
	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;
	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;
	
	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	public String schTenpoGroup;	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
	/**
	 * ボタン表示
	 * @author shimajiri:2011/03/10
	 */
	@SubapplicationScope
	public String newTextBtnName;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * ステップの確認画面用のフラグを持っていないため設定
	 */
	@SubapplicationScope
	public boolean blnStep4Flg;	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02604";
	
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES = 
		"rfgCd,hmma02602Flg,hmma02603Flg,hmma02604Flg,hmma02608Flg," +
		"nlTextMethod,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat," +
		"nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir," +
		"attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl," +
		"attachFileNameItems,attachFileNameHt,attachIdx," +
		"schTenpoGroup,selectTenpoGroupName,blnStep4Flg";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//作成方法が選択されていない場合、新しい本文を作成を設定
		if(this.nlTextMethod == null){
			this.nlTextMethod = HmConst.MG_TEXT_METHOD_NEW;
		}
		
		//リンクフラグ設定
		this.hmma02602Flg = true;
		this.hmma02603Flg = (this.nlSendKbn != null && this.nlSendDay != null && this.nlSendHour != null && this.nlSendMin != null);
		this.hmma02604Flg = (this.hmma02603Flg && this.nlFromMadd != null && this.nlFromName != null);
//		this.hmma02608Flg = (this.hmma02604Flg && this.nlTextMethod != null && this.nlTextFormat != null && this.nlTitle != null && this.nlText != null);
		
		this.hmma02608Flg = this.blnStep4Flg;	
		
		
        // ボタン表示名称
        // shimajiri 2010/11/05 追加
        if(GrStr.isBlank( this.nlText ) ){
        	this.newTextBtnName = "新しく本文を入力する";
        }else{
        	this.newTextBtnName = "作成した文書を編集する";
        }
        
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
		return null;
	}
	
	/**
	 * 1.配信日の入力
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02602(){
		
		//配信日入力画面に遷移
		return Hmma02602Page.class;
	}
	
	/**
	 * 2.送信元情報の入力
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02603(){
		
		//送信元入力画面に遷移
		return Hmma02603Page.class;
	}
	
	/**
	 * 3.本文の作成
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02604(){
		
		//タイトル入力画面に遷移
		return Hmma02604Page.class;
	}
	
	/**
	 * 4.登録内容の確認
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02608(){
		
		//確認画面に遷移
		return Hmma02608Page.class;
	}
		
	/**
	 * 次へ
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02605(){
		
		//新しく本文を入力する
		if (HmConst.MG_TEXT_METHOD_NEW.equals(this.nlTextMethod)) {
			//書式選択画面に遷移		
			return Hmma02605Page.class;
		} else {
			//テンプレートから選択する
			return Hmma02624Page.class;
		}
		
	}
	
	/**
	 * ニュースレターテンプレート一覧遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02601() {

		return Hmma02601Page.class;
	}		
	
	
	/**
	 * 新しく本文を入力する。
	 * 
	 * @return
	 * @throws IOException
	 */
	public Class doHmma02605New() throws IOException {
		
		this.nlTextMethod = HmConst.MG_TEXT_METHOD_NEW;
		return this.doHmma02605();
	}
	
	/**
	 * テンプレートから選択する。
	 * 
	 * @return
	 * @throws IOException
	 */
	public Class doHmma02605Template() throws IOException {
		
		this.nlTextMethod = HmConst.MG_TEXT_METHOD_TEMPLATE;
		return this.doHmma02605();
	}	
	
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma02600() {
		//自動マーケティングTOP画面に遷移
		return Hmma02600Page.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {
		
        if (this.hmma02604Flg && this.hmma02608Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {
		
        if (this.hmma02608Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
	

	
}
