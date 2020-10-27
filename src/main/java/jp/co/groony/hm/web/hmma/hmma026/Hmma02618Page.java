/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterSignDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;



/**
 * ニュースレター署名登録画面
 * @author shirokawa
 *
 */
public class Hmma02618Page extends Hmma026Page {
	
/*----------------------------------------------*/
/* パラメータ		    								*/
/*----------------------------------------------*/
	
	/**
	 * 選択された署名番号
	 */
	@SubapplicationScope
	public Integer selectedNlsNo;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02618Logic hmma02618Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * 署名一覧のインデックス
	 */
	public int nlsIndex;

	/**
	 * 署名一覧リスト
	 */
	@PageScope
	public List<NewsLetterSignDto> nlsItems;

	
	/**
	 * 署名内容（画面表示用）
	 */
	@PageScope
	public String nlsTextView;

	
/*----------------------------------------------*/
/* 画面項目										*/
/*----------------------------------------------*/
	/**
	 * 署名名称
	 */
	@PageScope
	@Required(target="doRegSig")
	@Length(maximum=100, target="doRegSig")
	public String nlsName;
	
	/** 
	 * 署名内容
	 */
	@PageScope
	@Required(target="doRegSig")
	@Length(maximum=4000, target="doRegSig")
	public String nlsText;
	
/*----------------------------------------------*/
/* 保持項目				
/*----------------------------------------------*/
	/** 
	 * 更新日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss.SSS")
	public Timestamp updDate;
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
		
		//編集
		// 署名データ検索
		this.nlsItems = 
			this.hmma02618Logic.selectSign( this.hansokuUserDto.getCompanyCd() );		
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.clearMessages();
		
		return null;
	}
	
	
	/**
	 * 登録
	 * @return
	 */
	public Class doRegSig() throws IOException {
		hmma02618Logic.regSig(this);		
		
		return Hmma02617Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doCancel() throws IOException {
		
		return Hmma02617Page.class;
	}

	/**
	 * 署名リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getnlsNameLinkOnclick(){

		String ret = null;
		
		//署名取得
		NewsLetterSignDto nlsDto = this.nlsItems.get(this.nlsIndex);
		//署名ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSignature('" + nlsDto.getNlsText() + "')";
		
		ret = ret.replace( "\r\n", "\n" );
		ret = ret.replace( "\n", "#&#" );
		
		return ret;
	}
	
	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getnlsNameButtonOnclick(){

		return this.getnlsNameLinkOnclick();
	}
	
	/**
	 * 署名内容onclickのダイナミックプロパティ
	 * @return
	 */
	public String getnlsTextOnclick(){

		return this.getnlsNameLinkOnclick();
	}
	
	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.nlsIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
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
		
		return null;
	}
}
