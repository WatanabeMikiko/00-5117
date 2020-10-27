/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author ikemoto
 *
 */
public class Hmma00209Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 用紙サイズ（縦） 
	 */
	@SubapplicationScope
	@Required(target="doNext")
	@LongRange(minimum = 100, maximum = 382, target="doNext")
	public Integer putFormY;

	/**
	 * 用紙サイズ（横） 
	 */
	@SubapplicationScope
	@Required(target="doNext")
	@LongRange(minimum = 90, maximum = 270, target="doNext")
	public Integer putFormX;

	/**
	 * 印刷の向き 
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * テキストの向き 
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * ポストカード上部記載文字 
	 */
	@SubapplicationScope
	public String putPostCardStr;
	
// 20100331 Hamada Add Start
	/**
	 * 郵便番号枠 
	 */
	@SubapplicationScope
//	public Boolean putAddWaku;
	public String putAddWaku;
// 20100331 Hamada Add End
	
	/**
	 * 切手スペース 
	 */
	@SubapplicationScope
	public Boolean putPostSp;

	/**
	 * 宛先 
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人 
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * ユーザ定義用紙名名
	 */
	@SubapplicationScope
	@Required(target="doNext")
	@Length(maximum=100, target="doNext")
	public String putName;	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

	/**
	 * 一覧から呼び出された
	 */
	@SubapplicationScope
	public boolean firstFlg;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * DMユーザ定義用紙一覧へ戻る
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00208() {
		//一覧画面に遷移
		return Hmma00208Page.class;
	}

	/**
	 * DMユーザ定義用紙レイアウト編集へ遷移
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="firstFlg, putFormY, putFormX, putPrintDest, putTextDest, putAddWaku, putPostCardStr, putPostSp, putAtesaki, putSashi, putName")
	public Class doNext() {
		
		//Eapp_hmma00201=印刷の向きを横、テキストの向きを縦にする場合は、用紙サイズの横幅は縦幅より大きな値にして下さい。		
		if (!putPrintDest && putTextDest 
				&& (putFormY > putFormX)) {
			throw new SRuntimeException("Eapp1021", null);
		}
		firstFlg = true;
		//DMユーザ定義用紙レイアウト編集へ遷移
		return Hmma00210Page.class;
	}

	/**
	 * 初期表示
	 * 
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//初期値の設定
		if (this.previousViewId.indexOf("hmma00225") != -1) {
			this.putName = "";
			this.putFormX = null;
			this.putFormY = null;
    		this.putPrintDest = true;
    		this.putTextDest = true;
    		// 20100331 Hamada Add Start
    		//this.putAddWaku = true;
    		this.putAddWaku = "0";
    		this.putPostCardStr = "0";
    		// 20100331 Hamada Add End
    		this.putPostSp = true;
    		this.putAtesaki = true;
    		this.putSashi = true;
		}
		//印刷向きは固定
    	this.putPrintDest = true;
    	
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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
}
