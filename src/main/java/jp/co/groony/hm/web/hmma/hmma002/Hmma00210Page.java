/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author ikemoto
 *
 */
public class Hmma00210Page extends Hmma002Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 宛先住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;
	
	/**
	 * 宛先指名テキスト開始位置 
	 */
	@SubapplicationScope
	public String putAteTP;
	
	/**
	 * 差出人住所テキスト開始位置 
	 */
	@SubapplicationScope
	public String putSashiAddTP;
	
	/**
	 * 差出人氏名テキスト開始位置 
	 */
	@SubapplicationScope
	public String putSashiTP;
	
	/**
	 * ユーザ定義用紙名名
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	public String putName;
	
	/**
	 * 用紙サイズ（縦） 
	 */
	@SubapplicationScope
	public double putFormY;

	/**
	 * 用紙サイズ（横） 
	 */
	@SubapplicationScope
	public double putFormX;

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

	/**
	 * 郵便番号枠 
	 */
	@SubapplicationScope
// 20100331 Hamada Add Start	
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
	 * フォント
	 */
	@Required
	@PageScope
	public String putFont;
	
	/**
	 * 後納縦位置 
	 */
	@PageScope
	public float putKouY;

	/**
	 * 後納横位置
	 */
	@PageScope
	public float putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@PageScope
	public float putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@PageScope
	public float putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public float putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public float putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@PageScope
	public float putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@PageScope
	public float putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@PageScope
	public float putSashiY;

	/**
	 * 差出人縦位置
	 */
	@PageScope
	public float putSashiX;
	
	/**
	 * 差出人住所縦位置
	 */
	@PageScope
	public float putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@PageScope
	public float putSashiAddX;
	
	/**
	 * 差出人郵便番号縦位置
	 */
	@PageScope
	public float putSashiAddNoY;
	
	/**
	 * 差出人郵便番号横位置
	 */
	@PageScope
	public float putSashiAddNoX;
	
	/**
	 * フォントリスト
	 */
	@SubapplicationScope
	public List<FormListDto> putFontItems;
	
	/**
	 * 太字
	 */
	@SubapplicationScope
	public boolean fontStyle;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

	/**
	 * 用紙サイズ設定済み
	 */
	@PageScope
	public boolean setXYFlg = true;
	
	/**
	 * 一覧から呼び出された
	 */
	@SubapplicationScope
	public boolean firstFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma00210Logic hmma00210Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 一覧画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="putFormY, putFormX, putPrintDest, putTextDest, putAddWaku, putPostCardStr, putPostSp, putAtesaki, putSashi")
	public Class doHmma00208() {
		//一覧画面に遷移
		return Hmma00208Page.class;
	}
	
	/**
	 * ユーザ定義用紙の登録
	 * @return
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doInsert() 
	throws SRuntimeException {
		
		//登録
		this.hmma00210Logic.doInsert(this);
		
		//一覧画面に遷移
		return Hmma00208Page.class;
	}
	
	/**
	 * 前画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="putFormY, putFormX, putPrintDest, putTextDest, putAddWaku, putPostCardStr, putPostSp, putAtesaki, putSashi, putName")
	public Class doHmma00209() {
		//DMユーザ定義用紙画面に遷移
		return Hmma00209Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() {
		
		//2010/08/12 ikemoto ブラウザの更新ボタン押下で宛名などの位置がずれるため最初の一回のみしか処理しない
		//ブラウザで更新ボタンが押された場合は前画面に戻る
		if (this.previousViewId.indexOf("hmma00210") != -1) {
			return Hmma00209Page.class;
		}
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		if (this.firstFlg) {
    		//各項目の表示位置を初期化する
    		this.setXYFlg = false;
		} else {
    		//エラーが発生した場合に項目位置は登録されている値で表示する
    		this.setXYFlg = true;
		}
		
		//テキスト横位置の初期値
    	this.putAteAddTP = HmConst.TEXT_LEFT;
    	this.putAteTP = HmConst.TEXT_LEFT;
    	this.putSashiAddTP = HmConst.TEXT_LEFT;
    	this.putSashiTP = HmConst.TEXT_LEFT;
    		
		//フォントリストの設定
		this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
		
		this.firstFlg = false;
		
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
